package com.qualys.nac.util;

import com.qualys.common.exception.ServiceException;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;
import org.xml.sax.SAXException;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import javax.xml.parsers.ParserConfigurationException;
import java.io.IOException;
import java.io.StringReader;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;

/**
 * @author prokade
 */
public class NetworkTagUtil {


    /**
     * accepts dynamicTagRule which in string in XML format
     * retrieves IP addresses from rule and puts it in a list
     *
     * @param dynamicTagRule
     * @return IPs which are comma separated string, retrieved from  xml of dynamicTagRule
     */
    public static String getIpDetailsFromNetworkTagRule(String dynamicTagRule) {
        if (StringUtils.isEmpty(dynamicTagRule))
            return null;

        StringJoiner ipDetails = new StringJoiner(",");
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        try {
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new InputSource(new StringReader(dynamicTagRule)));
            doc.getDocumentElement().normalize();
            NodeList nodeList = doc.getElementsByTagName("RANGE");
            for (int itr = 0; itr < nodeList.getLength(); itr++) {
                Node node = nodeList.item(itr);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    String ipAddress = node.getChildNodes().item(0).getNodeValue();
                    if (StringUtils.isNotEmpty(ipAddress))
                        ipDetails.add(ipAddress);
                }
            }

        } catch (ParserConfigurationException e) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        } catch (SAXException e) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        } catch (IOException e) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        }
        return ipDetails.toString();
    }

    /**
     * accepts dynamicTagRule which in string in XML format
     * and forms a map of ipAddresses against networkUuid as key
     *
     * @param dynamicTagRule
     * @return map formed
     */
    public static Map<String, String> extractIpDetailsAndNetworkFromTag(String dynamicTagRule) {
        if (StringUtils.isEmpty(dynamicTagRule))
            return null;

        Map<String, String> networkToIPMap = new HashMap<>();
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        try {
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new InputSource(new StringReader(dynamicTagRule)));
            doc.getDocumentElement().normalize();

            NodeList nodeList = doc.getElementsByTagName("RANGE");
            if (null == nodeList)
                return null;

            for (int itr = 0; itr < nodeList.getLength(); itr++) {
                Node node = nodeList.item(itr);
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) node;
                    if (null != node.getChildNodes() && node.getChildNodes().getLength() > 0) {
                        String ipAddress = node.getChildNodes().item(0).getNodeValue();
                        String network = eElement.getAttribute("network");
                        if (StringUtils.isEmpty(ipAddress) || StringUtils.isEmpty(network)) {
                            throw new ServiceException(NACCommonErrorCode.INVALID_XML_NETWORK_RANGE_DATA, dynamicTagRule,
                                    "IP addresses and/or networks not found");
                        }
                        networkToIPMap.put(network, ipAddress);
                    }
                }
            }

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        }
        return networkToIPMap;
    }

    /**
     * accepts dynamicTagRule which in string in XML format
     * and puts networkUuids in set networkUuids and ipAddresses in ipsOfNetwork
     *
     * @param dynamicTagRule
     * @param networkUuids
     * @param ipsOfNetwork
     */
    public static void extractIpDetailsAndNetworkFromTag(String dynamicTagRule, Set<String> networkUuids, StringJoiner ipsOfNetwork) {
        if (StringUtils.isEmpty(dynamicTagRule) || null == networkUuids || null == ipsOfNetwork)
            return;

        //parse XML and retrieve IP address details from dynamicTagRule
        Map<String, String> networkToIPMap = NetworkTagUtil.extractIpDetailsAndNetworkFromTag(dynamicTagRule);
        if (!CollectionUtils.isEmpty(networkToIPMap)) {
            for (Map.Entry<String, String> entry : networkToIPMap.entrySet()) {
                networkUuids.add(entry.getKey());
                ipsOfNetwork.add(entry.getValue());
            }
        }

    }
}

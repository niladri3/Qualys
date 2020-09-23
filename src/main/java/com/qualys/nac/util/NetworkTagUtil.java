package com.qualys.nac.util;

import com.qualys.common.exception.ServiceException;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;
import org.apache.commons.lang3.StringUtils;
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
     * @return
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
            //  System.out.println("Root element: " + doc.getDocumentElement().getNodeName());
            NodeList nodeList = doc.getElementsByTagName("RANGE");
            for (int itr = 0; itr < nodeList.getLength(); itr++) {
                Node node = nodeList.item(itr);
                //  System.out.println("\nNode Name :" + node.getNodeName());
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) node;

                  /*  System.out.println("network :" + eElement.getAttribute("network"));
                    System.out.println("type : " + eElement.getAttribute("type"));
                    System.out.println("ip : " + node.getChildNodes().item(0).getNodeValue());*/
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
     * retrieves IP addresses from rule and puts it in a list
     *
     * @param dynamicTagRule
     * @return
     */
    public static Map<String, String> extractIpDetailsAndNetworkFromTag(String dynamicTagRule) {
        if (StringUtils.isEmpty(dynamicTagRule))
            return null;

        Map<String, String> ipDetailsAndNetworks = new HashMap<>();
        StringJoiner ipDetails = new StringJoiner(",");
        StringJoiner networks = new StringJoiner(",");
        DocumentBuilderFactory dbf = DocumentBuilderFactory.newInstance();

        try {
            DocumentBuilder db = dbf.newDocumentBuilder();
            Document doc = db.parse(new InputSource(new StringReader(dynamicTagRule)));
            doc.getDocumentElement().normalize();
            //  System.out.println("Root element: " + doc.getDocumentElement().getNodeName());
            NodeList nodeList = doc.getElementsByTagName("RANGE");

            for (int itr = 0; itr < nodeList.getLength(); itr++) {
                Node node = nodeList.item(itr);
                //  System.out.println("\nNode Name :" + node.getNodeName());
                if (node.getNodeType() == Node.ELEMENT_NODE) {
                    Element eElement = (Element) node;
                  /*  System.out.println("network :" + eElement.getAttribute("network"));
                    System.out.println("type : " + eElement.getAttribute("type"));
                    System.out.println("ip : " + node.getChildNodes().item(0).getNodeValue());*/
                    String ipAddress = node.getChildNodes().item(0).getNodeValue();
                    String network = eElement.getAttribute("network");
                    if (StringUtils.isNotEmpty(ipAddress))
                        ipDetails.add(ipAddress);

                    if (StringUtils.isNotEmpty(network))
                        networks.add(network);
                }
            }

            ipDetailsAndNetworks.put(NACConstants.IPDETAILS, ipDetails.toString());
            ipDetailsAndNetworks.put(NACConstants.NETWORKS, networks.toString());

        } catch (ParserConfigurationException e) {
            throw new ServiceException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        } catch (SAXException e) {
            throw new ServiceException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        } catch (IOException e) {
            throw new ServiceException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        }
        return ipDetailsAndNetworks;
    }

}

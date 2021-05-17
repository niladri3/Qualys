package com.qualys.nac.util;

import com.qualys.common.exception.ServiceException;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.management.network.Network;
import org.apache.commons.lang3.StringUtils;
import org.springframework.util.CollectionUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.*;
import java.util.stream.Collectors;

/**
 * @author prokade
 */
public class NetworkTagUtil {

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
     *  @param dynamicTagRule
     * @param networkUuids
     * @param ipsOfNetwork
     */
    public static Set<Network> extractIpDetailsAndNetworkFromTag(String dynamicTagRule, Set<String> networkUuids, StringJoiner ipsOfNetwork) {
        if (StringUtils.isEmpty(dynamicTagRule) || null == networkUuids || null == ipsOfNetwork)
            return Collections.EMPTY_SET;

        //parse XML and retrieve IP address details from dynamicTagRule
        Map<String, String> networkToIPMap = extractIpDetailsAndNetworkFromTag(dynamicTagRule);
        Set<Network> networks = new HashSet<>();
        if (!CollectionUtils.isEmpty(networkToIPMap)) {
            for (Map.Entry<String, String> entry : networkToIPMap.entrySet()) {
                networkUuids.add(entry.getKey());
                String ipDetails = entry.getValue();
                ipsOfNetwork.add(ipDetails);

                networks.add(Network.builder().uuid(entry.getKey())
                        .ipDetails(Arrays.stream(ipDetails.split(",")).collect(Collectors.toSet())).build());
            }
        }
        return networks;

    }
}

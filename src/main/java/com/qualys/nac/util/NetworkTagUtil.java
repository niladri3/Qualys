package com.qualys.nac.util;

import com.qualys.common.exception.ServiceException;
import com.qualys.nac.error.NACCommonErrorCode;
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
<<<<<<< Updated upstream
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import java.util.StringJoiner;
=======
import java.util.*;
import java.util.stream.Collectors;
>>>>>>> Stashed changes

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
<<<<<<< Updated upstream
    public static Map<String, String> extractIpDetailsAndNetworkFromTag(String dynamicTagRule) {
        if (StringUtils.isEmpty(dynamicTagRule))
            return null;

        Map<String, String> networkToIPMap = new HashMap<>();
=======
    public static Map<String, Object> extractIpDetailsAndNetworkFromTag(String dynamicTagRule) {
        if (StringUtils.isEmpty(dynamicTagRule))
            return null;

        Map<String, Object> networkIPDetails = new HashMap<>();
        Set<Network> networks = new HashSet<>();
        Set<String> ipAddresses = new HashSet<>();
>>>>>>> Stashed changes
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
<<<<<<< Updated upstream
                        networkToIPMap.put(network, ipAddress);
                    }
                }
            }
=======

                        networks.add(Network.builder().uuid(network)
                                //.ipDetails(IPAddressUtil.ipStringToSet(ipDetails))
                                .build());
                        ipAddresses.addAll(IPAddressUtil.ipStringToSet(ipDetails));
                    }
                }
            }
            networkIPDetails.put("NETWORKS", networks);
            networkIPDetails.put("IP_DETAILS", ipAddresses);
>>>>>>> Stashed changes

        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        }
<<<<<<< Updated upstream
        return networkToIPMap;
=======
        return networkIPDetails;
>>>>>>> Stashed changes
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
        Map<String, String> networkToIPMap = extractIpDetailsAndNetworkFromTag(dynamicTagRule);
        if (!CollectionUtils.isEmpty(networkToIPMap)) {
            for (Map.Entry<String, String> entry : networkToIPMap.entrySet()) {
                networkUuids.add(entry.getKey());
                ipsOfNetwork.add(entry.getValue());
            }
        }

<<<<<<< Updated upstream
=======
    public static String getIPDetailsFromNetworks(Collection<Network> networks) {
        if (CollectionUtils.isEmpty(networks))
            return null;

        return networks.stream().filter(Objects::nonNull)
                .map(Network::getIpDetails)
                .filter(Objects::nonNull)
                .flatMap(Collection::stream)
                .collect(Collectors.joining(","));
>>>>>>> Stashed changes
    }
}

package com.qualys.nac.util;

import com.qualys.common.exception.ServiceException;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.model.management.network.Network;
import org.apache.commons.lang3.StringUtils;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import org.xml.sax.InputSource;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.StringReader;
import java.util.Collection;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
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
     * @return set of network object
     */
    public static Set<Network> extractIpDetailsAndNetworkFromTag(String dynamicTagRule) {
        if (StringUtils.isEmpty(dynamicTagRule))
            return null;

        Set<Network> networks = new HashSet<>();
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
                        String ipDetails = node.getChildNodes().item(0).getNodeValue();
                        String network = eElement.getAttribute("network");
                        if (StringUtils.isEmpty(ipDetails) || StringUtils.isEmpty(network)) {
                            throw new ServiceException(NACCommonErrorCode.INVALID_XML_NETWORK_RANGE_DATA, dynamicTagRule,
                                    "IP addresses and/or networks not found");
                        }

                        networks.add(Network.builder().uuid(network)
                                .ipDetails(IPAddressUtil.ipStringToSet(ipDetails)).build());
                    }
                }
            }


        } catch (ServiceException e) {
            throw e;
        } catch (Exception e) {
            throw new ServiceException(NACCommonErrorCode.ERROR_PARSING_XML, dynamicTagRule, e);
        }
        return networks;
    }


    public static String getIPDetailsFromNetworks(Collection<Network> networks) {
        return networks.stream().filter(Objects::nonNull)
                .map(Network::getIpDetails)
                .filter(Objects::nonNull)
                .flatMap(Collection::stream)
                .collect(Collectors.joining(","));
    }
}

package com.qualys.nac;

import com.qualys.nac.model.traffic20.Type;
import com.qualys.nac.util.NACConstants;
import com.qualys.nac.util.OTProtocolUtils;
import org.junit.Assert;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Unit test for simple App.
 */
public class AppTest {

    @org.junit.Test
    public void OTProtocolUtilsIsOTEndpointForBACNET() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.BACNET);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void OTProtocolUtilsIsOTEndpointForENIP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.ENIP);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void OTProtocolUtilsIsOTEndpointForS7() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.S7);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void testOTProtocolUtilsForPROFINET() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.PROFINET);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void OTProtocolUtilsIsOTEndpointForLLDP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.LLDP);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void OTProtocolUtilsIsOTEndpointForMODBUS() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.MODBUS);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void OTProtocolUtilsIsOTEndpointForS7PLUS() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.S7PLUS);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void testOTProtocolUtilsForCIP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.CIP);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void testOTProtocolUtilsIsOTEndpointWithNonOTProtocol() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.HTTP);
        appProtocols.add(Type.SSL);
        appProtocols.add(Type.TCP);
        appProtocols.add(Type.SYNACK);
        appProtocols.add(Type.DNS);
        appProtocols.add(Type.SSH);
        appProtocols.add(Type.DHCP);
        appProtocols.add(Type.SNMP);
        appProtocols.add(Type.NETBIOS);
        Assert.assertFalse(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void testOTProtocolUtilsWithNullAppProtocolsSet() {
        Assert.assertFalse(OTProtocolUtils.isOTEndpoint(null));
    }

    @org.junit.Test
    public void testOTProtocolUtilsIsOTEndpointWithEmptyAppProtocolsSet() {
        Assert.assertFalse(OTProtocolUtils.isOTEndpoint(Collections.emptySet()));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithENIP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.ENIP);
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.ETHERNET_IP,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, "udp"));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithCIP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.CIP);
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.ETHERNET_IP,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, "udp"));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithENIP_CIP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.CIP);
        appProtocols.add(Type.ENIP);
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.ETHERNET_IP,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, "udp"));
    }


    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithMODBUSAndUDPProtocol() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.MODBUS);
        String protocol = "udp";
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.MODBUS + NACConstants.SPACE_SEPARATOR + protocol.toUpperCase(),
                OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithMODBUS() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.MODBUS);
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.MODBUS,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, null));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithMODBUSAndTCPProtocol() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.MODBUS);
        String protocol = "tcp";
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.MODBUS
                        + NACConstants.SPACE_SEPARATOR + protocol.toUpperCase(),
                OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithBACNET() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.BACNET);
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.BACNET,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, "udp"));
    }


    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithS7() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.S7);
        String protocol = "tcp";
        Assert.assertEquals(NACConstants.SIEMENS,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithS7_BACNet() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.S7);
        appProtocols.add(Type.BACNET);
        String protocol = "tcp";
        Assert.assertEquals(NACConstants.SIEMENS, OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol));
    }


    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithS7Plus() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.S7PLUS);
        String protocol = "tcp";
        Assert.assertEquals(NACConstants.SIEMENS,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithProfinetDCP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.PROFINET);
        String protocol = "tcp";
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.PROFINET,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithProfinetDCERPC() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.PROFINET_DCE_RPC);
        String protocol = "tcp";
        Assert.assertEquals(NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR + NACConstants.PROFINET,
                OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithENIP_MODBUSAndTCPProtocol() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.ENIP);
        appProtocols.add(Type.MODBUS);
        String protocol = "tcp";

        String possiblePrediction1 = NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR
                + NACConstants.ETHERNET_IP + NACConstants.OT_PROTOCOL_NAME_SEPARATOR + NACConstants.MODBUS
                + NACConstants.SPACE_SEPARATOR + protocol.toUpperCase();
        String possiblePrediction2 = NACConstants.PROTOCOL + NACConstants.PROTOCOL_COLON_SEPARATOR +
                NACConstants.MODBUS + NACConstants.SPACE_SEPARATOR + protocol.toUpperCase()
                + NACConstants.OT_PROTOCOL_NAME_SEPARATOR + NACConstants.ETHERNET_IP;
        Assert.assertTrue(possiblePrediction1.equals(OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol))
                ||
                possiblePrediction2.equals(OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol)));

        appProtocols = new HashSet<>();
        appProtocols.add(Type.MODBUS);
        appProtocols.add(Type.ENIP);
        Assert.assertTrue(possiblePrediction1.equals(OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol))
                ||
                possiblePrediction2.equals(OTProtocolUtils.getOTProtocolInfo(appProtocols, protocol)));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithNullAppProtocols() {
        Assert.assertNull(OTProtocolUtils.getOTProtocolInfo(null, null));
    }

    @org.junit.Test
    public void testOTProtocolUtilsGetOTProtocolInfoWithNonOTProtocol() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.HTTP);
        appProtocols.add(Type.SSL);
        appProtocols.add(Type.TCP);
        appProtocols.add(Type.SYNACK);
        appProtocols.add(Type.DNS);
        appProtocols.add(Type.SSH);
        appProtocols.add(Type.DHCP);
        appProtocols.add(Type.SNMP);
        appProtocols.add(Type.NETBIOS);

        Assert.assertNull(OTProtocolUtils.getOTProtocolInfo(appProtocols, "tcp"));
    }
}

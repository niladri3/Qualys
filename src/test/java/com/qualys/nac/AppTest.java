package com.qualys.nac;

import com.qualys.nac.model.traffic20.Type;
import com.qualys.nac.util.OTProtocolUtils;
import junit.framework.Test;
import junit.framework.TestCase;
import junit.framework.TestSuite;
import org.junit.Assert;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 * Unit test for simple App.
 */
public class AppTest
        extends TestCase {
    /**
     * Create the test case
     *
     * @param testName name of the test case
     */
    public AppTest(String testName) {
        super(testName);
    }

    /**
     * @return the suite of tests being tested
     */
    public static Test suite() {
        return new TestSuite(AppTest.class);
    }

    /**
     * Rigourous Test :-)
     */
    public void testApp() {
        assertTrue(true);
    }

    @org.junit.Test
    public void testOTProtocolUtilsForBACNET() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.BACNET);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void testOTProtocolUtilsForENIP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.ENIP);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void testOTProtocolUtilsForS7() {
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
    public void testOTProtocolUtilsForLLDP() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.LLDP);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void testOTProtocolUtilsForMODBUS() {
        Set<Type> appProtocols = new HashSet<>();
        appProtocols.add(Type.MODBUS);
        Assert.assertTrue(OTProtocolUtils.isOTEndpoint(appProtocols));
    }

    @org.junit.Test
    public void testOTProtocolUtilsForS7PLUS() {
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
    public void testOTProtocolUtilsWithNonOTProtocol() {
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
    public void testOTProtocolUtilsWithEmptyAppProtocolsSet() {
        Assert.assertFalse(OTProtocolUtils.isOTEndpoint(Collections.emptySet()));
    }
}

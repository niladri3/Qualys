package com.qualys.nac.util;

import com.googlecode.ipv6.IPv6Address;
import com.googlecode.ipv6.IPv6Network;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.net.util.SubnetUtils;
import org.apache.commons.validator.routines.InetAddressValidator;

/**
 * IP Address Utility to process IPv4 and IPv6 Address ranges and subnet.
 */
public class IPAddressUtil {
    private static SubnetUtils subnetUtils;
    private static InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();

    /**
     * Returns true if the given IP Address is valid IP v4 Address.
     *
     * @param ipAddress IP v4 Address
     * @return true: for valid IPv4 address, false: invalid IPv4 Address.
     */
    public static boolean isIPv4Address(String ipAddress) {
        if (StringUtils.isEmpty(ipAddress)) {
            throw new IllegalArgumentException("IP Address can't be null or empty.");
        }

        return inetAddressValidator.isValidInet4Address(ipAddress);
    }

    /**
     * Returns true if the given IP Address is valid IP v6 Address.
     *
     * @param ipAddress IP v6 Address
     * @return true: for valid IPv6 address, false: invalid IPv6 Address.
     */
    public static boolean isIPv6Address(String ipAddress) {
        if (StringUtils.isEmpty(ipAddress)) {
            throw new IllegalArgumentException("IP Address can't be null or empty.");
        }

        return inetAddressValidator.isValidInet6Address(ipAddress);
    }

    /**
     * Returns true if given IP Address is valid IP v4 or v6 Address.
     *
     * @param ipAddress IP Address either IP v4 or v6 to be validated.
     * @return true: for valid IP v4 or v6 Address, false for invalid IP Address.
     */
    public static boolean isValidIPAddress(String ipAddress) {
        if (StringUtils.isEmpty(ipAddress)) {
            throw new IllegalArgumentException("IP Address can't be null or empty.");
        }

        return inetAddressValidator.isValid(ipAddress);
    }

    /**
     * Returns the {@link org.apache.commons.net.util.SubnetUtils.SubnetInfo} of given CIDR notation of IPv4 address.
     * {@link SubnetUtils.SubnetInfo#getLowAddress()} and {@link SubnetUtils.SubnetInfo#getHighAddress()} can be used to
     * get the start and end address for the given CIDR.
     *
     * @param cidrNotation CIDR representation of IPv4 Address, e.g. "192.168.0.1/16"
     * @return Instance of {@link org.apache.commons.net.util.SubnetUtils.SubnetInfo}.
     */
    public static SubnetUtils.SubnetInfo getSubnetInfoForCidr(String cidrNotation) {
        if (StringUtils.isEmpty(cidrNotation)) {
            throw new IllegalArgumentException("CIDR notation can be null or empty.");
        }
        if (null == subnetUtils) {
            subnetUtils = new SubnetUtils(cidrNotation);
        }

        return subnetUtils.getInfo();
    }

    /**
     * Returns the IPv6 Network {@link IPv6Network} from given start and end IP v6 Address of a range.
     * {@link IPv6Network#iterator()} can be used to get each IP in the given range.
     *
     * @param startAddress Start IPv6 Address
     * @param endAddress   End IPv6 Address.
     * @return Instance of {@link IPv6Network}
     */
    public static IPv6Network getIPv6NetworkFromIP6Range(String startAddress, String endAddress) {
        if (StringUtils.isEmpty(startAddress) || StringUtils.isEmpty(endAddress)) {
            throw new IllegalArgumentException("None of the startAddress and endAddress can be null.");
        }

        IPv6Address startAddr = IPv6Address.fromString(startAddress);
        IPv6Address endAddr = IPv6Address.fromString(endAddress);

        IPv6Network iPv6Network = IPv6Network.fromTwoAddresses(startAddr, endAddr);

        return iPv6Network;
    }

    /**
     * Create an IPv6 network from its CIDR notation, e.g. 1234:5678:abcd:0:0:0:0:0/126. {@link IPv6Network#iterator()}
     * can be used to get each IPv6 belonging to the given CIDR.
     *
     * @param cidrNotation CIDR notation of IPv6 network address.
     * @return Instance of {@link IPv6Network} from CIDR.
     */
    public static IPv6Network getIPv6NetworkFromCidr(String cidrNotation) {
        return IPv6Network.fromString(cidrNotation);
    }

    /**
     * Returns the IPv4 or IPv6 address without netmask.
     * <p/>
     * For e.g. 1234:5678:abcd:0:0:0:0:0 will be returned from IPv6 Address: 1234:5678:abcd:0:0:0:0:0/126/126
     * <p/>
     * 192.168.0.1 will be returned from IPv4 Address: 192.168.0.1/16
     *
     * @param ipAddressWithSubnetMask IP Address with subnetmask
     * @return IP Address without subnetmask.
     */
    public static String parseNetworkAddress(String ipAddressWithSubnetMask) {
        if (StringUtils.isEmpty(ipAddressWithSubnetMask)) {
            throw new IllegalArgumentException("IP Address can't be null or empty.");
        }
        return ipAddressWithSubnetMask.substring(0, ipAddressWithSubnetMask.indexOf('/'));
    }

    /**
     * Converts String representation of IPv4 Address to Long format.
     *
     * @param ipString IP v4 Address.
     * @return Long representation of IPv4 Address.
     */
    public static long ipToLong(String ipString) {
        if (StringUtils.isEmpty(ipString)) {
            throw new IllegalArgumentException("IP Address can't be null or empty.");
        }
        String[] ipAddressInArray = ipString.split("\\.");

        // left shifting 24,16,8,0 and bitwise OR

        // 1. 192 << 24     (3 << 3 = 24)
        // 2. 168 << 16     (2 << 3 = 16)
        // 3. 1 << 8        (1 << 3 = 8)
        // 4. 2 << 0        (0 << 3 = 0)

        long num = 0;
        long ip;
        for (int x = 3; x >= 0; x--) {
            ip = Long.parseLong(ipAddressInArray[3 - x]);
            num |= ip << (x << 3);
        }
        return num;
    }

    /**
     * Converts the Long representation of IPv4 Address to String.
     *
     * @param ipAddress Long representation of IPv4 Address.
     * @return String representing IPv4 Address in dotted notation.
     */
    public static String longToIp(Long ipAddress) {
        if (null == ipAddress) {
            throw new IllegalArgumentException("IP Address can't be null.");
        }

        // ipAddress: 192.168.24.120
        // 192 = (192.168.24.120 >> 24) && 0xFF
        // 168 = (192.168.24.120 >> 16) && 0xFF
        // 24 = (192.168.24.120 >> 8) && 0xFF
        // 120 = 192.168.24.120 && 0xFF
        return ((ipAddress >> 24) & 0xFF) +
                "." + ((ipAddress >> 16) & 0xFF) +
                "." + ((ipAddress >> 8) & 0xFF) +
                "." + (ipAddress & 0xFF);
    }


}

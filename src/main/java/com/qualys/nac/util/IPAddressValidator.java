package com.qualys.nac.util;

import com.googlecode.ipv6.IPv6Address;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.validator.routines.InetAddressValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.UnknownHostException;

import java.util.Arrays;
import java.util.stream.Collectors;

public class IPAddressValidator {


    private static final Logger log = LoggerFactory.getLogger(IPAddressValidator.class);

    public static boolean isValidIpRangeForExcludedAG(String ipAddress) {
        if (StringUtils.isEmpty(ipAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "IPAddressRange");
        }
        String[] ips = ipAddress.split("-");
        if (ips.length < 2) {
            return false;
        }
        String startIp = ips[0];
        String endIp = ips[1];

        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();

        if (inetAddressValidator.isValidInet4Address(startIp) && inetAddressValidator.isValidInet4Address(endIp)) {
            // Validate IPv4 Address in IP range
            long start = IPAddressUtil.ipToLong(ips[0]);
            long end = IPAddressUtil.ipToLong(ips[1]);
            if (start > end) {
                return false;
            }
        } else if (inetAddressValidator.isValidInet6Address(startIp) && inetAddressValidator.isValidInet6Address(endIp)) {
            // Validate IPv6 Address in IP range.
            IPv6Address iPv6AddressStart = IPv6Address.fromString(startIp);
            IPv6Address iPv6AddressEnd = IPv6Address.fromString(endIp);
            // Check if iPv6AddressStart is greater than iPv6AddressEnd.
            if (iPv6AddressStart.compareTo(iPv6AddressEnd) > 0)
                return false;

        } else {
            // If ipAddress range is neither IPv4 nor IPv6.
            return false;
        }
        return true;
    }

    public static boolean validateCIDRMaskForExcludedAG(String ipAddress) {

        int indexOfSubnetNotation = ipAddress.indexOf("/");
        String ipWithoutSubnetMask = ipAddress.substring(0, indexOfSubnetNotation);

        Integer cidrMask = null;
        try {
            cidrMask = Integer.valueOf(ipAddress.substring(indexOfSubnetNotation + 1));
        } catch (NumberFormatException nfe) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }

        if (null == cidrMask) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }

        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();
        if (inetAddressValidator.isValidInet4Address(ipWithoutSubnetMask)) {

            //Check for allowed cidr value. Now allowed below /1 or above /32 for IPv4.
            if (cidrMask < NACConstants.LEAST_VALID_IPv4_CIDR || cidrMask > NACConstants.MAX_VALID_IPv4_CIDR) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_CIDR, NACConstants.LEAST_VALID_IPv4_CIDR);
            }
        } else if (inetAddressValidator.isValidInet6Address(ipWithoutSubnetMask)) {
            //Check for allowed cidr value. Now allowed below /1 or above /128 for IPv6.
            if (cidrMask < NACConstants.LEAST_VALID_IPv6_CIDR || cidrMask > NACConstants.MAX_VALID_IPv6_CIDR) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_CIDR, NACConstants.LEAST_VALID_IPv4_CIDR);
            }
        } else {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }
        return true;
    }

    public static boolean checkIsIpv6Address(String ipAddress) {
        if (StringUtils.isEmpty(ipAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "IPAddress");
        }
        ipAddress = ipAddress.trim();
        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();
        if (ipAddress.contains("-")) {

            String[] ips = ipAddress.split("-");
            if (ips.length < 2) {
                return false;
            }
            String startIp = ips[0];
            String endIp = ips[1];

            if (inetAddressValidator.isValidInet6Address(startIp) && inetAddressValidator.isValidInet6Address(endIp)) {
                return true;
            }

        } else if (ipAddress.contains("/")) {

            int indexOfSubnetNotation = ipAddress.indexOf("/");
            String ipWithoutSubnetMask = ipAddress.substring(0, indexOfSubnetNotation);
            if (inetAddressValidator.isValidInet6Address(ipWithoutSubnetMask)) {
                return true;
            }
        } else if (inetAddressValidator.isValidInet6Address(ipAddress)) {
            return true;
        }

        return false;
    }

    public static boolean isValidIpRangeForPS(String ipAddress) {
        if (StringUtils.isEmpty(ipAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "IPAddressRange");
        }
        String[] ips = ipAddress.split("-");
        if (ips.length < 2) {
            return false;
        }
        String startIp = ips[0];
        String endIp = ips[1];

        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();

        if (inetAddressValidator.isValidInet4Address(startIp) && inetAddressValidator.isValidInet4Address(endIp)) {
            // Validate IPv4 Address in IP range
            long start = IPAddressUtil.ipToLong(ips[0]);
            long end = IPAddressUtil.ipToLong(ips[1]);
            if (start > end) {
                return false;
            }
        } else if (inetAddressValidator.isValidInet6Address(startIp) && inetAddressValidator.isValidInet6Address(endIp)) {
            // Validate IPv6 Address in IP range.
            IPv6Address iPv6AddressStart = IPv6Address.fromString(startIp);
            IPv6Address iPv6AddressEnd = IPv6Address.fromString(endIp);
            // Check if iPv6AddressStart is greater than iPv6AddressEnd.
            if (iPv6AddressStart.compareTo(iPv6AddressEnd) > 0)
                return false;

            // Check whether starting range or ending range is a Link Local address
            isLinkLocalIPv6(startIp);
            isLinkLocalIPv6(endIp);

        } else {
            // If ipAddress range is neither IPv4 nor IPv6.
            return false;
        }
        return true;
    }

    public static boolean validateCIDRMaskForPS(String ipAddress) {

        int indexOfSubnetNotation = ipAddress.indexOf("/");
        String ipWithoutSubnetMask = ipAddress.substring(0, indexOfSubnetNotation);

        Integer cidrMask = null;
        try {
            cidrMask = Integer.valueOf(ipAddress.substring(indexOfSubnetNotation + 1));
        } catch (NumberFormatException nfe) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }

        if (null == cidrMask) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }

        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();
        if (inetAddressValidator.isValidInet4Address(ipWithoutSubnetMask)) {

            //Check for allowed cidr value. Now allowed below /8 or above /32 for IPv4.
            if (cidrMask < NACConstants.LEAST_ALLOWED_IPv4_CIDR || cidrMask > NACConstants.MAX_ALLOWED_IPv4_CIDR) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_CIDR, NACConstants.LEAST_ALLOWED_IPv4_CIDR);
            }
        } else if (inetAddressValidator.isValidInet6Address(ipWithoutSubnetMask)) {
            //Check for allowed cidr value. Now allowed below /1 or above /128 for IPv6.
            if (cidrMask < NACConstants.LEAST_VALID_IPv6_CIDR || cidrMask > NACConstants.MAX_VALID_IPv6_CIDR) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_CIDR, NACConstants.LEAST_ALLOWED_IPv4_CIDR);
            }
            // Check whether the IP without subnet mask is a Link Local address
            isLinkLocalIPv6(ipWithoutSubnetMask);
        } else {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }
        return true;
    }

    public static boolean validateIPForPS(String ipAddress) {

        if (StringUtils.isEmpty(ipAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "IPAddress");
        }
        ipAddress = ipAddress.trim();
        if (ipAddress.contains("-")) {
            if (!isValidIpRangeForPS(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
        } else if (ipAddress.contains("/")) {
            if (!validateCIDRMaskForPS(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
        } else {
            if (!InetAddressValidator.getInstance().isValid(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
        }

        return true;
    }

    /*
    IP validation methods without IPV6 Link Local validation check
     */
    public static void validateIP(String ipAddress) {
        if (StringUtils.isEmpty(ipAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "IPAddress");
        }
        ipAddress = ipAddress.trim();
        if (ipAddress.contains("-")) {
            if (!isValidIpRange(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
        } else if (ipAddress.contains("/")) {
            if (!validateCIDRMask(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
        } else {
            if (!InetAddressValidator.getInstance().isValid(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
        }
    }

    public static boolean isValidIpRange(String ipAddress) {
        if (StringUtils.isEmpty(ipAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "IPAddressRange");
        }
        String[] ips = ipAddress.split("-");
        if (ips.length < 2) {
            return false;
        }
        String startIp = ips[0];
        String endIp = ips[1];

        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();

        if (inetAddressValidator.isValidInet4Address(startIp) && inetAddressValidator.isValidInet4Address(endIp)) {
            // Validate IPv4 Address in IP range
            long start = IPAddressUtil.ipToLong(ips[0]);
            long end = IPAddressUtil.ipToLong(ips[1]);
            if (start > end) {
                return false;
            }
        } else if (inetAddressValidator.isValidInet6Address(startIp) && inetAddressValidator.isValidInet6Address(endIp)) {
            // Validate IPv6 Address in IP range.
            IPv6Address iPv6AddressStart = IPv6Address.fromString(startIp);
            IPv6Address iPv6AddressEnd = IPv6Address.fromString(endIp);
            // Check if iPv6AddressStart is greater than iPv6AddressEnd.
            if (iPv6AddressStart.compareTo(iPv6AddressEnd) > 0)
                return false;
        } else {
            // If ipAddress range is neither IPv4 nor IPv6.
            return false;
        }
        return true;
    }

    public static boolean validateCIDRMask(String ipAddress) {

        int indexOfSubnetNotation = ipAddress.indexOf("/");
        String ipWithoutSubnetMask = ipAddress.substring(0, indexOfSubnetNotation);

        Integer cidrMask = null;
        try {
            cidrMask = Integer.valueOf(ipAddress.substring(indexOfSubnetNotation + 1));
        } catch (NumberFormatException nfe) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }

        if (null == cidrMask) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }

        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();
        if (inetAddressValidator.isValidInet4Address(ipWithoutSubnetMask)) {

            //Check for allowed cidr value. Now allowed below /1 or above /32 for IPv4.
            if (cidrMask < NACConstants.LEAST_VALID_IPv4_CIDR || cidrMask > NACConstants.MAX_VALID_IPv4_CIDR) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_CIDR, NACConstants.LEAST_VALID_IPv4_CIDR);
            }
        } else if (inetAddressValidator.isValidInet6Address(ipWithoutSubnetMask)) {
            //Check for allowed cidr value. Now allowed below /1 or above /128 for IPv6.
            if (cidrMask < NACConstants.LEAST_VALID_IPv6_CIDR || cidrMask > NACConstants.MAX_VALID_IPv6_CIDR) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_CIDR, NACConstants.LEAST_VALID_IPv4_CIDR);
            }
        } else {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
        }
        return true;
    }

    /**
     * Checks whether the given ipv6 address is a link local address or not
     *
     * @param ip
     * @Throws NACIllegalArgumentException if address is link local ipv6
     */
    public static void isLinkLocalIPv6(String ip)  {
        try {
            InetAddress address = InetAddress.getByName(ip);
            if (address instanceof Inet6Address && address.isLinkLocalAddress()) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.LINK_LOCAL_IPV6, ip);
            }
        } catch (UnknownHostException e) {
            log.error("Cannot determine the IP address {}.",ip,e);
        }
    }


    public static boolean isIpV4(String address){
        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();
        return inetAddressValidator.isValidInet4Address(address);
    }

    public static boolean isIpV6(String address){
        InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();
        return inetAddressValidator.isValidInet6Address(address);
    }


}

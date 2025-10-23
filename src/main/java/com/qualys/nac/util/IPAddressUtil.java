package com.qualys.nac.util;

import com.googlecode.ipv6.IPv6Address;
import com.googlecode.ipv6.IPv6Network;
import com.qualys.nac.comparator.IPV4RangeComparator;
import com.qualys.nac.comparator.IPV6RangeComparator;
import com.qualys.nac.error.NACCommonErrorCode;
import com.qualys.nac.exception.NACIllegalArgumentException;
import inet.ipaddr.IPAddress;
import inet.ipaddr.IPAddressString;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.net.util.SubnetUtils;
import org.apache.commons.validator.routines.InetAddressValidator;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.util.CollectionUtils;

import java.math.BigInteger;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.stream.Collectors;

import static com.qualys.nac.util.NACConstants.*;

/**
 * IP Address Utility to process IPv4 and IPv6 Address ranges and subnet.
 */
public class IPAddressUtil {
    private static final Logger log = LoggerFactory.getLogger(IPAddressUtil.class);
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
        SubnetUtils subnetUtils = new SubnetUtils(cidrNotation);
        subnetUtils.setInclusiveHostCount(true);
        return subnetUtils.getInfo();
    }

    /**
     * @param ipAddress
     * @param netmask
     * @return
     */
    public static String getCIDRNotion(String ipAddress, String netmask) {
        if (StringUtils.isEmpty(ipAddress) || StringUtils.isEmpty(netmask)) {
            return null;
        }
        SubnetUtils subnetUtils = new SubnetUtils(ipAddress, netmask);
        return subnetUtils.getInfo().getCidrSignature();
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

        return IPv6Network.fromTwoAddresses(IPv6Address.fromString(startAddress), IPv6Address.fromString(endAddress));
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
     * converts ipv6 string representation into BigInteger format
     *
     * @param ipv6
     * @return BigInteger format of ipv6
     */
    public static BigInteger ipToBigInt(String ipv6) {
        if (StringUtils.isEmpty(ipv6))
            throw new IllegalArgumentException("IPV6 Address can't be null or empty.");
        return IPv6Address.fromString(ipv6).toBigInteger();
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

    /**
     * This method converts and IPv4 range into equivalent range of long numbers.
     *
     * @param detail - IP range or subnet.
     * @return - Long range equivalent of IP range/subnet.
     */
    public static long[] toLongIPv4Range(String detail) {

        long[] rangeLong = new long[2];
        if (detail.contains("-")) {
            String[] range = detail.split("-");
            rangeLong[0] = ipToLong(range[0]);
            rangeLong[1] = ipToLong(range[1]);
        } else if (detail.contains("/")) {
            SubnetUtils.SubnetInfo subnetInfo = getSubnetInfoForCidr(detail);
            rangeLong[0] = ipToLong(subnetInfo.getLowAddress());
            rangeLong[1] = ipToLong(subnetInfo.getHighAddress());
        } else {
            rangeLong[0] = ipToLong(detail);
            rangeLong[1] = rangeLong[0];
        }
        return rangeLong;
    }

    public static long[][] toLongIPV4Ranges(Set<String> ipv4Ranges) {
        if (CollectionUtils.isEmpty(ipv4Ranges))
            return null;

        return ipv4Ranges.stream().map(ipv4Range -> {
            String[] arr = ipv4Range.split("-");
            return new long[]{Long.valueOf(arr[0]), Long.valueOf(arr[1])};
        }).toArray(n -> new long[ipv4Ranges.size()][2]);

    }

    /**
     * This method converts and IPv6 range into equivalent range of BigIntegers.
     *
     * @param detail - IP range or subnet.
     * @return - Rong range equivalent of IP range/sbnet.
     */
    public static BigInteger[] toBigIntegerIPv6Range(String detail) {
        BigInteger[] rangeBigInteger = new BigInteger[2];
        if (detail.contains("-")) {
            String[] range = detail.split("-");
            IPv6Network ipv6Network = getIPv6NetworkFromIP6Range(range[0], range[1]);
            rangeBigInteger[0] = ipv6Network.getFirst().toBigInteger();
            rangeBigInteger[1] = ipv6Network.getLast().toBigInteger();
        } else if (detail.contains("/")) {
            IPv6Network ipv6Network = getIPv6NetworkFromCidr(detail);
            rangeBigInteger[0] = ipv6Network.getFirst().toBigInteger();
            rangeBigInteger[1] = ipv6Network.getLast().toBigInteger();
        } else {
            rangeBigInteger[0] = IPv6Address.fromString(detail).toBigInteger();
            rangeBigInteger[1] = rangeBigInteger[0];
        }

        return rangeBigInteger;
    }

    public static BigInteger[][] toBigIntegerIPV6Ranges(Set<String> ipv6Ranges) {

        return ipv6Ranges.stream().map(ipv6Range -> {
            String[] arr = ipv6Range.split("-");
            return new BigInteger[]{new BigInteger(arr[0]), new BigInteger(arr[1])};
        }).toArray(n -> new BigInteger[ipv6Ranges.size()][2]);
    }

    public static Map<String, Set<String>> getIpAddressesByIPVersion(Collection<String> details) {

        if (null == details || details.isEmpty())
            return Collections.EMPTY_MAP;

        Map<String, Set<String>> detailsByIPTypeMap = new HashMap<>();
        Set<String> ipv4Details = new HashSet<>();
        Set<String> ipv6Details = new HashSet<>();

        detailsByIPTypeMap.put(IPV4, ipv4Details);
        detailsByIPTypeMap.put(IPV6, ipv6Details);

        for (String detail : details) {
            if (StringUtils.isNotEmpty(detail)) {
                if (isIPv4Detail(detail)) {
                    ipv4Details.add(detail);
                } else if (isIPv6Detail(detail)) {
                    ipv6Details.add(detail);
                } else {
                    log.error("Provided address is not a ipv4/ipv6 address :{}", detail);
                    return Collections.EMPTY_MAP;
                }
            }
        }

        return detailsByIPTypeMap;
    }

    public static boolean isIPv4Detail(String detail) {
        if (detail.contains("-")) {
            String[] range = detail.split("-");
            return isIPv4Address(range[0].trim()) && isIPv4Address(range[1].trim());
        } else if (detail.contains("/")) {
            return isIPv4Address(detail.substring(0, detail.lastIndexOf("/")).trim());
        } else {
            return isIPv4Address(detail.trim());
        }
    }

    public static boolean isIPv6Detail(String detail) {
        if (detail.contains("-")) {
            String[] range = detail.split("-");
            return isIPv6Address(range[0].trim()) && isIPv6Address(range[1].trim());
        } else if (detail.contains("/")) {
            return isIPv6Address(detail.substring(0, detail.lastIndexOf("/")).trim());
        } else {
            return isIPv6Address(detail.trim());
        }
    }


    /**
     * returns overlapping IP address ranges that are present in ipRangesToBeChecked & ipRangesToBeCheckedIn
     *
     * @param ipRangesToCheck
     * @param ipRangesToBeCheckedIn
     * @return map of which ip range from ipRangesToCheck is overlapping with which all ip ranges in ipRangesToBeCheckedIn
     */
    public static Map<long[], Set<long[]>> getOverlappingIPV4Ranges(Set<long[]> ipRangesToCheck, Set<long[]> ipRangesToBeCheckedIn) {
        if (CollectionUtils.isEmpty(ipRangesToCheck) || CollectionUtils.isEmpty(ipRangesToBeCheckedIn))
            return Collections.EMPTY_MAP;

        Map<long[], Set<long[]>> overlappingRanges = new HashMap<>();

        //remove overlapping IPs from individual set if IPs and sort those IPs first
        // to achieve better complexity while checking for overlaps
        Set<long[]> distinctSortedIpRangesToCheck = removeOverlappedIPV4Ranges(ipRangesToCheck).stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(new IPV4RangeComparator())));

        Set<long[]> distinctSortedIpRangesToBeCheckedIn = removeOverlappedIPV4Ranges(ipRangesToBeCheckedIn).stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(new IPV4RangeComparator())));
        distinctSortedIpRangesToCheck.forEach(ipRangeToCheck -> {
            for (long[] ipRangeToBeCheckedIn : distinctSortedIpRangesToBeCheckedIn) {

                //no need to check for other IP's as further ranges are greater than current
                if (ipRangeToCheck[1] < ipRangeToBeCheckedIn[0]) break;

                if (isOverlapPresent(ipRangeToCheck, ipRangeToBeCheckedIn)) {
                    Set<long[]> overlappedIpSet = overlappingRanges.getOrDefault(ipRangeToCheck, new HashSet<>());
                    overlappedIpSet.add(ipRangeToBeCheckedIn);
                    overlappingRanges.put(ipRangeToCheck, overlappedIpSet);
                }
            }
        });
        return overlappingRanges;
    }

    /**
     * returns overlapping IP address ranges that are present in ipRangesToBeChecked & ipRangesToBeCheckedIn
     *
     * @param ipRangesToCheck
     * @param ipRangesToBeCheckedIn
     * @return map of which ip range from ipRangesToCheck is overlapping with which all ip ranges in ipRangesToBeCheckedIn
     */
    public static Map<BigInteger[], Set<BigInteger[]>> getOverlappingIPV6Ranges(Set<BigInteger[]> ipRangesToCheck, Set<BigInteger[]> ipRangesToBeCheckedIn) {
        if (CollectionUtils.isEmpty(ipRangesToCheck) || CollectionUtils.isEmpty(ipRangesToBeCheckedIn))
            return Collections.EMPTY_MAP;

        Map<BigInteger[], Set<BigInteger[]>> overlappingRanges = new HashMap<>();

        //remove overlapping IPs from individual set if IPs and sort those IPs first
        // to achieve better complexity while checking for overlaps
        Set<BigInteger[]> distinctSortedIpRangesToCheck = removeOverlappedIPV6Ranges(ipRangesToCheck).stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(new IPV6RangeComparator())));

        Set<BigInteger[]> distinctSortedIpRangesToBeCheckedIn = removeOverlappedIPV6Ranges(ipRangesToBeCheckedIn).stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(new IPV6RangeComparator())));
        distinctSortedIpRangesToCheck.forEach(ipRangeToCheck -> {
            for (BigInteger[] ipRangeToBeCheckedIn : distinctSortedIpRangesToBeCheckedIn) {

                //no need to check for other IP's as further ranges are greater than current
                if (ipRangeToCheck[1].compareTo(ipRangeToBeCheckedIn[0]) < 0) break;

                if (isOverlapPresent(ipRangeToCheck, ipRangeToBeCheckedIn)) {
                    Set<BigInteger[]> overlappedIpSet = overlappingRanges.getOrDefault(ipRangeToCheck, new HashSet<>());
                    overlappedIpSet.add(ipRangeToBeCheckedIn);
                    overlappingRanges.put(ipRangeToCheck, overlappedIpSet);
                }
            }
        });
        return overlappingRanges;
    }

    /**
     * method will find all overlapping IP ranges amongst input
     *
     * @param ipRanges
     * @return
     */
    public static Set<long[]> getOverlappingIPV4Ranges(List<long[]> ipRanges) {

        Set<long[]> overlappingRanges = new TreeSet<>(new IPV4RangeComparator());

        // sort those IPs first to achieve better complexity while checking for overlaps
        ipRanges.sort(new IPV4RangeComparator());
        /*Set<long[]> sortedIpRangesToCheck = ipRanges.stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(new IPV4RangeComparator())));
*/
        Iterator<long[]> iterator = ipRanges.iterator();
        if (iterator.hasNext()) {
            long[] range1 = iterator.next();
            while (iterator.hasNext()) {
                long[] range2 = iterator.next();
                if (range2[0] <= range1[1]) {
                    long[] overlappedRange = new long[2];
                    overlappedRange[0] = range2[0];
                    overlappedRange[1] = range1[1] < range2[1] ? range1[1] : range2[1];
                    overlappingRanges.add(overlappedRange);
                    //overlappingRanges.add(range2);
                }
                range1 = range2;
            }
        }
        return overlappingRanges;
    }

    /**
     * method will find all overlapping IP ranges amongst input
     *
     * @param ipRanges
     * @return
     */
    public static Set<BigInteger[]> getOverlappingIPV6Ranges(List<BigInteger[]> ipRanges) {

        Set<BigInteger[]> overlappingRanges = new TreeSet<>(new IPV6RangeComparator());

        // sort those IPs first to achieve better complexity while checking for overlaps
        Collections.sort(ipRanges, new IPV6RangeComparator());
        /*Set<long[]> sortedIpRangesToCheck = ipRanges.stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(new IPV4RangeComparator())));
*/
        Iterator<BigInteger[]> iterator = ipRanges.iterator();
        if (iterator.hasNext()) {
            BigInteger[] range1 = iterator.next();
            while (iterator.hasNext()) {
                BigInteger[] range2 = iterator.next();
                if (range2[0].compareTo(range1[1]) <= 0) {
                    BigInteger[] overlappedRange = new BigInteger[2];
                    overlappedRange[0] = range2[0];
                    overlappedRange[1] = range1[1].compareTo(range2[1]) < 0 ? range1[1] : range2[1];
                    overlappingRanges.add(overlappedRange);
                    //overlappingRanges.add(range2);
                }
                range1 = range2;
            }
        }
        return overlappingRanges;
    }

    /**
     * method will check if two give ip ranges are overlapping
     * if yes, will return true
     *
     * @param ipRangeToCheck
     * @param ipRangeToBeCheckedIn
     * @return
     */
    public static boolean isOverlapPresent(long[] ipRangeToCheck, long[] ipRangeToBeCheckedIn) {
        long startIPToCheck = ipRangeToCheck[0];
        long endIPToCheck = ipRangeToCheck[1];
        long startIPToBeCheckedIn = ipRangeToBeCheckedIn[0];
        long endIPToBeCheckedIn = ipRangeToBeCheckedIn[1];
        if (endIPToBeCheckedIn - startIPToBeCheckedIn >= endIPToCheck - startIPToCheck
                && ((startIPToCheck >= startIPToBeCheckedIn && startIPToCheck <= endIPToBeCheckedIn) || (endIPToCheck >= startIPToBeCheckedIn && endIPToCheck <= endIPToBeCheckedIn))) {
            return true;

        } else return endIPToCheck - startIPToCheck > endIPToBeCheckedIn - startIPToBeCheckedIn
                && (startIPToBeCheckedIn >= startIPToCheck || (endIPToBeCheckedIn >= startIPToCheck && endIPToBeCheckedIn <= endIPToCheck));

    }

    /**
     * method will check if two given CIDRs are overlapping
     *
     * @param cidr1
     * @param cidr2
     * @return
     */
    public static boolean isOverlapPresent(String cidr1, String cidr2) {
        if (StringUtils.isEmpty(cidr1) || StringUtils.isEmpty(cidr2))
            return false;

        long[] ipRangeToCheck = toLongIPv4Range(cidr1);
        long[] ipRangeToBeCheckedIn = toLongIPv4Range(cidr2);
        long startIP1 = ipRangeToCheck[0];
        long endIP1 = ipRangeToCheck[1];
        long startIP2 = ipRangeToBeCheckedIn[0];
        long endIP2 = ipRangeToBeCheckedIn[1];
        if (endIP2 - startIP2 >= endIP1 - startIP1
                && ((startIP1 >= startIP2 && startIP1 <= endIP2) || (endIP1 >= startIP2 && endIP1 <= endIP2))) {
            return true;

        } else return endIP1 - startIP1 > endIP2 - startIP2
                && (startIP2 >= startIP1 || (endIP2 >= startIP1 && endIP2 <= endIP1));

    }

    /**
     * method will check if two give ip ranges are overlapping
     * if yes, will return true
     *
     * @param ipRangeToCheck
     * @param ipRangeToBeCheckedIn
     * @return
     */
    public static boolean isOverlapPresent(BigInteger[] ipRangeToCheck, BigInteger[] ipRangeToBeCheckedIn) {
        BigInteger startIPToCheck = ipRangeToCheck[0];
        BigInteger endIPToCheck = ipRangeToCheck[1];
        BigInteger startIPToBeCheckedIn = ipRangeToBeCheckedIn[0];
        BigInteger endIPToBeCheckedIn = ipRangeToBeCheckedIn[1];
        if (endIPToBeCheckedIn.compareTo(startIPToBeCheckedIn) >= endIPToCheck.compareTo(startIPToCheck)
                && ((startIPToCheck.compareTo(startIPToBeCheckedIn) >= 0 && startIPToCheck.compareTo(endIPToBeCheckedIn) <= 0) ||
                (endIPToCheck.compareTo(startIPToBeCheckedIn) >= 0 && endIPToCheck.compareTo(endIPToBeCheckedIn) <= 0))) {
            return true;

        } else return endIPToCheck.compareTo(startIPToCheck) > endIPToBeCheckedIn.compareTo(startIPToBeCheckedIn)
                && (startIPToBeCheckedIn.compareTo(startIPToCheck) >= 0 ||
                (endIPToBeCheckedIn.compareTo(startIPToCheck) >= 0 && endIPToBeCheckedIn.compareTo(endIPToCheck) <= 0));

    }

    public static Set<long[]> removeOverlappedIPV4Ranges(Collection<String> ranges) {
        if (CollectionUtils.isEmpty(ranges))
            return Collections.EMPTY_SET;

        return removeOverlappedIPV4Ranges
                (ranges.stream().map(IPAddressUtil::toLongIPv4Range).collect(Collectors.toSet()));
    }

    public static Set<long[]> removeOverlappedIPV4Ranges(Set<long[]> ranges) {
        if (CollectionUtils.isEmpty(ranges))
            return Collections.EMPTY_SET;

        Set<long[]> nonOverlappingRanges = new HashSet<>();

        //sort ranges before iterating
        Set<long[]> sortedRanges = new TreeSet<>(new IPV4RangeComparator());
        sortedRanges.addAll(ranges);

        Iterator<long[]> iterator = sortedRanges.iterator();
        long[] previousRange = new long[2];

        if (iterator.hasNext())
            previousRange = iterator.next();

        nonOverlappingRanges.add(previousRange);
        while (iterator.hasNext()) {
            long previousStart = previousRange[0];
            long previousEnd = previousRange[1];

            long[] currentRange = iterator.next();
            long start = currentRange[0];
            long end = currentRange[1];

            //start is always >= previous start as it's sorted so don't check that condition
            if (start <= previousEnd) {
                if (end > previousEnd) {
                    start = previousEnd + 1;
                    nonOverlappingRanges.add(new long[]{start, end});
                    previousRange = currentRange;
                }


            } else {
                nonOverlappingRanges.add(new long[]{start, end});
                previousRange = currentRange;
            }

            //don't override previous range with current if it's smaller

        }

        return nonOverlappingRanges;
    }

    public static Set<BigInteger[]> removeOverlappedIPV6Ranges(Collection<String> ranges) {
        if (CollectionUtils.isEmpty(ranges))
            return Collections.EMPTY_SET;

        return removeOverlappedIPV6Ranges
                (ranges.stream().map(IPAddressUtil::toBigIntegerIPv6Range).collect(Collectors.toSet()));
    }


    public static Set<BigInteger[]> removeOverlappedIPV6Ranges(Set<BigInteger[]> ranges) {
        if (CollectionUtils.isEmpty(ranges))
            return Collections.EMPTY_SET;

        Set<BigInteger[]> nonOverlappingRanges = new HashSet<>();

        //sort ranges before iterating
        Set<BigInteger[]> sortedRanges = new TreeSet<>(new IPV6RangeComparator());
        sortedRanges.addAll(ranges);

        Iterator<BigInteger[]> iterator = sortedRanges.iterator();
        BigInteger[] previousRange = new BigInteger[2];

        if (iterator.hasNext())
            previousRange = iterator.next();

        nonOverlappingRanges.add(previousRange);
        while (iterator.hasNext()) {
            BigInteger previousStart = previousRange[0];
            BigInteger previousEnd = previousRange[1];

            BigInteger[] currentRange = iterator.next();
            BigInteger start = currentRange[0];
            BigInteger end = currentRange[1];

            //start is always >= previous start as it's sorted so don't check that condition
            if (start.compareTo(previousEnd) != 1) {
                if (end.compareTo(previousEnd) == 1) {
                    start = previousEnd.add(BigInteger.valueOf(1));
                    nonOverlappingRanges.add(new BigInteger[]{start, end});
                    previousRange = currentRange;
                }
            } else {
                nonOverlappingRanges.add(new BigInteger[]{start, end});
                previousRange = currentRange;
            }

            //don't override previous range with current if it's smaller

        }

        return nonOverlappingRanges;
    }


    public static Map<String, Set<long[]>> compareIPV4AddressSets(Set<long[]> oldIps, Set<long[]> newIps) {
        //first remove all overlapping ranges so that unique ranges are present in each set
        oldIps = IPAddressUtil.removeOverlappedIPV4Ranges(oldIps);
        newIps = IPAddressUtil.removeOverlappedIPV4Ranges(newIps);

        //sort both sets of ranges
        IPV4RangeComparator ipAddressComparator = new IPV4RangeComparator();
        TreeSet<long[]> sortedSetOld = new TreeSet<>(ipAddressComparator);
        TreeSet<long[]> sortedSetNew = new TreeSet<>(ipAddressComparator);
        sortedSetOld.addAll(oldIps);
        sortedSetNew.addAll(newIps);


        Set<long[]> toBeAdded = new TreeSet<>(ipAddressComparator);


        List<long[]> oldIpRangesList = new CopyOnWriteArrayList<>();
        oldIpRangesList.addAll(sortedSetOld);
        oldIpRangesList.sort(ipAddressComparator);

        sortedSetNew.forEach(ipAddressRange -> {
            boolean fallsIntoAnyOfTheRange = false;
            long start = ipAddressRange[0];
            long end = ipAddressRange[1];


            for (long[] oldIpRange : oldIpRangesList) {
                long oldStart = oldIpRange[0];
                long oldEnd = oldIpRange[1];
                if (end < oldStart || start > oldEnd) {
                    //do nothing here
                } else if (start >= oldStart && end <= oldEnd) {
                    fallsIntoAnyOfTheRange = true;
                    if (start != oldStart) {
                        oldIpRangesList.add(new long[]{oldStart, start - 1});
                    }

                    if (end != oldEnd) {
                        oldIpRangesList.add(new long[]{end + 1, oldEnd});
                    }

                    oldIpRangesList.remove(oldIpRange);
                } else if (start >= oldStart && end >= oldEnd) {
                    fallsIntoAnyOfTheRange = true;

                    oldIpRangesList.remove(oldIpRange);
                    if (start != oldStart) {
                        oldIpRangesList.add(new long[]{oldStart, start - 1});
                    }

                    if (end != oldEnd) {
                        start = oldEnd + 1;
                        fallsIntoAnyOfTheRange = false;
                    }


                } else if (start <= oldStart && end >= oldEnd) {
                    fallsIntoAnyOfTheRange = true;
                    if (start != oldStart)
                        //anyways add because we are not getting old start lesser than this now
                        toBeAdded.add(new long[]{start, oldStart - 1});

                    if (end != oldEnd) {
                        start = oldEnd + 1;
                        fallsIntoAnyOfTheRange = false;
                    }
                    //remove old range, add new one which is extra
                    oldIpRangesList.remove(oldIpRange);
                } else if (start <= oldStart && end <= oldEnd && end >= oldStart) {
                    fallsIntoAnyOfTheRange = true;
                    if (start != oldStart)
                        toBeAdded.add(new long[]{start, oldStart - 1});

                    //remove old range, add new one which is extra
                    oldIpRangesList.remove(oldIpRange);
                    if (end != oldEnd) {
                        oldIpRangesList.add(new long[]{end + 1, oldEnd});
                    }

                }
                oldIpRangesList.sort(ipAddressComparator);
            }
            if (!fallsIntoAnyOfTheRange) {
                toBeAdded.add(new long[]{start, end});
            }

        });

        Map<String, Set<long[]>> map = new HashMap<>();
        map.put(ADD, toBeAdded);
        map.put(REMOVE, new HashSet<>(oldIpRangesList));
        return map;

    }


    public static Map<String, Set<BigInteger[]>> compareIPV6AddressSets(Set<BigInteger[]> oldIps, Set<BigInteger[]> newIps) {
        //first remove all overlapping ranges so that unique ranges are present in each set
        oldIps = removeOverlappedIPV6Ranges(oldIps);
        newIps = removeOverlappedIPV6Ranges(newIps);

        //sort both sets of ranges
        IPV6RangeComparator ipAddressComparator = new IPV6RangeComparator();
        TreeSet<BigInteger[]> sortedSetOld = new TreeSet<>(ipAddressComparator);
        TreeSet<BigInteger[]> sortedSetNew = new TreeSet<>(ipAddressComparator);
        sortedSetOld.addAll(oldIps);
        sortedSetNew.addAll(newIps);


        Set<BigInteger[]> toBeAdded = new TreeSet<>(ipAddressComparator);


        List<BigInteger[]> oldIpRangesList = new CopyOnWriteArrayList<>();
        oldIpRangesList.addAll(sortedSetOld);
        oldIpRangesList.sort(ipAddressComparator);

        sortedSetNew.forEach(ipAddressRange -> {
            boolean fallsIntoAnyOfTheRange = false;
            BigInteger start = ipAddressRange[0];
            BigInteger end = ipAddressRange[1];


            for (BigInteger[] oldIpRange : oldIpRangesList) {
                BigInteger oldStart = oldIpRange[0];
                BigInteger oldEnd = oldIpRange[1];
                if (end.compareTo(oldStart) == -1 || start.compareTo(oldEnd) == 1) {
                    //do nothing here
                } else if (start.compareTo(oldStart) != -1 && end.compareTo(oldEnd) != 1) {
                    fallsIntoAnyOfTheRange = true;
                    if (!start.equals(oldStart)) {
                        oldIpRangesList.add(new BigInteger[]{oldStart, start.subtract(BigInteger.valueOf(1))});
                    }

                    if (!end.equals(oldEnd)) {
                        oldIpRangesList.add(new BigInteger[]{end.add(BigInteger.ONE), oldEnd});
                    }

                    oldIpRangesList.remove(oldIpRange);
                } else if (start.compareTo(oldStart) != -1 && end.compareTo(oldEnd) != -1) {
                    fallsIntoAnyOfTheRange = true;

                    oldIpRangesList.remove(oldIpRange);
                    if (!start.equals(oldStart)) {
                        oldIpRangesList.add(new BigInteger[]{oldStart, start.subtract(BigInteger.ONE)});
                    }

                    if (!end.equals(oldEnd)) {
                        start = oldEnd.add(BigInteger.ONE);
                        fallsIntoAnyOfTheRange = false;
                    }


                } else if (start.compareTo(oldStart) != 1 && end.compareTo(oldEnd) != -1) {
                    fallsIntoAnyOfTheRange = true;
                    if (!start.equals(oldStart))
                        //anyways add because we are not getting old start lesser than this now
                        toBeAdded.add(new BigInteger[]{start, oldStart.subtract(BigInteger.ONE)});

                    if (!end.equals(oldEnd)) {
                        start = oldEnd.add(BigInteger.ONE);
                        fallsIntoAnyOfTheRange = false;
                    }
                    //remove old range, add new one which is extra
                    oldIpRangesList.remove(oldIpRange);
                } else if (start.compareTo(oldStart) != 1 && end.compareTo(oldEnd) != 1
                        && end.compareTo(oldStart) != -1) {
                    fallsIntoAnyOfTheRange = true;
                    if (!start.equals(oldStart))
                        toBeAdded.add(new BigInteger[]{start, oldStart.subtract(BigInteger.ONE)});

                    //remove old range, add new one which is extra
                    oldIpRangesList.remove(oldIpRange);
                    if (!end.equals(oldEnd)) {
                        oldIpRangesList.add(new BigInteger[]{end.add(BigInteger.ONE), oldEnd});
                    }

                }
                oldIpRangesList.sort(ipAddressComparator);
            }
            if (!fallsIntoAnyOfTheRange) {
                toBeAdded.add(new BigInteger[]{start, end});
            }

        });

        Map<String, Set<BigInteger[]>> map = new HashMap<>();
        map.put(ADD, toBeAdded);
        map.put(REMOVE, new HashSet<>(oldIpRangesList));
        return map;
    }

    public static Set<String> ipStringToSet(String ipDetails) {
        if (StringUtils.isEmpty(ipDetails))
            return Collections.EMPTY_SET;

        return Arrays.stream(ipDetails.trim().split("\\s*,\\s*")).collect(Collectors.toSet());
    }

    /**
     * finds key{@param key} in input array of ip ranges {@param arr}
     * using binary search
     *
     * @return
     */
    public static boolean binarySearchIPV4(long key, long[][] arr) {
        if (ArrayUtils.isEmpty(arr))
            return false;

        return binarySearchIPV4(key, arr, 0, arr.length - 1);
    }

    /**
     * finds key{@param key} in input array of ip ranges {@param arr}
     * using binary search
     *
     * @return
     */
    public static boolean binarySearchIPV6(BigInteger key, BigInteger[][] arr) {
        if (ArrayUtils.isEmpty(arr) || null == key)
            return false;

        return binarySearchIPV6(key, arr, 0, arr.length - 1);
    }


    /**
     * finds key{@param key} in input array of ip ranges {@param arr} using binary search
     *
     * @param low
     * @param high
     * @return
     */
    private static boolean binarySearchIPV4(long key, long[][] arr, int low, int high) {
        if (low < 0 || high >= arr.length || low > high)
            return false;

        int mid = (low + high) / 2;
        if (key >= arr[mid][0] && key <= arr[mid][1])
            return true;

        if (key < arr[mid][0])
            return binarySearchIPV4(key, arr, low, mid - 1);

        return binarySearchIPV4(key, arr, mid + 1, high);
    }

    /**
     * finds key{@param key} in input array of ip ranges {@param arr} using binary search
     *
     * @param low
     * @param high
     * @return
     */
    private static boolean binarySearchIPV6(BigInteger key, BigInteger[][] arr, int low, int high) {
        if (low < 0 || high >= arr.length || low > high)
            return false;

        int mid = (low + high) / 2;
        if (key.compareTo(arr[mid][0]) >= 0 && key.compareTo(arr[mid][1]) <= 0)
            return true;

        if (key.compareTo(arr[mid][0]) < 0)
            return binarySearchIPV6(key, arr, low, mid - 1);

        return binarySearchIPV6(key, arr, mid + 1, high);
    }

    /**
     * returns IP address as null if 0.0.0.0
     *
     * @param ipAddress
     * @return
     */
    public static String setNullIPForAllZeros(String ipAddress) {
        if (StringUtils.isNotEmpty(ipAddress) && EXTERNAL_ASSET_IP_ADDRESS.equals(ipAddress))
            return null;

        return ipAddress;
    }

    private static BigInteger getAddressCountFromCidrRange(String ipAddress) {

        String cidrAddress = IPAddressUtil.parseNetworkAddress(ipAddress);
        if (IPAddressUtil.isIPv4Address(cidrAddress)) {
            SubnetUtils.SubnetInfo subnetInfo = IPAddressUtil.getSubnetInfoForCidr(ipAddress);
            Long startAddress = IPAddressUtil.ipToLong(subnetInfo.getLowAddress());
            Long endAddress = IPAddressUtil.ipToLong(subnetInfo.getHighAddress());
            if (startAddress > endAddress) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_RANGE, startAddress, endAddress);
            }
            return BigInteger.valueOf(endAddress - startAddress + 1);
        }
        return BigInteger.ZERO;
    }

    public static BigInteger getAddressCountFromIp(String ipAddress) {
        BigInteger ipAddressCount = BigInteger.ZERO;
        if (StringUtils.isEmpty(ipAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "IPAddress");
        }
        ipAddress = ipAddress.trim();
        if (ipAddress.contains("-")) {
            if (!IPAddressValidator.isValidIpRangeForPS(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
            ipAddressCount = ipAddressCount.add(getAddressCountFromIpRange(ipAddress));

        } else if (ipAddress.contains("/")) {
            if (!IPAddressValidator.validateCIDRMaskForPS(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
            ipAddressCount = ipAddressCount.add(getAddressCountFromCidrRange(ipAddress));

        } else {
            InetAddressValidator inetAddressValidator = InetAddressValidator.getInstance();
            if (inetAddressValidator.isValidInet4Address(ipAddress)) {
                ipAddressCount = ipAddressCount.add(BigInteger.ONE);
            } else {
                if (!inetAddressValidator.isValidInet6Address(ipAddress)) {
                    throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
                } else {
                    // Validate whether the given ipv6 address is not a link local address.
                    IPAddressValidator.isLinkLocalIPv6(ipAddress);
                }
            }
        }
        return ipAddressCount;
    }


    public static BigInteger getAddressCountFromIPForExcludedAG(String ipAddress) {
        BigInteger ipAddressCount = BigInteger.ZERO;
        if (StringUtils.isEmpty(ipAddress)) {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INPUT_CANNOT_BE_NULL_OR_BLANK, "IPAddress");
        }
        ipAddress = ipAddress.trim();
        if (ipAddress.contains("-")) {
            if (!IPAddressValidator.isValidIpRangeForExcludedAG(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
            ipAddressCount = ipAddressCount.add(getAddressCountFromIpRange(ipAddress));
        } else if (ipAddress.contains("/")) {
            if (!IPAddressValidator.validateCIDRMaskForExcludedAG(ipAddress)) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
            ipAddressCount = ipAddressCount.add(getAddressCountFromCidrRange(ipAddress));
        } else {
            if (inetAddressValidator.isValidInet4Address(ipAddress) || inetAddressValidator.isValidInet6Address(ipAddress)) {
                ipAddressCount = ipAddressCount.add(BigInteger.ONE);
            } else {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, ipAddress);
            }
        }
        return ipAddressCount;
    }

    private static BigInteger getAddressCountFromIpRange(String ipAddress) {

        String[] ipRangeArr = ipAddress.split("-");
        String start = ipRangeArr[0].trim();
        String end = ipRangeArr[1].trim();

        if (IPAddressUtil.isIPv4Address(start) && IPAddressUtil.isIPv4Address(end)) {
            Long startAddress = IPAddressUtil.ipToLong(start);
            Long endAddress = IPAddressUtil.ipToLong(end);
            if (startAddress > endAddress) {
                throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_RANGE, start, end);
            }
            return BigInteger.valueOf((endAddress - startAddress) + 1);
        }
        return BigInteger.ZERO;
    }

    /**
     * finds distinct IP ranges present in newIPRange which is not present in oldIPRange
     * old IPRange and newIPRange are non-overlapping and sorted
     *
     * @param oldIPRange
     * @param newIPRange
     * @return
     */
    public static Set<long[]> findDistinctIPRanges(long[][] oldIPRange, long[][] newIPRange) {
        if (null == newIPRange)
            return null;

        if (null == oldIPRange) {
            return Arrays.stream(newIPRange).map(range -> new long[]{range[0], range[1]}).collect(Collectors.toSet());
        }

        long[][] oldIPRange1 = new long[oldIPRange.length][2];
        long[][] newIPRange1 = new long[newIPRange.length][2];
        for (int i = 0; i < oldIPRange.length; i++) {
            oldIPRange1[i] = new long[oldIPRange[i].length];
            System.arraycopy(oldIPRange[i], 0, oldIPRange1[i], 0, oldIPRange[i].length);
        }

        for (int i = 0; i < newIPRange.length; i++) {
            newIPRange1[i] = new long[newIPRange[i].length];
            System.arraycopy(newIPRange[i], 0, newIPRange1[i], 0, newIPRange[i].length);
        }

        int m = oldIPRange1.length;
        int n = newIPRange1.length;
        int i = 0;
        int j = 0;
        Set<long[]> distinctRanges = new HashSet<>();
        while (i < m && j < n) {
            long startI1 = oldIPRange1[i][0];
            long endI1 = oldIPRange1[i][1];
            long startI2 = newIPRange1[j][0];
            long endI2 = newIPRange1[j][1];
            if (startI2 >= startI1) {
                if (endI2 > endI1) {
                    //range2 is inclusive but not complete yet, check next range1
                    newIPRange1[j][0] = endI1 + 1; //startI2 = endI1 + 1;
                    i++;
                } else {
                    //range2 is complete inclusive of range1
                    j++;
                    if (endI1 == endI2)
                        i++;
                }
            } else {
                //range2 is complete inclusive of range1
                if (endI2 < startI1) {
                    distinctRanges.add(new long[]{startI2, endI2});
                    j++;
                } else {
                    //range2 is inclusive but not complete yet, check next range1
                    distinctRanges.add(new long[]{startI2, startI1 - 1});
                    if (endI2 > endI1) {
                        newIPRange1[j][0] = endI1 + 1; //startI2 = endI1 + 1;
                        i++;
                    } else {
                        oldIPRange1[i][0] = endI2 + 1; //startI1 = endI2 + 1;
                        j++;
                    }
                }
            }
        }
        //add remaining new ranges in distinctRanges
        while (j < n) {
            distinctRanges.add(newIPRange1[j++]);
        }
        return distinctRanges;
    }

    /**
     * @param ipRanges
     * @return
     */
    public static Set<long[]> getSlash16SubnetWiseRanges(Set<long[]> ipRanges) {
        Set<long[]> distinctSortedIpRanges = ipRanges.stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(new IPV4RangeComparator())));
        //form groups of IPs with subnets as /16
        Iterator<long[]> iterator = distinctSortedIpRanges.iterator();

        Set<long[]> rangesOfSubnet = new HashSet<>();
        String prevSubnet = null;

        while (iterator.hasNext()) {
            long[] longIPRange = iterator.next();
            long startIP = longIPRange[0];
            String breakIP = getSlash16Subnet(longToIp(startIP));
            //   String subnet = getSlash16SubnetStart(breakIP);
            long subnetEnd = ipToLong(getSlash16SubnetEnd(breakIP));
            long endIP = longIPRange[1];

           /* if (!subnet.equals(prevSubnet)) {
                rangesOfSubnet = new HashSet<>();
            }*/
            while (endIP > subnetEnd) {
                //save
                rangesOfSubnet.add(new long[]{startIP, subnetEnd});
                //new subnet started - after saving reset subnet, start IP
                startIP = subnetEnd + 1;
                breakIP = getSlash16Subnet(longToIp(startIP));
                //  subnet = getSlash16SubnetStart(breakIP);
                subnetEnd = ipToLong(getSlash16SubnetEnd(breakIP));
                rangesOfSubnet = new HashSet<>();
            }
            rangesOfSubnet.add(new long[]{startIP, endIP});
            // prevSubnet = subnet;
        }

        return rangesOfSubnet;

    }

    public static String getSlash16Subnet(String ipAddress) {
        return ipAddress.substring(0, ipAddress.indexOf(".", ipAddress.indexOf(".") + 1) + 1);
    }

    public static String getSlash16SubnetStart(String ipAddress) {
        return ipAddress + "0.0/16";
    }

    public static String getSlash16SubnetEnd(String ipAddress) {
        return ipAddress + "255.255";
    }

    /**
     * removes overlapped IPs from given collection first
     * and then returns sorted ip ranges
     *
     * @param ipRanges
     * @return
     */
    public static long[][] removeOverlapAndReturnSortedIPRanges(Collection<String> ipRanges) {
        if (CollectionUtils.isEmpty(ipRanges))
            return null;

        Set<long[]> nonOverlappingIPRanges = removeOverlappedIPV4Ranges(ipRanges).stream()
                .collect(Collectors.toCollection(() -> new TreeSet<>(new IPV4RangeComparator())));
        return nonOverlappingIPRanges.stream().map(range -> new long[]{range[0], range[1]})
                .toArray(f -> new long[nonOverlappingIPRanges.size()][2]);
    }

    public static String getFullIPV6Address(String address) {
        try {
            IPAddress addr = new IPAddressString(address).toAddress();
            return addr.toFullString();
        } catch (Exception exc) {
            log.warn("Exception caught at the time of converting following ipv6 address : " + address +
                    "into full address. Exception :" + exc.getMessage());
            return address;
        }
    }

    public static byte[] getAddressBytes(String address) {

        InetAddress inetAddress = null;
        try {
            inetAddress = InetAddress.getByName(address);
        } catch (UnknownHostException e) {
            throw new NACIllegalArgumentException("Following ipAddress cannot be converted to bytes" + address +
                    ".Error message :" + e.getMessage());
        }
        return inetAddress.getAddress();
    }

    public static List<long[]> mergeIpv4Ranges(List<long[]> ranges) {
        if (ranges.isEmpty()) return Collections.emptyList();
        List<long[]> merged = new ArrayList<>();
        long[] prev = ranges.get(0);

        for (int i = 1; i < ranges.size(); i++) {
            long[] curr = ranges.get(i);
            if (prev[1] + 1 >= curr[0]) {
                // Overlapping or adjacent: merge
                prev[1] = Math.max(prev[1], curr[1]);
            } else {
                merged.add(prev);
                prev = curr;
            }
        }

        merged.add(prev);
        return merged;
    }

    public static List<BigInteger[]> mergeIpv6Ranges(List<BigInteger[]> ranges) {
        if (ranges.isEmpty()) return Collections.emptyList();
        List<BigInteger[]> merged = new ArrayList<>();
        BigInteger[] prev = ranges.get(0);

        for (int i = 1; i < ranges.size(); i++) {
            BigInteger[] curr = ranges.get(i);
            if (prev[1].add(BigInteger.ONE).compareTo(curr[0]) >= 0) {
                // Overlapping or adjacent: merge
                prev[1] = prev[1].max(curr[1]);
            } else {
                merged.add(prev);
                prev = curr;
            }
        }

        merged.add(prev);
        return merged;
    }

    public static long[][] toIPv4Arr(List<long[]> ranges) {
        long[][] ipv4Arr = new long[ranges.size()][2];
        for (int i = 0; i < ranges.size(); i++) {
            ipv4Arr[i][0] = ranges.get(i)[0];
            ipv4Arr[i][1] = ranges.get(i)[1];
        }
        return ipv4Arr;

    }

    public static BigInteger[][] toIPv6Arr(List<BigInteger[]> ranges) {
        BigInteger[][] ipv6Arr = new BigInteger[ranges.size()][2];
        for (int i = 0; i < ranges.size(); i++) {
            ipv6Arr[i][0] = ranges.get(i)[0];
            ipv6Arr[i][1] = ranges.get(i)[1];
        }
        return ipv6Arr;

    }

    /**
     * @param rawAddress
     * @return String
     * <p>
     * Function used to convert raw address(in form comma-delimited byte values) form to readable ip address string
     */
    public static String convertRawAddressToIp(String rawAddress) {
        String[] parts = rawAddress.split(",");

        if (parts.length == 4) {
            // for ipv4 conversion
            return Arrays.stream(parts)
                    .map(String::trim)
                    .mapToInt(Integer::parseInt)
                    .map(i -> i & 0xFF)  // handle negative values in byte string
                    .mapToObj(String::valueOf)
                    .collect(Collectors.joining("."));

        } else if (parts.length == 16) {
            // For ipv6 conversion
            String[] groupedBits = new String[8];
            // Convert to unsigned integer
            for (int i = 0; i < parts.length; i++) {
                int dec = Integer.parseInt(parts[i]);
                dec = dec & 0xFF;
                parts[i] = String.valueOf(dec);
            }

            // Group into 8 octets of 16 bits
            int index = 0;
            for (int i = 0; i <= parts.length - 2; i += 2) {
                // 16 bits form one octet, hence move the first 8 bits to higher position as it is most significant
                // and keep the remaining 8 bits as least significant
                // 16 bit Octet = (MSB * 2^8) + LSB
                int group = (Integer.parseInt(parts[i]) * 256) + Integer.parseInt(parts[i + 1]);
                groupedBits[index] = Integer.toHexString(group);
                index++;
            }
            return String.join(":", groupedBits);
        } else {
            throw new IllegalArgumentException("Unsupported raw address length: " + parts.length + " for raw address : " + rawAddress);
        }
    }

    public static BigInteger ipToBigInteger(String ip) throws UnknownHostException {
        InetAddress inetAddress = InetAddress.getByName(ip);
        byte[] bytes = inetAddress.getAddress();
        return new BigInteger(1, bytes); // signum=1 → treat as unsigned
    }

    public static String bigIntegerToIP(BigInteger bigInt) throws UnknownHostException {
        if (bigInt == null) {
            throw new IllegalArgumentException("IP BigInteger can't be null.");
        }

        BigInteger unsigned = bigInt.signum() < 0 ? bigInt.abs() : bigInt;
        int bitLength = unsigned.bitLength();

        // Auto-detect IP version by size (<=32 bits => IPv4, else IPv6 up to 128 bits)
        final int byteSize;
        if (bitLength <= 32) {
            byteSize = 4;
        } else if (bitLength <= 128) {
            byteSize = 16;
        } else {
            throw new NACIllegalArgumentException(NACCommonErrorCode.INVALID_IP_ADDRESS, "BigInteger exceeds 128 bits for IP address conversion.");
        }

        byte[] ipBytes = unsigned.toByteArray();

        // Ensure correct length (pad or trim leading sign/overflow bytes)
        if (ipBytes.length < byteSize) {
            byte[] tmp = new byte[byteSize];
            System.arraycopy(ipBytes, 0, tmp, byteSize - ipBytes.length, ipBytes.length);
            ipBytes = tmp;
        } else if (ipBytes.length > byteSize) {
            byte[] tmp = new byte[byteSize];
            System.arraycopy(ipBytes, ipBytes.length - byteSize, tmp, 0, byteSize);
            ipBytes = tmp;
        }

        InetAddress inetAddress = InetAddress.getByAddress(ipBytes);
        return inetAddress.getHostAddress();
    }

    public static BigInteger[] toBigIntegerRange(String detail) {
        BigInteger[] rangeBigInteger = new BigInteger[2];

        // Determine if IPv4 or IPv6 by presence of ":"
        boolean isIPv6 = detail.contains(":");

        if (isIPv6) {
            // IPv6 handling
            if (detail.contains("-")) {
                String[] range = detail.split("-");
                try {
                    rangeBigInteger[0] = IPAddressUtil.ipToBigInteger(range[0]);
                    rangeBigInteger[1] = IPAddressUtil.ipToBigInteger(range[1]);
                } catch (UnknownHostException e) {
                    throw new RuntimeException(e);
                }
            } else if (detail.contains("/")) {
                IPv6Network ipv6Network = getIPv6NetworkFromCidr(detail);
                rangeBigInteger[0] = ipv6Network.getFirst().toBigInteger();
                rangeBigInteger[1] = ipv6Network.getLast().toBigInteger();
            } else {
                try {
                    rangeBigInteger[0] = IPAddressUtil.ipToBigInteger(detail);
                } catch (UnknownHostException e) {
                    throw new RuntimeException(e);
                }
                rangeBigInteger[1] = rangeBigInteger[0];
            }
        } else {
            // IPv4 handling
            if (detail.contains("-")) {
                String[] parts = detail.split("-");
                rangeBigInteger[0] = BigInteger.valueOf(ipToLong(parts[0]));
                rangeBigInteger[1] = BigInteger.valueOf(ipToLong(parts[1]));
            } else if (detail.contains("/")) {
                SubnetUtils.SubnetInfo subnet = getSubnetInfoForCidr(detail);
                rangeBigInteger[0] = BigInteger.valueOf(ipToLong(subnet.getLowAddress()));
                rangeBigInteger[1] = BigInteger.valueOf(ipToLong(subnet.getHighAddress()));
            } else {
                long ipLong = ipToLong(detail);
                rangeBigInteger[0] = rangeBigInteger[1] = BigInteger.valueOf(ipLong);
            }
        }

        return rangeBigInteger;
    }

    public static Set<BigInteger[]> removeOverlappedIPV4AndIPV6Ranges(Collection<String> ranges) {
        if (CollectionUtils.isEmpty(ranges))
            return Collections.EMPTY_SET;

        return removeOverlappedIPV6Ranges
                (ranges.stream().map(IPAddressUtil::toBigIntegerRange).collect(Collectors.toSet()));
    }
}

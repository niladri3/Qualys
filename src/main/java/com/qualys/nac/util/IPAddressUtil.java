package com.qualys.nac.util;

import com.googlecode.ipv6.IPv6Address;
import com.googlecode.ipv6.IPv6Network;
import com.qualys.nac.comparator.IpAddressRangeComparator;
import javafx.util.Pair;
import org.apache.commons.lang3.StringUtils;
import org.apache.commons.net.util.SubnetUtils;
import org.apache.commons.validator.routines.InetAddressValidator;

import java.util.*;
import java.util.concurrent.CopyOnWriteArrayList;

/**
 * IP Address Utility to process IPv4 and IPv6 Address ranges and subnet.
 */
public class IPAddressUtil {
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


    public static Set<long[]> removeOverlappedRanges(Set<long[]> ranges) {
        Set<long[]> nonOverlappingRanges = new HashSet<>();

        //sort ranges before iterating
        Set<long[]> sortedRanges = new TreeSet<>(new IpAddressRangeComparator());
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
            if (start <= previousEnd && end > previousEnd) {

                start = previousEnd + 1;
                nonOverlappingRanges.add(new long[]{start, end});
                previousRange = currentRange;

            } else {
                nonOverlappingRanges.add(new long[]{start, end});
                previousRange = currentRange;
            }

            //don't override previous range with current if it's smaller

        }

        return nonOverlappingRanges;
    }


    public static Pair[] compareIpAddressSets(Set<long[]> oldIps, Set<long[]> newIps) {
        //first remove all overlapping ranges so that unique ranges are present in each set
        oldIps = removeOverlappedRanges(oldIps);
        newIps = removeOverlappedRanges(newIps);

        //sort both sets of ranges
        IpAddressRangeComparator ipAddressComparator = new IpAddressRangeComparator();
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


        return new Pair[]{
                new Pair<>("add", toBeAdded),
                new Pair<>("remove", new HashSet<>(oldIpRangesList))
        };

    }
}

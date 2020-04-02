package com.qualys.nac.comparator;

import java.util.Comparator;

/**
 * @author prokade
 */
public class IpAddressRangeComparator implements Comparator<long[]> {

    //this will compare ip address ranges which are in long format
    //if start range is smaller, that range will be considered as smaller
    //if start range is same and end range is greater, that range will be considered smaller
    @Override
    public int compare(long[] o1, long[] o2) {
        if (o1[0] == o2[0] && o1[1] == o2[1])
            return 0;
        else if (o1[0] < o2[0] || (o1[0] == o2[0] && o1[1] > o2[1]))
            return -1;
        else
            return 1;
    }
}

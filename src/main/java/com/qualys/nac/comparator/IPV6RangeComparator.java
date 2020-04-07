package com.qualys.nac.comparator;

import java.math.BigInteger;
import java.util.Comparator;

/**
 * @author prokade
 */
public class IPV6RangeComparator implements Comparator<BigInteger[]> {

    //this will compare ip address ranges which are in long format
    //if start range is smaller, that range will be considered as smaller
    //if start range is same and end range is greater, that range will be considered smaller

    @Override
    public int compare(BigInteger[] o1, BigInteger[] o2) {
        if (o1[0].equals(o2[0]) && o1[1].equals(o2[1]))
            return 0;
        else if (o1[0].compareTo(o2[0]) == -1 || (o1[0] == o2[0] && o1[1].compareTo(o2[1]) == 1))
            return -1;
        else
            return 1;
    }
}

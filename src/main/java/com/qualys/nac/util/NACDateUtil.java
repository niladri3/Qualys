package com.qualys.nac.util;

import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;

import java.util.Date;

public class NACDateUtil {

    public static Date getCurrentDate() {
        return NACDateUtil.getCurrentDate(null);
    }

    public static Date getCurrentDate(DateTimeZone timeZone) {
        if (timeZone != null) {
            return DateTime.now(timeZone).toDate();
        }
        return DateTime.now(DateTimeZone.UTC).toDate();
    }
}

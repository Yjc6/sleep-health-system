package com.sleep.helper.util;

import java.text.SimpleDateFormat;
import java.util.Date;

public class DateUtil {

    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
    private static final SimpleDateFormat dateSdf = new SimpleDateFormat("yyyy-MM-dd");

    /**
     * 计算两个日期之间的睡眠时长（小时）
     */
    public static double calculateDuration(Date sleepTime, Date wakeTime) {
        if (sleepTime == null || wakeTime == null) {
            return 0.0;
        }
        long diff = wakeTime.getTime() - sleepTime.getTime();
        if (diff <= 0) {
            diff += 24 * 60 * 60 * 1000; // 跨天
        }
        return Math.round(diff * 100.0 / 3600000.0) / 100.0;
    }

    public static String formatDateTime(Date date) {
        if (date == null) return "";
        return sdf.format(date);
    }

    public static String formatDate(Date date) {
        if (date == null) return "";
        return dateSdf.format(date);
    }

    /**
     * 判断是否达标
     */
    public static boolean isStandard(double duration, double target) {
        return duration >= target;
    }
}

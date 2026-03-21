package com.example.util;

import lombok.experimental.UtilityClass;
import lombok.extern.slf4j.Slf4j;

import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.DateTimeParseException;
import java.time.temporal.ChronoField;
import java.time.temporal.ChronoUnit;
import java.time.temporal.WeekFields;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/**
 * @author shenzh
 */
@UtilityClass
@Slf4j
public class DateHelper {

    public static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final ZoneId DEFAULT_ZONE = ZoneId.of("+08:00");

    /**
     * 收集起始时间到结束时间之间所有的时间并以字符串集合方式返回
     */
    public static List<String> collectLocalDates(LocalDate start, LocalDate end) {
        return Stream.iterate(start, localDate -> localDate.plusDays(1))
                .limit(ChronoUnit.DAYS.between(start, end) + 1)
                .map(DATE_FORMATTER::format)
                .collect(Collectors.toList());
    }

    public static String getDateString(LocalDateTime time) {
        ZonedDateTime dateTime = ZonedDateTime.of(time, DEFAULT_ZONE);
        return dateTime.toString();
    }

    public static String getDateString(long time) {
        LocalDateTime localDateTime = LocalDateTime.ofInstant(Instant.ofEpochSecond(time), DEFAULT_ZONE);
        return getDateString(localDateTime);
    }

    public static LocalDateTime getDateTime(long time) {
        return LocalDateTime.ofInstant(Instant.ofEpochSecond(time), DEFAULT_ZONE);
    }

    /**
     * 获取当前时间戳
     */
    public static long now() {
        return Instant.now().getEpochSecond();
    }

    /**
     * 将时间转换成时间戳
     */
    public static Long toEpochSecond(LocalDateTime value) {
        if (null != value) {
            return value.atZone(DEFAULT_ZONE).toEpochSecond();
        }
        return null;
    }

    public static String getCurrentDateWithPattern(String pattern) {
        long l = System.currentTimeMillis();
        //new日期对象
        Date date = new Date(l);
        SimpleDateFormat dateFormat = new SimpleDateFormat(pattern);
        return dateFormat.format(date);
    }
    //

    /**
     * 当前年月日
     */
    public static String getCurrentDate() {
        long l = System.currentTimeMillis();
        //new日期对象
        Date date = new Date(l);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMMdd");
        return dateFormat.format(date);
    }

    /**
     * 当前年月日
     */
    public static String getCurrentDate(String dateTimeString) {
        // 使用 DateTimeFormatter 直接格式化为所需格式
        DateTimeFormatter inputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");

        // 解析并格式化日期
        return LocalDateTime.parse(dateTimeString, inputFormatter).format(outputFormatter);
    }

    /**
     * 将当前日期转换为int类型，格式为yyyyMMdd。
     *
     * @return 返回格式化后的当前日期整数形式。
     */
    public static int getCurrentDateAsInt() {
        // 定义日期格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        // 将当前日期格式化为int类型
        return Integer.parseInt(LocalDate.now().format(formatter));
    }

    /**
     * 当前年月日时分秒
     */
    public static String getCurrentDateWithT() {
        long l = System.currentTimeMillis();
        //new日期对象
        Date date = new Date(l);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS");
        return dateFormat.format(date);
    }

    /**
     * 将 ISO 格式时间字符串转换为指定的日期时间格式
     *
     * @param inputDate 时间字符串，格式为：yyyy-MM-dd'T'HH:mm:ss.SS
     * @return 格式化后的时间字符串：yyyy-MM-dd HH:mm:ss
     */
    public static String formatDateWithT(String inputDate) {
        // 定义输入格式：允许小数秒部分有 2 或 3 位
        DateTimeFormatter inputFormatter = new DateTimeFormatterBuilder()
                .appendPattern("yyyy-MM-dd'T'HH:mm:ss")
                // 允许 0 到 3 位小数秒
                .appendFraction(ChronoField.NANO_OF_SECOND, 0, 3, true)
                .toFormatter();

        DateTimeFormatter outputFormatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 将输入时间字符串解析为 LocalDateTime
        LocalDateTime dateTime = LocalDateTime.parse(inputDate, inputFormatter);

        // 将 LocalDateTime 格式化为目标字符串格式
        return dateTime.format(outputFormatter);
    }


    /**
     * 字符串日期转时间戳
     *
     * @param dateTimeString 字符串日期
     * @return 时间戳
     */
    public static long convertToTimestamp(String dateTimeString) {
        // 定义日期时间格式
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

        // 解析字符串为 LocalDateTime 对象
        LocalDateTime dateTime = LocalDateTime.parse(dateTimeString, formatter);

        // 转换为时间戳
        return toEpochSecond(dateTime);
    }

    public static String getLastSomeDay(int i) {
        // 日期格式化器
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd");

        // 获取今天
        LocalDate today = LocalDate.now();

        return today.minusDays(i).format(formatter);
    }

    /**
     * 解析 flot_number 为时间戳（毫秒）
     * 兼容 "yyyy-MM-dd" 和 "yyyyMMdd" 格式
     */
    public static long parseFlotNumber(String flotNumber) {
        DateTimeFormatter formatter1 = DateTimeFormatter.ofPattern("yyyy-MM-d");
        DateTimeFormatter formatter2 = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter formatter3 = DateTimeFormatter.ofPattern("yyyy-M-dd");

        LocalDate date;
        try {
            date = LocalDate.parse(flotNumber, formatter1);
        } catch (DateTimeParseException e1) {
            try {
                date = LocalDate.parse(flotNumber, formatter2);
            } catch (DateTimeParseException e2) {
                try {
                    date = LocalDate.parse(flotNumber, formatter3);
                } catch (DateTimeParseException e3) {
                    throw new IllegalArgumentException("Invalid date format: " + flotNumber);
                }
            }
        }
        // 转换为时间戳（毫秒）
        return date.atStartOfDay(ZoneId.systemDefault()).toInstant().toEpochMilli();
    }


    /**
     * 根据当前时间和给定的前后天数，返回时间范围（从过去X天到未来Y天的时间范围）
     * 举例：(0,0)就是今天0:00-23:59，(1,1)就是昨天0:00-明天23:59
     * 支持负数，比如：(-1,-1)就是明天0:00-昨天23:59，但是不推荐哦
     *
     * @param pastDays   过去的天数
     * @param futureDays 未来的天数
     * @return 时间范围的数组，包含开始时间和结束时间
     */
    public static LocalDateTime[] getDateRange(int pastDays, int futureDays) {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();

        // 计算过去X天的的开始时间（00:00:00）
        LocalDateTime startOfDay = currentDate.minusDays(pastDays).atStartOfDay();

        // 计算未来Y天的结束时间（23:59:59.999999999）
        LocalDateTime endOfDay = currentDate.plusDays(futureDays).atTime(LocalTime.MAX);

        // 返回时间范围：过去X天的开始时间到未来Y天的结束时间
        return new LocalDateTime[]{startOfDay, endOfDay};
    }


    /**
     * 获取当前这一周的时间范围（从周一 00:00:00 到周日 23:59:59）
     *
     * @return 时间范围的数组，包含开始时间和结束时间
     */
    public static LocalDateTime[] getCurrentWeekRange() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();

        // 获取当前星期几（1 = Monday, 7 = Sunday）
        int dayOfWeek = currentDate.getDayOfWeek().getValue();

        // 计算本周的周一的开始时间（00:00:00）
        LocalDateTime startOfWeekTime = currentDate.minusDays(dayOfWeek - 1).atStartOfDay();

        // 计算本周的周日的结束时间（23:59:59.999999999）
        LocalDateTime endOfWeekTime = currentDate.plusDays(7 - dayOfWeek).atTime(LocalTime.MAX);

        // 返回时间范围：本周的开始时间到本周的结束时间
        return new LocalDateTime[] { startOfWeekTime, endOfWeekTime };
    }


    /**
     * 获取当前这一周每一天的时间范围（从周一到周日的每一天，包含 14 个时间点：每天的 00:00:00 和 23:59:59）
     * weekRange[2 * i] 存储每天的开始时间（00:00:00）
     * weekRange[2 * i + 1] 存储每天的结束时间（23:59:59.999999999）
     *
     * @return 时间范围的数组，包含每天的开始时间和结束时间，共14个时间点
     */
    public static LocalDateTime[] getCurrentWeekRangeOfEachDay() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();

        // 获取当前星期几（1 = Monday, 7 = Sunday）
        int dayOfWeek = currentDate.getDayOfWeek().getValue();

        // 计算本周的周一
        LocalDate startOfWeek = currentDate.minusDays(dayOfWeek - 1);

        // 创建一个长度为 14 的数组（每天的开始时间和结束时间）
        LocalDateTime[] weekRange = new LocalDateTime[14];

        // 遍历一周的每一天，填充数组
        for (int i = 0; i < 7; i++) {
            LocalDate currentDay = startOfWeek.plusDays(i);

            // 每天的开始时间（00:00:00）
            weekRange[2 * i] = currentDay.atStartOfDay();

            // 每天的结束时间（23:59:59.999999999）
            weekRange[2 * i + 1] = currentDay.atTime(LocalTime.MAX);
        }

        return weekRange;
    }

    /**
     * 获取 "周一" 到 "周日" 的中文表示
     * @param date 星期几 (0=周一, 6=周日)
     * @return 中文星期
     */
    public static String getChineseDayOfWeek(int date) {
        String[] days = {"周一", "周二", "周三", "周四", "周五", "周六", "周日"};
        return date >= 0 && date <= 6 ? days[date] : "未知";
    }

    /**
     * 获取当前这个月的时间范围（从本月的 1 号 00:00:00 到下月的 1 号 00:00:00 前一秒）
     *
     * @return 时间范围的数组，包含开始时间和结束时间
     */
    public static LocalDateTime[] getCurrentMonthRange() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();

        // 获取本月一号的开始时间（00:00:00）
        LocalDateTime startOfMonthTime = currentDate.withDayOfMonth(1).atStartOfDay();

        // 获取本月的结束时间（下个月的 1 号 00:00:00 前一秒，即本月的最后一秒）
        LocalDateTime endOfMonthTime = currentDate.plusMonths(1).withDayOfMonth(1).atStartOfDay().minusSeconds(1);

        // 返回时间范围：本月的开始时间到本月的结束时间
        return new LocalDateTime[] { startOfMonthTime, endOfMonthTime };
    }

    /**
     * 获取当前这一周每一天的日期（从周一到周日）
     * 返回一个长度为7的数组，每个元素是当天的日期，形式为"yyyyMMdd"
     *
     * @return 包含每天日期的数组
     */
    public static List<String> getCurrentWeekRangeOfEachDayList() {
        // 获取当前日期
        LocalDate currentDate = LocalDate.now();

        // 获取当前星期几
        DayOfWeek dayOfWeek = currentDate.getDayOfWeek();

        // 计算本周的周一
        LocalDate startOfWeek = currentDate.minusDays(dayOfWeek.getValue() - 1);

        // 创建一个长度为7的数组（每天的日期）
        List<String> weekRange = new ArrayList<>();
        // 遍历一周的每一天，填充数组
        for (int i = 0; i < 7; i++) {
            LocalDate currentDay = startOfWeek.plusDays(i);

            // 将日期格式化为目标字符串形式并转换为int类型
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd");
            String formattedDate = currentDay.format(formatter);
            weekRange.add(formattedDate);
        }

        return weekRange;
    }

    public static int getWeekOfYear(LocalDate date) {
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return date.get(weekFields.weekOfYear());
    }
    public static int getWeekOfYear() {
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return LocalDate.now().get(weekFields.weekOfYear());
    }

    public static int getMonthOfYear() {
        WeekFields weekFields = WeekFields.of(Locale.getDefault());
        return LocalDate.now().get(weekFields.weekOfYear());
    }

    public static String getCurrentMonth() {
        long l = System.currentTimeMillis();
        //new日期对象
        Date date = new Date(l);
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyyMM");
        return dateFormat.format(date);
    }
}

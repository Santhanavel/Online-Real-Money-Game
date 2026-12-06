package d2.a.a;

import com.xiaomi.mipush.sdk.Constants;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.Locale;
import java.util.StringTokenizer;
import java.util.TimeZone;
import java.util.TreeMap;

/* JADX INFO: compiled from: ConvertDate.java */
/* JADX INFO: loaded from: classes4.dex */
public class g {
    static TreeMap<String, Integer> a = new TreeMap<>(new a());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static TreeMap<String, Integer> f5588b = new TreeMap<>(new a());
    private static HashSet<String> c = new HashSet<>();
    static TreeMap<String, TimeZone> d = new TreeMap<>();

    /* JADX INFO: compiled from: ConvertDate.java */
    public static class a implements Comparator<String> {
        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            return str.compareToIgnoreCase(str2);
        }
    }

    static {
        c.add("MEZ");
        c.add("Uhr");
        c.add("h");
        c.add("pm");
        c.add("PM");
        c.add("AM");
        c.add("o'clock");
        for (String str : TimeZone.getAvailableIDs()) {
            d.put(str, TimeZone.getTimeZone(str));
        }
        for (Locale locale : DateFormatSymbols.getAvailableLocales()) {
            if (!"ja".equals(locale.getLanguage()) && !"ko".equals(locale.getLanguage()) && !"zh".equals(locale.getLanguage())) {
                DateFormatSymbols dateFormatSymbols = DateFormatSymbols.getInstance(locale);
                String[] months = dateFormatSymbols.getMonths();
                for (int i = 0; i < months.length; i++) {
                    if (months[i].length() != 0) {
                        d(a, months[i], Integer.valueOf(i));
                    }
                }
                String[] shortMonths = dateFormatSymbols.getShortMonths();
                for (int i2 = 0; i2 < shortMonths.length; i2++) {
                    String str2 = shortMonths[i2];
                    if (str2.length() != 0 && !Character.isDigit(str2.charAt(str2.length() - 1))) {
                        d(a, shortMonths[i2], Integer.valueOf(i2));
                        d(a, shortMonths[i2].replace(".", ""), Integer.valueOf(i2));
                    }
                }
                String[] weekdays = dateFormatSymbols.getWeekdays();
                for (int i3 = 0; i3 < weekdays.length; i3++) {
                    String str3 = weekdays[i3];
                    if (str3.length() != 0) {
                        d(f5588b, str3, Integer.valueOf(i3));
                        d(f5588b, str3.replace(".", ""), Integer.valueOf(i3));
                    }
                }
                String[] shortWeekdays = dateFormatSymbols.getShortWeekdays();
                for (int i4 = 0; i4 < shortWeekdays.length; i4++) {
                    String str4 = shortWeekdays[i4];
                    if (str4.length() != 0) {
                        d(f5588b, str4, Integer.valueOf(i4));
                        d(f5588b, str4.replace(".", ""), Integer.valueOf(i4));
                    }
                }
            }
        }
    }

    private static Date a(StringTokenizer stringTokenizer, Calendar calendar, String str) {
        if (str == null) {
            if (!stringTokenizer.hasMoreTokens()) {
                return calendar.getTime();
            }
            str = stringTokenizer.nextToken();
        }
        return b(stringTokenizer, calendar, str);
    }

    private static Date b(StringTokenizer stringTokenizer, Calendar calendar, String str) {
        calendar.set(11, Integer.parseInt(str));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strJ = j(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strJ == null) {
            return calendar.getTime();
        }
        calendar.set(12, Integer.parseInt(strJ));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strJ2 = j(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strJ2 == null) {
            return calendar.getTime();
        }
        calendar.set(13, Integer.parseInt(strJ2));
        if (!stringTokenizer.hasMoreTokens()) {
            return calendar.getTime();
        }
        String strJ3 = j(stringTokenizer, stringTokenizer.nextToken(), calendar);
        if (strJ3 == null) {
            return calendar.getTime();
        }
        String strJ4 = j(stringTokenizer, strJ3, calendar);
        if (strJ4.length() == 4 && Character.isDigit(strJ4.charAt(0))) {
            calendar.set(1, h(strJ4));
        }
        return calendar.getTime();
    }

    public static Date c(Object obj) {
        if (obj == null) {
            return null;
        }
        if (obj instanceof Date) {
            return (Date) obj;
        }
        if (obj instanceof Number) {
            return new Date(((Number) obj).longValue());
        }
        if (!(obj instanceof String)) {
            throw new RuntimeException("Primitive: Can not convert " + obj.getClass().getName() + " to int");
        }
        StringTokenizer stringTokenizer = new StringTokenizer((String) obj, " -/:,.+");
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (strNextToken.length() == 4 && Character.isDigit(strNextToken.charAt(0))) {
            return g(stringTokenizer, strNextToken);
        }
        if (f5588b.containsKey(strNextToken)) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            strNextToken = stringTokenizer.nextToken();
        }
        if (a.containsKey(strNextToken)) {
            return f(stringTokenizer, strNextToken);
        }
        if (Character.isDigit(strNextToken.charAt(0))) {
            return e(stringTokenizer, strNextToken);
        }
        return null;
    }

    private static void d(TreeMap<String, Integer> treeMap, String str, Integer num) {
        treeMap.put(str, num);
        treeMap.put(str.replace("é", "e").replace("û", "u"), num);
    }

    private static Date e(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 0, 0, 0, 0);
        gregorianCalendar.set(5, Integer.parseInt(str));
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendar.set(2, i(stringTokenizer.nextToken()).intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendar.set(1, h(stringTokenizer.nextToken()));
        return a(stringTokenizer, gregorianCalendar, null);
    }

    private static Date f(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 0, 0, 0, 0);
        Integer num = a.get(str);
        if (num == null) {
            throw new NullPointerException("can not parse " + str + " as month");
        }
        gregorianCalendar.set(2, num.intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        gregorianCalendar.set(5, Integer.parseInt(stringTokenizer.nextToken()));
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String strNextToken = stringTokenizer.nextToken();
        if (Character.isLetter(strNextToken.charAt(0))) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            strNextToken = stringTokenizer.nextToken();
        }
        if (strNextToken.length() == 4) {
            gregorianCalendar.set(1, h(strNextToken));
        } else if (strNextToken.length() == 2) {
            return b(stringTokenizer, gregorianCalendar, strNextToken);
        }
        return a(stringTokenizer, gregorianCalendar, null);
    }

    private static Date g(StringTokenizer stringTokenizer, String str) {
        GregorianCalendar gregorianCalendar = new GregorianCalendar(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, 0, 0, 0, 0, 0);
        gregorianCalendar.setTimeInMillis(0L);
        gregorianCalendar.set(1, Integer.parseInt(str));
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendar.getTime();
        }
        gregorianCalendar.set(2, i(stringTokenizer.nextToken()).intValue());
        if (!stringTokenizer.hasMoreTokens()) {
            return gregorianCalendar.getTime();
        }
        String strNextToken = stringTokenizer.nextToken();
        if (!Character.isDigit(strNextToken.charAt(0))) {
            return gregorianCalendar.getTime();
        }
        if (strNextToken.length() == 5 && strNextToken.charAt(2) == 'T') {
            gregorianCalendar.set(5, Integer.parseInt(strNextToken.substring(0, 2)));
            return a(stringTokenizer, gregorianCalendar, strNextToken.substring(3));
        }
        gregorianCalendar.set(5, Integer.parseInt(strNextToken));
        return a(stringTokenizer, gregorianCalendar, null);
    }

    private static int h(String str) {
        int i = Integer.parseInt(str);
        if (i < 100) {
            return i > 23 ? i + Constants.ASSEMBLE_PUSH_RETRY_INTERVAL : i + 1900;
        }
        return i;
    }

    private static Integer i(String str) {
        if (Character.isDigit(str.charAt(0))) {
            return Integer.valueOf(Integer.parseInt(str) - 1);
        }
        Integer num = a.get(str);
        if (num != null) {
            return Integer.valueOf(num.intValue());
        }
        throw new NullPointerException("can not parse " + str + " as month");
    }

    private static String j(StringTokenizer stringTokenizer, String str, Calendar calendar) {
        while (true) {
            TimeZone timeZone = d.get(str);
            if (timeZone != null) {
                calendar.setTimeZone(timeZone);
                if (!stringTokenizer.hasMoreTokens()) {
                    return null;
                }
                str = stringTokenizer.nextToken();
            } else {
                if (!c.contains(str)) {
                    return str;
                }
                if (str.equalsIgnoreCase("pm")) {
                    calendar.add(9, 1);
                }
                if (str.equalsIgnoreCase("am")) {
                    calendar.add(9, 0);
                }
                if (!stringTokenizer.hasMoreTokens()) {
                    return null;
                }
                str = stringTokenizer.nextToken();
            }
        }
    }
}

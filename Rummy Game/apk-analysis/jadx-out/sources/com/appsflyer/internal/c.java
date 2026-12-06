package com.appsflyer.internal;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.hardware.SensorManager;
import android.os.Build;
import android.os.Process;
import android.os.SystemClock;
import android.text.AndroidCharacter;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    private static int AFInAppEventParameterName = 0;
    private static char[] AFInAppEventType = {'0', 'b', 'a', 'e', '5', '9', 'd', '3', '4', 'f', '1', '2', 'n', 'r', 'o', 'i', '.', 't', 'U', '\\', 'j', 'v', 'm', 'p', '/', 'c', 'h', '6', '7', '8', ':', ';', '<', '=', '>', '?'};
    private static char AFKeystoreWrapper = 6;
    private static long valueOf = -1559339261478190361L;
    private static int values = 1;

    static String AFInAppEventParameterName(Context context, long j) {
        String strIntern;
        StringBuilder sb = new StringBuilder();
        StringBuilder sb2 = new StringBuilder();
        StringBuilder sb3 = new StringBuilder();
        if (!(values(values("슆ﺼ뫩瘊㉜\uef87ꮽ枺⌻\udf5f颙哅ძ찾衮䖒ǎ㵌契땭皯㋛\uee19ꩌ晰⎤\udffc鬽坊ႈ첰裫䐢@", (ViewConfiguration.getJumpTapTimeout() >> 16) + 15413).intern()))) {
            strIntern = valueOf(Color.green(0) + 1, (byte) (MotionEvent.axisFromString("") + 99), "\u0092").intern();
            int i = values + 49;
            AFInAppEventParameterName = i % 128;
            int i2 = i % 2;
        } else {
            int i3 = values + 59;
            AFInAppEventParameterName = i3 % 128;
            strIntern = (i3 % 2 != 0 ? '\b' : 'P') != '\b' ? values("싖", 49783 - (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1))).intern() : values("싖", 49783 % (ExpandableListView.getPackedPositionForGroup(1) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(1) == 0L ? 0 : -1))).intern();
        }
        sb2.append(strIntern);
        sb.append(AFInAppEventParameterName(context, sb2));
        try {
            sb.append(new SimpleDateFormat(values("슞\u20c9ذ斛䮖ꤙ負\uf2ab퀻㞌ᗞ笒庻볡ꉈ膍\ue7e4앺", 57944 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern(), Locale.US).format(new Date(context.getPackageManager().getPackageInfo(context.getPackageName(), 0).firstInstallTime)));
            sb.append(j);
            AFInAppEventType(sb3);
            return AFKeystoreWrapper(valueOf(valueOf(AFInAppEventType(sb.toString()), sb2.toString(), 17), sb3.toString(), 27), Long.valueOf(j));
        } catch (PackageManager.NameNotFoundException unused) {
            return valueOf((ViewConfiguration.getKeyRepeatTimeout() >> 16) + 32, (byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 23), "\u0002\u0003\u0002\u0004\u0003\u0004\u0001\u0005\u0000\u000b\u0001\n\u0003\u0002\u0001\u000b\t\n\t\u0002\t\u0002\u0006\u0002\u000b\u0000\u000b\n\u0006\u0005HH").intern();
        }
    }

    private static void AFInAppEventType(StringBuilder sb) {
        String strIntern;
        String strValueOf;
        sb.append(((values(values("슆ᖀ沑䞎麬\uf1a3좵⏶竀䷅꒓ￆ훪⧦í嬅눅蔇\udc08㜭\u0e3d愻롆鍍\uea4d", 55049 - (TypedValue.complexToFloat(0) > 0.0f ? 1 : (TypedValue.complexToFloat(0) == 0.0f ? 0 : -1))).intern()) ? '.' : '\t') != '\t' ? values("싖", 49782 - TextUtils.lastIndexOf("", '0')) : valueOf(TextUtils.indexOf("", "") + 1, (byte) ((ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 97), "\u0092")).intern());
        if (!(!values(values("슆ﺠ뫑目㈬\uee43ꩵ柖⏇\udff7鬏址፼첓被䓥Y㰍\uf860떂熠ⷕ\ue913", (ViewConfiguration.getZoomControlsTimeout() > 0L ? 1 : (ViewConfiguration.getZoomControlsTimeout() == 0L ? 0 : -1)) + 15400).intern()))) {
            int i = AFInAppEventParameterName + 123;
            values = i % 128;
            int i2 = i % 2;
            strIntern = values("싖", 49783 - (ViewConfiguration.getScrollBarSize() >> 8)).intern();
        } else {
            strIntern = valueOf(1 - (ViewConfiguration.getTouchSlop() >> 8), (byte) (98 - (ViewConfiguration.getFadingEdgeLength() >> 16)), "\u0092").intern();
            int i3 = AFInAppEventParameterName + 89;
            values = i3 % 128;
            int i4 = i3 % 2;
        }
        sb.append(strIntern);
        sb.append((values(values("슆㇐\u2431ᢞ\u0fecȳ皕斦塀䲵䎳뙵ꪸ餛豗肳\uf723\uea6f\uded6촗", 62297 - (ViewConfiguration.getKeyRepeatTimeout() >> 16)).intern()) ? values("싖", 49782 - ((byte) KeyEvent.getModifierMetaStateMask())) : valueOf(1 - (TypedValue.complexToFraction(0, 0.0f, 0.0f) > 0.0f ? 1 : (TypedValue.complexToFraction(0, 0.0f, 0.0f) == 0.0f ? 0 : -1)), (byte) (KeyEvent.getDeadChar(0, 0) + 98), "\u0092")).intern());
        if (values(valueOf(Process.getGidForName("") + 16, (byte) (MotionEvent.axisFromString("") + 119), "\u0000\u000e\u0007\f\u000f\u0010\n\f\u000f\u0000\f\u0011\u0013\fß").intern())) {
            int i5 = AFInAppEventParameterName + 89;
            values = i5 % 128;
            strValueOf = values("싖", i5 % 2 == 0 ? 49783 / (ViewConfiguration.getMinimumFlingVelocity() - 64) : 49783 - (ViewConfiguration.getMinimumFlingVelocity() >> 16));
        } else {
            strValueOf = valueOf(1 - (ViewConfiguration.getScrollDefaultDelay() >> 16), (byte) (98 - (ViewConfiguration.getDoubleTapTimeout() >> 16)), "\u0092");
        }
        sb.append(strValueOf.intern());
    }

    private static String AFKeystoreWrapper(String str, Long l) {
        if (str != null && l != null) {
            int i = values + 89;
            AFInAppEventParameterName = i % 128;
            if ((i % 2 != 0 ? '\\' : '?') == '\\' ? str.length() == 51 : str.length() == 32) {
                StringBuilder sb = new StringBuilder(str);
                String string = l.toString();
                int i2 = 0;
                int numericValue = 0;
                while (true) {
                    if (i2 >= string.length()) {
                        break;
                    }
                    numericValue += Character.getNumericValue(string.charAt(i2));
                    i2++;
                }
                String hexString = Integer.toHexString(numericValue);
                sb.replace(7, hexString.length() + 7, hexString);
                long numericValue2 = 0;
                int i3 = 0;
                while (i3 < sb.length()) {
                    int i4 = AFInAppEventParameterName + 119;
                    values = i4 % 128;
                    int i5 = i4 % 2;
                    numericValue2 += (long) Character.getNumericValue(sb.charAt(i3));
                    i3++;
                    int i6 = AFInAppEventParameterName + 77;
                    values = i6 % 128;
                    int i7 = i6 % 2;
                }
                while (true) {
                    if (numericValue2 <= 100) {
                        break;
                    }
                    numericValue2 %= 100;
                }
                sb.insert(23, (int) numericValue2);
                if (numericValue2 < 10) {
                    sb.insert(23, valueOf(-(ExpandableListView.getPackedPositionForChild(0, 0) > 0L ? 1 : (ExpandableListView.getPackedPositionForChild(0, 0) == 0L ? 0 : -1)), (byte) (TextUtils.getTrimmedLength("") + 98), "\u0092").intern());
                }
                return sb.toString();
            }
        }
        return valueOf(32 - TextUtils.indexOf("", "", 0), (byte) (22 - TextUtils.indexOf((CharSequence) "", '0', 0, 0)), "\u0002\u0003\u0002\u0004\u0003\u0004\u0001\u0005\u0000\u000b\u0001\n\u0003\u0002\u0001\u000b\t\n\t\u0002\t\u0002\u0006\u0002\u000b\u0000\u000b\n\u0006\u0005HH").intern();
    }

    private static String valueOf(String str, String str2, int i) {
        StringBuilder sb = new StringBuilder(str);
        sb.setCharAt(i, valueOf(str2).charAt(0));
        String string = sb.toString();
        int i2 = AFInAppEventParameterName + 23;
        values = i2 % 128;
        if (!(i2 % 2 == 0)) {
            return string;
        }
        Object[] objArr = null;
        int length = objArr.length;
        return string;
    }

    private static boolean values(String str) {
        boolean z;
        int i = AFInAppEventParameterName + 79;
        values = i % 128;
        try {
            if ((i % 2 == 0 ? '2' : (char) 22) != '2') {
                Class.forName(str);
                z = true;
            } else {
                Class.forName(str);
                z = false;
            }
            int i2 = AFInAppEventParameterName + 109;
            values = i2 % 128;
            if (!(i2 % 2 == 0)) {
                return z;
            }
            Object obj = null;
            super.hashCode();
            return z;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static String valueOf(String str) {
        int i = AFInAppEventParameterName + 37;
        values = i % 128;
        int i2 = i % 2;
        String string = Integer.toString(Integer.parseInt(str, 2), 16);
        int i3 = AFInAppEventParameterName + 9;
        values = i3 % 128;
        if ((i3 % 2 == 0 ? '?' : (char) 1) != '?') {
            return string;
        }
        Object[] objArr = null;
        int length = objArr.length;
        return string;
    }

    private static String values(String str, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (Cdo.values) {
            Cdo.valueOf = i;
            char[] cArr2 = new char[cArr.length];
            Cdo.AFKeystoreWrapper = 0;
            while (Cdo.AFKeystoreWrapper < cArr.length) {
                cArr2[Cdo.AFKeystoreWrapper] = (char) (((long) (cArr[Cdo.AFKeystoreWrapper] ^ (Cdo.AFKeystoreWrapper * Cdo.valueOf))) ^ valueOf);
                Cdo.AFKeystoreWrapper++;
            }
            str2 = new String(cArr2);
        }
        return str2;
    }

    private static String valueOf(int i, byte b2, String str) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (dt.AFLogger) {
            char[] cArr2 = AFInAppEventType;
            char c = AFKeystoreWrapper;
            char[] cArr3 = new char[i];
            if (i % 2 != 0) {
                i--;
                cArr3[i] = (char) (cArr[i] - b2);
            }
            if (i > 1) {
                dt.AFKeystoreWrapper = 0;
                while (dt.AFKeystoreWrapper < i) {
                    dt.valueOf = cArr[dt.AFKeystoreWrapper];
                    dt.values = cArr[dt.AFKeystoreWrapper + 1];
                    if (dt.valueOf == dt.values) {
                        cArr3[dt.AFKeystoreWrapper] = (char) (dt.valueOf - b2);
                        cArr3[dt.AFKeystoreWrapper + 1] = (char) (dt.values - b2);
                    } else {
                        dt.AFInAppEventParameterName = dt.valueOf / c;
                        dt.afDebugLog = dt.valueOf % c;
                        dt.AFInAppEventType = dt.values / c;
                        dt.afErrorLog = dt.values % c;
                        if (dt.afDebugLog == dt.afErrorLog) {
                            dt.AFInAppEventParameterName = ((dt.AFInAppEventParameterName + c) - 1) % c;
                            dt.AFInAppEventType = ((dt.AFInAppEventType + c) - 1) % c;
                            int i2 = (dt.AFInAppEventParameterName * c) + dt.afDebugLog;
                            int i3 = (dt.AFInAppEventType * c) + dt.afErrorLog;
                            cArr3[dt.AFKeystoreWrapper] = cArr2[i2];
                            cArr3[dt.AFKeystoreWrapper + 1] = cArr2[i3];
                        } else if (dt.AFInAppEventParameterName == dt.AFInAppEventType) {
                            dt.afDebugLog = ((dt.afDebugLog + c) - 1) % c;
                            dt.afErrorLog = ((dt.afErrorLog + c) - 1) % c;
                            int i4 = (dt.AFInAppEventParameterName * c) + dt.afDebugLog;
                            int i5 = (dt.AFInAppEventType * c) + dt.afErrorLog;
                            cArr3[dt.AFKeystoreWrapper] = cArr2[i4];
                            cArr3[dt.AFKeystoreWrapper + 1] = cArr2[i5];
                        } else {
                            int i6 = (dt.AFInAppEventParameterName * c) + dt.afErrorLog;
                            int i7 = (dt.AFInAppEventType * c) + dt.afDebugLog;
                            cArr3[dt.AFKeystoreWrapper] = cArr2[i6];
                            cArr3[dt.AFKeystoreWrapper + 1] = cArr2[i7];
                        }
                    }
                    dt.AFKeystoreWrapper += 2;
                }
            }
            str2 = new String(cArr3);
        }
        return str2;
    }

    private static String AFInAppEventType(String str) {
        String strValues;
        int i = values + 71;
        AFInAppEventParameterName = i % 128;
        if ((i % 2 != 0 ? 'S' : (char) 23) != 23) {
            strValues = ai.values(ai.AFInAppEventParameterName(str));
            int i2 = 73 / 0;
        } else {
            strValues = ai.values(ai.AFInAppEventParameterName(str));
        }
        int i3 = AFInAppEventParameterName + 29;
        values = i3 % 128;
        int i4 = i3 % 2;
        return strValues;
    }

    public static class a extends HashMap<String, Object> {
        private static int AFLogger = 1;
        private static int afInfoLog;
        private final Map<String, Object> valueOf;
        private final Context values;
        private static int[] AFInAppEventParameterName = {424509572, 1705142840, 944418898, -402665775, 711886960, -2052444397, 445039097, 1915926444, 422695806, -1575753629, -528492330, -2039170913, -1202947520, 1170301191, 1535480581, -1749909122, -537146064, -86781493};
        private static char AFKeystoreWrapper = 63017;
        private static char afDebugLog = 3732;
        private static char AFInAppEventType = 57566;
        private static char afRDLog = 30047;

        public a(Map<String, Object> map, Context context) {
            this.valueOf = map;
            this.values = context;
            put(valueOf(), AFInAppEventParameterName());
        }

        /* JADX WARN: Code duplicated, block: B:29:0x022c  */
        private String AFInAppEventParameterName() {
            String string;
            int i;
            try {
                String string2 = this.valueOf.get(values(new int[]{-1301195858, 806191344, -50603684, -1767749451, -289780950, 90798265}, 11 - TextUtils.indexOf((CharSequence) "", '0')).intern()).toString();
                String string3 = this.valueOf.get(AFKeystoreWrapper("\uea54\udea6\ue17a\ue2bf䴹睩⃒莹꺈ⶄ⭓㠋剜\u08ce\uddfd⎻", TextUtils.lastIndexOf("", '0', 0) + 16).intern()).toString();
                String strReplaceAll = values(new int[]{-1362416027, -1651769697, -1075102988, -1964431344}, ExpandableListView.getPackedPositionChild(0L) + 6).intern().replaceAll(AFKeystoreWrapper("თ\uf3c5ዔ䔬䳽敄", Color.rgb(0, 0, 0) + 16777221).intern(), "");
                StringBuilder sb = new StringBuilder();
                sb.append(string2);
                sb.append(string3);
                sb.append(strReplaceAll);
                String strAFInAppEventParameterName = ai.AFInAppEventParameterName(sb.toString());
                StringBuilder sb2 = new StringBuilder();
                sb2.append("");
                sb2.append(strAFInAppEventParameterName.substring(0, 16));
                string = sb2.toString();
                int i2 = afInfoLog + 71;
                AFLogger = i2 % 128;
                int i3 = i2 % 2;
            } catch (Exception e2) {
                StringBuilder sb3 = new StringBuilder();
                sb3.append(values(new int[]{2114632125, -733521159, -784516398, 915519892, -1390833295, -201243738, -1721546100, 1415969992, 393371851, 1632518280, 206827880, -854231784, 2104272404, 172513272, -870691228, -1848751768, -408138306, 1745211273, -867568077, -1465758795, -2095047902, -1417607040}, (Process.myTid() >> 22) + 44).intern());
                sb3.append(e2);
                AFLogger.afRDLog(sb3.toString());
                StringBuilder sb4 = new StringBuilder();
                sb4.append("");
                sb4.append(values(new int[]{1208914693, -461250336, -768235526, 1242179958, -320542663, -1069348444, 323349564, -957891756, -589513068, 219949033}, 18 - (ViewConfiguration.getTouchSlop() >> 8)).intern());
                string = sb4.toString();
            }
            String str = string;
            try {
                Intent intentRegisterReceiver = this.values.registerReceiver(null, new IntentFilter(values(new int[]{-524017364, 587901915, -929093434, 167226150, -1630724706, 1840334064, 186335417, 126750502, 1972668936, -787949178, -1840276846, 1266703206, 1666354993, -226826899, -1387907594, 216157779, -66570099, 1814223516, 1148322679, -1349939085}, 37 - Gravity.getAbsoluteGravity(0, 0)).intern()));
                int intExtra = -2700;
                if (intentRegisterReceiver != null) {
                    int i4 = AFLogger + 41;
                    afInfoLog = i4 % 128;
                    int i5 = i4 % 2;
                    intExtra = intentRegisterReceiver.getIntExtra(AFKeystoreWrapper("飞\ud902叙䷖맻⍱剜\u08ce彈霍\uddfd⎻", KeyEvent.keyCodeFromString("") + 11).intern(), -2700);
                }
                String str2 = this.values.getApplicationInfo().nativeLibraryDir;
                if (str2 == null) {
                    i = 0;
                } else {
                    int i6 = AFLogger + 41;
                    afInfoLog = i6 % 128;
                    if (i6 % 2 == 0) {
                        if (!str2.contains(AFKeystoreWrapper("緆Ẕ蝻髓", (Process.myTid() >> 22) + 3).intern())) {
                            i = 0;
                        } else {
                            int i7 = AFLogger + 19;
                            afInfoLog = i7 % 128;
                            int i8 = i7 % 2;
                            i = 1;
                        }
                    } else if (str2.contains(AFKeystoreWrapper("緆Ẕ蝻髓", (Process.myTid() - 84) + 4).intern())) {
                        int i9 = AFLogger + 19;
                        afInfoLog = i9 % 128;
                        int i10 = i9 % 2;
                        i = 1;
                    } else {
                        i = 0;
                    }
                }
                int size = ((SensorManager) this.values.getSystemService(values(new int[]{-2089940436, -830292798, -1864236591, 1985788398}, 6 - Color.green(0)).intern())).getSensorList(-1).size();
                StringBuilder sb5 = new StringBuilder();
                sb5.append(AFKeystoreWrapper("\ue086笸", 1 - Color.blue(0)).intern());
                sb5.append(intExtra);
                sb5.append(AFKeystoreWrapper("ྰ葎", 3 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern());
                sb5.append(i);
                sb5.append(AFKeystoreWrapper("鮂휩", 2 - (ViewConfiguration.getEdgeSlop() >> 16)).intern());
                sb5.append(size);
                sb5.append(values(new int[]{2137340864, 1331085909}, 2 - View.resolveSize(0, 0)).intern());
                sb5.append(this.valueOf.size());
                String string4 = sb5.toString();
                StringBuilder sb6 = new StringBuilder();
                sb6.append(str);
                sb6.append(e.AFInAppEventType(string4));
                return sb6.toString();
            } catch (Exception e3) {
                StringBuilder sb7 = new StringBuilder();
                sb7.append(values(new int[]{2114632125, -733521159, -784516398, 915519892, -1390833295, -201243738, -1721546100, 1415969992, 393371851, 1632518280, 206827880, -854231784, 2104272404, 172513272, -870691228, -1848751768, -408138306, 1745211273, -867568077, -1465758795, -2095047902, -1417607040}, ((byte) KeyEvent.getModifierMetaStateMask()) + 45).intern());
                sb7.append(e3);
                AFLogger.afRDLog(sb7.toString());
                StringBuilder sb8 = new StringBuilder();
                sb8.append(str);
                sb8.append(values(new int[]{-1807038130, 240135411, 481667839, -68153708, -1047117597, -1607793825, 509232359, 1644997944}, Process.getGidForName("") + 17).intern());
                return sb8.toString();
            }
        }

        /* JADX WARN: Code duplicated, block: B:27:0x007b A[PHI: r7
  0x007b: PHI (r7v8 int) = (r7v6 int), (r7v11 int) binds: [B:25:0x0078, B:21:0x006c] A[DONT_GENERATE, DONT_INLINE]] */
        private static StringBuilder AFInAppEventType(String... strArr) throws Exception {
            int iCharAt;
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < 3; i++) {
                int i2 = afInfoLog + 43;
                AFLogger = i2 % 128;
                int i3 = i2 % 2;
                arrayList.add(Integer.valueOf(strArr[i].length()));
            }
            Collections.sort(arrayList);
            int iIntValue = ((Integer) arrayList.get(0)).intValue();
            StringBuilder sb = new StringBuilder();
            int i4 = AFLogger + 81;
            afInfoLog = i4 % 128;
            int i5 = i4 % 2;
            int i6 = 0;
            while (true) {
                if ((i6 < iIntValue ? '@' : '(') != '@') {
                    return sb;
                }
                Integer numValueOf = null;
                for (int i7 = 0; i7 < 3; i7++) {
                    int i8 = afInfoLog + 121;
                    AFLogger = i8 % 128;
                    if ((i8 % 2 == 0 ? '\b' : (char) 27) != '\b') {
                        iCharAt = strArr[i7].charAt(i6);
                        if (numValueOf != null) {
                            iCharAt ^= numValueOf.intValue();
                        }
                    } else {
                        iCharAt = strArr[i7].charAt(i6);
                        int i9 = 14 / 0;
                        if (numValueOf != null) {
                            iCharAt ^= numValueOf.intValue();
                        }
                    }
                    numValueOf = Integer.valueOf(iCharAt);
                }
                sb.append(Integer.toHexString(numValueOf.intValue()));
                i6++;
            }
        }

        private static String AFKeystoreWrapper(String str, int i) {
            String str2;
            Object charArray = str;
            if (str != null) {
                charArray = str.toCharArray();
            }
            char[] cArr = (char[]) charArray;
            synchronized (dr.valueOf) {
                char[] cArr2 = new char[cArr.length];
                dr.AFKeystoreWrapper = 0;
                char[] cArr3 = new char[2];
                while (dr.AFKeystoreWrapper < cArr.length) {
                    cArr3[0] = cArr[dr.AFKeystoreWrapper];
                    cArr3[1] = cArr[dr.AFKeystoreWrapper + 1];
                    int i2 = 58224;
                    for (int i3 = 0; i3 < 16; i3++) {
                        cArr3[1] = (char) (cArr3[1] - (((cArr3[0] + i2) ^ ((cArr3[0] << 4) + afRDLog)) ^ ((cArr3[0] >>> 5) + afDebugLog)));
                        cArr3[0] = (char) (cArr3[0] - (((cArr3[1] + i2) ^ ((cArr3[1] << 4) + AFKeystoreWrapper)) ^ ((cArr3[1] >>> 5) + AFInAppEventType)));
                        i2 -= 40503;
                    }
                    cArr2[dr.AFKeystoreWrapper] = cArr3[0];
                    cArr2[dr.AFKeystoreWrapper + 1] = cArr3[1];
                    dr.AFKeystoreWrapper += 2;
                }
                str2 = new String(cArr2, 0, i);
            }
            return str2;
        }

        private String valueOf() {
            int i = afInfoLog + 17;
            AFLogger = i % 128;
            int i2 = i % 2;
            try {
                String string = Integer.toString(Build.VERSION.SDK_INT);
                String string2 = this.valueOf.get(values(new int[]{-1301195858, 806191344, -50603684, -1767749451, -289780950, 90798265}, (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1)) + 11).intern()).toString();
                String string3 = this.valueOf.get(values(new int[]{-945489593, -413737504, -511998179, 1257307535}, (ViewConfiguration.getMinimumFlingVelocity() >> 16) + 5).intern()).toString();
                if (string3 == null) {
                    int i3 = AFLogger + 19;
                    afInfoLog = i3 % 128;
                    string3 = ((i3 % 2 != 0 ? (char) 27 : '1') != 27 ? values(new int[]{-763885992, -1682403384, 1547480042, -1318870723}, 7 - TextUtils.lastIndexOf("", '0', 0, 0)) : values(new int[]{-763885992, -1682403384, 1547480042, -1318870723}, 50 >> TextUtils.lastIndexOf("", 'c', 0, 0))).intern();
                }
                StringBuilder sb = new StringBuilder(string2);
                sb.reverse();
                StringBuilder sbAFInAppEventType = AFInAppEventType(string, string3, sb.toString());
                int length = sbAFInAppEventType.length();
                if (length > 4) {
                    int i4 = AFLogger + 121;
                    afInfoLog = i4 % 128;
                    int i5 = i4 % 2;
                    sbAFInAppEventType.delete(4, length);
                } else {
                    while (length < 4) {
                        length++;
                        sbAFInAppEventType.append('1');
                    }
                }
                sbAFInAppEventType.insert(0, values(new int[]{-756319567, 2000606212}, '3' - AndroidCharacter.getMirror('0')).intern());
                return sbAFInAppEventType.toString();
            } catch (Exception e2) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(AFKeystoreWrapper("ꫨ艷የ點\uf02d῞雂⠴鑻슸맻⍱剜\u08ce䕾畓촆앻眉駅菓ꠘ眉駅\uebf7쐟눱툝䅺褉ৼ魞聟퀙הᓸ薟佶䉔⸌며잪", ExpandableListView.getPackedPositionGroup(0L) + 42).intern());
                sb2.append(e2);
                AFLogger.afRDLog(sb2.toString());
                return values(new int[]{-1050361146, -1461763729, 369793975, 941936032}, 7 - Color.argb(0, 0, 0, 0)).intern();
            }
        }

        private static String values(int[] iArr, int i) {
            String str;
            synchronized (dp.valueOf) {
                char[] cArr = new char[4];
                char[] cArr2 = new char[iArr.length << 1];
                int[] iArr2 = (int[]) AFInAppEventParameterName.clone();
                dp.AFKeystoreWrapper = 0;
                while (dp.AFKeystoreWrapper < iArr.length) {
                    cArr[0] = (char) (iArr[dp.AFKeystoreWrapper] >> 16);
                    cArr[1] = (char) iArr[dp.AFKeystoreWrapper];
                    cArr[2] = (char) (iArr[dp.AFKeystoreWrapper + 1] >> 16);
                    cArr[3] = (char) iArr[dp.AFKeystoreWrapper + 1];
                    dp.values = (cArr[0] << 16) + cArr[1];
                    dp.AFInAppEventType = (cArr[2] << 16) + cArr[3];
                    dp.valueOf(iArr2);
                    for (int i2 = 0; i2 < 16; i2++) {
                        int i3 = dp.values ^ iArr2[i2];
                        dp.values = i3;
                        dp.AFInAppEventType = dp.valueOf(i3) ^ dp.AFInAppEventType;
                        int i4 = dp.values;
                        dp.values = dp.AFInAppEventType;
                        dp.AFInAppEventType = i4;
                    }
                    int i5 = dp.values;
                    dp.values = dp.AFInAppEventType;
                    dp.AFInAppEventType = i5;
                    dp.AFInAppEventType = i5 ^ iArr2[16];
                    dp.values ^= iArr2[17];
                    int i6 = dp.AFInAppEventType;
                    cArr[0] = (char) (dp.values >>> 16);
                    cArr[1] = (char) dp.values;
                    cArr[2] = (char) (dp.AFInAppEventType >>> 16);
                    cArr[3] = (char) dp.AFInAppEventType;
                    dp.valueOf(iArr2);
                    cArr2[dp.AFKeystoreWrapper << 1] = cArr[0];
                    cArr2[(dp.AFKeystoreWrapper << 1) + 1] = cArr[1];
                    cArr2[(dp.AFKeystoreWrapper << 1) + 2] = cArr[2];
                    cArr2[(dp.AFKeystoreWrapper << 1) + 3] = cArr[3];
                    dp.AFKeystoreWrapper += 2;
                }
                str = new String(cArr2, 0, i);
            }
            return str;
        }

        static class e {
            private static int AFInAppEventParameterName = 1;
            private static int AFKeystoreWrapper;
            private static int[] values = {-1271183290, -1742653005, 1535883398, 626222946, -454918432, -893543377, -352752850, -510870507, -1128654371, 1372213233, 174325337, 2125394133, 414628547, -1784713880, -1216294707, 587501414, -1663159552, -235964977};

            e() {
            }

            private static byte[] AFInAppEventParameterName(String str) throws Exception {
                int i = AFKeystoreWrapper + 95;
                AFInAppEventParameterName = i % 128;
                boolean z = i % 2 == 0;
                byte[] bytes = str.getBytes();
                if (z) {
                    Object obj = null;
                    super.hashCode();
                }
                int i2 = AFKeystoreWrapper + 27;
                AFInAppEventParameterName = i2 % 128;
                int i3 = i2 % 2;
                return bytes;
            }

            static String AFInAppEventType(String str) throws Exception {
                int i = AFInAppEventParameterName + 33;
                AFKeystoreWrapper = i % 128;
                boolean z = i % 2 != 0;
                byte[] bArrAFInAppEventParameterName = AFInAppEventParameterName(str);
                if (!z) {
                    return AFKeystoreWrapper(values(bArrAFInAppEventParameterName));
                }
                String strAFKeystoreWrapper = AFKeystoreWrapper(values(bArrAFInAppEventParameterName));
                Object obj = null;
                super.hashCode();
                return strAFKeystoreWrapper;
            }

            /* JADX WARN: Code duplicated, block: B:18:0x003e A[PHI: r4
  0x003e: PHI (r4v9 java.lang.String) = (r4v7 java.lang.String), (r4v12 java.lang.String) binds: [B:17:0x003c, B:14:0x002f] A[DONT_GENERATE, DONT_INLINE]] */
            private static String AFKeystoreWrapper(byte[] bArr) throws Exception {
                String hexString;
                StringBuilder sb = new StringBuilder();
                int length = bArr.length;
                int i = 0;
                while (true) {
                    if ((i < length ? '%' : 'S') == 'S') {
                        return sb.toString();
                    }
                    int i2 = AFInAppEventParameterName + 71;
                    AFKeystoreWrapper = i2 % 128;
                    if (i2 % 2 != 0) {
                        hexString = Integer.toHexString(bArr[i]);
                        if (hexString.length() == 1) {
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(AFKeystoreWrapper(new int[]{-1143421405, -598976638}, 1 - KeyEvent.getDeadChar(0, 0)).intern());
                            sb2.append(hexString);
                            hexString = sb2.toString();
                            int i3 = AFInAppEventParameterName + 117;
                            AFKeystoreWrapper = i3 % 128;
                            int i4 = i3 % 2;
                        }
                    } else {
                        hexString = Integer.toHexString(bArr[i]);
                        if (hexString.length() == 1) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(AFKeystoreWrapper(new int[]{-1143421405, -598976638}, 1 - KeyEvent.getDeadChar(0, 0)).intern());
                            sb3.append(hexString);
                            hexString = sb3.toString();
                            int i5 = AFInAppEventParameterName + 117;
                            AFKeystoreWrapper = i5 % 128;
                            int i6 = i5 % 2;
                        }
                    }
                    sb.append(hexString);
                    i++;
                }
            }

            private static byte[] values(byte[] bArr) throws Exception {
                int i = AFInAppEventParameterName + 53;
                AFKeystoreWrapper = i % 128;
                int i2 = i % 2;
                int i3 = 0;
                while (true) {
                    if (!(i3 < bArr.length)) {
                        break;
                    }
                    int i4 = AFKeystoreWrapper + 31;
                    AFInAppEventParameterName = i4 % 128;
                    if (i4 % 2 == 0) {
                        bArr[i3] = (byte) (bArr[i3] ^ (72 / (i3 * 2)));
                        i3 += 60;
                    } else {
                        bArr[i3] = (byte) (bArr[i3] ^ ((i3 % 2) + 42));
                        i3++;
                    }
                }
                int i5 = AFKeystoreWrapper + 3;
                AFInAppEventParameterName = i5 % 128;
                if ((i5 % 2 == 0 ? '?' : '<') != '?') {
                    return bArr;
                }
                int i6 = 93 / 0;
                return bArr;
            }

            private static String AFKeystoreWrapper(int[] iArr, int i) {
                String str;
                synchronized (dp.valueOf) {
                    char[] cArr = new char[4];
                    char[] cArr2 = new char[iArr.length << 1];
                    int[] iArr2 = (int[]) values.clone();
                    dp.AFKeystoreWrapper = 0;
                    while (dp.AFKeystoreWrapper < iArr.length) {
                        cArr[0] = (char) (iArr[dp.AFKeystoreWrapper] >> 16);
                        cArr[1] = (char) iArr[dp.AFKeystoreWrapper];
                        cArr[2] = (char) (iArr[dp.AFKeystoreWrapper + 1] >> 16);
                        cArr[3] = (char) iArr[dp.AFKeystoreWrapper + 1];
                        dp.values = (cArr[0] << 16) + cArr[1];
                        dp.AFInAppEventType = (cArr[2] << 16) + cArr[3];
                        dp.valueOf(iArr2);
                        for (int i2 = 0; i2 < 16; i2++) {
                            int i3 = dp.values ^ iArr2[i2];
                            dp.values = i3;
                            dp.AFInAppEventType = dp.valueOf(i3) ^ dp.AFInAppEventType;
                            int i4 = dp.values;
                            dp.values = dp.AFInAppEventType;
                            dp.AFInAppEventType = i4;
                        }
                        int i5 = dp.values;
                        dp.values = dp.AFInAppEventType;
                        dp.AFInAppEventType = i5;
                        dp.AFInAppEventType = i5 ^ iArr2[16];
                        dp.values ^= iArr2[17];
                        int i6 = dp.AFInAppEventType;
                        cArr[0] = (char) (dp.values >>> 16);
                        cArr[1] = (char) dp.values;
                        cArr[2] = (char) (dp.AFInAppEventType >>> 16);
                        cArr[3] = (char) dp.AFInAppEventType;
                        dp.valueOf(iArr2);
                        cArr2[dp.AFKeystoreWrapper << 1] = cArr[0];
                        cArr2[(dp.AFKeystoreWrapper << 1) + 1] = cArr[1];
                        cArr2[(dp.AFKeystoreWrapper << 1) + 2] = cArr[2];
                        cArr2[(dp.AFKeystoreWrapper << 1) + 3] = cArr[3];
                        dp.AFKeystoreWrapper += 2;
                    }
                    str = new String(cArr2, 0, i);
                }
                return str;
            }
        }
    }

    private static String AFInAppEventType(Context context) {
        String str = null;
        if ((System.getProperties().containsKey(valueOf(14 - TextUtils.getOffsetBefore("", 0), (byte) (123 - (ViewConfiguration.getScrollBarFadeDuration() >> 16)), "\u001a\b\u0014\u0003\u0011\u0010\u000f\u0011\u0010\u0017\u0012\u000b\u0010\u000e").intern()) ? (char) 25 : '*') != '*') {
            int i = AFInAppEventParameterName + 111;
            values = i % 128;
            int i2 = i % 2;
            try {
                Matcher matcher = Pattern.compile(values("싉㊺∦Ꮮ͈炞怅冈䅵뛡", (ViewConfiguration.getScrollBarSize() >> 8) + 61559).intern()).matcher(context.getCacheDir().getPath().replace(valueOf((ViewConfiguration.getMinimumFlingVelocity() >> 16) + 6, (byte) ((ViewConfiguration.getKeyRepeatDelay() >> 16) + 97), "\u0019\u001a\u0001\u001a\u001b\u0002").intern(), ""));
                if ((matcher.find() ? '!' : '\f') != '\f') {
                    String strGroup = matcher.group(1);
                    int i3 = values + 17;
                    AFInAppEventParameterName = i3 % 128;
                    int i4 = i3 % 2;
                    str = strGroup;
                }
                int i5 = values + 125;
                AFInAppEventParameterName = i5 % 128;
                int i6 = i5 % 2;
            } catch (Exception e2) {
                aj ajVarValues = aj.values();
                String strIntern = values("스ୄ儔鿥\ue5a0㉣硐䘇賺\udabc⍪椻뜓\ufddc쮔ၭ帹", 51659 - View.resolveSize(0, 0)).intern();
                StringBuilder sb = new StringBuilder();
                sb.append(values("슡ꟷ\u086c\uf2d8坆㦶ꉡ҄\ue900刾㓪饙ϟ\ue47a亪㌙閔縎\ue370䖤⹃郃甥\udfa8䁟⪙迴灸\udad3뼊↼訰沤턓뮕᳠腪毝챏뛪᭯", (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1)) + 25968).intern());
                sb.append(e2);
                ajVarValues.AFKeystoreWrapper(strIntern, sb.toString());
            }
        }
        return str;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if ((r10.contains(values("싉", 6323 - android.graphics.Color.blue(0)).intern())) != false) goto L15;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        r10 = r10.split(valueOf(1 - android.text.TextUtils.lastIndexOf("", '0'), (byte) (82 - (android.view.ViewConfiguration.getMinimumFlingVelocity() >> 16)), "\u0016\r").intern());
        r5 = r10.length;
        r6 = new java.lang.StringBuilder();
        r5 = r5 - 1;
        r6.append(r10[r5]);
        r6.append(values("싉", (android.view.ViewConfiguration.getMaximumDrawingCacheSize() >> 24) + 6323).intern());
        r7 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0084, code lost:
    
        if (r7 >= r5) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0086, code lost:
    
        r8 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0088, code lost:
    
        r8 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0089, code lost:
    
        if (r8 == true) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x008b, code lost:
    
        r8 = com.appsflyer.internal.c.values + 19;
        com.appsflyer.internal.c.AFInAppEventParameterName = r8 % 128;
        r8 = r8 % 2;
        r6.append(r10[r7]);
        r6.append(values("싉", android.text.TextUtils.indexOf((java.lang.CharSequence) "", '0', 0) + 6324).intern());
        r7 = r7 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00ae, code lost:
    
        r6.append(r10[0]);
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x00b7, code lost:
    
        return r6.toString();
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x00b8, code lost:
    
        r0 = com.appsflyer.internal.c.values + 121;
        com.appsflyer.internal.c.AFInAppEventParameterName = r0 % 128;
        r0 = r0 % 2;
        r0 = com.appsflyer.internal.c.AFInAppEventParameterName + 57;
        com.appsflyer.internal.c.values = r0 % 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00cc, code lost:
    
        if ((r0 % 2) != 0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00ce, code lost:
    
        r0 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x00cf, code lost:
    
        r0 = r0.length;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00d0, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00d3, code lost:
    
        return r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0027, code lost:
    
        if ((r10.contains(values("싉", android.graphics.Color.blue(0) * 29264).intern())) != false) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static java.lang.String AFKeystoreWrapper(java.lang.String r10) {
        /*
            Method dump skipped, instruction units count: 212
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.c.AFKeystoreWrapper(java.lang.String):java.lang.String");
    }

    private static String AFInAppEventParameterName(Context context) {
        try {
            String str = context.getPackageManager().getPackageInfo(context.getPackageName(), 0).packageName;
            int i = values + 27;
            AFInAppEventParameterName = i % 128;
            int i2 = i % 2;
            int i3 = values + 7;
            AFInAppEventParameterName = i3 % 128;
            if (!(i3 % 2 != 0)) {
                return str;
            }
            int i4 = 91 / 0;
            return str;
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    private static String AFInAppEventParameterName(Context context, StringBuilder sb) {
        StringBuilder sb2 = new StringBuilder();
        String packageName = context.getPackageName();
        String strAFKeystoreWrapper = AFKeystoreWrapper(packageName);
        sb.append(values("싖", Drawable.resolveOpacity(0, 0) + 49783).intern());
        sb2.append(strAFKeystoreWrapper);
        if ((AFInAppEventType(context) == null ? 'J' : '\\') != 'J') {
            sb.append(values("싖", (ViewConfiguration.getScrollBarSize() >> 8) + 49783).intern());
            sb2.append(packageName);
        } else {
            int i = values + 69;
            AFInAppEventParameterName = i % 128;
            int i2 = i % 2;
            sb.append(valueOf((ViewConfiguration.getFadingEdgeLength() >> 16) + 1, (byte) (View.resolveSizeAndState(0, 0, 0) + 98), "\u0092").intern());
            sb2.append(packageName);
        }
        String strAFInAppEventParameterName = AFInAppEventParameterName(context);
        if (strAFInAppEventParameterName == null) {
            int i3 = AFInAppEventParameterName + 81;
            values = i3 % 128;
            int i4 = i3 % 2;
            sb.append(valueOf((SystemClock.currentThreadTimeMillis() > (-1L) ? 1 : (SystemClock.currentThreadTimeMillis() == (-1L) ? 0 : -1)), (byte) (TextUtils.lastIndexOf("", '0') + 99), "\u0092").intern());
            sb2.append(packageName);
        } else {
            sb.append(values("싖", 49784 - (ViewConfiguration.getScrollFriction() > 0.0f ? 1 : (ViewConfiguration.getScrollFriction() == 0.0f ? 0 : -1))).intern());
            sb2.append(strAFInAppEventParameterName);
        }
        sb2.append(Boolean.TRUE.toString());
        return sb2.toString();
    }
}

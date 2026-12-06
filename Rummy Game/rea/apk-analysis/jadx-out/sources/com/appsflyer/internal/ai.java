package com.appsflyer.internal;

import android.graphics.ImageFormat;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import java.lang.ref.WeakReference;
import java.security.InvalidKeyException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Formatter;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ai {
    private static int AFInAppEventParameterName = 0;
    private static int AFInAppEventType = 0;
    private static long AFKeystoreWrapper = 1157204120000258157L;
    private static char valueOf = 0;
    private static int values = 1;

    public static String AFInAppEventParameterName(String str) {
        int i = values + 1;
        AFInAppEventType = i % 128;
        int i2 = i % 2;
        String strAFKeystoreWrapper = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            strAFKeystoreWrapper = AFKeystoreWrapper(messageDigest.digest());
            int i3 = AFInAppEventType + 49;
            values = i3 % 128;
            int i4 = i3 % 2;
        } catch (Exception e2) {
            StringBuilder sb = new StringBuilder("Error turning ");
            sb.append(str.substring(0, 6));
            sb.append(".. to SHA-256");
            AFLogger.afErrorLog(sb.toString(), e2);
        }
        return strAFKeystoreWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String AFInAppEventType(String str) {
        int i = values + 71;
        AFInAppEventType = i % 128;
        String str2 = null;
        Object[] objArr = 0;
        try {
            if ((i % 2 != 0 ? 'T' : '?') != 'T') {
                MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
                messageDigest.reset();
                messageDigest.update(str.getBytes("UTF-8"));
                str = values(messageDigest.digest());
            } else {
                MessageDigest messageDigest2 = MessageDigest.getInstance("SHA-1");
                messageDigest2.reset();
                messageDigest2.update(str.getBytes("UTF-8"));
                String strValues = values(messageDigest2.digest());
                try {
                    int length = (objArr == true ? 1 : 0).length;
                    str = strValues;
                } catch (Exception e2) {
                    str2 = strValues;
                    e = e2;
                    StringBuilder sb = new StringBuilder("Error turning ");
                    sb.append(str.substring(0, 6));
                    sb.append(".. to SHA1");
                    AFLogger.afErrorLog(sb.toString(), e);
                    str = str2;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
        int i2 = values + 103;
        AFInAppEventType = i2 % 128;
        if ((i2 % 2 != 0 ? '>' : ' ') == ' ') {
            return str;
        }
        int i3 = 65 / 0;
        return str;
    }

    private static String AFKeystoreWrapper(byte[] bArr) {
        StringBuilder sb = new StringBuilder();
        int length = bArr.length;
        int i = values + 65;
        AFInAppEventType = i % 128;
        int i2 = i % 2;
        int i3 = 0;
        while (true) {
            if (!(i3 < length)) {
                return sb.toString();
            }
            int i4 = values + 19;
            AFInAppEventType = i4 % 128;
            int i5 = i4 % 2;
            sb.append(Integer.toString((bArr[i3] & 255) + 256, 16).substring(1));
            i3++;
        }
    }

    public static String valueOf(String... strArr) {
        int i = values + 115;
        AFInAppEventType = i % 128;
        int i2 = i % 2;
        String strJoin = TextUtils.join("\u2063", strArr);
        int i3 = values + 57;
        AFInAppEventType = i3 % 128;
        if ((i3 % 2 != 0 ? ' ' : 'D') != ' ') {
            return strJoin;
        }
        int i4 = 21 / 0;
        return strJoin;
    }

    public static String values(String str) {
        String strValues;
        int i = AFInAppEventType + 109;
        values = i % 128;
        String str2 = null;
        try {
            if ((i % 2 == 0 ? '\"' : '4') != '4') {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.reset();
                messageDigest.update(str.getBytes("UTF-8"));
                strValues = values(messageDigest.digest());
                try {
                    super.hashCode();
                } catch (Exception e2) {
                    e = e2;
                    str2 = strValues;
                    StringBuilder sb = new StringBuilder("Error turning ");
                    sb.append(str.substring(0, 6));
                    sb.append(".. to MD5");
                    AFLogger.afErrorLog(sb.toString(), e);
                    strValues = str2;
                }
            } else {
                MessageDigest messageDigest2 = MessageDigest.getInstance("MD5");
                messageDigest2.reset();
                messageDigest2.update(str.getBytes("UTF-8"));
                strValues = values(messageDigest2.digest());
            }
        } catch (Exception e3) {
            e = e3;
        }
        int i2 = AFInAppEventType + 47;
        values = i2 % 128;
        int i3 = i2 % 2;
        return strValues;
    }

    public static boolean AFInAppEventParameterName(Map<String, Object> map, List<String> list, au auVar) throws IllegalStateException {
        if ((map != null ? (char) 28 : 'F') != 28 || map.isEmpty()) {
            return false;
        }
        Iterator<String> it = list.iterator();
        int i = values + 125;
        AFInAppEventType = i % 128;
        int i2 = i % 2;
        do {
            if ((it.hasNext() ? 'a' : 'b') != 'a') {
                String str = (String) map.remove("sig");
                if (str != null) {
                    String strAFInAppEventType = au.AFInAppEventType();
                    StringBuilder sb = new StringBuilder();
                    sb.append(new JSONObject(map));
                    sb.append(strAFInAppEventType);
                    return values(sb.toString(), ag.values(new WeakReference(auVar.values.valueOf))).equals(str);
                }
                int i3 = values + 77;
                AFInAppEventType = i3 % 128;
                if (i3 % 2 == 0) {
                    return false;
                }
                Object obj = null;
                super.hashCode();
                return false;
            }
            int i4 = AFInAppEventType + 85;
            values = i4 % 128;
            int i5 = i4 % 2;
        } while (map.containsKey(it.next()));
        return false;
    }

    private static String AFKeystoreWrapper(char c, String str, String str2, int i, String str3) {
        String str4;
        Object charArray = str3;
        if (str3 != null) {
            charArray = str3.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        Object charArray2 = str2;
        if (str2 != null) {
            charArray2 = str2.toCharArray();
        }
        char[] cArr2 = (char[]) charArray2;
        Object charArray3 = str;
        if (str != null) {
            charArray3 = str.toCharArray();
        }
        char[] cArr3 = (char[]) charArray3;
        synchronized (dn.AFInAppEventType) {
            char[] cArr4 = (char[]) cArr.clone();
            char[] cArr5 = (char[]) cArr2.clone();
            cArr4[0] = (char) (c ^ cArr4[0]);
            cArr5[2] = (char) (cArr5[2] + ((char) i));
            int length = cArr3.length;
            char[] cArr6 = new char[length];
            dn.valueOf = 0;
            while (dn.valueOf < length) {
                int i2 = (dn.valueOf + 2) % 4;
                int i3 = (dn.valueOf + 3) % 4;
                char c2 = (char) (((cArr4[dn.valueOf % 4] * 32718) + cArr5[i2]) % 65535);
                dn.AFInAppEventParameterName = c2;
                cArr5[i3] = (char) (((cArr4[i3] * 32718) + cArr5[i2]) / 65535);
                cArr4[i3] = c2;
                cArr6[dn.valueOf] = (char) (((((long) (cArr4[i3] ^ cArr3[dn.valueOf])) ^ AFKeystoreWrapper) ^ ((long) AFInAppEventParameterName)) ^ ((long) valueOf));
                dn.valueOf++;
            }
            str4 = new String(cArr6);
        }
        return str4;
    }

    public static String AFInAppEventType(Map<String, Object> map) {
        String str = (String) map.get("appsflyerKey");
        String str2 = (String) map.get(AFKeystoreWrapper((char) (ViewConfiguration.getMinimumFlingVelocity() >> 16), "\udacd\uf566䓶걥夥ꅏꂡ\ue623\ue545뮾诎\uf6e0", "\ue06d᤻㜄ဏ", View.combineMeasuredStates(0, 0), "\ue37a凑뮻켜").intern());
        String str3 = (String) map.get("uid");
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, 7));
        sb.append(str3.substring(0, 7));
        sb.append(str2.substring(str2.length() - 7));
        String strAFInAppEventType = AFInAppEventType(sb.toString());
        int i = values + 3;
        AFInAppEventType = i % 128;
        int i2 = i % 2;
        return strAFInAppEventType;
    }

    private static String values(byte[] bArr) {
        Formatter formatter = new Formatter();
        int length = bArr.length;
        int i = 0;
        while (true) {
            if ((i < length ? '\n' : 'M') != '\n') {
                String string = formatter.toString();
                formatter.close();
                return string;
            }
            int i2 = values + 17;
            AFInAppEventType = i2 % 128;
            int i3 = i2 % 2;
            formatter.format("%02x", Byte.valueOf(bArr[i]));
            i++;
            int i4 = values + 87;
            AFInAppEventType = i4 % 128;
            int i5 = i4 % 2;
        }
    }

    public static String values(String str, String str2) {
        try {
            Mac mac = Mac.getInstance("HmacSHA256");
            mac.init(new SecretKeySpec(str2.getBytes(), "HmacSHA256"));
            String lowerCase = AFKeystoreWrapper(mac.doFinal(str.getBytes())).toLowerCase();
            int i = values + 17;
            AFInAppEventType = i % 128;
            if (i % 2 == 0) {
                return lowerCase;
            }
            int i2 = 74 / 0;
            return lowerCase;
        } catch (InvalidKeyException | NoSuchAlgorithmException e2) {
            AFLogger.afErrorLog(e2.getMessage(), e2, true);
            return e2.getMessage();
        }
    }

    public static String values(Map<String, Object> map) {
        String str = (String) map.get("appsflyerKey");
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(map.get(AFKeystoreWrapper((char) ((-1) - ImageFormat.getBitsPerPixel(0)), "\udacd\uf566䓶걥夥ꅏꂡ\ue623\ue545뮾诎\uf6e0", "\ue06d᤻㜄ဏ", (ExpandableListView.getPackedPositionForGroup(0) > 0L ? 1 : (ExpandableListView.getPackedPositionForGroup(0) == 0L ? 0 : -1)), "\ue37a凑뮻켜").intern()));
        String string = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append(string);
        sb2.append(map.get("uid"));
        String string2 = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append(string2);
        sb3.append(map.get("installDate"));
        String string3 = sb3.toString();
        StringBuilder sb4 = new StringBuilder();
        sb4.append(string3);
        sb4.append(map.get("counter"));
        String string4 = sb4.toString();
        StringBuilder sb5 = new StringBuilder();
        sb5.append(string4);
        sb5.append(map.get("iaecounter"));
        String strAFInAppEventType = AFInAppEventType(values(sb5.toString()));
        int i = AFInAppEventType + 37;
        values = i % 128;
        if ((i % 2 == 0 ? (char) 28 : 'Q') != 28) {
            return strAFInAppEventType;
        }
        Object obj = null;
        super.hashCode();
        return strAFInAppEventType;
    }
}

package com.appsflyer.internal;

import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ExpandableListView;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.ref.WeakReference;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class ba {
    private static String AFInAppEventParameterName = null;
    private static String AFInAppEventType = null;
    private static String AFKeystoreWrapper = null;
    private static short[] AFLogger$LogLevel = null;
    private static int AFVersionDeclaration = 0;
    private static int afErrorLog = 0;
    private static int afRDLog = 0;
    private static int afWarnLog = 1;
    private static int getLevel;
    private static byte[] init;
    private static String valueOf;
    private static String values;
    private final AppsFlyerProperties AFLogger;
    private final z afDebugLog;
    private final au afInfoLog;

    static {
        AFInAppEventType();
        AFInAppEventParameterName = "https://%smonitorsdk.%s/remote-debug?app_id=";
        AFInAppEventType = "https://cdn-settings.appsflyersdk.com/android/v1/%s/settings";
        AFKeystoreWrapper = "https://cdn-testsettings.appsflyersdk.com/android/v1/%s/settings";
        values = "https://%sgcdsdk.%s/install_data/v4.0/";
        valueOf = "https://%sonelink.%s/shortlink-sdk/v2";
        int i = getLevel + 47;
        afWarnLog = i % 128;
        int i2 = i % 2;
    }

    public ba(z zVar, au auVar, AppsFlyerProperties appsFlyerProperties) {
        this.afDebugLog = zVar;
        this.afInfoLog = auVar;
        this.AFLogger = appsFlyerProperties;
    }

    static void AFInAppEventType() {
        afErrorLog = 2034141761;
        afRDLog = 11;
        AFVersionDeclaration = 128785437;
        init = new byte[]{70, 80, 84, 102, 70, 90, 81, 105, 121, 26, 120, 4, 27, -3, 30, 0, 0};
    }

    private static String values(String str, String str2, String... strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(strArr));
        arrayList.add(1, "v2");
        String strValueOf = ai.valueOf((String[]) arrayList.toArray(new String[0]));
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        sb.append(str2);
        sb.append("v2");
        String strValues = ai.values(strValueOf, sb.toString());
        int i = getLevel + 35;
        afWarnLog = i % 128;
        int i2 = i % 2;
        return strValues;
    }

    public final bb<String> AFInAppEventParameterName(Map<String, Object> map) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(AFInAppEventParameterName, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName()));
        sb.append(this.afInfoLog.values.valueOf.getPackageName());
        bb<String> bbVarAFInAppEventType = AFInAppEventType(new aa(sb.toString(), new JSONObject(map).toString().getBytes(), "POST", Collections.emptyMap(), false), new bh());
        int i = afWarnLog + 27;
        getLevel = i % 128;
        int i2 = i % 2;
        return bbVarAFInAppEventType;
    }

    public final bb<ae> AFInAppEventType(boolean z, String str, int i) {
        String str2;
        int i2 = afWarnLog + 1;
        getLevel = i2 % 128;
        int i3 = i2 % 2;
        if (!(z)) {
            str2 = AFInAppEventType;
            int i4 = getLevel + 115;
            afWarnLog = i4 % 128;
            int i5 = i4 % 2;
        } else {
            str2 = AFKeystoreWrapper;
        }
        aa aaVar = new aa(String.format(str2, str), "GET");
        aaVar.afDebugLog = 1500;
        return AFInAppEventType(aaVar, new bm());
    }

    public final bb<String> AFKeystoreWrapper(String str, Map<String, String> map, String str2, UUID uuid, String str3) {
        String string = uuid.toString();
        HashMap map2 = new HashMap();
        map2.put("ttl", "-1");
        map2.put("uuid", string);
        map2.put(Labels.Device.DATA, map);
        map2.put("meta", AFKeystoreWrapper());
        if ((str2 != null ? '^' : '<') == '^') {
            int i = getLevel + 89;
            afWarnLog = i % 128;
            int i2 = i % 2;
            map2.put("brand_domain", str2);
            int i3 = getLevel + 49;
            afWarnLog = i3 % 128;
            int i4 = i3 % 2;
        }
        String string2 = k.valueOf((Map<String, ?>) map2).toString();
        HashMap map3 = new HashMap();
        map3.put(AFKeystoreWrapper((short) ((-83) - (Process.myTid() >> 22)), View.combineMeasuredStates(0, 0) - 2034141761, (-128785372) - TextUtils.getOffsetBefore("", 0), (byte) (Color.rgb(0, 0, 0) + 16777216), 1 - (Process.myPid() >> 22)).intern(), values(str3, string, "POST", string2));
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(valueOf, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName()));
        sb.append("/");
        sb.append(str);
        return AFKeystoreWrapper(new aa(sb.toString(), string2.getBytes(Charset.forName("UTF-8")), "POST", map3, false), new bh(), true);
    }

    public final bb<Map<String, Object>> valueOf(String str, String str2) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(values, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName()));
        sb.append(this.afInfoLog.values.valueOf.getPackageName());
        sb.append(str);
        sb.append("?devkey=");
        sb.append(str2);
        sb.append("&device_id=");
        sb.append(ag.values(new WeakReference(this.afInfoLog.values.valueOf)));
        String string = sb.toString();
        HashMap map = new HashMap();
        map.put("Connection", "close");
        aa aaVar = new aa(string, null, "GET", map, false);
        aaVar.afDebugLog = 10000;
        bb<Map<String, Object>> bbVarAFInAppEventType = AFInAppEventType(aaVar, new bg());
        int i = afWarnLog + 79;
        getLevel = i % 128;
        int i2 = i % 2;
        return bbVarAFInAppEventType;
    }

    public final bb<String> values(Map<String, Object> map) {
        bb<String> bbVarAFInAppEventType = AFInAppEventType(new aa(String.format("https://%sars.%s/api/v1/android/validate_subscription", AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName()), new JSONObject(AFInAppEventType(map)).toString().getBytes(), "POST", Collections.emptyMap(), false), new bh());
        int i = afWarnLog + 117;
        getLevel = i % 128;
        int i2 = i % 2;
        return bbVarAFInAppEventType;
    }

    private <T> bb<T> AFInAppEventType(aa aaVar, bi<T> biVar) {
        int i = getLevel + 19;
        afWarnLog = i % 128;
        if ((i % 2 == 0 ? 'T' : 'M') != 'T') {
            return AFKeystoreWrapper(aaVar, biVar, AFInAppEventParameterName());
        }
        bb<T> bbVarAFKeystoreWrapper = AFKeystoreWrapper(aaVar, biVar, AFInAppEventParameterName());
        Object[] objArr = null;
        int length = objArr.length;
        return bbVarAFKeystoreWrapper;
    }

    private boolean AFInAppEventParameterName() {
        if (!(this.AFLogger.getBoolean(AppsFlyerProperties.HTTP_CACHE, true))) {
            int i = getLevel + 77;
            afWarnLog = i % 128;
            return (i % 2 == 0 ? '%' : 'Q') == 'Q';
        }
        int i2 = afWarnLog + 51;
        getLevel = i2 % 128;
        if (i2 % 2 == 0) {
            return false;
        }
        Object obj = null;
        super.hashCode();
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private Map<String, Object> AFInAppEventType(Map<String, Object> map) {
        HashMap map2 = new HashMap(map);
        map2.put(Constants.APP_ID, this.afInfoLog.values.valueOf.getPackageName());
        String strAFKeystoreWrapper = au.AFKeystoreWrapper();
        String str = null;
        Object[] objArr = 0;
        if (strAFKeystoreWrapper != null) {
            int i = getLevel + 61;
            afWarnLog = i % 128;
            if (i % 2 == 0) {
                map2.put("cuid", strAFKeystoreWrapper);
                int length = (objArr == true ? 1 : 0).length;
            } else {
                map2.put("cuid", strAFKeystoreWrapper);
            }
        }
        Context context = this.afInfoLog.values.valueOf;
        map2.put("app_version_name", ad.AFKeystoreWrapper(context, context.getPackageName()));
        HashMap map3 = new HashMap();
        g gVarAFInAppEventParameterName = aa.AFInAppEventParameterName(this.afInfoLog.values.valueOf, new HashMap());
        if ((gVarAFInAppEventParameterName != null ? '$' : '>') == '$') {
            int i2 = getLevel + 31;
            afWarnLog = i2 % 128;
            int i3 = i2 % 2;
            str = gVarAFInAppEventParameterName.AFInAppEventType;
        }
        if ((str != null ? '[' : ',') != ',') {
            map3.put("advertising_id", str);
        }
        map3.put("appsflyer_id", ag.values(new WeakReference(this.afInfoLog.values.valueOf)));
        StringBuilder sb = new StringBuilder();
        sb.append(Build.VERSION.SDK_INT);
        map3.put("os_version", sb.toString());
        map3.put("sdk_version", ab.AFInAppEventType);
        map2.put("device_data", map3);
        return map2;
    }

    private Map<String, Object> AFKeystoreWrapper() {
        HashMap map = new HashMap();
        map.put("build_number", "6.6.1");
        map.put("counter", Integer.valueOf(this.afInfoLog.AFInAppEventParameterName.AFInAppEventType("appsFlyerCount")));
        map.put("model", Build.MODEL);
        map.put(AFKeystoreWrapper((short) (TextUtils.indexOf((CharSequence) "", '0') - 13), TextUtils.getTrimmedLength("") - 2034141750, (-128785339) - Color.red(0), (byte) ExpandableListView.getPackedPositionGroup(0L), (-6) - (Process.myPid() >> 22)).intern(), Build.BRAND);
        map.put(PaymentConstants.Category.SDK, Integer.toString(Build.VERSION.SDK_INT));
        Context context = this.afInfoLog.values.valueOf;
        map.put("app_version_name", ad.AFKeystoreWrapper(context, context.getPackageName()));
        map.put(Constants.APP_ID, this.afInfoLog.values.valueOf.getPackageName());
        map.put("platformextension", new an().valueOf());
        int i = afWarnLog + 77;
        getLevel = i % 128;
        int i2 = i % 2;
        return map;
    }

    public final bb<Map<String, String>> valueOf(String str, String str2, UUID uuid, String str3) {
        String string = uuid.toString();
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(valueOf, AppsFlyerLib.getInstance().getHostPrefix(), ab.AFKeystoreWrapper().getHostName()));
        sb.append("/");
        sb.append(str);
        sb.append("?id=");
        sb.append(str2);
        String string2 = sb.toString();
        Map<String, Object> mapAFKeystoreWrapper = AFKeystoreWrapper();
        String strValueOf = String.valueOf(mapAFKeystoreWrapper.get("build_number"));
        HashMap map = new HashMap();
        map.put("Af-UUID", uuid.toString());
        map.put("Af-Meta-Sdk-Ver", strValueOf);
        map.put("Af-Meta-Counter", String.valueOf(mapAFKeystoreWrapper.get("counter")));
        map.put("Af-Meta-Model", String.valueOf(mapAFKeystoreWrapper.get("model")));
        map.put("Af-Meta-Platform", String.valueOf(mapAFKeystoreWrapper.get("platformextension")));
        map.put("Af-Meta-System-Version", String.valueOf(mapAFKeystoreWrapper.get(PaymentConstants.Category.SDK)));
        map.put(AFKeystoreWrapper((short) (TextUtils.getTrimmedLength("") - 83), (-2034141761) - View.MeasureSpec.makeMeasureSpec(0, 0), (-128785373) - TextUtils.indexOf((CharSequence) "", '0', 0, 0), (byte) Gravity.getAbsoluteGravity(0, 0), 1 - KeyEvent.normalizeMetaState(0)).intern(), values(str3, string, "GET", string, str, str2, strValueOf));
        bb<Map<String, String>> bbVarAFInAppEventType = AFInAppEventType(new aa(string2, null, "GET", map, false), new bk());
        int i = afWarnLog + 115;
        getLevel = i % 128;
        int i2 = i % 2;
        return bbVarAFInAppEventType;
    }

    public final bb<String> valueOf(String str) {
        aa aaVar = new aa(str, null, "GET", Collections.emptyMap(), false);
        aaVar.afDebugLog = 10000;
        aaVar.afRDLog = false;
        bb<String> bbVarAFInAppEventType = AFInAppEventType(aaVar, new bh());
        int i = afWarnLog + 47;
        getLevel = i % 128;
        int i2 = i % 2;
        return bbVarAFInAppEventType;
    }

    private <T> bb<T> AFKeystoreWrapper(aa aaVar, bi<T> biVar, boolean z) {
        aaVar.afErrorLog = z;
        z zVar = this.afDebugLog;
        bb<T> bbVar = new bb<>(aaVar, zVar.AFInAppEventParameterName, zVar.AFInAppEventType, biVar);
        int i = getLevel + 53;
        afWarnLog = i % 128;
        int i2 = i % 2;
        return bbVar;
    }

    private static String AFKeystoreWrapper(short s, int i, int i2, byte b2, int i3) {
        String string;
        synchronized (ds.afDebugLog) {
            StringBuilder sb = new StringBuilder();
            int i4 = i3 + afRDLog;
            boolean z = i4 == -1;
            if (z) {
                if (init != null) {
                    i4 = (byte) (init[afErrorLog + i] + afRDLog);
                } else {
                    i4 = (short) (AFLogger$LogLevel[afErrorLog + i] + afRDLog);
                }
            }
            if (i4 > 0) {
                ds.valueOf = ((i + i4) - 2) + afErrorLog + (z ? 1 : 0);
                ds.values = b2;
                char c = (char) (i2 + AFVersionDeclaration);
                ds.AFInAppEventParameterName = c;
                sb.append(c);
                ds.AFInAppEventType = ds.AFInAppEventParameterName;
                ds.AFKeystoreWrapper = 1;
                while (ds.AFKeystoreWrapper < i4) {
                    if (init != null) {
                        byte[] bArr = init;
                        int i5 = ds.valueOf;
                        ds.valueOf = i5 - 1;
                        ds.AFInAppEventParameterName = (char) (ds.AFInAppEventType + (((byte) (bArr[i5] + s)) ^ ds.values));
                    } else {
                        short[] sArr = AFLogger$LogLevel;
                        int i6 = ds.valueOf;
                        ds.valueOf = i6 - 1;
                        ds.AFInAppEventParameterName = (char) (ds.AFInAppEventType + (((short) (sArr[i6] + s)) ^ ds.values));
                    }
                    sb.append(ds.AFInAppEventParameterName);
                    ds.AFInAppEventType = ds.AFInAppEventParameterName;
                    ds.AFKeystoreWrapper++;
                }
            }
            string = sb.toString();
        }
        return string;
    }
}

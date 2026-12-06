package com.appsflyer.internal;

import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Process;
import android.text.TextUtils;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class aj {
    private static aj AFKeystoreWrapper = null;
    private static int AFVersionDeclaration = 1;
    private static char[] afDebugLog = {'b', 'r', 'a', 'n', 'd', 'c', 'e', 'f', 'g'};
    private static char afErrorLog = 3;
    private static int afWarnLog;
    private List<String> AFInAppEventType = new ArrayList();
    private boolean valueOf = true;
    private final Map<String, Object> values = new HashMap();
    private String afInfoLog = "-1";
    private boolean afRDLog = true ^ AppsFlyerProperties.getInstance().getBoolean(AppsFlyerProperties.DPM, false);
    private int AFInAppEventParameterName = 0;
    private boolean AFLogger = false;

    private aj() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0028, code lost:
    
        if ((r3.AFLogger ? 'E' : 'B') != 'E') goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean AFLogger() {
        /*
            r3 = this;
            boolean r0 = r3.afRDLog
            r1 = 25
            if (r0 == 0) goto L9
            r0 = 25
            goto Lb
        L9:
            r0 = 31
        Lb:
            r2 = 0
            if (r0 == r1) goto Lf
            goto L2a
        Lf:
            int r0 = com.appsflyer.internal.aj.afWarnLog
            int r0 = r0 + 11
            int r1 = r0 % 128
            com.appsflyer.internal.aj.AFVersionDeclaration = r1
            int r0 = r0 % 2
            boolean r0 = r3.valueOf
            if (r0 != 0) goto L3d
            boolean r0 = r3.AFLogger
            r1 = 69
            if (r0 == 0) goto L26
            r0 = 69
            goto L28
        L26:
            r0 = 66
        L28:
            if (r0 == r1) goto L3d
        L2a:
            int r0 = com.appsflyer.internal.aj.afWarnLog
            int r0 = r0 + 9
            int r1 = r0 % 128
            com.appsflyer.internal.aj.AFVersionDeclaration = r1
            int r0 = r0 % 2
            if (r0 != 0) goto L3c
            r0 = 27
            int r0 = r0 / r2
            return r2
        L3a:
            r0 = move-exception
            throw r0
        L3c:
            return r2
        L3d:
            int r0 = com.appsflyer.internal.aj.AFVersionDeclaration
            int r0 = r0 + 41
            int r1 = r0 % 128
            com.appsflyer.internal.aj.afWarnLog = r1
            int r0 = r0 % 2
            r1 = 1
            if (r0 == 0) goto L4b
            r2 = 1
        L4b:
            if (r2 == r1) goto L4e
            return r1
        L4e:
            r0 = 0
            int r0 = r0.length     // Catch: java.lang.Throwable -> L51
            return r1
        L51:
            r0 = move-exception
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.aj.AFLogger():boolean");
    }

    private synchronized Map<String, Object> afDebugLog() {
        int i = afWarnLog + 113;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        this.values.put(Labels.Device.DATA, this.AFInAppEventType);
        afInfoLog();
        Map<String, Object> map = this.values;
        int i3 = AFVersionDeclaration + 7;
        afWarnLog = i3 % 128;
        if ((i3 % 2 != 0 ? (char) 27 : '\r') == '\r') {
            return map;
        }
        int i4 = 70 / 0;
        return map;
    }

    private synchronized void afInfoLog() {
        this.AFInAppEventType = new ArrayList();
        this.AFInAppEventParameterName = 0;
        int i = AFVersionDeclaration + 5;
        afWarnLog = i % 128;
        if (i % 2 != 0) {
            Object obj = null;
            super.hashCode();
        }
    }

    @Deprecated
    public static aj values() {
        int i = AFVersionDeclaration + 91;
        afWarnLog = i % 128;
        int i2 = i % 2;
        if (AFKeystoreWrapper == null) {
            AFKeystoreWrapper = new aj();
            int i3 = afWarnLog + 63;
            AFVersionDeclaration = i3 % 128;
            int i4 = i3 % 2;
        }
        return AFKeystoreWrapper;
    }

    final synchronized void AFInAppEventParameterName() {
        valueOf("r_debugging_off", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        this.AFLogger = false;
        this.valueOf = false;
        int i = afWarnLog + 101;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final synchronized void AFInAppEventType(String str) {
        int i = afWarnLog + 103;
        AFVersionDeclaration = i % 128;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        if ((i % 2 == 0 ? 'U' : 'N') != 'U') {
            this.afInfoLog = str;
        } else {
            this.afInfoLog = str;
            int length = objArr.length;
        }
        int i2 = AFVersionDeclaration + 91;
        afWarnLog = i2 % 128;
        if ((i2 % 2 != 0 ? (char) 5 : 'X') != 5) {
            return;
        }
        int length2 = (objArr2 == true ? 1 : 0).length;
    }

    final void AFKeystoreWrapper(String str, PackageManager packageManager) {
        int i = AFVersionDeclaration + 119;
        afWarnLog = i % 128;
        int i2 = i % 2;
        try {
            AFInAppEventType(str, packageManager);
            bb<String> bbVarAFInAppEventParameterName = ab.AFKeystoreWrapper().values().AFInAppEventParameterName().AFInAppEventParameterName(afDebugLog());
            if (bbVarAFInAppEventParameterName.AFInAppEventParameterName.getAndSet(true)) {
                throw new IllegalStateException("Http call is already executed");
            }
            bbVarAFInAppEventParameterName.valueOf.submit(new bb.AnonymousClass2(null));
            int i3 = AFVersionDeclaration + 41;
            afWarnLog = i3 % 128;
            int i4 = i3 % 2;
        } catch (Throwable th) {
            AFLogger.afErrorLog(th);
        }
    }

    final boolean afErrorLog() {
        boolean z;
        int i = AFVersionDeclaration + 9;
        afWarnLog = i % 128;
        if (!(i % 2 != 0)) {
            z = this.AFLogger;
        } else {
            z = this.AFLogger;
            Object[] objArr = null;
            int length = objArr.length;
        }
        int i2 = AFVersionDeclaration + 85;
        afWarnLog = i2 % 128;
        if ((i2 % 2 != 0 ? 'Q' : 'K') == 'K') {
            return z;
        }
        int i3 = 67 / 0;
        return z;
    }

    final void afRDLog() {
        int i = AFVersionDeclaration + 105;
        afWarnLog = i % 128;
        int i2 = i % 2;
        this.afRDLog = false;
        int i3 = afWarnLog + 31;
        AFVersionDeclaration = i3 % 128;
        int i4 = i3 % 2;
    }

    final synchronized void valueOf() {
        this.AFLogger = true;
        valueOf("r_debugging_on", new SimpleDateFormat("yyyy-MM-dd HH:mm:ssZ", Locale.ENGLISH).format(Long.valueOf(System.currentTimeMillis())), new String[0]);
        int i = AFVersionDeclaration + 69;
        afWarnLog = i % 128;
        int i2 = i % 2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    final synchronized void AFInAppEventType() {
        int i = afWarnLog + 39;
        AFVersionDeclaration = i % 128;
        Object[] objArr = null;
        Object[] objArr2 = 0;
        if (!(i % 2 != 0)) {
            this.values.clear();
            AFKeystoreWrapper = null;
            int length = (objArr2 == true ? 1 : 0).length;
        } else {
            this.values.clear();
            AFKeystoreWrapper = null;
        }
        int i2 = afWarnLog + 13;
        AFVersionDeclaration = i2 % 128;
        if ((i2 % 2 == 0 ? (char) 27 : '4') != 27) {
            return;
        }
        int length2 = objArr.length;
    }

    private synchronized void valueOf(String str, String str2, String str3) {
        int i = afWarnLog + 21;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        try {
            this.values.put(AFInAppEventParameterName("\u0001\u0002\u0000\u0005v", (byte) (18 - TextUtils.indexOf("", "", 0)), 6 - (Process.getElapsedCpuTime() > 0L ? 1 : (Process.getElapsedCpuTime() == 0L ? 0 : -1))).intern(), Build.BRAND);
            this.values.put("model", Build.MODEL);
            this.values.put("platform", "Android");
            this.values.put("platform_version", Build.VERSION.RELEASE);
            if (str != null) {
                if ((str.length() > 0 ? (char) 25 : '\\') != '\\') {
                    this.values.put("advertiserId", str);
                    int i3 = afWarnLog + 71;
                    AFVersionDeclaration = i3 % 128;
                    int i4 = i3 % 2;
                }
            }
            if (str2 != null) {
                if ((str2.length() > 0 ? '\"' : '\b') == '\"') {
                    this.values.put("imei", str2);
                }
            }
            if (str3 != null) {
                int i5 = afWarnLog + 47;
                AFVersionDeclaration = i5 % 128;
                if (i5 % 2 == 0) {
                    int length = str3.length();
                    Object obj = null;
                    super.hashCode();
                    if (length > 0) {
                        this.values.put("android_id", str3);
                    }
                } else if (str3.length() > 0) {
                    this.values.put("android_id", str3);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public final void AFInAppEventParameterName(Throwable th) {
        String message;
        int i = afWarnLog + 61;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        Throwable cause = th.getCause();
        String simpleName = th.getClass().getSimpleName();
        if (!(cause != null)) {
            message = th.getMessage();
        } else {
            message = cause.getMessage();
            int i3 = afWarnLog + 35;
            AFVersionDeclaration = i3 % 128;
            int i4 = i3 % 2;
        }
        valueOf("exception", simpleName, AFKeystoreWrapper(message, (cause == null ? 'Z' : (char) 6) != 'Z' ? cause.getStackTrace() : th.getStackTrace()));
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0020 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:6:0x0011, B:22:0x003e, B:24:0x0044, B:32:0x0062, B:37:0x0072, B:35:0x0069, B:44:0x008c, B:53:0x009f, B:47:0x0094, B:13:0x0020, B:19:0x002c), top: B:62:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:15:0x0026  */
    /* JADX WARN: Code duplicated, block: B:16:0x0028  */
    /* JADX WARN: Code duplicated, block: B:18:0x002b  */
    /* JADX WARN: Code duplicated, block: B:19:0x002c A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #0 {all -> 0x00a7, blocks: (B:6:0x0011, B:22:0x003e, B:24:0x0044, B:32:0x0062, B:37:0x0072, B:35:0x0069, B:44:0x008c, B:53:0x009f, B:47:0x0094, B:13:0x0020, B:19:0x002c), top: B:62:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x004d A[Catch: all -> 0x00ab, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:26:0x004d, B:42:0x0080, B:20:0x0033), top: B:64:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:29:0x005b  */
    /* JADX WARN: Code duplicated, block: B:30:0x005e  */
    /* JADX WARN: Code duplicated, block: B:32:0x0062 A[Catch: all -> 0x00a7, TRY_ENTER, TryCatch #0 {all -> 0x00a7, blocks: (B:6:0x0011, B:22:0x003e, B:24:0x0044, B:32:0x0062, B:37:0x0072, B:35:0x0069, B:44:0x008c, B:53:0x009f, B:47:0x0094, B:13:0x0020, B:19:0x002c), top: B:62:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:34:0x0068  */
    /* JADX WARN: Code duplicated, block: B:35:0x0069 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:6:0x0011, B:22:0x003e, B:24:0x0044, B:32:0x0062, B:37:0x0072, B:35:0x0069, B:44:0x008c, B:53:0x009f, B:47:0x0094, B:13:0x0020, B:19:0x002c), top: B:62:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:37:0x0072 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #0 {all -> 0x00a7, blocks: (B:6:0x0011, B:22:0x003e, B:24:0x0044, B:32:0x0062, B:37:0x0072, B:35:0x0069, B:44:0x008c, B:53:0x009f, B:47:0x0094, B:13:0x0020, B:19:0x002c), top: B:62:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:40:0x007d  */
    /* JADX WARN: Code duplicated, block: B:42:0x0080 A[Catch: all -> 0x00ab, TRY_ENTER, TRY_LEAVE, TryCatch #1 {, blocks: (B:3:0x0001, B:26:0x004d, B:42:0x0080, B:20:0x0033), top: B:64:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x008c A[Catch: all -> 0x00a7, TRY_ENTER, TryCatch #0 {all -> 0x00a7, blocks: (B:6:0x0011, B:22:0x003e, B:24:0x0044, B:32:0x0062, B:37:0x0072, B:35:0x0069, B:44:0x008c, B:53:0x009f, B:47:0x0094, B:13:0x0020, B:19:0x002c), top: B:62:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0093  */
    /* JADX WARN: Code duplicated, block: B:47:0x0094 A[Catch: all -> 0x00a7, TryCatch #0 {all -> 0x00a7, blocks: (B:6:0x0011, B:22:0x003e, B:24:0x0044, B:32:0x0062, B:37:0x0072, B:35:0x0069, B:44:0x008c, B:53:0x009f, B:47:0x0094, B:13:0x0020, B:19:0x002c), top: B:62:0x0011 }] */
    /* JADX WARN: Code duplicated, block: B:49:0x009a  */
    /* JADX WARN: Code duplicated, block: B:50:0x009b  */
    /* JADX WARN: Code duplicated, block: B:52:0x009e  */
    /* JADX WARN: Code duplicated, block: B:53:0x009f A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #0 {all -> 0x00a7, blocks: (B:6:0x0011, B:22:0x003e, B:24:0x0044, B:32:0x0062, B:37:0x0072, B:35:0x0069, B:44:0x008c, B:53:0x009f, B:47:0x0094, B:13:0x0020, B:19:0x002c), top: B:62:0x0011 }] */
    /* JADX WARN: Multi-variable type inference failed */
    private synchronized void values(String str, String str2, String str3, String str4) {
        boolean z;
        int i;
        int length;
        int i2;
        char c;
        int length2;
        boolean z2;
        int i3 = AFVersionDeclaration + 35;
        afWarnLog = i3 % 128;
        boolean z3 = false;
        Object obj = null;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        if (i3 % 2 != 0) {
            try {
                super.hashCode();
                if ((str != null ? '#' : 'b') == '#') {
                    if (str.length() > 0) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    if (z2) {
                        this.values.put(Constants.APP_ID, str);
                        int i4 = afWarnLog + 1;
                        AFVersionDeclaration = i4 % 128;
                        int i5 = i4 % 2;
                    }
                }
                if (str2 != null && str2.length() > 0) {
                    this.values.put(Constants.EXTRA_KEY_APP_VERSION, str2);
                }
                if (str3 != null) {
                    i2 = afWarnLog + 49;
                    AFVersionDeclaration = i2 % 128;
                    if (i2 % 2 == 0) {
                        c = 'Q';
                    } else {
                        c = 'c';
                    }
                    if (c != 'Q') {
                        if (str3.length() > 0) {
                            this.values.put(AppsFlyerProperties.CHANNEL, str3);
                        }
                    } else {
                        length2 = str3.length();
                        super.hashCode();
                        if (length2 > 0) {
                            this.values.put(AppsFlyerProperties.CHANNEL, str3);
                        }
                    }
                }
                if (str4 != null) {
                    z = false;
                } else {
                    z = true;
                }
                if (!z) {
                    i = afWarnLog + 5;
                    AFVersionDeclaration = i % 128;
                    if (i % 2 == 0) {
                        length = str4.length();
                        int length3 = (objArr2 == true ? 1 : 0).length;
                        if (length > 0) {
                            this.values.put("preInstall", str4);
                        }
                    } else {
                        if (str4.length() > 0) {
                            z3 = true;
                        }
                        if (z3) {
                            this.values.put("preInstall", str4);
                        }
                    }
                }
            } catch (Throwable unused) {
                return;
            }
        } else {
            if (str != null) {
                if (str.length() > 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    this.values.put(Constants.APP_ID, str);
                    int i6 = afWarnLog + 1;
                    AFVersionDeclaration = i6 % 128;
                    int i7 = i6 % 2;
                }
            }
            if (str2 != null) {
                this.values.put(Constants.EXTRA_KEY_APP_VERSION, str2);
            }
            if (str3 != null) {
                i2 = afWarnLog + 49;
                AFVersionDeclaration = i2 % 128;
                if (i2 % 2 == 0) {
                    c = 'Q';
                } else {
                    c = 'c';
                }
                if (c != 'Q') {
                    if (str3.length() > 0) {
                        this.values.put(AppsFlyerProperties.CHANNEL, str3);
                    }
                } else {
                    length2 = str3.length();
                    super.hashCode();
                    if (length2 > 0) {
                        this.values.put(AppsFlyerProperties.CHANNEL, str3);
                    }
                }
            }
            if (str4 != null) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                i = afWarnLog + 5;
                AFVersionDeclaration = i % 128;
                if (i % 2 == 0) {
                    length = str4.length();
                    int length4 = (objArr2 == true ? 1 : 0).length;
                    if (length > 0) {
                        this.values.put("preInstall", str4);
                    }
                } else {
                    if (str4.length() > 0) {
                        z3 = true;
                    }
                    if (z3) {
                        this.values.put("preInstall", str4);
                    }
                }
            }
        }
        throw th;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002d  */
    /* JADX WARN: Code duplicated, block: B:16:0x002f A[Catch: all -> 0x0076, TRY_ENTER, TryCatch #1 {all -> 0x0076, blocks: (B:3:0x0001, B:8:0x0011, B:13:0x001c, B:16:0x002f, B:21:0x003e, B:23:0x0047, B:30:0x005d, B:31:0x0065), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:18:0x0037  */
    /* JADX WARN: Code duplicated, block: B:19:0x003a  */
    /* JADX WARN: Code duplicated, block: B:21:0x003e A[Catch: all -> 0x0076, TryCatch #1 {all -> 0x0076, blocks: (B:3:0x0001, B:8:0x0011, B:13:0x001c, B:16:0x002f, B:21:0x003e, B:23:0x0047, B:30:0x005d, B:31:0x0065), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:23:0x0047 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:3:0x0001, B:8:0x0011, B:13:0x001c, B:16:0x002f, B:21:0x003e, B:23:0x0047, B:30:0x005d, B:31:0x0065), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:28:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x005d A[Catch: all -> 0x0076, TRY_ENTER, TryCatch #1 {all -> 0x0076, blocks: (B:3:0x0001, B:8:0x0011, B:13:0x001c, B:16:0x002f, B:21:0x003e, B:23:0x0047, B:30:0x005d, B:31:0x0065), top: B:42:0x0001 }] */
    /* JADX WARN: Code duplicated, block: B:31:0x0065 A[Catch: all -> 0x0076, TRY_LEAVE, TryCatch #1 {all -> 0x0076, blocks: (B:3:0x0001, B:8:0x0011, B:13:0x001c, B:16:0x002f, B:21:0x003e, B:23:0x0047, B:30:0x005d, B:31:0x0065), top: B:42:0x0001 }] */
    private synchronized void AFInAppEventType(String str, String str2, String str3, String str4) {
        int i;
        char c;
        try {
            this.values.put("sdk_version", str);
            if (!(str2 == null)) {
                if (!(str2.length() <= 0)) {
                    this.values.put("devkey", str2);
                    int i2 = AFVersionDeclaration + 83;
                    afWarnLog = i2 % 128;
                    int i3 = i2 % 2;
                    if (str3 != null) {
                        if (str3.length() > 0) {
                            c = 11;
                        } else {
                            c = '\f';
                        }
                        if (c != '\f') {
                            this.values.put("originalAppsFlyerId", str3);
                        }
                    }
                    if (str4 != null) {
                        i = AFVersionDeclaration + 5;
                        afWarnLog = i % 128;
                        if (i % 2 == 0) {
                            this.values.put("uid", str4);
                        } else {
                            this.values.put("uid", str4);
                            Object obj = null;
                            super.hashCode();
                        }
                    }
                } else {
                    if (str3 != null) {
                        if (str3.length() > 0) {
                            c = 11;
                        } else {
                            c = '\f';
                        }
                        if (c != '\f') {
                            this.values.put("originalAppsFlyerId", str3);
                        }
                    }
                    if (str4 != null) {
                        i = AFVersionDeclaration + 5;
                        afWarnLog = i % 128;
                        if (i % 2 == 0) {
                            this.values.put("uid", str4);
                        } else {
                            this.values.put("uid", str4);
                            Object obj2 = null;
                            super.hashCode();
                        }
                    }
                }
            } else {
                if (str3 != null) {
                    if (str3.length() > 0) {
                        c = 11;
                    } else {
                        c = '\f';
                    }
                    if (c != '\f') {
                        this.values.put("originalAppsFlyerId", str3);
                    }
                }
                if (str4 != null && str4.length() > 0) {
                    i = AFVersionDeclaration + 5;
                    afWarnLog = i % 128;
                    if (i % 2 == 0) {
                        this.values.put("uid", str4);
                    } else {
                        this.values.put("uid", str4);
                        Object obj3 = null;
                        super.hashCode();
                    }
                }
            }
            throw th;
        } catch (Throwable unused) {
        }
    }

    public final void AFInAppEventParameterName(String str, String str2) {
        int i = afWarnLog + 43;
        AFVersionDeclaration = i % 128;
        if ((i % 2 == 0 ? '\b' : '\f') != '\f') {
            String[] strArr = new String[0];
            strArr[0] = str2;
            valueOf("server_request", str, strArr);
        } else {
            valueOf("server_request", str, str2);
        }
        int i2 = afWarnLog + 71;
        AFVersionDeclaration = i2 % 128;
        int i3 = i2 % 2;
    }

    private static String AFInAppEventParameterName(String str, byte b2, int i) {
        String str2;
        Object charArray = str;
        if (str != null) {
            charArray = str.toCharArray();
        }
        char[] cArr = (char[]) charArray;
        synchronized (dt.AFLogger) {
            char[] cArr2 = afDebugLog;
            char c = afErrorLog;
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

    public final void AFKeystoreWrapper(String str, int i, String str2) {
        int i2 = AFVersionDeclaration + 99;
        afWarnLog = i2 % 128;
        if (i2 % 2 == 0) {
            valueOf("server_response", str, String.valueOf(i), str2);
        } else {
            valueOf("server_response", str, str2, String.valueOf(i));
        }
    }

    public final void AFKeystoreWrapper(String str, String str2) {
        int i = AFVersionDeclaration + 107;
        afWarnLog = i % 128;
        int i2 = i % 2;
        String[] strArr = {str2};
        Object[] objArr = null;
        valueOf((String) null, str, strArr);
        int i3 = afWarnLog + 63;
        AFVersionDeclaration = i3 % 128;
        if (i3 % 2 == 0) {
            int length = objArr.length;
        }
    }

    private static String[] AFKeystoreWrapper(String str, StackTraceElement[] stackTraceElementArr) {
        int i = AFVersionDeclaration + 79;
        afWarnLog = i % 128;
        int i2 = i % 2;
        int i3 = 1;
        if ((stackTraceElementArr == null ? 'J' : 'X') != 'X') {
            int i4 = AFVersionDeclaration + 119;
            afWarnLog = i4 % 128;
            int i5 = i4 % 2;
            return new String[]{str};
        }
        String[] strArr = new String[stackTraceElementArr.length + 1];
        strArr[0] = str;
        while (true) {
            if ((i3 < stackTraceElementArr.length ? (char) 2 : (char) 5) != 2) {
                return strArr;
            }
            strArr[i3] = stackTraceElementArr[i3].toString();
            i3++;
            int i6 = afWarnLog + 33;
            AFVersionDeclaration = i6 % 128;
            int i7 = i6 % 2;
        }
    }

    private synchronized void AFInAppEventType(String str, PackageManager packageManager) {
        int i = AFVersionDeclaration + 31;
        afWarnLog = i % 128;
        int i2 = i % 2;
        AppsFlyerProperties appsFlyerProperties = AppsFlyerProperties.getInstance();
        String string = appsFlyerProperties.getString("remote_debug_static_data");
        this.values.clear();
        if (string != null) {
            try {
                this.values.putAll(k.AFInAppEventParameterName(new JSONObject(string)));
            } catch (Throwable unused) {
            }
        } else {
            ab abVarAFKeystoreWrapper = ab.AFKeystoreWrapper();
            valueOf(appsFlyerProperties.getString("advertiserId"), abVarAFKeystoreWrapper.afRDLog, abVarAFKeystoreWrapper.afDebugLog);
            StringBuilder sb = new StringBuilder("6.6.1.");
            sb.append(ab.valueOf);
            AFInAppEventType(sb.toString(), abVarAFKeystoreWrapper.values().afRDLog().AFKeystoreWrapper, appsFlyerProperties.getString("KSAppsFlyerId"), appsFlyerProperties.getString("uid"));
            try {
                int i3 = packageManager.getPackageInfo(str, 0).versionCode;
                values(str, String.valueOf(i3), appsFlyerProperties.getString(AppsFlyerProperties.CHANNEL), appsFlyerProperties.getString("preInstallName"));
                int i4 = AFVersionDeclaration + 105;
                afWarnLog = i4 % 128;
                int i5 = i4 % 2;
            } catch (Throwable unused2) {
            }
            appsFlyerProperties.set("remote_debug_static_data", new JSONObject(this.values).toString());
        }
        this.values.put("launch_counter", this.afInfoLog);
    }

    final void valueOf(String str, String... strArr) {
        int i = afWarnLog + 117;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        valueOf("public_api_call", str, strArr);
        int i3 = afWarnLog + 15;
        AFVersionDeclaration = i3 % 128;
        if (i3 % 2 == 0) {
            int i4 = 30 / 0;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x003b, code lost:
    
        if (r0 >= 98304) goto L33;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private synchronized void valueOf(java.lang.String r4, java.lang.String r5, java.lang.String... r6) {
        /*
            r3 = this;
            monitor-enter(r3)
            int r0 = com.appsflyer.internal.aj.AFVersionDeclaration     // Catch: java.lang.Throwable -> Lc4
            r1 = 87
            int r0 = r0 + r1
            int r2 = r0 % 128
            com.appsflyer.internal.aj.afWarnLog = r2     // Catch: java.lang.Throwable -> Lc4
            int r0 = r0 % 2
            boolean r0 = r3.AFLogger()     // Catch: java.lang.Throwable -> Lc4
            r2 = 20
            if (r0 == 0) goto L15
            goto L17
        L15:
            r1 = 20
        L17:
            if (r1 == r2) goto Lc2
            int r0 = com.appsflyer.internal.aj.AFVersionDeclaration     // Catch: java.lang.Throwable -> Lc4
            int r0 = r0 + 3
            int r1 = r0 % 128
            com.appsflyer.internal.aj.afWarnLog = r1     // Catch: java.lang.Throwable -> Lc4
            int r0 = r0 % 2
            r1 = 18
            if (r0 == 0) goto L2a
            r0 = 18
            goto L2c
        L2a:
            r0 = 40
        L2c:
            r2 = 98304(0x18000, float:1.37753E-40)
            if (r0 == r1) goto L37
            int r0 = r3.AFInAppEventParameterName     // Catch: java.lang.Throwable -> Lc4
            if (r0 < r2) goto L3f
            goto Lc2
        L37:
            int r0 = r3.AFInAppEventParameterName     // Catch: java.lang.Throwable -> Lc4
            r1 = 0
            int r1 = r1.length     // Catch: java.lang.Throwable -> Lc0
            if (r0 < r2) goto L3f
            goto Lc2
        L3f:
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r2 = ", "
            java.lang.String r6 = android.text.TextUtils.join(r2, r6)     // Catch: java.lang.Throwable -> Lbe
            if (r4 == 0) goto L80
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbe
            r2.<init>()     // Catch: java.lang.Throwable -> Lbe
            r2.append(r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = " "
            r2.append(r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Lbe
            long r0 = r0.getId()     // Catch: java.lang.Throwable -> Lbe
            r2.append(r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = " _/AppsFlyer_6.6.1 ["
            r2.append(r0)     // Catch: java.lang.Throwable -> Lbe
            r2.append(r4)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = "] "
            r2.append(r4)     // Catch: java.lang.Throwable -> Lbe
            r2.append(r5)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = " "
            r2.append(r4)     // Catch: java.lang.Throwable -> Lbe
            r2.append(r6)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = r2.toString()     // Catch: java.lang.Throwable -> Lbe
            goto Lac
        L80:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbe
            r4.<init>()     // Catch: java.lang.Throwable -> Lbe
            r4.append(r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = " "
            r4.append(r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.Thread r0 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> Lbe
            long r0 = r0.getId()     // Catch: java.lang.Throwable -> Lbe
            r4.append(r0)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r0 = " "
            r4.append(r0)     // Catch: java.lang.Throwable -> Lbe
            r4.append(r5)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r5 = "/AppsFlyer_6.6.1 "
            r4.append(r5)     // Catch: java.lang.Throwable -> Lbe
            r4.append(r6)     // Catch: java.lang.Throwable -> Lbe
            java.lang.String r4 = r4.toString()     // Catch: java.lang.Throwable -> Lbe
        Lac:
            java.util.List<java.lang.String> r5 = r3.AFInAppEventType     // Catch: java.lang.Throwable -> Lbe
            r5.add(r4)     // Catch: java.lang.Throwable -> Lbe
            int r5 = r3.AFInAppEventParameterName     // Catch: java.lang.Throwable -> Lbe
            int r4 = r4.length()     // Catch: java.lang.Throwable -> Lbe
            int r4 = r4 << 1
            int r5 = r5 + r4
            r3.AFInAppEventParameterName = r5     // Catch: java.lang.Throwable -> Lbe
            monitor-exit(r3)
            return
        Lbe:
            monitor-exit(r3)
            return
        Lc0:
            r4 = move-exception
            throw r4     // Catch: java.lang.Throwable -> Lc4
        Lc2:
            monitor-exit(r3)
            return
        Lc4:
            r4 = move-exception
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.appsflyer.internal.aj.valueOf(java.lang.String, java.lang.String, java.lang.String[]):void");
    }

    final synchronized void AFKeystoreWrapper() {
        int i = afWarnLog + 33;
        AFVersionDeclaration = i % 128;
        int i2 = i % 2;
        this.valueOf = false;
        afInfoLog();
        int i3 = afWarnLog + 37;
        AFVersionDeclaration = i3 % 128;
        int i4 = i3 % 2;
    }
}

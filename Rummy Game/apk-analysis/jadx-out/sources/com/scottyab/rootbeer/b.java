package com.scottyab.rootbeer;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.Scanner;

/* JADX INFO: compiled from: RootBeer.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5184b = true;

    public b(Context context) {
        this.a = context;
    }

    private boolean m(List<String> list) {
        PackageManager packageManager = this.a.getPackageManager();
        boolean z = false;
        for (String str : list) {
            try {
                packageManager.getPackageInfo(str, 0);
                com.scottyab.rootbeer.c.a.b(str + " ROOT management app detected!");
                z = true;
            } catch (PackageManager.NameNotFoundException unused) {
            }
        }
        return z;
    }

    private String[] p() {
        try {
            InputStream inputStream = Runtime.getRuntime().exec("mount").getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new Scanner(inputStream).useDelimiter("\\A").next().split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        } catch (IOException | NoSuchElementException e2) {
            com.scottyab.rootbeer.c.a.a(e2);
            return null;
        }
    }

    private String[] q() {
        try {
            InputStream inputStream = Runtime.getRuntime().exec("getprop").getInputStream();
            if (inputStream == null) {
                return null;
            }
            return new Scanner(inputStream).useDelimiter("\\A").next().split(ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE);
        } catch (IOException | NoSuchElementException e2) {
            com.scottyab.rootbeer.c.a.a(e2);
            return null;
        }
    }

    public boolean a() {
        return new RootBeerNative().a();
    }

    public boolean b(String str) {
        boolean z = false;
        for (String str2 : a.a()) {
            String str3 = str2 + str;
            if (new File(str2, str).exists()) {
                com.scottyab.rootbeer.c.a.f(str3 + " binary detected!");
                z = true;
            }
        }
        return z;
    }

    public boolean c() {
        HashMap map = new HashMap();
        map.put("ro.debuggable", com.gameskraft.rummyculture.BuildConfig.DISABLE_CONSOLE);
        map.put("ro.secure", "0");
        String[] strArrQ = q();
        if (strArrQ == null) {
            return false;
        }
        boolean z = false;
        for (String str : strArrQ) {
            for (String str2 : map.keySet()) {
                if (str.contains(str2)) {
                    String str3 = "[" + ((String) map.get(str2)) + "]";
                    if (str.contains(str3)) {
                        com.scottyab.rootbeer.c.a.f(str2 + " = " + str3 + " detected!");
                        z = true;
                    }
                }
            }
        }
        return z;
    }

    public boolean d() {
        return b("magisk");
    }

    public boolean e() {
        String str;
        String strReplace;
        String[] strArr;
        String[] strArrP = p();
        if (strArrP == null) {
            return false;
        }
        int i = Build.VERSION.SDK_INT;
        int length = strArrP.length;
        int i2 = 0;
        boolean z = false;
        while (i2 < length) {
            String str2 = strArrP[i2];
            String[] strArrSplit = str2.split(" ");
            int i3 = 23;
            if ((i > 23 || strArrSplit.length >= 4) && (i <= 23 || strArrSplit.length >= 6)) {
                if (i > 23) {
                    str = strArrSplit[2];
                    strReplace = strArrSplit[5];
                } else {
                    str = strArrSplit[1];
                    strReplace = strArrSplit[3];
                }
                String[] strArr2 = a.d;
                int length2 = strArr2.length;
                int i4 = 0;
                while (i4 < length2) {
                    String str3 = strArr2[i4];
                    if (!str.equalsIgnoreCase(str3)) {
                        strArr = strArrP;
                        break;
                    }
                    if (Build.VERSION.SDK_INT > i3) {
                        strReplace = strReplace.replace("(", "").replace(")", "");
                    }
                    String[] strArrSplit2 = strReplace.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    int length3 = strArrSplit2.length;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= length3) {
                            strArr = strArrP;
                            break;
                            break;
                        }
                        strArr = strArrP;
                        if (strArrSplit2[i5].equalsIgnoreCase("rw")) {
                            com.scottyab.rootbeer.c.a.f(str3 + " path is mounted with rw permissions! " + str2);
                            z = true;
                            break;
                        }
                        i5++;
                        strArrP = strArr;
                    }
                    i4++;
                    strArrP = strArr;
                    i3 = 23;
                }
            } else {
                com.scottyab.rootbeer.c.a.b("Error formatting mount line: " + str2);
            }
            i2++;
            strArrP = strArrP;
        }
        return z;
    }

    public boolean f() {
        if (!a()) {
            com.scottyab.rootbeer.c.a.b("We could not load the native library to test for root");
            return false;
        }
        String[] strArrA = a.a();
        int length = strArrA.length;
        String[] strArr = new String[length];
        for (int i = 0; i < length; i++) {
            strArr[i] = strArrA[i] + "su";
        }
        RootBeerNative rootBeerNative = new RootBeerNative();
        try {
            rootBeerNative.setLogDebugMessages(this.f5184b);
            return rootBeerNative.checkForRoot(strArr) > 0;
        } catch (UnsatisfiedLinkError unused) {
            return false;
        }
    }

    public boolean g() {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"which", "su"});
            boolean z = new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null;
            if (processExec != null) {
                processExec.destroy();
            }
            return z;
        } catch (Throwable unused) {
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    public boolean h() {
        return i(null);
    }

    public boolean i(String[] strArr) {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(Arrays.asList(a.f5183b));
        if (strArr != null && strArr.length > 0) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return m(arrayList);
    }

    public boolean j() {
        return k(null);
    }

    public boolean k(String[] strArr) {
        ArrayList arrayList = new ArrayList(Arrays.asList(a.a));
        if (strArr != null && strArr.length > 0) {
            arrayList.addAll(Arrays.asList(strArr));
        }
        return m(arrayList);
    }

    public boolean l() {
        String str = Build.TAGS;
        return str != null && str.contains("test-keys");
    }

    public boolean n() {
        return j() || h() || b("su") || c() || e() || l() || g() || f() || d();
    }

    @Deprecated
    public boolean o() {
        return n();
    }
}

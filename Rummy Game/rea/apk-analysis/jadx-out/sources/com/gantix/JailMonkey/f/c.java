package com.gantix.JailMonkey.f;

import java.io.File;

/* JADX INFO: compiled from: LessThan23.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements a {
    private static boolean b(String str) {
        try {
            return Runtime.getRuntime().exec(str).waitFor() == 0;
        } catch (Exception unused) {
            return false;
        }
    }

    private static boolean c() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        for (int i = 0; i < 9; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.gantix.JailMonkey.f.a
    public boolean a() {
        return b("/system/xbin/which su") || c();
    }
}

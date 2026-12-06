package com.gantix.JailMonkey.f;

import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;

/* JADX INFO: compiled from: GreaterThan23.java */
/* JADX INFO: loaded from: classes2.dex */
public class b implements a {
    private boolean b() {
        String[] strArr = {"/system/app/Superuser.apk", "/sbin/su", "/system/bin/su", "/system/xbin/su", "/data/local/xbin/su", "/data/local/bin/su", "/system/sd/xbin/su", "/system/bin/failsafe/su", "/data/local/su"};
        for (int i = 0; i < 9; i++) {
            if (new File(strArr[i]).exists()) {
                return true;
            }
        }
        return false;
    }

    private boolean c() {
        Process processExec = null;
        try {
            processExec = Runtime.getRuntime().exec(new String[]{"/system/xbin/which", "su"});
            if (new BufferedReader(new InputStreamReader(processExec.getInputStream())).readLine() != null) {
                if (processExec != null) {
                    processExec.destroy();
                }
                return true;
            }
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        } catch (Throwable unused) {
            if (processExec != null) {
                processExec.destroy();
            }
            return false;
        }
    }

    @Override // com.gantix.JailMonkey.f.a
    public boolean a() {
        return b() || c();
    }
}

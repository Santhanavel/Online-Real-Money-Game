package com.appsflyer.internal;

import android.content.Context;
import android.content.SharedPreferences;
import com.appsflyer.AFLogger;
import com.appsflyer.AppsFlyerProperties;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.WeakReference;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes.dex */
public final class ag {
    private static String AFKeystoreWrapper;

    private static String valueOf(File file) throws Throwable {
        byte[] bArr;
        RandomAccessFile randomAccessFile = null;
        byte[] bArr2 = null;
        randomAccessFile = null;
        try {
            try {
                RandomAccessFile randomAccessFile2 = new RandomAccessFile(file, "r");
                try {
                    bArr2 = new byte[(int) randomAccessFile2.length()];
                    randomAccessFile2.readFully(bArr2);
                    randomAccessFile2.close();
                    try {
                        randomAccessFile2.close();
                    } catch (IOException e2) {
                        AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e2);
                    }
                } catch (IOException e3) {
                    e = e3;
                    bArr = bArr2;
                    randomAccessFile = randomAccessFile2;
                    AFLogger.afErrorLog("Exception while reading InstallationFile: ", e);
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e4) {
                            AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e4);
                        }
                    }
                    bArr2 = bArr;
                } catch (Throwable th) {
                    th = th;
                    randomAccessFile = randomAccessFile2;
                    if (randomAccessFile != null) {
                        try {
                            randomAccessFile.close();
                        } catch (IOException e5) {
                            AFLogger.afErrorLog("Exception while trying to close the InstallationFile", e5);
                        }
                    }
                    throw th;
                }
            } catch (IOException e6) {
                e = e6;
                bArr = null;
            }
            if (bArr2 == null) {
                bArr2 = new byte[0];
            }
            return new String(bArr2);
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public static synchronized String values(WeakReference<Context> weakReference) {
        if (weakReference.get() == null) {
            return AFKeystoreWrapper;
        }
        if (AFKeystoreWrapper == null) {
            String string = null;
            if (weakReference.get() != null) {
                string = ab.values(weakReference.get()).getString("AF_INSTALLATION", null);
            }
            if (string != null) {
                AFKeystoreWrapper = string;
            } else {
                try {
                    File file = new File(weakReference.get().getFilesDir(), "AF_INSTALLATION");
                    if (file.exists()) {
                        AFKeystoreWrapper = valueOf(file);
                        file.delete();
                    } else {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        StringBuilder sb = new StringBuilder();
                        sb.append(jCurrentTimeMillis);
                        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                        sb.append(Math.abs(new SecureRandom().nextLong()));
                        AFKeystoreWrapper = sb.toString();
                    }
                    String str = AFKeystoreWrapper;
                    SharedPreferences.Editor editorEdit = ab.values(weakReference.get()).edit();
                    editorEdit.putString("AF_INSTALLATION", str);
                    editorEdit.apply();
                } catch (Exception e2) {
                    AFLogger.afErrorLog("Error getting AF unique ID", e2);
                }
            }
            if (AFKeystoreWrapper != null) {
                AppsFlyerProperties.getInstance().set("uid", AFKeystoreWrapper);
            }
        }
        return AFKeystoreWrapper;
    }
}

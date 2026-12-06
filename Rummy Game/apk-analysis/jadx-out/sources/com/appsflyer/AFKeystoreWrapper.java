package com.appsflyer;

import android.content.Context;
import android.os.Build;
import android.security.KeyPairGeneratorSpec;
import android.security.keystore.KeyGenParameterSpec;
import com.appsflyer.internal.ad;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.math.BigInteger;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.spec.AlgorithmParameterSpec;
import java.util.Calendar;
import java.util.Enumeration;
import javax.security.auth.x500.X500Principal;

/* JADX INFO: loaded from: classes.dex */
public class AFKeystoreWrapper {
    private Context AFInAppEventParameterName;
    public KeyStore values;
    public final Object AFInAppEventType = new Object();
    public String valueOf = "";
    public int AFKeystoreWrapper = 0;

    public AFKeystoreWrapper(Context context) {
        this.AFInAppEventParameterName = context;
        AFLogger.afInfoLog("Initialising KeyStore..");
        try {
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            this.values = keyStore;
            keyStore.load(null);
        } catch (IOException | KeyStoreException | NoSuchAlgorithmException | CertificateException e2) {
            AFLogger.afErrorLog("Couldn't load keystore instance of type: AndroidKeyStore", e2);
        }
    }

    private static boolean AFInAppEventType(String str) {
        return str.startsWith("com.appsflyer");
    }

    public final String AFInAppEventParameterName() {
        StringBuilder sb = new StringBuilder();
        sb.append("com.appsflyer,");
        synchronized (this.AFInAppEventType) {
            sb.append("KSAppsFlyerId=");
            sb.append(this.valueOf);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            sb.append("KSAppsFlyerRICounter=");
            sb.append(this.AFKeystoreWrapper);
        }
        return sb.toString();
    }

    public final boolean valueOf() {
        boolean z;
        synchronized (this.AFInAppEventType) {
            z = true;
            if (this.values != null) {
                try {
                    Enumeration<String> enumerationAliases = this.values.aliases();
                    while (enumerationAliases.hasMoreElements()) {
                        String strNextElement = enumerationAliases.nextElement();
                        if (strNextElement != null && AFInAppEventType(strNextElement)) {
                            String[] strArrSplit = strNextElement.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                            if (strArrSplit.length == 3) {
                                AFLogger.afInfoLog("Found a matching AF key with alias:\n".concat(String.valueOf(strNextElement)));
                                try {
                                    String[] strArrSplit2 = strArrSplit[1].trim().split("=");
                                    String[] strArrSplit3 = strArrSplit[2].trim().split("=");
                                    if (strArrSplit2.length == 2 && strArrSplit3.length == 2) {
                                        this.valueOf = strArrSplit2[1].trim();
                                        this.AFKeystoreWrapper = Integer.parseInt(strArrSplit3[1].trim());
                                    }
                                } catch (Throwable th) {
                                    th = th;
                                    StringBuilder sb = new StringBuilder("Couldn't list KeyStore Aliases: ");
                                    sb.append(th.getClass().getName());
                                    AFLogger.afErrorLog(sb.toString(), th);
                                }
                            }
                        }
                        StringBuilder sb2 = new StringBuilder("Couldn't list KeyStore Aliases: ");
                        sb2.append(th.getClass().getName());
                        AFLogger.afErrorLog(sb2.toString(), th);
                    }
                    z = false;
                } catch (Throwable th2) {
                    th = th2;
                    z = false;
                }
            } else {
                z = false;
            }
        }
        return z;
    }

    public final int values() {
        int i;
        synchronized (this.AFInAppEventType) {
            i = this.AFKeystoreWrapper;
        }
        return i;
    }

    public final String AFInAppEventType() {
        String str;
        synchronized (this.AFInAppEventType) {
            str = this.valueOf;
        }
        return str;
    }

    public final void valueOf(String str) {
        AFLogger.afInfoLog("Creating a new key with alias: ".concat(String.valueOf(str)));
        try {
            Calendar calendar = Calendar.getInstance();
            Calendar calendar2 = Calendar.getInstance();
            calendar2.add(1, 5);
            AlgorithmParameterSpec algorithmParameterSpecBuild = null;
            synchronized (this.AFInAppEventType) {
                if (!this.values.containsAlias(str)) {
                    if (Build.VERSION.SDK_INT >= 23) {
                        algorithmParameterSpecBuild = new KeyGenParameterSpec.Builder(str, 3).setCertificateSubject(new X500Principal("CN=AndroidSDK, O=AppsFlyer")).setCertificateSerialNumber(BigInteger.ONE).setCertificateNotBefore(calendar.getTime()).setCertificateNotAfter(calendar2.getTime()).build();
                    } else if (Build.VERSION.SDK_INT >= 18 && !ad.values()) {
                        algorithmParameterSpecBuild = new KeyPairGeneratorSpec.Builder(this.AFInAppEventParameterName).setAlias(str).setSubject(new X500Principal("CN=AndroidSDK, O=AppsFlyer")).setSerialNumber(BigInteger.ONE).setStartDate(calendar.getTime()).setEndDate(calendar2.getTime()).build();
                    }
                    KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                    keyPairGenerator.initialize(algorithmParameterSpecBuild);
                    keyPairGenerator.generateKeyPair();
                } else {
                    AFLogger.afInfoLog("Alias already exists: ".concat(String.valueOf(str)));
                }
            }
        } catch (Throwable th) {
            StringBuilder sb = new StringBuilder("Exception ");
            sb.append(th.getMessage());
            sb.append(" occurred");
            AFLogger.afErrorLog(sb.toString(), th);
        }
    }
}

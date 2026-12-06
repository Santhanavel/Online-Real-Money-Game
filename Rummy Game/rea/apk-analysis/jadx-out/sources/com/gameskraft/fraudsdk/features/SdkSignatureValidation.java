package com.gameskraft.fraudsdk.features;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.Base64;
import com.gameskraft.fraudsdk.helpers.HelperFuntions;
import in.juspay.hypersdk.core.Labels;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.PrintStream;
import java.io.RandomAccessFile;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;
import java.util.zip.ZipInputStream;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.q;
import kotlin.text.d;
import kotlin.u.d.l;

/* JADX INFO: compiled from: SdkSignatureValidation.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class SdkSignatureValidation {
    private final Context context;

    public SdkSignatureValidation(Context context) {
        l.e(context, "appContext");
        this.context = context;
    }

    public final String createSignature(byte[] bArr, String str) throws NoSuchAlgorithmException, InvalidKeyException {
        l.e(bArr, Labels.Device.DATA);
        l.e(str, "key");
        Mac mac = Mac.getInstance("HmacSHA256");
        byte[] bytes = str.getBytes(d.f5844b);
        l.d(bytes, "this as java.lang.String).getBytes(charset)");
        mac.init(new SecretKeySpec(bytes, "HmacSHA256"));
        if (Build.VERSION.SDK_INT <= 25) {
            return Base64.decode(mac.doFinal(bArr), 0).toString();
        }
        String strEncodeToString = java.util.Base64.getEncoder().encodeToString(mac.doFinal(bArr));
        l.d(strEncodeToString, "getEncoder().encodeToStr…sha256Hmac.doFinal(data))");
        return strEncodeToString;
    }

    public final List<String> getAppPaths() {
        List<ApplicationInfo> installedApplications = this.context.getPackageManager().getInstalledApplications(128);
        l.d(installedApplications, "pm.getInstalledApplicati…ageManager.GET_META_DATA)");
        ArrayList arrayList = new ArrayList();
        for (ApplicationInfo applicationInfo : installedApplications) {
            System.out.print((Object) applicationInfo.packageName);
            System.out.print((Object) applicationInfo.sourceDir);
            String str = applicationInfo.sourceDir;
            l.d(str, "packageInfo.sourceDir");
            arrayList.add(str);
        }
        return arrayList;
    }

    public final byte[] getFile(String str) {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(str, "r");
            byte[] bArr = new byte[(int) randomAccessFile.length()];
            randomAccessFile.readFully(bArr);
            return bArr;
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final String getSdkSignature() {
        try {
            String str = this.context.getApplicationInfo().sourceDir;
            byte[] bArrUnzipDex = unzipDex(getFile(str.toString()), str.toString());
            if (bArrUnzipDex != null) {
                return HelperFuntions.Companion.hash(bArrUnzipDex);
            }
            return null;
        } catch (Exception e2) {
            PrintStream printStream = System.out;
            e2.printStackTrace();
            printStream.print(q.a);
            return null;
        }
    }

    public final byte[] unzipDex(byte[] bArr, String str) {
        try {
            ZipFile zipFile = new ZipFile(str);
            ZipInputStream zipInputStream = new ZipInputStream(new ByteArrayInputStream(bArr));
            ZipEntry nextEntry = zipInputStream.getNextEntry();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (nextEntry != null) {
                String name = nextEntry.getName();
                l.d(name, "entryName");
                if (kotlin.text.q.G(name, "classes", false, 2, null)) {
                    InputStream inputStream = zipFile.getInputStream(nextEntry);
                    byte[] bArr2 = new byte[16384];
                    while (true) {
                        int i = inputStream.read(bArr2, 0, 16384);
                        if (i == -1) {
                            break;
                        }
                        byteArrayOutputStream.write(bArr2, 0, i);
                    }
                    nextEntry = zipInputStream.getNextEntry();
                } else {
                    nextEntry = zipInputStream.getNextEntry();
                }
            }
            byteArrayOutputStream.flush();
            return byteArrayOutputStream.toByteArray();
        } catch (IOException e2) {
            e2.printStackTrace();
            return null;
        }
    }
}

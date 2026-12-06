package com.microsoft.codepush.react;

import android.os.Build;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLConnection;
import java.nio.ByteBuffer;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONObject;

/* JADX INFO: compiled from: CodePushUpdateManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private String a;

    public d(String str) {
        this.a = str;
    }

    private String d() {
        String strA = f.a(j(), "CodePush");
        return a.v() ? f.a(strA, "TestPackages") : strA;
    }

    private String j() {
        return this.a;
    }

    private String o() {
        return f.a(d(), "codepush.json");
    }

    private String p() {
        return f.a(d(), "unzipped");
    }

    public void a() {
        i.b(d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v15, types: [java.io.FileOutputStream, java.io.OutputStream] */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [java.io.FileOutputStream] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.io.BufferedOutputStream] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.io.BufferedOutputStream] */
    public void b(String str, String str2) throws IOException {
        ?? fileOutputStream;
        HttpURLConnection httpURLConnection;
        BufferedInputStream bufferedInputStream;
        ?? bufferedOutputStream;
        MalformedURLException e2;
        ?? r1 = 0;
        r1 = 0;
        r1 = 0;
        r1 = 0;
        try {
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            try {
                bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                try {
                    File file = new File(f(str2));
                    file.delete();
                    fileOutputStream = new FileOutputStream(file);
                    try {
                        bufferedOutputStream = new BufferedOutputStream(fileOutputStream, 262144);
                        try {
                            try {
                                byte[] bArr = new byte[262144];
                                while (true) {
                                    int i = bufferedInputStream.read(bArr, 0, 262144);
                                    if (i < 0) {
                                        try {
                                            break;
                                        } catch (IOException e3) {
                                            throw new c("Error closing IO resources.", e3);
                                        }
                                    }
                                    bufferedOutputStream.write(bArr, 0, i);
                                    th = th;
                                    r1 = bufferedOutputStream;
                                    if (r1 != 0) {
                                        try {
                                            r1.close();
                                        } catch (IOException e4) {
                                            throw new c("Error closing IO resources.", e4);
                                        }
                                    }
                                    if (fileOutputStream != 0) {
                                        fileOutputStream.close();
                                    }
                                    if (bufferedInputStream != null) {
                                        bufferedInputStream.close();
                                    }
                                    if (httpURLConnection != null) {
                                        httpURLConnection.disconnect();
                                    }
                                    throw th;
                                }
                                bufferedOutputStream.close();
                                fileOutputStream.close();
                                bufferedInputStream.close();
                                if (httpURLConnection != null) {
                                    httpURLConnection.disconnect();
                                }
                            } catch (MalformedURLException e5) {
                                e2 = e5;
                                throw new CodePushMalformedDataException(str, e2);
                            }
                        } catch (Throwable th) {
                            th = th;
                            r1 = bufferedOutputStream;
                        }
                    } catch (MalformedURLException e6) {
                        bufferedOutputStream = 0;
                        e2 = e6;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (MalformedURLException e7) {
                    e = e7;
                    bufferedOutputStream = 0;
                    e2 = e;
                    fileOutputStream = bufferedOutputStream;
                    throw new CodePushMalformedDataException(str, e2);
                } catch (Throwable th3) {
                    th = th3;
                    fileOutputStream = 0;
                }
            } catch (MalformedURLException e8) {
                e = e8;
                bufferedInputStream = null;
                bufferedOutputStream = bufferedInputStream;
                e2 = e;
                fileOutputStream = bufferedOutputStream;
                throw new CodePushMalformedDataException(str, e2);
            } catch (Throwable th4) {
                th = th4;
                fileOutputStream = 0;
                bufferedInputStream = null;
            }
        } catch (MalformedURLException e9) {
            e = e9;
            httpURLConnection = null;
            bufferedInputStream = null;
        } catch (Throwable th5) {
            th = th5;
            fileOutputStream = 0;
            httpURLConnection = null;
            bufferedInputStream = null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:139:0x0278 A[Catch: IOException -> 0x0274, TryCatch #4 {IOException -> 0x0274, blocks: (B:135:0x0270, B:139:0x0278, B:141:0x027d, B:143:0x0282), top: B:150:0x0270 }] */
    /* JADX WARN: Code duplicated, block: B:141:0x027d A[Catch: IOException -> 0x0274, TryCatch #4 {IOException -> 0x0274, blocks: (B:135:0x0270, B:139:0x0278, B:141:0x027d, B:143:0x0282), top: B:150:0x0270 }] */
    /* JADX WARN: Code duplicated, block: B:143:0x0282 A[Catch: IOException -> 0x0274, TRY_LEAVE, TryCatch #4 {IOException -> 0x0274, blocks: (B:135:0x0270, B:139:0x0278, B:141:0x027d, B:143:0x0282), top: B:150:0x0270 }] */
    /* JADX WARN: Code duplicated, block: B:150:0x0270 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x00d1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:174:0x0107 A[EDGE_INSN: B:174:0x0107->B:46:0x0107 BREAK  A[LOOP:0: B:29:0x00b5->B:41:0x00ee], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:175:0x00db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:176:0x00de A[EDGE_INSN: B:176:0x00de->B:40:0x00de BREAK  A[LOOP:1: B:34:0x00c7->B:177:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:31:0x00c0  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:39:0x00db A[EDGE_INSN: B:39:0x00db->B:40:0x00de BREAK  A[LOOP:1: B:34:0x00c7->B:177:?], PHI: r8
  0x00db: PHI (r8v3 java.lang.String) = (r8v2 java.lang.String), (r8v6 java.lang.String) binds: [B:32:0x00c4, B:175:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:48:0x010d A[Catch: all -> 0x021b, MalformedURLException -> 0x021f, TRY_ENTER, TRY_LEAVE, TryCatch #17 {MalformedURLException -> 0x021f, all -> 0x021b, blocks: (B:28:0x00af, B:29:0x00b5, B:48:0x010d), top: B:168:0x00af }] */
    /* JADX WARN: Code duplicated, block: B:51:0x011b  */
    /* JADX WARN: Code duplicated, block: B:52:0x011d  */
    /* JADX WARN: Code duplicated, block: B:55:0x0129 A[Catch: IOException -> 0x01ed, TRY_LEAVE, TryCatch #8 {IOException -> 0x01ed, blocks: (B:53:0x011e, B:55:0x0129), top: B:154:0x011e }] */
    /* JADX WARN: Code duplicated, block: B:57:0x012e  */
    /* JADX WARN: Code duplicated, block: B:59:0x0144  */
    /* JADX WARN: Code duplicated, block: B:60:0x0156  */
    /* JADX WARN: Code duplicated, block: B:63:0x0166  */
    /* JADX WARN: Code duplicated, block: B:65:0x016c  */
    /* JADX WARN: Code duplicated, block: B:66:0x0177  */
    /* JADX WARN: Code duplicated, block: B:68:0x017b  */
    /* JADX WARN: Code duplicated, block: B:69:0x0181  */
    /* JADX WARN: Code duplicated, block: B:72:0x018a  */
    /* JADX WARN: Code duplicated, block: B:75:0x0195 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:76:0x0197  */
    /* JADX WARN: Code duplicated, block: B:77:0x01a0  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:81:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:82:0x01b5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x01b7  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c2  */
    /* JADX WARN: Code duplicated, block: B:87:0x01de  */
    /* JADX WARN: Code duplicated, block: B:93:0x01f6  */
    /* JADX WARN: Instruction removed from duplicated block: B:85:0x01c2, please report this as an issue */
    public void c(JSONObject jSONObject, String str, h hVar, String str2) throws IOException {
        BufferedInputStream bufferedInputStream;
        HttpURLConnection httpURLConnection;
        HttpURLConnection httpURLConnection2;
        FileOutputStream fileOutputStream;
        BufferedOutputStream bufferedOutputStream;
        long contentLength;
        File file;
        FileOutputStream fileOutputStream2;
        byte[] bArr;
        byte[] bArr2;
        long j;
        String str3;
        int i;
        String str4;
        boolean z;
        JSONObject jSONObject2;
        String str5;
        String strA;
        boolean zE;
        String str6;
        String strD;
        boolean z2;
        boolean zE2;
        String str7;
        int i2;
        int i3;
        String str8 = "Error closing IO resources.";
        BufferedOutputStream bufferedOutputStream2 = null;
        String strOptString = jSONObject.optString("packageHash", null);
        String strL = l(strOptString);
        String strA2 = f.a(strL, "app.json");
        if (i.e(strL)) {
            i.b(strL);
        }
        String strOptString2 = jSONObject.optString("downloadUrl", null);
        try {
            URL url = new URL(strOptString2);
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            try {
                if (Build.VERSION.SDK_INT >= 21) {
                    httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                    bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                    contentLength = httpURLConnection.getContentLength();
                    File file2 = new File(d());
                    file2.mkdirs();
                    file = new File(file2, "download.zip");
                    fileOutputStream2 = new FileOutputStream(file);
                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream2, 262144);
                    strOptString2 = strOptString2;
                    bArr = new byte[262144];
                    bArr2 = new byte[4];
                    j = 0;
                    while (true) {
                        str3 = strOptString;
                        i = bufferedInputStream.read(bArr, 0, 262144);
                        if (i >= 0) {
                            break;
                            break;
                        }
                        if (j < 4) {
                            str7 = strA2;
                            break;
                        }
                        i2 = 0;
                        while (true) {
                            if (i2 < i) {
                                str7 = strA2;
                                break;
                            }
                            i3 = ((int) j) + i2;
                            str7 = strA2;
                            if (i3 >= 4) {
                                break;
                                break;
                            } else {
                                bArr2[i3] = bArr[i2];
                                i2++;
                                strA2 = str7;
                            }
                        }
                        j += (long) i;
                        bufferedOutputStream.write(bArr, 0, i);
                        hVar.a(new g(contentLength, j));
                        strOptString = str3;
                        strA2 = str7;
                        fileOutputStream = fileOutputStream2;
                        httpURLConnection2 = httpURLConnection;
                        throw new CodePushMalformedDataException(strOptString2, e);
                    }
                    str4 = strA2;
                    if (contentLength != j) {
                        str8 = "Error closing IO resources.";
                        throw new c("Received " + j + " bytes, expected " + contentLength);
                    }
                    if (ByteBuffer.wrap(bArr2).getInt() == 1347093252) {
                        z = true;
                    } else {
                        z = false;
                    }
                    bufferedOutputStream.close();
                    fileOutputStream2.close();
                    bufferedInputStream.close();
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    if (z) {
                        String strP = p();
                        i.h(file, strP);
                        i.d(file);
                        strA = f.a(strP, "hotcodepush.json");
                        zE = i.e(strA);
                        if (zE) {
                            str6 = strL;
                            e.c(strA, g(), str6);
                            new File(strA).delete();
                        } else {
                            str6 = strL;
                        }
                        i.a(strP, str6);
                        i.c(strP);
                        strD = e.d(str6, str);
                        if (strD != null) {
                            throw new CodePushInvalidUpdateException("Update is invalid - A JS bundle file named \"" + str + "\" could not be found within the downloaded contents. Please check that you are releasing your CodePush updates using the exact same JS bundle file name that was shipped with your app's binary.");
                        }
                        if (i.e(str4)) {
                            str5 = str4;
                            new File(str5).delete();
                        } else {
                            str5 = str4;
                        }
                        if (zE) {
                            f.h("Applying diff update.");
                        } else {
                            f.h("Applying full update.");
                        }
                        if (str2 != null) {
                        }
                        zE2 = i.e(e.g(str6));
                        if (z2) {
                            if (zE2) {
                                throw new CodePushInvalidUpdateException("Error! Public key was provided but there is no JWT signature within app bundle to verify. Possible reasons, why that might happen: \n1. You've been released CodePush bundle update using version of CodePush CLI that is not support code signing.\n2. You've been released CodePush bundle update without providing --privateKeyPath option.");
                            }
                            e.k(str6, str3);
                            e.l(str6, str3, str2);
                        } else if (zE2) {
                            f.h("Warning! JWT signature exists in codepush update but code integrity check couldn't be performed because there is no public key configured. Please ensure that public key is properly configured within your application.");
                            e.k(str6, str3);
                        } else if (zE) {
                            e.k(str6, str3);
                        }
                        jSONObject2 = jSONObject;
                        f.k(jSONObject2, "bundlePath", strD);
                    } else {
                        jSONObject2 = jSONObject;
                        str5 = str4;
                        i.f(file, strL, str);
                    }
                    f.m(jSONObject2, str5);
                    return;
                    fileOutputStream = fileOutputStream2;
                    httpURLConnection2 = httpURLConnection;
                    throw new CodePushMalformedDataException(strOptString2, e);
                }
                try {
                    try {
                        if (url.toString().startsWith("https")) {
                            try {
                                ((HttpsURLConnection) httpURLConnection).setSSLSocketFactory(new l());
                            } catch (Exception e2) {
                                throw new c("Error set SSLSocketFactory. ", e2);
                            }
                        }
                        httpURLConnection.setRequestProperty("Accept-Encoding", "identity");
                        bufferedInputStream = new BufferedInputStream(httpURLConnection.getInputStream());
                        try {
                            try {
                                contentLength = httpURLConnection.getContentLength();
                                File file3 = new File(d());
                                file3.mkdirs();
                                file = new File(file3, "download.zip");
                                fileOutputStream2 = new FileOutputStream(file);
                                try {
                                    bufferedOutputStream = new BufferedOutputStream(fileOutputStream2, 262144);
                                    strOptString2 = strOptString2;
                                    try {
                                        bArr = new byte[262144];
                                        try {
                                            bArr2 = new byte[4];
                                            j = 0;
                                            while (true) {
                                                str3 = strOptString;
                                                i = bufferedInputStream.read(bArr, 0, 262144);
                                                if (i >= 0) {
                                                    break;
                                                }
                                                if (j < 4) {
                                                    str7 = strA2;
                                                    break;
                                                }
                                                i2 = 0;
                                                while (true) {
                                                    if (i2 < i) {
                                                        str7 = strA2;
                                                        break;
                                                    }
                                                    i3 = ((int) j) + i2;
                                                    str7 = strA2;
                                                    if (i3 >= 4) {
                                                        break;
                                                    }
                                                    try {
                                                        bArr2[i3] = bArr[i2];
                                                        i2++;
                                                        strA2 = str7;
                                                    } catch (MalformedURLException e3) {
                                                        e = e3;
                                                        fileOutputStream = fileOutputStream2;
                                                        httpURLConnection2 = httpURLConnection;
                                                        str8 = "Error closing IO resources.";
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        fileOutputStream = fileOutputStream2;
                                                        bufferedOutputStream2 = bufferedOutputStream;
                                                        str8 = "Error closing IO resources.";
                                                    }
                                                }
                                                j += (long) i;
                                                bufferedOutputStream.write(bArr, 0, i);
                                                hVar.a(new g(contentLength, j));
                                                strOptString = str3;
                                                strA2 = str7;
                                                fileOutputStream = fileOutputStream2;
                                                httpURLConnection2 = httpURLConnection;
                                                throw new CodePushMalformedDataException(strOptString2, e);
                                            }
                                            str4 = strA2;
                                            if (contentLength != j) {
                                                if (ByteBuffer.wrap(bArr2).getInt() == 1347093252) {
                                                    z = true;
                                                } else {
                                                    z = false;
                                                }
                                                try {
                                                    bufferedOutputStream.close();
                                                    fileOutputStream2.close();
                                                    bufferedInputStream.close();
                                                    if (httpURLConnection != null) {
                                                        httpURLConnection.disconnect();
                                                    }
                                                    if (z) {
                                                        String strP2 = p();
                                                        i.h(file, strP2);
                                                        i.d(file);
                                                        strA = f.a(strP2, "hotcodepush.json");
                                                        zE = i.e(strA);
                                                        if (zE) {
                                                            str6 = strL;
                                                            e.c(strA, g(), str6);
                                                            new File(strA).delete();
                                                        } else {
                                                            str6 = strL;
                                                        }
                                                        i.a(strP2, str6);
                                                        i.c(strP2);
                                                        strD = e.d(str6, str);
                                                        if (strD != null) {
                                                            throw new CodePushInvalidUpdateException("Update is invalid - A JS bundle file named \"" + str + "\" could not be found within the downloaded contents. Please check that you are releasing your CodePush updates using the exact same JS bundle file name that was shipped with your app's binary.");
                                                        }
                                                        if (i.e(str4)) {
                                                            str5 = str4;
                                                            new File(str5).delete();
                                                        } else {
                                                            str5 = str4;
                                                        }
                                                        if (zE) {
                                                            f.h("Applying diff update.");
                                                        } else {
                                                            f.h("Applying full update.");
                                                        }
                                                        z2 = str2 != null;
                                                        zE2 = i.e(e.g(str6));
                                                        if (z2) {
                                                            if (zE2) {
                                                                throw new CodePushInvalidUpdateException("Error! Public key was provided but there is no JWT signature within app bundle to verify. Possible reasons, why that might happen: \n1. You've been released CodePush bundle update using version of CodePush CLI that is not support code signing.\n2. You've been released CodePush bundle update without providing --privateKeyPath option.");
                                                            }
                                                            e.k(str6, str3);
                                                            e.l(str6, str3, str2);
                                                        } else if (zE2) {
                                                            f.h("Warning! JWT signature exists in codepush update but code integrity check couldn't be performed because there is no public key configured. Please ensure that public key is properly configured within your application.");
                                                            e.k(str6, str3);
                                                        } else if (zE) {
                                                            e.k(str6, str3);
                                                        }
                                                        jSONObject2 = jSONObject;
                                                        f.k(jSONObject2, "bundlePath", strD);
                                                    } else {
                                                        jSONObject2 = jSONObject;
                                                        str5 = str4;
                                                        i.f(file, strL, str);
                                                    }
                                                    f.m(jSONObject2, str5);
                                                    return;
                                                } catch (IOException e4) {
                                                    throw new c("Error closing IO resources.", e4);
                                                }
                                            }
                                            str8 = "Error closing IO resources.";
                                            try {
                                                throw new c("Received " + j + " bytes, expected " + contentLength);
                                            } catch (MalformedURLException e5) {
                                                e = e5;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                fileOutputStream = fileOutputStream2;
                                                bufferedOutputStream2 = bufferedOutputStream;
                                                if (bufferedOutputStream2 != null) {
                                                    try {
                                                        bufferedOutputStream2.close();
                                                    } catch (IOException e6) {
                                                        throw new c(str8, e6);
                                                    }
                                                }
                                                if (fileOutputStream != null) {
                                                    fileOutputStream.close();
                                                }
                                                if (bufferedInputStream != null) {
                                                    bufferedInputStream.close();
                                                }
                                                if (httpURLConnection != null) {
                                                    httpURLConnection.disconnect();
                                                }
                                                throw th;
                                            }
                                        } catch (MalformedURLException e7) {
                                            e = e7;
                                            str8 = "Error closing IO resources.";
                                        } catch (Throwable th3) {
                                            th = th3;
                                            str8 = "Error closing IO resources.";
                                        }
                                    } catch (MalformedURLException e8) {
                                        e = e8;
                                        str8 = "Error closing IO resources.";
                                    } catch (Throwable th4) {
                                        th = th4;
                                        str8 = "Error closing IO resources.";
                                    }
                                    fileOutputStream = fileOutputStream2;
                                } catch (MalformedURLException e9) {
                                    e = e9;
                                    str8 = "Error closing IO resources.";
                                    strOptString2 = strOptString2;
                                    fileOutputStream = fileOutputStream2;
                                    httpURLConnection2 = httpURLConnection;
                                    bufferedOutputStream = null;
                                } catch (Throwable th5) {
                                    th = th5;
                                    str8 = "Error closing IO resources.";
                                    fileOutputStream = fileOutputStream2;
                                    bufferedOutputStream2 = null;
                                }
                            } catch (MalformedURLException e10) {
                                e = e10;
                                str8 = "Error closing IO resources.";
                                strOptString2 = strOptString2;
                                httpURLConnection2 = httpURLConnection;
                                bufferedOutputStream = null;
                                fileOutputStream = null;
                            } catch (Throwable th6) {
                                th = th6;
                                bufferedOutputStream2 = null;
                                fileOutputStream = null;
                            }
                            throw new CodePushMalformedDataException(strOptString2, e);
                        } catch (Throwable th7) {
                            th = th7;
                            httpURLConnection = httpURLConnection2;
                            bufferedOutputStream2 = bufferedOutputStream;
                            if (bufferedOutputStream2 != null) {
                                bufferedOutputStream2.close();
                            }
                            if (fileOutputStream != null) {
                                fileOutputStream.close();
                            }
                            if (bufferedInputStream != null) {
                                bufferedInputStream.close();
                            }
                            if (httpURLConnection != null) {
                                httpURLConnection.disconnect();
                            }
                            throw th;
                        }
                    } catch (MalformedURLException e11) {
                        e = e11;
                        str8 = "Error closing IO resources.";
                        bufferedInputStream = null;
                        bufferedOutputStream = null;
                        fileOutputStream = null;
                        strOptString2 = strOptString2;
                    }
                } catch (Throwable th8) {
                    th = th8;
                    str8 = "Error closing IO resources.";
                    bufferedInputStream = null;
                    fileOutputStream = null;
                }
                httpURLConnection2 = httpURLConnection;
            } catch (MalformedURLException e12) {
                e = e12;
                httpURLConnection2 = httpURLConnection;
                bufferedInputStream = null;
                bufferedOutputStream = null;
                fileOutputStream = null;
                throw new CodePushMalformedDataException(strOptString2, e);
            } catch (Throwable th9) {
                th = th9;
                bufferedOutputStream2 = null;
                bufferedInputStream = null;
            }
        } catch (MalformedURLException e13) {
            e = e13;
            httpURLConnection2 = null;
        } catch (Throwable th10) {
            th = th10;
            bufferedOutputStream2 = null;
            bufferedInputStream = null;
            httpURLConnection = null;
        }
        if (bufferedOutputStream2 != null) {
            bufferedOutputStream2.close();
        }
        if (fileOutputStream != null) {
            fileOutputStream.close();
        }
        if (bufferedInputStream != null) {
            bufferedInputStream.close();
        }
        if (httpURLConnection != null) {
            httpURLConnection.disconnect();
        }
        throw th;
    }

    public JSONObject e() {
        String strH = h();
        if (strH == null) {
            return null;
        }
        return k(strH);
    }

    public String f(String str) {
        JSONObject jSONObjectE;
        String strG = g();
        if (strG == null || (jSONObjectE = e()) == null) {
            return null;
        }
        String strOptString = jSONObjectE.optString("bundlePath", null);
        return strOptString == null ? f.a(strG, str) : f.a(strG, strOptString);
    }

    public String g() {
        String strOptString = i().optString("currentPackage", null);
        if (strOptString == null) {
            return null;
        }
        return l(strOptString);
    }

    public String h() {
        return i().optString("currentPackage", null);
    }

    public JSONObject i() {
        String strO = o();
        if (!i.e(strO)) {
            return new JSONObject();
        }
        try {
            return f.f(strO);
        } catch (IOException e2) {
            throw new c("Error getting current package info", e2);
        }
    }

    public JSONObject k(String str) {
        try {
            return f.f(f.a(l(str), "app.json"));
        } catch (IOException unused) {
            return null;
        }
    }

    public String l(String str) {
        return f.a(d(), str);
    }

    public JSONObject m() {
        String strN = n();
        if (strN == null) {
            return null;
        }
        return k(strN);
    }

    public String n() {
        return i().optString("previousPackage", null);
    }

    public void q(JSONObject jSONObject, boolean z) {
        String strOptString = jSONObject.optString("packageHash", null);
        JSONObject jSONObjectI = i();
        String strOptString2 = jSONObjectI.optString("currentPackage", null);
        if (strOptString == null || !strOptString.equals(strOptString2)) {
            if (z) {
                String strG = g();
                if (strG != null) {
                    i.b(strG);
                }
            } else {
                String strN = n();
                if (strN != null && !strN.equals(strOptString)) {
                    i.b(l(strN));
                }
                f.k(jSONObjectI, "previousPackage", jSONObjectI.optString("currentPackage", null));
            }
            f.k(jSONObjectI, "currentPackage", strOptString);
            s(jSONObjectI);
        }
    }

    public void r() throws Throwable {
        JSONObject jSONObjectI = i();
        i.b(g());
        f.k(jSONObjectI, "currentPackage", jSONObjectI.optString("previousPackage", null));
        f.k(jSONObjectI, "previousPackage", null);
        s(jSONObjectI);
    }

    public void s(JSONObject jSONObject) throws Throwable {
        try {
            f.m(jSONObject, o());
        } catch (IOException e2) {
            throw new c("Error updating current package info", e2);
        }
    }
}

package com.airbnb.lottie.network;

import android.content.Context;
import androidx.core.util.d;
import com.airbnb.lottie.e;
import com.airbnb.lottie.f;
import com.airbnb.lottie.m;
import com.facebook.react.views.textinput.ReactEditTextInputConnectionWrapper;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.zip.ZipInputStream;

/* JADX INFO: compiled from: NetworkFetcher.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2082b;
    private final a c;

    private b(Context context, String str, String str2) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.f2082b = str;
        if (str2 == null) {
            this.c = null;
        } else {
            this.c = new a(applicationContext);
        }
    }

    private e a() {
        d<FileExtension, InputStream> dVarA;
        a aVar = this.c;
        if (aVar == null || (dVarA = aVar.a(this.f2082b)) == null) {
            return null;
        }
        FileExtension fileExtension = dVarA.a;
        InputStream inputStream = dVarA.f1255b;
        m<e> mVarR = fileExtension == FileExtension.ZIP ? f.r(new ZipInputStream(inputStream), this.f2082b) : f.h(inputStream, this.f2082b);
        if (mVarR.b() != null) {
            return mVarR.b();
        }
        return null;
    }

    private m<e> b() {
        try {
            return c();
        } catch (IOException e2) {
            return new m<>((Throwable) e2);
        }
    }

    private m<e> c() throws IOException {
        com.airbnb.lottie.u.d.a("Fetching " + this.f2082b);
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(this.f2082b).openConnection()));
        httpURLConnection.setRequestMethod("GET");
        try {
            httpURLConnection.connect();
            if (httpURLConnection.getErrorStream() == null && httpURLConnection.getResponseCode() == 200) {
                m<e> mVarG = g(httpURLConnection);
                StringBuilder sb = new StringBuilder();
                sb.append("Completed fetch from network. Success: ");
                sb.append(mVarG.b() != null);
                com.airbnb.lottie.u.d.a(sb.toString());
                return mVarG;
            }
            return new m<>((Throwable) new IllegalArgumentException("Unable to fetch " + this.f2082b + ". Failed with " + httpURLConnection.getResponseCode() + ReactEditTextInputConnectionWrapper.NEWLINE_RAW_VALUE + f(httpURLConnection)));
        } catch (Exception e2) {
            return new m<>((Throwable) e2);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public static m<e> e(Context context, String str, String str2) {
        return new b(context, str, str2).d();
    }

    private String f(HttpURLConnection httpURLConnection) throws IOException {
        httpURLConnection.getResponseCode();
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                try {
                    try {
                        String line = bufferedReader.readLine();
                        if (line != null) {
                            sb.append(line);
                            sb.append('\n');
                        } else {
                            try {
                                break;
                            } catch (Exception unused) {
                            }
                        }
                    } catch (Exception e2) {
                        throw e2;
                    }
                } catch (Throwable th) {
                    bufferedReader.close();
                    throw th;
                }
                bufferedReader.close();
            } catch (Exception unused2) {
            }
            throw th;
        }
        bufferedReader.close();
        return sb.toString();
    }

    private m<e> g(HttpURLConnection httpURLConnection) throws IOException {
        FileExtension fileExtension;
        m<e> mVarH;
        String contentType = httpURLConnection.getContentType();
        if (contentType == null) {
            contentType = "application/json";
        }
        if (contentType.contains("application/zip")) {
            com.airbnb.lottie.u.d.a("Handling zip response.");
            fileExtension = FileExtension.ZIP;
            a aVar = this.c;
            mVarH = aVar == null ? f.r(new ZipInputStream(httpURLConnection.getInputStream()), null) : f.r(new ZipInputStream(new FileInputStream(aVar.f(this.f2082b, httpURLConnection.getInputStream(), fileExtension))), this.f2082b);
        } else {
            com.airbnb.lottie.u.d.a("Received json response.");
            fileExtension = FileExtension.JSON;
            a aVar2 = this.c;
            mVarH = aVar2 == null ? f.h(httpURLConnection.getInputStream(), null) : f.h(new FileInputStream(new File(aVar2.f(this.f2082b, httpURLConnection.getInputStream(), fileExtension).getAbsolutePath())), this.f2082b);
        }
        if (this.c != null && mVarH.b() != null) {
            this.c.e(this.f2082b, fileExtension);
        }
        return mVarH;
    }

    public m<e> d() {
        e eVarA = a();
        if (eVarA != null) {
            return new m<>(eVarA);
        }
        com.airbnb.lottie.u.d.a("Animation for " + this.f2082b + " not found in cache. Fetching from network.");
        return b();
    }
}

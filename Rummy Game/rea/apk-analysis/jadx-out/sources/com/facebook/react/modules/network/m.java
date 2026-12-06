package com.facebook.react.modules.network;

import android.content.Context;
import android.net.Uri;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import f2.c0;
import f2.q;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.util.zip.GZIPOutputStream;
import okhttp3.a0;
import okhttp3.e0;

/* JADX INFO: compiled from: RequestBodyUtil.java */
/* JADX INFO: loaded from: classes2.dex */
class m {

    /* JADX INFO: compiled from: RequestBodyUtil.java */
    static class a extends e0 {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ a0 f3093b;
        final /* synthetic */ InputStream c;

        a(a0 a0Var, InputStream inputStream) {
            this.f3093b = a0Var;
            this.c = inputStream;
        }

        @Override // okhttp3.e0
        public long a() {
            try {
                return this.c.available();
            } catch (IOException unused) {
                return 0L;
            }
        }

        @Override // okhttp3.e0
        public a0 b() {
            return this.f3093b;
        }

        @Override // okhttp3.e0
        public void h(f2.g gVar) throws IOException {
            c0 c0VarK = null;
            try {
                c0VarK = q.k(this.c);
                gVar.g0(c0VarK);
            } finally {
                okhttp3.k0.c.j(c0VarK);
            }
        }
    }

    public static e0 a(a0 a0Var, InputStream inputStream) {
        return new a(a0Var, inputStream);
    }

    public static e0 b(a0 a0Var, String str) {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            gZIPOutputStream.write(str.getBytes());
            gZIPOutputStream.close();
            return e0.e(a0Var, byteArrayOutputStream.toByteArray());
        } catch (IOException unused) {
            return null;
        }
    }

    public static i c(e0 e0Var, h hVar) {
        return new i(e0Var, hVar);
    }

    private static InputStream d(Context context, Uri uri) throws IOException {
        File fileCreateTempFile = File.createTempFile("RequestBodyUtil", "temp", context.getApplicationContext().getCacheDir());
        fileCreateTempFile.deleteOnExit();
        InputStream inputStreamOpenStream = FirebasePerfUrlConnection.openStream(new URL(uri.toString()));
        try {
            ReadableByteChannel readableByteChannelNewChannel = Channels.newChannel(inputStreamOpenStream);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
                try {
                    fileOutputStream.getChannel().transferFrom(readableByteChannelNewChannel, 0L, Long.MAX_VALUE);
                    FileInputStream fileInputStream = new FileInputStream(fileCreateTempFile);
                    fileOutputStream.close();
                    readableByteChannelNewChannel.close();
                    inputStreamOpenStream.close();
                    return fileInputStream;
                } catch (Throwable th) {
                    fileOutputStream.close();
                    throw th;
                }
            } catch (Throwable th2) {
                readableByteChannelNewChannel.close();
                throw th2;
            }
        } catch (Throwable th3) {
            inputStreamOpenStream.close();
            throw th3;
        }
    }

    public static e0 e(String str) {
        if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH")) {
            return e0.d(null, f2.i.d);
        }
        return null;
    }

    public static InputStream f(Context context, String str) {
        try {
            Uri uri = Uri.parse(str);
            return uri.getScheme().startsWith("http") ? d(context, uri) : context.getContentResolver().openInputStream(uri);
        } catch (Exception e2) {
            p1.b.d.d.a.j("ReactNative", "Could not retrieve file for contentUri " + str, e2);
            return null;
        }
    }

    public static boolean g(String str) {
        return "gzip".equalsIgnoreCase(str);
    }
}

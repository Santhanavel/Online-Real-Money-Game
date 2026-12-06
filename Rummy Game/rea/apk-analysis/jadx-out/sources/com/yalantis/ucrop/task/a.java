package com.yalantis.ucrop.task;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Matrix;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.yalantis.ucrop.b.b;
import com.yalantis.ucrop.c.c;
import f2.a0;
import f2.h;
import f2.q;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.f0;

/* JADX INFO: compiled from: BitmapLoadTask.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends AsyncTask<Void, Void, C0315a> {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Uri f5554b;
    private Uri c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f5555e;
    private final b f;

    public a(Context context, Uri uri, Uri uri2, int i, int i2, b bVar) {
        this.a = context;
        this.f5554b = uri;
        this.c = uri2;
        this.d = i;
        this.f5555e = i2;
        this.f = bVar;
    }

    private boolean a(Bitmap bitmap, BitmapFactory.Options options) {
        if ((bitmap != null ? bitmap.getByteCount() : 0) <= 104857600) {
            return false;
        }
        options.inSampleSize *= 2;
        return true;
    }

    private void b(Uri uri, Uri uri2) throws Throwable {
        InputStream inputStreamOpenInputStream;
        Log.d("BitmapWorkerTask", "copyFile");
        if (uri2 == null) {
            throw new NullPointerException("Output Uri is null - cannot copy image");
        }
        FileOutputStream fileOutputStream = null;
        try {
            inputStreamOpenInputStream = this.a.getContentResolver().openInputStream(uri);
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(new File(uri2.getPath()));
                try {
                    if (inputStreamOpenInputStream == null) {
                        throw new NullPointerException("InputStream for given input Uri is null");
                    }
                    byte[] bArr = new byte[1024];
                    while (true) {
                        int i = inputStreamOpenInputStream.read(bArr);
                        if (i <= 0) {
                            com.yalantis.ucrop.d.a.c(fileOutputStream2);
                            com.yalantis.ucrop.d.a.c(inputStreamOpenInputStream);
                            this.f5554b = this.c;
                            return;
                        }
                        fileOutputStream2.write(bArr, 0, i);
                    }
                } catch (Throwable th) {
                    th = th;
                    fileOutputStream = fileOutputStream2;
                    com.yalantis.ucrop.d.a.c(fileOutputStream);
                    com.yalantis.ucrop.d.a.c(inputStreamOpenInputStream);
                    this.f5554b = this.c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Throwable th3) {
            th = th3;
            inputStreamOpenInputStream = null;
        }
    }

    private void d(Uri uri, Uri uri2) throws Throwable {
        Closeable closeable;
        f0 f0Var;
        Log.d("BitmapWorkerTask", "downloadFile");
        if (uri2 == null) {
            throw new NullPointerException("Output Uri is null - cannot download image");
        }
        c0 c0Var = new c0();
        h hVar = null;
        try {
            d0.a aVar = new d0.a();
            aVar.l(uri.toString());
            f0 f0VarExecute = FirebasePerfOkHttpClient.execute(c0Var.a(aVar.b()));
            try {
                h hVarM = f0VarExecute.a().m();
                try {
                    OutputStream outputStreamOpenOutputStream = this.a.getContentResolver().openOutputStream(uri2);
                    if (outputStreamOpenOutputStream == null) {
                        throw new NullPointerException("OutputStream for given output Uri is null");
                    }
                    a0 a0VarG = q.g(outputStreamOpenOutputStream);
                    hVarM.v0(a0VarG);
                    com.yalantis.ucrop.d.a.c(hVarM);
                    com.yalantis.ucrop.d.a.c(a0VarG);
                    if (f0VarExecute != null) {
                        com.yalantis.ucrop.d.a.c(f0VarExecute.a());
                    }
                    c0Var.n().a();
                    this.f5554b = this.c;
                } catch (Throwable th) {
                    th = th;
                    f0Var = f0VarExecute;
                    closeable = null;
                    hVar = hVarM;
                    com.yalantis.ucrop.d.a.c(hVar);
                    com.yalantis.ucrop.d.a.c(closeable);
                    if (f0Var != null) {
                        com.yalantis.ucrop.d.a.c(f0Var.a());
                    }
                    c0Var.n().a();
                    this.f5554b = this.c;
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                f0Var = f0VarExecute;
                closeable = null;
            }
        } catch (Throwable th3) {
            th = th3;
            closeable = null;
            f0Var = null;
        }
    }

    private void f() throws IOException, NullPointerException {
        String scheme = this.f5554b.getScheme();
        Log.d("BitmapWorkerTask", "Uri scheme: " + scheme);
        if ("http".equals(scheme) || "https".equals(scheme)) {
            try {
                d(this.f5554b, this.c);
                return;
            } catch (IOException | NullPointerException e2) {
                Log.e("BitmapWorkerTask", "Downloading failed", e2);
                throw e2;
            }
        }
        if ("content".equals(scheme)) {
            try {
                b(this.f5554b, this.c);
                return;
            } catch (IOException | NullPointerException e3) {
                Log.e("BitmapWorkerTask", "Copying failed", e3);
                throw e3;
            }
        }
        if ("file".equals(scheme)) {
            return;
        }
        Log.e("BitmapWorkerTask", "Invalid Uri scheme " + scheme);
        throw new IllegalArgumentException("Invalid Uri scheme" + scheme);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0315a doInBackground(Void... voidArr) {
        if (this.f5554b == null) {
            return new C0315a(new NullPointerException("Input Uri cannot be null"));
        }
        try {
            f();
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            options.inSampleSize = com.yalantis.ucrop.d.a.a(options, this.d, this.f5555e);
            boolean z = false;
            options.inJustDecodeBounds = false;
            Bitmap bitmapDecodeStream = null;
            while (!z) {
                try {
                    InputStream inputStreamOpenInputStream = this.a.getContentResolver().openInputStream(this.f5554b);
                    try {
                        bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamOpenInputStream, null, options);
                        if (options.outWidth == -1 || options.outHeight == -1) {
                            C0315a c0315a = new C0315a(new IllegalArgumentException("Bounds for bitmap could not be retrieved from the Uri: [" + this.f5554b + "]"));
                            com.yalantis.ucrop.d.a.c(inputStreamOpenInputStream);
                            return c0315a;
                        }
                        com.yalantis.ucrop.d.a.c(inputStreamOpenInputStream);
                        if (!a(bitmapDecodeStream, options)) {
                            z = true;
                        }
                    } catch (Throwable th) {
                        com.yalantis.ucrop.d.a.c(inputStreamOpenInputStream);
                        throw th;
                    }
                } catch (IOException e2) {
                    Log.e("BitmapWorkerTask", "doInBackground: ImageDecoder.createSource: ", e2);
                    return new C0315a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f5554b + "]", e2));
                } catch (OutOfMemoryError e3) {
                    Log.e("BitmapWorkerTask", "doInBackground: BitmapFactory.decodeFileDescriptor: ", e3);
                    options.inSampleSize *= 2;
                }
            }
            if (bitmapDecodeStream == null) {
                return new C0315a(new IllegalArgumentException("Bitmap could not be decoded from the Uri: [" + this.f5554b + "]"));
            }
            int iG = com.yalantis.ucrop.d.a.g(this.a, this.f5554b);
            int iE = com.yalantis.ucrop.d.a.e(iG);
            int iF = com.yalantis.ucrop.d.a.f(iG);
            c cVar = new c(iG, iE, iF);
            Matrix matrix = new Matrix();
            if (iE != 0) {
                matrix.preRotate(iE);
            }
            if (iF != 1) {
                matrix.postScale(iF, 1.0f);
            }
            return !matrix.isIdentity() ? new C0315a(com.yalantis.ucrop.d.a.h(bitmapDecodeStream, matrix), cVar) : new C0315a(bitmapDecodeStream, cVar);
        } catch (IOException | NullPointerException e4) {
            return new C0315a(e4);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(C0315a c0315a) {
        Exception exc = c0315a.c;
        if (exc != null) {
            this.f.onFailure(exc);
            return;
        }
        b bVar = this.f;
        Bitmap bitmap = c0315a.a;
        c cVar = c0315a.f5556b;
        String path = this.f5554b.getPath();
        Uri uri = this.c;
        bVar.a(bitmap, cVar, path, uri == null ? null : uri.getPath());
    }

    /* JADX INFO: renamed from: com.yalantis.ucrop.task.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: BitmapLoadTask.java */
    public static class C0315a {
        Bitmap a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        c f5556b;
        Exception c;

        public C0315a(Bitmap bitmap, c cVar) {
            this.a = bitmap;
            this.f5556b = cVar;
        }

        public C0315a(Exception exc) {
            this.c = exc;
        }
    }
}

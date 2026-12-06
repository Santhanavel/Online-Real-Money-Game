package com.yalantis.ucrop.task;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.net.Uri;
import android.os.AsyncTask;
import android.util.Log;
import com.yalantis.ucrop.c.b;
import com.yalantis.ucrop.c.c;
import com.yalantis.ucrop.c.d;
import com.yalantis.ucrop.d.e;
import com.yalantis.ucrop.d.f;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes3.dex */
public class BitmapCropTask extends AsyncTask<Void, Void, Throwable> {
    private Bitmap a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final RectF f5552b;
    private final RectF c;
    private float d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private float f5553e;
    private final int f;
    private final int g;
    private final Bitmap.CompressFormat h;
    private final int i;
    private final String j;
    private final String k;
    private final c l;
    private final com.yalantis.ucrop.b.a m;
    private int n;
    private int o;
    private int p;
    private int q;

    static {
        System.loadLibrary("ucrop");
    }

    public BitmapCropTask(Bitmap bitmap, d dVar, b bVar, com.yalantis.ucrop.b.a aVar) {
        this.a = bitmap;
        this.f5552b = dVar.a();
        this.c = dVar.c();
        this.d = dVar.d();
        this.f5553e = dVar.b();
        this.f = bVar.f();
        this.g = bVar.g();
        this.h = bVar.a();
        this.i = bVar.b();
        this.j = bVar.d();
        this.k = bVar.e();
        this.l = bVar.c();
        this.m = aVar;
    }

    private boolean a(float f) throws Throwable {
        u.d.a.a aVar = new u.d.a.a(this.j);
        this.p = Math.round((this.f5552b.left - this.c.left) / this.d);
        this.q = Math.round((this.f5552b.top - this.c.top) / this.d);
        this.n = Math.round(this.f5552b.width() / this.d);
        int iRound = Math.round(this.f5552b.height() / this.d);
        this.o = iRound;
        boolean zE = e(this.n, iRound);
        Log.i("BitmapCropTask", "Should crop: " + zE);
        if (!zE) {
            e.a(this.j, this.k);
            return false;
        }
        boolean zCropCImg = cropCImg(this.j, this.k, this.p, this.q, this.n, this.o, this.f5553e, f, this.h.ordinal(), this.i, this.l.a(), this.l.b());
        if (zCropCImg && this.h.equals(Bitmap.CompressFormat.JPEG)) {
            f.b(aVar, this.n, this.o, this.k);
        }
        return zCropCImg;
    }

    public static native boolean cropCImg(String str, String str2, int i, int i2, int i3, int i4, float f, float f3, int i5, int i6, int i7, int i8) throws IOException, OutOfMemoryError;

    private float d() {
        BitmapFactory.Options options = new BitmapFactory.Options();
        boolean z = true;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(this.j, options);
        if (this.l.a() != 90 && this.l.a() != 270) {
            z = false;
        }
        this.d /= Math.min((z ? options.outHeight : options.outWidth) / this.a.getWidth(), (z ? options.outWidth : options.outHeight) / this.a.getHeight());
        if (this.f <= 0 || this.g <= 0) {
            return 1.0f;
        }
        float fWidth = this.f5552b.width() / this.d;
        float fHeight = this.f5552b.height() / this.d;
        if (fWidth <= this.f && fHeight <= this.g) {
            return 1.0f;
        }
        float fMin = Math.min(this.f / fWidth, this.g / fHeight);
        this.d /= fMin;
        return fMin;
    }

    private boolean e(int i, int i2) {
        int iRound = Math.round(Math.max(i, i2) / 1000.0f) + 1;
        if (this.f > 0 && this.g > 0) {
            return true;
        }
        float f = iRound;
        return Math.abs(this.f5552b.left - this.c.left) > f || Math.abs(this.f5552b.top - this.c.top) > f || Math.abs(this.f5552b.bottom - this.c.bottom) > f || Math.abs(this.f5552b.right - this.c.right) > f || this.f5553e != 0.0f;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public Throwable doInBackground(Void... voidArr) {
        Bitmap bitmap = this.a;
        if (bitmap == null) {
            return new NullPointerException("ViewBitmap is null");
        }
        if (bitmap.isRecycled()) {
            return new NullPointerException("ViewBitmap is recycled");
        }
        if (this.c.isEmpty()) {
            return new NullPointerException("CurrentImageRect is empty");
        }
        try {
            a(d());
            this.a = null;
            return null;
        } catch (Throwable th) {
            return th;
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(Throwable th) {
        com.yalantis.ucrop.b.a aVar = this.m;
        if (aVar != null) {
            if (th != null) {
                aVar.b(th);
            } else {
                this.m.a(Uri.fromFile(new File(this.k)), this.p, this.q, this.n, this.o);
            }
        }
    }
}

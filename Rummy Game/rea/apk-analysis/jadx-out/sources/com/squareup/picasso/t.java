package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: RequestHandler.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class t {

    /* JADX INFO: compiled from: RequestHandler.java */
    public static final class a {
        private final Picasso.LoadedFrom a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Bitmap f5219b;
        private final InputStream c;
        private final int d;

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(Bitmap bitmap, Picasso.LoadedFrom loadedFrom) {
            this(bitmap, null, loadedFrom, 0);
            b0.d(bitmap, "bitmap == null");
        }

        public Bitmap a() {
            return this.f5219b;
        }

        int b() {
            return this.d;
        }

        public Picasso.LoadedFrom c() {
            return this.a;
        }

        public InputStream d() {
            return this.c;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(InputStream inputStream, Picasso.LoadedFrom loadedFrom) {
            this(null, inputStream, loadedFrom, 0);
            b0.d(inputStream, "stream == null");
        }

        a(Bitmap bitmap, InputStream inputStream, Picasso.LoadedFrom loadedFrom, int i) {
            if ((inputStream != null) ^ (bitmap != null)) {
                this.f5219b = bitmap;
                this.c = inputStream;
                b0.d(loadedFrom, "loadedFrom == null");
                this.a = loadedFrom;
                this.d = i;
                return;
            }
            throw new AssertionError();
        }
    }

    static void a(int i, int i2, int i3, int i4, BitmapFactory.Options options, r rVar) {
        int iMax;
        double dFloor;
        if (i4 > i2 || i3 > i) {
            if (i2 == 0) {
                dFloor = Math.floor(i3 / i);
            } else if (i == 0) {
                dFloor = Math.floor(i4 / i2);
            } else {
                int iFloor = (int) Math.floor(i4 / i2);
                int iFloor2 = (int) Math.floor(i3 / i);
                iMax = rVar.k ? Math.max(iFloor, iFloor2) : Math.min(iFloor, iFloor2);
            }
            iMax = (int) dFloor;
        } else {
            iMax = 1;
        }
        options.inSampleSize = iMax;
        options.inJustDecodeBounds = false;
    }

    static void b(int i, int i2, BitmapFactory.Options options, r rVar) {
        a(i, i2, options.outWidth, options.outHeight, options, rVar);
    }

    static BitmapFactory.Options d(r rVar) {
        boolean zC = rVar.c();
        boolean z = rVar.q != null;
        BitmapFactory.Options options = null;
        if (zC || z) {
            options = new BitmapFactory.Options();
            options.inJustDecodeBounds = zC;
            if (z) {
                options.inPreferredConfig = rVar.q;
            }
        }
        return options;
    }

    static boolean g(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    public abstract boolean c(r rVar);

    int e() {
        return 0;
    }

    public abstract a f(r rVar, int i) throws IOException;

    boolean h(boolean z, NetworkInfo networkInfo) {
        return false;
    }

    boolean i() {
        return false;
    }
}

package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.widget.ImageView;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: RequestCreator.java */
/* JADX INFO: loaded from: classes3.dex */
public class s {
    private static final AtomicInteger m = new AtomicInteger();
    private final Picasso a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final r.b f5217b;
    private boolean c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f5218e = true;
    private int f;
    private int g;
    private int h;
    private int i;
    private Drawable j;
    private Drawable k;
    private Object l;

    s(Picasso picasso, Uri uri, int i) {
        if (picasso.o) {
            throw new IllegalStateException("Picasso instance already shut down. Cannot submit new requests.");
        }
        this.a = picasso;
        this.f5217b = new r.b(uri, i, picasso.l);
    }

    private r a(long j) {
        int andIncrement = m.getAndIncrement();
        r rVarA = this.f5217b.a();
        rVarA.a = andIncrement;
        rVarA.f5213b = j;
        boolean z = this.a.n;
        if (z) {
            b0.v("Main", "created", rVarA.g(), rVarA.toString());
        }
        this.a.o(rVarA);
        if (rVarA != rVarA) {
            rVarA.a = andIncrement;
            rVarA.f5213b = j;
            if (z) {
                b0.v("Main", "changed", rVarA.d(), "into " + rVarA);
            }
        }
        return rVarA;
    }

    private Drawable b() {
        return this.f != 0 ? this.a.f5189e.getResources().getDrawable(this.f) : this.j;
    }

    public void c(ImageView imageView, e eVar) {
        Bitmap bitmapL;
        long jNanoTime = System.nanoTime();
        b0.c();
        if (imageView == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (!this.f5217b.b()) {
            this.a.c(imageView);
            if (this.f5218e) {
                p.d(imageView, b());
                return;
            }
            return;
        }
        if (this.d) {
            if (this.f5217b.c()) {
                throw new IllegalStateException("Fit cannot be used with resize.");
            }
            int width = imageView.getWidth();
            int height = imageView.getHeight();
            if (width == 0 || height == 0) {
                if (this.f5218e) {
                    p.d(imageView, b());
                }
                this.a.f(imageView, new h(this, imageView, eVar));
                return;
            }
            this.f5217b.d(width, height);
        }
        r rVarA = a(jNanoTime);
        String strH = b0.h(rVarA);
        if (!MemoryPolicy.shouldReadFromMemoryCache(this.h) || (bitmapL = this.a.l(strH)) == null) {
            if (this.f5218e) {
                p.d(imageView, b());
            }
            this.a.h(new k(this.a, imageView, rVarA, this.h, this.i, this.g, this.k, strH, this.l, eVar, this.c));
            return;
        }
        this.a.c(imageView);
        Picasso picasso = this.a;
        p.c(imageView, picasso.f5189e, bitmapL, Picasso.LoadedFrom.MEMORY, this.c, picasso.m);
        if (this.a.n) {
            b0.v("Main", "completed", rVarA.g(), "from " + Picasso.LoadedFrom.MEMORY);
        }
        if (eVar != null) {
            eVar.onSuccess();
        }
    }

    public void d(x xVar) {
        Bitmap bitmapL;
        long jNanoTime = System.nanoTime();
        b0.c();
        if (xVar == null) {
            throw new IllegalArgumentException("Target must not be null.");
        }
        if (this.d) {
            throw new IllegalStateException("Fit cannot be used with a Target.");
        }
        if (!this.f5217b.b()) {
            this.a.d(xVar);
            xVar.onPrepareLoad(this.f5218e ? b() : null);
            return;
        }
        r rVarA = a(jNanoTime);
        String strH = b0.h(rVarA);
        if (!MemoryPolicy.shouldReadFromMemoryCache(this.h) || (bitmapL = this.a.l(strH)) == null) {
            xVar.onPrepareLoad(this.f5218e ? b() : null);
            this.a.h(new y(this.a, xVar, rVarA, this.h, this.i, this.k, strH, this.l, this.g));
        } else {
            this.a.d(xVar);
            xVar.onBitmapLoaded(bitmapL, Picasso.LoadedFrom.MEMORY);
        }
    }

    public s e(int i, int i2) {
        this.f5217b.d(i, i2);
        return this;
    }

    s f() {
        this.d = false;
        return this;
    }
}

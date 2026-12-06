package com.bumptech.glide.request.j;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: PreloadTarget.java */
/* JADX INFO: loaded from: classes.dex */
public final class h<Z> extends c<Z> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Handler f2421e = new Handler(Looper.getMainLooper(), new a());
    private final com.bumptech.glide.h d;

    /* JADX INFO: compiled from: PreloadTarget.java */
    class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((h) message.obj).e();
            return true;
        }
    }

    private h(com.bumptech.glide.h hVar, int i, int i2) {
        super(i, i2);
        this.d = hVar;
    }

    public static <Z> h<Z> i(com.bumptech.glide.h hVar, int i, int i2) {
        return new h<>(hVar, i, i2);
    }

    @Override // com.bumptech.glide.request.j.j
    public void b(Z z, com.bumptech.glide.request.k.b<? super Z> bVar) {
        f2421e.obtainMessage(1, this).sendToTarget();
    }

    void e() {
        this.d.clear(this);
    }

    @Override // com.bumptech.glide.request.j.j
    public void g(Drawable drawable) {
    }
}

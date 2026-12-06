package com.bumptech.glide.load.engine;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: ResourceRecycler.java */
/* JADX INFO: loaded from: classes.dex */
class w {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f2286b = new Handler(Looper.getMainLooper(), new a());

    /* JADX INFO: compiled from: ResourceRecycler.java */
    private static final class a implements Handler.Callback {
        a() {
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 1) {
                return false;
            }
            ((t) message.obj).recycle();
            return true;
        }
    }

    w() {
    }

    synchronized void a(t<?> tVar, boolean z) {
        if (this.a || z) {
            this.f2286b.obtainMessage(1, tVar).sendToTarget();
        } else {
            this.a = true;
            tVar.recycle();
            this.a = false;
        }
    }
}

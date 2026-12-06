package org.greenrobot.eventbus;

import android.os.Looper;

/* JADX INFO: compiled from: MainThreadSupport.java */
/* JADX INFO: loaded from: classes4.dex */
public interface g {

    /* JADX INFO: compiled from: MainThreadSupport.java */
    public static class a implements g {
        private final Looper a;

        public a(Looper looper) {
            this.a = looper;
        }

        @Override // org.greenrobot.eventbus.g
        public k a(c cVar) {
            return new e(cVar, this.a, 10);
        }

        @Override // org.greenrobot.eventbus.g
        public boolean b() {
            return this.a == Looper.myLooper();
        }
    }

    k a(c cVar);

    boolean b();
}

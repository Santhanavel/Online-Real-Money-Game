package com.facebook.yoga;

/* JADX INFO: compiled from: YogaConfigJNIFinalizer.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends d {
    public void c() {
        long j = this.a;
        if (j != 0) {
            this.a = 0L;
            YogaNative.jni_YGConfigFreeJNI(j);
        }
    }

    protected void finalize() throws Throwable {
        try {
            c();
        } finally {
            super.finalize();
        }
    }
}

package com.facebook.yoga;

/* JADX INFO: compiled from: YogaNodeJNIFinalizer.java */
/* JADX INFO: loaded from: classes2.dex */
public class k extends YogaNodeJNIBase {
    public k() {
    }

    protected void finalize() throws Throwable {
        try {
            x0();
        } finally {
            super.finalize();
        }
    }

    public void x0() {
        long j = this.f3234e;
        if (j != 0) {
            this.f3234e = 0L;
            YogaNative.jni_YGNodeFreeJNI(j);
        }
    }

    public k(b bVar) {
        super(bVar);
    }
}

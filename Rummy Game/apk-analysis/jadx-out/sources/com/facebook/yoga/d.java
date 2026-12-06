package com.facebook.yoga;

/* JADX INFO: compiled from: YogaConfigJNIBase.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d extends b {
    long a;

    private d(long j) {
        if (j == 0) {
            throw new IllegalStateException("Failed to allocate native memory");
        }
        this.a = j;
    }

    @Override // com.facebook.yoga.b
    public void a(float f) {
        YogaNative.jni_YGConfigSetPointScaleFactorJNI(this.a, f);
    }

    @Override // com.facebook.yoga.b
    public void b(boolean z) {
        YogaNative.jni_YGConfigSetUseLegacyStretchBehaviourJNI(this.a, z);
    }

    d() {
        this(YogaNative.jni_YGConfigNewJNI());
    }
}

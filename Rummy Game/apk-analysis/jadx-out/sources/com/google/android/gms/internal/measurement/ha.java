package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ha implements u9 {
    private final x9 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f3708b;
    private final Object[] c;
    private final int d;

    ha(x9 x9Var, String str, Object[] objArr) {
        this.a = x9Var;
        this.f3708b = str;
        this.c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.d = cCharAt;
            return;
        }
        int i = cCharAt & 8191;
        int i2 = 13;
        int i3 = 1;
        while (true) {
            int i4 = i3 + 1;
            char cCharAt2 = str.charAt(i3);
            if (cCharAt2 < 55296) {
                this.d = i | (cCharAt2 << i2);
                return;
            } else {
                i |= (cCharAt2 & 8191) << i2;
                i2 += 13;
                i3 = i4;
            }
        }
    }

    @Override // com.google.android.gms.internal.measurement.u9
    public final boolean D() {
        return (this.d & 2) == 2;
    }

    @Override // com.google.android.gms.internal.measurement.u9
    public final int E() {
        return (this.d & 1) == 1 ? 1 : 2;
    }

    final String a() {
        return this.f3708b;
    }

    final Object[] b() {
        return this.c;
    }

    @Override // com.google.android.gms.internal.measurement.u9
    public final x9 zza() {
        return this.a;
    }
}

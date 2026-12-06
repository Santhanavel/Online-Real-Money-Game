package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b7 extends a7 {
    private final Object a;

    b7(Object obj) {
        this.a = obj;
    }

    @Override // com.google.android.gms.internal.measurement.a7
    public final Object a() {
        return this.a;
    }

    @Override // com.google.android.gms.internal.measurement.a7
    public final boolean b() {
        return true;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof b7) {
            return this.a.equals(((b7) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode() + 1502476572;
    }

    public final String toString() {
        return "Optional.of(" + this.a + ")";
    }
}

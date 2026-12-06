package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class e7 implements c7 {
    volatile c7 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile boolean f3688b;
    Object c;

    e7(c7 c7Var) {
        if (c7Var == null) {
            throw null;
        }
        this.a = c7Var;
    }

    public final String toString() {
        Object obj = this.a;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (obj == null) {
            obj = "<supplier that returned " + this.c + ">";
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.c7
    public final Object zza() {
        if (!this.f3688b) {
            synchronized (this) {
                if (!this.f3688b) {
                    c7 c7Var = this.a;
                    c7Var.getClass();
                    Object objZza = c7Var.zza();
                    this.c = objZza;
                    this.f3688b = true;
                    this.a = null;
                    return objZza;
                }
            }
        }
        return this.c;
    }
}

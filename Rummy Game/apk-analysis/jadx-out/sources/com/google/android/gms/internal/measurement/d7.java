package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class d7 implements Serializable, c7 {
    final c7 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    volatile transient boolean f3680b;
    transient Object c;

    d7(c7 c7Var) {
        if (c7Var == null) {
            throw null;
        }
        this.a = c7Var;
    }

    public final String toString() {
        Object obj;
        StringBuilder sb = new StringBuilder();
        sb.append("Suppliers.memoize(");
        if (this.f3680b) {
            obj = "<supplier that returned " + this.c + ">";
        } else {
            obj = this.a;
        }
        sb.append(obj);
        sb.append(")");
        return sb.toString();
    }

    @Override // com.google.android.gms.internal.measurement.c7
    public final Object zza() {
        if (!this.f3680b) {
            synchronized (this) {
                if (!this.f3680b) {
                    Object objZza = this.a.zza();
                    this.c = objZza;
                    this.f3680b = true;
                    return objZza;
                }
            }
        }
        return this.c;
    }
}

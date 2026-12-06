package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class v4 {
    public final v4 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final y f3790b;
    final Map c = new HashMap();
    final Map d = new HashMap();

    public v4(v4 v4Var, y yVar) {
        this.a = v4Var;
        this.f3790b = yVar;
    }

    public final v4 a() {
        return new v4(this, this.f3790b);
    }

    public final q b(q qVar) {
        return this.f3790b.a(this, qVar);
    }

    public final q c(f fVar) {
        q qVarA = q.G;
        Iterator itR = fVar.r();
        while (itR.hasNext()) {
            qVarA = this.f3790b.a(this, fVar.o(((Integer) itR.next()).intValue()));
            if (qVarA instanceof h) {
                break;
            }
        }
        return qVarA;
    }

    public final q d(String str) {
        if (this.c.containsKey(str)) {
            return (q) this.c.get(str);
        }
        v4 v4Var = this.a;
        if (v4Var != null) {
            return v4Var.d(str);
        }
        throw new IllegalArgumentException(String.format("%s is not defined", str));
    }

    public final void e(String str, q qVar) {
        if (this.d.containsKey(str)) {
            return;
        }
        if (qVar == null) {
            this.c.remove(str);
        } else {
            this.c.put(str, qVar);
        }
    }

    public final void f(String str, q qVar) {
        e(str, qVar);
        this.d.put(str, Boolean.TRUE);
    }

    public final void g(String str, q qVar) {
        v4 v4Var;
        if (!this.c.containsKey(str) && (v4Var = this.a) != null && v4Var.h(str)) {
            this.a.g(str, qVar);
        } else {
            if (this.d.containsKey(str)) {
                return;
            }
            if (qVar == null) {
                this.c.remove(str);
            } else {
                this.c.put(str, qVar);
            }
        }
    }

    public final boolean h(String str) {
        if (this.c.containsKey(str)) {
            return true;
        }
        v4 v4Var = this.a;
        if (v4Var != null) {
            return v4Var.h(str);
        }
        return false;
    }
}

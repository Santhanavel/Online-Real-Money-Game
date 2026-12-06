package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class a3 extends f3 {
    private final SparseArray<z2> f;

    private a3(i iVar) {
        super(iVar, com.google.android.gms.common.e.r());
        this.f = new SparseArray<>();
        this.a.b("AutoManageHelper", this);
    }

    public static a3 t(h hVar) {
        i iVarD = LifecycleCallback.d(hVar);
        a3 a3Var = (a3) iVarD.c("AutoManageHelper", a3.class);
        return a3Var != null ? a3Var : new a3(iVarD);
    }

    private final z2 w(int i) {
        if (this.f.size() <= i) {
            return null;
        }
        SparseArray<z2> sparseArray = this.f;
        return sparseArray.get(sparseArray.keyAt(i));
    }

    @Override // com.google.android.gms.common.api.internal.LifecycleCallback
    public final void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        for (int i = 0; i < this.f.size(); i++) {
            z2 z2VarW = w(i);
            if (z2VarW != null) {
                printWriter.append((CharSequence) str).append("GoogleApiClient #").print(z2VarW.a);
                printWriter.println(Constants.COLON_SEPARATOR);
                z2VarW.f3548b.f(String.valueOf(str).concat("  "), fileDescriptor, printWriter, strArr);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.f3, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void j() {
        super.j();
        boolean z = this.f3485b;
        String strValueOf = String.valueOf(this.f);
        StringBuilder sb = new StringBuilder(String.valueOf(strValueOf).length() + 14);
        sb.append("onStart ");
        sb.append(z);
        sb.append(" ");
        sb.append(strValueOf);
        Log.d("AutoManageHelper", sb.toString());
        if (this.c.get() == null) {
            for (int i = 0; i < this.f.size(); i++) {
                z2 z2VarW = w(i);
                if (z2VarW != null) {
                    z2VarW.f3548b.d();
                }
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.f3, com.google.android.gms.common.api.internal.LifecycleCallback
    public final void k() {
        super.k();
        for (int i = 0; i < this.f.size(); i++) {
            z2 z2VarW = w(i);
            if (z2VarW != null) {
                z2VarW.f3548b.e();
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.f3
    protected final void m(com.google.android.gms.common.b bVar, int i) {
        Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
        if (i < 0) {
            Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
            return;
        }
        z2 z2Var = this.f.get(i);
        if (z2Var != null) {
            v(i);
            com.google.android.gms.common.api.d.c cVar = z2Var.c;
            if (cVar != null) {
                cVar.k(bVar);
            }
        }
    }

    @Override // com.google.android.gms.common.api.internal.f3
    protected final void n() {
        for (int i = 0; i < this.f.size(); i++) {
            z2 z2VarW = w(i);
            if (z2VarW != null) {
                z2VarW.f3548b.d();
            }
        }
    }

    public final void u(int i, com.google.android.gms.common.api.d dVar, com.google.android.gms.common.api.d.c cVar) {
        com.google.android.gms.common.internal.r.l(dVar, "GoogleApiClient instance cannot be null");
        boolean z = this.f.indexOfKey(i) < 0;
        StringBuilder sb = new StringBuilder(54);
        sb.append("Already managing a GoogleApiClient with id ");
        sb.append(i);
        com.google.android.gms.common.internal.r.o(z, sb.toString());
        c3 c3Var = this.c.get();
        boolean z2 = this.f3485b;
        String strValueOf = String.valueOf(c3Var);
        StringBuilder sb2 = new StringBuilder(String.valueOf(strValueOf).length() + 49);
        sb2.append("starting AutoManage for client ");
        sb2.append(i);
        sb2.append(" ");
        sb2.append(z2);
        sb2.append(" ");
        sb2.append(strValueOf);
        Log.d("AutoManageHelper", sb2.toString());
        z2 z2Var = new z2(this, i, dVar, cVar);
        dVar.p(z2Var);
        this.f.put(i, z2Var);
        if (this.f3485b && c3Var == null) {
            Log.d("AutoManageHelper", "connecting ".concat(dVar.toString()));
            dVar.d();
        }
    }

    public final void v(int i) {
        z2 z2Var = this.f.get(i);
        this.f.remove(i);
        if (z2Var != null) {
            z2Var.f3548b.q(z2Var);
            z2Var.f3548b.e();
        }
    }
}

package com.google.android.gms.measurement.internal;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class b4 implements Runnable {
    final /* synthetic */ int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3849b;
    final /* synthetic */ Object c;
    final /* synthetic */ Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final /* synthetic */ Object f3850e;
    final /* synthetic */ f4 f;

    b4(f4 f4Var, int i, String str, Object obj, Object obj2, Object obj3) {
        this.f = f4Var;
        this.a = i;
        this.f3849b = str;
        this.c = obj;
        this.d = obj2;
        this.f3850e = obj3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        u4 u4VarF = this.f.a.F();
        if (!u4VarF.n()) {
            Log.println(6, this.f.C(), "Persisted config not initialized. Not logging error/warn");
            return;
        }
        f4 f4Var = this.f;
        if (f4Var.c == 0) {
            if (f4Var.a.z().H()) {
                f4 f4Var2 = this.f;
                f4Var2.a.d();
                f4Var2.c = 'C';
            } else {
                f4 f4Var3 = this.f;
                f4Var3.a.d();
                f4Var3.c = 'c';
            }
        }
        f4 f4Var4 = this.f;
        if (f4Var4.d < 0) {
            f4Var4.a.z().q();
            f4Var4.d = 64000L;
        }
        char cCharAt = "01VDIWEA?".charAt(this.a);
        f4 f4Var5 = this.f;
        String strSubstring = "2" + cCharAt + f4Var5.c + f4Var5.d + Constants.COLON_SEPARATOR + f4.A(true, this.f3849b, this.c, this.d, this.f3850e);
        if (strSubstring.length() > 1024) {
            strSubstring = this.f3849b.substring(0, 1024);
        }
        s4 s4Var = u4VarF.d;
        if (s4Var != null) {
            s4Var.b(strSubstring, 1L);
        }
    }
}

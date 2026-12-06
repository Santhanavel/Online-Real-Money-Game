package com.google.android.gms.measurement.a;

import android.os.Bundle;
import com.google.android.gms.internal.measurement.a3;
import com.google.android.gms.measurement.internal.s6;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final a3 a;

    /* JADX INFO: renamed from: com.google.android.gms.measurement.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-sdk-api@@21.0.0 */
    public interface InterfaceC0227a extends s6 {
    }

    public a(a3 a3Var) {
        this.a = a3Var;
    }

    public void a(String str, String str2, Bundle bundle) {
        this.a.K(str, str2, bundle);
    }

    public List<Bundle> b(String str, String str2) {
        return this.a.E(str, str2);
    }

    public int c(String str) {
        return this.a.s(str);
    }

    public Map<String, Object> d(String str, String str2, boolean z) {
        return this.a.F(str, str2, z);
    }

    public void e(String str, String str2, Bundle bundle) {
        this.a.N(str, str2, bundle);
    }

    public void f(InterfaceC0227a interfaceC0227a) {
        this.a.b(interfaceC0227a);
    }

    public void g(Bundle bundle) {
        this.a.d(bundle);
    }

    public void h(String str, String str2, Object obj) {
        this.a.k(str, str2, obj, true);
    }

    public final void i(boolean z) {
        this.a.f(z);
    }
}

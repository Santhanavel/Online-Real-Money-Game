package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.Iterator;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class r {
    final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final String f3987b;
    final String c;
    final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final long f3988e;
    final u f;

    r(q5 q5Var, String str, String str2, String str3, long j, long j2, Bundle bundle) {
        u uVar;
        com.google.android.gms.common.internal.r.g(str2);
        com.google.android.gms.common.internal.r.g(str3);
        this.a = str2;
        this.f3987b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.f3988e = j2;
        if (j2 != 0 && j2 > j) {
            q5Var.b().w().b("Event created with reverse previous/current timestamps. appId", f4.z(str2));
        }
        if (bundle == null || bundle.isEmpty()) {
            uVar = new u(new Bundle());
        } else {
            Bundle bundle2 = new Bundle(bundle);
            Iterator<String> it = bundle2.keySet().iterator();
            while (it.hasNext()) {
                String next = it.next();
                if (next == null) {
                    q5Var.b().r().a("Param name can't be null");
                    it.remove();
                } else {
                    Object objO = q5Var.N().o(next, bundle2.get(next));
                    if (objO == null) {
                        q5Var.b().w().b("Param value can't be null", q5Var.D().e(next));
                        it.remove();
                    } else {
                        q5Var.N().C(bundle2, next, objO);
                    }
                }
            }
            uVar = new u(bundle2);
        }
        this.f = uVar;
    }

    final r a(q5 q5Var, long j) {
        return new r(q5Var, this.c, this.a, this.f3987b, this.d, j, this.f);
    }

    public final String toString() {
        return "Event{appId='" + this.a + "', name='" + this.f3987b + "', params=" + this.f.toString() + "}";
    }

    private r(q5 q5Var, String str, String str2, String str3, long j, long j2, u uVar) {
        com.google.android.gms.common.internal.r.g(str2);
        com.google.android.gms.common.internal.r.g(str3);
        com.google.android.gms.common.internal.r.k(uVar);
        this.a = str2;
        this.f3987b = str3;
        this.c = true == TextUtils.isEmpty(str) ? null : str;
        this.d = j;
        this.f3988e = j2;
        if (j2 != 0 && j2 > j) {
            q5Var.b().w().c("Event created with reverse previous/current timestamps. appId, name", f4.z(str2), f4.z(str3));
        }
        this.f = uVar;
    }
}

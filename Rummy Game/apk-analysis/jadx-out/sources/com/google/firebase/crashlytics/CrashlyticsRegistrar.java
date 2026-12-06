package com.google.firebase.crashlytics;

import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.r;
import com.google.firebase.components.u;
import com.google.firebase.h;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CrashlyticsRegistrar implements r {
    /* JADX INFO: Access modifiers changed from: private */
    public FirebaseCrashlytics a(o oVar) {
        return FirebaseCrashlytics.a((h) oVar.a(h.class), (com.google.firebase.installations.h) oVar.a(com.google.firebase.installations.h.class), oVar.e(com.google.firebase.crashlytics.h.c.class), oVar.e(com.google.firebase.analytics.a.a.class));
    }

    @Override // com.google.firebase.components.r
    public List<n<?>> getComponents() {
        n.b bVarA = n.a(FirebaseCrashlytics.class);
        bVarA.b(u.j(h.class));
        bVarA.b(u.j(com.google.firebase.installations.h.class));
        bVarA.b(u.a(com.google.firebase.crashlytics.h.c.class));
        bVarA.b(u.a(com.google.firebase.analytics.a.a.class));
        bVarA.f(new q() { // from class: com.google.firebase.crashlytics.d
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return this.a.a(oVar);
            }
        });
        bVarA.e();
        return Arrays.asList(bVarA.d(), com.google.firebase.o.h.a("fire-cls", "18.2.11"));
    }
}

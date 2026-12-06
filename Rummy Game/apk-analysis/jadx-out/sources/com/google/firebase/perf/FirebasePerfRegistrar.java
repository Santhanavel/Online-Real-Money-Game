package com.google.firebase.perf;

import androidx.annotation.Keep;
import com.google.android.datatransport.f;
import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.r;
import com.google.firebase.components.u;
import com.google.firebase.h;
import com.google.firebase.remoteconfig.s;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebasePerfRegistrar implements r {
    /* JADX INFO: Access modifiers changed from: private */
    public static b providesFirebasePerformance(o oVar) {
        com.google.firebase.perf.f.a.a.b bVarB = com.google.firebase.perf.f.a.a.b();
        bVarB.b(new com.google.firebase.perf.f.b.a((h) oVar.a(h.class), (com.google.firebase.installations.h) oVar.a(com.google.firebase.installations.h.class), oVar.b(s.class), oVar.b(f.class)));
        return bVarB.a().a();
    }

    @Override // com.google.firebase.components.r
    @Keep
    public List<n<?>> getComponents() {
        n.b bVarA = n.a(b.class);
        bVarA.b(u.j(h.class));
        bVarA.b(u.k(s.class));
        bVarA.b(u.j(com.google.firebase.installations.h.class));
        bVarA.b(u.k(f.class));
        bVarA.f(new q() { // from class: com.google.firebase.perf.a
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return FirebasePerfRegistrar.providesFirebasePerformance(oVar);
            }
        });
        return Arrays.asList(bVarA.d(), com.google.firebase.o.h.a("fire-perf", BuildConfig.VERSION_NAME));
    }
}

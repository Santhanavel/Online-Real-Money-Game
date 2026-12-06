package com.google.firebase.installations;

import androidx.annotation.Keep;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.r;
import com.google.firebase.components.u;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseInstallationsRegistrar implements r {
    static /* synthetic */ h a(o oVar) {
        return new g((com.google.firebase.h) oVar.a(com.google.firebase.h.class), oVar.b(com.google.firebase.heartbeatinfo.j.class));
    }

    @Override // com.google.firebase.components.r
    public List<com.google.firebase.components.n<?>> getComponents() {
        com.google.firebase.components.n.b bVarA = com.google.firebase.components.n.a(h.class);
        bVarA.b(u.j(com.google.firebase.h.class));
        bVarA.b(u.i(com.google.firebase.heartbeatinfo.j.class));
        bVarA.f(new q() { // from class: com.google.firebase.installations.d
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return FirebaseInstallationsRegistrar.a(oVar);
            }
        });
        return Arrays.asList(bVarA.d(), com.google.firebase.heartbeatinfo.i.a(), com.google.firebase.o.h.a("fire-installations", "17.0.1"));
    }
}

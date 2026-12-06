package com.google.firebase.remoteconfig;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.u;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class RemoteConfigRegistrar implements com.google.firebase.components.r {
    static /* synthetic */ s a(com.google.firebase.components.o oVar) {
        return new s((Context) oVar.a(Context.class), (com.google.firebase.h) oVar.a(com.google.firebase.h.class), (com.google.firebase.installations.h) oVar.a(com.google.firebase.installations.h.class), ((com.google.firebase.abt.component.b) oVar.a(com.google.firebase.abt.component.b.class)).b("frc"), oVar.b(com.google.firebase.analytics.a.a.class));
    }

    @Override // com.google.firebase.components.r
    public List<com.google.firebase.components.n<?>> getComponents() {
        com.google.firebase.components.n.b bVarA = com.google.firebase.components.n.a(s.class);
        bVarA.b(u.j(Context.class));
        bVarA.b(u.j(com.google.firebase.h.class));
        bVarA.b(u.j(com.google.firebase.installations.h.class));
        bVarA.b(u.j(com.google.firebase.abt.component.b.class));
        bVarA.b(u.i(com.google.firebase.analytics.a.a.class));
        bVarA.f(new com.google.firebase.components.q() { // from class: com.google.firebase.remoteconfig.l
            @Override // com.google.firebase.components.q
            public final Object a(com.google.firebase.components.o oVar) {
                return RemoteConfigRegistrar.a(oVar);
            }
        });
        bVarA.e();
        return Arrays.asList(bVarA.d(), com.google.firebase.o.h.a("fire-rc", "21.1.0"));
    }
}

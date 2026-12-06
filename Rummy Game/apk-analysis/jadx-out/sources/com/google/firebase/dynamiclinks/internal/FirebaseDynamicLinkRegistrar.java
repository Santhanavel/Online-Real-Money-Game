package com.google.firebase.dynamiclinks.internal;

import androidx.annotation.Keep;
import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.r;
import com.google.firebase.components.u;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class FirebaseDynamicLinkRegistrar implements r {
    static /* synthetic */ com.google.firebase.dynamiclinks.b a(o oVar) {
        return new g((com.google.firebase.h) oVar.a(com.google.firebase.h.class), oVar.b(com.google.firebase.analytics.a.a.class));
    }

    @Override // com.google.firebase.components.r
    @Keep
    public List<n<?>> getComponents() {
        n.b bVarA = n.a(com.google.firebase.dynamiclinks.b.class);
        bVarA.b(u.j(com.google.firebase.h.class));
        bVarA.b(u.i(com.google.firebase.analytics.a.a.class));
        bVarA.f(new q() { // from class: com.google.firebase.dynamiclinks.internal.a
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return FirebaseDynamicLinkRegistrar.a(oVar);
            }
        });
        return Arrays.asList(bVarA.d());
    }
}

package com.google.firebase.abt.component;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.r;
import com.google.firebase.components.u;
import com.google.firebase.o.h;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AbtRegistrar implements r {
    static /* synthetic */ b a(o oVar) {
        return new b((Context) oVar.a(Context.class), oVar.b(com.google.firebase.analytics.a.a.class));
    }

    @Override // com.google.firebase.components.r
    public List<n<?>> getComponents() {
        n.b bVarA = n.a(b.class);
        bVarA.b(u.j(Context.class));
        bVarA.b(u.i(com.google.firebase.analytics.a.a.class));
        bVarA.f(new q() { // from class: com.google.firebase.abt.component.a
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return AbtRegistrar.a(oVar);
            }
        });
        return Arrays.asList(bVarA.d(), h.a("fire-abt", "21.0.1"));
    }
}

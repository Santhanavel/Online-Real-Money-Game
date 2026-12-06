package com.google.firebase.datatransport;

import android.content.Context;
import androidx.annotation.Keep;
import com.google.android.datatransport.cct.c;
import com.google.android.datatransport.f;
import com.google.android.datatransport.runtime.t;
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
public class TransportRegistrar implements r {
    static /* synthetic */ f a(o oVar) {
        t.f((Context) oVar.a(Context.class));
        return t.c().g(c.g);
    }

    @Override // com.google.firebase.components.r
    public List<n<?>> getComponents() {
        n.b bVarA = n.a(f.class);
        bVarA.b(u.j(Context.class));
        bVarA.f(new q() { // from class: com.google.firebase.datatransport.a
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return TransportRegistrar.a(oVar);
            }
        });
        return Arrays.asList(bVarA.d(), h.a("fire-transport", BuildConfig.VERSION_NAME));
    }
}

package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.r;
import com.google.firebase.components.u;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class CrashlyticsNdkRegistrar implements r {
    /* JADX INFO: Access modifiers changed from: private */
    public com.google.firebase.crashlytics.h.c a(o oVar) {
        Context context = (Context) oVar.a(Context.class);
        return e.e(context, !com.google.firebase.crashlytics.h.e.g(context));
    }

    @Override // com.google.firebase.components.r
    public List<n<?>> getComponents() {
        n.b bVarA = n.a(com.google.firebase.crashlytics.h.c.class);
        bVarA.b(u.j(Context.class));
        bVarA.f(new q() { // from class: com.google.firebase.crashlytics.ndk.a
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return this.a.a(oVar);
            }
        });
        bVarA.e();
        return Arrays.asList(bVarA.d(), com.google.firebase.o.h.a("fire-cls-ndk", "18.2.11"));
    }
}

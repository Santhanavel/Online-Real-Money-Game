package com.google.firebase.analytics.connector.internal;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.Keep;
import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.r;
import com.google.firebase.components.u;
import com.google.firebase.h;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public class AnalyticsConnectorRegistrar implements r {
    @Override // com.google.firebase.components.r
    @Keep
    @SuppressLint({"MissingPermission"})
    public List<n<?>> getComponents() {
        n.b bVarA = n.a(com.google.firebase.analytics.a.a.class);
        bVarA.b(u.j(h.class));
        bVarA.b(u.j(Context.class));
        bVarA.b(u.j(com.google.firebase.l.d.class));
        bVarA.f(new q() { // from class: com.google.firebase.analytics.connector.internal.a
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return com.google.firebase.analytics.a.b.h((h) oVar.a(h.class), (Context) oVar.a(Context.class), (com.google.firebase.l.d) oVar.a(com.google.firebase.l.d.class));
            }
        });
        bVarA.e();
        return Arrays.asList(bVarA.d(), com.google.firebase.o.h.a("fire-analytics", "21.0.0"));
    }
}

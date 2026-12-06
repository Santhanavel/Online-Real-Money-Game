package com.google.firebase.crash.component;

import androidx.annotation.Keep;
import com.google.firebase.components.n;
import com.google.firebase.components.r;
import com.google.firebase.components.u;
import com.google.firebase.crash.FirebaseCrash;
import com.google.firebase.h;
import com.google.firebase.l.d;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
@Keep
public class FirebaseCrashRegistrar implements r {
    @Override // com.google.firebase.components.r
    public List<n<?>> getComponents() {
        n.b bVarA = n.a(FirebaseCrash.class);
        bVarA.b(u.j(h.class));
        bVarA.b(u.j(d.class));
        bVarA.b(u.h(com.google.firebase.analytics.a.a.class));
        bVarA.f(a.a);
        bVarA.e();
        return Arrays.asList(bVarA.d());
    }
}

package com.google.firebase.o;

import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.u;
import java.util.Iterator;
import java.util.Set;

/* JADX INFO: compiled from: DefaultUserAgentPublisher.java */
/* JADX INFO: loaded from: classes2.dex */
public class d implements i {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final e f4807b;

    d(Set<g> set, e eVar) {
        this.a = d(set);
        this.f4807b = eVar;
    }

    public static n<i> b() {
        n.b bVarA = n.a(i.class);
        bVarA.b(u.l(g.class));
        bVarA.f(new q() { // from class: com.google.firebase.o.a
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return d.c(oVar);
            }
        });
        return bVarA.d();
    }

    static /* synthetic */ i c(o oVar) {
        return new d(oVar.d(g.class), e.a());
    }

    private static String d(Set<g> set) {
        StringBuilder sb = new StringBuilder();
        Iterator<g> it = set.iterator();
        while (it.hasNext()) {
            g next = it.next();
            sb.append(next.b());
            sb.append('/');
            sb.append(next.c());
            if (it.hasNext()) {
                sb.append(' ');
            }
        }
        return sb.toString();
    }

    @Override // com.google.firebase.o.i
    public String a() {
        if (this.f4807b.b().isEmpty()) {
            return this.a;
        }
        return this.a + ' ' + d(this.f4807b.b());
    }
}

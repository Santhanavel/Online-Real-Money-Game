package com.google.firebase.o;

import android.content.Context;
import com.google.firebase.components.n;
import com.google.firebase.components.o;
import com.google.firebase.components.q;
import com.google.firebase.components.u;

/* JADX INFO: compiled from: LibraryVersionComponent.java */
/* JADX INFO: loaded from: classes2.dex */
public class h {

    /* JADX INFO: compiled from: LibraryVersionComponent.java */
    public interface a<T> {
        String a(T t2);
    }

    public static n<?> a(String str, String str2) {
        return n.g(g.a(str, str2), g.class);
    }

    public static n<?> b(final String str, final a<Context> aVar) {
        n.b bVarH = n.h(g.class);
        bVarH.b(u.j(Context.class));
        bVarH.f(new q() { // from class: com.google.firebase.o.b
            @Override // com.google.firebase.components.q
            public final Object a(o oVar) {
                return g.a(str, aVar.a((Context) oVar.a(Context.class)));
            }
        });
        return bVarH.d();
    }
}

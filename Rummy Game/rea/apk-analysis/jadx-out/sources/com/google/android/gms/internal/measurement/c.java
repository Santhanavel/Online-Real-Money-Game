package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f3672b;
    private final List c;

    public c() {
        this.a = new b("", 0L, null);
        this.f3672b = new b("", 0L, null);
        this.c = new ArrayList();
    }

    public final b a() {
        return this.a;
    }

    public final b b() {
        return this.f3672b;
    }

    public final List c() {
        return this.c;
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        c cVar = new c(this.a.clone());
        Iterator it = this.c.iterator();
        while (it.hasNext()) {
            cVar.c.add(((b) it.next()).clone());
        }
        return cVar;
    }

    public final void d(b bVar) {
        this.a = bVar;
        this.f3672b = bVar.clone();
        this.c.clear();
    }

    public final void e(String str, long j, Map map) {
        this.c.add(new b(str, j, map));
    }

    public final void f(b bVar) {
        this.f3672b = bVar;
    }

    public c(b bVar) {
        this.a = bVar;
        this.f3672b = bVar.clone();
        this.c = new ArrayList();
    }
}

package androidx.work.impl;

import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.m;
import androidx.work.n;
import androidx.work.o;
import androidx.work.s;
import androidx.work.u;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: WorkContinuationImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends s {
    private static final String j = m.f("WorkContinuationImpl");
    private final j a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f1792b;
    private final ExistingWorkPolicy c;
    private final List<? extends u> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f1793e;
    private final List<String> f;
    private final List<g> g;
    private boolean h;
    private o i;

    public g(j jVar, List<? extends u> list) {
        this(jVar, null, ExistingWorkPolicy.KEEP, list, null);
    }

    private static boolean k(g gVar, Set<String> set) {
        set.addAll(gVar.e());
        Set<String> setN = n(gVar);
        Iterator<String> it = set.iterator();
        while (it.hasNext()) {
            if (setN.contains(it.next())) {
                return true;
            }
        }
        List<g> listG = gVar.g();
        if (listG != null && !listG.isEmpty()) {
            Iterator<g> it2 = listG.iterator();
            while (it2.hasNext()) {
                if (k(it2.next(), set)) {
                    return true;
                }
            }
        }
        set.removeAll(gVar.e());
        return false;
    }

    public static Set<String> n(g gVar) {
        HashSet hashSet = new HashSet();
        List<g> listG = gVar.g();
        if (listG != null && !listG.isEmpty()) {
            Iterator<g> it = listG.iterator();
            while (it.hasNext()) {
                hashSet.addAll(it.next().e());
            }
        }
        return hashSet;
    }

    @Override // androidx.work.s
    public o a() {
        if (this.h) {
            m.c().h(j, String.format("Already enqueued work ids (%s)", TextUtils.join(", ", this.f1793e)), new Throwable[0]);
        } else {
            androidx.work.impl.utils.b bVar = new androidx.work.impl.utils.b(this);
            this.a.x().b(bVar);
            this.i = bVar.d();
        }
        return this.i;
    }

    @Override // androidx.work.s
    public s c(List<n> list) {
        return list.isEmpty() ? this : new g(this.a, this.f1792b, ExistingWorkPolicy.KEEP, list, Collections.singletonList(this));
    }

    public ExistingWorkPolicy d() {
        return this.c;
    }

    public List<String> e() {
        return this.f1793e;
    }

    public String f() {
        return this.f1792b;
    }

    public List<g> g() {
        return this.g;
    }

    public List<? extends u> h() {
        return this.d;
    }

    public j i() {
        return this.a;
    }

    public boolean j() {
        return k(this, new HashSet());
    }

    public boolean l() {
        return this.h;
    }

    public void m() {
        this.h = true;
    }

    public g(j jVar, String str, ExistingWorkPolicy existingWorkPolicy, List<? extends u> list) {
        this(jVar, str, existingWorkPolicy, list, null);
    }

    public g(j jVar, String str, ExistingWorkPolicy existingWorkPolicy, List<? extends u> list, List<g> list2) {
        this.a = jVar;
        this.f1792b = str;
        this.c = existingWorkPolicy;
        this.d = list;
        this.g = list2;
        this.f1793e = new ArrayList(this.d.size());
        this.f = new ArrayList();
        if (list2 != null) {
            Iterator<g> it = list2.iterator();
            while (it.hasNext()) {
                this.f.addAll(it.next().f);
            }
        }
        for (int i = 0; i < list.size(); i++) {
            String strA = list.get(i).a();
            this.f1793e.add(strA);
            this.f.add(strA);
        }
    }
}

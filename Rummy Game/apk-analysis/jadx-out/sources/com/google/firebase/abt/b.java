package com.google.firebase.abt;

import android.content.Context;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: FirebaseABTesting.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private final com.google.firebase.m.b<com.google.firebase.analytics.a.a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4431b;
    private Integer c = null;

    public b(Context context, com.google.firebase.m.b<com.google.firebase.analytics.a.a> bVar, String str) {
        this.a = bVar;
        this.f4431b = str;
    }

    private void a(com.google.firebase.analytics.a.a.c cVar) {
        this.a.get().b(cVar);
    }

    private void b(List<a> list) {
        ArrayDeque arrayDeque = new ArrayDeque(d());
        int iG = g();
        for (a aVar : list) {
            while (arrayDeque.size() >= iG) {
                i(((com.google.firebase.analytics.a.a.c) arrayDeque.pollFirst()).f4434b);
            }
            com.google.firebase.analytics.a.a.c cVarD = aVar.d(this.f4431b);
            a(cVarD);
            arrayDeque.offer(cVarD);
        }
    }

    private static List<a> c(List<Map<String, String>> list) throws AbtException {
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, String>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(a.a(it.next()));
        }
        return arrayList;
    }

    private List<com.google.firebase.analytics.a.a.c> d() {
        return this.a.get().e(this.f4431b, "");
    }

    private ArrayList<a> e(List<a> list, Set<String> set) {
        ArrayList<a> arrayList = new ArrayList<>();
        for (a aVar : list) {
            if (!set.contains(aVar.b())) {
                arrayList.add(aVar);
            }
        }
        return arrayList;
    }

    private ArrayList<com.google.firebase.analytics.a.a.c> f(List<com.google.firebase.analytics.a.a.c> list, Set<String> set) {
        ArrayList<com.google.firebase.analytics.a.a.c> arrayList = new ArrayList<>();
        for (com.google.firebase.analytics.a.a.c cVar : list) {
            if (!set.contains(cVar.f4434b)) {
                arrayList.add(cVar);
            }
        }
        return arrayList;
    }

    private int g() {
        if (this.c == null) {
            this.c = Integer.valueOf(this.a.get().d(this.f4431b));
        }
        return this.c.intValue();
    }

    private void i(String str) {
        this.a.get().clearConditionalUserProperty(str, null, null);
    }

    private void j(Collection<com.google.firebase.analytics.a.a.c> collection) {
        Iterator<com.google.firebase.analytics.a.a.c> it = collection.iterator();
        while (it.hasNext()) {
            i(it.next().f4434b);
        }
    }

    private void l(List<a> list) throws AbtException {
        if (list.isEmpty()) {
            h();
            return;
        }
        HashSet hashSet = new HashSet();
        Iterator<a> it = list.iterator();
        while (it.hasNext()) {
            hashSet.add(it.next().b());
        }
        List<com.google.firebase.analytics.a.a.c> listD = d();
        HashSet hashSet2 = new HashSet();
        Iterator<com.google.firebase.analytics.a.a.c> it2 = listD.iterator();
        while (it2.hasNext()) {
            hashSet2.add(it2.next().f4434b);
        }
        j(f(listD, hashSet));
        b(e(list, hashSet2));
    }

    private void m() throws AbtException {
        if (this.a.get() == null) {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }

    public void h() throws AbtException {
        m();
        j(d());
    }

    public void k(List<Map<String, String>> list) throws AbtException {
        m();
        if (list == null) {
            throw new IllegalArgumentException("The replacementExperiments list is null.");
        }
        l(c(list));
    }
}

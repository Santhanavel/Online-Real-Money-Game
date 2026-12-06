package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.view.View;
import com.google.android.gms.common.api.Scope;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class e {
    private final Account a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<Scope> f3568b;
    private final Set<Scope> c;
    private final Map<com.google.android.gms.common.api.a<?>, e0> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final View f3569e;
    private final String f;
    private final String g;
    private final p1.c.a.c.e.a h;
    private Integer i;

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public static final class a {
        private Account a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private u.b.b<Scope> f3570b;
        private String c;
        private String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private p1.c.a.c.e.a f3571e = p1.c.a.c.e.a.j;

        public e a() {
            return new e(this.a, this.f3570b, null, 0, null, this.c, this.d, this.f3571e, false);
        }

        public a b(String str) {
            this.c = str;
            return this;
        }

        public final a c(Collection<Scope> collection) {
            if (this.f3570b == null) {
                this.f3570b = new u.b.b<>();
            }
            this.f3570b.addAll(collection);
            return this;
        }

        public final a d(Account account) {
            this.a = account;
            return this;
        }

        public final a e(String str) {
            this.d = str;
            return this;
        }
    }

    public e(Account account, Set<Scope> set, Map<com.google.android.gms.common.api.a<?>, e0> map, int i, View view, String str, String str2, p1.c.a.c.e.a aVar, boolean z) {
        this.a = account;
        this.f3568b = set == null ? Collections.emptySet() : Collections.unmodifiableSet(set);
        this.d = map == null ? Collections.emptyMap() : map;
        this.f3569e = view;
        this.f = str;
        this.g = str2;
        this.h = aVar == null ? p1.c.a.c.e.a.j : aVar;
        HashSet hashSet = new HashSet(this.f3568b);
        Iterator<e0> it = this.d.values().iterator();
        while (it.hasNext()) {
            hashSet.addAll(it.next().a);
        }
        this.c = Collections.unmodifiableSet(hashSet);
    }

    public Account a() {
        return this.a;
    }

    @Deprecated
    public String b() {
        Account account = this.a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Account c() {
        Account account = this.a;
        return account != null ? account : new Account("<<default account>>", "com.google");
    }

    public Set<Scope> d() {
        return this.c;
    }

    public Set<Scope> e(com.google.android.gms.common.api.a<?> aVar) {
        e0 e0Var = this.d.get(aVar);
        if (e0Var == null || e0Var.a.isEmpty()) {
            return this.f3568b;
        }
        HashSet hashSet = new HashSet(this.f3568b);
        hashSet.addAll(e0Var.a);
        return hashSet;
    }

    public String f() {
        return this.f;
    }

    public Set<Scope> g() {
        return this.f3568b;
    }

    public final p1.c.a.c.e.a h() {
        return this.h;
    }

    public final Integer i() {
        return this.i;
    }

    public final String j() {
        return this.g;
    }

    public final Map<com.google.android.gms.common.api.a<?>, e0> k() {
        return this.d;
    }

    public final void l(Integer num) {
        this.i = num;
    }
}

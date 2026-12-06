package com.google.android.play.core.assetpacks;

import android.content.Intent;
import android.os.Bundle;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.ReentrantLock;

/* JADX INFO: loaded from: classes2.dex */
final class k1 {
    private static final com.google.android.play.core.internal.g f = new com.google.android.play.core.internal.g("ExtractorSessionStoreView");
    private final a0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.play.core.internal.c1<j3> f4324b;
    private final w0 c;
    private final Map<Integer, h1> d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final ReentrantLock f4325e = new ReentrantLock();

    k1(a0 a0Var, com.google.android.play.core.internal.c1<j3> c1Var, w0 w0Var, com.google.android.play.core.internal.c1<Executor> c1Var2) {
        this.a = a0Var;
        this.f4324b = c1Var;
        this.c = w0Var;
    }

    private final Map<String, h1> o(final List<String> list) {
        return (Map) p(new j1(this, list) { // from class: com.google.android.play.core.assetpacks.c1
            private final k1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final List f4288b;

            {
                this.a = this;
                this.f4288b = list;
            }

            @Override // com.google.android.play.core.assetpacks.j1
            public final Object a() {
                return this.a.h(this.f4288b);
            }
        });
    }

    private final <T> T p(j1<T> j1Var) {
        try {
            a();
            return j1Var.a();
        } finally {
            b();
        }
    }

    private final h1 q(int i) {
        Map<Integer, h1> map = this.d;
        Integer numValueOf = Integer.valueOf(i);
        h1 h1Var = map.get(numValueOf);
        if (h1Var != null) {
            return h1Var;
        }
        throw new s0(String.format("Could not find session %d while trying to get it", numValueOf), i);
    }

    private static String r(Bundle bundle) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        if (stringArrayList == null || stringArrayList.isEmpty()) {
            throw new s0("Session without pack received.");
        }
        return stringArrayList.get(0);
    }

    private static <T> List<T> s(List<T> list) {
        return list == null ? Collections.emptyList() : list;
    }

    final void a() {
        this.f4325e.lock();
    }

    final void b() {
        this.f4325e.unlock();
    }

    final Map<Integer, h1> c() {
        return this.d;
    }

    final boolean d(final Bundle bundle) {
        return ((Boolean) p(new j1(this, bundle) { // from class: com.google.android.play.core.assetpacks.z0
            private final k1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Bundle f4377b;

            {
                this.a = this;
                this.f4377b = bundle;
            }

            @Override // com.google.android.play.core.assetpacks.j1
            public final Object a() {
                return this.a.j(this.f4377b);
            }
        })).booleanValue();
    }

    final boolean e(final Bundle bundle) {
        return ((Boolean) p(new j1(this, bundle) { // from class: com.google.android.play.core.assetpacks.a1
            private final k1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final Bundle f4283b;

            {
                this.a = this;
                this.f4283b = bundle;
            }

            @Override // com.google.android.play.core.assetpacks.j1
            public final Object a() {
                return this.a.i(this.f4283b);
            }
        })).booleanValue();
    }

    final void f(final String str, final int i, final long j) {
        p(new j1(this, str, i, j) { // from class: com.google.android.play.core.assetpacks.b1
            private final k1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final String f4285b;
            private final int c;
            private final long d;

            {
                this.a = this;
                this.f4285b = str;
                this.c = i;
                this.d = j;
            }

            @Override // com.google.android.play.core.assetpacks.j1
            public final Object a() {
                this.a.k(this.f4285b, this.c, this.d);
                return null;
            }
        });
    }

    final void g(final int i) {
        p(new j1(this, i) { // from class: com.google.android.play.core.assetpacks.e1
            private final k1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f4297b;

            {
                this.a = this;
                this.f4297b = i;
            }

            @Override // com.google.android.play.core.assetpacks.j1
            public final Object a() {
                this.a.m(this.f4297b);
                return null;
            }
        });
    }

    final /* synthetic */ Map h(List list) {
        HashMap map = new HashMap();
        for (h1 h1Var : this.d.values()) {
            String str = h1Var.c.a;
            if (list.contains(str)) {
                h1 h1Var2 = (h1) map.get(str);
                if ((h1Var2 == null ? -1 : h1Var2.a) < h1Var.a) {
                    map.put(str, h1Var);
                }
            }
        }
        return map;
    }

    final /* synthetic */ Boolean i(Bundle bundle) {
        int i = bundle.getInt("session_id");
        if (i == 0) {
            return Boolean.TRUE;
        }
        Map<Integer, h1> map = this.d;
        Integer numValueOf = Integer.valueOf(i);
        if (!map.containsKey(numValueOf)) {
            return Boolean.TRUE;
        }
        h1 h1Var = this.d.get(numValueOf);
        if (h1Var.c.c == 6) {
            return Boolean.FALSE;
        }
        return Boolean.valueOf(!u1.g(h1Var.c.c, bundle.getInt(com.google.android.play.core.internal.k1.e("status", r(bundle)))));
    }

    final /* synthetic */ Boolean j(Bundle bundle) {
        int i = bundle.getInt("session_id");
        if (i == 0) {
            return Boolean.FALSE;
        }
        Map<Integer, h1> map = this.d;
        Integer numValueOf = Integer.valueOf(i);
        boolean z = true;
        if (map.containsKey(numValueOf)) {
            h1 h1VarQ = q(i);
            int i2 = bundle.getInt(com.google.android.play.core.internal.k1.e("status", h1VarQ.c.a));
            if (u1.g(h1VarQ.c.c, i2)) {
                f.a("Found stale update for session %s with status %d.", numValueOf, Integer.valueOf(h1VarQ.c.c));
                g1 g1Var = h1VarQ.c;
                String str = g1Var.a;
                int i3 = g1Var.c;
                if (i3 == 4) {
                    this.f4324b.a().d(i, str);
                } else if (i3 == 5) {
                    this.f4324b.a().b(i);
                } else if (i3 == 6) {
                    this.f4324b.a().g(Arrays.asList(str));
                }
            } else {
                h1VarQ.c.c = i2;
                if (u1.e(i2)) {
                    g(i);
                    this.c.a(h1VarQ.c.a);
                } else {
                    for (i1 i1Var : h1VarQ.c.f4310e) {
                        ArrayList parcelableArrayList = bundle.getParcelableArrayList(com.google.android.play.core.internal.k1.f("chunk_intents", h1VarQ.c.a, i1Var.a));
                        if (parcelableArrayList != null) {
                            for (int i4 = 0; i4 < parcelableArrayList.size(); i4++) {
                                if (parcelableArrayList.get(i4) != null && ((Intent) parcelableArrayList.get(i4)).getData() != null) {
                                    i1Var.d.get(i4).a = true;
                                }
                            }
                        }
                    }
                }
            }
        } else {
            String strR = r(bundle);
            long j = bundle.getLong(com.google.android.play.core.internal.k1.e("pack_version", strR));
            int i5 = bundle.getInt(com.google.android.play.core.internal.k1.e("status", strR));
            long j2 = bundle.getLong(com.google.android.play.core.internal.k1.e("total_bytes_to_download", strR));
            ArrayList<String> stringArrayList = bundle.getStringArrayList(com.google.android.play.core.internal.k1.e("slice_ids", strR));
            ArrayList arrayList = new ArrayList();
            for (String str2 : s(stringArrayList)) {
                ArrayList parcelableArrayList2 = bundle.getParcelableArrayList(com.google.android.play.core.internal.k1.f("chunk_intents", strR, str2));
                ArrayList arrayList2 = new ArrayList();
                Iterator it = s(parcelableArrayList2).iterator();
                while (it.hasNext()) {
                    if (((Intent) it.next()) == null) {
                        z = false;
                    }
                    arrayList2.add(new f1(z));
                    z = true;
                }
                String string = bundle.getString(com.google.android.play.core.internal.k1.f("uncompressed_hash_sha256", strR, str2));
                long j3 = bundle.getLong(com.google.android.play.core.internal.k1.f("uncompressed_size", strR, str2));
                int i6 = bundle.getInt(com.google.android.play.core.internal.k1.f("patch_format", strR, str2), 0);
                arrayList.add(i6 != 0 ? new i1(str2, string, j3, arrayList2, 0, i6) : new i1(str2, string, j3, arrayList2, bundle.getInt(com.google.android.play.core.internal.k1.f("compression_format", strR, str2), 0), 0));
                z = true;
            }
            this.d.put(Integer.valueOf(i), new h1(i, bundle.getInt(Constants.EXTRA_KEY_APP_VERSION_CODE), new g1(strR, j, i5, j2, arrayList)));
        }
        return Boolean.TRUE;
    }

    final /* synthetic */ void k(String str, int i, long j) {
        h1 h1Var = o(Arrays.asList(str)).get(str);
        if (h1Var == null || u1.e(h1Var.c.c)) {
            f.b(String.format("Could not find pack %s while trying to complete it", str), new Object[0]);
        }
        this.a.b(str, i, j);
        h1Var.c.c = 4;
    }

    final /* synthetic */ void l(int i) {
        q(i).c.c = 5;
    }

    final /* synthetic */ void m(int i) {
        h1 h1VarQ = q(i);
        if (!u1.e(h1VarQ.c.c)) {
            throw new s0(String.format("Could not safely delete session %d because it is not in a terminal state.", Integer.valueOf(i)), i);
        }
        a0 a0Var = this.a;
        g1 g1Var = h1VarQ.c;
        a0Var.b(g1Var.a, h1VarQ.f4312b, g1Var.f4309b);
        g1 g1Var2 = h1VarQ.c;
        int i2 = g1Var2.c;
        if (i2 == 5 || i2 == 6) {
            this.a.c(g1Var2.a, h1VarQ.f4312b, g1Var2.f4309b);
        }
    }

    final void n(final int i) {
        p(new j1(this, i) { // from class: com.google.android.play.core.assetpacks.d1
            private final k1 a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f4291b;

            {
                this.a = this;
                this.f4291b = i;
            }

            @Override // com.google.android.play.core.assetpacks.j1
            public final Object a() {
                this.a.l(this.f4291b);
                return null;
            }
        });
    }
}

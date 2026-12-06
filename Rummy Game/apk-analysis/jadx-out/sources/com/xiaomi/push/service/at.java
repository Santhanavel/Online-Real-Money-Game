package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.util.Pair;
import com.xiaomi.push.dn;
import java.util.HashSet;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class at {
    private static volatile at a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected SharedPreferences f717a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private HashSet<a> f718a = new HashSet<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SharedPreferences f5508b;

    public static abstract class a implements Runnable {
        private int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private String f719a;

        public a(int i, String str) {
            this.a = i;
            this.f719a = str;
        }

        protected abstract void a();

        public boolean equals(Object obj) {
            return (obj instanceof a) && this.a == ((a) obj).a;
        }

        public int hashCode() {
            return this.a;
        }

        @Override // java.lang.Runnable
        public final void run() {
            a();
        }
    }

    private at(Context context) {
        this.f717a = context.getSharedPreferences("mipush_oc_normal", 0);
        this.f5508b = context.getSharedPreferences("mipush_oc_custom", 0);
    }

    public static at a(Context context) {
        if (a == null) {
            synchronized (at.class) {
                if (a == null) {
                    a = new at(context);
                }
            }
        }
        return a;
    }

    private String a(int i) {
        return "oc_" + i;
    }

    private String a(dn dnVar) {
        return "oc_version_" + dnVar.a();
    }

    private void a(SharedPreferences.Editor editor, Pair<Integer, Object> pair, String str) {
        Object obj = pair.second;
        if (obj instanceof Integer) {
            editor.putInt(str, ((Integer) obj).intValue());
            return;
        }
        if (obj instanceof Long) {
            editor.putLong(str, ((Long) obj).longValue());
        } else if (obj instanceof String) {
            editor.putString(str, (String) obj);
        } else if (obj instanceof Boolean) {
            editor.putBoolean(str, ((Boolean) obj).booleanValue());
        }
    }

    public int a(int i, int i2) {
        try {
            String strA = a(i);
            if (this.f5508b.contains(strA)) {
                return this.f5508b.getInt(strA, 0);
            }
            return this.f717a.contains(strA) ? this.f717a.getInt(strA, 0) : i2;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a(i + " oc int error " + e2);
            return i2;
        }
    }

    public int a(dn dnVar, int i) {
        try {
            return this.f717a.getInt(a(dnVar), i);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a(dnVar + " version error " + e2);
            return i;
        }
    }

    public synchronized void a() {
        this.f718a.clear();
    }

    public synchronized void a(a aVar) {
        if (!this.f718a.contains(aVar)) {
            this.f718a.add(aVar);
        }
    }

    public void a(List<Pair<Integer, Object>> list) {
        if (com.xiaomi.push.x.a(list)) {
            return;
        }
        SharedPreferences.Editor editorEdit = this.f5508b.edit();
        for (Pair<Integer, Object> pair : list) {
            Object obj = pair.first;
            if (obj != null) {
                String strA = a(((Integer) obj).intValue());
                if (pair.second == null) {
                    editorEdit.remove(strA);
                } else {
                    a(editorEdit, pair, strA);
                }
            }
        }
        editorEdit.apply();
    }

    public void a(List<Pair<dn, Integer>> list, List<Pair<Integer, Object>> list2) {
        if (com.xiaomi.push.x.a(list) || com.xiaomi.push.x.a(list2)) {
            com.xiaomi.channel.commonutils.logger.b.m28a("not update oc, because versions or configs are empty");
            return;
        }
        SharedPreferences.Editor editorEdit = this.f717a.edit();
        editorEdit.clear();
        for (Pair<dn, Integer> pair : list) {
            Object obj = pair.first;
            if (obj != null && pair.second != null) {
                editorEdit.putInt(a((dn) obj), ((Integer) pair.second).intValue());
            }
        }
        for (Pair<Integer, Object> pair2 : list2) {
            Object obj2 = pair2.first;
            if (obj2 != null && pair2.second != null) {
                a(editorEdit, pair2, a(((Integer) obj2).intValue()));
            }
        }
        editorEdit.apply();
    }

    public boolean a(int i, boolean z) {
        try {
            String strA = a(i);
            if (this.f5508b.contains(strA)) {
                return this.f5508b.getBoolean(strA, false);
            }
            return this.f717a.contains(strA) ? this.f717a.getBoolean(strA, false) : z;
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a(i + " oc boolean error " + e2);
            return z;
        }
    }

    void b() {
        com.xiaomi.channel.commonutils.logger.b.c("OC_Callback : receive new oc data");
        HashSet<a> hashSet = new HashSet();
        synchronized (this) {
            hashSet.addAll(this.f718a);
        }
        for (a aVar : hashSet) {
            if (aVar != null) {
                aVar.run();
            }
        }
        hashSet.clear();
    }
}

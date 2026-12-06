package com.google.firebase.remoteconfig.internal;

import android.content.SharedPreferences;
import java.util.Date;

/* JADX INFO: compiled from: ConfigMetadataClient.java */
/* JADX INFO: loaded from: classes2.dex */
public class n {
    static final Date d = new Date(-1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    static final Date f4896e = new Date(-1);
    private final SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f4897b = new Object();
    private final Object c = new Object();

    /* JADX INFO: compiled from: ConfigMetadataClient.java */
    static class a {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Date f4898b;

        a(int i, Date date) {
            this.a = i;
            this.f4898b = date;
        }

        Date a() {
            return this.f4898b;
        }

        int b() {
            return this.a;
        }
    }

    public n(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    public void a() {
        synchronized (this.f4897b) {
            this.a.edit().clear().commit();
        }
    }

    a b() {
        a aVar;
        synchronized (this.c) {
            aVar = new a(this.a.getInt("num_failed_fetches", 0), new Date(this.a.getLong("backoff_end_time_in_millis", -1L)));
        }
        return aVar;
    }

    public long c() {
        return this.a.getLong("fetch_timeout_in_seconds", 60L);
    }

    public com.google.firebase.remoteconfig.p d() {
        q qVarA;
        synchronized (this.f4897b) {
            long j = this.a.getLong("last_fetch_time_in_millis", -1L);
            int i = this.a.getInt("last_fetch_status", 0);
            com.google.firebase.remoteconfig.q.b bVar = new com.google.firebase.remoteconfig.q.b();
            bVar.d(this.a.getLong("fetch_timeout_in_seconds", 60L));
            bVar.e(this.a.getLong("minimum_fetch_interval_in_seconds", l.j));
            com.google.firebase.remoteconfig.q qVarC = bVar.c();
            q.b bVarD = q.d();
            bVarD.c(i);
            bVarD.d(j);
            bVarD.b(qVarC);
            qVarA = bVarD.a();
        }
        return qVarA;
    }

    String e() {
        return this.a.getString("last_fetch_etag", null);
    }

    Date f() {
        return new Date(this.a.getLong("last_fetch_time_in_millis", -1L));
    }

    public long g() {
        return this.a.getLong("minimum_fetch_interval_in_seconds", l.j);
    }

    void h() {
        i(0, f4896e);
    }

    void i(int i, Date date) {
        synchronized (this.c) {
            this.a.edit().putInt("num_failed_fetches", i).putLong("backoff_end_time_in_millis", date.getTime()).apply();
        }
    }

    public void j(com.google.firebase.remoteconfig.q qVar) {
        synchronized (this.f4897b) {
            this.a.edit().putLong("fetch_timeout_in_seconds", qVar.a()).putLong("minimum_fetch_interval_in_seconds", qVar.b()).commit();
        }
    }

    void k(String str) {
        synchronized (this.f4897b) {
            this.a.edit().putString("last_fetch_etag", str).apply();
        }
    }

    void l() {
        synchronized (this.f4897b) {
            this.a.edit().putInt("last_fetch_status", 1).apply();
        }
    }

    void m(Date date) {
        synchronized (this.f4897b) {
            this.a.edit().putInt("last_fetch_status", -1).putLong("last_fetch_time_in_millis", date.getTime()).apply();
        }
    }

    void n() {
        synchronized (this.f4897b) {
            this.a.edit().putInt("last_fetch_status", 2).apply();
        }
    }
}

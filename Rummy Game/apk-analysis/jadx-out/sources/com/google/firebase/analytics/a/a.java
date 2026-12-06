package com.google.firebase.analytics.a;

import android.os.Bundle;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public interface a {

    /* JADX INFO: renamed from: com.google.firebase.analytics.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    public interface InterfaceC0244a {
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    public interface b {
        void a(int i, Bundle bundle);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-measurement-connector@@19.0.0 */
    public static class c {
        public String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f4434b;
        public Object c;
        public String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f4435e;
        public String f;
        public Bundle g;
        public String h;
        public Bundle i;
        public long j;
        public String k;
        public Bundle l;
        public long m;
        public boolean n;
        public long o;
    }

    Map<String, Object> a(boolean z);

    void b(c cVar);

    void c(String str, String str2, Bundle bundle);

    void clearConditionalUserProperty(String str, String str2, Bundle bundle);

    int d(String str);

    List<c> e(String str, String str2);

    void f(String str, String str2, Object obj);

    InterfaceC0244a g(String str, b bVar);
}

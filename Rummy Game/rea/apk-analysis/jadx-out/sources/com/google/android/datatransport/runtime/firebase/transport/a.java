package com.google.android.datatransport.runtime.firebase.transport;

import com.google.android.datatransport.runtime.m;
import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ClientMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    private final e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<c> f3338b;
    private final b c;
    private final String d;

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.firebase.transport.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClientMetrics.java */
    public static final class C0217a {
        private e a = null;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<c> f3339b = new ArrayList();
        private b c = null;
        private String d = "";

        C0217a() {
        }

        public C0217a a(c cVar) {
            this.f3339b.add(cVar);
            return this;
        }

        public a b() {
            return new a(this.a, Collections.unmodifiableList(this.f3339b), this.c, this.d);
        }

        public C0217a c(String str) {
            this.d = str;
            return this;
        }

        public C0217a d(b bVar) {
            this.c = bVar;
            return this;
        }

        public C0217a e(e eVar) {
            this.a = eVar;
            return this;
        }
    }

    static {
        new C0217a().b();
    }

    a(e eVar, List<c> list, b bVar, String str) {
        this.a = eVar;
        this.f3338b = list;
        this.c = bVar;
        this.d = str;
    }

    public static C0217a e() {
        return new C0217a();
    }

    @Protobuf(tag = 4)
    public String a() {
        return this.d;
    }

    @Protobuf(tag = 3)
    public b b() {
        return this.c;
    }

    @Protobuf(tag = 2)
    public List<c> c() {
        return this.f3338b;
    }

    @Protobuf(tag = 1)
    public e d() {
        return this.a;
    }

    public byte[] f() {
        return m.a(this);
    }
}

package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: LogSourceMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<LogEventDropped> f3340b;

    /* JADX INFO: compiled from: LogSourceMetrics.java */
    public static final class a {
        private String a = "";

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private List<LogEventDropped> f3341b = new ArrayList();

        a() {
        }

        public c a() {
            return new c(this.a, Collections.unmodifiableList(this.f3341b));
        }

        public a b(List<LogEventDropped> list) {
            this.f3341b = list;
            return this;
        }

        public a c(String str) {
            this.a = str;
            return this;
        }
    }

    static {
        new a().a();
    }

    c(String str, List<LogEventDropped> list) {
        this.a = str;
        this.f3340b = list;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 2)
    public List<LogEventDropped> a() {
        return this.f3340b;
    }

    @Protobuf(tag = 1)
    public String b() {
        return this.a;
    }
}

package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: compiled from: GlobalMetrics.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {
    private final d a;

    /* JADX INFO: compiled from: GlobalMetrics.java */
    public static final class a {
        private d a = null;

        a() {
        }

        public b a() {
            return new b(this.a);
        }

        public a b(d dVar) {
            this.a = dVar;
            return this;
        }
    }

    static {
        new a().a();
    }

    b(d dVar) {
        this.a = dVar;
    }

    public static a b() {
        return new a();
    }

    @Protobuf(tag = 1)
    public d a() {
        return this.a;
    }
}

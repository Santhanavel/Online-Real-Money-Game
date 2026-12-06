package com.google.android.datatransport.runtime.firebase.transport;

import com.google.firebase.encoders.proto.Protobuf;

/* JADX INFO: loaded from: classes2.dex */
public final class LogEventDropped {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Reason f3336b;

    public enum Reason implements com.google.firebase.encoders.proto.e {
        REASON_UNKNOWN(0),
        MESSAGE_TOO_OLD(1),
        CACHE_FULL(2),
        PAYLOAD_TOO_BIG(3),
        MAX_RETRIES_REACHED(4),
        INVALID_PAYLOD(5),
        SERVER_ERROR(6);

        private final int number_;

        Reason(int i) {
            this.number_ = i;
        }

        @Override // com.google.firebase.encoders.proto.e
        public int getNumber() {
            return this.number_;
        }
    }

    public static final class a {
        private long a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Reason f3337b = Reason.REASON_UNKNOWN;

        a() {
        }

        public LogEventDropped a() {
            return new LogEventDropped(this.a, this.f3337b);
        }

        public a b(long j) {
            this.a = j;
            return this;
        }

        public a c(Reason reason) {
            this.f3337b = reason;
            return this;
        }
    }

    static {
        new a().a();
    }

    LogEventDropped(long j, Reason reason) {
        this.a = j;
        this.f3336b = reason;
    }

    public static a c() {
        return new a();
    }

    @Protobuf(tag = 1)
    public long a() {
        return this.a;
    }

    @Protobuf(tag = 3)
    public Reason b() {
        return this.f3336b;
    }
}

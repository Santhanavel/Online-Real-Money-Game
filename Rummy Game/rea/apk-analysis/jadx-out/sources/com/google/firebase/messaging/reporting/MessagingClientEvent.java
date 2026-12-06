package com.google.firebase.messaging.reporting;

import com.google.firebase.encoders.proto.Protobuf;
import com.google.firebase.encoders.proto.e;

/* JADX INFO: loaded from: classes2.dex */
public final class MessagingClientEvent {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4785b;
    private final String c;
    private final MessageType d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SDKPlatform f4786e;
    private final String f;
    private final String g;
    private final int h;
    private final int i;
    private final String j;
    private final long k;
    private final Event l;
    private final String m;
    private final long n;
    private final String o;

    public enum Event implements e {
        UNKNOWN_EVENT(0),
        MESSAGE_DELIVERED(1),
        MESSAGE_OPEN(2);

        private final int number_;

        Event(int i) {
            this.number_ = i;
        }

        @Override // com.google.firebase.encoders.proto.e
        public int getNumber() {
            return this.number_;
        }
    }

    public enum MessageType implements e {
        UNKNOWN(0),
        DATA_MESSAGE(1),
        TOPIC(2),
        DISPLAY_NOTIFICATION(3);

        private final int number_;

        MessageType(int i) {
            this.number_ = i;
        }

        @Override // com.google.firebase.encoders.proto.e
        public int getNumber() {
            return this.number_;
        }
    }

    public enum SDKPlatform implements e {
        UNKNOWN_OS(0),
        ANDROID(1),
        IOS(2),
        WEB(3);

        private final int number_;

        SDKPlatform(int i) {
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
        private String f4787b = "";
        private String c = "";
        private MessageType d = MessageType.UNKNOWN;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private SDKPlatform f4788e = SDKPlatform.UNKNOWN_OS;
        private String f = "";
        private String g = "";
        private int h = 0;
        private int i = 0;
        private String j = "";
        private long k = 0;
        private Event l = Event.UNKNOWN_EVENT;
        private String m = "";
        private long n = 0;
        private String o = "";

        a() {
        }

        public MessagingClientEvent a() {
            return new MessagingClientEvent(this.a, this.f4787b, this.c, this.d, this.f4788e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o);
        }

        public a b(String str) {
            this.m = str;
            return this;
        }

        public a c(String str) {
            this.g = str;
            return this;
        }

        public a d(String str) {
            this.o = str;
            return this;
        }

        public a e(Event event) {
            this.l = event;
            return this;
        }

        public a f(String str) {
            this.c = str;
            return this;
        }

        public a g(String str) {
            this.f4787b = str;
            return this;
        }

        public a h(MessageType messageType) {
            this.d = messageType;
            return this;
        }

        public a i(String str) {
            this.f = str;
            return this;
        }

        public a j(long j) {
            this.a = j;
            return this;
        }

        public a k(SDKPlatform sDKPlatform) {
            this.f4788e = sDKPlatform;
            return this;
        }

        public a l(String str) {
            this.j = str;
            return this;
        }

        public a m(int i) {
            this.i = i;
            return this;
        }
    }

    static {
        new a().a();
    }

    MessagingClientEvent(long j, String str, String str2, MessageType messageType, SDKPlatform sDKPlatform, String str3, String str4, int i, int i2, String str5, long j2, Event event, String str6, long j3, String str7) {
        this.a = j;
        this.f4785b = str;
        this.c = str2;
        this.d = messageType;
        this.f4786e = sDKPlatform;
        this.f = str3;
        this.g = str4;
        this.h = i;
        this.i = i2;
        this.j = str5;
        this.k = j2;
        this.l = event;
        this.m = str6;
        this.n = j3;
        this.o = str7;
    }

    public static a p() {
        return new a();
    }

    @Protobuf(tag = 13)
    public String a() {
        return this.m;
    }

    @Protobuf(tag = 11)
    public long b() {
        return this.k;
    }

    @Protobuf(tag = 14)
    public long c() {
        return this.n;
    }

    @Protobuf(tag = 7)
    public String d() {
        return this.g;
    }

    @Protobuf(tag = 15)
    public String e() {
        return this.o;
    }

    @Protobuf(tag = 12)
    public Event f() {
        return this.l;
    }

    @Protobuf(tag = 3)
    public String g() {
        return this.c;
    }

    @Protobuf(tag = 2)
    public String h() {
        return this.f4785b;
    }

    @Protobuf(tag = 4)
    public MessageType i() {
        return this.d;
    }

    @Protobuf(tag = 6)
    public String j() {
        return this.f;
    }

    @Protobuf(tag = 8)
    public int k() {
        return this.h;
    }

    @Protobuf(tag = 1)
    public long l() {
        return this.a;
    }

    @Protobuf(tag = 5)
    public SDKPlatform m() {
        return this.f4786e;
    }

    @Protobuf(tag = 10)
    public String n() {
        return this.j;
    }

    @Protobuf(tag = 9)
    public int o() {
        return this.i;
    }
}

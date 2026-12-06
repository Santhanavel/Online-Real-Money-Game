package com.google.firebase.messaging;

import com.google.firebase.messaging.reporting.MessagingClientEvent;
import java.io.IOException;

/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f0 implements com.google.firebase.encoders.g.a {
    public static final com.google.firebase.encoders.g.a a = new f0();

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class a implements com.google.firebase.encoders.c<MessagingClientEvent> {
        static final a a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4759b;
        private static final com.google.firebase.encoders.b c;
        private static final com.google.firebase.encoders.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4760e;
        private static final com.google.firebase.encoders.b f;
        private static final com.google.firebase.encoders.b g;
        private static final com.google.firebase.encoders.b h;
        private static final com.google.firebase.encoders.b i;
        private static final com.google.firebase.encoders.b j;
        private static final com.google.firebase.encoders.b k;
        private static final com.google.firebase.encoders.b l;
        private static final com.google.firebase.encoders.b m;
        private static final com.google.firebase.encoders.b n;
        private static final com.google.firebase.encoders.b o;
        private static final com.google.firebase.encoders.b p;

        static {
            com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("projectNumber");
            com.google.firebase.encoders.proto.c cVarB = com.google.firebase.encoders.proto.c.b();
            cVarB.c(1);
            c0273bA.b(cVarB.a());
            f4759b = c0273bA.a();
            com.google.firebase.encoders.b.C0273b c0273bA2 = com.google.firebase.encoders.b.a("messageId");
            com.google.firebase.encoders.proto.c cVarB2 = com.google.firebase.encoders.proto.c.b();
            cVarB2.c(2);
            c0273bA2.b(cVarB2.a());
            c = c0273bA2.a();
            com.google.firebase.encoders.b.C0273b c0273bA3 = com.google.firebase.encoders.b.a("instanceId");
            com.google.firebase.encoders.proto.c cVarB3 = com.google.firebase.encoders.proto.c.b();
            cVarB3.c(3);
            c0273bA3.b(cVarB3.a());
            d = c0273bA3.a();
            com.google.firebase.encoders.b.C0273b c0273bA4 = com.google.firebase.encoders.b.a("messageType");
            com.google.firebase.encoders.proto.c cVarB4 = com.google.firebase.encoders.proto.c.b();
            cVarB4.c(4);
            c0273bA4.b(cVarB4.a());
            f4760e = c0273bA4.a();
            com.google.firebase.encoders.b.C0273b c0273bA5 = com.google.firebase.encoders.b.a("sdkPlatform");
            com.google.firebase.encoders.proto.c cVarB5 = com.google.firebase.encoders.proto.c.b();
            cVarB5.c(5);
            c0273bA5.b(cVarB5.a());
            f = c0273bA5.a();
            com.google.firebase.encoders.b.C0273b c0273bA6 = com.google.firebase.encoders.b.a("packageName");
            com.google.firebase.encoders.proto.c cVarB6 = com.google.firebase.encoders.proto.c.b();
            cVarB6.c(6);
            c0273bA6.b(cVarB6.a());
            g = c0273bA6.a();
            com.google.firebase.encoders.b.C0273b c0273bA7 = com.google.firebase.encoders.b.a("collapseKey");
            com.google.firebase.encoders.proto.c cVarB7 = com.google.firebase.encoders.proto.c.b();
            cVarB7.c(7);
            c0273bA7.b(cVarB7.a());
            h = c0273bA7.a();
            com.google.firebase.encoders.b.C0273b c0273bA8 = com.google.firebase.encoders.b.a("priority");
            com.google.firebase.encoders.proto.c cVarB8 = com.google.firebase.encoders.proto.c.b();
            cVarB8.c(8);
            c0273bA8.b(cVarB8.a());
            i = c0273bA8.a();
            com.google.firebase.encoders.b.C0273b c0273bA9 = com.google.firebase.encoders.b.a("ttl");
            com.google.firebase.encoders.proto.c cVarB9 = com.google.firebase.encoders.proto.c.b();
            cVarB9.c(9);
            c0273bA9.b(cVarB9.a());
            j = c0273bA9.a();
            com.google.firebase.encoders.b.C0273b c0273bA10 = com.google.firebase.encoders.b.a("topic");
            com.google.firebase.encoders.proto.c cVarB10 = com.google.firebase.encoders.proto.c.b();
            cVarB10.c(10);
            c0273bA10.b(cVarB10.a());
            k = c0273bA10.a();
            com.google.firebase.encoders.b.C0273b c0273bA11 = com.google.firebase.encoders.b.a("bulkId");
            com.google.firebase.encoders.proto.c cVarB11 = com.google.firebase.encoders.proto.c.b();
            cVarB11.c(11);
            c0273bA11.b(cVarB11.a());
            l = c0273bA11.a();
            com.google.firebase.encoders.b.C0273b c0273bA12 = com.google.firebase.encoders.b.a("event");
            com.google.firebase.encoders.proto.c cVarB12 = com.google.firebase.encoders.proto.c.b();
            cVarB12.c(12);
            c0273bA12.b(cVarB12.a());
            m = c0273bA12.a();
            com.google.firebase.encoders.b.C0273b c0273bA13 = com.google.firebase.encoders.b.a("analyticsLabel");
            com.google.firebase.encoders.proto.c cVarB13 = com.google.firebase.encoders.proto.c.b();
            cVarB13.c(13);
            c0273bA13.b(cVarB13.a());
            n = c0273bA13.a();
            com.google.firebase.encoders.b.C0273b c0273bA14 = com.google.firebase.encoders.b.a("campaignId");
            com.google.firebase.encoders.proto.c cVarB14 = com.google.firebase.encoders.proto.c.b();
            cVarB14.c(14);
            c0273bA14.b(cVarB14.a());
            o = c0273bA14.a();
            com.google.firebase.encoders.b.C0273b c0273bA15 = com.google.firebase.encoders.b.a("composerLabel");
            com.google.firebase.encoders.proto.c cVarB15 = com.google.firebase.encoders.proto.c.b();
            cVarB15.c(15);
            c0273bA15.b(cVarB15.a());
            p = c0273bA15.a();
        }

        private a() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(MessagingClientEvent messagingClientEvent, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.b(f4759b, messagingClientEvent.l());
            dVar.f(c, messagingClientEvent.h());
            dVar.f(d, messagingClientEvent.g());
            dVar.f(f4760e, messagingClientEvent.i());
            dVar.f(f, messagingClientEvent.m());
            dVar.f(g, messagingClientEvent.j());
            dVar.f(h, messagingClientEvent.d());
            dVar.c(i, messagingClientEvent.k());
            dVar.c(j, messagingClientEvent.o());
            dVar.f(k, messagingClientEvent.n());
            dVar.b(l, messagingClientEvent.b());
            dVar.f(m, messagingClientEvent.f());
            dVar.f(n, messagingClientEvent.a());
            dVar.b(o, messagingClientEvent.c());
            dVar.f(p, messagingClientEvent.e());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class b implements com.google.firebase.encoders.c<com.google.firebase.messaging.reporting.a> {
        static final b a = new b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4761b;

        static {
            com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("messagingClientEvent");
            com.google.firebase.encoders.proto.c cVarB = com.google.firebase.encoders.proto.c.b();
            cVarB.c(1);
            c0273bA.b(cVarB.a());
            f4761b = c0273bA.a();
        }

        private b() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.firebase.messaging.reporting.a aVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.f(f4761b, aVar.a());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class c implements com.google.firebase.encoders.c<s0> {
        static final c a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f4762b = com.google.firebase.encoders.b.d("messagingClientEventExtension");

        private c() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(s0 s0Var, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.f(f4762b, s0Var.b());
        }
    }

    private f0() {
    }

    @Override // com.google.firebase.encoders.g.a
    public void a(com.google.firebase.encoders.g.b<?> bVar) {
        bVar.a(s0.class, c.a);
        bVar.a(com.google.firebase.messaging.reporting.a.class, b.a);
        bVar.a(MessagingClientEvent.class, a.a);
    }
}

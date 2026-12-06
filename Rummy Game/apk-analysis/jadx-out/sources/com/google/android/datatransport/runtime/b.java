package com.google.android.datatransport.runtime;

import com.google.android.datatransport.runtime.firebase.transport.LogEventDropped;
import java.io.IOException;

/* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b implements com.google.firebase.encoders.g.a {
    public static final com.google.firebase.encoders.g.a a = new b();

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class a implements com.google.firebase.encoders.c<com.google.android.datatransport.runtime.firebase.transport.a> {
        static final a a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f3305b;
        private static final com.google.firebase.encoders.b c;
        private static final com.google.firebase.encoders.b d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f3306e;

        static {
            com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("window");
            com.google.firebase.encoders.proto.c cVarB = com.google.firebase.encoders.proto.c.b();
            cVarB.c(1);
            c0273bA.b(cVarB.a());
            f3305b = c0273bA.a();
            com.google.firebase.encoders.b.C0273b c0273bA2 = com.google.firebase.encoders.b.a("logSourceMetrics");
            com.google.firebase.encoders.proto.c cVarB2 = com.google.firebase.encoders.proto.c.b();
            cVarB2.c(2);
            c0273bA2.b(cVarB2.a());
            c = c0273bA2.a();
            com.google.firebase.encoders.b.C0273b c0273bA3 = com.google.firebase.encoders.b.a("globalMetrics");
            com.google.firebase.encoders.proto.c cVarB3 = com.google.firebase.encoders.proto.c.b();
            cVarB3.c(3);
            c0273bA3.b(cVarB3.a());
            d = c0273bA3.a();
            com.google.firebase.encoders.b.C0273b c0273bA4 = com.google.firebase.encoders.b.a("appNamespace");
            com.google.firebase.encoders.proto.c cVarB4 = com.google.firebase.encoders.proto.c.b();
            cVarB4.c(4);
            c0273bA4.b(cVarB4.a());
            f3306e = c0273bA4.a();
        }

        private a() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.a aVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.f(f3305b, aVar.d());
            dVar.f(c, aVar.c());
            dVar.f(d, aVar.b());
            dVar.f(f3306e, aVar.a());
        }
    }

    /* JADX INFO: renamed from: com.google.android.datatransport.runtime.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class C0215b implements com.google.firebase.encoders.c<com.google.android.datatransport.runtime.firebase.transport.b> {
        static final C0215b a = new C0215b();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f3307b;

        static {
            com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("storageMetrics");
            com.google.firebase.encoders.proto.c cVarB = com.google.firebase.encoders.proto.c.b();
            cVarB.c(1);
            c0273bA.b(cVarB.a());
            f3307b = c0273bA.a();
        }

        private C0215b() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.b bVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.f(f3307b, bVar.a());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class c implements com.google.firebase.encoders.c<LogEventDropped> {
        static final c a = new c();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f3308b;
        private static final com.google.firebase.encoders.b c;

        static {
            com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("eventsDroppedCount");
            com.google.firebase.encoders.proto.c cVarB = com.google.firebase.encoders.proto.c.b();
            cVarB.c(1);
            c0273bA.b(cVarB.a());
            f3308b = c0273bA.a();
            com.google.firebase.encoders.b.C0273b c0273bA2 = com.google.firebase.encoders.b.a("reason");
            com.google.firebase.encoders.proto.c cVarB2 = com.google.firebase.encoders.proto.c.b();
            cVarB2.c(3);
            c0273bA2.b(cVarB2.a());
            c = c0273bA2.a();
        }

        private c() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(LogEventDropped logEventDropped, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.b(f3308b, logEventDropped.a());
            dVar.f(c, logEventDropped.b());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class d implements com.google.firebase.encoders.c<com.google.android.datatransport.runtime.firebase.transport.c> {
        static final d a = new d();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f3309b;
        private static final com.google.firebase.encoders.b c;

        static {
            com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("logSource");
            com.google.firebase.encoders.proto.c cVarB = com.google.firebase.encoders.proto.c.b();
            cVarB.c(1);
            c0273bA.b(cVarB.a());
            f3309b = c0273bA.a();
            com.google.firebase.encoders.b.C0273b c0273bA2 = com.google.firebase.encoders.b.a("logEventDropped");
            com.google.firebase.encoders.proto.c cVarB2 = com.google.firebase.encoders.proto.c.b();
            cVarB2.c(2);
            c0273bA2.b(cVarB2.a());
            c = c0273bA2.a();
        }

        private d() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.c cVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.f(f3309b, cVar.b());
            dVar.f(c, cVar.a());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class e implements com.google.firebase.encoders.c<m> {
        static final e a = new e();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f3310b = com.google.firebase.encoders.b.d("clientMetrics");

        private e() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(m mVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.f(f3310b, mVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class f implements com.google.firebase.encoders.c<com.google.android.datatransport.runtime.firebase.transport.d> {
        static final f a = new f();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f3311b;
        private static final com.google.firebase.encoders.b c;

        static {
            com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("currentCacheSizeBytes");
            com.google.firebase.encoders.proto.c cVarB = com.google.firebase.encoders.proto.c.b();
            cVarB.c(1);
            c0273bA.b(cVarB.a());
            f3311b = c0273bA.a();
            com.google.firebase.encoders.b.C0273b c0273bA2 = com.google.firebase.encoders.b.a("maxCacheSizeBytes");
            com.google.firebase.encoders.proto.c cVarB2 = com.google.firebase.encoders.proto.c.b();
            cVarB2.c(2);
            c0273bA2.b(cVarB2.a());
            c = c0273bA2.a();
        }

        private f() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.d dVar, com.google.firebase.encoders.d dVar2) throws IOException {
            dVar2.b(f3311b, dVar.a());
            dVar2.b(c, dVar.b());
        }
    }

    /* JADX INFO: compiled from: AutoProtoEncoderDoNotUseEncoder.java */
    private static final class g implements com.google.firebase.encoders.c<com.google.android.datatransport.runtime.firebase.transport.e> {
        static final g a = new g();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final com.google.firebase.encoders.b f3312b;
        private static final com.google.firebase.encoders.b c;

        static {
            com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("startMs");
            com.google.firebase.encoders.proto.c cVarB = com.google.firebase.encoders.proto.c.b();
            cVarB.c(1);
            c0273bA.b(cVarB.a());
            f3312b = c0273bA.a();
            com.google.firebase.encoders.b.C0273b c0273bA2 = com.google.firebase.encoders.b.a("endMs");
            com.google.firebase.encoders.proto.c cVarB2 = com.google.firebase.encoders.proto.c.b();
            cVarB2.c(2);
            c0273bA2.b(cVarB2.a());
            c = c0273bA2.a();
        }

        private g() {
        }

        @Override // com.google.firebase.encoders.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(com.google.android.datatransport.runtime.firebase.transport.e eVar, com.google.firebase.encoders.d dVar) throws IOException {
            dVar.b(f3312b, eVar.b());
            dVar.b(c, eVar.a());
        }
    }

    private b() {
    }

    @Override // com.google.firebase.encoders.g.a
    public void a(com.google.firebase.encoders.g.b<?> bVar) {
        bVar.a(m.class, e.a);
        bVar.a(com.google.android.datatransport.runtime.firebase.transport.a.class, a.a);
        bVar.a(com.google.android.datatransport.runtime.firebase.transport.e.class, g.a);
        bVar.a(com.google.android.datatransport.runtime.firebase.transport.c.class, d.a);
        bVar.a(LogEventDropped.class, c.a);
        bVar.a(com.google.android.datatransport.runtime.firebase.transport.b.class, C0215b.a);
        bVar.a(com.google.android.datatransport.runtime.firebase.transport.d.class, f.a);
    }
}

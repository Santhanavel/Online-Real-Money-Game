package com.google.firebase.crashlytics.internal.model;

import com.google.auto.value.AutoValue;
import java.nio.charset.Charset;

/* JADX INFO: loaded from: classes2.dex */
@AutoValue
public abstract class CrashlyticsReport {
    private static final Charset a = Charset.forName("UTF-8");

    public enum Type {
        INCOMPLETE,
        JAVA,
        NATIVE
    }

    @AutoValue
    public static abstract class a {

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$a$a, reason: collision with other inner class name */
        @AutoValue.Builder
        public static abstract class AbstractC0248a {
            public abstract a a();

            public abstract AbstractC0248a b(int i);

            public abstract AbstractC0248a c(int i);

            public abstract AbstractC0248a d(String str);

            public abstract AbstractC0248a e(long j);

            public abstract AbstractC0248a f(int i);

            public abstract AbstractC0248a g(long j);

            public abstract AbstractC0248a h(long j);

            public abstract AbstractC0248a i(String str);
        }

        public static AbstractC0248a a() {
            return new com.google.firebase.crashlytics.internal.model.c.b();
        }

        public abstract int b();

        public abstract int c();

        public abstract String d();

        public abstract long e();

        public abstract int f();

        public abstract long g();

        public abstract long h();

        public abstract String i();
    }

    @AutoValue.Builder
    public static abstract class b {
        public abstract CrashlyticsReport a();

        public abstract b b(String str);

        public abstract b c(String str);

        public abstract b d(String str);

        public abstract b e(String str);

        public abstract b f(d dVar);

        public abstract b g(int i);

        public abstract b h(String str);

        public abstract b i(e eVar);
    }

    @AutoValue
    public static abstract class c {

        @AutoValue.Builder
        public static abstract class a {
            public abstract c a();

            public abstract a b(String str);

            public abstract a c(String str);
        }

        public static a a() {
            return new com.google.firebase.crashlytics.internal.model.d.b();
        }

        public abstract String b();

        public abstract String c();
    }

    @AutoValue
    public static abstract class d {

        @AutoValue.Builder
        public static abstract class a {
            public abstract d a();

            public abstract a b(a0<b> a0Var);

            public abstract a c(String str);
        }

        @AutoValue
        public static abstract class b {

            @AutoValue.Builder
            public static abstract class a {
                public abstract b a();

                public abstract a b(byte[] bArr);

                public abstract a c(String str);
            }

            public static a a() {
                return new f.b();
            }

            public abstract byte[] b();

            public abstract String c();
        }

        public static a a() {
            return new com.google.firebase.crashlytics.internal.model.e.b();
        }

        public abstract a0<b> b();

        public abstract String c();
    }

    @AutoValue
    public static abstract class e {

        @AutoValue
        public static abstract class a {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$a$a, reason: collision with other inner class name */
            @AutoValue.Builder
            public static abstract class AbstractC0249a {
                public abstract a a();

                public abstract AbstractC0249a b(String str);

                public abstract AbstractC0249a c(String str);

                public abstract AbstractC0249a d(String str);

                public abstract AbstractC0249a e(String str);

                public abstract AbstractC0249a f(String str);

                public abstract AbstractC0249a g(String str);
            }

            @AutoValue
            public static abstract class b {
                public abstract String a();
            }

            public static AbstractC0249a a() {
                return new h.b();
            }

            public abstract String b();

            public abstract String c();

            public abstract String d();

            public abstract String e();

            public abstract String f();

            public abstract b g();

            public abstract String h();
        }

        @AutoValue.Builder
        public static abstract class b {
            public abstract e a();

            public abstract b b(a aVar);

            public abstract b c(boolean z);

            public abstract b d(c cVar);

            public abstract b e(Long l);

            public abstract b f(a0<d> a0Var);

            public abstract b g(String str);

            public abstract b h(int i);

            public abstract b i(String str);

            public b j(byte[] bArr) {
                i(new String(bArr, CrashlyticsReport.a));
                return this;
            }

            public abstract b k(AbstractC0262e abstractC0262e);

            public abstract b l(long j);

            public abstract b m(f fVar);
        }

        @AutoValue
        public static abstract class c {

            @AutoValue.Builder
            public static abstract class a {
                public abstract c a();

                public abstract a b(int i);

                public abstract a c(int i);

                public abstract a d(long j);

                public abstract a e(String str);

                public abstract a f(String str);

                public abstract a g(String str);

                public abstract a h(long j);

                public abstract a i(boolean z);

                public abstract a j(int i);
            }

            public static a a() {
                return new j.b();
            }

            public abstract int b();

            public abstract int c();

            public abstract long d();

            public abstract String e();

            public abstract String f();

            public abstract String g();

            public abstract long h();

            public abstract int i();

            public abstract boolean j();
        }

        @AutoValue
        public static abstract class d {

            @AutoValue
            public static abstract class a {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$a, reason: collision with other inner class name */
                @AutoValue.Builder
                public static abstract class AbstractC0250a {
                    public abstract a a();

                    public abstract AbstractC0250a b(Boolean bool);

                    public abstract AbstractC0250a c(a0<c> a0Var);

                    public abstract AbstractC0250a d(b bVar);

                    public abstract AbstractC0250a e(a0<c> a0Var);

                    public abstract AbstractC0250a f(int i);
                }

                @AutoValue
                public static abstract class b {

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$a, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0251a {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$a$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0252a {
                            public abstract AbstractC0251a a();

                            public abstract AbstractC0252a b(long j);

                            public abstract AbstractC0252a c(String str);

                            public abstract AbstractC0252a d(long j);

                            public abstract AbstractC0252a e(String str);

                            public AbstractC0252a f(byte[] bArr) {
                                e(new String(bArr, CrashlyticsReport.a));
                                return this;
                            }
                        }

                        public static AbstractC0252a a() {
                            return new n.b();
                        }

                        public abstract long b();

                        public abstract String c();

                        public abstract long d();

                        public abstract String e();

                        public byte[] f() {
                            String strE = e();
                            if (strE != null) {
                                return strE.getBytes(CrashlyticsReport.a);
                            }
                            return null;
                        }
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$b, reason: collision with other inner class name */
                    @AutoValue.Builder
                    public static abstract class AbstractC0253b {
                        public abstract b a();

                        public abstract AbstractC0253b b(a aVar);

                        public abstract AbstractC0253b c(a0<AbstractC0251a> a0Var);

                        public abstract AbstractC0253b d(c cVar);

                        public abstract AbstractC0253b e(AbstractC0255d abstractC0255d);

                        public abstract AbstractC0253b f(a0<AbstractC0257e> a0Var);
                    }

                    @AutoValue
                    public static abstract class c {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$c$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0254a {
                            public abstract c a();

                            public abstract AbstractC0254a b(c cVar);

                            public abstract AbstractC0254a c(a0<AbstractC0257e.AbstractC0259b> a0Var);

                            public abstract AbstractC0254a d(int i);

                            public abstract AbstractC0254a e(String str);

                            public abstract AbstractC0254a f(String str);
                        }

                        public static AbstractC0254a a() {
                            return new o.b();
                        }

                        public abstract c b();

                        public abstract a0<AbstractC0257e.AbstractC0259b> c();

                        public abstract int d();

                        public abstract String e();

                        public abstract String f();
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$d, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0255d {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$d$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0256a {
                            public abstract AbstractC0255d a();

                            public abstract AbstractC0256a b(long j);

                            public abstract AbstractC0256a c(String str);

                            public abstract AbstractC0256a d(String str);
                        }

                        public static AbstractC0256a a() {
                            return new p.b();
                        }

                        public abstract long b();

                        public abstract String c();

                        public abstract String d();
                    }

                    /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$e, reason: collision with other inner class name */
                    @AutoValue
                    public static abstract class AbstractC0257e {

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$e$a, reason: collision with other inner class name */
                        @AutoValue.Builder
                        public static abstract class AbstractC0258a {
                            public abstract AbstractC0257e a();

                            public abstract AbstractC0258a b(a0<AbstractC0259b> a0Var);

                            public abstract AbstractC0258a c(int i);

                            public abstract AbstractC0258a d(String str);
                        }

                        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$e$b, reason: collision with other inner class name */
                        @AutoValue
                        public static abstract class AbstractC0259b {

                            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$a$b$e$b$a, reason: collision with other inner class name */
                            @AutoValue.Builder
                            public static abstract class AbstractC0260a {
                                public abstract AbstractC0259b a();

                                public abstract AbstractC0260a b(String str);

                                public abstract AbstractC0260a c(int i);

                                public abstract AbstractC0260a d(long j);

                                public abstract AbstractC0260a e(long j);

                                public abstract AbstractC0260a f(String str);
                            }

                            public static AbstractC0260a a() {
                                return new r.b();
                            }

                            public abstract String b();

                            public abstract int c();

                            public abstract long d();

                            public abstract long e();

                            public abstract String f();
                        }

                        public static AbstractC0258a a() {
                            return new q.b();
                        }

                        public abstract a0<AbstractC0259b> b();

                        public abstract int c();

                        public abstract String d();
                    }

                    public static AbstractC0253b a() {
                        return new m.b();
                    }

                    public abstract a b();

                    public abstract a0<AbstractC0251a> c();

                    public abstract c d();

                    public abstract AbstractC0255d e();

                    public abstract a0<AbstractC0257e> f();
                }

                public static AbstractC0250a a() {
                    return new l.b();
                }

                public abstract Boolean b();

                public abstract a0<c> c();

                public abstract b d();

                public abstract a0<c> e();

                public abstract int f();

                public abstract AbstractC0250a g();
            }

            @AutoValue.Builder
            public static abstract class b {
                public abstract d a();

                public abstract b b(a aVar);

                public abstract b c(c cVar);

                public abstract b d(AbstractC0261d abstractC0261d);

                public abstract b e(long j);

                public abstract b f(String str);
            }

            @AutoValue
            public static abstract class c {

                @AutoValue.Builder
                public static abstract class a {
                    public abstract c a();

                    public abstract a b(Double d);

                    public abstract a c(int i);

                    public abstract a d(long j);

                    public abstract a e(int i);

                    public abstract a f(boolean z);

                    public abstract a g(long j);
                }

                public static a a() {
                    return new s.b();
                }

                public abstract Double b();

                public abstract int c();

                public abstract long d();

                public abstract int e();

                public abstract long f();

                public abstract boolean g();
            }

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$d, reason: collision with other inner class name */
            @AutoValue
            public static abstract class AbstractC0261d {

                /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$d$d$a */
                @AutoValue.Builder
                public static abstract class a {
                    public abstract AbstractC0261d a();

                    public abstract a b(String str);
                }

                public static a a() {
                    return new t.b();
                }

                public abstract String b();
            }

            public static b a() {
                return new k.b();
            }

            public abstract a b();

            public abstract c c();

            public abstract AbstractC0261d d();

            public abstract long e();

            public abstract String f();

            public abstract b g();
        }

        /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$e, reason: collision with other inner class name */
        @AutoValue
        public static abstract class AbstractC0262e {

            /* JADX INFO: renamed from: com.google.firebase.crashlytics.internal.model.CrashlyticsReport$e$e$a */
            @AutoValue.Builder
            public static abstract class a {
                public abstract AbstractC0262e a();

                public abstract a b(String str);

                public abstract a c(boolean z);

                public abstract a d(int i);

                public abstract a e(String str);
            }

            public static a a() {
                return new u.b();
            }

            public abstract String b();

            public abstract int c();

            public abstract String d();

            public abstract boolean e();
        }

        @AutoValue
        public static abstract class f {

            @AutoValue.Builder
            public static abstract class a {
                public abstract f a();

                public abstract a b(String str);
            }

            public static a a() {
                return new v.b();
            }

            public abstract String b();
        }

        public static b a() {
            g.b bVar = new g.b();
            bVar.c(false);
            return bVar;
        }

        public abstract a b();

        public abstract c c();

        public abstract Long d();

        public abstract a0<d> e();

        public abstract String f();

        public abstract int g();

        public abstract String h();

        public byte[] i() {
            return h().getBytes(CrashlyticsReport.a);
        }

        public abstract AbstractC0262e j();

        public abstract long k();

        public abstract f l();

        public abstract boolean m();

        public abstract b n();

        e o(a0<d> a0Var) {
            b bVarN = n();
            bVarN.f(a0Var);
            return bVarN.a();
        }

        e p(long j, boolean z, String str) {
            b bVarN = n();
            bVarN.e(Long.valueOf(j));
            bVarN.c(z);
            if (str != null) {
                f.a aVarA = f.a();
                aVarA.b(str);
                bVarN.m(aVarA.a());
            }
            return bVarN.a();
        }
    }

    public static b b() {
        return new com.google.firebase.crashlytics.internal.model.b.C0264b();
    }

    public abstract String c();

    public abstract String d();

    public abstract String e();

    public abstract String f();

    public abstract d g();

    public abstract int h();

    public abstract String i();

    public abstract e j();

    protected abstract b k();

    public CrashlyticsReport l(a0<e.d> a0Var) {
        if (j() == null) {
            throw new IllegalStateException("Reports without sessions cannot have events added to them.");
        }
        b bVarK = k();
        bVarK.i(j().o(a0Var));
        return bVarK.a();
    }

    public CrashlyticsReport m(d dVar) {
        b bVarK = k();
        bVarK.i(null);
        bVarK.f(dVar);
        return bVarK.a();
    }

    public CrashlyticsReport n(long j, boolean z, String str) {
        b bVarK = k();
        if (j() != null) {
            bVarK.i(j().p(j, z, str));
        }
        return bVarK.a();
    }
}

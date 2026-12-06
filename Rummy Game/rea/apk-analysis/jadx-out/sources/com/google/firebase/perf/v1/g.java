package com.google.firebase.perf.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.w0;

/* JADX INFO: compiled from: PerfMetric.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends GeneratedMessageLite<g, b> implements h {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final g DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile w0<g> PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private c applicationInfo_;
    private int bitField0_;
    private f gaugeMetric_;
    private NetworkRequestMetric networkRequestMetric_;
    private j traceMetric_;
    private TransportInfo transportInfo_;

    /* JADX INFO: compiled from: PerfMetric.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GeneratedMessageLite.MethodToInvoke.values().length];
            a = iArr;
            try {
                iArr[GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* JADX INFO: compiled from: PerfMetric.java */
    public static final class b extends GeneratedMessageLite.a<g, b> implements h {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b D(c.b bVar) {
            x();
            ((g) this.f4914b).X(bVar.F());
            return this;
        }

        public b E(f fVar) {
            x();
            ((g) this.f4914b).Y(fVar);
            return this;
        }

        public b I(NetworkRequestMetric networkRequestMetric) {
            x();
            ((g) this.f4914b).Z(networkRequestMetric);
            return this;
        }

        public b J(j jVar) {
            x();
            ((g) this.f4914b).a0(jVar);
            return this;
        }

        @Override // com.google.firebase.perf.v1.h
        public boolean a() {
            return ((g) this.f4914b).a();
        }

        @Override // com.google.firebase.perf.v1.h
        public boolean e() {
            return ((g) this.f4914b).e();
        }

        @Override // com.google.firebase.perf.v1.h
        public j f() {
            return ((g) this.f4914b).f();
        }

        @Override // com.google.firebase.perf.v1.h
        public boolean h() {
            return ((g) this.f4914b).h();
        }

        @Override // com.google.firebase.perf.v1.h
        public NetworkRequestMetric i() {
            return ((g) this.f4914b).i();
        }

        @Override // com.google.firebase.perf.v1.h
        public f k() {
            return ((g) this.f4914b).k();
        }

        private b() {
            super(g.DEFAULT_INSTANCE);
        }
    }

    static {
        g gVar = new g();
        DEFAULT_INSTANCE = gVar;
        GeneratedMessageLite.N(g.class, gVar);
    }

    private g() {
    }

    public static b W() {
        return DEFAULT_INSTANCE.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void X(c cVar) {
        cVar.getClass();
        this.applicationInfo_ = cVar;
        this.bitField0_ |= 1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Y(f fVar) {
        fVar.getClass();
        this.gaugeMetric_ = fVar;
        this.bitField0_ |= 8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(NetworkRequestMetric networkRequestMetric) {
        networkRequestMetric.getClass();
        this.networkRequestMetric_ = networkRequestMetric;
        this.bitField0_ |= 4;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(j jVar) {
        jVar.getClass();
        this.traceMetric_ = jVar;
        this.bitField0_ |= 2;
    }

    public c U() {
        c cVar = this.applicationInfo_;
        return cVar == null ? c.W() : cVar;
    }

    public boolean V() {
        return (this.bitField0_ & 1) != 0;
    }

    @Override // com.google.firebase.perf.v1.h
    public boolean a() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.firebase.perf.v1.h
    public boolean e() {
        return (this.bitField0_ & 2) != 0;
    }

    @Override // com.google.firebase.perf.v1.h
    public j f() {
        j jVar = this.traceMetric_;
        return jVar == null ? j.k0() : jVar;
    }

    @Override // com.google.firebase.perf.v1.h
    public boolean h() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.firebase.perf.v1.h
    public NetworkRequestMetric i() {
        NetworkRequestMetric networkRequestMetric = this.networkRequestMetric_;
        return networkRequestMetric == null ? NetworkRequestMetric.h0() : networkRequestMetric;
    }

    @Override // com.google.firebase.perf.v1.h
    public f k() {
        f fVar = this.gaugeMetric_;
        return fVar == null ? f.a0() : fVar;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object z(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[methodToInvoke.ordinal()]) {
            case 1:
                return new g();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.L(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                w0<g> bVar = PARSER;
                if (bVar == null) {
                    synchronized (g.class) {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new GeneratedMessageLite.b<>(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                        break;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}

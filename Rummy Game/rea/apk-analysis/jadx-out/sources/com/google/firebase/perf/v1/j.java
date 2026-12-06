package com.google.firebase.perf.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.g0;
import com.google.protobuf.h0;
import com.google.protobuf.w0;
import com.google.protobuf.x;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: TraceMetric.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends GeneratedMessageLite<j, b> implements Object {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final j DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile w0<j> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private long durationUs_;
    private boolean isAuto_;
    private h0<String, Long> counters_ = h0.d();
    private h0<String, String> customAttributes_ = h0.d();
    private String name_ = "";
    private x.i<j> subtraces_ = GeneratedMessageLite.B();
    private x.i<i> perfSessions_ = GeneratedMessageLite.B();

    /* JADX INFO: compiled from: TraceMetric.java */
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

    /* JADX INFO: compiled from: TraceMetric.java */
    public static final class b extends GeneratedMessageLite.a<j, b> implements Object {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b D(Iterable<? extends i> iterable) {
            x();
            ((j) this.f4914b).Z(iterable);
            return this;
        }

        public b E(Iterable<? extends j> iterable) {
            x();
            ((j) this.f4914b).a0(iterable);
            return this;
        }

        public b I(i iVar) {
            x();
            ((j) this.f4914b).b0(iVar);
            return this;
        }

        public b J(j jVar) {
            x();
            ((j) this.f4914b).c0(jVar);
            return this;
        }

        public b K(Map<String, Long> map) {
            x();
            ((j) this.f4914b).n0().putAll(map);
            return this;
        }

        public b M(Map<String, String> map) {
            x();
            ((j) this.f4914b).o0().putAll(map);
            return this;
        }

        public b N(String str, long j) {
            str.getClass();
            x();
            ((j) this.f4914b).n0().put(str, Long.valueOf(j));
            return this;
        }

        public b O(long j) {
            x();
            ((j) this.f4914b).y0(j);
            return this;
        }

        public b P(long j) {
            x();
            ((j) this.f4914b).z0(j);
            return this;
        }

        public b Q(String str) {
            x();
            ((j) this.f4914b).A0(str);
            return this;
        }

        private b() {
            super(j.DEFAULT_INSTANCE);
        }
    }

    /* JADX INFO: compiled from: TraceMetric.java */
    private static final class c {
        static final g0<String, Long> a = g0.d(WireFormat.FieldType.STRING, "", WireFormat.FieldType.INT64, 0L);
    }

    /* JADX INFO: compiled from: TraceMetric.java */
    private static final class d {
        static final g0<String, String> a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            a = g0.d(fieldType, "", fieldType, "");
        }
    }

    static {
        j jVar = new j();
        DEFAULT_INSTANCE = jVar;
        GeneratedMessageLite.N(j.class, jVar);
    }

    private j() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.name_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z(Iterable<? extends i> iterable) {
        e0();
        com.google.protobuf.a.o(iterable, this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a0(Iterable<? extends j> iterable) {
        f0();
        com.google.protobuf.a.o(iterable, this.subtraces_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0(i iVar) {
        iVar.getClass();
        e0();
        this.perfSessions_.add(iVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void c0(j jVar) {
        jVar.getClass();
        f0();
        this.subtraces_.add(jVar);
    }

    private void e0() {
        x.i<i> iVar = this.perfSessions_;
        if (iVar.F0()) {
            return;
        }
        this.perfSessions_ = GeneratedMessageLite.J(iVar);
    }

    private void f0() {
        x.i<j> iVar = this.subtraces_;
        if (iVar.F0()) {
            return;
        }
        this.subtraces_ = GeneratedMessageLite.J(iVar);
    }

    public static j k0() {
        return DEFAULT_INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, Long> n0() {
        return v0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Map<String, String> o0() {
        return w0();
    }

    private h0<String, Long> t0() {
        return this.counters_;
    }

    private h0<String, String> u0() {
        return this.customAttributes_;
    }

    private h0<String, Long> v0() {
        if (!this.counters_.h()) {
            this.counters_ = this.counters_.k();
        }
        return this.counters_;
    }

    private h0<String, String> w0() {
        if (!this.customAttributes_.h()) {
            this.customAttributes_ = this.customAttributes_.k();
        }
        return this.customAttributes_;
    }

    public static b x0() {
        return DEFAULT_INSTANCE.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y0(long j) {
        this.bitField0_ |= 4;
        this.clientStartTimeUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void z0(long j) {
        this.bitField0_ |= 8;
        this.durationUs_ = j;
    }

    public boolean d0(String str) {
        str.getClass();
        return u0().containsKey(str);
    }

    public int g0() {
        return t0().size();
    }

    public Map<String, Long> h0() {
        return Collections.unmodifiableMap(t0());
    }

    public Map<String, String> i0() {
        return Collections.unmodifiableMap(u0());
    }

    public long l0() {
        return this.durationUs_;
    }

    public String p0() {
        return this.name_;
    }

    public List<i> q0() {
        return this.perfSessions_;
    }

    public List<j> r0() {
        return this.subtraces_;
    }

    public boolean s0() {
        return (this.bitField0_ & 4) != 0;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object z(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[methodToInvoke.ordinal()]) {
            case 1:
                return new j();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.L(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", c.a, "subtraces_", j.class, "customAttributes_", d.a, "perfSessions_", i.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                w0<j> bVar = PARSER;
                if (bVar == null) {
                    synchronized (j.class) {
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

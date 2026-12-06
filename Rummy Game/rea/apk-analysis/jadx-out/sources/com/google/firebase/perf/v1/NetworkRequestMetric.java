package com.google.firebase.perf.v1;

import com.google.protobuf.GeneratedMessageLite;
import com.google.protobuf.WireFormat;
import com.google.protobuf.g0;
import com.google.protobuf.h0;
import com.google.protobuf.w0;
import com.google.protobuf.x;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public final class NetworkRequestMetric extends GeneratedMessageLite<NetworkRequestMetric, b> implements Object {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 7;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 12;
    private static final NetworkRequestMetric DEFAULT_INSTANCE;
    public static final int HTTP_METHOD_FIELD_NUMBER = 2;
    public static final int HTTP_RESPONSE_CODE_FIELD_NUMBER = 5;
    public static final int NETWORK_CLIENT_ERROR_REASON_FIELD_NUMBER = 11;
    private static volatile w0<NetworkRequestMetric> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 13;
    public static final int REQUEST_PAYLOAD_BYTES_FIELD_NUMBER = 3;
    public static final int RESPONSE_CONTENT_TYPE_FIELD_NUMBER = 6;
    public static final int RESPONSE_PAYLOAD_BYTES_FIELD_NUMBER = 4;
    public static final int TIME_TO_REQUEST_COMPLETED_US_FIELD_NUMBER = 8;
    public static final int TIME_TO_RESPONSE_COMPLETED_US_FIELD_NUMBER = 10;
    public static final int TIME_TO_RESPONSE_INITIATED_US_FIELD_NUMBER = 9;
    public static final int URL_FIELD_NUMBER = 1;
    private int bitField0_;
    private long clientStartTimeUs_;
    private int httpMethod_;
    private int httpResponseCode_;
    private int networkClientErrorReason_;
    private long requestPayloadBytes_;
    private long responsePayloadBytes_;
    private long timeToRequestCompletedUs_;
    private long timeToResponseCompletedUs_;
    private long timeToResponseInitiatedUs_;
    private h0<String, String> customAttributes_ = h0.d();
    private String url_ = "";
    private String responseContentType_ = "";
    private x.i<i> perfSessions_ = GeneratedMessageLite.B();

    public enum HttpMethod implements x.c {
        HTTP_METHOD_UNKNOWN(0),
        GET(1),
        PUT(2),
        POST(3),
        DELETE(4),
        HEAD(5),
        PATCH(6),
        OPTIONS(7),
        TRACE(8),
        CONNECT(9);

        public static final int CONNECT_VALUE = 9;
        public static final int DELETE_VALUE = 4;
        public static final int GET_VALUE = 1;
        public static final int HEAD_VALUE = 5;
        public static final int HTTP_METHOD_UNKNOWN_VALUE = 0;
        public static final int OPTIONS_VALUE = 7;
        public static final int PATCH_VALUE = 6;
        public static final int POST_VALUE = 3;
        public static final int PUT_VALUE = 2;
        public static final int TRACE_VALUE = 8;
        private static final x.d<HttpMethod> internalValueMap = new a();
        private final int value;

        class a implements x.d<HttpMethod> {
            a() {
            }

            @Override // com.google.protobuf.x.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public HttpMethod a(int i) {
                return HttpMethod.forNumber(i);
            }
        }

        private static final class b implements x.e {
            static final x.e a = new b();

            private b() {
            }

            @Override // com.google.protobuf.x.e
            public boolean a(int i) {
                return HttpMethod.forNumber(i) != null;
            }
        }

        HttpMethod(int i) {
            this.value = i;
        }

        public static HttpMethod forNumber(int i) {
            switch (i) {
                case 0:
                    return HTTP_METHOD_UNKNOWN;
                case 1:
                    return GET;
                case 2:
                    return PUT;
                case 3:
                    return POST;
                case 4:
                    return DELETE;
                case 5:
                    return HEAD;
                case 6:
                    return PATCH;
                case 7:
                    return OPTIONS;
                case 8:
                    return TRACE;
                case 9:
                    return CONNECT;
                default:
                    return null;
            }
        }

        public static x.d<HttpMethod> internalGetValueMap() {
            return internalValueMap;
        }

        public static x.e internalGetVerifier() {
            return b.a;
        }

        @Override // com.google.protobuf.x.c
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static HttpMethod valueOf(int i) {
            return forNumber(i);
        }
    }

    public enum NetworkClientErrorReason implements x.c {
        NETWORK_CLIENT_ERROR_REASON_UNKNOWN(0),
        GENERIC_CLIENT_ERROR(1);

        public static final int GENERIC_CLIENT_ERROR_VALUE = 1;
        public static final int NETWORK_CLIENT_ERROR_REASON_UNKNOWN_VALUE = 0;
        private static final x.d<NetworkClientErrorReason> internalValueMap = new a();
        private final int value;

        class a implements x.d<NetworkClientErrorReason> {
            a() {
            }

            @Override // com.google.protobuf.x.d
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public NetworkClientErrorReason a(int i) {
                return NetworkClientErrorReason.forNumber(i);
            }
        }

        private static final class b implements x.e {
            static final x.e a = new b();

            private b() {
            }

            @Override // com.google.protobuf.x.e
            public boolean a(int i) {
                return NetworkClientErrorReason.forNumber(i) != null;
            }
        }

        NetworkClientErrorReason(int i) {
            this.value = i;
        }

        public static NetworkClientErrorReason forNumber(int i) {
            if (i == 0) {
                return NETWORK_CLIENT_ERROR_REASON_UNKNOWN;
            }
            if (i != 1) {
                return null;
            }
            return GENERIC_CLIENT_ERROR;
        }

        public static x.d<NetworkClientErrorReason> internalGetValueMap() {
            return internalValueMap;
        }

        public static x.e internalGetVerifier() {
            return b.a;
        }

        @Override // com.google.protobuf.x.c
        public final int getNumber() {
            return this.value;
        }

        @Deprecated
        public static NetworkClientErrorReason valueOf(int i) {
            return forNumber(i);
        }
    }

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

    public static final class b extends GeneratedMessageLite.a<NetworkRequestMetric, b> implements Object {
        /* synthetic */ b(a aVar) {
            this();
        }

        public b D(Iterable<? extends i> iterable) {
            x();
            ((NetworkRequestMetric) this.f4914b).d0(iterable);
            return this;
        }

        public b E() {
            x();
            ((NetworkRequestMetric) this.f4914b).e0();
            return this;
        }

        public long I() {
            return ((NetworkRequestMetric) this.f4914b).s0();
        }

        public boolean J() {
            return ((NetworkRequestMetric) this.f4914b).u0();
        }

        public boolean K() {
            return ((NetworkRequestMetric) this.f4914b).w0();
        }

        public boolean M() {
            return ((NetworkRequestMetric) this.f4914b).A0();
        }

        public b N(long j) {
            x();
            ((NetworkRequestMetric) this.f4914b).D0(j);
            return this;
        }

        public b O(HttpMethod httpMethod) {
            x();
            ((NetworkRequestMetric) this.f4914b).E0(httpMethod);
            return this;
        }

        public b P(int i) {
            x();
            ((NetworkRequestMetric) this.f4914b).F0(i);
            return this;
        }

        public b Q(NetworkClientErrorReason networkClientErrorReason) {
            x();
            ((NetworkRequestMetric) this.f4914b).G0(networkClientErrorReason);
            return this;
        }

        public b R(long j) {
            x();
            ((NetworkRequestMetric) this.f4914b).H0(j);
            return this;
        }

        public b S(String str) {
            x();
            ((NetworkRequestMetric) this.f4914b).I0(str);
            return this;
        }

        public b U(long j) {
            x();
            ((NetworkRequestMetric) this.f4914b).J0(j);
            return this;
        }

        public b V(long j) {
            x();
            ((NetworkRequestMetric) this.f4914b).K0(j);
            return this;
        }

        public b W(long j) {
            x();
            ((NetworkRequestMetric) this.f4914b).L0(j);
            return this;
        }

        public b X(long j) {
            x();
            ((NetworkRequestMetric) this.f4914b).M0(j);
            return this;
        }

        public b Y(String str) {
            x();
            ((NetworkRequestMetric) this.f4914b).N0(str);
            return this;
        }

        private b() {
            super(NetworkRequestMetric.DEFAULT_INSTANCE);
        }
    }

    private static final class c {
        static final g0<String, String> a;

        static {
            WireFormat.FieldType fieldType = WireFormat.FieldType.STRING;
            a = g0.d(fieldType, "", fieldType, "");
        }
    }

    static {
        NetworkRequestMetric networkRequestMetric = new NetworkRequestMetric();
        DEFAULT_INSTANCE = networkRequestMetric;
        GeneratedMessageLite.N(NetworkRequestMetric.class, networkRequestMetric);
    }

    private NetworkRequestMetric() {
    }

    public static b C0() {
        return DEFAULT_INSTANCE.w();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D0(long j) {
        this.bitField0_ |= 128;
        this.clientStartTimeUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E0(HttpMethod httpMethod) {
        this.httpMethod_ = httpMethod.getNumber();
        this.bitField0_ |= 2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F0(int i) {
        this.bitField0_ |= 32;
        this.httpResponseCode_ = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void G0(NetworkClientErrorReason networkClientErrorReason) {
        this.networkClientErrorReason_ = networkClientErrorReason.getNumber();
        this.bitField0_ |= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H0(long j) {
        this.bitField0_ |= 4;
        this.requestPayloadBytes_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I0(String str) {
        str.getClass();
        this.bitField0_ |= 64;
        this.responseContentType_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J0(long j) {
        this.bitField0_ |= 8;
        this.responsePayloadBytes_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K0(long j) {
        this.bitField0_ |= 256;
        this.timeToRequestCompletedUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void L0(long j) {
        this.bitField0_ |= 1024;
        this.timeToResponseCompletedUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M0(long j) {
        this.bitField0_ |= 512;
        this.timeToResponseInitiatedUs_ = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N0(String str) {
        str.getClass();
        this.bitField0_ |= 1;
        this.url_ = str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d0(Iterable<? extends i> iterable) {
        f0();
        com.google.protobuf.a.o(iterable, this.perfSessions_);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e0() {
        this.bitField0_ &= -65;
        this.responseContentType_ = h0().o0();
    }

    private void f0() {
        x.i<i> iVar = this.perfSessions_;
        if (iVar.F0()) {
            return;
        }
        this.perfSessions_ = GeneratedMessageLite.J(iVar);
    }

    public static NetworkRequestMetric h0() {
        return DEFAULT_INSTANCE;
    }

    public boolean A0() {
        return (this.bitField0_ & 1024) != 0;
    }

    public boolean B0() {
        return (this.bitField0_ & 512) != 0;
    }

    public long g0() {
        return this.clientStartTimeUs_;
    }

    public HttpMethod i0() {
        HttpMethod httpMethodForNumber = HttpMethod.forNumber(this.httpMethod_);
        return httpMethodForNumber == null ? HttpMethod.HTTP_METHOD_UNKNOWN : httpMethodForNumber;
    }

    public int k0() {
        return this.httpResponseCode_;
    }

    public List<i> l0() {
        return this.perfSessions_;
    }

    public long n0() {
        return this.requestPayloadBytes_;
    }

    public String o0() {
        return this.responseContentType_;
    }

    public long p0() {
        return this.responsePayloadBytes_;
    }

    public long q0() {
        return this.timeToRequestCompletedUs_;
    }

    public long r0() {
        return this.timeToResponseCompletedUs_;
    }

    public long s0() {
        return this.timeToResponseInitiatedUs_;
    }

    public String t0() {
        return this.url_;
    }

    public boolean u0() {
        return (this.bitField0_ & 128) != 0;
    }

    public boolean v0() {
        return (this.bitField0_ & 2) != 0;
    }

    public boolean w0() {
        return (this.bitField0_ & 32) != 0;
    }

    public boolean x0() {
        return (this.bitField0_ & 4) != 0;
    }

    public boolean y0() {
        return (this.bitField0_ & 8) != 0;
    }

    @Override // com.google.protobuf.GeneratedMessageLite
    protected final Object z(GeneratedMessageLite.MethodToInvoke methodToInvoke, Object obj, Object obj2) {
        a aVar = null;
        switch (a.a[methodToInvoke.ordinal()]) {
            case 1:
                return new NetworkRequestMetric();
            case 2:
                return new b(aVar);
            case 3:
                return GeneratedMessageLite.L(DEFAULT_INSTANCE, "\u0001\r\u0000\u0001\u0001\r\r\u0001\u0001\u0000\u0001ဈ\u0000\u0002ဌ\u0001\u0003ဂ\u0002\u0004ဂ\u0003\u0005င\u0005\u0006ဈ\u0006\u0007ဂ\u0007\bဂ\b\tဂ\t\nဂ\n\u000bဌ\u0004\f2\r\u001b", new Object[]{"bitField0_", "url_", "httpMethod_", HttpMethod.internalGetVerifier(), "requestPayloadBytes_", "responsePayloadBytes_", "httpResponseCode_", "responseContentType_", "clientStartTimeUs_", "timeToRequestCompletedUs_", "timeToResponseInitiatedUs_", "timeToResponseCompletedUs_", "networkClientErrorReason_", NetworkClientErrorReason.internalGetVerifier(), "customAttributes_", c.a, "perfSessions_", i.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                w0<NetworkRequestMetric> bVar = PARSER;
                if (bVar == null) {
                    synchronized (NetworkRequestMetric.class) {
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

    public boolean z0() {
        return (this.bitField0_ & 256) != 0;
    }
}

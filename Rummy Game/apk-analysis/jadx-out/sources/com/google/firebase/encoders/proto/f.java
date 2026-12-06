package com.google.firebase.encoders.proto;

import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
/* JADX INFO: loaded from: classes2.dex */
final class f implements com.google.firebase.encoders.d {
    private static final Charset f = Charset.forName("UTF-8");
    private static final com.google.firebase.encoders.b g;
    private static final com.google.firebase.encoders.b h;
    private static final com.google.firebase.encoders.c<Map.Entry<Object, Object>> i;
    private OutputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<Class<?>, com.google.firebase.encoders.c<?>> f4684b;
    private final Map<Class<?>, com.google.firebase.encoders.e<?>> c;
    private final com.google.firebase.encoders.c<Object> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final h f4685e = new h(this);

    /* JADX INFO: compiled from: ProtobufDataEncoderContext.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Protobuf.IntEncoding.values().length];
            a = iArr;
            try {
                iArr[Protobuf.IntEncoding.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[Protobuf.IntEncoding.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[Protobuf.IntEncoding.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    static {
        com.google.firebase.encoders.b.C0273b c0273bA = com.google.firebase.encoders.b.a("key");
        c cVarB = c.b();
        cVarB.c(1);
        c0273bA.b(cVarB.a());
        g = c0273bA.a();
        com.google.firebase.encoders.b.C0273b c0273bA2 = com.google.firebase.encoders.b.a("value");
        c cVarB2 = c.b();
        cVarB2.c(2);
        c0273bA2.b(cVarB2.a());
        h = c0273bA2.a();
        i = new com.google.firebase.encoders.c() { // from class: com.google.firebase.encoders.proto.a
            @Override // com.google.firebase.encoders.c
            public final void a(Object obj, Object obj2) throws IOException {
                f.u((Map.Entry) obj, (com.google.firebase.encoders.d) obj2);
            }
        };
    }

    f(OutputStream outputStream, Map<Class<?>, com.google.firebase.encoders.c<?>> map, Map<Class<?>, com.google.firebase.encoders.e<?>> map2, com.google.firebase.encoders.c<Object> cVar) {
        this.a = outputStream;
        this.f4684b = map;
        this.c = map2;
        this.d = cVar;
    }

    private static ByteBuffer n(int i2) {
        return ByteBuffer.allocate(i2).order(ByteOrder.LITTLE_ENDIAN);
    }

    private <T> long o(com.google.firebase.encoders.c<T> cVar, T t2) throws IOException {
        d dVar = new d();
        try {
            OutputStream outputStream = this.a;
            this.a = dVar;
            try {
                cVar.a(t2, this);
                this.a = outputStream;
                long jA = dVar.a();
                dVar.close();
                return jA;
            } catch (Throwable th) {
                this.a = outputStream;
                throw th;
            }
        } catch (Throwable th2) {
            try {
                dVar.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    private <T> f p(com.google.firebase.encoders.c<T> cVar, com.google.firebase.encoders.b bVar, T t2, boolean z) throws IOException {
        long jO = o(cVar, t2);
        if (z && jO == 0) {
            return this;
        }
        v((t(bVar) << 3) | 2);
        w(jO);
        cVar.a(t2, this);
        return this;
    }

    private <T> f q(com.google.firebase.encoders.e<T> eVar, com.google.firebase.encoders.b bVar, T t2, boolean z) throws IOException {
        this.f4685e.b(bVar, z);
        eVar.a(t2, this.f4685e);
        return this;
    }

    private static Protobuf s(com.google.firebase.encoders.b bVar) {
        Protobuf protobuf = (Protobuf) bVar.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    private static int t(com.google.firebase.encoders.b bVar) {
        Protobuf protobuf = (Protobuf) bVar.c(Protobuf.class);
        if (protobuf != null) {
            return protobuf.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    static /* synthetic */ void u(Map.Entry entry, com.google.firebase.encoders.d dVar) throws IOException {
        dVar.f(g, entry.getKey());
        dVar.f(h, entry.getValue());
    }

    private void v(int i2) throws IOException {
        while ((i2 & (-128)) != 0) {
            this.a.write((i2 & 127) | 128);
            i2 >>>= 7;
        }
        this.a.write(i2 & 127);
    }

    private void w(long j) throws IOException {
        while (((-128) & j) != 0) {
            this.a.write((((int) j) & 127) | 128);
            j >>>= 7;
        }
        this.a.write(((int) j) & 127);
    }

    @Override // com.google.firebase.encoders.d
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.d a(com.google.firebase.encoders.b bVar, boolean z) throws IOException {
        l(bVar, z);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.d b(com.google.firebase.encoders.b bVar, long j) throws IOException {
        j(bVar, j);
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public /* bridge */ /* synthetic */ com.google.firebase.encoders.d c(com.google.firebase.encoders.b bVar, int i2) throws IOException {
        h(bVar, i2);
        return this;
    }

    com.google.firebase.encoders.d d(com.google.firebase.encoders.b bVar, double d, boolean z) throws IOException {
        if (z && d == 0.0d) {
            return this;
        }
        v((t(bVar) << 3) | 1);
        this.a.write(n(8).putDouble(d).array());
        return this;
    }

    com.google.firebase.encoders.d e(com.google.firebase.encoders.b bVar, float f3, boolean z) throws IOException {
        if (z && f3 == 0.0f) {
            return this;
        }
        v((t(bVar) << 3) | 5);
        this.a.write(n(4).putFloat(f3).array());
        return this;
    }

    @Override // com.google.firebase.encoders.d
    public com.google.firebase.encoders.d f(com.google.firebase.encoders.b bVar, Object obj) throws IOException {
        return g(bVar, obj, true);
    }

    com.google.firebase.encoders.d g(com.google.firebase.encoders.b bVar, Object obj, boolean z) throws IOException {
        if (obj == null) {
            return this;
        }
        if (obj instanceof CharSequence) {
            CharSequence charSequence = (CharSequence) obj;
            if (z && charSequence.length() == 0) {
                return this;
            }
            v((t(bVar) << 3) | 2);
            byte[] bytes = charSequence.toString().getBytes(f);
            v(bytes.length);
            this.a.write(bytes);
            return this;
        }
        if (obj instanceof Collection) {
            Iterator it = ((Collection) obj).iterator();
            while (it.hasNext()) {
                g(bVar, it.next(), false);
            }
            return this;
        }
        if (obj instanceof Map) {
            Iterator it2 = ((Map) obj).entrySet().iterator();
            while (it2.hasNext()) {
                p(i, bVar, (Map.Entry) it2.next(), false);
            }
            return this;
        }
        if (obj instanceof Double) {
            d(bVar, ((Double) obj).doubleValue(), z);
            return this;
        }
        if (obj instanceof Float) {
            e(bVar, ((Float) obj).floatValue(), z);
            return this;
        }
        if (obj instanceof Number) {
            k(bVar, ((Number) obj).longValue(), z);
            return this;
        }
        if (obj instanceof Boolean) {
            m(bVar, ((Boolean) obj).booleanValue(), z);
            return this;
        }
        if (obj instanceof byte[]) {
            byte[] bArr = (byte[]) obj;
            if (z && bArr.length == 0) {
                return this;
            }
            v((t(bVar) << 3) | 2);
            v(bArr.length);
            this.a.write(bArr);
            return this;
        }
        com.google.firebase.encoders.c<?> cVar = this.f4684b.get(obj.getClass());
        if (cVar != null) {
            p(cVar, bVar, obj, z);
            return this;
        }
        com.google.firebase.encoders.e<?> eVar = this.c.get(obj.getClass());
        if (eVar != null) {
            q(eVar, bVar, obj, z);
            return this;
        }
        if (obj instanceof e) {
            h(bVar, ((e) obj).getNumber());
            return this;
        }
        if (obj instanceof Enum) {
            h(bVar, ((Enum) obj).ordinal());
            return this;
        }
        p(this.d, bVar, obj, z);
        return this;
    }

    public f h(com.google.firebase.encoders.b bVar, int i2) throws IOException {
        i(bVar, i2, true);
        return this;
    }

    f i(com.google.firebase.encoders.b bVar, int i2, boolean z) throws IOException {
        if (z && i2 == 0) {
            return this;
        }
        Protobuf protobufS = s(bVar);
        int i3 = a.a[protobufS.intEncoding().ordinal()];
        if (i3 == 1) {
            v(protobufS.tag() << 3);
            v(i2);
        } else if (i3 == 2) {
            v(protobufS.tag() << 3);
            v((i2 << 1) ^ (i2 >> 31));
        } else if (i3 == 3) {
            v((protobufS.tag() << 3) | 5);
            this.a.write(n(4).putInt(i2).array());
        }
        return this;
    }

    public f j(com.google.firebase.encoders.b bVar, long j) throws IOException {
        k(bVar, j, true);
        return this;
    }

    f k(com.google.firebase.encoders.b bVar, long j, boolean z) throws IOException {
        if (z && j == 0) {
            return this;
        }
        Protobuf protobufS = s(bVar);
        int i2 = a.a[protobufS.intEncoding().ordinal()];
        if (i2 == 1) {
            v(protobufS.tag() << 3);
            w(j);
        } else if (i2 == 2) {
            v(protobufS.tag() << 3);
            w((j >> 63) ^ (j << 1));
        } else if (i2 == 3) {
            v((protobufS.tag() << 3) | 1);
            this.a.write(n(8).putLong(j).array());
        }
        return this;
    }

    public f l(com.google.firebase.encoders.b bVar, boolean z) throws IOException {
        m(bVar, z, true);
        return this;
    }

    f m(com.google.firebase.encoders.b bVar, boolean z, boolean z2) throws IOException {
        i(bVar, z ? 1 : 0, z2);
        return this;
    }

    f r(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        com.google.firebase.encoders.c<?> cVar = this.f4684b.get(obj.getClass());
        if (cVar != null) {
            cVar.a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }
}

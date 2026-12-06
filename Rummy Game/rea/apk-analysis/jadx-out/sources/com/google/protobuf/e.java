package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: BinaryReader.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class e implements b1 {

    /* JADX INFO: compiled from: BinaryReader.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.BOOL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.BYTES.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.DOUBLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.ENUM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.FIXED32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.FLOAT.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.INT32.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.INT64.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.MESSAGE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.SFIXED32.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.SFIXED64.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.SINT32.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.SINT64.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.STRING.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.UINT32.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.UINT64.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
        }
    }

    /* JADX INFO: compiled from: BinaryReader.java */
    private static final class b extends e {
        private final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final byte[] f4924b;
        private int c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f4925e;
        private int f;

        public b(ByteBuffer byteBuffer, boolean z) {
            super(null);
            this.a = z;
            this.f4924b = byteBuffer.array();
            this.c = byteBuffer.arrayOffset() + byteBuffer.position();
            this.d = byteBuffer.arrayOffset() + byteBuffer.limit();
        }

        private boolean R() {
            return this.c == this.d;
        }

        private byte S() throws IOException {
            int i = this.c;
            if (i == this.d) {
                throw InvalidProtocolBufferException.k();
            }
            byte[] bArr = this.f4924b;
            this.c = i + 1;
            return bArr[i];
        }

        private Object T(WireFormat.FieldType fieldType, Class<?> cls, o oVar) throws IOException {
            switch (a.a[fieldType.ordinal()]) {
                case 1:
                    return Boolean.valueOf(k());
                case 2:
                    return G();
                case 3:
                    return Double.valueOf(readDouble());
                case 4:
                    return Integer.valueOf(u());
                case 5:
                    return Integer.valueOf(j());
                case 6:
                    return Long.valueOf(d());
                case 7:
                    return Float.valueOf(readFloat());
                case 8:
                    return Integer.valueOf(I());
                case 9:
                    return Long.valueOf(N());
                case 10:
                    return i(cls, oVar);
                case 11:
                    return Integer.valueOf(K());
                case 12:
                    return Long.valueOf(m());
                case 13:
                    return Integer.valueOf(w());
                case 14:
                    return Long.valueOf(x());
                case 15:
                    return O();
                case 16:
                    return Integer.valueOf(p());
                case 17:
                    return Long.valueOf(c());
                default:
                    throw new RuntimeException("unsupported field type.");
            }
        }

        private <T> T U(c1<T> c1Var, o oVar) throws IOException {
            int i = this.f;
            this.f = WireFormat.c(WireFormat.a(this.f4925e), 4);
            try {
                T tH = c1Var.h();
                c1Var.e(tH, this, oVar);
                c1Var.c(tH);
                if (this.f4925e != this.f) {
                    throw InvalidProtocolBufferException.h();
                }
                this.f = i;
                return tH;
            } catch (Throwable th) {
                this.f = i;
                throw th;
            }
        }

        private int V() throws IOException {
            f0(4);
            return W();
        }

        private int W() {
            int i = this.c;
            byte[] bArr = this.f4924b;
            this.c = i + 4;
            return ((bArr[i + 3] & 255) << 24) | (bArr[i] & 255) | ((bArr[i + 1] & 255) << 8) | ((bArr[i + 2] & 255) << 16);
        }

        private long X() throws IOException {
            f0(8);
            return Y();
        }

        private long Y() {
            int i = this.c;
            byte[] bArr = this.f4924b;
            this.c = i + 8;
            return ((((long) bArr[i + 7]) & 255) << 56) | (((long) bArr[i]) & 255) | ((((long) bArr[i + 1]) & 255) << 8) | ((((long) bArr[i + 2]) & 255) << 16) | ((((long) bArr[i + 3]) & 255) << 24) | ((((long) bArr[i + 4]) & 255) << 32) | ((((long) bArr[i + 5]) & 255) << 40) | ((((long) bArr[i + 6]) & 255) << 48);
        }

        private <T> T Z(c1<T> c1Var, o oVar) throws IOException {
            int iC0 = c0();
            f0(iC0);
            int i = this.d;
            int i2 = this.c + iC0;
            this.d = i2;
            try {
                T tH = c1Var.h();
                c1Var.e(tH, this, oVar);
                c1Var.c(tH);
                if (this.c != i2) {
                    throw InvalidProtocolBufferException.h();
                }
                this.d = i;
                return tH;
            } catch (Throwable th) {
                this.d = i;
                throw th;
            }
        }

        private int c0() throws IOException {
            int i;
            int i2 = this.c;
            int i3 = this.d;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.k();
            }
            byte[] bArr = this.f4924b;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.c = i4;
                return b2;
            }
            if (i3 - i4 < 9) {
                return (int) e0();
            }
            int i5 = i4 + 1;
            int i6 = b2 ^ (bArr[i4] << 7);
            if (i6 < 0) {
                i = i6 ^ (-128);
            } else {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << 14);
                if (i8 >= 0) {
                    i = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        i7 = i5 + 1;
                        byte b3 = bArr[i5];
                        i = (i9 ^ (b3 << 28)) ^ 266354560;
                        if (b3 < 0) {
                            i5 = i7 + 1;
                            if (bArr[i7] < 0) {
                                i7 = i5 + 1;
                                if (bArr[i5] < 0) {
                                    i5 = i7 + 1;
                                    if (bArr[i7] < 0) {
                                        i7 = i5 + 1;
                                        if (bArr[i5] < 0) {
                                            i5 = i7 + 1;
                                            if (bArr[i7] < 0) {
                                                throw InvalidProtocolBufferException.f();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                i5 = i7;
            }
            this.c = i5;
            return i;
        }

        private long e0() throws IOException {
            long j = 0;
            for (int i = 0; i < 64; i += 7) {
                byte bS = S();
                j |= ((long) (bS & 127)) << i;
                if ((bS & 128) == 0) {
                    return j;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void f0(int i) throws IOException {
            if (i < 0 || i > this.d - this.c) {
                throw InvalidProtocolBufferException.k();
            }
        }

        private void g0(int i) throws IOException {
            if (this.c != i) {
                throw InvalidProtocolBufferException.k();
            }
        }

        private void h0(int i) throws IOException {
            if (WireFormat.b(this.f4925e) != i) {
                throw InvalidProtocolBufferException.e();
            }
        }

        private void i0(int i) throws IOException {
            f0(i);
            this.c += i;
        }

        private void j0() throws IOException {
            int i = this.f;
            this.f = WireFormat.c(WireFormat.a(this.f4925e), 4);
            while (B() != Integer.MAX_VALUE && J()) {
            }
            if (this.f4925e != this.f) {
                throw InvalidProtocolBufferException.h();
            }
            this.f = i;
        }

        private void k0() throws IOException {
            int i = this.d;
            int i2 = this.c;
            if (i - i2 >= 10) {
                byte[] bArr = this.f4924b;
                int i3 = 0;
                while (i3 < 10) {
                    int i4 = i2 + 1;
                    if (bArr[i2] >= 0) {
                        this.c = i4;
                        return;
                    } else {
                        i3++;
                        i2 = i4;
                    }
                }
            }
            l0();
        }

        private void l0() throws IOException {
            for (int i = 0; i < 10; i++) {
                if (S() >= 0) {
                    return;
                }
            }
            throw InvalidProtocolBufferException.f();
        }

        private void m0(int i) throws IOException {
            f0(i);
            if ((i & 3) != 0) {
                throw InvalidProtocolBufferException.h();
            }
        }

        private void n0(int i) throws IOException {
            f0(i);
            if ((i & 7) != 0) {
                throw InvalidProtocolBufferException.h();
            }
        }

        @Override // com.google.protobuf.b1
        public <T> T A(Class<T> cls, o oVar) throws IOException {
            h0(3);
            return (T) U(y0.a().d(cls), oVar);
        }

        @Override // com.google.protobuf.b1
        public int B() throws IOException {
            if (R()) {
                return Integer.MAX_VALUE;
            }
            int iC0 = c0();
            this.f4925e = iC0;
            if (iC0 == this.f) {
                return Integer.MAX_VALUE;
            }
            return WireFormat.a(iC0);
        }

        @Override // com.google.protobuf.b1
        public void C(List<String> list) throws IOException {
            b0(list, false);
        }

        @Override // com.google.protobuf.b1
        public <T> T D(c1<T> c1Var, o oVar) throws IOException {
            h0(2);
            return (T) Z(c1Var, oVar);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.b1
        public <K, V> void E(Map<K, V> map, g0.a<K, V> aVar, o oVar) throws IOException {
            h0(2);
            int iC0 = c0();
            f0(iC0);
            int i = this.d;
            this.d = this.c + iC0;
            try {
                Object objT = aVar.f4938b;
                Object objT2 = aVar.d;
                while (true) {
                    int iB = B();
                    if (iB == Integer.MAX_VALUE) {
                        map.put(objT, objT2);
                        this.d = i;
                        return;
                    } else if (iB == 1) {
                        objT = T(aVar.a, null, null);
                    } else if (iB != 2) {
                        try {
                            if (!J()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        } catch (InvalidProtocolBufferException.InvalidWireTypeException unused) {
                            if (!J()) {
                                throw new InvalidProtocolBufferException("Unable to parse map entry.");
                            }
                        }
                    } else {
                        objT2 = T(aVar.c, aVar.d.getClass(), oVar);
                    }
                }
            } catch (Throwable th) {
                this.d = i;
                throw th;
            }
        }

        @Override // com.google.protobuf.b1
        public void F(List<String> list) throws IOException {
            b0(list, true);
        }

        @Override // com.google.protobuf.b1
        public h G() throws IOException {
            h0(2);
            int iC0 = c0();
            if (iC0 == 0) {
                return h.f4941b;
            }
            f0(iC0);
            h hVarF = this.a ? h.F(this.f4924b, this.c, iC0) : h.e(this.f4924b, this.c, iC0);
            this.c += iC0;
            return hVarF;
        }

        @Override // com.google.protobuf.b1
        public void H(List<Float> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof u)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.c + iC0;
                    while (this.c < i3) {
                        list.add(Float.valueOf(Float.intBitsToFloat(W())));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                do {
                    list.add(Float.valueOf(readFloat()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            u uVar = (u) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.c + iC1;
                while (this.c < i4) {
                    uVar.e(Float.intBitsToFloat(W()));
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                uVar.e(readFloat());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        @Override // com.google.protobuf.b1
        public int I() throws IOException {
            h0(0);
            return c0();
        }

        @Override // com.google.protobuf.b1
        public boolean J() throws IOException {
            int i;
            if (R() || (i = this.f4925e) == this.f) {
                return false;
            }
            int iB = WireFormat.b(i);
            if (iB == 0) {
                k0();
                return true;
            }
            if (iB == 1) {
                i0(8);
                return true;
            }
            if (iB == 2) {
                i0(c0());
                return true;
            }
            if (iB == 3) {
                j0();
                return true;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            i0(4);
            return true;
        }

        @Override // com.google.protobuf.b1
        public int K() throws IOException {
            h0(5);
            return V();
        }

        @Override // com.google.protobuf.b1
        public void L(List<h> list) throws IOException {
            int i;
            if (WireFormat.b(this.f4925e) != 2) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(G());
                if (R()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i;
        }

        @Override // com.google.protobuf.b1
        public void M(List<Double> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof l)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 1) {
                    do {
                        list.add(Double.valueOf(readDouble()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f4925e);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.c + iC0;
                while (this.c < i3) {
                    list.add(Double.valueOf(Double.longBitsToDouble(Y())));
                }
                return;
            }
            l lVar = (l) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 1) {
                do {
                    lVar.e(readDouble());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.c + iC1;
            while (this.c < i4) {
                lVar.e(Double.longBitsToDouble(Y()));
            }
        }

        @Override // com.google.protobuf.b1
        public long N() throws IOException {
            h0(0);
            return d0();
        }

        @Override // com.google.protobuf.b1
        public String O() throws IOException {
            return a0(true);
        }

        @Override // com.google.protobuf.b1
        public void P(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof e0)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 1) {
                    do {
                        list.add(Long.valueOf(d()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f4925e);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.c + iC0;
                while (this.c < i3) {
                    list.add(Long.valueOf(Y()));
                }
                return;
            }
            e0 e0Var = (e0) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 1) {
                do {
                    e0Var.h(d());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.c + iC1;
            while (this.c < i4) {
                e0Var.h(Y());
            }
        }

        @Override // com.google.protobuf.b1
        public int a() {
            return this.f4925e;
        }

        public String a0(boolean z) throws IOException {
            h0(2);
            int iC0 = c0();
            if (iC0 == 0) {
                return "";
            }
            f0(iC0);
            if (z) {
                byte[] bArr = this.f4924b;
                int i = this.c;
                if (!n1.n(bArr, i, i + iC0)) {
                    throw InvalidProtocolBufferException.d();
                }
            }
            String str = new String(this.f4924b, this.c, iC0, x.a);
            this.c += iC0;
            return str;
        }

        @Override // com.google.protobuf.b1
        public void b(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Integer.valueOf(i.b(c0())));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(w()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    wVar.z(i.b(c0()));
                }
                return;
            }
            do {
                wVar.z(w());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        public void b0(List<String> list, boolean z) throws IOException {
            int i;
            int i2;
            if (WireFormat.b(this.f4925e) != 2) {
                throw InvalidProtocolBufferException.e();
            }
            if (!(list instanceof c0) || z) {
                do {
                    list.add(a0(z));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            c0 c0Var = (c0) list;
            do {
                c0Var.y(G());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        @Override // com.google.protobuf.b1
        public long c() throws IOException {
            h0(0);
            return d0();
        }

        @Override // com.google.protobuf.b1
        public long d() throws IOException {
            h0(1);
            return X();
        }

        public long d0() throws IOException {
            long j;
            long j2;
            long j3;
            int i;
            int i2 = this.c;
            int i3 = this.d;
            if (i3 == i2) {
                throw InvalidProtocolBufferException.k();
            }
            byte[] bArr = this.f4924b;
            int i4 = i2 + 1;
            byte b2 = bArr[i2];
            if (b2 >= 0) {
                this.c = i4;
                return b2;
            }
            if (i3 - i4 < 9) {
                return e0();
            }
            int i5 = i4 + 1;
            int i6 = b2 ^ (bArr[i4] << 7);
            if (i6 >= 0) {
                int i7 = i5 + 1;
                int i8 = i6 ^ (bArr[i5] << 14);
                if (i8 >= 0) {
                    i5 = i7;
                    j = i8 ^ 16256;
                } else {
                    i5 = i7 + 1;
                    int i9 = i8 ^ (bArr[i7] << 21);
                    if (i9 < 0) {
                        i = i9 ^ (-2080896);
                    } else {
                        long j4 = i9;
                        int i10 = i5 + 1;
                        long j5 = j4 ^ (((long) bArr[i5]) << 28);
                        if (j5 >= 0) {
                            j3 = 266354560;
                        } else {
                            i5 = i10 + 1;
                            long j6 = j5 ^ (((long) bArr[i10]) << 35);
                            if (j6 < 0) {
                                j2 = -34093383808L;
                            } else {
                                i10 = i5 + 1;
                                j5 = j6 ^ (((long) bArr[i5]) << 42);
                                if (j5 >= 0) {
                                    j3 = 4363953127296L;
                                } else {
                                    i5 = i10 + 1;
                                    j6 = j5 ^ (((long) bArr[i10]) << 49);
                                    if (j6 < 0) {
                                        j2 = -558586000294016L;
                                    } else {
                                        int i11 = i5 + 1;
                                        long j7 = (j6 ^ (((long) bArr[i5]) << 56)) ^ 71499008037633920L;
                                        if (j7 < 0) {
                                            i5 = i11 + 1;
                                            if (bArr[i11] < 0) {
                                                throw InvalidProtocolBufferException.f();
                                            }
                                        } else {
                                            i5 = i11;
                                        }
                                        j = j7;
                                    }
                                }
                            }
                            j = j6 ^ j2;
                        }
                        j = j5 ^ j3;
                        i5 = i10;
                    }
                }
                this.c = i5;
                return j;
            }
            i = i6 ^ (-128);
            j = i;
            this.c = i5;
            return j;
        }

        @Override // com.google.protobuf.b1
        public void e(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.c + iC0;
                    while (this.c < i3) {
                        list.add(Integer.valueOf(W()));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                do {
                    list.add(Integer.valueOf(K()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.c + iC1;
                while (this.c < i4) {
                    wVar.z(W());
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                wVar.z(K());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        @Override // com.google.protobuf.b1
        public void f(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof e0)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Long.valueOf(i.c(d0())));
                    }
                    return;
                }
                do {
                    list.add(Long.valueOf(x()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            e0 e0Var = (e0) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    e0Var.h(i.c(d0()));
                }
                return;
            }
            do {
                e0Var.h(x());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.b1
        public <T> void g(List<T> list, c1<T> c1Var, o oVar) throws IOException {
            int i;
            if (WireFormat.b(this.f4925e) != 3) {
                throw InvalidProtocolBufferException.e();
            }
            int i2 = this.f4925e;
            do {
                list.add(U(c1Var, oVar));
                if (R()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (c0() == i2);
            this.c = i;
        }

        @Override // com.google.protobuf.b1
        public void h(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Integer.valueOf(c0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(p()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    wVar.z(c0());
                }
                return;
            }
            do {
                wVar.z(p());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        @Override // com.google.protobuf.b1
        public <T> T i(Class<T> cls, o oVar) throws IOException {
            h0(2);
            return (T) Z(y0.a().d(cls), oVar);
        }

        @Override // com.google.protobuf.b1
        public int j() throws IOException {
            h0(5);
            return V();
        }

        @Override // com.google.protobuf.b1
        public boolean k() throws IOException {
            h0(0);
            return c0() != 0;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.google.protobuf.b1
        public <T> void l(List<T> list, c1<T> c1Var, o oVar) throws IOException {
            int i;
            if (WireFormat.b(this.f4925e) != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int i2 = this.f4925e;
            do {
                list.add(Z(c1Var, oVar));
                if (R()) {
                    return;
                } else {
                    i = this.c;
                }
            } while (c0() == i2);
            this.c = i;
        }

        @Override // com.google.protobuf.b1
        public long m() throws IOException {
            h0(1);
            return X();
        }

        @Override // com.google.protobuf.b1
        public void n(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof e0)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 0) {
                    do {
                        list.add(Long.valueOf(c()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f4925e);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC0 = this.c + c0();
                while (this.c < iC0) {
                    list.add(Long.valueOf(d0()));
                }
                g0(iC0);
                return;
            }
            e0 e0Var = (e0) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 0) {
                do {
                    e0Var.h(c());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC1 = this.c + c0();
            while (this.c < iC1) {
                e0Var.h(d0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.b1
        public <T> T o(c1<T> c1Var, o oVar) throws IOException {
            h0(3);
            return (T) U(c1Var, oVar);
        }

        @Override // com.google.protobuf.b1
        public int p() throws IOException {
            h0(0);
            return c0();
        }

        @Override // com.google.protobuf.b1
        public void q(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof e0)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 0) {
                    do {
                        list.add(Long.valueOf(N()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f4925e);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC0 = this.c + c0();
                while (this.c < iC0) {
                    list.add(Long.valueOf(d0()));
                }
                g0(iC0);
                return;
            }
            e0 e0Var = (e0) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 0) {
                do {
                    e0Var.h(N());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC1 = this.c + c0();
            while (this.c < iC1) {
                e0Var.h(d0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.b1
        public void r(List<Long> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof e0)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 1) {
                    do {
                        list.add(Long.valueOf(m()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f4925e);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC0 = c0();
                n0(iC0);
                int i3 = this.c + iC0;
                while (this.c < i3) {
                    list.add(Long.valueOf(Y()));
                }
                return;
            }
            e0 e0Var = (e0) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 1) {
                do {
                    e0Var.h(m());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC1 = c0();
            n0(iC1);
            int i4 = this.c + iC1;
            while (this.c < i4) {
                e0Var.h(Y());
            }
        }

        @Override // com.google.protobuf.b1
        public double readDouble() throws IOException {
            h0(1);
            return Double.longBitsToDouble(X());
        }

        @Override // com.google.protobuf.b1
        public float readFloat() throws IOException {
            h0(5);
            return Float.intBitsToFloat(V());
        }

        @Override // com.google.protobuf.b1
        public void s(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 0) {
                    do {
                        list.add(Integer.valueOf(I()));
                        if (R()) {
                            return;
                        } else {
                            i = this.c;
                        }
                    } while (c0() == this.f4925e);
                    this.c = i;
                    return;
                }
                if (iB != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC0 = this.c + c0();
                while (this.c < iC0) {
                    list.add(Integer.valueOf(c0()));
                }
                g0(iC0);
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 0) {
                do {
                    wVar.z(I());
                    if (R()) {
                        return;
                    } else {
                        i2 = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i2;
                return;
            }
            if (iB2 != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iC1 = this.c + c0();
            while (this.c < iC1) {
                wVar.z(c0());
            }
            g0(iC1);
        }

        @Override // com.google.protobuf.b1
        public void t(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Integer.valueOf(c0()));
                    }
                    return;
                }
                do {
                    list.add(Integer.valueOf(u()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    wVar.z(c0());
                }
                return;
            }
            do {
                wVar.z(u());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        @Override // com.google.protobuf.b1
        public int u() throws IOException {
            h0(0);
            return c0();
        }

        @Override // com.google.protobuf.b1
        public void v(List<Integer> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof w)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB == 2) {
                    int iC0 = c0();
                    m0(iC0);
                    int i3 = this.c + iC0;
                    while (this.c < i3) {
                        list.add(Integer.valueOf(W()));
                    }
                    return;
                }
                if (iB != 5) {
                    throw InvalidProtocolBufferException.e();
                }
                do {
                    list.add(Integer.valueOf(j()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            w wVar = (w) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 == 2) {
                int iC1 = c0();
                m0(iC1);
                int i4 = this.c + iC1;
                while (this.c < i4) {
                    wVar.z(W());
                }
                return;
            }
            if (iB2 != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                wVar.z(j());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        @Override // com.google.protobuf.b1
        public int w() throws IOException {
            h0(0);
            return i.b(c0());
        }

        @Override // com.google.protobuf.b1
        public long x() throws IOException {
            h0(0);
            return i.c(d0());
        }

        @Override // com.google.protobuf.b1
        public void y(List<Boolean> list) throws IOException {
            int i;
            int i2;
            if (!(list instanceof f)) {
                int iB = WireFormat.b(this.f4925e);
                if (iB != 0) {
                    if (iB != 2) {
                        throw InvalidProtocolBufferException.e();
                    }
                    int iC0 = this.c + c0();
                    while (this.c < iC0) {
                        list.add(Boolean.valueOf(c0() != 0));
                    }
                    g0(iC0);
                    return;
                }
                do {
                    list.add(Boolean.valueOf(k()));
                    if (R()) {
                        return;
                    } else {
                        i = this.c;
                    }
                } while (c0() == this.f4925e);
                this.c = i;
                return;
            }
            f fVar = (f) list;
            int iB2 = WireFormat.b(this.f4925e);
            if (iB2 != 0) {
                if (iB2 != 2) {
                    throw InvalidProtocolBufferException.e();
                }
                int iC1 = this.c + c0();
                while (this.c < iC1) {
                    fVar.h(c0() != 0);
                }
                g0(iC1);
                return;
            }
            do {
                fVar.h(k());
                if (R()) {
                    return;
                } else {
                    i2 = this.c;
                }
            } while (c0() == this.f4925e);
            this.c = i2;
        }

        @Override // com.google.protobuf.b1
        public String z() throws IOException {
            return a0(false);
        }
    }

    /* synthetic */ e(a aVar) {
        this();
    }

    public static e Q(ByteBuffer byteBuffer, boolean z) {
        if (byteBuffer.hasArray()) {
            return new b(byteBuffer, z);
        }
        throw new IllegalArgumentException("Direct buffers not yet supported");
    }

    private e() {
    }
}

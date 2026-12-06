package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: CodedInputStreamReader.java */
/* JADX INFO: loaded from: classes2.dex */
final class j implements b1 {
    private final i a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f4948b;
    private int c;
    private int d = 0;

    /* JADX INFO: compiled from: CodedInputStreamReader.java */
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

    private j(i iVar) {
        x.b(iVar, "input");
        i iVar2 = iVar;
        this.a = iVar2;
        iVar2.c = this;
    }

    public static j Q(i iVar) {
        j jVar = iVar.c;
        return jVar != null ? jVar : new j(iVar);
    }

    private Object R(WireFormat.FieldType fieldType, Class<?> cls, o oVar) throws IOException {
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

    private <T> T S(c1<T> c1Var, o oVar) throws IOException {
        int i = this.c;
        this.c = WireFormat.c(WireFormat.a(this.f4948b), 4);
        try {
            T tH = c1Var.h();
            c1Var.e(tH, this, oVar);
            c1Var.c(tH);
            if (this.f4948b != this.c) {
                throw InvalidProtocolBufferException.h();
            }
            this.c = i;
            return tH;
        } catch (Throwable th) {
            this.c = i;
            throw th;
        }
    }

    private <T> T T(c1<T> c1Var, o oVar) throws IOException {
        int iA = this.a.A();
        i iVar = this.a;
        if (iVar.a >= iVar.f4946b) {
            throw InvalidProtocolBufferException.i();
        }
        int iJ = iVar.j(iA);
        T tH = c1Var.h();
        this.a.a++;
        c1Var.e(tH, this, oVar);
        c1Var.c(tH);
        this.a.a(0);
        i iVar2 = this.a;
        iVar2.a--;
        iVar2.i(iJ);
        return tH;
    }

    private void V(int i) throws IOException {
        if (this.a.d() != i) {
            throw InvalidProtocolBufferException.k();
        }
    }

    private void W(int i) throws IOException {
        if (WireFormat.b(this.f4948b) != i) {
            throw InvalidProtocolBufferException.e();
        }
    }

    private void X(int i) throws IOException {
        if ((i & 3) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    private void Y(int i) throws IOException {
        if ((i & 7) != 0) {
            throw InvalidProtocolBufferException.h();
        }
    }

    @Override // com.google.protobuf.b1
    public <T> T A(Class<T> cls, o oVar) throws IOException {
        W(3);
        return (T) S(y0.a().d(cls), oVar);
    }

    @Override // com.google.protobuf.b1
    public int B() throws IOException {
        int i = this.d;
        if (i != 0) {
            this.f4948b = i;
            this.d = 0;
        } else {
            this.f4948b = this.a.z();
        }
        int i2 = this.f4948b;
        if (i2 == 0 || i2 == this.c) {
            return Integer.MAX_VALUE;
        }
        return WireFormat.a(i2);
    }

    @Override // com.google.protobuf.b1
    public void C(List<String> list) throws IOException {
        U(list, false);
    }

    @Override // com.google.protobuf.b1
    public <T> T D(c1<T> c1Var, o oVar) throws IOException {
        W(2);
        return (T) T(c1Var, oVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.b1
    public <K, V> void E(Map<K, V> map, g0.a<K, V> aVar, o oVar) throws IOException {
        W(2);
        int iJ = this.a.j(this.a.A());
        Object objR = aVar.f4938b;
        Object objR2 = aVar.d;
        while (true) {
            try {
                int iB = B();
                if (iB == Integer.MAX_VALUE || this.a.e()) {
                    break;
                }
                if (iB == 1) {
                    objR = R(aVar.a, null, null);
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
                    objR2 = R(aVar.c, aVar.d.getClass(), oVar);
                }
            } catch (Throwable th) {
                this.a.i(iJ);
                throw th;
            }
        }
        map.put(objR, objR2);
        this.a.i(iJ);
    }

    @Override // com.google.protobuf.b1
    public void F(List<String> list) throws IOException {
        U(list, true);
    }

    @Override // com.google.protobuf.b1
    public h G() throws IOException {
        W(2);
        return this.a.l();
    }

    @Override // com.google.protobuf.b1
    public void H(List<Float> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof u)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 2) {
                int iA = this.a.A();
                X(iA);
                int iD = this.a.d() + iA;
                do {
                    list.add(Float.valueOf(this.a.q()));
                } while (this.a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Float.valueOf(this.a.q()));
                if (this.a.e()) {
                    return;
                } else {
                    iZ = this.a.z();
                }
            } while (iZ == this.f4948b);
            this.d = iZ;
            return;
        }
        u uVar = (u) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 2) {
            int iA2 = this.a.A();
            X(iA2);
            int iD2 = this.a.d() + iA2;
            do {
                uVar.e(this.a.q());
            } while (this.a.d() < iD2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            uVar.e(this.a.q());
            if (this.a.e()) {
                return;
            } else {
                iZ2 = this.a.z();
            }
        } while (iZ2 == this.f4948b);
        this.d = iZ2;
    }

    @Override // com.google.protobuf.b1
    public int I() throws IOException {
        W(0);
        return this.a.r();
    }

    @Override // com.google.protobuf.b1
    public boolean J() throws IOException {
        int i;
        if (this.a.e() || (i = this.f4948b) == this.c) {
            return false;
        }
        return this.a.C(i);
    }

    @Override // com.google.protobuf.b1
    public int K() throws IOException {
        W(5);
        return this.a.t();
    }

    @Override // com.google.protobuf.b1
    public void L(List<h> list) throws IOException {
        int iZ;
        if (WireFormat.b(this.f4948b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            list.add(G());
            if (this.a.e()) {
                return;
            } else {
                iZ = this.a.z();
            }
        } while (iZ == this.f4948b);
        this.d = iZ;
    }

    @Override // com.google.protobuf.b1
    public void M(List<Double> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof l)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 1) {
                do {
                    list.add(Double.valueOf(this.a.m()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iA = this.a.A();
            Y(iA);
            int iD = this.a.d() + iA;
            do {
                list.add(Double.valueOf(this.a.m()));
            } while (this.a.d() < iD);
            return;
        }
        l lVar = (l) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 1) {
            do {
                lVar.e(this.a.m());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iA2 = this.a.A();
        Y(iA2);
        int iD2 = this.a.d() + iA2;
        do {
            lVar.e(this.a.m());
        } while (this.a.d() < iD2);
    }

    @Override // com.google.protobuf.b1
    public long N() throws IOException {
        W(0);
        return this.a.s();
    }

    @Override // com.google.protobuf.b1
    public String O() throws IOException {
        W(2);
        return this.a.y();
    }

    @Override // com.google.protobuf.b1
    public void P(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof e0)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.p()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iA = this.a.A();
            Y(iA);
            int iD = this.a.d() + iA;
            do {
                list.add(Long.valueOf(this.a.p()));
            } while (this.a.d() < iD);
            return;
        }
        e0 e0Var = (e0) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 1) {
            do {
                e0Var.h(this.a.p());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iA2 = this.a.A();
        Y(iA2);
        int iD2 = this.a.d() + iA2;
        do {
            e0Var.h(this.a.p());
        } while (this.a.d() < iD2);
    }

    public void U(List<String> list, boolean z) throws IOException {
        int iZ;
        int iZ2;
        if (WireFormat.b(this.f4948b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        if (!(list instanceof c0) || z) {
            do {
                list.add(z ? O() : z());
                if (this.a.e()) {
                    return;
                } else {
                    iZ = this.a.z();
                }
            } while (iZ == this.f4948b);
            this.d = iZ;
            return;
        }
        c0 c0Var = (c0) list;
        do {
            c0Var.y(G());
            if (this.a.e()) {
                return;
            } else {
                iZ2 = this.a.z();
            }
        } while (iZ2 == this.f4948b);
        this.d = iZ2;
    }

    @Override // com.google.protobuf.b1
    public int a() {
        return this.f4948b;
    }

    @Override // com.google.protobuf.b1
    public void b(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.v()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.a.d() + this.a.A();
            do {
                list.add(Integer.valueOf(this.a.v()));
            } while (this.a.d() < iD);
            V(iD);
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 0) {
            do {
                wVar.z(this.a.v());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.a.d() + this.a.A();
        do {
            wVar.z(this.a.v());
        } while (this.a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.b1
    public long c() throws IOException {
        W(0);
        return this.a.B();
    }

    @Override // com.google.protobuf.b1
    public long d() throws IOException {
        W(1);
        return this.a.p();
    }

    @Override // com.google.protobuf.b1
    public void e(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 2) {
                int iA = this.a.A();
                X(iA);
                int iD = this.a.d() + iA;
                do {
                    list.add(Integer.valueOf(this.a.t()));
                } while (this.a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.a.t()));
                if (this.a.e()) {
                    return;
                } else {
                    iZ = this.a.z();
                }
            } while (iZ == this.f4948b);
            this.d = iZ;
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 2) {
            int iA2 = this.a.A();
            X(iA2);
            int iD2 = this.a.d() + iA2;
            do {
                wVar.z(this.a.t());
            } while (this.a.d() < iD2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            wVar.z(this.a.t());
            if (this.a.e()) {
                return;
            } else {
                iZ2 = this.a.z();
            }
        } while (iZ2 == this.f4948b);
        this.d = iZ2;
    }

    @Override // com.google.protobuf.b1
    public void f(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof e0)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.w()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.a.d() + this.a.A();
            do {
                list.add(Long.valueOf(this.a.w()));
            } while (this.a.d() < iD);
            V(iD);
            return;
        }
        e0 e0Var = (e0) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 0) {
            do {
                e0Var.h(this.a.w());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.a.d() + this.a.A();
        do {
            e0Var.h(this.a.w());
        } while (this.a.d() < iD2);
        V(iD2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.b1
    public <T> void g(List<T> list, c1<T> c1Var, o oVar) throws IOException {
        int iZ;
        if (WireFormat.b(this.f4948b) != 3) {
            throw InvalidProtocolBufferException.e();
        }
        int i = this.f4948b;
        do {
            list.add(S(c1Var, oVar));
            if (this.a.e() || this.d != 0) {
                return;
            } else {
                iZ = this.a.z();
            }
        } while (iZ == i);
        this.d = iZ;
    }

    @Override // com.google.protobuf.b1
    public void h(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.A()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.a.d() + this.a.A();
            do {
                list.add(Integer.valueOf(this.a.A()));
            } while (this.a.d() < iD);
            V(iD);
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 0) {
            do {
                wVar.z(this.a.A());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.a.d() + this.a.A();
        do {
            wVar.z(this.a.A());
        } while (this.a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.b1
    public <T> T i(Class<T> cls, o oVar) throws IOException {
        W(2);
        return (T) T(y0.a().d(cls), oVar);
    }

    @Override // com.google.protobuf.b1
    public int j() throws IOException {
        W(5);
        return this.a.o();
    }

    @Override // com.google.protobuf.b1
    public boolean k() throws IOException {
        W(0);
        return this.a.k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.protobuf.b1
    public <T> void l(List<T> list, c1<T> c1Var, o oVar) throws IOException {
        int iZ;
        if (WireFormat.b(this.f4948b) != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int i = this.f4948b;
        do {
            list.add(T(c1Var, oVar));
            if (this.a.e() || this.d != 0) {
                return;
            } else {
                iZ = this.a.z();
            }
        } while (iZ == i);
        this.d = iZ;
    }

    @Override // com.google.protobuf.b1
    public long m() throws IOException {
        W(1);
        return this.a.u();
    }

    @Override // com.google.protobuf.b1
    public void n(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof e0)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.B()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.a.d() + this.a.A();
            do {
                list.add(Long.valueOf(this.a.B()));
            } while (this.a.d() < iD);
            V(iD);
            return;
        }
        e0 e0Var = (e0) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 0) {
            do {
                e0Var.h(this.a.B());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.a.d() + this.a.A();
        do {
            e0Var.h(this.a.B());
        } while (this.a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.b1
    public <T> T o(c1<T> c1Var, o oVar) throws IOException {
        W(3);
        return (T) S(c1Var, oVar);
    }

    @Override // com.google.protobuf.b1
    public int p() throws IOException {
        W(0);
        return this.a.A();
    }

    @Override // com.google.protobuf.b1
    public void q(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof e0)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 0) {
                do {
                    list.add(Long.valueOf(this.a.s()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.a.d() + this.a.A();
            do {
                list.add(Long.valueOf(this.a.s()));
            } while (this.a.d() < iD);
            V(iD);
            return;
        }
        e0 e0Var = (e0) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 0) {
            do {
                e0Var.h(this.a.s());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.a.d() + this.a.A();
        do {
            e0Var.h(this.a.s());
        } while (this.a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.b1
    public void r(List<Long> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof e0)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 1) {
                do {
                    list.add(Long.valueOf(this.a.u()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iA = this.a.A();
            Y(iA);
            int iD = this.a.d() + iA;
            do {
                list.add(Long.valueOf(this.a.u()));
            } while (this.a.d() < iD);
            return;
        }
        e0 e0Var = (e0) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 1) {
            do {
                e0Var.h(this.a.u());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iA2 = this.a.A();
        Y(iA2);
        int iD2 = this.a.d() + iA2;
        do {
            e0Var.h(this.a.u());
        } while (this.a.d() < iD2);
    }

    @Override // com.google.protobuf.b1
    public double readDouble() throws IOException {
        W(1);
        return this.a.m();
    }

    @Override // com.google.protobuf.b1
    public float readFloat() throws IOException {
        W(5);
        return this.a.q();
    }

    @Override // com.google.protobuf.b1
    public void s(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.r()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.a.d() + this.a.A();
            do {
                list.add(Integer.valueOf(this.a.r()));
            } while (this.a.d() < iD);
            V(iD);
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 0) {
            do {
                wVar.z(this.a.r());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.a.d() + this.a.A();
        do {
            wVar.z(this.a.r());
        } while (this.a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.b1
    public void t(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 0) {
                do {
                    list.add(Integer.valueOf(this.a.n()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.a.d() + this.a.A();
            do {
                list.add(Integer.valueOf(this.a.n()));
            } while (this.a.d() < iD);
            V(iD);
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 0) {
            do {
                wVar.z(this.a.n());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.a.d() + this.a.A();
        do {
            wVar.z(this.a.n());
        } while (this.a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.b1
    public int u() throws IOException {
        W(0);
        return this.a.n();
    }

    @Override // com.google.protobuf.b1
    public void v(List<Integer> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof w)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 2) {
                int iA = this.a.A();
                X(iA);
                int iD = this.a.d() + iA;
                do {
                    list.add(Integer.valueOf(this.a.o()));
                } while (this.a.d() < iD);
                return;
            }
            if (iB != 5) {
                throw InvalidProtocolBufferException.e();
            }
            do {
                list.add(Integer.valueOf(this.a.o()));
                if (this.a.e()) {
                    return;
                } else {
                    iZ = this.a.z();
                }
            } while (iZ == this.f4948b);
            this.d = iZ;
            return;
        }
        w wVar = (w) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 2) {
            int iA2 = this.a.A();
            X(iA2);
            int iD2 = this.a.d() + iA2;
            do {
                wVar.z(this.a.o());
            } while (this.a.d() < iD2);
            return;
        }
        if (iB2 != 5) {
            throw InvalidProtocolBufferException.e();
        }
        do {
            wVar.z(this.a.o());
            if (this.a.e()) {
                return;
            } else {
                iZ2 = this.a.z();
            }
        } while (iZ2 == this.f4948b);
        this.d = iZ2;
    }

    @Override // com.google.protobuf.b1
    public int w() throws IOException {
        W(0);
        return this.a.v();
    }

    @Override // com.google.protobuf.b1
    public long x() throws IOException {
        W(0);
        return this.a.w();
    }

    @Override // com.google.protobuf.b1
    public void y(List<Boolean> list) throws IOException {
        int iZ;
        int iZ2;
        if (!(list instanceof f)) {
            int iB = WireFormat.b(this.f4948b);
            if (iB == 0) {
                do {
                    list.add(Boolean.valueOf(this.a.k()));
                    if (this.a.e()) {
                        return;
                    } else {
                        iZ = this.a.z();
                    }
                } while (iZ == this.f4948b);
                this.d = iZ;
                return;
            }
            if (iB != 2) {
                throw InvalidProtocolBufferException.e();
            }
            int iD = this.a.d() + this.a.A();
            do {
                list.add(Boolean.valueOf(this.a.k()));
            } while (this.a.d() < iD);
            V(iD);
            return;
        }
        f fVar = (f) list;
        int iB2 = WireFormat.b(this.f4948b);
        if (iB2 == 0) {
            do {
                fVar.h(this.a.k());
                if (this.a.e()) {
                    return;
                } else {
                    iZ2 = this.a.z();
                }
            } while (iZ2 == this.f4948b);
            this.d = iZ2;
            return;
        }
        if (iB2 != 2) {
            throw InvalidProtocolBufferException.e();
        }
        int iD2 = this.a.d() + this.a.A();
        do {
            fVar.h(this.a.k());
        } while (this.a.d() < iD2);
        V(iD2);
    }

    @Override // com.google.protobuf.b1
    public String z() throws IOException {
        W(2);
        return this.a.x();
    }
}

package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchemaLite.java */
/* JADX INFO: loaded from: classes2.dex */
final class q extends p<GeneratedMessageLite.d> {

    /* JADX INFO: compiled from: ExtensionSchemaLite.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            a = iArr;
            try {
                iArr[WireFormat.FieldType.DOUBLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[WireFormat.FieldType.FLOAT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[WireFormat.FieldType.INT64.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[WireFormat.FieldType.UINT64.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[WireFormat.FieldType.INT32.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[WireFormat.FieldType.FIXED64.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[WireFormat.FieldType.FIXED32.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[WireFormat.FieldType.BOOL.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[WireFormat.FieldType.UINT32.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[WireFormat.FieldType.SFIXED32.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[WireFormat.FieldType.SFIXED64.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[WireFormat.FieldType.SINT32.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[WireFormat.FieldType.SINT64.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[WireFormat.FieldType.ENUM.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[WireFormat.FieldType.BYTES.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[WireFormat.FieldType.STRING.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                a[WireFormat.FieldType.GROUP.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                a[WireFormat.FieldType.MESSAGE.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
        }
    }

    q() {
    }

    @Override // com.google.protobuf.p
    int a(Map.Entry<?, ?> entry) {
        return ((GeneratedMessageLite.d) entry.getKey()).getNumber();
    }

    @Override // com.google.protobuf.p
    Object b(o oVar, n0 n0Var, int i) {
        return oVar.a(n0Var, i);
    }

    @Override // com.google.protobuf.p
    t<GeneratedMessageLite.d> c(Object obj) {
        return ((GeneratedMessageLite.c) obj).extensions;
    }

    @Override // com.google.protobuf.p
    t<GeneratedMessageLite.d> d(Object obj) {
        return ((GeneratedMessageLite.c) obj).P();
    }

    @Override // com.google.protobuf.p
    boolean e(n0 n0Var) {
        return n0Var instanceof GeneratedMessageLite.c;
    }

    @Override // com.google.protobuf.p
    void f(Object obj) {
        c(obj).t();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    @Override // com.google.protobuf.p
    <UT, UB> UB g(b1 b1Var, Object obj, o oVar, t<GeneratedMessageLite.d> tVar, UB ub, i1<UT, UB> i1Var) throws IOException {
        Object objI;
        ArrayList arrayList;
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        int iC = eVar.c();
        if (eVar.f4917b.I() && eVar.f4917b.isPacked()) {
            switch (a.a[eVar.a().ordinal()]) {
                case 1:
                    arrayList = new ArrayList();
                    b1Var.M(arrayList);
                    break;
                case 2:
                    arrayList = new ArrayList();
                    b1Var.H(arrayList);
                    break;
                case 3:
                    arrayList = new ArrayList();
                    b1Var.q(arrayList);
                    break;
                case 4:
                    arrayList = new ArrayList();
                    b1Var.n(arrayList);
                    break;
                case 5:
                    arrayList = new ArrayList();
                    b1Var.s(arrayList);
                    break;
                case 6:
                    arrayList = new ArrayList();
                    b1Var.P(arrayList);
                    break;
                case 7:
                    arrayList = new ArrayList();
                    b1Var.v(arrayList);
                    break;
                case 8:
                    arrayList = new ArrayList();
                    b1Var.y(arrayList);
                    break;
                case 9:
                    arrayList = new ArrayList();
                    b1Var.h(arrayList);
                    break;
                case 10:
                    arrayList = new ArrayList();
                    b1Var.e(arrayList);
                    break;
                case 11:
                    arrayList = new ArrayList();
                    b1Var.r(arrayList);
                    break;
                case 12:
                    arrayList = new ArrayList();
                    b1Var.b(arrayList);
                    break;
                case 13:
                    arrayList = new ArrayList();
                    b1Var.f(arrayList);
                    break;
                case 14:
                    arrayList = new ArrayList();
                    b1Var.t(arrayList);
                    ub = (UB) e1.z(iC, arrayList, eVar.f4917b.b(), ub, i1Var);
                    break;
                default:
                    throw new IllegalStateException("Type cannot be packed: " + eVar.f4917b.K());
            }
            tVar.x(eVar.f4917b, arrayList);
        } else {
            Object objValueOf = null;
            if (eVar.a() != WireFormat.FieldType.ENUM) {
                switch (a.a[eVar.a().ordinal()]) {
                    case 1:
                        objValueOf = Double.valueOf(b1Var.readDouble());
                        break;
                    case 2:
                        objValueOf = Float.valueOf(b1Var.readFloat());
                        break;
                    case 3:
                        objValueOf = Long.valueOf(b1Var.N());
                        break;
                    case 4:
                        objValueOf = Long.valueOf(b1Var.c());
                        break;
                    case 5:
                        objValueOf = Integer.valueOf(b1Var.I());
                        break;
                    case 6:
                        objValueOf = Long.valueOf(b1Var.d());
                        break;
                    case 7:
                        objValueOf = Integer.valueOf(b1Var.j());
                        break;
                    case 8:
                        objValueOf = Boolean.valueOf(b1Var.k());
                        break;
                    case 9:
                        objValueOf = Integer.valueOf(b1Var.p());
                        break;
                    case 10:
                        objValueOf = Integer.valueOf(b1Var.K());
                        break;
                    case 11:
                        objValueOf = Long.valueOf(b1Var.m());
                        break;
                    case 12:
                        objValueOf = Integer.valueOf(b1Var.w());
                        break;
                    case 13:
                        objValueOf = Long.valueOf(b1Var.x());
                        break;
                    case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                    case 15:
                        objValueOf = b1Var.G();
                        break;
                    case 16:
                        objValueOf = b1Var.z();
                        break;
                    case 17:
                        objValueOf = b1Var.A(eVar.b().getClass(), oVar);
                        break;
                    case 18:
                        objValueOf = b1Var.i(eVar.b().getClass(), oVar);
                        break;
                }
            } else {
                int I = b1Var.I();
                if (eVar.f4917b.b().a(I) == null) {
                    return (UB) e1.L(iC, I, ub, i1Var);
                }
                objValueOf = Integer.valueOf(I);
            }
            if (eVar.d()) {
                tVar.a(eVar.f4917b, objValueOf);
            } else {
                int i = a.a[eVar.a().ordinal()];
                if ((i == 17 || i == 18) && (objI = tVar.i(eVar.f4917b)) != null) {
                    objValueOf = x.h(objI, objValueOf);
                }
                tVar.x(eVar.f4917b, objValueOf);
            }
        }
        return ub;
    }

    @Override // com.google.protobuf.p
    void h(b1 b1Var, Object obj, o oVar, t<GeneratedMessageLite.d> tVar) throws IOException {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        tVar.x(eVar.f4917b, b1Var.i(eVar.b().getClass(), oVar));
    }

    @Override // com.google.protobuf.p
    void i(h hVar, Object obj, o oVar, t<GeneratedMessageLite.d> tVar) throws IOException {
        GeneratedMessageLite.e eVar = (GeneratedMessageLite.e) obj;
        n0 n0VarM0 = eVar.b().l().m0();
        e eVarQ = e.Q(ByteBuffer.wrap(hVar.v()), true);
        y0.a().b(n0VarM0, eVarQ, oVar);
        tVar.x(eVar.f4917b, n0VarM0);
        if (eVarQ.B() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.b();
        }
    }

    @Override // com.google.protobuf.p
    void j(Writer writer, Map.Entry<?, ?> entry) throws IOException {
        GeneratedMessageLite.d dVar = (GeneratedMessageLite.d) entry.getKey();
        if (!dVar.I()) {
            switch (a.a[dVar.K().ordinal()]) {
                case 1:
                    writer.g(dVar.getNumber(), ((Double) entry.getValue()).doubleValue());
                    break;
                case 2:
                    writer.G(dVar.getNumber(), ((Float) entry.getValue()).floatValue());
                    break;
                case 3:
                    writer.q(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 4:
                    writer.o(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 5:
                    writer.w(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 6:
                    writer.k(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 7:
                    writer.f(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 8:
                    writer.r(dVar.getNumber(), ((Boolean) entry.getValue()).booleanValue());
                    break;
                case 9:
                    writer.d(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 10:
                    writer.t(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 11:
                    writer.z(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 12:
                    writer.N(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 13:
                    writer.F(dVar.getNumber(), ((Long) entry.getValue()).longValue());
                    break;
                case 14:
                    writer.w(dVar.getNumber(), ((Integer) entry.getValue()).intValue());
                    break;
                case 15:
                    writer.v(dVar.getNumber(), (h) entry.getValue());
                    break;
                case 16:
                    writer.n(dVar.getNumber(), (String) entry.getValue());
                    break;
                case 17:
                    writer.s(dVar.getNumber(), entry.getValue(), y0.a().d(entry.getValue().getClass()));
                    break;
                case 18:
                    writer.j(dVar.getNumber(), entry.getValue(), y0.a().d(entry.getValue().getClass()));
                    break;
            }
        }
        switch (a.a[dVar.K().ordinal()]) {
            case 1:
                e1.P(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 2:
                e1.T(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 3:
                e1.W(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 4:
                e1.e0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 5:
                e1.V(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 6:
                e1.S(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 7:
                e1.R(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 8:
                e1.N(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 9:
                e1.d0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 10:
                e1.Y(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 11:
                e1.Z(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 12:
                e1.a0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 13:
                e1.b0(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 14:
                e1.V(dVar.getNumber(), (List) entry.getValue(), writer, dVar.isPacked());
                break;
            case 15:
                e1.O(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 16:
                e1.c0(dVar.getNumber(), (List) entry.getValue(), writer);
                break;
            case 17:
                List list = (List) entry.getValue();
                if (list != null && !list.isEmpty()) {
                    e1.U(dVar.getNumber(), (List) entry.getValue(), writer, y0.a().d(list.get(0).getClass()));
                    break;
                }
                break;
            case 18:
                List list2 = (List) entry.getValue();
                if (list2 != null && !list2.isEmpty()) {
                    e1.X(dVar.getNumber(), (List) entry.getValue(), writer, y0.a().d(list2.get(0).getClass()));
                    break;
                }
                break;
        }
    }
}

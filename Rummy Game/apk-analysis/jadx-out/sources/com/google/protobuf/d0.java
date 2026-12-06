package com.google.protobuf;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ListFieldSchema.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class d0 {
    private static final d0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final d0 f4923b;

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class b extends d0 {
        private static final Class<?> c = Collections.unmodifiableList(Collections.emptyList()).getClass();

        private b() {
            super();
        }

        static <E> List<E> f(Object obj, long j) {
            return (List) m1.C(obj, j);
        }

        private static <L> List<L> g(Object obj, long j, int i) {
            Object obj2;
            List<L> listC2;
            List<L> listF = f(obj, j);
            if (listF.isEmpty()) {
                if (listF instanceof c0) {
                    listC2 = new b0(i);
                } else {
                    listC2 = ((listF instanceof x0) && (listF instanceof x.i)) ? ((x.i) listF).c2(i) : new ArrayList<>(i);
                }
                m1.S(obj, j, listC2);
                return listC2;
            }
            if (c.isAssignableFrom(listF.getClass())) {
                ArrayList arrayList = new ArrayList(listF.size() + i);
                arrayList.addAll(listF);
                m1.S(obj, j, arrayList);
                obj2 = arrayList;
            } else {
                if (!(listF instanceof l1)) {
                    if (!(listF instanceof x0) || !(listF instanceof x.i)) {
                        return listF;
                    }
                    x.i iVar = (x.i) listF;
                    if (iVar.F0()) {
                        return listF;
                    }
                    x.i iVarC2 = iVar.c2(listF.size() + i);
                    m1.S(obj, j, iVarC2);
                    return iVarC2;
                }
                b0 b0Var = new b0(listF.size() + i);
                b0Var.addAll((l1) listF);
                m1.S(obj, j, b0Var);
                obj2 = b0Var;
            }
            return (List<L>) obj2;
        }

        @Override // com.google.protobuf.d0
        void c(Object obj, long j) {
            Object objUnmodifiableList;
            List list = (List) m1.C(obj, j);
            if (list instanceof c0) {
                objUnmodifiableList = ((c0) list).r0();
            } else {
                if (c.isAssignableFrom(list.getClass())) {
                    return;
                }
                if ((list instanceof x0) && (list instanceof x.i)) {
                    x.i iVar = (x.i) list;
                    if (iVar.F0()) {
                        iVar.p();
                        return;
                    }
                    return;
                }
                objUnmodifiableList = Collections.unmodifiableList(list);
            }
            m1.S(obj, j, objUnmodifiableList);
        }

        @Override // com.google.protobuf.d0
        <E> void d(Object obj, Object obj2, long j) {
            List listF = f(obj2, j);
            List listG = g(obj, j, listF.size());
            int size = listG.size();
            int size2 = listF.size();
            if (size > 0 && size2 > 0) {
                listG.addAll(listF);
            }
            if (size > 0) {
                listF = listG;
            }
            m1.S(obj, j, listF);
        }

        @Override // com.google.protobuf.d0
        <L> List<L> e(Object obj, long j) {
            return g(obj, j, 10);
        }
    }

    /* JADX INFO: compiled from: ListFieldSchema.java */
    private static final class c extends d0 {
        private c() {
            super();
        }

        static <E> x.i<E> f(Object obj, long j) {
            return (x.i) m1.C(obj, j);
        }

        @Override // com.google.protobuf.d0
        void c(Object obj, long j) {
            f(obj, j).p();
        }

        @Override // com.google.protobuf.d0
        <E> void d(Object obj, Object obj2, long j) {
            x.i iVarF = f(obj, j);
            x.i iVarF2 = f(obj2, j);
            int size = iVarF.size();
            int size2 = iVarF2.size();
            if (size > 0 && size2 > 0) {
                if (!iVarF.F0()) {
                    iVarF = iVarF.c2(size2 + size);
                }
                iVarF.addAll(iVarF2);
            }
            if (size > 0) {
                iVarF2 = iVarF;
            }
            m1.S(obj, j, iVarF2);
        }

        @Override // com.google.protobuf.d0
        <L> List<L> e(Object obj, long j) {
            x.i iVarF = f(obj, j);
            if (iVarF.F0()) {
                return iVarF;
            }
            int size = iVarF.size();
            x.i iVarC2 = iVarF.c2(size == 0 ? 10 : size * 2);
            m1.S(obj, j, iVarC2);
            return iVarC2;
        }
    }

    static {
        a = new b();
        f4923b = new c();
    }

    static d0 a() {
        return a;
    }

    static d0 b() {
        return f4923b;
    }

    abstract void c(Object obj, long j);

    abstract <L> void d(Object obj, Object obj2, long j);

    abstract <L> List<L> e(Object obj, long j);

    private d0() {
    }
}

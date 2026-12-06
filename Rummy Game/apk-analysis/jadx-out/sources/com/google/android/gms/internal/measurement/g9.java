package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class g9 extends k9 {
    private static final Class c = Collections.unmodifiableList(Collections.emptyList()).getClass();

    /* synthetic */ g9(f9 f9Var) {
        super(null);
    }

    @Override // com.google.android.gms.internal.measurement.k9
    final void a(Object obj, long j) {
        Object objUnmodifiableList;
        List list = (List) jb.k(obj, j);
        if (list instanceof e9) {
            objUnmodifiableList = ((e9) list).f();
        } else {
            if (c.isAssignableFrom(list.getClass())) {
                return;
            }
            if ((list instanceof ea) && (list instanceof a9)) {
                a9 a9Var = (a9) list;
                if (a9Var.E()) {
                    a9Var.D();
                    return;
                }
                return;
            }
            objUnmodifiableList = Collections.unmodifiableList(list);
        }
        jb.x(obj, j, objUnmodifiableList);
    }

    @Override // com.google.android.gms.internal.measurement.k9
    final void b(Object obj, Object obj2, long j) {
        List list;
        List list2;
        List listM;
        List list3 = (List) jb.k(obj2, j);
        int size = list3.size();
        List list4 = (List) jb.k(obj, j);
        if (list4.isEmpty()) {
            if (list4 instanceof e9) {
                listM = new d9(size);
            } else {
                listM = ((list4 instanceof ea) && (list4 instanceof a9)) ? ((a9) list4).m(size) : new ArrayList(size);
            }
            jb.x(obj, j, listM);
            list2 = listM;
        } else {
            if (c.isAssignableFrom(list4.getClass())) {
                ArrayList arrayList = new ArrayList(list4.size() + size);
                arrayList.addAll(list4);
                jb.x(obj, j, arrayList);
                list = arrayList;
            } else if (list4 instanceof eb) {
                d9 d9Var = new d9(list4.size() + size);
                d9Var.addAll(d9Var.size(), (eb) list4);
                jb.x(obj, j, d9Var);
                list = d9Var;
            } else {
                boolean z = list4 instanceof ea;
                list2 = list4;
                if (z) {
                    boolean z2 = list4 instanceof a9;
                    list2 = list4;
                    if (z2) {
                        a9 a9Var = (a9) list4;
                        list2 = list4;
                        if (!a9Var.E()) {
                            a9 a9VarM = a9Var.m(list4.size() + size);
                            jb.x(obj, j, a9VarM);
                            list2 = a9VarM;
                        }
                    }
                }
            }
            list2 = list;
        }
        int size2 = list2.size();
        int size3 = list3.size();
        if (size2 > 0 && size3 > 0) {
            list2.addAll(list3);
        }
        if (size2 > 0) {
            list3 = list2;
        }
        jb.x(obj, j, list3);
    }
}

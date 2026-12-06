package org.greenrobot.eventbus;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: PendingPost.java */
/* JADX INFO: loaded from: classes4.dex */
final class i {
    private static final List<i> d = new ArrayList();
    Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    p f6781b;
    i c;

    private i(Object obj, p pVar) {
        this.a = obj;
        this.f6781b = pVar;
    }

    static i a(p pVar, Object obj) {
        synchronized (d) {
            int size = d.size();
            if (size <= 0) {
                return new i(obj, pVar);
            }
            i iVarRemove = d.remove(size - 1);
            iVarRemove.a = obj;
            iVarRemove.f6781b = pVar;
            iVarRemove.c = null;
            return iVarRemove;
        }
    }

    static void b(i iVar) {
        iVar.a = null;
        iVar.f6781b = null;
        iVar.c = null;
        synchronized (d) {
            if (d.size() < 10000) {
                d.add(iVar);
            }
        }
    }
}

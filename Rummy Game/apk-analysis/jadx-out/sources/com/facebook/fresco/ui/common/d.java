package com.facebook.fresco.ui.common;

import android.util.Log;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: ForwardingControllerListener2.java */
/* JADX INFO: loaded from: classes.dex */
public class d<I> extends a<I> {
    private final List<b<I>> a = new ArrayList(2);

    private synchronized void m(String str, Throwable th) {
        Log.e("FwdControllerListener2", str, th);
    }

    @Override // com.facebook.fresco.ui.common.b
    public void a(String str, Object obj, b.a aVar) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                b<I> bVar = this.a.get(i);
                if (bVar != null) {
                    bVar.a(str, obj, aVar);
                }
            } catch (Exception e2) {
                m("ForwardingControllerListener2 exception in onSubmit", e2);
            }
        }
    }

    @Override // com.facebook.fresco.ui.common.b
    public void c(String str, Throwable th, b.a aVar) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                b<I> bVar = this.a.get(i);
                if (bVar != null) {
                    bVar.c(str, th, aVar);
                }
            } catch (Exception e2) {
                m("ForwardingControllerListener2 exception in onFailure", e2);
            }
        }
    }

    @Override // com.facebook.fresco.ui.common.b
    public void f(String str, b.a aVar) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            try {
                b<I> bVar = this.a.get(i);
                if (bVar != null) {
                    bVar.f(str, aVar);
                }
            } catch (Exception e2) {
                m("ForwardingControllerListener2 exception in onRelease", e2);
            }
        }
    }

    @Override // com.facebook.fresco.ui.common.b
    public void g(String str, I i, b.a aVar) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            try {
                b<I> bVar = this.a.get(i2);
                if (bVar != null) {
                    bVar.g(str, i, aVar);
                }
            } catch (Exception e2) {
                m("ForwardingControllerListener2 exception in onFinalImageSet", e2);
            }
        }
    }

    public synchronized void l(b<I> bVar) {
        this.a.add(bVar);
    }

    public synchronized void p(b<I> bVar) {
        int iIndexOf = this.a.indexOf(bVar);
        if (iIndexOf != -1) {
            this.a.remove(iIndexOf);
        }
    }
}

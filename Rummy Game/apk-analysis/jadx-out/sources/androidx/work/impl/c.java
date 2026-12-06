package androidx.work.impl;

import androidx.lifecycle.q;
import androidx.work.o;

/* JADX INFO: compiled from: OperationImpl.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements o {
    private final q<o.b> c = new q<>();
    private final androidx.work.impl.utils.futures.b<o.b.c> d = androidx.work.impl.utils.futures.b.t();

    public c() {
        a(o.f1878b);
    }

    public void a(o.b bVar) {
        this.c.l(bVar);
        if (bVar instanceof o.b.c) {
            this.d.p((o.b.c) bVar);
        } else if (bVar instanceof o.b.a) {
            this.d.q(((o.b.a) bVar).a());
        }
    }
}

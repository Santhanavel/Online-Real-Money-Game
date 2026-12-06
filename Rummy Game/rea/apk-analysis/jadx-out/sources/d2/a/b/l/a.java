package d2.a.b.l;

import d2.a.b.g;
import d2.a.b.i;
import java.io.IOException;

/* JADX INFO: compiled from: ArrayWriter.java */
/* JADX INFO: loaded from: classes4.dex */
public class a implements d<Object> {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // d2.a.b.l.d
    public <E> void a(E e2, Appendable appendable, g gVar) throws IOException {
        gVar.c(appendable);
        boolean z = false;
        for (Object obj : (Object[]) e2) {
            if (z) {
                gVar.m(appendable);
            } else {
                z = true;
            }
            i.d(obj, appendable, gVar);
        }
        gVar.d(appendable);
    }
}

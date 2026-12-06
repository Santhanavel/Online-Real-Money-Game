package d2.a.b.l;

import d2.a.b.g;
import d2.a.b.h;
import java.io.IOException;

/* JADX INFO: compiled from: BeansWriterASM.java */
/* JADX INFO: loaded from: classes4.dex */
public class b implements d<Object> {
    @Override // d2.a.b.l.d
    public <E> void a(E e2, Appendable appendable, g gVar) throws IOException {
        try {
            d2.a.a.d dVarC = d2.a.a.d.c(e2.getClass(), h.a);
            appendable.append('{');
            boolean z = false;
            for (d2.a.a.b bVar : dVarC.d()) {
                Object objB = dVarC.b(e2, bVar.a());
                if (objB != null || !gVar.g()) {
                    if (z) {
                        appendable.append(',');
                    } else {
                        z = true;
                    }
                    d2.a.b.d.h(bVar.b(), objB, appendable, gVar);
                }
            }
            appendable.append('}');
        } catch (IOException e3) {
            throw e3;
        }
    }
}

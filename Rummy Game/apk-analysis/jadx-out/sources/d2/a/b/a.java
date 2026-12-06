package d2.a.b;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: JSONArray.java */
/* JADX INFO: loaded from: classes4.dex */
public class a extends ArrayList<Object> implements List<Object>, c, f {
    public static String h(List<? extends Object> list, g gVar) {
        StringBuilder sb = new StringBuilder();
        try {
            i(list, sb, gVar);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    public static void i(Iterable<? extends Object> iterable, Appendable appendable, g gVar) throws IOException {
        if (iterable == null) {
            appendable.append("null");
        } else {
            d2.a.b.l.c.g.a(iterable, appendable, gVar);
        }
    }

    @Override // d2.a.b.f
    public void a(Appendable appendable, g gVar) throws IOException {
        i(this, appendable, gVar);
    }

    @Override // d2.a.b.e
    public void b(Appendable appendable) throws IOException {
        i(this, appendable, i.a);
    }

    @Override // d2.a.b.b
    public String d() {
        return h(this, i.a);
    }

    @Override // d2.a.b.c
    public String e(g gVar) {
        return h(this, gVar);
    }

    @Override // java.util.AbstractCollection
    public String toString() {
        return d();
    }
}

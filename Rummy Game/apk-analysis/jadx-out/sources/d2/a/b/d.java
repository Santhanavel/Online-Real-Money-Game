package d2.a.b;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: JSONObject.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends HashMap<String, Object> implements b, c, f {
    public d() {
    }

    public static String c(String str) {
        return i.a(str);
    }

    public static String f(Map<String, ? extends Object> map, g gVar) {
        StringBuilder sb = new StringBuilder();
        try {
            g(map, sb, gVar);
        } catch (IOException unused) {
        }
        return sb.toString();
    }

    public static void g(Map<String, ? extends Object> map, Appendable appendable, g gVar) throws IOException {
        if (map == null) {
            appendable.append("null");
        } else {
            d2.a.b.l.c.i.a(map, appendable, gVar);
        }
    }

    public static void h(String str, Object obj, Appendable appendable, g gVar) throws IOException {
        if (str == null) {
            appendable.append("null");
        } else if (gVar.h(str)) {
            appendable.append('\"');
            i.c(str, appendable, gVar);
            appendable.append('\"');
        } else {
            appendable.append(str);
        }
        appendable.append(':');
        if (obj instanceof String) {
            gVar.p(appendable, (String) obj);
        } else {
            i.d(obj, appendable, gVar);
        }
    }

    @Override // d2.a.b.f
    public void a(Appendable appendable, g gVar) throws IOException {
        g(this, appendable, gVar);
    }

    @Override // d2.a.b.e
    public void b(Appendable appendable) throws IOException {
        g(this, appendable, i.a);
    }

    @Override // d2.a.b.b
    public String d() {
        return f(this, i.a);
    }

    @Override // d2.a.b.c
    public String e(g gVar) {
        return f(this, gVar);
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return f(this, i.a);
    }

    public d(Map<String, ?> map) {
        super(map);
    }
}

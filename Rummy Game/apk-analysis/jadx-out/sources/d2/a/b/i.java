package d2.a.b;

import java.io.IOException;

/* JADX INFO: compiled from: JSONValue.java */
/* JADX INFO: loaded from: classes4.dex */
public class i {
    public static g a = g.h;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d2.a.b.l.c f5592b = new d2.a.b.l.c();
    public static final d2.a.b.m.e c = new d2.a.b.m.e();

    public static String a(String str) {
        return b(str, a);
    }

    public static String b(String str, g gVar) {
        if (str == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        gVar.f(str, sb);
        return sb.toString();
    }

    public static void c(String str, Appendable appendable, g gVar) {
        if (str == null) {
            return;
        }
        gVar.f(str, appendable);
    }

    public static void d(Object obj, Appendable appendable, g gVar) throws IOException {
        if (obj == null) {
            appendable.append("null");
            return;
        }
        Class<?> cls = obj.getClass();
        d2.a.b.l.d<Object> dVarA = f5592b.a(cls);
        if (dVarA == null) {
            if (cls.isArray()) {
                dVarA = d2.a.b.l.c.k;
            } else {
                dVarA = f5592b.b(obj.getClass());
                if (dVarA == null) {
                    dVarA = d2.a.b.l.c.j;
                }
            }
            f5592b.d(dVarA, cls);
        }
        dVarA.a(obj, appendable, gVar);
    }
}

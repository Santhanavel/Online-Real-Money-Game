package d2.a.b;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* JADX INFO: compiled from: JSONUtil.java */
/* JADX INFO: loaded from: classes4.dex */
public class h {
    public static final a a = new a();

    /* JADX INFO: compiled from: JSONUtil.java */
    public static class a implements d2.a.a.j {
        @Override // d2.a.a.j
        public boolean a(Field field, Method method) {
            d2.a.b.k.a aVar = (d2.a.b.k.a) method.getAnnotation(d2.a.b.k.a.class);
            return aVar == null || !aVar.value();
        }
    }
}

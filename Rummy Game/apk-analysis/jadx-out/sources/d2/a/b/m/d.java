package d2.a.b.m;

import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: DefaultMapperOrdered.java */
/* JADX INFO: loaded from: classes4.dex */
public class d extends f<d2.a.b.c> {
    protected d(e eVar) {
        super(eVar);
    }

    @Override // d2.a.b.m.f
    public void a(Object obj, Object obj2) {
        ((d2.a.b.a) obj).add(obj2);
    }

    @Override // d2.a.b.m.f
    public Object c() {
        return new d2.a.b.a();
    }

    @Override // d2.a.b.m.f
    public Object d() {
        return new LinkedHashMap();
    }

    @Override // d2.a.b.m.f
    public void e(Object obj, String str, Object obj2) {
        ((Map) obj).put(str, obj2);
    }

    @Override // d2.a.b.m.f
    public f<d2.a.b.c> f(String str) {
        return this.a.c;
    }

    @Override // d2.a.b.m.f
    public f<d2.a.b.c> g(String str) {
        return this.a.c;
    }
}

package kotlin.u.d;

/* JADX INFO: compiled from: MutablePropertyReference1.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class n extends p implements kotlin.reflect.e {
    public n(Object obj, Class cls, String str, String str2, int i) {
        super(obj, cls, str, str2, i);
    }

    @Override // kotlin.u.d.c
    protected kotlin.reflect.a d() {
        y.d(this);
        return this;
    }

    @Override // kotlin.reflect.g
    public kotlin.reflect.g.a f() {
        return ((kotlin.reflect.e) i()).f();
    }

    @Override // kotlin.u.c.l
    public Object invoke(Object obj) {
        return get(obj);
    }
}

package d2.a.b.m;

import java.lang.reflect.Type;
import java.util.Date;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: JsonReader.java */
/* JADX INFO: loaded from: classes4.dex */
public class e {
    private final ConcurrentHashMap<Type, f<?>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public f<d2.a.b.c> f5599b;
    public f<d2.a.b.c> c;

    /* JADX WARN: Type inference incomplete: some casts might be missing */
    public e() {
        ConcurrentHashMap<Type, f<?>> concurrentHashMap = new ConcurrentHashMap<>(100);
        this.a = concurrentHashMap;
        concurrentHashMap.put(Date.class, b.c);
        this.a.put(int[].class, (f<?>) a.c);
        this.a.put(Integer[].class, (f<?>) a.d);
        this.a.put(short[].class, (f<?>) a.c);
        this.a.put(Short[].class, (f<?>) a.d);
        this.a.put(long[].class, (f<?>) a.i);
        this.a.put(Long[].class, (f<?>) a.j);
        this.a.put(byte[].class, (f<?>) a.f5598e);
        this.a.put(Byte[].class, (f<?>) a.f);
        this.a.put(char[].class, (f<?>) a.g);
        this.a.put(Character[].class, (f<?>) a.h);
        this.a.put(float[].class, (f<?>) a.k);
        this.a.put(Float[].class, (f<?>) a.l);
        this.a.put(double[].class, (f<?>) a.m);
        this.a.put(Double[].class, (f<?>) a.n);
        this.a.put(boolean[].class, (f<?>) a.o);
        this.a.put(Boolean[].class, (f<?>) a.p);
        this.f5599b = new c(this);
        this.c = new d(this);
        this.a.put(d2.a.b.c.class, this.f5599b);
        this.a.put(d2.a.b.b.class, this.f5599b);
        this.a.put(d2.a.b.a.class, this.f5599b);
        this.a.put(d2.a.b.d.class, this.f5599b);
    }
}

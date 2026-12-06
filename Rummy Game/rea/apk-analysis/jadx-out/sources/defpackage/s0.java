package defpackage;

import com.amazon.identity.auth.device.a.b.a;
import java.util.WeakHashMap;

/* JADX INFO: loaded from: classes2.dex */
public final class s0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s0 f6998b;
    private final WeakHashMap<Object, a> a = new WeakHashMap<>();

    s0() {
    }

    public static synchronized s0 a() {
        if (f6998b == null) {
            f6998b = new s0();
        }
        return f6998b;
    }

    public a b(Object obj) {
        return this.a.get(obj);
    }

    public void c(Object obj, a aVar) {
        this.a.put(obj, aVar);
    }
}

package d2.a.b.m;

import java.io.IOException;
import net.minidev.json.parser.ParseException;

/* JADX INFO: compiled from: JsonReaderI.java */
/* JADX INFO: loaded from: classes4.dex */
public abstract class f<T> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String f5600b = "Invalid or non Implemented status";
    public final e a;

    public f(e eVar) {
        this.a = eVar;
    }

    public abstract void a(Object obj, Object obj2) throws ParseException, IOException;

    /* JADX WARN: Multi-variable type inference failed */
    public T b(Object obj) {
        return obj;
    }

    public abstract Object c();

    public Object d() {
        throw new RuntimeException(String.valueOf(f5600b) + " createObject() in " + getClass());
    }

    public void e(Object obj, String str, Object obj2) throws ParseException, IOException {
        throw new RuntimeException(String.valueOf(f5600b) + " setValue in " + getClass() + " key=" + str);
    }

    public f<?> f(String str) throws ParseException, IOException {
        throw new RuntimeException(String.valueOf(f5600b) + " startArray in " + getClass() + " key=" + str);
    }

    public f<?> g(String str) throws ParseException, IOException {
        throw new RuntimeException(String.valueOf(f5600b) + " startObject(String key) in " + getClass() + " key=" + str);
    }
}

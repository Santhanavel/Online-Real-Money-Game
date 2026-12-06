package p1.b.d.a;

/* JADX INFO: compiled from: NoOpDiskTrimmableRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class c implements b {
    private static c a;

    private c() {
    }

    public static synchronized c b() {
        if (a == null) {
            a = new c();
        }
        return a;
    }

    @Override // p1.b.d.a.b
    public void a(a aVar) {
    }
}

package okhttp3;

import java.io.IOException;

/* JADX INFO: compiled from: Interceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface y {

    /* JADX INFO: compiled from: Interceptor.kt */
    public interface a {
        d0 H();

        f0 a(d0 d0Var) throws IOException;

        f call();
    }

    /* JADX INFO: compiled from: Interceptor.kt */
    public static final class b {
        static final /* synthetic */ b a = new b();

        private b() {
        }
    }

    static {
        b bVar = b.a;
    }

    f0 a(a aVar) throws IOException;
}

package okhttp3.k0.g;

import f2.a0;
import f2.c0;
import java.io.IOException;
import okhttp3.d0;
import okhttp3.f0;

/* JADX INFO: compiled from: ExchangeCodec.kt */
/* JADX INFO: loaded from: classes4.dex */
public interface d {

    /* JADX INFO: compiled from: ExchangeCodec.kt */
    public static final class a {
        static final /* synthetic */ a a = new a();

        private a() {
        }
    }

    static {
        a aVar = a.a;
    }

    void a() throws IOException;

    void b(d0 d0Var) throws IOException;

    c0 c(f0 f0Var) throws IOException;

    void cancel();

    f0.a d(boolean z) throws IOException;

    okhttp3.internal.connection.g e();

    void f() throws IOException;

    long g(f0 f0Var) throws IOException;

    a0 h(d0 d0Var, long j) throws IOException;
}

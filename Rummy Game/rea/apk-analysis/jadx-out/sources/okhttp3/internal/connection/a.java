package okhttp3.internal.connection;

import java.io.IOException;
import kotlin.u.d.l;
import okhttp3.f0;
import okhttp3.y;

/* JADX INFO: compiled from: ConnectInterceptor.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements y {
    public static final a a = new a();

    private a() {
    }

    @Override // okhttp3.y
    public f0 a(y.a aVar) throws IOException {
        l.e(aVar, "chain");
        okhttp3.k0.g.g gVar = (okhttp3.k0.g.g) aVar;
        return okhttp3.k0.g.g.c(gVar, 0, gVar.d().q(gVar), null, 0, 0, 0, 61, null).a(gVar.h());
    }
}

package okhttp3.k0.h;

import f2.h;
import java.io.IOException;
import kotlin.u.d.l;
import okhttp3.w;

/* JADX INFO: compiled from: HeadersReader.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f6709b;

    public a(h hVar) {
        l.e(hVar, "source");
        this.f6709b = hVar;
        this.a = 262144;
    }

    public final w a() throws IOException {
        w.a aVar = new w.a();
        while (true) {
            String strB = b();
            if (strB.length() == 0) {
                return aVar.d();
            }
            aVar.b(strB);
        }
    }

    public final String b() throws IOException {
        String strU = this.f6709b.U(this.a);
        this.a -= (long) strU.length();
        return strU;
    }
}

package okhttp3.k0.g;

import kotlin.u.d.l;
import okhttp3.a0;
import okhttp3.g0;

/* JADX INFO: compiled from: RealResponseBody.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class h extends g0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6707b;
    private final long c;
    private final f2.h d;

    public h(String str, long j, f2.h hVar) {
        l.e(hVar, "source");
        this.f6707b = str;
        this.c = j;
        this.d = hVar;
    }

    @Override // okhttp3.g0
    public long f() {
        return this.c;
    }

    @Override // okhttp3.g0
    public a0 g() {
        String str = this.f6707b;
        if (str != null) {
            return a0.f.b(str);
        }
        return null;
    }

    @Override // okhttp3.g0
    public f2.h m() {
        return this.d;
    }
}

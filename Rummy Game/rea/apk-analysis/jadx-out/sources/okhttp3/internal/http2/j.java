package okhttp3.internal.http2;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: PushObserver.kt */
/* JADX INFO: loaded from: classes4.dex */
final class j implements k {
    @Override // okhttp3.internal.http2.k
    public boolean a(int i, List<a> list) {
        kotlin.u.d.l.e(list, "requestHeaders");
        return true;
    }

    @Override // okhttp3.internal.http2.k
    public boolean b(int i, List<a> list, boolean z) {
        kotlin.u.d.l.e(list, "responseHeaders");
        return true;
    }

    @Override // okhttp3.internal.http2.k
    public void c(int i, ErrorCode errorCode) {
        kotlin.u.d.l.e(errorCode, "errorCode");
    }

    @Override // okhttp3.internal.http2.k
    public boolean d(int i, f2.h hVar, int i2, boolean z) throws IOException {
        kotlin.u.d.l.e(hVar, "source");
        hVar.e(i2);
        return true;
    }
}

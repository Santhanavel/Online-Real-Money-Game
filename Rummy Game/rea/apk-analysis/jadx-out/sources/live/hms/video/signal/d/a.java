package live.hms.video.signal.d;

import kotlin.u.d.l;
import live.hms.video.utils.HMSLogger;
import okhttp3.f0;
import okhttp3.i0;
import okhttp3.j0;

/* JADX INFO: compiled from: HMSWebSocketListener.kt */
/* JADX INFO: loaded from: classes3.dex */
public class a extends j0 {
    @Override // okhttp3.j0
    public void A(i0 i0Var, f0 f0Var) {
        l.e(i0Var, "webSocket");
        l.e(f0Var, "response");
        super.A(i0Var, f0Var);
        HMSLogger.a("HMSWebSocketListener", l.l("onOpen response=", f0Var));
    }

    @Override // okhttp3.j0
    public void v(i0 i0Var, int i, String str) {
        l.e(i0Var, "webSocket");
        l.e(str, "reason");
        super.v(i0Var, i, str);
        HMSLogger.a("HMSWebSocketListener", "onClose code=" + i + ", reason=" + str);
    }

    @Override // okhttp3.j0
    public void w(i0 i0Var, int i, String str) {
        l.e(i0Var, "webSocket");
        l.e(str, "reason");
        super.w(i0Var, i, str);
        HMSLogger.a("HMSWebSocketListener", "onClosing code=" + i + ", reason=" + str);
    }

    @Override // okhttp3.j0
    public void x(i0 i0Var, Throwable th, f0 f0Var) {
        l.e(i0Var, "webSocket");
        l.e(th, "t");
        super.x(i0Var, th, f0Var);
        HMSLogger.b("HMSWebSocketListener", l.l("onFailure message=", th.getMessage()));
    }

    @Override // okhttp3.j0
    public void y(i0 i0Var, String str) {
        l.e(i0Var, "webSocket");
        l.e(str, "text");
        super.y(i0Var, str);
        HMSLogger.a.n("HMSWebSocketListener", "onMessage [size=" + str.length() + "] text=" + str);
    }
}

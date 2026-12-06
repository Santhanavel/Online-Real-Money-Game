package live.hms.video.a;

import kotlin.u.d.l;
import kotlinx.coroutines.w;
import kotlinx.coroutines.y;
import live.hms.video.utils.HMSLogger;
import org.webrtc.DataChannel;

/* JADX INFO: compiled from: HMSDataChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final DataChannel a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6064b;
    private final w<Boolean> c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f6065e;

    /* JADX INFO: compiled from: HMSDataChannel.kt */
    public static final class a implements DataChannel.Observer {
        a(c cVar) {
        }
    }

    /* JADX INFO: compiled from: HMSDataChannel.kt */
    public interface b {
    }

    public c(DataChannel dataChannel, b bVar, String str) {
        l.e(dataChannel, "nativeChannel");
        l.e(bVar, "observer");
        l.e(str, "metadata");
        this.a = dataChannel;
        this.f6064b = str;
        this.c = y.b(null, 1, null);
        String strD = this.a.d();
        l.d(strD, "nativeChannel.label()");
        this.d = strD;
        this.f6065e = this.a.c();
        HMSLogger.a.e("HMSDataChannel", l.l("Created data channel ", this));
        if (this.a.f() == DataChannel.State.OPEN) {
            this.c.E(Boolean.TRUE);
        }
        this.a.e(new a(this));
    }

    public final void a() {
        HMSLogger.a("HMSDataChannel", "Closing " + this + " START");
        try {
            this.a.g();
            this.a.b();
        } catch (IllegalStateException e2) {
            HMSLogger.a.p("HMSDataChannel", '[' + this.f6064b + "] Could not close " + this + " cleanly", e2);
        }
        HMSLogger.a("HMSDataChannel", "Closing " + this + " DONE");
    }

    public String toString() {
        return "HMSDataChannel{id=" + this.f6065e + ", label=" + this.d + ", metadata=[" + this.f6064b + "]}";
    }
}

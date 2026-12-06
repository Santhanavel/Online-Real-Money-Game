package live.hms.video.connection.models;

import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.p;
import kotlin.u.d.g;
import kotlin.u.d.l;
import live.hms.video.c.f;
import live.hms.video.utils.HMSLogger;
import org.webrtc.PeerConnection;

/* JADX INFO: compiled from: HMSConfiguration.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends PeerConnection.RTCConfiguration {
    public static final C0363a a = new C0363a(null);

    /* JADX INFO: renamed from: live.hms.video.connection.models.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HMSConfiguration.kt */
    public static final class C0363a {
        private C0363a() {
        }

        public /* synthetic */ C0363a(g gVar) {
            this();
        }

        public final a a(live.hms.video.signal.c.b bVar) {
            l.e(bVar, PaymentConstants.Category.CONFIG);
            ArrayList arrayList = new ArrayList();
            Iterator<live.hms.video.signal.c.a> it = bVar.b().a().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                live.hms.video.signal.c.a next = it.next();
                String str = next.b().get(0);
                l.d(str, "server.urls[0]");
                if (p.B(str, "stun:", false, 2, null)) {
                    arrayList.add(f.a.a(next.b()));
                } else {
                    String str2 = next.b().get(0);
                    l.d(str2, "server.urls[0]");
                    if (p.B(str2, "turn:", false, 2, null)) {
                        f fVar = f.a;
                        ArrayList<String> arrayListB = next.b();
                        String strC = next.c();
                        l.c(strC);
                        String strA = next.a();
                        l.c(strA);
                        arrayList.add(fVar.b(arrayListB, strC, strA));
                    } else {
                        HMSLogger.a.o("HMSConfiguration", l.l("Unknown server received: ", next));
                    }
                }
            }
            HMSLogger.a("HMSConfiguration", l.l("parsed ice-server: ", arrayList));
            if (arrayList.size() > 0) {
                return new a(arrayList);
            }
            throw new IllegalArgumentException(l.l("Expected at least one ice-server in config=", bVar).toString());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(List<? extends PeerConnection.b> list) {
        super(list);
        l.e(list, "iceServers");
        PeerConnection.SdpSemantics sdpSemantics = PeerConnection.SdpSemantics.UNIFIED_PLAN;
    }

    public String toString() {
        return super.toString();
    }
}

package live.hms.video.transport.models;

import java.util.HashMap;
import kotlin.collections.g0;
import kotlin.o;
import kotlin.u.d.g;

/* JADX INFO: compiled from: TransportFailureCategory.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum TransportFailureCategory {
    ConnectFailed,
    SignalDisconnect,
    JoinAPIFailed,
    PublishIceConnectionFailed,
    SubscribeIceConnectionFailed;

    public static final a Companion = new a(null);
    private static final HashMap<TransportFailureCategory, TransportFailureCategory[]> dependencies = g0.e(o.a(ConnectFailed, new TransportFailureCategory[0]), o.a(SignalDisconnect, new TransportFailureCategory[0]), o.a(JoinAPIFailed, new TransportFailureCategory[]{SignalDisconnect}), o.a(PublishIceConnectionFailed, new TransportFailureCategory[]{SignalDisconnect}), o.a(SubscribeIceConnectionFailed, new TransportFailureCategory[]{SignalDisconnect}));

    /* JADX INFO: compiled from: TransportFailureCategory.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final HashMap<TransportFailureCategory, TransportFailureCategory[]> a() {
            return TransportFailureCategory.dependencies;
        }
    }
}

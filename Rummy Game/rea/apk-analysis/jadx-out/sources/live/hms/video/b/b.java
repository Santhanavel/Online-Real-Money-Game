package live.hms.video.b;

import java.util.Date;
import java.util.HashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.d0;
import kotlin.collections.g0;
import kotlin.k;
import kotlin.o;
import kotlin.u.d.l;
import live.hms.video.audio.HMSAudioManager;
import live.hms.video.error.HMSException;
import live.hms.video.sdk.models.enums.HMSAnalyticsEventLevel;
import live.hms.video.sdk.models.enums.RetrySchedulerState;

/* JADX INFO: compiled from: AnalyticsEventFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    public static final b a = new b();

    /* JADX INFO: compiled from: AnalyticsEventFactory.kt */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HMSAudioManager.AudioDevice.values().length];
            iArr[HMSAudioManager.AudioDevice.SPEAKER_PHONE.ordinal()] = 1;
            iArr[HMSAudioManager.AudioDevice.WIRED_HEADSET.ordinal()] = 2;
            iArr[HMSAudioManager.AudioDevice.EARPIECE.ordinal()] = 3;
            iArr[HMSAudioManager.AudioDevice.BLUETOOTH.ordinal()] = 4;
            iArr[HMSAudioManager.AudioDevice.NONE.ordinal()] = 5;
            a = iArr;
        }
    }

    private b() {
    }

    public final live.hms.video.b.a a(boolean z) {
        return new live.hms.video.b.a("aec.isHardware", HMSAnalyticsEventLevel.INFO, false, g0.e(o.a("isHardwareAEC", Boolean.valueOf(z))));
    }

    public final live.hms.video.b.a b(long j, boolean z) {
        k[] kVarArr = new k[2];
        kVarArr[0] = o.a("time", String.valueOf(j));
        kVarArr[1] = o.a("focus", z ? "legacy" : "8.0-focus");
        return new live.hms.video.b.a("audio.focus.type", HMSAnalyticsEventLevel.INFO, false, g0.e(kVarArr));
    }

    public final live.hms.video.b.a c(HMSException hMSException, RetrySchedulerState retrySchedulerState) {
        l.e(hMSException, "error");
        l.e(retrySchedulerState, "source");
        HashMap<String, Object> mapG = hMSException.g();
        mapG.put("transport_state", retrySchedulerState.getCurrentState());
        return new live.hms.video.b.a("connect.failed", HMSAnalyticsEventLevel.ERROR, false, mapG);
    }

    public final live.hms.video.b.a d(HMSException hMSException) {
        l.e(hMSException, "error");
        return new live.hms.video.b.a("consistency.failed", HMSAnalyticsEventLevel.ERROR, false, hMSException.g());
    }

    public final live.hms.video.b.a e(HMSException hMSException, RetrySchedulerState retrySchedulerState) {
        l.e(hMSException, "error");
        l.e(retrySchedulerState, "source");
        HashMap<String, Object> mapG = hMSException.g();
        mapG.put("transport_state", retrySchedulerState.getCurrentState());
        return new live.hms.video.b.a("disconnected", HMSAnalyticsEventLevel.ERROR, false, mapG);
    }

    public final live.hms.video.b.a f(String str) {
        l.e(str, "owned");
        return new live.hms.video.b.a("audio.focus.owned", HMSAnalyticsEventLevel.INFO, false, g0.e(o.a("focusGained", str)));
    }

    public final live.hms.video.b.a g(Date date, Date date2, HMSException hMSException) {
        l.e(date, "requestedAt");
        l.e(date2, "respondedAt");
        l.e(hMSException, "error");
        HashMap mapE = g0.e(o.a("requested_at", String.valueOf(date.getTime())), o.a("responded_at", String.valueOf(date2.getTime())));
        mapE.putAll(hMSException.g());
        return new live.hms.video.b.a("join.failed", HMSAnalyticsEventLevel.ERROR, false, mapE);
    }

    public final live.hms.video.b.a h(boolean z, HashMap<String, Object> map) {
        l.e(map, "eventMap");
        String str = z ? "success" : "failure";
        HMSAnalyticsEventLevel hMSAnalyticsEventLevel = z ? HMSAnalyticsEventLevel.INFO : HMSAnalyticsEventLevel.ERROR;
        String strL = l.l("join.", str);
        HashMap map2 = new HashMap();
        d0.n(map, map2);
        return new live.hms.video.b.a(strL, hMSAnalyticsEventLevel, false, map2);
    }

    public final live.hms.video.b.a i(String str, String str2, String str3) {
        return new live.hms.video.b.a("peer.error.localpeerid", HMSAnalyticsEventLevel.ERROR, false, g0.e(o.a("internalLocalPeerName", String.valueOf(str)), o.a("correctLocalPeerName", String.valueOf(str2)), o.a("peerId", String.valueOf(str3))));
    }

    public final live.hms.video.b.a j(int i, Double d) {
        Object obj = d;
        if (d == null) {
            obj = "null";
        }
        return new live.hms.video.b.a("perf.networkquality.preview", HMSAnalyticsEventLevel.INFO, false, g0.e(o.a("score", Integer.valueOf(i)), o.a("downLink", obj)));
    }

    public final live.hms.video.b.a k(boolean z, HashMap<String, Long> map) {
        l.e(map, "eventMap");
        String str = z ? "success" : "failure";
        HMSAnalyticsEventLevel hMSAnalyticsEventLevel = z ? HMSAnalyticsEventLevel.INFO : HMSAnalyticsEventLevel.ERROR;
        String strL = l.l("preview.", str);
        HashMap map2 = new HashMap();
        d0.n(map, map2);
        return new live.hms.video.b.a(strL, hMSAnalyticsEventLevel, false, map2);
    }

    public final live.hms.video.b.a l(HMSException hMSException) {
        l.e(hMSException, "error");
        return new live.hms.video.b.a("publish.failed", HMSAnalyticsEventLevel.ERROR, false, hMSException.g());
    }

    public final live.hms.video.b.a m(long j, String str, long j2, long j3, boolean z) {
        l.e(str, "trackId");
        return new live.hms.video.b.a("video.degradation.stats", HMSAnalyticsEventLevel.ERROR, false, g0.e(o.a("trackID", str), o.a("recoveredAt", String.valueOf(j)), o.a("degradedAt", String.valueOf(j2)), o.a("duration", String.valueOf(j3)), o.a("hidden", String.valueOf(z))));
    }

    public final live.hms.video.b.a n(HMSAudioManager.AudioDevice audioDevice) {
        String str;
        l.e(audioDevice, "selectedDevice");
        k[] kVarArr = new k[1];
        int i = a.a[audioDevice.ordinal()];
        if (i == 1) {
            str = "speakerphone";
        } else if (i == 2) {
            str = "wiredhs";
        } else if (i == 3) {
            str = "earpiece";
        } else if (i == 4) {
            str = "bt";
        } else {
            if (i != 5) {
                throw new NoWhenBranchMatchedException();
            }
            str = "none";
        }
        kVarArr[0] = o.a("speakerOutput", str);
        return new live.hms.video.b.a("audio.stats", HMSAnalyticsEventLevel.INFO, false, g0.e(kVarArr));
    }

    public final live.hms.video.b.a o(HMSException hMSException) {
        l.e(hMSException, "error");
        return new live.hms.video.b.a("subscribe.failed", HMSAnalyticsEventLevel.ERROR, false, hMSException.g());
    }

    public final live.hms.video.b.a p(HMSException hMSException) {
        l.e(hMSException, "error");
        return new live.hms.video.b.a("videopresence.failed", HMSAnalyticsEventLevel.ERROR, false, hMSException.g());
    }
}

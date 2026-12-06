package live.hms.video.media.tracks;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSTrackType.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum HMSTrackType {
    AUDIO,
    VIDEO;

    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: HMSTrackType.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final HMSTrackType a(String str) {
            if (l.a(str, "audio")) {
                return HMSTrackType.AUDIO;
            }
            if (l.a(str, "video")) {
                return HMSTrackType.VIDEO;
            }
            return null;
        }
    }
}

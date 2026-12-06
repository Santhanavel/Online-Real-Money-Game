package live.hms.video.connection.models;

import kotlin.u.d.g;

/* JADX INFO: compiled from: HMSConnectiontRole.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum HMSConnectionRole {
    PUBLISH(0),
    SUBSCRIBE(1);

    public static final a Companion = new a(null);
    private final int value;

    /* JADX INFO: compiled from: HMSConnectiontRole.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final HMSConnectionRole a(int i) {
            if (!(i == 0 || i == 1)) {
                throw new IllegalArgumentException("HMSConnection Role can either be 0 or 1".toString());
            }
            if (i == 0) {
                return HMSConnectionRole.PUBLISH;
            }
            if (i == 1) {
                return HMSConnectionRole.SUBSCRIBE;
            }
            throw new IllegalStateException("value=" + i + " expected to be either 0 or 1");
        }
    }

    HMSConnectionRole(int i) {
        this.value = i;
    }

    public final int getValue() {
        return this.value;
    }
}

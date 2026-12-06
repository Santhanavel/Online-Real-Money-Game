package live.hms.video.signal;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Locale;
import kotlin.text.p;
import kotlin.u.d.g;
import kotlin.u.d.l;
import live.hms.video.error.ErrorFactory;

/* JADX INFO: compiled from: HMSSignalMethod.kt */
/* JADX INFO: loaded from: classes3.dex */
public enum HMSSignalMethod {
    JOIN,
    OFFER,
    ANSWER,
    TRICKLE,
    TRACK_UPDATE,
    ANALYTICS,
    SERVER_ERROR,
    SDK_NOTIFICATION,
    LEAVE,
    ROLE_CHANGE_REQUEST,
    ROLE_CHANGE,
    PEER_LEAVE_REQUEST,
    END_ROOM,
    BROADCAST,
    TRACK_UPDATE_REQUEST,
    CHANGE_TRACK_MUTE_STATE_REQUEST,
    RTMP_START,
    RTMP_STOP,
    HLS_START,
    HLS_STOP,
    PEER_UPDATE;

    public static final a Companion = new a(null);

    /* JADX INFO: compiled from: HMSSignalMethod.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final HMSSignalMethod a(String str) {
            l.e(str, "method");
            switch (str.hashCode()) {
                case -1412808770:
                    if (str.equals("answer")) {
                        return HMSSignalMethod.ANSWER;
                    }
                    break;
                case -1060006900:
                    if (str.equals("trickle")) {
                        return HMSSignalMethod.TRICKLE;
                    }
                    break;
                case 3267882:
                    if (str.equals("join")) {
                        return HMSSignalMethod.JOIN;
                    }
                    break;
                case 102846135:
                    if (str.equals("leave")) {
                        return HMSSignalMethod.LEAVE;
                    }
                    break;
                case 105650780:
                    if (str.equals("offer")) {
                        return HMSSignalMethod.OFFER;
                    }
                    break;
                case 404672666:
                    if (str.equals("on-error")) {
                        return HMSSignalMethod.SERVER_ERROR;
                    }
                    break;
            }
            return HMSSignalMethod.SDK_NOTIFICATION;
        }
    }

    /* JADX INFO: compiled from: HMSSignalMethod.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HMSSignalMethod.values().length];
            iArr[HMSSignalMethod.JOIN.ordinal()] = 1;
            iArr[HMSSignalMethod.OFFER.ordinal()] = 2;
            iArr[HMSSignalMethod.ANSWER.ordinal()] = 3;
            iArr[HMSSignalMethod.TRICKLE.ordinal()] = 4;
            iArr[HMSSignalMethod.TRACK_UPDATE.ordinal()] = 5;
            iArr[HMSSignalMethod.ANALYTICS.ordinal()] = 6;
            iArr[HMSSignalMethod.SERVER_ERROR.ordinal()] = 7;
            iArr[HMSSignalMethod.SDK_NOTIFICATION.ordinal()] = 8;
            iArr[HMSSignalMethod.LEAVE.ordinal()] = 9;
            a = iArr;
        }
    }

    public final ErrorFactory.Action toErrorAction() {
        switch (b.a[ordinal()]) {
            case 1:
                return ErrorFactory.Action.JOIN;
            case 2:
                return ErrorFactory.Action.PUBLISH;
            case 3:
                return ErrorFactory.Action.SUBSCRIBE;
            case 4:
                return ErrorFactory.Action.NONE;
            case 5:
                return ErrorFactory.Action.TRACK;
            case 6:
                return ErrorFactory.Action.NONE;
            case 7:
                return ErrorFactory.Action.NONE;
            case 8:
                return ErrorFactory.Action.NONE;
            case 9:
                return ErrorFactory.Action.NONE;
            default:
                return ErrorFactory.Action.NONE;
        }
    }

    @Override // java.lang.Enum
    public String toString() {
        String strName = name();
        Locale locale = Locale.ROOT;
        l.d(locale, "ROOT");
        String lowerCase = strName.toLowerCase(locale);
        l.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return p.x(lowerCase, "_", Constants.ACCEPT_TIME_SEPARATOR_SERVER, false, 4, null);
    }
}

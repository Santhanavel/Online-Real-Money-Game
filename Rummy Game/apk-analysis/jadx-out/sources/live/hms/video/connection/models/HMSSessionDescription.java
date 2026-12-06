package live.hms.video.connection.models;

import com.google.gson.annotations.SerializedName;
import kotlin.NoWhenBranchMatchedException;
import kotlin.q;
import kotlin.u.d.g;
import kotlin.u.d.l;
import live.hms.video.utils.HMSLogger;
import org.webrtc.SessionDescription;

/* JADX INFO: compiled from: HMSSessionDescription.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class HMSSessionDescription {
    public static final a c = new a(null);

    @SerializedName("type")
    private final Type a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("sdp")
    private final String f6150b;

    /* JADX INFO: compiled from: HMSSessionDescription.kt */
    public enum Type {
        OFFER,
        PRANSWER,
        ANSWER
    }

    /* JADX INFO: compiled from: HMSSessionDescription.kt */
    public static final class a {

        /* JADX INFO: renamed from: live.hms.video.connection.models.HMSSessionDescription$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HMSSessionDescription.kt */
        public /* synthetic */ class C0362a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[SessionDescription.Type.values().length];
                iArr[SessionDescription.Type.OFFER.ordinal()] = 1;
                iArr[SessionDescription.Type.PRANSWER.ordinal()] = 2;
                iArr[SessionDescription.Type.ANSWER.ordinal()] = 3;
                a = iArr;
            }
        }

        private a() {
        }

        public /* synthetic */ a(g gVar) {
            this();
        }

        public final HMSSessionDescription a(SessionDescription sessionDescription) {
            Object obj;
            l.e(sessionDescription, "src");
            SessionDescription.Type type = sessionDescription.a;
            l.c(type);
            int i = C0362a.a[type.ordinal()];
            if (i == 1) {
                obj = Type.OFFER;
            } else if (i == 2) {
                obj = Type.PRANSWER;
            } else if (i != 3) {
                HMSLogger.b("HMSSessionDescription", " Received unexpected SDP of type ROLLBACK");
                obj = q.a;
            } else {
                obj = Type.ANSWER;
            }
            String str = sessionDescription.f6834b;
            l.d(str, "src.description");
            return new HMSSessionDescription((Type) obj, str);
        }
    }

    /* JADX INFO: compiled from: HMSSessionDescription.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[Type.values().length];
            iArr[Type.OFFER.ordinal()] = 1;
            iArr[Type.PRANSWER.ordinal()] = 2;
            iArr[Type.ANSWER.ordinal()] = 3;
            a = iArr;
        }
    }

    public HMSSessionDescription(Type type, String str) {
        l.e(type, "type");
        l.e(str, "description");
        this.a = type;
        this.f6150b = str;
    }

    public final String a() {
        return this.f6150b;
    }

    public final SessionDescription b() {
        SessionDescription.Type type;
        int i = b.a[this.a.ordinal()];
        if (i == 1) {
            type = SessionDescription.Type.OFFER;
        } else if (i == 2) {
            type = SessionDescription.Type.PRANSWER;
        } else {
            if (i != 3) {
                throw new NoWhenBranchMatchedException();
            }
            type = SessionDescription.Type.ANSWER;
        }
        return new SessionDescription(type, this.f6150b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HMSSessionDescription)) {
            return false;
        }
        HMSSessionDescription hMSSessionDescription = (HMSSessionDescription) obj;
        return this.a == hMSSessionDescription.a && l.a(this.f6150b, hMSSessionDescription.f6150b);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f6150b.hashCode();
    }

    public String toString() {
        return "HMSSessionDescription(type=" + this.a + ", description=" + this.f6150b + ')';
    }
}

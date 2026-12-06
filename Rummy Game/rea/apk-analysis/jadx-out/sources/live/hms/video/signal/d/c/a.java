package live.hms.video.signal.d.c;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.reflect.GenericDeclaration;
import java.util.HashMap;
import java.util.List;
import live.hms.video.connection.models.HMSConnectionRole;
import live.hms.video.connection.models.HMSSessionDescription;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.signal.HMSSignalMethod;

/* JADX INFO: compiled from: HMSParams.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static final b a = new b(null);

    /* JADX INFO: renamed from: live.hms.video.signal.d.c.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class C0392a extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("desc")
        private final HMSSessionDescription f6494b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0392a(HMSSessionDescription hMSSessionDescription) {
            super(null);
            kotlin.u.d.l.e(hMSSessionDescription, "description");
            this.f6494b = hMSSessionDescription;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0392a) && kotlin.u.d.l.a(this.f6494b, ((C0392a) obj).f6494b);
        }

        public int hashCode() {
            return this.f6494b.hashCode();
        }

        public String toString() {
            return "Answer(description=" + this.f6494b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class b {

        /* JADX INFO: renamed from: live.hms.video.signal.d.c.a$b$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HMSParams.kt */
        public /* synthetic */ class C0393a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[HMSSignalMethod.values().length];
                iArr[HMSSignalMethod.ANSWER.ordinal()] = 1;
                iArr[HMSSignalMethod.JOIN.ordinal()] = 2;
                iArr[HMSSignalMethod.OFFER.ordinal()] = 3;
                iArr[HMSSignalMethod.TRICKLE.ordinal()] = 4;
                iArr[HMSSignalMethod.SERVER_ERROR.ordinal()] = 5;
                a = iArr;
            }
        }

        private b() {
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }

        public final a a(HMSSignalMethod hMSSignalMethod, JsonObject jsonObject) {
            GenericDeclaration genericDeclaration;
            kotlin.u.d.l.e(hMSSignalMethod, "method");
            kotlin.u.d.l.e(jsonObject, "params");
            int i = C0393a.a[hMSSignalMethod.ordinal()];
            if (i == 1) {
                genericDeclaration = C0392a.class;
            } else if (i == 2) {
                genericDeclaration = g.class;
            } else if (i == 3) {
                genericDeclaration = i.class;
            } else if (i != 4) {
                genericDeclaration = i != 5 ? w.class : j.class;
            } else {
                genericDeclaration = v.class;
            }
            Object objFromJson = live.hms.video.utils.h.a.a().fromJson((JsonElement) jsonObject, (Class<Object>) genericDeclaration);
            kotlin.u.d.l.d(objFromJson, "GsonUtils.gson.fromJson(params, cls)");
            return (a) objFromJson;
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class c extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("lock")
        private final boolean f6495b;

        @SerializedName("reason")
        private final String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(boolean z, String str) {
            super(null);
            kotlin.u.d.l.e(str, "reason");
            this.f6495b = z;
            this.c = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return this.f6495b == cVar.f6495b && kotlin.u.d.l.a(this.c, cVar.c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.f6495b;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return (r0 * 31) + this.c.hashCode();
        }

        public String toString() {
            return "EndRoomRequest(lock=" + this.f6495b + ", reason=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class d extends a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public static final C0394a f6496e = new C0394a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("name")
        private final String f6497b;

        @SerializedName("info")
        private final HashMap<String, Object> c;

        @SerializedName(PaymentConstants.TIMESTAMP)
        private final long d;

        /* JADX INFO: renamed from: live.hms.video.signal.d.c.a$d$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HMSParams.kt */
        public static final class C0394a {
            private C0394a() {
            }

            public /* synthetic */ C0394a(kotlin.u.d.g gVar) {
                this();
            }

            public final d a(live.hms.video.b.a aVar) {
                kotlin.u.d.l.e(aVar, "src");
                return new d(aVar.b(), aVar.c(), aVar.d());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str, HashMap<String, Object> map, long j) {
            super(null);
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(map, "properties");
            this.f6497b = str;
            this.c = map;
            this.d = j;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.u.d.l.a(this.f6497b, dVar.f6497b) && kotlin.u.d.l.a(this.c, dVar.c) && this.d == dVar.d;
        }

        public int hashCode() {
            return (((this.f6497b.hashCode() * 31) + this.c.hashCode()) * 31) + defpackage.d.a(this.d);
        }

        public String toString() {
            return "Event(name=" + this.f6497b + ", properties=" + this.c + ", timestamp=" + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class e extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("variants")
        private final List<live.hms.video.sdk.models.d> f6498b;

        @SerializedName("hls_recording")
        private final live.hms.video.sdk.models.g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(List<live.hms.video.sdk.models.d> list, live.hms.video.sdk.models.g gVar) {
            super(null);
            kotlin.u.d.l.e(list, "meetingURLVariants");
            this.f6498b = list;
            this.c = gVar;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return kotlin.u.d.l.a(this.f6498b, eVar.f6498b) && kotlin.u.d.l.a(this.c, eVar.c);
        }

        public int hashCode() {
            int iHashCode = this.f6498b.hashCode() * 31;
            live.hms.video.sdk.models.g gVar = this.c;
            return iHashCode + (gVar == null ? 0 : gVar.hashCode());
        }

        public String toString() {
            return "HLSStart(meetingURLVariants=" + this.f6498b + ", hmsHlsRecordingConfig=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class f extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("variants")
        private final List<live.hms.video.sdk.models.d> f6499b;

        public f(List<live.hms.video.sdk.models.d> list) {
            super(null);
            this.f6499b = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof f) && kotlin.u.d.l.a(this.f6499b, ((f) obj).f6499b);
        }

        public int hashCode() {
            List<live.hms.video.sdk.models.d> list = this.f6499b;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        public String toString() {
            return "HLSStop(meetingURLVariants=" + this.f6499b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class g extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("name")
        private final String f6500b;

        @SerializedName(Labels.Device.DATA)
        private final String c;

        @SerializedName("offer")
        private final HMSSessionDescription d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("disableVidAutoSub")
        private final boolean f6501e;

        @SerializedName("server_sub_degrade")
        private final boolean f;

        public /* synthetic */ g(String str, String str2, HMSSessionDescription hMSSessionDescription, boolean z, boolean z2, int i, kotlin.u.d.g gVar) {
            this(str, str2, hMSSessionDescription, (i & 8) != 0 ? true : z, (i & 16) != 0 ? false : z2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return kotlin.u.d.l.a(this.f6500b, gVar.f6500b) && kotlin.u.d.l.a(this.c, gVar.c) && kotlin.u.d.l.a(this.d, gVar.d) && this.f6501e == gVar.f6501e && this.f == gVar.f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r0v9, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v7 */
        /* JADX WARN: Type inference failed for: r1v8 */
        /* JADX WARN: Type inference failed for: r2v0 */
        /* JADX WARN: Type inference failed for: r2v1, types: [int] */
        /* JADX WARN: Type inference failed for: r2v2 */
        public int hashCode() {
            int iHashCode = ((((this.f6500b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
            boolean z = this.f6501e;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            int i = (iHashCode + r1) * 31;
            boolean z2 = this.f;
            return i + (z2 ? 1 : z2);
        }

        public String toString() {
            return "Join(name=" + this.f6500b + ", data=" + this.c + ", offer=" + this.d + ", disableVideoAutoSubscribe=" + this.f6501e + ", serverSideSubscribeDegradation=" + this.f + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(String str, String str2, HMSSessionDescription hMSSessionDescription, boolean z, boolean z2) {
            super(null);
            kotlin.u.d.l.e(str, "name");
            kotlin.u.d.l.e(str2, Labels.Device.DATA);
            kotlin.u.d.l.e(hMSSessionDescription, "offer");
            this.f6500b = str;
            this.c = str2;
            this.d = hMSSessionDescription;
            this.f6501e = z;
            this.f = z2;
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class h extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(Constants.VERSION)
        private final String f6502b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(String str) {
            super(null);
            kotlin.u.d.l.e(str, Constants.VERSION);
            this.f6502b = str;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof h) && kotlin.u.d.l.a(this.f6502b, ((h) obj).f6502b);
        }

        public int hashCode() {
            return this.f6502b.hashCode();
        }

        public String toString() {
            return "Leave(version=" + this.f6502b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class i extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("type")
        private final HMSSessionDescription.Type f6503b;

        @SerializedName("sdp")
        private final String c;

        public final HMSSessionDescription a() {
            return new HMSSessionDescription(this.f6503b, this.c);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return this.f6503b == iVar.f6503b && kotlin.u.d.l.a(this.c, iVar.c);
        }

        public int hashCode() {
            return (this.f6503b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "Offer(type=" + this.f6503b + ", description=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class j extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("code")
        private final int f6504b;

        @SerializedName("message")
        private final String c;

        public final int a() {
            return this.f6504b;
        }

        public final String b() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return this.f6504b == jVar.f6504b && kotlin.u.d.l.a(this.c, jVar.c);
        }

        public int hashCode() {
            return (this.f6504b * 31) + this.c.hashCode();
        }

        public String toString() {
            return "OnError(code=" + this.f6504b + ", message=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class k extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("name")
        private final String f6505b;

        @SerializedName(Labels.Device.DATA)
        private final String c;

        @SerializedName(Constants.VERSION)
        private final String d;

        public /* synthetic */ k(String str, String str2, String str3, int i, kotlin.u.d.g gVar) {
            this(str, str2, (i & 4) != 0 ? "1.0" : str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof k)) {
                return false;
            }
            k kVar = (k) obj;
            return kotlin.u.d.l.a(this.f6505b, kVar.f6505b) && kotlin.u.d.l.a(this.c, kVar.c) && kotlin.u.d.l.a(this.d, kVar.d);
        }

        public int hashCode() {
            String str = this.f6505b;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.c;
            return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "PeerMetadataUpdate(name=" + ((Object) this.f6505b) + ", data=" + ((Object) this.c) + ", version=" + this.d + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(String str, String str2, String str3) {
            super(null);
            kotlin.u.d.l.e(str3, Constants.VERSION);
            this.f6505b = str;
            this.c = str2;
            this.d = str3;
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class l extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("requested_for")
        private final String f6506b;

        @SerializedName("reason")
        private final String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(String str, String str2) {
            super(null);
            kotlin.u.d.l.e(str, "requestedByPeerId");
            kotlin.u.d.l.e(str2, "reason");
            this.f6506b = str;
            this.c = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return kotlin.u.d.l.a(this.f6506b, lVar.f6506b) && kotlin.u.d.l.a(this.c, lVar.c);
        }

        public int hashCode() {
            return (this.f6506b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "RemovePeerRequest(requestedByPeerId=" + this.f6506b + ", reason=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class m extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("token")
        private final String f6507b;

        @SerializedName("role")
        private final String c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(String str, String str2) {
            super(null);
            kotlin.u.d.l.e(str, "token");
            kotlin.u.d.l.e(str2, "roleName");
            this.f6507b = str;
            this.c = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return kotlin.u.d.l.a(this.f6507b, mVar.f6507b) && kotlin.u.d.l.a(this.c, mVar.c);
        }

        public int hashCode() {
            return (this.f6507b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "RoleChangeAccept(token=" + this.f6507b + ", roleName=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class n extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("requested_for")
        private final String f6508b;

        @SerializedName("force")
        private final boolean c;

        @SerializedName("role")
        private final String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, boolean z, String str2) {
            super(null);
            kotlin.u.d.l.e(str, "requested_for");
            kotlin.u.d.l.e(str2, "roleName");
            this.f6508b = str;
            this.c = z;
            this.d = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return kotlin.u.d.l.a(this.f6508b, nVar.f6508b) && this.c == nVar.c && kotlin.u.d.l.a(this.d, nVar.d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int iHashCode = this.f6508b.hashCode() * 31;
            boolean z = this.c;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return ((iHashCode + r1) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "RoleChangeRequest(requested_for=" + this.f6508b + ", force=" + this.c + ", roleName=" + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class o extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("meeting_url")
        private final String f6509b;

        @SerializedName("rtmp_urls")
        private final List<String> c;

        @SerializedName("record")
        private final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("resolution")
        private final live.hms.video.media.settings.d f6510e;

        @SerializedName(Constants.VERSION)
        private final String f;

        public /* synthetic */ o(String str, List list, boolean z, live.hms.video.media.settings.d dVar, String str2, int i, kotlin.u.d.g gVar) {
            this(str, list, z, (i & 8) != 0 ? null : dVar, (i & 16) != 0 ? "1.0" : str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return kotlin.u.d.l.a(this.f6509b, oVar.f6509b) && kotlin.u.d.l.a(this.c, oVar.c) && this.d == oVar.d && kotlin.u.d.l.a(this.f6510e, oVar.f6510e) && kotlin.u.d.l.a(this.f, oVar.f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        public int hashCode() {
            int iHashCode = ((this.f6509b.hashCode() * 31) + this.c.hashCode()) * 31;
            boolean z = this.d;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            int i = (iHashCode + r1) * 31;
            live.hms.video.media.settings.d dVar = this.f6510e;
            return ((i + (dVar == null ? 0 : dVar.hashCode())) * 31) + this.f.hashCode();
        }

        public String toString() {
            return "RtmpStart(meetingUrl=" + this.f6509b + ", rtmpUrls=" + this.c + ", record=" + this.d + ", resolution=" + this.f6510e + ", version=" + this.f + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, List<String> list, boolean z, live.hms.video.media.settings.d dVar, String str2) {
            super(null);
            kotlin.u.d.l.e(str, "meetingUrl");
            kotlin.u.d.l.e(list, "rtmpUrls");
            kotlin.u.d.l.e(str2, Constants.VERSION);
            this.f6509b = str;
            this.c = list;
            this.d = z;
            this.f6510e = dVar;
            this.f = str2;
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class p extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(Constants.VERSION)
        private final String f6511b;

        /* JADX WARN: Multi-variable type inference failed */
        public p() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public /* synthetic */ p(String str, int i, kotlin.u.d.g gVar) {
            this((i & 1) != 0 ? "1.0" : str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof p) && kotlin.u.d.l.a(this.f6511b, ((p) obj).f6511b);
        }

        public int hashCode() {
            return this.f6511b.hashCode();
        }

        public String toString() {
            return "RtmpStop(version=" + this.f6511b + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public p(String str) {
            super(null);
            kotlin.u.d.l.e(str, Constants.VERSION);
            this.f6511b = str;
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class q extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("info")
        private final live.hms.video.sdk.models.k.a f6512b;

        @SerializedName("peer_id")
        private final String c;

        @SerializedName("roles")
        private final List<String> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(live.hms.video.sdk.models.k.a aVar, String str, List<String> list) {
            super(null);
            kotlin.u.d.l.e(aVar, "info");
            kotlin.u.d.l.e(list, "roleNames");
            this.f6512b = aVar;
            this.c = str;
            this.d = list;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof q)) {
                return false;
            }
            q qVar = (q) obj;
            return kotlin.u.d.l.a(this.f6512b, qVar.f6512b) && kotlin.u.d.l.a(this.c, qVar.c) && kotlin.u.d.l.a(this.d, qVar.d);
        }

        public int hashCode() {
            int iHashCode = this.f6512b.hashCode() * 31;
            String str = this.c;
            return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "SendBroadcast(info=" + this.f6512b + ", peerId=" + ((Object) this.c) + ", roleNames=" + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class r extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("desc")
        private final HMSSessionDescription f6513b;

        @SerializedName("tracks")
        private final HashMap<String, live.hms.video.sdk.models.k.z> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(HMSSessionDescription hMSSessionDescription, HashMap<String, live.hms.video.sdk.models.k.z> map) {
            super(null);
            kotlin.u.d.l.e(hMSSessionDescription, "description");
            kotlin.u.d.l.e(map, "tracks");
            this.f6513b = hMSSessionDescription;
            this.c = map;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof r)) {
                return false;
            }
            r rVar = (r) obj;
            return kotlin.u.d.l.a(this.f6513b, rVar.f6513b) && kotlin.u.d.l.a(this.c, rVar.c);
        }

        public int hashCode() {
            return (this.f6513b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "SendOffer(description=" + this.f6513b + ", tracks=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class s extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("tracks")
        private final HashMap<String, live.hms.video.sdk.models.k.z> f6514b;

        @SerializedName(Constants.VERSION)
        private final String c;

        public /* synthetic */ s(HashMap map, String str, int i, kotlin.u.d.g gVar) {
            this(map, (i & 2) != 0 ? "1.0" : str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof s)) {
                return false;
            }
            s sVar = (s) obj;
            return kotlin.u.d.l.a(this.f6514b, sVar.f6514b) && kotlin.u.d.l.a(this.c, sVar.c);
        }

        public int hashCode() {
            return (this.f6514b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "TrackUpdate(tracks=" + this.f6514b + ", version=" + this.c + ')';
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public s(HashMap<String, live.hms.video.sdk.models.k.z> map, String str) {
            super(null);
            kotlin.u.d.l.e(map, "tracks");
            kotlin.u.d.l.e(str, Constants.VERSION);
            this.f6514b = map;
            this.c = str;
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class t extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("requested_for")
        private final String f6515b;

        @SerializedName("roles")
        private final List<String> c;

        @SerializedName("type")
        private final HMSTrackType d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("source")
        private final String f6516e;

        @SerializedName("value")
        private final boolean f;

        public t(String str, List<String> list, HMSTrackType hMSTrackType, String str2, boolean z) {
            super(null);
            this.f6515b = str;
            this.c = list;
            this.d = hMSTrackType;
            this.f6516e = str2;
            this.f = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof t)) {
                return false;
            }
            t tVar = (t) obj;
            return kotlin.u.d.l.a(this.f6515b, tVar.f6515b) && kotlin.u.d.l.a(this.c, tVar.c) && this.d == tVar.d && kotlin.u.d.l.a(this.f6516e, tVar.f6516e) && this.f == tVar.f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public int hashCode() {
            String str = this.f6515b;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.c;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            HMSTrackType hMSTrackType = this.d;
            int iHashCode3 = (iHashCode2 + (hMSTrackType == null ? 0 : hMSTrackType.hashCode())) * 31;
            String str2 = this.f6516e;
            int iHashCode4 = (iHashCode3 + (str2 != null ? str2.hashCode() : 0)) * 31;
            boolean z = this.f;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode4 + r1;
        }

        public String toString() {
            return "TrackUpdateAllRequest(requestedForPeerId=" + ((Object) this.f6515b) + ", roles=" + this.c + ", type=" + this.d + ", source=" + ((Object) this.f6516e) + ", mute=" + this.f + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class u extends a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("requested_for")
        private final String f6517b;

        @SerializedName("track_id")
        private final String c;

        @SerializedName("stream_id")
        private final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("mute")
        private final boolean f6518e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public u(String str, String str2, String str3, boolean z) {
            super(null);
            kotlin.u.d.l.e(str, "peerId");
            kotlin.u.d.l.e(str2, "trackId");
            kotlin.u.d.l.e(str3, "streamId");
            this.f6517b = str;
            this.c = str2;
            this.d = str3;
            this.f6518e = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof u)) {
                return false;
            }
            u uVar = (u) obj;
            return kotlin.u.d.l.a(this.f6517b, uVar.f6517b) && kotlin.u.d.l.a(this.c, uVar.c) && kotlin.u.d.l.a(this.d, uVar.d) && this.f6518e == uVar.f6518e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            int iHashCode = ((((this.f6517b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
            boolean z = this.f6518e;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "TrackUpdateRequest(peerId=" + this.f6517b + ", trackId=" + this.c + ", streamId=" + this.d + ", mute=" + this.f6518e + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class v extends a {
        public static final C0395a d = new C0395a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("target")
        private final int f6519b;

        @SerializedName("candidate")
        private final live.hms.video.connection.models.b c;

        /* JADX INFO: renamed from: live.hms.video.signal.d.c.a$v$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HMSParams.kt */
        public static final class C0395a {
            private C0395a() {
            }

            public /* synthetic */ C0395a(kotlin.u.d.g gVar) {
                this();
            }

            public final v a(live.hms.video.connection.models.c cVar) {
                kotlin.u.d.l.e(cVar, "src");
                return new v(cVar.b().getValue(), cVar.a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public v(int i, live.hms.video.connection.models.b bVar) {
            super(null);
            kotlin.u.d.l.e(bVar, "candidate");
            this.f6519b = i;
            this.c = bVar;
        }

        public final live.hms.video.connection.models.c a() {
            return new live.hms.video.connection.models.c(this.c, HMSConnectionRole.Companion.a(this.f6519b));
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof v)) {
                return false;
            }
            v vVar = (v) obj;
            return this.f6519b == vVar.f6519b && kotlin.u.d.l.a(this.c, vVar.c);
        }

        public int hashCode() {
            return (this.f6519b * 31) + this.c.hashCode();
        }

        public String toString() {
            return "Trickle(target=" + this.f6519b + ", candidate=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSParams.kt */
    public static final class w extends a {
        public w() {
            super(null);
        }
    }

    private a() {
    }

    public /* synthetic */ a(kotlin.u.d.g gVar) {
        this();
    }
}

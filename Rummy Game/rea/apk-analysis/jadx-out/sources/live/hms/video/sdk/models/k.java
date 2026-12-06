package live.hms.video.sdk.models;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.lang.reflect.GenericDeclaration;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: HMSNotifications.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k {
    public static final d a = new d(null);

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class a {

        @SerializedName("message")
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("type")
        private final String f6397b;

        public a(String str, String str2) {
            kotlin.u.d.l.e(str, "message");
            kotlin.u.d.l.e(str2, "type");
            this.a = str;
            this.f6397b = str2;
        }

        public final String a() {
            return this.a;
        }

        public final String b() {
            return this.f6397b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.u.d.l.a(this.a, aVar.a) && kotlin.u.d.l.a(this.f6397b, aVar.f6397b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.f6397b.hashCode();
        }

        public String toString() {
            return "BroadcastInfo(message=" + this.a + ", type=" + this.f6397b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class a0 extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("tracks")
        private final HashMap<String, z> f6398b;

        @SerializedName("peer")
        private final b0 c;

        public final b0 a() {
            return this.c;
        }

        public final z[] b() {
            Collection<z> collectionValues = this.f6398b.values();
            kotlin.u.d.l.d(collectionValues, "tracksMap.values");
            Object[] array = collectionValues.toArray(new z[0]);
            if (array != null) {
                return (z[]) array;
            }
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a0)) {
                return false;
            }
            a0 a0Var = (a0) obj;
            return kotlin.u.d.l.a(this.f6398b, a0Var.f6398b) && kotlin.u.d.l.a(this.c, a0Var.c);
        }

        public int hashCode() {
            return (this.f6398b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "TrackMetadata(tracksMap=" + this.f6398b + ", peer=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class b extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("peer_id")
        private final String f6399b;

        @SerializedName("info")
        private final m c;

        public final String a() {
            return this.f6399b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.u.d.l.a(this.f6399b, bVar.f6399b) && kotlin.u.d.l.a(this.c, bVar.c);
        }

        public int hashCode() {
            return (this.f6399b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "BroadcastPeer(peerId=" + this.f6399b + ", info=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class b0 extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("peer_id")
        private final String f6400b;

        @SerializedName("info")
        private final m c;

        public final String a() {
            return this.f6400b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b0)) {
                return false;
            }
            b0 b0Var = (b0) obj;
            return kotlin.u.d.l.a(this.f6400b, b0Var.f6400b) && kotlin.u.d.l.a(this.c, b0Var.c);
        }

        public int hashCode() {
            return (this.f6400b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "TrackMetadataPeer(peerId=" + this.f6400b + ", info=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class c extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("requested_by")
        private final String f6401b;

        @SerializedName("roles")
        private final List<String> c;

        @SerializedName("type")
        private final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("source")
        private final String f6402e;

        @SerializedName("value")
        private final boolean f;

        public final boolean a() {
            return this.f;
        }

        public final String b() {
            return this.f6401b;
        }

        public final String c() {
            return this.f6402e;
        }

        public final String d() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.u.d.l.a(this.f6401b, cVar.f6401b) && kotlin.u.d.l.a(this.c, cVar.c) && kotlin.u.d.l.a(this.d, cVar.d) && kotlin.u.d.l.a(this.f6402e, cVar.f6402e) && this.f == cVar.f;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public int hashCode() {
            String str = this.f6401b;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            List<String> list = this.c;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.d;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.f6402e;
            int iHashCode4 = (iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31;
            boolean z = this.f;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode4 + r1;
        }

        public String toString() {
            return "ChangeTrackMuteRequest(peerId=" + ((Object) this.f6401b) + ", roles=" + this.c + ", type=" + ((Object) this.d) + ", source=" + ((Object) this.f6402e) + ", mute=" + this.f + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class c0 extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("requested_by")
        private final String f6403b;

        @SerializedName("track_id")
        private final String c;

        @SerializedName("stream_id")
        private final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("mute")
        private final boolean f6404e;

        public final String a() {
            return this.f6403b;
        }

        public final String b() {
            return this.c;
        }

        public final boolean c() {
            return this.f6404e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c0)) {
                return false;
            }
            c0 c0Var = (c0) obj;
            return kotlin.u.d.l.a(this.f6403b, c0Var.f6403b) && kotlin.u.d.l.a(this.c, c0Var.c) && kotlin.u.d.l.a(this.d, c0Var.d) && this.f6404e == c0Var.f6404e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            String str = this.f6403b;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
            boolean z = this.f6404e;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode + r1;
        }

        public String toString() {
            return "TrackUpdateRequest(peerId=" + ((Object) this.f6403b) + ", trackid=" + this.c + ", streamId=" + this.d + ", isMute=" + this.f6404e + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class d {
        private d() {
        }

        public /* synthetic */ d(kotlin.u.d.g gVar) {
            this();
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:52:0x00bb  */
        /* JADX WARN: Code duplicated, block: B:56:0x00c8  */
        /* JADX WARN: Code duplicated, block: B:89:0x012b  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        public final k a(String str, JsonObject jsonObject) {
            GenericDeclaration genericDeclaration = a0.class;
            kotlin.u.d.l.e(str, "method");
            kotlin.u.d.l.e(jsonObject, "params");
            switch (str.hashCode()) {
                case -2075759176:
                    if (!str.equals("on-connection-quality-update")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = q.class;
                    }
                    break;
                case -2028682565:
                    if (!str.equals("on-role-change-request")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = j.class;
                    }
                    break;
                case -1879189336:
                    if (!str.equals("on-rtmp-start")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = v.a.class;
                    }
                    break;
                case -1584639236:
                    if (!str.equals("on-rtmp-stop")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = v.b.class;
                    }
                    break;
                case -1418197835:
                    if (!str.equals("on-track-layer-update")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = C0390k.class;
                    }
                    break;
                case -1090158521:
                    if (!str.equals("on-peer-join")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = n.class;
                    }
                    break;
                case -1076391952:
                    if (!str.equals("on-change-track-mute-state-request")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = c.class;
                    }
                    break;
                case -524923309:
                    if (!str.equals("on-broadcast")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = i.class;
                    }
                    break;
                case -498576562:
                    if (!str.equals("on-hls-stop")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = e.class;
                    }
                    break;
                case -161543905:
                    if (!str.equals("room-state")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = p.class;
                    }
                    break;
                case 293015824:
                    if (!str.equals("on-record-stop")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = t.b.class;
                    }
                    break;
                case 493542676:
                    if (!str.equals("on-record-start")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = t.a.class;
                    }
                    break;
                case 566366010:
                    if (!str.equals("on-peer-leave")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = o.class;
                    }
                    break;
                case 645367974:
                    if (!str.equals("on-peer-update")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = l.class;
                    }
                    break;
                case 649040057:
                    if (!str.equals("on-track-update")) {
                        genericDeclaration = d0.class;
                    }
                    break;
                case 796368251:
                    if (!str.equals("on-track-update-request")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = c0.class;
                    }
                    break;
                case 861088571:
                    if (!str.equals("active-speakers")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = x.class;
                    }
                    break;
                case 1001146685:
                    if (!str.equals("on-policy-change")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = s.class;
                    }
                    break;
                case 1571293948:
                    if (!str.equals("on-peer-leave-request")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = r.class;
                    }
                    break;
                case 1723982486:
                    if (!str.equals("on-hls-start")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = e.class;
                    }
                    break;
                case 1822598833:
                    if (!str.equals("on-track-add")) {
                        genericDeclaration = d0.class;
                    }
                    break;
                case 2110909993:
                    if (!str.equals("peer-list")) {
                        genericDeclaration = d0.class;
                    } else {
                        genericDeclaration = p.class;
                    }
                    break;
                default:
                    genericDeclaration = d0.class;
                    break;
            }
            Object objFromJson = live.hms.video.utils.h.a.a().fromJson((JsonElement) jsonObject, (Class<Object>) genericDeclaration);
            kotlin.u.d.l.d(objFromJson, "GsonUtils.gson.fromJson(params, cls)");
            return (k) objFromJson;
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class d0 extends k {
        public d0() {
            super(null);
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class e extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("variants")
        private ArrayList<live.hms.video.sdk.models.f> f6405b;

        @SerializedName("hls_recording")
        private final g c;

        @SerializedName("error")
        private final w d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f6406e;

        public final g a() {
            return this.c;
        }

        public final boolean b() {
            return this.f6406e;
        }

        public final ArrayList<live.hms.video.sdk.models.f> c() {
            return this.f6405b;
        }

        public final void d(boolean z) {
            this.f6406e = z;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return kotlin.u.d.l.a(this.f6405b, eVar.f6405b) && kotlin.u.d.l.a(this.c, eVar.c) && kotlin.u.d.l.a(this.d, eVar.d) && this.f6406e == eVar.f6406e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [int] */
        /* JADX WARN: Type inference failed for: r1v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public int hashCode() {
            ArrayList<live.hms.video.sdk.models.f> arrayList = this.f6405b;
            int iHashCode = (arrayList == null ? 0 : arrayList.hashCode()) * 31;
            g gVar = this.c;
            int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
            w wVar = this.d;
            int iHashCode3 = (iHashCode2 + (wVar != null ? wVar.hashCode() : 0)) * 31;
            boolean z = this.f6406e;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode3 + r1;
        }

        public String toString() {
            return "HLSStateChangeNotification(variants=" + this.f6405b + ", hlsStartRecording=" + this.c + ", serverError=" + this.d + ", started=" + this.f6406e + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class f {

        @SerializedName("enabled")
        private final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("variants")
        private final ArrayList<live.hms.video.sdk.models.f> f6407b;

        public final boolean a() {
            return this.a;
        }

        public final ArrayList<live.hms.video.sdk.models.f> b() {
            return this.f6407b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.a == fVar.a && kotlin.u.d.l.a(this.f6407b, fVar.f6407b);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        public int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return (r0 * 31) + this.f6407b.hashCode();
        }

        public String toString() {
            return "Hls(enabled=" + this.a + ", variants=" + this.f6407b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class g {

        @SerializedName("hls_vod")
        private final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("single_file_per_layer")
        private final boolean f6408b;

        public final boolean a() {
            return this.f6408b;
        }

        public final boolean b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof g)) {
                return false;
            }
            g gVar = (g) obj;
            return this.a == gVar.a && this.f6408b == gVar.f6408b;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r0v4 */
        /* JADX WARN: Type inference failed for: r0v5 */
        /* JADX WARN: Type inference failed for: r1v0 */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v2 */
        public int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            boolean z2 = this.f6408b;
            return i + (z2 ? 1 : z2);
        }

        public String toString() {
            return "HlsStartRecording(vod=" + this.a + ", singleFilePerLayer=" + this.f6408b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class h {

        @SerializedName("room_id")
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("session_id")
        private final String f6409b;

        @SerializedName("name")
        private final String c;

        @SerializedName("started_at")
        private final long d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("recording")
        private final live.hms.video.e.v.a.c f6410e;

        @SerializedName("streaming")
        private final y f;

        @SerializedName("peer_count")
        private int g;

        public final String a() {
            return this.c;
        }

        public final int b() {
            return this.g;
        }

        public final live.hms.video.e.v.a.c c() {
            return this.f6410e;
        }

        public final String d() {
            return this.a;
        }

        public final String e() {
            return this.f6409b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return kotlin.u.d.l.a(this.a, hVar.a) && kotlin.u.d.l.a(this.f6409b, hVar.f6409b) && kotlin.u.d.l.a(this.c, hVar.c) && this.d == hVar.d && kotlin.u.d.l.a(this.f6410e, hVar.f6410e) && kotlin.u.d.l.a(this.f, hVar.f) && this.g == hVar.g;
        }

        public final long f() {
            return this.d;
        }

        public final y g() {
            return this.f;
        }

        public final void h(int i) {
            this.g = i;
        }

        public int hashCode() {
            int iHashCode = ((((((this.a.hashCode() * 31) + this.f6409b.hashCode()) * 31) + this.c.hashCode()) * 31) + defpackage.d.a(this.d)) * 31;
            live.hms.video.e.v.a.c cVar = this.f6410e;
            int iHashCode2 = (iHashCode + (cVar == null ? 0 : cVar.hashCode())) * 31;
            y yVar = this.f;
            return ((iHashCode2 + (yVar != null ? yVar.hashCode() : 0)) * 31) + this.g;
        }

        public String toString() {
            return "InitialRoom(roomId=" + this.a + ", sessionId=" + this.f6409b + ", name=" + this.c + ", startedAt=" + this.d + ", recording=" + this.f6410e + ", streaming=" + this.f + ", peerCount=" + this.g + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class i extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("peer")
        private final b f6411b;

        @SerializedName("private")
        private final boolean c;

        @SerializedName("roles")
        private final ArrayList<String> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName(PaymentConstants.TIMESTAMP)
        private final long f6412e;

        @SerializedName("info")
        private final a f;

        public final a a() {
            return this.f;
        }

        public final b b() {
            return this.f6411b;
        }

        public final boolean c() {
            return this.c;
        }

        public final ArrayList<String> d() {
            return this.d;
        }

        public final long e() {
            return this.f6412e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof i)) {
                return false;
            }
            i iVar = (i) obj;
            return kotlin.u.d.l.a(this.f6411b, iVar.f6411b) && this.c == iVar.c && kotlin.u.d.l.a(this.d, iVar.d) && this.f6412e == iVar.f6412e && kotlin.u.d.l.a(this.f, iVar.f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v10 */
        /* JADX WARN: Type inference failed for: r1v11 */
        public int hashCode() {
            int iHashCode = this.f6411b.hashCode() * 31;
            boolean z = this.c;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            int i = (iHashCode + r1) * 31;
            ArrayList<String> arrayList = this.d;
            return ((((i + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + defpackage.d.a(this.f6412e)) * 31) + this.f.hashCode();
        }

        public String toString() {
            return "OnBroadcast(peer=" + this.f6411b + ", private=" + this.c + ", roleNames=" + this.d + ", timestamp=" + this.f6412e + ", info=" + this.f + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class j extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("requested_by")
        private final String f6413b;

        @SerializedName("role")
        private final String c;

        @SerializedName("token")
        private final String d;

        public final String a() {
            return this.f6413b;
        }

        public final String b() {
            return this.c;
        }

        public final String c() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof j)) {
                return false;
            }
            j jVar = (j) obj;
            return kotlin.u.d.l.a(this.f6413b, jVar.f6413b) && kotlin.u.d.l.a(this.c, jVar.c) && kotlin.u.d.l.a(this.d, jVar.d);
        }

        public int hashCode() {
            String str = this.f6413b;
            return ((((str == null ? 0 : str.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "OnRoleChangeRequest(requested_by=" + ((Object) this.f6413b) + ", roleName=" + this.c + ", token=" + this.d + ')';
        }
    }

    /* JADX INFO: renamed from: live.hms.video.sdk.models.k$k, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class C0390k extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("tracks")
        private final Map<String, live.hms.video.sdk.models.y> f6414b;

        public final Map<String, live.hms.video.sdk.models.y> a() {
            return this.f6414b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof C0390k) && kotlin.u.d.l.a(this.f6414b, ((C0390k) obj).f6414b);
        }

        public int hashCode() {
            Map<String, live.hms.video.sdk.models.y> map = this.f6414b;
            if (map == null) {
                return 0;
            }
            return map.hashCode();
        }

        public String toString() {
            return "OnTrackLayerUpdate(tracks=" + this.f6414b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class l extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("peer_id")
        private final String f6415b;

        @SerializedName("role")
        private final String c;

        @SerializedName("info")
        private final m d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("tracks")
        private final HashMap<String, z> f6416e;

        @SerializedName("downlink_score")
        private final Integer f;

        public final boolean a(String str) {
            kotlin.u.d.l.e(str, "trackId");
            HashMap<String, z> map = this.f6416e;
            if (map == null) {
                return false;
            }
            return map.containsKey(str);
        }

        public final Integer b() {
            return this.f;
        }

        public final m c() {
            return this.d;
        }

        public final String d() {
            return this.f6415b;
        }

        public final String e() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof l)) {
                return false;
            }
            l lVar = (l) obj;
            return kotlin.u.d.l.a(this.f6415b, lVar.f6415b) && kotlin.u.d.l.a(this.c, lVar.c) && kotlin.u.d.l.a(this.d, lVar.d) && kotlin.u.d.l.a(this.f6416e, lVar.f6416e) && kotlin.u.d.l.a(this.f, lVar.f);
        }

        public final z[] f() {
            Collection<z> collectionValues;
            HashMap<String, z> map = this.f6416e;
            z[] zVarArr = null;
            if (map != null && (collectionValues = map.values()) != null) {
                Object[] array = collectionValues.toArray(new z[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                zVarArr = (z[]) array;
            }
            return zVarArr == null ? new z[0] : zVarArr;
        }

        public final n g() {
            return new n(this.f6415b, this.c, this.d);
        }

        public int hashCode() {
            int iHashCode = ((((this.f6415b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31;
            HashMap<String, z> map = this.f6416e;
            int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
            Integer num = this.f;
            return iHashCode2 + (num != null ? num.hashCode() : 0);
        }

        public String toString() {
            return "Peer(peerId=" + this.f6415b + ", role=" + this.c + ", info=" + this.d + ", tracksMap=" + this.f6416e + ", downlinkScore=" + this.f + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class m {

        @SerializedName("name")
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(Labels.Device.DATA)
        private final String f6417b;

        @SerializedName("user_id")
        private final String c;

        public m(String str, String str2, String str3) {
            kotlin.u.d.l.e(str, "userName");
            this.a = str;
            this.f6417b = str2;
            this.c = str3;
        }

        public final String a() {
            return this.c;
        }

        public final String b() {
            return this.f6417b;
        }

        public final String c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof m)) {
                return false;
            }
            m mVar = (m) obj;
            return kotlin.u.d.l.a(this.a, mVar.a) && kotlin.u.d.l.a(this.f6417b, mVar.f6417b) && kotlin.u.d.l.a(this.c, mVar.c);
        }

        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            String str = this.f6417b;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.c;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            return "PeerInfo(userName=" + this.a + ", metadata=" + ((Object) this.f6417b) + ", customerUserId=" + ((Object) this.c) + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class n extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("peer_id")
        private final String f6418b;

        @SerializedName("role")
        private final String c;

        @SerializedName("info")
        private final m d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public n(String str, String str2, m mVar) {
            super(null);
            kotlin.u.d.l.e(str, "peerId");
            kotlin.u.d.l.e(str2, "role");
            kotlin.u.d.l.e(mVar, "info");
            this.f6418b = str;
            this.c = str2;
            this.d = mVar;
        }

        public final m a() {
            return this.d;
        }

        public final String b() {
            return this.f6418b;
        }

        public final String c() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof n)) {
                return false;
            }
            n nVar = (n) obj;
            return kotlin.u.d.l.a(this.f6418b, nVar.f6418b) && kotlin.u.d.l.a(this.c, nVar.c) && kotlin.u.d.l.a(this.d, nVar.d);
        }

        public int hashCode() {
            return (((this.f6418b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "PeerJoin(peerId=" + this.f6418b + ", role=" + this.c + ", info=" + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class o extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("peer_id")
        private final String f6419b;

        @SerializedName("role")
        private final String c;

        @SerializedName("info")
        private final m d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public o(String str, String str2, m mVar) {
            super(null);
            kotlin.u.d.l.e(str, "peerId");
            kotlin.u.d.l.e(str2, "role");
            kotlin.u.d.l.e(mVar, "info");
            this.f6419b = str;
            this.c = str2;
            this.d = mVar;
        }

        public final String a() {
            return this.f6419b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof o)) {
                return false;
            }
            o oVar = (o) obj;
            return kotlin.u.d.l.a(this.f6419b, oVar.f6419b) && kotlin.u.d.l.a(this.c, oVar.c) && kotlin.u.d.l.a(this.d, oVar.d);
        }

        public int hashCode() {
            return (((this.f6419b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "PeerLeave(peerId=" + this.f6419b + ", role=" + this.c + ", info=" + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class p extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName(PaymentConstants.TIMESTAMP)
        private final int f6420b;

        @SerializedName("peer_count")
        private final int c;

        @SerializedName("peers")
        private final HashMap<String, l> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("room")
        private final h f6421e;

        public final int a() {
            return this.c;
        }

        public final l[] b() {
            Collection<l> collectionValues;
            HashMap<String, l> map = this.d;
            l[] lVarArr = null;
            if (map != null && (collectionValues = map.values()) != null) {
                Object[] array = collectionValues.toArray(new l[0]);
                if (array == null) {
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                }
                lVarArr = (l[]) array;
            }
            return lVarArr == null ? new l[0] : lVarArr;
        }

        public final HashMap<String, l> c() {
            return this.d;
        }

        public final h d() {
            return this.f6421e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof p)) {
                return false;
            }
            p pVar = (p) obj;
            return this.f6420b == pVar.f6420b && this.c == pVar.c && kotlin.u.d.l.a(this.d, pVar.d) && kotlin.u.d.l.a(this.f6421e, pVar.f6421e);
        }

        public int hashCode() {
            int i = ((this.f6420b * 31) + this.c) * 31;
            HashMap<String, l> map = this.d;
            int iHashCode = (i + (map == null ? 0 : map.hashCode())) * 31;
            h hVar = this.f6421e;
            return iHashCode + (hVar != null ? hVar.hashCode() : 0);
        }

        public String toString() {
            return "PeerList(timestamp=" + this.f6420b + ", peerCount=" + this.c + ", peersMap=" + this.d + ", room=" + this.f6421e + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class q extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("peers")
        private final List<l> f6422b;

        public final List<l> a() {
            return this.f6422b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof q) && kotlin.u.d.l.a(this.f6422b, ((q) obj).f6422b);
        }

        public int hashCode() {
            return this.f6422b.hashCode();
        }

        public String toString() {
            return "PeerNetworkInfoList(peerNetworkInfoList=" + this.f6422b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class r extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("reason")
        private final String f6423b;

        @SerializedName("requested_by")
        private final String c;

        @SerializedName("timeout")
        private final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("room_end")
        private final boolean f6424e;

        public final String a() {
            return this.f6423b;
        }

        public final String b() {
            return this.c;
        }

        public final boolean c() {
            return this.f6424e;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof r)) {
                return false;
            }
            r rVar = (r) obj;
            return kotlin.u.d.l.a(this.f6423b, rVar.f6423b) && kotlin.u.d.l.a(this.c, rVar.c) && this.d == rVar.d && this.f6424e == rVar.f6424e;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v7, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v6 */
        /* JADX WARN: Type inference failed for: r1v8 */
        public int hashCode() {
            int iHashCode = this.f6423b.hashCode() * 31;
            String str = this.c;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.d) * 31;
            boolean z = this.f6424e;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode2 + r1;
        }

        public String toString() {
            return "PeerRemoved(reason=" + this.f6423b + ", requestedByPeerId=" + ((Object) this.c) + ", timeout=" + this.d + ", roomWasEnded=" + this.f6424e + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class s extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("name")
        private final String f6425b;

        @SerializedName("known_roles")
        private final HashMap<String, live.hms.video.sdk.models.z.b> c;

        public final String a() {
            return this.f6425b;
        }

        public final HashMap<String, live.hms.video.sdk.models.z.b> b() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof s)) {
                return false;
            }
            s sVar = (s) obj;
            return kotlin.u.d.l.a(this.f6425b, sVar.f6425b) && kotlin.u.d.l.a(this.c, sVar.c);
        }

        public int hashCode() {
            return (this.f6425b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "PolicyChange(roleName=" + this.f6425b + ", rolesMap=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static abstract class t extends k {

        /* JADX INFO: compiled from: HMSNotifications.kt */
        public static final class a extends t {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("type")
            private final RecordingType f6426b;

            @SerializedName("started_at")
            private final Long c;

            @SerializedName("error")
            private final w d;

            public final w a() {
                return this.d;
            }

            public final Long b() {
                return this.c;
            }

            public final RecordingType c() {
                return this.f6426b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return this.f6426b == aVar.f6426b && kotlin.u.d.l.a(this.c, aVar.c) && kotlin.u.d.l.a(this.d, aVar.d);
            }

            public int hashCode() {
                int iHashCode = this.f6426b.hashCode() * 31;
                Long l = this.c;
                int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
                w wVar = this.d;
                return iHashCode2 + (wVar != null ? wVar.hashCode() : 0);
            }

            public String toString() {
                return "Start(type=" + this.f6426b + ", startedAt=" + this.c + ", error=" + this.d + ')';
            }
        }

        /* JADX INFO: compiled from: HMSNotifications.kt */
        public static final class b extends t {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("type")
            private final RecordingType f6427b;

            @SerializedName("stopped_at")
            private final Long c;

            @SerializedName("error")
            private final w d;

            public final w a() {
                return this.d;
            }

            public final Long b() {
                return this.c;
            }

            public final RecordingType c() {
                return this.f6427b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return this.f6427b == bVar.f6427b && kotlin.u.d.l.a(this.c, bVar.c) && kotlin.u.d.l.a(this.d, bVar.d);
            }

            public int hashCode() {
                int iHashCode = this.f6427b.hashCode() * 31;
                Long l = this.c;
                int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
                w wVar = this.d;
                return iHashCode2 + (wVar != null ? wVar.hashCode() : 0);
            }

            public String toString() {
                return "Stop(type=" + this.f6427b + ", stoppedAt=" + this.c + ", error=" + this.d + ')';
            }
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class u {

        @SerializedName("enabled")
        private final boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("started_at")
        private final Long f6428b;

        @SerializedName("stopped_at")
        private final Long c;

        public final boolean a() {
            return this.a;
        }

        public final Long b() {
            return this.f6428b;
        }

        public final Long c() {
            return this.c;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof u)) {
                return false;
            }
            u uVar = (u) obj;
            return this.a == uVar.a && kotlin.u.d.l.a(this.f6428b, uVar.f6428b) && kotlin.u.d.l.a(this.c, uVar.c);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v6 */
        /* JADX WARN: Type inference failed for: r0v7 */
        public int hashCode() {
            boolean z = this.a;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            int i = r0 * 31;
            Long l = this.f6428b;
            int iHashCode = (i + (l == null ? 0 : l.hashCode())) * 31;
            Long l2 = this.c;
            return iHashCode + (l2 != null ? l2.hashCode() : 0);
        }

        public String toString() {
            return "Rtmp(enabled=" + this.a + ", startedAt=" + this.f6428b + ", stoppedAt=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static abstract class v extends k {

        /* JADX INFO: compiled from: HMSNotifications.kt */
        public static final class a extends v {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("started_at")
            private final Long f6429b;

            @SerializedName("error")
            private final w c;

            public final w a() {
                return this.c;
            }

            public final Long b() {
                return this.f6429b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof a)) {
                    return false;
                }
                a aVar = (a) obj;
                return kotlin.u.d.l.a(this.f6429b, aVar.f6429b) && kotlin.u.d.l.a(this.c, aVar.c);
            }

            public int hashCode() {
                Long l = this.f6429b;
                int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
                w wVar = this.c;
                return iHashCode + (wVar != null ? wVar.hashCode() : 0);
            }

            public String toString() {
                return "Start(startedAt=" + this.f6429b + ", error=" + this.c + ')';
            }
        }

        /* JADX INFO: compiled from: HMSNotifications.kt */
        public static final class b extends v {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            @SerializedName("stopped_at")
            private final Long f6430b;

            @SerializedName("error")
            private final w c;

            public final w a() {
                return this.c;
            }

            public final Long b() {
                return this.f6430b;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof b)) {
                    return false;
                }
                b bVar = (b) obj;
                return kotlin.u.d.l.a(this.f6430b, bVar.f6430b) && kotlin.u.d.l.a(this.c, bVar.c);
            }

            public int hashCode() {
                Long l = this.f6430b;
                int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
                w wVar = this.c;
                return iHashCode + (wVar != null ? wVar.hashCode() : 0);
            }

            public String toString() {
                return "Stop(stoppedAt=" + this.f6430b + ", error=" + this.c + ')';
            }
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class w {

        @SerializedName("code")
        private final Integer a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("message")
        private final String f6431b;

        public final HMSException a() {
            Integer num = this.a;
            int iIntValue = num == null ? 0 : num.intValue();
            String str = this.f6431b;
            String str2 = str == null ? "" : str;
            String string = ErrorFactory.Action.NONE.toString();
            String str3 = this.f6431b;
            return new HMSException(iIntValue, "Server Error", string, str2, str3 == null ? "" : str3, null, false, null, 224, null);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof w)) {
                return false;
            }
            w wVar = (w) obj;
            return kotlin.u.d.l.a(this.a, wVar.a) && kotlin.u.d.l.a(this.f6431b, wVar.f6431b);
        }

        public int hashCode() {
            Integer num = this.a;
            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
            String str = this.f6431b;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "ServerError(code=" + this.a + ", message=" + ((Object) this.f6431b) + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class x extends k {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("speaker-list")
        private final List<live.hms.video.sdk.models.u> f6432b;

        public final List<live.hms.video.sdk.models.u> a() {
            return this.f6432b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof x) && kotlin.u.d.l.a(this.f6432b, ((x) obj).f6432b);
        }

        public int hashCode() {
            return this.f6432b.hashCode();
        }

        public String toString() {
            return "SpeakerList(speakers=" + this.f6432b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class y {

        @SerializedName("rtmp")
        private final u a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("hls")
        private final f f6433b;

        public final f a() {
            return this.f6433b;
        }

        public final u b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof y)) {
                return false;
            }
            y yVar = (y) obj;
            return kotlin.u.d.l.a(this.a, yVar.a) && kotlin.u.d.l.a(this.f6433b, yVar.f6433b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.f6433b.hashCode();
        }

        public String toString() {
            return "Streaming(rtmp=" + this.a + ", hls=" + this.f6433b + ')';
        }
    }

    /* JADX INFO: compiled from: HMSNotifications.kt */
    public static final class z extends k {
        public static final a h = new a(null);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @SerializedName("mute")
        private final boolean f6434b;

        @SerializedName("type")
        private final String c;

        @SerializedName("source")
        private final String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        @SerializedName("description")
        private final String f6435e;

        @SerializedName("track_id")
        private final String f;

        @SerializedName("stream_id")
        private final String g;

        /* JADX INFO: compiled from: HMSNotifications.kt */
        public static final class a {
            private a() {
            }

            public /* synthetic */ a(kotlin.u.d.g gVar) {
                this();
            }

            public final z a(live.hms.video.media.tracks.i iVar) {
                kotlin.u.d.l.e(iVar, "track");
                boolean zH = iVar.h();
                String string = iVar.f().toString();
                Locale locale = Locale.ROOT;
                kotlin.u.d.l.d(locale, "ROOT");
                String lowerCase = string.toLowerCase(locale);
                kotlin.u.d.l.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
                return new z(zH, lowerCase, iVar.c(), iVar.a(), iVar.e(), iVar.d().a());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(boolean z, String str, String str2, String str3, String str4, String str5) {
            super(null);
            kotlin.u.d.l.e(str, "type");
            kotlin.u.d.l.e(str2, "source");
            kotlin.u.d.l.e(str3, "description");
            kotlin.u.d.l.e(str4, "trackId");
            kotlin.u.d.l.e(str5, "streamId");
            this.f6434b = z;
            this.c = str;
            this.d = str2;
            this.f6435e = str3;
            this.f = str4;
            this.g = str5;
        }

        public final String a() {
            return this.f6435e;
        }

        public final String b() {
            return this.d;
        }

        public final String c() {
            return this.f;
        }

        public final String d() {
            return this.c;
        }

        public final boolean e() {
            return this.f6434b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof z)) {
                return false;
            }
            z zVar = (z) obj;
            return this.f6434b == zVar.f6434b && kotlin.u.d.l.a(this.c, zVar.c) && kotlin.u.d.l.a(this.d, zVar.d) && kotlin.u.d.l.a(this.f6435e, zVar.f6435e) && kotlin.u.d.l.a(this.f, zVar.f) && kotlin.u.d.l.a(this.g, zVar.g);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v1, types: [int] */
        /* JADX WARN: Type inference failed for: r0v12 */
        /* JADX WARN: Type inference failed for: r0v13 */
        public int hashCode() {
            boolean z = this.f6434b;
            ?? r0 = z;
            if (z) {
                r0 = 1;
            }
            return (((((((((r0 * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f6435e.hashCode()) * 31) + this.f.hashCode()) * 31) + this.g.hashCode();
        }

        public String toString() {
            return "Track(isMute=" + this.f6434b + ", type=" + this.c + ", source=" + this.d + ", description=" + this.f6435e + ", trackId=" + this.f + ", streamId=" + this.g + ')';
        }
    }

    private k() {
    }

    public /* synthetic */ k(kotlin.u.d.g gVar) {
        this();
    }
}

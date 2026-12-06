package live.hms.video.sdk.models;

import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;

/* JADX INFO: compiled from: SDKUpdate.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class x {
    public static final b a = new b(null);

    /* JADX INFO: compiled from: SDKUpdate.kt */
    public static final class a extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final i f6450b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(i iVar) {
            super(null);
            kotlin.u.d.l.e(iVar, "message");
            this.f6450b = iVar;
        }

        public final i a() {
            return this.f6450b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof a) && kotlin.u.d.l.a(this.f6450b, ((a) obj).f6450b);
        }

        public int hashCode() {
            return this.f6450b.hashCode();
        }

        public String toString() {
            return "Broadcast(message=" + this.f6450b + ')';
        }
    }

    /* JADX INFO: compiled from: SDKUpdate.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }

        public final h a(live.hms.video.media.tracks.i iVar, live.hms.video.e.p pVar) {
            kotlin.u.d.l.e(iVar, "changedTrack");
            kotlin.u.d.l.e(pVar, "store");
            live.hms.video.sdk.models.h hVarN = pVar.n();
            if (hVarN == null) {
                return null;
            }
            return new h(iVar.h() ? HMSTrackUpdate.TRACK_MUTED : HMSTrackUpdate.TRACK_UNMUTED, iVar, hVarN);
        }
    }

    /* JADX INFO: compiled from: SDKUpdate.kt */
    public static final class c extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f6451b;
        private final l c;
        private final boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(String str, l lVar, boolean z) {
            super(null);
            kotlin.u.d.l.e(str, "reason");
            this.f6451b = str;
            this.c = lVar;
            this.d = z;
        }

        public final String a() {
            return this.f6451b;
        }

        public final l b() {
            return this.c;
        }

        public final boolean c() {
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
            return kotlin.u.d.l.a(this.f6451b, cVar.f6451b) && kotlin.u.d.l.a(this.c, cVar.c) && this.d == cVar.d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            int iHashCode = this.f6451b.hashCode() * 31;
            l lVar = this.c;
            int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
            boolean z = this.d;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode2 + r1;
        }

        public String toString() {
            return "HMSPeerRemoved(reason=" + this.f6451b + ", removedBy=" + this.c + ", roomWasEnded=" + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: SDKUpdate.kt */
    public static final class d extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l f6452b;
        private final live.hms.video.sdk.models.z.b c;
        private final String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(l lVar, live.hms.video.sdk.models.z.b bVar, String str) {
            super(null);
            kotlin.u.d.l.e(bVar, "suggestedRole");
            kotlin.u.d.l.e(str, "token");
            this.f6452b = lVar;
            this.c = bVar;
            this.d = str;
        }

        public final l a() {
            return this.f6452b;
        }

        public final live.hms.video.sdk.models.z.b b() {
            return this.c;
        }

        public final String c() {
            return this.d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof d)) {
                return false;
            }
            d dVar = (d) obj;
            return kotlin.u.d.l.a(this.f6452b, dVar.f6452b) && kotlin.u.d.l.a(this.c, dVar.c) && kotlin.u.d.l.a(this.d, dVar.d);
        }

        public int hashCode() {
            l lVar = this.f6452b;
            return ((((lVar == null ? 0 : lVar.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "HMSRoleChangeRequest(requestedBy=" + this.f6452b + ", suggestedRole=" + this.c + ", token=" + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: SDKUpdate.kt */
    public static final class e extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final live.hms.video.media.tracks.i f6453b;
        private final l c;
        private final boolean d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(live.hms.video.media.tracks.i iVar, l lVar, boolean z) {
            super(null);
            kotlin.u.d.l.e(iVar, "track");
            this.f6453b = iVar;
            this.c = lVar;
            this.d = z;
        }

        public final boolean a() {
            return this.d;
        }

        public final l b() {
            return this.c;
        }

        public final live.hms.video.media.tracks.i c() {
            return this.f6453b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof e)) {
                return false;
            }
            e eVar = (e) obj;
            return kotlin.u.d.l.a(this.f6453b, eVar.f6453b) && kotlin.u.d.l.a(this.c, eVar.c) && this.d == eVar.d;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v5, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v7 */
        public int hashCode() {
            int iHashCode = this.f6453b.hashCode() * 31;
            l lVar = this.c;
            int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
            boolean z = this.d;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return iHashCode2 + r1;
        }

        public String toString() {
            return "HMSTrackStateUpdate(track=" + this.f6453b + ", requestedBy=" + this.c + ", mute=" + this.d + ')';
        }
    }

    /* JADX INFO: compiled from: SDKUpdate.kt */
    public static final class f extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HMSPeerUpdate f6454b;
        private final l c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(HMSPeerUpdate hMSPeerUpdate, l lVar) {
            super(null);
            kotlin.u.d.l.e(hMSPeerUpdate, "type");
            kotlin.u.d.l.e(lVar, "peer");
            this.f6454b = hMSPeerUpdate;
            this.c = lVar;
        }

        public final l a() {
            return this.c;
        }

        public final HMSPeerUpdate b() {
            return this.f6454b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof f)) {
                return false;
            }
            f fVar = (f) obj;
            return this.f6454b == fVar.f6454b && kotlin.u.d.l.a(this.c, fVar.c);
        }

        public int hashCode() {
            return (this.f6454b.hashCode() * 31) + this.c.hashCode();
        }

        public String toString() {
            return "Peer(type=" + this.f6454b + ", peer=" + this.c + ')';
        }
    }

    /* JADX INFO: compiled from: SDKUpdate.kt */
    public static final class g extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HMSRoomUpdate f6455b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(HMSRoomUpdate hMSRoomUpdate) {
            super(null);
            kotlin.u.d.l.e(hMSRoomUpdate, "type");
            this.f6455b = hMSRoomUpdate;
        }

        public final HMSRoomUpdate a() {
            return this.f6455b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof g) && this.f6455b == ((g) obj).f6455b;
        }

        public int hashCode() {
            return this.f6455b.hashCode();
        }

        public String toString() {
            return "Room(type=" + this.f6455b + ')';
        }
    }

    /* JADX INFO: compiled from: SDKUpdate.kt */
    public static final class h extends x {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final HMSTrackUpdate f6456b;
        private final live.hms.video.media.tracks.i c;
        private final l d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(HMSTrackUpdate hMSTrackUpdate, live.hms.video.media.tracks.i iVar, l lVar) {
            super(null);
            kotlin.u.d.l.e(hMSTrackUpdate, "type");
            kotlin.u.d.l.e(iVar, "track");
            kotlin.u.d.l.e(lVar, "peer");
            this.f6456b = hMSTrackUpdate;
            this.c = iVar;
            this.d = lVar;
        }

        public final l a() {
            return this.d;
        }

        public final live.hms.video.media.tracks.i b() {
            return this.c;
        }

        public final HMSTrackUpdate c() {
            return this.f6456b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof h)) {
                return false;
            }
            h hVar = (h) obj;
            return this.f6456b == hVar.f6456b && kotlin.u.d.l.a(this.c, hVar.c) && kotlin.u.d.l.a(this.d, hVar.d);
        }

        public int hashCode() {
            return (((this.f6456b.hashCode() * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "Track(type=" + this.f6456b + ", track=" + this.c + ", peer=" + this.d + ')';
        }
    }

    private x() {
    }

    public /* synthetic */ x(kotlin.u.d.g gVar) {
        this();
    }
}

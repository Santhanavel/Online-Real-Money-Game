package live.hms.video.a.d;

import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.w;

/* JADX INFO: compiled from: VideoTrackPrioritization.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    private final kotlin.u.c.a<Collection<live.hms.video.media.tracks.g>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Comparator<a> f6115b;

    /* JADX INFO: compiled from: VideoTrackPrioritization.kt */
    public static final class a {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f6116b;
        private final int c;
        private final live.hms.video.media.tracks.g d;

        public a(String str, boolean z, int i, live.hms.video.media.tracks.g gVar) {
            kotlin.u.d.l.e(str, "id");
            kotlin.u.d.l.e(gVar, "track");
            this.a = str;
            this.f6116b = z;
            this.c = i;
            this.d = gVar;
        }

        public final int a() {
            return this.c;
        }

        public final live.hms.video.media.tracks.g b() {
            return this.d;
        }

        public final boolean c() {
            return this.f6116b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.u.d.l.a(this.a, aVar.a) && this.f6116b == aVar.f6116b && this.c == aVar.c && kotlin.u.d.l.a(this.d, aVar.d);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v5 */
        /* JADX WARN: Type inference failed for: r1v6 */
        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            boolean z = this.f6116b;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return ((((iHashCode + r1) * 31) + this.c) * 31) + this.d.hashCode();
        }

        public String toString() {
            return "TrackSorting(id=" + this.a + ", isScreenshare=" + this.f6116b + ", priority=" + this.c + ", track=" + this.d + ')';
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public p(kotlin.u.c.a<? extends Collection<live.hms.video.media.tracks.g>> aVar) {
        kotlin.u.d.l.e(aVar, "getAllActiveVideoTracks");
        this.a = aVar;
        this.f6115b = new Comparator() { // from class: live.hms.video.a.d.a
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return p.e((p.a) obj, (p.a) obj2);
            }
        };
    }

    private final int a(live.hms.video.e.p pVar, live.hms.video.media.tracks.i iVar) {
        live.hms.video.sdk.models.z.b bVarE;
        live.hms.video.sdk.models.l lVarR = pVar.r(iVar.e());
        if (lVarR == null || (bVarE = lVarR.e()) == null) {
            return 0;
        }
        return bVarE.c();
    }

    private final boolean b(live.hms.video.media.tracks.i iVar) {
        return kotlin.u.d.l.a(iVar.c(), PaymentConstants.Event.SCREEN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final int e(a aVar, a aVar2) {
        int iA;
        int iA2;
        kotlin.u.d.l.e(aVar, "o1");
        kotlin.u.d.l.e(aVar2, "o2");
        if (aVar.c() && aVar2.c()) {
            iA = aVar2.a();
            iA2 = aVar.a();
        } else {
            if (aVar.c()) {
                return -1;
            }
            if (aVar2.c()) {
                return 1;
            }
            iA = aVar2.a();
            iA2 = aVar.a();
        }
        return iA - iA2;
    }

    public final List<live.hms.video.media.tracks.g> d(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "sdkStore");
        Collection<live.hms.video.media.tracks.g> collectionC = this.a.c();
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(collectionC, 10));
        for (live.hms.video.media.tracks.g gVar : collectionC) {
            arrayList.add(new a(gVar.e(), b(gVar), a(pVar, gVar), gVar));
        }
        List listX = w.X(arrayList, this.f6115b);
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.r(listX, 10));
        Iterator it = listX.iterator();
        while (it.hasNext()) {
            arrayList2.add(((a) it.next()).b());
        }
        return arrayList2;
    }
}

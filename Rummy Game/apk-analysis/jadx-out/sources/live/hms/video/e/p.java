package live.hms.video.e;

import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.g0;
import kotlin.collections.h0;
import kotlin.collections.w;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: SDKStore.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    private final Map<String, a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentHashMap<String, c> f6255b;
    private final Set<String> c;
    private live.hms.video.sdk.models.z.b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Map<String, live.hms.video.sdk.models.z.b> f6256e;
    private String f;
    private final Map<String, b> g;
    private final Map<String, String> h;
    private live.hms.video.sdk.models.q i;
    private live.hms.video.sdk.models.z.e j;
    private live.hms.video.e.u.a k;

    /* JADX WARN: Multi-variable type inference failed */
    public p() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public p(Map<String, a> map, ConcurrentHashMap<String, c> concurrentHashMap) {
        kotlin.u.d.l.e(map, "peers");
        kotlin.u.d.l.e(concurrentHashMap, "tracks");
        this.a = map;
        this.f6255b = concurrentHashMap;
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        kotlin.u.d.l.d(setSynchronizedSet, "synchronizedSet(HashSet<String>())");
        this.c = setSynchronizedSet;
        this.f6256e = g0.d();
        Map<String, b> mapSynchronizedMap = Collections.synchronizedMap(new HashMap());
        kotlin.u.d.l.d(mapSynchronizedMap, "synchronizedMap(HashMap())");
        this.g = mapSynchronizedMap;
        Map<String, String> mapSynchronizedMap2 = Collections.synchronizedMap(new HashMap());
        kotlin.u.d.l.d(mapSynchronizedMap2, "synchronizedMap(HashMap())");
        this.h = mapSynchronizedMap2;
    }

    public final synchronized live.hms.video.sdk.models.q A() {
        return this.i;
    }

    public final synchronized boolean B(String str) {
        boolean zContains;
        kotlin.u.d.l.e(str, "id");
        synchronized (this.c) {
            zContains = this.c.contains(str);
        }
        return zContains;
    }

    public final synchronized void C(live.hms.video.sdk.models.b bVar) {
        String strG;
        kotlin.u.d.l.e(bVar, PaymentConstants.Category.CONFIG);
        if (!m()) {
            live.hms.video.utils.d.a aVarA = live.hms.video.utils.d.a.a(bVar.a());
            live.hms.video.sdk.models.h hVar = new live.hms.video.sdk.models.h(aVarA.c(), bVar.e(), new live.hms.video.sdk.models.z.b(aVarA.a(), null, null, new live.hms.video.sdk.models.z.c(false, false, false, false, false, false, false, false, 255, null), 1), bVar.d());
            d(hVar, true);
            this.i = new live.hms.video.sdk.models.q(aVarA.b(), hVar.g(), this, null, 8, null);
        } else if (this.i == null) {
            String strB = live.hms.video.utils.d.a.a(bVar.a()).b();
            live.hms.video.sdk.models.h hVarN = n();
            if (hVarN == null || (strG = hVarN.g()) == null) {
                strG = "Unknown Name";
            }
            this.i = new live.hms.video.sdk.models.q(strB, strG, this, null, 8, null);
        }
    }

    public final synchronized void D(boolean z) {
        double d = z ? 0.0d : 1.0d;
        Iterator<Map.Entry<String, c>> it = this.f6255b.entrySet().iterator();
        while (it.hasNext()) {
            live.hms.video.media.tracks.i iVarB = it.next().getValue().b();
            if (iVarB.f() == HMSTrackType.AUDIO && (iVarB instanceof live.hms.video.media.tracks.f)) {
                ((live.hms.video.media.tracks.f) iVarB).t(d);
            }
        }
    }

    public final synchronized boolean E(live.hms.video.media.tracks.i iVar) {
        kotlin.u.d.l.e(iVar, "track");
        this.h.remove(iVar.e());
        return this.f6255b.remove(iVar.e()) != null;
    }

    public final synchronized boolean F(live.hms.video.sdk.models.l lVar) {
        kotlin.u.d.l.e(lVar, "peer");
        return this.a.remove(lVar.i()) != null;
    }

    public final void G(List<String> list) {
        if (list == null) {
            return;
        }
        this.k = new live.hms.video.e.u.a(w.d0(list));
    }

    public final synchronized void H(boolean z) {
    }

    public final synchronized void I(live.hms.video.sdk.models.z.b bVar) {
        this.d = bVar;
    }

    public final synchronized void J(Map<String, live.hms.video.sdk.models.z.b> map) {
        kotlin.u.d.l.e(map, "<set-?>");
        this.f6256e = map;
    }

    public final void K(live.hms.video.sdk.models.z.e eVar) {
        this.j = eVar;
    }

    public final synchronized void L(live.hms.video.sdk.models.q qVar) {
        this.i = qVar;
    }

    public final synchronized boolean M(live.hms.video.sdk.models.k.z zVar) {
        boolean z;
        kotlin.u.d.l.e(zVar, Labels.Device.DATA);
        z = false;
        c cVar = this.f6255b.get(zVar.c());
        if (cVar != null) {
            live.hms.video.media.tracks.i iVarB = cVar.b();
            String string = iVarB.f().toString();
            Locale locale = Locale.ENGLISH;
            kotlin.u.d.l.d(locale, "ENGLISH");
            String lowerCase = string.toLowerCase(locale);
            kotlin.u.d.l.d(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            if (!kotlin.u.d.l.a(lowerCase, zVar.d())) {
                throw new IllegalArgumentException("Failed requirement.".toString());
            }
            iVarB.n(zVar.b());
            iVarB.m(zVar.e());
            iVarB.i(zVar.a());
            z = true;
        }
        return z;
    }

    public final synchronized boolean N(String str, live.hms.video.sdk.models.k.z zVar) {
        kotlin.u.d.l.e(str, "peerId");
        kotlin.u.d.l.e(zVar, Labels.Device.DATA);
        if (!this.g.containsKey(zVar.c())) {
            return false;
        }
        this.g.put(zVar.c(), new b(str, zVar, 0L, 4, null));
        return true;
    }

    public final synchronized live.hms.video.sdk.models.n a(live.hms.video.sdk.models.k.n nVar) {
        live.hms.video.sdk.models.n nVar2;
        kotlin.u.d.l.e(nVar, "peer");
        String strB = nVar.b();
        String strA = nVar.a().a();
        if (strA == null) {
            strA = "";
        }
        String str = strA;
        String strC = nVar.a().c();
        live.hms.video.sdk.models.z.b bVar = new live.hms.video.sdk.models.z.b(nVar.c(), null, null, new live.hms.video.sdk.models.z.c(false, false, false, false, false, false, false, false, 255, null), 1);
        String strB2 = nVar.a().b();
        if (strB2 == null) {
            strB2 = "";
        }
        nVar2 = new live.hms.video.sdk.models.n(strB, str, strC, bVar, strB2);
        this.a.put(nVar.b(), new a(nVar2, 0L, 2, null));
        return nVar2;
    }

    public final synchronized void b(live.hms.video.media.tracks.i iVar) {
        kotlin.u.d.l.e(iVar, "track");
        this.f6255b.put(iVar.e(), new c(iVar, 0L, 2, null));
    }

    public final synchronized void c(live.hms.video.sdk.models.k.z zVar, String str) {
        kotlin.u.d.l.e(zVar, Labels.Device.DATA);
        kotlin.u.d.l.e(str, "peerId");
        this.c.add(zVar.c());
        this.h.put(zVar.c(), str);
        this.g.put(zVar.c(), new b(str, zVar, 0L, 4, null));
    }

    public final synchronized void d(live.hms.video.sdk.models.l lVar, boolean z) {
        kotlin.u.d.l.e(lVar, "peer");
        this.a.put(lVar.i(), new a(lVar, 0L, 2, null));
        if (z) {
            this.f = lVar.i();
        }
    }

    public final synchronized void e() {
        HMSLogger.a("SDKStore", "clear: START ⏰");
        this.d = null;
        this.f6256e = g0.d();
        this.h.clear();
        this.g.clear();
        this.f6255b.clear();
        this.a.clear();
        H(false);
        this.f = null;
        this.i = null;
        this.j = null;
        this.k = null;
        HMSLogger.a("SDKStore", "clear: DONE ✅");
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.u.d.l.a(this.a, pVar.a) && kotlin.u.d.l.a(this.f6255b, pVar.f6255b);
    }

    public final synchronized live.hms.video.sdk.models.n[] f(kotlin.u.c.l<? super live.hms.video.sdk.models.n, Boolean> lVar) {
        Object[] array;
        kotlin.u.d.l.e(lVar, "checker");
        Map<String, a> map = this.a;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
        while (true) {
            boolean z = false;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<String, a> next = it.next();
            if (!next.getValue().a().l() && lVar.invoke((live.hms.video.sdk.models.n) next.getValue().a()).booleanValue()) {
                z = true;
            }
            if (z) {
                linkedHashMap.put(next.getKey(), next.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it2 = linkedHashMap.entrySet().iterator();
        while (it2.hasNext()) {
            arrayList.add((live.hms.video.sdk.models.n) ((a) ((Map.Entry) it2.next()).getValue()).a());
        }
        array = arrayList.toArray(new live.hms.video.sdk.models.n[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        return (live.hms.video.sdk.models.n[]) array;
    }

    public final synchronized void g(kotlin.u.c.q<? super String, ? super live.hms.video.sdk.models.k.z, ? super Long, kotlin.q> qVar) {
        kotlin.u.d.l.e(qVar, PaymentConstants.LogCategory.ACTION);
        for (Map.Entry<String, b> entry : this.g.entrySet()) {
            qVar.e(entry.getValue().a(), entry.getValue().c(), Long.valueOf(entry.getValue().b()));
        }
    }

    public final synchronized void h(kotlin.u.c.p<? super live.hms.video.media.tracks.i, ? super Long, kotlin.q> pVar) {
        kotlin.u.d.l.e(pVar, PaymentConstants.LogCategory.ACTION);
        for (Map.Entry<String, c> entry : this.f6255b.entrySet()) {
            pVar.l(entry.getValue().b(), Long.valueOf(entry.getValue().a()));
        }
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.f6255b.hashCode();
    }

    public final synchronized int i() {
        return this.a.size();
    }

    public final synchronized int j() {
        return this.f6255b.size();
    }

    public final synchronized int k() {
        return this.g.size();
    }

    public final live.hms.video.e.u.a l() {
        return this.k;
    }

    public final synchronized boolean m() {
        return this.f != null;
    }

    public final synchronized live.hms.video.sdk.models.h n() {
        live.hms.video.sdk.models.h hVar;
        live.hms.video.sdk.models.l lVarQ;
        String str = this.f;
        hVar = null;
        if (str != null && (lVarQ = q(str)) != null) {
            hVar = (live.hms.video.sdk.models.h) lVarQ;
        }
        return hVar;
    }

    public final synchronized String o() {
        String str;
        str = this.f;
        kotlin.u.d.l.c(str);
        return str;
    }

    public final String p() {
        return this.f;
    }

    public final synchronized live.hms.video.sdk.models.l q(String str) {
        live.hms.video.sdk.models.l lVarA;
        lVarA = null;
        if (str != null) {
            a aVar = this.a.get(str);
            if (aVar != null) {
                lVarA = aVar.a();
            }
        }
        return lVarA;
    }

    public final synchronized live.hms.video.sdk.models.l r(String str) {
        String str2;
        kotlin.u.d.l.e(str, "trackId");
        str2 = this.h.get(str);
        return str2 == null ? null : q(str2);
    }

    public final synchronized live.hms.video.sdk.models.l[] s() {
        Object[] array;
        Collection<a> collectionValues = this.a.values();
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(collectionValues, 10));
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(((a) it.next()).a());
        }
        array = arrayList.toArray(new live.hms.video.sdk.models.l[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        return (live.hms.video.sdk.models.l[]) array;
    }

    public final synchronized live.hms.video.sdk.models.n[] t() {
        Object[] array;
        live.hms.video.sdk.models.l[] lVarArrS = s();
        ArrayList arrayList = new ArrayList();
        int length = lVarArrS.length;
        int i = 0;
        while (i < length) {
            live.hms.video.sdk.models.l lVar = lVarArrS[i];
            i++;
            if (!lVar.l()) {
                arrayList.add(lVar);
            }
        }
        ArrayList arrayList2 = new ArrayList(kotlin.collections.p.r(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add((live.hms.video.sdk.models.n) ((live.hms.video.sdk.models.l) it.next()));
        }
        array = arrayList2.toArray(new live.hms.video.sdk.models.n[0]);
        if (array == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
        }
        return (live.hms.video.sdk.models.n[]) array;
    }

    public String toString() {
        return "SDKStore(peers=" + this.a + ", tracks=" + this.f6255b + ')';
    }

    public final synchronized List<kotlin.k<String, c>> u() {
        return h0.q(this.f6255b);
    }

    public final synchronized live.hms.video.sdk.models.z.b v() {
        return this.d;
    }

    public final synchronized Map<String, live.hms.video.sdk.models.z.b> w() {
        return this.f6256e;
    }

    public final live.hms.video.sdk.models.z.e x() {
        return this.j;
    }

    public final synchronized live.hms.video.media.tracks.i y(String str) {
        c cVar;
        kotlin.u.d.l.e(str, "trackId");
        cVar = this.f6255b.get(str);
        return cVar == null ? null : cVar.b();
    }

    public final synchronized b z(String str) {
        kotlin.u.d.l.e(str, "trackId");
        return this.g.get(str);
    }

    /* JADX INFO: compiled from: SDKStore.kt */
    public static final class a {
        private final live.hms.video.sdk.models.l a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f6257b;

        public a(live.hms.video.sdk.models.l lVar, long j) {
            kotlin.u.d.l.e(lVar, "peer");
            this.a = lVar;
            this.f6257b = j;
        }

        public final live.hms.video.sdk.models.l a() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return kotlin.u.d.l.a(this.a, aVar.a) && this.f6257b == aVar.f6257b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + defpackage.d.a(this.f6257b);
        }

        public String toString() {
            return "PeerTimePair(peer=" + this.a + ", timestamp=" + this.f6257b + ')';
        }

        public /* synthetic */ a(live.hms.video.sdk.models.l lVar, long j, int i, kotlin.u.d.g gVar) {
            this(lVar, (i & 2) != 0 ? System.currentTimeMillis() : j);
        }
    }

    /* JADX INFO: compiled from: SDKStore.kt */
    public static final class c {
        private final live.hms.video.media.tracks.i a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f6259b;

        public c(live.hms.video.media.tracks.i iVar, long j) {
            kotlin.u.d.l.e(iVar, "track");
            this.a = iVar;
            this.f6259b = j;
        }

        public final long a() {
            return this.f6259b;
        }

        public final live.hms.video.media.tracks.i b() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof c)) {
                return false;
            }
            c cVar = (c) obj;
            return kotlin.u.d.l.a(this.a, cVar.a) && this.f6259b == cVar.f6259b;
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + defpackage.d.a(this.f6259b);
        }

        public String toString() {
            return "TrackTimePair(track=" + this.a + ", timestamp=" + this.f6259b + ')';
        }

        public /* synthetic */ c(live.hms.video.media.tracks.i iVar, long j, int i, kotlin.u.d.g gVar) {
            this(iVar, (i & 2) != 0 ? System.currentTimeMillis() : j);
        }
    }

    /* JADX INFO: compiled from: SDKStore.kt */
    public static final class b {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final live.hms.video.sdk.models.k.z f6258b;
        private final long c;

        public b(String str, live.hms.video.sdk.models.k.z zVar, long j) {
            kotlin.u.d.l.e(str, "peerId");
            kotlin.u.d.l.e(zVar, "trackData");
            this.a = str;
            this.f6258b = zVar;
            this.c = j;
        }

        public final String a() {
            return this.a;
        }

        public final long b() {
            return this.c;
        }

        public final live.hms.video.sdk.models.k.z c() {
            return this.f6258b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return kotlin.u.d.l.a(this.a, bVar.a) && kotlin.u.d.l.a(this.f6258b, bVar.f6258b) && this.c == bVar.c;
        }

        public int hashCode() {
            return (((this.a.hashCode() * 31) + this.f6258b.hashCode()) * 31) + defpackage.d.a(this.c);
        }

        public String toString() {
            return "TrackMetadataPair(peerId=" + this.a + ", trackData=" + this.f6258b + ", timestamp=" + this.c + ')';
        }

        public /* synthetic */ b(String str, live.hms.video.sdk.models.k.z zVar, long j, int i, kotlin.u.d.g gVar) {
            this(str, zVar, (i & 4) != 0 ? System.currentTimeMillis() : j);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ p(Map map, ConcurrentHashMap concurrentHashMap, int i, kotlin.u.d.g gVar) {
        if ((i & 1) != 0) {
            map = Collections.synchronizedMap(new HashMap());
            kotlin.u.d.l.d(map, "synchronizedMap(HashMap())");
        }
        this(map, (i & 2) != 0 ? new ConcurrentHashMap() : concurrentHashMap);
    }
}

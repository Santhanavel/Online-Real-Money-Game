package live.hms.video.sdk.models;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: HMSPeer.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class l {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6436b;
    private final boolean c;
    private List<live.hms.video.media.tracks.i> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private live.hms.video.sdk.models.z.b f6437e;
    private String f;
    private String g;
    private live.hms.video.a.g.j.b h;

    public l(String str, String str2, String str3, boolean z, live.hms.video.sdk.models.z.b bVar, String str4) {
        kotlin.u.d.l.e(str, "peerID");
        kotlin.u.d.l.e(str3, "name");
        kotlin.u.d.l.e(bVar, "role");
        kotlin.u.d.l.e(str4, "metadata");
        this.a = str;
        this.f6436b = str2;
        this.c = z;
        this.d = new ArrayList();
        this.f6437e = bVar;
        this.f = str3;
        this.g = str4;
    }

    public final live.hms.video.media.tracks.i[] a() {
        ArrayList arrayList = new ArrayList();
        live.hms.video.media.tracks.k kVarK = k();
        if (kVarK != null) {
            arrayList.add(kVarK);
        }
        live.hms.video.media.tracks.a aVarB = b();
        if (aVarB != null) {
            arrayList.add(aVarB);
        }
        arrayList.addAll(this.d);
        Object[] array = arrayList.toArray(new live.hms.video.media.tracks.i[0]);
        if (array != null) {
            return (live.hms.video.media.tracks.i[]) array;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
    }

    public abstract live.hms.video.media.tracks.a b();

    public final List<live.hms.video.media.tracks.i> c() {
        return this.d;
    }

    public final String d() {
        return this.f6436b;
    }

    public final live.hms.video.sdk.models.z.b e() {
        return this.f6437e;
    }

    public final String f() {
        return this.g;
    }

    public final String g() {
        return this.f;
    }

    public final live.hms.video.a.g.j.b h() {
        return this.h;
    }

    public final String i() {
        return this.a;
    }

    public final live.hms.video.media.tracks.i j(String str) {
        kotlin.u.d.l.e(str, "trackId");
        live.hms.video.media.tracks.a aVarB = b();
        if (kotlin.u.d.l.a(aVarB == null ? null : aVarB.e(), str)) {
            return b();
        }
        live.hms.video.media.tracks.k kVarK = k();
        if (kotlin.u.d.l.a(kVarK == null ? null : kVarK.e(), str)) {
            return k();
        }
        for (live.hms.video.media.tracks.i iVar : this.d) {
            if (kotlin.u.d.l.a(iVar.e(), str)) {
                return iVar;
            }
        }
        return null;
    }

    public abstract live.hms.video.media.tracks.k k();

    public final boolean l() {
        return this.c;
    }

    public final void m(live.hms.video.sdk.models.z.b bVar) {
        kotlin.u.d.l.e(bVar, "<set-?>");
        this.f6437e = bVar;
    }

    public final void n(String str) {
        kotlin.u.d.l.e(str, "<set-?>");
        this.g = str;
    }

    public final void o(String str) {
        kotlin.u.d.l.e(str, "<set-?>");
        this.f = str;
    }

    public final void p(live.hms.video.a.g.j.b bVar) {
        this.h = bVar;
    }

    public String toString() {
        return "HMSPeer{peerId=" + this.a + ", name=" + this.f + ", role=" + this.f6437e + ", customerDescription=" + this.g + ", audioTrack=" + b() + ", videoTrack=" + k() + ", auxiliaryTracks=" + this.d + ", customerId=" + ((Object) this.f6436b) + ", customerDescription=" + this.g + '}';
    }
}

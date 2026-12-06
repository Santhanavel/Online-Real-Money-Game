package live.hms.video.sdk.managers.local.muteonphonecall;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.n;
import kotlin.q;
import kotlin.t.j.a.f;
import kotlin.t.j.a.k;
import kotlin.u.c.l;
import kotlin.u.d.m;
import kotlin.u.d.s;
import kotlinx.coroutines.flow.g;
import live.hms.video.e.p;
import live.hms.video.sdk.models.enums.HMSRoomUpdate;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.h;
import live.hms.video.sdk.models.x;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: MuteOnPhoneCallManager.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private final p a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlinx.coroutines.flow.e<live.hms.video.sdk.managers.local.muteonphonecall.d.d> f6363b;
    private final String c;

    /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MuteOnPhoneCallManager.kt */
    static final class C0383b extends m implements l<HMSRoomUpdate, q> {
        final /* synthetic */ l<List<? extends x>, q> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C0383b(l<? super List<? extends x>, q> lVar) {
            super(1);
            this.a = lVar;
        }

        public final void a(HMSRoomUpdate hMSRoomUpdate) {
            kotlin.u.d.l.e(hMSRoomUpdate, "it");
            this.a.invoke(n.d(new x.g(hMSRoomUpdate)));
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ q invoke(HMSRoomUpdate hMSRoomUpdate) {
            a(hMSRoomUpdate);
            return q.a;
        }
    }

    /* JADX INFO: compiled from: MuteOnPhoneCallManager.kt */
    @f(c = "live.hms.video.sdk.managers.local.muteonphonecall.MuteOnPhoneCallManager$onPhoneCallManager$3", f = "MuteOnPhoneCallManager.kt", l = {}, m = "invokeSuspend")
    static final class c extends k implements kotlin.u.c.q<kotlinx.coroutines.flow.f<? super live.hms.video.sdk.managers.local.muteonphonecall.d.d>, Throwable, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6364b;
        /* synthetic */ Object c;

        c(kotlin.t.d<? super c> dVar) {
            super(3, dVar);
        }

        public final Object a(kotlinx.coroutines.flow.f<? super live.hms.video.sdk.managers.local.muteonphonecall.d.d> fVar, Throwable th, kotlin.t.d<? super q> dVar) throws Throwable {
            c cVar = b.this.new c(dVar);
            cVar.c = th;
            cVar.invokeSuspend(q.a);
            throw null;
        }

        @Override // kotlin.u.c.q
        public /* bridge */ /* synthetic */ Object e(kotlinx.coroutines.flow.f<? super live.hms.video.sdk.managers.local.muteonphonecall.d.d> fVar, Throwable th, kotlin.t.d<? super q> dVar) throws Throwable {
            a(fVar, th, dVar);
            throw null;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6364b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            Throwable th = (Throwable) this.c;
            HMSLogger.b(b.this.c, kotlin.u.d.l.l("Got coroutine exception ", th));
            throw th;
        }
    }

    /* JADX INFO: compiled from: MuteOnPhoneCallManager.kt */
    public static final class d implements live.hms.video.sdk.managers.local.muteonphonecall.d.b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l<List<? extends x>, q> f6365b;

        /* JADX WARN: Multi-variable type inference failed */
        d(l<? super List<? extends x>, q> lVar) {
            this.f6365b = lVar;
        }

        @Override // live.hms.video.sdk.managers.local.muteonphonecall.d.b
        public Boolean a() {
            live.hms.video.media.tracks.e eVarK;
            h hVarN = b.this.a.n();
            if (hVarN == null || (eVarK = hVarN.k()) == null) {
                return null;
            }
            return Boolean.valueOf(!eVarK.h());
        }

        @Override // live.hms.video.sdk.managers.local.muteonphonecall.d.b
        public void b(boolean z) {
            h hVarN = b.this.a.n();
            if (hVarN == null) {
                return;
            }
            l<List<? extends x>, q> lVar = this.f6365b;
            live.hms.video.media.tracks.c cVarB = hVarN.b();
            if (cVarB == null) {
                return;
            }
            cVarB.u(!z);
            lVar.invoke(n.d(new x.h(z ? HMSTrackUpdate.TRACK_UNMUTED : HMSTrackUpdate.TRACK_MUTED, cVarB, hVarN)));
        }

        @Override // live.hms.video.sdk.managers.local.muteonphonecall.d.b
        public void c(boolean z) {
            h hVarN = b.this.a.n();
            if (hVarN == null) {
                return;
            }
            l<List<? extends x>, q> lVar = this.f6365b;
            live.hms.video.media.tracks.e eVarK = hVarN.k();
            if (eVarK == null) {
                return;
            }
            eVarK.y(!z);
            lVar.invoke(n.d(new x.h(z ? HMSTrackUpdate.TRACK_UNMUTED : HMSTrackUpdate.TRACK_MUTED, eVarK, hVarN)));
        }

        @Override // live.hms.video.sdk.managers.local.muteonphonecall.d.b
        public Boolean d() {
            live.hms.video.media.tracks.c cVarB;
            h hVarN = b.this.a.n();
            if (hVarN == null || (cVarB = hVarN.b()) == null) {
                return null;
            }
            return Boolean.valueOf(!cVarB.h());
        }
    }

    /* JADX INFO: compiled from: MuteOnPhoneCallManager.kt */
    public static final class e implements live.hms.video.sdk.managers.local.muteonphonecall.d.c {

        /* JADX INFO: compiled from: MuteOnPhoneCallManager.kt */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[PeersMuteState.values().length];
                iArr[PeersMuteState.NO_PEERS.ordinal()] = 1;
                iArr[PeersMuteState.PEERS_MUTE.ordinal()] = 2;
                iArr[PeersMuteState.PEERS_UNMUTED.ordinal()] = 3;
                a = iArr;
            }
        }

        e() {
        }

        @Override // live.hms.video.sdk.managers.local.muteonphonecall.d.c
        public PeersMuteState a() {
            return b.this.e();
        }

        @Override // live.hms.video.sdk.managers.local.muteonphonecall.d.c
        public void b(PeersMuteState peersMuteState, boolean z) {
            kotlin.u.d.l.e(peersMuteState, "setMuteState");
            HMSLogger.a.n(b.this.c, kotlin.u.d.l.l("Audio mute/unmute of all remote tracks? ", peersMuteState));
            int i = a.a[peersMuteState.ordinal()];
            if (i == 1) {
                b.this.a.H(false);
                b.this.a.D(false);
            } else if (i == 2) {
                b.this.a.H(!z);
                b.this.a.D(true);
            } else if (i == 3) {
                b.this.a.H(false);
                b.this.a.D(false);
            }
            HMSLogger.a.n(b.this.c, kotlin.u.d.l.l("Completed Audio mute/unmute of all remote tracks? ", peersMuteState));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public b(p pVar, kotlinx.coroutines.flow.e<? extends live.hms.video.sdk.managers.local.muteonphonecall.d.d> eVar) {
        kotlin.u.d.l.e(pVar, "store");
        kotlin.u.d.l.e(eVar, "audioFocusFlow");
        this.a = pVar;
        this.f6363b = eVar;
        this.c = "MuteOnPhoneCallManager";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PeersMuteState e() {
        Object next;
        HMSLogger.a.n(this.c, "Checking if peers are muted");
        List<kotlin.k<String, p.c>> listU = this.a.u();
        ArrayList arrayList = new ArrayList(kotlin.collections.p.r(listU, 10));
        Iterator<T> it = listU.iterator();
        while (it.hasNext()) {
            arrayList.add(((p.c) ((kotlin.k) it.next()).d()).b());
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : arrayList) {
            if (obj instanceof live.hms.video.media.tracks.f) {
                arrayList2.add(obj);
            }
        }
        HMSLogger.a.n(this.c, "Received " + arrayList2.size() + " to check");
        Iterator it2 = arrayList2.iterator();
        do {
            if (!it2.hasNext()) {
                next = null;
                break;
            }
            next = it2.next();
        } while (!(!(((live.hms.video.media.tracks.f) next).q() == 0.0d)));
        PeersMuteState peersMuteState = next != null ? PeersMuteState.PEERS_UNMUTED : arrayList2.isEmpty() ? PeersMuteState.NO_PEERS : PeersMuteState.PEERS_MUTE;
        HMSLogger.a.n(this.c, "Done checking if peers are muted");
        return peersMuteState;
    }

    public final kotlinx.coroutines.flow.e<live.hms.video.sdk.managers.local.muteonphonecall.d.d> d(l<? super List<? extends x>, q> lVar) {
        kotlin.u.d.l.e(lVar, "fireUpdates");
        return g.d(new live.hms.video.sdk.managers.local.muteonphonecall.d.e().g(new d(lVar), new e(), new s(this.a) { // from class: live.hms.video.sdk.managers.local.muteonphonecall.b.a
            @Override // kotlin.reflect.f
            public Object get() {
                return Boolean.valueOf(((p) this.f5852b).m());
            }
        }, this.f6363b, new C0383b(lVar)), new c(null));
    }
}

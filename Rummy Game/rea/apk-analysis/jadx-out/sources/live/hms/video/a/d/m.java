package live.hms.video.a.d;

import androidx.recyclerview.widget.RecyclerView;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.io.Closeable;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.flow.x;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z1;
import live.hms.video.media.settings.HMSSimulcastLayer;
import live.hms.video.sdk.managers.DegradationRunState;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: TrackDegradation.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m implements Closeable {
    private final live.hms.video.a.d.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x<live.hms.video.a.d.i> f6088b;
    private final long c;
    private final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final o0 f6089e;
    private final int f;
    private final int g;
    private final kotlinx.coroutines.flow.e<live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a> h;
    private final kotlin.u.c.l<Boolean, kotlin.q> i;
    private final kotlin.u.c.l<List<? extends live.hms.video.sdk.models.x>, kotlin.q> j;
    private final live.hms.video.e.p k;
    private final String l;
    private final z1 m;
    private long n;
    private a o;

    /* JADX INFO: compiled from: TrackDegradation.kt */
    public static abstract class a {

        /* JADX INFO: renamed from: live.hms.video.a.d.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TrackDegradation.kt */
        public static final class C0356a extends a {
            private final int a;

            public C0356a(int i) {
                super(null);
                this.a = i;
            }

            public final C0356a a(int i) {
                return new C0356a(i);
            }

            public final int b() {
                return this.a;
            }

            public final boolean c() {
                return this.a <= 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof C0356a) && this.a == ((C0356a) obj).a;
            }

            public int hashCode() {
                return this.a;
            }

            public String toString() {
                return "ConsideringDegrade(gracePeriodInTicks=" + this.a + ')';
            }
        }

        /* JADX INFO: compiled from: TrackDegradation.kt */
        public static final class b extends a {
            public static final b a = new b();

            private b() {
                super(null);
            }
        }

        /* JADX INFO: compiled from: TrackDegradation.kt */
        public static final class c extends a {
            private final int a;

            public c(int i) {
                super(null);
                this.a = i;
            }

            public final c a(int i) {
                return new c(i);
            }

            public final int b() {
                return this.a;
            }

            public final boolean c() {
                return this.a <= 0;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof c) && this.a == ((c) obj).a;
            }

            public int hashCode() {
                return this.a;
            }

            public String toString() {
                return "Restoring(gracePeriodInTicks=" + this.a + ')';
            }
        }

        /* JADX INFO: compiled from: TrackDegradation.kt */
        public static final class d extends a {
            public static final d a = new d();

            private d() {
                super(null);
            }
        }

        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class b implements kotlinx.coroutines.flow.e<a> {
        final /* synthetic */ kotlinx.coroutines.flow.e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ m f6090b;

        /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
        /* JADX INFO: compiled from: Emitters.kt */
        public static final class a<T> implements kotlinx.coroutines.flow.f {
            final /* synthetic */ kotlinx.coroutines.flow.f a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ m f6091b;

            /* JADX INFO: renamed from: live.hms.video.a.d.m$b$a$a, reason: collision with other inner class name */
            @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$checkNetworkState$$inlined$map$1$2", f = "TrackDegradation.kt", l = {266}, m = "emit")
            public static final class C0357a extends kotlin.t.j.a.d {
                /* synthetic */ Object a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f6092b;

                public C0357a(kotlin.t.d dVar) {
                    super(dVar);
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.f6092b |= RecyclerView.UNDEFINED_DURATION;
                    return a.this.b(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.f fVar, m mVar) {
                this.a = fVar;
                this.f6091b = mVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            public final Object b(Object obj, kotlin.t.d dVar) throws Throwable {
                C0357a c0357a;
                a c0356a;
                Long lD;
                if (dVar instanceof C0357a) {
                    c0357a = (C0357a) dVar;
                    int i = c0357a.f6092b;
                    if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                        c0357a.f6092b = i - RecyclerView.UNDEFINED_DURATION;
                    } else {
                        c0357a = new C0357a(dVar);
                    }
                } else {
                    c0357a = new C0357a(dVar);
                }
                Object obj2 = c0357a.a;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i2 = c0357a.f6092b;
                if (i2 == 0) {
                    kotlin.m.b(obj2);
                    kotlinx.coroutines.flow.f fVar = this.a;
                    live.hms.video.a.d.i iVar = (live.hms.video.a.d.i) kotlin.collections.m.O(this.f6091b.f6088b.c());
                    long jLongValue = 0;
                    if (iVar != null && (lD = kotlin.t.j.a.b.d(iVar.b())) != null) {
                        jLongValue = lD.longValue();
                    }
                    a aVar = this.f6091b.o;
                    boolean z = jLongValue - this.f6091b.n > this.f6091b.c;
                    HMSLogger.a(this.f6091b.l, "Degrade?: " + z + " Loss: " + (jLongValue - this.f6091b.n) + " New loss: " + jLongValue + " - Current Loss: " + this.f6091b.n + " > threshold: " + this.f6091b.c);
                    if (z) {
                        m mVar = this.f6091b;
                        if (aVar instanceof a.C0356a) {
                            a.C0356a c0356a2 = (a.C0356a) aVar;
                            c0356a = c0356a2.c() ? new a.C0356a(this.f6091b.f - 1) : c0356a2.a(c0356a2.b() - 1);
                        } else if (aVar instanceof a.c) {
                            c0356a = new a.C0356a(mVar.f);
                        } else if (aVar instanceof a.b) {
                            c0356a = a.b.a;
                        } else {
                            if (!kotlin.u.d.l.a(aVar, a.d.a)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            c0356a = new a.C0356a(this.f6091b.f);
                        }
                        mVar.o = c0356a;
                    } else if (aVar instanceof a.C0356a) {
                        m mVar2 = this.f6091b;
                        mVar2.o = new a.c(mVar2.g);
                    } else if (aVar instanceof a.c) {
                        a.c cVar = (a.c) aVar;
                        this.f6091b.o = cVar.c() ? new a.c(this.f6091b.g) : cVar.a(cVar.b() - 1);
                    }
                    this.f6091b.n = jLongValue;
                    a aVar2 = this.f6091b.o;
                    c0357a.f6092b = 1;
                    if (fVar.b(aVar2, c0357a) == objD) {
                        return objD;
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj2);
                }
                return kotlin.q.a;
            }
        }

        public b(kotlinx.coroutines.flow.e eVar, m mVar) {
            this.a = eVar;
            this.f6090b = mVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object a(kotlinx.coroutines.flow.f<? super a> fVar, kotlin.t.d dVar) {
            Object objA = this.a.a(new a(fVar, this.f6090b), dVar);
            return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: TrackDegradation.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$fireDegradeUpdateForTrack$1", f = "TrackDegradation.kt", l = {}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6093b;
        final /* synthetic */ live.hms.video.media.tracks.g c;
        final /* synthetic */ live.hms.video.e.p d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ m f6094e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(live.hms.video.media.tracks.g gVar, live.hms.video.e.p pVar, m mVar, kotlin.t.d<? super c> dVar) {
            super(2, dVar);
            this.c = gVar;
            this.d = pVar;
            this.f6094e = mVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new c(this.c, this.d, this.f6094e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6093b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            this.c.r(true);
            this.c.A(HMSSimulcastLayer.NONE);
            live.hms.video.sdk.models.l lVarR = this.d.r(this.c.e());
            if (lVarR != null) {
                this.f6094e.j.invoke(kotlin.collections.n.d(new live.hms.video.sdk.models.x.h(HMSTrackUpdate.TRACK_DEGRADED, this.c, lVarR)));
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: TrackDegradation.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3", f = "TrackDegradation.kt", l = {144, 146}, m = "invokeSuspend")
    static final class d extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super z1>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6095b;
        int c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ long f6096e;
        final /* synthetic */ kotlin.u.c.a<DegradationRunState> f;

        /* JADX INFO: compiled from: TrackDegradation.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3$1", f = "TrackDegradation.kt", l = {148}, m = "invokeSuspend")
        static final class a extends kotlin.t.j.a.k implements kotlin.u.c.q<live.hms.video.a.d.d, a, kotlin.t.d<? super live.hms.video.a.d.d>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6097b;
            /* synthetic */ Object c;
            /* synthetic */ Object d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ m f6098e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(m mVar, kotlin.t.d<? super a> dVar) {
                super(3, dVar);
                this.f6098e = mVar;
            }

            @Override // kotlin.u.c.q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object e(live.hms.video.a.d.d dVar, a aVar, kotlin.t.d<? super live.hms.video.a.d.d> dVar2) {
                a aVar2 = new a(this.f6098e, dVar2);
                aVar2.c = dVar;
                aVar2.d = aVar;
                return aVar2.invokeSuspend(kotlin.q.a);
            }

            /* JADX WARN: Code duplicated, block: B:17:0x0060  */
            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                live.hms.video.a.d.d dVar;
                a aVar;
                live.hms.video.a.d.d dVarA;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f6097b;
                if (i == 0) {
                    kotlin.m.b(obj);
                    dVar = (live.hms.video.a.d.d) this.c;
                    a aVar2 = (a) this.d;
                    live.hms.video.a.d.f fVar = this.f6098e.a;
                    this.c = dVar;
                    this.d = aVar2;
                    this.f6097b = 1;
                    Object objB = fVar.b(this);
                    if (objB == objD) {
                        return objD;
                    }
                    aVar = aVar2;
                    obj = objB;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    aVar = (a) this.d;
                    dVar = (live.hms.video.a.d.d) this.c;
                    kotlin.m.b(obj);
                }
                int iIntValue = ((Number) obj).intValue();
                live.hms.video.a.d.d dVarB = live.hms.video.a.d.d.b(dVar, iIntValue, 0, 2, null);
                if (aVar instanceof a.C0356a) {
                    if (((a.C0356a) aVar).c()) {
                        dVarA = this.f6098e.N(dVarB);
                    } else {
                        dVarA = null;
                    }
                } else if (aVar instanceof a.c) {
                    if (((a.c) aVar).c()) {
                        dVarA = this.f6098e.j0(dVarB);
                    } else {
                        dVarA = null;
                    }
                } else if (aVar instanceof a.b) {
                    System.out.println((Object) "Was invalid");
                    dVarA = null;
                } else {
                    if (!(aVar instanceof a.d)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    dVarA = dVarB.a(iIntValue, iIntValue);
                }
                if (dVarA != null) {
                    dVarB = dVarA;
                }
                HMSLogger.a(this.f6098e.l, "Sending " + dVarB + ", with maxVideos: " + iIntValue);
                return live.hms.video.a.d.d.b(dVarB, iIntValue, 0, 2, null);
            }
        }

        /* JADX INFO: compiled from: TrackDegradation.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3$2", f = "TrackDegradation.kt", l = {}, m = "invokeSuspend")
        static final class b extends kotlin.t.j.a.k implements kotlin.u.c.q<live.hms.video.a.d.d, live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a, kotlin.t.d<? super live.hms.video.sdk.managers.r.b>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6099b;
            /* synthetic */ Object c;
            /* synthetic */ Object d;

            b(kotlin.t.d<? super b> dVar) {
                super(3, dVar);
            }

            @Override // kotlin.u.c.q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object e(live.hms.video.a.d.d dVar, live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a c0382a, kotlin.t.d<? super live.hms.video.sdk.managers.r.b> dVar2) {
                b bVar = new b(dVar2);
                bVar.c = dVar;
                bVar.d = c0382a;
                return bVar.invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.c.d();
                if (this.f6099b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
                return new live.hms.video.sdk.managers.r.b((live.hms.video.a.d.d) this.c, (live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a) this.d);
            }
        }

        /* JADX INFO: compiled from: TrackDegradation.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3$3", f = "TrackDegradation.kt", l = {249}, m = "invokeSuspend")
        static final class c extends kotlin.t.j.a.k implements kotlin.u.c.q<live.hms.video.sdk.managers.r.a, live.hms.video.sdk.managers.r.b, kotlin.t.d<? super live.hms.video.sdk.managers.r.a>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6100b;
            /* synthetic */ Object c;
            /* synthetic */ Object d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ m f6101e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            c(m mVar, kotlin.t.d<? super c> dVar) {
                super(3, dVar);
                this.f6101e = mVar;
            }

            @Override // kotlin.u.c.q
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object e(live.hms.video.sdk.managers.r.a aVar, live.hms.video.sdk.managers.r.b bVar, kotlin.t.d<? super live.hms.video.sdk.managers.r.a> dVar) {
                c cVar = new c(this.f6101e, dVar);
                cVar.c = aVar;
                cVar.d = bVar;
                return cVar.invokeSuspend(kotlin.q.a);
            }

            /* JADX WARN: Code duplicated, block: B:50:0x0192  */
            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                live.hms.video.sdk.managers.r.b bVar;
                int iB;
                live.hms.video.media.tracks.g gVarC;
                live.hms.video.sdk.managers.r.b bVar2;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f6100b;
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.sdk.managers.r.a aVar = (live.hms.video.sdk.managers.r.a) this.c;
                    bVar = (live.hms.video.sdk.managers.r.b) this.d;
                    iB = aVar.b();
                    String str = this.f6101e.l;
                    StringBuilder sb = new StringBuilder();
                    sb.append("Current Slots ");
                    sb.append(iB);
                    sb.append(", is trackDegraded: ");
                    live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a c0382aA = bVar.a();
                    sb.append((c0382aA == null || (gVarC = c0382aA.c()) == null) ? null : kotlin.t.j.a.b.a(gVarC.p()));
                    HMSLogger.a(str, sb.toString());
                    if (bVar.a() != null) {
                        Long lA = aVar.a();
                        long jB = bVar.a().b();
                        if (lA == null || lA.longValue() != jB) {
                            if (bVar.a().a()) {
                                HMSLogger.a(this.f6101e.l, "Track was added");
                                if ((aVar.b() <= 0 || bVar.a().c().p()) && !this.f6101e.i0(bVar.b())) {
                                    HMSLogger.a(this.f6101e.l, "CTS not turning on the video");
                                    this.f6101e.T(bVar.a().c(), this.f6101e.k);
                                } else {
                                    iB--;
                                    bVar.a().c().A(HMSSimulcastLayer.HIGH);
                                }
                            } else if (bVar.a().c().p() || bVar.a().c().h()) {
                                HMSLogger.a(this.f6101e.l, "Track was not removed because it was already degraded etc.");
                            } else {
                                iB++;
                                HMSLogger.a(this.f6101e.l, "Track was removed");
                            }
                        }
                        HMSLogger.a(this.f6101e.l, "Complete");
                        live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a c0382aA2 = bVar.a();
                        return new live.hms.video.sdk.managers.r.a(bVar, c0382aA2 != null ? kotlin.t.j.a.b.d(c0382aA2.b()) : null, iB);
                    }
                    HMSLogger.a(this.f6101e.l, "Only applying degradation " + bVar.b().d() + " < " + bVar.b().c());
                    live.hms.video.a.d.f fVar = this.f6101e.a;
                    int iD = bVar.b().d();
                    this.c = bVar;
                    this.f6100b = 1;
                    if (fVar.a(iD, this) == objD) {
                        return objD;
                    }
                    bVar2 = bVar;
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    bVar2 = (live.hms.video.sdk.managers.r.b) this.c;
                    kotlin.m.b(obj);
                }
                iB = this.f6101e.i0(bVar2.b()) ? RNCWebViewManager.COMMAND_CLEAR_FORM_DATA : 0;
                bVar = bVar2;
                HMSLogger.a(this.f6101e.l, "Complete");
                live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a c0382aA3 = bVar.a();
                return new live.hms.video.sdk.managers.r.a(bVar, c0382aA3 != null ? kotlin.t.j.a.b.d(c0382aA3.b()) : null, iB);
            }
        }

        /* JADX INFO: renamed from: live.hms.video.a.d.m$d$d, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TrackDegradation.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3$4", f = "TrackDegradation.kt", l = {}, m = "invokeSuspend")
        static final class C0358d extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.flow.f<? super live.hms.video.sdk.managers.r.a>, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6102b;
            final /* synthetic */ m c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0358d(m mVar, kotlin.t.d<? super C0358d> dVar) {
                super(2, dVar);
                this.c = mVar;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(kotlinx.coroutines.flow.f<? super live.hms.video.sdk.managers.r.a> fVar, kotlin.t.d<? super kotlin.q> dVar) {
                return ((C0358d) create(fVar, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                return new C0358d(this.c, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.c.d();
                if (this.f6102b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
                HMSLogger.a(this.c.l, "Started, setting degradation active");
                this.c.i.invoke(kotlin.t.j.a.b.a(true));
                return kotlin.q.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        d(long j, kotlin.u.c.a<? extends DegradationRunState> aVar, kotlin.t.d<? super d> dVar) {
            super(2, dVar);
            this.f6096e = j;
            this.f = aVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super z1> dVar) {
            return ((d) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return m.this.new d(this.f6096e, this.f, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.flow.e<a> eVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.c;
            if (i != 0) {
                if (i == 1) {
                    kotlin.m.b(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    eVar = (kotlinx.coroutines.flow.e) this.f6095b;
                    kotlin.m.b(obj);
                }
                return kotlinx.coroutines.flow.g.p(kotlinx.coroutines.flow.g.v(kotlinx.coroutines.flow.g.x(kotlinx.coroutines.flow.g.n(kotlinx.coroutines.flow.g.x(eVar, obj, new a(m.this, null)), m.this.h, new b(null)), new live.hms.video.sdk.managers.r.a(null, null, 100, 3, null), new c(m.this, null)), new C0358d(m.this, null)), m.this.f6089e);
            }
            kotlin.m.b(obj);
            long j = m.this.d;
            this.c = 1;
            if (y0.a(j, this) == objD) {
                return objD;
            }
            kotlinx.coroutines.flow.e<a> eVarY = m.this.Y(this.f6096e, this.f);
            m mVar = m.this;
            this.f6095b = eVarY;
            this.c = 2;
            Object objA0 = mVar.a0(this);
            if (objA0 == objD) {
                return objD;
            }
            eVar = eVarY;
            obj = objA0;
            return kotlinx.coroutines.flow.g.p(kotlinx.coroutines.flow.g.v(kotlinx.coroutines.flow.g.x(kotlinx.coroutines.flow.g.n(kotlinx.coroutines.flow.g.x(eVar, obj, new a(m.this, null)), m.this.h, new b(null)), new live.hms.video.sdk.managers.r.a(null, null, 100, 3, null), new c(m.this, null)), new C0358d(m.this, null)), m.this.f6089e);
        }
    }

    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class e implements kotlinx.coroutines.flow.e<kotlin.q> {
        final /* synthetic */ kotlinx.coroutines.flow.e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.a f6103b;

        /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
        /* JADX INFO: compiled from: Emitters.kt */
        public static final class a<T> implements kotlinx.coroutines.flow.f {
            final /* synthetic */ kotlinx.coroutines.flow.f a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.u.c.a f6104b;

            /* JADX INFO: renamed from: live.hms.video.a.d.m$e$a$a, reason: collision with other inner class name */
            @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$getDegradationStatesForFlow$$inlined$filter$1$2", f = "TrackDegradation.kt", l = {224}, m = "emit")
            public static final class C0359a extends kotlin.t.j.a.d {
                /* synthetic */ Object a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f6105b;

                public C0359a(kotlin.t.d dVar) {
                    super(dVar);
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.f6105b |= RecyclerView.UNDEFINED_DURATION;
                    return a.this.b(null, this);
                }
            }

            public a(kotlinx.coroutines.flow.f fVar, kotlin.u.c.a aVar) {
                this.a = fVar;
                this.f6104b = aVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            public final Object b(Object obj, kotlin.t.d dVar) throws Throwable {
                C0359a c0359a;
                if (dVar instanceof C0359a) {
                    c0359a = (C0359a) dVar;
                    int i = c0359a.f6105b;
                    if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                        c0359a.f6105b = i - RecyclerView.UNDEFINED_DURATION;
                    } else {
                        c0359a = new C0359a(dVar);
                    }
                } else {
                    c0359a = new C0359a(dVar);
                }
                Object obj2 = c0359a.a;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i2 = c0359a.f6105b;
                if (i2 == 0) {
                    kotlin.m.b(obj2);
                    kotlinx.coroutines.flow.f fVar = this.a;
                    if (kotlin.t.j.a.b.a(this.f6104b.c() == DegradationRunState.RUNNING).booleanValue()) {
                        c0359a.f6105b = 1;
                        if (fVar.b(obj, c0359a) == objD) {
                            return objD;
                        }
                    }
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj2);
                }
                return kotlin.q.a;
            }
        }

        public e(kotlinx.coroutines.flow.e eVar, kotlin.u.c.a aVar) {
            this.a = eVar;
            this.f6103b = aVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object a(kotlinx.coroutines.flow.f<? super kotlin.q> fVar, kotlin.t.d dVar) {
            Object objA = this.a.a(new a(fVar, this.f6103b), dVar);
            return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: TrackDegradation.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$getDegradationStatesForFlow$1", f = "TrackDegradation.kt", l = {80}, m = "invokeSuspend")
    static final class f extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlin.q, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6106b;
        final /* synthetic */ long c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(long j, kotlin.t.d<? super f> dVar) {
            super(2, dVar);
            this.c = j;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlin.q qVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((f) create(qVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new f(this.c, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6106b;
            if (i == 0) {
                kotlin.m.b(obj);
                long j = this.c;
                this.f6106b = 1;
                if (y0.a(j, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: TrackDegradation.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$getDegradationStatesForFlow$3", f = "TrackDegradation.kt", l = {}, m = "invokeSuspend")
    static final class g extends kotlin.t.j.a.k implements kotlin.u.c.p<a, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6107b;
        /* synthetic */ Object c;

        g(kotlin.t.d<? super g> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(a aVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((g) create(aVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            g gVar = m.this.new g(dVar);
            gVar.c = obj;
            return gVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6107b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            HMSLogger.a(m.this.l, String.valueOf((a) this.c));
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: TrackDegradation.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation", f = "TrackDegradation.kt", l = {134}, m = "getInitialVideosToDisplay")
    static final class h extends kotlin.t.j.a.d {
        /* synthetic */ Object a;
        int c;

        h(kotlin.t.d<? super h> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return m.this.a0(this);
        }
    }

    /* JADX INFO: compiled from: TrackDegradation.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$statsJob$1", f = "TrackDegradation.kt", l = {40}, m = "invokeSuspend")
    static final class i extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6109b;

        i(kotlin.t.d<? super i> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((i) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return m.this.new i(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6109b;
            if (i == 0) {
                kotlin.m.b(obj);
                x xVar = m.this.f6088b;
                this.f6109b = 1;
                if (kotlinx.coroutines.flow.g.f(xVar, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: TrackDegradation.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.connection.degredation.TrackDegradation$ticker$1", f = "TrackDegradation.kt", l = {63}, m = "invokeSuspend")
    static final class j extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.flow.f<? super kotlin.q>, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6110b;
        private /* synthetic */ Object c;

        j(kotlin.t.d<? super j> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.flow.f<? super kotlin.q> fVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((j) create(fVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            j jVar = new j(dVar);
            jVar.c = obj;
            return jVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.flow.f fVar;
            kotlin.q qVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6110b;
            if (i == 0) {
                kotlin.m.b(obj);
                fVar = (kotlinx.coroutines.flow.f) this.c;
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                fVar = (kotlinx.coroutines.flow.f) this.c;
                kotlin.m.b(obj);
            }
            do {
                qVar = kotlin.q.a;
                this.c = fVar;
                this.f6110b = 1;
            } while (fVar.b(qVar, this) != objD);
            return objD;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public m(live.hms.video.a.d.f fVar, x<live.hms.video.a.d.i> xVar, long j2, long j3, o0 o0Var, int i2, int i3, kotlinx.coroutines.flow.e<live.hms.video.sdk.managers.local.muteonphonecall.a.C0382a> eVar, kotlin.u.c.l<? super Boolean, kotlin.q> lVar, kotlin.u.c.l<? super List<? extends live.hms.video.sdk.models.x>, kotlin.q> lVar2, live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(fVar, "videoTrackDegrader");
        kotlin.u.d.l.e(xVar, "packetStatistics");
        kotlin.u.d.l.e(o0Var, "givenScope");
        kotlin.u.d.l.e(eVar, "trackEmitterFlow");
        kotlin.u.d.l.e(lVar, "indicateSubscribeDegradationActive");
        kotlin.u.d.l.e(lVar2, "fireUpdates");
        kotlin.u.d.l.e(pVar, "store");
        this.a = fVar;
        this.f6088b = xVar;
        this.c = j2;
        this.d = j3;
        this.f6089e = o0Var;
        this.f = i2;
        this.g = i3;
        this.h = eVar;
        this.i = lVar;
        this.j = lVar2;
        this.k = pVar;
        this.l = "TrackDegradation";
        this.m = kotlinx.coroutines.j.d(p0.a(d1.a()), live.hms.video.utils.f.a(this.l), null, new i(null), 2, null);
        this.o = a.d.a;
    }

    private final kotlinx.coroutines.flow.e<a> L(kotlinx.coroutines.flow.e<kotlin.q> eVar) {
        return new b(eVar, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final live.hms.video.a.d.d N(live.hms.video.a.d.d dVar) {
        return live.hms.video.a.d.d.b(dVar, 0, dVar.d() / 2, 1, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a0(kotlin.t.d<? super live.hms.video.a.d.d> dVar) throws Throwable {
        h hVar;
        if (dVar instanceof h) {
            hVar = (h) dVar;
            int i2 = hVar.c;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                hVar.c = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                hVar = new h(dVar);
            }
        } else {
            hVar = new h(dVar);
        }
        Object objB = hVar.a;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = hVar.c;
        if (i3 == 0) {
            kotlin.m.b(objB);
            live.hms.video.a.d.f fVar = this.a;
            hVar.c = 1;
            objB = fVar.b(hVar);
            if (objB == objD) {
                return objD;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(objB);
        }
        int iIntValue = ((Number) objB).intValue();
        return new live.hms.video.a.d.d(iIntValue, iIntValue);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final live.hms.video.a.d.d j0(live.hms.video.a.d.d dVar) {
        return live.hms.video.a.d.d.b(dVar, 0, Math.min(dVar.c(), dVar.d() + 1), 1, null);
    }

    private final kotlinx.coroutines.flow.e<kotlin.q> m0() {
        return kotlinx.coroutines.flow.g.m(new j(null));
    }

    public final void T(live.hms.video.media.tracks.g gVar, live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(gVar, "track");
        kotlin.u.d.l.e(pVar, "store");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new c(gVar, pVar, this, null), 3, null);
    }

    public final Object W(long j2, kotlin.u.c.a<? extends DegradationRunState> aVar, kotlin.t.d<? super z1> dVar) {
        return kotlinx.coroutines.h.g(this.f6089e.j(), new d(j2, aVar, null), dVar);
    }

    public final kotlinx.coroutines.flow.e<a> Y(long j2, kotlin.u.c.a<? extends DegradationRunState> aVar) {
        kotlin.u.d.l.e(aVar, "degradationRunState");
        return kotlinx.coroutines.flow.g.u(L(new e(kotlinx.coroutines.flow.g.u(m0(), new f(j2, null)), aVar)), new g(null));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        z1.a.a(this.m, null, 1, null);
        p0.c(this.f6089e, null, 1, null);
    }

    public final boolean i0(live.hms.video.a.d.d dVar) {
        kotlin.u.d.l.e(dVar, "videosToDisplay");
        return dVar.d() == dVar.c();
    }
}

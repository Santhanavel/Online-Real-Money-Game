package live.hms.video.e;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.w;
import kotlinx.coroutines.o0;
import live.hms.video.error.HMSException;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.sdk.models.enums.HMSAnalyticsEventLevel;
import live.hms.video.services.LogAlarmManager;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: HMSSDK.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h {
    private final live.hms.video.media.settings.e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSAnalyticsEventLevel f6163b;
    private final HMSLogger.LogLevel c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final live.hms.video.media.settings.c f6164e;
    private final kotlinx.coroutines.g3.b f;
    private final p g;
    private final o h;

    /* JADX INFO: compiled from: HMSSDK.kt */
    public static final class a {
        private final Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private live.hms.video.media.settings.e f6165b;
        private live.hms.video.media.settings.c c;
        private HMSLogger.LogLevel d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private HMSAnalyticsEventLevel f6166e;
        private boolean f;

        public a(Context context) {
            kotlin.u.d.l.e(context, PaymentConstants.LogCategory.CONTEXT);
            this.a = context;
            this.f6165b = new live.hms.video.media.settings.e.a().b();
            this.c = new live.hms.video.media.settings.c(0L, false, null, 7, null);
            this.d = HMSLogger.a.d();
            this.f6166e = HMSAnalyticsEventLevel.INFO;
            this.f = true;
        }

        public final h a() {
            return new h(this.f6165b, this.f6166e, this.d, this.f, this.a, this.c);
        }

        public final a b(live.hms.video.media.settings.e eVar) {
            kotlin.u.d.l.e(eVar, "trackSettings");
            this.f6165b = eVar;
            return this;
        }
    }

    /* JADX INFO: compiled from: HMSSDK.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.HMSSDK$join$1", f = "HMSSDK.kt", l = {410, 76}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6167b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6168e;
        int f;
        final /* synthetic */ live.hms.video.sdk.models.b h;
        final /* synthetic */ i i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(live.hms.video.sdk.models.b bVar, i iVar, kotlin.t.d<? super b> dVar) {
            super(2, dVar);
            this.h = bVar;
            this.i = iVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return h.this.new b(this.h, this.i, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.g3.b bVar;
            h hVar;
            live.hms.video.sdk.models.b bVar2;
            i iVar;
            kotlinx.coroutines.g3.b bVar3;
            Throwable th;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    bVar = h.this.f;
                    hVar = h.this;
                    live.hms.video.sdk.models.b bVar4 = this.h;
                    i iVar2 = this.i;
                    this.f6167b = bVar;
                    this.c = hVar;
                    this.d = bVar4;
                    this.f6168e = iVar2;
                    this.f = 1;
                    if (bVar.a(null, this) == objD) {
                        return objD;
                    }
                    bVar2 = bVar4;
                    iVar = iVar2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar3 = (kotlinx.coroutines.g3.b) this.f6167b;
                        try {
                            kotlin.m.b(obj);
                            kotlin.q qVar = kotlin.q.a;
                            bVar3.b(null);
                            return kotlin.q.a;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar3.b(null);
                            throw th;
                        }
                    }
                    iVar = (i) this.f6168e;
                    bVar2 = (live.hms.video.sdk.models.b) this.d;
                    hVar = (h) this.c;
                    kotlinx.coroutines.g3.b bVar5 = (kotlinx.coroutines.g3.b) this.f6167b;
                    kotlin.m.b(obj);
                    bVar = bVar5;
                }
                o oVar = hVar.h;
                this.f6167b = bVar;
                this.c = null;
                this.d = null;
                this.f6168e = null;
                this.f = 2;
                if (oVar.A0(bVar2, iVar, this) == objD) {
                    return objD;
                }
                bVar3 = bVar;
                kotlin.q qVar2 = kotlin.q.a;
                bVar3.b(null);
                return kotlin.q.a;
            } catch (Throwable th3) {
                bVar3 = bVar;
                th = th3;
                bVar3.b(null);
                throw th;
            }
        }
    }

    /* JADX INFO: compiled from: HMSSDK.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.HMSSDK$leave$1", f = "HMSSDK.kt", l = {410, 87}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6169b;
        Object c;
        int d;
        final /* synthetic */ live.hms.video.e.d f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(live.hms.video.e.d dVar, kotlin.t.d<? super c> dVar2) {
            super(2, dVar2);
            this.f = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return h.this.new c(this.f, dVar);
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0061  */
        /* JADX WARN: Code duplicated, block: B:28:0x0062 A[Catch: HMSException -> 0x006e, TryCatch #2 {HMSException -> 0x006e, blocks: (B:25:0x005a, B:28:0x0062, B:31:0x006a, B:32:0x006d, B:14:0x0029, B:17:0x0031), top: B:44:0x0009 }] */
        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.g3.b bVar;
            h hVar;
            kotlinx.coroutines.g3.b bVar2;
            Throwable th;
            live.hms.video.e.d dVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.d;
            try {
                try {
                    if (i == 0) {
                        kotlin.m.b(obj);
                        bVar = h.this.f;
                        hVar = h.this;
                        this.f6169b = bVar;
                        this.c = hVar;
                        this.d = 1;
                        if (bVar.a(null, this) == objD) {
                            return objD;
                        }
                    } else {
                        if (i != 1) {
                            if (i != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            bVar2 = (kotlinx.coroutines.g3.b) this.f6169b;
                            try {
                                kotlin.m.b(obj);
                                kotlin.q qVar = kotlin.q.a;
                                bVar2.b(null);
                                dVar = this.f;
                                if (dVar == null) {
                                    dVar.onSuccess();
                                }
                                return kotlin.q.a;
                            } catch (Throwable th2) {
                                th = th2;
                                bVar2.b(null);
                                throw th;
                            }
                        }
                        hVar = (h) this.c;
                        kotlinx.coroutines.g3.b bVar3 = (kotlinx.coroutines.g3.b) this.f6169b;
                        kotlin.m.b(obj);
                        bVar = bVar3;
                    }
                    o oVar = hVar.h;
                    this.f6169b = bVar;
                    this.c = null;
                    this.d = 2;
                    if (oVar.B0(this) == objD) {
                        return objD;
                    }
                    bVar2 = bVar;
                    kotlin.q qVar2 = kotlin.q.a;
                    bVar2.b(null);
                    dVar = this.f;
                    if (dVar == null) {
                        dVar.onSuccess();
                    }
                    return kotlin.q.a;
                } catch (Throwable th3) {
                    bVar2 = bVar;
                    th = th3;
                    bVar2.b(null);
                    throw th;
                }
            } catch (HMSException e2) {
                live.hms.video.e.d dVar2 = this.f;
                if (dVar2 == null) {
                    throw e2;
                }
                dVar2.f(e2);
            }
        }
    }

    /* JADX INFO: compiled from: HMSSDK.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.HMSSDK$preview$1", f = "HMSSDK.kt", l = {410, 63}, m = "invokeSuspend")
    static final class d extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6171b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6172e;
        int f;
        final /* synthetic */ live.hms.video.sdk.models.b h;
        final /* synthetic */ g i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(live.hms.video.sdk.models.b bVar, g gVar, kotlin.t.d<? super d> dVar) {
            super(2, dVar);
            this.h = bVar;
            this.i = gVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((d) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return h.this.new d(this.h, this.i, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlinx.coroutines.g3.b bVar;
            h hVar;
            live.hms.video.sdk.models.b bVar2;
            g gVar;
            kotlinx.coroutines.g3.b bVar3;
            Throwable th;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    bVar = h.this.f;
                    hVar = h.this;
                    live.hms.video.sdk.models.b bVar4 = this.h;
                    g gVar2 = this.i;
                    this.f6171b = bVar;
                    this.c = hVar;
                    this.d = bVar4;
                    this.f6172e = gVar2;
                    this.f = 1;
                    if (bVar.a(null, this) == objD) {
                        return objD;
                    }
                    bVar2 = bVar4;
                    gVar = gVar2;
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        bVar3 = (kotlinx.coroutines.g3.b) this.f6171b;
                        try {
                            kotlin.m.b(obj);
                            kotlin.q qVar = kotlin.q.a;
                            bVar3.b(null);
                            return kotlin.q.a;
                        } catch (Throwable th2) {
                            th = th2;
                            bVar3.b(null);
                            throw th;
                        }
                    }
                    gVar = (g) this.f6172e;
                    bVar2 = (live.hms.video.sdk.models.b) this.d;
                    hVar = (h) this.c;
                    kotlinx.coroutines.g3.b bVar5 = (kotlinx.coroutines.g3.b) this.f6171b;
                    kotlin.m.b(obj);
                    bVar = bVar5;
                }
                o oVar = hVar.h;
                this.f6171b = bVar;
                this.c = null;
                this.d = null;
                this.f6172e = null;
                this.f = 2;
                if (oVar.F0(bVar2, gVar, this) == objD) {
                    return objD;
                }
                bVar3 = bVar;
                kotlin.q qVar2 = kotlin.q.a;
                bVar3.b(null);
                return kotlin.q.a;
            } catch (Throwable th3) {
                bVar3 = bVar;
                th = th3;
                bVar3.b(null);
                throw th;
            }
        }
    }

    public h(live.hms.video.media.settings.e eVar, HMSAnalyticsEventLevel hMSAnalyticsEventLevel, HMSLogger.LogLevel logLevel, boolean z, Context context, live.hms.video.media.settings.c cVar) {
        kotlin.u.d.l.e(eVar, "hmsSettings");
        kotlin.u.d.l.e(hMSAnalyticsEventLevel, "hmsAnalyticsEventLevel");
        kotlin.u.d.l.e(logLevel, "hmsWebRtcLogLevel");
        kotlin.u.d.l.e(context, "applicationContext");
        kotlin.u.d.l.e(cVar, "hmsLogSettings");
        this.a = eVar;
        this.f6163b = hMSAnalyticsEventLevel;
        this.c = logLevel;
        this.d = context;
        this.f6164e = cVar;
        this.f = kotlinx.coroutines.g3.d.b(false, 1, null);
        this.g = new p(null, null, 3, null);
        this.h = new o(this.d, this.a, this.f6164e, this.g, this.f6163b);
        HMSLogger.a.l(this.f6164e.a());
        HMSLogger.a.m(this.c);
        o();
    }

    public static /* synthetic */ void A(h hVar, live.hms.video.e.d dVar, Intent intent, Notification notification, int i, Object obj) {
        if ((i & 4) != 0) {
            notification = null;
        }
        hVar.z(dVar, intent, notification);
    }

    private final void o() {
        if (this.f6164e.c()) {
            live.hms.video.utils.p.a.l(this.d);
            new LogAlarmManager().b(this.d, this.f6164e.b());
        }
    }

    public final void B(live.hms.video.sdk.models.c cVar, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.W0(cVar, dVar);
    }

    public final void C(live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.X0(dVar);
    }

    public final void D(live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.Y0(dVar);
    }

    public final void a(live.hms.video.sdk.models.p pVar, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(pVar, "request");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.J0(pVar, dVar);
    }

    public final void d(e eVar) {
        kotlin.u.d.l.e(eVar, "observer");
        this.h.R0(eVar);
    }

    public final void e(String str, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(str, "metadata");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.m0(str, dVar);
    }

    public final void f(String str, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(str, "name");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.n0(str, dVar);
    }

    public final void g(live.hms.video.sdk.models.l lVar, live.hms.video.sdk.models.z.b bVar, boolean z, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(lVar, "forPeer");
        kotlin.u.d.l.e(bVar, "toRole");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.K0(lVar, bVar, z, dVar);
    }

    public final void h(live.hms.video.media.tracks.i iVar, boolean z, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(iVar, "forRemoteTrack");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.o0(iVar, z, dVar);
    }

    public final void i(boolean z, HMSTrackType hMSTrackType, String str, List<live.hms.video.sdk.models.z.b> list, live.hms.video.e.d dVar) {
        ArrayList arrayList;
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        o oVar = this.h;
        if (list == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(kotlin.collections.p.r(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(((live.hms.video.sdk.models.z.b) it.next()).a());
            }
            arrayList = arrayList2;
        }
        oVar.p0(z, hMSTrackType, str, arrayList, dVar);
    }

    public final void j(String str, boolean z, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(str, "reason");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.q0(str, z, dVar);
    }

    public final live.hms.video.sdk.models.h k() {
        return this.g.n();
    }

    public final live.hms.video.sdk.models.n[] l() {
        return this.g.t();
    }

    public final List<live.hms.video.sdk.models.z.b> m() {
        return w.a0(this.g.w().values());
    }

    public final live.hms.video.sdk.models.q n() {
        return this.g.A();
    }

    public final boolean p() {
        return this.h.z0();
    }

    public final void q(live.hms.video.sdk.models.b bVar, i iVar) {
        kotlin.u.d.l.e(bVar, PaymentConstants.Category.CONFIG);
        kotlin.u.d.l.e(iVar, "hmsUpdateListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new b(bVar, iVar, null), 3, null);
    }

    public final void r(live.hms.video.e.d dVar) {
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new c(dVar, null), 3, null);
    }

    public final void s(live.hms.video.sdk.models.b bVar, g gVar) {
        kotlin.u.d.l.e(bVar, PaymentConstants.Category.CONFIG);
        kotlin.u.d.l.e(gVar, "listener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new d(bVar, gVar, null), 3, null);
    }

    public final void t(live.hms.video.sdk.models.n nVar, String str, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(nVar, "peer");
        kotlin.u.d.l.e(str, "reason");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.I0(nVar, str, dVar);
    }

    public final void u(String str, String str2, f fVar) {
        kotlin.u.d.l.e(str, "message");
        kotlin.u.d.l.e(str2, "type");
        kotlin.u.d.l.e(fVar, "hmsMessageResultListener");
        this.h.O0(str2, str, fVar);
    }

    public final void v(String str, String str2, live.hms.video.sdk.models.l lVar, f fVar) {
        kotlin.u.d.l.e(str, "message");
        kotlin.u.d.l.e(str2, "type");
        kotlin.u.d.l.e(lVar, "peerTo");
        kotlin.u.d.l.e(fVar, "hmsMessageResultListener");
        this.h.P0(str2, str, lVar, fVar);
    }

    public final void w(String str, String str2, List<live.hms.video.sdk.models.z.b> list, f fVar) {
        kotlin.u.d.l.e(str, "message");
        kotlin.u.d.l.e(str2, "type");
        kotlin.u.d.l.e(list, "hmsRolesTo");
        kotlin.u.d.l.e(fVar, "hmsMessageResultListener");
        this.h.N0(str2, str, list, fVar);
    }

    public final void x(live.hms.video.sdk.models.c cVar, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(cVar, PaymentConstants.Category.CONFIG);
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.T0(cVar, dVar);
    }

    public final void y(live.hms.video.sdk.models.m mVar, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(mVar, PaymentConstants.Category.CONFIG);
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.U0(mVar, dVar);
    }

    public final void z(live.hms.video.e.d dVar, Intent intent, Notification notification) {
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        this.h.V0(dVar, intent, notification);
    }
}

package live.hms.video.e;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import androidx.recyclerview.widget.RecyclerView;
import com.google.gson.JsonObject;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlinx.coroutines.d1;
import kotlinx.coroutines.k2;
import kotlinx.coroutines.v0;
import kotlinx.coroutines.y0;
import kotlinx.coroutines.z1;
import live.hms.video.audio.BluetoothErrorType;
import live.hms.video.audio.HMSAudioManager;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.sdk.managers.DegradationRunState;
import live.hms.video.sdk.models.EVENT_TYPE;
import live.hms.video.sdk.models.enums.HMSAnalyticsEventLevel;
import live.hms.video.sdk.models.enums.HMSMessageRecipientType;
import live.hms.video.sdk.models.enums.HMSPeerUpdate;
import live.hms.video.sdk.models.enums.HMSTrackUpdate;
import live.hms.video.sdk.models.enums.RetrySchedulerState;
import live.hms.video.transport.models.TransportState;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: SDKDelegate.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o {
    private final live.hms.video.sdk.managers.i A;
    private final live.hms.video.sdk.managers.g B;
    private final live.hms.video.sdk.managers.l C;
    private final live.hms.video.sdk.managers.m D;
    private final live.hms.video.sdk.managers.n E;
    private final live.hms.video.sdk.managers.h F;
    private final live.hms.video.sdk.managers.s G;
    private final live.hms.video.sdk.managers.p H;
    private final live.hms.video.sdk.managers.q I;
    private final live.hms.video.sdk.managers.c J;
    private final live.hms.video.e.t K;
    private final live.hms.video.sdk.managers.d L;
    private final live.hms.video.sdk.managers.o M;
    private final live.hms.video.a.d.q N;
    private final live.hms.video.sdk.managers.r O;
    private final kotlinx.coroutines.flow.x<live.hms.video.a.d.i> P;
    private final live.hms.video.e.l Q;
    private final live.hms.video.e.n R;
    private final kotlin.f S;
    private boolean T;
    private boolean U;
    private boolean V;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final live.hms.video.media.settings.e f6186b;
    private final live.hms.video.e.p c;
    private final live.hms.video.e.r d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private v0<kotlin.q> f6187e;
    private final AtomicBoolean f;
    private live.hms.video.signal.c.b g;
    private final kotlin.f h;
    private final live.hms.video.a.d.j i;
    private final live.hms.video.sdk.managers.local.muteonphonecall.a j;
    private final live.hms.video.a.h.c k;
    private final p0 l;
    private final kotlin.f m;
    private final kotlin.f n;
    private TransportState o;
    private final kotlin.f p;
    private live.hms.video.e.i q;
    private live.hms.video.e.g r;
    private live.hms.video.e.j s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f6188t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final live.hms.video.sdk.managers.a f6189u;
    private final live.hms.video.sdk.managers.b v;
    private final live.hms.video.sdk.managers.e w;
    private final live.hms.video.sdk.managers.f x;
    private final live.hms.video.sdk.managers.j y;
    private final live.hms.video.sdk.managers.k z;

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate", f = "SDKDelegate.kt", l = {640, 651}, m = "applyRoleSettings")
    static final class a extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6190b;
        /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6191e;

        a(kotlin.t.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f6191e |= RecyclerView.UNDEFINED_DURATION;
            return o.this.l0(null, this);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class a0 extends kotlin.u.d.m implements kotlin.u.c.a<Boolean> {
        a0() {
            super(0);
        }

        public final boolean a() {
            return o.this.T;
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ Boolean c() {
            return Boolean.valueOf(a());
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<Boolean> {
        b() {
            super(0);
        }

        public final boolean a() {
            return o.this.f.get();
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ Boolean c() {
            return Boolean.valueOf(a());
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$send$1", f = "SDKDelegate.kt", l = {1085}, m = "invokeSuspend")
    static final class b0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6192b;
        final /* synthetic */ live.hms.video.sdk.models.i c;
        final /* synthetic */ o d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.e.f f6193e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b0(live.hms.video.sdk.models.i iVar, o oVar, live.hms.video.e.f fVar, kotlin.t.d<? super b0> dVar) {
            super(2, dVar);
            this.c = iVar;
            this.d = oVar;
            this.f6193e = fVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b0) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new b0(this.c, this.d, this.f6193e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6192b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = this.c.b().b().iterator();
                    while (it.hasNext()) {
                        arrayList.add(((live.hms.video.sdk.models.z.b) it.next()).a());
                    }
                    live.hms.video.sdk.models.k.a aVar = new live.hms.video.sdk.models.k.a(this.c.a(), this.c.e());
                    live.hms.video.sdk.models.l lVarA = this.c.b().a();
                    live.hms.video.signal.d.c.a.q qVar = new live.hms.video.signal.d.c.a.q(aVar, lVarA == null ? null : lVarA.i(), arrayList);
                    live.hms.video.f.b bVarX0 = this.d.x0();
                    this.f6192b = 1;
                    if (bVarX0.l(qVar, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.f6193e.l(this.c);
            } catch (HMSException e2) {
                this.f6193e.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$changeMetadata$1", f = "SDKDelegate.kt", l = {1235}, m = "invokeSuspend")
    static final class c extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6194b;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.e.d f6195e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(String str, live.hms.video.e.d dVar, kotlin.t.d<? super c> dVar2) {
            super(2, dVar2);
            this.d = str;
            this.f6195e = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((c) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new c(this.d, this.f6195e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6194b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    String str = this.d;
                    this.f6194b = 1;
                    if (bVarX0.j(str, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                live.hms.video.sdk.models.h hVarN = o.this.c.n();
                if (hVarN != null) {
                    hVarN.n(this.d);
                    o.this.r0(kotlin.collections.n.d(new live.hms.video.sdk.models.x.f(HMSPeerUpdate.METADATA_CHANGED, hVarN)));
                }
                this.f6195e.onSuccess();
            } catch (HMSException e2) {
                this.f6195e.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$startHLSStreaming$1", f = "SDKDelegate.kt", l = {1168}, m = "invokeSuspend")
    static final class c0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6196b;
        final /* synthetic */ live.hms.video.sdk.models.c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.e.d f6197e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c0(live.hms.video.sdk.models.c cVar, live.hms.video.e.d dVar, kotlin.t.d<? super c0> dVar2) {
            super(2, dVar2);
            this.d = cVar;
            this.f6197e = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((c0) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new c0(this.d, this.f6197e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6196b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    live.hms.video.sdk.models.c cVar = this.d;
                    this.f6196b = 1;
                    if (bVarX0.i(cVar, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.f6197e.onSuccess();
            } catch (HMSException e2) {
                this.f6197e.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$changeName$1", f = "SDKDelegate.kt", l = {1213}, m = "invokeSuspend")
    static final class d extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6198b;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.e.d f6199e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(String str, live.hms.video.e.d dVar, kotlin.t.d<? super d> dVar2) {
            super(2, dVar2);
            this.d = str;
            this.f6199e = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((d) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new d(this.d, this.f6199e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6198b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    String str = this.d;
                    this.f6198b = 1;
                    if (bVarX0.c(str, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                live.hms.video.sdk.models.h hVarN = o.this.c.n();
                if (hVarN != null) {
                    hVarN.o(this.d);
                    o.this.r0(kotlin.collections.n.d(new live.hms.video.sdk.models.x.f(HMSPeerUpdate.NAME_CHANGED, hVarN)));
                }
                this.f6199e.onSuccess();
            } catch (HMSException e2) {
                this.f6199e.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$startRtmpOrRecording$1", f = "SDKDelegate.kt", l = {1152}, m = "invokeSuspend")
    static final class d0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6200b;
        final /* synthetic */ live.hms.video.sdk.models.m d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.e.d f6201e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d0(live.hms.video.sdk.models.m mVar, live.hms.video.e.d dVar, kotlin.t.d<? super d0> dVar2) {
            super(2, dVar2);
            this.d = mVar;
            this.f6201e = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((d0) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new d0(this.d, this.f6201e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6200b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    live.hms.video.sdk.models.m mVar = this.d;
                    this.f6200b = 1;
                    if (bVarX0.h(mVar, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.f6201e.onSuccess();
            } catch (HMSException e2) {
                this.f6201e.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$changeTrackState$1", f = "SDKDelegate.kt", l = {1122}, m = "invokeSuspend")
    static final class e extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6202b;
        int c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.media.tracks.i f6203e;
        final /* synthetic */ live.hms.video.e.d f;
        final /* synthetic */ boolean g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e(live.hms.video.media.tracks.i iVar, live.hms.video.e.d dVar, boolean z, kotlin.t.d<? super e> dVar2) {
            super(2, dVar2);
            this.f6203e = iVar;
            this.f = dVar;
            this.g = z;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((e) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new e(this.f6203e, this.f, this.g, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            live.hms.video.e.d dVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.c;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.sdk.models.l lVarR = o.this.c.r(this.f6203e.e());
                    if (lVarR != null) {
                        o oVar = o.this;
                        live.hms.video.media.tracks.i iVar = this.f6203e;
                        boolean z = this.g;
                        live.hms.video.e.d dVar2 = this.f;
                        live.hms.video.f.b bVarX0 = oVar.x0();
                        String strI = lVarR.i();
                        boolean z2 = z;
                        this.f6202b = dVar2;
                        this.c = 1;
                        if (bVarX0.b(iVar, strI, z2, this) == objD) {
                            return objD;
                        }
                        dVar = dVar2;
                    }
                    return kotlin.q.a;
                }
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (live.hms.video.e.d) this.f6202b;
                kotlin.m.b(obj);
                dVar.onSuccess();
            } catch (HMSException e2) {
                this.f.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$startScreenshare$1", f = "SDKDelegate.kt", l = {430, 437}, m = "invokeSuspend")
    static final class e0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6204b;
        final /* synthetic */ Intent d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Notification f6205e;
        final /* synthetic */ live.hms.video.e.d f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        e0(Intent intent, Notification notification, live.hms.video.e.d dVar, kotlin.t.d<? super e0> dVar2) {
            super(2, dVar2);
            this.d = intent;
            this.f6205e = notification;
            this.f = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((e0) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new e0(this.d, this.f6205e, this.f, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            live.hms.video.sdk.models.z.d dVarD;
            live.hms.video.sdk.models.z.g gVarC;
            Integer numC;
            live.hms.video.sdk.models.z.d dVarD2;
            live.hms.video.sdk.models.z.g gVarC2;
            Integer numC2;
            live.hms.video.sdk.models.z.d dVarD3;
            live.hms.video.sdk.models.z.g gVarC3;
            Integer numC3;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6204b;
            if (i != 0) {
                if (i == 1) {
                    kotlin.m.b(obj);
                } else {
                    if (i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                return kotlin.q.a;
            }
            kotlin.m.b(obj);
            live.hms.video.sdk.models.z.b bVarV = o.this.c.v();
            live.hms.video.media.settings.e.a aVar = new live.hms.video.media.settings.e.a();
            HMSVideoTrackSettings.a aVar2 = new HMSVideoTrackSettings.a();
            int iIntValue = 30;
            if (bVarV != null && (dVarD3 = bVarV.d()) != null && (gVarC3 = dVarD3.c()) != null && (numC3 = kotlin.t.j.a.b.c(gVarC3.c())) != null) {
                iIntValue = numC3.intValue();
            }
            aVar2.e(iIntValue);
            int iIntValue2 = 1920;
            if (bVarV != null && (dVarD2 = bVarV.d()) != null && (gVarC2 = dVarD2.c()) != null && (numC2 = kotlin.t.j.a.b.c(gVarC2.e())) != null) {
                iIntValue2 = numC2.intValue();
            }
            int iIntValue3 = 1080;
            if (bVarV != null && (dVarD = bVarV.d()) != null && (gVarC = dVarD.c()) != null && (numC = kotlin.t.j.a.b.c(gVarC.d())) != null) {
                iIntValue3 = numC.intValue();
            }
            aVar2.f(new live.hms.video.media.settings.f(iIntValue2, iIntValue3));
            aVar.c(aVar2.a());
            live.hms.video.media.settings.e eVarB = aVar.b();
            live.hms.video.f.b bVarX0 = o.this.x0();
            Context context = o.this.a;
            Intent intent = this.d;
            Notification notification = this.f6205e;
            this.f6204b = 1;
            obj = bVarX0.t(context, eVarB, intent, notification, this);
            if (obj == objD) {
                return objD;
            }
            live.hms.video.media.tracks.i iVar = (live.hms.video.media.tracks.i) obj;
            if (iVar != null) {
                o oVar = o.this;
                live.hms.video.e.d dVar = this.f;
                this.f6204b = 2;
                if (oVar.H0(iVar, dVar, this) == objD) {
                    return objD;
                }
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$changeTrackState$2", f = "SDKDelegate.kt", l = {1138}, m = "invokeSuspend")
    static final class f extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6206b;
        final /* synthetic */ boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ HMSTrackType f6207e;
        final /* synthetic */ String f;
        final /* synthetic */ List<String> g;
        final /* synthetic */ live.hms.video.e.d h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        f(boolean z, HMSTrackType hMSTrackType, String str, List<String> list, live.hms.video.e.d dVar, kotlin.t.d<? super f> dVar2) {
            super(2, dVar2);
            this.d = z;
            this.f6207e = hMSTrackType;
            this.f = str;
            this.g = list;
            this.h = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((f) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new f(this.d, this.f6207e, this.f, this.g, this.h, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6206b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    boolean z = this.d;
                    HMSTrackType hMSTrackType = this.f6207e;
                    String str = this.f;
                    List<String> list = this.g;
                    String strO = o.this.c.o();
                    this.f6206b = 1;
                    if (bVarX0.e(z, hMSTrackType, str, list, strO, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.h.onSuccess();
            } catch (HMSException e2) {
                this.h.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$statsFlow$1", f = "SDKDelegate.kt", l = {}, m = "invokeSuspend")
    static final class f0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.flow.f<? super live.hms.video.a.d.i>, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6208b;

        f0(kotlin.t.d<? super f0> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.flow.f<? super live.hms.video.a.d.i> fVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((f0) create(fVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new f0(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6208b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            o.this.N.c(true);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$endRoom$1", f = "SDKDelegate.kt", l = {1108, 1109}, m = "invokeSuspend")
    static final class g extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6209b;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f6210e;
        final /* synthetic */ live.hms.video.e.d f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        g(String str, boolean z, live.hms.video.e.d dVar, kotlin.t.d<? super g> dVar2) {
            super(2, dVar2);
            this.d = str;
            this.f6210e = z;
            this.f = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((g) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new g(this.d, this.f6210e, this.f, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6209b;
            try {
                if (i != 0) {
                    if (i == 1) {
                        kotlin.m.b(obj);
                    } else {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.m.b(obj);
                    }
                    this.f.onSuccess();
                    return kotlin.q.a;
                }
                kotlin.m.b(obj);
                live.hms.video.f.b bVarX0 = o.this.x0();
                String str = this.d;
                boolean z = this.f6210e;
                this.f6209b = 1;
                obj = bVarX0.f(str, z, this);
                if (obj == objD) {
                    return objD;
                }
                if (((Boolean) obj).booleanValue()) {
                    o oVar = o.this;
                    this.f6209b = 2;
                    if (oVar.B0(this) == objD) {
                        return objD;
                    }
                    this.f.onSuccess();
                }
            } catch (HMSException e2) {
                this.f.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$statsFlow$2", f = "SDKDelegate.kt", l = {}, m = "invokeSuspend")
    static final class g0 extends kotlin.t.j.a.k implements kotlin.u.c.q<kotlinx.coroutines.flow.f<? super live.hms.video.a.d.i>, Throwable, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6211b;

        g0(kotlin.t.d<? super g0> dVar) {
            super(3, dVar);
        }

        @Override // kotlin.u.c.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object e(kotlinx.coroutines.flow.f<? super live.hms.video.a.d.i> fVar, Throwable th, kotlin.t.d<? super kotlin.q> dVar) {
            return o.this.new g0(dVar).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            kotlin.coroutines.intrinsics.c.d();
            if (this.f6211b != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
            o.this.N.c(false);
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$fireUpdates$2", f = "SDKDelegate.kt", l = {378}, m = "invokeSuspend")
    static final class h extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6212b;

        h(kotlin.t.d<? super h> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((h) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new h(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6212b;
            if (i == 0) {
                kotlin.m.b(obj);
                o oVar = o.this;
                this.f6212b = 1;
                if (oVar.B0(this) == objD) {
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

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$stopHLSStreaming$1", f = "SDKDelegate.kt", l = {1184}, m = "invokeSuspend")
    static final class h0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6213b;
        final /* synthetic */ live.hms.video.sdk.models.c d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.e.d f6214e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        h0(live.hms.video.sdk.models.c cVar, live.hms.video.e.d dVar, kotlin.t.d<? super h0> dVar2) {
            super(2, dVar2);
            this.d = cVar;
            this.f6214e = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((h0) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new h0(this.d, this.f6214e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6213b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    live.hms.video.sdk.models.c cVar = this.d;
                    this.f6213b = 1;
                    if (bVarX0.a(cVar, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.f6214e.onSuccess();
            } catch (HMSException e2) {
                this.f6214e.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate", f = "SDKDelegate.kt", l = {510, 512}, m = "getLocalTracksByRoleAndApplySettings")
    static final class i extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6215b;
        /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6216e;

        i(kotlin.t.d<? super i> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f6216e |= RecyclerView.UNDEFINED_DURATION;
            return o.this.u0(this);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$stopRtmpAndRecording$1", f = "SDKDelegate.kt", l = {1198}, m = "invokeSuspend")
    static final class i0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6217b;
        final /* synthetic */ live.hms.video.e.d d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        i0(live.hms.video.e.d dVar, kotlin.t.d<? super i0> dVar2) {
            super(2, dVar2);
            this.d = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((i0) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new i0(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6217b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    this.f6217b = 1;
                    if (bVarX0.d(this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.d.onSuccess();
            } catch (HMSException e2) {
                this.d.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class j extends kotlin.u.d.m implements kotlin.u.c.a<HMSAudioManager> {
        j() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final HMSAudioManager c() {
            return new HMSAudioManager(o.this.a, o.this.x0().v());
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$stopScreenshare$1", f = "SDKDelegate.kt", l = {451}, m = "invokeSuspend")
    static final class j0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6218b;
        final /* synthetic */ live.hms.video.e.d d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        j0(live.hms.video.e.d dVar, kotlin.t.d<? super j0> dVar2) {
            super(2, dVar2);
            this.d = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((j0) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new j0(this.d, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6218b;
            if (i == 0) {
                kotlin.m.b(obj);
                live.hms.video.f.b bVarX0 = o.this.x0();
                this.f6218b = 1;
                if (bVarX0.m(this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            o.this.S0(false);
            this.d.onSuccess();
            live.hms.video.sdk.models.h hVarN = o.this.c.n();
            if (hVarN != null) {
                o oVar = o.this;
                List<live.hms.video.media.tracks.i> listC = hVarN.c();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listC) {
                    if (kotlin.t.j.a.b.a(kotlin.u.d.l.a(((live.hms.video.media.tracks.i) obj2).c(), PaymentConstants.Event.SCREEN)).booleanValue()) {
                        arrayList.add(obj2);
                    }
                }
                if (!arrayList.isEmpty()) {
                    live.hms.video.media.tracks.i iVar = (live.hms.video.media.tracks.i) kotlin.collections.m.G(arrayList);
                    hVarN.c().remove(iVar);
                    oVar.r0(kotlin.collections.o.e(new live.hms.video.sdk.models.x.h(HMSTrackUpdate.TRACK_REMOVED, iVar, hVarN)));
                }
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class k extends kotlin.u.d.m implements kotlin.u.c.a<live.hms.video.e.k> {
        k() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final live.hms.video.e.k c() {
            return new live.hms.video.e.k(o.this.x0().v(), o.this.c);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    public static final class k0 implements live.hms.video.b.f {
        k0() {
        }

        @Override // live.hms.video.b.f
        public void a(long j, String str, long j2, long j3, boolean z) {
            kotlin.u.d.l.e(str, "trackId");
            o.this.x0().v().f(live.hms.video.b.b.a.m(j, str, j2, j3, z));
        }

        @Override // live.hms.video.b.f
        public void flush() {
            o.this.x0().v().d();
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate", f = "SDKDelegate.kt", l = {548, 575}, m = "initLocalTracks")
    static final class l extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6219b;
        Object c;
        Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        Object f6220e;
        /* synthetic */ Object f;
        int h;

        l(kotlin.t.d<? super l> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f = obj;
            this.h |= RecyclerView.UNDEFINED_DURATION;
            return o.this.y0(null, this);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$tearDownSDKDelegate$2", f = "SDKDelegate.kt", l = {910}, m = "invokeSuspend")
    static final class l0 extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6221b;

        /* JADX INFO: compiled from: SDKDelegate.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$tearDownSDKDelegate$2$1", f = "SDKDelegate.kt", l = {915}, m = "invokeSuspend")
        static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6222b;
            final /* synthetic */ o c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(o oVar, kotlin.t.d<? super a> dVar) {
                super(2, dVar);
                this.c = oVar;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                return new a(this.c, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f6222b;
                if (i == 0) {
                    kotlin.m.b(obj);
                    HMSLogger.a("SDKDelegate", "tearDownSDKDelegate");
                    this.c.Q.close();
                    this.c.R.close();
                    this.c.O.close();
                    live.hms.video.a.d.j jVar = this.c.i;
                    this.f6222b = 1;
                    if (live.hms.video.a.d.j.g(jVar, 0L, this, 1, null) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.c.t0().j();
                this.c.c.e();
                this.c.s0().o();
                this.c.f6189u.close();
                this.c.T = false;
                this.c.U = false;
                this.c.f6188t = false;
                this.c.q = null;
                this.c.r = null;
                this.c.s = null;
                this.c.R0(null);
                this.c.g = null;
                this.c.f.set(false);
                this.c.w0().close();
                return kotlin.q.a;
            }
        }

        l0(kotlin.t.d<? super l0> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((l0) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new l0(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6221b;
            if (i == 0) {
                kotlin.m.b(obj);
                k2 k2VarC = d1.c();
                a aVar = new a(o.this, null);
                this.f6221b = 1;
                if (kotlinx.coroutines.h.g(k2VarC, aVar, this) == objD) {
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

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$join$2", f = "SDKDelegate.kt", l = {759, 767}, m = "invokeSuspend")
    static final class m extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6223b;
        int c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.e.i f6224e;
        final /* synthetic */ live.hms.video.sdk.models.b f;

        /* JADX INFO: compiled from: SDKDelegate.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$join$2$1$1", f = "SDKDelegate.kt", l = {773, 777, 792, 812}, m = "invokeSuspend")
        static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super Object>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f6225b;
            int c;
            final /* synthetic */ o d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ live.hms.video.sdk.models.b f6226e;
            final /* synthetic */ live.hms.video.sdk.models.h f;
            final /* synthetic */ live.hms.video.e.i g;

            /* JADX INFO: renamed from: live.hms.video.e.o$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SDKDelegate.kt */
            /* synthetic */ class C0369a extends kotlin.u.d.j implements kotlin.u.c.l<List<? extends live.hms.video.sdk.models.x>, kotlin.q> {
                C0369a(o oVar) {
                    super(1, oVar, o.class, "fireUpdates", "fireUpdates(Ljava/util/List;)V", 0);
                }

                @Override // kotlin.u.c.l
                public /* bridge */ /* synthetic */ kotlin.q invoke(List<? extends live.hms.video.sdk.models.x> list) {
                    m(list);
                    return kotlin.q.a;
                }

                public final void m(List<? extends live.hms.video.sdk.models.x> list) {
                    kotlin.u.d.l.e(list, "p0");
                    ((o) this.f5852b).r0(list);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(o oVar, live.hms.video.sdk.models.b bVar, live.hms.video.sdk.models.h hVar, live.hms.video.e.i iVar, kotlin.t.d<? super a> dVar) {
                super(2, dVar);
                this.d = oVar;
                this.f6226e = bVar;
                this.f = hVar;
                this.g = iVar;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void m(live.hms.video.e.i iVar, BluetoothErrorType bluetoothErrorType) {
                iVar.f(ErrorFactory.b(ErrorFactory.a, bluetoothErrorType, null, false, null, null, 30, null));
            }

            /* JADX INFO: Access modifiers changed from: private */
            public static final void p(HMSAudioManager.AudioDevice audioDevice, Set set) {
                HMSLogger.a("SDKDelegate", "onAudioManagerDevicesChanged: " + set + ", selected: " + audioDevice);
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<Object> dVar) {
                return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                return new a(this.d, this.f6226e, this.f, this.g, dVar);
            }

            /* JADX WARN: Code duplicated, block: B:28:0x008f  */
            /* JADX WARN: Code duplicated, block: B:35:0x00c9  */
            /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[RETURN] */
            /* JADX WARN: Code duplicated, block: B:44:0x010f A[RETURN] */
            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                o oVar;
                Object objZ;
                live.hms.video.signal.c.b bVar;
                live.hms.video.signal.c.g gVarC;
                List<String> listA;
                live.hms.video.f.b bVarX0;
                String strA;
                String strI;
                String strE;
                String strD;
                live.hms.video.e.u.a aVarL;
                boolean z;
                String strC;
                o oVar2;
                live.hms.video.sdk.models.h hVar;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.c;
                try {
                    if (i != 0) {
                        if (i == 1) {
                            oVar = (o) this.f6225b;
                            kotlin.m.b(obj);
                            objZ = obj;
                        } else if (i == 2) {
                            kotlin.m.b(obj);
                            this.d.T = true;
                            this.d.Q.f();
                            this.d.R.c();
                            this.d.r = null;
                            oVar2 = this.d;
                            hVar = this.f;
                            this.c = 3;
                            if (oVar2.G0(hVar, this) == objD) {
                                return objD;
                            }
                        } else {
                            if (i != 3) {
                                if (i != 4) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                e = (HMSException) this.f6225b;
                                kotlin.m.b(obj);
                                this.g.f(e);
                                this.d.c.L(null);
                                return kotlin.q.a;
                            }
                            kotlin.m.b(obj);
                        }
                        HMSAudioManager hMSAudioManagerS0 = this.d.s0();
                        final live.hms.video.e.i iVar = this.g;
                        hMSAudioManagerS0.n(new live.hms.video.audio.b() { // from class: live.hms.video.e.a
                            @Override // live.hms.video.audio.b
                            public final void a(BluetoothErrorType bluetoothErrorType) {
                                o.m.a.m(iVar, bluetoothErrorType);
                            }
                        }, new HMSAudioManager.c() { // from class: live.hms.video.e.b
                            @Override // live.hms.video.audio.HMSAudioManager.c
                            public final void a(HMSAudioManager.AudioDevice audioDevice, Set set) {
                                o.m.a.p(audioDevice, set);
                            }
                        });
                        this.d.t0().h(true);
                        return kotlinx.coroutines.flow.g.p(this.d.v0().d(new C0369a(this.d)), kotlinx.coroutines.p0.a(d1.a()));
                    }
                    kotlin.m.b(obj);
                    if (this.d.o != TransportState.Connected) {
                        oVar = this.d;
                        live.hms.video.f.b bVarX1 = this.d.x0();
                        String strA2 = this.f6226e.a();
                        String strC2 = this.f6226e.c();
                        String strI2 = this.f.i();
                        RetrySchedulerState retrySchedulerState = RetrySchedulerState.JOINED;
                        live.hms.video.sdk.models.w wVarW0 = this.d.w0();
                        this.f6225b = oVar;
                        this.c = 1;
                        objZ = bVarX1.z(strA2, strC2, strI2, retrySchedulerState, wVarW0, this);
                        if (objZ == objD) {
                            return objD;
                        }
                    }
                    live.hms.video.e.p pVar = this.d.c;
                    bVar = this.d.g;
                    if (bVar == null && (gVarC = bVar.c()) != null) {
                        listA = gVarC.a();
                    } else {
                        listA = null;
                    }
                    pVar.G(listA);
                    bVarX0 = this.d.x0();
                    strA = this.f6226e.a();
                    strI = this.f.i();
                    strE = this.f6226e.e();
                    strD = this.f6226e.d();
                    aVarL = this.d.c.l();
                    if (aVarL == null && aVarL.a(live.hms.video.e.u.b.a.f6268b)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    strC = this.f6226e.c();
                    this.f6225b = null;
                    this.c = 2;
                    if (bVarX0.w(strA, strI, strE, strD, z, strC, this) == objD) {
                        return objD;
                    }
                    this.d.T = true;
                    this.d.Q.f();
                    this.d.R.c();
                    this.d.r = null;
                    oVar2 = this.d;
                    hVar = this.f;
                    this.c = 3;
                    if (oVar2.G0(hVar, this) == objD) {
                        return objD;
                    }
                    HMSAudioManager hMSAudioManagerS1 = this.d.s0();
                    final live.hms.video.e.i iVar2 = this.g;
                    hMSAudioManagerS1.n(new live.hms.video.audio.b() { // from class: live.hms.video.e.a
                        @Override // live.hms.video.audio.b
                        public final void a(BluetoothErrorType bluetoothErrorType) {
                            o.m.a.m(iVar2, bluetoothErrorType);
                        }
                    }, new HMSAudioManager.c() { // from class: live.hms.video.e.b
                        @Override // live.hms.video.audio.HMSAudioManager.c
                        public final void a(HMSAudioManager.AudioDevice audioDevice, Set set) {
                            o.m.a.p(audioDevice, set);
                        }
                    });
                    this.d.t0().h(true);
                    return kotlinx.coroutines.flow.g.p(this.d.v0().d(new C0369a(this.d)), kotlinx.coroutines.p0.a(d1.a()));
                    oVar.g = (live.hms.video.signal.c.b) objZ;
                    live.hms.video.e.p pVar2 = this.d.c;
                    bVar = this.d.g;
                    if (bVar == null) {
                        listA = null;
                    } else {
                        listA = gVarC.a();
                    }
                    pVar2.G(listA);
                    bVarX0 = this.d.x0();
                    strA = this.f6226e.a();
                    strI = this.f.i();
                    strE = this.f6226e.e();
                    strD = this.f6226e.d();
                    aVarL = this.d.c.l();
                    if (aVarL == null) {
                        z = false;
                    } else {
                        z = true;
                    }
                    strC = this.f6226e.c();
                    this.f6225b = null;
                    this.c = 2;
                    if (bVarX0.w(strA, strI, strE, strD, z, strC, this) == objD) {
                        return objD;
                    }
                    this.d.T = true;
                    this.d.Q.f();
                    this.d.R.c();
                    this.d.r = null;
                    oVar2 = this.d;
                    hVar = this.f;
                    this.c = 3;
                    if (oVar2.G0(hVar, this) == objD) {
                        return objD;
                    }
                    HMSAudioManager hMSAudioManagerS2 = this.d.s0();
                    final live.hms.video.e.i iVar3 = this.g;
                    hMSAudioManagerS2.n(new live.hms.video.audio.b() { // from class: live.hms.video.e.a
                        @Override // live.hms.video.audio.b
                        public final void a(BluetoothErrorType bluetoothErrorType) {
                            o.m.a.m(iVar3, bluetoothErrorType);
                        }
                    }, new HMSAudioManager.c() { // from class: live.hms.video.e.b
                        @Override // live.hms.video.audio.HMSAudioManager.c
                        public final void a(HMSAudioManager.AudioDevice audioDevice, Set set) {
                            o.m.a.p(audioDevice, set);
                        }
                    });
                    this.d.t0().h(true);
                    return kotlinx.coroutines.flow.g.p(this.d.v0().d(new C0369a(this.d)), kotlinx.coroutines.p0.a(d1.a()));
                } catch (HMSException e2) {
                    e = e2;
                    this.d.T = false;
                    live.hms.video.sdk.models.w wVarW1 = this.d.w0();
                    wVarW1.f(EVENT_TYPE.JOIN_CALL);
                    this.f6225b = e;
                    this.c = 4;
                    if (wVarW1.l(false, this) == objD) {
                        return objD;
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        m(live.hms.video.e.i iVar, live.hms.video.sdk.models.b bVar, kotlin.t.d<? super m> dVar) {
            super(2, dVar);
            this.f6224e = iVar;
            this.f = bVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((m) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new m(this.f6224e, this.f, dVar);
        }

        /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
        /* JADX WARN: Code duplicated, block: B:32:0x00cb  */
        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            HMSException hMSException;
            live.hms.video.sdk.models.h hVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.c;
            if (i != 0) {
                if (i == 1) {
                    hMSException = (HMSException) this.f6223b;
                    kotlin.m.b(obj);
                    this.f6224e.f(hMSException);
                    return kotlin.q.a;
                }
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                hVar = (live.hms.video.sdk.models.h) this.f6223b;
                kotlin.m.b(obj);
                if (obj == null) {
                    HMSLogger.b("SDKDelegate", "Local Peer is null");
                }
                live.hms.video.f.b.a.b(o.this.x0(), this.f.a(), hVar != null ? hVar.i() : null, null, 4, null);
                return kotlin.q.a;
            }
            kotlin.m.b(obj);
            if (o.this.T) {
                this.f6224e.f(ErrorFactory.e.b(ErrorFactory.e.a, ErrorFactory.Action.JOIN, null, null, null, 14, null));
                return kotlin.q.a;
            }
            o.this.w0().m(EVENT_TYPE.JOIN_CALL);
            v0 v0Var = o.this.f6187e;
            if (v0Var != null) {
                z1.a.a(v0Var, null, 1, null);
            }
            o.this.d.close();
            o.this.s = this.f6224e;
            o.this.q = this.f6224e;
            try {
                o.this.c.C(this.f);
                live.hms.video.sdk.models.h hVarN = o.this.c.n();
                if (hVarN == null) {
                    hVar = hVarN;
                    obj = null;
                } else {
                    o oVar = o.this;
                    live.hms.video.sdk.models.b bVar = this.f;
                    live.hms.video.e.i iVar = this.f6224e;
                    kotlin.t.g gVarJ = live.hms.video.utils.j.a.j();
                    a aVar = new a(oVar, bVar, hVarN, iVar, null);
                    this.f6223b = hVarN;
                    this.c = 2;
                    Object objG = kotlinx.coroutines.h.g(gVarJ, aVar, this);
                    if (objG == objD) {
                        return objD;
                    }
                    hVar = hVarN;
                    obj = objG;
                }
                if (obj == null) {
                    HMSLogger.b("SDKDelegate", "Local Peer is null");
                }
                live.hms.video.f.b.a.b(o.this.x0(), this.f.a(), hVar != null ? hVar.i() : null, null, 4, null);
                return kotlin.q.a;
            } catch (HMSException e2) {
                live.hms.video.sdk.models.w wVarW0 = o.this.w0();
                wVarW0.f(EVENT_TYPE.JOIN_CALL);
                this.f6223b = e2;
                this.c = 1;
                if (wVarW0.l(false, this) == objD) {
                    return objD;
                }
                hMSException = e2;
            }
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    /* synthetic */ class m0 extends kotlin.u.d.j implements kotlin.u.c.l<List<? extends live.hms.video.sdk.models.x>, kotlin.q> {
        m0(o oVar) {
            super(1, oVar, o.class, "fireUpdates", "fireUpdates(Ljava/util/List;)V", 0);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(List<? extends live.hms.video.sdk.models.x> list) {
            m(list);
            return kotlin.q.a;
        }

        public final void m(List<? extends live.hms.video.sdk.models.x> list) {
            kotlin.u.d.l.e(list, "p0");
            ((o) this.f5852b).r0(list);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$leave$2", f = "SDKDelegate.kt", l = {948}, m = "invokeSuspend")
    static final class n extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6227b;

        /* JADX INFO: compiled from: SDKDelegate.kt */
        public static final class a implements live.hms.video.e.d {
            final /* synthetic */ o a;

            /* JADX INFO: renamed from: live.hms.video.e.o$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SDKDelegate.kt */
            @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$leave$2$1$onError$1", f = "SDKDelegate.kt", l = {943}, m = "invokeSuspend")
            static final class C0370a extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f6228b;
                final /* synthetic */ o c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0370a(o oVar, kotlin.t.d<? super C0370a> dVar) {
                    super(2, dVar);
                    this.c = oVar;
                }

                @Override // kotlin.u.c.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                    return ((C0370a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
                }

                @Override // kotlin.t.j.a.a
                public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                    return new C0370a(this.c, dVar);
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objD = kotlin.coroutines.intrinsics.c.d();
                    int i = this.f6228b;
                    if (i == 0) {
                        kotlin.m.b(obj);
                        o oVar = this.c;
                        this.f6228b = 1;
                        if (oVar.C0(this) == objD) {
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

            /* JADX INFO: compiled from: SDKDelegate.kt */
            @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$leave$2$1$onSuccess$1", f = "SDKDelegate.kt", l = {938}, m = "invokeSuspend")
            static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f6229b;
                final /* synthetic */ o c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(o oVar, kotlin.t.d<? super b> dVar) {
                    super(2, dVar);
                    this.c = oVar;
                }

                @Override // kotlin.u.c.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                    return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
                }

                @Override // kotlin.t.j.a.a
                public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                    return new b(this.c, dVar);
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objD = kotlin.coroutines.intrinsics.c.d();
                    int i = this.f6229b;
                    if (i == 0) {
                        kotlin.m.b(obj);
                        o oVar = this.c;
                        this.f6229b = 1;
                        if (oVar.C0(this) == objD) {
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

            a(o oVar) {
                this.a = oVar;
            }

            @Override // live.hms.video.e.j
            public void f(HMSException hMSException) {
                kotlin.u.d.l.e(hMSException, "error");
                kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new C0370a(this.a, null), 3, null);
            }

            @Override // live.hms.video.e.d
            public void onSuccess() {
                kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new b(this.a, null), 3, null);
            }
        }

        n(kotlin.t.d<? super n> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((n) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new n(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6227b;
            if (i == 0) {
                kotlin.m.b(obj);
                if (o.this.z0()) {
                    o oVar = o.this;
                    oVar.Y0(new a(oVar));
                } else {
                    o oVar2 = o.this;
                    this.f6227b = 1;
                    if (oVar2.C0(this) == objD) {
                        return objD;
                    }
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

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class n0 extends kotlin.u.d.m implements kotlin.u.c.l<Boolean, kotlin.q> {
        n0() {
            super(1);
        }

        public final void a(boolean z) {
            o.this.f.set(z);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(Boolean bool) {
            a(bool.booleanValue());
            return kotlin.q.a;
        }
    }

    /* JADX INFO: renamed from: live.hms.video.e.o$o, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate", f = "SDKDelegate.kt", l = {956, 957, 958}, m = "leaveMeeting")
    static final class C0371o extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f6230b;
        int d;

        C0371o(kotlin.t.d<? super C0371o> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f6230b = obj;
            this.d |= RecyclerView.UNDEFINED_DURATION;
            return o.this.C0(this);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class o0 extends kotlin.u.d.m implements kotlin.u.c.a<live.hms.video.f.a> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HMSAnalyticsEventLevel f6231b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        o0(HMSAnalyticsEventLevel hMSAnalyticsEventLevel) {
            super(0);
            this.f6231b = hMSAnalyticsEventLevel;
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final live.hms.video.f.a c() {
            return new live.hms.video.f.a(o.this.a, o.this.l, this.f6231b, o.this.f6186b, o.this.k);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class p extends kotlin.u.d.m implements kotlin.u.c.a<live.hms.video.sdk.managers.local.muteonphonecall.b> {
        p() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final live.hms.video.sdk.managers.local.muteonphonecall.b c() {
            return new live.hms.video.sdk.managers.local.muteonphonecall.b(o.this.c, live.hms.video.sdk.managers.local.muteonphonecall.d.a.a(o.this.s0(), o.this.x0().v()));
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    public static final class p0 implements live.hms.video.f.c {

        /* JADX INFO: compiled from: SDKDelegate.kt */
        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[TransportState.values().length];
                iArr[TransportState.Disconnected.ordinal()] = 1;
                iArr[TransportState.Connecting.ordinal()] = 2;
                iArr[TransportState.Connected.ordinal()] = 3;
                iArr[TransportState.Joined.ordinal()] = 4;
                iArr[TransportState.Failed.ordinal()] = 5;
                iArr[TransportState.Reconnecting.ordinal()] = 6;
                a = iArr;
            }
        }

        /* JADX INFO: compiled from: SDKDelegate.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$transportObserver$1$onStateChange$1", f = "SDKDelegate.kt", l = {204}, m = "invokeSuspend")
        static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6232b;
            final /* synthetic */ o c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            b(o oVar, kotlin.t.d<? super b> dVar) {
                super(2, dVar);
                this.c = oVar;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                return ((b) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                return new b(this.c, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f6232b;
                if (i == 0) {
                    kotlin.m.b(obj);
                    o oVar = this.c;
                    this.f6232b = 1;
                    if (oVar.Z0(this) == objD) {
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

        /* JADX INFO: compiled from: SDKDelegate.kt */
        public static final class c implements live.hms.video.e.d {
            c() {
            }

            @Override // live.hms.video.e.j
            public void f(HMSException hMSException) {
                kotlin.u.d.l.e(hMSException, "error");
                HMSLogger.a.n("SDKDelegate", kotlin.u.d.l.l("Screenshare could not be stopped from notification ", hMSException));
            }

            @Override // live.hms.video.e.d
            public void onSuccess() {
                HMSLogger.a.n("SDKDelegate", "Screenshare successfully stopped from notification");
            }
        }

        p0() {
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Code duplicated, block: B:111:0x02e7  */
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        /* JADX WARN: Instruction removed from duplicated block: B:111:0x02e7, please report this as an issue */
        @Override // live.hms.video.f.c
        public void a(JsonObject jsonObject) {
            List<live.hms.video.sdk.models.x> listI;
            kotlin.u.d.l.e(jsonObject, "message");
            HMSLogger.a.n("SDKDelegate", kotlin.u.d.l.l("onNotification :: ", jsonObject));
            String asString = jsonObject.get("method").getAsString();
            live.hms.video.sdk.models.k.d dVar = live.hms.video.sdk.models.k.a;
            kotlin.u.d.l.d(asString, "method");
            JsonObject asJsonObject = jsonObject.get("params").getAsJsonObject();
            kotlin.u.d.l.d(asJsonObject, "message.get(\"params\").asJsonObject");
            live.hms.video.sdk.models.k kVarA = dVar.a(asString, asJsonObject);
            if (kVarA instanceof live.hms.video.sdk.models.k.d0) {
                HMSLogger.a.o("SDKDelegate", kotlin.u.d.l.l("Ignoring unsupported notification: ", jsonObject));
                return;
            }
            if (o.this.o == TransportState.Failed) {
                HMSLogger.a.o("SDKDelegate", "Ignoring notification as transport layer has failed & maybe in progress");
                return;
            }
            HMSLogger.a("SDKDelegate", "method=" + ((Object) asString) + " params=" + kVarA);
            switch (asString.hashCode()) {
                case -2075759176:
                    if (!asString.equals("on-connection-quality-update")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.B.b((live.hms.video.sdk.models.k.q) kVarA);
                    }
                    break;
                case -2028682565:
                    if (!asString.equals("on-role-change-request")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.z.b((live.hms.video.sdk.models.k.j) kVarA);
                    }
                    break;
                case -1879189336:
                    if (!asString.equals("on-rtmp-start")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.I.b((live.hms.video.sdk.models.k.v.a) kVarA);
                    }
                    break;
                case -1584639236:
                    if (!asString.equals("on-rtmp-stop")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.I.b((live.hms.video.sdk.models.k.v.b) kVarA);
                    }
                    break;
                case -1418197835:
                    if (!asString.equals("on-track-layer-update")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.K.b((live.hms.video.sdk.models.k.C0390k) kVarA);
                    }
                    break;
                case -1090158521:
                    if (!asString.equals("on-peer-join")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.w.b((live.hms.video.sdk.models.k.n) kVarA);
                    }
                    break;
                case -1076391952:
                    if (!asString.equals("on-change-track-mute-state-request")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.G.c((live.hms.video.sdk.models.k.c) kVarA);
                    }
                    break;
                case -524923309:
                    if (!asString.equals("on-broadcast")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.v.c((live.hms.video.sdk.models.k.i) kVarA);
                    }
                    break;
                case -498576562:
                    if (!asString.equals("on-hls-stop")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        live.hms.video.sdk.managers.c cVar = o.this.J;
                        live.hms.video.sdk.models.k.e eVar = (live.hms.video.sdk.models.k.e) kVarA;
                        eVar.d(false);
                        kotlin.q qVar = kotlin.q.a;
                        listI = cVar.b(eVar);
                    }
                    break;
                case -161543905:
                    if (!asString.equals("room-state")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else if (!o.this.T) {
                        listI = o.this.M.b((live.hms.video.sdk.models.k.p) kVarA);
                    } else {
                        listI = kotlin.collections.o.i();
                    }
                    break;
                case 293015824:
                    if (!asString.equals("on-record-stop")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.H.b((live.hms.video.sdk.models.k.t.b) kVarA);
                    }
                    break;
                case 493542676:
                    if (!asString.equals("on-record-start")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.H.b((live.hms.video.sdk.models.k.t.a) kVarA);
                    }
                    break;
                case 566366010:
                    if (!asString.equals("on-peer-leave")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.x.b((live.hms.video.sdk.models.k.o) kVarA);
                    }
                    break;
                case 645367974:
                    if (!asString.equals("on-peer-update")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.A.b((live.hms.video.sdk.models.k.l) kVarA);
                    }
                    break;
                case 649040057:
                    if (!asString.equals("on-track-update")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.E.c((live.hms.video.sdk.models.k.a0) kVarA);
                    }
                    break;
                case 796368251:
                    if (!asString.equals("on-track-update-request")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.G.d((live.hms.video.sdk.models.k.c0) kVarA);
                    }
                    break;
                case 861088571:
                    if (!asString.equals("active-speakers")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.f6189u.b((live.hms.video.sdk.models.k.x) kVarA);
                    }
                    break;
                case 1001146685:
                    if (!asString.equals("on-policy-change")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.y.c((live.hms.video.sdk.models.k.s) kVarA);
                        o.this.w0().f(EVENT_TYPE.POLICY_CHANGE);
                        o.this.E0();
                    }
                    break;
                case 1571293948:
                    if (!asString.equals("on-peer-leave-request")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.F.b((live.hms.video.sdk.models.k.r) kVarA);
                    }
                    break;
                case 1723982486:
                    if (!asString.equals("on-hls-start")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        live.hms.video.sdk.managers.c cVar2 = o.this.J;
                        live.hms.video.sdk.models.k.e eVar2 = (live.hms.video.sdk.models.k.e) kVarA;
                        eVar2.d(true);
                        kotlin.q qVar2 = kotlin.q.a;
                        listI = cVar2.b(eVar2);
                    }
                    break;
                case 1822598833:
                    if (!asString.equals("on-track-add")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else {
                        listI = o.this.C.c((live.hms.video.sdk.models.k.a0) kVarA);
                    }
                    break;
                case 2110909993:
                    if (!asString.equals("peer-list")) {
                        HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                        listI = kotlin.collections.o.i();
                    } else if (!o.this.U) {
                        listI = o.this.L.b((live.hms.video.sdk.models.k.p) kVarA);
                        live.hms.video.f.b bVarX0 = o.this.x0();
                        live.hms.video.sdk.models.q qVarA = o.this.c.A();
                        live.hms.video.f.b.a.b(bVarX0, null, null, qVarA == null ? null : qVarA.k(), 3, null);
                        o.this.D0();
                    } else {
                        listI = o.this.M.b((live.hms.video.sdk.models.k.p) kVarA);
                    }
                    break;
                default:
                    HMSLogger.b("SDKDelegate", "Ignoring unknown method=" + ((Object) jsonObject.get("method").getAsString()) + " received");
                    listI = kotlin.collections.o.i();
                    break;
            }
            o.this.r0(listI);
        }

        @Override // live.hms.video.f.c
        public void b() {
            o.this.Y0(new c());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // live.hms.video.f.c
        public void c(live.hms.video.media.tracks.d dVar) {
            kotlin.u.d.l.e(dVar, "localTrack");
            live.hms.video.sdk.models.x.h hVarA = live.hms.video.sdk.models.x.a.a((live.hms.video.media.tracks.i) dVar, o.this.c);
            if (hVarA != null) {
                o.this.r0(kotlin.collections.n.d(hVarA));
            }
        }

        @Override // live.hms.video.f.c
        public void d(HMSException hMSException) {
            kotlin.u.d.l.e(hMSException, "error");
            live.hms.video.e.j jVar = o.this.s;
            if (jVar == null) {
                return;
            }
            jVar.f(hMSException);
        }

        @Override // live.hms.video.f.c
        public void e(TransportState transportState, HMSException hMSException) {
            kotlin.u.d.l.e(transportState, "state");
            HMSLogger.a("SDKDelegate", kotlin.u.d.l.l("onStateChange :: ", transportState));
            int i = a.a[transportState.ordinal()];
            if (i == 4) {
                if (o.this.U) {
                    live.hms.video.e.i iVar = o.this.q;
                    if (iVar != null) {
                        iVar.m();
                    }
                    o.this.O.z(DegradationRunState.RUNNING);
                }
                o.this.U = false;
            } else if (i == 5) {
                live.hms.video.e.i iVar2 = o.this.q;
                if (iVar2 != null) {
                    kotlin.u.d.l.c(hMSException);
                    iVar2.f(hMSException);
                }
                live.hms.video.e.g gVar = o.this.r;
                if (gVar != null) {
                    kotlin.u.d.l.c(hMSException);
                    gVar.f(hMSException);
                }
                kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new b(o.this, null), 3, null);
            } else if (i == 6 && !o.this.U) {
                o.this.U = true;
                live.hms.video.e.i iVar3 = o.this.q;
                if (iVar3 != null) {
                    kotlin.u.d.l.c(hMSException);
                    iVar3.e(hMSException);
                }
                o.this.O.z(DegradationRunState.PAUSED);
            }
            o.this.o = transportState;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class q extends kotlin.u.d.m implements kotlin.u.c.a<Boolean> {
        q() {
            super(0);
        }

        public final boolean a() {
            return o.this.T;
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ Boolean c() {
            return Boolean.valueOf(a());
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate", f = "SDKDelegate.kt", l = {491}, m = "unpublishIfNeeded")
    static final class q0 extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6233b;
        Object c;
        /* synthetic */ Object d;
        int f;

        q0(kotlin.t.d<? super q0> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= RecyclerView.UNDEFINED_DURATION;
            return o.this.a1(null, this);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$onPeerListNotificationHandled$1", f = "SDKDelegate.kt", l = {675}, m = "invokeSuspend")
    static final class r extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6235b;
        Object c;
        int d;

        r(kotlin.t.d<? super r> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((r) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new r(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            o oVar;
            live.hms.video.sdk.models.q qVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.d;
            if (i == 0) {
                kotlin.m.b(obj);
                live.hms.video.sdk.models.q qVarA = o.this.c.A();
                if (qVarA != null) {
                    oVar = o.this;
                    live.hms.video.sdk.models.w wVarW0 = oVar.w0();
                    wVarW0.f(EVENT_TYPE.JOIN_CALL);
                    this.f6235b = oVar;
                    this.c = qVarA;
                    this.d = 1;
                    if (wVarW0.l(true, this) == objD) {
                        return objD;
                    }
                    qVar = qVarA;
                }
                o.this.O.y();
                return kotlin.q.a;
            }
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            qVar = (live.hms.video.sdk.models.q) this.c;
            oVar = (o) this.f6235b;
            kotlin.m.b(obj);
            live.hms.video.e.i iVar = oVar.q;
            if (iVar != null) {
                iVar.h(qVar);
            }
            o.this.O.y();
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$onPolicyChangeHandled$1", f = "SDKDelegate.kt", l = {393, 397, 398}, m = "invokeSuspend")
    static final class s extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6237b;
        Object c;
        int d;

        s(kotlin.t.d<? super s> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((s) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new s(dVar);
        }

        /* JADX WARN: Code duplicated, block: B:26:0x006d A[RETURN] */
        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            live.hms.video.sdk.models.h hVarN;
            o oVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.d;
            if (i != 0) {
                if (i == 1) {
                    kotlin.m.b(obj);
                } else if (i == 2) {
                    hVarN = (live.hms.video.sdk.models.h) this.c;
                    oVar = (o) this.f6237b;
                    kotlin.m.b(obj);
                    this.f6237b = null;
                    this.c = null;
                    this.d = 3;
                    if (oVar.G0(hVarN, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                o oVar2 = o.this;
                oVar2.Q0(oVar2.c.n());
                return kotlin.q.a;
            }
            kotlin.m.b(obj);
            o oVar3 = o.this;
            this.d = 1;
            if (oVar3.u0(this) == objD) {
                return objD;
            }
            if (o.this.T && (hVarN = o.this.c.n()) != null) {
                o oVar4 = o.this;
                this.f6237b = oVar4;
                this.c = hVarN;
                this.d = 2;
                if (oVar4.a1(hVarN, this) == objD) {
                    return objD;
                }
                oVar = oVar4;
                this.f6237b = null;
                this.c = null;
                this.d = 3;
                if (oVar.G0(hVarN, this) == objD) {
                    return objD;
                }
            }
            o oVar5 = o.this;
            oVar5.Q0(oVar5.c.n());
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    static final class t extends kotlin.u.d.m implements kotlin.u.c.a<live.hms.video.sdk.models.w> {
        t() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final live.hms.video.sdk.models.w c() {
            return new live.hms.video.sdk.models.w(o.this.x0().v());
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$preview$2", f = "SDKDelegate.kt", l = {699}, m = "invokeSuspend")
    static final class u extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6239b;
        final /* synthetic */ live.hms.video.e.g d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.sdk.models.b f6240e;

        /* JADX INFO: compiled from: SDKDelegate.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$preview$2$1", f = "SDKDelegate.kt", l = {720}, m = "invokeSuspend")
        static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f6241b;
            Object c;
            int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            private /* synthetic */ Object f6242e;
            final /* synthetic */ live.hms.video.sdk.models.h f;
            final /* synthetic */ o g;
            final /* synthetic */ live.hms.video.e.g h;
            final /* synthetic */ live.hms.video.sdk.models.b i;

            /* JADX INFO: renamed from: live.hms.video.e.o$u$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SDKDelegate.kt */
            @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$preview$2$1$1$1", f = "SDKDelegate.kt", l = {710}, m = "invokeSuspend")
            static final class C0372a extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f6243b;
                private /* synthetic */ Object c;
                final /* synthetic */ o d;

                /* JADX INFO: renamed from: live.hms.video.e.o$u$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SDKDelegate.kt */
                @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$preview$2$1$1$1$1$1", f = "SDKDelegate.kt", l = {}, m = "invokeSuspend")
                static final class C0373a extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    int f6244b;
                    final /* synthetic */ o c;
                    final /* synthetic */ live.hms.video.sdk.models.h d;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    C0373a(o oVar, live.hms.video.sdk.models.h hVar, kotlin.t.d<? super C0373a> dVar) {
                        super(2, dVar);
                        this.c = oVar;
                        this.d = hVar;
                    }

                    @Override // kotlin.u.c.p
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                        return ((C0373a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
                    }

                    @Override // kotlin.t.j.a.a
                    public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                        return new C0373a(this.c, this.d, dVar);
                    }

                    @Override // kotlin.t.j.a.a
                    public final Object invokeSuspend(Object obj) throws Throwable {
                        kotlin.coroutines.intrinsics.c.d();
                        if (this.f6244b != 0) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.m.b(obj);
                        live.hms.video.e.g gVar = this.c.r;
                        if (gVar != null) {
                            gVar.b(HMSPeerUpdate.NETWORK_QUALITY_UPDATED, this.d);
                        }
                        return kotlin.q.a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                C0372a(o oVar, kotlin.t.d<? super C0372a> dVar) {
                    super(2, dVar);
                    this.d = oVar;
                }

                @Override // kotlin.u.c.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                    return ((C0372a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
                }

                @Override // kotlin.t.j.a.a
                public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                    C0372a c0372a = new C0372a(this.d, dVar);
                    c0372a.c = obj;
                    return c0372a;
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    kotlinx.coroutines.o0 o0Var;
                    Object objD = kotlin.coroutines.intrinsics.c.d();
                    int i = this.f6243b;
                    if (i == 0) {
                        kotlin.m.b(obj);
                        kotlinx.coroutines.o0 o0Var2 = (kotlinx.coroutines.o0) this.c;
                        this.c = o0Var2;
                        this.f6243b = 1;
                        if (y0.a(3000L, this) == objD) {
                            return objD;
                        }
                        o0Var = o0Var2;
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlinx.coroutines.o0 o0Var3 = (kotlinx.coroutines.o0) this.c;
                        kotlin.m.b(obj);
                        o0Var = o0Var3;
                    }
                    live.hms.video.sdk.models.h hVarN = this.d.c.n();
                    if (hVarN == null) {
                        return null;
                    }
                    o oVar = this.d;
                    hVarN.p(new live.hms.video.a.g.j.b(-1));
                    kotlinx.coroutines.j.d(o0Var, d1.c(), null, new C0373a(oVar, hVarN, null), 2, null);
                    return kotlin.q.a;
                }
            }

            /* JADX INFO: compiled from: SDKDelegate.kt */
            static final class b extends kotlin.u.d.m implements kotlin.u.c.a<kotlin.q> {
                final /* synthetic */ o a;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                b(o oVar) {
                    super(0);
                    this.a = oVar;
                }

                public final void a() {
                    v0 v0Var = this.a.f6187e;
                    if (v0Var == null) {
                        return;
                    }
                    z1.a.a(v0Var, null, 1, null);
                }

                @Override // kotlin.u.c.a
                public /* bridge */ /* synthetic */ kotlin.q c() {
                    a();
                    return kotlin.q.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            a(live.hms.video.sdk.models.h hVar, o oVar, live.hms.video.e.g gVar, live.hms.video.sdk.models.b bVar, kotlin.t.d<? super a> dVar) {
                super(2, dVar);
                this.f = hVar;
                this.g = oVar;
                this.h = gVar;
                this.i = bVar;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                a aVar = new a(this.f, this.g, this.h, this.i, dVar);
                aVar.f6242e = obj;
                return aVar;
            }

            /* JADX WARN: Code duplicated, block: B:31:0x00d3 A[Catch: HMSException -> 0x00db, TRY_LEAVE, TryCatch #0 {HMSException -> 0x00db, blocks: (B:6:0x001a, B:22:0x0092, B:29:0x00af, B:31:0x00d3, B:25:0x00a3, B:28:0x00aa, B:11:0x0032, B:14:0x0039, B:18:0x004e, B:17:0x004b), top: B:37:0x000a }] */
            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objZ;
                o oVar;
                o oVar2;
                live.hms.video.sdk.models.b bVar;
                kotlin.q qVar;
                live.hms.video.signal.c.g gVarC;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.d;
                try {
                    if (i == 0) {
                        kotlin.m.b(obj);
                        kotlinx.coroutines.o0 o0Var = (kotlinx.coroutines.o0) this.f6242e;
                        if (this.f == null) {
                            qVar = null;
                        } else {
                            o oVar3 = this.g;
                            live.hms.video.e.g gVar = this.h;
                            live.hms.video.sdk.models.b bVar2 = this.i;
                            live.hms.video.sdk.models.h hVar = this.f;
                            oVar3.r = gVar;
                            v0 v0Var = oVar3.f6187e;
                            if (v0Var != null) {
                                z1.a.a(v0Var, null, 1, null);
                            }
                            oVar3.f6187e = kotlinx.coroutines.j.b(o0Var, d1.a(), null, new C0372a(oVar3, null), 2, null);
                            live.hms.video.f.b bVarX0 = oVar3.x0();
                            String strA = bVar2.a();
                            String strC = bVar2.c();
                            String strI = hVar.i();
                            RetrySchedulerState retrySchedulerState = RetrySchedulerState.PREVIEW;
                            live.hms.video.sdk.models.w wVarW0 = oVar3.w0();
                            this.f6242e = oVar3;
                            this.f6241b = bVar2;
                            this.c = oVar3;
                            this.d = 1;
                            objZ = bVarX0.z(strA, strC, strI, retrySchedulerState, wVarW0, this);
                            if (objZ == objD) {
                                return objD;
                            }
                            oVar = oVar3;
                            oVar2 = oVar;
                            bVar = bVar2;
                        }
                        if (qVar == null) {
                            HMSLogger.b("SDKDelegate", "Local Peer is null");
                        }
                        return kotlin.q.a;
                    }
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    oVar = (o) this.c;
                    live.hms.video.sdk.models.b bVar3 = (live.hms.video.sdk.models.b) this.f6241b;
                    oVar2 = (o) this.f6242e;
                    kotlin.m.b(obj);
                    bVar = bVar3;
                    objZ = obj;
                    oVar.g = (live.hms.video.signal.c.b) objZ;
                    live.hms.video.e.r rVar = oVar2.d;
                    live.hms.video.signal.c.b bVar4 = oVar2.g;
                    rVar.c(bVar, (bVar4 == null || (gVarC = bVar4.c()) == null) ? null : gVarC.b(), oVar2.c, oVar2.r, oVar2.x0().v(), new b(oVar2), (64 & 64) != 0 ? kotlinx.coroutines.p0.a(d1.b()) : null);
                    qVar = kotlin.q.a;
                    if (qVar == null) {
                        HMSLogger.b("SDKDelegate", "Local Peer is null");
                    }
                } catch (HMSException e2) {
                    this.g.w0().g(false);
                    this.h.f(e2);
                    this.g.c.L(null);
                }
                return kotlin.q.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        u(live.hms.video.e.g gVar, live.hms.video.sdk.models.b bVar, kotlin.t.d<? super u> dVar) {
            super(2, dVar);
            this.d = gVar;
            this.f6240e = bVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((u) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new u(this.d, this.f6240e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6239b;
            if (i == 0) {
                kotlin.m.b(obj);
                if (!o.this.T) {
                    o.this.s = this.d;
                }
                o.this.w0().p();
                if (o.this.x0().o()) {
                    this.d.f(ErrorFactory.e.d(ErrorFactory.e.a, ErrorFactory.Action.PREVIEW, null, null, null, 14, null));
                    return kotlin.q.a;
                }
                o.this.f6188t = false;
                o.this.c.C(this.f6240e);
                live.hms.video.sdk.models.h hVarN = o.this.c.n();
                live.hms.video.f.b.a.b(o.this.x0(), this.f6240e.a(), hVarN == null ? null : hVarN.i(), null, 4, null);
                kotlin.t.g gVarJ = live.hms.video.utils.j.a.j();
                a aVar = new a(hVarN, o.this, this.d, this.f6240e, null);
                this.f6239b = 1;
                if (kotlinx.coroutines.h.g(gVarJ, aVar, this) == objD) {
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

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate", f = "SDKDelegate.kt", l = {870}, m = "publishLocalTracks")
    static final class v extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6245b;
        /* synthetic */ Object c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f6246e;

        v(kotlin.t.d<? super v> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.c = obj;
            this.f6246e |= RecyclerView.UNDEFINED_DURATION;
            return o.this.G0(null, this);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate", f = "SDKDelegate.kt", l = {895}, m = "publishScreenShareTrack")
    static final class w extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6247b;
        Object c;
        /* synthetic */ Object d;
        int f;

        w(kotlin.t.d<? super w> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= RecyclerView.UNDEFINED_DURATION;
            return o.this.H0(null, null, this);
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$removePeer$1", f = "SDKDelegate.kt", l = {1097}, m = "invokeSuspend")
    static final class x extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6249b;
        final /* synthetic */ live.hms.video.sdk.models.n d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f6250e;
        final /* synthetic */ live.hms.video.e.d f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        x(live.hms.video.sdk.models.n nVar, String str, live.hms.video.e.d dVar, kotlin.t.d<? super x> dVar2) {
            super(2, dVar2);
            this.d = nVar;
            this.f6250e = str;
            this.f = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((x) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new x(this.d, this.f6250e, this.f, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6249b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    String strI = this.d.i();
                    String str = this.f6250e;
                    this.f6249b = 1;
                    if (bVarX0.x(strI, str, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.f.onSuccess();
            } catch (HMSException e2) {
                this.f.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$roleChangeAccept$1", f = "SDKDelegate.kt", l = {844}, m = "invokeSuspend")
    static final class y extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6251b;
        final /* synthetic */ live.hms.video.sdk.models.p d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.e.d f6252e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        y(live.hms.video.sdk.models.p pVar, live.hms.video.e.d dVar, kotlin.t.d<? super y> dVar2) {
            super(2, dVar2);
            this.d = pVar;
            this.f6252e = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((y) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return o.this.new y(this.d, this.f6252e, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6251b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    live.hms.video.f.b bVarX0 = o.this.x0();
                    String strC = this.d.c();
                    String strA = this.d.b().a();
                    this.f6251b = 1;
                    if (bVarX0.k(strC, strA, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.f6252e.onSuccess();
            } catch (HMSException e2) {
                this.f6252e.f(e2);
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: SDKDelegate.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.sdk.SDKDelegate$roleChangeRequest$1", f = "SDKDelegate.kt", l = {828, 830}, m = "invokeSuspend")
    static final class z extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6253b;
        final /* synthetic */ live.hms.video.sdk.models.l c;
        final /* synthetic */ o d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ live.hms.video.sdk.models.z.b f6254e;
        final /* synthetic */ boolean f;
        final /* synthetic */ live.hms.video.e.d g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        z(live.hms.video.sdk.models.l lVar, o oVar, live.hms.video.sdk.models.z.b bVar, boolean z, live.hms.video.e.d dVar, kotlin.t.d<? super z> dVar2) {
            super(2, dVar2);
            this.c = lVar;
            this.d = oVar;
            this.f6254e = bVar;
            this.f = z;
            this.g = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((z) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new z(this.c, this.d, this.f6254e, this.f, this.g, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6253b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    if (this.c.l()) {
                        live.hms.video.f.b bVarX0 = this.d.x0();
                        String strI = this.c.i();
                        String strA = this.f6254e.a();
                        this.f6253b = 1;
                        if (bVarX0.u(strI, strA, true, this) == objD) {
                            return objD;
                        }
                    } else {
                        live.hms.video.f.b bVarX1 = this.d.x0();
                        String strI2 = this.c.i();
                        String strA2 = this.f6254e.a();
                        boolean z = this.f;
                        this.f6253b = 2;
                        if (bVarX1.u(strI2, strA2, z, this) == objD) {
                            return objD;
                        }
                    }
                } else {
                    if (i != 1 && i != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                this.g.onSuccess();
            } catch (HMSException e2) {
                this.g.f(e2);
            }
            return kotlin.q.a;
        }
    }

    public o(Context context, live.hms.video.media.settings.e eVar, live.hms.video.media.settings.c cVar, live.hms.video.e.p pVar, HMSAnalyticsEventLevel hMSAnalyticsEventLevel) {
        kotlin.u.d.l.e(context, "applicationContext");
        kotlin.u.d.l.e(eVar, "hmsTrackSettings");
        kotlin.u.d.l.e(cVar, "hmsLogSettings");
        kotlin.u.d.l.e(pVar, "store");
        kotlin.u.d.l.e(hMSAnalyticsEventLevel, "analyticsEventLevel");
        this.a = context;
        this.f6186b = eVar;
        this.c = pVar;
        this.d = new live.hms.video.e.r();
        this.f = new AtomicBoolean(false);
        this.h = kotlin.h.a(new t());
        live.hms.video.a.d.j jVar = new live.hms.video.a.d.j(new k0());
        this.i = jVar;
        live.hms.video.sdk.managers.local.muteonphonecall.a aVar = new live.hms.video.sdk.managers.local.muteonphonecall.a(jVar, new b());
        this.j = aVar;
        this.k = new live.hms.video.a.h.c(aVar);
        this.l = new p0();
        this.m = kotlin.h.a(new o0(hMSAnalyticsEventLevel));
        this.n = kotlin.h.a(new k());
        this.o = TransportState.Disconnected;
        this.p = kotlin.h.a(new j());
        this.f6189u = new live.hms.video.sdk.managers.a(this.c);
        this.v = new live.hms.video.sdk.managers.b(this.c);
        this.w = new live.hms.video.sdk.managers.e(this.c);
        this.x = new live.hms.video.sdk.managers.f(this.c);
        this.y = new live.hms.video.sdk.managers.j(this.c);
        this.z = new live.hms.video.sdk.managers.k(this.c);
        this.A = new live.hms.video.sdk.managers.i(this.c);
        this.B = new live.hms.video.sdk.managers.g(this.c);
        this.C = new live.hms.video.sdk.managers.l(this.c);
        this.D = new live.hms.video.sdk.managers.m(this.c);
        this.E = new live.hms.video.sdk.managers.n(this.c);
        this.F = new live.hms.video.sdk.managers.h(this.c);
        this.G = new live.hms.video.sdk.managers.s(this.c);
        this.H = new live.hms.video.sdk.managers.p(this.c);
        this.I = new live.hms.video.sdk.managers.q(this.c);
        this.J = new live.hms.video.sdk.managers.c(this.c);
        this.K = new live.hms.video.e.t(this.c);
        this.L = new live.hms.video.sdk.managers.d(this.c, this.C, this.w);
        this.M = new live.hms.video.sdk.managers.o(this.c, this.C, this.D, this.w, this.x, this.E, this.A);
        live.hms.video.a.d.q qVar = new live.hms.video.a.d.q(x0(), 0L, kotlinx.coroutines.p0.a(d1.a()), 2, null);
        this.N = qVar;
        this.O = new live.hms.video.sdk.managers.r(this.c, qVar.l(), this.j, new m0(this), this.i, new n0());
        this.P = kotlinx.coroutines.flow.r.e(kotlinx.coroutines.flow.g.t(kotlinx.coroutines.flow.g.w(this.N.l(), new f0(null)), new g0(null)), kotlinx.coroutines.p0.a(d1.a()), kotlinx.coroutines.flow.c0.a.b(kotlinx.coroutines.flow.c0.a, 0L, 0L, 3, null), 0, 4, null);
        this.Q = new live.hms.video.e.l(this.P, this.c, new q());
        this.R = new live.hms.video.e.n(this.P, this.c, new a0());
        this.S = kotlin.h.a(new p());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final z1 D0() {
        return kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new r(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void E0() {
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new s(null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:54:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:56:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object G0(live.hms.video.sdk.models.h hVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        v vVar;
        o oVar;
        live.hms.video.e.j jVar;
        if (dVar instanceof v) {
            vVar = (v) dVar;
            int i2 = vVar.f6246e;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                vVar.f6246e = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                vVar = new v(dVar);
            }
        } else {
            vVar = new v(dVar);
        }
        Object objA = vVar.c;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = vVar.f6246e;
        kotlin.q qVar = null;
        if (i3 == 0) {
            kotlin.m.b(objA);
            String strP = this.c.p();
            live.hms.video.sdk.models.l lVarQ = strP == null ? null : this.c.q(strP);
            boolean z2 = false;
            if (lVarQ != null && !lVarQ.l()) {
                z2 = true;
            }
            if (z2) {
                live.hms.video.b.c cVarV = x0().v();
                cVarV.f(live.hms.video.b.b.a.i(lVarQ.g(), hVar == null ? null : hVar.g(), hVar == null ? null : hVar.i()));
                cVarV.d();
            }
            if (hVar != null) {
                try {
                    live.hms.video.f.b bVarX0 = x0();
                    live.hms.video.media.tracks.i[] iVarArrA = hVar.a();
                    vVar.a = this;
                    vVar.f6245b = hVar;
                    vVar.f6246e = 1;
                    objA = bVarX0.A(iVarArrA, vVar);
                    if (objA == objD) {
                        return objD;
                    }
                    oVar = this;
                } catch (HMSException e2) {
                    e = e2;
                    oVar = this;
                    jVar = oVar.s;
                    if (jVar != null) {
                        jVar.f(e);
                        qVar = kotlin.q.a;
                    }
                }
            }
            if (qVar == null) {
                HMSLogger.b("SDKDelegate", "onPeerListNotificationHandled() :: Local Peer is null");
            }
            return kotlin.q.a;
        }
        if (i3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        hVar = (live.hms.video.sdk.models.h) vVar.f6245b;
        oVar = (o) vVar.a;
        try {
            kotlin.m.b(objA);
        } catch (HMSException e3) {
            e = e3;
            jVar = oVar.s;
            if (jVar != null) {
                jVar.f(e);
                qVar = kotlin.q.a;
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((List) objA).iterator();
        while (it.hasNext()) {
            arrayList.add(new live.hms.video.sdk.models.x.h(HMSTrackUpdate.TRACK_ADDED, (live.hms.video.media.tracks.i) it.next(), hVar));
        }
        oVar.r0(arrayList);
        qVar = kotlin.q.a;
        if (qVar == null) {
            HMSLogger.b("SDKDelegate", "onPeerListNotificationHandled() :: Local Peer is null");
        }
        return kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H0(live.hms.video.media.tracks.i iVar, live.hms.video.e.d dVar, kotlin.t.d<? super kotlin.q> dVar2) throws Throwable {
        w wVar;
        o oVar;
        if (dVar2 instanceof w) {
            wVar = (w) dVar2;
            int i2 = wVar.f;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                wVar.f = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                wVar = new w(dVar2);
            }
        } else {
            wVar = new w(dVar2);
        }
        Object obj = wVar.d;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = wVar.f;
        try {
            if (i3 == 0) {
                kotlin.m.b(obj);
                live.hms.video.f.b bVarX0 = x0();
                wVar.a = this;
                wVar.f6247b = iVar;
                wVar.c = dVar;
                wVar.f = 1;
                if (bVarX0.r(iVar, wVar) == objD) {
                    return objD;
                }
                oVar = this;
            } else {
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                dVar = (live.hms.video.e.d) wVar.c;
                iVar = (live.hms.video.media.tracks.i) wVar.f6247b;
                oVar = (o) wVar.a;
                kotlin.m.b(obj);
            }
            dVar.onSuccess();
            oVar.S0(true);
            live.hms.video.sdk.models.h hVarN = oVar.c.n();
            if (hVarN != null) {
                hVarN.c().add(iVar);
                oVar.r0(kotlin.collections.o.e(new live.hms.video.sdk.models.x.h(HMSTrackUpdate.TRACK_ADDED, iVar, hVarN)));
            }
        } catch (HMSException e2) {
            dVar.f(e2);
        }
        return kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void Q0(live.hms.video.sdk.models.h hVar) {
        live.hms.video.e.g gVar = this.r;
        live.hms.video.sdk.models.q qVarA = this.c.A();
        if (gVar == null || qVarA == null || hVar == null) {
            HMSLogger.b("SDKDelegate", "onRoleChangeHandled() :: hmsPreviewListener is null");
        } else {
            if (this.f6188t) {
                return;
            }
            gVar.c(qVarA, hVar.a());
            this.f6188t = true;
            w0().g(true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object Z0(kotlin.t.d<? super kotlin.q> dVar) {
        Object objG = kotlinx.coroutines.h.g(live.hms.video.utils.j.a.j(), new l0(null), dVar);
        return objG == kotlin.coroutines.intrinsics.c.d() ? objG : kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a1(live.hms.video.sdk.models.h hVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        q0 q0Var;
        ArrayList<String> arrayListA;
        ArrayList<String> arrayListA2;
        o oVar;
        live.hms.video.sdk.models.h hVar2;
        ArrayList<live.hms.video.media.tracks.i> arrayList;
        if (dVar instanceof q0) {
            q0Var = (q0) dVar;
            int i2 = q0Var.f;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                q0Var.f = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                q0Var = new q0(dVar);
            }
        } else {
            q0Var = new q0(dVar);
        }
        Object obj = q0Var.d;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = q0Var.f;
        if (i3 == 0) {
            kotlin.m.b(obj);
            ArrayList arrayList2 = new ArrayList();
            live.hms.video.sdk.models.z.d dVarD = hVar.e().d();
            if (!((dVarD == null || (arrayListA = dVarD.a()) == null || !arrayListA.contains("video")) ? false : true)) {
                live.hms.video.media.tracks.e eVarK = hVar.k();
                if (eVarK != null) {
                    kotlin.t.j.a.b.a(arrayList2.add(eVarK));
                }
                hVar.t(null);
            }
            live.hms.video.sdk.models.z.d dVarD2 = hVar.e().d();
            if (!((dVarD2 == null || (arrayListA2 = dVarD2.a()) == null || !arrayListA2.contains("audio")) ? false : true)) {
                live.hms.video.media.tracks.c cVarB = hVar.b();
                if (cVarB != null) {
                    kotlin.t.j.a.b.a(arrayList2.add(cVarB));
                }
                hVar.s(null);
            }
            live.hms.video.f.b bVarX0 = x0();
            Object[] array = arrayList2.toArray(new live.hms.video.media.tracks.i[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            q0Var.a = this;
            q0Var.f6233b = hVar;
            q0Var.c = arrayList2;
            q0Var.f = 1;
            if (bVarX0.y((live.hms.video.media.tracks.i[]) array, q0Var) == objD) {
                return objD;
            }
            oVar = this;
            hVar2 = hVar;
            arrayList = arrayList2;
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            arrayList = (ArrayList) q0Var.c;
            hVar2 = (live.hms.video.sdk.models.h) q0Var.f6233b;
            oVar = (o) q0Var.a;
            kotlin.m.b(obj);
        }
        ArrayList arrayList3 = new ArrayList();
        for (live.hms.video.media.tracks.i iVar : arrayList) {
            HMSTrackUpdate hMSTrackUpdate = HMSTrackUpdate.TRACK_REMOVED;
            kotlin.u.d.l.d(iVar, "hmsTrack");
            arrayList3.add(new live.hms.video.sdk.models.x.h(hMSTrackUpdate, iVar, hVar2));
        }
        oVar.r0(arrayList3);
        return kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:36:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:39:0x00be  */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f7 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:54:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:57:0x0105  */
    /* JADX WARN: Code duplicated, block: B:60:0x010e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object l0(live.hms.video.sdk.models.z.b bVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        a aVar;
        live.hms.video.sdk.models.h hVarN;
        live.hms.video.sdk.models.z.g gVarD;
        kotlin.q qVar;
        kotlin.q qVar2;
        live.hms.video.sdk.models.z.d dVarD;
        live.hms.video.sdk.models.z.a aVarB;
        live.hms.video.media.tracks.c cVarB;
        live.hms.video.media.settings.b bVarA;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i2 = aVar.f6191e;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar.f6191e = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.c;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = aVar.f6191e;
        kotlin.q qVar3 = null;
        if (i3 != 0) {
            if (i3 == 1) {
                live.hms.video.sdk.models.h hVar = (live.hms.video.sdk.models.h) aVar.f6190b;
                live.hms.video.sdk.models.z.b bVar2 = (live.hms.video.sdk.models.z.b) aVar.a;
                kotlin.m.b(obj);
                hVarN = hVar;
                bVar = bVar2;
            } else {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            qVar3 = kotlin.q.a;
            if (qVar3 == null) {
                HMSLogger.b("OnPolicyChangeManager", "Audio Track of Local Peer is null");
            }
            qVar3 = kotlin.q.a;
            if (qVar3 == null) {
                HMSLogger.b("OnPolicyChangeManager", "Publish Params or Audio params is null");
            }
            qVar3 = kotlin.q.a;
            if (qVar3 == null) {
                HMSLogger.b("OnPolicyChangeManager", "Local Peer is null");
            }
            return kotlin.q.a;
        }
        kotlin.m.b(obj);
        HMSLogger.a("OnPolicyChangeManager", kotlin.u.d.l.l("applyRoleSettings with role = ", bVar));
        hVarN = this.c.n();
        if (hVarN != null) {
            hVarN.m(bVar);
        }
        if (hVarN != null) {
            live.hms.video.sdk.models.z.d dVarD2 = bVar.d();
            if (dVarD2 == null || (gVarD = dVarD2.d()) == null) {
                qVar2 = null;
            } else {
                live.hms.video.media.tracks.e eVarK = hVarN.k();
                if (eVarK == null) {
                    qVar = null;
                } else {
                    HMSVideoTrackSettings.a aVarA = eVarK.u().a();
                    aVarA.d(gVarD.a());
                    aVarA.e(gVarD.c());
                    aVarA.f(new live.hms.video.media.settings.f(gVarD.e(), gVarD.d()));
                    HMSVideoTrackSettings hMSVideoTrackSettingsA = aVarA.a();
                    aVar.a = bVar;
                    aVar.f6190b = hVarN;
                    aVar.f6191e = 1;
                    if (eVarK.A(hMSVideoTrackSettingsA, aVar) == objD) {
                        return objD;
                    }
                }
                if (qVar == null) {
                    HMSLogger.b("OnPolicyChangeManager", "Video Track of Local Peer is null");
                }
                qVar2 = kotlin.q.a;
            }
            if (qVar2 == null) {
                HMSLogger.b("OnPolicyChangeManager", "Publish Params or Video params is null");
            }
            dVarD = bVar.d();
            if (dVarD != null && (aVarB = dVarD.b()) != null) {
                cVarB = hVarN.b();
                if (cVarB != null) {
                    live.hms.video.media.settings.b.a aVarA2 = cVarB.p().a();
                    aVarA2.c(aVarB.a());
                    bVarA = aVarA2.a();
                    aVar.a = null;
                    aVar.f6190b = null;
                    aVar.f6191e = 2;
                    if (cVarB.w(bVarA, aVar) == objD) {
                        return objD;
                    }
                    qVar3 = kotlin.q.a;
                }
                if (qVar3 == null) {
                    HMSLogger.b("OnPolicyChangeManager", "Audio Track of Local Peer is null");
                }
                qVar3 = kotlin.q.a;
            }
            if (qVar3 == null) {
                HMSLogger.b("OnPolicyChangeManager", "Publish Params or Audio params is null");
            }
            qVar3 = kotlin.q.a;
        }
        if (qVar3 == null) {
            HMSLogger.b("OnPolicyChangeManager", "Local Peer is null");
        }
        return kotlin.q.a;
        qVar = kotlin.q.a;
        if (qVar == null) {
            HMSLogger.b("OnPolicyChangeManager", "Video Track of Local Peer is null");
        }
        qVar2 = kotlin.q.a;
        if (qVar2 == null) {
            HMSLogger.b("OnPolicyChangeManager", "Publish Params or Video params is null");
        }
        dVarD = bVar.d();
        if (dVarD != null) {
            cVarB = hVarN.b();
            if (cVarB != null) {
                live.hms.video.media.settings.b.a aVarA3 = cVarB.p().a();
                aVarA3.c(aVarB.a());
                bVarA = aVarA3.a();
                aVar.a = null;
                aVar.f6190b = null;
                aVar.f6191e = 2;
                if (cVarB.w(bVarA, aVar) == objD) {
                    return objD;
                }
                qVar3 = kotlin.q.a;
            }
            if (qVar3 == null) {
                HMSLogger.b("OnPolicyChangeManager", "Audio Track of Local Peer is null");
            }
            qVar3 = kotlin.q.a;
        }
        if (qVar3 == null) {
            HMSLogger.b("OnPolicyChangeManager", "Publish Params or Audio params is null");
        }
        qVar3 = kotlin.q.a;
        if (qVar3 == null) {
            HMSLogger.b("OnPolicyChangeManager", "Local Peer is null");
        }
        return kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void r0(List<? extends live.hms.video.sdk.models.x> list) {
        live.hms.video.e.g gVar;
        live.hms.video.e.g gVar2;
        live.hms.video.e.i iVar;
        for (live.hms.video.sdk.models.x xVar : list) {
            if (xVar instanceof live.hms.video.sdk.models.x.h) {
                live.hms.video.sdk.models.x.h hVar = (live.hms.video.sdk.models.x.h) xVar;
                if (hVar.c() == HMSTrackUpdate.TRACK_REMOVED) {
                    live.hms.video.a.d.j.j(this.i, hVar.b().e(), 0L, 2, null);
                }
                live.hms.video.e.i iVar2 = this.q;
                if (iVar2 != null) {
                    iVar2.d(hVar.c(), hVar.b(), hVar.a());
                }
            } else {
                kotlin.q qVar = null;
                if (xVar instanceof live.hms.video.sdk.models.x.f) {
                    live.hms.video.e.i iVar3 = this.q;
                    if (iVar3 != null) {
                        live.hms.video.sdk.models.x.f fVar = (live.hms.video.sdk.models.x.f) xVar;
                        iVar3.b(fVar.b(), fVar.a());
                        qVar = kotlin.q.a;
                    }
                    if (qVar == null && (gVar = this.r) != null) {
                        live.hms.video.sdk.models.x.f fVar2 = (live.hms.video.sdk.models.x.f) xVar;
                        gVar.b(fVar2.b(), fVar2.a());
                    }
                } else if (xVar instanceof live.hms.video.sdk.models.x.a) {
                    live.hms.video.e.i iVar4 = this.q;
                    if (iVar4 != null) {
                        iVar4.g(((live.hms.video.sdk.models.x.a) xVar).a());
                    }
                } else if (xVar instanceof live.hms.video.sdk.models.x.g) {
                    live.hms.video.sdk.models.q qVarA = this.c.A();
                    if (qVarA != null) {
                        live.hms.video.e.i iVar5 = this.q;
                        if (iVar5 != null) {
                            iVar5.a(((live.hms.video.sdk.models.x.g) xVar).a(), qVarA);
                            qVar = kotlin.q.a;
                        }
                        if (qVar == null && (gVar2 = this.r) != null) {
                            gVar2.a(((live.hms.video.sdk.models.x.g) xVar).a(), qVarA);
                        }
                    }
                } else if (xVar instanceof live.hms.video.sdk.models.x.d) {
                    live.hms.video.e.i iVar6 = this.q;
                    if (iVar6 != null) {
                        live.hms.video.sdk.models.x.d dVar = (live.hms.video.sdk.models.x.d) xVar;
                        iVar6.j(new live.hms.video.sdk.models.p(dVar.a(), dVar.b(), dVar.c()));
                    }
                } else if (xVar instanceof live.hms.video.sdk.models.x.c) {
                    live.hms.video.e.i iVar7 = this.q;
                    if (iVar7 != null) {
                        live.hms.video.sdk.models.x.c cVar = (live.hms.video.sdk.models.x.c) xVar;
                        iVar7.i(new live.hms.video.sdk.models.o(cVar.a(), cVar.b(), cVar.c()));
                    }
                    kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new h(null), 3, null);
                } else if ((xVar instanceof live.hms.video.sdk.models.x.e) && (iVar = this.q) != null) {
                    live.hms.video.sdk.models.x.e eVar = (live.hms.video.sdk.models.x.e) xVar;
                    iVar.k(new live.hms.video.sdk.models.a0.a(eVar.c(), eVar.b(), eVar.a()));
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final HMSAudioManager s0() {
        return (HMSAudioManager) this.p.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final live.hms.video.e.k t0() {
        return (live.hms.video.e.k) this.n.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:37:0x0077 A[Catch: HMSException -> 0x0031, TRY_LEAVE, TryCatch #2 {HMSException -> 0x0031, blocks: (B:13:0x002d, B:35:0x0073, B:37:0x0077), top: B:48:0x002d }] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object u0(kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        i iVar;
        o oVar;
        live.hms.video.sdk.models.z.b bVarV;
        o oVar2;
        if (dVar instanceof i) {
            iVar = (i) dVar;
            int i2 = iVar.f6216e;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                iVar.f6216e = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                iVar = new i(dVar);
            }
        } else {
            iVar = new i(dVar);
        }
        Object obj = iVar.c;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = iVar.f6216e;
        kotlin.q qVar = null;
        if (i3 == 0) {
            kotlin.m.b(obj);
            try {
                bVarV = this.c.v();
                iVar.a = this;
                iVar.f6215b = bVarV;
                iVar.f6216e = 1;
                if (y0(bVarV, iVar) == objD) {
                    return objD;
                }
                oVar2 = this;
            } catch (HMSException e2) {
                e = e2;
                oVar = this;
                HMSLogger.b("OnPolicyChangeManager", kotlin.u.d.l.l("getLocalTracksByRoleAndApplySettings :: ", e.getMessage()));
                oVar.M0(e);
            }
        } else {
            if (i3 != 1) {
                if (i3 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                oVar = (o) iVar.a;
                try {
                    kotlin.m.b(obj);
                    qVar = kotlin.q.a;
                    if (qVar == null) {
                        HMSLogger.b("SDKDelegate", " No role found to apply publish-params");
                    }
                } catch (HMSException e3) {
                    e = e3;
                    HMSLogger.b("OnPolicyChangeManager", kotlin.u.d.l.l("getLocalTracksByRoleAndApplySettings :: ", e.getMessage()));
                    oVar.M0(e);
                }
                return kotlin.q.a;
            }
            bVarV = (live.hms.video.sdk.models.z.b) iVar.f6215b;
            oVar2 = (o) iVar.a;
            try {
                kotlin.m.b(obj);
            } catch (HMSException e4) {
                e = e4;
                oVar = oVar2;
                HMSLogger.b("OnPolicyChangeManager", kotlin.u.d.l.l("getLocalTracksByRoleAndApplySettings :: ", e.getMessage()));
                oVar.M0(e);
            }
        }
        if (bVarV == null) {
            oVar = oVar2;
        } else {
            iVar.a = oVar2;
            iVar.f6215b = null;
            iVar.f6216e = 2;
            if (oVar2.l0(bVarV, iVar) == objD) {
                return objD;
            }
            oVar = oVar2;
            qVar = kotlin.q.a;
        }
        if (qVar == null) {
            HMSLogger.b("SDKDelegate", " No role found to apply publish-params");
        }
        return kotlin.q.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final live.hms.video.sdk.managers.local.muteonphonecall.b v0() {
        return (live.hms.video.sdk.managers.local.muteonphonecall.b) this.S.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final live.hms.video.sdk.models.w w0() {
        return (live.hms.video.sdk.models.w) this.h.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final live.hms.video.f.b x0() {
        return (live.hms.video.f.b) this.m.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:53:0x0129 A[Catch: HMSException -> 0x013a, TRY_ENTER, TryCatch #4 {HMSException -> 0x013a, blocks: (B:53:0x0129, B:56:0x013e, B:57:0x0145), top: B:106:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x013e A[Catch: HMSException -> 0x013a, TryCatch #4 {HMSException -> 0x013a, blocks: (B:53:0x0129, B:56:0x013e, B:57:0x0145), top: B:106:0x0127 }] */
    /* JADX WARN: Code duplicated, block: B:64:0x0168  */
    /* JADX WARN: Code duplicated, block: B:68:0x0177  */
    /* JADX WARN: Code duplicated, block: B:69:0x0179  */
    /* JADX WARN: Code duplicated, block: B:78:0x0191  */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:82:0x01bc A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:83:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:85:0x01c2 A[Catch: HMSException -> 0x0047, TRY_ENTER, TryCatch #2 {HMSException -> 0x0047, blocks: (B:13:0x0042, B:85:0x01c2, B:86:0x01d1, B:87:0x01d8), top: B:103:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:86:0x01d1 A[Catch: HMSException -> 0x0047, TryCatch #2 {HMSException -> 0x0047, blocks: (B:13:0x0042, B:85:0x01c2, B:86:0x01d1, B:87:0x01d8), top: B:103:0x0042 }] */
    /* JADX WARN: Code duplicated, block: B:94:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:97:0x0204  */
    public final Object y0(live.hms.video.sdk.models.z.b bVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        l lVar;
        live.hms.video.sdk.models.h hVarN;
        live.hms.video.sdk.models.z.d dVarD;
        ArrayList<String> arrayListA;
        o oVar;
        live.hms.video.sdk.models.h hVar;
        live.hms.video.sdk.models.h hVar2;
        live.hms.video.sdk.models.h hVar3;
        live.hms.video.sdk.models.h hVar4;
        live.hms.video.sdk.models.z.d dVarD2;
        ArrayList<String> arrayListA2;
        live.hms.video.sdk.models.h hVar5;
        o oVar2;
        live.hms.video.sdk.models.h hVar6;
        live.hms.video.media.tracks.c cVarB;
        live.hms.video.media.tracks.e eVarK;
        live.hms.video.sdk.models.z.b bVar2 = bVar;
        if (dVar instanceof l) {
            lVar = (l) dVar;
            int i2 = lVar.h;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                lVar.h = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                lVar = new l(dVar);
            }
        } else {
            lVar = new l(dVar);
        }
        Object objQ = lVar.f;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = lVar.h;
        kotlin.q qVar = null;
        if (i3 == 0) {
            kotlin.m.b(objQ);
            hVarN = this.c.n();
            if (hVarN != null) {
                if (((bVar2 == null || (dVarD = bVar.d()) == null || (arrayListA = dVarD.a()) == null || !arrayListA.contains("audio")) ? false : true) && hVarN.b() == null) {
                    try {
                        w0().m(EVENT_TYPE.LOCAL_AUDIO_TRACK);
                        boolean zA = live.hms.video.utils.q.a.a(this.a);
                        HMSLogger.a("SDKDelegate", kotlin.u.d.l.l("Mic access available?: ", kotlin.t.j.a.b.a(zA)));
                        if (zA) {
                            live.hms.video.f.b bVarX0 = x0();
                            Context context = this.a;
                            live.hms.video.media.settings.e eVar = this.f6186b;
                            HMSTrackType hMSTrackType = HMSTrackType.AUDIO;
                            lVar.a = this;
                            lVar.f6219b = bVar2;
                            lVar.c = hVarN;
                            lVar.d = hVarN;
                            lVar.f6220e = hVarN;
                            lVar.h = 1;
                            objQ = bVarX0.q(context, eVar, hMSTrackType, lVar);
                            if (objQ == objD) {
                                return objD;
                            }
                            oVar = this;
                            hVar3 = hVarN;
                            hVar4 = hVar3;
                            if (objQ != null) {
                                throw new NullPointerException("null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalAudioTrack");
                            }
                            hVarN.s((live.hms.video.media.tracks.c) objQ);
                            oVar.w0().f(EVENT_TYPE.LOCAL_AUDIO_TRACK);
                            hVarN = hVar3;
                            hVar2 = hVar4;
                        } else {
                            w0().f(EVENT_TYPE.LOCAL_AUDIO_TRACK);
                            HMSException hMSExceptionB = ErrorFactory.c.b(ErrorFactory.c.a, ErrorFactory.Action.TRACK, "microphone", "Microphone was not available", false, null, null, 48, null);
                            hVarN.s(null);
                            live.hms.video.b.c cVarV = x0().v();
                            cVarV.f(live.hms.video.b.b.a.l(hMSExceptionB));
                            cVarV.d();
                            M0(hMSExceptionB);
                            oVar = this;
                            hVar2 = hVarN;
                        }
                    } catch (HMSException e2) {
                        e = e2;
                        oVar = this;
                        hVar2 = hVarN;
                        oVar.w0().f(EVENT_TYPE.LOCAL_AUDIO_TRACK);
                        HMSLogger.b("SDKDelegate", kotlin.u.d.l.l("Error in creating local audio track :: ", e));
                        hVar2.s(null);
                        oVar.M0(e);
                        cVarB = hVarN.b();
                        if (cVarB != null) {
                            oVar.c.b(cVarB);
                        }
                        live.hms.video.sdk.models.h hVar7 = hVar2;
                        hVar = hVarN;
                        hVarN = hVar7;
                        if (bVar2 == null && (dVarD2 = bVar2.d()) != null && (arrayListA2 = dVarD2.a()) != null && arrayListA2.contains("video")) {
                            oVar.w0().m(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                            live.hms.video.f.b bVarX1 = oVar.x0();
                            Context context2 = oVar.a;
                            live.hms.video.media.settings.e eVar2 = oVar.f6186b;
                            HMSTrackType hMSTrackType2 = HMSTrackType.VIDEO;
                            lVar.a = oVar;
                            lVar.f6219b = hVarN;
                            lVar.c = hVar;
                            lVar.d = hVarN;
                            lVar.f6220e = null;
                            lVar.h = 2;
                            objQ = bVarX1.q(context2, eVar2, hMSTrackType2, lVar);
                            if (objQ == objD) {
                                return objD;
                            }
                            hVar6 = hVarN;
                            hVar5 = hVar;
                            oVar2 = oVar;
                            if (objQ == null) {
                                throw new NullPointerException("null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalVideoTrack");
                            }
                            hVar6.t((live.hms.video.media.tracks.e) objQ);
                            oVar2.w0().f(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                            eVarK = hVar5.k();
                            if (eVarK != null) {
                                oVar2.c.b(eVarK);
                            }
                        }
                        qVar = kotlin.q.a;
                        if (qVar == null) {
                            HMSLogger.b("SDKDelegate", "initLocalTracks() :: Local Peer is null");
                        }
                        return kotlin.q.a;
                    }
                    cVarB = hVarN.b();
                    if (cVarB != null) {
                        oVar.c.b(cVarB);
                    }
                    live.hms.video.sdk.models.h hVar8 = hVar2;
                    hVar = hVarN;
                    hVarN = hVar8;
                } else {
                    oVar = this;
                    hVar = hVarN;
                }
                if (bVar2 == null && (dVarD2 = bVar2.d()) != null && (arrayListA2 = dVarD2.a()) != null && arrayListA2.contains("video")) {
                    oVar.w0().m(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                    live.hms.video.f.b bVarX2 = oVar.x0();
                    Context context3 = oVar.a;
                    live.hms.video.media.settings.e eVar3 = oVar.f6186b;
                    HMSTrackType hMSTrackType3 = HMSTrackType.VIDEO;
                    lVar.a = oVar;
                    lVar.f6219b = hVarN;
                    lVar.c = hVar;
                    lVar.d = hVarN;
                    lVar.f6220e = null;
                    lVar.h = 2;
                    objQ = bVarX2.q(context3, eVar3, hMSTrackType3, lVar);
                    if (objQ == objD) {
                        return objD;
                    }
                    hVar6 = hVarN;
                    hVar5 = hVar;
                    oVar2 = oVar;
                    if (objQ == null) {
                        throw new NullPointerException("null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalVideoTrack");
                    }
                    hVar6.t((live.hms.video.media.tracks.e) objQ);
                    oVar2.w0().f(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                    eVarK = hVar5.k();
                    if (eVarK != null) {
                        oVar2.c.b(eVarK);
                    }
                }
                qVar = kotlin.q.a;
            }
        } else if (i3 == 1) {
            live.hms.video.sdk.models.h hVar9 = (live.hms.video.sdk.models.h) lVar.f6220e;
            hVarN = (live.hms.video.sdk.models.h) lVar.d;
            hVar2 = (live.hms.video.sdk.models.h) lVar.c;
            live.hms.video.sdk.models.z.b bVar3 = (live.hms.video.sdk.models.z.b) lVar.f6219b;
            oVar = (o) lVar.a;
            try {
                kotlin.m.b(objQ);
                hVarN = hVar9;
                bVar2 = bVar3;
                hVar4 = hVar2;
                hVar3 = hVarN;
                try {
                    if (objQ != null) {
                        throw new NullPointerException("null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalAudioTrack");
                    }
                    hVarN.s((live.hms.video.media.tracks.c) objQ);
                    oVar.w0().f(EVENT_TYPE.LOCAL_AUDIO_TRACK);
                    hVarN = hVar3;
                    hVar2 = hVar4;
                    cVarB = hVarN.b();
                    if (cVarB != null) {
                        oVar.c.b(cVarB);
                    }
                    live.hms.video.sdk.models.h hVar10 = hVar2;
                    hVar = hVarN;
                    hVarN = hVar10;
                    if ((bVar2 == null && (dVarD2 = bVar2.d()) != null && (arrayListA2 = dVarD2.a()) != null && arrayListA2.contains("video")) && hVarN.k() == null) {
                        try {
                            oVar.w0().m(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                            live.hms.video.f.b bVarX3 = oVar.x0();
                            Context context4 = oVar.a;
                            live.hms.video.media.settings.e eVar4 = oVar.f6186b;
                            HMSTrackType hMSTrackType4 = HMSTrackType.VIDEO;
                            lVar.a = oVar;
                            lVar.f6219b = hVarN;
                            lVar.c = hVar;
                            lVar.d = hVarN;
                            lVar.f6220e = null;
                            lVar.h = 2;
                            objQ = bVarX3.q(context4, eVar4, hMSTrackType4, lVar);
                            if (objQ == objD) {
                                return objD;
                            }
                            hVar6 = hVarN;
                            hVar5 = hVar;
                            oVar2 = oVar;
                            if (objQ == null) {
                                throw new NullPointerException("null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalVideoTrack");
                            }
                            hVar6.t((live.hms.video.media.tracks.e) objQ);
                            oVar2.w0().f(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                            eVarK = hVar5.k();
                            if (eVarK != null) {
                                oVar2.c.b(eVarK);
                            }
                        } catch (HMSException e3) {
                            e = e3;
                            hVar5 = hVar;
                            oVar2 = oVar;
                            oVar2.w0().f(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                            HMSLogger.b("SDKDelegate", kotlin.u.d.l.l("Error in creating local video track :: ", e));
                            hVarN.t(null);
                            oVar2.M0(e);
                        }
                    }
                    qVar = kotlin.q.a;
                } catch (HMSException e4) {
                    e = e4;
                    hVarN = hVar3;
                    hVar2 = hVar4;
                    oVar.w0().f(EVENT_TYPE.LOCAL_AUDIO_TRACK);
                    HMSLogger.b("SDKDelegate", kotlin.u.d.l.l("Error in creating local audio track :: ", e));
                    hVar2.s(null);
                    oVar.M0(e);
                }
            } catch (HMSException e5) {
                e = e5;
                bVar2 = bVar3;
                oVar.w0().f(EVENT_TYPE.LOCAL_AUDIO_TRACK);
                HMSLogger.b("SDKDelegate", kotlin.u.d.l.l("Error in creating local audio track :: ", e));
                hVar2.s(null);
                oVar.M0(e);
                cVarB = hVarN.b();
                if (cVarB != null) {
                    oVar.c.b(cVarB);
                }
                live.hms.video.sdk.models.h hVar11 = hVar2;
                hVar = hVarN;
                hVarN = hVar11;
                if (bVar2 == null && (dVarD2 = bVar2.d()) != null && (arrayListA2 = dVarD2.a()) != null && arrayListA2.contains("video")) {
                    oVar.w0().m(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                    live.hms.video.f.b bVarX4 = oVar.x0();
                    Context context5 = oVar.a;
                    live.hms.video.media.settings.e eVar5 = oVar.f6186b;
                    HMSTrackType hMSTrackType5 = HMSTrackType.VIDEO;
                    lVar.a = oVar;
                    lVar.f6219b = hVarN;
                    lVar.c = hVar;
                    lVar.d = hVarN;
                    lVar.f6220e = null;
                    lVar.h = 2;
                    objQ = bVarX4.q(context5, eVar5, hMSTrackType5, lVar);
                    if (objQ == objD) {
                        return objD;
                    }
                    hVar6 = hVarN;
                    hVar5 = hVar;
                    oVar2 = oVar;
                    if (objQ == null) {
                        throw new NullPointerException("null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalVideoTrack");
                    }
                    hVar6.t((live.hms.video.media.tracks.e) objQ);
                    oVar2.w0().f(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                    eVarK = hVar5.k();
                    if (eVarK != null) {
                        oVar2.c.b(eVarK);
                    }
                }
                qVar = kotlin.q.a;
                if (qVar == null) {
                    HMSLogger.b("SDKDelegate", "initLocalTracks() :: Local Peer is null");
                }
                return kotlin.q.a;
            }
        } else {
            if (i3 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            hVar6 = (live.hms.video.sdk.models.h) lVar.d;
            hVar5 = (live.hms.video.sdk.models.h) lVar.c;
            hVarN = (live.hms.video.sdk.models.h) lVar.f6219b;
            oVar2 = (o) lVar.a;
            try {
                kotlin.m.b(objQ);
                if (objQ == null) {
                    throw new NullPointerException("null cannot be cast to non-null type live.hms.video.media.tracks.HMSLocalVideoTrack");
                }
                hVar6.t((live.hms.video.media.tracks.e) objQ);
                oVar2.w0().f(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                eVarK = hVar5.k();
                if (eVarK != null) {
                    oVar2.c.b(eVarK);
                }
                qVar = kotlin.q.a;
            } catch (HMSException e6) {
                e = e6;
                oVar2.w0().f(EVENT_TYPE.LOCAL_VIDEO_TRACK);
                HMSLogger.b("SDKDelegate", kotlin.u.d.l.l("Error in creating local video track :: ", e));
                hVarN.t(null);
                oVar2.M0(e);
            }
        }
        if (qVar == null) {
            HMSLogger.b("SDKDelegate", "initLocalTracks() :: Local Peer is null");
        }
        return kotlin.q.a;
    }

    public final Object A0(live.hms.video.sdk.models.b bVar, live.hms.video.e.i iVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objG = kotlinx.coroutines.h.g(d1.c(), new m(iVar, bVar, null), dVar);
        return objG == kotlin.coroutines.intrinsics.c.d() ? objG : kotlin.q.a;
    }

    public final Object B0(kotlin.t.d<? super kotlin.q> dVar) {
        Object objG = kotlinx.coroutines.h.g(live.hms.video.utils.j.a.j(), new n(null), dVar);
        return objG == kotlin.coroutines.intrinsics.c.d() ? objG : kotlin.q.a;
    }

    /* JADX WARN: Code duplicated, block: B:31:0x008a A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object C0(kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        C0371o c0371o;
        o oVar;
        if (dVar instanceof C0371o) {
            c0371o = (C0371o) dVar;
            int i2 = c0371o.d;
            if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                c0371o.d = i2 - RecyclerView.UNDEFINED_DURATION;
            } else {
                c0371o = new C0371o(dVar);
            }
        } else {
            c0371o = new C0371o(dVar);
        }
        Object obj = c0371o.f6230b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i3 = c0371o.d;
        if (i3 != 0) {
            if (i3 == 1) {
                oVar = (o) c0371o.a;
                kotlin.m.b(obj);
            } else if (i3 == 2) {
                oVar = (o) c0371o.a;
                kotlin.m.b(obj);
                c0371o.a = null;
                c0371o.d = 3;
                if (oVar.Z0(c0371o) == objD) {
                    return objD;
                }
            } else {
                if (i3 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            live.hms.video.d.a.d.a.a();
            live.hms.video.utils.p.a.e();
            return kotlin.q.a;
        }
        kotlin.m.b(obj);
        v0<kotlin.q> v0Var = this.f6187e;
        if (v0Var != null) {
            z1.a.a(v0Var, null, 1, null);
        }
        this.d.close();
        this.O.close();
        live.hms.video.a.d.j jVar = this.i;
        c0371o.a = this;
        c0371o.d = 1;
        if (live.hms.video.a.d.j.g(jVar, 0L, c0371o, 1, null) == objD) {
            return objD;
        }
        oVar = this;
        live.hms.video.f.b bVarX0 = oVar.x0();
        c0371o.a = oVar;
        c0371o.d = 2;
        if (bVarX0.g(c0371o) == objD) {
            return objD;
        }
        c0371o.a = null;
        c0371o.d = 3;
        if (oVar.Z0(c0371o) == objD) {
            return objD;
        }
        live.hms.video.d.a.d.a.a();
        live.hms.video.utils.p.a.e();
        return kotlin.q.a;
    }

    public final Object F0(live.hms.video.sdk.models.b bVar, live.hms.video.e.g gVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objG = kotlinx.coroutines.h.g(d1.c(), new u(gVar, bVar, null), dVar);
        return objG == kotlin.coroutines.intrinsics.c.d() ? objG : kotlin.q.a;
    }

    public final void I0(live.hms.video.sdk.models.n nVar, String str, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(nVar, "peer");
        kotlin.u.d.l.e(str, "reason");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new x(nVar, str, dVar, null), 3, null);
    }

    public final void J0(live.hms.video.sdk.models.p pVar, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(pVar, "hmsRoleChangeRequest");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        String strA = pVar.b().a();
        live.hms.video.sdk.models.z.b bVarV = this.c.v();
        if (kotlin.u.d.l.a(strA, bVarV == null ? null : bVarV.a())) {
            HMSLogger.b("SDKDelegate", "Cannot change Role to exisiting role");
        } else {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new y(pVar, dVar, null), 3, null);
        }
    }

    public final void K0(live.hms.video.sdk.models.l lVar, live.hms.video.sdk.models.z.b bVar, boolean z2, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(lVar, "forPeer");
        kotlin.u.d.l.e(bVar, "toRole");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new z(lVar, this, bVar, z2, dVar, null), 3, null);
    }

    public final void L0(live.hms.video.sdk.models.i iVar, live.hms.video.e.f fVar) {
        kotlin.u.d.l.e(iVar, "hmsMessage");
        kotlin.u.d.l.e(fVar, "hmsMessageResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new b0(iVar, this, fVar, null), 3, null);
    }

    public final void M0(HMSException hMSException) {
        kotlin.u.d.l.e(hMSException, "ex");
        live.hms.video.e.g gVar = this.r;
        if (gVar != null) {
            gVar.f(hMSException);
        }
        live.hms.video.e.i iVar = this.q;
        if (iVar == null) {
            return;
        }
        iVar.f(hMSException);
    }

    public final void N0(String str, String str2, List<live.hms.video.sdk.models.z.b> list, live.hms.video.e.f fVar) {
        kotlin.u.d.l.e(str, "type");
        kotlin.u.d.l.e(str2, "message");
        kotlin.u.d.l.e(list, "rolesTo");
        kotlin.u.d.l.e(fVar, "hmsMessageResultListener");
        live.hms.video.sdk.models.h hVarN = this.c.n();
        if (hVarN == null) {
            fVar.f(ErrorFactory.a.b(ErrorFactory.a.a, null, null, null, null, 15, null));
        } else {
            L0(new live.hms.video.sdk.models.i(str2, str, new live.hms.video.sdk.models.j(null, list, HMSMessageRecipientType.ROLES, 1, null), System.currentTimeMillis(), hVarN), fVar);
        }
    }

    public final void O0(String str, String str2, live.hms.video.e.f fVar) {
        kotlin.u.d.l.e(str, "type");
        kotlin.u.d.l.e(str2, "message");
        kotlin.u.d.l.e(fVar, "hmsMessageResultListener");
        live.hms.video.sdk.models.h hVarN = this.c.n();
        if (hVarN == null) {
            fVar.f(ErrorFactory.a.b(ErrorFactory.a.a, null, null, null, null, 15, null));
        } else {
            L0(new live.hms.video.sdk.models.i(str2, str, null, System.currentTimeMillis(), hVarN, 4, null), fVar);
        }
    }

    public final void P0(String str, String str2, live.hms.video.sdk.models.l lVar, live.hms.video.e.f fVar) {
        kotlin.u.d.l.e(str, "type");
        kotlin.u.d.l.e(str2, "message");
        kotlin.u.d.l.e(lVar, "peerTo");
        kotlin.u.d.l.e(fVar, "hmsMessageResultListener");
        live.hms.video.sdk.models.h hVarN = this.c.n();
        if (hVarN == null) {
            fVar.f(ErrorFactory.a.b(ErrorFactory.a.a, null, null, null, null, 15, null));
        } else {
            L0(new live.hms.video.sdk.models.i(str2, str, new live.hms.video.sdk.models.j(lVar, null, HMSMessageRecipientType.PEER, 2, null), System.currentTimeMillis(), hVarN), fVar);
        }
    }

    public final void R0(live.hms.video.e.e eVar) {
        this.f6189u.c(eVar);
    }

    public final void S0(boolean z2) {
        this.V = z2;
    }

    public final void T0(live.hms.video.sdk.models.c cVar, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(cVar, PaymentConstants.Category.CONFIG);
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new c0(cVar, dVar, null), 3, null);
    }

    public final void U0(live.hms.video.sdk.models.m mVar, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(mVar, PaymentConstants.Category.CONFIG);
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new d0(mVar, dVar, null), 3, null);
    }

    public final void V0(live.hms.video.e.d dVar, Intent intent, Notification notification) {
        kotlin.u.d.l.e(dVar, "resultListener");
        if (this.V) {
            HMSLogger.b("SDKDelegate", "Cannot start screenshare again as it is already shared");
        } else {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new e0(intent, notification, dVar, null), 3, null);
        }
    }

    public final void W0(live.hms.video.sdk.models.c cVar, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new h0(cVar, dVar, null), 3, null);
    }

    public final void X0(live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new i0(dVar, null), 3, null);
    }

    public final void Y0(live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(dVar, "resultListener");
        HMSLogger.a("SDKDelegate", kotlin.u.d.l.l("transport state : ", this.o));
        if (this.o == TransportState.Joined) {
            kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new j0(dVar, null), 3, null);
            return;
        }
        String str = "stopScreenshare :: Cannot unpublish screenshare because transportis in " + this.o + " state";
        HMSLogger.b("SDKDelegate", str);
        dVar.f(ErrorFactory.c.f(ErrorFactory.c.a, ErrorFactory.Action.TRACK, str, null, null, 12, null));
    }

    public final void m0(String str, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(str, "metadata");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new c(str, dVar, null), 3, null);
    }

    public final void n0(String str, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(str, "name");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new d(str, dVar, null), 3, null);
    }

    public final void o0(live.hms.video.media.tracks.i iVar, boolean z2, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(iVar, "hmsTrack");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new e(iVar, dVar, z2, null), 3, null);
    }

    public final void p0(boolean z2, HMSTrackType hMSTrackType, String str, List<String> list, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new f(z2, hMSTrackType, str, list, dVar, null), 3, null);
    }

    public final void q0(String str, boolean z2, live.hms.video.e.d dVar) {
        kotlin.u.d.l.e(str, "reason");
        kotlin.u.d.l.e(dVar, "hmsActionResultListener");
        kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new g(str, z2, dVar, null), 3, null);
    }

    public final boolean z0() {
        return this.V;
    }
}

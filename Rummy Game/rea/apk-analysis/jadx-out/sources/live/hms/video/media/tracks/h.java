package live.hms.video.media.tracks;

import android.app.Notification;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.KotlinNothingValueException;
import kotlin.m;
import kotlin.q;
import kotlin.u.c.p;
import kotlin.u.d.l;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.z1;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import live.hms.video.services.HMSScreenCaptureService;
import live.hms.video.utils.HMSLogger;
import org.webrtc.b2;

/* JADX INFO: compiled from: HMSScreenCapturer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements b {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b2 f6346b;
    private final Intent c;
    private final HMSVideoTrackSettings d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private z1 f6347e;
    private HMSScreenCaptureService f;
    private final Intent g;
    private final a h;

    /* JADX INFO: compiled from: HMSScreenCapturer.kt */
    public static final class a implements ServiceConnection {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.a<q> f6348b;

        /* JADX INFO: renamed from: live.hms.video.media.tracks.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: HMSScreenCapturer.kt */
        @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSScreenCapturer$serviceConnection$1$onServiceConnected$1", f = "HMSScreenCapturer.kt", l = {55}, m = "invokeSuspend")
        static final class C0380a extends kotlin.t.j.a.k implements p<o0, kotlin.t.d<? super q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f6349b;
            final /* synthetic */ h c;
            final /* synthetic */ kotlin.u.c.a<q> d;

            /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
            /* JADX INFO: renamed from: live.hms.video.media.tracks.h$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HMSScreenCapturer.kt */
            static final class C0381a<T> implements kotlinx.coroutines.flow.f {
                final /* synthetic */ kotlin.u.c.a<q> a;

                C0381a(kotlin.u.c.a<q> aVar) {
                    this.a = aVar;
                }

                public final Object a(boolean z, kotlin.t.d<? super q> dVar) {
                    q qVarC = this.a.c();
                    return qVarC == kotlin.coroutines.intrinsics.c.d() ? qVarC : q.a;
                }

                @Override // kotlinx.coroutines.flow.f
                public /* bridge */ /* synthetic */ Object b(Object obj, kotlin.t.d dVar) {
                    return a(((Boolean) obj).booleanValue(), dVar);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            C0380a(h hVar, kotlin.u.c.a<q> aVar, kotlin.t.d<? super C0380a> dVar) {
                super(2, dVar);
                this.c = hVar;
                this.d = aVar;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
                return ((C0380a) create(o0Var, dVar)).invokeSuspend(q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
                return new C0380a(this.c, this.d, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                u<Boolean> uVarD;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f6349b;
                if (i == 0) {
                    m.b(obj);
                    HMSScreenCaptureService hMSScreenCaptureService = this.c.f;
                    if (hMSScreenCaptureService == null || (uVarD = hMSScreenCaptureService.d()) == null) {
                        return q.a;
                    }
                    C0381a c0381a = new C0381a(this.d);
                    this.f6349b = 1;
                    if (uVarD.a(c0381a, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    m.b(obj);
                }
                throw new KotlinNothingValueException();
            }
        }

        a(kotlin.u.c.a<q> aVar) {
            this.f6348b = aVar;
        }

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            h hVar = h.this;
            if (iBinder == null) {
                throw new NullPointerException("null cannot be cast to non-null type live.hms.video.services.HMSScreenCaptureService.LocalBinder");
            }
            hVar.f = ((HMSScreenCaptureService.a) iBinder).a();
            HMSScreenCaptureService hMSScreenCaptureService = h.this.f;
            if (hMSScreenCaptureService != null) {
                hMSScreenCaptureService.e(h.this.c, h.this.d, h.this.f6346b);
            }
            h hVar2 = h.this;
            hVar2.f6347e = kotlinx.coroutines.j.d(live.hms.video.utils.j.a, null, null, new C0380a(hVar2, this.f6348b, null), 3, null);
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            h.this.f = null;
        }
    }

    public h(Context context, b2 b2Var, Intent intent, HMSVideoTrackSettings hMSVideoTrackSettings, Notification notification, kotlin.u.c.a<q> aVar) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        l.e(b2Var, "source");
        l.e(hMSVideoTrackSettings, "hmsVideoTrackSettings");
        l.e(aVar, "endScreenShare");
        this.a = context;
        this.f6346b = b2Var;
        this.c = intent;
        this.d = hMSVideoTrackSettings;
        Intent intent2 = new Intent(this.a, (Class<?>) HMSScreenCaptureService.class);
        intent2.putExtra("hms_screenshare_notification_extra", notification);
        q qVar = q.a;
        this.g = intent2;
        this.h = new a(aVar);
    }

    private final void g() {
        this.a.bindService(this.g, this.h, 1);
    }

    @Override // live.hms.video.media.tracks.b
    public void start() {
        g();
    }

    @Override // live.hms.video.media.tracks.b
    public void stop() {
        z1 z1Var = this.f6347e;
        if (z1Var != null) {
            z1.a.a(z1Var, null, 1, null);
        }
        HMSScreenCaptureService hMSScreenCaptureService = this.f;
        if (hMSScreenCaptureService != null) {
            hMSScreenCaptureService.f();
            this.a.unbindService(this.h);
        }
        this.f = null;
        HMSLogger.a.n("HMSScreenCapturer", "destroyed from capturer");
    }
}

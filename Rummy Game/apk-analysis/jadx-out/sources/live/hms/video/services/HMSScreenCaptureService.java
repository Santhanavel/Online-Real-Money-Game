package live.hms.video.services;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.media.projection.MediaProjection;
import android.os.Binder;
import android.os.Build;
import android.os.IBinder;
import androidx.core.app.i;
import kotlin.m;
import kotlin.q;
import kotlin.t.j.a.f;
import kotlin.t.j.a.k;
import kotlin.u.c.p;
import kotlin.u.d.l;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.flow.z;
import kotlinx.coroutines.j;
import kotlinx.coroutines.o0;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.r;
import org.webrtc.VideoFrame;
import org.webrtc.b2;
import org.webrtc.h0;
import org.webrtc.p1;
import org.webrtc.u1;

/* JADX INFO: compiled from: HMSScreenCaptureService.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class HMSScreenCaptureService extends Service {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private p1 f6468b;
    private Notification d;
    private int f;
    private final String a = HMSScreenCaptureService.class.getSimpleName();
    private final IBinder c = new a(this);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u<Boolean> f6469e = z.b(0, 0, null, 7, null);

    /* JADX INFO: compiled from: HMSScreenCaptureService.kt */
    public final class a extends Binder {
        final /* synthetic */ HMSScreenCaptureService a;

        public a(HMSScreenCaptureService hMSScreenCaptureService) {
            l.e(hMSScreenCaptureService, "this$0");
            this.a = hMSScreenCaptureService;
        }

        public final HMSScreenCaptureService a() {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: HMSScreenCaptureService.kt */
    @f(c = "live.hms.video.services.HMSScreenCaptureService$onStartCommand$1", f = "HMSScreenCaptureService.kt", l = {168}, m = "invokeSuspend")
    static final class b extends k implements p<o0, kotlin.t.d<? super q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f6470b;

        b(kotlin.t.d<? super b> dVar) {
            super(2, dVar);
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super q> dVar) {
            return ((b) create(o0Var, dVar)).invokeSuspend(q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<q> create(Object obj, kotlin.t.d<?> dVar) {
            return HMSScreenCaptureService.this.new b(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f6470b;
            if (i == 0) {
                m.b(obj);
                u<Boolean> uVarD = HMSScreenCaptureService.this.d();
                Boolean boolA = kotlin.t.j.a.b.a(true);
                this.f6470b = 1;
                if (uVarD.b(boolA, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                m.b(obj);
            }
            return q.a;
        }
    }

    /* JADX INFO: compiled from: HMSScreenCaptureService.kt */
    public static final class c extends MediaProjection.Callback {
        c() {
        }

        @Override // android.media.projection.MediaProjection.Callback
        public void onStop() {
            HMSLogger.b("HMSScreenCapturer", "onstop of screen capturer");
        }
    }

    /* JADX INFO: compiled from: HMSScreenCaptureService.kt */
    public static final class d implements h0 {
        final /* synthetic */ b2 a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ HMSScreenCaptureService f6471b;

        d(b2 b2Var, HMSScreenCaptureService hMSScreenCaptureService) {
            this.a = b2Var;
            this.f6471b = hMSScreenCaptureService;
        }

        @Override // org.webrtc.h0
        public void a(VideoFrame videoFrame) {
            this.a.h().a(videoFrame);
            if (videoFrame == null) {
                return;
            }
            this.f6471b.b(videoFrame);
        }

        @Override // org.webrtc.h0
        public void c() {
            this.a.h().c();
        }

        @Override // org.webrtc.h0
        public void d(boolean z) {
            this.a.h().d(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b(VideoFrame videoFrame) {
        live.hms.video.utils.l lVar = live.hms.video.utils.l.a;
        Context applicationContext = getApplicationContext();
        l.d(applicationContext, "applicationContext");
        int iD = lVar.d(applicationContext);
        if (live.hms.video.utils.l.a.h(iD, this.f)) {
            this.f = iD;
            p1 p1Var = this.f6468b;
            if (p1Var != null) {
                p1Var.c(videoFrame.a().b(), videoFrame.a().a(), 30);
            } else {
                l.q("capturer");
                throw null;
            }
        }
    }

    private final void c() {
        String channelId;
        Notification notification = this.d;
        String str = "ScreenCapture channel";
        if (notification != null && (channelId = notification.getChannelId()) != null) {
            str = channelId;
        }
        ((NotificationManager) getApplicationContext().getSystemService(NotificationManager.class)).createNotificationChannel(new NotificationChannel(str, "Screen Capture Service Channel", 3));
    }

    public final u<Boolean> d() {
        return this.f6469e;
    }

    public final void e(Intent intent, HMSVideoTrackSettings hMSVideoTrackSettings, b2 b2Var) {
        l.e(hMSVideoTrackSettings, "hmsVideoTrackSettings");
        l.e(b2Var, "source");
        p1 p1Var = new p1(intent, new c());
        this.f6468b = p1Var;
        if (p1Var == null) {
            l.q("capturer");
            throw null;
        }
        p1Var.f(u1.i("local-screen-capturer-thread", r.a.a()), getApplicationContext(), new d(b2Var, this));
        p1 p1Var2 = this.f6468b;
        if (p1Var2 != null) {
            p1Var2.e(hMSVideoTrackSettings.f().b(), hMSVideoTrackSettings.f().a(), 30);
        } else {
            l.q("capturer");
            throw null;
        }
    }

    public final void f() {
        p1 p1Var = this.f6468b;
        if (p1Var == null) {
            l.q("capturer");
            throw null;
        }
        p1Var.d();
        stopSelf();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        this.d = intent == null ? null : (Notification) intent.getParcelableExtra("hms_screenshare_notification_extra");
        HMSLogger hMSLogger = HMSLogger.a;
        String str = this.a;
        l.d(str, "TAG");
        hMSLogger.n(str, l.l("Is customer intent null? ", Boolean.valueOf(this.d == null)));
        if (Build.VERSION.SDK_INT >= 26) {
            c();
        }
        Notification notificationD = this.d;
        if (notificationD == null) {
            i.e eVar = new i.e(this, "ScreenCapture channel");
            eVar.r("Service running in background");
            eVar.q("Screen Capture is running in background");
            notificationD = eVar.d();
            l.d(notificationD, "Builder(this, NOTIFICATION_CHANNEL_ID)\n                .setContentTitle(\"Service running in background\")\n                .setContentText(\"Screen Capture is running in background\")\n                .build()");
        }
        startForeground(123, notificationD);
        return this.c;
    }

    @Override // android.app.Service
    public void onDestroy() {
        HMSLogger hMSLogger = HMSLogger.a;
        String str = this.a;
        l.d(str, "TAG");
        hMSLogger.n(str, "Being destroyed from the service");
        p1 p1Var = this.f6468b;
        if (p1Var == null) {
            l.q("capturer");
            throw null;
        }
        p1Var.d();
        super.onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (l.a(intent == null ? null : intent.getAction(), "AudioCaptureService:Stop")) {
            j.d(live.hms.video.utils.j.a, null, null, new b(null), 3, null);
        }
        return iOnStartCommand;
    }
}

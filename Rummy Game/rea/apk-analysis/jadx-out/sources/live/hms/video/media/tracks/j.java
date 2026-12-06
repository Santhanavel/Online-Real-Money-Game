package live.hms.video.media.tracks;

import android.content.Context;
import android.util.AndroidException;
import androidx.recyclerview.widget.RecyclerView;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.q;
import kotlin.u.d.l;
import kotlinx.coroutines.w;
import kotlinx.coroutines.y;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.m;
import live.hms.video.utils.r;
import org.webrtc.a0;
import org.webrtc.b2;
import org.webrtc.c0;
import org.webrtc.d0;
import org.webrtc.e0;
import org.webrtc.g0;
import org.webrtc.q1;
import org.webrtc.u1;

/* JADX INFO: compiled from: HMSVideoCapturer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j implements live.hms.video.media.tracks.b {
    private b2 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private HMSVideoTrackSettings f6352b;
    private final live.hms.video.b.c c;
    private final g0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final u1 f6353e;
    private final e0 f;
    private String g;
    private HMSVideoTrackSettings.CameraFacing h;

    /* JADX INFO: compiled from: HMSVideoCapturer.kt */
    public static final class a implements g0.a {
        private final String a;

        a() {
            this.a = "DeviceName=" + j.this.g + " CameraVideoCapturer.CameraEventsHandler.";
        }

        @Override // org.webrtc.g0.a
        public void a() {
            HMSLogger.a("HMSVideoCapturer", l.l(this.a, "onCameraClosed"));
        }

        @Override // org.webrtc.g0.a
        public void b(String str) {
            HMSLogger.a("HMSVideoCapturer", this.a + "onCameraOpening: " + ((Object) str));
        }

        @Override // org.webrtc.g0.a
        public void c() {
            HMSLogger.a("HMSVideoCapturer", l.l(this.a, "onFirstFrameAvailable"));
        }

        @Override // org.webrtc.g0.a
        public void d(String str) {
            HMSLogger.a("HMSVideoCapturer", this.a + "onCameraFreezed: " + ((Object) str));
        }

        @Override // org.webrtc.g0.a
        public void e(String str) {
            HMSLogger.b("HMSVideoCapturer", this.a + "onCameraError: " + ((Object) str));
        }

        @Override // org.webrtc.g0.a
        public void f() {
            HMSLogger.a("HMSVideoCapturer", l.l(this.a, "onCameraDisconnected"));
        }
    }

    /* JADX INFO: compiled from: HMSVideoCapturer.kt */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[HMSVideoTrackSettings.CameraFacing.values().length];
            iArr[HMSVideoTrackSettings.CameraFacing.FRONT.ordinal()] = 1;
            iArr[HMSVideoTrackSettings.CameraFacing.BACK.ordinal()] = 2;
            a = iArr;
        }
    }

    /* JADX INFO: compiled from: HMSVideoCapturer.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSVideoCapturer", f = "HMSVideoCapturer.kt", l = {133}, m = "switchCamera")
    static final class c extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f6355b;
        Object c;
        /* synthetic */ Object d;
        int f;

        c(kotlin.t.d<? super c> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.d = obj;
            this.f |= RecyclerView.UNDEFINED_DURATION;
            return j.this.g(null, null, this);
        }
    }

    /* JADX INFO: compiled from: HMSVideoCapturer.kt */
    @kotlin.t.j.a.f(c = "live.hms.video.media.tracks.HMSVideoCapturer", f = "HMSVideoCapturer.kt", l = {179}, m = "switchCamera")
    static final class d extends kotlin.t.j.a.d {
        /* synthetic */ Object a;
        int c;

        d(kotlin.t.d<? super d> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return j.this.f(null, null, this);
        }
    }

    /* JADX INFO: compiled from: HMSVideoCapturer.kt */
    public static final class e implements g0.c {
        final /* synthetic */ live.hms.video.e.d a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ w<String> f6358b;

        e(live.hms.video.e.d dVar, w<String> wVar) {
            this.a = dVar;
            this.f6358b = wVar;
        }

        @Override // org.webrtc.g0.c
        public void a(boolean z) {
            live.hms.video.e.d dVar = this.a;
            if (dVar != null) {
                dVar.onSuccess();
            }
            this.f6358b.E(null);
        }

        @Override // org.webrtc.g0.c
        public void b(String str) {
            l.e(str, "errorDescription");
            live.hms.video.e.d dVar = this.a;
            if (dVar != null) {
                dVar.f(ErrorFactory.c.f(ErrorFactory.c.a, ErrorFactory.Action.TRACK, str, null, null, 12, null));
            }
            this.f6358b.E(str);
        }
    }

    public j(Context context, b2 b2Var, HMSVideoTrackSettings hMSVideoTrackSettings, live.hms.video.b.c cVar) {
        HMSVideoTrackSettings.CameraFacing cameraFacing;
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        l.e(b2Var, "source");
        l.e(hMSVideoTrackSettings, "settings");
        l.e(cVar, "analyticsEventsService");
        this.a = b2Var;
        this.f6352b = hMSVideoTrackSettings;
        this.c = cVar;
        u1 u1VarI = u1.i("local-camera-capturer-thread", r.a.a());
        l.d(u1VarI, "create(\n    LOCAL_CAMERA_CAPTURER_THREAD,\n    SharedEglContext.context\n  )");
        this.f6353e = u1VarI;
        this.f = c0.m(context) ? new m(context) : new a0(false);
        String strD = d(this, null, 1, null);
        l.d(strD, "getDeviceId()");
        this.g = strD;
        boolean zD = this.f.d(strD);
        if (zD) {
            cameraFacing = HMSVideoTrackSettings.CameraFacing.FRONT;
        } else {
            if (zD) {
                throw new NoWhenBranchMatchedException();
            }
            cameraFacing = HMSVideoTrackSettings.CameraFacing.BACK;
        }
        this.h = cameraFacing;
        g0 g0VarB = this.f.b(this.g, new a());
        l.d(g0VarB, "enumerator.createCapturer(\n      currentCameraDeviceId,\n      object : CameraVideoCapturer.CameraEventsHandler {\n        val logPrefix = \"DeviceName=$currentCameraDeviceId CameraVideoCapturer.CameraEventsHandler.\"\n\n        override fun onCameraError(errorDescription: String?) {\n          // TODO: Raise an error?\n          HMSLogger.e(TAG, \"${logPrefix}onCameraError: $errorDescription\")\n        }\n\n        override fun onCameraDisconnected() {\n          HMSLogger.d(TAG, \"${logPrefix}onCameraDisconnected\")\n        }\n\n        override fun onCameraFreezed(errorDescription: String?) {\n          HMSLogger.d(TAG, \"${logPrefix}onCameraFreezed: $errorDescription\")\n        }\n\n        override fun onCameraOpening(cameraName: String?) {\n          HMSLogger.d(TAG, \"${logPrefix}onCameraOpening: $cameraName\")\n        }\n\n        override fun onFirstFrameAvailable() {\n          HMSLogger.d(TAG, \"${logPrefix}onFirstFrameAvailable\")\n        }\n\n        override fun onCameraClosed() {\n          HMSLogger.d(TAG, \"${logPrefix}onCameraClosed\")\n        }\n      })");
        this.d = g0VarB;
        g0VarB.f(this.f6353e, context, this.a.h());
    }

    private final kotlin.k<q1, d0.c.a> b() throws HMSException {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        List<d0.c> listC = this.f.c(this.g);
        l.d(listC, "enumerator.getSupportedFormats(currentCameraDeviceId)");
        for (d0.c cVar : listC) {
            arrayList.add(new q1(cVar.a, cVar.f6855b));
            d0.c.a aVar = cVar.c;
            arrayList2.add(new d0.c.a(aVar.a, aVar.f6856b));
        }
        if (arrayList.isEmpty() || arrayList2.isEmpty()) {
            HMSException hMSExceptionB = ErrorFactory.c.b(ErrorFactory.c.a, ErrorFactory.Action.TRACK, "camera", "Camera occupied. Sizes was " + arrayList + " and fpsRanges are " + arrayList2 + " both must be non-empty.", false, null, null, 56, null);
            live.hms.video.b.c cVar2 = this.c;
            cVar2.f(live.hms.video.b.b.a.p(hMSExceptionB));
            cVar2.d();
            throw hMSExceptionB;
        }
        HMSLogger.a("HMSVideoCapturer", "[Device=" + this.g + "] Supported Sizes: " + arrayList);
        HMSLogger.a("HMSVideoCapturer", "[Device=" + this.g + "] Supported FrameRate Ranges: " + arrayList2);
        q1 q1VarB = d0.b(arrayList, this.f6352b.f().b(), this.f6352b.f().a());
        d0.c.a aVarA = d0.a(arrayList2, this.f6352b.e());
        HMSLogger.a("HMSVideoCapturer", "[Device=" + this.g + "] Using Size=" + q1VarB + " FrameRate Range=" + aVarA);
        return new kotlin.k<>(q1VarB, aVarA);
    }

    public static /* synthetic */ String d(j jVar, HMSVideoTrackSettings.CameraFacing cameraFacing, int i, Object obj) {
        if ((i & 1) != 0) {
            cameraFacing = jVar.f6352b.b();
        }
        return jVar.c(cameraFacing);
    }

    public final String c(HMSVideoTrackSettings.CameraFacing cameraFacing) throws HMSException {
        boolean zD;
        l.e(cameraFacing, "face");
        try {
            String[] strArrA = this.f.a();
            l.d(strArrA, "enumerator.deviceNames");
            int i = 0;
            int length = strArrA.length;
            while (i < length) {
                String str = strArrA[i];
                i++;
                int i2 = b.a[cameraFacing.ordinal()];
                if (i2 == 1) {
                    zD = this.f.d(str);
                } else {
                    if (i2 != 2) {
                        throw new NoWhenBranchMatchedException();
                    }
                    zD = this.f.e(str);
                }
                if (zD) {
                    return str;
                }
            }
            throw new NoSuchElementException("Array contains no element matching the predicate.");
        } catch (AndroidException e2) {
            HMSException hMSExceptionB = ErrorFactory.c.b(ErrorFactory.c.a, ErrorFactory.Action.TRACK, "camera", String.valueOf(e2.getMessage()), false, null, null, 48, null);
            live.hms.video.b.c cVar = this.c;
            cVar.f(live.hms.video.b.b.a.p(hMSExceptionB));
            cVar.d();
            throw hMSExceptionB;
        } catch (NoSuchElementException unused) {
            HMSException hMSExceptionB2 = ErrorFactory.c.b(ErrorFactory.c.a, ErrorFactory.Action.TRACK, "camera", "No camera device found for " + cameraFacing + " among " + ((Object) Arrays.toString(this.f.a())), false, null, null, 56, null);
            live.hms.video.b.c cVar2 = this.c;
            cVar2.f(live.hms.video.b.b.a.p(hMSExceptionB2));
            cVar2.d();
            throw hMSExceptionB2;
        }
    }

    public final Object e(HMSVideoTrackSettings hMSVideoTrackSettings, kotlin.t.d<? super q> dVar) throws Throwable {
        HMSVideoTrackSettings hMSVideoTrackSettings2 = this.f6352b;
        this.f6352b = hMSVideoTrackSettings;
        if (!l.a(hMSVideoTrackSettings.f(), hMSVideoTrackSettings2.f()) || hMSVideoTrackSettings.e() != hMSVideoTrackSettings2.e()) {
            kotlin.k<q1, d0.c.a> kVarB = b();
            q1 q1VarC = kVarB.c();
            this.d.c(q1VarC.a, q1VarC.f6887b, kVarB.d().f6856b);
        }
        if (hMSVideoTrackSettings.b() == hMSVideoTrackSettings2.b()) {
            return q.a;
        }
        Object objG = g(hMSVideoTrackSettings.b(), null, dVar);
        return objG == kotlin.coroutines.intrinsics.c.d() ? objG : q.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object f(String str, live.hms.video.e.d dVar, kotlin.t.d<? super q> dVar2) throws Throwable {
        d dVar3;
        if (dVar2 instanceof d) {
            dVar3 = (d) dVar2;
            int i = dVar3.c;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                dVar3.c = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                dVar3 = new d(dVar2);
            }
        } else {
            dVar3 = new d(dVar2);
        }
        Object objS = dVar3.a;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = dVar3.c;
        if (i2 == 0) {
            kotlin.m.b(objS);
            if (l.a(str, this.g)) {
                HMSLogger.a.o("HMSVideoCapturer", "switchCamera: Ignoring request to switch from " + this.g + " -> " + str);
                return q.a;
            }
            w wVarB = y.b(null, 1, null);
            this.d.b(new e(dVar, wVarB), str);
            dVar3.c = 1;
            objS = wVarB.s(dVar3);
            if (objS == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(objS);
        }
        String str2 = (String) objS;
        if (str2 != null) {
            HMSLogger.b("HMSVideoCapturer", l.l("Implement onAction to be made aware of these. ", str2));
        }
        return q.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object g(HMSVideoTrackSettings.CameraFacing cameraFacing, live.hms.video.e.d dVar, kotlin.t.d<? super q> dVar2) throws Throwable {
        c cVar;
        String strC;
        j jVar;
        if (dVar2 instanceof c) {
            cVar = (c) dVar2;
            int i = cVar.f;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                cVar.f = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                cVar = new c(dVar2);
            }
        } else {
            cVar = new c(dVar2);
        }
        Object obj = cVar.d;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = cVar.f;
        if (i2 == 0) {
            kotlin.m.b(obj);
            strC = c(cameraFacing);
            l.d(strC, "deviceId");
            cVar.a = this;
            cVar.f6355b = cameraFacing;
            cVar.c = strC;
            cVar.f = 1;
            if (f(strC, dVar, cVar) == objD) {
                return objD;
            }
            jVar = this;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            String str = (String) cVar.c;
            HMSVideoTrackSettings.CameraFacing cameraFacing2 = (HMSVideoTrackSettings.CameraFacing) cVar.f6355b;
            jVar = (j) cVar.a;
            kotlin.m.b(obj);
            strC = str;
            cameraFacing = cameraFacing2;
        }
        jVar.h = cameraFacing;
        l.d(strC, "deviceId");
        jVar.g = strC;
        return q.a;
    }

    public final Object h(live.hms.video.e.d dVar, kotlin.t.d<? super q> dVar2) throws Throwable {
        HMSVideoTrackSettings.CameraFacing cameraFacing;
        int i = b.a[this.h.ordinal()];
        if (i == 1) {
            cameraFacing = HMSVideoTrackSettings.CameraFacing.BACK;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            cameraFacing = HMSVideoTrackSettings.CameraFacing.FRONT;
        }
        Object objG = g(cameraFacing, dVar, dVar2);
        return objG == kotlin.coroutines.intrinsics.c.d() ? objG : q.a;
    }

    @Override // live.hms.video.media.tracks.b
    public void start() throws HMSException {
        kotlin.k<q1, d0.c.a> kVarB = b();
        q1 q1VarC = kVarB.c();
        this.d.e(q1VarC.a, q1VarC.f6887b, kVarB.d().f6856b);
    }

    @Override // live.hms.video.media.tracks.b
    public void stop() throws InterruptedException {
        this.d.d();
    }
}

package live.hms.video.media.settings;

import kotlin.u.d.g;
import kotlin.u.d.l;
import live.hms.video.media.codec.HMSVideoCodec;

/* JADX INFO: compiled from: HMSVideoTrackSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class HMSVideoTrackSettings {
    private final f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HMSVideoCodec f6323b;
    private final int c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CameraFacing f6324e;

    /* JADX INFO: compiled from: HMSVideoTrackSettings.kt */
    public enum CameraFacing {
        FRONT,
        BACK
    }

    /* JADX INFO: compiled from: HMSVideoTrackSettings.kt */
    public static final class a {
        private f a = new f(320, 180);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private HMSVideoCodec f6325b = HMSVideoCodec.VP8;
        private int c = 24;
        private int d = 150000;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private CameraFacing f6326e = CameraFacing.FRONT;

        public final HMSVideoTrackSettings a() {
            return new HMSVideoTrackSettings(this.a, this.f6325b, this.c, this.d, this.f6326e, null);
        }

        public final a b(CameraFacing cameraFacing) {
            l.e(cameraFacing, "facing");
            this.f6326e = cameraFacing;
            return this;
        }

        public final a c(HMSVideoCodec hMSVideoCodec) {
            l.e(hMSVideoCodec, "codec");
            this.f6325b = hMSVideoCodec;
            return this;
        }

        public final a d(int i) {
            this.d = i;
            return this;
        }

        public final a e(int i) {
            this.c = i;
            return this;
        }

        public final a f(f fVar) {
            l.e(fVar, "resolution");
            this.a = fVar;
            return this;
        }
    }

    private HMSVideoTrackSettings(f fVar, HMSVideoCodec hMSVideoCodec, int i, int i2, CameraFacing cameraFacing) {
        this.a = fVar;
        this.f6323b = hMSVideoCodec;
        this.c = i;
        this.d = i2;
        this.f6324e = cameraFacing;
    }

    public /* synthetic */ HMSVideoTrackSettings(f fVar, HMSVideoCodec hMSVideoCodec, int i, int i2, CameraFacing cameraFacing, g gVar) {
        this(fVar, hMSVideoCodec, i, i2, cameraFacing);
    }

    public final a a() {
        a aVar = new a();
        aVar.f(this.a);
        aVar.c(this.f6323b);
        aVar.e(this.c);
        aVar.d(this.d);
        aVar.b(this.f6324e);
        return aVar;
    }

    public final CameraFacing b() {
        return this.f6324e;
    }

    public final HMSVideoCodec c() {
        return this.f6323b;
    }

    public final int d() {
        return this.d;
    }

    public final int e() {
        return this.c;
    }

    public final f f() {
        return this.a;
    }
}

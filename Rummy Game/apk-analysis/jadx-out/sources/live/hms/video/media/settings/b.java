package live.hms.video.media.settings;

import kotlin.u.d.g;
import kotlin.u.d.l;
import live.hms.video.media.codec.HMSAudioCodec;

/* JADX INFO: compiled from: HMSAudioTrackSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private final double a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f6328b;
    private final HMSAudioCodec c;
    private final boolean d;

    /* JADX INFO: compiled from: HMSAudioTrackSettings.kt */
    public static final class a {
        private double a = 1.0d;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6329b = 32000;
        private HMSAudioCodec c = HMSAudioCodec.OPUS;
        private boolean d = true;

        public final b a() {
            return new b(this.a, this.f6329b, this.c, this.d, null);
        }

        public final a b(HMSAudioCodec hMSAudioCodec) {
            l.e(hMSAudioCodec, "codec");
            this.c = hMSAudioCodec;
            return this;
        }

        public final a c(int i) {
            this.f6329b = i;
            return this;
        }

        public final a d(boolean z) {
            this.d = z;
            return this;
        }

        public final a e(double d) {
            this.a = d;
            return this;
        }
    }

    private b(double d, int i, HMSAudioCodec hMSAudioCodec, boolean z) {
        this.a = d;
        this.f6328b = i;
        this.c = hMSAudioCodec;
        this.d = z;
    }

    public /* synthetic */ b(double d, int i, HMSAudioCodec hMSAudioCodec, boolean z, g gVar) {
        this(d, i, hMSAudioCodec, z);
    }

    public final a a() {
        a aVar = new a();
        aVar.e(this.a);
        aVar.c(this.f6328b);
        aVar.b(this.c);
        aVar.d(this.d);
        return aVar;
    }

    public final HMSAudioCodec b() {
        return this.c;
    }

    public final int c() {
        return this.f6328b;
    }

    public final boolean d() {
        return this.d;
    }

    public final double e() {
        return this.a;
    }
}

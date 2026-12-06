package live.hms.video.media.settings;

import kotlin.u.d.g;
import live.hms.video.error.ErrorFactory;
import live.hms.video.error.HMSException;

/* JADX INFO: compiled from: HMSTrackSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class e {
    private final HMSVideoTrackSettings a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f6332b;

    /* JADX INFO: compiled from: HMSTrackSettings.kt */
    public static final class a {
        private HMSVideoTrackSettings a = live.hms.video.media.settings.a.a.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private b f6333b = new b.a().a();
        private boolean c;

        public final a a(b bVar) {
            this.f6333b = bVar;
            return this;
        }

        public final e b() throws HMSException {
            if (this.a == null && this.f6333b == null) {
                throw ErrorFactory.c.j(ErrorFactory.c.a, ErrorFactory.Action.TRACK, null, null, null, 14, null);
            }
            if (this.a == null && this.c) {
                throw ErrorFactory.c.h(ErrorFactory.c.a, ErrorFactory.Action.TRACK, null, null, null, 14, null);
            }
            return new e(this.a, this.f6333b, this.c, null);
        }

        public final a c(HMSVideoTrackSettings hMSVideoTrackSettings) {
            this.a = hMSVideoTrackSettings;
            return this;
        }
    }

    private e(HMSVideoTrackSettings hMSVideoTrackSettings, b bVar, boolean z) {
        this.a = hMSVideoTrackSettings;
        this.f6332b = bVar;
    }

    public /* synthetic */ e(HMSVideoTrackSettings hMSVideoTrackSettings, b bVar, boolean z, g gVar) {
        this(hMSVideoTrackSettings, bVar, z);
    }

    public final b a() {
        return this.f6332b;
    }

    public final HMSVideoTrackSettings b() {
        return this.a;
    }
}

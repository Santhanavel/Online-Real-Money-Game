package live.hms.video.e.u;

import kotlin.u.d.g;

/* JADX INFO: compiled from: FeatureFlags.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    private final String a;

    /* JADX INFO: compiled from: FeatureFlags.kt */
    public static final class a extends b {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public static final a f6268b = new a();

        private a() {
            super("subscribeDegradation", null);
        }
    }

    private b(String str) {
        this.a = str;
    }

    public /* synthetic */ b(String str, g gVar) {
        this(str);
    }

    public final String a() {
        return this.a;
    }
}

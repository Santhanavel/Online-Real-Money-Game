package live.hms.video.sdk.managers.local.muteonphonecall;

import defpackage.d;
import java.io.Closeable;
import java.util.Collection;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.u.d.l;
import kotlinx.coroutines.flow.u;
import kotlinx.coroutines.flow.z;
import live.hms.video.media.tracks.g;

/* JADX INFO: compiled from: CentralTrackStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a implements Closeable {
    private final ConcurrentHashMap<String, g> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u<C0382a> f6361b;

    /* JADX INFO: renamed from: live.hms.video.sdk.managers.local.muteonphonecall.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CentralTrackStatus.kt */
    public static final class C0382a {
        private final g a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f6362b;
        private final long c;

        public final boolean a() {
            return this.f6362b;
        }

        public final long b() {
            return this.c;
        }

        public final g c() {
            return this.a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0382a)) {
                return false;
            }
            C0382a c0382a = (C0382a) obj;
            return l.a(this.a, c0382a.a) && this.f6362b == c0382a.f6362b && this.c == c0382a.c;
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v3, types: [int] */
        /* JADX WARN: Type inference failed for: r1v1, types: [int] */
        /* JADX WARN: Type inference failed for: r1v4 */
        /* JADX WARN: Type inference failed for: r1v5 */
        public int hashCode() {
            int iHashCode = this.a.hashCode() * 31;
            boolean z = this.f6362b;
            ?? r1 = z;
            if (z) {
                r1 = 1;
            }
            return ((iHashCode + r1) * 31) + d.a(this.c);
        }

        public String toString() {
            return "TrackInfo(track=" + this.a + ", added=" + this.f6362b + ", id=" + this.c + ')';
        }
    }

    public a(c cVar, kotlin.u.c.a<Boolean> aVar) {
        l.e(cVar, "trackStatusChanged");
        l.e(aVar, "degradationActive");
        this.a = new ConcurrentHashMap<>();
        this.f6361b = z.b(0, 0, null, 7, null);
    }

    public final Collection<g> a() {
        Collection<g> collectionValues = this.a.values();
        l.d(collectionValues, "videoTrackMap.values");
        return collectionValues;
    }

    public final u<C0382a> b() {
        return this.f6361b;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.clear();
    }
}

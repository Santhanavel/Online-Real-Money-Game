package live.hms.video.a.h;

import java.io.Closeable;
import kotlin.u.d.l;

/* JADX INFO: compiled from: RemoteTrackFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c implements Closeable {
    private final live.hms.video.sdk.managers.local.muteonphonecall.a a;

    public c(live.hms.video.sdk.managers.local.muteonphonecall.a aVar) {
        l.e(aVar, "centralTrackStatus");
        this.a = aVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.a.close();
    }
}

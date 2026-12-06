package live.hms.video.d.a;

import java.util.ArrayList;
import kotlin.u.d.l;
import live.hms.video.media.tracks.i;
import org.webrtc.MediaStream;

/* JADX INFO: compiled from: HMSMediaStream.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class b {
    private final MediaStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6153b;
    private final ArrayList<i> c;

    public b(MediaStream mediaStream) {
        l.e(mediaStream, "nativeStream");
        this.a = mediaStream;
        String strD = mediaStream.d();
        l.d(strD, "nativeStream.id");
        this.f6153b = strD;
        this.c = new ArrayList<>();
    }

    public final String a() {
        return this.f6153b;
    }

    protected final MediaStream b() {
        return this.a;
    }

    public final ArrayList<i> c() {
        return this.c;
    }
}

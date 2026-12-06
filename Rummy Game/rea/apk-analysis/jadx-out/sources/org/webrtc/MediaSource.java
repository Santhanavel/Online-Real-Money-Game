package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
public class MediaSource {
    private long a;

    public enum State {
        INITIALIZING,
        LIVE,
        ENDED,
        MUTED;

        static State fromNativeIndex(int i) {
            return values()[i];
        }
    }

    public MediaSource(final long j) {
        new o1(new Runnable() { // from class: org.webrtc.l
            @Override // java.lang.Runnable
            public final void run() {
                JniCommon.nativeReleaseRef(j);
            }
        });
        this.a = j;
    }

    private void a() {
        if (this.a == 0) {
            throw new IllegalStateException("MediaSource has been disposed.");
        }
    }

    private static native State nativeGetState(long j);

    protected long b() {
        a();
        return this.a;
    }
}

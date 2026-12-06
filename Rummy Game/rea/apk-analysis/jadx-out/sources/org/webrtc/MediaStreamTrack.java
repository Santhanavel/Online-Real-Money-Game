package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
public class MediaStreamTrack {
    private long a;

    public enum MediaType {
        MEDIA_TYPE_AUDIO(0),
        MEDIA_TYPE_VIDEO(1);

        private final int nativeIndex;

        MediaType(int i) {
            this.nativeIndex = i;
        }

        static MediaType fromNativeIndex(int i) {
            for (MediaType mediaType : values()) {
                if (mediaType.getNative() == i) {
                    return mediaType;
                }
            }
            throw new IllegalArgumentException("Unknown native media type: " + i);
        }

        int getNative() {
            return this.nativeIndex;
        }
    }

    public enum State {
        LIVE,
        ENDED;

        static State fromNativeIndex(int i) {
            return values()[i];
        }
    }

    public MediaStreamTrack(long j) {
        if (j == 0) {
            throw new IllegalArgumentException("nativeTrack may not be null");
        }
        this.a = j;
    }

    private void a() {
        if (this.a == 0) {
            throw new IllegalStateException("MediaStreamTrack has been disposed.");
        }
    }

    private static native boolean nativeGetEnabled(long j);

    private static native String nativeGetId(long j);

    private static native String nativeGetKind(long j);

    private static native State nativeGetState(long j);

    private static native boolean nativeSetEnabled(long j, boolean z);

    public void b() {
        a();
        JniCommon.nativeReleaseRef(this.a);
        this.a = 0L;
    }

    public boolean c() {
        a();
        return nativeGetEnabled(this.a);
    }

    long d() {
        a();
        return this.a;
    }

    public String e() {
        a();
        return nativeGetId(this.a);
    }

    public boolean f(boolean z) {
        a();
        return nativeSetEnabled(this.a, z);
    }
}

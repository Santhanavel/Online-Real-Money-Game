package org.webrtc;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MediaStream {
    public final List<AudioTrack> a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<VideoTrack> f6815b = new ArrayList();
    private long c;

    public MediaStream(long j) {
        new ArrayList();
        this.c = j;
    }

    private void c() {
        if (this.c == 0) {
            throw new IllegalStateException("MediaStream has been disposed.");
        }
    }

    private static native boolean nativeAddAudioTrackToNativeStream(long j, long j2);

    private static native boolean nativeAddVideoTrackToNativeStream(long j, long j2);

    private static native String nativeGetId(long j);

    private static native boolean nativeRemoveAudioTrack(long j, long j2);

    private static native boolean nativeRemoveVideoTrack(long j, long j2);

    public boolean a(AudioTrack audioTrack) {
        c();
        if (!nativeAddAudioTrackToNativeStream(this.c, audioTrack.g())) {
            return false;
        }
        this.a.add(audioTrack);
        return true;
    }

    public boolean b(VideoTrack videoTrack) {
        c();
        if (!nativeAddVideoTrackToNativeStream(this.c, videoTrack.h())) {
            return false;
        }
        this.f6815b.add(videoTrack);
        return true;
    }

    public String d() {
        c();
        return nativeGetId(this.c);
    }

    public String toString() {
        return "[" + d() + ":A=" + this.a.size() + ":V=" + this.f6815b.size() + "]";
    }
}

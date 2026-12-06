package org.webrtc.audio;

import android.content.Context;
import android.media.AudioAttributes;
import android.media.AudioManager;
import android.os.Build;
import java.nio.ByteBuffer;
import org.webrtc.Logging;
import org.webrtc.w1;

/* JADX INFO: loaded from: classes4.dex */
class WebRtcAudioTrack {
    private final w1.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AudioAttributes f6846b;

    static {
        a();
    }

    WebRtcAudioTrack(Context context, AudioManager audioManager, AudioAttributes audioAttributes, JavaAudioDeviceModule.d dVar, JavaAudioDeviceModule.e eVar, boolean z) {
        w1.g gVar = new w1.g();
        this.a = gVar;
        gVar.b();
        this.f6846b = audioAttributes;
        Logging.b("WebRtcAudioTrackExternal", "ctor" + d.a());
    }

    private static int a() {
        return Build.VERSION.SDK_INT >= 21 ? 2 : 0;
    }

    private static native void nativeCacheDirectBufferAddress(long j, ByteBuffer byteBuffer);

    private static native void nativeGetPlayoutData(long j, int i);
}

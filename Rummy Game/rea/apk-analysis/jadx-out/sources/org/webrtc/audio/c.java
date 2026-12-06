package org.webrtc.audio;

import android.media.AudioManager;
import android.os.Build;
import org.webrtc.Logging;

/* JADX INFO: compiled from: WebRtcAudioManager.java */
/* JADX INFO: loaded from: classes4.dex */
class c {
    static int a(AudioManager audioManager) {
        if (d.b()) {
            Logging.b("WebRtcAudioManagerExternal", "Running emulator, overriding sample rate to 8 kHz.");
            return 8000;
        }
        int iB = b(audioManager);
        Logging.b("WebRtcAudioManagerExternal", "Sample rate is set to " + iB + " Hz");
        return iB;
    }

    private static int b(AudioManager audioManager) {
        String property;
        if (Build.VERSION.SDK_INT >= 17 && (property = audioManager.getProperty("android.media.property.OUTPUT_SAMPLE_RATE")) != null) {
            return Integer.parseInt(property);
        }
        return 16000;
    }
}

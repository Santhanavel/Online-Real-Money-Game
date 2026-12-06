package org.webrtc.audio;

import android.media.audiofx.AudioEffect;
import android.os.Build;
import java.util.UUID;
import org.webrtc.Logging;

/* JADX INFO: compiled from: WebRtcAudioEffects.java */
/* JADX INFO: loaded from: classes4.dex */
class b {
    private static final UUID a = UUID.fromString("bb392ec0-8d4d-11e0-a896-0002a5d5c51b");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final UUID f6847b = UUID.fromString("c06c8400-8e06-11e0-9cb6-0002a5d5c51b");
    private static AudioEffect.Descriptor[] c;

    public b() {
        Logging.b("WebRtcAudioEffectsExternal", "ctor" + d.a());
    }

    private static AudioEffect.Descriptor[] a() {
        AudioEffect.Descriptor[] descriptorArr = c;
        if (descriptorArr != null) {
            return descriptorArr;
        }
        AudioEffect.Descriptor[] descriptorArrQueryEffects = AudioEffect.queryEffects();
        c = descriptorArrQueryEffects;
        return descriptorArrQueryEffects;
    }

    public static boolean b() {
        if (Build.VERSION.SDK_INT < 18) {
            return false;
        }
        return c(AudioEffect.EFFECT_TYPE_AEC, a);
    }

    private static boolean c(UUID uuid, UUID uuid2) {
        AudioEffect.Descriptor[] descriptorArrA = a();
        if (descriptorArrA == null) {
            return false;
        }
        for (AudioEffect.Descriptor descriptor : descriptorArrA) {
            if (descriptor.type.equals(uuid)) {
                return !descriptor.uuid.equals(uuid2);
            }
        }
        return false;
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT < 18) {
            return false;
        }
        return c(AudioEffect.EFFECT_TYPE_NS, f6847b);
    }
}

package org.webrtc;

import com.gameskraft.rummyculture.BuildConfig;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
class H264Utils {
    static {
        a(false);
        a(true);
    }

    public static Map<String, String> a(boolean z) {
        HashMap map = new HashMap();
        map.put("level-asymmetry-allowed", BuildConfig.DISABLE_CONSOLE);
        map.put("packetization-mode", BuildConfig.DISABLE_CONSOLE);
        map.put("profile-level-id", z ? "640c1f" : "42e01f");
        return map;
    }

    private static native boolean nativeIsSameH264Profile(Map<String, String> map, Map<String, String> map2);
}

package org.webrtc;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RtpParameters {
    public final List<a> a;

    public enum DegradationPreference {
        DISABLED,
        MAINTAIN_FRAMERATE,
        MAINTAIN_RESOLUTION,
        BALANCED;

        static DegradationPreference fromNativeIndex(int i) {
            return values()[i];
        }
    }

    public static class a {
        public a(String str, boolean z, Double d) {
        }
    }
}

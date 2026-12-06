package org.webrtc.audio;

import android.os.Build;

/* JADX INFO: compiled from: WebRtcAudioUtils.java */
/* JADX INFO: loaded from: classes4.dex */
final class d {
    public static String a() {
        return "@[name=" + Thread.currentThread().getName() + ", id=" + Thread.currentThread().getId() + "]";
    }

    public static boolean b() {
        return Build.HARDWARE.equals("goldfish") && Build.BRAND.startsWith("generic_");
    }
}

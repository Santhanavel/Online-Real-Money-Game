package org.webrtc;

import java.util.Arrays;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: VideoCodecInfo.java */
/* JADX INFO: loaded from: classes4.dex */
public class y1 {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Map<String, String> f6900b;

    public y1(String str, Map<String, String> map) {
        this.a = str;
        this.f6900b = map;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y1)) {
            return false;
        }
        y1 y1Var = (y1) obj;
        return this.a.equalsIgnoreCase(y1Var.a) && this.f6900b.equals(y1Var.f6900b);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a.toUpperCase(Locale.ROOT), this.f6900b});
    }

    public String toString() {
        return "VideoCodec{" + this.a + " " + this.f6900b + "}";
    }
}

package org.webrtc;

import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;

/* JADX INFO: loaded from: classes4.dex */
public class IceCandidate {
    public final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f6808b;
    public final String c;
    public final String d = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final PeerConnection.AdapterType f6809e = PeerConnection.AdapterType.UNKNOWN;

    public IceCandidate(String str, int i, String str2) {
        this.a = str;
        this.f6808b = i;
        this.c = str2;
    }

    private static boolean a(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof IceCandidate)) {
            return false;
        }
        IceCandidate iceCandidate = (IceCandidate) obj;
        return a(this.a, iceCandidate.a) && this.f6808b == iceCandidate.f6808b && a(this.c, iceCandidate.c);
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.a, Integer.valueOf(this.f6808b), this.c});
    }

    public String toString() {
        return this.a + Constants.COLON_SEPARATOR + this.f6808b + Constants.COLON_SEPARATOR + this.c + Constants.COLON_SEPARATOR + this.d + Constants.COLON_SEPARATOR + this.f6809e.toString();
    }
}

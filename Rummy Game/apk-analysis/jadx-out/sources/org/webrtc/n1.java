package org.webrtc;

import java.util.Map;

/* JADX INFO: compiled from: RTCStatsReport.java */
/* JADX INFO: loaded from: classes4.dex */
public class n1 {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Map<String, m1> f6874b;

    public Map<String, m1> a() {
        return this.f6874b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ timestampUs: ");
        sb.append(this.a);
        sb.append(", stats: [\n");
        boolean z = true;
        for (m1 m1Var : this.f6874b.values()) {
            if (!z) {
                sb.append(",\n");
            }
            sb.append(m1Var);
            z = false;
        }
        sb.append(" ] }");
        return sb.toString();
    }
}

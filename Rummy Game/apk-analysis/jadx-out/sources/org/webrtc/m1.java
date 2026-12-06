package org.webrtc;

import java.util.Map;

/* JADX INFO: compiled from: RTCStats.java */
/* JADX INFO: loaded from: classes4.dex */
public class m1 {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6873b;
    private final String c;
    private final Map<String, Object> d;

    private static void a(StringBuilder sb, Object obj) {
        if (!(obj instanceof Object[])) {
            if (!(obj instanceof String)) {
                sb.append(obj);
                return;
            }
            sb.append('\"');
            sb.append(obj);
            sb.append('\"');
            return;
        }
        Object[] objArr = (Object[]) obj;
        sb.append('[');
        for (int i = 0; i < objArr.length; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            a(sb, objArr[i]);
        }
        sb.append(']');
    }

    public Map<String, Object> b() {
        return this.d;
    }

    public double c() {
        return this.a;
    }

    public String d() {
        return this.f6873b;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{ timestampUs: ");
        sb.append(this.a);
        sb.append(", type: ");
        sb.append(this.f6873b);
        sb.append(", id: ");
        sb.append(this.c);
        for (Map.Entry<String, Object> entry : this.d.entrySet()) {
            sb.append(", ");
            sb.append(entry.getKey());
            sb.append(": ");
            a(sb, entry.getValue());
        }
        sb.append(" }");
        return sb.toString();
    }
}

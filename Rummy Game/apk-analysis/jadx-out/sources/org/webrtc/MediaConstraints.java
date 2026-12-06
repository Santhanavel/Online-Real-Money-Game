package org.webrtc;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class MediaConstraints {
    public final List<a> a = new ArrayList();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final List<a> f6813b = new ArrayList();

    public static class a {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final String f6814b;

        public a(String str, String str2) {
            this.a = str;
            this.f6814b = str2;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || a.class != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.a.equals(aVar.a) && this.f6814b.equals(aVar.f6814b);
        }

        public int hashCode() {
            return this.a.hashCode() + this.f6814b.hashCode();
        }

        public String toString() {
            return this.a + ": " + this.f6814b;
        }
    }

    private static String a(List<a> list) {
        StringBuilder sb = new StringBuilder("[");
        for (a aVar : list) {
            if (sb.length() > 1) {
                sb.append(", ");
            }
            sb.append(aVar.toString());
        }
        sb.append("]");
        return sb.toString();
    }

    public String toString() {
        return "mandatory: " + a(this.a) + ", optional: " + a(this.f6813b);
    }
}

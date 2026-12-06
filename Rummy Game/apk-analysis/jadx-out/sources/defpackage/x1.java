package defpackage;

import android.net.Uri;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public final class x1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f7062b = "x1";
    private static x1 c;
    private final Map<String, Uri> a = new LinkedHashMap();

    public static synchronized x1 c() {
        if (c == null) {
            c = new x1();
        }
        return c;
    }

    public int a() {
        return this.a.size();
    }

    public synchronized Uri b(String str) {
        q1.a(f7062b, "Dequeuing pending response for request ID " + str);
        return this.a.remove(str);
    }

    public synchronized void d(String str, Uri uri) {
        try {
            if (str == null) {
                throw new IllegalArgumentException("requestId must be non-null");
            }
            if (uri == null) {
                throw new IllegalArgumentException("responseUri must be non-null");
            }
            while (this.a.size() >= 10) {
                String next = this.a.keySet().iterator().next();
                q1.a(f7062b, "Purging pending response for request ID " + next);
                this.a.remove(next);
            }
            q1.a(f7062b, "Recording pending response for request ID " + str);
            this.a.put(str, uri);
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized boolean e(String str) {
        return this.a.containsKey(str);
    }
}

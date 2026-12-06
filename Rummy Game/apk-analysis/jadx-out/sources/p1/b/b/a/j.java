package p1.b.b.a;

import com.facebook.cache.common.CacheEventListener;
import java.io.IOException;

/* JADX INFO: compiled from: SettableCacheEvent.java */
/* JADX INFO: loaded from: classes.dex */
public class j implements com.facebook.cache.common.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Object f6926b = new Object();
    private static j c;
    private static int d;
    private j a;

    private j() {
    }

    public static j a() {
        synchronized (f6926b) {
            if (c == null) {
                return new j();
            }
            j jVar = c;
            c = jVar.a;
            jVar.a = null;
            d--;
            return jVar;
        }
    }

    private void c() {
    }

    public void b() {
        synchronized (f6926b) {
            if (d < 5) {
                c();
                d++;
                if (c != null) {
                    this.a = c;
                }
                c = this;
            }
        }
    }

    public j d(com.facebook.cache.common.b bVar) {
        return this;
    }

    public j e(long j) {
        return this;
    }

    public j f(long j) {
        return this;
    }

    public j g(CacheEventListener.EvictionReason evictionReason) {
        return this;
    }

    public j h(IOException iOException) {
        return this;
    }

    public j i(long j) {
        return this;
    }

    public j j(String str) {
        return this;
    }
}

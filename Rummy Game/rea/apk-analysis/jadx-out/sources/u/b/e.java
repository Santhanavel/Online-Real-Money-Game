package u.b;

import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: LruCache.java */
/* JADX INFO: loaded from: classes.dex */
public class e<K, V> {
    private final LinkedHashMap<K, V> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f7018b;
    private int c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f7019e;
    private int f;
    private int g;
    private int h;

    public e(int i) {
        if (i <= 0) {
            throw new IllegalArgumentException("maxSize <= 0");
        }
        this.c = i;
        this.a = new LinkedHashMap<>(0, 0.75f, true);
    }

    private int f(K k, V v) {
        int iG = g(k, v);
        if (iG >= 0) {
            return iG;
        }
        throw new IllegalStateException("Negative size: " + k + "=" + v);
    }

    protected V a(K k) {
        return null;
    }

    protected void b(boolean z, K k, V v, V v2) {
    }

    public final V c(K k) {
        V vPut;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            V v = this.a.get(k);
            if (v != null) {
                this.g++;
                return v;
            }
            this.h++;
            V vA = a(k);
            if (vA == null) {
                return null;
            }
            synchronized (this) {
                this.f7019e++;
                vPut = this.a.put(k, vA);
                if (vPut != null) {
                    this.a.put(k, vPut);
                } else {
                    this.f7018b += f(k, vA);
                }
            }
            if (vPut != null) {
                b(false, k, vA, vPut);
                return vPut;
            }
            i(this.c);
            return vA;
        }
    }

    public final V d(K k, V v) {
        V vPut;
        if (k == null || v == null) {
            throw new NullPointerException("key == null || value == null");
        }
        synchronized (this) {
            this.d++;
            this.f7018b += f(k, v);
            vPut = this.a.put(k, v);
            if (vPut != null) {
                this.f7018b -= f(k, vPut);
            }
        }
        if (vPut != null) {
            b(false, k, vPut, v);
        }
        i(this.c);
        return vPut;
    }

    public final V e(K k) {
        V vRemove;
        if (k == null) {
            throw new NullPointerException("key == null");
        }
        synchronized (this) {
            vRemove = this.a.remove(k);
            if (vRemove != null) {
                this.f7018b -= f(k, vRemove);
            }
        }
        if (vRemove != null) {
            b(false, k, vRemove, null);
        }
        return vRemove;
    }

    protected int g(K k, V v) {
        return 1;
    }

    public final synchronized Map<K, V> h() {
        return new LinkedHashMap(this.a);
    }

    public void i(int i) {
        K key;
        V value;
        while (true) {
            synchronized (this) {
                if (this.f7018b < 0 || (this.a.isEmpty() && this.f7018b != 0)) {
                    break;
                }
                if (this.f7018b > i && !this.a.isEmpty()) {
                    Map.Entry<K, V> next = this.a.entrySet().iterator().next();
                    key = next.getKey();
                    value = next.getValue();
                    this.a.remove(key);
                    this.f7018b -= f(key, value);
                    this.f++;
                }
                return;
            }
            b(true, key, value, null);
        }
        throw new IllegalStateException(getClass().getName() + ".sizeOf() is reporting inconsistent results!");
    }

    public final synchronized String toString() {
        int i;
        i = this.g + this.h;
        return String.format(Locale.US, "LruCache[maxSize=%d,hits=%d,misses=%d,hitRate=%d%%]", Integer.valueOf(this.c), Integer.valueOf(this.g), Integer.valueOf(this.h), Integer.valueOf(i != 0 ? (this.g * 100) / i : 0));
    }
}

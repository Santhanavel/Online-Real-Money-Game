package androidx.room;

import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: RoomSQLiteQuery.java */
/* JADX INFO: loaded from: classes.dex */
public class u0 implements u.g.a.e, u.g.a.d {
    static final TreeMap<Integer, u0> i = new TreeMap<>();
    private volatile String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final long[] f1609b;
    final double[] c;
    final String[] d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final byte[][] f1610e;
    private final int[] f;
    final int g;
    int h;

    private u0(int i2) {
        this.g = i2;
        int i3 = i2 + 1;
        this.f = new int[i3];
        this.f1609b = new long[i3];
        this.c = new double[i3];
        this.d = new String[i3];
        this.f1610e = new byte[i3][];
    }

    public static u0 c(String str, int i2) {
        synchronized (i) {
            Map.Entry<Integer, u0> entryCeilingEntry = i.ceilingEntry(Integer.valueOf(i2));
            if (entryCeilingEntry == null) {
                u0 u0Var = new u0(i2);
                u0Var.f(str, i2);
                return u0Var;
            }
            i.remove(entryCeilingEntry.getKey());
            u0 value = entryCeilingEntry.getValue();
            value.f(str, i2);
            return value;
        }
    }

    private static void g() {
        if (i.size() <= 15) {
            return;
        }
        int size = i.size() - 10;
        Iterator<Integer> it = i.descendingKeySet().iterator();
        while (true) {
            int i2 = size - 1;
            if (size <= 0) {
                return;
            }
            it.next();
            it.remove();
            size = i2;
        }
    }

    @Override // u.g.a.e
    public String a() {
        return this.a;
    }

    @Override // u.g.a.e
    public void b(u.g.a.d dVar) {
        for (int i2 = 1; i2 <= this.h; i2++) {
            int i3 = this.f[i2];
            if (i3 == 1) {
                dVar.bindNull(i2);
            } else if (i3 == 2) {
                dVar.bindLong(i2, this.f1609b[i2]);
            } else if (i3 == 3) {
                dVar.bindDouble(i2, this.c[i2]);
            } else if (i3 == 4) {
                dVar.bindString(i2, this.d[i2]);
            } else if (i3 == 5) {
                dVar.bindBlob(i2, this.f1610e[i2]);
            }
        }
    }

    @Override // u.g.a.d
    public void bindBlob(int i2, byte[] bArr) {
        this.f[i2] = 5;
        this.f1610e[i2] = bArr;
    }

    @Override // u.g.a.d
    public void bindDouble(int i2, double d) {
        this.f[i2] = 3;
        this.c[i2] = d;
    }

    @Override // u.g.a.d
    public void bindLong(int i2, long j) {
        this.f[i2] = 2;
        this.f1609b[i2] = j;
    }

    @Override // u.g.a.d
    public void bindNull(int i2) {
        this.f[i2] = 1;
    }

    @Override // u.g.a.d
    public void bindString(int i2, String str) {
        this.f[i2] = 4;
        this.d[i2] = str;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    void f(String str, int i2) {
        this.a = str;
        this.h = i2;
    }

    public void l() {
        synchronized (i) {
            i.put(Integer.valueOf(this.g), this);
            g();
        }
    }
}

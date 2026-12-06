package androidx.room;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: QueryInterceptorProgram.java */
/* JADX INFO: loaded from: classes.dex */
final class p0 implements u.g.a.d {
    private List<Object> a = new ArrayList();

    p0() {
    }

    private void b(int i, Object obj) {
        int i2 = i - 1;
        if (i2 >= this.a.size()) {
            for (int size = this.a.size(); size <= i2; size++) {
                this.a.add(null);
            }
        }
        this.a.set(i2, obj);
    }

    List<Object> a() {
        return this.a;
    }

    @Override // u.g.a.d
    public void bindBlob(int i, byte[] bArr) {
        b(i, bArr);
    }

    @Override // u.g.a.d
    public void bindDouble(int i, double d) {
        b(i, Double.valueOf(d));
    }

    @Override // u.g.a.d
    public void bindLong(int i, long j) {
        b(i, Long.valueOf(j));
    }

    @Override // u.g.a.d
    public void bindNull(int i) {
        b(i, null);
    }

    @Override // u.g.a.d
    public void bindString(int i, String str) {
        b(i, str);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }
}

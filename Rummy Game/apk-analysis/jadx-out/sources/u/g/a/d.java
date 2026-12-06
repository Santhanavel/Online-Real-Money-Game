package u.g.a;

import java.io.Closeable;

/* JADX INFO: compiled from: SupportSQLiteProgram.java */
/* JADX INFO: loaded from: classes.dex */
public interface d extends Closeable {
    void bindBlob(int i, byte[] bArr);

    void bindDouble(int i, double d);

    void bindLong(int i, long j);

    void bindNull(int i);

    void bindString(int i, String str);
}

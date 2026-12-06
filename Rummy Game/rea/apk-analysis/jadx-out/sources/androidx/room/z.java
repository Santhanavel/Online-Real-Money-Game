package androidx.room;

import android.annotation.SuppressLint;
import android.content.ContentResolver;
import android.database.CharArrayBuffer;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.DataSetObserver;
import android.database.SQLException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.CancellationSignal;
import android.util.Pair;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: AutoClosingRoomOpenHelper.java */
/* JADX INFO: loaded from: classes.dex */
final class z implements u.g.a.c, e0 {
    private final u.g.a.c a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f1618b;
    private final y c;

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.java */
    static final class a implements u.g.a.b {
        private final y a;

        a(y yVar) {
            this.a = yVar;
        }

        static /* synthetic */ Object a(String str, u.g.a.b bVar) {
            bVar.execSQL(str);
            return null;
        }

        static /* synthetic */ Object b(String str, Object[] objArr, u.g.a.b bVar) {
            bVar.execSQL(str, objArr);
            return null;
        }

        static /* synthetic */ Boolean c(u.g.a.b bVar) {
            return Build.VERSION.SDK_INT >= 16 ? Boolean.valueOf(bVar.isWriteAheadLoggingEnabled()) : Boolean.FALSE;
        }

        static /* synthetic */ Object f(u.g.a.b bVar) {
            return null;
        }

        @Override // u.g.a.b
        public Cursor M(u.g.a.e eVar, CancellationSignal cancellationSignal) {
            try {
                return new c(this.a.e().M(eVar, cancellationSignal), this.a);
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // u.g.a.b
        public Cursor b0(String str) {
            try {
                return new c(this.a.e().b0(str), this.a);
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // u.g.a.b
        public void beginTransaction() {
            try {
                this.a.e().beginTransaction();
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // u.g.a.b
        public void beginTransactionNonExclusive() {
            try {
                this.a.e().beginTransactionNonExclusive();
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            this.a.a();
        }

        @Override // u.g.a.b
        public void endTransaction() {
            if (this.a.d() == null) {
                throw new IllegalStateException("End transaction called but delegateDb is null");
            }
            try {
                this.a.d().endTransaction();
            } finally {
                this.a.b();
            }
        }

        @Override // u.g.a.b
        public void execSQL(final String str) throws SQLException {
            this.a.c(new u.a.a.c.a() { // from class: androidx.room.f
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return z.a.a(str, (u.g.a.b) obj);
                }
            });
        }

        void g() {
            this.a.c(new u.a.a.c.a() { // from class: androidx.room.e
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return z.a.f((u.g.a.b) obj);
                }
            });
        }

        @Override // u.g.a.b
        public List<Pair<String, String>> getAttachedDbs() {
            return (List) this.a.c(new u.a.a.c.a() { // from class: androidx.room.h
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return ((u.g.a.b) obj).getAttachedDbs();
                }
            });
        }

        @Override // u.g.a.b
        public String getPath() {
            return (String) this.a.c(new u.a.a.c.a() { // from class: androidx.room.x
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return ((u.g.a.b) obj).getPath();
                }
            });
        }

        @Override // u.g.a.b
        public boolean inTransaction() {
            if (this.a.d() == null) {
                return false;
            }
            return ((Boolean) this.a.c(new u.a.a.c.a() { // from class: androidx.room.w
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return Boolean.valueOf(((u.g.a.b) obj).inTransaction());
                }
            })).booleanValue();
        }

        @Override // u.g.a.b
        public boolean isOpen() {
            u.g.a.b bVarD = this.a.d();
            if (bVarD == null) {
                return false;
            }
            return bVarD.isOpen();
        }

        @Override // u.g.a.b
        @SuppressLint({"UnsafeNewApiCall"})
        public boolean isWriteAheadLoggingEnabled() {
            return ((Boolean) this.a.c(new u.a.a.c.a() { // from class: androidx.room.c
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return z.a.c((u.g.a.b) obj);
                }
            })).booleanValue();
        }

        @Override // u.g.a.b
        public Cursor l0(u.g.a.e eVar) {
            try {
                return new c(this.a.e().l0(eVar), this.a);
            } catch (Throwable th) {
                this.a.b();
                throw th;
            }
        }

        @Override // u.g.a.b
        public void setTransactionSuccessful() {
            u.g.a.b bVarD = this.a.d();
            if (bVarD == null) {
                throw new IllegalStateException("setTransactionSuccessful called but delegateDb is null");
            }
            bVarD.setTransactionSuccessful();
        }

        @Override // u.g.a.b
        public u.g.a.f t(String str) {
            return new b(str, this.a);
        }

        @Override // u.g.a.b
        public void execSQL(final String str, final Object[] objArr) throws SQLException {
            this.a.c(new u.a.a.c.a() { // from class: androidx.room.d
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return z.a.b(str, objArr, (u.g.a.b) obj);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.java */
    static class b implements u.g.a.f {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ArrayList<Object> f1619b = new ArrayList<>();
        private final y c;

        b(String str, y yVar) {
            this.a = str;
            this.c = yVar;
        }

        private void a(u.g.a.f fVar) {
            int i = 0;
            while (i < this.f1619b.size()) {
                int i2 = i + 1;
                Object obj = this.f1619b.get(i);
                if (obj == null) {
                    fVar.bindNull(i2);
                } else if (obj instanceof Long) {
                    fVar.bindLong(i2, ((Long) obj).longValue());
                } else if (obj instanceof Double) {
                    fVar.bindDouble(i2, ((Double) obj).doubleValue());
                } else if (obj instanceof String) {
                    fVar.bindString(i2, (String) obj);
                } else if (obj instanceof byte[]) {
                    fVar.bindBlob(i2, (byte[]) obj);
                }
                i = i2;
            }
        }

        private <T> T b(final u.a.a.c.a<u.g.a.f, T> aVar) {
            return (T) this.c.c(new u.a.a.c.a() { // from class: androidx.room.g
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return this.a.c(aVar, (u.g.a.b) obj);
                }
            });
        }

        private void f(int i, Object obj) {
            int i2 = i - 1;
            if (i2 >= this.f1619b.size()) {
                for (int size = this.f1619b.size(); size <= i2; size++) {
                    this.f1619b.add(null);
                }
            }
            this.f1619b.set(i2, obj);
        }

        @Override // u.g.a.d
        public void bindBlob(int i, byte[] bArr) {
            f(i, bArr);
        }

        @Override // u.g.a.d
        public void bindDouble(int i, double d) {
            f(i, Double.valueOf(d));
        }

        @Override // u.g.a.d
        public void bindLong(int i, long j) {
            f(i, Long.valueOf(j));
        }

        @Override // u.g.a.d
        public void bindNull(int i) {
            f(i, null);
        }

        @Override // u.g.a.d
        public void bindString(int i, String str) {
            f(i, str);
        }

        public /* synthetic */ Object c(u.a.a.c.a aVar, u.g.a.b bVar) {
            u.g.a.f fVarT = bVar.t(this.a);
            a(fVarT);
            return aVar.apply(fVarT);
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        @Override // u.g.a.f
        public long executeInsert() {
            return ((Long) b(new u.a.a.c.a() { // from class: androidx.room.i
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return Long.valueOf(((u.g.a.f) obj).executeInsert());
                }
            })).longValue();
        }

        @Override // u.g.a.f
        public int executeUpdateDelete() {
            return ((Integer) b(new u.a.a.c.a() { // from class: androidx.room.a
                @Override // u.a.a.c.a
                public final Object apply(Object obj) {
                    return Integer.valueOf(((u.g.a.f) obj).executeUpdateDelete());
                }
            })).intValue();
        }
    }

    /* JADX INFO: compiled from: AutoClosingRoomOpenHelper.java */
    private static final class c implements Cursor {
        private final Cursor a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f1620b;

        c(Cursor cursor, y yVar) {
            this.a = cursor;
            this.f1620b = yVar;
        }

        @Override // android.database.Cursor, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            this.a.close();
            this.f1620b.b();
        }

        @Override // android.database.Cursor
        public void copyStringToBuffer(int i, CharArrayBuffer charArrayBuffer) {
            this.a.copyStringToBuffer(i, charArrayBuffer);
        }

        @Override // android.database.Cursor
        @Deprecated
        public void deactivate() {
            this.a.deactivate();
        }

        @Override // android.database.Cursor
        public byte[] getBlob(int i) {
            return this.a.getBlob(i);
        }

        @Override // android.database.Cursor
        public int getColumnCount() {
            return this.a.getColumnCount();
        }

        @Override // android.database.Cursor
        public int getColumnIndex(String str) {
            return this.a.getColumnIndex(str);
        }

        @Override // android.database.Cursor
        public int getColumnIndexOrThrow(String str) throws IllegalArgumentException {
            return this.a.getColumnIndexOrThrow(str);
        }

        @Override // android.database.Cursor
        public String getColumnName(int i) {
            return this.a.getColumnName(i);
        }

        @Override // android.database.Cursor
        public String[] getColumnNames() {
            return this.a.getColumnNames();
        }

        @Override // android.database.Cursor
        public int getCount() {
            return this.a.getCount();
        }

        @Override // android.database.Cursor
        public double getDouble(int i) {
            return this.a.getDouble(i);
        }

        @Override // android.database.Cursor
        public Bundle getExtras() {
            return this.a.getExtras();
        }

        @Override // android.database.Cursor
        public float getFloat(int i) {
            return this.a.getFloat(i);
        }

        @Override // android.database.Cursor
        public int getInt(int i) {
            return this.a.getInt(i);
        }

        @Override // android.database.Cursor
        public long getLong(int i) {
            return this.a.getLong(i);
        }

        @Override // android.database.Cursor
        @SuppressLint({"UnsafeNewApiCall"})
        public Uri getNotificationUri() {
            return this.a.getNotificationUri();
        }

        @Override // android.database.Cursor
        @SuppressLint({"UnsafeNewApiCall"})
        public List<Uri> getNotificationUris() {
            return this.a.getNotificationUris();
        }

        @Override // android.database.Cursor
        public int getPosition() {
            return this.a.getPosition();
        }

        @Override // android.database.Cursor
        public short getShort(int i) {
            return this.a.getShort(i);
        }

        @Override // android.database.Cursor
        public String getString(int i) {
            return this.a.getString(i);
        }

        @Override // android.database.Cursor
        public int getType(int i) {
            return this.a.getType(i);
        }

        @Override // android.database.Cursor
        public boolean getWantsAllOnMoveCalls() {
            return this.a.getWantsAllOnMoveCalls();
        }

        @Override // android.database.Cursor
        public boolean isAfterLast() {
            return this.a.isAfterLast();
        }

        @Override // android.database.Cursor
        public boolean isBeforeFirst() {
            return this.a.isBeforeFirst();
        }

        @Override // android.database.Cursor
        public boolean isClosed() {
            return this.a.isClosed();
        }

        @Override // android.database.Cursor
        public boolean isFirst() {
            return this.a.isFirst();
        }

        @Override // android.database.Cursor
        public boolean isLast() {
            return this.a.isLast();
        }

        @Override // android.database.Cursor
        public boolean isNull(int i) {
            return this.a.isNull(i);
        }

        @Override // android.database.Cursor
        public boolean move(int i) {
            return this.a.move(i);
        }

        @Override // android.database.Cursor
        public boolean moveToFirst() {
            return this.a.moveToFirst();
        }

        @Override // android.database.Cursor
        public boolean moveToLast() {
            return this.a.moveToLast();
        }

        @Override // android.database.Cursor
        public boolean moveToNext() {
            return this.a.moveToNext();
        }

        @Override // android.database.Cursor
        public boolean moveToPosition(int i) {
            return this.a.moveToPosition(i);
        }

        @Override // android.database.Cursor
        public boolean moveToPrevious() {
            return this.a.moveToPrevious();
        }

        @Override // android.database.Cursor
        public void registerContentObserver(ContentObserver contentObserver) {
            this.a.registerContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void registerDataSetObserver(DataSetObserver dataSetObserver) {
            this.a.registerDataSetObserver(dataSetObserver);
        }

        @Override // android.database.Cursor
        @Deprecated
        public boolean requery() {
            return this.a.requery();
        }

        @Override // android.database.Cursor
        public Bundle respond(Bundle bundle) {
            return this.a.respond(bundle);
        }

        @Override // android.database.Cursor
        @SuppressLint({"UnsafeNewApiCall"})
        public void setExtras(Bundle bundle) {
            this.a.setExtras(bundle);
        }

        @Override // android.database.Cursor
        public void setNotificationUri(ContentResolver contentResolver, Uri uri) {
            this.a.setNotificationUri(contentResolver, uri);
        }

        @Override // android.database.Cursor
        @SuppressLint({"UnsafeNewApiCall"})
        public void setNotificationUris(ContentResolver contentResolver, List<Uri> list) {
            this.a.setNotificationUris(contentResolver, list);
        }

        @Override // android.database.Cursor
        public void unregisterContentObserver(ContentObserver contentObserver) {
            this.a.unregisterContentObserver(contentObserver);
        }

        @Override // android.database.Cursor
        public void unregisterDataSetObserver(DataSetObserver dataSetObserver) {
            this.a.unregisterDataSetObserver(dataSetObserver);
        }
    }

    z(u.g.a.c cVar, y yVar) {
        this.a = cVar;
        this.c = yVar;
        yVar.f(cVar);
        this.f1618b = new a(this.c);
    }

    @Override // u.g.a.c
    public u.g.a.b V() {
        this.f1618b.g();
        return this.f1618b;
    }

    @Override // u.g.a.c
    public u.g.a.b Z() {
        this.f1618b.g();
        return this.f1618b;
    }

    @Override // androidx.room.e0
    public u.g.a.c a() {
        return this.a;
    }

    y b() {
        return this.c;
    }

    @Override // u.g.a.c, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        try {
            this.f1618b.close();
        } catch (IOException e2) {
            androidx.room.b1.e.a(e2);
            throw null;
        }
    }

    @Override // u.g.a.c
    public String getDatabaseName() {
        return this.a.getDatabaseName();
    }

    @Override // u.g.a.c
    public void setWriteAheadLoggingEnabled(boolean z) {
        this.a.setWriteAheadLoggingEnabled(z);
    }
}

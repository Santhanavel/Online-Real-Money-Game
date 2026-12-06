package defpackage;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import defpackage.o;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public abstract class q<K extends o> {
    protected SQLiteDatabase a;
    static final /* synthetic */ boolean c = !q.class.desiredAssertionStatus();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6991b = q.class.getName();

    public q(SQLiteDatabase sQLiteDatabase) {
        if (sQLiteDatabase == null) {
            throw new IllegalArgumentException("database can't be null!");
        }
        this.a = sQLiteDatabase;
    }

    private static String j(String[] strArr, String[] strArr2) throws IllegalArgumentException {
        String str;
        if (strArr == null && strArr2 == null) {
            return null;
        }
        if (strArr == null || strArr2 == null) {
            throw new IllegalArgumentException("Both arguments have to be either null or not null!");
        }
        if (strArr.length != strArr2.length) {
            throw new IllegalArgumentException("selectionFields and selectionValues differ in length!");
        }
        int i = 0;
        String string = "";
        while (i < strArr.length) {
            StringBuilder sb = new StringBuilder();
            sb.append(string);
            sb.append(strArr[i]);
            if (strArr2[i] == null) {
                str = " IS NULL";
            } else {
                str = " = '" + strArr2[i] + "'";
            }
            sb.append(str);
            String string2 = sb.toString();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(string2);
            sb2.append(i != strArr.length + (-1) ? " AND " : "");
            string = sb2.toString();
            i++;
        }
        return string;
    }

    private List<K> m(String[] strArr, String[] strArr2) {
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                cursorQuery = this.a.query(q(), p(), j(strArr, strArr2), null, null, null, null);
                if (cursorQuery != null) {
                    cursorQuery.moveToFirst();
                    while (!cursorQuery.isAfterLast()) {
                        o oVarF = f(cursorQuery);
                        if (oVarF == null) {
                            throw new IllegalArgumentException("cursor contains invalid object!");
                        }
                        arrayList.add(oVarF);
                        cursorQuery.moveToNext();
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (IllegalArgumentException e2) {
                q1.e(i(), "" + e2.getMessage(), e2);
                arrayList.clear();
                if (cursorQuery != null) {
                }
            }
            return arrayList;
        } catch (Throwable th) {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    public int a() {
        return c(null, null);
    }

    public int b(Cursor cursor, int i) throws IllegalArgumentException {
        if (!c && cursor == null) {
            throw new AssertionError();
        }
        if (i < 0 || i >= p().length) {
            throw new IllegalArgumentException("colIndex is out of bound!");
        }
        return cursor.getColumnIndexOrThrow(p()[i]);
    }

    public int c(String[] strArr, String[] strArr2) {
        try {
            return this.a.delete(q(), j(strArr, strArr2), null);
        } catch (IllegalArgumentException e2) {
            q1.e(i(), "" + e2.getMessage(), e2);
            return 0;
        }
    }

    public long d(K k) {
        if (k == null) {
            return -1L;
        }
        q1.b(f6991b, "Insert Row table=" + q(), "vals=" + k.d());
        long jInsert = this.a.insert(q(), null, k.d());
        k.e(jInsert);
        return jInsert;
    }

    public K e(long j) {
        return (K) h(new String[]{"rowid"}, new String[]{"" + j});
    }

    public abstract K f(Cursor cursor);

    protected K g(String str, String str2) {
        return (K) h(new String[]{str}, new String[]{str2});
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0051  */
    public K h(String[] strArr, String[] strArr2) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor = (K) null;
        try {
            cursorQuery = this.a.query(q(), p(), j(strArr, strArr2), null, null, null, null);
            if (cursorQuery != null) {
                try {
                    try {
                        cursorQuery.moveToFirst();
                        cursor = (K) f(cursorQuery);
                    } catch (IllegalArgumentException e2) {
                        e = e2;
                        q1.e(i(), "" + e.getMessage(), e);
                        if (cursorQuery != null) {
                        }
                        return (K) cursor;
                    }
                } catch (Throwable th) {
                    th = th;
                    cursor = (K) cursorQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    throw th;
                }
            }
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        } catch (IllegalArgumentException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor != null) {
                cursor.close();
            }
            throw th;
        }
        return (K) cursor;
    }

    public abstract String i();

    public List<K> k() {
        return m(null, null);
    }

    protected List<K> l(String str, String str2) {
        return m(new String[]{str}, new String[]{str2});
    }

    public boolean n(long j) {
        SQLiteDatabase sQLiteDatabase = this.a;
        String strQ = q();
        StringBuilder sb = new StringBuilder();
        sb.append("rowid = ");
        sb.append(j);
        return sQLiteDatabase.delete(strQ, sb.toString(), null) == 1;
    }

    public boolean o(long j, ContentValues contentValues) {
        if (contentValues == null) {
            return false;
        }
        SQLiteDatabase sQLiteDatabase = this.a;
        String strQ = q();
        StringBuilder sb = new StringBuilder();
        sb.append("rowid = ");
        sb.append(j);
        return sQLiteDatabase.update(strQ, contentValues, sb.toString(), null) == 1;
    }

    public abstract String[] p();

    public abstract String q();
}

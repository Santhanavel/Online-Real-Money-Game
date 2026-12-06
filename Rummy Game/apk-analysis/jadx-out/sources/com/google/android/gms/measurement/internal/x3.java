package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteFullException;
import android.os.Parcel;
import android.os.SystemClock;
import com.gameskraft.rummyculture.BuildConfig;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class x3 extends e4 {
    private final w3 c;
    private boolean d;

    x3(q5 q5Var) {
        super(q5Var);
        Context contextF = this.a.f();
        this.a.z();
        this.c = new w3(this, contextF, "google_app_measurement_local.db");
    }

    /* JADX WARN: Code duplicated, block: B:71:0x0116 A[PHI: r8
  0x0116: PHI (r8v3 android.database.sqlite.SQLiteDatabase) = (r8v2 android.database.sqlite.SQLiteDatabase), (r8v4 android.database.sqlite.SQLiteDatabase) binds: [B:55:0x00e6, B:70:0x0114] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:77:0x0124  */
    /* JADX WARN: Code duplicated, block: B:79:0x0129  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1 */
    /* JADX WARN: Type inference failed for: r10v10, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r10v3, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v4, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v6 */
    /* JADX WARN: Type inference failed for: r10v7 */
    /* JADX WARN: Type inference failed for: r10v8 */
    /* JADX WARN: Type inference failed for: r10v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v5, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v6, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r8v9 */
    private final boolean x(int i, byte[] bArr) throws Throwable {
        SQLiteDatabase sQLiteDatabaseO;
        ?? RawQuery;
        ?? r10;
        h();
        ?? r2 = 0;
        if (this.d) {
            return false;
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("type", Integer.valueOf(i));
        contentValues.put("entry", bArr);
        this.a.z();
        int i2 = 0;
        int i3 = 5;
        for (int i4 = 5; i2 < i4; i4 = 5) {
            ?? r8 = 0;
            r8 = 0;
            r8 = 0;
            sQLiteDatabase = null;
            SQLiteDatabase sQLiteDatabase = null;
            try {
                sQLiteDatabaseO = o();
                try {
                    if (sQLiteDatabaseO == null) {
                        this.d = true;
                        return r2;
                    }
                    sQLiteDatabaseO.beginTransaction();
                    RawQuery = sQLiteDatabaseO.rawQuery("select count(1) from messages", null);
                    long j = 0;
                    if (RawQuery != 0) {
                        try {
                            if (RawQuery.moveToFirst()) {
                                j = RawQuery.getLong(r2);
                            }
                        } catch (SQLiteDatabaseLockedException unused) {
                            r8 = RawQuery;
                            try {
                                SystemClock.sleep(i3);
                                i3 += 20;
                                if (r8 != 0) {
                                    r8.close();
                                }
                                if (sQLiteDatabaseO != null) {
                                    sQLiteDatabaseO.close();
                                }
                                i2++;
                                r2 = 0;
                            } catch (Throwable th) {
                                th = th;
                                if (r8 != 0) {
                                    r8.close();
                                }
                                if (sQLiteDatabaseO != null) {
                                    sQLiteDatabaseO.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteFullException e2) {
                            e = e2;
                            sQLiteDatabase = sQLiteDatabaseO;
                            r10 = RawQuery;
                            this.a.b().r().b("Error writing entry; local database full", e);
                            this.d = true;
                            if (r10 != 0) {
                                r10.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i2++;
                            r2 = 0;
                        } catch (SQLiteException e3) {
                            e = e3;
                            sQLiteDatabase = sQLiteDatabaseO;
                            RawQuery = RawQuery;
                            if (sQLiteDatabase != null) {
                                try {
                                    if (sQLiteDatabase.inTransaction()) {
                                        sQLiteDatabase.endTransaction();
                                    }
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLiteDatabaseO = sQLiteDatabase;
                                    r8 = RawQuery;
                                    if (r8 != 0) {
                                        r8.close();
                                    }
                                    if (sQLiteDatabaseO != null) {
                                        sQLiteDatabaseO.close();
                                    }
                                    throw th;
                                }
                            }
                            this.a.b().r().b("Error writing entry to local database", e);
                            this.d = true;
                            if (RawQuery != 0) {
                                RawQuery.close();
                            }
                            if (sQLiteDatabase != null) {
                                sQLiteDatabase.close();
                            }
                            i2++;
                            r2 = 0;
                        } catch (Throwable th3) {
                            th = th3;
                            r8 = RawQuery;
                            if (r8 != 0) {
                                r8.close();
                            }
                            if (sQLiteDatabaseO != null) {
                                sQLiteDatabaseO.close();
                            }
                            throw th;
                        }
                    }
                    if (j >= 100000) {
                        this.a.b().r().a("Data loss, local db full");
                        long j2 = (100000 - j) + 1;
                        String[] strArr = new String[1];
                        strArr[r2] = Long.toString(j2);
                        long jDelete = sQLiteDatabaseO.delete("messages", "rowid in (select rowid from messages order by rowid asc limit ?)", strArr);
                        if (jDelete != j2) {
                            this.a.b().r().d("Different delete count than expected in local db. expected, received, difference", Long.valueOf(j2), Long.valueOf(jDelete), Long.valueOf(j2 - jDelete));
                        }
                    }
                    sQLiteDatabaseO.insertOrThrow("messages", null, contentValues);
                    sQLiteDatabaseO.setTransactionSuccessful();
                    sQLiteDatabaseO.endTransaction();
                    if (RawQuery != 0) {
                        RawQuery.close();
                    }
                    sQLiteDatabaseO.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused2) {
                } catch (SQLiteFullException e4) {
                    e = e4;
                    RawQuery = 0;
                } catch (SQLiteException e5) {
                    e = e5;
                    RawQuery = 0;
                }
            } catch (SQLiteDatabaseLockedException unused3) {
                sQLiteDatabaseO = null;
            } catch (SQLiteFullException e6) {
                e = e6;
                r10 = 0;
            } catch (SQLiteException e7) {
                e = e7;
                RawQuery = 0;
            } catch (Throwable th4) {
                th = th4;
                sQLiteDatabaseO = null;
                if (r8 != 0) {
                    r8.close();
                }
                if (sQLiteDatabaseO != null) {
                    sQLiteDatabaseO.close();
                }
                throw th;
            }
        }
        this.a.b().v().a("Failed to write entry to local database");
        return false;
    }

    @Override // com.google.android.gms.measurement.internal.e4
    protected final boolean n() {
        return false;
    }

    final SQLiteDatabase o() throws SQLiteException {
        if (this.d) {
            return null;
        }
        SQLiteDatabase writableDatabase = this.c.getWritableDatabase();
        if (writableDatabase != null) {
            return writableDatabase;
        }
        this.d = true;
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:145:0x020b A[Catch: all -> 0x0256, TryCatch #25 {all -> 0x0256, blocks: (B:143:0x0205, B:145:0x020b, B:146:0x020e, B:161:0x023b, B:153:0x0228), top: B:187:0x0205 }] */
    /* JADX WARN: Code duplicated, block: B:148:0x021f  */
    /* JADX WARN: Code duplicated, block: B:156:0x022f  */
    /* JADX WARN: Code duplicated, block: B:158:0x0234 A[PHI: r9 r15
  0x0234: PHI (r9v3 int) = (r9v1 int), (r9v1 int), (r9v4 int) binds: [B:149:0x0222, B:164:0x024f, B:157:0x0232] A[DONT_GENERATE, DONT_INLINE]
  0x0234: PHI (r15v7 android.database.sqlite.SQLiteDatabase) = 
  (r15v5 android.database.sqlite.SQLiteDatabase)
  (r15v6 android.database.sqlite.SQLiteDatabase)
  (r15v8 android.database.sqlite.SQLiteDatabase)
 binds: [B:149:0x0222, B:164:0x024f, B:157:0x0232] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:163:0x024c  */
    /* JADX WARN: Code duplicated, block: B:170:0x025a  */
    /* JADX WARN: Code duplicated, block: B:172:0x025f  */
    /* JADX WARN: Code duplicated, block: B:187:0x0205 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:195:0x01e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:209:0x0252 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x0252 A[SYNTHETIC] */
    public final List p(int i) {
        SQLiteDatabase sQLiteDatabase;
        Cursor cursorQuery;
        SQLiteDatabase sQLiteDatabase2;
        Cursor cursorQuery2;
        long j;
        String str;
        String[] strArr;
        xa xaVarCreateFromParcel;
        d dVarCreateFromParcel;
        h();
        Cursor cursor = null;
        if (this.d) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (!s()) {
            return arrayList;
        }
        int i2 = 5;
        for (int i3 = 0; i3 < 5; i3++) {
            try {
                SQLiteDatabase sQLiteDatabaseO = o();
                if (sQLiteDatabaseO == null) {
                    this.d = true;
                    return null;
                }
                try {
                    sQLiteDatabaseO.beginTransaction();
                    try {
                        try {
                            cursorQuery2 = sQLiteDatabaseO.query("messages", new String[]{"rowid"}, "type=?", new String[]{"3"}, null, null, "rowid desc", BuildConfig.DISABLE_CONSOLE);
                            try {
                                long j2 = -1;
                                try {
                                    if (cursorQuery2.moveToFirst()) {
                                        j = cursorQuery2.getLong(0);
                                        if (cursorQuery2 != null) {
                                            cursorQuery2.close();
                                        }
                                    } else {
                                        if (cursorQuery2 != null) {
                                            cursorQuery2.close();
                                        }
                                        j = -1;
                                    }
                                    if (j != -1) {
                                        str = "rowid<?";
                                        strArr = new String[]{String.valueOf(j)};
                                    } else {
                                        str = null;
                                        strArr = null;
                                    }
                                    cursorQuery = sQLiteDatabaseO.query("messages", new String[]{"rowid", "type", "entry"}, str, strArr, null, null, "rowid asc", Integer.toString(100));
                                    while (cursorQuery.moveToNext()) {
                                        try {
                                            j2 = cursorQuery.getLong(0);
                                            int i4 = cursorQuery.getInt(1);
                                            byte[] blob = cursorQuery.getBlob(2);
                                            if (i4 == 0) {
                                                Parcel parcelObtain = Parcel.obtain();
                                                try {
                                                    try {
                                                        parcelObtain.unmarshall(blob, 0, blob.length);
                                                        parcelObtain.setDataPosition(0);
                                                        w wVarCreateFromParcel = w.CREATOR.createFromParcel(parcelObtain);
                                                        parcelObtain.recycle();
                                                        if (wVarCreateFromParcel != null) {
                                                            arrayList.add(wVarCreateFromParcel);
                                                        }
                                                    } catch (SafeParcelReader.ParseException unused) {
                                                        this.a.b().r().a("Failed to load event from local database");
                                                        parcelObtain.recycle();
                                                    }
                                                } catch (Throwable th) {
                                                    parcelObtain.recycle();
                                                    throw th;
                                                }
                                            } else if (i4 == 1) {
                                                Parcel parcelObtain2 = Parcel.obtain();
                                                try {
                                                    try {
                                                        parcelObtain2.unmarshall(blob, 0, blob.length);
                                                        parcelObtain2.setDataPosition(0);
                                                        xaVarCreateFromParcel = xa.CREATOR.createFromParcel(parcelObtain2);
                                                        parcelObtain2.recycle();
                                                    } catch (SafeParcelReader.ParseException unused2) {
                                                        this.a.b().r().a("Failed to load user property from local database");
                                                        parcelObtain2.recycle();
                                                        xaVarCreateFromParcel = null;
                                                    }
                                                    if (xaVarCreateFromParcel != null) {
                                                        arrayList.add(xaVarCreateFromParcel);
                                                    }
                                                } catch (Throwable th2) {
                                                    parcelObtain2.recycle();
                                                    throw th2;
                                                }
                                            } else if (i4 == 2) {
                                                Parcel parcelObtain3 = Parcel.obtain();
                                                try {
                                                    try {
                                                        parcelObtain3.unmarshall(blob, 0, blob.length);
                                                        parcelObtain3.setDataPosition(0);
                                                        dVarCreateFromParcel = d.CREATOR.createFromParcel(parcelObtain3);
                                                        parcelObtain3.recycle();
                                                    } catch (SafeParcelReader.ParseException unused3) {
                                                        this.a.b().r().a("Failed to load conditional user property from local database");
                                                        parcelObtain3.recycle();
                                                        dVarCreateFromParcel = null;
                                                    }
                                                    if (dVarCreateFromParcel != null) {
                                                        arrayList.add(dVarCreateFromParcel);
                                                    }
                                                } catch (Throwable th3) {
                                                    parcelObtain3.recycle();
                                                    throw th3;
                                                }
                                            } else if (i4 == 3) {
                                                this.a.b().w().a("Skipping app launch break");
                                            } else {
                                                this.a.b().r().a("Unknown record type in local database");
                                            }
                                        } catch (SQLiteDatabaseLockedException unused4) {
                                            sQLiteDatabase2 = sQLiteDatabaseO;
                                        } catch (SQLiteFullException e2) {
                                            e = e2;
                                            sQLiteDatabase2 = sQLiteDatabaseO;
                                        } catch (SQLiteException e3) {
                                            e = e3;
                                            sQLiteDatabase2 = sQLiteDatabaseO;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            sQLiteDatabase2 = sQLiteDatabaseO;
                                        }
                                    }
                                    sQLiteDatabase2 = sQLiteDatabaseO;
                                    try {
                                        if (sQLiteDatabase2.delete("messages", "rowid <= ?", new String[]{Long.toString(j2)}) < arrayList.size()) {
                                            this.a.b().r().a("Fewer entries removed from local database than expected");
                                        }
                                        sQLiteDatabase2.setTransactionSuccessful();
                                        sQLiteDatabase2.endTransaction();
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        sQLiteDatabase2.close();
                                        return arrayList;
                                    } catch (SQLiteDatabaseLockedException unused5) {
                                        sQLiteDatabase = sQLiteDatabase2;
                                        SystemClock.sleep(i2);
                                        i2 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteFullException e4) {
                                        e = e4;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        this.a.b().r().b("Error reading entries from local database", e);
                                        this.d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteException e5) {
                                        e = e5;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (sQLiteDatabase != null) {
                                            try {
                                                if (sQLiteDatabase.inTransaction()) {
                                                    sQLiteDatabase.endTransaction();
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                                cursor = cursorQuery;
                                                if (cursor != null) {
                                                    cursor.close();
                                                }
                                                if (sQLiteDatabase != null) {
                                                    sQLiteDatabase.close();
                                                }
                                                throw th;
                                            }
                                        }
                                        this.a.b().r().b("Error reading entries from local database", e);
                                        this.d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        cursor = cursorQuery;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        throw th;
                                    }
                                } catch (SQLiteDatabaseLockedException unused6) {
                                    sQLiteDatabase2 = sQLiteDatabaseO;
                                    cursorQuery = null;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    SystemClock.sleep(i2);
                                    i2 += 20;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                } catch (SQLiteFullException e6) {
                                    e = e6;
                                    sQLiteDatabase2 = sQLiteDatabaseO;
                                    cursorQuery = null;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    this.a.b().r().b("Error reading entries from local database", e);
                                    this.d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                } catch (SQLiteException e7) {
                                    e = e7;
                                    sQLiteDatabase2 = sQLiteDatabaseO;
                                    cursorQuery = null;
                                    sQLiteDatabase = sQLiteDatabase2;
                                    if (sQLiteDatabase != null) {
                                        if (sQLiteDatabase.inTransaction()) {
                                            sQLiteDatabase.endTransaction();
                                        }
                                    }
                                    this.a.b().r().b("Error reading entries from local database", e);
                                    this.d = true;
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                    if (sQLiteDatabase != null) {
                                        sQLiteDatabase.close();
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    sQLiteDatabase2 = sQLiteDatabaseO;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                sQLiteDatabase2 = sQLiteDatabaseO;
                                if (cursorQuery2 != null) {
                                    try {
                                        cursorQuery2.close();
                                    } catch (SQLiteDatabaseLockedException unused7) {
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        SystemClock.sleep(i2);
                                        i2 += 20;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteFullException e8) {
                                        e = e8;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        this.a.b().r().b("Error reading entries from local database", e);
                                        this.d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (SQLiteException e9) {
                                        e = e9;
                                        cursorQuery = null;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (sQLiteDatabase != null) {
                                            if (sQLiteDatabase.inTransaction()) {
                                                sQLiteDatabase.endTransaction();
                                            }
                                        }
                                        this.a.b().r().b("Error reading entries from local database", e);
                                        this.d = true;
                                        if (cursorQuery != null) {
                                            cursorQuery.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                    } catch (Throwable th9) {
                                        th = th9;
                                        sQLiteDatabase = sQLiteDatabase2;
                                        if (cursor != null) {
                                            cursor.close();
                                        }
                                        if (sQLiteDatabase != null) {
                                            sQLiteDatabase.close();
                                        }
                                        throw th;
                                    }
                                }
                                throw th;
                            }
                        } catch (Throwable th10) {
                            th = th10;
                            sQLiteDatabase2 = sQLiteDatabaseO;
                            cursorQuery2 = null;
                            if (cursorQuery2 != null) {
                                cursorQuery2.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th11) {
                        th = th11;
                        sQLiteDatabase2 = sQLiteDatabaseO;
                    }
                } catch (SQLiteDatabaseLockedException unused8) {
                    sQLiteDatabase2 = sQLiteDatabaseO;
                } catch (SQLiteFullException e10) {
                    e = e10;
                    sQLiteDatabase2 = sQLiteDatabaseO;
                } catch (SQLiteException e11) {
                    e = e11;
                    sQLiteDatabase2 = sQLiteDatabaseO;
                } catch (Throwable th12) {
                    th = th12;
                    sQLiteDatabase2 = sQLiteDatabaseO;
                }
            } catch (SQLiteDatabaseLockedException unused9) {
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (SQLiteFullException e12) {
                e = e12;
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (SQLiteException e13) {
                e = e13;
                cursorQuery = null;
                sQLiteDatabase = null;
            } catch (Throwable th13) {
                th = th13;
                sQLiteDatabase = null;
            }
        }
        this.a.b().w().a("Failed to read events from database in reasonable time");
        return null;
    }

    public final void q() {
        int iDelete;
        h();
        try {
            SQLiteDatabase sQLiteDatabaseO = o();
            if (sQLiteDatabaseO == null || (iDelete = sQLiteDatabaseO.delete("messages", null, null)) <= 0) {
                return;
            }
            this.a.b().v().b("Reset local analytics data. records", Integer.valueOf(iDelete));
        } catch (SQLiteException e2) {
            this.a.b().r().b("Error resetting local analytics data. error", e2);
        }
    }

    public final boolean r() {
        return x(3, new byte[0]);
    }

    final boolean s() {
        Context contextF = this.a.f();
        this.a.z();
        return contextF.getDatabasePath("google_app_measurement_local.db").exists();
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0069 A[PHI: r4
  0x0069: PHI (r4v3 int) = (r4v1 int), (r4v1 int), (r4v4 int) binds: [B:29:0x0060, B:35:0x007c, B:32:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    public final boolean t() {
        h();
        if (!this.d && s()) {
            int i = 5;
            for (int i2 = 0; i2 < 5; i2++) {
                SQLiteDatabase sQLiteDatabase = null;
                try {
                    SQLiteDatabase sQLiteDatabaseO = o();
                    if (sQLiteDatabaseO == null) {
                        this.d = true;
                        return false;
                    }
                    sQLiteDatabaseO.beginTransaction();
                    sQLiteDatabaseO.delete("messages", "type == ?", new String[]{Integer.toString(3)});
                    sQLiteDatabaseO.setTransactionSuccessful();
                    sQLiteDatabaseO.endTransaction();
                    sQLiteDatabaseO.close();
                    return true;
                } catch (SQLiteDatabaseLockedException unused) {
                    SystemClock.sleep(i);
                    i += 20;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteFullException e2) {
                    this.a.b().r().b("Error deleting app launch break from local database", e2);
                    this.d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                } catch (SQLiteException e3) {
                    if (0 != 0) {
                        try {
                            if (sQLiteDatabase.inTransaction()) {
                                sQLiteDatabase.endTransaction();
                            }
                        } catch (Throwable th) {
                            if (0 != 0) {
                                sQLiteDatabase.close();
                            }
                            throw th;
                        }
                    }
                    this.a.b().r().b("Error deleting app launch break from local database", e3);
                    this.d = true;
                    if (0 != 0) {
                        sQLiteDatabase.close();
                    }
                }
            }
            this.a.b().w().a("Error deleting app launch break from local database in reasonable time");
        }
        return false;
    }

    public final boolean u(d dVar) {
        byte[] bArrC0 = this.a.N().c0(dVar);
        if (bArrC0.length <= 131072) {
            return x(2, bArrC0);
        }
        this.a.b().t().a("Conditional user property too long for local database. Sending directly to service");
        return false;
    }

    public final boolean v(w wVar) {
        Parcel parcelObtain = Parcel.obtain();
        x.a(wVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return x(0, bArrMarshall);
        }
        this.a.b().t().a("Event is too long for local database. Sending event directly to service");
        return false;
    }

    public final boolean w(xa xaVar) {
        Parcel parcelObtain = Parcel.obtain();
        ya.a(xaVar, parcelObtain, 0);
        byte[] bArrMarshall = parcelObtain.marshall();
        parcelObtain.recycle();
        if (bArrMarshall.length <= 131072) {
            return x(1, bArrMarshall);
        }
        this.a.b().t().a("User property too long for local database. Sending directly to service");
        return false;
    }
}

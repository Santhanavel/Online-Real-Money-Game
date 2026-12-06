package com.clevertap.android.sdk.db;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.inbox.m;
import com.clevertap.android.sdk.n;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import java.io.File;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class DBAdapter {
    private static final String d = "CREATE TABLE " + Table.EVENTS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + Labels.Device.DATA + " STRING NOT NULL, created_at INTEGER NOT NULL);";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f2475e = "CREATE TABLE " + Table.PROFILE_EVENTS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + Labels.Device.DATA + " STRING NOT NULL, created_at INTEGER NOT NULL);";
    private static final String f;
    private static final String g;
    private static final String h;
    private static final String i;
    private static final String j;
    private static final String k;
    private static final String l;
    private static final String m;
    private static final String n;
    private static final String o;
    private static final String p;
    private static final String q;
    private static final String r;
    private static final String s;
    private n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f2476b;
    private boolean c;

    public enum Table {
        EVENTS("events"),
        PROFILE_EVENTS("profileEvents"),
        USER_PROFILES("userProfiles"),
        INBOX_MESSAGES("inboxMessages"),
        PUSH_NOTIFICATIONS("pushNotifications"),
        UNINSTALL_TS("uninstallTimestamp"),
        PUSH_NOTIFICATION_VIEWED("notificationViewed");

        private final String tableName;

        Table(String str) {
            this.tableName = str;
        }

        public String getName() {
            return this.tableName;
        }
    }

    private static class a extends SQLiteOpenHelper {
        private final File a;

        a(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 3);
            this.a = context.getDatabasePath(str);
        }

        @SuppressLint({"UsableSpace"})
        boolean a() {
            return !this.a.exists() || Math.max(this.a.getUsableSpace(), 20971520L) >= this.a.length();
        }

        void b() {
            close();
            this.a.delete();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        @SuppressLint({"SQLiteString"})
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            d0.n("Creating CleverTap DB");
            SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(DBAdapter.d);
            d0.n("Executing - " + DBAdapter.d);
            sQLiteStatementCompileStatement.execute();
            SQLiteStatement sQLiteStatementCompileStatement2 = sQLiteDatabase.compileStatement(DBAdapter.f2475e);
            d0.n("Executing - " + DBAdapter.f2475e);
            sQLiteStatementCompileStatement2.execute();
            SQLiteStatement sQLiteStatementCompileStatement3 = sQLiteDatabase.compileStatement(DBAdapter.f);
            d0.n("Executing - " + DBAdapter.f);
            sQLiteStatementCompileStatement3.execute();
            SQLiteStatement sQLiteStatementCompileStatement4 = sQLiteDatabase.compileStatement(DBAdapter.g);
            d0.n("Executing - " + DBAdapter.g);
            sQLiteStatementCompileStatement4.execute();
            SQLiteStatement sQLiteStatementCompileStatement5 = sQLiteDatabase.compileStatement(DBAdapter.k);
            d0.n("Executing - " + DBAdapter.k);
            sQLiteStatementCompileStatement5.execute();
            SQLiteStatement sQLiteStatementCompileStatement6 = sQLiteDatabase.compileStatement(DBAdapter.m);
            d0.n("Executing - " + DBAdapter.m);
            sQLiteStatementCompileStatement6.execute();
            SQLiteStatement sQLiteStatementCompileStatement7 = sQLiteDatabase.compileStatement(DBAdapter.o);
            d0.n("Executing - " + DBAdapter.o);
            sQLiteStatementCompileStatement7.execute();
            SQLiteStatement sQLiteStatementCompileStatement8 = sQLiteDatabase.compileStatement(DBAdapter.i);
            d0.n("Executing - " + DBAdapter.i);
            sQLiteStatementCompileStatement8.execute();
            SQLiteStatement sQLiteStatementCompileStatement9 = sQLiteDatabase.compileStatement(DBAdapter.j);
            d0.n("Executing - " + DBAdapter.j);
            sQLiteStatementCompileStatement9.execute();
            SQLiteStatement sQLiteStatementCompileStatement10 = sQLiteDatabase.compileStatement(DBAdapter.n);
            d0.n("Executing - " + DBAdapter.n);
            sQLiteStatementCompileStatement10.execute();
            SQLiteStatement sQLiteStatementCompileStatement11 = sQLiteDatabase.compileStatement(DBAdapter.l);
            d0.n("Executing - " + DBAdapter.l);
            sQLiteStatementCompileStatement11.execute();
            SQLiteStatement sQLiteStatementCompileStatement12 = sQLiteDatabase.compileStatement(DBAdapter.h);
            d0.n("Executing - " + DBAdapter.h);
            sQLiteStatementCompileStatement12.execute();
            SQLiteStatement sQLiteStatementCompileStatement13 = sQLiteDatabase.compileStatement(DBAdapter.p);
            d0.n("Executing - " + DBAdapter.p);
            sQLiteStatementCompileStatement13.execute();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        @SuppressLint({"SQLiteString"})
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            d0.n("Upgrading CleverTap DB to version " + i2);
            if (i != 1) {
                if (i != 2) {
                    return;
                }
                SQLiteStatement sQLiteStatementCompileStatement = sQLiteDatabase.compileStatement(DBAdapter.s);
                d0.n("Executing - " + DBAdapter.s);
                sQLiteStatementCompileStatement.execute();
                SQLiteStatement sQLiteStatementCompileStatement2 = sQLiteDatabase.compileStatement(DBAdapter.o);
                d0.n("Executing - " + DBAdapter.o);
                sQLiteStatementCompileStatement2.execute();
                SQLiteStatement sQLiteStatementCompileStatement3 = sQLiteDatabase.compileStatement(DBAdapter.p);
                d0.n("Executing - " + DBAdapter.p);
                sQLiteStatementCompileStatement3.execute();
                return;
            }
            SQLiteStatement sQLiteStatementCompileStatement4 = sQLiteDatabase.compileStatement(DBAdapter.q);
            d0.n("Executing - " + DBAdapter.q);
            sQLiteStatementCompileStatement4.execute();
            SQLiteStatement sQLiteStatementCompileStatement5 = sQLiteDatabase.compileStatement(DBAdapter.r);
            d0.n("Executing - " + DBAdapter.r);
            sQLiteStatementCompileStatement5.execute();
            SQLiteStatement sQLiteStatementCompileStatement6 = sQLiteDatabase.compileStatement(DBAdapter.s);
            d0.n("Executing - " + DBAdapter.s);
            sQLiteStatementCompileStatement6.execute();
            SQLiteStatement sQLiteStatementCompileStatement7 = sQLiteDatabase.compileStatement(DBAdapter.g);
            d0.n("Executing - " + DBAdapter.g);
            sQLiteStatementCompileStatement7.execute();
            SQLiteStatement sQLiteStatementCompileStatement8 = sQLiteDatabase.compileStatement(DBAdapter.k);
            d0.n("Executing - " + DBAdapter.k);
            sQLiteStatementCompileStatement8.execute();
            SQLiteStatement sQLiteStatementCompileStatement9 = sQLiteDatabase.compileStatement(DBAdapter.m);
            d0.n("Executing - " + DBAdapter.m);
            sQLiteStatementCompileStatement9.execute();
            SQLiteStatement sQLiteStatementCompileStatement10 = sQLiteDatabase.compileStatement(DBAdapter.o);
            d0.n("Executing - " + DBAdapter.o);
            sQLiteStatementCompileStatement10.execute();
            SQLiteStatement sQLiteStatementCompileStatement11 = sQLiteDatabase.compileStatement(DBAdapter.n);
            d0.n("Executing - " + DBAdapter.n);
            sQLiteStatementCompileStatement11.execute();
            SQLiteStatement sQLiteStatementCompileStatement12 = sQLiteDatabase.compileStatement(DBAdapter.l);
            d0.n("Executing - " + DBAdapter.l);
            sQLiteStatementCompileStatement12.execute();
            SQLiteStatement sQLiteStatementCompileStatement13 = sQLiteDatabase.compileStatement(DBAdapter.h);
            d0.n("Executing - " + DBAdapter.h);
            sQLiteStatementCompileStatement13.execute();
            SQLiteStatement sQLiteStatementCompileStatement14 = sQLiteDatabase.compileStatement(DBAdapter.p);
            d0.n("Executing - " + DBAdapter.p);
            sQLiteStatementCompileStatement14.execute();
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("CREATE TABLE ");
        sb.append(Table.USER_PROFILES.getName());
        sb.append(" (_id STRING UNIQUE PRIMARY KEY, ");
        sb.append(Labels.Device.DATA);
        sb.append(" STRING NOT NULL);");
        f = sb.toString();
        g = "CREATE TABLE " + Table.INBOX_MESSAGES.getName() + " (_id STRING NOT NULL, " + Labels.Device.DATA + " TEXT NOT NULL, wzrkParams TEXT NOT NULL, campaignId STRING NOT NULL, tags TEXT NOT NULL, isRead INTEGER NOT NULL DEFAULT 0, expires INTEGER NOT NULL, created_at INTEGER NOT NULL, messageUser STRING NOT NULL);";
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CREATE UNIQUE INDEX IF NOT EXISTS userid_id_idx ON ");
        sb2.append(Table.INBOX_MESSAGES.getName());
        sb2.append(" (");
        sb2.append("messageUser");
        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb2.append("_id");
        sb2.append(");");
        h = sb2.toString();
        StringBuilder sb3 = new StringBuilder();
        sb3.append("CREATE INDEX IF NOT EXISTS time_idx ON ");
        sb3.append(Table.EVENTS.getName());
        sb3.append(" (");
        sb3.append("created_at");
        sb3.append(");");
        i = sb3.toString();
        j = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.PROFILE_EVENTS.getName() + " (created_at);";
        k = "CREATE TABLE " + Table.PUSH_NOTIFICATIONS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + Labels.Device.DATA + " STRING NOT NULL, created_at INTEGER NOT NULL,isRead INTEGER NOT NULL);";
        StringBuilder sb4 = new StringBuilder();
        sb4.append("CREATE INDEX IF NOT EXISTS time_idx ON ");
        sb4.append(Table.PUSH_NOTIFICATIONS.getName());
        sb4.append(" (");
        sb4.append("created_at");
        sb4.append(");");
        l = sb4.toString();
        m = "CREATE TABLE " + Table.UNINSTALL_TS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, created_at INTEGER NOT NULL);";
        n = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.UNINSTALL_TS.getName() + " (created_at);";
        o = "CREATE TABLE " + Table.PUSH_NOTIFICATION_VIEWED.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + Labels.Device.DATA + " STRING NOT NULL, created_at INTEGER NOT NULL);";
        StringBuilder sb5 = new StringBuilder();
        sb5.append("CREATE INDEX IF NOT EXISTS time_idx ON ");
        sb5.append(Table.PUSH_NOTIFICATION_VIEWED.getName());
        sb5.append(" (");
        sb5.append("created_at");
        sb5.append(");");
        p = sb5.toString();
        q = "DROP TABLE IF EXISTS " + Table.UNINSTALL_TS.getName();
        r = "DROP TABLE IF EXISTS " + Table.INBOX_MESSAGES.getName();
        s = "DROP TABLE IF EXISTS " + Table.PUSH_NOTIFICATION_VIEWED.getName();
    }

    public DBAdapter(Context context, n nVar) {
        this(context, D(nVar));
        this.a = nVar;
    }

    private d0 C() {
        return this.a.m();
    }

    private static String D(n nVar) {
        if (nVar.s()) {
            return "clevertap";
        }
        return "clevertap_" + nVar.d();
    }

    private boolean q() {
        return this.f2476b.a();
    }

    private void r(Table table, long j2) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - j2) / 1000;
        String name = table.getName();
        try {
            try {
                this.f2476b.getWritableDatabase().delete(name, "created_at <= " + jCurrentTimeMillis, null);
            } catch (SQLiteException e2) {
                C().u("Error removing stale event records from " + name + ". Recreating DB.", e2);
                v();
            }
        } finally {
            this.f2476b.close();
        }
    }

    private void v() {
        this.f2476b.b();
    }

    private synchronized String z(String str) {
        String string;
        String name = Table.PUSH_NOTIFICATIONS.getName();
        Cursor cursorQuery = null;
        string = "";
        try {
            try {
                cursorQuery = this.f2476b.getReadableDatabase().query(name, null, "data =?", new String[]{str}, null, null, null);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    string = cursorQuery.getString(cursorQuery.getColumnIndex(Labels.Device.DATA));
                }
                d0.n("Fetching PID for check - " + string);
                this.f2476b.close();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLiteException e2) {
                C().u("Could not fetch records out of database " + name + ".", e2);
                this.f2476b.close();
                if (cursorQuery != null) {
                }
            }
        } catch (Throwable th) {
            this.f2476b.close();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        return string;
    }

    public synchronized String[] A() {
        if (!this.c) {
            return new String[0];
        }
        String name = Table.PUSH_NOTIFICATIONS.getName();
        Cursor cursorQuery = null;
        ArrayList arrayList = new ArrayList();
        try {
            try {
                cursorQuery = this.f2476b.getReadableDatabase().query(name, null, "isRead =?", new String[]{"0"}, null, null, null);
                if (cursorQuery != null) {
                    while (cursorQuery.moveToNext()) {
                        d0.n("Fetching PID - " + cursorQuery.getString(cursorQuery.getColumnIndex(Labels.Device.DATA)));
                        arrayList.add(cursorQuery.getString(cursorQuery.getColumnIndex(Labels.Device.DATA)));
                    }
                    cursorQuery.close();
                }
                this.f2476b.close();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLiteException e2) {
                C().u("Could not fetch records out of database " + name + ".", e2);
                this.f2476b.close();
                if (cursorQuery != null) {
                }
            }
            return (String[]) arrayList.toArray(new String[0]);
        } catch (Throwable th) {
            this.f2476b.close();
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r12v4 */
    public synchronized JSONObject B(String str) {
        Cursor cursorQuery;
        JSONObject jSONObject = null;
        if (str == 0) {
            return null;
        }
        try {
            String name = Table.USER_PROFILES.getName();
            try {
                cursorQuery = this.f2476b.getReadableDatabase().query(name, null, "_id =?", new String[]{str}, null, null, null);
                if (cursorQuery != null) {
                    try {
                        if (cursorQuery.moveToFirst()) {
                            try {
                                jSONObject = new JSONObject(cursorQuery.getString(cursorQuery.getColumnIndex(Labels.Device.DATA)));
                            } catch (JSONException unused) {
                            }
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        C().u("Could not fetch records out of database " + name + ".", e);
                        this.f2476b.close();
                        if (cursorQuery != null) {
                        }
                        return jSONObject;
                    }
                }
                this.f2476b.close();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursorQuery = null;
            } catch (Throwable th) {
                th = th;
                str = 0;
                this.f2476b.close();
                if (str != 0) {
                    str.close();
                }
                throw th;
            }
            return jSONObject;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public synchronized long E() {
        long j2;
        String name = Table.UNINSTALL_TS.getName();
        Cursor cursorQuery = null;
        j2 = 0;
        try {
            try {
                cursorQuery = this.f2476b.getReadableDatabase().query(name, null, null, null, null, null, "created_at DESC", BuildConfig.DISABLE_CONSOLE);
                if (cursorQuery != null && cursorQuery.moveToFirst()) {
                    j2 = cursorQuery.getLong(cursorQuery.getColumnIndex("created_at"));
                }
                this.f2476b.close();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                this.f2476b.close();
                if (0 != 0) {
                    cursorQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e2) {
            C().u("Could not fetch records out of database " + name + ".", e2);
            this.f2476b.close();
            if (cursorQuery != null) {
            }
        }
        return j2;
    }

    public synchronized ArrayList<m> F(String str) {
        ArrayList<m> arrayList;
        String name = Table.INBOX_MESSAGES.getName();
        arrayList = new ArrayList<>();
        try {
            try {
                try {
                    Cursor cursorQuery = this.f2476b.getWritableDatabase().query(name, null, "messageUser =?", new String[]{str}, null, null, "created_at DESC");
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            m mVar = new m();
                            mVar.p(cursorQuery.getString(cursorQuery.getColumnIndex("_id")));
                            mVar.q(new JSONObject(cursorQuery.getString(cursorQuery.getColumnIndex(Labels.Device.DATA))));
                            mVar.u(new JSONObject(cursorQuery.getString(cursorQuery.getColumnIndex("wzrkParams"))));
                            mVar.n(cursorQuery.getLong(cursorQuery.getColumnIndex("created_at")));
                            mVar.o(cursorQuery.getLong(cursorQuery.getColumnIndex("expires")));
                            mVar.r(cursorQuery.getInt(cursorQuery.getColumnIndex("isRead")));
                            mVar.t(cursorQuery.getString(cursorQuery.getColumnIndex("messageUser")));
                            mVar.s(cursorQuery.getString(cursorQuery.getColumnIndex("tags")));
                            mVar.m(cursorQuery.getString(cursorQuery.getColumnIndex("campaignId")));
                            arrayList.add(mVar);
                        }
                        cursorQuery.close();
                    }
                    this.f2476b.close();
                } catch (JSONException e2) {
                    C().s("Error retrieving records from " + name, e2.getMessage());
                    this.f2476b.close();
                    return null;
                }
            } catch (SQLiteException e3) {
                C().u("Error retrieving records from " + name, e3);
                this.f2476b.close();
                return null;
            }
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
        return arrayList;
    }

    public synchronized boolean G(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String name = Table.INBOX_MESSAGES.getName();
        try {
            try {
                SQLiteDatabase writableDatabase = this.f2476b.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("isRead", (Integer) 1);
                writableDatabase.update(Table.INBOX_MESSAGES.getName(), contentValues, "_id = ? AND messageUser = ?", new String[]{str, str2});
                this.f2476b.close();
                return true;
            } catch (Throwable th) {
                this.f2476b.close();
                throw th;
            }
        } catch (SQLiteException e2) {
            C().u("Error removing stale records from " + name, e2);
            this.f2476b.close();
            return false;
        }
    }

    synchronized void H(Table table) {
        a aVar;
        String name = table.getName();
        try {
            try {
                this.f2476b.getWritableDatabase().delete(name, null, null);
                aVar = this.f2476b;
            } catch (SQLiteException unused) {
                C().r("Error removing all events from table " + name + " Recreating DB");
                v();
                aVar = this.f2476b;
            }
            aVar.close();
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
    }

    public synchronized void I(String str) {
        a aVar;
        if (str == null) {
            return;
        }
        String name = Table.USER_PROFILES.getName();
        try {
            try {
                this.f2476b.getWritableDatabase().delete(name, "_id = ?", new String[]{str});
                aVar = this.f2476b;
            } catch (Throwable th) {
                this.f2476b.close();
                throw th;
            }
        } catch (SQLiteException unused) {
            C().r("Error removing user profile from " + name + " Recreating DB");
            this.f2476b.b();
            aVar = this.f2476b;
        }
        aVar.close();
    }

    synchronized int J(JSONObject jSONObject, Table table) {
        a aVar;
        if (!q()) {
            d0.n("There is not enough space left on the device to store data, data discarded");
            return -2;
        }
        String name = table.getName();
        long jSimpleQueryForLong = -1;
        try {
            try {
                SQLiteDatabase writableDatabase = this.f2476b.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put(Labels.Device.DATA, jSONObject.toString());
                contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                writableDatabase.insert(name, null, contentValues);
                jSimpleQueryForLong = writableDatabase.compileStatement("SELECT COUNT(*) FROM " + name).simpleQueryForLong();
                aVar = this.f2476b;
            } catch (SQLiteException unused) {
                C().r("Error adding data to table " + name + " Recreating DB");
                this.f2476b.b();
                aVar = this.f2476b;
            }
            aVar.close();
            return (int) jSimpleQueryForLong;
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
    }

    public synchronized void K(String str, long j2) {
        a aVar;
        if (str == null) {
            return;
        }
        if (!q()) {
            C().r("There is not enough space left on the device to store data, data discarded");
            return;
        }
        String name = Table.PUSH_NOTIFICATIONS.getName();
        if (j2 <= 0) {
            j2 = System.currentTimeMillis() + 345600000;
        }
        try {
            try {
                SQLiteDatabase writableDatabase = this.f2476b.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put(Labels.Device.DATA, str);
                contentValues.put("created_at", Long.valueOf(j2));
                contentValues.put("isRead", (Integer) 0);
                writableDatabase.insert(name, null, contentValues);
                this.c = true;
                d0.n("Stored PN - " + str + " with TTL - " + j2);
                aVar = this.f2476b;
            } catch (SQLiteException unused) {
                C().r("Error adding data to table " + name + " Recreating DB");
                this.f2476b.b();
                aVar = this.f2476b;
            }
            aVar.close();
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
    }

    public synchronized void L() {
        a aVar;
        if (!q()) {
            C().r("There is not enough space left on the device to store data, data discarded");
            return;
        }
        String name = Table.UNINSTALL_TS.getName();
        try {
            try {
                SQLiteDatabase writableDatabase = this.f2476b.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                writableDatabase.insert(name, null, contentValues);
                aVar = this.f2476b;
            } catch (Throwable th) {
                this.f2476b.close();
                throw th;
            }
        } catch (SQLiteException unused) {
            C().r("Error adding data to table " + name + " Recreating DB");
            this.f2476b.b();
            aVar = this.f2476b;
        }
        aVar.close();
    }

    public synchronized long M(String str, JSONObject jSONObject) {
        a aVar;
        long jInsertWithOnConflict = -1;
        if (str == null) {
            return -1L;
        }
        if (!q()) {
            C().r("There is not enough space left on the device to store data, data discarded");
            return -2L;
        }
        String name = Table.USER_PROFILES.getName();
        try {
            try {
                SQLiteDatabase writableDatabase = this.f2476b.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put(Labels.Device.DATA, jSONObject.toString());
                contentValues.put("_id", str);
                jInsertWithOnConflict = writableDatabase.insertWithOnConflict(name, null, contentValues, 5);
                aVar = this.f2476b;
            } catch (SQLiteException unused) {
                C().r("Error adding data to table " + name + " Recreating DB");
                this.f2476b.b();
                aVar = this.f2476b;
            }
            aVar.close();
            return jInsertWithOnConflict;
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
    }

    public synchronized void N(String[] strArr) {
        a aVar;
        if (strArr.length == 0) {
            return;
        }
        try {
            if (!q()) {
                d0.n("There is not enough space left on the device to store data, data discarded");
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f2476b.getWritableDatabase();
                ContentValues contentValues = new ContentValues();
                contentValues.put("isRead", (Integer) 1);
                StringBuilder sb = new StringBuilder();
                sb.append("?");
                for (int i2 = 0; i2 < strArr.length - 1; i2++) {
                    sb.append(", ?");
                }
                writableDatabase.update(Table.PUSH_NOTIFICATIONS.getName(), contentValues, "data IN ( " + sb.toString() + " )", strArr);
                this.c = false;
                aVar = this.f2476b;
            } catch (SQLiteException unused) {
                C().r("Error adding data to table " + Table.PUSH_NOTIFICATIONS.getName() + " Recreating DB");
                this.f2476b.b();
                aVar = this.f2476b;
            }
            aVar.close();
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
    }

    public synchronized void O(ArrayList<m> arrayList) {
        a aVar;
        try {
            if (!q()) {
                d0.n("There is not enough space left on the device to store data, data discarded");
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f2476b.getWritableDatabase();
                for (m mVar : arrayList) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("_id", mVar.e());
                    contentValues.put(Labels.Device.DATA, mVar.f().toString());
                    contentValues.put("wzrkParams", mVar.j().toString());
                    contentValues.put("campaignId", mVar.b());
                    contentValues.put("tags", mVar.g());
                    contentValues.put("isRead", Integer.valueOf(mVar.l()));
                    contentValues.put("expires", Long.valueOf(mVar.d()));
                    contentValues.put("created_at", Long.valueOf(mVar.c()));
                    contentValues.put("messageUser", mVar.h());
                    writableDatabase.insertWithOnConflict(Table.INBOX_MESSAGES.getName(), null, contentValues, 5);
                }
                aVar = this.f2476b;
            } catch (SQLiteException unused) {
                C().r("Error adding data to table " + Table.INBOX_MESSAGES.getName());
                aVar = this.f2476b;
            }
            aVar.close();
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
    }

    synchronized void s() {
        r(Table.PUSH_NOTIFICATIONS, 0L);
    }

    synchronized void t(String str, Table table) {
        a aVar;
        String name = table.getName();
        try {
            try {
                this.f2476b.getWritableDatabase().delete(name, "_id <= " + str, null);
                aVar = this.f2476b;
            } catch (SQLiteException unused) {
                C().r("Error removing sent data from table " + name + " Recreating DB");
                v();
                aVar = this.f2476b;
            }
            aVar.close();
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
    }

    synchronized void u(Table table) {
        r(table, 432000000L);
    }

    public synchronized boolean w(String str, String str2) {
        if (str == null || str2 == null) {
            return false;
        }
        String name = Table.INBOX_MESSAGES.getName();
        try {
            try {
                this.f2476b.getWritableDatabase().delete(name, "_id = ? AND messageUser = ?", new String[]{str, str2});
                this.f2476b.close();
                return true;
            } catch (SQLiteException e2) {
                C().u("Error removing stale records from " + name, e2);
                this.f2476b.close();
                return false;
            }
        } catch (Throwable th) {
            this.f2476b.close();
            throw th;
        }
    }

    public synchronized boolean x(String str) {
        return str.equals(z(str));
    }

    /* JADX WARN: Code duplicated, block: B:39:0x009b A[Catch: all -> 0x009f, TryCatch #6 {, blocks: (B:3:0x0001, B:14:0x004b, B:16:0x0052, B:30:0x0086, B:25:0x0079, B:27:0x0080, B:37:0x0094, B:39:0x009b, B:40:0x009e), top: B:53:0x0001 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r10v2 */
    /* JADX WARN: Type inference failed for: r13v0, types: [int] */
    synchronized JSONObject y(Table table, int i2) {
        Cursor cursorQuery;
        String string;
        String name = table.getName();
        JSONArray jSONArray = new JSONArray();
        ?? r10 = 0;
        try {
            try {
                cursorQuery = this.f2476b.getReadableDatabase().query(name, null, null, null, null, null, "created_at ASC", String.valueOf((int) i2));
                string = null;
                while (cursorQuery.moveToNext()) {
                    try {
                        if (cursorQuery.isLast()) {
                            string = cursorQuery.getString(cursorQuery.getColumnIndex("_id"));
                        }
                        try {
                            jSONArray.put(new JSONObject(cursorQuery.getString(cursorQuery.getColumnIndex(Labels.Device.DATA))));
                        } catch (JSONException unused) {
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        C().u("Could not fetch records out of database " + name + ".", e);
                        this.f2476b.close();
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        string = null;
                    }
                }
                this.f2476b.close();
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
            } catch (Throwable th) {
                th = th;
                r10 = i2;
                this.f2476b.close();
                if (r10 != 0) {
                    r10.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            this.f2476b.close();
            if (r10 != 0) {
                r10.close();
            }
            throw th;
        }
        if (string != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(string, jSONArray);
                return jSONObject;
            } catch (JSONException unused2) {
            }
        }
        return null;
    }

    private DBAdapter(Context context, String str) {
        this.c = true;
        this.f2476b = new a(context, str);
    }
}

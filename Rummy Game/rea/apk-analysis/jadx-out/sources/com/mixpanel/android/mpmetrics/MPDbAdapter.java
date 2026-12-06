package com.mixpanel.android.mpmetrics;

import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;
import in.juspay.hypersdk.core.Labels;
import java.io.File;
import java.io.FilenameFilter;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class MPDbAdapter {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Map<Context, MPDbAdapter> f5037b = new HashMap();
    private static final String c = "CREATE TABLE " + Table.EVENTS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + Labels.Device.DATA + " STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";
    private static final String d = "CREATE TABLE " + Table.PEOPLE.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + Labels.Device.DATA + " STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f5038e = "CREATE TABLE " + Table.GROUPS.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + Labels.Device.DATA + " STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";
    private static final String f = "CREATE TABLE " + Table.ANONYMOUS_PEOPLE.getName() + " (_id INTEGER PRIMARY KEY AUTOINCREMENT, " + Labels.Device.DATA + " STRING NOT NULL, created_at INTEGER NOT NULL, automatic_data INTEGER DEFAULT 0, token STRING NOT NULL DEFAULT '')";
    private static final String g;
    private static final String h;
    private static final String i;
    private static final String j;
    private final a a;

    public enum Table {
        EVENTS("events"),
        PEOPLE("people"),
        ANONYMOUS_PEOPLE("anonymous_people"),
        GROUPS("groups");

        private final String mTableName;

        Table(String str) {
            this.mTableName = str;
        }

        public String getName() {
            return this.mTableName;
        }
    }

    private static class a extends SQLiteOpenHelper {
        private final File a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final f f5039b;
        private final Context c;

        /* JADX INFO: renamed from: com.mixpanel.android.mpmetrics.MPDbAdapter$a$a, reason: collision with other inner class name */
        class C0294a implements FilenameFilter {
            C0294a() {
            }

            @Override // java.io.FilenameFilter
            public boolean accept(File file, String str) {
                return str.startsWith("com.mixpanel.android.mpmetrics.MixpanelAPI_");
            }
        }

        a(Context context, String str) {
            super(context, str, (SQLiteDatabase.CursorFactory) null, 7);
            this.a = context.getDatabasePath(str);
            this.f5039b = f.l(context);
            this.c = context;
        }

        private void f(SQLiteDatabase sQLiteDatabase) {
            int i;
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.EVENTS.getName() + " ADD COLUMN automatic_data INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.PEOPLE.getName() + " ADD COLUMN automatic_data INTEGER DEFAULT 0");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.EVENTS.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''");
            sQLiteDatabase.execSQL("ALTER TABLE " + Table.PEOPLE.getName() + " ADD COLUMN token STRING NOT NULL DEFAULT ''");
            StringBuilder sb = new StringBuilder();
            sb.append("SELECT * FROM ");
            sb.append(Table.EVENTS.getName());
            Cursor cursorRawQuery = sQLiteDatabase.rawQuery(sb.toString(), null);
            while (cursorRawQuery.moveToNext()) {
                try {
                    String string = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Labels.Device.DATA) >= 0 ? cursorRawQuery.getColumnIndex(Labels.Device.DATA) : 1)).getJSONObject("properties").getString("token");
                    sQLiteDatabase.execSQL("UPDATE " + Table.EVENTS.getName() + " SET token = '" + string + "' WHERE _id = " + cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id") >= 0 ? cursorRawQuery.getColumnIndex("_id") : 0));
                } catch (JSONException unused) {
                    sQLiteDatabase.delete(Table.EVENTS.getName(), "_id = 0", null);
                }
            }
            Cursor cursorRawQuery2 = sQLiteDatabase.rawQuery("SELECT * FROM " + Table.PEOPLE.getName(), null);
            while (cursorRawQuery2.moveToNext()) {
                try {
                    String string2 = new JSONObject(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex(Labels.Device.DATA) >= 0 ? cursorRawQuery2.getColumnIndex(Labels.Device.DATA) : 1)).getString("$token");
                    i = cursorRawQuery2.getInt(cursorRawQuery2.getColumnIndex("_id") >= 0 ? cursorRawQuery2.getColumnIndex("_id") : 0);
                    try {
                        sQLiteDatabase.execSQL("UPDATE " + Table.PEOPLE.getName() + " SET token = '" + string2 + "' WHERE _id = " + i);
                    } catch (JSONException unused2) {
                        sQLiteDatabase.delete(Table.PEOPLE.getName(), "_id = " + i, null);
                    }
                } catch (JSONException unused3) {
                    i = 0;
                }
            }
        }

        private void g(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(MPDbAdapter.f5038e);
            sQLiteDatabase.execSQL(MPDbAdapter.i);
        }

        private void l(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.execSQL(MPDbAdapter.f);
            sQLiteDatabase.execSQL(MPDbAdapter.j);
            File file = new File(this.c.getApplicationInfo().dataDir, "shared_prefs");
            if (file.exists() && file.isDirectory()) {
                for (String str : file.list(new C0294a())) {
                    SharedPreferences sharedPreferences = this.c.getSharedPreferences(str.split("\\.xml")[0], 0);
                    String string = sharedPreferences.getString("waiting_array", null);
                    if (string != null) {
                        try {
                            JSONArray jSONArray = new JSONArray(string);
                            sQLiteDatabase.beginTransaction();
                            for (int i = 0; i < jSONArray.length(); i++) {
                                try {
                                    try {
                                        JSONObject jSONObject = jSONArray.getJSONObject(i);
                                        String string2 = jSONObject.getString("$token");
                                        ContentValues contentValues = new ContentValues();
                                        contentValues.put(Labels.Device.DATA, jSONObject.toString());
                                        contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                                        contentValues.put("automatic_data", Boolean.FALSE);
                                        contentValues.put("token", string2);
                                        sQLiteDatabase.insert(Table.ANONYMOUS_PEOPLE.getName(), null, contentValues);
                                    } catch (JSONException unused) {
                                    }
                                } catch (Throwable th) {
                                    sQLiteDatabase.endTransaction();
                                    throw th;
                                }
                            }
                            sQLiteDatabase.setTransactionSuccessful();
                            sQLiteDatabase.endTransaction();
                        } catch (JSONException unused2) {
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        editorEdit.remove("waiting_array");
                        editorEdit.apply();
                    }
                }
            }
        }

        public boolean b() {
            return !this.a.exists() || Math.max(this.a.getUsableSpace(), (long) this.f5039b.m()) >= this.a.length();
        }

        public void c() {
            close();
            this.a.delete();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            com.mixpanel.android.util.c.i("MixpanelAPI.Database", "Creating a new Mixpanel events DB");
            sQLiteDatabase.execSQL(MPDbAdapter.c);
            sQLiteDatabase.execSQL(MPDbAdapter.d);
            sQLiteDatabase.execSQL(MPDbAdapter.f5038e);
            sQLiteDatabase.execSQL(MPDbAdapter.f);
            sQLiteDatabase.execSQL(MPDbAdapter.g);
            sQLiteDatabase.execSQL(MPDbAdapter.h);
            sQLiteDatabase.execSQL(MPDbAdapter.i);
            sQLiteDatabase.execSQL(MPDbAdapter.j);
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            com.mixpanel.android.util.c.i("MixpanelAPI.Database", "Upgrading app, replacing Mixpanel events DB");
            if (i >= 4 && i2 <= 7) {
                if (i == 4) {
                    f(sQLiteDatabase);
                    g(sQLiteDatabase);
                    l(sQLiteDatabase);
                }
                if (i == 5) {
                    g(sQLiteDatabase);
                    l(sQLiteDatabase);
                }
                if (i == 6) {
                    l(sQLiteDatabase);
                    return;
                }
                return;
            }
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.EVENTS.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.PEOPLE.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.GROUPS.getName());
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + Table.ANONYMOUS_PEOPLE.getName());
            sQLiteDatabase.execSQL(MPDbAdapter.c);
            sQLiteDatabase.execSQL(MPDbAdapter.d);
            sQLiteDatabase.execSQL(MPDbAdapter.f5038e);
            sQLiteDatabase.execSQL(MPDbAdapter.f);
            sQLiteDatabase.execSQL(MPDbAdapter.g);
            sQLiteDatabase.execSQL(MPDbAdapter.h);
            sQLiteDatabase.execSQL(MPDbAdapter.i);
            sQLiteDatabase.execSQL(MPDbAdapter.j);
        }
    }

    static {
        StringBuilder sb = new StringBuilder();
        sb.append("CREATE INDEX IF NOT EXISTS time_idx ON ");
        sb.append(Table.EVENTS.getName());
        sb.append(" (");
        sb.append("created_at");
        sb.append(");");
        g = sb.toString();
        h = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.PEOPLE.getName() + " (created_at);";
        i = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.GROUPS.getName() + " (created_at);";
        j = "CREATE INDEX IF NOT EXISTS time_idx ON " + Table.ANONYMOUS_PEOPLE.getName() + " (created_at);";
    }

    public MPDbAdapter(Context context) {
        this(context, "mixpanel");
    }

    private void l(Table table, String str) {
        String name = table.getName();
        try {
            try {
                this.a.getWritableDatabase().delete(name, "automatic_data = 1 AND token = '" + str + "'", null);
            } catch (SQLiteException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Could not clean automatic Mixpanel records from " + name + ". Re-initializing database.", e2);
                this.a.c();
            }
        } finally {
            this.a.close();
        }
    }

    public static MPDbAdapter s(Context context) {
        MPDbAdapter mPDbAdapter;
        synchronized (f5037b) {
            Context applicationContext = context.getApplicationContext();
            if (f5037b.containsKey(applicationContext)) {
                mPDbAdapter = f5037b.get(applicationContext);
            } else {
                mPDbAdapter = new MPDbAdapter(applicationContext);
                f5037b.put(applicationContext, mPDbAdapter);
            }
        }
        return mPDbAdapter;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0087 A[PHI: r2
  0x0087: PHI (r2v5 android.database.Cursor) = (r2v17 android.database.Cursor), (r2v18 android.database.Cursor) binds: [B:16:0x0085, B:25:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int i(JSONObject jSONObject, String str, Table table, boolean z) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        if (!j()) {
            com.mixpanel.android.util.c.c("MixpanelAPI.Database", "There is not enough space left on the device to store Mixpanel data, so data was discarded");
            return -2;
        }
        String name = table.getName();
        int i2 = -1;
        ?? r2 = 0;
        r2 = 0;
        r2 = 0;
        Cursor cursor2 = null;
        Cursor cursor3 = null;
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(Labels.Device.DATA, jSONObject.toString());
                    contentValues.put("created_at", Long.valueOf(System.currentTimeMillis()));
                    contentValues.put("automatic_data", Boolean.valueOf(z));
                    contentValues.put("token", str);
                    writableDatabase.insert(name, null, contentValues);
                    cursorRawQuery = writableDatabase.rawQuery("SELECT COUNT(*) FROM " + name + " WHERE token='" + str + "'", null);
                    try {
                        cursorRawQuery.moveToFirst();
                        i2 = cursorRawQuery.getInt(0);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (SQLiteException unused) {
                        com.mixpanel.android.util.c.c("MixpanelAPI.Database", "Could not add Mixpanel data to table");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        } else {
                            cursor2 = cursorRawQuery;
                        }
                        this.a.c();
                        r2 = cursor2;
                        cursor = cursor2;
                        if (cursor2 != null) {
                            cursor.close();
                            r2 = cursor;
                        }
                    } catch (OutOfMemoryError unused2) {
                        cursor3 = cursorRawQuery;
                        com.mixpanel.android.util.c.c("MixpanelAPI.Database", "Out of memory when adding Mixpanel data to table");
                        r2 = cursor3;
                        cursor = cursor3;
                        if (cursor3 != null) {
                            cursor.close();
                            r2 = cursor;
                        }
                    }
                } catch (Throwable th) {
                    th = th;
                    r2 = jSONObject;
                    if (r2 != 0) {
                        r2.close();
                    }
                    this.a.close();
                    throw th;
                }
            } catch (SQLiteException unused3) {
                cursorRawQuery = null;
            } catch (OutOfMemoryError unused4) {
            }
            this.a.close();
            return i2;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    protected boolean j() {
        return this.a.b();
    }

    public void k(Table table, String str) {
        String name = table.getName();
        try {
            try {
                this.a.getWritableDatabase().delete(name, "token = '" + str + "'", null);
            } catch (SQLiteException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e2);
                this.a.c();
            }
        } finally {
            this.a.close();
        }
    }

    public synchronized void m(String str) {
        l(Table.EVENTS, str);
        l(Table.PEOPLE, str);
        l(Table.GROUPS, str);
    }

    public void n(long j2, Table table) {
        String name = table.getName();
        try {
            try {
                this.a.getWritableDatabase().delete(name, "created_at <= " + j2, null);
            } catch (SQLiteException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Could not clean timed-out Mixpanel records from " + name + ". Re-initializing database.", e2);
                this.a.c();
            }
        } finally {
            this.a.close();
        }
    }

    public void o(String str, Table table, String str2, boolean z) {
        String name = table.getName();
        try {
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                StringBuffer stringBuffer = new StringBuffer("_id <= " + str + " AND token = '" + str2 + "'");
                if (!z) {
                    stringBuffer.append(" AND automatic_data=0");
                }
                writableDatabase.delete(name, stringBuffer.toString(), null);
            } catch (SQLiteException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Could not clean sent Mixpanel records from " + name + ". Re-initializing database.", e2);
                this.a.c();
            } catch (Exception e3) {
                com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Unknown exception. Could not clean sent Mixpanel records from " + name + ".Re-initializing database.", e3);
                this.a.c();
            }
        } finally {
            this.a.close();
        }
    }

    public void p() {
        this.a.c();
    }

    /* JADX WARN: Code duplicated, block: B:51:0x011d  */
    /* JADX WARN: Code duplicated, block: B:53:0x0122  */
    /* JADX WARN: Code duplicated, block: B:64:0x0141  */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Multi-variable type inference failed */
    public String[] q(Table table, String str, boolean z) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursorRawQuery2;
        Object objValueOf;
        String string;
        String string2;
        String name = table.getName();
        SQLiteDatabase readableDatabase = this.a.getReadableDatabase();
        Cursor cursor = null;
        try {
            StringBuffer stringBuffer = new StringBuffer("SELECT * FROM " + name + " WHERE token = '" + str + "' ");
            StringBuffer stringBuffer2 = new StringBuffer("SELECT COUNT(*) FROM " + name + " WHERE token = '" + str + "' ");
            if (!z) {
                stringBuffer.append("AND automatic_data = 0 ");
                stringBuffer2.append(" AND automatic_data = 0");
            }
            stringBuffer.append("ORDER BY created_at ASC LIMIT 50");
            cursorRawQuery2 = readableDatabase.rawQuery(stringBuffer.toString(), null);
            try {
                cursorRawQuery = readableDatabase.rawQuery(stringBuffer2.toString(), null);
                try {
                    try {
                        cursorRawQuery.moveToFirst();
                        objValueOf = String.valueOf(cursorRawQuery.getInt(0));
                        try {
                            JSONArray jSONArray = new JSONArray();
                            string2 = null;
                            while (cursorRawQuery2.moveToNext()) {
                                if (cursorRawQuery2.isLast()) {
                                    string2 = cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex("_id") >= 0 ? cursorRawQuery2.getColumnIndex("_id") : 0);
                                }
                                try {
                                    jSONArray.put(new JSONObject(cursorRawQuery2.getString(cursorRawQuery2.getColumnIndex(Labels.Device.DATA) >= 0 ? cursorRawQuery2.getColumnIndex(Labels.Device.DATA) : 1)));
                                } catch (JSONException unused) {
                                }
                            }
                            string = jSONArray.length() > 0 ? jSONArray.toString() : null;
                            this.a.close();
                            if (cursorRawQuery2 != null) {
                                cursorRawQuery2.close();
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                        } catch (SQLiteException e2) {
                            e = e2;
                            com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Could not pull records for Mixpanel out of database " + name + ". Waiting to send.", e);
                            this.a.close();
                            if (cursorRawQuery2 != null) {
                                cursorRawQuery2.close();
                            }
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                            }
                            string = null;
                            string2 = null;
                        }
                    } catch (Throwable th) {
                        th = th;
                        cursor = cursorRawQuery2;
                        this.a.close();
                        if (cursor != null) {
                            cursor.close();
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        throw th;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    objValueOf = null;
                }
            } catch (SQLiteException e4) {
                e = e4;
                cursorRawQuery = null;
                objValueOf = cursorRawQuery;
                com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Could not pull records for Mixpanel out of database " + name + ". Waiting to send.", e);
                this.a.close();
                if (cursorRawQuery2 != null) {
                    cursorRawQuery2.close();
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                string = null;
                string2 = null;
                if (string2 != null) {
                }
                return null;
            } catch (Throwable th2) {
                th = th2;
                cursorRawQuery = null;
                cursor = cursorRawQuery2;
                this.a.close();
                if (cursor != null) {
                    cursor.close();
                }
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                throw th;
            }
        } catch (SQLiteException e5) {
            e = e5;
            cursorRawQuery2 = null;
            cursorRawQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursorRawQuery = null;
            this.a.close();
            if (cursor != null) {
                cursor.close();
            }
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
        if (string2 != null || string == null) {
            return null;
        }
        return new String[]{string2, string, objValueOf};
    }

    public File r() {
        return this.a.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    int t(String str, String str2) throws Throwable {
        Cursor cursorRawQuery;
        if (!j()) {
            com.mixpanel.android.util.c.c("MixpanelAPI.Database", "There is not enough space left on the device to store Mixpanel data, so data was discarded");
            return -2;
        }
        int i2 = -1;
        ?? r7 = 0;
        r7 = 0;
        r7 = 0;
        Cursor cursor = null;
        try {
            try {
                try {
                    SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                    cursorRawQuery = writableDatabase.rawQuery(new StringBuffer("SELECT * FROM " + Table.ANONYMOUS_PEOPLE.getName() + " WHERE token = '" + str + "'").toString(), null);
                    try {
                        writableDatabase.beginTransaction();
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                try {
                                    ContentValues contentValues = new ContentValues();
                                    contentValues.put("created_at", Long.valueOf(cursorRawQuery.getLong(cursorRawQuery.getColumnIndex("created_at") >= 0 ? cursorRawQuery.getColumnIndex("created_at") : 2)));
                                    contentValues.put("automatic_data", Integer.valueOf(cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("automatic_data") >= 0 ? cursorRawQuery.getColumnIndex("automatic_data") : 3)));
                                    contentValues.put("token", cursorRawQuery.getString(cursorRawQuery.getColumnIndex("token") >= 0 ? cursorRawQuery.getColumnIndex("token") : 4));
                                    JSONObject jSONObject = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Labels.Device.DATA) >= 0 ? cursorRawQuery.getColumnIndex(Labels.Device.DATA) : 1));
                                    jSONObject.put("$distinct_id", str2);
                                    contentValues.put(Labels.Device.DATA, jSONObject.toString());
                                    writableDatabase.insert(Table.PEOPLE.getName(), null, contentValues);
                                    int i3 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id") >= 0 ? cursorRawQuery.getColumnIndex("_id") : 0);
                                    writableDatabase.delete(Table.ANONYMOUS_PEOPLE.getName(), "_id = " + i3, null);
                                    i2++;
                                } catch (JSONException unused) {
                                }
                            } catch (Throwable th) {
                                writableDatabase.endTransaction();
                                throw th;
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                    } catch (SQLiteException e2) {
                        e = e2;
                        com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Could not push anonymous updates records from " + Table.ANONYMOUS_PEOPLE.getName() + ". Re-initializing database.", e);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        } else {
                            cursor = cursorRawQuery;
                        }
                        this.a.c();
                        r7 = cursor;
                        if (cursor != null) {
                            cursor.close();
                            r7 = cursor;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (r7 != 0) {
                        r7.close();
                    }
                    this.a.close();
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursorRawQuery = null;
            }
            this.a.close();
            return i2;
        } catch (Throwable th3) {
            th = th3;
            r7 = str;
        }
    }

    int u(Map<String, String> map, String str) throws Throwable {
        Cursor cursorRawQuery;
        if (!j()) {
            com.mixpanel.android.util.c.c("MixpanelAPI.Database", "There is not enough space left on the device to store Mixpanel data, so data was discarded");
            return -2;
        }
        int i2 = 0;
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase writableDatabase = this.a.getWritableDatabase();
                cursorRawQuery = writableDatabase.rawQuery(new StringBuffer("SELECT * FROM " + Table.EVENTS.getName() + " WHERE token = '" + str + "'").toString(), null);
                try {
                    try {
                        writableDatabase.beginTransaction();
                        int i3 = 0;
                        while (cursorRawQuery.moveToNext()) {
                            try {
                                try {
                                    try {
                                        ContentValues contentValues = new ContentValues();
                                        JSONObject jSONObject = new JSONObject(cursorRawQuery.getString(cursorRawQuery.getColumnIndex(Labels.Device.DATA) >= 0 ? cursorRawQuery.getColumnIndex(Labels.Device.DATA) : 1));
                                        JSONObject jSONObject2 = jSONObject.getJSONObject("properties");
                                        for (Map.Entry<String, String> entry : map.entrySet()) {
                                            jSONObject2.put(entry.getKey(), entry.getValue());
                                        }
                                        jSONObject.put("properties", jSONObject2);
                                        contentValues.put(Labels.Device.DATA, jSONObject.toString());
                                        int i4 = cursorRawQuery.getInt(cursorRawQuery.getColumnIndex("_id") >= 0 ? cursorRawQuery.getColumnIndex("_id") : 0);
                                        writableDatabase.update(Table.EVENTS.getName(), contentValues, "_id = " + i4, null);
                                        i3++;
                                    } catch (JSONException unused) {
                                    }
                                } catch (Throwable th) {
                                    writableDatabase.endTransaction();
                                    throw th;
                                }
                            } catch (SQLiteException e2) {
                                e = e2;
                                i2 = i3;
                                com.mixpanel.android.util.c.d("MixpanelAPI.Database", "Could not re-write events history. Re-initializing database.", e);
                                if (cursorRawQuery != null) {
                                    cursorRawQuery.close();
                                } else {
                                    cursor = cursorRawQuery;
                                }
                                this.a.c();
                                if (cursor != null) {
                                    cursor.close();
                                }
                                this.a.close();
                                return i2;
                            }
                        }
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        this.a.close();
                        return i3;
                    } catch (SQLiteException e3) {
                        e = e3;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    cursor = cursorRawQuery;
                    if (cursor != null) {
                        cursor.close();
                    }
                    this.a.close();
                    throw th;
                }
            } catch (Throwable th3) {
                th = th3;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorRawQuery = null;
        }
    }

    public MPDbAdapter(Context context, String str) {
        this.a = new a(context, str);
    }
}

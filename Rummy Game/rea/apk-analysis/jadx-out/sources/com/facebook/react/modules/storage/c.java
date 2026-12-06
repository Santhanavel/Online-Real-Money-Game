package com.facebook.react.modules.storage;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteOpenHelper;

/* JADX INFO: compiled from: ReactDatabaseSupplier.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends SQLiteOpenHelper {
    private static c d;
    private Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SQLiteDatabase f3108b;
    private long c;

    private c(Context context) {
        super(context, "RKStorage", (SQLiteDatabase.CursorFactory) null, 1);
        this.c = 6291456L;
        this.a = context;
    }

    private synchronized void c() {
        if (this.f3108b != null && this.f3108b.isOpen()) {
            this.f3108b.close();
            this.f3108b = null;
        }
    }

    private synchronized boolean f() {
        c();
        return this.a.deleteDatabase("RKStorage");
    }

    public static c m(Context context) {
        if (d == null) {
            d = new c(context.getApplicationContext());
        }
        return d;
    }

    synchronized void a() {
        l().delete("catalystLocalStorage", null, null);
    }

    public synchronized void b() throws RuntimeException {
        try {
            a();
            c();
            p1.b.d.d.a.b("ReactNative", "Cleaned RKStorage");
        } catch (Exception unused) {
            if (!f()) {
                throw new RuntimeException("Clearing and deleting database RKStorage failed");
            }
            p1.b.d.d.a.b("ReactNative", "Deleted Local Database RKStorage");
        }
    }

    synchronized boolean g() {
        if (this.f3108b != null && this.f3108b.isOpen()) {
            return true;
        }
        SQLiteException e2 = null;
        for (int i = 0; i < 2; i++) {
            if (i > 0) {
                try {
                    f();
                } catch (SQLiteException e3) {
                    e2 = e3;
                    try {
                        Thread.sleep(30L);
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                    }
                }
            }
            this.f3108b = getWritableDatabase();
        }
        if (this.f3108b == null) {
            throw e2;
        }
        this.f3108b.setMaximumSize(this.c);
        return true;
    }

    public synchronized SQLiteDatabase l() {
        g();
        return this.f3108b;
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE catalystLocalStorage (key TEXT PRIMARY KEY, value TEXT NOT NULL)");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
        if (i != i2) {
            f();
            onCreate(sQLiteDatabase);
        }
    }
}

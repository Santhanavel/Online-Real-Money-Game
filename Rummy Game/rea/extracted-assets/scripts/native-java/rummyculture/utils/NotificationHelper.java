package com.gameskraft.rummyculture.utils;

import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.sqlite.SQLiteStatement;
import android.os.Bundle;
import android.util.Log;
import java.util.Arrays;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: loaded from: classes2.dex */
public class NotificationHelper {
    private static String DATABASE_NAME = "customnotifs.db";
    private static int DATABASE_VERSION = 1;
    private static String TABLE_PT = "customnotifs";
    private static String TABLE_PT_COLUMN_ID = "id";
    private static String TABLE_PT_COLUMN_PTID = "pt_id";
    private static NotificationHelper notificationHelper;
    private DBHelper dbHelper;
    private long EXECUTOR_THREAD_ID = 0;
    private ExecutorService es = Executors.newFixedThreadPool(1);

    private class DBHelper extends SQLiteOpenHelper {
        DBHelper(Context context) {
            super(context, NotificationHelper.DATABASE_NAME, (SQLiteDatabase.CursorFactory) null, NotificationHelper.DATABASE_VERSION);
        }

        boolean isNotificationPresentInDB(String str) {
            SQLiteDatabase readableDatabase = getReadableDatabase();
            Cursor cursorQuery = readableDatabase.query(NotificationHelper.TABLE_PT, null, NotificationHelper.TABLE_PT_COLUMN_PTID + " =?", new String[]{str}, null, null, null);
            cursorQuery.moveToFirst();
            while (!cursorQuery.isAfterLast()) {
                if (cursorQuery.getLong(cursorQuery.getColumnIndex(NotificationHelper.TABLE_PT_COLUMN_ID)) != 0 && cursorQuery.getString(cursorQuery.getColumnIndex(NotificationHelper.TABLE_PT_COLUMN_PTID)).equalsIgnoreCase(str)) {
                    cursorQuery.close();
                    readableDatabase.close();
                    return true;
                }
                cursorQuery.moveToNext();
            }
            cursorQuery.close();
            readableDatabase.close();
            return false;
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onCreate(SQLiteDatabase sQLiteDatabase) {
            sQLiteDatabase.compileStatement("CREATE TABLE " + NotificationHelper.TABLE_PT + " (" + NotificationHelper.TABLE_PT_COLUMN_ID + " INTEGER PRIMARY KEY AUTOINCREMENT , " + NotificationHelper.TABLE_PT_COLUMN_PTID + " TEXT );").execute();
        }

        @Override // android.database.sqlite.SQLiteOpenHelper
        public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i, int i2) {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + NotificationHelper.TABLE_PT);
            onCreate(sQLiteDatabase);
        }

        public void savePT(String str) {
            SQLiteDatabase writableDatabase = getWritableDatabase();
            String str2 = "INSERT INTO " + NotificationHelper.TABLE_PT + " ( " + NotificationHelper.TABLE_PT_COLUMN_PTID + " ) VALUES ( ? )";
            try {
                try {
                    writableDatabase.beginTransactionNonExclusive();
                    SQLiteStatement sQLiteStatementCompileStatement = writableDatabase.compileStatement(str2);
                    sQLiteStatementCompileStatement.bindString(1, str);
                    sQLiteStatementCompileStatement.execute();
                    sQLiteStatementCompileStatement.clearBindings();
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Exception e2) {
                    Log.e("DBHelper", Arrays.toString(e2.getStackTrace()));
                }
            } finally {
                writableDatabase.close();
            }
        }
    }

    private NotificationHelper(Context context) {
        this.dbHelper = new DBHelper(context);
    }

    public static NotificationHelper getInstance(Context context) {
        if (notificationHelper == null) {
            notificationHelper = new NotificationHelper(context);
        }
        return notificationHelper;
    }

    public boolean isNotificationPresent(Bundle bundle) {
        String string = bundle.getString("wzrk_pid");
        if (string == null || string.isEmpty()) {
            return false;
        }
        return this.dbHelper.isNotificationPresentInDB(string);
    }

    public void postAsyncSafely(final String str, final Runnable runnable) {
        try {
            if (Thread.currentThread().getId() == this.EXECUTOR_THREAD_ID) {
                runnable.run();
            } else {
                this.es.submit(new Runnable() { // from class: com.gameskraft.rummyculture.utils.NotificationHelper.1
                    @Override // java.lang.Runnable
                    public void run() {
                        NotificationHelper.this.EXECUTOR_THREAD_ID = Thread.currentThread().getId();
                        try {
                            runnable.run();
                        } catch (Throwable unused) {
                            Log.e("NotificationHelper", "Executor service: Failed to complete the scheduled task" + str);
                        }
                    }
                });
            }
        } catch (Throwable unused) {
            Log.e("NotificationHelper", "Failed to submit task to the executor service");
        }
    }

    public void saveNotification(Bundle bundle) {
        String string = bundle.getString("wzrk_pid");
        if (string == null || string.isEmpty()) {
            return;
        }
        this.dbHelper.savePT(string);
    }
}

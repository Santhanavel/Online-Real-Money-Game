package com.xiaomi.push;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class di {

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ae f296a = new ae(true);
    private static volatile int a = -1;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static long f295a = System.currentTimeMillis();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static final Object f298a = new Object();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static List<a> f300a = Collections.synchronizedList(new ArrayList());

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static String f299a = "";

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static com.xiaomi.push.providers.a f297a = null;

    static class a {
        public int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public long f301a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f5420b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public long f303b;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public String f304b;

        public a(String str, long j, int i, int i2, String str2, long j2) {
            this.f302a = "";
            this.f301a = 0L;
            this.a = -1;
            this.f5420b = -1;
            this.f304b = "";
            this.f303b = 0L;
            this.f302a = str;
            this.f301a = j;
            this.a = i;
            this.f5420b = i2;
            this.f304b = str2;
            this.f303b = j2;
        }

        public boolean a(a aVar) {
            return TextUtils.equals(aVar.f302a, this.f302a) && TextUtils.equals(aVar.f304b, this.f304b) && aVar.a == this.a && aVar.f5420b == this.f5420b && Math.abs(aVar.f301a - this.f301a) <= 5000;
        }
    }

    public static int a(Context context) {
        if (a == -1) {
            a = b(context);
        }
        return a;
    }

    public static int a(String str) {
        try {
            return str.getBytes("UTF-8").length;
        } catch (UnsupportedEncodingException unused) {
            return str.getBytes().length;
        }
    }

    private static long a(int i, long j, boolean z, long j2, boolean z2) {
        if (z && z2) {
            long j3 = f295a;
            f295a = j2;
            if (j2 - j3 > 30000 && j > 1024) {
                return j * 2;
            }
        }
        return (j * ((long) (i == 0 ? 13 : 11))) / 10;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static com.xiaomi.push.providers.a m285a(Context context) {
        com.xiaomi.push.providers.a aVar = f297a;
        if (aVar != null) {
            return aVar;
        }
        com.xiaomi.push.providers.a aVar2 = new com.xiaomi.push.providers.a(context);
        f297a = aVar2;
        return aVar2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private static synchronized String m286a(Context context) {
        if (TextUtils.isEmpty(f299a)) {
            return "";
        }
        return f299a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static void m288a(Context context) {
        a = b(context);
    }

    private static void a(Context context, String str, long j, boolean z, long j2) {
        int iA;
        boolean zIsEmpty;
        if (context == null || TextUtils.isEmpty(str) || !"com.xiaomi.xmsf".equals(context.getPackageName()) || "com.xiaomi.xmsf".equals(str) || -1 == (iA = a(context))) {
            return;
        }
        synchronized (f298a) {
            zIsEmpty = f300a.isEmpty();
            a(new a(str, j2, iA, z ? 1 : 0, iA == 0 ? m286a(context) : "", j));
        }
        if (zIsEmpty) {
            f296a.a(new dj(context), 5000L);
        }
    }

    public static void a(Context context, String str, long j, boolean z, boolean z2, long j2) {
        a(context, str, a(a(context), j, z, j2, z2), z, j2);
    }

    private static void a(a aVar) {
        for (a aVar2 : f300a) {
            if (aVar2.a(aVar)) {
                aVar2.f303b += aVar.f303b;
                return;
            }
        }
        f300a.add(aVar);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static synchronized void m289a(String str) {
        if (!l.m443c() && !TextUtils.isEmpty(str)) {
            f299a = str;
        }
    }

    private static int b(Context context) {
        NetworkInfo activeNetworkInfo;
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return -1;
            }
            return activeNetworkInfo.getType();
        } catch (Exception unused) {
            return -1;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Context context, List<a> list) {
        try {
            synchronized (com.xiaomi.push.providers.a.f635a) {
                SQLiteDatabase writableDatabase = m285a(context).getWritableDatabase();
                writableDatabase.beginTransaction();
                try {
                    for (a aVar : list) {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("package_name", aVar.f302a);
                        contentValues.put("message_ts", Long.valueOf(aVar.f301a));
                        contentValues.put("network_type", Integer.valueOf(aVar.a));
                        contentValues.put("bytes", Long.valueOf(aVar.f303b));
                        contentValues.put("rcv", Integer.valueOf(aVar.f5420b));
                        contentValues.put("imsi", aVar.f304b);
                        writableDatabase.insert("traffic", null, contentValues);
                    }
                    writableDatabase.setTransactionSuccessful();
                    writableDatabase.endTransaction();
                } catch (Throwable th) {
                    writableDatabase.endTransaction();
                    throw th;
                }
            }
        } catch (Throwable th2) {
            com.xiaomi.channel.commonutils.logger.b.a(th2);
        }
    }
}

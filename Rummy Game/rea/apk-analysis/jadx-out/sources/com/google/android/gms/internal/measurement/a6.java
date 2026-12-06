package com.google.android.gms.internal.measurement;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.net.Uri;
import android.os.StrictMode;
import android.util.Log;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class a6 implements f6 {
    private static final Map g = new u.b.a();
    public static final String[] h = {"key", "value"};
    private final ContentResolver a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Uri f3656b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private volatile Map f3657e;
    private final ContentObserver c = new z5(this, null);
    private final Object d = new Object();
    private final List f = new ArrayList();

    private a6(ContentResolver contentResolver, Uri uri) {
        if (contentResolver == null || uri == null) {
            throw null;
        }
        this.a = contentResolver;
        this.f3656b = uri;
        contentResolver.registerContentObserver(uri, false, this.c);
    }

    public static a6 a(ContentResolver contentResolver, Uri uri) {
        a6 a6Var;
        synchronized (a6.class) {
            a6Var = (a6) g.get(uri);
            if (a6Var == null) {
                try {
                    a6 a6Var2 = new a6(contentResolver, uri);
                    try {
                        g.put(uri, a6Var2);
                    } catch (SecurityException unused) {
                    }
                    a6Var = a6Var2;
                } catch (SecurityException unused2) {
                }
            }
        }
        return a6Var;
    }

    static synchronized void e() {
        for (a6 a6Var : g.values()) {
            a6Var.a.unregisterContentObserver(a6Var.c);
        }
        g.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v7, types: [android.os.StrictMode$ThreadPolicy] */
    /* JADX WARN: Type inference failed for: r0v8 */
    /* JADX WARN: Type inference failed for: r0v9 */
    public final Map b() {
        ?? r0;
        Map map;
        Map map2 = this.f3657e;
        ?? r1 = map2;
        if (map2 == null) {
            synchronized (this.d) {
                Map map3 = this.f3657e;
                r0 = map3;
                if (map3 == null) {
                    ?? AllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                    try {
                        try {
                            map = (Map) d6.a(new e6() { // from class: com.google.android.gms.internal.measurement.y5
                                @Override // com.google.android.gms.internal.measurement.e6
                                public final Object zza() {
                                    return this.a.c();
                                }
                            });
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        } catch (Throwable th) {
                            StrictMode.setThreadPolicy(AllowThreadDiskReads);
                            throw th;
                        }
                    } catch (SQLiteException | IllegalStateException | SecurityException unused) {
                        Log.e("ConfigurationContentLoader", "PhenotypeFlag unable to load ContentProvider, using default values");
                        StrictMode.setThreadPolicy(AllowThreadDiskReads);
                        map = null;
                    }
                    this.f3657e = map;
                    AllowThreadDiskReads = map;
                    r0 = AllowThreadDiskReads;
                }
            }
            r1 = r0;
        }
        return r1 != 0 ? r1 : Collections.emptyMap();
    }

    final /* synthetic */ Map c() {
        Cursor cursorQuery = this.a.query(this.f3656b, h, null, null, null);
        if (cursorQuery == null) {
            return Collections.emptyMap();
        }
        try {
            int count = cursorQuery.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            Map aVar = count <= 256 ? new u.b.a(count) : new HashMap(count, 1.0f);
            while (cursorQuery.moveToNext()) {
                aVar.put(cursorQuery.getString(0), cursorQuery.getString(1));
            }
            return aVar;
        } finally {
            cursorQuery.close();
        }
    }

    @Override // com.google.android.gms.internal.measurement.f6
    public final /* bridge */ /* synthetic */ Object d(String str) {
        return (String) b().get(str);
    }

    public final void f() {
        synchronized (this.d) {
            this.f3657e = null;
            u6.d();
        }
        synchronized (this) {
            Iterator it = this.f.iterator();
            while (it.hasNext()) {
                ((b6) it.next()).zza();
            }
        }
    }
}

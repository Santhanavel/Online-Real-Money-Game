package com.google.android.gms.measurement.internal;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.react.modules.appstate.AppStateModule;
import com.google.android.gms.internal.measurement.he;
import com.google.android.gms.internal.measurement.mc;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class m extends ha {
    private static final String[] f = {"last_bundled_timestamp", "ALTER TABLE events ADD COLUMN last_bundled_timestamp INTEGER;", "last_bundled_day", "ALTER TABLE events ADD COLUMN last_bundled_day INTEGER;", "last_sampled_complex_event_id", "ALTER TABLE events ADD COLUMN last_sampled_complex_event_id INTEGER;", "last_sampling_rate", "ALTER TABLE events ADD COLUMN last_sampling_rate INTEGER;", "last_exempt_from_sampling", "ALTER TABLE events ADD COLUMN last_exempt_from_sampling INTEGER;", "current_session_count", "ALTER TABLE events ADD COLUMN current_session_count INTEGER;"};
    private static final String[] g = {"origin", "ALTER TABLE user_attributes ADD COLUMN origin TEXT;"};
    private static final String[] h = {Constants.EXTRA_KEY_APP_VERSION, "ALTER TABLE apps ADD COLUMN app_version TEXT;", "app_store", "ALTER TABLE apps ADD COLUMN app_store TEXT;", "gmp_version", "ALTER TABLE apps ADD COLUMN gmp_version INTEGER;", "dev_cert_hash", "ALTER TABLE apps ADD COLUMN dev_cert_hash INTEGER;", "measurement_enabled", "ALTER TABLE apps ADD COLUMN measurement_enabled INTEGER;", "last_bundle_start_timestamp", "ALTER TABLE apps ADD COLUMN last_bundle_start_timestamp INTEGER;", "day", "ALTER TABLE apps ADD COLUMN day INTEGER;", "daily_public_events_count", "ALTER TABLE apps ADD COLUMN daily_public_events_count INTEGER;", "daily_events_count", "ALTER TABLE apps ADD COLUMN daily_events_count INTEGER;", "daily_conversions_count", "ALTER TABLE apps ADD COLUMN daily_conversions_count INTEGER;", "remote_config", "ALTER TABLE apps ADD COLUMN remote_config BLOB;", "config_fetched_time", "ALTER TABLE apps ADD COLUMN config_fetched_time INTEGER;", "failed_config_fetch_time", "ALTER TABLE apps ADD COLUMN failed_config_fetch_time INTEGER;", "app_version_int", "ALTER TABLE apps ADD COLUMN app_version_int INTEGER;", "firebase_instance_id", "ALTER TABLE apps ADD COLUMN firebase_instance_id TEXT;", "daily_error_events_count", "ALTER TABLE apps ADD COLUMN daily_error_events_count INTEGER;", "daily_realtime_events_count", "ALTER TABLE apps ADD COLUMN daily_realtime_events_count INTEGER;", "health_monitor_sample", "ALTER TABLE apps ADD COLUMN health_monitor_sample TEXT;", "android_id", "ALTER TABLE apps ADD COLUMN android_id INTEGER;", "adid_reporting_enabled", "ALTER TABLE apps ADD COLUMN adid_reporting_enabled INTEGER;", "ssaid_reporting_enabled", "ALTER TABLE apps ADD COLUMN ssaid_reporting_enabled INTEGER;", "admob_app_id", "ALTER TABLE apps ADD COLUMN admob_app_id TEXT;", "linked_admob_app_id", "ALTER TABLE apps ADD COLUMN linked_admob_app_id TEXT;", "dynamite_version", "ALTER TABLE apps ADD COLUMN dynamite_version INTEGER;", "safelisted_events", "ALTER TABLE apps ADD COLUMN safelisted_events TEXT;", "ga_app_id", "ALTER TABLE apps ADD COLUMN ga_app_id TEXT;", "config_last_modified_time", "ALTER TABLE apps ADD COLUMN config_last_modified_time TEXT;", "e_tag", "ALTER TABLE apps ADD COLUMN e_tag TEXT;", "session_stitching_token", "ALTER TABLE apps ADD COLUMN session_stitching_token TEXT;"};
    private static final String[] i = {"realtime", "ALTER TABLE raw_events ADD COLUMN realtime INTEGER;"};
    private static final String[] j = {"has_realtime", "ALTER TABLE queue ADD COLUMN has_realtime INTEGER;", "retry_count", "ALTER TABLE queue ADD COLUMN retry_count INTEGER;"};
    private static final String[] k = {"session_scoped", "ALTER TABLE event_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] l = {"session_scoped", "ALTER TABLE property_filters ADD COLUMN session_scoped BOOLEAN;"};
    private static final String[] m = {"previous_install_count", "ALTER TABLE app2 ADD COLUMN previous_install_count INTEGER;"};
    private final l d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final da f3942e;

    m(ua uaVar) {
        super(uaVar);
        this.f3942e = new da(this.a.c());
        this.a.z();
        this.d = new l(this, this.a.f(), "google_app_measurement.db");
    }

    static final void H(ContentValues contentValues, String str, Object obj) {
        com.google.android.gms.common.internal.r.g("value");
        com.google.android.gms.common.internal.r.k(obj);
        if (obj instanceof String) {
            contentValues.put("value", (String) obj);
        } else if (obj instanceof Long) {
            contentValues.put("value", (Long) obj);
        } else {
            if (!(obj instanceof Double)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            contentValues.put("value", (Double) obj);
        }
    }

    private final long I(String str, String[] strArr) {
        Cursor cursor = null;
        try {
            try {
                Cursor cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    throw new SQLiteException("Database returned empty set");
                }
                long j2 = cursorRawQuery.getLong(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j2;
            } catch (SQLiteException e2) {
                this.a.b().r().c("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    private final long K(String str, String[] strArr, long j2) {
        Cursor cursorRawQuery = null;
        try {
            try {
                cursorRawQuery = P().rawQuery(str, strArr);
                if (!cursorRawQuery.moveToFirst()) {
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return j2;
                }
                long j3 = cursorRawQuery.getLong(0);
                if (cursorRawQuery != null) {
                    cursorRawQuery.close();
                }
                return j3;
            } catch (SQLiteException e2) {
                this.a.b().r().c("Database error", str, e2);
                throw e2;
            }
        } catch (Throwable th) {
            if (cursorRawQuery != null) {
                cursorRawQuery.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x0231: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:106:0x0231 */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v9 */
    public final void G(String str, long j2, long j3, ra raVar) throws Throwable {
        ?? IsEmpty;
        Cursor cursor;
        Cursor cursorRawQuery;
        String string;
        String str2;
        String[] strArr;
        com.google.android.gms.common.internal.r.k(raVar);
        h();
        i();
        Cursor cursor2 = null;
        string = null;
        string = null;
        String string2 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                IsEmpty = TextUtils.isEmpty(null);
                try {
                    if (IsEmpty != 0) {
                        cursorRawQuery = sQLiteDatabaseP.rawQuery("select app_id, metadata_fingerprint from raw_events where " + (j3 != -1 ? "rowid <= ? and " : "") + "app_id in (select app_id from apps where config_fetched_time >= ?) order by rowid limit 1;", j3 != -1 ? new String[]{String.valueOf(j3), String.valueOf(j2)} : new String[]{String.valueOf(j2)});
                        if (!cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                return;
                            }
                            return;
                        } else {
                            string2 = cursorRawQuery.getString(0);
                            string = cursorRawQuery.getString(1);
                            cursorRawQuery.close();
                        }
                    } else {
                        cursorRawQuery = sQLiteDatabaseP.rawQuery("select metadata_fingerprint from raw_events where app_id = ?" + (j3 != -1 ? " and rowid <= ?" : "") + " order by rowid limit 1;", j3 != -1 ? new String[]{null, String.valueOf(j3)} : new String[]{null});
                        if (!cursorRawQuery.moveToFirst()) {
                            if (cursorRawQuery != null) {
                                cursorRawQuery.close();
                                return;
                            }
                            return;
                        }
                        string = cursorRawQuery.getString(0);
                        cursorRawQuery.close();
                    }
                    Cursor cursor3 = cursorRawQuery;
                    String str3 = string;
                    try {
                        Cursor cursorQuery = sQLiteDatabaseP.query("raw_events_metadata", new String[]{"metadata"}, "app_id = ? and metadata_fingerprint = ?", new String[]{string2, str3}, null, null, "rowid", "2");
                        try {
                            if (!cursorQuery.moveToFirst()) {
                                this.a.b().r().b("Raw event metadata record is missing. appId", f4.z(string2));
                                if (cursorQuery != null) {
                                    cursorQuery.close();
                                    return;
                                }
                                return;
                            }
                            try {
                                byte[] blob = cursorQuery.getBlob(0);
                                try {
                                    com.google.android.gms.internal.measurement.x4 x4VarN1 = com.google.android.gms.internal.measurement.y4.N1();
                                    wa.C(x4VarN1, blob);
                                    com.google.android.gms.internal.measurement.y4 y4Var = (com.google.android.gms.internal.measurement.y4) x4VarN1.n();
                                    if (cursorQuery.moveToNext()) {
                                        this.a.b().w().b("Get multiple raw event metadata records, expected one. appId", f4.z(string2));
                                    }
                                    cursorQuery.close();
                                    com.google.android.gms.common.internal.r.k(y4Var);
                                    raVar.a = y4Var;
                                    if (j3 != -1) {
                                        str2 = "app_id = ? and metadata_fingerprint = ? and rowid <= ?";
                                        strArr = new String[]{string2, str3, String.valueOf(j3)};
                                    } else {
                                        str2 = "app_id = ? and metadata_fingerprint = ?";
                                        strArr = new String[]{string2, str3};
                                    }
                                    Cursor cursorQuery2 = sQLiteDatabaseP.query("raw_events", new String[]{"rowid", "name", PaymentConstants.TIMESTAMP, Labels.Device.DATA}, str2, strArr, null, null, "rowid", null);
                                    if (!cursorQuery2.moveToFirst()) {
                                        this.a.b().w().b("Raw event data disappeared while in transaction. appId", f4.z(string2));
                                        if (cursorQuery2 != null) {
                                            cursorQuery2.close();
                                            return;
                                        }
                                        return;
                                    }
                                    do {
                                        long j4 = cursorQuery2.getLong(0);
                                        byte[] blob2 = cursorQuery2.getBlob(3);
                                        try {
                                            com.google.android.gms.internal.measurement.m4 m4VarB = com.google.android.gms.internal.measurement.n4.B();
                                            wa.C(m4VarB, blob2);
                                            com.google.android.gms.internal.measurement.m4 m4Var = m4VarB;
                                            m4Var.z(cursorQuery2.getString(1));
                                            m4Var.D(cursorQuery2.getLong(2));
                                            if (!raVar.a(j4, (com.google.android.gms.internal.measurement.n4) m4Var.n())) {
                                                if (cursorQuery2 != null) {
                                                    cursorQuery2.close();
                                                    return;
                                                }
                                                return;
                                            }
                                        } catch (IOException e2) {
                                            this.a.b().r().c("Data loss. Failed to merge raw event. appId", f4.z(string2), e2);
                                        }
                                    } while (cursorQuery2.moveToNext());
                                    if (cursorQuery2 != null) {
                                        cursorQuery2.close();
                                    }
                                } catch (IOException e3) {
                                    this.a.b().r().c("Data loss. Failed to merge raw event metadata. appId", f4.z(string2), e3);
                                    if (cursorQuery != null) {
                                        cursorQuery.close();
                                    }
                                }
                            } catch (SQLiteException e4) {
                                e = e4;
                                IsEmpty = cursorQuery;
                                this.a.b().r().c("Data loss. Error selecting raw event. appId", f4.z(string2), e);
                                if (IsEmpty != 0) {
                                    IsEmpty.close();
                                }
                            } catch (Throwable th) {
                                th = th;
                                cursor2 = cursorQuery;
                                if (cursor2 != null) {
                                    cursor2.close();
                                }
                                throw th;
                            }
                        } catch (SQLiteException e5) {
                            e = e5;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (SQLiteException e6) {
                        e = e6;
                        IsEmpty = cursor3;
                    } catch (Throwable th3) {
                        th = th3;
                        cursor2 = cursor3;
                    }
                } catch (SQLiteException e7) {
                    e = e7;
                }
            } catch (Throwable th4) {
                th = th4;
                cursor2 = cursor;
            }
        } catch (SQLiteException e8) {
            e = e8;
            IsEmpty = 0;
        } catch (Throwable th5) {
            th = th5;
        }
    }

    public final int J(String str, String str2) {
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.g(str2);
        h();
        i();
        try {
            return P().delete("conditional_properties", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            this.a.b().r().d("Error deleting conditional property", f4.z(str), this.a.D().f(str2), e2);
            return 0;
        }
    }

    protected final long L(String str, String str2) {
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.g("first_open_count");
        h();
        i();
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        long j2 = 0;
        try {
            try {
                long jK = K("select first_open_count from app2 where app_id=?", new String[]{str}, -1L);
                if (jK == -1) {
                    ContentValues contentValues = new ContentValues();
                    contentValues.put(Constants.APP_ID, str);
                    contentValues.put("first_open_count", (Integer) 0);
                    contentValues.put("previous_install_count", (Integer) 0);
                    if (sQLiteDatabaseP.insertWithOnConflict("app2", null, contentValues, 5) == -1) {
                        this.a.b().r().c("Failed to insert column (got -1). appId", f4.z(str), "first_open_count");
                        return -1L;
                    }
                    jK = 0;
                    this.a.b().r().d("Error inserting column. appId", f4.z(str), "first_open_count", e);
                    return j2;
                }
                try {
                    ContentValues contentValues2 = new ContentValues();
                    contentValues2.put(Constants.APP_ID, str);
                    contentValues2.put("first_open_count", Long.valueOf(1 + jK));
                    if (sQLiteDatabaseP.update("app2", contentValues2, "app_id = ?", new String[]{str}) == 0) {
                        this.a.b().r().c("Failed to update column (got 0). appId", f4.z(str), "first_open_count");
                        return -1L;
                    }
                    sQLiteDatabaseP.setTransactionSuccessful();
                    return jK;
                } catch (SQLiteException e2) {
                    e = e2;
                    j2 = jK;
                }
            } catch (SQLiteException e3) {
                e = e3;
            }
        } finally {
            sQLiteDatabaseP.endTransaction();
        }
    }

    public final long M() {
        return K("select max(bundle_end_timestamp) from queue", null, 0L);
    }

    public final long N() {
        return K("select max(timestamp) from raw_events", null, 0L);
    }

    public final long O(String str) {
        com.google.android.gms.common.internal.r.g(str);
        return K("select count(1) from events where app_id=? and name not like '!_%' escape '!'", new String[]{str}, 0L);
    }

    final SQLiteDatabase P() {
        h();
        try {
            return this.d.getWritableDatabase();
        } catch (SQLiteException e2) {
            this.a.b().w().b("Error opening database", e2);
            throw e2;
        }
    }

    /* JADX WARN: Code duplicated, block: B:49:0x00de  */
    /* JADX WARN: Not initialized variable reg: 1, insn: 0x00db: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]), block:B:47:0x00db */
    public final Bundle Q(String str) throws Throwable {
        Cursor cursorRawQuery;
        Cursor cursor;
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorRawQuery = P().rawQuery("select parameters from default_event_params where app_id=?", new String[]{str});
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        this.a.b().v().a("Default event parameters not found");
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return null;
                    }
                    byte[] blob = cursorRawQuery.getBlob(0);
                    try {
                        com.google.android.gms.internal.measurement.m4 m4VarB = com.google.android.gms.internal.measurement.n4.B();
                        wa.C(m4VarB, blob);
                        com.google.android.gms.internal.measurement.n4 n4Var = (com.google.android.gms.internal.measurement.n4) m4VarB.n();
                        this.f3901b.e0();
                        List<com.google.android.gms.internal.measurement.r4> listF = n4Var.F();
                        Bundle bundle = new Bundle();
                        for (com.google.android.gms.internal.measurement.r4 r4Var : listF) {
                            String strD = r4Var.D();
                            if (r4Var.Q()) {
                                bundle.putDouble(strD, r4Var.x());
                            } else if (r4Var.R()) {
                                bundle.putFloat(strD, r4Var.y());
                            } else if (r4Var.V()) {
                                bundle.putString(strD, r4Var.E());
                            } else if (r4Var.S()) {
                                bundle.putLong(strD, r4Var.A());
                            }
                        }
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return bundle;
                    } catch (IOException e2) {
                        this.a.b().r().c("Failed to retrieve default event parameters. appId", f4.z(str), e2);
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return null;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    this.a.b().r().b("Error selecting default event parameters", e);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e4) {
            e = e4;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:62:0x0211  */
    /* JADX WARN: Not initialized variable reg: 4, insn: 0x020e: MOVE (r3 I:??[OBJECT, ARRAY]) = (r4 I:??[OBJECT, ARRAY]), block:B:60:0x020e */
    public final g6 R(String str) {
        Cursor cursorQuery;
        Cursor cursor;
        com.google.android.gms.common.internal.r.g(str);
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                boolean z = true;
                cursorQuery = P().query("apps", new String[]{"app_instance_id", "gmp_app_id", "resettable_device_id_hash", "last_bundle_index", "last_bundle_start_timestamp", "last_bundle_end_timestamp", Constants.EXTRA_KEY_APP_VERSION, "app_store", "gmp_version", "dev_cert_hash", "measurement_enabled", "day", "daily_public_events_count", "daily_events_count", "daily_conversions_count", "config_fetched_time", "failed_config_fetch_time", "app_version_int", "firebase_instance_id", "daily_error_events_count", "daily_realtime_events_count", "health_monitor_sample", "android_id", "adid_reporting_enabled", "admob_app_id", "dynamite_version", "safelisted_events", "ga_app_id", "session_stitching_token"}, "app_id=?", new String[]{str}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    g6 g6Var = new g6(this.f3901b.a0(), str);
                    g6Var.i(cursorQuery.getString(0));
                    g6Var.x(cursorQuery.getString(1));
                    g6Var.G(cursorQuery.getString(2));
                    g6Var.C(cursorQuery.getLong(3));
                    g6Var.D(cursorQuery.getLong(4));
                    g6Var.B(cursorQuery.getLong(5));
                    g6Var.k(cursorQuery.getString(6));
                    g6Var.j(cursorQuery.getString(7));
                    g6Var.y(cursorQuery.getLong(8));
                    g6Var.t(cursorQuery.getLong(9));
                    g6Var.E(cursorQuery.isNull(10) || cursorQuery.getInt(10) != 0);
                    g6Var.s(cursorQuery.getLong(11));
                    g6Var.q(cursorQuery.getLong(12));
                    g6Var.p(cursorQuery.getLong(13));
                    g6Var.n(cursorQuery.getLong(14));
                    g6Var.m(cursorQuery.getLong(15));
                    g6Var.v(cursorQuery.getLong(16));
                    g6Var.l(cursorQuery.isNull(17) ? -2147483648L : cursorQuery.getInt(17));
                    g6Var.w(cursorQuery.getString(18));
                    g6Var.o(cursorQuery.getLong(19));
                    g6Var.r(cursorQuery.getLong(20));
                    g6Var.z(cursorQuery.getString(21));
                    long j2 = 0;
                    if (!this.a.z().B(null, r3.h0)) {
                        g6Var.h(cursorQuery.isNull(22) ? 0L : cursorQuery.getLong(22));
                    }
                    if (!cursorQuery.isNull(23) && cursorQuery.getInt(23) == 0) {
                        z = false;
                    }
                    g6Var.g(z);
                    g6Var.f(cursorQuery.getString(24));
                    if (!cursorQuery.isNull(25)) {
                        j2 = cursorQuery.getLong(25);
                    }
                    g6Var.u(j2);
                    if (!cursorQuery.isNull(26)) {
                        g6Var.H(Arrays.asList(cursorQuery.getString(26).split(Constants.ACCEPT_TIME_SEPARATOR_SP, -1)));
                    }
                    he.b();
                    if (this.a.z().B(null, r3.F0)) {
                        g6Var.I(cursorQuery.getString(28));
                    }
                    g6Var.d();
                    if (cursorQuery.moveToNext()) {
                        this.a.b().r().b("Got multiple records for app, expected one. appId", f4.z(str));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return g6Var;
                } catch (SQLiteException e2) {
                    e = e2;
                    this.a.b().r().c("Error querying app. appId", f4.z(str), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:35:0x012e  */
    /* JADX WARN: Not initialized variable reg: 10, insn: 0x012b: MOVE (r9 I:??[OBJECT, ARRAY]) = (r10 I:??[OBJECT, ARRAY]), block:B:33:0x012b */
    public final d S(String str, String str2) throws Throwable {
        Cursor cursorQuery;
        Cursor cursor;
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.g(str2);
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = P().query("conditional_properties", new String[]{"origin", "value", AppStateModule.APP_STATE_ACTIVE, "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    String string = cursorQuery.getString(0);
                    if (string == null) {
                        string = "";
                    }
                    String str3 = string;
                    Object objY = Y(cursorQuery, 1);
                    boolean z = cursorQuery.getInt(2) != 0;
                    d dVar = new d(str, str3, new xa(str2, cursorQuery.getLong(8), objY, str3), cursorQuery.getLong(6), z, cursorQuery.getString(3), (w) this.f3901b.e0().z(cursorQuery.getBlob(5), w.CREATOR), cursorQuery.getLong(4), (w) this.f3901b.e0().z(cursorQuery.getBlob(7), w.CREATOR), cursorQuery.getLong(9), (w) this.f3901b.e0().z(cursorQuery.getBlob(10), w.CREATOR));
                    if (cursorQuery.moveToNext()) {
                        this.a.b().r().c("Got multiple records for conditional property, expected one", f4.z(str), this.a.D().f(str2));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return dVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    this.a.b().r().d("Error querying conditional property", f4.z(str), this.a.D().f(str2), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    public final k T(long j2, String str, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        return U(j2, str, 1L, false, false, z3, false, z5);
    }

    public final k U(long j2, String str, long j3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        com.google.android.gms.common.internal.r.g(str);
        h();
        i();
        String[] strArr = {str};
        k kVar = new k();
        Cursor cursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                Cursor cursorQuery = sQLiteDatabaseP.query("apps", new String[]{"day", "daily_events_count", "daily_public_events_count", "daily_conversions_count", "daily_error_events_count", "daily_realtime_events_count"}, "app_id=?", new String[]{str}, null, null, null);
                if (!cursorQuery.moveToFirst()) {
                    this.a.b().w().b("Not updating daily counts, app is not known. appId", f4.z(str));
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return kVar;
                }
                if (cursorQuery.getLong(0) == j2) {
                    kVar.f3928b = cursorQuery.getLong(1);
                    kVar.a = cursorQuery.getLong(2);
                    kVar.c = cursorQuery.getLong(3);
                    kVar.d = cursorQuery.getLong(4);
                    kVar.f3929e = cursorQuery.getLong(5);
                }
                if (z) {
                    kVar.f3928b += j3;
                }
                if (z2) {
                    kVar.a += j3;
                }
                if (z3) {
                    kVar.c += j3;
                }
                if (z4) {
                    kVar.d += j3;
                }
                if (z5) {
                    kVar.f3929e += j3;
                }
                ContentValues contentValues = new ContentValues();
                contentValues.put("day", Long.valueOf(j2));
                contentValues.put("daily_public_events_count", Long.valueOf(kVar.a));
                contentValues.put("daily_events_count", Long.valueOf(kVar.f3928b));
                contentValues.put("daily_conversions_count", Long.valueOf(kVar.c));
                contentValues.put("daily_error_events_count", Long.valueOf(kVar.d));
                contentValues.put("daily_realtime_events_count", Long.valueOf(kVar.f3929e));
                sQLiteDatabaseP.update("apps", contentValues, "app_id=?", strArr);
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return kVar;
            } catch (SQLiteException e2) {
                this.a.b().r().c("Error updating daily counts. appId", f4.z(str), e2);
                if (0 != 0) {
                    cursor.close();
                }
                return kVar;
            }
        } catch (Throwable th) {
            if (0 != 0) {
                cursor.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x0154  */
    public final s V(String str, String str2) {
        Cursor cursor;
        Cursor cursor2;
        Boolean boolValueOf;
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.g(str2);
        h();
        i();
        Cursor cursor3 = null;
        try {
            Cursor cursorQuery = P().query("events", (String[]) new ArrayList(Arrays.asList("lifetime_count", "current_bundle_count", "last_fire_timestamp", "last_bundled_timestamp", "last_bundled_day", "last_sampled_complex_event_id", "last_sampling_rate", "last_exempt_from_sampling", "current_session_count")).toArray(new String[0]), "app_id=? and name=?", new String[]{str, str2}, null, null, null);
            try {
                if (!cursorQuery.moveToFirst()) {
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
                long j2 = cursorQuery.getLong(0);
                long j3 = cursorQuery.getLong(1);
                long j4 = cursorQuery.getLong(2);
                long j5 = cursorQuery.isNull(3) ? 0L : cursorQuery.getLong(3);
                Long lValueOf = cursorQuery.isNull(4) ? null : Long.valueOf(cursorQuery.getLong(4));
                Long lValueOf2 = cursorQuery.isNull(5) ? null : Long.valueOf(cursorQuery.getLong(5));
                Long lValueOf3 = cursorQuery.isNull(6) ? null : Long.valueOf(cursorQuery.getLong(6));
                if (cursorQuery.isNull(7)) {
                    boolValueOf = null;
                } else {
                    boolValueOf = Boolean.valueOf(cursorQuery.getLong(7) == 1);
                }
                cursor2 = cursorQuery;
                try {
                    s sVar = new s(str, str2, j2, j3, cursorQuery.isNull(8) ? 0L : cursorQuery.getLong(8), j4, j5, lValueOf, lValueOf2, lValueOf3, boolValueOf);
                    if (cursor2.moveToNext()) {
                        this.a.b().r().b("Got multiple records for event aggregates, expected one. appId", f4.z(str));
                    }
                    if (cursor2 != null) {
                        cursor2.close();
                    }
                    return sVar;
                } catch (SQLiteException e2) {
                    e = e2;
                } catch (Throwable th) {
                    th = th;
                    cursor3 = cursor2;
                    if (cursor3 != null) {
                        cursor3.close();
                    }
                    throw th;
                }
            } catch (SQLiteException e3) {
                e = e3;
                cursor2 = cursorQuery;
            } catch (Throwable th2) {
                th = th2;
                cursor2 = cursorQuery;
            }
            cursor = cursor2;
        } catch (SQLiteException e4) {
            e = e4;
            cursor = null;
        } catch (Throwable th3) {
            th = th3;
        }
        try {
            this.a.b().r().d("Error querying events. appId", f4.z(str), this.a.D().d(str2), e);
            if (cursor != null) {
                cursor.close();
            }
            return null;
        } catch (Throwable th4) {
            th = th4;
            cursor3 = cursor;
            if (cursor3 != null) {
                cursor3.close();
            }
            throw th;
        }
    }

    /* JADX WARN: Code duplicated, block: B:33:0x00ac  */
    /* JADX WARN: Not initialized variable reg: 11, insn: 0x00a9: MOVE (r10 I:??[OBJECT, ARRAY]) = (r11 I:??[OBJECT, ARRAY]), block:B:31:0x00a9 */
    public final za X(String str, String str2) {
        Cursor cursorQuery;
        Cursor cursor;
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.g(str2);
        h();
        i();
        Cursor cursor2 = null;
        try {
            try {
                cursorQuery = P().query("user_attributes", new String[]{"set_timestamp", "value", "origin"}, "app_id=? and name=?", new String[]{str, str2}, null, null, null);
                try {
                    if (!cursorQuery.moveToFirst()) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    long j2 = cursorQuery.getLong(0);
                    Object objY = Y(cursorQuery, 1);
                    if (objY == null) {
                        if (cursorQuery != null) {
                            cursorQuery.close();
                        }
                        return null;
                    }
                    za zaVar = new za(str, cursorQuery.getString(2), str2, j2, objY);
                    if (cursorQuery.moveToNext()) {
                        this.a.b().r().b("Got multiple records for user property, expected one. appId", f4.z(str));
                    }
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return zaVar;
                } catch (SQLiteException e2) {
                    e = e2;
                    this.a.b().r().d("Error querying user property. appId", f4.z(str), this.a.D().f(str2), e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                cursor2 = cursor;
                if (cursor2 != null) {
                    cursor2.close();
                }
                throw th;
            }
        } catch (SQLiteException e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th2) {
            th = th2;
            if (cursor2 != null) {
                cursor2.close();
            }
            throw th;
        }
    }

    final Object Y(Cursor cursor, int i2) {
        int type = cursor.getType(i2);
        if (type == 0) {
            this.a.b().r().a("Loaded invalid null value from database");
            return null;
        }
        if (type == 1) {
            return Long.valueOf(cursor.getLong(i2));
        }
        if (type == 2) {
            return Double.valueOf(cursor.getDouble(i2));
        }
        if (type == 3) {
            return cursor.getString(i2);
        }
        if (type != 4) {
            this.a.b().r().b("Loaded invalid unknown value type, ignoring it", Integer.valueOf(type));
            return null;
        }
        this.a.b().r().a("Loaded invalid blob type value, ignoring it");
        return null;
    }

    public final String Z() throws Throwable {
        SQLiteException e2;
        Cursor cursorRawQuery;
        Cursor cursor = null;
        try {
            cursorRawQuery = P().rawQuery("select app_id from queue order by has_realtime desc, rowid asc limit 1;", null);
            try {
                try {
                    if (!cursorRawQuery.moveToFirst()) {
                        if (cursorRawQuery != null) {
                            cursorRawQuery.close();
                        }
                        return null;
                    }
                    String string = cursorRawQuery.getString(0);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return string;
                } catch (SQLiteException e3) {
                    e2 = e3;
                    this.a.b().r().b("Database error getting next bundle app id", e2);
                    if (cursorRawQuery != null) {
                        cursorRawQuery.close();
                    }
                    return null;
                }
            } catch (Throwable th) {
                cursor = cursorRawQuery;
                th = th;
            }
        } catch (SQLiteException e4) {
            e2 = e4;
            cursorRawQuery = null;
        } catch (Throwable th2) {
            th = th2;
        }
        cursor = cursorRawQuery;
        th = th;
        if (cursor != null) {
            cursor.close();
        }
        throw th;
    }

    public final List a0(String str, String str2, String str3) {
        com.google.android.gms.common.internal.r.g(str);
        h();
        i();
        ArrayList arrayList = new ArrayList(3);
        arrayList.add(str);
        StringBuilder sb = new StringBuilder("app_id=?");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.add(str2);
            sb.append(" and origin=?");
        }
        if (!TextUtils.isEmpty(str3)) {
            arrayList.add(String.valueOf(str3).concat("*"));
            sb.append(" and name glob ?");
        }
        return b0(sb.toString(), (String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    public final List b0(String str, String[] strArr) {
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabaseP = P();
                String[] strArr2 = {Constants.APP_ID, "origin", "name", "value", AppStateModule.APP_STATE_ACTIVE, "trigger_event_name", "trigger_timeout", "timed_out_event", "creation_timestamp", "triggered_event", "triggered_timestamp", "time_to_live", "expired_event"};
                this.a.z();
                cursorQuery = sQLiteDatabaseP.query("conditional_properties", strArr2, str, strArr, null, null, "rowid", "1001");
                if (!cursorQuery.moveToFirst()) {
                    return arrayList;
                }
                do {
                    int size = arrayList.size();
                    this.a.z();
                    if (size >= 1000) {
                        c4 c4VarR = this.a.b().r();
                        this.a.z();
                        c4VarR.b("Read more than the max allowed conditional properties, ignoring extra", Integer.valueOf(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA));
                        break;
                    }
                    String string = cursorQuery.getString(0);
                    String string2 = cursorQuery.getString(1);
                    String string3 = cursorQuery.getString(2);
                    Object objY = Y(cursorQuery, 3);
                    boolean z = cursorQuery.getInt(4) != 0;
                    String string4 = cursorQuery.getString(5);
                    long j2 = cursorQuery.getLong(6);
                    w wVar = (w) this.f3901b.e0().z(cursorQuery.getBlob(7), w.CREATOR);
                    arrayList.add(new d(string, string2, new xa(string3, cursorQuery.getLong(10), objY, string2), cursorQuery.getLong(8), z, string4, wVar, j2, (w) this.f3901b.e0().z(cursorQuery.getBlob(9), w.CREATOR), cursorQuery.getLong(11), (w) this.f3901b.e0().z(cursorQuery.getBlob(12), w.CREATOR)));
                } while (cursorQuery.moveToNext());
                return arrayList;
            } catch (SQLiteException e2) {
                this.a.b().r().b("Error querying conditional user property value", e2);
                return Collections.emptyList();
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a9 A[FINALLY_INSNS] */
    public final List c0(String str) {
        com.google.android.gms.common.internal.r.g(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            this.a.z();
            cursorQuery = P().query("user_attributes", new String[]{"name", "origin", "set_timestamp", "value"}, "app_id=?", new String[]{str}, null, null, "rowid", "1000");
            if (!cursorQuery.moveToFirst()) {
                return arrayList;
            }
            do {
                String string = cursorQuery.getString(0);
                String string2 = cursorQuery.getString(1);
                if (string2 == null) {
                    string2 = "";
                }
                String str2 = string2;
                long j2 = cursorQuery.getLong(2);
                Object objY = Y(cursorQuery, 3);
                if (objY == null) {
                    this.a.b().r().b("Read invalid user property value, ignoring it. appId", f4.z(str));
                } else {
                    arrayList.add(new za(str, str2, string, j2, objY));
                }
            } while (cursorQuery.moveToNext());
            return arrayList;
        } catch (SQLiteException e2) {
            this.a.b().r().c("Error querying user properties. appId", f4.z(str), e2);
            return Collections.emptyList();
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
        if (cursorQuery != null) {
            cursorQuery.close();
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x0128 A[DONT_GENERATE] */
    public final List d0(String str, String str2, String str3) {
        String string;
        com.google.android.gms.common.internal.r.g(str);
        h();
        i();
        ArrayList arrayList = new ArrayList();
        Cursor cursorQuery = null;
        try {
            try {
                ArrayList arrayList2 = new ArrayList(3);
                try {
                    arrayList2.add(str);
                    StringBuilder sb = new StringBuilder("app_id=?");
                    if (TextUtils.isEmpty(str2)) {
                        string = str2;
                    } else {
                        string = str2;
                        try {
                            arrayList2.add(string);
                            sb.append(" and origin=?");
                        } catch (SQLiteException e2) {
                            e = e2;
                            this.a.b().r().d("(2)Error querying user properties", f4.z(str), string, e);
                            return Collections.emptyList();
                        }
                    }
                    if (!TextUtils.isEmpty(str3)) {
                        arrayList2.add(str3 + "*");
                        sb.append(" and name glob ?");
                    }
                    String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
                    String string2 = sb.toString();
                    this.a.z();
                    cursorQuery = P().query("user_attributes", new String[]{"name", "set_timestamp", "value", "origin"}, string2, strArr, null, null, "rowid", "1001");
                    if (!cursorQuery.moveToFirst()) {
                        return arrayList;
                    }
                    do {
                        int size = arrayList.size();
                        this.a.z();
                        if (size >= 1000) {
                            c4 c4VarR = this.a.b().r();
                            this.a.z();
                            c4VarR.b("Read more than the max allowed user properties, ignoring excess", Integer.valueOf(RNCWebViewManager.COMMAND_CLEAR_FORM_DATA));
                            break;
                        }
                        String string3 = cursorQuery.getString(0);
                        long j2 = cursorQuery.getLong(1);
                        Object objY = Y(cursorQuery, 2);
                        string = cursorQuery.getString(3);
                        if (objY == null) {
                            this.a.b().r().d("(2)Read invalid user property value, ignoring it", f4.z(str), string, str3);
                        } else {
                            arrayList.add(new za(str, string, string3, j2, objY));
                        }
                    } while (cursorQuery.moveToNext());
                    return arrayList;
                } catch (SQLiteException e3) {
                    e = e3;
                    string = str2;
                    this.a.b().r().d("(2)Error querying user properties", f4.z(str), string, e);
                    return Collections.emptyList();
                }
            } catch (SQLiteException e4) {
                e = e4;
            }
        } finally {
            if (cursorQuery != null) {
                cursorQuery.close();
            }
        }
    }

    public final void e0() {
        i();
        P().beginTransaction();
    }

    public final void f0() {
        i();
        P().endTransaction();
    }

    final void g0(List list) {
        h();
        i();
        com.google.android.gms.common.internal.r.k(list);
        com.google.android.gms.common.internal.r.m(list.size());
        if (u()) {
            String str = "(" + TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, list) + ")";
            if (I("SELECT COUNT(1) FROM queue WHERE rowid IN " + str + " AND retry_count =  2147483647 LIMIT 1", null) > 0) {
                this.a.b().w().a("The number of upload retries exceeds the limit. Will remain unchanged.");
            }
            try {
                P().execSQL("UPDATE queue SET retry_count = IFNULL(retry_count, 0) + 1 WHERE rowid IN " + str + " AND (retry_count IS NULL OR retry_count < 2147483647)");
            } catch (SQLiteException e2) {
                this.a.b().r().b("Error incrementing retry count. error", e2);
            }
        }
    }

    final void h0() {
        h();
        i();
        if (u()) {
            long jA = this.f3901b.c0().h.a();
            long jC = this.a.c().c();
            long jAbs = Math.abs(jC - jA);
            this.a.z();
            if (jAbs > ((Long) r3.y.a(null)).longValue()) {
                this.f3901b.c0().h.b(jC);
                h();
                i();
                if (u()) {
                    SQLiteDatabase sQLiteDatabaseP = P();
                    this.a.z();
                    int iDelete = sQLiteDatabaseP.delete("queue", "abs(bundle_end_timestamp - ?) > cast(? as integer)", new String[]{String.valueOf(this.a.c().a()), String.valueOf(h.i())});
                    if (iDelete > 0) {
                        this.a.b().v().b("Deleted stale rows. rowsDeleted", Integer.valueOf(iDelete));
                    }
                }
            }
        }
    }

    @Override // com.google.android.gms.measurement.internal.ha
    protected final boolean l() {
        return false;
    }

    public final void m(String str, String str2) {
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.g(str2);
        h();
        i();
        try {
            P().delete("user_attributes", "app_id=? and name=?", new String[]{str, str2});
        } catch (SQLiteException e2) {
            this.a.b().r().d("Error deleting user property. appId", f4.z(str), this.a.D().f(str2), e2);
        }
    }

    final void n(String str, List list) throws Throwable {
        Iterator it;
        String str2;
        com.google.android.gms.internal.measurement.c3 c3Var;
        boolean z;
        String str3 = "app_id=? and audience_id=?";
        com.google.android.gms.common.internal.r.k(list);
        int i2 = 0;
        while (i2 < list.size()) {
            com.google.android.gms.internal.measurement.c3 c3Var2 = (com.google.android.gms.internal.measurement.c3) ((com.google.android.gms.internal.measurement.d3) list.get(i2)).l();
            if (c3Var2.q() != 0) {
                c3Var = c3Var2;
                int i3 = 0;
                while (i3 < c3Var.q()) {
                    com.google.android.gms.internal.measurement.e3 e3Var = (com.google.android.gms.internal.measurement.e3) c3Var.u(i3).l();
                    com.google.android.gms.internal.measurement.e3 e3Var2 = (com.google.android.gms.internal.measurement.e3) e3Var.clone();
                    String strB = o6.b(e3Var.u());
                    if (strB != null) {
                        e3Var2.r(strB);
                        z = true;
                    } else {
                        z = false;
                    }
                    int i4 = 0;
                    while (i4 < e3Var.q()) {
                        com.google.android.gms.internal.measurement.h3 h3VarT = e3Var.t(i4);
                        com.google.android.gms.internal.measurement.e3 e3Var3 = e3Var;
                        String str4 = str3;
                        String strB2 = c8.b(h3VarT.B(), p6.a, p6.f3967b);
                        if (strB2 != null) {
                            com.google.android.gms.internal.measurement.g3 g3Var = (com.google.android.gms.internal.measurement.g3) h3VarT.l();
                            g3Var.q(strB2);
                            e3Var2.s(i4, (com.google.android.gms.internal.measurement.h3) g3Var.n());
                            z = true;
                        }
                        i4++;
                        e3Var = e3Var3;
                        str3 = str4;
                    }
                    String str5 = str3;
                    if (z) {
                        c3Var.s(i3, e3Var2);
                        list.set(i2, (com.google.android.gms.internal.measurement.d3) c3Var2.n());
                        c3Var = c3Var2;
                    }
                    i3++;
                    str3 = str5;
                }
                str2 = str3;
            } else {
                str2 = str3;
                c3Var = c3Var2;
            }
            if (c3Var.r() != 0) {
                for (int i5 = 0; i5 < c3Var.r(); i5++) {
                    com.google.android.gms.internal.measurement.n3 n3VarV = c3Var.v(i5);
                    String strB3 = c8.b(n3VarV.B(), q6.a, q6.f3982b);
                    if (strB3 != null) {
                        com.google.android.gms.internal.measurement.m3 m3Var = (com.google.android.gms.internal.measurement.m3) n3VarV.l();
                        m3Var.q(strB3);
                        c3Var.t(i5, m3Var);
                        list.set(i2, (com.google.android.gms.internal.measurement.d3) c3Var2.n());
                        c3Var = c3Var2;
                    }
                }
            }
            i2++;
            str3 = str2;
        }
        String str6 = str3;
        i();
        h();
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.k(list);
        SQLiteDatabase sQLiteDatabaseP = P();
        sQLiteDatabaseP.beginTransaction();
        try {
            i();
            h();
            com.google.android.gms.common.internal.r.g(str);
            SQLiteDatabase sQLiteDatabaseP2 = P();
            sQLiteDatabaseP2.delete("property_filters", "app_id=?", new String[]{str});
            sQLiteDatabaseP2.delete("event_filters", "app_id=?", new String[]{str});
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                com.google.android.gms.internal.measurement.d3 d3Var = (com.google.android.gms.internal.measurement.d3) it2.next();
                i();
                h();
                com.google.android.gms.common.internal.r.g(str);
                com.google.android.gms.common.internal.r.k(d3Var);
                if (d3Var.H()) {
                    int iX = d3Var.x();
                    Iterator it3 = d3Var.D().iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            if (!((com.google.android.gms.internal.measurement.f3) it3.next()).L()) {
                                this.a.b().w().c("Event filter with no ID. Audience definition ignored. appId, audienceId", f4.z(str), Integer.valueOf(iX));
                                break;
                            }
                        } else {
                            Iterator it4 = d3Var.E().iterator();
                            while (true) {
                                if (!it4.hasNext()) {
                                    Iterator it5 = d3Var.D().iterator();
                                    while (true) {
                                        if (!it5.hasNext()) {
                                            it = it2;
                                            Iterator it6 = d3Var.E().iterator();
                                            while (true) {
                                                if (!it6.hasNext()) {
                                                    it2 = it;
                                                    break;
                                                }
                                                com.google.android.gms.internal.measurement.n3 n3Var = (com.google.android.gms.internal.measurement.n3) it6.next();
                                                i();
                                                h();
                                                com.google.android.gms.common.internal.r.g(str);
                                                com.google.android.gms.common.internal.r.k(n3Var);
                                                if (n3Var.B().isEmpty()) {
                                                    this.a.b().w().d("Property filter had no property name. Audience definition ignored. appId, audienceId, filterId", f4.z(str), Integer.valueOf(iX), String.valueOf(n3Var.G() ? Integer.valueOf(n3Var.x()) : null));
                                                } else {
                                                    byte[] bArrJ = n3Var.j();
                                                    ContentValues contentValues = new ContentValues();
                                                    contentValues.put(Constants.APP_ID, str);
                                                    contentValues.put("audience_id", Integer.valueOf(iX));
                                                    contentValues.put("filter_id", n3Var.G() ? Integer.valueOf(n3Var.x()) : null);
                                                    Iterator it7 = it6;
                                                    contentValues.put("property_name", n3Var.B());
                                                    contentValues.put("session_scoped", n3Var.H() ? Boolean.valueOf(n3Var.F()) : null);
                                                    contentValues.put(Labels.Device.DATA, bArrJ);
                                                    try {
                                                        if (P().insertWithOnConflict("property_filters", null, contentValues, 5) == -1) {
                                                            this.a.b().r().b("Failed to insert property filter (got -1). appId", f4.z(str));
                                                        } else {
                                                            it6 = it7;
                                                        }
                                                    } catch (SQLiteException e2) {
                                                        this.a.b().r().c("Error storing property filter. appId", f4.z(str), e2);
                                                    }
                                                }
                                            }
                                        } else {
                                            com.google.android.gms.internal.measurement.f3 f3Var = (com.google.android.gms.internal.measurement.f3) it5.next();
                                            i();
                                            h();
                                            com.google.android.gms.common.internal.r.g(str);
                                            com.google.android.gms.common.internal.r.k(f3Var);
                                            if (f3Var.D().isEmpty()) {
                                                this.a.b().w().d("Event filter had no event name. Audience definition ignored. appId, audienceId, filterId", f4.z(str), Integer.valueOf(iX), String.valueOf(f3Var.L() ? Integer.valueOf(f3Var.y()) : null));
                                                it = it2;
                                            } else {
                                                byte[] bArrJ2 = f3Var.j();
                                                it = it2;
                                                ContentValues contentValues2 = new ContentValues();
                                                contentValues2.put(Constants.APP_ID, str);
                                                contentValues2.put("audience_id", Integer.valueOf(iX));
                                                contentValues2.put("filter_id", f3Var.L() ? Integer.valueOf(f3Var.y()) : null);
                                                contentValues2.put("event_name", f3Var.D());
                                                contentValues2.put("session_scoped", f3Var.M() ? Boolean.valueOf(f3Var.J()) : null);
                                                contentValues2.put(Labels.Device.DATA, bArrJ2);
                                                try {
                                                    if (P().insertWithOnConflict("event_filters", null, contentValues2, 5) == -1) {
                                                        this.a.b().r().b("Failed to insert event filter (got -1). appId", f4.z(str));
                                                    }
                                                    it2 = it;
                                                } catch (SQLiteException e3) {
                                                    this.a.b().r().c("Error storing event filter. appId", f4.z(str), e3);
                                                }
                                            }
                                        }
                                        i();
                                        h();
                                        com.google.android.gms.common.internal.r.g(str);
                                        SQLiteDatabase sQLiteDatabaseP3 = P();
                                        String str7 = str6;
                                        sQLiteDatabaseP3.delete("property_filters", str7, new String[]{str, String.valueOf(iX)});
                                        sQLiteDatabaseP3.delete("event_filters", str7, new String[]{str, String.valueOf(iX)});
                                        str6 = str7;
                                        it2 = it;
                                        break;
                                    }
                                }
                                if (!((com.google.android.gms.internal.measurement.n3) it4.next()).G()) {
                                    this.a.b().w().c("Property filter with no ID. Audience definition ignored. appId, audienceId", f4.z(str), Integer.valueOf(iX));
                                    break;
                                }
                            }
                        }
                    }
                } else {
                    try {
                        this.a.b().w().b("Audience with no ID. appId", f4.z(str));
                    } catch (Throwable th) {
                        th = th;
                        sQLiteDatabaseP.endTransaction();
                        throw th;
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            Iterator it8 = list.iterator();
            while (it8.hasNext()) {
                com.google.android.gms.internal.measurement.d3 d3Var2 = (com.google.android.gms.internal.measurement.d3) it8.next();
                arrayList.add(d3Var2.H() ? Integer.valueOf(d3Var2.x()) : null);
            }
            com.google.android.gms.common.internal.r.g(str);
            i();
            h();
            SQLiteDatabase sQLiteDatabaseP4 = P();
            try {
                long jI = I("select count(1) from audience_filter_values where app_id=?", new String[]{str});
                int iMax = Math.max(0, Math.min(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, this.a.z().o(str, r3.F)));
                if (jI > iMax) {
                    ArrayList arrayList2 = new ArrayList();
                    int i6 = 0;
                    while (true) {
                        if (i6 >= arrayList.size()) {
                            String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList2);
                            StringBuilder sb = new StringBuilder();
                            sb.append("audience_id in (select audience_id from audience_filter_values where app_id=? and audience_id not in ");
                            sb.append("(" + strJoin + ")");
                            sb.append(" order by rowid desc limit -1 offset ?)");
                            sQLiteDatabaseP4.delete("audience_filter_values", sb.toString(), new String[]{str, Integer.toString(iMax)});
                            break;
                        }
                        Integer num = (Integer) arrayList.get(i6);
                        if (num == null) {
                            break;
                        }
                        arrayList2.add(Integer.toString(num.intValue()));
                        i6++;
                    }
                }
            } catch (SQLiteException e4) {
                this.a.b().r().c("Database error querying filters. appId", f4.z(str), e4);
            }
            sQLiteDatabaseP.setTransactionSuccessful();
            sQLiteDatabaseP.endTransaction();
        } catch (Throwable th2) {
            th = th2;
        }
    }

    public final void o() {
        i();
        P().setTransactionSuccessful();
    }

    public final void p(g6 g6Var) {
        com.google.android.gms.common.internal.r.k(g6Var);
        h();
        i();
        String strE0 = g6Var.e0();
        com.google.android.gms.common.internal.r.k(strE0);
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.APP_ID, strE0);
        contentValues.put("app_instance_id", g6Var.f0());
        contentValues.put("gmp_app_id", g6Var.j0());
        contentValues.put("resettable_device_id_hash", g6Var.a());
        contentValues.put("last_bundle_index", Long.valueOf(g6Var.Z()));
        contentValues.put("last_bundle_start_timestamp", Long.valueOf(g6Var.a0()));
        contentValues.put("last_bundle_end_timestamp", Long.valueOf(g6Var.Y()));
        contentValues.put(Constants.EXTRA_KEY_APP_VERSION, g6Var.h0());
        contentValues.put("app_store", g6Var.g0());
        contentValues.put("gmp_version", Long.valueOf(g6Var.X()));
        contentValues.put("dev_cert_hash", Long.valueOf(g6Var.U()));
        contentValues.put("measurement_enabled", Boolean.valueOf(g6Var.K()));
        contentValues.put("day", Long.valueOf(g6Var.T()));
        contentValues.put("daily_public_events_count", Long.valueOf(g6Var.R()));
        contentValues.put("daily_events_count", Long.valueOf(g6Var.Q()));
        contentValues.put("daily_conversions_count", Long.valueOf(g6Var.O()));
        contentValues.put("config_fetched_time", Long.valueOf(g6Var.N()));
        contentValues.put("failed_config_fetch_time", Long.valueOf(g6Var.W()));
        contentValues.put("app_version_int", Long.valueOf(g6Var.M()));
        contentValues.put("firebase_instance_id", g6Var.i0());
        contentValues.put("daily_error_events_count", Long.valueOf(g6Var.P()));
        contentValues.put("daily_realtime_events_count", Long.valueOf(g6Var.S()));
        contentValues.put("health_monitor_sample", g6Var.k0());
        contentValues.put("android_id", Long.valueOf(g6Var.A()));
        contentValues.put("adid_reporting_enabled", Boolean.valueOf(g6Var.J()));
        contentValues.put("admob_app_id", g6Var.c0());
        contentValues.put("dynamite_version", Long.valueOf(g6Var.V()));
        contentValues.put("session_stitching_token", g6Var.b());
        List listC = g6Var.c();
        if (listC != null) {
            if (listC.isEmpty()) {
                this.a.b().w().b("Safelisted events should not be an empty list. appId", strE0);
            } else {
                contentValues.put("safelisted_events", TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, listC));
            }
        }
        mc.b();
        if (this.a.z().B(null, r3.w0) && !contentValues.containsKey("safelisted_events")) {
            contentValues.put("safelisted_events", (String) null);
        }
        try {
            SQLiteDatabase sQLiteDatabaseP = P();
            if (sQLiteDatabaseP.update("apps", contentValues, "app_id = ?", new String[]{strE0}) == 0 && sQLiteDatabaseP.insertWithOnConflict("apps", null, contentValues, 5) == -1) {
                this.a.b().r().b("Failed to insert/update app (got -1). appId", f4.z(strE0));
            }
        } catch (SQLiteException e2) {
            this.a.b().r().c("Error storing app. appId", f4.z(strE0), e2);
        }
    }

    public final void q(s sVar) {
        com.google.android.gms.common.internal.r.k(sVar);
        h();
        i();
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.APP_ID, sVar.a);
        contentValues.put("name", sVar.f4000b);
        contentValues.put("lifetime_count", Long.valueOf(sVar.c));
        contentValues.put("current_bundle_count", Long.valueOf(sVar.d));
        contentValues.put("last_fire_timestamp", Long.valueOf(sVar.f));
        contentValues.put("last_bundled_timestamp", Long.valueOf(sVar.g));
        contentValues.put("last_bundled_day", sVar.h);
        contentValues.put("last_sampled_complex_event_id", sVar.i);
        contentValues.put("last_sampling_rate", sVar.j);
        contentValues.put("current_session_count", Long.valueOf(sVar.f4001e));
        Boolean bool = sVar.k;
        contentValues.put("last_exempt_from_sampling", (bool == null || !bool.booleanValue()) ? null : 1L);
        try {
            if (P().insertWithOnConflict("events", null, contentValues, 5) == -1) {
                this.a.b().r().b("Failed to insert/update event aggregates (got -1). appId", f4.z(sVar.a));
            }
        } catch (SQLiteException e2) {
            this.a.b().r().c("Error storing event aggregates. appId", f4.z(sVar.a), e2);
        }
    }

    public final boolean r() {
        return I("select count(1) > 0 from raw_events", null) != 0;
    }

    public final boolean s() {
        return I("select count(1) > 0 from queue where has_realtime = 1", null) != 0;
    }

    public final boolean t() {
        return I("select count(1) > 0 from raw_events where realtime = 1", null) != 0;
    }

    protected final boolean u() {
        Context contextF = this.a.f();
        this.a.z();
        return contextF.getDatabasePath("google_app_measurement.db").exists();
    }

    public final boolean v(String str, Long l2, long j2, com.google.android.gms.internal.measurement.n4 n4Var) {
        h();
        i();
        com.google.android.gms.common.internal.r.k(n4Var);
        com.google.android.gms.common.internal.r.g(str);
        com.google.android.gms.common.internal.r.k(l2);
        byte[] bArrJ = n4Var.j();
        this.a.b().v().c("Saving complex main event, appId, data size", this.a.D().d(str), Integer.valueOf(bArrJ.length));
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.APP_ID, str);
        contentValues.put("event_id", l2);
        contentValues.put("children_to_process", Long.valueOf(j2));
        contentValues.put("main_event", bArrJ);
        try {
            if (P().insertWithOnConflict("main_event_params", null, contentValues, 5) != -1) {
                return true;
            }
            this.a.b().r().b("Failed to insert complex main event (got -1). appId", f4.z(str));
            return false;
        } catch (SQLiteException e2) {
            this.a.b().r().c("Error storing complex main event. appId", f4.z(str), e2);
            return false;
        }
    }

    public final boolean w(d dVar) {
        com.google.android.gms.common.internal.r.k(dVar);
        h();
        i();
        String str = dVar.a;
        com.google.android.gms.common.internal.r.k(str);
        if (X(str, dVar.c.f4042b) == null) {
            long jI = I("SELECT COUNT(1) FROM conditional_properties WHERE app_id=?", new String[]{str});
            this.a.z();
            if (jI >= 1000) {
                return false;
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.APP_ID, str);
        contentValues.put("origin", dVar.f3867b);
        contentValues.put("name", dVar.c.f4042b);
        Object objG = dVar.c.G();
        com.google.android.gms.common.internal.r.k(objG);
        H(contentValues, "value", objG);
        contentValues.put(AppStateModule.APP_STATE_ACTIVE, Boolean.valueOf(dVar.f3868e));
        contentValues.put("trigger_event_name", dVar.f);
        contentValues.put("trigger_timeout", Long.valueOf(dVar.h));
        contentValues.put("timed_out_event", this.a.N().c0(dVar.g));
        contentValues.put("creation_timestamp", Long.valueOf(dVar.d));
        contentValues.put("triggered_event", this.a.N().c0(dVar.i));
        contentValues.put("triggered_timestamp", Long.valueOf(dVar.c.c));
        contentValues.put("time_to_live", Long.valueOf(dVar.j));
        contentValues.put("expired_event", this.a.N().c0(dVar.k));
        try {
            if (P().insertWithOnConflict("conditional_properties", null, contentValues, 5) == -1) {
                this.a.b().r().b("Failed to insert/update conditional user property (got -1)", f4.z(str));
            }
        } catch (SQLiteException e2) {
            this.a.b().r().c("Error storing conditional user property", f4.z(str), e2);
        }
        return true;
    }

    public final boolean x(za zaVar) {
        com.google.android.gms.common.internal.r.k(zaVar);
        h();
        i();
        if (X(zaVar.a, zaVar.c) == null) {
            if (cb.X(zaVar.c)) {
                if (I("select count(1) from user_attributes where app_id=? and name not like '!_%' escape '!'", new String[]{zaVar.a}) >= this.a.z().p(zaVar.a, r3.G, 25, 100)) {
                    return false;
                }
            } else if (!"_npa".equals(zaVar.c)) {
                long jI = I("select count(1) from user_attributes where app_id=? and origin=? AND name like '!_%' escape '!'", new String[]{zaVar.a, zaVar.f4054b});
                this.a.z();
                if (jI >= 25) {
                    return false;
                }
            }
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put(Constants.APP_ID, zaVar.a);
        contentValues.put("origin", zaVar.f4054b);
        contentValues.put("name", zaVar.c);
        contentValues.put("set_timestamp", Long.valueOf(zaVar.d));
        H(contentValues, "value", zaVar.f4055e);
        try {
            if (P().insertWithOnConflict("user_attributes", null, contentValues, 5) == -1) {
                this.a.b().r().b("Failed to insert/update user property (got -1). appId", f4.z(zaVar.a));
            }
        } catch (SQLiteException e2) {
            this.a.b().r().c("Error storing user property. appId", f4.z(zaVar.a), e2);
        }
        return true;
    }
}

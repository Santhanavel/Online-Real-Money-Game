package com.clevertap.android.sdk.db;

import android.content.Context;
import android.content.SharedPreferences;
import com.clevertap.android.sdk.events.EventGroup;
import com.clevertap.android.sdk.g0;
import com.clevertap.android.sdk.j;
import com.clevertap.android.sdk.n;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: DBManager.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends a {
    private DBAdapter a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final j f2477b;
    private final n c;

    public b(n nVar, j jVar) {
        this.c = nVar;
        this.f2477b = jVar;
    }

    private void f(Context context) {
        g0.o(context, g0.t(this.c, "comms_first_ts"), 0);
    }

    private void g(Context context) {
        SharedPreferences.Editor editorEdit = g0.h(context, "IJ").edit();
        editorEdit.clear();
        g0.l(editorEdit);
    }

    private void h(Context context) {
        g0.o(context, g0.t(this.c, "comms_last_ts"), 0);
    }

    private void i(Context context) {
        g(context);
        f(context);
        h(context);
    }

    private void m(Context context, JSONObject jSONObject, DBAdapter.Table table) {
        synchronized (this.f2477b.a()) {
            if (c(context).J(jSONObject, table) > 0) {
                this.c.m().f(this.c.d(), "Queued event: " + jSONObject.toString());
                this.c.m().s(this.c.d(), "Queued event to DB table " + table + ": " + jSONObject.toString());
            }
        }
    }

    @Override // com.clevertap.android.sdk.db.a
    public void a(Context context) {
        synchronized (this.f2477b.a()) {
            DBAdapter dBAdapterC = c(context);
            dBAdapterC.H(DBAdapter.Table.EVENTS);
            dBAdapterC.H(DBAdapter.Table.PROFILE_EVENTS);
            i(context);
        }
    }

    @Override // com.clevertap.android.sdk.db.a
    public c b(Context context, int i, c cVar, EventGroup eventGroup) {
        if (eventGroup == EventGroup.PUSH_NOTIFICATION_VIEWED) {
            this.c.m().s(this.c.d(), "Returning Queued Notification Viewed events");
            return j(context, i, cVar);
        }
        this.c.m().s(this.c.d(), "Returning Queued events");
        return l(context, i, cVar);
    }

    @Override // com.clevertap.android.sdk.db.a
    public DBAdapter c(Context context) {
        if (this.a == null) {
            DBAdapter dBAdapter = new DBAdapter(context, this.c);
            this.a = dBAdapter;
            dBAdapter.u(DBAdapter.Table.EVENTS);
            this.a.u(DBAdapter.Table.PROFILE_EVENTS);
            this.a.u(DBAdapter.Table.PUSH_NOTIFICATION_VIEWED);
            this.a.s();
        }
        return this.a;
    }

    @Override // com.clevertap.android.sdk.db.a
    public void d(Context context, JSONObject jSONObject, int i) {
        m(context, jSONObject, i == 3 ? DBAdapter.Table.PROFILE_EVENTS : DBAdapter.Table.EVENTS);
    }

    @Override // com.clevertap.android.sdk.db.a
    public void e(Context context, JSONObject jSONObject) {
        m(context, jSONObject, DBAdapter.Table.PUSH_NOTIFICATION_VIEWED);
    }

    c j(Context context, int i, c cVar) {
        return k(context, DBAdapter.Table.PUSH_NOTIFICATION_VIEWED, i, cVar);
    }

    c k(Context context, DBAdapter.Table table, int i, c cVar) {
        c cVar2;
        synchronized (this.f2477b.a()) {
            DBAdapter dBAdapterC = c(context);
            if (cVar != null) {
                table = cVar.c();
            }
            if (cVar != null) {
                dBAdapterC.t(cVar.b(), cVar.c());
            }
            cVar2 = new c();
            cVar2.g(table);
            n(dBAdapterC.y(table, i), cVar2);
        }
        return cVar2;
    }

    c l(Context context, int i, c cVar) {
        c cVar2;
        synchronized (this.f2477b.a()) {
            c cVarK = k(context, DBAdapter.Table.EVENTS, i, cVar);
            cVar2 = null;
            if (cVarK.d().booleanValue() && cVarK.c().equals(DBAdapter.Table.EVENTS)) {
                cVarK = k(context, DBAdapter.Table.PROFILE_EVENTS, i, null);
            }
            if (!cVarK.d().booleanValue()) {
                cVar2 = cVarK;
            }
        }
        return cVar2;
    }

    c n(JSONObject jSONObject, c cVar) {
        if (jSONObject == null) {
            return cVar;
        }
        Iterator<String> itKeys = jSONObject.keys();
        if (itKeys.hasNext()) {
            String next = itKeys.next();
            cVar.f(next);
            try {
                cVar.e(jSONObject.getJSONArray(next));
            } catch (JSONException unused) {
                cVar.f(null);
                cVar.e(null);
            }
        }
        return cVar;
    }
}

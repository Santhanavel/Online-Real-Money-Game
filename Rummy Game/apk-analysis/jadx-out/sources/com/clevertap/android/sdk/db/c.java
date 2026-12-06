package com.clevertap.android.sdk.db;

import org.json.JSONArray;

/* JADX INFO: compiled from: QueueCursor.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    private JSONArray a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f2478b;
    private DBAdapter.Table c;

    public JSONArray a() {
        return this.a;
    }

    String b() {
        return this.f2478b;
    }

    DBAdapter.Table c() {
        return this.c;
    }

    public Boolean d() {
        JSONArray jSONArray;
        return Boolean.valueOf(this.f2478b == null || (jSONArray = this.a) == null || jSONArray.length() <= 0);
    }

    void e(JSONArray jSONArray) {
        this.a = jSONArray;
    }

    void f(String str) {
        this.f2478b = str;
    }

    void g(DBAdapter.Table table) {
        this.c = table;
    }

    public String toString() {
        if (d().booleanValue()) {
            return "tableName: " + this.c + " | numItems: 0";
        }
        return "tableName: " + this.c + " | lastId: " + this.f2478b + " | numItems: " + this.a.length() + " | items: " + this.a.toString();
    }
}

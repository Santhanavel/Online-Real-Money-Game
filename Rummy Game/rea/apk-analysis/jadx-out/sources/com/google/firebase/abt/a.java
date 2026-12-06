package com.google.firebase.abt;

import android.text.TextUtils;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: AbtExperimentInfo.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private static final String[] g = {"experimentId", "experimentStartTime", "timeToLiveMillis", "triggerTimeoutMillis", "variantId"};
    static final DateFormat h = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f4429b;
    private final String c;
    private final Date d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f4430e;
    private final long f;

    public a(String str, String str2, String str3, Date date, long j, long j2) {
        this.a = str;
        this.f4429b = str2;
        this.c = str3;
        this.d = date;
        this.f4430e = j;
        this.f = j2;
    }

    static a a(Map<String, String> map) throws AbtException {
        e(map);
        try {
            return new a(map.get("experimentId"), map.get("variantId"), map.containsKey("triggerEvent") ? map.get("triggerEvent") : "", h.parse(map.get("experimentStartTime")), Long.parseLong(map.get("triggerTimeoutMillis")), Long.parseLong(map.get("timeToLiveMillis")));
        } catch (NumberFormatException e2) {
            throw new AbtException("Could not process experiment: one of the durations could not be converted into a long.", e2);
        } catch (ParseException e3) {
            throw new AbtException("Could not process experiment: parsing experiment start time failed.", e3);
        }
    }

    private static void e(Map<String, String> map) throws AbtException {
        ArrayList arrayList = new ArrayList();
        for (String str : g) {
            if (!map.containsKey(str)) {
                arrayList.add(str);
            }
        }
        if (!arrayList.isEmpty()) {
            throw new AbtException(String.format("The following keys are missing from the experiment info map: %s", arrayList));
        }
    }

    String b() {
        return this.a;
    }

    long c() {
        return this.d.getTime();
    }

    com.google.firebase.analytics.a.a.c d(String str) {
        com.google.firebase.analytics.a.a.c cVar = new com.google.firebase.analytics.a.a.c();
        cVar.a = str;
        cVar.m = c();
        cVar.f4434b = this.a;
        cVar.c = this.f4429b;
        cVar.d = TextUtils.isEmpty(this.c) ? null : this.c;
        cVar.f4435e = this.f4430e;
        cVar.j = this.f;
        return cVar;
    }
}

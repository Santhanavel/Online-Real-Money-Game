package com.google.firebase.crashlytics.internal.common;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.os.Environment;
import android.os.StatFs;
import android.text.TextUtils;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: CrashlyticsReportDataCapture.java */
/* JADX INFO: loaded from: classes2.dex */
public class r {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Map<String, Integer> f4539e;
    static final String f;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y f4540b;
    private final h c;
    private final com.google.firebase.crashlytics.h.n.d d;

    static {
        HashMap map = new HashMap();
        f4539e = map;
        map.put("armeabi", 5);
        f4539e.put("armeabi-v7a", 6);
        f4539e.put("arm64-v8a", 9);
        f4539e.put("x86", 0);
        f4539e.put("x86_64", 1);
        f = String.format(Locale.US, "Crashlytics Android SDK/%s", "18.2.11");
    }

    public r(Context context, y yVar, h hVar, com.google.firebase.crashlytics.h.n.d dVar) {
        this.a = context;
        this.f4540b = yVar;
        this.c = hVar;
        this.d = dVar;
    }

    private CrashlyticsReport.b a() {
        CrashlyticsReport.b bVarB = CrashlyticsReport.b();
        bVarB.h("18.2.11");
        bVarB.d(this.c.a);
        bVarB.e(this.f4540b.a());
        bVarB.b(this.c.f4516e);
        bVarB.c(this.c.f);
        bVarB.g(4);
        return bVarB;
    }

    private static int e() {
        Integer num;
        String str = Build.CPU_ABI;
        if (TextUtils.isEmpty(str) || (num = f4539e.get(str.toLowerCase(Locale.US))) == null) {
            return 7;
        }
        return num.intValue();
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0251a f() {
        CrashlyticsReport.e.d.a.b.AbstractC0251a.AbstractC0252a abstractC0252aA = CrashlyticsReport.e.d.a.b.AbstractC0251a.a();
        abstractC0252aA.b(0L);
        abstractC0252aA.d(0L);
        abstractC0252aA.c(this.c.d);
        abstractC0252aA.e(this.c.f4515b);
        return abstractC0252aA.a();
    }

    private com.google.firebase.crashlytics.internal.model.a0<CrashlyticsReport.e.d.a.b.AbstractC0251a> g() {
        return com.google.firebase.crashlytics.internal.model.a0.b(f());
    }

    private CrashlyticsReport.e.d.a h(int i, CrashlyticsReport.a aVar) {
        boolean z = aVar.b() != 100;
        CrashlyticsReport.e.d.a.AbstractC0250a abstractC0250aA = CrashlyticsReport.e.d.a.a();
        abstractC0250aA.b(Boolean.valueOf(z));
        abstractC0250aA.f(i);
        abstractC0250aA.d(m(aVar));
        return abstractC0250aA.a();
    }

    private CrashlyticsReport.e.d.a i(int i, com.google.firebase.crashlytics.h.n.e eVar, Thread thread, int i2, int i3, boolean z) {
        Boolean boolValueOf;
        ActivityManager.RunningAppProcessInfo runningAppProcessInfoJ = CommonUtils.j(this.c.d, this.a);
        if (runningAppProcessInfoJ != null) {
            boolValueOf = Boolean.valueOf(runningAppProcessInfoJ.importance != 100);
        } else {
            boolValueOf = null;
        }
        CrashlyticsReport.e.d.a.AbstractC0250a abstractC0250aA = CrashlyticsReport.e.d.a.a();
        abstractC0250aA.b(boolValueOf);
        abstractC0250aA.f(i);
        abstractC0250aA.d(n(eVar, thread, i2, i3, z));
        return abstractC0250aA.a();
    }

    private CrashlyticsReport.e.d.c j(int i) {
        k kVarA = k.a(this.a);
        Float fB = kVarA.b();
        Double dValueOf = fB != null ? Double.valueOf(fB.doubleValue()) : null;
        int iC = kVarA.c();
        boolean zO = CommonUtils.o(this.a);
        long jS = CommonUtils.s() - CommonUtils.a(this.a);
        long jB = CommonUtils.b(Environment.getDataDirectory().getPath());
        CrashlyticsReport.e.d.c.a aVarA = CrashlyticsReport.e.d.c.a();
        aVarA.b(dValueOf);
        aVarA.c(iC);
        aVarA.f(zO);
        aVarA.e(i);
        aVarA.g(jS);
        aVarA.d(jB);
        return aVarA.a();
    }

    private CrashlyticsReport.e.d.a.b.c k(com.google.firebase.crashlytics.h.n.e eVar, int i, int i2) {
        return l(eVar, i, i2, 0);
    }

    private CrashlyticsReport.e.d.a.b.c l(com.google.firebase.crashlytics.h.n.e eVar, int i, int i2, int i3) {
        String str = eVar.f4509b;
        String str2 = eVar.a;
        StackTraceElement[] stackTraceElementArr = eVar.c;
        int i4 = 0;
        if (stackTraceElementArr == null) {
            stackTraceElementArr = new StackTraceElement[0];
        }
        com.google.firebase.crashlytics.h.n.e eVar2 = eVar.d;
        if (i3 >= i2) {
            com.google.firebase.crashlytics.h.n.e eVar3 = eVar2;
            while (eVar3 != null) {
                eVar3 = eVar3.d;
                i4++;
            }
        }
        CrashlyticsReport.e.d.a.b.c.AbstractC0254a abstractC0254aA = CrashlyticsReport.e.d.a.b.c.a();
        abstractC0254aA.f(str);
        abstractC0254aA.e(str2);
        abstractC0254aA.c(com.google.firebase.crashlytics.internal.model.a0.a(p(stackTraceElementArr, i)));
        abstractC0254aA.d(i4);
        if (eVar2 != null && i4 == 0) {
            abstractC0254aA.b(l(eVar2, i, i2, i3 + 1));
        }
        return abstractC0254aA.a();
    }

    private CrashlyticsReport.e.d.a.b m(CrashlyticsReport.a aVar) {
        CrashlyticsReport.e.d.a.b.AbstractC0253b abstractC0253bA = CrashlyticsReport.e.d.a.b.a();
        abstractC0253bA.b(aVar);
        abstractC0253bA.e(u());
        abstractC0253bA.c(g());
        return abstractC0253bA.a();
    }

    private CrashlyticsReport.e.d.a.b n(com.google.firebase.crashlytics.h.n.e eVar, Thread thread, int i, int i2, boolean z) {
        CrashlyticsReport.e.d.a.b.AbstractC0253b abstractC0253bA = CrashlyticsReport.e.d.a.b.a();
        abstractC0253bA.f(x(eVar, thread, i, z));
        abstractC0253bA.d(k(eVar, i, i2));
        abstractC0253bA.e(u());
        abstractC0253bA.c(g());
        return abstractC0253bA.a();
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b o(StackTraceElement stackTraceElement, CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a abstractC0260a) {
        long lineNumber = 0;
        long jMax = stackTraceElement.isNativeMethod() ? Math.max(stackTraceElement.getLineNumber(), 0L) : 0L;
        String str = stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName();
        String fileName = stackTraceElement.getFileName();
        if (!stackTraceElement.isNativeMethod() && stackTraceElement.getLineNumber() > 0) {
            lineNumber = stackTraceElement.getLineNumber();
        }
        abstractC0260a.e(jMax);
        abstractC0260a.f(str);
        abstractC0260a.b(fileName);
        abstractC0260a.d(lineNumber);
        return abstractC0260a.a();
    }

    private com.google.firebase.crashlytics.internal.model.a0<CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b> p(StackTraceElement[] stackTraceElementArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (StackTraceElement stackTraceElement : stackTraceElementArr) {
            CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.AbstractC0260a abstractC0260aA = CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0259b.a();
            abstractC0260aA.c(i);
            arrayList.add(o(stackTraceElement, abstractC0260aA));
        }
        return com.google.firebase.crashlytics.internal.model.a0.a(arrayList);
    }

    private CrashlyticsReport.e.a q() {
        CrashlyticsReport.e.a.AbstractC0249a abstractC0249aA = CrashlyticsReport.e.a.a();
        abstractC0249aA.e(this.f4540b.f());
        abstractC0249aA.g(this.c.f4516e);
        abstractC0249aA.d(this.c.f);
        abstractC0249aA.f(this.f4540b.a());
        abstractC0249aA.b(this.c.g.d());
        abstractC0249aA.c(this.c.g.e());
        return abstractC0249aA.a();
    }

    private CrashlyticsReport.e r(String str, long j) {
        CrashlyticsReport.e.b bVarA = CrashlyticsReport.e.a();
        bVarA.l(j);
        bVarA.i(str);
        bVarA.g(f);
        bVarA.b(q());
        bVarA.k(t());
        bVarA.d(s());
        bVarA.h(3);
        return bVarA.a();
    }

    private CrashlyticsReport.e.c s() {
        StatFs statFs = new StatFs(Environment.getDataDirectory().getPath());
        int iE = e();
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        long jS = CommonUtils.s();
        long blockCount = ((long) statFs.getBlockCount()) * ((long) statFs.getBlockSize());
        boolean zY = CommonUtils.y(this.a);
        int iM = CommonUtils.m(this.a);
        String str = Build.MANUFACTURER;
        String str2 = Build.PRODUCT;
        CrashlyticsReport.e.c.a aVarA = CrashlyticsReport.e.c.a();
        aVarA.b(iE);
        aVarA.f(Build.MODEL);
        aVarA.c(iAvailableProcessors);
        aVarA.h(jS);
        aVarA.d(blockCount);
        aVarA.i(zY);
        aVarA.j(iM);
        aVarA.e(str);
        aVarA.g(str2);
        return aVarA.a();
    }

    private CrashlyticsReport.e.AbstractC0262e t() {
        CrashlyticsReport.e.AbstractC0262e.a aVarA = CrashlyticsReport.e.AbstractC0262e.a();
        aVarA.d(3);
        aVarA.e(Build.VERSION.RELEASE);
        aVarA.b(Build.VERSION.CODENAME);
        aVarA.c(CommonUtils.z(this.a));
        return aVarA.a();
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0255d u() {
        CrashlyticsReport.e.d.a.b.AbstractC0255d.AbstractC0256a abstractC0256aA = CrashlyticsReport.e.d.a.b.AbstractC0255d.a();
        abstractC0256aA.d("0");
        abstractC0256aA.c("0");
        abstractC0256aA.b(0L);
        return abstractC0256aA.a();
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0257e v(Thread thread, StackTraceElement[] stackTraceElementArr) {
        return w(thread, stackTraceElementArr, 0);
    }

    private CrashlyticsReport.e.d.a.b.AbstractC0257e w(Thread thread, StackTraceElement[] stackTraceElementArr, int i) {
        CrashlyticsReport.e.d.a.b.AbstractC0257e.AbstractC0258a abstractC0258aA = CrashlyticsReport.e.d.a.b.AbstractC0257e.a();
        abstractC0258aA.d(thread.getName());
        abstractC0258aA.c(i);
        abstractC0258aA.b(com.google.firebase.crashlytics.internal.model.a0.a(p(stackTraceElementArr, i)));
        return abstractC0258aA.a();
    }

    private com.google.firebase.crashlytics.internal.model.a0<CrashlyticsReport.e.d.a.b.AbstractC0257e> x(com.google.firebase.crashlytics.h.n.e eVar, Thread thread, int i, boolean z) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(w(thread, eVar.c, i));
        if (z) {
            for (Map.Entry<Thread, StackTraceElement[]> entry : Thread.getAllStackTraces().entrySet()) {
                Thread key = entry.getKey();
                if (!key.equals(thread)) {
                    arrayList.add(v(key, this.d.a(entry.getValue())));
                }
            }
        }
        return com.google.firebase.crashlytics.internal.model.a0.a(arrayList);
    }

    public CrashlyticsReport.e.d b(CrashlyticsReport.a aVar) {
        int i = this.a.getResources().getConfiguration().orientation;
        CrashlyticsReport.e.d.b bVarA = CrashlyticsReport.e.d.a();
        bVarA.f("anr");
        bVarA.e(aVar.h());
        bVarA.b(h(i, aVar));
        bVarA.c(j(i));
        return bVarA.a();
    }

    public CrashlyticsReport.e.d c(Throwable th, Thread thread, String str, long j, int i, int i2, boolean z) {
        int i3 = this.a.getResources().getConfiguration().orientation;
        com.google.firebase.crashlytics.h.n.e eVar = new com.google.firebase.crashlytics.h.n.e(th, this.d);
        CrashlyticsReport.e.d.b bVarA = CrashlyticsReport.e.d.a();
        bVarA.f(str);
        bVarA.e(j);
        bVarA.b(i(i3, eVar, thread, i, i2, z));
        bVarA.c(j(i3));
        return bVarA.a();
    }

    public CrashlyticsReport d(String str, long j) {
        CrashlyticsReport.b bVarA = a();
        bVarA.i(r(str, j));
        return bVarA.a();
    }
}

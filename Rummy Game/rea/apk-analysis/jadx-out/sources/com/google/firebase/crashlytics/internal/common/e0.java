package com.google.firebase.crashlytics.internal.common;

import android.app.ApplicationExitInfo;
import android.content.Context;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.SortedSet;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SessionReportingCoordinator.java */
/* JADX INFO: loaded from: classes2.dex */
public class e0 {
    private final r a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.crashlytics.h.l.e f4512b;
    private final com.google.firebase.crashlytics.h.m.c c;
    private final com.google.firebase.crashlytics.h.j.e d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.crashlytics.h.j.i f4513e;

    e0(r rVar, com.google.firebase.crashlytics.h.l.e eVar, com.google.firebase.crashlytics.h.m.c cVar, com.google.firebase.crashlytics.h.j.e eVar2, com.google.firebase.crashlytics.h.j.i iVar) {
        this.a = rVar;
        this.f4512b = eVar;
        this.c = cVar;
        this.d = eVar2;
        this.f4513e = iVar;
    }

    private CrashlyticsReport.e.d a(CrashlyticsReport.e.d dVar) {
        return b(dVar, this.d, this.f4513e);
    }

    private CrashlyticsReport.e.d b(CrashlyticsReport.e.d dVar, com.google.firebase.crashlytics.h.j.e eVar, com.google.firebase.crashlytics.h.j.i iVar) {
        CrashlyticsReport.e.d.b bVarG = dVar.g();
        String strC = eVar.c();
        if (strC != null) {
            CrashlyticsReport.e.d.AbstractC0261d.a aVarA = CrashlyticsReport.e.d.AbstractC0261d.a();
            aVarA.b(strC);
            bVarG.d(aVarA.a());
        } else {
            com.google.firebase.crashlytics.h.f.f().i("No log data to include with this event.");
        }
        List<CrashlyticsReport.c> listI = i(iVar.d());
        List<CrashlyticsReport.c> listI2 = i(iVar.e());
        if (!listI.isEmpty() || !listI2.isEmpty()) {
            CrashlyticsReport.e.d.a.AbstractC0250a abstractC0250aG = dVar.b().g();
            abstractC0250aG.c(com.google.firebase.crashlytics.internal.model.a0.a(listI));
            abstractC0250aG.e(com.google.firebase.crashlytics.internal.model.a0.a(listI2));
            bVarG.b(abstractC0250aG.a());
        }
        return bVarG.a();
    }

    private static CrashlyticsReport.a c(ApplicationExitInfo applicationExitInfo) {
        String strD = null;
        try {
            InputStream traceInputStream = applicationExitInfo.getTraceInputStream();
            if (traceInputStream != null) {
                strD = d(traceInputStream);
            }
        } catch (IOException e2) {
            com.google.firebase.crashlytics.h.f.f().k("Could not get input trace in application exit info: " + applicationExitInfo.toString() + " Error: " + e2);
        }
        CrashlyticsReport.a.AbstractC0248a abstractC0248aA = CrashlyticsReport.a.a();
        abstractC0248aA.b(applicationExitInfo.getImportance());
        abstractC0248aA.d(applicationExitInfo.getProcessName());
        abstractC0248aA.f(applicationExitInfo.getReason());
        abstractC0248aA.h(applicationExitInfo.getTimestamp());
        abstractC0248aA.c(applicationExitInfo.getPid());
        abstractC0248aA.e(applicationExitInfo.getPss());
        abstractC0248aA.g(applicationExitInfo.getRss());
        abstractC0248aA.i(strD);
        return abstractC0248aA.a();
    }

    public static String d(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int i = inputStream.read(bArr);
            if (i == -1) {
                return byteArrayOutputStream.toString(StandardCharsets.UTF_8.name());
            }
            byteArrayOutputStream.write(bArr, 0, i);
        }
    }

    public static e0 e(Context context, y yVar, com.google.firebase.crashlytics.h.l.f fVar, h hVar, com.google.firebase.crashlytics.h.j.e eVar, com.google.firebase.crashlytics.h.j.i iVar, com.google.firebase.crashlytics.h.n.d dVar, com.google.firebase.crashlytics.internal.settings.h hVar2, d0 d0Var) {
        return new e0(new r(context, yVar, hVar, dVar), new com.google.firebase.crashlytics.h.l.e(fVar, hVar2), com.google.firebase.crashlytics.h.m.c.a(context, hVar2, d0Var), eVar, iVar);
    }

    private ApplicationExitInfo h(String str, List<ApplicationExitInfo> list) {
        long jM = this.f4512b.m(str);
        for (ApplicationExitInfo applicationExitInfo : list) {
            if (applicationExitInfo.getTimestamp() < jM) {
                return null;
            }
            if (applicationExitInfo.getReason() == 6) {
                return applicationExitInfo;
            }
        }
        return null;
    }

    private static List<CrashlyticsReport.c> i(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            CrashlyticsReport.c.a aVarA = CrashlyticsReport.c.a();
            aVarA.b(entry.getKey());
            aVarA.c(entry.getValue());
            arrayList.add(aVarA.a());
        }
        Collections.sort(arrayList, new Comparator() { // from class: com.google.firebase.crashlytics.internal.common.d
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return ((CrashlyticsReport.c) obj).b().compareTo(((CrashlyticsReport.c) obj2).b());
            }
        });
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean o(Task<s> task) {
        if (!task.r()) {
            com.google.firebase.crashlytics.h.f.f().l("Crashlytics report could not be enqueued to DataTransport", task.m());
            return false;
        }
        s sVarN = task.n();
        com.google.firebase.crashlytics.h.f.f().b("Crashlytics report successfully enqueued to DataTransport: " + sVarN.d());
        File fileC = sVarN.c();
        if (fileC.delete()) {
            com.google.firebase.crashlytics.h.f.f().b("Deleted report file: " + fileC.getPath());
            return true;
        }
        com.google.firebase.crashlytics.h.f.f().k("Crashlytics could not delete report file: " + fileC.getPath());
        return true;
    }

    private void p(Throwable th, Thread thread, String str, String str2, long j, boolean z) {
        this.f4512b.w(a(this.a.c(th, thread, str2, j, 4, 8, z)), str, str2.equals("crash"));
    }

    public void f(String str, List<b0> list) {
        com.google.firebase.crashlytics.h.f.f().b("SessionReportingCoordinator#finalizeSessionWithNativeEvent");
        ArrayList arrayList = new ArrayList();
        Iterator<b0> it = list.iterator();
        while (it.hasNext()) {
            CrashlyticsReport.d.b bVarC = it.next().c();
            if (bVarC != null) {
                arrayList.add(bVarC);
            }
        }
        com.google.firebase.crashlytics.h.l.e eVar = this.f4512b;
        CrashlyticsReport.d.a aVarA = CrashlyticsReport.d.a();
        aVarA.b(com.google.firebase.crashlytics.internal.model.a0.a(arrayList));
        eVar.h(str, aVarA.a());
    }

    public void g(long j, String str) {
        this.f4512b.g(str, j);
    }

    public boolean j() {
        return this.f4512b.n();
    }

    public SortedSet<String> m() {
        return this.f4512b.l();
    }

    public void n(String str, long j) {
        this.f4512b.x(this.a.d(str, j));
    }

    public void q(Throwable th, Thread thread, String str, long j) {
        com.google.firebase.crashlytics.h.f.f().i("Persisting fatal event for session " + str);
        p(th, thread, str, "crash", j, true);
    }

    public void r(Throwable th, Thread thread, String str, long j) {
        com.google.firebase.crashlytics.h.f.f().i("Persisting non-fatal event for session " + str);
        p(th, thread, str, "error", j, false);
    }

    public void s(String str, List<ApplicationExitInfo> list, com.google.firebase.crashlytics.h.j.e eVar, com.google.firebase.crashlytics.h.j.i iVar) {
        ApplicationExitInfo applicationExitInfoH = h(str, list);
        if (applicationExitInfoH == null) {
            com.google.firebase.crashlytics.h.f.f().i("No relevant ApplicationExitInfo occurred during session: " + str);
            return;
        }
        CrashlyticsReport.e.d dVarB = this.a.b(c(applicationExitInfoH));
        com.google.firebase.crashlytics.h.f.f().b("Persisting anr for session " + str);
        this.f4512b.w(b(dVarB, eVar, iVar), str, true);
    }

    public void t() {
        this.f4512b.e();
    }

    public Task<Void> u(Executor executor) {
        return v(executor, null);
    }

    public Task<Void> v(Executor executor, String str) {
        List<s> listU = this.f4512b.u();
        ArrayList arrayList = new ArrayList();
        for (s sVar : listU) {
            if (str == null || str.equals(sVar.d())) {
                arrayList.add(this.c.b(sVar, str != null).k(executor, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.crashlytics.internal.common.c
                    @Override // com.google.android.gms.tasks.a
                    public final Object a(Task task) {
                        return Boolean.valueOf(this.a.o(task));
                    }
                }));
            }
        }
        return com.google.android.gms.tasks.h.g(arrayList);
    }
}

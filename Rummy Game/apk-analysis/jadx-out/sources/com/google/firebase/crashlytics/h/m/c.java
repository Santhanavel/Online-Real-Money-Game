package com.google.firebase.crashlytics.h.m;

import android.content.Context;
import com.google.android.datatransport.runtime.t;
import com.google.android.gms.tasks.Task;
import com.google.firebase.crashlytics.internal.common.d0;
import com.google.firebase.crashlytics.internal.common.s;
import com.google.firebase.crashlytics.internal.model.CrashlyticsReport;
import com.google.firebase.crashlytics.internal.model.c0.g;
import com.google.firebase.crashlytics.internal.settings.h;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: DataTransportCrashlyticsReportSender.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final g f4503b = new g();
    private static final String c = d("hts/cahyiseot-agolai.o/1frlglgc/aclg", "tp:/rsltcrprsp.ogepscmv/ieo/eaybtho");
    private static final String d = d("AzSBpY4F0rHiHFdinTvM", "IayrSTFL9eJ69YeSUO2");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final com.google.android.datatransport.d<CrashlyticsReport, byte[]> f4504e = new com.google.android.datatransport.d() { // from class: com.google.firebase.crashlytics.h.m.a
        @Override // com.google.android.datatransport.d
        public final Object apply(Object obj) {
            return c.f4503b.E((CrashlyticsReport) obj).getBytes(Charset.forName("UTF-8"));
        }
    };
    private final d a;

    c(d dVar, com.google.android.datatransport.d<CrashlyticsReport, byte[]> dVar2) {
        this.a = dVar;
    }

    public static c a(Context context, h hVar, d0 d0Var) {
        t.f(context);
        return new c(new d(t.c().g(new com.google.android.datatransport.cct.c(c, d)).a("FIREBASE_CRASHLYTICS_REPORT", CrashlyticsReport.class, com.google.android.datatransport.b.b("json"), f4504e), hVar.b(), d0Var), f4504e);
    }

    private static String d(String str, String str2) {
        int length = str.length() - str2.length();
        if (length < 0 || length > 1) {
            throw new IllegalArgumentException("Invalid input received");
        }
        StringBuilder sb = new StringBuilder(str.length() + str2.length());
        for (int i = 0; i < str.length(); i++) {
            sb.append(str.charAt(i));
            if (str2.length() > i) {
                sb.append(str2.charAt(i));
            }
        }
        return sb.toString();
    }

    public Task<s> b(s sVar, boolean z) {
        return this.a.g(sVar, z).a();
    }
}

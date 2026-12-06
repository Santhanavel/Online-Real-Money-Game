package com.mixpanel.android.mpmetrics;

import android.os.Process;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: ExceptionHandler.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements Thread.UncaughtExceptionHandler {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static e f5052b;
    private final Thread.UncaughtExceptionHandler a = Thread.getDefaultUncaughtExceptionHandler();

    /* JADX INFO: compiled from: ExceptionHandler.java */
    class a implements g.InterfaceC0297g {
        final /* synthetic */ Throwable a;

        a(e eVar, Throwable th) {
            this.a = th;
        }

        @Override // com.mixpanel.android.mpmetrics.g.InterfaceC0297g
        public void a(g gVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("$ae_crashed_reason", this.a.toString());
                gVar.i0("$ae_crashed", jSONObject, true);
            } catch (JSONException unused) {
            }
        }
    }

    /* JADX INFO: compiled from: ExceptionHandler.java */
    class b implements g.InterfaceC0297g {
        b(e eVar) {
        }

        @Override // com.mixpanel.android.mpmetrics.g.InterfaceC0297g
        public void a(g gVar) {
            gVar.t();
        }
    }

    public e() {
        Thread.setDefaultUncaughtExceptionHandler(this);
    }

    public static void a() {
        if (f5052b == null) {
            synchronized (e.class) {
                if (f5052b == null) {
                    f5052b = new e();
                }
            }
        }
    }

    private void b() {
        try {
            Thread.sleep(400L);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        }
        Process.killProcess(Process.myPid());
        System.exit(10);
    }

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        g.n(new a(this, th));
        g.n(new b(this));
        Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.a;
        if (uncaughtExceptionHandler != null) {
            uncaughtExceptionHandler.uncaughtException(thread, th);
        } else {
            b();
        }
    }
}

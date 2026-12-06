package androidx.work.impl.background.systemalarm;

import android.content.Intent;
import androidx.lifecycle.LifecycleService;
import androidx.work.impl.utils.k;
import androidx.work.m;

/* JADX INFO: loaded from: classes.dex */
public class SystemAlarmService extends LifecycleService implements e.c {
    private static final String d = m.f("SystemAlarmService");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private e f1767b;
    private boolean c;

    private void e() {
        e eVar = new e(this);
        this.f1767b = eVar;
        eVar.m(this);
    }

    @Override // androidx.work.impl.background.systemalarm.e.c
    public void a() {
        this.c = true;
        m.c().a(d, "All commands completed in dispatcher", new Throwable[0]);
        k.a();
        stopSelf();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onCreate() {
        super.onCreate();
        e();
        this.c = false;
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public void onDestroy() {
        super.onDestroy();
        this.c = true;
        this.f1767b.j();
    }

    @Override // androidx.lifecycle.LifecycleService, android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        super.onStartCommand(intent, i, i2);
        if (this.c) {
            m.c().d(d, "Re-initializing SystemAlarmDispatcher after a request to shut-down.", new Throwable[0]);
            this.f1767b.j();
            e();
            this.c = false;
        }
        if (intent == null) {
            return 3;
        }
        this.f1767b.a(intent, i2);
        return 3;
    }
}

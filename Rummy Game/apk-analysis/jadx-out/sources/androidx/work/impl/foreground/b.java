package androidx.work.impl.foreground;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.j;
import androidx.work.impl.m.c;
import androidx.work.impl.m.d;
import androidx.work.impl.n.p;
import androidx.work.m;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: compiled from: SystemForegroundDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements c, androidx.work.impl.b {
    static final String k = m.f("SystemFgDispatcher");
    private Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private j f1789b;
    private final androidx.work.impl.utils.p.a c;
    final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    String f1790e;
    final Map<String, e> f;
    final Map<String, p> g;
    final Set<p> h;
    final d i;
    private InterfaceC0090b j;

    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    class a implements Runnable {
        final /* synthetic */ WorkDatabase a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1791b;

        a(WorkDatabase workDatabase, String str) {
            this.a = workDatabase;
            this.f1791b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            p pVarO = this.a.J().o(this.f1791b);
            if (pVarO == null || !pVarO.b()) {
                return;
            }
            synchronized (b.this.d) {
                b.this.g.put(this.f1791b, pVarO);
                b.this.h.add(pVarO);
                b.this.i.d(b.this.h);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.foreground.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SystemForegroundDispatcher.java */
    interface InterfaceC0090b {
        void b(int i, int i2, Notification notification);

        void c(int i, Notification notification);

        void d(int i);

        void stop();
    }

    b(Context context) {
        this.a = context;
        j jVarS = j.s(this.a);
        this.f1789b = jVarS;
        this.c = jVarS.x();
        this.f1790e = null;
        this.f = new LinkedHashMap();
        this.h = new HashSet();
        this.g = new HashMap();
        this.i = new d(this.a, this.c, this);
        this.f1789b.u().c(this);
    }

    public static Intent a(Context context, String str, e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_NOTIFY");
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.a());
        intent.putExtra("KEY_NOTIFICATION", eVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent c(Context context, String str, e eVar) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_START_FOREGROUND");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NOTIFICATION_ID", eVar.c());
        intent.putExtra("KEY_FOREGROUND_SERVICE_TYPE", eVar.a());
        intent.putExtra("KEY_NOTIFICATION", eVar.b());
        intent.putExtra("KEY_WORKSPEC_ID", str);
        return intent;
    }

    public static Intent e(Context context) {
        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
        intent.setAction("ACTION_STOP_FOREGROUND");
        return intent;
    }

    private void g(Intent intent) {
        m.c().d(k, String.format("Stopping foreground work for %s", intent), new Throwable[0]);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        if (stringExtra == null || TextUtils.isEmpty(stringExtra)) {
            return;
        }
        this.f1789b.m(UUID.fromString(stringExtra));
    }

    private void h(Intent intent) {
        int iA = 0;
        int intExtra = intent.getIntExtra("KEY_NOTIFICATION_ID", 0);
        int intExtra2 = intent.getIntExtra("KEY_FOREGROUND_SERVICE_TYPE", 0);
        String stringExtra = intent.getStringExtra("KEY_WORKSPEC_ID");
        Notification notification = (Notification) intent.getParcelableExtra("KEY_NOTIFICATION");
        m.c().a(k, String.format("Notifying with (id: %s, workSpecId: %s, notificationType: %s)", Integer.valueOf(intExtra), stringExtra, Integer.valueOf(intExtra2)), new Throwable[0]);
        if (notification == null || this.j == null) {
            return;
        }
        this.f.put(stringExtra, new e(intExtra, notification, intExtra2));
        if (TextUtils.isEmpty(this.f1790e)) {
            this.f1790e = stringExtra;
            this.j.b(intExtra, intExtra2, notification);
            return;
        }
        this.j.c(intExtra, notification);
        if (intExtra2 == 0 || Build.VERSION.SDK_INT < 29) {
            return;
        }
        Iterator<Map.Entry<String, e>> it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            iA |= it.next().getValue().a();
        }
        e eVar = this.f.get(this.f1790e);
        if (eVar != null) {
            this.j.b(eVar.c(), iA, eVar.b());
        }
    }

    private void i(Intent intent) {
        m.c().d(k, String.format("Started foreground service %s", intent), new Throwable[0]);
        this.c.b(new a(this.f1789b.w(), intent.getStringExtra("KEY_WORKSPEC_ID")));
    }

    @Override // androidx.work.impl.m.c
    public void b(List<String> list) {
        if (list.isEmpty()) {
            return;
        }
        for (String str : list) {
            m.c().a(k, String.format("Constraints unmet for WorkSpec %s", str), new Throwable[0]);
            this.f1789b.E(str);
        }
    }

    @Override // androidx.work.impl.b
    public void d(String str, boolean z) {
        Map.Entry<String, e> entry;
        synchronized (this.d) {
            p pVarRemove = this.g.remove(str);
            if (pVarRemove != null ? this.h.remove(pVarRemove) : false) {
                this.i.d(this.h);
            }
        }
        e eVarRemove = this.f.remove(str);
        if (str.equals(this.f1790e) && this.f.size() > 0) {
            Iterator<Map.Entry<String, e>> it = this.f.entrySet().iterator();
            Map.Entry<String, e> next = it.next();
            while (true) {
                entry = next;
                if (!it.hasNext()) {
                    break;
                } else {
                    next = it.next();
                }
            }
            this.f1790e = entry.getKey();
            if (this.j != null) {
                e value = entry.getValue();
                this.j.b(value.c(), value.a(), value.b());
                this.j.d(value.c());
            }
        }
        InterfaceC0090b interfaceC0090b = this.j;
        if (eVarRemove == null || interfaceC0090b == null) {
            return;
        }
        m.c().a(k, String.format("Removing Notification (id: %s, workSpecId: %s ,notificationType: %s)", Integer.valueOf(eVarRemove.c()), str, Integer.valueOf(eVarRemove.a())), new Throwable[0]);
        interfaceC0090b.d(eVarRemove.c());
    }

    @Override // androidx.work.impl.m.c
    public void f(List<String> list) {
    }

    void j(Intent intent) {
        m.c().d(k, "Stopping foreground service", new Throwable[0]);
        InterfaceC0090b interfaceC0090b = this.j;
        if (interfaceC0090b != null) {
            interfaceC0090b.stop();
        }
    }

    void k() {
        this.j = null;
        synchronized (this.d) {
            this.i.e();
        }
        this.f1789b.u().i(this);
    }

    void l(Intent intent) {
        String action = intent.getAction();
        if ("ACTION_START_FOREGROUND".equals(action)) {
            i(intent);
            h(intent);
        } else if ("ACTION_NOTIFY".equals(action)) {
            h(intent);
        } else if ("ACTION_CANCEL_WORK".equals(action)) {
            g(intent);
        } else if ("ACTION_STOP_FOREGROUND".equals(action)) {
            j(intent);
        }
    }

    void m(InterfaceC0090b interfaceC0090b) {
        if (this.j != null) {
            m.c().b(k, "A callback already exists.", new Throwable[0]);
        } else {
            this.j = interfaceC0090b;
        }
    }
}

package androidx.work.impl.diagnostics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.workers.DiagnosticsWorker;
import androidx.work.m;
import androidx.work.n;
import androidx.work.t;

/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsReceiver extends BroadcastReceiver {
    private static final String a = m.f("DiagnosticsRcvr");

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null) {
            return;
        }
        m.c().a(a, "Requesting diagnostics", new Throwable[0]);
        try {
            t.j(context).e(n.d(DiagnosticsWorker.class));
        } catch (IllegalStateException e2) {
            m.c().b(a, "WorkManager is not initialized", e2);
        }
    }
}

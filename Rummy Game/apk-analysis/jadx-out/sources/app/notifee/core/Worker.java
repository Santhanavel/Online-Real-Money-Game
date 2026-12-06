package app.notifee.core;

import android.content.Context;
import androidx.annotation.Keep;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;

/* JADX INFO: loaded from: classes.dex */
public class Worker extends ListenableWorker {
    public androidx.concurrent.futures.b.a<ListenableWorker.a> a;

    @Keep
    public Worker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Object a(androidx.concurrent.futures.b.a aVar) throws Exception {
        this.a = aVar;
        String strM = getInputData().m("workType");
        if (strM == null) {
            Logger.d("Worker", "received task with no input key type.");
            aVar.b(ListenableWorker.a.c());
            return "Worker.startWork operation cancelled - no input.";
        }
        if (strM.equals("app.notifee.core.BlockStateBroadcastReceiver.WORKER")) {
            Logger.d("Worker", "received task with type " + strM);
            BlockStateBroadcastReceiver.d(getInputData(), aVar);
            return "Worker.startWork operation created successfully.";
        }
        if (strM.equals("app.notifee.core.NotificationManager.TRIGGER")) {
            d1.p(getInputData(), aVar);
            return "Worker.startWork operation created successfully.";
        }
        Logger.d("Worker", "unknown work type received: " + strM);
        aVar.b(ListenableWorker.a.c());
        return "Worker.startWork operation cancelled - unknown work type.";
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        androidx.concurrent.futures.b.a<ListenableWorker.a> aVar = this.a;
        if (aVar != null) {
            aVar.b(ListenableWorker.a.a());
        }
        this.a = null;
    }

    @Override // androidx.work.ListenableWorker
    public p1.c.b.a.a.a<ListenableWorker.a> startWork() {
        return androidx.concurrent.futures.b.a(new androidx.concurrent.futures.b.c() { // from class: app.notifee.core.a0
            @Override // androidx.concurrent.futures.b.c
            public final Object a(androidx.concurrent.futures.b.a aVar) {
                return this.a.a(aVar);
            }
        });
    }
}

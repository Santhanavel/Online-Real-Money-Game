package app.notifee.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import androidx.annotation.Keep;
import androidx.work.ExistingWorkPolicy;
import androidx.work.ListenableWorker;
import app.notifee.core.event.BlockStateEvent;
import app.notifee.core.interfaces.MethodCallResult;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public class BlockStateBroadcastReceiver extends BroadcastReceiver {
    @Keep
    public BlockStateBroadcastReceiver() {
    }

    public static /* synthetic */ void b(androidx.concurrent.futures.b.a aVar, Exception exc, Void r3) {
        if (exc != null) {
            Logger.e("BlockState", "background work failed with error: ", exc);
            aVar.b(ListenableWorker.a.a());
        } else {
            Logger.v("BlockState", "background work completed successfully");
            aVar.b(ListenableWorker.a.c());
        }
    }

    public static /* synthetic */ void c(androidx.concurrent.futures.b.a aVar, c2$b.a.a.a.a.a.l.a aVar2, Exception exc, Bundle bundle) {
        if (exc == null) {
            aVar2.a(bundle);
        } else {
            Logger.e("BlockState", "Failed getting channel or channel group bundle, received error: ", exc);
            aVar.b(ListenableWorker.a.c());
        }
    }

    public static void d(androidx.work.d dVar, final androidx.concurrent.futures.b.a<ListenableWorker.a> aVar) {
        Logger.v("BlockState", "starting background work");
        final boolean zI = dVar.i("blocked", false);
        final int iK = dVar.k("type", 4);
        final c2$b.a.a.a.a.a.l.a aVar2 = new c2$b.a.a.a.a.a.l.a() { // from class: app.notifee.core.d
            @Override // c2$b.a.a.a.a.a.l.a
            public final void a(Object obj) {
                Bundle bundle = (Bundle) obj;
                c2$b.a.a.a.a.a.f.a(new BlockStateEvent(iK, bundle, zI, new MethodCallResult() { // from class: app.notifee.core.p
                    @Override // app.notifee.core.interfaces.MethodCallResult
                    public final void onComplete(Exception exc, Object obj2) {
                        BlockStateBroadcastReceiver.b(aVar, exc, (Void) obj2);
                    }
                }));
            }
        };
        if (iK == 4) {
            aVar2.a(null);
            return;
        }
        MethodCallResult<Bundle> methodCallResult = new MethodCallResult() { // from class: app.notifee.core.x
            @Override // app.notifee.core.interfaces.MethodCallResult
            public final void onComplete(Exception exc, Object obj) {
                BlockStateBroadcastReceiver.c(aVar, aVar2, exc, (Bundle) obj);
            }
        };
        String strM = dVar.m("channelOrGroupId");
        if (iK == 5) {
            Notifee.getInstance().getChannel(strM, methodCallResult);
        } else if (iK == 6) {
            Notifee.getInstance().getChannelGroup(strM, methodCallResult);
        } else {
            Logger.e("BlockState", "unknown block state work type");
            aVar.b(ListenableWorker.a.c());
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (Build.VERSION.SDK_INT >= 28 && (action = intent.getAction()) != null) {
            if (c2$b.a.a.a.a.a.e.a == null) {
                c2$b.a.a.a.a.a.e.a(context.getApplicationContext());
            }
            androidx.work.d.a aVar = new androidx.work.d.a();
            aVar.g("workType", "app.notifee.core.BlockStateBroadcastReceiver.WORKER");
            byte b2 = -1;
            int iHashCode = action.hashCode();
            if (iHashCode != 452039370) {
                if (iHashCode != 806551504) {
                    if (iHashCode == 1171977904 && action.equals("android.app.action.NOTIFICATION_CHANNEL_BLOCK_STATE_CHANGED")) {
                        b2 = 2;
                    }
                } else if (action.equals("android.app.action.NOTIFICATION_CHANNEL_GROUP_BLOCK_STATE_CHANGED")) {
                    b2 = 1;
                }
            } else if (action.equals("android.app.action.APP_BLOCK_STATE_CHANGED")) {
                b2 = 0;
            }
            if (b2 == 0) {
                aVar.f("type", 4);
            } else if (b2 == 1) {
                aVar.f("type", 6);
                String stringExtra = intent.getStringExtra("android.app.extra.NOTIFICATION_CHANNEL_GROUP_ID");
                aVar.g("channelOrGroupId", stringExtra);
                action = action + "." + stringExtra;
            } else {
                if (b2 != 2) {
                    Logger.d("BlockState", "unknown intent action received, ignoring.");
                    return;
                }
                aVar.f("type", 5);
                String stringExtra2 = intent.getStringExtra("android.app.extra.NOTIFICATION_CHANNEL_ID");
                aVar.g("channelOrGroupId", stringExtra2);
                action = action + "." + stringExtra2;
            }
            aVar.e("blocked", intent.getBooleanExtra("android.app.extra.BLOCKED_STATE", false));
            try {
                androidx.work.t.j(c2$b.a.a.a.a.a.e.a).h(action, ExistingWorkPolicy.REPLACE, new androidx.work.n.a(Worker.class).f(1L, TimeUnit.SECONDS).g(aVar.a()).b());
            } catch (IllegalStateException e2) {
                Logger.e("BlockState", "Error while calling WorkManager.getInstance", (Exception) e2);
                if (c2$b.a.a.a.a.a.e.a == null) {
                    Logger.e("BlockState", "Application Context is null");
                }
            }
            Logger.v("BlockState", "scheduled new background work with id " + action);
        }
    }
}

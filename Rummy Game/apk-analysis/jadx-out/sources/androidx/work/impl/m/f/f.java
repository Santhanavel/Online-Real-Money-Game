package androidx.work.impl.m.f;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.m;

/* JADX INFO: compiled from: StorageNotLowTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class f extends c<Boolean> {
    private static final String i = m.f("StorageNotLowTracker");

    public f(Context context, androidx.work.impl.utils.p.a aVar) {
        super(context, aVar);
    }

    @Override // androidx.work.impl.m.f.c
    public IntentFilter g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_OK");
        intentFilter.addAction("android.intent.action.DEVICE_STORAGE_LOW");
        return intentFilter;
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0049  */
    @Override // androidx.work.impl.m.f.c
    public void h(Context context, Intent intent) {
        if (intent.getAction() == null) {
            return;
        }
        byte b2 = 0;
        m.c().a(i, String.format("Received %s", intent.getAction()), new Throwable[0]);
        String action = intent.getAction();
        int iHashCode = action.hashCode();
        if (iHashCode != -1181163412) {
            if (iHashCode != -730838620 || !action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                b2 = -1;
            }
        } else if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            b2 = 1;
        } else {
            b2 = -1;
        }
        if (b2 == 0) {
            d(Boolean.TRUE);
        } else {
            if (b2 != 1) {
                return;
            }
            d(Boolean.FALSE);
        }
    }

    @Override // androidx.work.impl.m.f.d
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public Boolean b() {
        Intent intentRegisterReceiver = this.f1815b.registerReceiver(null, g());
        if (intentRegisterReceiver == null || intentRegisterReceiver.getAction() == null) {
            return Boolean.TRUE;
        }
        String action = intentRegisterReceiver.getAction();
        byte b2 = -1;
        int iHashCode = action.hashCode();
        if (iHashCode != -1181163412) {
            if (iHashCode == -730838620 && action.equals("android.intent.action.DEVICE_STORAGE_OK")) {
                b2 = 0;
            }
        } else if (action.equals("android.intent.action.DEVICE_STORAGE_LOW")) {
            b2 = 1;
        }
        if (b2 == 0) {
            return Boolean.TRUE;
        }
        if (b2 != 1) {
            return null;
        }
        return Boolean.FALSE;
    }
}

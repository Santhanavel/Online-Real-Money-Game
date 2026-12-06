package androidx.work.impl.m.f;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.work.m;

/* JADX INFO: compiled from: BatteryNotLowTracker.java */
/* JADX INFO: loaded from: classes.dex */
public class b extends c<Boolean> {
    private static final String i = m.f("BatteryNotLowTracker");

    public b(Context context, androidx.work.impl.utils.p.a aVar) {
        super(context, aVar);
    }

    @Override // androidx.work.impl.m.f.c
    public IntentFilter g() {
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.intent.action.BATTERY_OKAY");
        intentFilter.addAction("android.intent.action.BATTERY_LOW");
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
        if (iHashCode != -1980154005) {
            if (iHashCode == 490310653 && action.equals("android.intent.action.BATTERY_LOW")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
        } else if (!action.equals("android.intent.action.BATTERY_OKAY")) {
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
        Intent intentRegisterReceiver = this.f1815b.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        if (intentRegisterReceiver != null) {
            return Boolean.valueOf(intentRegisterReceiver.getIntExtra("status", -1) == 1 || ((float) intentRegisterReceiver.getIntExtra("level", -1)) / ((float) intentRegisterReceiver.getIntExtra("scale", -1)) > 0.15f);
        }
        m.c().b(i, "getInitialState - null intent received", new Throwable[0]);
        return null;
    }
}

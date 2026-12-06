package in.juspay.hypersdk.core;

import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
public interface ResultAwaitingDuiHook extends JuspayDuiHook {
    boolean onActivityResult(int i, int i2, Intent intent);
}

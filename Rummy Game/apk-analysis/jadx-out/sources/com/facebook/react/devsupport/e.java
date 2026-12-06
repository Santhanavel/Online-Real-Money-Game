package com.facebook.react.devsupport;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import com.facebook.react.R$style;

/* JADX INFO: compiled from: LogBoxDialog.java */
/* JADX INFO: loaded from: classes2.dex */
public class e extends Dialog {
    public e(Activity activity, View view) {
        super(activity, R$style.Theme_Catalyst_LogBox);
        requestWindowFeature(1);
        setContentView(view);
    }
}

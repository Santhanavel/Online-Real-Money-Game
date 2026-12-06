package com.facebook.react.devsupport;

import android.os.Handler;
import android.view.View;
import android.widget.EditText;

/* JADX INFO: compiled from: DoubleTapReloadRecognizer.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private boolean a = false;

    /* JADX INFO: compiled from: DoubleTapReloadRecognizer.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.a = false;
        }
    }

    public boolean b(int i, View view) {
        if (i == 46 && !(view instanceof EditText)) {
            if (this.a) {
                this.a = false;
                return true;
            }
            this.a = true;
            new Handler().postDelayed(new a(), 200L);
        }
        return false;
    }
}

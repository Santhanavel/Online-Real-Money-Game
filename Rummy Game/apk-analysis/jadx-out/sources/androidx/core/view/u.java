package androidx.core.view;

import android.content.Context;
import android.os.Build;
import android.view.PointerIcon;

/* JADX INFO: compiled from: PointerIconCompat.java */
/* JADX INFO: loaded from: classes.dex */
public final class u {
    private Object a;

    private u(Object obj) {
        this.a = obj;
    }

    public static u b(Context context, int i) {
        return Build.VERSION.SDK_INT >= 24 ? new u(PointerIcon.getSystemIcon(context, i)) : new u(null);
    }

    public Object a() {
        return this.a;
    }
}

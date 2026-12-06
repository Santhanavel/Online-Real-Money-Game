package defpackage;

import android.content.ContentValues;
import android.content.Context;

/* JADX INFO: loaded from: classes2.dex */
public abstract class o {
    private long a = -1;

    public long a() {
        return this.a;
    }

    public long b(Context context) {
        return c(context).d(this);
    }

    public abstract <K extends o> q<K> c(Context context);

    public abstract ContentValues d();

    public void e(long j) {
        this.a = j;
    }

    public boolean f(Context context) {
        return c(context).o(a(), d());
    }

    protected boolean g(Object obj, Object obj2) {
        if (obj == null || obj2 == null) {
            return false;
        }
        return obj.equals(obj2);
    }

    public boolean h(Context context) {
        long jA = a();
        q qVarC = c(context);
        if (jA == -1) {
            return qVarC.d(this) != -1;
        }
        return qVarC.o(a(), d());
    }

    public boolean i(Context context) {
        boolean zN = c(context).n(a());
        if (zN) {
            e(-1L);
        }
        return zN;
    }
}

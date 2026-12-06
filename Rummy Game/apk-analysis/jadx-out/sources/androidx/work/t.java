package androidx.work;

import android.annotation.SuppressLint;
import android.content.Context;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: WorkManager.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"AddedAbstractMethod"})
public abstract class t {
    protected t() {
    }

    public static t j(Context context) {
        return androidx.work.impl.j.s(context);
    }

    public static void k(Context context, a aVar) {
        androidx.work.impl.j.k(context, aVar);
    }

    public final s a(n nVar) {
        return b(Collections.singletonList(nVar));
    }

    public abstract s b(List<n> list);

    public abstract o c(String str);

    public abstract o d(String str);

    public final o e(u uVar) {
        return f(Collections.singletonList(uVar));
    }

    public abstract o f(List<? extends u> list);

    public abstract o g(String str, ExistingPeriodicWorkPolicy existingPeriodicWorkPolicy, p pVar);

    public o h(String str, ExistingWorkPolicy existingWorkPolicy, n nVar) {
        return i(str, existingWorkPolicy, Collections.singletonList(nVar));
    }

    public abstract o i(String str, ExistingWorkPolicy existingWorkPolicy, List<n> list);

    public abstract o l();
}

package androidx.activity.result;

import android.annotation.SuppressLint;

/* JADX INFO: compiled from: ActivityResultLauncher.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<I> {
    public void a(@SuppressLint({"UnknownNullness"}) I i) {
        b(i, null);
    }

    public abstract void b(@SuppressLint({"UnknownNullness"}) I i, androidx.core.app.b bVar);

    public abstract void c();
}

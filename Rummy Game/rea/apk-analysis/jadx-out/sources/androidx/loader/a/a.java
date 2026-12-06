package androidx.loader.a;

import android.os.Bundle;
import androidx.lifecycle.b0;
import androidx.lifecycle.l;
import androidx.loader.content.c;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* JADX INFO: compiled from: LoaderManager.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: androidx.loader.a.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LoaderManager.java */
    public interface InterfaceC0061a<D> {
        void a(c<D> cVar, D d);

        c<D> b(int i, Bundle bundle);

        void c(c<D> cVar);
    }

    public static <T extends l & b0> a b(T t2) {
        return new b(t2, t2.getViewModelStore());
    }

    @Deprecated
    public abstract void a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr);

    public abstract <D> c<D> c(int i, Bundle bundle, InterfaceC0061a<D> interfaceC0061a);

    public abstract void d();
}

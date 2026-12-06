package androidx.lifecycle;

import android.annotation.SuppressLint;
import android.app.Application;
import android.os.Bundle;
import androidx.savedstate.SavedStateRegistry;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;

/* JADX INFO: compiled from: SavedStateViewModelFactory.java */
/* JADX INFO: loaded from: classes.dex */
public final class w extends z.c {
    private static final Class<?>[] f = {Application.class, v.class};
    private static final Class<?>[] g = {v.class};
    private final Application a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final z.b f1425b;
    private final Bundle c;
    private final Lifecycle d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SavedStateRegistry f1426e;

    @SuppressLint({"LambdaLast"})
    public w(Application application, androidx.savedstate.b bVar, Bundle bundle) {
        this.f1426e = bVar.getSavedStateRegistry();
        this.d = bVar.getLifecycle();
        this.c = bundle;
        this.a = application;
        this.f1425b = application != null ? z.a.c(application) : z.d.b();
    }

    private static <T> Constructor<T> d(Class<T> cls, Class<?>[] clsArr) {
        for (Object obj : cls.getConstructors()) {
            Constructor<T> constructor = (Constructor<T>) obj;
            if (Arrays.equals(clsArr, constructor.getParameterTypes())) {
                return constructor;
            }
        }
        return null;
    }

    @Override // androidx.lifecycle.z.c, androidx.lifecycle.z.b
    public <T extends y> T a(Class<T> cls) {
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return (T) c(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }

    @Override // androidx.lifecycle.z.e
    void b(y yVar) {
        SavedStateHandleController.b(yVar, this.f1426e, this.d);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048 A[Catch: InvocationTargetException -> 0x005c, InstantiationException -> 0x0078, IllegalAccessException -> 0x0095, TryCatch #2 {IllegalAccessException -> 0x0095, InstantiationException -> 0x0078, InvocationTargetException -> 0x005c, blocks: (B:13:0x0030, B:15:0x0034, B:17:0x0056, B:16:0x0048), top: B:28:0x0030 }] */
    @Override // androidx.lifecycle.z.c
    public <T extends y> T c(String str, Class<T> cls) {
        T t2;
        boolean zIsAssignableFrom = a.class.isAssignableFrom(cls);
        Constructor constructorD = (!zIsAssignableFrom || this.a == null) ? d(cls, g) : d(cls, f);
        if (constructorD == null) {
            return (T) this.f1425b.a(cls);
        }
        SavedStateHandleController savedStateHandleControllerD = SavedStateHandleController.d(this.f1426e, this.d, str, this.c);
        if (zIsAssignableFrom) {
            try {
                if (this.a != null) {
                    t2 = (T) constructorD.newInstance(this.a, savedStateHandleControllerD.e());
                } else {
                    t2 = (T) constructorD.newInstance(savedStateHandleControllerD.e());
                }
            } catch (IllegalAccessException e2) {
                throw new RuntimeException("Failed to access " + cls, e2);
            } catch (InstantiationException e3) {
                throw new RuntimeException("A " + cls + " cannot be instantiated.", e3);
            } catch (InvocationTargetException e4) {
                throw new RuntimeException("An exception happened in constructor of " + cls, e4.getCause());
            }
        } else {
            t2 = (T) constructorD.newInstance(savedStateHandleControllerD.e());
        }
        t2.e("androidx.lifecycle.savedstate.vm.tag", savedStateHandleControllerD);
        return t2;
    }
}

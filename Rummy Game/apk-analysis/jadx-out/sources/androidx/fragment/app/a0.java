package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.SavedStateRegistry;

/* JADX INFO: compiled from: FragmentViewLifecycleOwner.java */
/* JADX INFO: loaded from: classes.dex */
class a0 implements androidx.lifecycle.h, androidx.savedstate.b, androidx.lifecycle.b0 {
    private final Fragment a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.lifecycle.a0 f1335b;
    private androidx.lifecycle.z.b c;
    private androidx.lifecycle.m d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private androidx.savedstate.a f1336e = null;

    a0(Fragment fragment, androidx.lifecycle.a0 a0Var) {
        this.a = fragment;
        this.f1335b = a0Var;
    }

    void a(Lifecycle.Event event) {
        this.d.h(event);
    }

    void b() {
        if (this.d == null) {
            this.d = new androidx.lifecycle.m(this);
            this.f1336e = androidx.savedstate.a.a(this);
        }
    }

    boolean c() {
        return this.d != null;
    }

    void d(Bundle bundle) {
        this.f1336e.c(bundle);
    }

    void e(Bundle bundle) {
        this.f1336e.d(bundle);
    }

    void f(Lifecycle.State state) {
        this.d.o(state);
    }

    @Override // androidx.lifecycle.h
    public androidx.lifecycle.z.b getDefaultViewModelProviderFactory() {
        androidx.lifecycle.z.b defaultViewModelProviderFactory = this.a.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.a.mDefaultFactory)) {
            this.c = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.c == null) {
            Application application = null;
            for (Context applicationContext = this.a.requireContext().getApplicationContext(); applicationContext instanceof ContextWrapper; applicationContext = ((ContextWrapper) applicationContext).getBaseContext()) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
            }
            this.c = new androidx.lifecycle.w(application, this, this.a.getArguments());
        }
        return this.c;
    }

    @Override // androidx.lifecycle.l
    public Lifecycle getLifecycle() {
        b();
        return this.d;
    }

    @Override // androidx.savedstate.b
    public SavedStateRegistry getSavedStateRegistry() {
        b();
        return this.f1336e.b();
    }

    @Override // androidx.lifecycle.b0
    public androidx.lifecycle.a0 getViewModelStore() {
        b();
        return this.f1335b;
    }
}

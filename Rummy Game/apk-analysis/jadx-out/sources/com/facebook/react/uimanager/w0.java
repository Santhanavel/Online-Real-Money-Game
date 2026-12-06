package com.facebook.react.uimanager;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: ViewManagerRegistry.java */
/* JADX INFO: loaded from: classes2.dex */
public final class w0 {
    private final Map<String, ViewManager> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x0 f3203b;

    public w0(x0 x0Var) {
        this.a = com.facebook.react.common.c.b();
        this.f3203b = x0Var;
    }

    private ViewManager b(String str) {
        ViewManager viewManagerB = this.f3203b.b(str);
        if (viewManagerB != null) {
            this.a.put(str, viewManagerB);
        }
        return viewManagerB;
    }

    public ViewManager a(String str) {
        ViewManager viewManager = this.a.get(str);
        if (viewManager != null) {
            return viewManager;
        }
        if (this.f3203b == null) {
            throw new IllegalViewOperationException("No ViewManager found for class " + str);
        }
        ViewManager viewManagerB = b(str);
        if (viewManagerB != null) {
            return viewManagerB;
        }
        throw new IllegalViewOperationException("ViewManagerResolver returned null for " + str + ", existing names are: " + this.f3203b.a());
    }

    ViewManager c(String str) {
        ViewManager viewManager = this.a.get(str);
        if (viewManager != null) {
            return viewManager;
        }
        if (this.f3203b != null) {
            return b(str);
        }
        return null;
    }

    public w0(List<ViewManager> list) {
        HashMap mapB = com.facebook.react.common.c.b();
        for (ViewManager viewManager : list) {
            mapB.put(viewManager.getName(), viewManager);
        }
        this.a = mapB;
        this.f3203b = null;
    }
}

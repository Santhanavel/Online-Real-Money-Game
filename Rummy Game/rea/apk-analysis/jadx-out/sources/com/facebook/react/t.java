package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.ModuleSpec;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.module.model.ReactModuleInfo;
import com.facebook.react.uimanager.ViewManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Provider;

/* JADX INFO: compiled from: TurboReactPackage.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class t implements o {

    /* JADX INFO: compiled from: TurboReactPackage.java */
    class a implements Iterable<ModuleHolder> {
        final /* synthetic */ Iterator a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ReactApplicationContext f3121b;

        /* JADX INFO: renamed from: com.facebook.react.t$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TurboReactPackage.java */
        class C0198a implements Iterator<ModuleHolder> {
            Map.Entry<String, ReactModuleInfo> a = null;

            C0198a() {
            }

            private void a() {
                while (a.this.a.hasNext()) {
                    Map.Entry<String, ReactModuleInfo> entry = (Map.Entry) a.this.a.next();
                    ReactModuleInfo value = entry.getValue();
                    if (!com.facebook.react.v.a.a || !value.e()) {
                        this.a = entry;
                        return;
                    }
                }
                this.a = null;
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public ModuleHolder next() {
                if (this.a == null) {
                    a();
                }
                Map.Entry<String, ReactModuleInfo> entry = this.a;
                if (entry == null) {
                    throw new NoSuchElementException("ModuleHolder not found");
                }
                a();
                String key = entry.getKey();
                ReactModuleInfo value = entry.getValue();
                a aVar = a.this;
                return new ModuleHolder(value, t.this.new b(key, aVar.f3121b));
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                if (this.a == null) {
                    a();
                }
                return this.a != null;
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Cannot remove native modules from the list");
            }
        }

        a(Iterator it, ReactApplicationContext reactApplicationContext) {
            this.a = it;
            this.f3121b = reactApplicationContext;
        }

        @Override // java.lang.Iterable
        public Iterator<ModuleHolder> iterator() {
            return new C0198a();
        }
    }

    /* JADX INFO: compiled from: TurboReactPackage.java */
    private class b implements Provider<NativeModule> {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReactApplicationContext f3123b;

        public b(String str, ReactApplicationContext reactApplicationContext) {
            this.a = str;
            this.f3123b = reactApplicationContext;
        }

        @Override // javax.inject.Provider
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public NativeModule get() {
            return t.this.c(this.a, this.f3123b);
        }
    }

    public abstract NativeModule c(String str, ReactApplicationContext reactApplicationContext);

    @Override // com.facebook.react.o
    public List<NativeModule> createNativeModules(ReactApplicationContext reactApplicationContext) {
        throw new UnsupportedOperationException("In case of TurboModules, createNativeModules is not supported. NativeModuleRegistry should instead use getModuleList or getModule method");
    }

    @Override // com.facebook.react.o
    public List<ViewManager> createViewManagers(ReactApplicationContext reactApplicationContext) {
        List<ModuleSpec> listF = f(reactApplicationContext);
        if (listF == null || listF.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<ModuleSpec> it = listF.iterator();
        while (it.hasNext()) {
            arrayList.add((ViewManager) it.next().getProvider().get());
        }
        return arrayList;
    }

    public Iterable<ModuleHolder> d(ReactApplicationContext reactApplicationContext) {
        return new a(e().a().entrySet().iterator(), reactApplicationContext);
    }

    public abstract com.facebook.react.module.model.a e();

    protected List<ModuleSpec> f(ReactApplicationContext reactApplicationContext) {
        return Collections.emptyList();
    }
}

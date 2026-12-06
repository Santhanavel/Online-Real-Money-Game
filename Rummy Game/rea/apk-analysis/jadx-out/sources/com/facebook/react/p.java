package com.facebook.react;

import com.facebook.react.bridge.ModuleHolder;
import com.facebook.react.bridge.NativeModule;
import com.facebook.react.bridge.ReactApplicationContext;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: ReactPackageHelper.java */
/* JADX INFO: loaded from: classes2.dex */
public class p {

    /* JADX INFO: compiled from: ReactPackageHelper.java */
    static class a implements Iterable<ModuleHolder> {
        final /* synthetic */ List a;

        /* JADX INFO: renamed from: com.facebook.react.p$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ReactPackageHelper.java */
        class C0197a implements Iterator<ModuleHolder> {
            int a = 0;

            C0197a() {
            }

            @Override // java.util.Iterator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public ModuleHolder next() {
                List list = a.this.a;
                int i = this.a;
                this.a = i + 1;
                return new ModuleHolder((NativeModule) list.get(i));
            }

            @Override // java.util.Iterator
            public boolean hasNext() {
                return this.a < a.this.a.size();
            }

            @Override // java.util.Iterator
            public void remove() {
                throw new UnsupportedOperationException("Cannot remove methods ");
            }
        }

        a(List list) {
            this.a = list;
        }

        @Override // java.lang.Iterable
        public Iterator<ModuleHolder> iterator() {
            return new C0197a();
        }
    }

    public static Iterable<ModuleHolder> a(o oVar, ReactApplicationContext reactApplicationContext, k kVar) {
        p1.b.d.d.a.b("ReactNative", oVar.getClass().getSimpleName() + " is not a LazyReactPackage, falling back to old version.");
        return new a(oVar instanceof m ? ((m) oVar).a(reactApplicationContext, kVar) : oVar.createNativeModules(reactApplicationContext));
    }
}

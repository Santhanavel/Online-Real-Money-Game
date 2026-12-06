package com.google.android.play.core.assetpacks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: loaded from: classes2.dex */
final class p implements j3 {
    private static final com.google.android.play.core.internal.g f = new com.google.android.play.core.internal.g("AssetPackServiceImpl");
    private static final Intent g = new Intent("com.google.android.play.core.assetmoduleservice.BIND_ASSET_MODULE_SERVICE").setPackage("com.android.vending");
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w0 f4340b;
    private com.google.android.play.core.internal.q<com.google.android.play.core.internal.q1> c;
    private com.google.android.play.core.internal.q<com.google.android.play.core.internal.q1> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final AtomicBoolean f4341e = new AtomicBoolean();

    p(Context context, w0 w0Var) {
        this.a = context.getPackageName();
        this.f4340b = w0Var;
        if (com.google.android.play.core.internal.r0.a(context)) {
            this.c = new com.google.android.play.core.internal.q<>(com.google.android.play.core.splitcompat.q.c(context), f, "AssetPackService", g, k3.a);
            this.d = new com.google.android.play.core.internal.q<>(com.google.android.play.core.splitcompat.q.c(context), f, "AssetPackService-keepAlive", g, l3.a);
        }
        f.a("AssetPackService initiated.", new Object[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle h(int i, String str) {
        Bundle bundleI = i(i);
        bundleI.putString("module_name", str);
        return bundleI;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle i(int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("session_id", i);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle j() {
        Bundle bundle = new Bundle();
        bundle.putInt("playcore_version_code", 10900);
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(0);
        arrayList.add(1);
        bundle.putIntegerArrayList("supported_compression_formats", arrayList);
        bundle.putIntegerArrayList("supported_patch_formats", new ArrayList<>());
        return bundle;
    }

    static /* synthetic */ ArrayList k(Collection collection) {
        ArrayList arrayList = new ArrayList(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Bundle bundle = new Bundle();
            bundle.putString("module_name", str);
            arrayList.add(bundle);
        }
        return arrayList;
    }

    static /* synthetic */ Bundle m(Map map) {
        Bundle bundleJ = j();
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (Map.Entry entry : map.entrySet()) {
            Bundle bundle = new Bundle();
            bundle.putString("installed_asset_module_name", (String) entry.getKey());
            bundle.putLong("installed_asset_module_version", ((Long) entry.getValue()).longValue());
            arrayList.add(bundle);
        }
        bundleJ.putParcelableArrayList("installed_asset_module", arrayList);
        return bundleJ;
    }

    static /* synthetic */ Bundle q(int i, String str, String str2, int i2) {
        Bundle bundleH = h(i, str);
        bundleH.putString("slice_id", str2);
        bundleH.putInt("chunk_number", i2);
        return bundleH;
    }

    static /* synthetic */ List u(p pVar, List list) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AssetPackState next = b.b((Bundle) it.next(), pVar.f4340b).e().values().iterator().next();
            if (next == null) {
                f.b("onGetSessionStates: Bundle contained no pack.", new Object[0]);
            }
            if (u1.d(next.g())) {
                arrayList.add(next.f());
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void x(int i, String str, int i2) {
        if (this.c == null) {
            throw new s0("The Play Store app is not installed or is an unofficial version.", i);
        }
        f.d("notifyModuleCompleted", new Object[0]);
        com.google.android.play.core.tasks.p pVar = new com.google.android.play.core.tasks.p();
        this.c.a(new g(this, pVar, i, str, pVar, i2));
    }

    private static <T> com.google.android.play.core.tasks.d<T> y() {
        f.b("onError(%d)", -11);
        return com.google.android.play.core.tasks.f.c(new AssetPackException(-11));
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final synchronized void a() {
        if (this.d == null) {
            f.e("Keep alive connection manager is not initialized.", new Object[0]);
            return;
        }
        f.d("keepAlive", new Object[0]);
        if (!this.f4341e.compareAndSet(false, true)) {
            f.d("Service is already kept alive.", new Object[0]);
        } else {
            com.google.android.play.core.tasks.p pVar = new com.google.android.play.core.tasks.p();
            this.d.a(new j(this, pVar, pVar));
        }
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void b(int i) {
        if (this.c == null) {
            throw new s0("The Play Store app is not installed or is an unofficial version.", i);
        }
        f.d("notifySessionFailed", new Object[0]);
        com.google.android.play.core.tasks.p pVar = new com.google.android.play.core.tasks.p();
        this.c.a(new h(this, pVar, i, pVar));
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void c(int i, String str, String str2, int i2) {
        if (this.c == null) {
            throw new s0("The Play Store app is not installed or is an unofficial version.", i);
        }
        f.d("notifyChunkTransferred", new Object[0]);
        com.google.android.play.core.tasks.p pVar = new com.google.android.play.core.tasks.p();
        this.c.a(new f(this, pVar, i, str, str2, i2, pVar));
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void d(int i, String str) {
        x(i, str, 10);
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final com.google.android.play.core.tasks.d<ParcelFileDescriptor> e(int i, String str, String str2, int i2) {
        if (this.c == null) {
            return y();
        }
        f.d("getChunkFileDescriptor(%s, %s, %d, session=%d)", str, str2, Integer.valueOf(i2), Integer.valueOf(i));
        com.google.android.play.core.tasks.p pVar = new com.google.android.play.core.tasks.p();
        this.c.a(new i(this, pVar, i, str, str2, i2, pVar));
        return pVar.c();
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final com.google.android.play.core.tasks.d<List<String>> f(Map<String, Long> map) {
        if (this.c == null) {
            return y();
        }
        f.d("syncPacks", new Object[0]);
        com.google.android.play.core.tasks.p pVar = new com.google.android.play.core.tasks.p();
        this.c.a(new e(this, pVar, map, pVar));
        return pVar.c();
    }

    @Override // com.google.android.play.core.assetpacks.j3
    public final void g(List<String> list) {
        if (this.c == null) {
            return;
        }
        f.d("cancelDownloads(%s)", list);
        com.google.android.play.core.tasks.p pVar = new com.google.android.play.core.tasks.p();
        this.c.a(new d(this, pVar, list, pVar));
    }
}

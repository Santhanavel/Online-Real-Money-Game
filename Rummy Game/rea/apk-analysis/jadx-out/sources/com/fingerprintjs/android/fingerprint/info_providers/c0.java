package com.fingerprintjs.android.fingerprint.info_providers;

import android.annotation.SuppressLint;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: PackageManagerInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 implements b0 {
    private final PackageManager a;

    /* JADX INFO: compiled from: PackageManagerInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends a0>> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<a0> c() {
            List<ApplicationInfo> installedApplications = c0.this.a.getInstalledApplications(128);
            kotlin.u.d.l.d(installedApplications, "packageManager\n                .getInstalledApplications(PackageManager.GET_META_DATA)");
            ArrayList arrayList = new ArrayList(kotlin.collections.p.r(installedApplications, 10));
            Iterator<T> it = installedApplications.iterator();
            while (it.hasNext()) {
                String str = ((ApplicationInfo) it.next()).packageName;
                kotlin.u.d.l.d(str, "it.packageName");
                arrayList.add(new a0(str));
            }
            return arrayList;
        }
    }

    /* JADX INFO: compiled from: PackageManagerInfoProvider.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends a0>> {
        b() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<a0> c() {
            List<ApplicationInfo> installedApplications = c0.this.a.getInstalledApplications(128);
            kotlin.u.d.l.d(installedApplications, "packageManager\n                .getInstalledApplications(PackageManager.GET_META_DATA)");
            ArrayList arrayList = new ArrayList();
            for (Object obj : installedApplications) {
                String str = ((ApplicationInfo) obj).sourceDir;
                kotlin.u.d.l.d(str, "it.sourceDir");
                if (kotlin.text.q.G(str, "/system/", false, 2, null)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(kotlin.collections.p.r(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str2 = ((ApplicationInfo) it.next()).packageName;
                kotlin.u.d.l.d(str2, "it.packageName");
                arrayList2.add(new a0(str2));
            }
            return arrayList2;
        }
    }

    public c0(PackageManager packageManager) {
        kotlin.u.d.l.e(packageManager, "packageManager");
        this.a = packageManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.b0
    @SuppressLint({"QueryPermissionsNeeded"})
    public List<a0> a() {
        return (List) com.fingerprintjs.android.fingerprint.j.a.a(new b(), kotlin.collections.o.i());
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.b0
    @SuppressLint({"QueryPermissionsNeeded"})
    public List<a0> b() {
        return (List) com.fingerprintjs.android.fingerprint.j.a.a(new a(), kotlin.collections.o.i());
    }
}

package com.fingerprintjs.android.fingerprint.info_providers;

import android.app.KeyguardManager;
import android.app.admin.DevicePolicyManager;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DeviceSecurityInfoProvider.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class m implements l {
    private final DevicePolicyManager a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KeyguardManager f3250b;

    /* JADX INFO: compiled from: DeviceSecurityInfoProvider.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.a<String> {
        a() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final String c() {
            return n.b(m.this.a.getStorageEncryptionStatus());
        }
    }

    /* JADX INFO: compiled from: DeviceSecurityInfoProvider.kt */
    static final class b extends kotlin.u.d.m implements kotlin.u.c.a<Boolean> {
        b() {
            super(0);
        }

        public final boolean a() {
            return m.this.f3250b.isKeyguardSecure();
        }

        @Override // kotlin.u.c.a
        public /* bridge */ /* synthetic */ Boolean c() {
            return Boolean.valueOf(a());
        }
    }

    /* JADX INFO: compiled from: DeviceSecurityInfoProvider.kt */
    static final class c extends kotlin.u.d.m implements kotlin.u.c.a<List<? extends kotlin.k<? extends String, ? extends String>>> {
        public static final c a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final List<kotlin.k<String, String>> c() {
            Provider[] providers = Security.getProviders();
            kotlin.u.d.l.d(providers, "getProviders()");
            ArrayList arrayList = new ArrayList(providers.length);
            for (Provider provider : providers) {
                String name = provider.getName();
                String info = provider.getInfo();
                if (info == null) {
                    info = "";
                }
                arrayList.add(new kotlin.k(name, info));
            }
            return arrayList;
        }
    }

    public m(DevicePolicyManager devicePolicyManager, KeyguardManager keyguardManager) {
        kotlin.u.d.l.e(devicePolicyManager, "devicePolicyManager");
        kotlin.u.d.l.e(keyguardManager, "keyguardManager");
        this.a = devicePolicyManager;
        this.f3250b = keyguardManager;
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.l
    public String a() {
        return (String) com.fingerprintjs.android.fingerprint.j.a.a(new a(), "");
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.l
    public List<kotlin.k<String, String>> b() {
        return (List) com.fingerprintjs.android.fingerprint.j.a.a(c.a, kotlin.collections.o.i());
    }

    @Override // com.fingerprintjs.android.fingerprint.info_providers.l
    public boolean c() {
        return ((Boolean) com.fingerprintjs.android.fingerprint.j.a.a(new b(), Boolean.FALSE)).booleanValue();
    }
}

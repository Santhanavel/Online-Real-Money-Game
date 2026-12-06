package com.google.android.gms.measurement.internal;

import android.util.Pair;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.google.android.gms.internal.measurement.rb;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class o9 extends ha {
    private final Map d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f3962e;
    private boolean f;
    private long g;
    public final q4 h;
    public final q4 i;
    public final q4 j;
    public final q4 k;
    public final q4 l;

    o9(ua uaVar) {
        super(uaVar);
        this.d = new HashMap();
        u4 u4VarF = this.a.F();
        u4VarF.getClass();
        this.h = new q4(u4VarF, "last_delete_stale", 0L);
        u4 u4VarF2 = this.a.F();
        u4VarF2.getClass();
        this.i = new q4(u4VarF2, "backoff", 0L);
        u4 u4VarF3 = this.a.F();
        u4VarF3.getClass();
        this.j = new q4(u4VarF3, "last_upload", 0L);
        u4 u4VarF4 = this.a.F();
        u4VarF4.getClass();
        this.k = new q4(u4VarF4, "last_upload_attempt", 0L);
        u4 u4VarF5 = this.a.F();
        u4VarF5.getClass();
        this.l = new q4(u4VarF5, "midnight_offset", 0L);
    }

    @Override // com.google.android.gms.measurement.internal.ha
    protected final boolean l() {
        return false;
    }

    @Deprecated
    final Pair m(String str) {
        n9 n9Var;
        h();
        long jC = this.a.c().c();
        rb.b();
        if (this.a.z().B(null, r3.p0)) {
            n9 n9Var2 = (n9) this.d.get(str);
            if (n9Var2 != null && jC < n9Var2.c) {
                return new Pair(n9Var2.a, Boolean.valueOf(n9Var2.f3953b));
            }
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
            long jR = jC + this.a.z().r(str, r3.f3989b);
            try {
                AdvertisingIdClient.a advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.a.f());
                if (advertisingIdInfo == null) {
                    return new Pair("", Boolean.FALSE);
                }
                String strA = advertisingIdInfo.a();
                n9Var = strA != null ? new n9(strA, advertisingIdInfo.b(), jR) : new n9("", advertisingIdInfo.b(), jR);
                this.d.put(str, n9Var);
                AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
                return new Pair(n9Var.a, Boolean.valueOf(n9Var.f3953b));
            } catch (Exception e2) {
                this.a.b().q().b("Unable to get advertising id", e2);
                n9Var = new n9("", false, jR);
            }
        } else {
            String str2 = this.f3962e;
            if (str2 != null && jC < this.g) {
                return new Pair(str2, Boolean.valueOf(this.f));
            }
            this.g = jC + this.a.z().r(str, r3.f3989b);
            AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(true);
            try {
                AdvertisingIdClient.a advertisingIdInfo2 = AdvertisingIdClient.getAdvertisingIdInfo(this.a.f());
                if (advertisingIdInfo2 == null) {
                    return new Pair("", Boolean.FALSE);
                }
                this.f3962e = "";
                String strA2 = advertisingIdInfo2.a();
                if (strA2 != null) {
                    this.f3962e = strA2;
                }
                this.f = advertisingIdInfo2.b();
                AdvertisingIdClient.setShouldSkipGmsCoreVersionCheck(false);
                return new Pair(this.f3962e, Boolean.valueOf(this.f));
            } catch (Exception e3) {
                this.a.b().q().b("Unable to get advertising id", e3);
                this.f3962e = "";
            }
        }
    }

    final Pair n(String str, i iVar) {
        return iVar.i(zzah.AD_STORAGE) ? m(str) : new Pair("", Boolean.FALSE);
    }

    @Deprecated
    final String o(String str) {
        h();
        String str2 = (String) m(str).first;
        MessageDigest messageDigestT = cb.t();
        if (messageDigestT == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestT.digest(str2.getBytes())));
    }
}

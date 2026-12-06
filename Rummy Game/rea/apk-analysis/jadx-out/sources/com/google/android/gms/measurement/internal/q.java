package com.google.android.gms.measurement.internal;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AuthenticatorException;
import android.accounts.OperationCanceledException;
import com.xiaomi.mipush.sdk.Constants;
import java.io.IOException;
import java.util.Calendar;
import java.util.Locale;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q extends l6 {
    private long c;
    private String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AccountManager f3973e;
    private Boolean f;
    private long g;

    q(q5 q5Var) {
        super(q5Var);
    }

    @Override // com.google.android.gms.measurement.internal.l6
    protected final boolean j() {
        Calendar calendar = Calendar.getInstance();
        this.c = TimeUnit.MINUTES.convert(calendar.get(15) + calendar.get(16), TimeUnit.MILLISECONDS);
        Locale locale = Locale.getDefault();
        this.d = locale.getLanguage().toLowerCase(Locale.ENGLISH) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + locale.getCountry().toLowerCase(Locale.ENGLISH);
        return false;
    }

    final long o() {
        h();
        return this.g;
    }

    public final long p() {
        k();
        return this.c;
    }

    public final String q() {
        k();
        return this.d;
    }

    final void r() {
        h();
        this.f = null;
        this.g = 0L;
    }

    final boolean s() {
        h();
        long jA = this.a.c().a();
        if (jA - this.g > 86400000) {
            this.f = null;
        }
        Boolean bool = this.f;
        if (bool != null) {
            return bool.booleanValue();
        }
        if (androidx.core.content.b.a(this.a.f(), "android.permission.GET_ACCOUNTS") != 0) {
            this.a.b().y().a("Permission error checking for dasher/unicorn accounts");
            this.g = jA;
            this.f = Boolean.FALSE;
            return false;
        }
        if (this.f3973e == null) {
            this.f3973e = AccountManager.get(this.a.f());
        }
        try {
            Account[] result = this.f3973e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_HOSTED"}, null, null).getResult();
            if (result != null && result.length > 0) {
                this.f = Boolean.TRUE;
                this.g = jA;
                return true;
            }
            Account[] result2 = this.f3973e.getAccountsByTypeAndFeatures("com.google", new String[]{"service_uca"}, null, null).getResult();
            if (result2 != null && result2.length > 0) {
                this.f = Boolean.TRUE;
                this.g = jA;
                return true;
            }
            this.g = jA;
            this.f = Boolean.FALSE;
            return false;
        } catch (AuthenticatorException | OperationCanceledException | IOException e2) {
            this.a.b().t().b("Exception checking account types", e2);
        }
    }
}

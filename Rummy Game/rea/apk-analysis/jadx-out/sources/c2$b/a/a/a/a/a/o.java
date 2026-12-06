package c2$b.a.a.a.a.a;

import android.os.Bundle;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes4.dex */
public class o {
    public Bundle a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1932b;
    public TimeUnit c;
    public Boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Boolean f1933e;
    public String f;
    public Long g;

    public o(Bundle bundle) {
        this.f1932b = -1;
        this.c = null;
        Boolean bool = Boolean.FALSE;
        this.d = bool;
        this.f1933e = bool;
        this.f = null;
        this.g = null;
        this.a = bundle;
        if (bundle.containsKey("repeatFrequency")) {
            Double dValueOf = Double.valueOf(this.a.getDouble("repeatFrequency"));
            this.g = Long.valueOf((long) this.a.getDouble(PaymentConstants.TIMESTAMP));
            int iIntValue = dValueOf.intValue();
            if (iIntValue == 0) {
                this.f1932b = 1;
                this.c = TimeUnit.HOURS;
                this.f = "HOURLY";
            } else if (iIntValue == 1) {
                this.f1932b = 1;
                this.c = TimeUnit.DAYS;
                this.f = "DAILY";
            } else if (iIntValue == 2) {
                this.f1932b = 7;
                this.c = TimeUnit.DAYS;
                this.f = "WEEKLY";
            }
        }
        if (this.a.containsKey("alarmManager")) {
            this.d = Boolean.TRUE;
            Bundle bundle2 = this.a.getBundle("alarmManager");
            if (bundle2.containsKey("allowWhileIdle")) {
                this.f1933e = Boolean.valueOf(bundle2.getBoolean("allowWhileIdle"));
            }
        }
    }
}

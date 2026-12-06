package app.notifee.core.model;

import android.os.Bundle;
import app.notifee.core.KeepForSdk;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Objects;

/* JADX INFO: loaded from: classes.dex */
@KeepForSdk
public class NotificationModel {
    public Bundle a;

    public NotificationModel(Bundle bundle) {
        this.a = bundle;
    }

    public NotificationAndroidModel a() {
        return NotificationAndroidModel.fromBundle(this.a.getBundle(PaymentConstants.SubCategory.LifeCycle.ANDROID));
    }

    public Integer b() {
        return Integer.valueOf(c().hashCode());
    }

    public String c() {
        return (String) Objects.requireNonNull(this.a.getString("id"));
    }

    @KeepForSdk
    public Bundle toBundle() {
        return (Bundle) this.a.clone();
    }
}

package b;

import com.amazon.identity.auth.device.api.authorization.Region;
import com.amazon.identity.auth.device.api.authorization.d;
import com.amazon.identity.auth.device.api.authorization.e;

/* JADX INFO: loaded from: classes.dex */
public final class a {
    public static final Region a = Region.EU;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final d[] f1910b;

    static {
        d[] dVarArr = {e.a("payments::conduct_silentpay"), e.a("profile:user_id")};
        f1910b = dVarArr;
        d dVar = dVarArr[0];
        d dVar2 = dVarArr[1];
        e.a("prime:benefit_status");
    }
}

package defpackage;

import com.amazon.identity.auth.device.api.authorization.Region;

/* JADX INFO: loaded from: classes3.dex */
public final class o2 {
    public static Region a(String str) {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException("regionString cannot be null or empty");
        }
        if ("AUTO".equals(str)) {
            return Region.AUTO;
        }
        if ("NA".equals(str)) {
            return Region.NA;
        }
        if ("EU".equals(str)) {
            return Region.EU;
        }
        if ("FE".equals(str)) {
            return Region.FE;
        }
        throw new IllegalArgumentException("Undefined region for string: " + str);
    }
}

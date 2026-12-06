package com.google.firebase.messaging;

import android.os.Bundle;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: Constants.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i0 {
    public static final long a = TimeUnit.MINUTES.toMillis(3);

    /* JADX INFO: compiled from: Constants.java */
    public static final class a {
        public static u.b.a<String, String> a(Bundle bundle) {
            u.b.a<String, String> aVar = new u.b.a<>();
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals(PushMessageHelper.MESSAGE_TYPE) && !str.equals("collapse_key")) {
                        aVar.put(str, str2);
                    }
                }
            }
            return aVar;
        }
    }
}

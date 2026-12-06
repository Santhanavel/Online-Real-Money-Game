package com.facebook.react.devsupport;

import android.content.Context;
import java.util.Map;

/* JADX INFO: compiled from: DevSupportManagerFactory.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    public static com.facebook.react.devsupport.interfaces.d a(Context context, f fVar, String str, boolean z, g gVar, com.facebook.react.devsupport.interfaces.a aVar, int i, Map<String, Object> map) {
        if (!z) {
            return new c();
        }
        try {
            return (com.facebook.react.devsupport.interfaces.d) Class.forName("com.facebook.react.devsupport.DevSupportManagerImpl").getConstructor(Context.class, f.class, String.class, Boolean.TYPE, g.class, com.facebook.react.devsupport.interfaces.a.class, Integer.TYPE, Map.class).newInstance(context, fVar, str, Boolean.TRUE, gVar, aVar, Integer.valueOf(i), map);
        } catch (Exception e2) {
            throw new RuntimeException("Requested enabled DevSupportManager, but DevSupportManagerImpl class was not found or could not be created", e2);
        }
    }
}

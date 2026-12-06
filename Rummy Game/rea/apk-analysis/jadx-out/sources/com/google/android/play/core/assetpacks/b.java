package com.google.android.play.core.assetpacks;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b {
    public static b a(long j, Map<String, AssetPackState> map) {
        return new g0(j, map);
    }

    public static b b(Bundle bundle, w0 w0Var) {
        return c(bundle, w0Var, new ArrayList());
    }

    public static b c(Bundle bundle, w0 w0Var, List<String> list) {
        return d(bundle, w0Var, list, z.a);
    }

    private static b d(Bundle bundle, w0 w0Var, List<String> list, x xVar) {
        ArrayList<String> stringArrayList = bundle.getStringArrayList("pack_names");
        HashMap map = new HashMap();
        int size = stringArrayList.size();
        for (int i = 0; i < size; i++) {
            String str = stringArrayList.get(i);
            map.put(str, AssetPackState.d(bundle, str, w0Var, xVar));
        }
        for (String str2 : list) {
            map.put(str2, AssetPackState.b(str2, 4, 0, 0L, 0L, 0.0d, 1));
        }
        return a(bundle.getLong("total_bytes_to_download"), map);
    }

    public abstract Map<String, AssetPackState> e();

    public abstract long f();
}

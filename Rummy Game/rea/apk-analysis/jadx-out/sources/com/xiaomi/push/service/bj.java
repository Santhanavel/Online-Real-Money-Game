package com.xiaomi.push.service;

import com.xiaomi.push.dt;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class bj {
    public static dt a(dt dtVar) {
        Map<String, String> map;
        if (dtVar != null && (map = dtVar.f360b) != null) {
            map.remove("score_info");
        }
        return dtVar;
    }
}

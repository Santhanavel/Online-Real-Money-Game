package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.u;
import org.json.JSONObject;

/* JADX INFO: compiled from: DefaultSettingsJsonTransform.java */
/* JADX INFO: loaded from: classes2.dex */
class b implements g {
    b() {
    }

    static d b(u uVar) {
        return new d(uVar.getCurrentTimeMillis() + ((long) 3600000), new d.b(8, 4), new d.a(true, false), 0, 3600, 10.0d, 1.2d, 60);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.g
    public d a(u uVar, JSONObject jSONObject) {
        return b(uVar);
    }
}

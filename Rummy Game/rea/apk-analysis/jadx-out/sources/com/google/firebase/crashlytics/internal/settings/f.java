package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.u;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: SettingsJsonParser.java */
/* JADX INFO: loaded from: classes2.dex */
public class f {
    private final u a;

    f(u uVar) {
        this.a = uVar;
    }

    private static g a(int i) {
        if (i == 3) {
            return new k();
        }
        com.google.firebase.crashlytics.h.f.f().d("Could not determine SettingsJsonTransform for settings version " + i + ". Using default settings values.");
        return new b();
    }

    public d b(JSONObject jSONObject) throws JSONException {
        return a(jSONObject.getInt("settings_version")).a(this.a, jSONObject);
    }
}

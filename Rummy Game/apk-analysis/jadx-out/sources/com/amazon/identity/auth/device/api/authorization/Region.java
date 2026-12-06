package com.amazon.identity.auth.device.api.authorization;

/* JADX INFO: loaded from: classes.dex */
public enum Region {
    AUTO("AUTO"),
    NA("NA"),
    EU("EU"),
    FE("FE");


    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f25a;

    Region(String str) {
        this.f25a = str;
    }

    public String getStringValue() {
        return this.f25a;
    }
}

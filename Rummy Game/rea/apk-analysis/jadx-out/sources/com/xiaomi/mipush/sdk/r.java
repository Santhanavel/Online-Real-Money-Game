package com.xiaomi.mipush.sdk;

import android.text.TextUtils;

/* JADX INFO: loaded from: classes3.dex */
class r {
    int a = 0;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f78a = "";

    public boolean equals(Object obj) {
        if (obj == null || !(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return !TextUtils.isEmpty(rVar.f78a) && rVar.f78a.equals(this.f78a);
    }
}

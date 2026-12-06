package com.appsflyer.internal;

/* JADX INFO: loaded from: classes.dex */
public class be {
    public final long AFInAppEventParameterName;

    public be(long j) {
        this.AFInAppEventParameterName = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && be.class == obj.getClass() && this.AFInAppEventParameterName == ((be) obj).AFInAppEventParameterName;
    }

    public int hashCode() {
        long j = this.AFInAppEventParameterName;
        return (int) (j ^ (j >>> 32));
    }
}

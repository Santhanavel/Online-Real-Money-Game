package com.gameskraft.fraudsdk;

import androidx.annotation.Keep;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FraudDetectionBootup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class HMAC_DATA_TYPE {
    private String hmac;
    private String raw;

    /* JADX WARN: Multi-variable type inference failed */
    public HMAC_DATA_TYPE() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public HMAC_DATA_TYPE(String str, String str2) {
        this.hmac = str;
        this.raw = str2;
    }

    public static /* synthetic */ HMAC_DATA_TYPE copy$default(HMAC_DATA_TYPE hmac_data_type, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = hmac_data_type.hmac;
        }
        if ((i & 2) != 0) {
            str2 = hmac_data_type.raw;
        }
        return hmac_data_type.copy(str, str2);
    }

    public final String component1() {
        return this.hmac;
    }

    public final String component2() {
        return this.raw;
    }

    public final HMAC_DATA_TYPE copy(String str, String str2) {
        return new HMAC_DATA_TYPE(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HMAC_DATA_TYPE)) {
            return false;
        }
        HMAC_DATA_TYPE hmac_data_type = (HMAC_DATA_TYPE) obj;
        return l.a(this.hmac, hmac_data_type.hmac) && l.a(this.raw, hmac_data_type.raw);
    }

    public final String getHmac() {
        return this.hmac;
    }

    public final String getRaw() {
        return this.raw;
    }

    public int hashCode() {
        String str = this.hmac;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.raw;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setHmac(String str) {
        this.hmac = str;
    }

    public final void setRaw(String str) {
        this.raw = str;
    }

    public String toString() {
        return "HMAC_DATA_TYPE(hmac=" + ((Object) this.hmac) + ", raw=" + ((Object) this.raw) + ')';
    }

    public /* synthetic */ HMAC_DATA_TYPE(String str, String str2, int i, g gVar) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}

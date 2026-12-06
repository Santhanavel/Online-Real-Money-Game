package com.gameskraft.fraudsdk;

import androidx.annotation.Keep;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FraudDetectionBootup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class EMULATOR_PARAMETERS_TYPE {
    private String brand;
    private String device;
    private String fingerprint;
    private String host;
    private String manufacturer;
    private String model;
    private String product;

    public EMULATOR_PARAMETERS_TYPE(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        this.fingerprint = str;
        this.manufacturer = str2;
        this.product = str3;
        this.brand = str4;
        this.model = str5;
        this.host = str6;
        this.device = str7;
    }

    public static /* synthetic */ EMULATOR_PARAMETERS_TYPE copy$default(EMULATOR_PARAMETERS_TYPE emulator_parameters_type, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, Object obj) {
        if ((i & 1) != 0) {
            str = emulator_parameters_type.fingerprint;
        }
        if ((i & 2) != 0) {
            str2 = emulator_parameters_type.manufacturer;
        }
        String str8 = str2;
        if ((i & 4) != 0) {
            str3 = emulator_parameters_type.product;
        }
        String str9 = str3;
        if ((i & 8) != 0) {
            str4 = emulator_parameters_type.brand;
        }
        String str10 = str4;
        if ((i & 16) != 0) {
            str5 = emulator_parameters_type.model;
        }
        String str11 = str5;
        if ((i & 32) != 0) {
            str6 = emulator_parameters_type.host;
        }
        String str12 = str6;
        if ((i & 64) != 0) {
            str7 = emulator_parameters_type.device;
        }
        return emulator_parameters_type.copy(str, str8, str9, str10, str11, str12, str7);
    }

    public final String component1() {
        return this.fingerprint;
    }

    public final String component2() {
        return this.manufacturer;
    }

    public final String component3() {
        return this.product;
    }

    public final String component4() {
        return this.brand;
    }

    public final String component5() {
        return this.model;
    }

    public final String component6() {
        return this.host;
    }

    public final String component7() {
        return this.device;
    }

    public final EMULATOR_PARAMETERS_TYPE copy(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new EMULATOR_PARAMETERS_TYPE(str, str2, str3, str4, str5, str6, str7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EMULATOR_PARAMETERS_TYPE)) {
            return false;
        }
        EMULATOR_PARAMETERS_TYPE emulator_parameters_type = (EMULATOR_PARAMETERS_TYPE) obj;
        return l.a(this.fingerprint, emulator_parameters_type.fingerprint) && l.a(this.manufacturer, emulator_parameters_type.manufacturer) && l.a(this.product, emulator_parameters_type.product) && l.a(this.brand, emulator_parameters_type.brand) && l.a(this.model, emulator_parameters_type.model) && l.a(this.host, emulator_parameters_type.host) && l.a(this.device, emulator_parameters_type.device);
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getDevice() {
        return this.device;
    }

    public final String getFingerprint() {
        return this.fingerprint;
    }

    public final String getHost() {
        return this.host;
    }

    public final String getManufacturer() {
        return this.manufacturer;
    }

    public final String getModel() {
        return this.model;
    }

    public final String getProduct() {
        return this.product;
    }

    public int hashCode() {
        String str = this.fingerprint;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.manufacturer;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.product;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.brand;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.model;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.host;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.device;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final void setBrand(String str) {
        this.brand = str;
    }

    public final void setDevice(String str) {
        this.device = str;
    }

    public final void setFingerprint(String str) {
        this.fingerprint = str;
    }

    public final void setHost(String str) {
        this.host = str;
    }

    public final void setManufacturer(String str) {
        this.manufacturer = str;
    }

    public final void setModel(String str) {
        this.model = str;
    }

    public final void setProduct(String str) {
        this.product = str;
    }

    public String toString() {
        return "EMULATOR_PARAMETERS_TYPE(fingerprint=" + ((Object) this.fingerprint) + ", manufacturer=" + ((Object) this.manufacturer) + ", product=" + ((Object) this.product) + ", brand=" + ((Object) this.brand) + ", model=" + ((Object) this.model) + ", host=" + ((Object) this.host) + ", device=" + ((Object) this.device) + ')';
    }
}

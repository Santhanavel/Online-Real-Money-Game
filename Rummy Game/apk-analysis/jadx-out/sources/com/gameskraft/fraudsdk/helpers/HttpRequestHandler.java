package com.gameskraft.fraudsdk.helpers;

import androidx.annotation.Keep;
import com.gameskraft.fraudsdk.MEM_DUMP_DATA;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.GsonBuilder;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.l;
import okhttp3.a0;
import okhttp3.c0;
import okhttp3.d0;
import okhttp3.e0;
import okhttp3.f0;
import okhttp3.g0;

/* JADX INFO: compiled from: HttpRequestHandler.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class HttpRequestHandler {
    private final a0 JSON = a0.e("application/json; charset=utf-8");
    private c0 client = new c0();

    /* JADX INFO: compiled from: HttpRequestHandler.kt */
    @Keep
    public static final class CRYPTO_KEY_TYPE {
        private String hmacKey;
        private String mKey;

        public CRYPTO_KEY_TYPE(String str, String str2) {
            this.hmacKey = str;
            this.mKey = str2;
        }

        public static /* synthetic */ CRYPTO_KEY_TYPE copy$default(CRYPTO_KEY_TYPE crypto_key_type, String str, String str2, int i, Object obj) {
            if ((i & 1) != 0) {
                str = crypto_key_type.hmacKey;
            }
            if ((i & 2) != 0) {
                str2 = crypto_key_type.mKey;
            }
            return crypto_key_type.copy(str, str2);
        }

        public final String component1() {
            return this.hmacKey;
        }

        public final String component2() {
            return this.mKey;
        }

        public final CRYPTO_KEY_TYPE copy(String str, String str2) {
            return new CRYPTO_KEY_TYPE(str, str2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CRYPTO_KEY_TYPE)) {
                return false;
            }
            CRYPTO_KEY_TYPE crypto_key_type = (CRYPTO_KEY_TYPE) obj;
            return l.a(this.hmacKey, crypto_key_type.hmacKey) && l.a(this.mKey, crypto_key_type.mKey);
        }

        public final String getHmacKey() {
            return this.hmacKey;
        }

        public final String getMKey() {
            return this.mKey;
        }

        public int hashCode() {
            String str = this.hmacKey;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.mKey;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        public final void setHmacKey(String str) {
            this.hmacKey = str;
        }

        public final void setMKey(String str) {
            this.mKey = str;
        }

        public String toString() {
            return "CRYPTO_KEY_TYPE(hmacKey=" + ((Object) this.hmacKey) + ", mKey=" + ((Object) this.mKey) + ')';
        }
    }

    /* JADX INFO: compiled from: HttpRequestHandler.kt */
    @Keep
    public static final class HMAC_DATA_TYPE {
        private String hmk;
        private String mk;
        private String requestId;

        public HMAC_DATA_TYPE(String str, String str2, String str3) {
            this.hmk = str;
            this.requestId = str2;
            this.mk = str3;
        }

        public static /* synthetic */ HMAC_DATA_TYPE copy$default(HMAC_DATA_TYPE hmac_data_type, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                str = hmac_data_type.hmk;
            }
            if ((i & 2) != 0) {
                str2 = hmac_data_type.requestId;
            }
            if ((i & 4) != 0) {
                str3 = hmac_data_type.mk;
            }
            return hmac_data_type.copy(str, str2, str3);
        }

        public final String component1() {
            return this.hmk;
        }

        public final String component2() {
            return this.requestId;
        }

        public final String component3() {
            return this.mk;
        }

        public final HMAC_DATA_TYPE copy(String str, String str2, String str3) {
            return new HMAC_DATA_TYPE(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof HMAC_DATA_TYPE)) {
                return false;
            }
            HMAC_DATA_TYPE hmac_data_type = (HMAC_DATA_TYPE) obj;
            return l.a(this.hmk, hmac_data_type.hmk) && l.a(this.requestId, hmac_data_type.requestId) && l.a(this.mk, hmac_data_type.mk);
        }

        public final String getHmk() {
            return this.hmk;
        }

        public final String getMk() {
            return this.mk;
        }

        public final String getRequestId() {
            return this.requestId;
        }

        public int hashCode() {
            String str = this.hmk;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.requestId;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.mk;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public final void setHmk(String str) {
            this.hmk = str;
        }

        public final void setMk(String str) {
            this.mk = str;
        }

        public final void setRequestId(String str) {
            this.requestId = str;
        }

        public String toString() {
            return "HMAC_DATA_TYPE(hmk=" + ((Object) this.hmk) + ", requestId=" + ((Object) this.requestId) + ", mk=" + ((Object) this.mk) + ')';
        }
    }

    private final String getHmac(String str, String str2, String str3, String str4) throws Exception {
        if (str2 == null || str3 == null || str == null) {
            return null;
        }
        System.out.println((Object) "FSDK get hmac post started");
        d0.a aVar = new d0.a();
        aVar.a("app-version", str3);
        aVar.a("request-id", str2);
        aVar.a("accessKey", str4);
        aVar.a("event_type", "DEVICE");
        aVar.a("Content-Type", "application/json");
        aVar.l(str);
        aVar.d();
        d0 d0VarB = aVar.b();
        l.d(d0VarB, "Builder()\n              …\n                .build()");
        f0 f0VarExecute = FirebasePerfOkHttpClient.execute(this.client.a(d0VarB));
        if (f0VarExecute.g() < 300) {
            g0 g0VarA = f0VarExecute.a();
            l.c(g0VarA);
            return g0VarA.p();
        }
        throw new Exception(str + ErrorStringsContants.REQUEST_FAILED + f0VarExecute.g());
    }

    public final a0 getJSON() {
        return this.JSON;
    }

    public final CRYPTO_KEY_TYPE gethmacKey(String str, String str2, String str3, String str4, String str5, String str6, Integer num) throws Exception {
        l.e(str, "releaseVersion");
        l.e(str2, "workerSessionId");
        l.e(str3, Constants.PHONE_BRAND);
        l.e(str4, "baseurl");
        l.e(str5, "path");
        l.e(str6, "accessKey");
        try {
            String strL = l.l(str4, str5);
            if (num != null) {
                strL = str4 + "/v" + num + str5;
            }
            Object objFromJson = new GsonBuilder().disableHtmlEscaping().create().fromJson(getHmac(strL, str2, str, str6), (Class<Object>) HMAC_DATA_TYPE.class);
            l.d(objFromJson, "gson.fromJson(response, …AC_DATA_TYPE::class.java)");
            HMAC_DATA_TYPE hmac_data_type = (HMAC_DATA_TYPE) objFromJson;
            String strValueOf = String.valueOf(hmac_data_type.getHmk());
            String strValueOf2 = String.valueOf(hmac_data_type.getMk());
            if (strValueOf != null) {
                return new CRYPTO_KEY_TYPE(strValueOf, strValueOf2);
            }
            throw new Exception("No hmac key data in the reponse body");
        } catch (Exception e2) {
            throw new Exception(e2.toString());
        }
    }

    public final String post(String str, String str2, String str3, String str4) throws Exception {
        l.e(str, PaymentConstants.URL);
        l.e(str2, "json");
        l.e(str3, "requestId");
        l.e(str4, "accessKey");
        System.out.println((Object) "FSDK post started");
        e0 e0VarC = e0.c(this.JSON, str2);
        l.d(e0VarC, "create(JSON, json)");
        d0.a aVar = new d0.a();
        aVar.a("request-id", str3);
        aVar.a("accessKey", str4);
        aVar.a("event_type", "DEVICE");
        aVar.a("Content-Type", "application/json");
        aVar.l(str);
        aVar.h(e0VarC);
        d0 d0VarB = aVar.b();
        l.d(d0VarB, "Builder()\n              …\n                .build()");
        f0 f0VarExecute = FirebasePerfOkHttpClient.execute(this.client.a(d0VarB));
        System.out.println((Object) l.l("FSDK post done with code ", Integer.valueOf(f0VarExecute.g())));
        if (f0VarExecute.g() < 300) {
            g0 g0VarA = f0VarExecute.a();
            l.c(g0VarA);
            return g0VarA.p();
        }
        throw new Exception(str + ErrorStringsContants.REQUEST_FAILED + f0VarExecute.g());
    }

    public final String postCpp(String str, String str2, String str3, String str4, String str5, String str6) {
        l.e(str, "releaseVersion");
        l.e(str2, "workerSessionId");
        l.e(str3, Constants.PHONE_BRAND);
        l.e(str4, PaymentConstants.URL);
        l.e(str5, Labels.Device.DATA);
        l.e(str6, "accessKey");
        try {
            String json = new GsonBuilder().disableHtmlEscaping().create().toJson(new DATA_CPP(str, str3, str5));
            System.out.println((Object) "FSDK CPP post started");
            e0 e0VarC = e0.c(this.JSON, json);
            l.d(e0VarC, "create(JSON, json)");
            d0.a aVar = new d0.a();
            aVar.a("request-id", str2);
            aVar.a("accessKey", str6);
            aVar.a("event_type", "DEVICE");
            aVar.a("Content-Type", "application/json");
            aVar.l(str4);
            aVar.h(e0VarC);
            d0 d0VarB = aVar.b();
            l.d(d0VarB, "Builder()\n              …\n                .build()");
            f0 f0VarExecute = FirebasePerfOkHttpClient.execute(this.client.a(d0VarB));
            System.out.println((Object) l.l("FSDK CPP post done with code: ", Integer.valueOf(f0VarExecute.g())));
            if (f0VarExecute.g() < 300) {
                return String.valueOf(f0VarExecute.g());
            }
            throw new Exception(str4 + ErrorStringsContants.REQUEST_FAILED + f0VarExecute.g());
        } catch (Exception e2) {
            System.out.println((Object) l.l("FSDK CPP Request Error: ", e2));
            return null;
        }
    }

    public final void postMemDump(String str, MEM_DUMP_DATA mem_dump_data, String str2, String str3) {
        l.e(str, PaymentConstants.URL);
        l.e(mem_dump_data, Labels.Device.DATA);
        l.e(str2, "requestId");
        l.e(str3, "accessKey");
        try {
            System.out.println((Object) "FSDK analytics post started");
            e0 e0VarC = e0.c(this.JSON, new GsonBuilder().disableHtmlEscaping().create().toJson(mem_dump_data));
            l.d(e0VarC, "create(JSON, json)");
            d0.a aVar = new d0.a();
            aVar.a("request-id", str2);
            aVar.a("accessKey", str3);
            aVar.a("event_type", "DEVICE");
            aVar.a("Content-Type", "application/json");
            aVar.l(str);
            aVar.h(e0VarC);
            d0 d0VarB = aVar.b();
            l.d(d0VarB, "Builder()\n              …\n                .build()");
            System.out.println((Object) l.l("FSDK analytics post done with code: ", Integer.valueOf(FirebasePerfOkHttpClient.execute(this.client.a(d0VarB)).g())));
        } catch (Exception e2) {
            System.out.println(e2);
        }
    }
}

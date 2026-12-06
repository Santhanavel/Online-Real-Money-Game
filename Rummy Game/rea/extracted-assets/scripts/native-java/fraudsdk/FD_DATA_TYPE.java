package com.gameskraft.fraudsdk;

import androidx.annotation.Keep;
import androidx.recyclerview.widget.RecyclerView;
import com.gameskraft.fraudsdk.workmanager.configs.WorkManagerConstants;
import com.xiaomi.mipush.sdk.Constants;
import defpackage.d;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FraudDetectionBootup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class FD_DATA_TYPE {
    private String accessKey;
    private String allDataHash;
    private String allPackagesHash;
    private FD_DATA_DETAIL_TYPE<String> apkSignature;
    private String apkSignatureWithoutHM;
    private FD_DATA_DETAIL_TYPE<APP_CLONING_DETAILS_TYPE> appCloningDetails;
    private String appSessionId;
    private String brand;
    private String build_env;
    private FD_DATA_DETAIL_TYPE<DEVICE_DETAIL_TYPE> deviceDetails;
    private FD_DATA_DETAIL_TYPE<DEVICE_FINGERPRINT_TYPE> deviceFingerprint;
    private FD_DATA_DETAIL_TYPE<EMULATOR_PARAMETERS_TYPE> emulatorParams;
    private String hmacKey;
    private String installationId;
    private boolean isAnyNewAppInstalled;
    private FD_DATA_DETAIL_TYPE<BOOL_STATUS> isRooted;
    private String mKey;
    private long memDumpDuration;
    private FD_DATA_DETAIL_TYPE<NETWORK_DETAILS_TYPE> networkDetails;
    private boolean print_logs;
    private String releaseName;
    private String releaseVersion;
    private FD_DATA_DETAIL_TYPE<String> sdkHashString;
    private String sdkHashStringWithoutHM;
    private String sdkVersion;
    private int serverApiVerssion;
    private int successCounter;
    private String userId;
    private FD_DATA_DETAIL_TYPE<USER_LOCATION_TYPE> userLocation;
    private String workManagerError;
    private WORKER_MANAGER_STATUS workManagerStatus;
    private String workerSessionId;

    public FD_DATA_TYPE() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0, 0L, null, false, null, null, null, null, null, null, false, null, 0, -1, null);
    }

    public FD_DATA_TYPE(FD_DATA_DETAIL_TYPE<EMULATOR_PARAMETERS_TYPE> fd_data_detail_type, FD_DATA_DETAIL_TYPE<BOOL_STATUS> fd_data_detail_type2, FD_DATA_DETAIL_TYPE<String> fd_data_detail_type3, FD_DATA_DETAIL_TYPE<USER_LOCATION_TYPE> fd_data_detail_type4, FD_DATA_DETAIL_TYPE<String> fd_data_detail_type5, FD_DATA_DETAIL_TYPE<NETWORK_DETAILS_TYPE> fd_data_detail_type6, WORKER_MANAGER_STATUS worker_manager_status, FD_DATA_DETAIL_TYPE<DEVICE_DETAIL_TYPE> fd_data_detail_type7, FD_DATA_DETAIL_TYPE<APP_CLONING_DETAILS_TYPE> fd_data_detail_type8, String str, String str2, String str3, String str4, String str5, FD_DATA_DETAIL_TYPE<DEVICE_FINGERPRINT_TYPE> fd_data_detail_type9, String str6, String str7, String str8, String str9, int i, long j, String str10, boolean z, String str11, String str12, String str13, String str14, String str15, String str16, boolean z2, String str17, int i2) {
        l.e(fd_data_detail_type, "emulatorParams");
        l.e(fd_data_detail_type2, WorkManagerConstants.IS_ROOTED);
        l.e(fd_data_detail_type3, WorkManagerConstants.SDK_HASH_STRING);
        l.e(fd_data_detail_type4, "userLocation");
        l.e(fd_data_detail_type5, WorkManagerConstants.APK_SIGNATURE_NAME);
        l.e(fd_data_detail_type6, WorkManagerConstants.NETWORK_DETAILS);
        l.e(worker_manager_status, "workManagerStatus");
        l.e(fd_data_detail_type7, WorkManagerConstants.DEVICE_DETAILS);
        l.e(fd_data_detail_type8, WorkManagerConstants.APP_CLONING_DETAILS);
        l.e(str2, Constants.PHONE_BRAND);
        l.e(str3, "releaseVersion");
        l.e(str4, "releaseName");
        l.e(str5, PaymentConstants.SDK_VERSION);
        l.e(fd_data_detail_type9, WorkManagerConstants.DEVICE_FINGERPRINT);
        l.e(str6, "workerSessionId");
        l.e(str16, "build_env");
        this.emulatorParams = fd_data_detail_type;
        this.isRooted = fd_data_detail_type2;
        this.sdkHashString = fd_data_detail_type3;
        this.userLocation = fd_data_detail_type4;
        this.apkSignature = fd_data_detail_type5;
        this.networkDetails = fd_data_detail_type6;
        this.workManagerStatus = worker_manager_status;
        this.deviceDetails = fd_data_detail_type7;
        this.appCloningDetails = fd_data_detail_type8;
        this.userId = str;
        this.brand = str2;
        this.releaseVersion = str3;
        this.releaseName = str4;
        this.sdkVersion = str5;
        this.deviceFingerprint = fd_data_detail_type9;
        this.workerSessionId = str6;
        this.hmacKey = str7;
        this.accessKey = str8;
        this.workManagerError = str9;
        this.successCounter = i;
        this.memDumpDuration = j;
        this.allPackagesHash = str10;
        this.isAnyNewAppInstalled = z;
        this.allDataHash = str11;
        this.apkSignatureWithoutHM = str12;
        this.sdkHashStringWithoutHM = str13;
        this.installationId = str14;
        this.appSessionId = str15;
        this.build_env = str16;
        this.print_logs = z2;
        this.mKey = str17;
        this.serverApiVerssion = i2;
    }

    public final FD_DATA_DETAIL_TYPE<EMULATOR_PARAMETERS_TYPE> component1() {
        return this.emulatorParams;
    }

    public final String component10() {
        return this.userId;
    }

    public final String component11() {
        return this.brand;
    }

    public final String component12() {
        return this.releaseVersion;
    }

    public final String component13() {
        return this.releaseName;
    }

    public final String component14() {
        return this.sdkVersion;
    }

    public final FD_DATA_DETAIL_TYPE<DEVICE_FINGERPRINT_TYPE> component15() {
        return this.deviceFingerprint;
    }

    public final String component16() {
        return this.workerSessionId;
    }

    public final String component17() {
        return this.hmacKey;
    }

    public final String component18() {
        return this.accessKey;
    }

    public final String component19() {
        return this.workManagerError;
    }

    public final FD_DATA_DETAIL_TYPE<BOOL_STATUS> component2() {
        return this.isRooted;
    }

    public final int component20() {
        return this.successCounter;
    }

    public final long component21() {
        return this.memDumpDuration;
    }

    public final String component22() {
        return this.allPackagesHash;
    }

    public final boolean component23() {
        return this.isAnyNewAppInstalled;
    }

    public final String component24() {
        return this.allDataHash;
    }

    public final String component25() {
        return this.apkSignatureWithoutHM;
    }

    public final String component26() {
        return this.sdkHashStringWithoutHM;
    }

    public final String component27() {
        return this.installationId;
    }

    public final String component28() {
        return this.appSessionId;
    }

    public final String component29() {
        return this.build_env;
    }

    public final FD_DATA_DETAIL_TYPE<String> component3() {
        return this.sdkHashString;
    }

    public final boolean component30() {
        return this.print_logs;
    }

    public final String component31() {
        return this.mKey;
    }

    public final int component32() {
        return this.serverApiVerssion;
    }

    public final FD_DATA_DETAIL_TYPE<USER_LOCATION_TYPE> component4() {
        return this.userLocation;
    }

    public final FD_DATA_DETAIL_TYPE<String> component5() {
        return this.apkSignature;
    }

    public final FD_DATA_DETAIL_TYPE<NETWORK_DETAILS_TYPE> component6() {
        return this.networkDetails;
    }

    public final WORKER_MANAGER_STATUS component7() {
        return this.workManagerStatus;
    }

    public final FD_DATA_DETAIL_TYPE<DEVICE_DETAIL_TYPE> component8() {
        return this.deviceDetails;
    }

    public final FD_DATA_DETAIL_TYPE<APP_CLONING_DETAILS_TYPE> component9() {
        return this.appCloningDetails;
    }

    public final FD_DATA_TYPE copy(FD_DATA_DETAIL_TYPE<EMULATOR_PARAMETERS_TYPE> fd_data_detail_type, FD_DATA_DETAIL_TYPE<BOOL_STATUS> fd_data_detail_type2, FD_DATA_DETAIL_TYPE<String> fd_data_detail_type3, FD_DATA_DETAIL_TYPE<USER_LOCATION_TYPE> fd_data_detail_type4, FD_DATA_DETAIL_TYPE<String> fd_data_detail_type5, FD_DATA_DETAIL_TYPE<NETWORK_DETAILS_TYPE> fd_data_detail_type6, WORKER_MANAGER_STATUS worker_manager_status, FD_DATA_DETAIL_TYPE<DEVICE_DETAIL_TYPE> fd_data_detail_type7, FD_DATA_DETAIL_TYPE<APP_CLONING_DETAILS_TYPE> fd_data_detail_type8, String str, String str2, String str3, String str4, String str5, FD_DATA_DETAIL_TYPE<DEVICE_FINGERPRINT_TYPE> fd_data_detail_type9, String str6, String str7, String str8, String str9, int i, long j, String str10, boolean z, String str11, String str12, String str13, String str14, String str15, String str16, boolean z2, String str17, int i2) {
        l.e(fd_data_detail_type, "emulatorParams");
        l.e(fd_data_detail_type2, WorkManagerConstants.IS_ROOTED);
        l.e(fd_data_detail_type3, WorkManagerConstants.SDK_HASH_STRING);
        l.e(fd_data_detail_type4, "userLocation");
        l.e(fd_data_detail_type5, WorkManagerConstants.APK_SIGNATURE_NAME);
        l.e(fd_data_detail_type6, WorkManagerConstants.NETWORK_DETAILS);
        l.e(worker_manager_status, "workManagerStatus");
        l.e(fd_data_detail_type7, WorkManagerConstants.DEVICE_DETAILS);
        l.e(fd_data_detail_type8, WorkManagerConstants.APP_CLONING_DETAILS);
        l.e(str2, Constants.PHONE_BRAND);
        l.e(str3, "releaseVersion");
        l.e(str4, "releaseName");
        l.e(str5, PaymentConstants.SDK_VERSION);
        l.e(fd_data_detail_type9, WorkManagerConstants.DEVICE_FINGERPRINT);
        l.e(str6, "workerSessionId");
        l.e(str16, "build_env");
        return new FD_DATA_TYPE(fd_data_detail_type, fd_data_detail_type2, fd_data_detail_type3, fd_data_detail_type4, fd_data_detail_type5, fd_data_detail_type6, worker_manager_status, fd_data_detail_type7, fd_data_detail_type8, str, str2, str3, str4, str5, fd_data_detail_type9, str6, str7, str8, str9, i, j, str10, z, str11, str12, str13, str14, str15, str16, z2, str17, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FD_DATA_TYPE)) {
            return false;
        }
        FD_DATA_TYPE fd_data_type = (FD_DATA_TYPE) obj;
        return l.a(this.emulatorParams, fd_data_type.emulatorParams) && l.a(this.isRooted, fd_data_type.isRooted) && l.a(this.sdkHashString, fd_data_type.sdkHashString) && l.a(this.userLocation, fd_data_type.userLocation) && l.a(this.apkSignature, fd_data_type.apkSignature) && l.a(this.networkDetails, fd_data_type.networkDetails) && this.workManagerStatus == fd_data_type.workManagerStatus && l.a(this.deviceDetails, fd_data_type.deviceDetails) && l.a(this.appCloningDetails, fd_data_type.appCloningDetails) && l.a(this.userId, fd_data_type.userId) && l.a(this.brand, fd_data_type.brand) && l.a(this.releaseVersion, fd_data_type.releaseVersion) && l.a(this.releaseName, fd_data_type.releaseName) && l.a(this.sdkVersion, fd_data_type.sdkVersion) && l.a(this.deviceFingerprint, fd_data_type.deviceFingerprint) && l.a(this.workerSessionId, fd_data_type.workerSessionId) && l.a(this.hmacKey, fd_data_type.hmacKey) && l.a(this.accessKey, fd_data_type.accessKey) && l.a(this.workManagerError, fd_data_type.workManagerError) && this.successCounter == fd_data_type.successCounter && this.memDumpDuration == fd_data_type.memDumpDuration && l.a(this.allPackagesHash, fd_data_type.allPackagesHash) && this.isAnyNewAppInstalled == fd_data_type.isAnyNewAppInstalled && l.a(this.allDataHash, fd_data_type.allDataHash) && l.a(this.apkSignatureWithoutHM, fd_data_type.apkSignatureWithoutHM) && l.a(this.sdkHashStringWithoutHM, fd_data_type.sdkHashStringWithoutHM) && l.a(this.installationId, fd_data_type.installationId) && l.a(this.appSessionId, fd_data_type.appSessionId) && l.a(this.build_env, fd_data_type.build_env) && this.print_logs == fd_data_type.print_logs && l.a(this.mKey, fd_data_type.mKey) && this.serverApiVerssion == fd_data_type.serverApiVerssion;
    }

    public final String getAccessKey() {
        return this.accessKey;
    }

    public final String getAllDataHash() {
        return this.allDataHash;
    }

    public final String getAllPackagesHash() {
        return this.allPackagesHash;
    }

    public final FD_DATA_DETAIL_TYPE<String> getApkSignature() {
        return this.apkSignature;
    }

    public final String getApkSignatureWithoutHM() {
        return this.apkSignatureWithoutHM;
    }

    public final FD_DATA_DETAIL_TYPE<APP_CLONING_DETAILS_TYPE> getAppCloningDetails() {
        return this.appCloningDetails;
    }

    public final String getAppSessionId() {
        return this.appSessionId;
    }

    public final String getBrand() {
        return this.brand;
    }

    public final String getBuild_env() {
        return this.build_env;
    }

    public final FD_DATA_DETAIL_TYPE<DEVICE_DETAIL_TYPE> getDeviceDetails() {
        return this.deviceDetails;
    }

    public final FD_DATA_DETAIL_TYPE<DEVICE_FINGERPRINT_TYPE> getDeviceFingerprint() {
        return this.deviceFingerprint;
    }

    public final FD_DATA_DETAIL_TYPE<EMULATOR_PARAMETERS_TYPE> getEmulatorParams() {
        return this.emulatorParams;
    }

    public final String getHmacKey() {
        return this.hmacKey;
    }

    public final String getInstallationId() {
        return this.installationId;
    }

    public final String getMKey() {
        return this.mKey;
    }

    public final long getMemDumpDuration() {
        return this.memDumpDuration;
    }

    public final FD_DATA_DETAIL_TYPE<NETWORK_DETAILS_TYPE> getNetworkDetails() {
        return this.networkDetails;
    }

    public final boolean getPrint_logs() {
        return this.print_logs;
    }

    public final String getReleaseName() {
        return this.releaseName;
    }

    public final String getReleaseVersion() {
        return this.releaseVersion;
    }

    public final FD_DATA_DETAIL_TYPE<String> getSdkHashString() {
        return this.sdkHashString;
    }

    public final String getSdkHashStringWithoutHM() {
        return this.sdkHashStringWithoutHM;
    }

    public final String getSdkVersion() {
        return this.sdkVersion;
    }

    public final int getServerApiVerssion() {
        return this.serverApiVerssion;
    }

    public final int getSuccessCounter() {
        return this.successCounter;
    }

    public final String getUserId() {
        return this.userId;
    }

    public final FD_DATA_DETAIL_TYPE<USER_LOCATION_TYPE> getUserLocation() {
        return this.userLocation;
    }

    public final String getWorkManagerError() {
        return this.workManagerError;
    }

    public final WORKER_MANAGER_STATUS getWorkManagerStatus() {
        return this.workManagerStatus;
    }

    public final String getWorkerSessionId() {
        return this.workerSessionId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v45, types: [int] */
    /* JADX WARN: Type inference failed for: r1v46, types: [int] */
    /* JADX WARN: Type inference failed for: r1v72 */
    /* JADX WARN: Type inference failed for: r1v78 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2, types: [int] */
    /* JADX WARN: Type inference failed for: r3v3 */
    public int hashCode() {
        int iHashCode = ((((((((((((((((this.emulatorParams.hashCode() * 31) + this.isRooted.hashCode()) * 31) + this.sdkHashString.hashCode()) * 31) + this.userLocation.hashCode()) * 31) + this.apkSignature.hashCode()) * 31) + this.networkDetails.hashCode()) * 31) + this.workManagerStatus.hashCode()) * 31) + this.deviceDetails.hashCode()) * 31) + this.appCloningDetails.hashCode()) * 31;
        String str = this.userId;
        int iHashCode2 = (((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.brand.hashCode()) * 31) + this.releaseVersion.hashCode()) * 31) + this.releaseName.hashCode()) * 31) + this.sdkVersion.hashCode()) * 31) + this.deviceFingerprint.hashCode()) * 31) + this.workerSessionId.hashCode()) * 31;
        String str2 = this.hmacKey;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.accessKey;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.workManagerError;
        int iHashCode5 = (((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.successCounter) * 31) + d.a(this.memDumpDuration)) * 31;
        String str5 = this.allPackagesHash;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        boolean z = this.isAnyNewAppInstalled;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode6 + r1) * 31;
        String str6 = this.allDataHash;
        int iHashCode7 = (i + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.apkSignatureWithoutHM;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.sdkHashStringWithoutHM;
        int iHashCode9 = (iHashCode8 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.installationId;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.appSessionId;
        int iHashCode11 = (((iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31) + this.build_env.hashCode()) * 31;
        boolean z2 = this.print_logs;
        int i2 = (iHashCode11 + (z2 ? 1 : z2)) * 31;
        String str11 = this.mKey;
        return ((i2 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.serverApiVerssion;
    }

    public final boolean isAnyNewAppInstalled() {
        return this.isAnyNewAppInstalled;
    }

    public final FD_DATA_DETAIL_TYPE<BOOL_STATUS> isRooted() {
        return this.isRooted;
    }

    public final void setAccessKey(String str) {
        this.accessKey = str;
    }

    public final void setAllDataHash(String str) {
        this.allDataHash = str;
    }

    public final void setAllPackagesHash(String str) {
        this.allPackagesHash = str;
    }

    public final void setAnyNewAppInstalled(boolean z) {
        this.isAnyNewAppInstalled = z;
    }

    public final void setApkSignature(FD_DATA_DETAIL_TYPE<String> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.apkSignature = fd_data_detail_type;
    }

    public final void setApkSignatureWithoutHM(String str) {
        this.apkSignatureWithoutHM = str;
    }

    public final void setAppCloningDetails(FD_DATA_DETAIL_TYPE<APP_CLONING_DETAILS_TYPE> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.appCloningDetails = fd_data_detail_type;
    }

    public final void setAppSessionId(String str) {
        this.appSessionId = str;
    }

    public final void setBrand(String str) {
        l.e(str, "<set-?>");
        this.brand = str;
    }

    public final void setBuild_env(String str) {
        l.e(str, "<set-?>");
        this.build_env = str;
    }

    public final void setDeviceDetails(FD_DATA_DETAIL_TYPE<DEVICE_DETAIL_TYPE> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.deviceDetails = fd_data_detail_type;
    }

    public final void setDeviceFingerprint(FD_DATA_DETAIL_TYPE<DEVICE_FINGERPRINT_TYPE> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.deviceFingerprint = fd_data_detail_type;
    }

    public final void setEmulatorParams(FD_DATA_DETAIL_TYPE<EMULATOR_PARAMETERS_TYPE> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.emulatorParams = fd_data_detail_type;
    }

    public final void setHmacKey(String str) {
        this.hmacKey = str;
    }

    public final void setInstallationId(String str) {
        this.installationId = str;
    }

    public final void setMKey(String str) {
        this.mKey = str;
    }

    public final void setMemDumpDuration(long j) {
        this.memDumpDuration = j;
    }

    public final void setNetworkDetails(FD_DATA_DETAIL_TYPE<NETWORK_DETAILS_TYPE> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.networkDetails = fd_data_detail_type;
    }

    public final void setPrint_logs(boolean z) {
        this.print_logs = z;
    }

    public final void setReleaseName(String str) {
        l.e(str, "<set-?>");
        this.releaseName = str;
    }

    public final void setReleaseVersion(String str) {
        l.e(str, "<set-?>");
        this.releaseVersion = str;
    }

    public final void setRooted(FD_DATA_DETAIL_TYPE<BOOL_STATUS> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.isRooted = fd_data_detail_type;
    }

    public final void setSdkHashString(FD_DATA_DETAIL_TYPE<String> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.sdkHashString = fd_data_detail_type;
    }

    public final void setSdkHashStringWithoutHM(String str) {
        this.sdkHashStringWithoutHM = str;
    }

    public final void setSdkVersion(String str) {
        l.e(str, "<set-?>");
        this.sdkVersion = str;
    }

    public final void setServerApiVerssion(int i) {
        this.serverApiVerssion = i;
    }

    public final void setSuccessCounter(int i) {
        this.successCounter = i;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public final void setUserLocation(FD_DATA_DETAIL_TYPE<USER_LOCATION_TYPE> fd_data_detail_type) {
        l.e(fd_data_detail_type, "<set-?>");
        this.userLocation = fd_data_detail_type;
    }

    public final void setWorkManagerError(String str) {
        this.workManagerError = str;
    }

    public final void setWorkManagerStatus(WORKER_MANAGER_STATUS worker_manager_status) {
        l.e(worker_manager_status, "<set-?>");
        this.workManagerStatus = worker_manager_status;
    }

    public final void setWorkerSessionId(String str) {
        l.e(str, "<set-?>");
        this.workerSessionId = str;
    }

    public String toString() {
        return "FD_DATA_TYPE(emulatorParams=" + this.emulatorParams + ", isRooted=" + this.isRooted + ", sdkHashString=" + this.sdkHashString + ", userLocation=" + this.userLocation + ", apkSignature=" + this.apkSignature + ", networkDetails=" + this.networkDetails + ", workManagerStatus=" + this.workManagerStatus + ", deviceDetails=" + this.deviceDetails + ", appCloningDetails=" + this.appCloningDetails + ", userId=" + ((Object) this.userId) + ", brand=" + this.brand + ", releaseVersion=" + this.releaseVersion + ", releaseName=" + this.releaseName + ", sdkVersion=" + this.sdkVersion + ", deviceFingerprint=" + this.deviceFingerprint + ", workerSessionId=" + this.workerSessionId + ", hmacKey=" + ((Object) this.hmacKey) + ", accessKey=" + ((Object) this.accessKey) + ", workManagerError=" + ((Object) this.workManagerError) + ", successCounter=" + this.successCounter + ", memDumpDuration=" + this.memDumpDuration + ", allPackagesHash=" + ((Object) this.allPackagesHash) + ", isAnyNewAppInstalled=" + this.isAnyNewAppInstalled + ", allDataHash=" + ((Object) this.allDataHash) + ", apkSignatureWithoutHM=" + ((Object) this.apkSignatureWithoutHM) + ", sdkHashStringWithoutHM=" + ((Object) this.sdkHashStringWithoutHM) + ", installationId=" + ((Object) this.installationId) + ", appSessionId=" + ((Object) this.appSessionId) + ", build_env=" + this.build_env + ", print_logs=" + this.print_logs + ", mKey=" + ((Object) this.mKey) + ", serverApiVerssion=" + this.serverApiVerssion + ')';
    }

    public /* synthetic */ FD_DATA_TYPE(FD_DATA_DETAIL_TYPE fd_data_detail_type, FD_DATA_DETAIL_TYPE fd_data_detail_type2, FD_DATA_DETAIL_TYPE fd_data_detail_type3, FD_DATA_DETAIL_TYPE fd_data_detail_type4, FD_DATA_DETAIL_TYPE fd_data_detail_type5, FD_DATA_DETAIL_TYPE fd_data_detail_type6, WORKER_MANAGER_STATUS worker_manager_status, FD_DATA_DETAIL_TYPE fd_data_detail_type7, FD_DATA_DETAIL_TYPE fd_data_detail_type8, String str, String str2, String str3, String str4, String str5, FD_DATA_DETAIL_TYPE fd_data_detail_type9, String str6, String str7, String str8, String str9, int i, long j, String str10, boolean z, String str11, String str12, String str13, String str14, String str15, String str16, boolean z2, String str17, int i2, int i3, g gVar) {
        this((i3 & 1) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type, (i3 & 2) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type2, (i3 & 4) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type3, (i3 & 8) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type4, (i3 & 16) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type5, (i3 & 32) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type6, (i3 & 64) != 0 ? WORKER_MANAGER_STATUS.NOT_STARTED : worker_manager_status, (i3 & 128) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type7, (i3 & 256) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type8, (i3 & 512) != 0 ? BOOL_STATUS.UNKNOWN.toString() : str, (i3 & 1024) != 0 ? BOOL_STATUS.UNKNOWN.toString() : str2, (i3 & 2048) != 0 ? BOOL_STATUS.UNKNOWN.toString() : str3, (i3 & 4096) != 0 ? BOOL_STATUS.UNKNOWN.toString() : str4, (i3 & 8192) != 0 ? codes.simen.IMEI.BuildConfig.VERSION_NAME : str5, (i3 & 16384) != 0 ? new FD_DATA_DETAIL_TYPE(null, null, null, 7, null) : fd_data_detail_type9, (i3 & 32768) != 0 ? BOOL_STATUS.UNKNOWN.toString() : str6, (i3 & 65536) != 0 ? BOOL_STATUS.UNKNOWN.toString() : str7, (i3 & 131072) != 0 ? BOOL_STATUS.UNKNOWN.toString() : str8, (i3 & 262144) != 0 ? BOOL_STATUS.UNKNOWN.toString() : str9, (i3 & 524288) != 0 ? 0 : i, (i3 & 1048576) != 0 ? 0L : j, (i3 & 2097152) != 0 ? null : str10, (i3 & 4194304) != 0 ? false : z, (i3 & 8388608) != 0 ? null : str11, (i3 & 16777216) != 0 ? null : str12, (i3 & 33554432) != 0 ? null : str13, (i3 & 67108864) != 0 ? null : str14, (i3 & 134217728) != 0 ? null : str15, (i3 & 268435456) != 0 ? ENVIRONMENT_MODE.UNKNOWN.toString() : str16, (i3 & 536870912) == 0 ? z2 : false, (i3 & 1073741824) == 0 ? str17 : null, (i3 & RecyclerView.UNDEFINED_DURATION) != 0 ? 2 : i2);
    }
}

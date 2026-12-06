package com.gameskraft.fraudsdk;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.u.d.l;

/* JADX INFO: compiled from: FraudDetectionBootup.kt */
/* JADX INFO: loaded from: classes2.dex */
@Keep
public final class USER_LOCATION_TYPE {
    private List<String> allMockLocationAppPackages;
    private List<String> allMockLocationApps;
    private Boolean areThereMockPermissionAppsInstalled;
    private Boolean canGetLocation;
    private Boolean isLocationMightBeMocked;
    private Boolean isMockSettingsON;
    private Double lat;

    /* JADX INFO: renamed from: long, reason: not valid java name */
    private Double f28long;

    public USER_LOCATION_TYPE(Double d, Double d3, Boolean bool, Boolean bool2, Boolean bool3, List<String> list, List<String> list2, Boolean bool4) {
        this.lat = d;
        this.f28long = d3;
        this.canGetLocation = bool;
        this.isMockSettingsON = bool2;
        this.areThereMockPermissionAppsInstalled = bool3;
        this.allMockLocationAppPackages = list;
        this.allMockLocationApps = list2;
        this.isLocationMightBeMocked = bool4;
    }

    public final Double component1() {
        return this.lat;
    }

    public final Double component2() {
        return this.f28long;
    }

    public final Boolean component3() {
        return this.canGetLocation;
    }

    public final Boolean component4() {
        return this.isMockSettingsON;
    }

    public final Boolean component5() {
        return this.areThereMockPermissionAppsInstalled;
    }

    public final List<String> component6() {
        return this.allMockLocationAppPackages;
    }

    public final List<String> component7() {
        return this.allMockLocationApps;
    }

    public final Boolean component8() {
        return this.isLocationMightBeMocked;
    }

    public final USER_LOCATION_TYPE copy(Double d, Double d3, Boolean bool, Boolean bool2, Boolean bool3, List<String> list, List<String> list2, Boolean bool4) {
        return new USER_LOCATION_TYPE(d, d3, bool, bool2, bool3, list, list2, bool4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof USER_LOCATION_TYPE)) {
            return false;
        }
        USER_LOCATION_TYPE user_location_type = (USER_LOCATION_TYPE) obj;
        return l.a(this.lat, user_location_type.lat) && l.a(this.f28long, user_location_type.f28long) && l.a(this.canGetLocation, user_location_type.canGetLocation) && l.a(this.isMockSettingsON, user_location_type.isMockSettingsON) && l.a(this.areThereMockPermissionAppsInstalled, user_location_type.areThereMockPermissionAppsInstalled) && l.a(this.allMockLocationAppPackages, user_location_type.allMockLocationAppPackages) && l.a(this.allMockLocationApps, user_location_type.allMockLocationApps) && l.a(this.isLocationMightBeMocked, user_location_type.isLocationMightBeMocked);
    }

    public final List<String> getAllMockLocationAppPackages() {
        return this.allMockLocationAppPackages;
    }

    public final List<String> getAllMockLocationApps() {
        return this.allMockLocationApps;
    }

    public final Boolean getAreThereMockPermissionAppsInstalled() {
        return this.areThereMockPermissionAppsInstalled;
    }

    public final Boolean getCanGetLocation() {
        return this.canGetLocation;
    }

    public final Double getLat() {
        return this.lat;
    }

    public final Double getLong() {
        return this.f28long;
    }

    public int hashCode() {
        Double d = this.lat;
        int iHashCode = (d == null ? 0 : d.hashCode()) * 31;
        Double d3 = this.f28long;
        int iHashCode2 = (iHashCode + (d3 == null ? 0 : d3.hashCode())) * 31;
        Boolean bool = this.canGetLocation;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isMockSettingsON;
        int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.areThereMockPermissionAppsInstalled;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        List<String> list = this.allMockLocationAppPackages;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.allMockLocationApps;
        int iHashCode7 = (iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Boolean bool4 = this.isLocationMightBeMocked;
        return iHashCode7 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final Boolean isLocationMightBeMocked() {
        return this.isLocationMightBeMocked;
    }

    public final Boolean isMockSettingsON() {
        return this.isMockSettingsON;
    }

    public final void setAllMockLocationAppPackages(List<String> list) {
        this.allMockLocationAppPackages = list;
    }

    public final void setAllMockLocationApps(List<String> list) {
        this.allMockLocationApps = list;
    }

    public final void setAreThereMockPermissionAppsInstalled(Boolean bool) {
        this.areThereMockPermissionAppsInstalled = bool;
    }

    public final void setCanGetLocation(Boolean bool) {
        this.canGetLocation = bool;
    }

    public final void setLat(Double d) {
        this.lat = d;
    }

    public final void setLocationMightBeMocked(Boolean bool) {
        this.isLocationMightBeMocked = bool;
    }

    public final void setLong(Double d) {
        this.f28long = d;
    }

    public final void setMockSettingsON(Boolean bool) {
        this.isMockSettingsON = bool;
    }

    public String toString() {
        return "USER_LOCATION_TYPE(lat=" + this.lat + ", long=" + this.f28long + ", canGetLocation=" + this.canGetLocation + ", isMockSettingsON=" + this.isMockSettingsON + ", areThereMockPermissionAppsInstalled=" + this.areThereMockPermissionAppsInstalled + ", allMockLocationAppPackages=" + this.allMockLocationAppPackages + ", allMockLocationApps=" + this.allMockLocationApps + ", isLocationMightBeMocked=" + this.isLocationMightBeMocked + ')';
    }
}

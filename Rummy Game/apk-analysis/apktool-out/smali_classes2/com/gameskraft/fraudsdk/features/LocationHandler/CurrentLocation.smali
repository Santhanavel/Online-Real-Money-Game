.class public final Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;
.super Landroid/app/Service;
.source "CurrentLocation.kt"

# interfaces
.implements Landroid/location/LocationListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation$Companion;
    }
.end annotation


# static fields
.field public static final Companion:Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation$Companion;

.field private static final MIN_DISTANCE_CHANGE_FOR_UPDATES:J = 0xaL

.field private static final MIN_TIME_BW_UPDATES:J = 0xea60L


# instance fields
.field private canGetLocation:Z

.field private isGPSEnabled:Z

.field private isLocationMightBeMocked:Z

.field private isNetworkAccessPermissionGranted:Z

.field private isNetworkEnabled:Z

.field private latitude:Ljava/lang/Double;

.field private location:Landroid/location/Location;

.field private locationManager:Landroid/location/LocationManager;

.field private longitude:Ljava/lang/Double;

.field private final mContext:Landroid/content/Context;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation$Companion;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation$Companion;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->Companion:Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation$Companion;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    const-string v0, "mContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->mContext:Landroid/content/Context;

    const-wide/16 v0, 0x0

    .line 2
    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object p1

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->latitude:Ljava/lang/Double;

    .line 3
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->longitude:Ljava/lang/Double;

    const/4 p1, 0x1

    .line 4
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isNetworkAccessPermissionGranted:Z

    return-void
.end method

.method public static synthetic getLocation$default(Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;Ljava/lang/Boolean;ILjava/lang/Object;)V
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 1
    sget-object p1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    :cond_0
    invoke-virtual {p0, p1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->getLocation(Ljava/lang/Boolean;)V

    return-void
.end method


# virtual methods
.method public final checkLocationMocked(Landroid/location/Location;)V
    .locals 4

    const-string v0, "location"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1e

    if-gt v0, v1, :cond_0

    const-string v0, "isFromMockProvider"

    goto :goto_0

    :cond_0
    const/16 v1, 0x1f

    if-lt v0, v1, :cond_1

    const-string v0, "isMock"

    goto :goto_0

    :cond_1
    const-string v0, ""

    .line 2
    :goto_0
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    const/4 v2, 0x0

    :try_start_0
    new-array v3, v2, [Ljava/lang/Class;

    .line 3
    invoke-virtual {v1, v0, v3}, Ljava/lang/Class;->getDeclaredMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v2, [Ljava/lang/Object;

    .line 4
    invoke-virtual {v0, p1, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_2

    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type kotlin.Boolean"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p1

    .line 5
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v1, "FSDK location mock check error: "

    .line 6
    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 7
    :goto_1
    iput-boolean v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isLocationMightBeMocked:Z

    return-void
.end method

.method public final getCanGetLocation()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->canGetLocation:Z

    return v0
.end method

.method public final getLatitude()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->latitude:Ljava/lang/Double;

    return-object v0
.end method

.method public final getLocation(Ljava/lang/Boolean;)V
    .locals 10
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "MissingPermission"
        }
    .end annotation

    const-string v0, "network"

    const-string v1, "gps"

    .line 1
    :try_start_0
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->mContext:Landroid/content/Context;

    const-string v3, "location"

    invoke-virtual {v2, v3}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_7

    check-cast v2, Landroid/location/LocationManager;

    iput-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    .line 2
    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v2, v1}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v2

    iput-boolean v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isGPSEnabled:Z

    .line 3
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v2, v0}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v2

    iput-boolean v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isNetworkEnabled:Z

    .line 4
    iget-boolean v3, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isGPSEnabled:Z

    if-nez v3, :cond_1

    if-eqz v2, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/Exception;

    const-string v0, "No network provider available"

    invoke-direct {p1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    :goto_0
    const/4 v2, 0x1

    .line 6
    iput-boolean v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->canGetLocation:Z

    .line 7
    iget-boolean v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isNetworkEnabled:Z
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v3, "FSDK location update started"

    if-eqz v2, :cond_4

    .line 8
    :try_start_1
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->mContext:Landroid/content/Context;

    const-string v4, "android.permission.ACCESS_FINE_LOCATION"

    invoke-static {v2, v4}, Landroidx/core/content/b;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_2

    .line 9
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->mContext:Landroid/content/Context;

    const-string v4, "android.permission.ACCESS_COARSE_LOCATION"

    invoke-static {v2, v4}, Landroidx/core/content/b;->a(Landroid/content/Context;Ljava/lang/String;)I

    move-result v2

    if-eqz v2, :cond_2

    const/4 p1, 0x0

    .line 10
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isNetworkAccessPermissionGranted:Z

    return-void

    .line 11
    :cond_2
    sget-object v2, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_3

    sget-object v2, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 12
    invoke-virtual {v2, v3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 13
    iget-object v4, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string v5, "network"

    const-wide/32 v6, 0xea60

    const/high16 v8, 0x41200000    # 10.0f

    move-object v9, p0

    invoke-virtual/range {v4 .. v9}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;)V

    .line 14
    :cond_3
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    if-eqz v2, :cond_4

    .line 15
    iget-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v2, v0}, Landroid/location/LocationManager;->getLastKnownLocation(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 16
    invoke-virtual {v0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    iput-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->latitude:Ljava/lang/Double;

    .line 17
    invoke-virtual {v0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v2

    iput-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->longitude:Ljava/lang/Double;

    .line 18
    invoke-virtual {p0, v0}, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->checkLocationMocked(Landroid/location/Location;)V

    .line 19
    :cond_4
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isGPSEnabled:Z

    if-eqz v0, :cond_6

    .line 20
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->location:Landroid/location/Location;

    if-nez v0, :cond_6

    .line 21
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_5

    sget-object p1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    .line 22
    invoke-virtual {p1, v3}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 23
    iget-object v4, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    invoke-static {v4}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string v5, "gps"

    const-wide/32 v6, 0xea60

    const/high16 v8, 0x41200000    # 10.0f

    move-object v9, p0

    invoke-virtual/range {v4 .. v9}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;)V

    .line 24
    :cond_5
    iget-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    if-eqz p1, :cond_6

    .line 25
    iget-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 26
    invoke-virtual {p1, v1}, Landroid/location/LocationManager;->getLastKnownLocation(Ljava/lang/String;)Landroid/location/Location;

    move-result-object p1

    if-eqz p1, :cond_6

    .line 27
    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    iput-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->latitude:Ljava/lang/Double;

    .line 28
    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v0

    iput-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->longitude:Ljava/lang/Double;

    .line 29
    invoke-virtual {p0, p1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->checkLocationMocked(Landroid/location/Location;)V

    :cond_6
    return-void

    .line 30
    :cond_7
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type android.location.LocationManager"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    move-exception p1

    .line 31
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final getLocationDetails()Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;
    .locals 12

    const/4 v0, 0x1

    const/4 v1, 0x0

    .line 1
    :try_start_0
    invoke-static {p0, v1, v0, v1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->getLocation$default(Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;Ljava/lang/Boolean;ILjava/lang/Object;)V

    .line 2
    new-instance v0, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->mContext:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;->isMockSettingsON()Z

    move-result v0

    .line 3
    new-instance v1, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2}, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;-><init>(Landroid/content/Context;)V

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;->areThereMockPermissionApps()Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;

    move-result-object v1

    .line 4
    iget-object v4, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->longitude:Ljava/lang/Double;

    .line 5
    iget-object v3, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->latitude:Ljava/lang/Double;

    .line 6
    iget-boolean v2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->canGetLocation:Z

    .line 7
    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->getAreThereMockPermissionAppsInstalled()Z

    move-result v5

    .line 8
    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->getAllMockLocationAppPackages()Ljava/util/List;

    move-result-object v8

    .line 9
    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->getAllMockLocationApps()Ljava/util/List;

    move-result-object v9

    .line 10
    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isLocationMightBeMocked:Z

    .line 11
    new-instance v11, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;

    .line 12
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    .line 13
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    .line 14
    invoke-static {v5}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    .line 15
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v10

    move-object v2, v11

    move-object v5, v6

    move-object v6, v0

    .line 16
    invoke-direct/range {v2 .. v10}, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;-><init>(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v11

    :catch_0
    move-exception v0

    .line 17
    new-instance v1, Ljava/lang/Exception;

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.method protected final getLocationManager()Landroid/location/LocationManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    return-object v0
.end method

.method public final getLongitude()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->longitude:Ljava/lang/Double;

    return-object v0
.end method

.method public final isGPSEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isGPSEnabled:Z

    return v0
.end method

.method public final isLocationMightBeMocked()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isLocationMightBeMocked:Z

    return v0
.end method

.method public final isNetworkAccessPermissionGranted()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isNetworkAccessPermissionGranted:Z

    return v0
.end method

.method public final isNetworkEnabled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isNetworkEnabled:Z

    return v0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 1

    const-string v0, "arg0"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public onLocationChanged(Landroid/location/Location;)V
    .locals 1

    const-string v0, "location"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onProviderDisabled(Ljava/lang/String;)V
    .locals 1

    const-string v0, "provider"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onProviderEnabled(Ljava/lang/String;)V
    .locals 1

    const-string v0, "provider"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 0

    const-string p2, "provider"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "extras"

    invoke-static {p3, p1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final setCanGetLocation(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->canGetLocation:Z

    return-void
.end method

.method public final setGPSEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isGPSEnabled:Z

    return-void
.end method

.method public final setLatitude(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->latitude:Ljava/lang/Double;

    return-void
.end method

.method protected final setLocationManager(Landroid/location/LocationManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->locationManager:Landroid/location/LocationManager;

    return-void
.end method

.method public final setLocationMightBeMocked(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isLocationMightBeMocked:Z

    return-void
.end method

.method public final setLongitude(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->longitude:Ljava/lang/Double;

    return-void
.end method

.method public final setNetworkAccessPermissionGranted(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isNetworkAccessPermissionGranted:Z

    return-void
.end method

.method public final setNetworkEnabled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/CurrentLocation;->isNetworkEnabled:Z

    return-void
.end method

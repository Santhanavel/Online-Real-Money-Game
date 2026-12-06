.class public final Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;
.super Ljava/lang/Object;
.source "LocationSpoofDetector.kt"


# instance fields
.field private final context:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "appContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;->context:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final areThereMockPermissionApps()Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    const/16 v1, 0x80

    .line 2
    invoke-virtual {v0, v1}, Landroid/content/pm/PackageManager;->getInstalledApplications(I)Ljava/util/List;

    move-result-object v1

    const-string v2, "pm.getInstalledApplicati\u2026ageManager.GET_META_DATA)"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 3
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 4
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v4, 0x0

    const/4 v5, 0x0

    :cond_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Landroid/content/pm/ApplicationInfo;

    .line 6
    :try_start_0
    iget-object v7, v6, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    const/16 v8, 0x1000

    invoke-virtual {v0, v7, v8}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v7

    .line 7
    iget-object v8, v7, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    if-eqz v8, :cond_0

    .line 8
    array-length v9, v8

    const/4 v10, 0x0

    :goto_0
    if-ge v10, v9, :cond_0

    add-int/lit8 v11, v10, 0x1

    .line 9
    aget-object v10, v8, v10

    const-string v12, "android.permission.ACCESS_MOCK_LOCATION"

    .line 10
    invoke-static {v10, v12}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-eqz v10, :cond_2

    iget-object v10, v6, Landroid/content/pm/ApplicationInfo;->packageName:Ljava/lang/String;

    iget-object v12, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;->context:Landroid/content/Context;

    invoke-virtual {v12}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v12

    invoke-static {v10, v12}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v10

    if-nez v10, :cond_2

    add-int/lit8 v5, v5, 0x1

    if-eqz v6, :cond_1

    .line 11
    invoke-virtual {v0, v6}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    move-result-object v10

    goto :goto_1

    :cond_1
    const-string v10, "(unknown)"

    :goto_1
    check-cast v10, Ljava/lang/String;

    .line 12
    invoke-virtual {v7}, Landroid/content/pm/PackageInfo;->toString()Ljava/lang/String;

    move-result-object v12

    const-string v13, "packageInfo.toString()"

    invoke-static {v12, v13}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-interface {v2, v12}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    invoke-interface {v3, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_2
    move v10, v11

    goto :goto_0

    :catch_0
    move-exception v0

    .line 14
    new-instance v1, Ljava/lang/Exception;

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw v1

    .line 15
    :cond_3
    new-instance v0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;

    if-lez v5, :cond_4

    const/4 v4, 0x1

    :cond_4
    invoke-direct {v0, v4, v2, v3}, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;-><init>(ZLjava/util/List;Ljava/util/List;)V

    return-object v0
.end method

.method public final isMockSettingsON()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/LocationSpoofDetector;->context:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    const-string v1, "mock_location"

    invoke-static {v0, v1}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "0"

    .line 2
    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

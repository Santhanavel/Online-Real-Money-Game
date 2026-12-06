.class public final Lcom/appsflyer/internal/cf;
.super Lcom/appsflyer/internal/co;
.source ""


# static fields
.field private static AFVersionDeclaration:Ljava/lang/String; = null

.field private static AppsFlyer2dXConversionCallback:I = 0x0

.field private static onAppOpenAttributionNative:I = 0x1

.field private static onInstallConversionFailureNative:[I


# instance fields
.field private final getLevel:Landroid/content/SharedPreferences;

.field private final onInstallConversionDataLoadedNative:Lcom/appsflyer/internal/bz;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    invoke-static {}, Lcom/appsflyer/internal/cf;->AFLogger()V

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "https://%sregister.%s/api/v"

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/cf;->AFVersionDeclaration:Ljava/lang/String;

    sget v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v0, v0, 0x5f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eq v0, v2, :cond_1

    const/16 v0, 0x56

    :try_start_0
    div-int/2addr v0, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    throw v0

    :cond_1
    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 9

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/appsflyer/internal/cf;->AFVersionDeclaration:Ljava/lang/String;

    const/4 v2, 0x2

    new-array v2, v2, [Ljava/lang/Object;

    .line 2
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v3

    invoke-virtual {v3}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    aput-object v3, v2, v4

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v3

    invoke-virtual {v3}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    aput-object v3, v2, v4

    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    const/4 v3, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    move-object v2, p0

    move-object v8, p1

    .line 4
    invoke-direct/range {v2 .. v8}, Lcom/appsflyer/internal/co;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Landroid/content/Context;)V

    .line 5
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/cf;->getLevel:Landroid/content/SharedPreferences;

    .line 6
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object p1

    iput-object p1, p0, Lcom/appsflyer/internal/cf;->onInstallConversionDataLoadedNative:Lcom/appsflyer/internal/bz;

    return-void
.end method

.method private AFInAppEventParameterName(Lcom/appsflyer/CreateOneLinkHttpTask;)V
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 v0, v0, 0x65

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/cf;->getLevel:Landroid/content/SharedPreferences;

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 3
    iget-object v1, p1, Lcom/appsflyer/CreateOneLinkHttpTask;->AFInAppEventType:Ljava/lang/String;

    const-string v2, "afUninstallToken"

    .line 4
    invoke-interface {v0, v2, v1}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 5
    iget-wide v1, p1, Lcom/appsflyer/CreateOneLinkHttpTask;->AFInAppEventParameterName:J

    const-string v3, "afUninstallToken_received_time"

    .line 6
    invoke-interface {v0, v3, v1, v2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    .line 7
    invoke-virtual {p1}, Lcom/appsflyer/CreateOneLinkHttpTask;->AFKeystoreWrapper()Z

    move-result p1

    const-string v1, "afUninstallToken_queued"

    invoke-interface {v0, v1, p1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 8
    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    sget p1, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 p1, p1, 0x5

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method private static AFInAppEventType([II)Ljava/lang/String;
    .locals 12

    .line 11
    sget-object v0, Lcom/appsflyer/internal/dp;->valueOf:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x4

    :try_start_0
    new-array v1, v1, [C

    .line 12
    array-length v2, p0

    const/4 v3, 0x1

    shl-int/2addr v2, v3

    new-array v2, v2, [C

    .line 13
    sget-object v4, Lcom/appsflyer/internal/cf;->onInstallConversionFailureNative:[I

    invoke-virtual {v4}, [I->clone()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [I

    const/4 v5, 0x0

    .line 14
    sput v5, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    :goto_0
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    array-length v7, p0

    if-ge v6, v7, :cond_1

    .line 15
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    aget v6, p0, v6

    const/16 v7, 0x10

    shr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v5

    .line 16
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    aget v6, p0, v6

    int-to-char v6, v6

    aput-char v6, v1, v3

    .line 17
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v3

    aget v6, p0, v6

    shr-int/2addr v6, v7

    int-to-char v6, v6

    const/4 v8, 0x2

    aput-char v6, v1, v8

    .line 18
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v3

    aget v6, p0, v6

    int-to-char v6, v6

    const/4 v9, 0x3

    aput-char v6, v1, v9

    .line 19
    aget-char v6, v1, v5

    shl-int/2addr v6, v7

    aget-char v10, v1, v3

    add-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->values:I

    .line 20
    aget-char v6, v1, v8

    shl-int/2addr v6, v7

    aget-char v10, v1, v9

    add-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 21
    invoke-static {v4}, Lcom/appsflyer/internal/dp;->valueOf([I)V

    const/4 v6, 0x0

    :goto_1
    if-ge v6, v7, :cond_0

    .line 22
    sget v10, Lcom/appsflyer/internal/dp;->values:I

    aget v11, v4, v6

    xor-int/2addr v10, v11

    .line 23
    sput v10, Lcom/appsflyer/internal/dp;->values:I

    invoke-static {v10}, Lcom/appsflyer/internal/dp;->valueOf(I)I

    move-result v10

    sget v11, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    xor-int/2addr v10, v11

    sput v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 24
    sget v10, Lcom/appsflyer/internal/dp;->values:I

    .line 25
    sget v11, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    sput v11, Lcom/appsflyer/internal/dp;->values:I

    .line 26
    sput v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 27
    :cond_0
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    .line 28
    sget v10, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    sput v10, Lcom/appsflyer/internal/dp;->values:I

    .line 29
    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    aget v10, v4, v7

    xor-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 30
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    const/16 v10, 0x11

    aget v10, v4, v10

    xor-int/2addr v6, v10

    sput v6, Lcom/appsflyer/internal/dp;->values:I

    .line 31
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    .line 32
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    ushr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v5

    .line 33
    sget v6, Lcom/appsflyer/internal/dp;->values:I

    int-to-char v6, v6

    aput-char v6, v1, v3

    .line 34
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    ushr-int/2addr v6, v7

    int-to-char v6, v6

    aput-char v6, v1, v8

    .line 35
    sget v6, Lcom/appsflyer/internal/dp;->AFInAppEventType:I

    int-to-char v6, v6

    aput-char v6, v1, v9

    .line 36
    invoke-static {v4}, Lcom/appsflyer/internal/dp;->valueOf([I)V

    .line 37
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    aget-char v7, v1, v5

    aput-char v7, v2, v6

    .line 38
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v3

    aget-char v7, v1, v3

    aput-char v7, v2, v6

    .line 39
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v8

    aget-char v7, v1, v8

    aput-char v7, v2, v6

    .line 40
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    shl-int/2addr v6, v3

    add-int/2addr v6, v9

    aget-char v7, v1, v9

    aput-char v7, v2, v6

    .line 41
    sget v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    add-int/2addr v6, v8

    sput v6, Lcom/appsflyer/internal/dp;->AFKeystoreWrapper:I

    goto/16 :goto_0

    .line 42
    :cond_1
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v2, v5, p1}, Ljava/lang/String;-><init>([CII)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 43
    monitor-exit v0

    throw p0
.end method

.method static synthetic AFKeystoreWrapper(Lcom/appsflyer/internal/cf;)V
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 v0, v0, 0x27

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0}, Lcom/appsflyer/internal/cf;->AFLogger$LogLevel()V

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/16 p0, 0x2a

    :try_start_0
    div-int/2addr p0, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return-void

    :catchall_0
    move-exception p0

    throw p0
.end method

.method static AFLogger()V
    .locals 1

    const/16 v0, 0x12

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lcom/appsflyer/internal/cf;->onInstallConversionFailureNative:[I

    return-void

    :array_0
    .array-data 4
        -0x2f6db2f2
        -0x6a8425ff
        -0x22dd1cff
        0x646eceaa
        -0xf8e5d0e
        -0x62cf18a
        -0x7e628e94
        0x6f232fb4
        0x76e71209
        0x22155978
        0x338042f5
        0x2f327942
        -0x3cf5a3b7
        0x7668bf8e
        0x35e21cbe
        -0x33c3be64    # -4.9350256E7f
        0x65491f62
        0x1b6d63fd
    .end array-data
.end method

.method private AFLogger$LogLevel()V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v0, v0, 0x47

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v3, "Successfully registered for Uninstall Tracking"

    const-string v4, "sentRegisterRequestToAF"

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/cf;->onInstallConversionDataLoadedNative:Lcom/appsflyer/internal/bz;

    invoke-interface {v0, v4, v2}, Lcom/appsflyer/internal/bz;->AFInAppEventParameterName(Ljava/lang/String;Z)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/cf;->onInstallConversionDataLoadedNative:Lcom/appsflyer/internal/bz;

    invoke-interface {v0, v4, v1}, Lcom/appsflyer/internal/bz;->AFInAppEventParameterName(Ljava/lang/String;Z)V

    .line 3
    :goto_1
    invoke-static {v3}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    sget v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v0, v0, 0x3d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/lit8 v0, v0, 0x2

    return-void
.end method

.method private afWarnLog()Lcom/appsflyer/CreateOneLinkHttpTask;
    .locals 14

    .line 1
    iget-object v0, p0, Lcom/appsflyer/internal/cf;->getLevel:Landroid/content/SharedPreferences;

    const-string v1, "afUninstallToken"

    const/4 v2, 0x0

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    iget-object v3, p0, Lcom/appsflyer/internal/cf;->getLevel:Landroid/content/SharedPreferences;

    const-string v4, "afUninstallToken_received_time"

    const-wide/16 v5, 0x0

    invoke-interface {v3, v4, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v3

    .line 3
    iget-object v7, p0, Lcom/appsflyer/internal/cf;->getLevel:Landroid/content/SharedPreferences;

    const-string v8, "afUninstallToken_queued"

    const/4 v9, 0x0

    invoke-interface {v7, v8, v9}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v7

    .line 4
    iget-object v10, p0, Lcom/appsflyer/internal/cf;->onInstallConversionDataLoadedNative:Lcom/appsflyer/internal/bz;

    invoke-interface {v10, v8, v9}, Lcom/appsflyer/internal/bz;->AFInAppEventParameterName(Ljava/lang/String;Z)V

    const/16 v8, 0x4a

    if-nez v0, :cond_0

    const/16 v10, 0x4a

    goto :goto_0

    :cond_0
    const/16 v10, 0x61

    :goto_0
    const-string v11, ","

    const/4 v12, 0x2

    if-eq v10, v8, :cond_1

    goto :goto_2

    .line 5
    :cond_1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v8

    invoke-virtual {v8, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/16 v10, 0xf

    if-eqz v8, :cond_2

    const/4 v13, 0x2

    goto :goto_1

    :cond_2
    const/16 v13, 0xf

    :goto_1
    if-eq v13, v10, :cond_3

    .line 6
    sget v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v0, v0, 0x3b

    rem-int/lit16 v10, v0, 0x80

    sput v10, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/2addr v0, v12

    .line 7
    invoke-virtual {v8, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    .line 8
    array-length v8, v0

    add-int/lit8 v8, v8, -0x1

    aget-object v0, v0, v8

    :cond_3
    :goto_2
    cmp-long v8, v3, v5

    if-nez v8, :cond_5

    .line 9
    sget v5, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v5, v5, 0x43

    rem-int/lit16 v6, v5, 0x80

    sput v6, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/2addr v5, v12

    if-nez v5, :cond_4

    .line 10
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v5

    invoke-virtual {v5, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v5, 0x23

    .line 11
    :try_start_0
    div-int/2addr v5, v9
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_5

    goto :goto_3

    :catchall_0
    move-exception v0

    .line 12
    throw v0

    .line 13
    :cond_4
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v5

    invoke-virtual {v5, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_5

    .line 14
    :goto_3
    invoke-virtual {v1, v11}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v1

    .line 15
    array-length v5, v1

    if-lt v5, v12, :cond_5

    .line 16
    sget v5, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 v5, v5, 0x1d

    rem-int/lit16 v6, v5, 0x80

    sput v6, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/2addr v5, v12

    .line 17
    :try_start_1
    array-length v5, v1

    sub-int/2addr v5, v12

    aget-object v1, v1, v5

    invoke-static {v1}, Ljava/lang/Long;->parseLong(Ljava/lang/String;)J

    move-result-wide v3
    :try_end_1
    .catch Ljava/lang/NumberFormatException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_4

    :catch_0
    nop

    :cond_5
    :goto_4
    if-eqz v0, :cond_6

    .line 18
    new-instance v1, Lcom/appsflyer/CreateOneLinkHttpTask;

    invoke-direct {v1, v0, v3, v4, v7}, Lcom/appsflyer/CreateOneLinkHttpTask;-><init>(Ljava/lang/String;JZ)V

    return-object v1

    :cond_6
    return-object v2
.end method

.method private valueOf(Ljava/lang/String;)V
    .locals 12

    .line 9
    iget-object v0, p0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 10
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v1

    .line 11
    invoke-virtual {v1}, Lcom/appsflyer/internal/ab;->valueOf()Z

    move-result v2

    const/16 v3, 0x4d

    const/16 v4, 0x18

    if-eqz v2, :cond_0

    const/16 v2, 0x4d

    goto :goto_0

    :cond_0
    const/16 v2, 0x18

    :goto_0
    const/4 v5, 0x1

    const/4 v6, 0x2

    if-eq v2, v3, :cond_a

    .line 12
    invoke-virtual {v1}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v2

    invoke-interface {v2}, Lcom/appsflyer/internal/az;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v2

    .line 13
    iget-object v2, v2, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    if-nez v2, :cond_1

    const-string p1, "[registerUninstall] AppsFlyer\'s SDK cannot send any event without providing DevKey."

    .line 14
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    return-void

    .line 15
    :cond_1
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v3

    .line 16
    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    .line 17
    :try_start_0
    invoke-virtual {v3, v7, v8}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v7

    .line 18
    iget-object v9, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v10, "app_version_code"

    iget v11, v7, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {v11}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v9, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    iget-object v9, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v10, "app_version_name"

    iget-object v11, v7, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    invoke-interface {v9, v10, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iget-object v9, v7, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    invoke-virtual {v3, v9}, Landroid/content/pm/PackageManager;->getApplicationLabel(Landroid/content/pm/ApplicationInfo;)Ljava/lang/CharSequence;

    move-result-object v3

    invoke-interface {v3}, Ljava/lang/CharSequence;->toString()Ljava/lang/String;

    move-result-object v3

    .line 21
    iget-object v9, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v10, "app_name"

    invoke-interface {v9, v10, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    iget-wide v9, v7, Landroid/content/pm/PackageInfo;->firstInstallTime:J

    const-string v3, "yyyy-MM-dd_HHmmssZ"

    .line 23
    new-instance v7, Ljava/text/SimpleDateFormat;

    sget-object v11, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v7, v3, v11}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 24
    iget-object v3, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v11, "installDate"

    invoke-static {v7, v9, v10}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/text/SimpleDateFormat;J)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v3, v11, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v3

    const-string v7, "Exception while collecting application version info."

    .line 25
    invoke-static {v7, v3}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 26
    :goto_1
    iget-object v3, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    invoke-static {v0, v3}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Ljava/util/Map;)V

    .line 27
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName()Ljava/lang/String;

    move-result-object v3

    const/16 v7, 0x4e

    if-eqz v3, :cond_2

    const/16 v9, 0x4e

    goto :goto_2

    :cond_2
    const/16 v9, 0x15

    :goto_2
    if-eq v9, v7, :cond_3

    goto :goto_3

    .line 28
    :cond_3
    iget-object v7, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v9, "appUserId"

    invoke-interface {v7, v9, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    sget v3, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v3, v3, 0x47

    rem-int/lit16 v7, v3, 0x80

    sput v7, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/2addr v3, v6

    .line 30
    :goto_3
    :try_start_1
    iget-object v3, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v7, "model"

    sget-object v9, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-interface {v3, v7, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    iget-object v3, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const/4 v7, 0x4

    new-array v7, v7, [I

    const v9, -0xd3f79c8

    aput v9, v7, v8

    const v9, -0x12a5694e

    aput v9, v7, v5

    const v5, 0x2aaa6695

    aput v5, v7, v6

    const/4 v5, 0x3

    const v9, 0x62173726

    aput v9, v7, v5

    const-string v5, ""

    const/16 v9, 0x30

    invoke-static {v5, v9, v8, v8}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;CII)I

    move-result v5

    add-int/lit8 v5, v5, 0x6

    invoke-static {v7, v5}, Lcom/appsflyer/internal/cf;->AFInAppEventType([II)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    sget-object v7, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-interface {v3, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 32
    sget v3, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v3, v3, 0x45

    rem-int/lit16 v5, v3, 0x80

    sput v5, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/2addr v3, v6

    goto :goto_4

    :catchall_1
    move-exception v3

    const-string v5, "Exception while collecting device brand and model."

    .line 33
    invoke-static {v5, v3}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 34
    :goto_4
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v3

    const-string v5, "deviceTrackingDisabled"

    invoke-virtual {v3, v5, v8}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v3

    const/16 v7, 0x60

    if-eqz v3, :cond_4

    const/16 v4, 0x60

    :cond_4
    if-eq v4, v7, :cond_5

    goto :goto_5

    .line 35
    :cond_5
    iget-object v3, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v4, "true"

    invoke-interface {v3, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 36
    :goto_5
    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v3

    invoke-static {v3}, Lcom/appsflyer/internal/aa;->AFKeystoreWrapper(Landroid/content/ContentResolver;)Lcom/appsflyer/internal/g;

    move-result-object v3

    if-eqz v3, :cond_6

    .line 37
    iget-object v4, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    .line 38
    iget-object v5, v3, Lcom/appsflyer/internal/g;->AFInAppEventType:Ljava/lang/String;

    const-string v7, "amazon_aid"

    .line 39
    invoke-interface {v4, v7, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 40
    iget-object v4, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    .line 41
    iget-object v3, v3, Lcom/appsflyer/internal/g;->AFKeystoreWrapper:Ljava/lang/Boolean;

    .line 42
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const-string v5, "amazon_aid_limit"

    invoke-interface {v4, v5, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    :cond_6
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v3

    const-string v4, "advertiserId"

    invoke-virtual {v3, v4}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v5, 0x42

    if-eqz v3, :cond_7

    const/16 v7, 0x42

    goto :goto_6

    :cond_7
    const/16 v7, 0x25

    :goto_6
    if-eq v7, v5, :cond_8

    goto :goto_7

    .line 44
    :cond_8
    sget v5, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v5, v5, 0x47

    rem-int/lit16 v7, v5, 0x80

    sput v7, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/2addr v5, v6

    .line 45
    iget-object v5, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    invoke-interface {v5, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 46
    :goto_7
    iget-object v3, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v4, "devkey"

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    iget-object v2, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    new-instance v3, Ljava/lang/ref/WeakReference;

    invoke-direct {v3, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {v3}, Lcom/appsflyer/internal/ag;->values(Ljava/lang/ref/WeakReference;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "uid"

    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    iget-object v2, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v3, "af_gcm_token"

    invoke-interface {v2, v3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 49
    iget-object p1, p0, Lcom/appsflyer/internal/cf;->getLevel:Landroid/content/SharedPreferences;

    invoke-static {p1, v8}, Lcom/appsflyer/internal/ab;->values(Landroid/content/SharedPreferences;Z)I

    move-result p1

    .line 50
    iget-object v2, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    invoke-static {p1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    const-string v3, "launch_counter"

    invoke-interface {v2, v3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    iget-object p1, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v2

    const-string v3, "sdk"

    invoke-interface {p1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    invoke-virtual {v1, v0}, Lcom/appsflyer/internal/ab;->valueOf(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_9

    .line 53
    iget-object v0, p0, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    const-string v2, "channel"

    invoke-interface {v0, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    :cond_9
    new-instance p1, Ljava/lang/Thread;

    new-instance v0, Lcom/appsflyer/internal/cf$4;

    invoke-direct {v0, p0, v1}, Lcom/appsflyer/internal/cf$4;-><init>(Lcom/appsflyer/internal/cf;Lcom/appsflyer/internal/ab;)V

    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 55
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void

    :cond_a
    const-string p1, "CustomerUserId not set, Tracking is disabled"

    .line 56
    invoke-static {p1, v5}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;Z)V

    .line 57
    sget p1, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 p1, p1, 0xf

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/2addr p1, v6

    return-void
.end method

.method public static valueOf(Landroid/content/Context;)Z
    .locals 6

    .line 1
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v0

    invoke-virtual {v0}, Lcom/appsflyer/AppsFlyerLib;->isStopped()Z

    move-result v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq v0, v1, :cond_3

    :try_start_0
    const-string v0, "com.google.firebase.messaging.FirebaseMessagingService"

    .line 2
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    .line 3
    new-instance v0, Landroid/content/Intent;

    const-string v3, "com.google.firebase.MESSAGING_EVENT"

    const/4 v4, 0x0

    const-class v5, Lcom/appsflyer/FirebaseMessagingServiceListener;

    invoke-direct {v0, v3, v4, p0, v5}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;Landroid/content/Context;Ljava/lang/Class;)V

    .line 4
    invoke-static {p0, v0}, Lcom/appsflyer/internal/ad;->values(Landroid/content/Context;Landroid/content/Intent;)Z

    move-result p0
    :try_end_0
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p0, :cond_1

    const/4 p0, 0x0

    goto :goto_1

    :cond_1
    const/4 p0, 0x1

    :goto_1
    if-eqz p0, :cond_2

    goto :goto_2

    .line 5
    :cond_2
    sget p0, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 p0, p0, 0x27

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 p0, p0, 0x2

    return v1

    :catchall_0
    move-exception p0

    const-string v0, "An error occurred while trying to verify manifest declarations: "

    .line 6
    invoke-static {v0, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :catch_0
    :goto_2
    return v2

    .line 7
    :cond_3
    sget p0, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 p0, p0, 0x5

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 p0, p0, 0x2

    return v2
.end method

.method public static valueOf(Landroid/content/SharedPreferences;)Z
    .locals 2

    .line 8
    sget v0, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 v0, v0, 0x41

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x0

    const-string v1, "sentRegisterRequestToAF"

    invoke-interface {p0, v1, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    sget v0, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 v0, v0, 0x37

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 v0, v0, 0x2

    return p0
.end method


# virtual methods
.method public final AFInAppEventType(Ljava/lang/String;)V
    .locals 9

    if-eqz p1, :cond_4

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "[register] Firebase Refreshed Token = "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lcom/appsflyer/internal/cf;->afWarnLog()Lcom/appsflyer/CreateOneLinkHttpTask;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v1, v0, Lcom/appsflyer/CreateOneLinkHttpTask;->AFInAppEventType:Ljava/lang/String;

    .line 4
    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    .line 5
    :cond_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v0, :cond_2

    .line 6
    iget-wide v5, v0, Lcom/appsflyer/CreateOneLinkHttpTask;->AFInAppEventParameterName:J

    sub-long v5, v1, v5

    .line 7
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v7, 0x2

    invoke-virtual {v0, v7, v8}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v7

    cmp-long v0, v5, v7

    if-lez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v0, 0x1

    .line 8
    :goto_1
    iget-object v5, p0, Lcom/appsflyer/internal/cf;->getLevel:Landroid/content/SharedPreferences;

    invoke-static {v5}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/SharedPreferences;)Z

    move-result v5

    if-eqz v5, :cond_3

    if-eqz v0, :cond_3

    const/4 v3, 0x1

    .line 9
    :cond_3
    new-instance v0, Lcom/appsflyer/CreateOneLinkHttpTask;

    xor-int/lit8 v4, v3, 0x1

    invoke-direct {v0, p1, v1, v2, v4}, Lcom/appsflyer/CreateOneLinkHttpTask;-><init>(Ljava/lang/String;JZ)V

    invoke-direct {p0, v0}, Lcom/appsflyer/internal/cf;->AFInAppEventParameterName(Lcom/appsflyer/CreateOneLinkHttpTask;)V

    if-eqz v3, :cond_4

    .line 10
    invoke-direct {p0, p1}, Lcom/appsflyer/internal/cf;->valueOf(Ljava/lang/String;)V

    :cond_4
    return-void
.end method

.method public final afErrorLog()V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 v0, v0, 0x6b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-eqz v0, :cond_1

    .line 2
    invoke-direct {p0}, Lcom/appsflyer/internal/cf;->afWarnLog()Lcom/appsflyer/CreateOneLinkHttpTask;

    move-result-object v0

    .line 3
    :try_start_0
    array-length v4, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    const/4 v1, 0x1

    :cond_0
    if-eqz v1, :cond_7

    goto :goto_1

    :catchall_0
    move-exception v0

    .line 4
    throw v0

    .line 5
    :cond_1
    invoke-direct {p0}, Lcom/appsflyer/internal/cf;->afWarnLog()Lcom/appsflyer/CreateOneLinkHttpTask;

    move-result-object v0

    if-eqz v0, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x1

    :goto_0
    if-eqz v1, :cond_3

    goto :goto_3

    .line 6
    :cond_3
    :goto_1
    invoke-virtual {v0}, Lcom/appsflyer/CreateOneLinkHttpTask;->AFKeystoreWrapper()Z

    move-result v1

    const/16 v2, 0x22

    if-eqz v1, :cond_4

    const/16 v1, 0x22

    goto :goto_2

    :cond_4
    const/4 v1, 0x5

    :goto_2
    if-eq v1, v2, :cond_5

    goto :goto_3

    :cond_5
    sget v1, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    add-int/lit8 v1, v1, 0x43

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    rem-int/lit8 v1, v1, 0x2

    const-string v2, "Resending Uninstall token to AF servers: "

    if-eqz v1, :cond_6

    .line 7
    iget-object v0, v0, Lcom/appsflyer/CreateOneLinkHttpTask;->AFInAppEventType:Ljava/lang/String;

    .line 8
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 9
    invoke-direct {p0, v0}, Lcom/appsflyer/internal/cf;->valueOf(Ljava/lang/String;)V

    :try_start_1
    array-length v0, v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception v0

    .line 10
    throw v0

    .line 11
    :cond_6
    iget-object v0, v0, Lcom/appsflyer/CreateOneLinkHttpTask;->AFInAppEventType:Ljava/lang/String;

    .line 12
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 13
    invoke-direct {p0, v0}, Lcom/appsflyer/internal/cf;->valueOf(Ljava/lang/String;)V

    :cond_7
    :goto_3
    sget v0, Lcom/appsflyer/internal/cf;->AppsFlyer2dXConversionCallback:I

    add-int/lit8 v0, v0, 0x69

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/cf;->onAppOpenAttributionNative:I

    rem-int/lit8 v0, v0, 0x2

    return-void
.end method

.class public final Lcom/appsflyer/internal/ab;
.super Lcom/appsflyer/AppsFlyerLib;
.source ""


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/appsflyer/internal/ab$a;,
        Lcom/appsflyer/internal/ab$e;,
        Lcom/appsflyer/internal/ab$d;
    }
.end annotation


# static fields
.field public static volatile AFInAppEventParameterName:Lcom/appsflyer/AppsFlyerConversionListener; = null

.field public static final AFInAppEventType:Ljava/lang/String;

.field public static final AFKeystoreWrapper:Ljava/lang/String;

.field private static AFLogger$LogLevel:Ljava/lang/String; = null

.field private static final AFVersionDeclaration:Ljava/lang/String;

.field private static afErrorLog:Ljava/lang/String; = null

.field private static afWarnLog:Ljava/lang/String; = null

.field private static enableLocationCollection:I = 0x1

.field private static getInstance:I

.field private static getLevel:Ljava/lang/String;

.field private static init:Ljava/lang/String;

.field private static onInstallConversionDataLoadedNative:Ljava/lang/String;

.field private static onInstallConversionFailureNative:Lcom/appsflyer/internal/ab;

.field private static onPause:I

.field private static setAndroidIdData:I

.field private static setImeiData:[S

.field private static setOaidData:[B

.field private static updateServerUninstallToken:I

.field static final valueOf:Ljava/lang/String;

.field static values:Lcom/appsflyer/AppsFlyerInAppPurchaseValidatorListener;


# instance fields
.field public AFLogger:Lcom/appsflyer/internal/x;

.field private AppsFlyer2dXConversionCallback:J

.field private AppsFlyerConversionListener:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private AppsFlyerInAppPurchaseValidatorListener:Z

.field private AppsFlyerLib:Ljava/lang/String;

.field afDebugLog:Ljava/lang/String;

.field afInfoLog:J

.field afRDLog:Ljava/lang/String;

.field private final getSdkVersion:Lcom/appsflyer/internal/bc;

.field private onAppOpenAttribution:Z

.field private onAppOpenAttributionNative:J

.field private onAttributionFailure:Landroid/app/Application;

.field private onAttributionFailureNative:J

.field private onConversionDataFail:Ljava/lang/String;

.field private onConversionDataSuccess:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Long;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final onDeepLinking:Lcom/appsflyer/internal/an;

.field private onDeepLinkingNative:Z

.field private onResponse:Z

.field private onResponseError:Z

.field private onResponseErrorNative:Ljava/util/concurrent/ScheduledExecutorService;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field private onResponseNative:Z

.field private onValidateInApp:Lcom/appsflyer/internal/ax;

.field private onValidateInAppFailure:Landroid/content/SharedPreferences;

.field private final stop:Ljava/util/concurrent/Executor;


# direct methods
.method static constructor <clinit>()V
    .locals 18

    invoke-static {}, Lcom/appsflyer/internal/ab;->afErrorLog()V

    const-string v0, "178"

    .line 1
    sput-object v0, Lcom/appsflyer/internal/ab;->valueOf:Ljava/lang/String;

    .line 2
    invoke-static {}, Landroid/view/ViewConfiguration;->getGlobalActionKeyTimeout()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    const-string v5, "6.6.1"

    const/4 v6, 0x0

    const/4 v7, 0x0

    const-string v8, "https://%sstats.%s/stats"

    const-string v9, "/androidevent?buildnumber=6.6.1&app_id="

    const-string v10, "https://%sadrevenue.%s/api/v"

    const-string v11, "/android?buildnumber=6.6.1&app_id="

    const-string v12, "/androidevent?app_id="

    const-string v13, "https://%sconversions.%s/api/v"

    const-string v14, "https://%slaunches.%s/api/v"

    const-string v15, "https://%sinapps.%s/api/v"

    const-string v4, "https://%sattr.%s/api/v"

    cmp-long v16, v0, v2

    add-int/lit8 v0, v16, -0x1f

    const v1, -0x4c148ffa

    invoke-static {}, Landroid/view/ViewConfiguration;->getTapTimeout()I

    move-result v2

    shr-int/lit8 v2, v2, 0x10

    add-int/2addr v2, v1

    invoke-static {}, Landroid/media/AudioTrack;->getMinVolume()F

    move-result v1

    cmpl-float v1, v1, v6

    int-to-short v1, v1

    invoke-static {v7, v7}, Landroid/view/View;->getDefaultSize(II)I

    move-result v3

    rsub-int/lit8 v3, v3, 0x4

    int-to-byte v3, v3

    const v16, 0x5b287f3d

    invoke-static {v6, v6}, Landroid/graphics/PointF;->length(FF)F

    move-result v17

    cmpl-float v6, v17, v6

    add-int v6, v6, v16

    invoke-static {v0, v2, v1, v3, v6}, Lcom/appsflyer/internal/ab;->AFInAppEventType(IISBI)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v0

    invoke-virtual {v5, v7, v0}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ab;->AFInAppEventType:Ljava/lang/String;

    .line 3
    sput-object v8, Lcom/appsflyer/internal/ab;->afErrorLog:Ljava/lang/String;

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/appsflyer/internal/ab;->AFInAppEventType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper:Ljava/lang/String;

    .line 5
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v10}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lcom/appsflyer/internal/ab;->AFInAppEventType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ab;->getLevel:Ljava/lang/String;

    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/appsflyer/internal/ab;->AFInAppEventType:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ab;->AFVersionDeclaration:Ljava/lang/String;

    .line 7
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v13}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lcom/appsflyer/internal/ab;->AFVersionDeclaration:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ab;->afWarnLog:Ljava/lang/String;

    .line 8
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v14}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lcom/appsflyer/internal/ab;->AFVersionDeclaration:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ab;->AFLogger$LogLevel:Ljava/lang/String;

    .line 9
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v15}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lcom/appsflyer/internal/ab;->AFVersionDeclaration:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ab;->init:Ljava/lang/String;

    .line 10
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v1, Lcom/appsflyer/internal/ab;->AFVersionDeclaration:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lcom/appsflyer/internal/ab;->onInstallConversionDataLoadedNative:Ljava/lang/String;

    const/4 v0, 0x0

    .line 11
    sput-object v0, Lcom/appsflyer/internal/ab;->values:Lcom/appsflyer/AppsFlyerInAppPurchaseValidatorListener;

    .line 12
    sput-object v0, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName:Lcom/appsflyer/AppsFlyerConversionListener;

    .line 13
    new-instance v0, Lcom/appsflyer/internal/ab;

    invoke-direct {v0}, Lcom/appsflyer/internal/ab;-><init>()V

    sput-object v0, Lcom/appsflyer/internal/ab;->onInstallConversionFailureNative:Lcom/appsflyer/internal/ab;

    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0xd

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    const/16 v0, 0x4c

    :try_start_0
    div-int/2addr v0, v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    move-object v1, v0

    throw v1

    :cond_1
    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/appsflyer/AppsFlyerLib;-><init>()V

    const-wide/16 v0, -0x1

    .line 2
    iput-wide v0, p0, Lcom/appsflyer/internal/ab;->AppsFlyer2dXConversionCallback:J

    .line 3
    iput-wide v0, p0, Lcom/appsflyer/internal/ab;->onAttributionFailureNative:J

    .line 4
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x5

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/appsflyer/internal/ab;->onAppOpenAttributionNative:J

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lcom/appsflyer/internal/ab;->onResponseNative:Z

    const/4 v1, 0x0

    .line 6
    iput-object v1, p0, Lcom/appsflyer/internal/ab;->onResponseErrorNative:Ljava/util/concurrent/ScheduledExecutorService;

    .line 7
    iput-boolean v0, p0, Lcom/appsflyer/internal/ab;->onDeepLinkingNative:Z

    .line 8
    new-instance v1, Lcom/appsflyer/internal/an;

    invoke-direct {v1}, Lcom/appsflyer/internal/an;-><init>()V

    iput-object v1, p0, Lcom/appsflyer/internal/ab;->onDeepLinking:Lcom/appsflyer/internal/an;

    .line 9
    iput-boolean v0, p0, Lcom/appsflyer/internal/ab;->onResponse:Z

    .line 10
    iput-boolean v0, p0, Lcom/appsflyer/internal/ab;->AppsFlyerInAppPurchaseValidatorListener:Z

    .line 11
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ab;->stop:Ljava/util/concurrent/Executor;

    .line 12
    invoke-static {}, Lcom/appsflyer/AFVersionDeclaration;->init()V

    .line 13
    new-instance v0, Lcom/appsflyer/internal/bc;

    invoke-direct {v0}, Lcom/appsflyer/internal/bc;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    return-void
.end method

.method private static AFInAppEventParameterName(Landroid/content/SharedPreferences;)I
    .locals 4

    .line 119
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x3b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x17

    if-eqz v0, :cond_0

    const/16 v0, 0x17

    goto :goto_0

    :cond_0
    const/16 v0, 0x55

    :goto_0
    const/4 v2, 0x1

    const-string v3, "appsFlyerAdRevenueCount"

    invoke-static {p0, v3, v2}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Landroid/content/SharedPreferences;Ljava/lang/String;Z)I

    move-result p0

    return p0
.end method

.method private static AFInAppEventParameterName(Landroid/content/SharedPreferences;Ljava/lang/String;Z)I
    .locals 4

    const/4 v0, 0x0

    .line 120
    invoke-interface {p0, p1, v0}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v1

    const/4 v2, 0x1

    if-eqz p2, :cond_0

    const/4 p2, 0x1

    goto :goto_0

    :cond_0
    const/4 p2, 0x0

    :goto_0
    if-eq p2, v2, :cond_1

    goto :goto_4

    .line 121
    :cond_1
    sget p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p2, p2, 0x2b

    rem-int/lit16 v3, p2, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p2, p2, 0x2

    if-nez p2, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x1

    :goto_1
    if-eq v0, v2, :cond_3

    add-int/lit8 v1, v1, 0x46

    .line 122
    :goto_2
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 123
    invoke-interface {p0, p1, v1}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 124
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V

    goto :goto_3

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    .line 125
    :goto_3
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x5b

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    .line 126
    :goto_4
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object p0

    invoke-virtual {p0}, Lcom/appsflyer/internal/aj;->afErrorLog()Z

    move-result p0

    if-eqz p0, :cond_4

    .line 127
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object p0

    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/aj;->AFInAppEventType(Ljava/lang/String;)V

    .line 128
    :cond_4
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x15

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    if-nez p0, :cond_5

    const/4 p0, 0x0

    :try_start_0
    array-length p0, p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v1

    :catchall_0
    move-exception p0

    throw p0

    :cond_5
    return v1
.end method

.method public static AFInAppEventParameterName()Ljava/lang/String;
    .locals 2

    .line 24
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x37

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v1, "AppUserId"

    if-eqz v0, :cond_1

    invoke-static {v1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    invoke-static {v1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    :try_start_0
    invoke-super {v1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return-object v0

    :catchall_0
    move-exception v0

    throw v0
.end method

.method public static AFInAppEventParameterName(Lcom/appsflyer/internal/bz;Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    .line 112
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v2, 0x4f

    if-nez v0, :cond_0

    const/16 v0, 0x4a

    goto :goto_0

    :cond_0
    const/16 v0, 0x4f

    :goto_0
    const/4 v3, 0x0

    const-string v4, "CACHED_CHANNEL"

    if-eq v0, v2, :cond_2

    .line 113
    invoke-interface {p0, v4, v3}, Lcom/appsflyer/internal/bz;->values(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 114
    :try_start_0
    invoke-super {v3}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    const/4 v2, 0x1

    :goto_1
    if-eq v2, v1, :cond_4

    goto :goto_3

    :catchall_0
    move-exception p0

    .line 115
    throw p0

    .line 116
    :cond_2
    invoke-interface {p0, v4, v3}, Lcom/appsflyer/internal/bz;->values(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    const/16 v1, 0x4f

    goto :goto_2

    :cond_3
    const/16 v1, 0x3b

    :goto_2
    if-eq v1, v2, :cond_5

    .line 117
    :cond_4
    invoke-interface {p0, v4, p1}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1

    .line 118
    :cond_5
    :goto_3
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x27

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    return-object v0
.end method

.method private static AFInAppEventParameterName(Ljava/lang/String;)Ljava/lang/String;
    .locals 9

    .line 84
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x21

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/4 v1, 0x2

    rem-int/2addr v0, v1

    if-nez p0, :cond_0

    const/16 v0, 0x3c

    goto :goto_0

    :cond_0
    const/4 v0, 0x2

    :goto_0
    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    return-object v2

    :cond_1
    const-string v0, "fb\\d*?://authorize.*"

    .line 85
    invoke-virtual {p0, v0}, Ljava/lang/String;->matches(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_d

    .line 86
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x5f

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v0, v1

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    const-string v5, "access_token"

    if-eqz v0, :cond_4

    .line 87
    invoke-virtual {p0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    :try_start_0
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    goto :goto_2

    :cond_3
    const/4 v0, 0x1

    :goto_2
    if-eq v0, v3, :cond_d

    goto :goto_4

    :catchall_0
    move-exception p0

    .line 88
    throw p0

    .line 89
    :cond_4
    invoke-virtual {p0, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v0

    const/16 v2, 0x1e

    if-eqz v0, :cond_5

    const/4 v0, 0x4

    goto :goto_3

    :cond_5
    const/16 v0, 0x1e

    :goto_3
    if-eq v0, v2, :cond_d

    .line 90
    :goto_4
    invoke-static {p0}, Lcom/appsflyer/internal/ab;->valueOf(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 91
    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v2

    if-nez v2, :cond_7

    .line 92
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x41

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v0, v1

    if-nez v0, :cond_6

    const/16 v0, 0x2f

    :try_start_1
    div-int/2addr v0, v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-object p0

    :catchall_1
    move-exception p0

    throw p0

    :cond_6
    return-object p0

    .line 93
    :cond_7
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    const-string v3, "&"

    .line 94
    invoke-virtual {v0, v3}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v4

    if-eqz v4, :cond_8

    .line 95
    new-instance v2, Ljava/util/ArrayList;

    invoke-virtual {v0, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    invoke-direct {v2, v4}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    goto :goto_5

    .line 96
    :cond_8
    invoke-virtual {v2, v0}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 97
    :goto_5
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 98
    invoke-virtual {v2}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v2

    .line 99
    :goto_6
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_c

    .line 100
    sget v6, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v6, v6, 0x31

    rem-int/lit16 v7, v6, 0x80

    sput v7, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v6, v1

    .line 101
    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    .line 102
    invoke-virtual {v6, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v7

    if-eqz v7, :cond_9

    .line 103
    invoke-interface {v2}, Ljava/util/Iterator;->remove()V

    goto :goto_6

    .line 104
    :cond_9
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->length()I

    move-result v7

    if-eqz v7, :cond_a

    .line 105
    sget v7, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v7, v7, 0x7d

    rem-int/lit16 v8, v7, 0x80

    sput v8, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v7, v1

    .line 106
    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_7

    :cond_a
    const-string v7, "?"

    .line 107
    invoke-virtual {v6, v7}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v8

    if-nez v8, :cond_b

    .line 108
    invoke-virtual {v4, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 109
    :cond_b
    :goto_7
    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 110
    sget v6, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v6, v6, 0x5b

    rem-int/lit16 v7, v6, 0x80

    sput v7, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v6, v1

    goto :goto_6

    .line 111
    :cond_c
    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object p0

    :cond_d
    return-object p0
.end method

.method public static AFInAppEventParameterName(Ljava/net/HttpURLConnection;)Ljava/lang/String;
    .locals 8
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 137
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/4 v1, 0x0

    .line 138
    :try_start_0
    invoke-virtual {p0}, Ljava/net/HttpURLConnection;->getErrorStream()Ljava/io/InputStream;

    move-result-object v2

    const/16 v3, 0x48

    if-nez v2, :cond_0

    const/16 v4, 0x48

    goto :goto_0

    :cond_0
    const/16 v4, 0x41

    :goto_0
    if-eq v4, v3, :cond_1

    goto :goto_1

    .line 139
    :cond_1
    invoke-virtual {p0}, Ljava/net/URLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v2

    .line 140
    :goto_1
    new-instance v3, Ljava/io/InputStreamReader;

    invoke-direct {v3, v2}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 141
    :try_start_1
    new-instance v2, Ljava/io/BufferedReader;

    invoke-direct {v2, v3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    const/4 v1, 0x0

    .line 142
    sget v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v4, v4, 0x75

    rem-int/lit16 v5, v4, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v4, v4, 0x2

    .line 143
    :goto_2
    :try_start_2
    invoke-virtual {v2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_4

    const/16 v5, 0x10

    if-eqz v1, :cond_2

    const/16 v1, 0x10

    goto :goto_3

    :cond_2
    const/16 v1, 0x3d

    :goto_3
    if-eq v1, v5, :cond_3

    const-string v1, ""

    goto :goto_4

    :cond_3
    const/16 v1, 0xa

    .line 144
    invoke-static {v1}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    .line 145
    sget v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v5, v5, 0x5

    rem-int/lit16 v6, v5, 0x80

    sput v6, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v5, v5, 0x2

    .line 146
    :goto_4
    :try_start_3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    const/4 v1, 0x1

    goto :goto_2

    .line 147
    :cond_4
    :try_start_4
    invoke-virtual {v2}, Ljava/io/Reader;->close()V

    .line 148
    invoke-virtual {v3}, Ljava/io/Reader;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_9

    :catchall_0
    move-exception v1

    goto :goto_5

    :catchall_1
    move-exception v2

    move-object v7, v2

    move-object v2, v1

    move-object v1, v7

    goto :goto_5

    :catchall_2
    move-exception v2

    move-object v3, v1

    move-object v1, v2

    move-object v2, v3

    .line 149
    :goto_5
    :try_start_5
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "Could not read connection response from: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/net/URLConnection;->getURL()Ljava/net/URL;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v4, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0, v1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    if-eqz v2, :cond_5

    .line 150
    :try_start_6
    invoke-virtual {v2}, Ljava/io/Reader;->close()V

    goto :goto_6

    :catchall_3
    move-exception p0

    goto :goto_8

    :cond_5
    :goto_6
    const/16 p0, 0x3a

    if-eqz v3, :cond_6

    const/16 v1, 0x63

    goto :goto_7

    :cond_6
    const/16 v1, 0x3a

    :goto_7
    if-eq v1, p0, :cond_7

    .line 151
    invoke-virtual {v3}, Ljava/io/Reader;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    goto :goto_9

    .line 152
    :goto_8
    invoke-static {p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/Throwable;)V

    .line 153
    :cond_7
    :goto_9
    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    .line 154
    :try_start_7
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V
    :try_end_7
    .catch Lorg/json/JSONException; {:try_start_7 .. :try_end_7} :catch_0

    return-object p0

    .line 155
    :catch_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    :try_start_8
    const-string v1, "string_response"

    .line 156
    invoke-virtual {v0, v1, p0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 157
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0
    :try_end_8
    .catch Lorg/json/JSONException; {:try_start_8 .. :try_end_8} :catch_1

    return-object p0

    .line 158
    :catch_1
    new-instance p0, Lorg/json/JSONObject;

    invoke-direct {p0}, Lorg/json/JSONObject;-><init>()V

    invoke-virtual {p0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p0

    return-object p0

    :catchall_4
    move-exception p0

    if-eqz v2, :cond_8

    .line 159
    :try_start_9
    invoke-virtual {v2}, Ljava/io/Reader;->close()V

    goto :goto_a

    :catchall_5
    move-exception v0

    goto :goto_b

    :cond_8
    :goto_a
    if-eqz v3, :cond_9

    .line 160
    invoke-virtual {v3}, Ljava/io/Reader;->close()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    goto :goto_c

    .line 161
    :goto_b
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/Throwable;)V

    .line 162
    :cond_9
    :goto_c
    throw p0
.end method

.method static synthetic AFInAppEventParameterName(Lcom/appsflyer/internal/ab;Ljava/util/concurrent/ScheduledExecutorService;)Ljava/util/concurrent/ScheduledExecutorService;
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x6d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    iput-object p1, p0, Lcom/appsflyer/internal/ab;->onResponseErrorNative:Ljava/util/concurrent/ScheduledExecutorService;

    if-eq v0, v1, :cond_1

    const/4 p0, 0x0

    :try_start_0
    array-length p0, p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    :goto_1
    return-object p1
.end method

.method private AFInAppEventParameterName(Landroid/content/Context;)V
    .locals 12

    .line 4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/ab;->AppsFlyerConversionListener:Ljava/util/Map;

    .line 5
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 6
    new-instance v2, Lcom/appsflyer/internal/ab$1;

    invoke-direct {v2, p0, v0, v1}, Lcom/appsflyer/internal/ab$1;-><init>(Lcom/appsflyer/internal/ab;J)V

    :try_start_0
    const-string v0, "com.facebook.FacebookSdk"

    .line 7
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "sdkInitialize"

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    .line 8
    const-class v5, Landroid/content/Context;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    invoke-virtual {v0, v1, v4}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    new-array v1, v3, [Ljava/lang/Object;

    aput-object p1, v1, v6

    const/4 v4, 0x0

    .line 9
    invoke-virtual {v0, v4, v1}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    const-string v0, "com.facebook.applinks.AppLinkData"

    .line 10
    invoke-static {v0}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v0

    const-string v1, "com.facebook.applinks.AppLinkData$CompletionHandler"

    .line 11
    invoke-static {v1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v5, "fetchDeferredAppLinkData"

    const/4 v7, 0x3

    new-array v8, v7, [Ljava/lang/Class;

    .line 12
    const-class v9, Landroid/content/Context;

    aput-object v9, v8, v6

    const-class v9, Ljava/lang/String;

    aput-object v9, v8, v3

    const/4 v9, 0x2

    aput-object v1, v8, v9

    invoke-virtual {v0, v5, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v5

    .line 13
    new-instance v8, Lcom/appsflyer/internal/o$1;

    invoke-direct {v8, v0, v2}, Lcom/appsflyer/internal/o$1;-><init>(Ljava/lang/Class;Lcom/appsflyer/internal/o$b;)V

    .line 14
    invoke-virtual {v1}, Ljava/lang/Class;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v0

    new-array v10, v3, [Ljava/lang/Class;

    aput-object v1, v10, v6

    invoke-static {v0, v10, v8}, Ljava/lang/reflect/Proxy;->newProxyInstance(Ljava/lang/ClassLoader;[Ljava/lang/Class;Ljava/lang/reflect/InvocationHandler;)Ljava/lang/Object;

    move-result-object v0

    .line 15
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const-string v8, "facebook_app_id"

    const-string v10, "string"

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v1, v8, v10, v11}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    invoke-virtual {p1, v1}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    .line 16
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    const/16 v10, 0x63

    if-eqz v8, :cond_0

    const/16 v8, 0x63

    goto :goto_0

    :cond_0
    const/16 v8, 0xd

    :goto_0
    if-eq v8, v10, :cond_1

    new-array v7, v7, [Ljava/lang/Object;

    aput-object p1, v7, v6

    aput-object v1, v7, v3

    aput-object v0, v7, v9

    .line 17
    invoke-virtual {v5, v4, v7}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catch Ljava/lang/NoSuchMethodException; {:try_start_0 .. :try_end_0} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_0 .. :try_end_0} :catch_0

    .line 18
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x7d

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p1, v9

    return-void

    :cond_1
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x17

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p1, v9

    :try_start_1
    const-string p1, "Facebook app id not defined in resources"

    .line 19
    invoke-interface {v2, p1}, Lcom/appsflyer/internal/o$b;->AFInAppEventType(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/NoSuchMethodException; {:try_start_1 .. :try_end_1} :catch_3
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_2
    .catch Ljava/lang/ClassNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/IllegalAccessException; {:try_start_1 .. :try_end_1} :catch_0

    return-void

    :catch_0
    move-exception p1

    .line 20
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v2, p1}, Lcom/appsflyer/internal/o$b;->AFInAppEventType(Ljava/lang/String;)V

    return-void

    :catch_1
    move-exception p1

    .line 21
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v2, p1}, Lcom/appsflyer/internal/o$b;->AFInAppEventType(Ljava/lang/String;)V

    return-void

    :catch_2
    move-exception p1

    .line 22
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v2, p1}, Lcom/appsflyer/internal/o$b;->AFInAppEventType(Ljava/lang/String;)V

    return-void

    :catch_3
    move-exception p1

    .line 23
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v2, p1}, Lcom/appsflyer/internal/o$b;->AFInAppEventType(Ljava/lang/String;)V

    return-void
.end method

.method private AFInAppEventParameterName(Lcom/appsflyer/internal/h;)V
    .locals 11

    .line 163
    iget-object v0, p1, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    const/16 v1, 0x17

    if-nez v0, :cond_0

    const/16 v2, 0x17

    goto :goto_0

    :cond_0
    const/16 v2, 0x1a

    :goto_0
    if-eq v2, v1, :cond_1c

    .line 164
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    .line 165
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v2

    invoke-virtual {v2, v1}, Lcom/appsflyer/AppsFlyerProperties;->saveProperties(Landroid/content/SharedPreferences;)V

    .line 166
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v2

    if-nez v2, :cond_1

    .line 167
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "sendWithEvent from activity: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 168
    :cond_1
    invoke-virtual {p1}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper()Z

    move-result v2

    .line 169
    instance-of v3, p1, Lcom/appsflyer/internal/ct;

    .line 170
    instance-of v4, p1, Lcom/appsflyer/internal/cp;

    .line 171
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Lcom/appsflyer/internal/h;)Ljava/util/Map;

    move-result-object v5

    const-string v6, "appsflyerKey"

    .line 172
    invoke-interface {v5, v6}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    const/4 v7, 0x2

    if-eqz v6, :cond_1a

    .line 173
    sget v8, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v8, v8, 0x45

    rem-int/lit16 v9, v8, 0x80

    sput v9, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v8, v7

    .line 174
    invoke-virtual {v6}, Ljava/lang/String;->length()I

    move-result v6

    const/4 v8, 0x0

    const/4 v9, 0x1

    if-nez v6, :cond_2

    const/4 v6, 0x1

    goto :goto_1

    :cond_2
    const/4 v6, 0x0

    :goto_1
    if-eq v6, v9, :cond_1a

    .line 175
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v6

    const/16 v10, 0x4d

    if-nez v6, :cond_3

    const/16 v6, 0x20

    goto :goto_2

    :cond_3
    const/16 v6, 0x4d

    :goto_2
    if-eq v6, v10, :cond_4

    const-string v6, "AppsFlyerLib.sendWithEvent"

    .line 176
    invoke-static {v6}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 177
    :cond_4
    invoke-static {v1, v8}, Lcom/appsflyer/internal/ab;->values(Landroid/content/SharedPreferences;Z)I

    move-result v1

    if-nez v4, :cond_9

    .line 178
    sget v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v4, v4, 0x63

    rem-int/lit16 v6, v4, 0x80

    sput v6, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v4, v7

    if-eqz v3, :cond_5

    goto :goto_4

    :cond_5
    if-eqz v2, :cond_6

    const/4 v3, 0x0

    goto :goto_3

    :cond_6
    const/4 v3, 0x1

    :goto_3
    if-eqz v3, :cond_7

    .line 179
    sget-object v3, Lcom/appsflyer/internal/ab;->init:Ljava/lang/String;

    new-array v4, v7, [Ljava/lang/Object;

    .line 180
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v8

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v9

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    goto :goto_5

    :cond_7
    if-ge v1, v7, :cond_8

    .line 181
    sget-object v3, Lcom/appsflyer/internal/ab;->afWarnLog:Ljava/lang/String;

    new-array v4, v7, [Ljava/lang/Object;

    .line 182
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v8

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v9

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    goto :goto_5

    .line 183
    :cond_8
    sget-object v3, Lcom/appsflyer/internal/ab;->AFLogger$LogLevel:Ljava/lang/String;

    new-array v4, v7, [Ljava/lang/Object;

    .line 184
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v8

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v9

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    goto :goto_5

    .line 185
    :cond_9
    :goto_4
    sget-object v3, Lcom/appsflyer/internal/ab;->onInstallConversionDataLoadedNative:Ljava/lang/String;

    new-array v4, v7, [Ljava/lang/Object;

    .line 186
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v8

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v6

    aput-object v6, v4, v9

    invoke-static {v3, v4}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    .line 187
    sget v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v4, v4, 0x9

    rem-int/lit16 v6, v4, 0x80

    sput v6, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v4, v7

    .line 188
    :goto_5
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 189
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "&buildnumber=6.6.1"

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 190
    invoke-virtual {p0, v0}, Lcom/appsflyer/internal/ab;->valueOf(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_a

    .line 191
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "&channel="

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 192
    :cond_a
    invoke-direct {p0, v5}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/Map;)V

    .line 193
    new-instance v0, Lcom/appsflyer/internal/ab$a;

    .line 194
    invoke-virtual {p1, v3}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper(Ljava/lang/String;)Lcom/appsflyer/internal/h;

    move-result-object p1

    .line 195
    invoke-virtual {p1, v5}, Lcom/appsflyer/internal/h;->AFInAppEventType(Ljava/util/Map;)Lcom/appsflyer/internal/h;

    move-result-object p1

    .line 196
    invoke-virtual {p1, v1}, Lcom/appsflyer/internal/h;->valueOf(I)Lcom/appsflyer/internal/h;

    move-result-object p1

    invoke-direct {v0, p0, p1, v8}, Lcom/appsflyer/internal/ab$a;-><init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;B)V

    if-eqz v2, :cond_b

    const/4 p1, 0x0

    goto :goto_6

    :cond_b
    const/4 p1, 0x1

    :goto_6
    if-eq p1, v9, :cond_12

    .line 197
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0xf

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p1, v7

    if-nez p1, :cond_c

    .line 198
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->AFInAppEventType()[Lcom/appsflyer/internal/dc;

    move-result-object p1

    array-length v1, p1

    goto :goto_7

    :cond_c
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->AFInAppEventType()[Lcom/appsflyer/internal/dc;

    move-result-object p1

    array-length v1, p1

    :goto_7
    const/4 v2, 0x0

    :goto_8
    if-ge v8, v1, :cond_e

    aget-object v3, p1, v8

    .line 199
    iget-object v4, v3, Lcom/appsflyer/internal/dc;->AFKeystoreWrapper:Lcom/appsflyer/internal/dc$d;

    .line 200
    sget-object v5, Lcom/appsflyer/internal/dc$d;->AFKeystoreWrapper:Lcom/appsflyer/internal/dc$d;

    if-ne v4, v5, :cond_d

    .line 201
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v4, "Failed to get "

    invoke-direct {v2, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 202
    iget-object v3, v3, Lcom/appsflyer/internal/dc;->values:Ljava/lang/String;

    .line 203
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " referrer, wait ..."

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const/4 v2, 0x1

    :cond_d
    add-int/lit8 v8, v8, 0x1

    goto :goto_8

    .line 204
    :cond_e
    iget-boolean p1, p0, Lcom/appsflyer/internal/ab;->AppsFlyerInAppPurchaseValidatorListener:Z

    if-eqz p1, :cond_11

    .line 205
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x4f

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p1, v7

    if-eqz p1, :cond_10

    invoke-direct {p0}, Lcom/appsflyer/internal/ab;->afRDLog()Z

    move-result p1

    const/4 v1, 0x0

    :try_start_0
    array-length v1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v1, 0x12

    if-nez p1, :cond_f

    const/16 p1, 0x48

    goto :goto_9

    :cond_f
    const/16 p1, 0x12

    :goto_9
    if-eq p1, v1, :cond_11

    goto :goto_a

    :catchall_0
    move-exception p1

    throw p1

    .line 206
    :cond_10
    invoke-direct {p0}, Lcom/appsflyer/internal/ab;->afRDLog()Z

    move-result p1

    if-nez p1, :cond_11

    .line 207
    :goto_a
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x21

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p1, v7

    const-string v1, "fetching Facebook deferred AppLink data, wait ..."

    .line 208
    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const/4 v8, 0x1

    goto :goto_b

    :cond_11
    move v8, v2

    .line 209
    :goto_b
    iget-object p1, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {p1}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object p1

    invoke-virtual {p1}, Lcom/appsflyer/internal/cd;->values()Z

    move-result p1

    if-eqz p1, :cond_12

    .line 210
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x5f

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p1, v7

    const/4 v8, 0x1

    .line 211
    :cond_12
    sget-boolean p1, Lcom/appsflyer/internal/i;->AFInAppEventType:Z

    const/16 v1, 0x49

    if-eqz p1, :cond_13

    const/16 p1, 0x49

    goto :goto_c

    :cond_13
    const/16 p1, 0x32

    :goto_c
    if-eq p1, v1, :cond_15

    .line 212
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez p1, :cond_14

    .line 213
    new-instance p1, Lcom/appsflyer/internal/m;

    invoke-direct {p1}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 214
    :cond_14
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 215
    invoke-virtual {p1}, Lcom/appsflyer/internal/m;->valueOf()Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    move-result-object p1

    goto :goto_e

    :cond_15
    const-string p1, "ESP deeplink: execute launch on SerialExecutor"

    .line 216
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    .line 217
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez p1, :cond_16

    .line 218
    new-instance p1, Lcom/appsflyer/internal/m;

    invoke-direct {p1}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 219
    :cond_16
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 220
    iget-object v1, p1, Lcom/appsflyer/internal/m;->AFInAppEventParameterName:Ljava/util/concurrent/ScheduledExecutorService;

    const/16 v2, 0x58

    if-nez v1, :cond_17

    const/16 v1, 0x51

    goto :goto_d

    :cond_17
    const/16 v1, 0x58

    :goto_d
    if-eq v1, v2, :cond_18

    .line 221
    iget-object v1, p1, Lcom/appsflyer/internal/m;->AFKeystoreWrapper:Ljava/util/concurrent/ThreadFactory;

    invoke-static {v1}, Ljava/util/concurrent/Executors;->newSingleThreadScheduledExecutor(Ljava/util/concurrent/ThreadFactory;)Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v1

    iput-object v1, p1, Lcom/appsflyer/internal/m;->AFInAppEventParameterName:Ljava/util/concurrent/ScheduledExecutorService;

    .line 222
    :cond_18
    iget-object p1, p1, Lcom/appsflyer/internal/m;->AFInAppEventParameterName:Ljava/util/concurrent/ScheduledExecutorService;

    :goto_e
    if-eqz v8, :cond_19

    const-wide/16 v1, 0x1f4

    goto :goto_f

    :cond_19
    const-wide/16 v1, 0x0

    .line 223
    :goto_f
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {p1, v0, v1, v2, v3}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V

    return-void

    :cond_1a
    const-string v0, "Not sending data yet, waiting for dev key"

    .line 224
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 225
    iget-object p1, p1, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    if-eqz p1, :cond_1b

    .line 226
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0xf

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v0, v7

    .line 227
    sget v0, Lcom/appsflyer/attribution/RequestError;->NO_DEV_KEY:I

    sget-object v1, Lcom/appsflyer/internal/av;->AFKeystoreWrapper:Ljava/lang/String;

    invoke-interface {p1, v0, v1}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    :cond_1b
    return-void

    :cond_1c
    const-string p1, "sendWithEvent - got null context. skipping event/launch."

    .line 228
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    return-void
.end method

.method private AFInAppEventParameterName(Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 28
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x5b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 29
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v1, "collectAndroidIdForceByUser"

    const/4 v2, 0x0

    .line 30
    invoke-virtual {v0, v1, v2}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    const/4 v1, 0x1

    if-nez v0, :cond_3

    .line 31
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x5b

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v3, 0x3b

    if-eqz v0, :cond_0

    const/16 v0, 0x38

    goto :goto_0

    :cond_0
    const/16 v0, 0x3b

    :goto_0
    const-string v4, "collectIMEIForceByUser"

    if-eq v0, v3, :cond_1

    .line 32
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    .line 33
    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    .line 34
    :cond_1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    .line 35
    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    goto :goto_2

    :cond_3
    :goto_1
    const/4 v0, 0x1

    :goto_2
    if-nez v0, :cond_e

    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x67

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v3, 0x4f

    if-eqz v0, :cond_4

    const/4 v0, 0x5

    goto :goto_3

    :cond_4
    const/16 v0, 0x4f

    :goto_3
    const-string v4, "advertiserId"

    if-eq v0, v3, :cond_6

    .line 36
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/4 v3, 0x3

    :try_start_0
    div-int/2addr v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v3, 0x2c

    if-eqz v0, :cond_5

    const/16 v0, 0x2c

    goto :goto_4

    :cond_5
    const/16 v0, 0x9

    :goto_4
    if-eq v0, v3, :cond_8

    goto :goto_9

    :catchall_0
    move-exception p1

    .line 37
    throw p1

    .line 38
    :cond_6
    invoke-interface {p1, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    const/16 v3, 0x47

    if-eqz v0, :cond_7

    const/16 v0, 0x25

    goto :goto_5

    :cond_7
    const/16 v0, 0x47

    :goto_5
    if-eq v0, v3, :cond_e

    .line 39
    :cond_8
    :try_start_1
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->afDebugLog:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v3, 0x4

    if-eqz v0, :cond_9

    const/16 v0, 0x63

    goto :goto_6

    :cond_9
    const/4 v0, 0x4

    :goto_6
    if-eq v0, v3, :cond_b

    const-string v0, "android_id"

    .line 40
    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    if-eqz v0, :cond_a

    const/4 v0, 0x0

    goto :goto_7

    :cond_a
    const/4 v0, 0x1

    :goto_7
    if-eq v0, v1, :cond_b

    const-string v0, "validateGaidAndIMEI :: removing: android_id"

    .line 41
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 42
    :cond_b
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->afRDLog:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_d

    const-string v0, "imei"

    .line 43
    invoke-interface {p1, v0}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_c

    goto :goto_8

    :cond_c
    const/4 v2, 0x1

    :goto_8
    if-eq v2, v1, :cond_d

    const-string p1, "validateGaidAndIMEI :: removing: imei"

    .line 44
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :cond_d
    return-void

    :catch_0
    move-exception p1

    const-string v0, "failed to remove IMEI or AndroidID key from params; "

    .line 45
    invoke-static {v0, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_e
    :goto_9
    return-void
.end method

.method public static AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V
    .locals 4

    .line 129
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x3d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v0, 0x63

    if-eqz p0, :cond_0

    const/16 v1, 0x46

    goto :goto_0

    :cond_0
    const/16 v1, 0x63

    :goto_0
    if-eq v1, v0, :cond_3

    .line 130
    :try_start_0
    invoke-interface {p0}, Ljava/util/concurrent/ScheduledExecutorService;->isShutdown()Z

    move-result v0
    :try_end_0
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    :goto_1
    if-eq v0, v2, :cond_3

    .line 131
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 132
    :try_start_1
    invoke-interface {p0}, Ljava/util/concurrent/ScheduledExecutorService;->isTerminated()Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x1

    :goto_2
    if-eq v1, v2, :cond_3

    .line 133
    invoke-interface {p0, p1, p2, p3, p4}, Ljava/util/concurrent/ScheduledExecutorService;->schedule(Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)Ljava/util/concurrent/ScheduledFuture;

    return-void

    :cond_3
    const-string p0, "scheduler is null, shut downed or terminated"

    .line 134
    invoke-static {p0}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/util/concurrent/RejectedExecutionException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    const-string p1, "scheduleJob failed with Exception"

    .line 135
    invoke-static {p1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :catch_0
    move-exception p0

    const-string p1, "scheduleJob failed with RejectedExecutionException Exception"

    .line 136
    invoke-static {p1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method static synthetic AFInAppEventParameterName(Lcom/appsflyer/internal/ab;)Z
    .locals 2

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x2d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-boolean p0, p0, Lcom/appsflyer/internal/ab;->onResponseNative:Z

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :try_start_0
    array-length v0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return p0

    :catchall_0
    move-exception p0

    throw p0
.end method

.method static synthetic AFInAppEventParameterName(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;Landroid/content/SharedPreferences;)Z
    .locals 2

    .line 3
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x1f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x5f

    if-nez v0, :cond_0

    const/16 v0, 0x11

    goto :goto_0

    :cond_0
    const/16 v0, 0x5f

    :goto_0
    invoke-direct {p0, p1, p2}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Lcom/appsflyer/internal/h;Landroid/content/SharedPreferences;)Z

    move-result p0

    if-eq v0, v1, :cond_1

    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    :goto_1
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x77

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return p0
.end method

.method private AFInAppEventParameterName(Lcom/appsflyer/internal/h;Landroid/content/SharedPreferences;)Z
    .locals 4

    const/4 v0, 0x0

    .line 25
    invoke-static {p2, v0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/SharedPreferences;Z)I

    move-result v1

    const/4 v2, 0x1

    if-ne v1, v2, :cond_0

    .line 26
    instance-of p1, p1, Lcom/appsflyer/internal/cp;

    if-nez p1, :cond_0

    .line 27
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x37

    rem-int/lit16 v3, p1, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const-string v3, "newGPReferrerSent"

    invoke-interface {p2, v3, v0}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result p2

    const/16 v3, 0x61

    if-nez p2, :cond_1

    const/16 p2, 0x1b

    goto :goto_1

    :cond_1
    const/16 p2, 0x61

    :goto_1
    if-eq p2, v3, :cond_2

    if-ne v1, v2, :cond_2

    const/4 p2, 0x1

    goto :goto_2

    :cond_2
    sget p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p2, p2, 0x6f

    rem-int/lit16 v1, p2, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p2, p2, 0x2

    const/4 p2, 0x0

    :goto_2
    if-nez p2, :cond_4

    const/16 p2, 0x4e

    if-eqz p1, :cond_3

    const/16 p1, 0x4e

    goto :goto_3

    :cond_3
    const/16 p1, 0x45

    :goto_3
    if-eq p1, p2, :cond_4

    return v0

    :cond_4
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x5d

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    return v2
.end method

.method private static AFInAppEventType(Landroid/content/SharedPreferences;Z)I
    .locals 2

    .line 119
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x4d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const-string v0, "appsFlyerInAppEventCount"

    invoke-static {p0, v0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Landroid/content/SharedPreferences;Ljava/lang/String;Z)I

    move-result p0

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x4d

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/16 v0, 0x2d

    if-eqz p1, :cond_0

    const/16 p1, 0x12

    goto :goto_0

    :cond_0
    const/16 p1, 0x2d

    :goto_0
    if-eq p1, v0, :cond_1

    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return p0

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    return p0
.end method

.method private static AFInAppEventType(IISBI)Ljava/lang/String;
    .locals 6

    .line 394
    sget-object v0, Lcom/appsflyer/internal/ds;->afDebugLog:Ljava/lang/Object;

    monitor-enter v0

    .line 395
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 396
    sget v2, Lcom/appsflyer/internal/ab;->getInstance:I

    add-int/2addr p0, v2

    const/4 v2, -0x1

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne p0, v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_2

    .line 397
    sget-object p0, Lcom/appsflyer/internal/ab;->setOaidData:[B

    if-eqz p0, :cond_1

    .line 398
    sget-object p0, Lcom/appsflyer/internal/ab;->setOaidData:[B

    sget v5, Lcom/appsflyer/internal/ab;->onPause:I

    add-int/2addr v5, p1

    aget-byte p0, p0, v5

    sget v5, Lcom/appsflyer/internal/ab;->getInstance:I

    add-int/2addr p0, v5

    int-to-byte p0, p0

    goto :goto_1

    .line 399
    :cond_1
    sget-object p0, Lcom/appsflyer/internal/ab;->setImeiData:[S

    sget v5, Lcom/appsflyer/internal/ab;->onPause:I

    add-int/2addr v5, p1

    aget-short p0, p0, v5

    sget v5, Lcom/appsflyer/internal/ab;->getInstance:I

    add-int/2addr p0, v5

    int-to-short p0, p0

    :cond_2
    :goto_1
    if-lez p0, :cond_5

    add-int/2addr p1, p0

    add-int/lit8 p1, p1, -0x2

    .line 400
    sget v5, Lcom/appsflyer/internal/ab;->onPause:I

    add-int/2addr p1, v5

    if-eqz v2, :cond_3

    const/4 v3, 0x1

    :cond_3
    add-int/2addr p1, v3

    sput p1, Lcom/appsflyer/internal/ds;->valueOf:I

    .line 401
    sput-byte p3, Lcom/appsflyer/internal/ds;->values:B

    .line 402
    sget p1, Lcom/appsflyer/internal/ab;->updateServerUninstallToken:I

    add-int/2addr p4, p1

    int-to-char p1, p4

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    .line 403
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 404
    sget-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventType:C

    .line 405
    sput v4, Lcom/appsflyer/internal/ds;->AFKeystoreWrapper:I

    :goto_2
    sget p1, Lcom/appsflyer/internal/ds;->AFKeystoreWrapper:I

    if-ge p1, p0, :cond_5

    .line 406
    sget-object p1, Lcom/appsflyer/internal/ab;->setOaidData:[B

    if-eqz p1, :cond_4

    .line 407
    sget-object p1, Lcom/appsflyer/internal/ab;->setOaidData:[B

    sget p3, Lcom/appsflyer/internal/ds;->valueOf:I

    add-int/lit8 p4, p3, -0x1

    sput p4, Lcom/appsflyer/internal/ds;->valueOf:I

    aget-byte p1, p1, p3

    .line 408
    sget-char p3, Lcom/appsflyer/internal/ds;->AFInAppEventType:C

    add-int/2addr p1, p2

    int-to-byte p1, p1

    sget-byte p4, Lcom/appsflyer/internal/ds;->values:B

    xor-int/2addr p1, p4

    add-int/2addr p3, p1

    int-to-char p1, p3

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    goto :goto_3

    .line 409
    :cond_4
    sget-object p1, Lcom/appsflyer/internal/ab;->setImeiData:[S

    sget p3, Lcom/appsflyer/internal/ds;->valueOf:I

    add-int/lit8 p4, p3, -0x1

    sput p4, Lcom/appsflyer/internal/ds;->valueOf:I

    aget-short p1, p1, p3

    .line 410
    sget-char p3, Lcom/appsflyer/internal/ds;->AFInAppEventType:C

    add-int/2addr p1, p2

    int-to-short p1, p1

    sget-byte p4, Lcom/appsflyer/internal/ds;->values:B

    xor-int/2addr p1, p4

    add-int/2addr p3, p1

    int-to-char p1, p3

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    .line 411
    :goto_3
    sget-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 412
    sget-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventType:C

    .line 413
    sget p1, Lcom/appsflyer/internal/ds;->AFKeystoreWrapper:I

    add-int/2addr p1, v4

    sput p1, Lcom/appsflyer/internal/ds;->AFKeystoreWrapper:I

    goto :goto_2

    .line 414
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 415
    monitor-exit v0

    throw p0
.end method

.method public static AFInAppEventType(Ljava/text/SimpleDateFormat;J)Ljava/lang/String;
    .locals 1

    const-string v0, "UTC"

    .line 76
    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v0

    invoke-virtual {p0, v0}, Ljava/text/DateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    .line 77
    new-instance v0, Ljava/util/Date;

    invoke-direct {v0, p1, p2}, Ljava/util/Date;-><init>(J)V

    invoke-virtual {p0, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p0

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x3d

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const/4 p2, 0x1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eq p1, p2, :cond_1

    return-object p0

    :cond_1
    const/16 p1, 0x1a

    :try_start_0
    div-int/2addr p1, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    throw p0
.end method

.method static synthetic AFInAppEventType(Lcom/appsflyer/internal/ab;)Ljava/util/Map;
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0xd

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const/4 v3, 0x0

    iget-object p0, p0, Lcom/appsflyer/internal/ab;->AppsFlyerConversionListener:Ljava/util/Map;

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    :try_start_0
    invoke-super {v3}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x6f

    rem-int/lit16 v4, v0, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x1

    :goto_2
    if-eqz v1, :cond_3

    return-object p0

    :cond_3
    :try_start_1
    invoke-super {v3}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    throw p0

    :catchall_1
    move-exception p0

    throw p0
.end method

.method public static AFInAppEventType(Ljava/util/Map;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 91
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x3d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x5f

    if-nez v0, :cond_0

    const/16 v0, 0x5f

    goto :goto_0

    :cond_0
    const/16 v0, 0x24

    :goto_0
    const-string v2, "meta"

    if-eq v0, v1, :cond_1

    .line 92
    invoke-interface {p0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    goto :goto_1

    :cond_1
    invoke-interface {p0, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    :try_start_0
    array-length v1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_4

    .line 93
    :goto_1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x55

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v3, 0x1

    if-nez v0, :cond_2

    const/4 v0, 0x0

    goto :goto_2

    :cond_2
    const/4 v0, 0x1

    :goto_2
    if-eq v0, v3, :cond_3

    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    const/16 v0, 0x4b

    :try_start_1
    div-int/2addr v0, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p0

    throw p0

    .line 94
    :cond_3
    invoke-interface {p0, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/util/Map;

    goto :goto_3

    .line 95
    :cond_4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    invoke-interface {p0, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-object p0, v0

    :goto_3
    return-object p0

    :catchall_1
    move-exception p0

    .line 96
    throw p0
.end method

.method private AFInAppEventType(Landroid/content/Context;Ljava/lang/String;)V
    .locals 5

    .line 78
    new-instance v0, Lcom/appsflyer/internal/ct;

    invoke-direct {v0}, Lcom/appsflyer/internal/ct;-><init>()V

    const/16 v1, 0x28

    const/16 v2, 0xd

    if-eqz p1, :cond_0

    const/16 v3, 0x28

    goto :goto_0

    :cond_0
    const/16 v3, 0xd

    :goto_0
    const/4 v4, 0x0

    if-eq v3, v1, :cond_1

    goto :goto_2

    .line 79
    :cond_1
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x15

    rem-int/lit16 v3, v1, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    if-nez v1, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    if-eqz v1, :cond_3

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    check-cast v1, Landroid/app/Application;

    iput-object v1, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    const/16 v1, 0x33

    :try_start_0
    div-int/2addr v1, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    throw p1

    .line 80
    :cond_3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    check-cast v1, Landroid/app/Application;

    iput-object v1, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 81
    :goto_2
    iput-object p2, v0, Lcom/appsflyer/internal/h;->AFLogger:Ljava/lang/String;

    if-eqz p2, :cond_5

    .line 82
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p2

    const/4 v1, 0x5

    if-le p2, v1, :cond_5

    .line 83
    sget p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/2addr p2, v2

    rem-int/lit16 v1, p2, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p2, p2, 0x2

    .line 84
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-direct {p0, v0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Lcom/appsflyer/internal/h;Landroid/content/SharedPreferences;)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 85
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez p1, :cond_4

    .line 86
    new-instance p1, Lcom/appsflyer/internal/m;

    invoke-direct {p1}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 87
    :cond_4
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 88
    invoke-virtual {p1}, Lcom/appsflyer/internal/m;->valueOf()Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    move-result-object p1

    .line 89
    new-instance p2, Lcom/appsflyer/internal/ab$e;

    invoke-direct {p2, p0, v0, v4}, Lcom/appsflyer/internal/ab$e;-><init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;B)V

    const-wide/16 v0, 0x5

    .line 90
    sget-object v2, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {p1, p2, v0, v1, v2}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V

    :cond_5
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x27

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_6

    const/16 p1, 0x9

    :try_start_1
    div-int/2addr p1, v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-void

    :catchall_1
    move-exception p1

    throw p1

    :cond_6
    return-void
.end method

.method private static AFInAppEventType(Landroid/content/Context;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "window"

    .line 97
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/view/WindowManager;

    const/16 v0, 0x19

    if-eqz p0, :cond_0

    const/16 v1, 0x19

    goto :goto_0

    :cond_0
    const/16 v1, 0x58

    :goto_0
    const/4 v2, 0x2

    if-eq v1, v0, :cond_1

    goto :goto_2

    .line 98
    :cond_1
    invoke-interface {p0}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p0

    .line 99
    invoke-virtual {p0}, Landroid/view/Display;->getRotation()I

    move-result p0

    if-eqz p0, :cond_5

    const/4 v0, 0x1

    if-eq p0, v0, :cond_4

    if-eq p0, v2, :cond_3

    const/4 v0, 0x3

    if-eq p0, v0, :cond_2

    const-string p0, ""

    goto :goto_1

    :cond_2
    const-string p0, "lr"

    goto :goto_1

    :cond_3
    const-string p0, "pr"

    goto :goto_1

    .line 100
    :cond_4
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x3d

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p0, v2

    const-string p0, "l"

    goto :goto_1

    :cond_5
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x35

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p0, v2

    const-string p0, "p"

    :goto_1
    const-string v0, "sc_o"

    invoke-interface {p1, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_2
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x43

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p0, v2

    return-void
.end method

.method private static AFInAppEventType(Ljava/lang/String;)V
    .locals 4

    .line 101
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p0}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v1, "pid"

    .line 102
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v0

    const/16 v1, 0x1a

    if-eqz v0, :cond_0

    const/16 v0, 0x1a

    goto :goto_0

    :cond_0
    const/16 v0, 0x2a

    :goto_0
    if-eq v0, v1, :cond_1

    const-string p0, "Cannot set preinstall attribution data without a media source"

    .line 103
    invoke-static {p0}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 104
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x1d

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    return-void

    :cond_1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x55

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x45

    const/16 v2, 0x4e

    if-eqz v0, :cond_2

    const/16 v0, 0x45

    goto :goto_1

    :cond_2
    const/16 v0, 0x4e

    :goto_1
    const-string v3, "preInstallName"

    if-eq v0, v2, :cond_3

    .line 105
    :try_start_1
    invoke-static {v3, p0}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    :try_start_2
    div-int/lit8 v1, v1, 0x0
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    .line 106
    throw p0

    .line 107
    :cond_3
    :try_start_3
    invoke-static {v3, p0}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0

    return-void

    :catch_0
    move-exception p0

    const-string v0, "Error parsing JSON for preinstall"

    .line 108
    invoke-static {v0, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private static AFInAppEventType(Ljava/io/File;)Z
    .locals 3

    const/16 v0, 0x4c

    if-eqz p0, :cond_0

    const/16 v1, 0x4b

    goto :goto_0

    :cond_0
    const/16 v1, 0x4c

    :goto_0
    const/4 v2, 0x1

    if-eq v1, v0, :cond_5

    .line 109
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x3d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    invoke-virtual {p0}, Ljava/io/File;->exists()Z

    move-result p0

    if-nez v0, :cond_2

    const/16 v0, 0x25

    :try_start_0
    div-int/2addr v0, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p0, :cond_1

    const/4 p0, 0x1

    goto :goto_1

    :cond_1
    const/4 p0, 0x0

    :goto_1
    if-eqz p0, :cond_4

    goto :goto_3

    :catchall_0
    move-exception p0

    throw p0

    :cond_2
    if-nez p0, :cond_3

    const/4 p0, 0x1

    goto :goto_2

    :cond_3
    const/4 p0, 0x0

    :goto_2
    if-eq p0, v2, :cond_5

    :cond_4
    return v1

    :cond_5
    :goto_3
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x65

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    return v2
.end method

.method private static AFInAppEventType(Ljava/lang/String;Z)Z
    .locals 2

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x7

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result p0

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x33

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return p0

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    return p0
.end method

.method public static AFKeystoreWrapper()Lcom/appsflyer/internal/ab;
    .locals 4

    .line 3
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x41

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x10

    if-eqz v0, :cond_0

    const/16 v0, 0x4f

    goto :goto_0

    :cond_0
    const/16 v0, 0x10

    :goto_0
    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    sget-object v0, Lcom/appsflyer/internal/ab;->onInstallConversionFailureNative:Lcom/appsflyer/internal/ab;

    :try_start_0
    array-length v1, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    throw v0

    :cond_1
    sget-object v0, Lcom/appsflyer/internal/ab;->onInstallConversionFailureNative:Lcom/appsflyer/internal/ab;

    :goto_1
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x41

    rem-int/lit16 v3, v1, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v3, 0x4e

    if-nez v1, :cond_2

    const/16 v1, 0x4e

    goto :goto_2

    :cond_2
    const/4 v1, 0x3

    :goto_2
    if-eq v1, v3, :cond_3

    return-object v0

    :cond_3
    :try_start_1
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-object v0

    :catchall_1
    move-exception v0

    throw v0
.end method

.method private AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 87
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x25

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    if-nez p1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    const/4 p1, 0x0

    sget p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p2, p2, 0x13

    rem-int/lit16 v0, p2, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p2, p2, 0x2

    return-object p1

    .line 88
    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/16 v1, 0x3e

    if-eqz p1, :cond_2

    const/16 v2, 0x3e

    goto :goto_1

    :cond_2
    const/16 v2, 0x30

    :goto_1
    if-eq v2, v1, :cond_3

    goto :goto_3

    .line 89
    :cond_3
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    const/16 v1, 0x4d

    if-eqz p1, :cond_4

    const/16 v2, 0x4d

    goto :goto_2

    :cond_4
    const/16 v2, 0x21

    :goto_2
    if-eq v2, v1, :cond_5

    goto :goto_3

    .line 90
    :cond_5
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0xf

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    .line 91
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 92
    :goto_3
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object p1

    invoke-interface {p1}, Lcom/appsflyer/internal/az;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/appsflyer/internal/au;->AFInAppEventType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private static AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/String;
    .locals 7

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x1

    :try_start_0
    const-string v3, "android.os.SystemProperties"

    .line 82
    invoke-static {v3}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v3

    const-string v4, "get"

    new-array v5, v2, [Ljava/lang/Class;

    const-class v6, Ljava/lang/String;

    aput-object v6, v5, v0

    .line 83
    invoke-virtual {v3, v4, v5}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v3

    new-array v4, v2, [Ljava/lang/Object;

    aput-object p0, v4, v0

    invoke-virtual {v3, v1, v4}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 84
    sget v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v3, v3, 0x3f

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v3, v3, 0x2

    goto :goto_0

    :catchall_0
    move-exception p0

    .line 85
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    move-object p0, v1

    .line 86
    :goto_0
    sget v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v3, v3, 0x51

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v3, v3, 0x2

    if-eqz v3, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x1

    :goto_1
    if-eq v0, v2, :cond_1

    :try_start_1
    array-length v0, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-object p0

    :catchall_1
    move-exception p0

    throw p0

    :cond_1
    return-object p0
.end method

.method static synthetic AFKeystoreWrapper(Lcom/appsflyer/internal/ab;)Ljava/util/concurrent/ScheduledExecutorService;
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x5f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    iget-object p0, p0, Lcom/appsflyer/internal/ab;->onResponseErrorNative:Ljava/util/concurrent/ScheduledExecutorService;

    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    return-object p0
.end method

.method private AFKeystoreWrapper(Landroid/content/Context;Lcom/appsflyer/internal/cn;)V
    .locals 4

    .line 4
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/4 v1, 0x0

    if-eqz p1, :cond_3

    .line 5
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    const/16 v2, 0x5a

    if-eqz p1, :cond_0

    const/16 v3, 0x5a

    goto :goto_0

    :cond_0
    const/16 v3, 0x11

    :goto_0
    if-eq v3, v2, :cond_1

    goto :goto_1

    .line 6
    :cond_1
    sget v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v2, v2, 0x25

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v2, v2, 0x2

    if-eqz v2, :cond_2

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iput-object v2, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    const/4 v0, 0x2

    :try_start_0
    div-int/2addr v0, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 8
    throw p1

    .line 9
    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iput-object v2, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 10
    :cond_3
    :goto_1
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v0

    invoke-interface {v0}, Lcom/appsflyer/internal/az;->afInfoLog()Lcom/appsflyer/internal/cm;

    move-result-object v0

    .line 11
    invoke-static {p1}, Lcom/appsflyer/internal/k;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/ci;

    move-result-object p1

    .line 12
    invoke-virtual {v0}, Lcom/appsflyer/internal/cm;->AFInAppEventParameterName()Z

    move-result v2

    if-eqz v2, :cond_4

    goto :goto_2

    :cond_4
    const/4 v1, 0x1

    :goto_2
    if-eqz v1, :cond_5

    goto :goto_3

    .line 13
    :cond_5
    iget-object v1, v0, Lcom/appsflyer/internal/cm;->AFInAppEventParameterName:Ljava/util/Map;

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v2, "api_name"

    invoke-interface {v1, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    invoke-virtual {v0, p1}, Lcom/appsflyer/internal/cm;->values(Lcom/appsflyer/internal/ci;)V

    .line 15
    :goto_3
    invoke-virtual {v0}, Lcom/appsflyer/internal/cm;->valueOf()V

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x13

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method private AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    if-eqz p3, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_4

    .line 19
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x5f

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v2, 0x22

    if-nez v1, :cond_1

    const/16 v1, 0x34

    goto :goto_1

    :cond_1
    const/16 v1, 0x22

    :goto_1
    if-eq v1, v2, :cond_2

    invoke-virtual {p3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    const/16 v2, 0x3f

    :try_start_0
    div-int/2addr v2, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v1, :cond_3

    goto :goto_2

    :catchall_0
    move-exception p1

    throw p1

    .line 20
    :cond_2
    invoke-virtual {p3}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_2

    .line 21
    :cond_3
    new-instance v0, Lcom/appsflyer/internal/cv;

    invoke-direct {v0}, Lcom/appsflyer/internal/cv;-><init>()V

    goto :goto_3

    .line 22
    :cond_4
    :goto_2
    new-instance v0, Lcom/appsflyer/internal/cu;

    invoke-direct {v0}, Lcom/appsflyer/internal/cu;-><init>()V

    :goto_3
    if-eqz p1, :cond_5

    .line 23
    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x3

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    .line 24
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    check-cast p1, Landroid/app/Application;

    iput-object p1, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 25
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x5

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    .line 26
    :cond_5
    iput-object p3, v0, Lcom/appsflyer/internal/h;->afInfoLog:Ljava/lang/String;

    .line 27
    iput-object p2, v0, Lcom/appsflyer/internal/h;->afDebugLog:Ljava/lang/String;

    .line 28
    iput-object p4, v0, Lcom/appsflyer/internal/h;->AFInAppEventParameterName:Ljava/util/Map;

    .line 29
    iput-object p5, v0, Lcom/appsflyer/internal/h;->AFLogger:Ljava/lang/String;

    .line 30
    iput-object p6, v0, Lcom/appsflyer/internal/h;->AFInAppEventType:Ljava/lang/String;

    .line 31
    invoke-direct {p0, v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Lcom/appsflyer/internal/h;)V

    return-void
.end method

.method public static AFKeystoreWrapper(Landroid/content/Context;Ljava/util/Map;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "-",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 101
    sget-object v0, Lcom/appsflyer/internal/v$c;->AFInAppEventType:Lcom/appsflyer/internal/v;

    .line 102
    invoke-static {p0}, Lcom/appsflyer/internal/v;->AFInAppEventParameterName(Landroid/content/Context;)Lcom/appsflyer/internal/v$a;

    move-result-object p0

    .line 103
    iget-object v0, p0, Lcom/appsflyer/internal/v$a;->AFInAppEventParameterName:Ljava/lang/String;

    const-string v1, "network"

    .line 104
    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 105
    iget-object v0, p0, Lcom/appsflyer/internal/v$a;->AFInAppEventType:Ljava/lang/String;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x2

    if-eqz v0, :cond_1

    .line 106
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v0, v1

    .line 107
    iget-object v0, p0, Lcom/appsflyer/internal/v$a;->AFInAppEventType:Ljava/lang/String;

    const-string v2, "operator"

    .line 108
    invoke-interface {p1, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 109
    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/v$a;->AFKeystoreWrapper:Ljava/lang/String;

    if-eqz v0, :cond_4

    .line 110
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x6f

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v0, v1

    if-eqz v0, :cond_2

    const/4 v0, 0x2

    goto :goto_1

    :cond_2
    const/16 v0, 0x1f

    :goto_1
    const-string v2, "carrier"

    if-eq v0, v1, :cond_3

    .line 111
    iget-object p0, p0, Lcom/appsflyer/internal/v$a;->AFKeystoreWrapper:Ljava/lang/String;

    .line 112
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_2

    .line 113
    :cond_3
    iget-object p0, p0, Lcom/appsflyer/internal/v$a;->AFKeystoreWrapper:Ljava/lang/String;

    .line 114
    invoke-interface {p1, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p0, 0x0

    :try_start_0
    array-length p0, p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p0

    throw p0

    :cond_4
    :goto_2
    return-void
.end method

.method private AFKeystoreWrapper(Landroid/content/Context;ZLjava/util/Map;I)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Z",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;I)V"
        }
    .end annotation

    .line 53
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "ro.product.cpu.abi"

    .line 54
    invoke-static {v1}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "cpu_abi"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ro.product.cpu.abi2"

    .line 55
    invoke-static {v1}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "cpu_abi2"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "os.arch"

    .line 56
    invoke-static {v1}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "arch"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "ro.build.display.id"

    .line 57
    invoke-static {v1}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "build_display_id"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v1, 0x2

    if-eqz p2, :cond_5

    .line 58
    sget p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p2, p2, 0x6b

    rem-int/lit16 v2, p2, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p2, v1

    .line 59
    iget-boolean p2, p0, Lcom/appsflyer/internal/ab;->onDeepLinkingNative:Z

    const/16 v2, 0x19

    if-eqz p2, :cond_4

    .line 60
    sget p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    const/16 v3, 0x61

    add-int/2addr p2, v3

    rem-int/lit16 v4, p2, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p2, v1

    if-eqz p2, :cond_1

    .line 61
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->afInfoLog(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p2

    .line 62
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    move-result v3

    const/4 v4, 0x0

    :try_start_0
    invoke-super {v4}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v3, :cond_0

    const/16 v3, 0x19

    goto :goto_0

    :cond_0
    const/16 v3, 0x55

    :goto_0
    if-eq v3, v2, :cond_3

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 63
    throw p1

    .line 64
    :cond_1
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->afInfoLog(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p2

    .line 65
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_2

    const/16 v4, 0x61

    goto :goto_1

    :cond_2
    const/16 v4, 0x22

    :goto_1
    if-eq v4, v3, :cond_3

    goto :goto_2

    :cond_3
    const-string v3, "loc"

    .line 66
    invoke-interface {v0, v3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 67
    :cond_4
    :goto_2
    invoke-static {p1, v0}, Lcom/appsflyer/internal/ab;->valueOf(Landroid/content/Context;Ljava/util/Map;)V

    if-gt p4, v1, :cond_5

    .line 68
    invoke-static {p1}, Lcom/appsflyer/internal/u;->values(Landroid/content/Context;)Lcom/appsflyer/internal/u;

    move-result-object p2

    invoke-virtual {p2}, Lcom/appsflyer/internal/u;->AFInAppEventType()Ljava/util/Map;

    move-result-object p2

    invoke-interface {v0, p2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 69
    sget p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/2addr p2, v2

    rem-int/lit16 p4, p2, 0x80

    sput p4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p2, v1

    .line 70
    :cond_5
    invoke-static {p1}, Lcom/appsflyer/internal/x;->valueOf(Landroid/content/Context;)Ljava/util/Map;

    move-result-object p1

    const-string p2, "dim"

    .line 71
    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "deviceData"

    .line 72
    invoke-interface {p3, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 73
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x23

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p1, v1

    return-void
.end method

.method private static AFKeystoreWrapper(Lcom/appsflyer/AppsFlyerConversionListener;)V
    .locals 2

    .line 16
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x65

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x3c

    if-eqz v0, :cond_0

    const/16 v0, 0x26

    goto :goto_0

    :cond_0
    const/16 v0, 0x3c

    :goto_0
    if-eq v0, v1, :cond_1

    const/16 v0, 0x27

    .line 17
    :try_start_0
    div-int/lit8 v0, v0, 0x0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p0, :cond_2

    goto :goto_1

    :catchall_0
    move-exception p0

    .line 18
    throw p0

    :cond_1
    if-nez p0, :cond_2

    :goto_1
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x3

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    return-void

    :cond_2
    sput-object p0, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName:Lcom/appsflyer/AppsFlyerConversionListener;

    return-void
.end method

.method private AFKeystoreWrapper(Lcom/appsflyer/internal/h;)V
    .locals 5

    .line 32
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x35

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    .line 33
    iget-object v0, p1, Lcom/appsflyer/internal/h;->afInfoLog:Ljava/lang/String;

    const/4 v3, 0x0

    :try_start_0
    invoke-super {v3}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 34
    throw p1

    .line 35
    :cond_0
    iget-object v0, p1, Lcom/appsflyer/internal/h;->afInfoLog:Ljava/lang/String;

    if-nez v0, :cond_1

    :goto_0
    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x7

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x0

    .line 36
    :goto_1
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->valueOf()Z

    move-result v3

    if-eqz v3, :cond_2

    const-string p1, "CustomerUserId not set, reporting is disabled"

    .line 37
    invoke-static {p1, v2}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;Z)V

    return-void

    :cond_2
    if-eqz v0, :cond_8

    .line 38
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v3, "launchProtectEnabled"

    .line 39
    invoke-virtual {v0, v3, v2}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    const/16 v2, 0x3e

    if-eqz v0, :cond_3

    const/16 v0, 0x28

    goto :goto_2

    :cond_3
    const/16 v0, 0x3e

    :goto_2
    if-eq v0, v2, :cond_6

    .line 40
    invoke-direct {p0}, Lcom/appsflyer/internal/ab;->AFLogger()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 41
    iget-object p1, p1, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    const/16 v0, 0x2c

    if-eqz p1, :cond_4

    const/16 v1, 0x2c

    goto :goto_3

    :cond_4
    const/16 v1, 0x5f

    :goto_3
    if-eq v1, v0, :cond_5

    goto :goto_4

    .line 42
    :cond_5
    sget v0, Lcom/appsflyer/attribution/RequestError;->EVENT_TIMEOUT:I

    sget-object v1, Lcom/appsflyer/internal/av;->values:Ljava/lang/String;

    invoke-interface {p1, v0, v1}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    :goto_4
    return-void

    :cond_6
    const-string v0, "Allowing multiple launches within a 5 second time window."

    .line 43
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 44
    :cond_7
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    iput-wide v2, p0, Lcom/appsflyer/internal/ab;->AppsFlyer2dXConversionCallback:J

    .line 45
    :cond_8
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez v0, :cond_9

    .line 46
    new-instance v0, Lcom/appsflyer/internal/m;

    invoke-direct {v0}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 47
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 48
    :cond_9
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 49
    invoke-virtual {v0}, Lcom/appsflyer/internal/m;->valueOf()Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    move-result-object v0

    .line 50
    new-instance v2, Lcom/appsflyer/internal/ab$e;

    invoke-direct {v2, p0, p1, v1}, Lcom/appsflyer/internal/ab$e;-><init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;B)V

    const-wide/16 v3, 0x0

    .line 51
    sget-object p1, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {v0, v2, v3, v4, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V

    return-void
.end method

.method private static AFKeystoreWrapper(Ljava/util/Map;)V
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 74
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x55

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const/4 v3, 0x0

    const-string v4, "onelinkVersion"

    const-string v5, "oneLinkSlug"

    if-eqz v0, :cond_2

    .line 75
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, v5}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 76
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v5

    invoke-virtual {v5, v4}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x1

    :goto_1
    if-eqz v1, :cond_4

    goto :goto_3

    .line 77
    :cond_2
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, v5}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 78
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v5

    invoke-virtual {v5, v4}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 79
    :try_start_0
    array-length v5, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_3

    goto :goto_2

    :cond_3
    const/4 v1, 0x1

    :goto_2
    if-eqz v1, :cond_4

    goto :goto_3

    :cond_4
    const-string v1, "onelink_id"

    .line 80
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_3
    if-eqz v4, :cond_5

    const/16 v0, 0x29

    goto :goto_4

    :cond_5
    const/4 v0, 0x1

    :goto_4
    if-eq v0, v2, :cond_6

    const-string v0, "onelink_ver"

    .line 81
    invoke-interface {p0, v0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_6
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x6f

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    if-nez p0, :cond_7

    :try_start_1
    invoke-super {v3}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    throw p0

    :cond_7
    return-void

    :catchall_1
    move-exception p0

    throw p0
.end method

.method public static AFKeystoreWrapper(Landroid/content/SharedPreferences;)Z
    .locals 4

    .line 52
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x5b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x24

    if-eqz v0, :cond_0

    const/16 v0, 0x55

    goto :goto_0

    :cond_0
    const/16 v0, 0x24

    :goto_0
    const-string v2, "sentSuccessfully"

    const/4 v3, 0x0

    invoke-interface {p0, v2, v3}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Ljava/lang/Boolean;->parseBoolean(Ljava/lang/String;)Z

    move-result p0

    if-eq v0, v1, :cond_1

    :try_start_0
    invoke-super {v3}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    :goto_1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x6f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    return p0
.end method

.method static synthetic AFKeystoreWrapper(Lcom/appsflyer/internal/ab;Z)Z
    .locals 2

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0xd

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    iput-boolean p1, p0, Lcom/appsflyer/internal/ab;->onResponseNative:Z

    if-eq v0, v1, :cond_1

    const/4 p0, 0x0

    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    :goto_1
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x1d

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    return p1
.end method

.method private AFLogger(Lcom/appsflyer/internal/h;)V
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v0, p1

    .line 23
    new-instance v2, Ljava/net/URL;

    iget-object v3, v0, Lcom/appsflyer/internal/h;->init:Ljava/lang/String;

    invoke-direct {v2, v3}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 24
    invoke-virtual/range {p1 .. p1}, Lcom/appsflyer/internal/h;->valueOf()[B

    move-result-object v3

    .line 25
    iget-object v4, v0, Lcom/appsflyer/internal/h;->afRDLog:Ljava/lang/String;

    .line 26
    invoke-virtual/range {p1 .. p1}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper()Z

    move-result v5

    .line 27
    iget-object v6, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 28
    iget-object v7, v0, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    .line 29
    invoke-virtual/range {p0 .. p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v8

    invoke-interface {v8}, Lcom/appsflyer/internal/az;->afInfoLog()Lcom/appsflyer/internal/cm;

    move-result-object v8

    if-eqz v5, :cond_0

    .line 30
    iget v9, v0, Lcom/appsflyer/internal/h;->afWarnLog:I

    .line 31
    invoke-virtual {v8, v9}, Lcom/appsflyer/internal/cm;->valueOf(I)V

    .line 32
    :cond_0
    :try_start_0
    invoke-virtual {v2}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object v10

    invoke-static {v10}, Lcom/google/firebase/perf/network/FirebasePerfUrlConnection;->instrument(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/net/URLConnection;

    check-cast v10, Ljava/net/HttpURLConnection;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    :try_start_1
    const-string v11, "POST"

    .line 33
    invoke-virtual {v10, v11}, Ljava/net/HttpURLConnection;->setRequestMethod(Ljava/lang/String;)V

    .line 34
    array-length v11, v3

    const-string v12, "Content-Length"

    .line 35
    invoke-static {v11}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v12, v11}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const-string v11, "Content-Type"

    .line 36
    invoke-virtual/range {p1 .. p1}, Lcom/appsflyer/internal/h;->AFInAppEventType()Z

    move-result v12
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    const-string v13, "application/octet-stream"

    const/16 v14, 0x59

    const/4 v15, 0x1

    const/4 v9, 0x2

    if-eqz v12, :cond_3

    .line 37
    sget v12, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/2addr v12, v14

    rem-int/lit16 v14, v12, 0x80

    sput v14, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v12, v9

    if-eqz v12, :cond_1

    const/4 v12, 0x1

    goto :goto_0

    :cond_1
    const/4 v12, 0x0

    :goto_0
    if-eq v12, v15, :cond_2

    goto :goto_1

    :cond_2
    const/4 v12, 0x0

    :try_start_2
    invoke-super {v12}, Ljava/lang/Object;->hashCode()I

    goto :goto_1

    :cond_3
    const-string v13, "application/json"

    .line 38
    :goto_1
    invoke-virtual {v10, v11, v13}, Ljava/net/URLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const/16 v11, 0x2710

    .line 39
    invoke-virtual {v10, v11}, Ljava/net/URLConnection;->setConnectTimeout(I)V

    .line 40
    invoke-virtual {v10, v15}, Ljava/net/URLConnection;->setDoOutput(Z)V

    .line 41
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v11

    const-string v12, "http_cache"

    invoke-virtual {v11, v12, v15}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_3

    if-nez v11, :cond_4

    const/4 v11, 0x2

    goto :goto_2

    :cond_4
    const/16 v11, 0x3e

    :goto_2
    if-eq v11, v9, :cond_5

    goto :goto_3

    .line 42
    :cond_5
    sget v11, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v11, v11, 0xf

    rem-int/lit16 v12, v11, 0x80

    sput v12, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v11, v9

    const/4 v11, 0x0

    .line 43
    :try_start_3
    invoke-virtual {v10, v11}, Ljava/net/URLConnection;->setUseCaches(Z)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    .line 44
    :goto_3
    :try_start_4
    new-instance v11, Ljava/io/DataOutputStream;

    invoke-virtual {v10}, Ljava/net/URLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object v12

    invoke-direct {v11, v12}, Ljava/io/DataOutputStream;-><init>(Ljava/io/OutputStream;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    .line 45
    :try_start_5
    invoke-virtual {v11, v3}, Ljava/io/OutputStream;->write([B)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 46
    :try_start_6
    invoke-virtual {v11}, Ljava/io/OutputStream;->close()V

    .line 47
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->getResponseCode()I

    move-result v3
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    if-eqz v5, :cond_6

    .line 48
    sget v11, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/16 v12, 0x59

    add-int/2addr v11, v12

    rem-int/lit16 v13, v11, 0x80

    sput v13, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v11, v9

    .line 49
    :try_start_7
    iget v11, v0, Lcom/appsflyer/internal/h;->afWarnLog:I

    .line 50
    invoke-virtual {v8, v11}, Lcom/appsflyer/internal/cm;->AFInAppEventType(I)V

    goto :goto_4

    :cond_6
    const/16 v12, 0x59

    .line 51
    :goto_4
    invoke-static {v10}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/net/HttpURLConnection;)Ljava/lang/String;

    move-result-object v8

    .line 52
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v11

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v11, v2, v3, v8}, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper(Ljava/lang/String;ILjava/lang/String;)V

    const-string v2, "response code: "

    .line 53
    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v2, v11}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 54
    invoke-static {v6}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    const/16 v2, 0xc8

    if-ne v3, v2, :cond_7

    const/4 v11, 0x0

    goto :goto_5

    :cond_7
    const/4 v11, 0x1

    :goto_5
    if-eq v11, v15, :cond_c

    .line 55
    sget v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v2, v2, 0x5

    rem-int/lit16 v11, v2, 0x80

    sput v11, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v2, v9

    if-eqz v2, :cond_8

    const/4 v2, 0x0

    .line 56
    :try_start_8
    array-length v11, v2

    if-eqz v6, :cond_9

    goto :goto_6

    :cond_8
    if-eqz v6, :cond_9

    :goto_6
    if-eqz v5, :cond_9

    .line 57
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v13

    iput-wide v13, v1, Lcom/appsflyer/internal/ab;->onAttributionFailureNative:J
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    .line 58
    sget v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v2, v2, 0x4d

    rem-int/lit16 v5, v2, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v2, v9

    :cond_9
    if-eqz v7, :cond_a

    sget v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v2, v2, 0x33

    rem-int/lit16 v5, v2, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v2, v9

    .line 59
    :try_start_9
    invoke-interface {v7}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onSuccess()V

    :cond_a
    if-eqz v4, :cond_b

    .line 60
    invoke-virtual/range {p0 .. p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v2

    invoke-interface {v2}, Lcom/appsflyer/internal/az;->init()Lcom/appsflyer/internal/o;

    move-result-object v2

    invoke-virtual {v2, v4}, Lcom/appsflyer/internal/o;->AFInAppEventParameterName(Ljava/lang/String;)Z

    goto :goto_7

    .line 61
    :cond_b
    invoke-virtual {v1, v6}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object v2

    const-string v4, "sentSuccessfully"

    const-string v5, "true"

    invoke-interface {v2, v4, v5}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    .line 62
    invoke-direct {v1, v6}, Lcom/appsflyer/internal/ab;->onInstallConversionDataLoadedNative(Landroid/content/Context;)V

    .line 63
    :goto_7
    new-instance v2, Lcom/appsflyer/internal/cf;

    invoke-direct {v2, v6}, Lcom/appsflyer/internal/cf;-><init>(Landroid/content/Context;)V

    invoke-virtual {v2}, Lcom/appsflyer/internal/cf;->afErrorLog()V

    .line 64
    invoke-static {v8}, Lcom/appsflyer/internal/al;->valueOf(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object v2

    const-string v4, "send_background"

    const/4 v5, 0x0

    .line 65
    invoke-virtual {v2, v4, v5}, Lorg/json/JSONObject;->optBoolean(Ljava/lang/String;Z)Z

    move-result v2

    iput-boolean v2, v1, Lcom/appsflyer/internal/ab;->onResponse:Z

    goto :goto_8

    :cond_c
    const/4 v5, 0x0

    if-eqz v7, :cond_d

    .line 66
    sget v2, Lcom/appsflyer/attribution/RequestError;->RESPONSE_CODE_FAILURE:I

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v6, Lcom/appsflyer/internal/av;->valueOf:Ljava/lang/String;

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v6, " "

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v7, v2, v4}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    .line 67
    :cond_d
    :goto_8
    iget-object v2, v1, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    .line 68
    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    const/4 v4, 0x0

    .line 69
    invoke-static {v2, v0, v3, v4}, Lcom/appsflyer/internal/cl;->AFInAppEventType(Lcom/appsflyer/internal/az;Lcom/appsflyer/internal/h;Ljava/lang/Integer;Ljava/lang/Throwable;)V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_3

    const/16 v0, 0x38

    if-eqz v10, :cond_e

    const/16 v14, 0x38

    goto :goto_9

    :cond_e
    const/16 v14, 0x59

    :goto_9
    if-eq v14, v0, :cond_11

    .line 70
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x3b

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v0, v9

    if-nez v0, :cond_f

    goto :goto_a

    :cond_f
    const/4 v15, 0x0

    :goto_a
    if-eqz v15, :cond_10

    const/4 v2, 0x0

    :try_start_a
    array-length v0, v2
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    move-object v2, v0

    throw v2

    :cond_10
    return-void

    .line 71
    :cond_11
    invoke-virtual {v10}, Ljava/net/HttpURLConnection;->disconnect()V

    return-void

    :catchall_1
    move-exception v0

    move-object v2, v11

    goto :goto_b

    :catchall_2
    move-exception v0

    const/4 v2, 0x0

    :goto_b
    if-eqz v2, :cond_12

    .line 72
    :try_start_b
    invoke-virtual {v2}, Ljava/io/OutputStream;->close()V
    :try_end_b
    .catchall {:try_start_b .. :try_end_b} :catchall_3

    .line 73
    sget v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v2, v2, 0x6f

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v2, v9

    .line 74
    :cond_12
    :try_start_c
    throw v0
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_3

    :catchall_3
    move-exception v0

    move-object v9, v10

    goto :goto_c

    :catchall_4
    move-exception v0

    const/4 v2, 0x0

    move-object v9, v2

    :goto_c
    if-eqz v9, :cond_13

    .line 75
    invoke-virtual {v9}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 76
    :cond_13
    throw v0
.end method

.method private AFLogger()Z
    .locals 11

    .line 1
    iget-wide v0, p0, Lcom/appsflyer/internal/ab;->AppsFlyer2dXConversionCallback:J

    const-wide/16 v2, 0x0

    const/4 v4, 0x2

    const/4 v5, 0x0

    const/4 v6, 0x1

    cmp-long v7, v0, v2

    if-lez v7, :cond_7

    .line 2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 3
    iget-wide v2, p0, Lcom/appsflyer/internal/ab;->AppsFlyer2dXConversionCallback:J

    sub-long/2addr v0, v2

    .line 4
    new-instance v2, Ljava/text/SimpleDateFormat;

    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    const-string v7, "yyyy/MM/dd HH:mm:ss.SSS Z"

    invoke-direct {v2, v7, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 5
    iget-wide v7, p0, Lcom/appsflyer/internal/ab;->AppsFlyer2dXConversionCallback:J

    invoke-static {v2, v7, v8}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/text/SimpleDateFormat;J)Ljava/lang/String;

    move-result-object v3

    .line 6
    iget-wide v7, p0, Lcom/appsflyer/internal/ab;->onAttributionFailureNative:J

    invoke-static {v2, v7, v8}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/text/SimpleDateFormat;J)Ljava/lang/String;

    move-result-object v2

    .line 7
    iget-wide v7, p0, Lcom/appsflyer/internal/ab;->onAppOpenAttributionNative:J

    cmp-long v9, v0, v7

    if-gez v9, :cond_0

    const/4 v7, 0x0

    goto :goto_0

    :cond_0
    const/4 v7, 0x1

    :goto_0
    const/4 v8, 0x3

    const/4 v9, 0x4

    if-eq v7, v6, :cond_3

    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v7

    if-nez v7, :cond_3

    .line 8
    sget v7, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v7, v7, 0x53

    rem-int/lit16 v10, v7, 0x80

    sput v10, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v7, v4

    if-eqz v7, :cond_1

    const/4 v7, 0x1

    goto :goto_1

    :cond_1
    const/4 v7, 0x0

    :goto_1
    const-string v10, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nThis launch is blocked: %s ms < %s ms"

    if-eq v7, v6, :cond_2

    .line 9
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-array v9, v9, [Ljava/lang/Object;

    aput-object v3, v9, v5

    aput-object v2, v9, v6

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    aput-object v0, v9, v4

    iget-wide v0, p0, Lcom/appsflyer/internal/ab;->onAppOpenAttributionNative:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    aput-object v0, v9, v8

    invoke-static {v7, v10, v9}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_2
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    return v6

    :cond_2
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    const/4 v8, 0x5

    new-array v9, v8, [Ljava/lang/Object;

    aput-object v3, v9, v5

    aput-object v2, v9, v5

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    aput-object v0, v9, v4

    iget-wide v0, p0, Lcom/appsflyer/internal/ab;->onAppOpenAttributionNative:J

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    aput-object v0, v9, v8

    invoke-static {v7, v10, v9}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_2

    .line 10
    :cond_3
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v7

    const/16 v10, 0xb

    if-nez v7, :cond_4

    const/16 v7, 0xa

    goto :goto_3

    :cond_4
    const/16 v7, 0xb

    :goto_3
    if-eq v7, v10, :cond_6

    .line 11
    sget v7, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v7, v7, 0x4f

    rem-int/lit16 v10, v7, 0x80

    sput v10, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v7, v4

    const-string v10, "Last Launch attempt: %s;\nLast successful Launch event: %s;\nSending launch (+%s ms)"

    if-eqz v7, :cond_5

    .line 12
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-array v8, v9, [Ljava/lang/Object;

    aput-object v3, v8, v6

    aput-object v2, v8, v6

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    aput-object v0, v8, v9

    invoke-static {v7, v10, v8}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_4

    :cond_5
    sget-object v7, Ljava/util/Locale;->US:Ljava/util/Locale;

    new-array v8, v8, [Ljava/lang/Object;

    aput-object v3, v8, v5

    aput-object v2, v8, v6

    invoke-static {v0, v1}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v0

    aput-object v0, v8, v4

    invoke-static {v7, v10, v8}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_4
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 13
    :cond_6
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x11

    :goto_5
    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v0, v4

    goto :goto_7

    .line 14
    :cond_7
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v0

    if-nez v0, :cond_8

    const/4 v0, 0x0

    goto :goto_6

    :cond_8
    const/4 v0, 0x1

    :goto_6
    if-eq v0, v6, :cond_9

    const-string v0, "Sending first launch for this session!"

    .line 15
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 16
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x4b

    goto :goto_5

    :cond_9
    :goto_7
    return v5
.end method

.method private static AFLogger(Landroid/content/Context;)Z
    .locals 4

    .line 17
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x1b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x56

    if-nez v0, :cond_0

    const/16 v0, 0x56

    goto :goto_0

    :cond_0
    const/16 v0, 0x4d

    :goto_0
    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eq v0, v1, :cond_2

    .line 18
    :try_start_0
    invoke-static {}, Lcom/google/android/gms/common/e;->r()Lcom/google/android/gms/common/e;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/google/android/gms/common/e;->i(Landroid/content/Context;)I

    move-result v0

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_3

    goto :goto_3

    :catchall_0
    move-exception v0

    goto :goto_2

    :cond_2
    invoke-static {}, Lcom/google/android/gms/common/e;->r()Lcom/google/android/gms/common/e;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/google/android/gms/common/e;->i(Landroid/content/Context;)I

    move-result v0

    const/4 v1, 0x0

    invoke-super {v1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_4

    .line 19
    :cond_3
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x1f

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0xf

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    return v3

    :goto_2
    const-string v1, "WARNING:  Google play services is unavailable. "

    .line 20
    invoke-static {v1, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 21
    :cond_4
    :goto_3
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p0

    const-string v0, "com.google.android.gms"

    invoke-virtual {p0, v0, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;
    :try_end_1
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_1 .. :try_end_1} :catch_0

    return v3

    :catch_0
    move-exception p0

    const-string v0, "WARNING:  Google Play Services is unavailable. "

    .line 22
    invoke-static {v0, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return v2
.end method

.method private AFLogger$LogLevel(Landroid/content/Context;)Ljava/lang/String;
    .locals 6

    .line 1
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "preInstallName"

    .line 2
    invoke-static {v1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 3
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x3f

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    return-object v2

    .line 4
    :cond_0
    invoke-interface {v0, v1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v3

    const/16 v4, 0x57

    if-eqz v3, :cond_1

    const/16 v3, 0x51

    goto :goto_0

    :cond_1
    const/16 v3, 0x57

    :goto_0
    const/4 v5, 0x0

    if-eq v3, v4, :cond_2

    .line 5
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/2addr p1, v4

    rem-int/lit16 v2, p1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    .line 6
    invoke-interface {v0, v1, v5}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_3

    .line 7
    :cond_2
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->afWarnLog(Landroid/content/Context;)Z

    move-result v0

    const/4 v3, 0x1

    if-eqz v0, :cond_3

    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_5

    .line 8
    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ab;->init(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_4

    goto :goto_2

    :cond_4
    const-string v0, "AF_PRE_INSTALL_NAME"

    .line 9
    invoke-direct {p0, p1, v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    :cond_5
    :goto_2
    if-eqz v2, :cond_6

    .line 10
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/2addr v0, v3

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 11
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object p1

    invoke-interface {p1, v1, v2}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/2addr p1, v4

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    :cond_6
    move-object p1, v2

    :goto_3
    if-eqz p1, :cond_8

    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x45

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v2, 0x50

    if-eqz v0, :cond_7

    const/16 v0, 0x3a

    goto :goto_4

    :cond_7
    const/16 v0, 0x50

    .line 13
    :goto_4
    invoke-static {v1, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    if-eq v0, v2, :cond_8

    :try_start_0
    array-length v0, v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_5

    :catchall_0
    move-exception p1

    .line 14
    throw p1

    :cond_8
    :goto_5
    return-object p1
.end method

.method private AFVersionDeclaration(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v1, "api_store_value"

    invoke-virtual {v0, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eq v2, v1, :cond_1

    const-string v0, "AF_STORE"

    .line 2
    invoke-direct {p0, p1, v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0xb

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x4f

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    return-object v0
.end method

.method private AppsFlyer2dXConversionCallback(Landroid/content/Context;)J
    .locals 8

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x3d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "AppsFlyerTimePassedSincePrevLaunch"

    const-wide/16 v2, 0x0

    .line 3
    invoke-interface {v0, v1, v2, v3}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v4

    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    .line 5
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object p1

    invoke-interface {p1, v1, v6, v7}, Lcom/appsflyer/internal/bz;->AFKeystoreWrapper(Ljava/lang/String;J)V

    const/4 p1, 0x0

    const/4 v0, 0x1

    cmp-long v1, v4, v2

    if-lez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    :goto_0
    if-eq v1, v0, :cond_3

    sub-long/2addr v6, v4

    .line 6
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x79

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 p1, 0x1

    :goto_1
    const-wide/16 v0, 0x3e8

    if-eqz p1, :cond_2

    div-long/2addr v6, v0

    return-wide v6

    :cond_2
    xor-long/2addr v0, v6

    return-wide v0

    :cond_3
    const-wide/16 v0, -0x1

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0xb

    rem-int/lit16 v2, p1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-wide v0
.end method

.method private static afDebugLog()Ljava/lang/String;
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x11

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v2, "appid"

    if-eqz v0, :cond_1

    invoke-static {v2}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x25

    :try_start_0
    div-int/2addr v2, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x65

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    return-object v0

    :catchall_0
    move-exception v0

    throw v0
.end method

.method private static afDebugLog(Landroid/content/Context;)Z
    .locals 5

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    const/16 v1, 0x55

    add-int/2addr v0, v1

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v4, "collectAndroidIdForceByUser"

    if-eqz v0, :cond_1

    .line 3
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    .line 4
    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    .line 5
    :cond_1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    .line 6
    invoke-virtual {v0, v4, v3}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_3

    .line 7
    :goto_1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v4, v0, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 8
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v4, "collectIMEIForceByUser"

    .line 9
    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    const/16 v4, 0x28

    if-eqz v0, :cond_2

    const/16 v0, 0x28

    goto :goto_2

    :cond_2
    const/16 v0, 0x5b

    :goto_2
    if-eq v0, v4, :cond_3

    const/4 v0, 0x0

    goto :goto_3

    :cond_3
    const/4 v0, 0x1

    :goto_3
    if-nez v0, :cond_4

    const/16 v0, 0x55

    goto :goto_4

    :cond_4
    const/16 v0, 0x58

    :goto_4
    if-eq v0, v1, :cond_5

    goto :goto_6

    :cond_5
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x6b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    invoke-static {p0}, Lcom/appsflyer/internal/ab;->AFLogger(Landroid/content/Context;)Z

    move-result p0

    if-nez p0, :cond_6

    const/4 p0, 0x0

    goto :goto_5

    :cond_6
    const/4 p0, 0x1

    :goto_5
    if-eq p0, v3, :cond_8

    :goto_6
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x47

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    if-eqz p0, :cond_7

    const/4 p0, 0x0

    :try_start_0
    array-length p0, p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v3

    :catchall_0
    move-exception p0

    throw p0

    :cond_7
    return v3

    :cond_8
    return v2
.end method

.method private static afErrorLog(Ljava/lang/String;)Ljava/io/File;
    .locals 5

    .line 10
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x2f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const/4 v3, 0x0

    if-eq v0, v2, :cond_1

    .line 11
    :try_start_0
    array-length v0, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p0, :cond_6

    goto :goto_2

    :catchall_0
    move-exception p0

    goto :goto_4

    :cond_1
    const/16 v0, 0x3f

    if-eqz p0, :cond_2

    const/16 v4, 0x3f

    goto :goto_1

    :cond_2
    const/16 v4, 0xe

    :goto_1
    if-eq v4, v0, :cond_3

    goto :goto_5

    .line 12
    :cond_3
    :goto_2
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x61

    rem-int/lit16 v4, v0, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_4

    const/4 v2, 0x0

    :cond_4
    if-eqz v2, :cond_5

    .line 13
    :try_start_1
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_6

    goto :goto_3

    .line 14
    :cond_5
    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v2, 0xb

    div-int/2addr v2, v1

    if-lez v0, :cond_6

    .line 15
    :goto_3
    new-instance v0, Ljava/io/File;

    invoke-virtual {p0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/io/File;-><init>(Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object v0

    .line 16
    :goto_4
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 17
    :cond_6
    :goto_5
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x49

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    return-object v3
.end method

.method static afErrorLog()V
    .locals 1

    const v0, 0x4c14901b    # 3.8944876E7f

    sput v0, Lcom/appsflyer/internal/ab;->onPause:I

    const/16 v0, 0x1d

    sput v0, Lcom/appsflyer/internal/ab;->getInstance:I

    const v0, -0x5b287f0f

    sput v0, Lcom/appsflyer/internal/ab;->updateServerUninstallToken:I

    const/16 v0, 0x22

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, Lcom/appsflyer/internal/ab;->setOaidData:[B

    return-void

    :array_0
    .array-data 1
        -0x11t
        -0x56t
        -0x5bt
        0x44t
        -0x58t
        -0x59t
        0x51t
        -0x53t
        0x5ct
        -0x44t
        0x50t
        -0x54t
        -0x1ct
        -0x18t
        -0x57t
        0x52t
        -0x50t
        0x4ft
        -0xet
        0x28t
        -0x36t
        -0x3ct
        0x5t
        -0x24t
        0x2ct
        0x20t
        -0x33t
        -0x34t
        0x1t
        -0x28t
        -0x28t
        -0x30t
        -0x26t
        -0x1ct
    .end array-data
.end method

.method private static afErrorLog(Landroid/content/Context;)V
    .locals 5

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v0

    .line 2
    iget-object v0, v0, Landroid/content/pm/PackageInfo;->applicationInfo:Landroid/content/pm/ApplicationInfo;

    iget v0, v0, Landroid/content/pm/ApplicationInfo;->flags:I
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const v1, 0x8000

    and-int/2addr v0, v1

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x3f

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 4
    :try_start_1
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v3, "appsflyer_backup_rules"

    const-string v4, "xml"

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, v3, v4, p0}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    if-eqz p0, :cond_4

    .line 5
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x3f

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    :try_start_2
    const-string p0, "appsflyer_backup_rules.xml detected, using AppsFlyer defined backup rules for AppsFlyer SDK data"

    .line 6
    invoke-static {p0, v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;Z)V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    .line 7
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x6d

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    if-eqz p0, :cond_2

    const/4 v2, 0x1

    :cond_2
    if-eqz v2, :cond_3

    const/4 p0, 0x0

    :try_start_3
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    throw p0

    :cond_3
    return-void

    :cond_4
    :try_start_4
    const-string p0, "\'allowBackup\' is set to true; appsflyer_backup_rules.xml not detected.\nAppsFlyer shared preferences should be excluded from auto backup by adding: <exclude domain=\"sharedpref\" path=\"appsflyer-data\"/> to the Application\'s <full-backup-content> rules"

    .line 8
    invoke-static {p0}, Lcom/appsflyer/AFLogger;->AFInAppEventParameterName(Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    :goto_1
    return-void

    :catch_0
    move-exception p0

    .line 9
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p0

    const-string v0, "checkBackupRules Exception: "

    invoke-virtual {v0, p0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    return-void
.end method

.method private static afInfoLog(Landroid/content/Context;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/appsflyer/internal/w$b;->AFInAppEventParameterName:Lcom/appsflyer/internal/w;

    .line 2
    invoke-virtual {v0, p0}, Lcom/appsflyer/internal/w;->values(Landroid/content/Context;)Landroid/location/Location;

    move-result-object p0

    .line 3
    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x3

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz p0, :cond_0

    const/4 v3, 0x0

    goto :goto_0

    :cond_0
    const/4 v3, 0x1

    :goto_0
    if-eq v3, v2, :cond_1

    .line 4
    sget v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v2, v2, 0x2d

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v2, v2, 0x2

    .line 5
    invoke-virtual {p0}, Landroid/location/Location;->getLatitude()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v2

    const-string v3, "lat"

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-virtual {p0}, Landroid/location/Location;->getLongitude()D

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v2

    const-string v3, "lon"

    invoke-interface {v0, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    invoke-virtual {p0}, Landroid/location/Location;->getTime()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object p0

    const-string v2, "ts"

    invoke-interface {v0, v2, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    :cond_1
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x71

    rem-int/lit16 v2, p0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    const/16 v2, 0x41

    if-nez p0, :cond_2

    const/16 p0, 0x41

    goto :goto_1

    :cond_2
    const/16 p0, 0x29

    :goto_1
    if-eq p0, v2, :cond_3

    return-object v0

    :cond_3
    const/16 p0, 0x5f

    :try_start_0
    div-int/2addr p0, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception p0

    throw p0
.end method

.method private static afRDLog(Landroid/content/Context;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/appsflyer/internal/ad;->values()Z

    move-result v0

    if-eqz v0, :cond_0

    const/16 v0, 0x17

    const-string v1, "OPPO device found"

    .line 2
    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    const/16 v0, 0x12

    .line 3
    :goto_0
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    if-lt v1, v0, :cond_2

    const-string v0, "keyPropDisableAFKeystore"

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/lang/String;Z)Z

    move-result v0

    if-nez v0, :cond_2

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "OS SDK is="

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "; use KeyStore"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    .line 5
    new-instance v0, Lcom/appsflyer/AFKeystoreWrapper;

    invoke-direct {v0, p0}, Lcom/appsflyer/AFKeystoreWrapper;-><init>(Landroid/content/Context;)V

    .line 6
    invoke-virtual {v0}, Lcom/appsflyer/AFKeystoreWrapper;->valueOf()Z

    move-result v2

    if-nez v2, :cond_1

    .line 7
    new-instance v1, Ljava/lang/ref/WeakReference;

    invoke-direct {v1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {v1}, Lcom/appsflyer/internal/ag;->values(Ljava/lang/ref/WeakReference;)Ljava/lang/String;

    move-result-object p0

    .line 8
    iput-object p0, v0, Lcom/appsflyer/AFKeystoreWrapper;->valueOf:Ljava/lang/String;

    const/4 p0, 0x0

    .line 9
    iput p0, v0, Lcom/appsflyer/AFKeystoreWrapper;->AFKeystoreWrapper:I

    .line 10
    invoke-virtual {v0}, Lcom/appsflyer/AFKeystoreWrapper;->AFInAppEventParameterName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/appsflyer/AFKeystoreWrapper;->valueOf(Ljava/lang/String;)V

    goto :goto_2

    .line 11
    :cond_1
    invoke-virtual {v0}, Lcom/appsflyer/AFKeystoreWrapper;->AFInAppEventParameterName()Ljava/lang/String;

    move-result-object p0

    .line 12
    iget-object v2, v0, Lcom/appsflyer/AFKeystoreWrapper;->AFInAppEventType:Ljava/lang/Object;

    monitor-enter v2

    .line 13
    :try_start_0
    iget v3, v0, Lcom/appsflyer/AFKeystoreWrapper;->AFKeystoreWrapper:I

    add-int/2addr v3, v1

    iput v3, v0, Lcom/appsflyer/AFKeystoreWrapper;->AFKeystoreWrapper:I

    const-string v1, "Deleting key with alias: "

    .line 14
    invoke-static {p0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 15
    :try_start_1
    iget-object v1, v0, Lcom/appsflyer/AFKeystoreWrapper;->AFInAppEventType:Ljava/lang/Object;

    monitor-enter v1
    :try_end_1
    .catch Ljava/security/KeyStoreException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 16
    :try_start_2
    iget-object v3, v0, Lcom/appsflyer/AFKeystoreWrapper;->values:Ljava/security/KeyStore;

    invoke-virtual {v3, p0}, Ljava/security/KeyStore;->deleteEntry(Ljava/lang/String;)V

    .line 17
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    :try_start_3
    monitor-exit v1

    throw p0
    :try_end_3
    .catch Ljava/security/KeyStoreException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catch_0
    move-exception p0

    .line 18
    :try_start_4
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Exception "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " occurred"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 19
    :goto_1
    monitor-exit v2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    .line 20
    invoke-virtual {v0}, Lcom/appsflyer/AFKeystoreWrapper;->AFInAppEventParameterName()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Lcom/appsflyer/AFKeystoreWrapper;->valueOf(Ljava/lang/String;)V

    :goto_2
    const-string p0, "KSAppsFlyerId"

    .line 21
    invoke-virtual {v0}, Lcom/appsflyer/AFKeystoreWrapper;->AFInAppEventType()Ljava/lang/String;

    move-result-object v1

    invoke-static {p0, v1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    const-string p0, "KSAppsFlyerRICounter"

    .line 22
    invoke-virtual {v0}, Lcom/appsflyer/AFKeystoreWrapper;->values()I

    move-result v0

    invoke-static {v0}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :catchall_1
    move-exception p0

    .line 23
    monitor-exit v2

    throw p0

    .line 24
    :cond_2
    new-instance p0, Ljava/lang/StringBuilder;

    const-string v0, "OS SDK is="

    invoke-direct {p0, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v0, "; no KeyStore usage"

    invoke-virtual {p0, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    return-void
.end method

.method private afRDLog()Z
    .locals 4

    .line 25
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x7

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    iget-object v0, p0, Lcom/appsflyer/internal/ab;->AppsFlyerConversionListener:Ljava/util/Map;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq v0, v2, :cond_1

    goto :goto_2

    :cond_1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x59

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/appsflyer/internal/ab;->AppsFlyerConversionListener:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    const/4 v3, 0x0

    :try_start_0
    array-length v3, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_4

    goto :goto_3

    :catchall_0
    move-exception v0

    throw v0

    :cond_2
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->AppsFlyerConversionListener:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_3

    const/4 v0, 0x1

    goto :goto_1

    :cond_3
    const/4 v0, 0x0

    :goto_1
    if-eq v0, v2, :cond_5

    :cond_4
    :goto_2
    return v1

    :cond_5
    :goto_3
    return v2
.end method

.method private static afWarnLog(Landroid/content/Context;)Z
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x6d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v3, "appsFlyerCount"

    if-eqz v0, :cond_2

    .line 2
    invoke-static {p0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 3
    invoke-interface {p0, v3}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result p0

    const/16 v0, 0x15

    if-nez p0, :cond_1

    const/16 p0, 0x59

    goto :goto_1

    :cond_1
    const/16 p0, 0x15

    :goto_1
    if-eq p0, v0, :cond_4

    goto :goto_3

    .line 4
    :cond_2
    invoke-static {p0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 5
    invoke-interface {p0, v3}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result p0

    const/4 v0, 0x0

    :try_start_0
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p0, :cond_3

    const/4 p0, 0x0

    goto :goto_2

    :cond_3
    const/4 p0, 0x1

    :goto_2
    if-eq p0, v2, :cond_4

    :goto_3
    return v2

    :cond_4
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x3d

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    return v1

    :catchall_0
    move-exception p0

    throw p0
.end method

.method private getLevel(Landroid/content/Context;)Ljava/lang/String;
    .locals 5

    .line 1
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    const-string v1, "INSTALL_STORE"

    .line 2
    invoke-interface {v0, v1}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v2

    const/16 v3, 0x26

    const/4 v4, 0x0

    if-eqz v2, :cond_2

    .line 3
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x71

    rem-int/lit16 v2, p1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const/16 v2, 0x58

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/16 v3, 0x58

    .line 4
    :goto_0
    invoke-interface {v0, v1, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eq v3, v2, :cond_1

    :try_start_0
    array-length v0, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    .line 5
    throw p1

    :cond_1
    :goto_1
    return-object p1

    .line 6
    :cond_2
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->afWarnLog(Landroid/content/Context;)Z

    move-result v0

    const/16 v2, 0x3e

    if-eqz v0, :cond_3

    const/16 v0, 0x35

    goto :goto_2

    :cond_3
    const/16 v0, 0x3e

    :goto_2
    if-eq v0, v2, :cond_6

    .line 7
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x45

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v2, 0x60

    if-nez v0, :cond_4

    const/16 v3, 0x60

    :cond_4
    if-eq v3, v2, :cond_5

    .line 8
    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ab;->AFVersionDeclaration(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    :goto_3
    move-object v4, v0

    goto :goto_4

    .line 9
    :cond_5
    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ab;->AFVersionDeclaration(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    :try_start_1
    invoke-super {v4}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :goto_4
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x69

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    goto :goto_5

    :catchall_1
    move-exception p1

    throw p1

    .line 10
    :cond_6
    :goto_5
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object p1

    invoke-interface {p1, v1, v4}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    return-object v4
.end method

.method private init(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    const-string v0, "ro.appsflyer.preinstall.path"

    .line 50
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 51
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->afErrorLog(Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    .line 52
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/io/File;)Z

    move-result v1

    const/16 v2, 0x19

    if-eqz v1, :cond_0

    const/16 v1, 0x37

    goto :goto_0

    :cond_0
    const/16 v1, 0x19

    :goto_0
    if-eq v1, v2, :cond_1

    const-string v0, "AF_PRE_INSTALL_PATH"

    .line 53
    invoke-direct {p0, p1, v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 54
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->afErrorLog(Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    .line 55
    :cond_1
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/io/File;)Z

    move-result v1

    const/16 v2, 0x25

    if-eqz v1, :cond_2

    const/16 v1, 0x25

    goto :goto_1

    :cond_2
    const/16 v1, 0x40

    :goto_1
    if-eq v1, v2, :cond_3

    goto :goto_2

    :cond_3
    const-string v0, "/data/local/tmp/pre_install.appsflyer"

    .line 56
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->afErrorLog(Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    .line 57
    :goto_2
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/io/File;)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 58
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x6d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const-string v0, "/etc/pre_install.appsflyer"

    .line 59
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->afErrorLog(Ljava/lang/String;)Ljava/io/File;

    move-result-object v0

    .line 60
    :cond_4
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/io/File;)Z

    move-result v1

    if-eqz v1, :cond_5

    .line 61
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x6f

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/4 p1, 0x0

    return-object p1

    :cond_5
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x53

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    return-object p1
.end method

.method private static onAppOpenAttributionNative(Landroid/content/Context;)Z
    .locals 9

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    .line 2
    :try_start_0
    array-length v0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p0, :cond_e

    goto :goto_0

    :catchall_0
    move-exception p0

    .line 3
    throw p0

    :cond_0
    if-eqz p0, :cond_e

    .line 4
    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x17

    const/4 v3, 0x1

    if-lt v0, v2, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v2, "Failed collecting ivc data"

    if-eqz v0, :cond_a

    :try_start_1
    const-string v0, "connectivity"

    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/ConnectivityManager;

    .line 6
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getAllNetworks()[Landroid/net/Network;

    move-result-object v0

    array-length v4, v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    const/4 v5, 0x0

    :goto_2
    if-ge v5, v4, :cond_2

    const/4 v6, 0x0

    goto :goto_3

    :cond_2
    const/4 v6, 0x1

    :goto_3
    if-eqz v6, :cond_5

    .line 7
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x4d

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    const/16 v0, 0x4b

    if-eqz p0, :cond_3

    const/16 p0, 0x4e

    goto :goto_4

    :cond_3
    const/16 p0, 0x4b

    :goto_4
    if-eq p0, v0, :cond_4

    const/16 p0, 0x62

    :try_start_2
    div-int/2addr p0, v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    return v1

    :catchall_1
    move-exception p0

    throw p0

    :cond_4
    return v1

    .line 8
    :cond_5
    :try_start_3
    aget-object v6, v0, v5

    .line 9
    invoke-virtual {p0, v6}, Landroid/net/ConnectivityManager;->getNetworkCapabilities(Landroid/net/Network;)Landroid/net/NetworkCapabilities;

    move-result-object v6

    const/4 v7, 0x4

    .line 10
    invoke-virtual {v6, v7}, Landroid/net/NetworkCapabilities;->hasTransport(I)Z

    move-result v7
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    if-eqz v7, :cond_9

    .line 11
    sget v7, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v7, v7, 0x37

    rem-int/lit16 v8, v7, 0x80

    sput v8, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v7, v7, 0x2

    if-eqz v7, :cond_6

    const/16 v7, 0x5b

    :try_start_4
    invoke-virtual {v6, v7}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v6

    if-nez v6, :cond_9

    goto :goto_6

    :cond_6
    const/16 v7, 0xf

    .line 12
    invoke-virtual {v6, v7}, Landroid/net/NetworkCapabilities;->hasCapability(I)Z

    move-result v6
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    if-nez v6, :cond_7

    const/4 v6, 0x1

    goto :goto_5

    :cond_7
    const/4 v6, 0x0

    :goto_5
    if-eq v6, v3, :cond_8

    goto :goto_7

    .line 13
    :cond_8
    :goto_6
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x67

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    return v3

    :cond_9
    :goto_7
    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :catch_0
    move-exception p0

    .line 14
    invoke-static {v2, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_a

    .line 15
    :cond_a
    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x10

    if-lt p0, v0, :cond_e

    .line 16
    new-instance p0, Ljava/util/ArrayList;

    invoke-direct {p0}, Ljava/util/ArrayList;-><init>()V

    .line 17
    :try_start_5
    invoke-static {}, Ljava/net/NetworkInterface;->getNetworkInterfaces()Ljava/util/Enumeration;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Collections;->list(Ljava/util/Enumeration;)Ljava/util/ArrayList;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    const/16 v4, 0x27

    if-eqz v3, :cond_b

    const/16 v3, 0x8

    goto :goto_9

    :cond_b
    const/16 v3, 0x27

    :goto_9
    if-eq v3, v4, :cond_d

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/net/NetworkInterface;

    .line 18
    invoke-virtual {v3}, Ljava/net/NetworkInterface;->isUp()Z

    move-result v4

    if-eqz v4, :cond_c

    .line 19
    invoke-virtual {v3}, Ljava/net/NetworkInterface;->getName()Ljava/lang/String;

    move-result-object v3

    invoke-interface {p0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_5
    .catch Ljava/lang/Exception; {:try_start_5 .. :try_end_5} :catch_1

    .line 20
    :cond_c
    sget v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v3, v3, 0x2d

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v3, v3, 0x2

    goto :goto_8

    :cond_d
    :try_start_6
    const-string v0, "tun0"

    .line 21
    invoke-interface {p0, v0}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p0
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_1

    return p0

    :catch_1
    move-exception p0

    .line 22
    invoke-static {v2, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_e
    :goto_a
    return v1
.end method

.method private static onAttributionFailureNative(Landroid/content/Context;)F
    .locals 6

    const/high16 v0, 0x3f800000    # 1.0f

    .line 1
    :try_start_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const/4 v1, 0x0

    new-instance v2, Landroid/content/IntentFilter;

    const-string v3, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {v2, v3}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v1, v2}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    move-result-object p0

    const-string v1, "level"

    const/4 v2, -0x1

    .line 2
    invoke-virtual {p0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v1

    const-string v3, "scale"

    .line 3
    invoke-virtual {p0, v3, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eq v1, v2, :cond_4

    .line 4
    sget v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v3, v3, 0x33

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v3, v3, 0x2

    const/4 v4, 0x6

    if-nez v3, :cond_0

    const/4 v3, 0x6

    goto :goto_0

    :cond_0
    const/16 v3, 0xc

    :goto_0
    const/4 v5, 0x0

    if-eq v3, v4, :cond_2

    const/4 v0, 0x1

    if-ne p0, v2, :cond_1

    const/4 v5, 0x1

    :cond_1
    if-eq v5, v0, :cond_4

    goto :goto_1

    :cond_2
    const/16 v3, 0x11

    :try_start_1
    div-int/2addr v3, v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-ne p0, v2, :cond_3

    goto :goto_2

    :cond_3
    :goto_1
    int-to-float v0, v1

    int-to-float p0, p0

    div-float/2addr v0, p0

    const/high16 p0, 0x42c80000    # 100.0f

    mul-float v0, v0, p0

    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x4f

    rem-int/lit16 v1, p0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    goto :goto_3

    :cond_4
    :goto_2
    const/high16 p0, 0x42480000    # 50.0f

    return p0

    :catchall_0
    move-exception p0

    .line 5
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_3
    return v0
.end method

.method private onInstallConversionDataLoadedNative(Landroid/content/Context;)V
    .locals 7

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0xd

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    iget-boolean v0, p0, Lcom/appsflyer/internal/ab;->onResponseNative:Z

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x57

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_2

    const/4 v1, 0x1

    :cond_2
    const-wide/16 v3, 0x3a98

    if-eq v1, v2, :cond_3

    .line 4
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v5, p0, Lcom/appsflyer/internal/ab;->afInfoLog:J

    sub-long/2addr v0, v5

    cmp-long v2, v0, v3

    if-gez v2, :cond_4

    goto :goto_1

    .line 5
    :cond_3
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v5, p0, Lcom/appsflyer/internal/ab;->afInfoLog:J

    xor-long/2addr v0, v5

    cmp-long v2, v0, v3

    if-gez v2, :cond_4

    :goto_1
    return-void

    .line 6
    :cond_4
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->onResponseErrorNative:Ljava/util/concurrent/ScheduledExecutorService;

    if-eqz v0, :cond_5

    return-void

    .line 7
    :cond_5
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez v0, :cond_6

    .line 8
    new-instance v0, Lcom/appsflyer/internal/m;

    invoke-direct {v0}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 9
    :cond_6
    sget-object v0, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 10
    invoke-virtual {v0}, Lcom/appsflyer/internal/m;->valueOf()Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/ab;->onResponseErrorNative:Ljava/util/concurrent/ScheduledExecutorService;

    .line 11
    new-instance v0, Lcom/appsflyer/internal/ab$d;

    invoke-direct {v0, p0, p1}, Lcom/appsflyer/internal/ab$d;-><init>(Lcom/appsflyer/internal/ab;Landroid/content/Context;)V

    .line 12
    iget-object p1, p0, Lcom/appsflyer/internal/ab;->onResponseErrorNative:Ljava/util/concurrent/ScheduledExecutorService;

    const-wide/16 v1, 0x1

    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {p1, v0, v1, v2, v3}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V

    return-void
.end method

.method static synthetic valueOf(Lcom/appsflyer/internal/ab;)Landroid/app/Application;
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x31

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iget-object p0, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    :try_start_0
    array-length v0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    :goto_1
    return-object p0
.end method

.method private static valueOf(Ljava/lang/String;)Ljava/lang/String;
    .locals 3

    .line 13
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x35

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x4

    if-nez v0, :cond_0

    const/4 v0, 0x4

    goto :goto_0

    :cond_0
    const/16 v0, 0x20

    :goto_0
    const/4 v2, -0x1

    if-eq v0, v1, :cond_2

    const/16 v0, 0x3f

    .line 14
    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    const/16 v1, 0x22

    if-ne v0, v2, :cond_1

    const/16 v2, 0x5a

    goto :goto_1

    :cond_1
    const/16 v2, 0x22

    :goto_1
    if-eq v2, v1, :cond_4

    goto :goto_3

    :cond_2
    const/16 v0, 0x68

    invoke-virtual {p0, v0}, Ljava/lang/String;->indexOf(I)I

    move-result v0

    const/16 v1, 0x43

    if-ne v0, v2, :cond_3

    const/16 v2, 0x9

    goto :goto_2

    :cond_3
    const/16 v2, 0x43

    :goto_2
    if-eq v2, v1, :cond_4

    .line 15
    :goto_3
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x57

    rem-int/lit16 v0, p0, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    const-string p0, ""

    return-object p0

    .line 16
    :cond_4
    invoke-virtual {p0, v0}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private static valueOf(Landroid/content/Context;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 4
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x1b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 5
    sget-object v0, Lcom/appsflyer/internal/e$a;->AFKeystoreWrapper:Lcom/appsflyer/internal/e;

    .line 6
    invoke-virtual {v0, p0}, Lcom/appsflyer/internal/e;->AFInAppEventParameterName(Landroid/content/Context;)Lcom/appsflyer/internal/e$c;

    move-result-object p0

    .line 7
    iget v0, p0, Lcom/appsflyer/internal/e$c;->valueOf:F

    .line 8
    invoke-static {v0}, Ljava/lang/Float;->toString(F)Ljava/lang/String;

    move-result-object v0

    const-string v1, "btl"

    invoke-interface {p1, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iget-object v0, p0, Lcom/appsflyer/internal/e$c;->AFInAppEventParameterName:Ljava/lang/String;

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    .line 10
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x71

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 11
    iget-object p0, p0, Lcom/appsflyer/internal/e$c;->AFInAppEventParameterName:Ljava/lang/String;

    const-string v0, "btch"

    .line 12
    invoke-interface {p1, v0, p0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method private static valueOf(Landroid/content/Context;Ljava/util/Map;Ljava/lang/String;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "prev_event_name"

    .line 17
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x7d

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    .line 18
    invoke-static {p0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p0

    .line 19
    invoke-interface {p0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    const/4 v2, 0x0

    .line 20
    :try_start_0
    invoke-interface {p0, v0, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const-string v3, "prev_event_timestamp"

    if-eqz v2, :cond_0

    .line 21
    :try_start_1
    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    const-wide/16 v5, -0x1

    .line 22
    invoke-interface {p0, v3, v5, v6}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v5

    invoke-virtual {v4, v3, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 23
    invoke-virtual {v4, v0, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p0, "prev_event"

    .line 24
    invoke-interface {p1, p0, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    .line 25
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x65

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    .line 26
    :cond_0
    :try_start_2
    invoke-interface {v1, v0, p2}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 27
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p1

    invoke-interface {p0, v3, p1, p2}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    move-result-object p0

    .line 28
    invoke-interface {p0}, Landroid/content/SharedPreferences$Editor;->apply()V
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    return-void

    :catch_0
    move-exception p0

    const-string p1, "Error while processing previous event."

    .line 29
    invoke-static {p1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method static synthetic valueOf(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V
    .locals 2

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x77

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Lcom/appsflyer/internal/h;)V

    if-eqz v0, :cond_1

    const/4 p0, 0x0

    :try_start_0
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    :goto_1
    return-void
.end method

.method private valueOf(Lcom/appsflyer/internal/h;)V
    .locals 18

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    .line 37
    iget-object v0, v2, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 38
    sget-object v3, Lcom/appsflyer/internal/ab;->getLevel:Ljava/lang/String;

    const/4 v4, 0x2

    new-array v5, v4, [Ljava/lang/Object;

    .line 39
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    aput-object v6, v5, v7

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v6

    invoke-virtual {v6}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v6

    const/4 v8, 0x1

    aput-object v6, v5, v8

    invoke-static {v3, v5}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    .line 40
    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 41
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v5

    .line 42
    invoke-static {v5, v7}, Lcom/appsflyer/internal/ab;->values(Landroid/content/SharedPreferences;Z)I

    move-result v6

    .line 43
    invoke-static {v5}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Landroid/content/SharedPreferences;)I

    move-result v9

    .line 44
    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    .line 45
    iget-object v11, v2, Lcom/appsflyer/internal/h;->AFInAppEventParameterName:Ljava/util/Map;

    const-string v12, "ad_network"

    .line 46
    invoke-interface {v10, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 47
    invoke-static {v9}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v9

    const-string v11, "adrevenue_counter"

    invoke-interface {v10, v11, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 48
    iget-object v9, v1, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v9}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v9

    .line 49
    iget-object v9, v9, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    const-string v11, "af_key"

    .line 50
    invoke-interface {v10, v11, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 51
    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v11

    const-string v12, "launch_counter"

    invoke-interface {v10, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 52
    new-instance v11, Ljava/util/Date;

    invoke-direct {v11}, Ljava/util/Date;-><init>()V

    invoke-virtual {v11}, Ljava/util/Date;->getTime()J

    move-result-wide v11

    .line 53
    invoke-static {}, Landroid/view/ViewConfiguration;->getDoubleTapTimeout()I

    move-result v13

    shr-int/lit8 v13, v13, 0x10

    rsub-int/lit8 v13, v13, -0x1e

    const v14, -0x4c14901c

    const/16 v15, 0x30

    const-string v8, ""

    invoke-static {v8, v15, v7, v7}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;CII)I

    move-result v15

    sub-int/2addr v14, v15

    invoke-static {v8, v8, v7, v7}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;Ljava/lang/CharSequence;II)I

    move-result v8

    int-to-short v8, v8

    invoke-static {v7}, Landroid/graphics/Color;->blue(I)I

    move-result v15

    rsub-int/lit8 v15, v15, -0x57

    int-to-byte v15, v15

    const v16, 0x5b287f70

    invoke-static {}, Landroid/view/ViewConfiguration;->getMinimumFlingVelocity()I

    move-result v17

    shr-int/lit8 v17, v17, 0x10

    sub-int v7, v16, v17

    invoke-static {v13, v14, v8, v15, v7}, Lcom/appsflyer/internal/ab;->AFInAppEventType(IISBI)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v7

    invoke-static {v11, v12}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v8

    invoke-interface {v10, v7, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 54
    new-instance v7, Ljava/lang/ref/WeakReference;

    invoke-direct {v7, v0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {v7}, Lcom/appsflyer/internal/ag;->values(Ljava/lang/ref/WeakReference;)Ljava/lang/String;

    move-result-object v7

    const-string v8, "uid"

    invoke-interface {v10, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 55
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v7

    const-string v8, "advertiserId"

    invoke-virtual {v7, v8}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    .line 56
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v11

    const-string v12, "advertiserIdEnabled"

    invoke-virtual {v11, v12}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const/16 v13, 0x31

    if-eqz v11, :cond_0

    const/16 v14, 0x31

    goto :goto_0

    :cond_0
    const/16 v14, 0x26

    :goto_0
    if-eq v14, v13, :cond_1

    goto :goto_1

    .line 57
    :cond_1
    invoke-interface {v10, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    const/4 v11, 0x0

    if-eqz v7, :cond_3

    .line 58
    sget v12, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v12, v12, 0x41

    rem-int/lit16 v13, v12, 0x80

    sput v13, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v12, v4

    if-nez v12, :cond_2

    .line 59
    invoke-interface {v10, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    array-length v7, v11
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception v0

    move-object v2, v0

    .line 60
    throw v2

    .line 61
    :cond_2
    invoke-interface {v10, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 62
    :cond_3
    :goto_2
    invoke-direct {v1, v0, v10}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;Ljava/util/Map;)V

    .line 63
    sget-object v7, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    const-string v8, "device"

    invoke-interface {v10, v8, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    invoke-static {v0, v10}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;Ljava/util/Map;)V

    .line 65
    :try_start_1
    invoke-virtual {v0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v7

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v8

    const/4 v12, 0x0

    invoke-virtual {v7, v8, v12}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v7

    const-string v8, "app_version_code"

    .line 66
    iget v12, v7, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {v12}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v12

    invoke-interface {v10, v8, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v8, "yyyy-MM-dd_HHmmssZ"

    .line 67
    new-instance v12, Ljava/text/SimpleDateFormat;

    sget-object v13, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v12, v8, v13}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 68
    iget-wide v7, v7, Landroid/content/pm/PackageInfo;->firstInstallTime:J

    const-string v13, "install_date"

    .line 69
    invoke-static {v12, v7, v8}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/text/SimpleDateFormat;J)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v10, v13, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v7, "appsFlyerFirstInstall"

    .line 70
    invoke-interface {v5, v7, v11}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez v5, :cond_4

    const/4 v7, 0x1

    goto :goto_3

    :cond_4
    const/4 v7, 0x0

    :goto_3
    if-eqz v7, :cond_5

    .line 71
    sget v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v5, v5, 0x69

    rem-int/lit16 v7, v5, 0x80

    sput v7, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v5, v4

    .line 72
    :try_start_2
    invoke-direct {v1, v12, v0}, Lcom/appsflyer/internal/ab;->values(Ljava/text/SimpleDateFormat;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v5

    :cond_5
    const-string v0, "first_launch_date"

    .line 73
    invoke-interface {v10, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v0

    const-string v5, "AdRevenue - Exception while collecting app version data "

    const/4 v7, 0x1

    .line 74
    invoke-static {v5, v0, v7}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;Z)V

    .line 75
    :goto_4
    new-instance v0, Lcom/appsflyer/internal/ab$a;

    .line 76
    invoke-virtual {v2, v3}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper(Ljava/lang/String;)Lcom/appsflyer/internal/h;

    move-result-object v2

    .line 77
    invoke-virtual {v2, v10}, Lcom/appsflyer/internal/h;->AFInAppEventType(Ljava/util/Map;)Lcom/appsflyer/internal/h;

    move-result-object v2

    .line 78
    invoke-virtual {v2, v6}, Lcom/appsflyer/internal/h;->valueOf(I)Lcom/appsflyer/internal/h;

    move-result-object v2

    .line 79
    iput-object v9, v2, Lcom/appsflyer/internal/h;->afDebugLog:Ljava/lang/String;

    const/4 v3, 0x0

    .line 80
    invoke-direct {v0, v1, v2, v3}, Lcom/appsflyer/internal/ab$a;-><init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;B)V

    .line 81
    sget-object v2, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez v2, :cond_6

    .line 82
    new-instance v2, Lcom/appsflyer/internal/m;

    invoke-direct {v2}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object v2, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 83
    :cond_6
    sget-object v2, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 84
    invoke-virtual {v2}, Lcom/appsflyer/internal/m;->valueOf()Ljava/util/concurrent/ScheduledThreadPoolExecutor;

    move-result-object v2

    const-wide/16 v5, 0x1

    .line 85
    sget-object v3, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {v2, v0, v5, v6, v3}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/util/concurrent/ScheduledExecutorService;Ljava/lang/Runnable;JLjava/util/concurrent/TimeUnit;)V

    .line 86
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v0, v4

    return-void
.end method

.method private static valueOf(Ljava/util/Map;Lcom/appsflyer/internal/cm;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/appsflyer/internal/cm;",
            ")V"
        }
    .end annotation

    .line 87
    new-instance v0, Ljava/util/HashMap;

    iget-object v1, p1, Lcom/appsflyer/internal/cm;->AFKeystoreWrapper:Ljava/util/Map;

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 88
    iget-object v1, p1, Lcom/appsflyer/internal/cm;->AFKeystoreWrapper:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->clear()V

    .line 89
    iget-object p1, p1, Lcom/appsflyer/internal/cm;->values:Lcom/appsflyer/internal/bz;

    const-string v1, "gcd"

    invoke-interface {p1, v1}, Lcom/appsflyer/internal/bz;->AFInAppEventParameterName(Ljava/lang/String;)V

    .line 90
    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    .line 91
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x75

    rem-int/lit16 v2, p1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    .line 92
    invoke-static {p0}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p0

    .line 93
    invoke-interface {p0, v1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x15

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    return-void
.end method

.method public static values(Landroid/content/SharedPreferences;Z)I
    .locals 3

    .line 175
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x67

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v2, "appsFlyerCount"

    invoke-static {p0, v2, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Landroid/content/SharedPreferences;Ljava/lang/String;Z)I

    move-result p0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/16 p1, 0x1e

    :try_start_0
    div-int/2addr p1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return p0

    :catchall_0
    move-exception p0

    throw p0
.end method

.method public static declared-synchronized values(Landroid/content/Context;)Landroid/content/SharedPreferences;
    .locals 5

    const-class v0, Lcom/appsflyer/internal/ab;

    monitor-enter v0

    .line 166
    :try_start_0
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x7b

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v2, 0x11

    if-nez v1, :cond_0

    const/16 v1, 0x11

    goto :goto_0

    :cond_0
    const/16 v1, 0x38

    :goto_0
    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v1, v2, :cond_2

    .line 167
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v1

    iget-object v1, v1, Lcom/appsflyer/internal/ab;->onValidateInAppFailure:Landroid/content/SharedPreferences;

    const/16 v2, 0x17

    if-nez v1, :cond_1

    const/16 v1, 0x17

    goto :goto_1

    :cond_1
    const/16 v1, 0x19

    :goto_1
    if-eq v1, v2, :cond_4

    goto :goto_6

    :cond_2
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v1

    iget-object v1, v1, Lcom/appsflyer/internal/ab;->onValidateInAppFailure:Landroid/content/SharedPreferences;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v2, 0x0

    :try_start_1
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-nez v1, :cond_3

    const/4 v1, 0x0

    goto :goto_2

    :cond_3
    const/4 v1, 0x1

    :goto_2
    if-eq v1, v4, :cond_7

    .line 168
    :cond_4
    :try_start_2
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x5b

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    if-nez v1, :cond_5

    const/4 v1, 0x0

    goto :goto_3

    :cond_5
    const/4 v1, 0x1

    :goto_3
    if-eqz v1, :cond_6

    .line 169
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const-string v2, "appsflyer-data"

    .line 170
    invoke-virtual {p0, v2, v3}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    :goto_4
    iput-object p0, v1, Lcom/appsflyer/internal/ab;->onValidateInAppFailure:Landroid/content/SharedPreferences;

    goto :goto_5

    .line 171
    :cond_6
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v1

    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const-string v2, "appsflyer-data"

    .line 172
    invoke-virtual {p0, v2, v4}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object p0

    goto :goto_4

    .line 173
    :goto_5
    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x3d

    rem-int/lit16 v1, p0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    :cond_7
    :goto_6
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object p0

    iget-object p0, p0, Lcom/appsflyer/internal/ab;->onValidateInAppFailure:Landroid/content/SharedPreferences;
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    .line 174
    :try_start_3
    throw p0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    :catchall_1
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method static synthetic values(Lcom/appsflyer/internal/ab;)Lcom/appsflyer/internal/bc;
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x6f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x6

    if-nez v0, :cond_0

    const/4 v0, 0x6

    goto :goto_0

    :cond_0
    const/16 v0, 0x34

    :goto_0
    iget-object p0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :try_start_0
    array-length v0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return-object p0

    :catchall_0
    move-exception p0

    throw p0
.end method

.method private values(Ljava/util/Map;)Lcom/appsflyer/internal/bt$e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/appsflyer/internal/bt$e;"
        }
    .end annotation

    .line 81
    new-instance v0, Lcom/appsflyer/internal/ab$6;

    invoke-direct {v0, p1}, Lcom/appsflyer/internal/ab$6;-><init>(Ljava/util/Map;)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x1f

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    :goto_0
    if-eqz p1, :cond_1

    return-object v0

    :cond_1
    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception p1

    throw p1
.end method

.method private static values(Landroid/app/Activity;)Ljava/lang/String;
    .locals 7

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p0, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    const/4 v2, 0x1

    :goto_0
    const/4 v3, 0x0

    if-eq v2, v1, :cond_5

    .line 70
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v2

    const/16 v4, 0x59

    if-eqz v2, :cond_1

    const/16 v5, 0x11

    goto :goto_1

    :cond_1
    const/16 v5, 0x59

    :goto_1
    if-eq v5, v4, :cond_5

    .line 71
    :try_start_0
    invoke-virtual {v2}, Landroid/content/Intent;->getExtras()Landroid/os/Bundle;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v4, :cond_5

    .line 72
    sget v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v5, v5, 0x31

    rem-int/lit16 v6, v5, 0x80

    sput v6, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v5, v5, 0x2

    if-eqz v5, :cond_2

    const/4 v0, 0x1

    :cond_2
    const-string v1, "af"

    if-eqz v0, :cond_3

    .line 73
    :try_start_1
    invoke-virtual {v4, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 74
    :try_start_2
    array-length v3, v3
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v0, :cond_4

    goto :goto_2

    :catchall_0
    move-exception p0

    move-object v3, v0

    goto :goto_3

    .line 75
    :cond_3
    :try_start_3
    invoke-virtual {v4, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    if-eqz v0, :cond_4

    .line 76
    :goto_2
    sget v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v3, v3, 0x3b

    rem-int/lit16 v5, v3, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v3, v3, 0x2

    :try_start_4
    const-string v3, "Push Notification received af payload = "

    .line 77
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 78
    invoke-virtual {v4, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    .line 79
    invoke-virtual {v2, v4}, Landroid/content/Intent;->putExtras(Landroid/os/Bundle;)Landroid/content/Intent;

    move-result-object v1

    invoke-virtual {p0, v1}, Landroid/app/Activity;->setIntent(Landroid/content/Intent;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :cond_4
    move-object v3, v0

    goto :goto_4

    :catchall_1
    move-exception p0

    .line 80
    :goto_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_5
    :goto_4
    return-object v3
.end method

.method private static values(Ljava/io/File;Ljava/lang/String;)Ljava/lang/String;
    .locals 4

    const/4 v0, 0x0

    .line 133
    :try_start_0
    new-instance v1, Ljava/util/Properties;

    invoke-direct {v1}, Ljava/util/Properties;-><init>()V

    .line 134
    new-instance v2, Ljava/io/FileReader;

    invoke-direct {v2, p0}, Ljava/io/FileReader;-><init>(Ljava/io/File;)V
    :try_end_0
    .catch Ljava/io/FileNotFoundException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 135
    :try_start_1
    invoke-virtual {v1, v2}, Ljava/util/Properties;->load(Ljava/io/Reader;)V

    const-string v3, "Found PreInstall property!"

    .line 136
    invoke-static {v3}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 137
    invoke-virtual {v1, p1}, Ljava/util/Properties;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0
    :try_end_1
    .catch Ljava/io/FileNotFoundException; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 138
    :try_start_2
    invoke-virtual {v2}, Ljava/io/Reader;->close()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 139
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-object p0

    :catchall_1
    move-exception p0

    goto :goto_1

    :catchall_2
    move-exception p0

    move-object v2, v0

    .line 140
    :goto_1
    :try_start_3
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_4

    if-eqz v2, :cond_1

    .line 141
    :try_start_4
    invoke-virtual {v2}, Ljava/io/Reader;->close()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    goto :goto_2

    :catchall_3
    move-exception p0

    .line 142
    invoke-virtual {p0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, p0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_2

    :catch_0
    move-object v2, v0

    .line 143
    :catch_1
    :try_start_5
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "PreInstall file wasn\'t found: "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-static {p0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_4

    if-eqz v2, :cond_0

    .line 144
    :try_start_6
    invoke-virtual {v2}, Ljava/io/Reader;->close()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    .line 145
    :cond_0
    sget p0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p0, p0, 0x2f

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p0, p0, 0x2

    :cond_1
    :goto_2
    return-object v0

    :catchall_4
    move-exception p0

    if-eqz v2, :cond_2

    .line 146
    :try_start_7
    invoke-virtual {v2}, Ljava/io/Reader;->close()V
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_5

    goto :goto_3

    :catchall_5
    move-exception p1

    .line 147
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_4

    .line 148
    :cond_2
    :goto_3
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x3

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    .line 149
    :goto_4
    throw p0
.end method

.method private static values(Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 60
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x2d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    const/4 v0, 0x0

    :try_start_0
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p0

    throw p0

    :cond_1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, p0}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    :goto_1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x4f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    return-object p0
.end method

.method private values(Ljava/text/SimpleDateFormat;Landroid/content/Context;)Ljava/lang/String;
    .locals 5

    .line 150
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x61

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const-string v1, "appsFlyerFirstInstall"

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 151
    invoke-static {p2}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 152
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 153
    :try_start_0
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v3, 0x6

    if-nez v0, :cond_0

    const/4 v4, 0x6

    goto :goto_0

    :cond_0
    const/16 v4, 0x4c

    :goto_0
    if-eq v4, v3, :cond_3

    goto :goto_5

    :catchall_0
    move-exception p1

    .line 154
    throw p1

    .line 155
    :cond_1
    invoke-static {p2}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 156
    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v3, 0x3b

    if-nez v0, :cond_2

    const/16 v4, 0x3b

    goto :goto_1

    :cond_2
    const/16 v4, 0x3d

    :goto_1
    if-eq v4, v3, :cond_3

    goto :goto_5

    .line 157
    :cond_3
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x5f

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_4

    .line 158
    invoke-static {p2}, Lcom/appsflyer/internal/ab;->afWarnLog(Landroid/content/Context;)Z

    move-result v0

    :try_start_1
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-eqz v0, :cond_5

    goto :goto_2

    :catchall_1
    move-exception p1

    .line 159
    throw p1

    .line 160
    :cond_4
    invoke-static {p2}, Lcom/appsflyer/internal/ab;->afWarnLog(Landroid/content/Context;)Z

    move-result v0

    if-eqz v0, :cond_5

    :goto_2
    const-string v0, "AppsFlyer: first launch detected"

    .line 161
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 162
    new-instance v0, Ljava/util/Date;

    invoke-direct {v0}, Ljava/util/Date;-><init>()V

    invoke-virtual {p1, v0}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p1

    :goto_3
    move-object v0, p1

    goto :goto_4

    .line 163
    :cond_5
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x57

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const-string p1, ""

    goto :goto_3

    .line 164
    :goto_4
    invoke-virtual {p0, p2}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object p1

    invoke-interface {p1, v1, v0}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    .line 165
    :goto_5
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "AppsFlyer: first launch date: "

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    return-object v0
.end method

.method private values(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 61
    new-instance v0, Lcom/appsflyer/internal/cv;

    invoke-direct {v0}, Lcom/appsflyer/internal/cv;-><init>()V

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz p1, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_3

    sget v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v3, v3, 0x63

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v3, v3, 0x2

    const/16 v4, 0x30

    if-nez v3, :cond_1

    const/16 v3, 0x30

    goto :goto_1

    :cond_1
    const/16 v3, 0x24

    :goto_1
    if-eq v3, v4, :cond_2

    .line 62
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    check-cast v3, Landroid/app/Application;

    iput-object v3, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    goto :goto_2

    .line 63
    :cond_2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    check-cast v3, Landroid/app/Application;

    iput-object v3, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    const/16 v3, 0x42

    :try_start_0
    div-int/2addr v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    throw p1

    .line 64
    :cond_3
    :goto_2
    iput-object p2, v0, Lcom/appsflyer/internal/h;->afInfoLog:Ljava/lang/String;

    .line 65
    iput-object p3, v0, Lcom/appsflyer/internal/h;->AFInAppEventParameterName:Ljava/util/Map;

    .line 66
    instance-of p2, p1, Landroid/app/Activity;

    if-eqz p2, :cond_4

    const/4 v1, 0x0

    :cond_4
    const/4 p2, 0x0

    if-eqz v1, :cond_5

    goto :goto_5

    .line 67
    :cond_5
    sget p3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p3, p3, 0x2b

    rem-int/lit16 v1, p3, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p3, p3, 0x2

    const/16 v1, 0x44

    if-eqz p3, :cond_6

    const/16 p3, 0x4d

    goto :goto_3

    :cond_6
    const/16 p3, 0x44

    :goto_3
    if-eq p3, v1, :cond_7

    check-cast p1, Landroid/app/Activity;

    :try_start_1
    invoke-super {p2}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception p1

    throw p1

    .line 68
    :cond_7
    check-cast p1, Landroid/app/Activity;

    :goto_4
    move-object p2, p1

    .line 69
    :goto_5
    invoke-virtual {p0, v0, p2}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Lcom/appsflyer/internal/h;Landroid/app/Activity;)V

    return-void
.end method

.method private values(Landroid/content/Context;Ljava/util/Map;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    const-string v0, "use cached AndroidId: "

    const-string v1, "use cached IMEI: "

    .line 82
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v2

    const-string v3, "deviceTrackingDisabled"

    const/4 v4, 0x0

    .line 83
    invoke-virtual {v2, v3, v4}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    if-eqz v5, :cond_0

    const-string p1, "true"

    .line 84
    invoke-interface {p2, v3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void

    .line 85
    :cond_0
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    const-string v5, "collectIMEI"

    .line 86
    invoke-virtual {v2, v5, v4}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v5

    const-string v6, "imeiCached"

    const/4 v7, 0x0

    .line 87
    invoke-interface {v3, v6, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    if-eqz v5, :cond_b

    .line 88
    iget-object v5, p0, Lcom/appsflyer/internal/ab;->afRDLog:Ljava/lang/String;

    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    const/16 v9, 0x8

    if-eqz v5, :cond_1

    const/16 v5, 0x11

    goto :goto_0

    :cond_1
    const/16 v5, 0x8

    :goto_0
    if-eq v5, v9, :cond_b

    .line 89
    sget v5, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v5, v5, 0x7

    rem-int/lit16 v9, v5, 0x80

    sput v9, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v5, v5, 0x2

    if-nez v5, :cond_3

    .line 90
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->afDebugLog(Landroid/content/Context;)Z

    move-result v5

    :try_start_0
    invoke-super {v7}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v9, 0x42

    if-eqz v5, :cond_2

    const/16 v5, 0x4c

    goto :goto_1

    :cond_2
    const/16 v5, 0x42

    :goto_1
    if-eq v5, v9, :cond_c

    goto :goto_3

    :catchall_0
    move-exception p1

    .line 91
    throw p1

    .line 92
    :cond_3
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->afDebugLog(Landroid/content/Context;)Z

    move-result v5

    const/16 v9, 0x31

    if-eqz v5, :cond_4

    const/16 v5, 0x31

    goto :goto_2

    :cond_4
    const/16 v5, 0x4b

    :goto_2
    if-eq v5, v9, :cond_5

    goto/16 :goto_8

    :cond_5
    :goto_3
    :try_start_1
    const-string v5, "phone"

    .line 93
    invoke-virtual {p1, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/telephony/TelephonyManager;

    .line 94
    invoke-virtual {v5}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    const-string v10, "getDeviceId"

    new-array v11, v4, [Ljava/lang/Class;

    invoke-virtual {v9, v10, v11}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v9

    new-array v10, v4, [Ljava/lang/Object;

    invoke-virtual {v9, v5, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    const/16 v9, 0x1a

    if-eqz v5, :cond_6

    const/16 v10, 0x1a

    goto :goto_4

    :cond_6
    const/4 v10, 0x3

    :goto_4
    if-eq v10, v9, :cond_8

    if-eqz v8, :cond_7

    .line 95
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v1, v5}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-static {v5}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V
    :try_end_1
    .catch Ljava/lang/reflect/InvocationTargetException; {:try_start_1 .. :try_end_1} :catch_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_7

    :cond_7
    move-object v8, v7

    goto :goto_7

    .line 96
    :cond_8
    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x15

    rem-int/lit16 v8, v1, 0x80

    sput v8, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    goto :goto_9

    :catch_0
    move-exception v5

    if-eqz v8, :cond_9

    .line 97
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    goto :goto_5

    :cond_9
    move-object v8, v7

    .line 98
    :goto_5
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v9, "WARNING: Can\'t collect IMEI: other reason: "

    invoke-direct {v1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v5}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_7

    :catch_1
    move-exception v5

    if-eqz v8, :cond_a

    .line 99
    invoke-static {v8}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    goto :goto_6

    :cond_a
    move-object v8, v7

    .line 100
    :goto_6
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v9, "WARNING: Can\'t collect IMEI because of missing permissions: "

    invoke-direct {v1, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v5}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v1, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, v5}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_7
    move-object v5, v8

    goto :goto_9

    .line 101
    :cond_b
    iget-object v1, p0, Lcom/appsflyer/internal/ab;->afRDLog:Ljava/lang/String;

    if-eqz v1, :cond_c

    .line 102
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0xf

    rem-int/lit16 v5, v1, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    .line 103
    iget-object v5, p0, Lcom/appsflyer/internal/ab;->afRDLog:Ljava/lang/String;

    goto :goto_9

    :cond_c
    :goto_8
    move-object v5, v7

    .line 104
    :goto_9
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    const/4 v8, 0x1

    if-nez v1, :cond_d

    const/4 v1, 0x1

    goto :goto_a

    :cond_d
    const/4 v1, 0x0

    :goto_a
    if-eq v1, v8, :cond_e

    const-string v1, "IMEI was not collected."

    .line 105
    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    goto :goto_b

    .line 106
    :cond_e
    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x37

    rem-int/lit16 v9, v1, 0x80

    sput v9, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    .line 107
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object v1

    invoke-interface {v1, v6, v5}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "imei"

    .line 108
    invoke-interface {p2, v1, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_b
    const-string v1, "collectAndroidId"

    .line 109
    invoke-virtual {v2, v1, v4}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    const-string v2, "androidIdCached"

    .line 110
    invoke-interface {v3, v2, v7}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v5, "android_id"

    if-eqz v1, :cond_14

    .line 111
    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x19

    rem-int/lit16 v6, v1, 0x80

    sput v6, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    if-eqz v1, :cond_f

    const/4 v1, 0x0

    goto :goto_c

    :cond_f
    const/4 v1, 0x1

    :goto_c
    if-eqz v1, :cond_10

    .line 112
    iget-object v1, p0, Lcom/appsflyer/internal/ab;->afDebugLog:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_14

    goto :goto_d

    .line 113
    :cond_10
    iget-object v1, p0, Lcom/appsflyer/internal/ab;->afDebugLog:Ljava/lang/String;

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    :try_start_2
    invoke-super {v7}, Ljava/lang/Object;->hashCode()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-eqz v1, :cond_14

    .line 114
    :goto_d
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->afDebugLog(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_15

    .line 115
    :try_start_3
    invoke-virtual {p1}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    invoke-static {v1, v5}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_11

    move-object v7, v1

    goto :goto_f

    :cond_11
    if-eqz v3, :cond_12

    const/4 v1, 0x1

    goto :goto_e

    :cond_12
    const/4 v1, 0x0

    :goto_e
    if-eqz v1, :cond_15

    .line 116
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_2

    move-object v7, v3

    goto :goto_f

    :catch_2
    move-exception v1

    if-eqz v3, :cond_13

    .line 117
    invoke-static {v3}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v0, v6}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    move-object v7, v3

    .line 118
    :cond_13
    invoke-virtual {v1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0, v1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    goto :goto_f

    :catchall_1
    move-exception p1

    .line 119
    throw p1

    .line 120
    :cond_14
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->afDebugLog:Ljava/lang/String;

    if-eqz v0, :cond_15

    move-object v7, v0

    :cond_15
    :goto_f
    if-eqz v7, :cond_16

    goto :goto_10

    :cond_16
    const/4 v4, 0x1

    :goto_10
    if-eqz v4, :cond_17

    const-string v0, "Android ID was not collected."

    .line 121
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    goto :goto_11

    .line 122
    :cond_17
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object v0

    invoke-interface {v0, v2, v7}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    .line 123
    invoke-interface {p2, v5, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 124
    :goto_11
    invoke-static {p1}, Lcom/appsflyer/internal/aa;->values(Landroid/content/Context;)Lcom/appsflyer/internal/g;

    move-result-object p1

    if-eqz p1, :cond_19

    .line 125
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 126
    iget-object v1, p1, Lcom/appsflyer/internal/g;->AFInAppEventParameterName:Ljava/lang/Boolean;

    const-string v2, "isManual"

    .line 127
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 128
    iget-object v1, p1, Lcom/appsflyer/internal/g;->AFInAppEventType:Ljava/lang/String;

    const-string v2, "val"

    .line 129
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 130
    iget-object p1, p1, Lcom/appsflyer/internal/g;->AFKeystoreWrapper:Ljava/lang/Boolean;

    if-eqz p1, :cond_18

    const-string v1, "isLat"

    .line 131
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_18
    const-string p1, "oaid"

    .line 132
    invoke-interface {p2, p1, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_19
    return-void
.end method

.method static synthetic values(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x5d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ab;->values(Lcom/appsflyer/internal/h;)V

    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x61

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    const/4 p1, 0x1

    const/4 v0, 0x0

    if-nez p0, :cond_0

    const/4 p0, 0x1

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    if-eq p0, p1, :cond_1

    return-void

    :cond_1
    const/16 p0, 0x24

    :try_start_0
    div-int/2addr p0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p0

    throw p0
.end method

.method private values(Lcom/appsflyer/internal/h;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 176
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "url: "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 177
    iget-object v1, p1, Lcom/appsflyer/internal/h;->init:Ljava/lang/String;

    .line 178
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 179
    iget-object v0, p1, Lcom/appsflyer/internal/h;->afRDLog:Ljava/lang/String;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const/4 v3, 0x2

    if-eq v0, v2, :cond_1

    .line 180
    invoke-virtual {p1}, Lcom/appsflyer/internal/h;->valueOf()[B

    move-result-object v0

    invoke-static {v0, v3}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object v0

    .line 181
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v4, "cached data: "

    invoke-virtual {v4, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 182
    sget v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v2, v2, 0x3b

    rem-int/lit16 v4, v2, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v2, v3

    goto :goto_2

    .line 183
    :cond_1
    new-instance v0, Lorg/json/JSONObject;

    invoke-virtual {p1}, Lcom/appsflyer/internal/h;->AFInAppEventParameterName()Ljava/util/Map;

    move-result-object v4

    invoke-direct {v0, v4}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v4, "\\p{C}"

    const-string v5, "*Non-printing character*"

    .line 184
    invoke-virtual {v0, v4, v5}, Ljava/lang/String;->replaceAll(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 185
    invoke-virtual {v4, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_2

    const/4 v2, 0x0

    :cond_2
    if-eqz v2, :cond_3

    goto :goto_1

    .line 186
    :cond_3
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v0, v3

    const-string v0, "Payload contains non-printing characters"

    .line 187
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    move-object v0, v4

    .line 188
    :goto_1
    invoke-static {v0}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "preparing data: "

    invoke-virtual {v3, v2}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lcom/appsflyer/internal/ae;->AFInAppEventParameterName(Ljava/lang/String;)V

    .line 189
    :goto_2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v2

    .line 190
    iget-object v3, p1, Lcom/appsflyer/internal/h;->init:Ljava/lang/String;

    .line 191
    invoke-virtual {v2, v3, v0}, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName(Ljava/lang/String;Ljava/lang/String;)V

    .line 192
    :try_start_0
    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ab;->AFLogger(Lcom/appsflyer/internal/h;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    const-string v2, "Exception in sendRequestToServer. "

    .line 193
    invoke-static {v2, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 194
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v2

    const-string v3, "useHttpFallback"

    invoke-virtual {v2, v3, v1}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-eqz v1, :cond_4

    .line 195
    iget-object v0, p1, Lcom/appsflyer/internal/h;->init:Ljava/lang/String;

    const-string v1, "https:"

    const-string v2, "http:"

    .line 196
    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->replace(Ljava/lang/CharSequence;Ljava/lang/CharSequence;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper(Ljava/lang/String;)Lcom/appsflyer/internal/h;

    move-result-object p1

    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ab;->AFLogger(Lcom/appsflyer/internal/h;)V

    return-void

    .line 197
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "failed to send request to server. "

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 198
    throw v0
.end method

.method private static values(Ljava/lang/String;Ljava/lang/String;)V
    .locals 2

    .line 58
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x45

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Ljava/lang/String;)V

    sget p0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p0, p0, 0x6b

    rem-int/lit16 p1, p0, 0x80

    sput p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p0, p0, 0x2

    return-void
.end method

.method private static values(Ljava/lang/String;Z)V
    .locals 3

    .line 59
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x63

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq v0, v1, :cond_1

    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Z)V

    goto :goto_1

    :cond_1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Z)V

    const/16 p0, 0x3f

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

.method private static values(Lorg/json/JSONObject;)V
    .locals 14

    .line 19
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 20
    invoke-virtual {p0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    .line 21
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    const/4 v3, 0x0

    if-eqz v2, :cond_2

    .line 22
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 23
    :try_start_0
    new-instance v4, Lorg/json/JSONArray;

    invoke-virtual {p0, v2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-direct {v4, v2}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    .line 24
    sget v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v2, v2, 0x3b

    rem-int/lit16 v5, v2, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v2, v2, 0x2

    .line 25
    :goto_1
    :try_start_1
    invoke-virtual {v4}, Lorg/json/JSONArray;->length()I

    move-result v2
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0

    if-ge v3, v2, :cond_0

    .line 26
    sget v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v2, v2, 0x75

    rem-int/lit16 v5, v2, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v2, v2, 0x2

    if-nez v2, :cond_1

    .line 27
    :try_start_2
    invoke-virtual {v4, v3}, Lorg/json/JSONArray;->getLong(I)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v3, v3, 0x2f

    goto :goto_1

    :cond_1
    invoke-virtual {v4, v3}, Lorg/json/JSONArray;->getLong(I)J

    move-result-wide v5

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :catch_0
    nop

    goto :goto_0

    .line 28
    :cond_2
    invoke-static {v0}, Ljava/util/Collections;->sort(Ljava/util/List;)V

    .line 29
    invoke-virtual {p0}, Lorg/json/JSONObject;->keys()Ljava/util/Iterator;

    move-result-object v1

    .line 30
    sget v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v2, v2, 0x5b

    rem-int/lit16 v4, v2, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v2, v2, 0x2

    const/4 v2, 0x0

    :cond_3
    move-object v4, v2

    .line 31
    :cond_4
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_7

    if-nez v4, :cond_7

    .line 32
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Ljava/lang/String;

    .line 33
    :try_start_3
    new-instance v6, Lorg/json/JSONArray;

    invoke-virtual {p0, v5}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-direct {v6, v7}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    const/4 v7, 0x0

    .line 34
    :goto_3
    invoke-virtual {v6}, Lorg/json/JSONArray;->length()I

    move-result v8

    if-ge v7, v8, :cond_4

    .line 35
    invoke-virtual {v6, v7}, Lorg/json/JSONArray;->getLong(I)J

    move-result-wide v8

    invoke-interface {v0, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    const/4 v12, 0x1

    cmp-long v13, v8, v10

    if-eqz v13, :cond_5

    const/4 v8, 0x1

    goto :goto_4

    :cond_5
    const/4 v8, 0x0

    :goto_4
    if-eqz v8, :cond_3

    .line 36
    invoke-virtual {v6, v7}, Lorg/json/JSONArray;->getLong(I)J

    move-result-wide v8

    invoke-interface {v0, v12}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Number;->longValue()J

    move-result-wide v10

    cmp-long v13, v8, v10

    if-eqz v13, :cond_3

    .line 37
    invoke-virtual {v6, v7}, Lorg/json/JSONArray;->getLong(I)J

    move-result-wide v8

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v10

    sub-int/2addr v10, v12

    invoke-interface {v0, v10}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Ljava/lang/Long;

    invoke-virtual {v10}, Ljava/lang/Number;->longValue()J

    move-result-wide v10
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_1

    cmp-long v4, v8, v10

    if-nez v4, :cond_6

    const/4 v4, 0x1

    goto :goto_5

    :cond_6
    const/4 v4, 0x0

    :goto_5
    if-eq v4, v12, :cond_3

    add-int/lit8 v7, v7, 0x1

    move-object v4, v5

    goto :goto_3

    :catch_1
    nop

    goto :goto_2

    :cond_7
    const/16 v0, 0x1e

    if-eqz v4, :cond_8

    const/16 v1, 0x55

    goto :goto_6

    :cond_8
    const/16 v1, 0x1e

    :goto_6
    if-eq v1, v0, :cond_9

    .line 38
    invoke-virtual {p0, v4}, Lorg/json/JSONObject;->remove(Ljava/lang/String;)Ljava/lang/Object;

    :cond_9
    return-void
.end method


# virtual methods
.method public final AFInAppEventParameterName(Landroid/content/Context;Ljava/util/Map;Landroid/net/Uri;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Landroid/net/Uri;",
            ")V"
        }
    .end annotation

    .line 46
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/16 v1, 0x2c

    if-eqz p1, :cond_0

    const/16 v2, 0x8

    goto :goto_0

    :cond_0
    const/16 v2, 0x2c

    :goto_0
    if-eq v2, v1, :cond_1

    .line 47
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p1, :cond_1

    .line 48
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    :cond_1
    const-string v0, "af_deeplink"

    .line 49
    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-nez v1, :cond_2

    const/4 v1, 0x1

    goto :goto_1

    :cond_2
    const/4 v1, 0x0

    :goto_1
    if-eq v1, v3, :cond_3

    goto/16 :goto_4

    .line 50
    :cond_3
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 51
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    move-result-object v4

    .line 52
    iget-object v5, v4, Lcom/appsflyer/internal/i;->afRDLog:Ljava/lang/String;

    const/16 v6, 0x2f

    if-eqz v5, :cond_4

    const/4 v5, 0x7

    goto :goto_2

    :cond_4
    const/16 v5, 0x2f

    :goto_2
    if-eq v5, v6, :cond_6

    iget-object v5, v4, Lcom/appsflyer/internal/i;->afInfoLog:Ljava/util/Map;

    if-eqz v5, :cond_6

    iget-object v5, v4, Lcom/appsflyer/internal/i;->afRDLog:Ljava/lang/String;

    invoke-virtual {v1, v5}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_6

    .line 53
    sget v5, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v5, v5, 0x11

    rem-int/lit16 v6, v5, 0x80

    sput v6, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v5, v5, 0x2

    .line 54
    invoke-static {v1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v1}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    move-result-object v1

    .line 55
    sget-object v5, Landroid/net/Uri;->EMPTY:Landroid/net/Uri;

    invoke-virtual {v5}, Landroid/net/Uri;->buildUpon()Landroid/net/Uri$Builder;

    move-result-object v5

    .line 56
    iget-object v4, v4, Lcom/appsflyer/internal/i;->afInfoLog:Ljava/util/Map;

    invoke-interface {v4}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_3
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_5

    .line 57
    sget v6, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v6, v6, 0x71

    rem-int/lit16 v7, v6, 0x80

    sput v7, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v6, v6, 0x2

    .line 58
    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/util/Map$Entry;

    .line 59
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Ljava/lang/String;

    invoke-virtual {v1, v7, v8}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    .line 60
    invoke-interface {v6}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Ljava/lang/String;

    invoke-interface {v6}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-virtual {v5, v7, v6}, Landroid/net/Uri$Builder;->appendQueryParameter(Ljava/lang/String;Ljava/lang/String;)Landroid/net/Uri$Builder;

    goto :goto_3

    .line 61
    :cond_5
    invoke-virtual {v1}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    .line 62
    invoke-virtual {v5}, Landroid/net/Uri$Builder;->build()Landroid/net/Uri;

    move-result-object v4

    invoke-virtual {v4}, Landroid/net/Uri;->getEncodedQuery()Ljava/lang/String;

    move-result-object v4

    const-string v5, "appended_query_params"

    invoke-interface {p2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 63
    :cond_6
    invoke-interface {p2, v0, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 64
    :goto_4
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 65
    invoke-virtual {p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v4, "link"

    invoke-interface {v0, v4, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 66
    new-instance v1, Lcom/appsflyer/internal/bt;

    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v4

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object v5

    invoke-direct {v1, v4, v5, p3}, Lcom/appsflyer/internal/bt;-><init>(Lcom/appsflyer/internal/az;Ljava/util/UUID;Landroid/net/Uri;)V

    .line 67
    invoke-virtual {v1}, Lcom/appsflyer/internal/bt;->afDebugLog()Z

    move-result v4

    const/16 v5, 0x51

    if-eqz v4, :cond_7

    const/16 v4, 0x51

    goto :goto_5

    :cond_7
    const/16 v4, 0x2b

    :goto_5
    if-eq v4, v5, :cond_8

    goto :goto_6

    .line 68
    :cond_8
    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    const-string v5, "isBrandedDomain"

    invoke-interface {p2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 69
    sget p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p2, p2, 0x4d

    rem-int/lit16 v4, p2, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p2, p2, 0x2

    .line 70
    :goto_6
    invoke-static {p1, v0, p3}, Lcom/appsflyer/internal/ad;->AFInAppEventParameterName(Landroid/content/Context;Ljava/util/Map;Landroid/net/Uri;)Ljava/util/Map;

    .line 71
    invoke-virtual {v1}, Lcom/appsflyer/internal/bt;->afInfoLog()Z

    move-result p1

    if-eqz p1, :cond_9

    const/4 v2, 0x1

    :cond_9
    if-eqz v2, :cond_c

    .line 72
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x21

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_a

    .line 73
    invoke-direct {p0, v0}, Lcom/appsflyer/internal/ab;->values(Ljava/util/Map;)Lcom/appsflyer/internal/bt$e;

    move-result-object p1

    .line 74
    iput-object p1, v1, Lcom/appsflyer/internal/bt;->AFInAppEventType:Lcom/appsflyer/internal/bt$e;

    .line 75
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    const/4 p2, 0x0

    :try_start_0
    array-length p2, p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p1, :cond_b

    goto :goto_7

    :catchall_0
    move-exception p1

    .line 76
    throw p1

    .line 77
    :cond_a
    invoke-direct {p0, v0}, Lcom/appsflyer/internal/ab;->values(Ljava/util/Map;)Lcom/appsflyer/internal/bt$e;

    move-result-object p1

    .line 78
    iput-object p1, v1, Lcom/appsflyer/internal/bt;->AFInAppEventType:Lcom/appsflyer/internal/bt$e;

    .line 79
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    if-nez p1, :cond_b

    .line 80
    :goto_7
    new-instance p1, Lcom/appsflyer/internal/m;

    invoke-direct {p1}, Lcom/appsflyer/internal/m;-><init>()V

    sput-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 81
    :cond_b
    sget-object p1, Lcom/appsflyer/internal/m;->values:Lcom/appsflyer/internal/m;

    .line 82
    invoke-virtual {p1}, Lcom/appsflyer/internal/m;->values()Ljava/util/concurrent/Executor;

    move-result-object p1

    new-instance p2, Lcom/appsflyer/internal/ab$8;

    invoke-direct {p2, v1}, Lcom/appsflyer/internal/ab$8;-><init>(Lcom/appsflyer/internal/bt;)V

    invoke-interface {p1, p2}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void

    .line 83
    :cond_c
    invoke-static {v0}, Lcom/appsflyer/internal/ao;->values(Ljava/util/Map;)V

    return-void
.end method

.method public final AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;
    .locals 1

    .line 110
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    if-eqz p1, :cond_0

    .line 111
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p1, :cond_0

    .line 112
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 113
    :cond_0
    iget-object p1, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    .line 114
    new-instance v0, Lcom/appsflyer/internal/at;

    .line 115
    iget-object p1, p1, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    .line 116
    iget-object p1, p1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    if-eqz p1, :cond_1

    .line 117
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/appsflyer/internal/at;-><init>(Landroid/content/SharedPreferences;)V

    return-object v0

    .line 118
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Context must be set via setContext method before calling this dependency."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method final AFInAppEventType(Lcom/appsflyer/internal/h;)Ljava/util/Map;
    .locals 32
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/appsflyer/internal/h;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    const-string v3, "versionCode"

    const-string v4, "Exception while collecting facebook\'s attribution ID. "

    const-string v5, "appid"

    const-string v6, "sdkExtension"

    const-string v7, "extraReferrers"

    const-string v8, "AFRequestCache"

    const-string v9, "yyyy-MM-dd_HHmmssZ"

    .line 121
    iget-object v10, v2, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 122
    iget-object v11, v2, Lcom/appsflyer/internal/h;->afDebugLog:Ljava/lang/String;

    .line 123
    iget-object v12, v2, Lcom/appsflyer/internal/h;->afInfoLog:Ljava/lang/String;

    .line 124
    new-instance v13, Lorg/json/JSONObject;

    iget-object v14, v2, Lcom/appsflyer/internal/h;->AFInAppEventParameterName:Ljava/util/Map;

    if-nez v14, :cond_0

    new-instance v14, Ljava/util/HashMap;

    invoke-direct {v14}, Ljava/util/HashMap;-><init>()V

    :cond_0
    invoke-direct {v13, v14}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v13}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v13

    .line 125
    iget-object v14, v2, Lcom/appsflyer/internal/h;->AFLogger:Ljava/lang/String;

    .line 126
    invoke-static {v10}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v15

    move-object/from16 v16, v3

    .line 127
    invoke-virtual/range {p1 .. p1}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper()Z

    move-result v3

    move-object/from16 v17, v9

    .line 128
    iget-object v9, v2, Lcom/appsflyer/internal/h;->AFInAppEventType:Ljava/lang/String;

    .line 129
    iget-object v2, v2, Lcom/appsflyer/internal/h;->AFKeystoreWrapper:Ljava/util/Map;

    .line 130
    invoke-static {v10, v2}, Lcom/appsflyer/internal/aa;->AFInAppEventParameterName(Landroid/content/Context;Ljava/util/Map;)Lcom/appsflyer/internal/g;

    .line 131
    sget-object v18, Lcom/appsflyer/internal/aa;->values:Ljava/lang/Boolean;

    move-object/from16 v19, v9

    if-eqz v18, :cond_1

    .line 132
    invoke-virtual/range {v18 .. v18}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v20

    if-nez v20, :cond_1

    .line 133
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v9

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v18

    const/16 v20, 0x1

    xor-int/lit8 v18, v18, 0x1

    move-object/from16 v20, v4

    invoke-static/range {v18 .. v18}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    move-object/from16 v18, v5

    const-string v5, "ad_ids_disabled"

    invoke-interface {v9, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    move-object/from16 v20, v4

    move-object/from16 v18, v5

    .line 134
    :goto_0
    new-instance v4, Ljava/util/Date;

    invoke-direct {v4}, Ljava/util/Date;-><init>()V

    invoke-virtual {v4}, Ljava/util/Date;->getTime()J

    move-result-wide v4

    const/4 v9, 0x0

    .line 135
    invoke-static {v9, v9}, Landroid/graphics/drawable/Drawable;->resolveOpacity(II)I

    move-result v21

    rsub-int/lit8 v9, v21, -0x1e

    const v21, -0x4c14901b

    move-object/from16 v23, v13

    const-string v13, ""

    move-object/from16 v24, v11

    const/4 v11, 0x0

    invoke-static {v13, v11}, Landroid/text/TextUtils;->getOffsetAfter(Ljava/lang/CharSequence;I)I

    move-result v25

    sub-int v11, v21, v25

    move-object/from16 v21, v6

    move-object/from16 v25, v7

    const-wide/16 v6, 0x0

    move-object/from16 v26, v12

    invoke-static {v6, v7}, Landroid/widget/ExpandableListView;->getPackedPositionType(J)I

    move-result v12

    int-to-short v12, v12

    invoke-static {}, Landroid/view/ViewConfiguration;->getEdgeSlop()I

    move-result v27

    shr-int/lit8 v27, v27, 0x10

    rsub-int/lit8 v6, v27, -0x57

    int-to-byte v6, v6

    const v7, 0x5b287f70

    const/16 v22, 0x0

    invoke-static/range {v22 .. v22}, Landroid/widget/ExpandableListView;->getPackedPositionForGroup(I)J

    move-result-wide v29

    const-wide/16 v27, 0x0

    cmp-long v31, v29, v27

    sub-int v7, v7, v31

    invoke-static {v9, v11, v12, v6, v7}, Lcom/appsflyer/internal/ab;->AFInAppEventType(IISBI)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v6}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v6

    invoke-static {v4, v5}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v7

    invoke-interface {v2, v6, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 136
    invoke-static {v10, v4, v5}, Lcom/appsflyer/internal/c;->AFInAppEventParameterName(Landroid/content/Context;J)Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_2

    const-string v5, "cksm_v1"

    .line 137
    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 138
    :cond_2
    :try_start_0
    invoke-virtual/range {p0 .. p0}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v4

    if-nez v4, :cond_4

    .line 139
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "******* sendTrackingWithEvent: "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    if-eqz v3, :cond_3

    const-string v5, "Launch"

    goto :goto_1

    :cond_3
    move-object/from16 v5, v26

    :goto_1
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    goto :goto_2

    :cond_4
    const-string v4, "Reporting has been stopped"

    .line 140
    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 141
    :goto_2
    invoke-virtual/range {p0 .. p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v4

    invoke-interface {v4}, Lcom/appsflyer/internal/az;->init()Lcom/appsflyer/internal/o;

    move-result-object v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_8

    .line 142
    :try_start_1
    new-instance v5, Ljava/io/File;

    .line 143
    iget-object v6, v4, Lcom/appsflyer/internal/o;->AFInAppEventParameterName:Lcom/appsflyer/internal/ay;

    .line 144
    iget-object v6, v6, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 145
    invoke-virtual {v6}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v6

    invoke-direct {v5, v6, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 146
    invoke-virtual {v5}, Ljava/io/File;->exists()Z

    move-result v5

    if-nez v5, :cond_5

    .line 147
    new-instance v5, Ljava/io/File;

    .line 148
    iget-object v4, v4, Lcom/appsflyer/internal/o;->AFInAppEventParameterName:Lcom/appsflyer/internal/ay;

    .line 149
    iget-object v4, v4, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 150
    invoke-virtual {v4}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v4

    invoke-direct {v5, v4, v8}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 151
    invoke-virtual {v5}, Ljava/io/File;->mkdir()Z
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_8

    goto :goto_3

    :catch_0
    move-exception v0

    move-object v4, v0

    :try_start_2
    const-string v5, "CACHE: Could not create cache directory"

    .line 152
    invoke-static {v5, v4}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_8

    .line 153
    :cond_5
    :goto_3
    :try_start_3
    invoke-virtual {v10}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v4

    invoke-virtual {v10}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    const/16 v6, 0x1000

    invoke-virtual {v4, v5, v6}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v4

    .line 154
    iget-object v4, v4, Landroid/content/pm/PackageInfo;->requestedPermissions:[Ljava/lang/String;

    invoke-static {v4}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v4

    const-string v5, "android.permission.INTERNET"

    .line 155
    invoke-interface {v4, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    const-string v5, "Permission android.permission.INTERNET is missing in the AndroidManifest.xml"

    .line 156
    invoke-static {v5}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    :cond_6
    const-string v5, "android.permission.ACCESS_NETWORK_STATE"

    .line 157
    invoke-interface {v4, v5}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_7

    const-string v4, "Permission android.permission.ACCESS_NETWORK_STATE is missing in the AndroidManifest.xml"

    .line 158
    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_1
    .catchall {:try_start_3 .. :try_end_3} :catchall_8

    goto :goto_4

    :catch_1
    move-exception v0

    move-object v4, v0

    :try_start_4
    const-string v5, "Exception while validation permissions. "

    .line 159
    invoke-static {v5, v4}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_7
    :goto_4
    const-string v4, "af_events_api"

    const/4 v5, 0x0

    .line 160
    invoke-static {v5}, Landroid/util/TypedValue;->complexToFloat(I)F

    move-result v6

    const/4 v7, 0x0

    cmpl-float v6, v6, v7

    rsub-int/lit8 v6, v6, -0x1e

    invoke-static {v5, v5}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v7

    const v8, -0x4c14900f

    sub-int v7, v8, v7

    invoke-static {}, Landroid/view/ViewConfiguration;->getTouchSlop()I

    move-result v9

    shr-int/lit8 v9, v9, 0x8

    int-to-short v9, v9

    invoke-static {v5, v5, v5, v5}, Landroid/graphics/Color;->argb(IIII)I

    move-result v11

    add-int/lit8 v11, v11, -0x77

    int-to-byte v11, v11

    const v12, 0x5b287f40

    invoke-static {v5, v5}, Landroid/view/View;->resolveSize(II)I

    move-result v27

    sub-int v12, v12, v27

    invoke-static {v6, v7, v9, v11, v12}, Lcom/appsflyer/internal/ab;->AFInAppEventType(IISBI)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 161
    invoke-static {}, Landroid/os/SystemClock;->currentThreadTimeMillis()J

    move-result-wide v4

    const-wide/16 v6, -0x1

    cmp-long v9, v4, v6

    add-int/lit8 v9, v9, -0x1f

    const/16 v4, 0x30

    const/4 v5, 0x0

    invoke-static {v13, v4, v5, v5}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;CII)I

    move-result v11

    sub-int/2addr v8, v11

    invoke-static {v13, v4, v5}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;CI)I

    move-result v11

    const/4 v12, 0x1

    add-int/2addr v11, v12

    int-to-short v11, v11

    invoke-static {v13, v5}, Landroid/text/TextUtils;->getOffsetBefore(Ljava/lang/CharSequence;I)I

    move-result v12

    add-int/lit8 v12, v12, 0x5f

    int-to-byte v12, v12

    const v27, 0x5b287f72

    invoke-static {v13, v4, v5, v5}, Landroid/text/TextUtils;->lastIndexOf(Ljava/lang/CharSequence;CII)I

    move-result v4

    add-int v4, v4, v27

    invoke-static {v9, v8, v11, v12, v4}, Lcom/appsflyer/internal/ab;->AFInAppEventType(IISBI)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v4

    sget-object v5, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "device"

    .line 162
    sget-object v5, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "product"

    .line 163
    sget-object v5, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "sdk"

    .line 164
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v5}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "model"

    .line 165
    sget-object v5, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "deviceType"

    .line 166
    sget-object v5, Landroid/os/Build;->TYPE:Ljava/lang/String;

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 167
    invoke-static {v10, v2}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;Ljava/util/Map;)V

    .line 168
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v4

    .line 169
    new-instance v5, Lcom/appsflyer/internal/ap;

    invoke-direct {v5, v10}, Lcom/appsflyer/internal/ap;-><init>(Landroid/content/Context;)V

    .line 170
    invoke-virtual/range {p0 .. p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v8

    invoke-interface {v8}, Lcom/appsflyer/internal/az;->afInfoLog()Lcom/appsflyer/internal/cm;

    move-result-object v8

    const/4 v9, 0x0

    if-eqz v3, :cond_14

    .line 171
    invoke-static {v10}, Lcom/appsflyer/internal/ab;->afWarnLog(Landroid/content/Context;)Z

    move-result v11

    if-eqz v11, :cond_b

    .line 172
    invoke-virtual {v4}, Lcom/appsflyer/AppsFlyerProperties;->isOtherSdkStringDisabled()Z

    move-result v11

    if-nez v11, :cond_8

    .line 173
    invoke-static {v10}, Lcom/appsflyer/internal/ab;->onAttributionFailureNative(Landroid/content/Context;)F

    move-result v11

    const-string v12, "batteryLevel"

    .line 174
    invoke-static {v11}, Ljava/lang/String;->valueOf(F)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v2, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 175
    :cond_8
    invoke-static {v10}, Lcom/appsflyer/internal/ab;->afRDLog(Landroid/content/Context;)V

    .line 176
    sget v11, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v12, 0x17

    if-lt v11, v12, :cond_9

    .line 177
    const-class v11, Landroid/app/UiModeManager;

    invoke-virtual {v10, v11}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/app/UiModeManager;

    goto :goto_5

    :cond_9
    const-string v11, "uimode"

    .line 178
    invoke-virtual {v10, v11}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Landroid/app/UiModeManager;

    :goto_5
    if-eqz v11, :cond_a

    .line 179
    invoke-virtual {v11}, Landroid/app/UiModeManager;->getCurrentModeType()I

    move-result v11

    const/4 v12, 0x4

    if-ne v11, v12, :cond_a

    const-string v11, "tv"

    .line 180
    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v2, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 181
    :cond_a
    invoke-static {v10}, Lcom/appsflyer/internal/cj;->valueOf(Landroid/content/Context;)Z

    move-result v11

    if-eqz v11, :cond_b

    const-string v11, "inst_app"

    .line 182
    sget-object v12, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-interface {v2, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_b
    const-string v11, "timepassedsincelastlaunch"

    .line 183
    invoke-direct {v1, v10}, Lcom/appsflyer/internal/ab;->AppsFlyer2dXConversionCallback(Landroid/content/Context;)J

    move-result-wide v29

    invoke-static/range {v29 .. v30}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v12

    invoke-interface {v2, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 184
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Ljava/util/Map;)V

    .line 185
    invoke-static {v2, v8}, Lcom/appsflyer/internal/ab;->valueOf(Ljava/util/Map;Lcom/appsflyer/internal/cm;)V

    .line 186
    iget-object v11, v1, Lcom/appsflyer/internal/ab;->AppsFlyerLib:Ljava/lang/String;

    if-eqz v11, :cond_c

    const-string v11, "phone"

    .line 187
    iget-object v12, v1, Lcom/appsflyer/internal/ab;->AppsFlyerLib:Ljava/lang/String;

    invoke-interface {v2, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 188
    :cond_c
    invoke-static {v14}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v11
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_8

    const-string v12, "referrer"

    if-nez v11, :cond_d

    :try_start_5
    invoke-interface {v2, v12, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_d
    move-object/from16 v11, v25

    .line 189
    invoke-interface {v15, v11, v9}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v14

    if-eqz v14, :cond_e

    .line 190
    invoke-interface {v2, v11, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 191
    :cond_e
    invoke-virtual {v4, v10}, Lcom/appsflyer/AppsFlyerProperties;->getReferrer(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v11

    .line 192
    invoke-static {v11}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v14

    if-nez v14, :cond_f

    invoke-interface {v2, v12}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    if-nez v14, :cond_f

    .line 193
    invoke-interface {v2, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 194
    :cond_f
    iget-wide v11, v8, Lcom/appsflyer/internal/cm;->AFVersionDeclaration:J

    const-wide/16 v27, 0x0

    cmp-long v14, v11, v27

    if-eqz v14, :cond_10

    const-string v14, "prev_session_dur"

    .line 195
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v11

    invoke-interface {v2, v14, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 196
    :cond_10
    sget-object v11, Lcom/appsflyer/internal/aw;->AFInAppEventParameterName:Landroid/app/Application;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_8

    const-string v12, "exception_number"

    if-nez v11, :cond_11

    move-wide/from16 v29, v6

    move-object v7, v10

    goto :goto_6

    .line 197
    :cond_11
    :try_start_6
    sget-object v6, Lcom/appsflyer/internal/aw;->AFInAppEventParameterName:Landroid/app/Application;

    invoke-static {v6}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v6

    move-object v7, v10

    const-wide/16 v9, 0x0

    invoke-interface {v6, v12, v9, v10}, Landroid/content/SharedPreferences;->getLong(Ljava/lang/String;J)J

    move-result-wide v29

    .line 198
    :goto_6
    invoke-static/range {v29 .. v30}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v6

    invoke-interface {v2, v12, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 199
    iget-object v6, v1, Lcom/appsflyer/internal/ab;->onValidateInApp:Lcom/appsflyer/internal/ax;

    if-eqz v6, :cond_13

    iget-object v6, v1, Lcom/appsflyer/internal/ab;->onValidateInApp:Lcom/appsflyer/internal/ax;

    .line 200
    iget-object v9, v6, Lcom/appsflyer/internal/ax;->values:Ljava/util/Map;

    invoke-interface {v9}, Ljava/util/Map;->isEmpty()Z

    move-result v9
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_8

    const-string v10, "partner_data"

    if-nez v9, :cond_12

    :try_start_7
    iget-object v9, v6, Lcom/appsflyer/internal/ax;->values:Ljava/util/Map;

    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 201
    :cond_12
    iget-object v9, v6, Lcom/appsflyer/internal/ax;->AFInAppEventParameterName:Ljava/util/Map;

    invoke-interface {v9}, Ljava/util/Map;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_13

    .line 202
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v9

    iget-object v12, v6, Lcom/appsflyer/internal/ax;->AFInAppEventParameterName:Ljava/util/Map;

    invoke-interface {v9, v10, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 203
    new-instance v9, Ljava/util/HashMap;

    invoke-direct {v9}, Ljava/util/HashMap;-><init>()V

    iput-object v9, v6, Lcom/appsflyer/internal/ax;->AFInAppEventParameterName:Ljava/util/Map;

    :cond_13
    move-object/from16 v6, v26

    goto :goto_7

    :cond_14
    move-object v7, v10

    move-object/from16 v6, v26

    .line 204
    invoke-static {v7, v2, v6}, Lcom/appsflyer/internal/ab;->valueOf(Landroid/content/Context;Ljava/util/Map;Ljava/lang/String;)V

    :goto_7
    const-string v9, "KSAppsFlyerId"

    .line 205
    invoke-static {v9}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const-string v10, "KSAppsFlyerRICounter"

    .line 206
    invoke-static {v10}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-eqz v9, :cond_15

    if-eqz v10, :cond_15

    .line 207
    invoke-static {v10}, Ljava/lang/Integer;->valueOf(Ljava/lang/String;)Ljava/lang/Integer;

    move-result-object v12

    invoke-virtual {v12}, Ljava/lang/Number;->intValue()I

    move-result v12

    if-lez v12, :cond_15

    const-string v12, "reinstallCounter"

    .line 208
    invoke-interface {v2, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v10, "originalAppsflyerId"

    .line 209
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_15
    const-string v9, "additionalCustomData"

    .line 210
    invoke-static {v9}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_16

    const-string v10, "customData"

    .line 211
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_8

    .line 212
    :cond_16
    :try_start_8
    invoke-virtual {v7}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v9

    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v10

    invoke-virtual {v9, v10}, Landroid/content/pm/PackageManager;->getInstallerPackageName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_17

    const-string v10, "installer_package"

    .line 213
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_8
    .catch Ljava/lang/Exception; {:try_start_8 .. :try_end_8} :catch_2
    .catchall {:try_start_8 .. :try_end_8} :catchall_8

    goto :goto_8

    :catch_2
    move-exception v0

    move-object v9, v0

    :try_start_9
    const-string v10, "Exception while getting the app\'s installer package. "

    .line 214
    invoke-static {v10, v9}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_17
    :goto_8
    move-object/from16 v9, v21

    .line 215
    invoke-virtual {v4, v9}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_18

    .line 216
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v12

    if-lez v12, :cond_18

    .line 217
    invoke-interface {v2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 218
    :cond_18
    invoke-virtual {v1, v7}, Lcom/appsflyer/internal/ab;->valueOf(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v9

    .line 219
    invoke-virtual {v1, v7}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object v10

    invoke-static {v10, v9}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Lcom/appsflyer/internal/bz;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    if-eqz v10, :cond_19

    .line 220
    invoke-virtual {v10, v9}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v12

    if-eqz v12, :cond_1a

    :cond_19
    if-nez v10, :cond_1b

    if-eqz v9, :cond_1b

    :cond_1a
    const-string v10, "af_latestchannel"

    .line 221
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 222
    :cond_1b
    invoke-direct {v1, v7}, Lcom/appsflyer/internal/ab;->getLevel(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_1c

    const-string v10, "af_installstore"

    .line 223
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 224
    :cond_1c
    invoke-direct {v1, v7}, Lcom/appsflyer/internal/ab;->AFLogger$LogLevel(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_1d

    const-string v10, "af_preinstall_name"

    .line 225
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 226
    :cond_1d
    invoke-direct {v1, v7}, Lcom/appsflyer/internal/ab;->AFVersionDeclaration(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_1e

    const-string v10, "af_currentstore"

    .line 227
    invoke-virtual {v9}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v9

    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_8

    :cond_1e
    const-string v9, "appsflyerKey"

    if-eqz v24, :cond_1f

    .line 228
    :try_start_a
    invoke-virtual/range {v24 .. v24}, Ljava/lang/String;->length()I

    move-result v10

    if-lez v10, :cond_1f

    move-object/from16 v10, v24

    .line 229
    invoke-interface {v2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_9

    .line 230
    :cond_1f
    iget-object v10, v1, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v10}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v10

    .line 231
    iget-object v10, v10, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    if-eqz v10, :cond_47

    .line 232
    invoke-virtual {v10}, Ljava/lang/String;->length()I

    move-result v12

    if-lez v12, :cond_47

    .line 233
    invoke-interface {v2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 234
    :goto_9
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName()Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_20

    const-string v10, "appUserId"

    .line 235
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_20
    const-string v9, "userEmails"

    .line 236
    invoke-virtual {v4, v9}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_21

    const-string v10, "user_emails"

    .line 237
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_a

    :cond_21
    const-string v9, "userEmail"

    .line 238
    invoke-static {v9}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_22

    const-string v10, "sha1_el"

    .line 239
    invoke-static {v9}, Lcom/appsflyer/internal/ai;->AFInAppEventType(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_22
    :goto_a
    if-eqz v6, :cond_23

    const-string v9, "eventName"

    .line 240
    invoke-interface {v2, v9, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v9, "eventValue"

    move-object/from16 v10, v23

    .line 241
    invoke-interface {v2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 242
    :cond_23
    invoke-static {}, Lcom/appsflyer/internal/ab;->afDebugLog()Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_24

    .line 243
    invoke-static/range {v18 .. v18}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    move-object/from16 v10, v18

    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_24
    const-string v9, "currencyCode"

    .line 244
    invoke-static {v9}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_26

    .line 245
    invoke-virtual {v9}, Ljava/lang/String;->length()I

    move-result v10

    const/4 v12, 0x3

    if-eq v10, v12, :cond_25

    .line 246
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v12, "WARNING: currency code should be 3 characters!!! \'"

    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v10, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v12, "\' is not a legal value."

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    :cond_25
    const-string v10, "currency"

    .line 247
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_26
    const-string v9, "IS_UPDATE"

    .line 248
    invoke-static {v9}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_27

    const-string v10, "isUpdate"

    .line 249
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 250
    :cond_27
    invoke-virtual {v1, v7}, Lcom/appsflyer/internal/ab;->isPreInstalledApp(Landroid/content/Context;)Z

    move-result v9

    const-string v10, "af_preinstalled"

    .line 251
    invoke-static {v9}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v9, "collectFacebookAttrId"

    const/4 v10, 0x1

    .line 252
    invoke-virtual {v4, v9, v10}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v9
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_8

    if-eqz v9, :cond_28

    .line 253
    :try_start_b
    invoke-virtual {v7}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v9

    const-string v10, "com.facebook.katana"

    const/4 v12, 0x0

    invoke-virtual {v9, v10, v12}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    .line 254
    invoke-virtual {v1, v7}, Lcom/appsflyer/internal/ab;->getAttributionId(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v9
    :try_end_b
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_b .. :try_end_b} :catch_3
    .catchall {:try_start_b .. :try_end_b} :catchall_0

    goto :goto_c

    :catchall_0
    move-exception v0

    move-object v9, v0

    move-object/from16 v10, v20

    .line 255
    :try_start_c
    invoke-static {v10, v9}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_b
    const/4 v9, 0x0

    goto :goto_c

    :catch_3
    move-object/from16 v10, v20

    .line 256
    invoke-static {v10}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    goto :goto_b

    :goto_c
    if-eqz v9, :cond_28

    const-string v10, "fb"

    .line 257
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 258
    :cond_28
    invoke-direct {v1, v7, v2}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;Ljava/util/Map;)V
    :try_end_c
    .catchall {:try_start_c .. :try_end_c} :catchall_8

    .line 259
    :try_start_d
    new-instance v9, Ljava/lang/ref/WeakReference;

    invoke-direct {v9, v7}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {v9}, Lcom/appsflyer/internal/ag;->values(Ljava/lang/ref/WeakReference;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_29

    const-string v10, "uid"

    .line 260
    invoke-interface {v2, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_d
    .catch Ljava/lang/Exception; {:try_start_d .. :try_end_d} :catch_4
    .catchall {:try_start_d .. :try_end_d} :catchall_8

    goto :goto_d

    :catch_4
    move-exception v0

    move-object v9, v0

    .line 261
    :try_start_e
    new-instance v10, Ljava/lang/StringBuilder;

    const-string v12, "ERROR: could not get uid "

    invoke-direct {v10, v12}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v9}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v10, v12}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v10

    invoke-static {v10, v9}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_e
    .catchall {:try_start_e .. :try_end_e} :catchall_8

    :cond_29
    :goto_d
    :try_start_f
    const-string v9, "lang"

    .line 262
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v10

    invoke-virtual {v10}, Ljava/util/Locale;->getDisplayLanguage()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_f
    .catch Ljava/lang/Exception; {:try_start_f .. :try_end_f} :catch_5
    .catchall {:try_start_f .. :try_end_f} :catchall_8

    goto :goto_e

    :catch_5
    move-exception v0

    move-object v9, v0

    :try_start_10
    const-string v10, "Exception while collecting display language name. "

    .line 263
    invoke-static {v10, v9}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_10
    .catchall {:try_start_10 .. :try_end_10} :catchall_8

    :goto_e
    :try_start_11
    const-string v9, "lang_code"

    .line 264
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v10

    invoke-virtual {v10}, Ljava/util/Locale;->getLanguage()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_11
    .catch Ljava/lang/Exception; {:try_start_11 .. :try_end_11} :catch_6
    .catchall {:try_start_11 .. :try_end_11} :catchall_8

    goto :goto_f

    :catch_6
    move-exception v0

    move-object v9, v0

    :try_start_12
    const-string v10, "Exception while collecting display language code. "

    .line 265
    invoke-static {v10, v9}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_12
    .catchall {:try_start_12 .. :try_end_12} :catchall_8

    :goto_f
    :try_start_13
    const-string v9, "country"

    .line 266
    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v10

    invoke-virtual {v10}, Ljava/util/Locale;->getCountry()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_13
    .catch Ljava/lang/Exception; {:try_start_13 .. :try_end_13} :catch_7
    .catchall {:try_start_13 .. :try_end_13} :catchall_8

    goto :goto_10

    :catch_7
    move-exception v0

    move-object v9, v0

    :try_start_14
    const-string v10, "Exception while collecting country name. "

    .line 267
    invoke-static {v10, v9}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_10
    const-string v9, "platformextension"

    .line 268
    iget-object v10, v1, Lcom/appsflyer/internal/ab;->onDeepLinking:Lcom/appsflyer/internal/an;

    invoke-virtual {v10}, Lcom/appsflyer/internal/an;->valueOf()Ljava/lang/String;

    move-result-object v10

    invoke-interface {v2, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 269
    invoke-static {v7, v2}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Ljava/util/Map;)V

    .line 270
    new-instance v9, Ljava/text/SimpleDateFormat;

    sget-object v10, Ljava/util/Locale;->US:Ljava/util/Locale;

    move-object/from16 v12, v17

    invoke-direct {v9, v12, v10}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V
    :try_end_14
    .catchall {:try_start_14 .. :try_end_14} :catchall_8

    .line 271
    :try_start_15
    invoke-virtual {v7}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v10

    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v14

    const/4 v11, 0x0

    invoke-virtual {v10, v14, v11}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v10

    iget-wide v10, v10, Landroid/content/pm/PackageInfo;->firstInstallTime:J

    const-string v14, "installDate"

    .line 272
    invoke-static {v9, v10, v11}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/text/SimpleDateFormat;J)Ljava/lang/String;

    move-result-object v10

    invoke-interface {v2, v14, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_15
    .catch Ljava/lang/Exception; {:try_start_15 .. :try_end_15} :catch_8
    .catchall {:try_start_15 .. :try_end_15} :catchall_8

    goto :goto_11

    :catch_8
    move-exception v0

    move-object v10, v0

    :try_start_16
    const-string v11, "Exception while collecting install date. "

    .line 273
    invoke-static {v11, v10}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_16
    .catchall {:try_start_16 .. :try_end_16} :catchall_8

    .line 274
    :goto_11
    :try_start_17
    invoke-virtual {v7}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v10

    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v11

    const/4 v14, 0x0

    invoke-virtual {v10, v11, v14}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object v10
    :try_end_17
    .catchall {:try_start_17 .. :try_end_17} :catchall_7

    move-object/from16 v11, v16

    move-object/from16 v16, v5

    .line 275
    :try_start_18
    invoke-interface {v15, v11, v14}, Landroid/content/SharedPreferences;->getInt(Ljava/lang/String;I)I

    move-result v5

    .line 276
    iget v14, v10, Landroid/content/pm/PackageInfo;->versionCode:I

    if-le v14, v5, :cond_2a

    .line 277
    invoke-virtual {v1, v7}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object v5

    iget v14, v10, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-interface {v5, v11, v14}, Lcom/appsflyer/internal/bz;->values(Ljava/lang/String;I)V

    :cond_2a
    const-string v5, "app_version_code"

    .line 278
    iget v11, v10, Landroid/content/pm/PackageInfo;->versionCode:I

    invoke-static {v11}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v2, v5, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "app_version_name"

    .line 279
    iget-object v11, v10, Landroid/content/pm/PackageInfo;->versionName:Ljava/lang/String;

    invoke-interface {v2, v5, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_18
    .catchall {:try_start_18 .. :try_end_18} :catchall_6

    move-object v11, v4

    .line 280
    :try_start_19
    iget-wide v4, v10, Landroid/content/pm/PackageInfo;->firstInstallTime:J
    :try_end_19
    .catchall {:try_start_19 .. :try_end_19} :catchall_5

    move-object v14, v11

    .line 281
    :try_start_1a
    iget-wide v10, v10, Landroid/content/pm/PackageInfo;->lastUpdateTime:J
    :try_end_1a
    .catchall {:try_start_1a .. :try_end_1a} :catchall_4

    move-object/from16 v18, v14

    :try_start_1b
    const-string v14, "date1"
    :try_end_1b
    .catchall {:try_start_1b .. :try_end_1b} :catchall_3

    move-object/from16 v20, v8

    .line 282
    :try_start_1c
    new-instance v8, Ljava/text/SimpleDateFormat;
    :try_end_1c
    .catchall {:try_start_1c .. :try_end_1c} :catchall_2

    move-object/from16 v26, v6

    :try_start_1d
    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v8, v12, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 283
    new-instance v6, Ljava/util/Date;

    invoke-direct {v6, v4, v5}, Ljava/util/Date;-><init>(J)V

    .line 284
    invoke-virtual {v8, v6}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v4

    .line 285
    invoke-interface {v2, v14, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "date2"

    .line 286
    new-instance v5, Ljava/text/SimpleDateFormat;

    sget-object v6, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-direct {v5, v12, v6}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    .line 287
    new-instance v6, Ljava/util/Date;

    invoke-direct {v6, v10, v11}, Ljava/util/Date;-><init>(J)V

    .line 288
    invoke-virtual {v5, v6}, Ljava/text/DateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v5

    .line 289
    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 290
    invoke-direct {v1, v9, v7}, Lcom/appsflyer/internal/ab;->values(Ljava/text/SimpleDateFormat;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v4

    .line 291
    invoke-static {}, Landroid/view/ViewConfiguration;->getJumpTapTimeout()I

    move-result v5

    shr-int/lit8 v5, v5, 0x10

    add-int/lit8 v5, v5, -0x1e

    const v6, -0x4c149009

    const/4 v8, 0x0

    invoke-static {v8, v8}, Landroid/view/View;->resolveSize(II)I

    move-result v9

    sub-int/2addr v6, v9

    invoke-static {v13, v8}, Landroid/text/TextUtils;->getOffsetBefore(Ljava/lang/CharSequence;I)I

    move-result v9

    int-to-short v9, v9

    invoke-static {}, Landroid/os/Process;->myTid()I

    move-result v10

    shr-int/lit8 v10, v10, 0x16

    add-int/lit8 v10, v10, -0x27

    int-to-byte v10, v10

    const v11, 0x5b287f75

    invoke-static {v8}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v12

    sub-int/2addr v11, v12

    invoke-static {v5, v6, v9, v10, v11}, Lcom/appsflyer/internal/ab;->AFInAppEventType(IISBI)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1d
    .catchall {:try_start_1d .. :try_end_1d} :catchall_1

    goto :goto_14

    :catchall_1
    move-exception v0

    goto :goto_13

    :catchall_2
    move-exception v0

    move-object/from16 v26, v6

    goto :goto_13

    :catchall_3
    move-exception v0

    goto :goto_12

    :catchall_4
    move-exception v0

    move-object/from16 v26, v6

    move-object/from16 v20, v8

    move-object/from16 v18, v14

    goto :goto_13

    :catchall_5
    move-exception v0

    move-object/from16 v26, v6

    move-object/from16 v20, v8

    move-object/from16 v18, v11

    goto :goto_13

    :catchall_6
    move-exception v0

    move-object/from16 v18, v4

    goto :goto_12

    :catchall_7
    move-exception v0

    move-object/from16 v18, v4

    move-object/from16 v16, v5

    :goto_12
    move-object/from16 v26, v6

    move-object/from16 v20, v8

    :goto_13
    move-object v4, v0

    :try_start_1e
    const-string v5, "Exception while collecting app version data "

    const/4 v6, 0x1

    .line 292
    invoke-static {v5, v4, v6}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;Z)V

    .line 293
    :goto_14
    invoke-static {v7}, Lcom/appsflyer/internal/cf;->valueOf(Landroid/content/Context;)Z

    move-result v4

    iput-boolean v4, v1, Lcom/appsflyer/internal/ab;->onResponseError:Z

    .line 294
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "didConfigureTokenRefreshService="

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-boolean v5, v1, Lcom/appsflyer/internal/ab;->onResponseError:Z

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 295
    iget-boolean v4, v1, Lcom/appsflyer/internal/ab;->onResponseError:Z

    if-nez v4, :cond_2b

    const-string v4, "tokenRefreshConfigured"

    .line 296
    sget-object v5, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2b
    if-eqz v3, :cond_2e

    .line 297
    iget-object v4, v1, Lcom/appsflyer/internal/ab;->onConversionDataFail:Ljava/lang/String;

    if-eqz v4, :cond_2d

    const-string v4, "af_deeplink"

    .line 298
    invoke-interface {v2, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v4

    if-eqz v4, :cond_2c

    const-string v4, "Skip \'af\' payload as deeplink was found by path"

    .line 299
    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    goto :goto_15

    .line 300
    :cond_2c
    new-instance v4, Lorg/json/JSONObject;

    iget-object v5, v1, Lcom/appsflyer/internal/ab;->onConversionDataFail:Ljava/lang/String;

    invoke-direct {v4, v5}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v5, "isPush"

    const-string v6, "true"

    .line 301
    invoke-virtual {v4, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v5, "af_deeplink"

    .line 302
    invoke-virtual {v4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_2d
    :goto_15
    const/4 v4, 0x0

    .line 303
    iput-object v4, v1, Lcom/appsflyer/internal/ab;->onConversionDataFail:Ljava/lang/String;

    const-string v4, "open_referrer"

    move-object/from16 v5, v19

    .line 304
    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1e
    .catchall {:try_start_1e .. :try_end_1e} :catchall_8

    :cond_2e
    if-nez v3, :cond_30

    .line 305
    :try_start_1f
    invoke-static {v7}, Lcom/appsflyer/internal/u;->values(Landroid/content/Context;)Lcom/appsflyer/internal/u;

    move-result-object v4

    .line 306
    new-instance v5, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v5}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 307
    invoke-virtual {v4}, Lcom/appsflyer/internal/u;->AFInAppEventParameterName()Ljava/util/List;

    move-result-object v4

    .line 308
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v6

    if-nez v6, :cond_2f

    .line 309
    new-instance v6, Lcom/appsflyer/internal/j;

    invoke-direct {v6}, Lcom/appsflyer/internal/j;-><init>()V

    invoke-virtual {v6, v4}, Lcom/appsflyer/internal/j;->AFKeystoreWrapper(Ljava/util/List;)Ljava/util/Map;

    move-result-object v4

    const-string v6, "sensors"

    .line 310
    invoke-interface {v5, v6, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_16

    :cond_2f
    const-string v4, "sensors"

    const-string v6, "na"

    .line 311
    invoke-interface {v5, v4, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    :goto_16
    invoke-interface {v2, v5}, Ljava/util/Map;->putAll(Ljava/util/Map;)V
    :try_end_1f
    .catch Ljava/lang/Exception; {:try_start_1f .. :try_end_1f} :catch_9
    .catchall {:try_start_1f .. :try_end_1f} :catchall_8

    goto :goto_17

    :catch_9
    move-exception v0

    move-object v4, v0

    .line 313
    :try_start_20
    new-instance v5, Ljava/lang/StringBuilder;

    const-string v6, "Unexpected exception from AFSensorManager: "

    invoke-direct {v5, v6}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v4}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afRDLog(Ljava/lang/String;)V

    :cond_30
    :goto_17
    const-string v4, "advertiserId"

    .line 314
    invoke-static {v4}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_32

    .line 315
    invoke-static {v7, v2}, Lcom/appsflyer/internal/aa;->AFInAppEventParameterName(Landroid/content/Context;Ljava/util/Map;)Lcom/appsflyer/internal/g;

    const-string v4, "GAID_retry"

    const-string v5, "advertiserId"

    .line 316
    invoke-static {v5}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_31

    const/4 v5, 0x1

    goto :goto_18

    :cond_31
    const/4 v5, 0x0

    :goto_18
    invoke-static {v5}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v5

    invoke-interface {v2, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 317
    :cond_32
    invoke-virtual {v7}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v4

    invoke-static {v4}, Lcom/appsflyer/internal/aa;->AFKeystoreWrapper(Landroid/content/ContentResolver;)Lcom/appsflyer/internal/g;

    move-result-object v4

    if-eqz v4, :cond_33

    const-string v5, "amazon_aid"

    .line 318
    iget-object v6, v4, Lcom/appsflyer/internal/g;->AFInAppEventType:Ljava/lang/String;

    .line 319
    invoke-interface {v2, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "amazon_aid_limit"

    .line 320
    iget-object v4, v4, Lcom/appsflyer/internal/g;->AFKeystoreWrapper:Ljava/lang/Boolean;

    .line 321
    invoke-static {v4}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 322
    :cond_33
    invoke-static {v15}, Lcom/appsflyer/internal/cf;->valueOf(Landroid/content/SharedPreferences;)Z

    move-result v4

    const-string v5, "registeredUninstall"

    .line 323
    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 324
    invoke-static {v15, v3}, Lcom/appsflyer/internal/ab;->values(Landroid/content/SharedPreferences;Z)I

    move-result v4

    const-string v5, "counter"

    .line 325
    invoke-static {v4}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v2, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "iaecounter"

    if-eqz v26, :cond_34

    const/4 v6, 0x1

    goto :goto_19

    :cond_34
    const/4 v6, 0x0

    .line 326
    :goto_19
    invoke-static {v15, v6}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/SharedPreferences;Z)I

    move-result v6

    invoke-static {v6}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v2, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v3, :cond_43

    const/4 v5, 0x1

    if-ne v4, v5, :cond_35

    move-object/from16 v6, v18

    .line 327
    iput-boolean v5, v6, Lcom/appsflyer/AppsFlyerProperties;->AFInAppEventType:Z

    goto :goto_1a

    :cond_35
    move-object/from16 v6, v18

    .line 328
    :goto_1a
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/util/Map;)Ljava/util/Map;

    move-result-object v5

    .line 329
    iget-object v8, v1, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v8}, Lcom/appsflyer/internal/bc;->AFLogger()Lcom/appsflyer/internal/by;

    move-result-object v8

    invoke-virtual {v8}, Lcom/appsflyer/internal/by;->AFInAppEventParameterName()Lcom/appsflyer/internal/ak;

    move-result-object v8

    if-eqz v8, :cond_3c

    const-string v9, "rc"

    .line 330
    new-instance v10, Ljava/util/HashMap;

    invoke-direct {v10}, Ljava/util/HashMap;-><init>()V

    const-string v11, "cdn_token"

    .line 331
    iget-object v12, v8, Lcom/appsflyer/internal/ak;->AFInAppEventType:Ljava/lang/String;

    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 332
    iget-object v11, v8, Lcom/appsflyer/internal/ak;->values:Ljava/lang/String;

    if-eqz v11, :cond_36

    const-string v11, "c_ver"

    .line 333
    iget-object v12, v8, Lcom/appsflyer/internal/ak;->values:Ljava/lang/String;

    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 334
    :cond_36
    iget-wide v11, v8, Lcom/appsflyer/internal/ak;->valueOf:J

    const-wide/16 v13, 0x0

    cmp-long v17, v11, v13

    if-lez v17, :cond_37

    const-string v11, "latency"

    .line 335
    iget-wide v12, v8, Lcom/appsflyer/internal/ak;->valueOf:J

    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 336
    :cond_37
    iget-wide v11, v8, Lcom/appsflyer/internal/ak;->AFKeystoreWrapper:J

    const-wide/16 v13, 0x0

    cmp-long v17, v11, v13

    if-lez v17, :cond_38

    const-string v11, "delay"

    .line 337
    iget-wide v12, v8, Lcom/appsflyer/internal/ak;->AFKeystoreWrapper:J

    invoke-static {v12, v13}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v12

    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 338
    :cond_38
    iget v11, v8, Lcom/appsflyer/internal/ak;->AFInAppEventParameterName:I

    if-lez v11, :cond_39

    const-string v11, "res_code"

    .line 339
    iget v12, v8, Lcom/appsflyer/internal/ak;->AFInAppEventParameterName:I

    invoke-static {v12}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v12

    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 340
    :cond_39
    iget-object v11, v8, Lcom/appsflyer/internal/ak;->afErrorLog:Ljava/lang/Throwable;

    if-eqz v11, :cond_3a

    const-string v11, "error"

    .line 341
    new-instance v12, Ljava/lang/StringBuilder;

    invoke-direct {v12}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v13, v8, Lcom/appsflyer/internal/ak;->afErrorLog:Ljava/lang/Throwable;

    invoke-virtual {v13}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v13

    invoke-virtual {v13}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v13, ": "

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v13, v8, Lcom/appsflyer/internal/ak;->afErrorLog:Ljava/lang/Throwable;

    invoke-virtual {v13}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v13

    invoke-virtual {v12, v13}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v12}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v12

    invoke-interface {v10, v11, v12}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 342
    :cond_3a
    iget-object v11, v8, Lcom/appsflyer/internal/ak;->afInfoLog:Lcom/appsflyer/internal/da;

    if-eqz v11, :cond_3b

    const-string v11, "sig"

    .line 343
    iget-object v8, v8, Lcom/appsflyer/internal/ak;->afInfoLog:Lcom/appsflyer/internal/da;

    invoke-virtual {v8}, Lcom/appsflyer/internal/da;->toString()Ljava/lang/String;

    move-result-object v8

    invoke-interface {v10, v11, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 344
    :cond_3b
    invoke-interface {v5, v9, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_20
    .catchall {:try_start_20 .. :try_end_20} :catchall_8

    :cond_3c
    const-string v8, "first_launch"

    const/4 v9, 0x1

    if-eq v4, v9, :cond_3f

    const/4 v6, 0x2

    if-eq v4, v6, :cond_3d

    goto :goto_1b

    .line 345
    :cond_3d
    :try_start_21
    new-instance v6, Ljava/util/HashMap;

    move-object/from16 v9, v20

    iget-object v10, v9, Lcom/appsflyer/internal/cm;->AFInAppEventParameterName:Ljava/util/Map;

    invoke-direct {v6, v10}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 346
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_3e

    invoke-interface {v5, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 347
    :cond_3e
    iget-object v6, v9, Lcom/appsflyer/internal/cm;->values:Lcom/appsflyer/internal/bz;

    invoke-interface {v6, v8}, Lcom/appsflyer/internal/bz;->AFInAppEventParameterName(Ljava/lang/String;)V

    goto :goto_1b

    :cond_3f
    move-object/from16 v9, v20

    const/4 v10, 0x1

    .line 348
    iput-boolean v10, v6, Lcom/appsflyer/AppsFlyerProperties;->AFInAppEventType:Z

    const-string v6, "waitForCustomerId"

    const/4 v11, 0x0

    .line 349
    invoke-static {v6, v11}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/lang/String;Z)Z

    move-result v6

    if-eqz v6, :cond_40

    const-string v6, "wait_cid"

    .line 350
    invoke-static {v10}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object v11

    invoke-interface {v2, v6, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 351
    :cond_40
    new-instance v6, Ljava/util/HashMap;

    iget-object v10, v9, Lcom/appsflyer/internal/cm;->valueOf:Ljava/util/Map;

    invoke-direct {v6, v10}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    const-string v10, "ddl"

    .line 352
    iget-object v11, v9, Lcom/appsflyer/internal/cm;->values:Lcom/appsflyer/internal/bz;

    invoke-interface {v11, v10}, Lcom/appsflyer/internal/bz;->AFInAppEventParameterName(Ljava/lang/String;)V

    .line 353
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    move-result v10

    if-nez v10, :cond_41

    const-string v10, "ddl"

    invoke-interface {v5, v10, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 354
    :cond_41
    new-instance v6, Ljava/util/HashMap;

    iget-object v9, v9, Lcom/appsflyer/internal/cm;->AFInAppEventParameterName:Ljava/util/Map;

    invoke-direct {v6, v9}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 355
    invoke-interface {v6}, Ljava/util/Map;->isEmpty()Z

    move-result v9

    if-nez v9, :cond_42

    invoke-interface {v5, v8, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 356
    :cond_42
    :goto_1b
    invoke-interface {v5}, Ljava/util/Map;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_43

    const-string v5, "meta"

    .line 357
    invoke-interface {v2, v5}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    :cond_43
    const-string v5, "isFirstCall"

    .line 358
    invoke-static {v15}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/SharedPreferences;)Z

    move-result v6

    if-nez v6, :cond_44

    const/16 v20, 0x1

    goto :goto_1c

    :cond_44
    const/16 v20, 0x0

    :goto_1c
    invoke-static/range {v20 .. v20}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object v6

    invoke-interface {v2, v5, v6}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 359
    invoke-direct {v1, v7, v3, v2, v4}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;ZLjava/util/Map;I)V

    .line 360
    new-instance v3, Lcom/appsflyer/internal/ai;

    invoke-direct {v3}, Lcom/appsflyer/internal/ai;-><init>()V

    invoke-static {v2}, Lcom/appsflyer/internal/ai;->AFInAppEventType(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "af_v"

    .line 361
    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 362
    new-instance v3, Lcom/appsflyer/internal/ai;

    invoke-direct {v3}, Lcom/appsflyer/internal/ai;-><init>()V

    invoke-static {v2}, Lcom/appsflyer/internal/ai;->values(Ljava/util/Map;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "af_v2"

    .line 363
    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 364
    invoke-static {v7}, Lcom/appsflyer/internal/ab;->onAppOpenAttributionNative(Landroid/content/Context;)Z

    move-result v3

    const-string v4, "ivc"

    .line 365
    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "is_stop_tracking_used"

    .line 366
    invoke-interface {v15, v3}, Landroid/content/SharedPreferences;->contains(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_45

    const-string v3, "istu"

    const-string v4, "is_stop_tracking_used"

    const/4 v5, 0x0

    .line 367
    invoke-interface {v15, v4, v5}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v4

    invoke-static {v4}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 368
    :cond_45
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    const-string v4, "mcc"

    .line 369
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v5

    iget v5, v5, Landroid/content/res/Configuration;->mcc:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v3, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "mnc"

    .line 370
    invoke-virtual {v7}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v5

    invoke-virtual {v5}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v5

    iget v5, v5, Landroid/content/res/Configuration;->mnc:I

    invoke-static {v5}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v5

    invoke-interface {v3, v4, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v4, "cell"

    .line 371
    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "sig"

    move-object/from16 v4, v16

    .line 372
    iget-object v5, v4, Lcom/appsflyer/internal/ap;->AFInAppEventParameterName:Landroid/app/Application;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v5

    iget-object v4, v4, Lcom/appsflyer/internal/ap;->AFInAppEventParameterName:Landroid/app/Application;

    invoke-virtual {v4}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v4

    invoke-static {v5, v4}, Lcom/appsflyer/internal/ad;->AFInAppEventType(Landroid/content/pm/PackageManager;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    .line 373
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "last_boot_time"

    .line 374
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v6

    sub-long/2addr v4, v6

    .line 375
    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "disk"

    .line 376
    new-instance v4, Landroid/os/StatFs;

    invoke-static {}, Landroid/os/Environment;->getDataDirectory()Ljava/io/File;

    move-result-object v5

    invoke-virtual {v5}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object v5

    invoke-direct {v4, v5}, Landroid/os/StatFs;-><init>(Ljava/lang/String;)V

    .line 377
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x12

    if-lt v5, v6, :cond_46

    .line 378
    invoke-virtual {v4}, Landroid/os/StatFs;->getBlockSizeLong()J

    move-result-wide v5

    .line 379
    invoke-virtual {v4}, Landroid/os/StatFs;->getAvailableBlocksLong()J

    move-result-wide v7

    mul-long v7, v7, v5

    .line 380
    invoke-virtual {v4}, Landroid/os/StatFs;->getBlockCountLong()J

    move-result-wide v9

    mul-long v9, v9, v5

    goto :goto_1d

    .line 381
    :cond_46
    invoke-virtual {v4}, Landroid/os/StatFs;->getBlockSize()I

    move-result v5

    .line 382
    invoke-virtual {v4}, Landroid/os/StatFs;->getAvailableBlocks()I

    move-result v6

    mul-int v6, v6, v5

    int-to-long v7, v6

    .line 383
    invoke-virtual {v4}, Landroid/os/StatFs;->getBlockCount()I

    move-result v4

    mul-int v4, v4, v5

    int-to-long v9, v4

    :goto_1d
    const-wide/high16 v4, 0x4000000000000000L    # 2.0

    const-wide/high16 v11, 0x4034000000000000L    # 20.0

    .line 384
    invoke-static {v4, v5, v11, v12}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v4

    long-to-double v6, v7

    div-double/2addr v6, v4

    double-to-long v6, v6

    long-to-double v8, v9

    div-double/2addr v8, v4

    double-to-long v4, v8

    .line 385
    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v8, v6, v7}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v6, "/"

    invoke-virtual {v8, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 386
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 387
    iget-object v3, v1, Lcom/appsflyer/internal/ab;->AFLogger:Lcom/appsflyer/internal/x;

    if-eqz v3, :cond_48

    .line 388
    iget-object v3, v1, Lcom/appsflyer/internal/ab;->AFLogger:Lcom/appsflyer/internal/x;

    .line 389
    iget-object v3, v3, Lcom/appsflyer/internal/x;->AFInAppEventParameterName:[Ljava/lang/String;

    if-eqz v3, :cond_48

    const-string v4, "sharing_filter"

    .line 390
    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1e

    :cond_47
    const-string v3, "AppsFlyer dev key is missing!!! Please use  AppsFlyerLib.getInstance().setAppsFlyerKey(...) to set it. "

    .line 391
    invoke-static {v3}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    const-string v3, "AppsFlyer will not track this event."

    .line 392
    invoke-static {v3}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V
    :try_end_21
    .catchall {:try_start_21 .. :try_end_21} :catchall_8

    const/4 v2, 0x0

    return-object v2

    :catchall_8
    move-exception v0

    move-object v3, v0

    .line 393
    invoke-virtual {v3}, Ljava/lang/Throwable;->getLocalizedMessage()Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x1

    invoke-static {v4, v3, v5}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;Z)V

    :cond_48
    :goto_1e
    return-object v2
.end method

.method final AFInAppEventType(Lcom/appsflyer/internal/h;Landroid/app/Activity;)V
    .locals 7

    .line 54
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x43

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 55
    iget-object v0, p1, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    const/16 v1, 0x39

    if-eqz p2, :cond_0

    const/16 v2, 0x23

    goto :goto_0

    :cond_0
    const/16 v2, 0x39

    :goto_0
    const-string v3, ""

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x1

    if-eq v2, v1, :cond_3

    .line 56
    invoke-virtual {p2}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v1

    if-eqz v1, :cond_3

    .line 57
    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x75

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    if-eqz v1, :cond_2

    .line 58
    invoke-static {p2}, Lcom/appsflyer/internal/aq;->AFInAppEventType(Landroid/app/Activity;)Landroid/net/Uri;

    move-result-object p2

    .line 59
    :try_start_0
    array-length v1, v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p2, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    if-eqz v1, :cond_3

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 60
    throw p1

    .line 61
    :cond_2
    invoke-static {p2}, Lcom/appsflyer/internal/aq;->AFInAppEventType(Landroid/app/Activity;)Landroid/net/Uri;

    move-result-object p2

    if-eqz p2, :cond_3

    .line 62
    :goto_2
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    goto :goto_3

    :cond_3
    move-object p2, v3

    .line 63
    :goto_3
    iget-object v1, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v1}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v1

    .line 64
    iget-object v1, v1, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    if-nez v1, :cond_9

    const-string p2, "[LogEvent/Launch] AppsFlyer\'s SDK cannot send any event without providing DevKey."

    .line 65
    invoke-static {p2}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    .line 66
    iget-object p1, p1, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    if-eqz p1, :cond_6

    .line 67
    sget p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p2, p2, 0x15

    rem-int/lit16 v0, p2, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p2, p2, 0x2

    if-eqz p2, :cond_4

    const/4 p2, 0x0

    goto :goto_4

    :cond_4
    const/4 p2, 0x1

    :goto_4
    if-eq p2, v6, :cond_5

    .line 68
    sget p2, Lcom/appsflyer/attribution/RequestError;->NO_DEV_KEY:I

    sget-object v0, Lcom/appsflyer/internal/av;->AFKeystoreWrapper:Ljava/lang/String;

    invoke-interface {p1, p2, v0}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    :try_start_1
    invoke-super {v5}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_5

    :catchall_1
    move-exception p1

    .line 69
    throw p1

    .line 70
    :cond_5
    sget p2, Lcom/appsflyer/attribution/RequestError;->NO_DEV_KEY:I

    sget-object v0, Lcom/appsflyer/internal/av;->AFKeystoreWrapper:Ljava/lang/String;

    invoke-interface {p1, p2, v0}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    .line 71
    :cond_6
    :goto_5
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x4f

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_7

    const/4 v4, 0x1

    :cond_7
    if-eqz v4, :cond_8

    :try_start_2
    invoke-super {v5}, Ljava/lang/Object;->hashCode()I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    return-void

    :catchall_2
    move-exception p1

    throw p1

    :cond_8
    return-void

    .line 72
    :cond_9
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v1

    invoke-virtual {v1, v0}, Lcom/appsflyer/AppsFlyerProperties;->getReferrer(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_a

    goto :goto_6

    :cond_a
    move-object v3, v0

    .line 73
    :goto_6
    iput-object v3, p1, Lcom/appsflyer/internal/h;->AFLogger:Ljava/lang/String;

    .line 74
    iput-object p2, p1, Lcom/appsflyer/internal/h;->AFInAppEventType:Ljava/lang/String;

    .line 75
    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Lcom/appsflyer/internal/h;)V

    return-void
.end method

.method final AFInAppEventType(Ljava/lang/ref/WeakReference;)V
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/ref/WeakReference<",
            "Landroid/content/Context;",
            ">;)V"
        }
    .end annotation

    .line 3
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    const/4 v1, 0x2

    if-nez v0, :cond_0

    .line 4
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x45

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p1, v1

    return-void

    :cond_0
    const-string v0, "app went to background"

    .line 5
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 6
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/content/Context;

    invoke-static {v0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 7
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v2

    invoke-virtual {v2, v0}, Lcom/appsflyer/AppsFlyerProperties;->saveProperties(Landroid/content/SharedPreferences;)V

    .line 8
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v2

    invoke-interface {v2}, Lcom/appsflyer/internal/az;->afInfoLog()Lcom/appsflyer/internal/cm;

    move-result-object v2

    .line 9
    iget-wide v2, v2, Lcom/appsflyer/internal/cm;->AFVersionDeclaration:J

    .line 10
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 11
    iget-object v5, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v5}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v5

    .line 12
    iget-object v5, v5, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    const/4 v6, 0x1

    const/4 v7, 0x0

    if-nez v5, :cond_1

    const/4 v8, 0x1

    goto :goto_0

    :cond_1
    const/4 v8, 0x0

    :goto_0
    if-eqz v8, :cond_2

    const-string p1, "[callStats] AppsFlyer\'s SDK cannot send any event without providing DevKey."

    .line 13
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    return-void

    :cond_2
    const-string v8, "KSAppsFlyerId"

    .line 14
    invoke-static {v8}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    .line 15
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v9

    const-string v10, "deviceTrackingDisabled"

    invoke-virtual {v9, v10, v7}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v9

    if-eqz v9, :cond_3

    .line 16
    sget v9, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v9, v9, 0xb

    rem-int/lit16 v11, v9, 0x80

    sput v11, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v9, v1

    const-string v9, "true"

    .line 17
    invoke-interface {v4, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    :cond_3
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/content/Context;

    invoke-virtual {v9}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v9

    invoke-static {v9}, Lcom/appsflyer/internal/aa;->AFKeystoreWrapper(Landroid/content/ContentResolver;)Lcom/appsflyer/internal/g;

    move-result-object v9

    if-eqz v9, :cond_4

    const/4 v10, 0x1

    goto :goto_1

    :cond_4
    const/4 v10, 0x0

    :goto_1
    if-eq v10, v6, :cond_5

    goto :goto_2

    .line 19
    :cond_5
    sget v10, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/2addr v10, v6

    rem-int/lit16 v11, v10, 0x80

    sput v11, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v10, v1

    const-string v11, "amazon_aid_limit"

    const-string v12, "amazon_aid"

    if-nez v10, :cond_6

    .line 20
    iget-object v10, v9, Lcom/appsflyer/internal/g;->AFInAppEventType:Ljava/lang/String;

    .line 21
    invoke-interface {v4, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    iget-object v9, v9, Lcom/appsflyer/internal/g;->AFKeystoreWrapper:Ljava/lang/Boolean;

    .line 23
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v4, v11, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v9, 0x0

    :try_start_0
    invoke-super {v9}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 24
    throw p1

    .line 25
    :cond_6
    iget-object v10, v9, Lcom/appsflyer/internal/g;->AFInAppEventType:Ljava/lang/String;

    .line 26
    invoke-interface {v4, v12, v10}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 27
    iget-object v9, v9, Lcom/appsflyer/internal/g;->AFKeystoreWrapper:Ljava/lang/Boolean;

    .line 28
    invoke-static {v9}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v9

    invoke-interface {v4, v11, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    :goto_2
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v9

    const-string v10, "advertiserId"

    invoke-virtual {v9, v10}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-eqz v9, :cond_7

    const/4 v11, 0x1

    goto :goto_3

    :cond_7
    const/4 v11, 0x0

    :goto_3
    if-eqz v11, :cond_8

    .line 30
    invoke-interface {v4, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    :cond_8
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, Landroid/content/Context;

    invoke-virtual {v9}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v9

    const-string v10, "app_id"

    invoke-interface {v4, v10, v9}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v9, "devkey"

    .line 32
    invoke-interface {v4, v9, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    invoke-static {p1}, Lcom/appsflyer/internal/ag;->values(Ljava/lang/ref/WeakReference;)Ljava/lang/String;

    move-result-object v5

    const-string v9, "uid"

    invoke-interface {v4, v9, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 34
    invoke-static {v2, v3}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v2

    const-string v3, "time_in_app"

    invoke-interface {v4, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "statType"

    const-string v3, "user_closed_app"

    .line 35
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v2, "platform"

    const-string v3, "Android"

    .line 36
    invoke-interface {v4, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    invoke-static {v0, v7}, Lcom/appsflyer/internal/ab;->values(Landroid/content/SharedPreferences;Z)I

    move-result v0

    invoke-static {v0}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v0

    const-string v2, "launch_counter"

    invoke-interface {v4, v2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    invoke-virtual {p1}, Ljava/lang/ref/Reference;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/content/Context;

    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->valueOf(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "channel"

    invoke-interface {v4, v0, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz v8, :cond_9

    .line 39
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x7b

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p1, v1

    goto :goto_4

    :cond_9
    const-string v8, ""

    :goto_4
    const-string p1, "originalAppsflyerId"

    .line 40
    invoke-interface {v4, p1, v8}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 41
    iget-boolean p1, p0, Lcom/appsflyer/internal/ab;->onResponse:Z

    if-eqz p1, :cond_a

    .line 42
    new-instance p1, Lcom/appsflyer/internal/cw;

    invoke-direct {p1}, Lcom/appsflyer/internal/cw;-><init>()V

    .line 43
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v0

    .line 44
    iput-boolean v0, p1, Lcom/appsflyer/internal/co;->AFLogger$LogLevel:Z

    .line 45
    invoke-virtual {p1, v4}, Lcom/appsflyer/internal/h;->AFInAppEventType(Ljava/util/Map;)Lcom/appsflyer/internal/h;

    move-result-object p1

    sget-object v0, Lcom/appsflyer/internal/ab;->afErrorLog:Ljava/lang/String;

    new-array v1, v1, [Ljava/lang/Object;

    .line 46
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v2

    invoke-virtual {v2}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v7

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v2

    invoke-virtual {v2}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v6

    invoke-static {v0, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 47
    invoke-virtual {p1, v0}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper(Ljava/lang/String;)Lcom/appsflyer/internal/h;

    move-result-object p1

    check-cast p1, Lcom/appsflyer/internal/cw;

    :try_start_1
    const-string v0, "Running callStats task"

    .line 48
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 49
    new-instance v0, Lcom/appsflyer/internal/ao;

    invoke-direct {v0, p1}, Lcom/appsflyer/internal/ao;-><init>(Lcom/appsflyer/internal/co;)V

    .line 50
    new-instance p1, Ljava/lang/Thread;

    invoke-direct {p1, v0}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    .line 51
    invoke-virtual {p1}, Ljava/lang/Thread;->start()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-void

    :catchall_1
    move-exception p1

    const-string v0, "Could not send callStats request"

    .line 52
    invoke-static {v0, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void

    :cond_a
    const-string p1, "Stats call is disabled, ignore ..."

    .line 53
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    return-void
.end method

.method public final AFInAppEventType()[Lcom/appsflyer/internal/dc;
    .locals 3

    .line 120
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x7b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v0

    invoke-interface {v0}, Lcom/appsflyer/internal/az;->afDebugLog()Lcom/appsflyer/internal/dg;

    move-result-object v0

    invoke-virtual {v0}, Lcom/appsflyer/internal/dg;->AFInAppEventParameterName()[Lcom/appsflyer/internal/dc;

    move-result-object v0

    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x5b

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v2, 0x55

    if-eqz v1, :cond_0

    const/16 v1, 0x55

    goto :goto_0

    :cond_0
    const/16 v1, 0x2d

    :goto_0
    if-eq v1, v2, :cond_1

    return-object v0

    :cond_1
    const/4 v1, 0x0

    :try_start_0
    array-length v1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v0

    :catchall_0
    move-exception v0

    throw v0
.end method

.method public final AFKeystoreWrapper(Landroid/content/Context;)V
    .locals 4

    .line 93
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    const/16 v1, 0x41

    add-int/2addr v0, v1

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/4 v2, 0x2

    rem-int/2addr v0, v2

    const/16 v3, 0x13

    if-eqz v0, :cond_0

    const/16 v1, 0x13

    :cond_0
    if-eq v1, v3, :cond_1

    .line 94
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    if-eqz p1, :cond_4

    goto :goto_0

    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/4 v1, 0x0

    .line 95
    :try_start_0
    invoke-super {v1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz p1, :cond_4

    .line 96
    :goto_0
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p1, :cond_4

    .line 97
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x59

    rem-int/lit16 v3, v1, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v1, v2

    if-nez v1, :cond_2

    const/4 v1, 0x2

    goto :goto_1

    :cond_2
    const/16 v1, 0x1f

    .line 98
    :goto_1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    if-eq v1, v2, :cond_3

    goto :goto_2

    :cond_3
    const/16 p1, 0x39

    :try_start_1
    div-int/lit8 p1, p1, 0x0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 99
    throw p1

    :cond_4
    :goto_2
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x3

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p1, v2

    if-eqz p1, :cond_5

    const/16 p1, 0x38

    :try_start_2
    div-int/lit8 p1, p1, 0x0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    return-void

    :catchall_1
    move-exception p1

    throw p1

    :cond_5
    return-void

    :catchall_2
    move-exception p1

    .line 100
    throw p1
.end method

.method public final varargs addPushNotificationDeepLinkPath([Ljava/lang/String;)V
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x4f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    .line 3
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    move-result-object v0

    iget-object v0, v0, Lcom/appsflyer/internal/i;->afDebugLog:Ljava/util/List;

    .line 4
    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    const/16 v2, 0x54

    if-nez v1, :cond_0

    const/16 v1, 0xd

    goto :goto_0

    :cond_0
    const/16 v1, 0x54

    :goto_0
    if-eq v1, v2, :cond_1

    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x11

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x5d

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    :cond_1
    return-void
.end method

.method public final anonymizeUser(Z)V
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    const-string v2, "anonymizeUser"

    invoke-virtual {v0, v2, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v1, "deviceTrackingDisabled"

    invoke-virtual {v0, v1, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Z)V

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x7d

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final appendParametersToDeepLinkingURL(Ljava/lang/String;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x57

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    move-result-object v0

    .line 3
    iput-object p1, v0, Lcom/appsflyer/internal/i;->afRDLog:Ljava/lang/String;

    .line 4
    iput-object p2, v0, Lcom/appsflyer/internal/i;->afInfoLog:Ljava/util/Map;

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0xf

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const/16 p2, 0x55

    if-nez p1, :cond_0

    const/16 p1, 0x55

    goto :goto_0

    :cond_0
    const/16 p1, 0x52

    :goto_0
    if-eq p1, p2, :cond_1

    return-void

    :cond_1
    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final enableFacebookDeferredApplinks(Z)V
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x7b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    iput-boolean p1, p0, Lcom/appsflyer/internal/ab;->AppsFlyerInAppPurchaseValidatorListener:Z

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x35

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/16 v0, 0x20

    if-eqz p1, :cond_0

    const/16 p1, 0x20

    goto :goto_0

    :cond_0
    const/16 p1, 0x40

    :goto_0
    if-eq p1, v0, :cond_1

    return-void

    :cond_1
    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final enableLocationCollection(Z)Lcom/appsflyer/AppsFlyerLib;
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x5f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq v0, v1, :cond_1

    .line 2
    iput-boolean p1, p0, Lcom/appsflyer/internal/ab;->onDeepLinkingNative:Z

    goto :goto_1

    :cond_1
    iput-boolean p1, p0, Lcom/appsflyer/internal/ab;->onDeepLinkingNative:Z

    const/4 p1, 0x0

    .line 3
    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return-object p0

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final getAppsFlyerUID(Landroid/content/Context;)Ljava/lang/String;
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x67

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "getAppsFlyerUID"

    invoke-virtual {v0, v3, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    if-nez p1, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_3

    .line 3
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    if-eqz p1, :cond_2

    .line 4
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p1, :cond_2

    .line 5
    sget v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v2, v2, 0xd

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v2, v2, 0x2

    const/16 v3, 0x3d

    if-nez v2, :cond_1

    const/16 v2, 0x41

    goto :goto_1

    :cond_1
    const/16 v2, 0x3d

    .line 6
    :goto_1
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    if-eq v2, v3, :cond_2

    const/16 p1, 0x52

    :try_start_0
    div-int/2addr p1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 7
    throw p1

    .line 8
    :cond_2
    :goto_2
    iget-object p1, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {p1}, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object p1

    .line 9
    new-instance v0, Ljava/lang/ref/WeakReference;

    .line 10
    iget-object p1, p1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 11
    iget-object p1, p1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 12
    invoke-direct {v0, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {v0}, Lcom/appsflyer/internal/ag;->values(Ljava/lang/ref/WeakReference;)Ljava/lang/String;

    move-result-object p1

    .line 13
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x15

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    return-object p1

    :cond_3
    const/4 p1, 0x0

    return-object p1
.end method

.method public final getAttributionId(Landroid/content/Context;)Ljava/lang/String;
    .locals 2

    .line 1
    :try_start_0
    new-instance v0, Lcom/appsflyer/internal/ah;

    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lcom/appsflyer/internal/ah;-><init>(Landroid/content/Context;Lcom/appsflyer/internal/az;)V

    invoke-virtual {v0}, Lcom/appsflyer/internal/ah;->AFInAppEventType()Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x7d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    return-object p1

    :catchall_0
    move-exception p1

    const-string v0, "Could not collect facebook attribution id. "

    .line 3
    invoke-static {v0, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public final getHostName()Ljava/lang/String;
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/16 v1, 0x37

    add-int/2addr v0, v1

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const-string v0, "custom_host"

    .line 2
    invoke-static {v0}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v2, 0x24

    if-eqz v0, :cond_0

    const/16 v1, 0x24

    :cond_0
    if-eq v1, v2, :cond_1

    const-string v0, "appsflyer.com"

    return-object v0

    .line 3
    :cond_1
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x2b

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    return-object v0
.end method

.method public final getHostPrefix()Ljava/lang/String;
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x6d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const-string v2, "custom_host_prefix"

    if-eqz v0, :cond_0

    .line 2
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 3
    :try_start_0
    invoke-super {v1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_3

    goto :goto_0

    :catchall_0
    move-exception v0

    .line 4
    throw v0

    .line 5
    :cond_0
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 6
    :goto_0
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x33

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v2, 0x29

    if-nez v1, :cond_1

    const/4 v1, 0x7

    goto :goto_1

    :cond_1
    const/16 v1, 0x29

    :goto_1
    if-eq v1, v2, :cond_2

    const/16 v1, 0x62

    .line 7
    :try_start_1
    div-int/lit8 v1, v1, 0x0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_2

    :catchall_1
    move-exception v0

    .line 8
    throw v0

    :cond_2
    :goto_2
    return-object v0

    :cond_3
    const-string v0, ""

    sget v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v2, v2, 0x19

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v2, v2, 0x2

    const/16 v3, 0x5b

    if-eqz v2, :cond_4

    const/16 v2, 0x5d

    goto :goto_3

    :cond_4
    const/16 v2, 0x5b

    :goto_3
    if-eq v2, v3, :cond_5

    :try_start_2
    array-length v1, v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    return-object v0

    :catchall_2
    move-exception v0

    throw v0

    :cond_5
    return-object v0
.end method

.method public final getOutOfStore(Landroid/content/Context;)Ljava/lang/String;
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x43

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const-string v1, "api_store_value"

    if-nez v0, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x57

    const/4 v2, 0x0

    .line 3
    :try_start_0
    div-int/2addr v1, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    const/4 v2, 0x1

    :cond_0
    if-eqz v2, :cond_3

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 4
    throw p1

    .line 5
    :cond_1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x2c

    if-eqz v0, :cond_2

    const/16 v2, 0x2c

    goto :goto_0

    :cond_2
    const/16 v2, 0xb

    :goto_0
    if-eq v2, v1, :cond_6

    :cond_3
    const-string v0, "AF_STORE"

    .line 6
    invoke-direct {p0, p1, v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/16 v0, 0x4c

    if-eqz p1, :cond_4

    const/16 v1, 0x2b

    goto :goto_1

    :cond_4
    const/16 v1, 0x4c

    :goto_1
    if-eq v1, v0, :cond_5

    return-object p1

    :cond_5
    const-string p1, "No out-of-store value set"

    .line 7
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    const/4 p1, 0x0

    return-object p1

    .line 8
    :cond_6
    :goto_2
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x71

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-object v0
.end method

.method public final getSdkVersion()Ljava/lang/String;
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0xf

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Lcom/appsflyer/internal/az;->afErrorLog()Lcom/appsflyer/internal/aj;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/String;

    const-string v3, "getSdkVersion"

    invoke-virtual {v1, v3, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 4
    invoke-interface {v0}, Lcom/appsflyer/internal/az;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    invoke-static {}, Lcom/appsflyer/internal/au;->AFInAppEventType()Ljava/lang/String;

    move-result-object v0

    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x29

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    return-object v0
.end method

.method public final init(Ljava/lang/String;Lcom/appsflyer/AppsFlyerConversionListener;Landroid/content/Context;)Lcom/appsflyer/AppsFlyerLib;
    .locals 10

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x67

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/4 v1, 0x2

    rem-int/2addr v0, v1

    .line 2
    iget-boolean v0, p0, Lcom/appsflyer/internal/ab;->onAppOpenAttribution:Z

    if-eqz v0, :cond_0

    return-object p0

    :cond_0
    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/appsflyer/internal/ab;->onAppOpenAttribution:Z

    .line 4
    iget-object v2, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v2}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v2

    .line 5
    iput-object p1, v2, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    .line 6
    invoke-static {p1}, Lcom/appsflyer/internal/ae;->values(Ljava/lang/String;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    if-eqz p3, :cond_8

    .line 7
    invoke-virtual {p3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    check-cast v4, Landroid/app/Application;

    iput-object v4, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    .line 8
    iget-object v4, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    if-eqz p3, :cond_1

    .line 9
    iget-object v4, v4, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p3, :cond_1

    .line 10
    invoke-virtual {p3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p3

    iput-object p3, v4, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 11
    :cond_1
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object p3

    invoke-interface {p3}, Lcom/appsflyer/internal/az;->afInfoLog()Lcom/appsflyer/internal/cm;

    move-result-object p3

    .line 12
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v4

    iput-wide v4, p3, Lcom/appsflyer/internal/cm;->AFInAppEventType:J

    .line 13
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object p3

    invoke-interface {p3}, Lcom/appsflyer/internal/az;->AFLogger()Lcom/appsflyer/internal/by;

    move-result-object p3

    invoke-virtual {p3, v2}, Lcom/appsflyer/internal/by;->valueOf(Lcom/appsflyer/internal/bz;)V

    .line 14
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object p3

    invoke-interface {p3}, Lcom/appsflyer/internal/az;->afDebugLog()Lcom/appsflyer/internal/dg;

    move-result-object p3

    .line 15
    new-instance v4, Lcom/appsflyer/internal/db;

    new-instance v5, Lcom/appsflyer/internal/ab$5;

    invoke-direct {v5, p0}, Lcom/appsflyer/internal/ab$5;-><init>(Lcom/appsflyer/internal/ab;)V

    invoke-direct {v4, v5}, Lcom/appsflyer/internal/db;-><init>(Ljava/lang/Runnable;)V

    .line 16
    new-instance v5, Lcom/appsflyer/internal/ab$2;

    invoke-direct {v5, p0, v4}, Lcom/appsflyer/internal/ab$2;-><init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/db;)V

    .line 17
    invoke-virtual {p3, v4}, Lcom/appsflyer/internal/dg;->values(Lcom/appsflyer/internal/dc;)V

    .line 18
    new-instance v4, Lcom/appsflyer/internal/df;

    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lcom/appsflyer/internal/df;-><init>(Ljava/lang/Runnable;Lcom/appsflyer/internal/az;)V

    invoke-virtual {p3, v4}, Lcom/appsflyer/internal/dg;->values(Lcom/appsflyer/internal/dc;)V

    .line 19
    new-instance v4, Lcom/appsflyer/internal/dk;

    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v6

    invoke-direct {v4, v5, v6}, Lcom/appsflyer/internal/dk;-><init>(Ljava/lang/Runnable;Lcom/appsflyer/internal/az;)V

    invoke-virtual {p3, v4}, Lcom/appsflyer/internal/dg;->values(Lcom/appsflyer/internal/dc;)V

    .line 20
    iget-object v4, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v6

    .line 21
    sget v7, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v8, 0x13

    if-lt v7, v8, :cond_5

    .line 22
    new-instance v7, Landroid/content/Intent;

    const-string v8, "com.appsflyer.referrer.INSTALL_PROVIDER"

    invoke-direct {v7, v8}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    .line 23
    invoke-virtual {v4}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v4

    .line 24
    invoke-virtual {v4, v7, v3}, Landroid/content/pm/PackageManager;->queryIntentContentProviders(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object v4

    if-eqz v4, :cond_5

    .line 25
    invoke-interface {v4}, Ljava/util/List;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_2

    goto :goto_1

    .line 26
    :cond_2
    new-instance v7, Ljava/util/ArrayList;

    invoke-direct {v7}, Ljava/util/ArrayList;-><init>()V

    .line 27
    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    .line 28
    sget v8, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v8, v8, 0x47

    rem-int/lit16 v9, v8, 0x80

    sput v9, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v8, v1

    .line 29
    :goto_0
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_4

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Landroid/content/pm/ResolveInfo;

    .line 30
    iget-object v8, v8, Landroid/content/pm/ResolveInfo;->providerInfo:Landroid/content/pm/ProviderInfo;

    if-eqz v8, :cond_3

    .line 31
    new-instance v9, Lcom/appsflyer/internal/dd;

    invoke-direct {v9, v8, v5, v6}, Lcom/appsflyer/internal/dd;-><init>(Landroid/content/pm/ProviderInfo;Ljava/lang/Runnable;Lcom/appsflyer/internal/az;)V

    .line 32
    invoke-interface {v7, v9}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_3
    const-string v8, "[Preinstall]: com.appsflyer.referrer.INSTALL_PROVIDER Action is set for non ContentProvider component"

    .line 33
    invoke-static {v8}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    goto :goto_0

    .line 34
    :cond_4
    invoke-interface {v7}, Ljava/util/List;->isEmpty()Z

    move-result v4

    if-nez v4, :cond_5

    .line 35
    iget-object v4, p3, Lcom/appsflyer/internal/dg;->AFKeystoreWrapper:Ljava/util/List;

    invoke-interface {v4, v7}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 36
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "[Preinstall]: Detected "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-interface {v7}, Ljava/util/List;->size()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " valid preinstall provider(s)"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 37
    :cond_5
    :goto_1
    invoke-virtual {p3}, Lcom/appsflyer/internal/dg;->AFInAppEventParameterName()[Lcom/appsflyer/internal/dc;

    move-result-object p3

    array-length v4, p3

    const/4 v5, 0x0

    :goto_2
    const/16 v6, 0x33

    if-ge v5, v4, :cond_6

    const/16 v7, 0x33

    goto :goto_3

    :cond_6
    const/16 v7, 0x1e

    :goto_3
    if-eq v7, v6, :cond_7

    .line 38
    iget-object p3, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {p3}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object p3

    invoke-virtual {p3}, Lcom/appsflyer/internal/cd;->valueOf()Z

    .line 39
    iget-object p3, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    .line 40
    sput-object p3, Lcom/appsflyer/internal/aw;->AFInAppEventParameterName:Landroid/app/Application;

    goto :goto_4

    .line 41
    :cond_7
    aget-object v6, p3, v5

    .line 42
    iget-object v7, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    invoke-virtual {v6, v7}, Lcom/appsflyer/internal/dc;->AFInAppEventType(Landroid/content/Context;)V

    add-int/lit8 v5, v5, 0x1

    .line 43
    sget v6, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v6, v6, 0x69

    rem-int/lit16 v7, v6, 0x80

    sput v7, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v6, v1

    goto :goto_2

    :cond_8
    const-string p3, "context is null, Google Install Referrer will be not initialized"

    .line 44
    invoke-static {p3}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    .line 45
    :goto_4
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object p3

    new-array v4, v1, [Ljava/lang/String;

    aput-object p1, v4, v3

    const/16 p1, 0x2a

    if-nez p2, :cond_9

    const/16 v5, 0x2a

    goto :goto_5

    :cond_9
    const/16 v5, 0x11

    :goto_5
    const-string v6, "null"

    if-eq v5, p1, :cond_a

    const-string v6, "conversionDataListener"

    goto :goto_7

    .line 46
    :cond_a
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x69

    rem-int/lit16 v5, p1, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p1, v1

    if-eqz p1, :cond_b

    const/4 p1, 0x1

    goto :goto_6

    :cond_b
    const/4 p1, 0x0

    :goto_6
    if-eqz p1, :cond_c

    :try_start_0
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_7

    :catchall_0
    move-exception p1

    throw p1

    :cond_c
    :goto_7
    aput-object v6, v4, v0

    const-string p1, "init"

    .line 47
    invoke-virtual {p3, p1, v4}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    new-array p1, v1, [Ljava/lang/Object;

    const-string p3, "6.6.1"

    aput-object p3, p1, v3

    .line 48
    sget-object p3, Lcom/appsflyer/internal/ab;->valueOf:Ljava/lang/String;

    aput-object p3, p1, v0

    const-string p3, "Initializing AppsFlyer SDK: (v%s.%s)"

    invoke-static {p3, p1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lcom/appsflyer/AFLogger;->AFKeystoreWrapper(Ljava/lang/String;)V

    .line 49
    sput-object p2, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName:Lcom/appsflyer/AppsFlyerConversionListener;

    return-object p0
.end method

.method public final isPreInstalledApp(Landroid/content/Context;)Z
    .locals 2

    const/4 v0, 0x0

    .line 1
    :try_start_0
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1, v0}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object p1

    .line 2
    iget p1, p1, Landroid/content/pm/ApplicationInfo;->flags:I
    :try_end_0
    .catch Landroid/content/pm/PackageManager$NameNotFoundException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v1, 0x1

    and-int/2addr p1, v1

    if-eqz p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    :goto_0
    if-eq p1, v1, :cond_1

    return v1

    .line 3
    :cond_1
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x65

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    goto :goto_1

    :catch_0
    move-exception p1

    const-string v1, "Could not check if app is pre installed"

    .line 4
    invoke-static {v1, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    :goto_1
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x53

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return v0
.end method

.method public final isStopped()Z
    .locals 6
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x7d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const/4 v3, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v0}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v0

    invoke-virtual {v0}, Lcom/appsflyer/internal/cd;->AFInAppEventParameterName()Z

    move-result v0

    :try_start_0
    array-length v4, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    throw v0

    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v0}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v0

    invoke-virtual {v0}, Lcom/appsflyer/internal/cd;->AFInAppEventParameterName()Z

    move-result v0

    :goto_1
    sget v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v4, v4, 0x41

    rem-int/lit16 v5, v4, 0x80

    sput v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v4, v4, 0x2

    if-nez v4, :cond_2

    const/4 v1, 0x0

    :cond_2
    if-eqz v1, :cond_3

    return v0

    :cond_3
    :try_start_1
    array-length v1, v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return v0

    :catchall_1
    move-exception v0

    throw v0
.end method

.method public final logEvent(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x23

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x0

    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/appsflyer/internal/ab;->logEvent(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Lcom/appsflyer/attribution/AppsFlyerRequestListener;)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x55

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/16 p2, 0x5d

    if-eqz p1, :cond_0

    const/16 p1, 0x5d

    goto :goto_0

    :cond_0
    const/16 p1, 0x63

    :goto_0
    if-eq p1, p2, :cond_1

    return-void

    :cond_1
    const/16 p1, 0x47

    :try_start_0
    div-int/lit8 p1, p1, 0x0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final logEvent(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;Lcom/appsflyer/attribution/AppsFlyerRequestListener;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/appsflyer/attribution/AppsFlyerRequestListener;",
            ")V"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p3, :cond_0

    move-object v1, v0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1, p3}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 3
    :goto_0
    iget-object p3, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    if-eqz p1, :cond_1

    .line 4
    iget-object p3, p3, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p1, :cond_1

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iput-object v2, p3, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 6
    :cond_1
    new-instance p3, Lcom/appsflyer/internal/cv;

    invoke-direct {p3}, Lcom/appsflyer/internal/cv;-><init>()V

    if-eqz p1, :cond_2

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    check-cast v2, Landroid/app/Application;

    iput-object v2, p3, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 8
    :cond_2
    iput-object p2, p3, Lcom/appsflyer/internal/h;->afInfoLog:Ljava/lang/String;

    .line 9
    iput-object p4, p3, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    if-eqz v1, :cond_4

    const-string p4, "af_touch_obj"

    .line 10
    invoke-interface {v1, p4}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_4

    .line 11
    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    .line 12
    invoke-interface {v1, p4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v3

    .line 13
    instance-of v4, v3, Landroid/view/MotionEvent;

    if-eqz v4, :cond_3

    .line 14
    check-cast v3, Landroid/view/MotionEvent;

    .line 15
    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    .line 16
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getX()F

    move-result v5

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    const-string v6, "x"

    invoke-interface {v4, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 17
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getY()F

    move-result v5

    invoke-static {v5}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v5

    const-string v6, "y"

    invoke-interface {v4, v6, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, "loc"

    .line 18
    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 19
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getPressure()F

    move-result v4

    invoke-static {v4}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v4

    const-string v5, "pf"

    invoke-interface {v2, v5, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    invoke-virtual {v3}, Landroid/view/MotionEvent;->getTouchMajor()F

    move-result v3

    const/high16 v4, 0x40000000    # 2.0f

    div-float/2addr v3, v4

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    const-string v4, "rad"

    invoke-interface {v2, v4, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_3
    const-string v3, "error"

    const-string v4, "Parsing failed due to invalid input in \'af_touch_obj\'."

    .line 21
    invoke-interface {v2, v3, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 22
    invoke-static {v4}, Lcom/appsflyer/AFLogger;->AFInAppEventParameterName(Ljava/lang/String;)V

    :goto_1
    const-string v3, "tch_data"

    .line 23
    invoke-static {v3, v2}, Ljava/util/Collections;->singletonMap(Ljava/lang/Object;Ljava/lang/Object;)Ljava/util/Map;

    move-result-object v2

    .line 24
    invoke-interface {v1, p4}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    invoke-virtual {p3, v2}, Lcom/appsflyer/internal/h;->AFInAppEventType(Ljava/util/Map;)Lcom/appsflyer/internal/h;

    .line 26
    :cond_4
    iput-object v1, p3, Lcom/appsflyer/internal/h;->AFInAppEventParameterName:Ljava/util/Map;

    .line 27
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object p4

    invoke-interface {p4}, Lcom/appsflyer/internal/az;->afErrorLog()Lcom/appsflyer/internal/aj;

    move-result-object p4

    const/4 v1, 0x2

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    aput-object p2, v1, v2

    const/4 v2, 0x1

    .line 28
    new-instance v3, Lorg/json/JSONObject;

    iget-object v4, p3, Lcom/appsflyer/internal/h;->AFInAppEventParameterName:Ljava/util/Map;

    if-nez v4, :cond_5

    new-instance v4, Ljava/util/HashMap;

    invoke-direct {v4}, Ljava/util/HashMap;-><init>()V

    :cond_5
    invoke-direct {v3, v4}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    const-string v2, "logEvent"

    .line 29
    invoke-virtual {p4, v2, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    if-eqz p2, :cond_6

    .line 30
    invoke-static {p1}, Lcom/appsflyer/internal/u;->values(Landroid/content/Context;)Lcom/appsflyer/internal/u;

    move-result-object p2

    invoke-virtual {p2}, Lcom/appsflyer/internal/u;->AFKeystoreWrapper()V

    goto :goto_2

    .line 31
    :cond_6
    sget-object p2, Lcom/appsflyer/internal/cn;->values:Lcom/appsflyer/internal/cn;

    invoke-direct {p0, p1, p2}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Lcom/appsflyer/internal/cn;)V

    .line 32
    :goto_2
    instance-of p2, p1, Landroid/app/Activity;

    if-eqz p2, :cond_7

    move-object v0, p1

    check-cast v0, Landroid/app/Activity;

    :cond_7
    invoke-virtual {p0, p3, v0}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Lcom/appsflyer/internal/h;Landroid/app/Activity;)V

    return-void
.end method

.method public final logLocation(Landroid/content/Context;DD)V
    .locals 6

    .line 1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const/4 v1, 0x2

    new-array v2, v1, [Ljava/lang/String;

    invoke-static {p2, p3}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const/4 v3, 0x1

    invoke-static {p4, p5}, Ljava/lang/String;->valueOf(D)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v2, v3

    const-string v3, "logLocation"

    invoke-virtual {v0, v3, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 3
    invoke-static {p4, p5}, Ljava/lang/Double;->toString(D)Ljava/lang/String;

    move-result-object p4

    const-string p5, "af_long"

    invoke-interface {v0, p5, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    invoke-static {p2, p3}, Ljava/lang/Double;->toString(D)Ljava/lang/String;

    move-result-object p2

    const-string p3, "af_lat"

    invoke-interface {v0, p3, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p2, "af_location_coordinates"

    .line 5
    invoke-direct {p0, p1, p2, v0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x5f

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p1, v1

    const/16 p2, 0x1d

    if-nez p1, :cond_0

    const/16 p1, 0x1d

    goto :goto_0

    :cond_0
    const/16 p1, 0x4a

    :goto_0
    if-eq p1, p2, :cond_1

    return-void

    :cond_1
    const/16 p1, 0x5b

    :try_start_0
    div-int/2addr p1, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final logSession(Landroid/content/Context;)V
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x1d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "logSession"

    invoke-virtual {v0, v3, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    invoke-virtual {v0}, Lcom/appsflyer/internal/aj;->afRDLog()V

    .line 4
    sget-object v0, Lcom/appsflyer/internal/cn;->valueOf:Lcom/appsflyer/internal/cn;

    invoke-direct {p0, p1, v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Lcom/appsflyer/internal/cn;)V

    const/4 v0, 0x0

    .line 5
    invoke-direct {p0, p1, v0, v0}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;Ljava/lang/String;Ljava/util/Map;)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x1d

    rem-int/lit16 v2, p1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/4 v2, 0x1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    :goto_0
    if-eq v1, v2, :cond_1

    :try_start_0
    array-length p1, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_1
    return-void
.end method

.method public final onPause(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/appsflyer/internal/af;->AFInAppEventParameterName:Lcom/appsflyer/internal/af$a;

    const/16 v1, 0x1d

    if-eqz v0, :cond_0

    const/16 v0, 0x1d

    goto :goto_0

    :cond_0
    const/16 v0, 0x45

    :goto_0
    if-eq v0, v1, :cond_1

    goto :goto_1

    .line 2
    :cond_1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x61

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    sget-object v0, Lcom/appsflyer/internal/af;->AFInAppEventParameterName:Lcom/appsflyer/internal/af$a;

    invoke-interface {v0, p1}, Lcom/appsflyer/internal/af$a;->valueOf(Landroid/content/Context;)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x2b

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    :goto_1
    return-void
.end method

.method public final performOnAppAttribution(Landroid/content/Context;Ljava/net/URI;)V
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    const-string v0, "\""

    if-eqz p2, :cond_6

    .line 1
    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x67

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v2, 0x5a

    if-eqz v1, :cond_0

    const/16 v1, 0x5a

    goto :goto_0

    :cond_0
    const/4 v1, 0x6

    :goto_0
    if-eq v1, v2, :cond_1

    .line 2
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_2

    goto :goto_2

    .line 3
    :cond_1
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->isEmpty()Z

    move-result v1

    const/4 v2, 0x0

    :try_start_0
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_2

    goto :goto_2

    :cond_2
    if-nez p1, :cond_5

    .line 4
    new-instance p2, Ljava/lang/StringBuilder;

    const-string v1, "Context is \""

    invoke-direct {p2, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    .line 5
    sget-object p2, Lcom/appsflyer/deeplink/DeepLinkResult$Error;->NETWORK:Lcom/appsflyer/deeplink/DeepLinkResult$Error;

    invoke-static {p1, p2}, Lcom/appsflyer/internal/ao;->valueOf(Ljava/lang/String;Lcom/appsflyer/deeplink/DeepLinkResult$Error;)V

    .line 6
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x35

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/4 p2, 0x0

    if-eqz p1, :cond_3

    const/4 p1, 0x0

    goto :goto_1

    :cond_3
    const/4 p1, 0x1

    :goto_1
    if-eqz p1, :cond_4

    return-void

    :cond_4
    const/16 p1, 0x4d

    :try_start_1
    div-int/2addr p1, p2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_5
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    move-result-object v0

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 7
    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p2

    .line 8
    invoke-virtual {v0, p1, v1, p2}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName(Landroid/content/Context;Ljava/util/Map;Landroid/net/Uri;)V

    return-void

    :catchall_1
    move-exception p1

    throw p1

    .line 9
    :cond_6
    :goto_2
    new-instance p1, Ljava/lang/StringBuilder;

    const-string v1, "Link is \""

    invoke-direct {p1, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    .line 10
    sget-object p2, Lcom/appsflyer/deeplink/DeepLinkResult$Error;->NETWORK:Lcom/appsflyer/deeplink/DeepLinkResult$Error;

    invoke-static {p1, p2}, Lcom/appsflyer/internal/ao;->valueOf(Ljava/lang/String;Lcom/appsflyer/deeplink/DeepLinkResult$Error;)V

    return-void
.end method

.method public final performOnDeepLinking(Landroid/content/Intent;Landroid/content/Context;)V
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0xb

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x37

    if-eqz v0, :cond_0

    const/16 v0, 0x59

    goto :goto_0

    :cond_0
    const/16 v0, 0x37

    :goto_0
    if-eq v0, v1, :cond_1

    const/4 v0, 0x0

    .line 2
    :try_start_0
    array-length v0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p1, :cond_3

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 3
    throw p1

    :cond_1
    const/16 v0, 0x47

    if-nez p1, :cond_2

    const/16 v1, 0x44

    goto :goto_1

    :cond_2
    const/16 v1, 0x47

    :goto_1
    if-eq v1, v0, :cond_3

    .line 4
    :goto_2
    sget-object p1, Lcom/appsflyer/deeplink/DeepLinkResult$Error;->DEVELOPER_ERROR:Lcom/appsflyer/deeplink/DeepLinkResult$Error;

    const-string p2, "performOnDeepLinking was called with null intent"

    invoke-static {p2, p1}, Lcom/appsflyer/internal/ao;->valueOf(Ljava/lang/String;Lcom/appsflyer/deeplink/DeepLinkResult$Error;)V

    .line 5
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x5b

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void

    :cond_3
    if-nez p2, :cond_4

    .line 6
    sget-object p1, Lcom/appsflyer/deeplink/DeepLinkResult$Error;->DEVELOPER_ERROR:Lcom/appsflyer/deeplink/DeepLinkResult$Error;

    const-string p2, "performOnDeepLinking was called with null context"

    invoke-static {p2, p1}, Lcom/appsflyer/internal/ao;->valueOf(Ljava/lang/String;Lcom/appsflyer/deeplink/DeepLinkResult$Error;)V

    return-void

    .line 7
    :cond_4
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p2

    .line 8
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/4 v1, 0x1

    if-eqz p2, :cond_5

    const/4 v2, 0x1

    goto :goto_3

    :cond_5
    const/4 v2, 0x0

    :goto_3
    if-eq v2, v1, :cond_6

    goto :goto_4

    .line 9
    :cond_6
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p2, :cond_7

    .line 10
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 11
    :cond_7
    :goto_4
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v0

    invoke-interface {v0}, Lcom/appsflyer/internal/az;->afInfoLog()Lcom/appsflyer/internal/cm;

    .line 12
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->stop:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/appsflyer/internal/ab$3;

    invoke-direct {v1, p0, p2, p1}, Lcom/appsflyer/internal/ab$3;-><init>(Lcom/appsflyer/internal/ab;Landroid/content/Context;Landroid/content/Intent;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final registerConversionListener(Landroid/content/Context;Lcom/appsflyer/AppsFlyerConversionListener;)V
    .locals 2

    .line 1
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x27

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const/4 v0, 0x0

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    const-string v1, "registerConversionListener"

    if-eqz p1, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object p1

    new-array v0, v0, [Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object p1

    new-array v0, v0, [Ljava/lang/String;

    invoke-virtual {p1, v1, v0}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    :goto_1
    invoke-static {p2}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Lcom/appsflyer/AppsFlyerConversionListener;)V

    return-void
.end method

.method public final registerValidatorListener(Landroid/content/Context;Lcom/appsflyer/AppsFlyerInAppPurchaseValidatorListener;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object p1

    const/4 v0, 0x0

    new-array v1, v0, [Ljava/lang/String;

    const-string v2, "registerValidatorListener"

    invoke-virtual {p1, v2, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    const-string p1, "registerValidatorListener called"

    .line 2
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const/4 p1, 0x1

    if-nez p2, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_3

    .line 3
    sget p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p2, p2, 0x73

    rem-int/lit16 v1, p2, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p2, p2, 0x2

    const-string p2, "registerValidatorListener null listener"

    .line 4
    invoke-static {p2}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 5
    sget p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p2, p2, 0x77

    rem-int/lit16 v1, p2, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p2, p2, 0x2

    if-eqz p2, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    :goto_1
    if-eq v0, p1, :cond_2

    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_2
    return-void

    :cond_3
    sput-object p2, Lcom/appsflyer/internal/ab;->values:Lcom/appsflyer/AppsFlyerInAppPurchaseValidatorListener;

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x29

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final sendAdRevenue(Landroid/content/Context;Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x5b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz p1, :cond_0

    const/4 v3, 0x1

    goto :goto_0

    :cond_0
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_5

    .line 3
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p1, :cond_1

    const/4 v3, 0x1

    goto :goto_1

    :cond_1
    const/4 v3, 0x0

    :goto_1
    if-eq v3, v2, :cond_2

    goto :goto_3

    .line 4
    :cond_2
    sget v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v3, v3, 0x59

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v3, v3, 0x2

    if-nez v3, :cond_3

    goto :goto_2

    :cond_3
    const/4 v1, 0x1

    :goto_2
    if-eqz v1, :cond_4

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    const/4 v0, 0x0

    :try_start_0
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception p1

    .line 6
    throw p1

    :cond_5
    :goto_3
    new-instance v0, Lcom/appsflyer/internal/cq;

    invoke-direct {v0}, Lcom/appsflyer/internal/cq;-><init>()V

    if-eqz p1, :cond_6

    .line 7
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    check-cast p1, Landroid/app/Application;

    iput-object p1, v0, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    .line 8
    :cond_6
    iput-object p2, v0, Lcom/appsflyer/internal/h;->AFInAppEventParameterName:Ljava/util/Map;

    .line 9
    invoke-direct {p0, v0}, Lcom/appsflyer/internal/ab;->valueOf(Lcom/appsflyer/internal/h;)V

    return-void
.end method

.method public final sendPurchaseData(Landroid/content/Context;Ljava/util/Map;Lcom/appsflyer/PurchaseHandler$PurchaseValidationCallback;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/appsflyer/PurchaseHandler$PurchaseValidationCallback;",
            ")V"
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x10

    if-nez v0, :cond_0

    const/16 v0, 0x20

    goto :goto_0

    :cond_0
    const/16 v0, 0x10

    :goto_0
    if-eq v0, v1, :cond_1

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const/16 v1, 0x1a

    .line 3
    :try_start_0
    div-int/lit8 v1, v1, 0x0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_4

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 4
    throw p1

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    const/16 v1, 0x33

    if-eqz p1, :cond_2

    const/16 v2, 0x18

    goto :goto_1

    :cond_2
    const/16 v2, 0x33

    :goto_1
    if-eq v2, v1, :cond_4

    .line 6
    :goto_2
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0xd

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    .line 7
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    const/16 v1, 0xc

    if-eqz p1, :cond_3

    const/16 v2, 0x22

    goto :goto_3

    :cond_3
    const/16 v2, 0xc

    :goto_3
    if-eq v2, v1, :cond_4

    .line 8
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 9
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x21

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    .line 10
    :cond_4
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object p1

    invoke-interface {p1}, Lcom/appsflyer/internal/az;->valueOf()Lcom/appsflyer/PurchaseHandler;

    move-result-object p1

    .line 11
    new-instance v0, Lcom/appsflyer/PurchaseHandler$1;

    invoke-direct {v0}, Lcom/appsflyer/PurchaseHandler$1;-><init>()V

    .line 12
    iget-object v1, p1, Lcom/appsflyer/PurchaseHandler;->AFKeystoreWrapper:Lcom/appsflyer/internal/au;

    invoke-static {p2, v0, v1}, Lcom/appsflyer/internal/ai;->AFInAppEventParameterName(Ljava/util/Map;Ljava/util/List;Lcom/appsflyer/internal/au;)Z

    move-result v0

    if-nez v0, :cond_5

    .line 13
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Invalid Request Data"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    invoke-interface {p3, p1}, Lcom/appsflyer/PurchaseHandler$PurchaseValidationCallback;->onFailure(Ljava/lang/Throwable;)V

    return-void

    .line 14
    :cond_5
    iget-object p1, p1, Lcom/appsflyer/PurchaseHandler;->AFInAppEventType:Lcom/appsflyer/internal/ba;

    .line 15
    invoke-virtual {p1, p2}, Lcom/appsflyer/internal/ba;->values(Ljava/util/Map;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    new-instance p2, Lcom/appsflyer/PurchaseHandler$5;

    invoke-direct {p2, p3}, Lcom/appsflyer/PurchaseHandler$5;-><init>(Lcom/appsflyer/PurchaseHandler$PurchaseValidationCallback;)V

    .line 16
    iget-object p3, p1, Lcom/appsflyer/internal/bb;->AFInAppEventParameterName:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v0, 0x1

    invoke-virtual {p3, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result p3

    if-nez p3, :cond_6

    .line 17
    iget-object p3, p1, Lcom/appsflyer/internal/bb;->valueOf:Ljava/util/concurrent/ExecutorService;

    new-instance v0, Lcom/appsflyer/internal/bb$2;

    invoke-direct {v0, p1, p2}, Lcom/appsflyer/internal/bb$2;-><init>(Lcom/appsflyer/internal/bb;Lcom/appsflyer/internal/bf;)V

    invoke-interface {p3, v0}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    return-void

    .line 18
    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Http call is already executed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final sendPushNotificationData(Landroid/app/Activity;)V
    .locals 16

    move-object/from16 v1, p0

    const-string v0, "pid"

    .line 1
    sget v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v2, v2, 0x53

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/4 v3, 0x2

    rem-int/2addr v2, v3

    const/4 v2, 0x1

    const/4 v4, 0x0

    const-string v5, "sendPushNotificationData"

    if-eqz p1, :cond_0

    .line 2
    invoke-virtual/range {p1 .. p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v6

    if-eqz v6, :cond_0

    .line 3
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v6

    new-array v7, v3, [Ljava/lang/String;

    invoke-virtual/range {p1 .. p1}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    move-result-object v8

    aput-object v8, v7, v4

    new-instance v8, Ljava/lang/StringBuilder;

    const-string v9, "activity_intent_"

    invoke-direct {v8, v9}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual/range {p1 .. p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v8, v9}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v8}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v8

    aput-object v8, v7, v2

    invoke-virtual {v6, v5, v7}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    if-eqz p1, :cond_1

    .line 4
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v6

    new-array v7, v3, [Ljava/lang/String;

    invoke-virtual/range {p1 .. p1}, Landroid/app/Activity;->getLocalClassName()Ljava/lang/String;

    move-result-object v8

    aput-object v8, v7, v4

    const-string v8, "activity_intent_null"

    aput-object v8, v7, v2

    invoke-virtual {v6, v5, v7}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 5
    sget v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v5, v5, 0x69

    rem-int/lit16 v6, v5, 0x80

    sput v6, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v5, v3

    goto :goto_0

    .line 6
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v6

    const-string v7, "activity_null"

    filled-new-array {v7}, [Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v5, v7}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 7
    :goto_0
    invoke-static/range {p1 .. p1}, Lcom/appsflyer/internal/ab;->values(Landroid/app/Activity;)Ljava/lang/String;

    move-result-object v5

    iput-object v5, v1, Lcom/appsflyer/internal/ab;->onConversionDataFail:Ljava/lang/String;

    if-eqz v5, :cond_c

    .line 8
    sget v5, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v5, v5, 0x5b

    rem-int/lit16 v6, v5, 0x80

    sput v6, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v5, v3

    .line 9
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    .line 10
    iget-object v7, v1, Lcom/appsflyer/internal/ab;->onConversionDataSuccess:Ljava/util/Map;

    const-string v8, ")"

    if-nez v7, :cond_2

    const-string v0, "pushes: initializing pushes history.."

    .line 11
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 12
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    iput-object v0, v1, Lcom/appsflyer/internal/ab;->onConversionDataSuccess:Ljava/util/Map;

    .line 13
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x3f

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v0, v3

    move-wide v11, v5

    goto/16 :goto_8

    .line 14
    :cond_2
    :try_start_0
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v7

    const-string v9, "pushPayloadMaxAging"

    const-wide/32 v10, 0x1b7740

    invoke-virtual {v7, v9, v10, v11}, Lcom/appsflyer/AppsFlyerProperties;->getLong(Ljava/lang/String;J)J

    move-result-wide v9

    .line 15
    iget-object v7, v1, Lcom/appsflyer/internal/ab;->onConversionDataSuccess:Ljava/util/Map;

    invoke-interface {v7}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v7

    invoke-interface {v7}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v7
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    move-wide v11, v5

    :goto_1
    :try_start_1
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v13

    if-eqz v13, :cond_a

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Ljava/lang/Long;

    .line 16
    new-instance v14, Lorg/json/JSONObject;

    iget-object v15, v1, Lcom/appsflyer/internal/ab;->onConversionDataFail:Ljava/lang/String;

    invoke-direct {v14, v15}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 17
    new-instance v15, Lorg/json/JSONObject;

    iget-object v2, v1, Lcom/appsflyer/internal/ab;->onConversionDataSuccess:Ljava/util/Map;

    invoke-interface {v2, v13}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-direct {v15, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 18
    invoke-virtual {v14, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v15, v0}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v4

    invoke-virtual {v2, v4}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const/16 v4, 0x19

    if-eqz v2, :cond_3

    const/16 v2, 0x17

    goto :goto_2

    :cond_3
    const/16 v2, 0x19

    :goto_2
    if-eq v2, v4, :cond_6

    .line 19
    sget v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v2, v2, 0x4f

    rem-int/lit16 v4, v2, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v2, v3

    const/16 v4, 0x22

    if-nez v2, :cond_4

    const/16 v2, 0x22

    goto :goto_3

    :cond_4
    const/16 v2, 0x4e

    :goto_3
    const-string v3, "c"

    if-eq v2, v4, :cond_5

    .line 20
    :try_start_2
    invoke-virtual {v14, v3}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v15, v3}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_6

    goto :goto_4

    :cond_5
    invoke-virtual {v14, v3}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v15, v3}, Lorg/json/JSONObject;->opt(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    const/4 v3, 0x0

    invoke-super {v3}, Ljava/lang/Object;->hashCode()I

    if-eqz v2, :cond_6

    .line 21
    :goto_4
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "PushNotificationMeasurement: A previous payload with same PID and campaign was already acknowledged! (old: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v15}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", new: "

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v14}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 22
    iput-object v0, v1, Lcom/appsflyer/internal/ab;->onConversionDataFail:Ljava/lang/String;

    return-void

    .line 23
    :cond_6
    invoke-virtual {v13}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    sub-long v2, v5, v2

    cmp-long v4, v2, v9

    if-lez v4, :cond_7

    .line 24
    iget-object v2, v1, Lcom/appsflyer/internal/ab;->onConversionDataSuccess:Ljava/util/Map;

    invoke-interface {v2, v13}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    :cond_7
    invoke-virtual {v13}, Ljava/lang/Number;->longValue()J

    move-result-wide v2

    cmp-long v4, v2, v11

    if-gtz v4, :cond_8

    const/4 v2, 0x0

    goto :goto_5

    :cond_8
    const/4 v2, 0x1

    :goto_5
    if-eqz v2, :cond_9

    goto :goto_6

    .line 26
    :cond_9
    invoke-virtual {v13}, Ljava/lang/Number;->longValue()J

    move-result-wide v11
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_6
    const/4 v2, 0x1

    const/4 v3, 0x2

    const/4 v4, 0x0

    goto/16 :goto_1

    :catchall_0
    move-exception v0

    goto :goto_7

    :catchall_1
    move-exception v0

    move-wide v11, v5

    .line 27
    :goto_7
    new-instance v2, Ljava/lang/StringBuilder;

    const-string v3, "Error while handling push notification measurement: "

    invoke-direct {v2, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 28
    :cond_a
    :goto_8
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v2, "pushPayloadHistorySize"

    const/4 v3, 0x2

    invoke-virtual {v0, v2, v3}, Lcom/appsflyer/AppsFlyerProperties;->getInt(Ljava/lang/String;I)I

    move-result v0

    .line 29
    iget-object v2, v1, Lcom/appsflyer/internal/ab;->onConversionDataSuccess:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->size()I

    move-result v2

    if-ne v2, v0, :cond_b

    .line 30
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "pushes: removing oldest overflowing push (oldest push:"

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v11, v12}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 31
    iget-object v0, v1, Lcom/appsflyer/internal/ab;->onConversionDataSuccess:Ljava/util/Map;

    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-interface {v0, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    :cond_b
    iget-object v0, v1, Lcom/appsflyer/internal/ab;->onConversionDataSuccess:Ljava/util/Map;

    invoke-static {v5, v6}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    iget-object v3, v1, Lcom/appsflyer/internal/ab;->onConversionDataFail:Ljava/lang/String;

    invoke-interface {v0, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    invoke-virtual/range {p0 .. p1}, Lcom/appsflyer/internal/ab;->start(Landroid/content/Context;)V

    :cond_c
    return-void
.end method

.method public final setAdditionalData(Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x67

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v1

    new-array v2, v0, [Ljava/lang/String;

    const/4 v3, 0x0

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    aput-object v4, v2, v3

    const-string v3, "setAdditionalData"

    invoke-virtual {v1, v3, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 4
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object p1

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Lcom/appsflyer/AppsFlyerProperties;->setCustomData(Ljava/lang/String;)V

    :cond_0
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/2addr p1, v0

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final setAndroidIdData(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x55

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x5f

    if-nez v0, :cond_0

    const/16 v0, 0xb

    goto :goto_0

    :cond_0
    const/16 v0, 0x5f

    :goto_0
    const/4 v2, 0x0

    const/4 v3, 0x1

    const-string v4, "setAndroidIdData"

    if-eq v0, v1, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v1, v3, [Ljava/lang/String;

    aput-object p1, v1, v2

    invoke-virtual {v0, v4, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    :goto_1
    iput-object p1, p0, Lcom/appsflyer/internal/ab;->afDebugLog:Ljava/lang/String;

    goto :goto_2

    .line 4
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v1, v3, [Ljava/lang/String;

    aput-object p1, v1, v2

    invoke-virtual {v0, v4, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    :goto_2
    return-void
.end method

.method public final setAppId(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x71

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const-string v4, "setAppId"

    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    const-string v0, "appid"

    .line 3
    invoke-static {v0, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x39

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v3, 0x1

    :goto_0
    if-eq v3, v1, :cond_1

    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_1
    return-void
.end method

.method public final setAppInviteOneLink(Ljava/lang/String;)V
    .locals 7

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const-string v1, "oneLinkSlug"

    const-string v2, "setAppInviteOneLink = "

    const-string v3, "setAppInviteOneLink"

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v0, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v6, v5, [Ljava/lang/String;

    aput-object p1, v6, v5

    invoke-virtual {v0, v3, v6}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    if-eqz p1, :cond_0

    const/4 v4, 0x1

    :cond_0
    if-eqz v4, :cond_3

    goto :goto_1

    .line 4
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v6, v5, [Ljava/lang/String;

    aput-object p1, v6, v4

    invoke-virtual {v0, v3, v6}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 5
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    if-eqz p1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v4, 0x1

    :goto_0
    if-eq v4, v5, :cond_3

    .line 6
    :goto_1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    .line 7
    :cond_3
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v2, "onelinkDomain"

    invoke-virtual {v0, v2}, Lcom/appsflyer/AppsFlyerProperties;->remove(Ljava/lang/String;)V

    .line 8
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v2, "onelinkVersion"

    invoke-virtual {v0, v2}, Lcom/appsflyer/AppsFlyerProperties;->remove(Ljava/lang/String;)V

    .line 9
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v2, "onelinkScheme"

    invoke-virtual {v0, v2}, Lcom/appsflyer/AppsFlyerProperties;->remove(Ljava/lang/String;)V

    .line 10
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x1d

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 11
    :cond_4
    invoke-static {v1, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public final setCollectAndroidID(Z)V
    .locals 7

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x4b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v3, "collectAndroidIdForceByUser"

    const-string v4, "collectAndroidId"

    const-string v5, "setCollectAndroidID"

    if-eq v0, v2, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v2, v2, [Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v2, v1

    invoke-virtual {v0, v5, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {p1}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    .line 5
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v2, v2, [Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v2, v1

    invoke-virtual {v0, v5, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    :goto_2
    return-void
.end method

.method public final setCollectIMEI(Z)V
    .locals 7

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x5f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v3, "collectIMEIForceByUser"

    const-string v4, "collectIMEI"

    const-string v5, "setCollectIMEI"

    if-eq v0, v2, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v2, v2, [Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v2, v1

    invoke-virtual {v0, v5, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object v0

    invoke-static {v4, v0}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {p1}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    .line 5
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v1, v1, [Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v1, v2

    invoke-virtual {v0, v5, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    .line 6
    :goto_2
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x5b

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final setCollectOaid(Z)V
    .locals 7
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x71

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v3, "collectOAID"

    const-string v4, "setCollectOaid"

    if-eqz v0, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v5, v2, [Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v5, v2

    invoke-virtual {v0, v4, v5}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v5, v2, [Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v6

    aput-object v6, v5, v1

    invoke-virtual {v0, v4, v5}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    :goto_1
    invoke-static {p1}, Ljava/lang/Boolean;->toString(Z)Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x55

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x1

    :goto_2
    if-eqz v1, :cond_3

    return-void

    :cond_3
    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final setCurrencyCode(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x4b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const-string v4, "setCurrencyCode"

    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v2, "currencyCode"

    invoke-virtual {v0, v2, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Ljava/lang/String;)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x7d

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eq p1, v1, :cond_1

    return-void

    :cond_1
    const/16 p1, 0x21

    :try_start_0
    div-int/2addr p1, v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final setCustomerIdAndLogSession(Ljava/lang/String;Landroid/content/Context;)V
    .locals 8

    if-eqz p2, :cond_6

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x21

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->valueOf()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->valueOf()Z

    move-result v0

    const/4 v2, 0x0

    :try_start_0
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_5

    .line 3
    :goto_1
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->setCustomerUserId(Ljava/lang/String;)V

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "CustomerUserId set: "

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " - Initializing AppsFlyer Tacking"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;Z)V

    .line 5
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/appsflyer/AppsFlyerProperties;->getReferrer(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    .line 6
    sget-object v0, Lcom/appsflyer/internal/cn;->AFKeystoreWrapper:Lcom/appsflyer/internal/cn;

    invoke-direct {p0, p2, v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Lcom/appsflyer/internal/cn;)V

    .line 7
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    .line 8
    invoke-virtual {v0}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v0

    .line 9
    iget-object v3, v0, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-nez p1, :cond_2

    const-string p1, ""

    :cond_2
    move-object v6, p1

    .line 10
    instance-of p1, p2, Landroid/app/Activity;

    const/16 v0, 0x59

    if-eqz p1, :cond_3

    const/16 p1, 0x59

    goto :goto_2

    :cond_3
    const/16 p1, 0x24

    :goto_2
    if-eq p1, v0, :cond_4

    goto :goto_3

    .line 11
    :cond_4
    move-object p1, p2

    check-cast p1, Landroid/app/Activity;

    invoke-virtual {p1}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    :goto_3
    const/4 v7, 0x0

    move-object v1, p0

    move-object v2, p2

    .line 12
    invoke-direct/range {v1 .. v7}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 13
    :cond_5
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->setCustomerUserId(Ljava/lang/String;)V

    .line 14
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "waitForCustomerUserId is false; setting CustomerUserID: "

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;Z)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x3d

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    goto :goto_4

    :catchall_0
    move-exception p1

    throw p1

    .line 15
    :cond_6
    :goto_4
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x5

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final setCustomerUserId(Ljava/lang/String;)V
    .locals 8

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x1f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v3, "waitForCustomerId"

    const-string v4, "AppUserId"

    const-string v5, "setCustomerUserId = "

    const-string v6, "setCustomerUserId"

    if-eq v0, v2, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v7, v2, [Ljava/lang/String;

    aput-object p1, v7, v1

    invoke-virtual {v0, v6, v7}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 4
    invoke-static {v4, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    invoke-static {v3, v2}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Z)V

    goto :goto_1

    .line 6
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v2, v2, [Ljava/lang/String;

    aput-object p1, v2, v1

    invoke-virtual {v0, v6, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 7
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v5, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 8
    invoke-static {v4, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-static {v3, v1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Z)V

    :goto_1
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x6b

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final setDebugLog(Z)V
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x19

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v0, 0xc

    if-eqz p1, :cond_0

    const/16 p1, 0x25

    goto :goto_0

    :cond_0
    const/16 p1, 0xc

    :goto_0
    if-eq p1, v0, :cond_3

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x29

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/4 v0, 0x1

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    const/4 p1, 0x1

    :goto_1
    if-eq p1, v0, :cond_2

    sget-object p1, Lcom/appsflyer/AFLogger$LogLevel;->DEBUG:Lcom/appsflyer/AFLogger$LogLevel;

    const/4 v0, 0x0

    :try_start_0
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_2

    :catchall_0
    move-exception p1

    throw p1

    :cond_2
    sget-object p1, Lcom/appsflyer/AFLogger$LogLevel;->DEBUG:Lcom/appsflyer/AFLogger$LogLevel;

    goto :goto_2

    :cond_3
    sget-object p1, Lcom/appsflyer/AFLogger$LogLevel;->NONE:Lcom/appsflyer/AFLogger$LogLevel;

    :goto_2
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->setLogLevel(Lcom/appsflyer/AFLogger$LogLevel;)V

    return-void
.end method

.method public final setDisableAdvertisingIdentifiers(Z)V
    .locals 3

    .line 1
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v0

    const-string v1, "setDisableAdvertisingIdentifiers: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const/4 p1, 0x1

    :goto_0
    if-eq p1, v1, :cond_2

    .line 2
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x65

    rem-int/lit16 v2, p1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    goto :goto_1

    :cond_2
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x67

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    .line 3
    :goto_1
    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    sput-object p1, Lcom/appsflyer/internal/aa;->values:Ljava/lang/Boolean;

    .line 4
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object p1

    const-string v0, "advertiserIdEnabled"

    invoke-virtual {p1, v0}, Lcom/appsflyer/AppsFlyerProperties;->remove(Ljava/lang/String;)V

    .line 5
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object p1

    const-string v0, "advertiserId"

    invoke-virtual {p1, v0}, Lcom/appsflyer/AppsFlyerProperties;->remove(Ljava/lang/String;)V

    return-void
.end method

.method public final setExtension(Ljava/lang/String;)V
    .locals 6

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x55

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    const-string v3, "sdkExtension"

    const-string v4, "setExtension"

    if-eqz v0, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v5, v2, [Ljava/lang/String;

    aput-object p1, v5, v2

    invoke-virtual {v0, v4, v5}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v2, v2, [Ljava/lang/String;

    aput-object p1, v2, v1

    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    :goto_1
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0, v3, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Ljava/lang/String;)V

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x3f

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const/16 v0, 0x14

    if-nez p1, :cond_2

    const/16 p1, 0x54

    goto :goto_2

    :cond_2
    const/16 p1, 0x14

    :goto_2
    if-eq p1, v0, :cond_3

    const/16 p1, 0x16

    :try_start_0
    div-int/2addr p1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_3
    return-void
.end method

.method public final setHost(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x0

    const/4 v1, 0x1

    if-eqz p1, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    const/4 v2, 0x1

    :goto_0
    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    const-string v2, "custom_host_prefix"

    .line 1
    invoke-static {v2, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    if-eqz p2, :cond_3

    .line 2
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x17

    rem-int/lit16 v2, p1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    .line 3
    invoke-virtual {p2}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_2

    goto :goto_2

    :cond_2
    const/4 v0, 0x1

    :goto_2
    if-eq v0, v1, :cond_3

    .line 4
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x65

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const-string p1, "custom_host"

    .line 5
    invoke-static {p1, p2}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_3
    const-string p1, "hostName cannot be null or empty"

    .line 6
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    return-void
.end method

.method public final setImeiData(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x11

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const-string v4, "setImeiData"

    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    iput-object p1, p0, Lcom/appsflyer/internal/ab;->afRDLog:Ljava/lang/String;

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x7d

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_0

    const/4 v1, 0x0

    :cond_0
    if-eqz v1, :cond_1

    return-void

    :cond_1
    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final setIsUpdate(Z)V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x5d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    aput-object v3, v2, v4

    const-string v3, "setIsUpdate"

    invoke-virtual {v0, v3, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v2, "IS_UPDATE"

    invoke-virtual {v0, v2, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Z)V

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x11

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_0

    const/4 v1, 0x0

    :cond_0
    if-eqz v1, :cond_1

    return-void

    :cond_1
    const/16 p1, 0x5e

    :try_start_0
    div-int/2addr p1, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final setLogLevel(Lcom/appsflyer/AFLogger$LogLevel;)V
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x51

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-virtual {p1}, Lcom/appsflyer/AFLogger$LogLevel;->getLevel()I

    move-result v0

    sget-object v1, Lcom/appsflyer/AFLogger$LogLevel;->NONE:Lcom/appsflyer/AFLogger$LogLevel;

    invoke-virtual {v1}, Lcom/appsflyer/AFLogger$LogLevel;->getLevel()I

    move-result v1

    const/16 v2, 0x24

    if-le v0, v1, :cond_0

    const/16 v0, 0x56

    goto :goto_0

    :cond_0
    const/16 v0, 0x24

    :goto_0
    const/4 v1, 0x1

    const/4 v3, 0x0

    if-eq v0, v2, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    .line 3
    :cond_1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x7b

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x0

    .line 4
    :goto_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v2

    new-array v1, v1, [Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v1, v3

    const-string v0, "log"

    invoke-virtual {v2, v0, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 5
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    .line 6
    invoke-virtual {p1}, Lcom/appsflyer/AFLogger$LogLevel;->getLevel()I

    move-result p1

    const-string v1, "logLevel"

    invoke-virtual {v0, v1, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;I)V

    return-void
.end method

.method public final setMinTimeBetweenSessions(I)V
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x37

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    int-to-long v1, p1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    iput-wide v0, p0, Lcom/appsflyer/internal/ab;->onAppOpenAttributionNative:J

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x1f

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/16 v0, 0x42

    if-eqz p1, :cond_0

    const/16 p1, 0x42

    goto :goto_0

    :cond_0
    const/16 p1, 0x4d

    :goto_0
    if-eq p1, v0, :cond_1

    return-void

    :cond_1
    const/16 p1, 0x12

    :try_start_0
    div-int/lit8 p1, p1, 0x0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final setOaidData(Ljava/lang/String;)V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v2, v1, [Ljava/lang/String;

    const/4 v3, 0x0

    aput-object p1, v2, v3

    const-string v4, "setOaidData"

    invoke-virtual {v0, v4, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    sput-object p1, Lcom/appsflyer/internal/aa;->AFInAppEventParameterName:Ljava/lang/String;

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x3d

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_0

    const/4 v3, 0x1

    :cond_0
    if-eq v3, v1, :cond_1

    return-void

    :cond_1
    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final varargs setOneLinkCustomDomain([Ljava/lang/String;)V
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x59

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    .line 2
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const-string v1, "setOneLinkCustomDomain %s"

    invoke-static {v1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 3
    sput-object p1, Lcom/appsflyer/internal/i;->valueOf:[Ljava/lang/String;

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x1f

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final setOutOfStore(Ljava/lang/String;)V
    .locals 3

    const/4 v0, 0x1

    if-eqz p1, :cond_0

    const/4 v1, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eq v1, v0, :cond_1

    const-string p1, "Cannot set setOutOfStore with null"

    .line 1
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->AFInAppEventParameterName(Ljava/lang/String;)V

    return-void

    :cond_1
    sget v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v1, v1, 0x6d

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v1, v1, 0x2

    .line 2
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p1

    .line 3
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v1

    const-string v2, "api_store_value"

    invoke-virtual {v1, v2, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "Store API set with value: "

    invoke-virtual {v1, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1, v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;Z)V

    .line 5
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x5

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const/16 v0, 0x26

    if-nez p1, :cond_2

    const/16 p1, 0x16

    goto :goto_1

    :cond_2
    const/16 p1, 0x26

    :goto_1
    if-eq p1, v0, :cond_3

    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_3
    return-void
.end method

.method public final setPartnerData(Ljava/lang/String;Ljava/util/Map;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->onValidateInApp:Lcom/appsflyer/internal/ax;

    if-nez v0, :cond_0

    new-instance v0, Lcom/appsflyer/internal/ax;

    invoke-direct {v0}, Lcom/appsflyer/internal/ax;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/ab;->onValidateInApp:Lcom/appsflyer/internal/ax;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->onValidateInApp:Lcom/appsflyer/internal/ax;

    const/16 v2, 0x56

    const/4 v3, 0x0

    if-eqz p1, :cond_1

    const/16 v4, 0x56

    goto :goto_0

    :cond_1
    const/4 v4, 0x0

    :goto_0
    if-eq v4, v2, :cond_2

    goto :goto_1

    .line 4
    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_3

    :goto_1
    const-string p1, "Partner ID is missing or `null`"

    .line 5
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    return-void

    :cond_3
    if-eqz p2, :cond_4

    const/4 v1, 0x0

    :cond_4
    if-eqz v1, :cond_5

    goto :goto_3

    .line 6
    :cond_5
    invoke-interface {p2}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    const/16 v2, 0x44

    if-eqz v1, :cond_6

    const/16 v1, 0x3c

    goto :goto_2

    :cond_6
    const/16 v1, 0x44

    :goto_2
    if-eq v1, v2, :cond_9

    .line 7
    :goto_3
    iget-object p2, v0, Lcom/appsflyer/internal/ax;->values:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    const/16 v0, 0x13

    if-nez p2, :cond_7

    const/16 p2, 0x13

    goto :goto_4

    :cond_7
    const/16 p2, 0x60

    :goto_4
    if-eq p2, v0, :cond_8

    .line 8
    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "Cleared partner data for "

    invoke-virtual {p2, p1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_5

    :cond_8
    const-string p1, "Partner data is missing or `null`"

    .line 9
    :goto_5
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    return-void

    .line 10
    :cond_9
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Setting partner data for "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ": "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 11
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    const/16 v2, 0x3e8

    if-le v1, v2, :cond_a

    const-string p2, "Partner data 1000 characters limit exceeded"

    .line 12
    invoke-static {p2}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    .line 13
    new-instance p2, Ljava/util/HashMap;

    invoke-direct {p2}, Ljava/util/HashMap;-><init>()V

    .line 14
    invoke-static {v1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "limit exceeded: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "error"

    invoke-interface {p2, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    iget-object v0, v0, Lcom/appsflyer/internal/ax;->AFInAppEventParameterName:Ljava/util/Map;

    invoke-interface {v0, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x5d

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void

    .line 17
    :cond_a
    iget-object v1, v0, Lcom/appsflyer/internal/ax;->values:Ljava/util/Map;

    invoke-interface {v1, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    iget-object p2, v0, Lcom/appsflyer/internal/ax;->AFInAppEventParameterName:Ljava/util/Map;

    invoke-interface {p2, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public final setPhoneNumber(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x55

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    invoke-static {p1}, Lcom/appsflyer/internal/ai;->AFInAppEventParameterName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lcom/appsflyer/internal/ab;->AppsFlyerLib:Ljava/lang/String;

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x6f

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    const/16 v0, 0x3a

    if-eqz p1, :cond_0

    const/16 p1, 0x3a

    goto :goto_0

    :cond_0
    const/16 p1, 0x47

    :goto_0
    if-eq p1, v0, :cond_1

    return-void

    :cond_1
    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final setPreinstallAttribution(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    const-string v0, "setPreinstallAttribution API called"

    .line 1
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 2
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "pid"

    const/4 v2, 0x2

    if-eqz p1, :cond_1

    .line 3
    sget v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v3, v3, 0x19

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v3, v2

    if-nez v3, :cond_0

    .line 4
    :try_start_0
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x0

    :try_start_1
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 5
    throw p1

    .line 6
    :cond_0
    :try_start_2
    invoke-virtual {v0, v1, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_1
    :goto_0
    if-eqz p2, :cond_2

    const-string p1, "c"

    .line 7
    invoke-virtual {v0, p1, p2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0

    .line 8
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x37

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p1, v2

    goto :goto_1

    :catch_0
    move-exception p1

    goto :goto_4

    :cond_2
    :goto_1
    const/16 p1, 0x3b

    if-eqz p3, :cond_3

    const/16 p2, 0x3b

    goto :goto_2

    :cond_3
    const/4 p2, 0x2

    :goto_2
    if-eq p2, p1, :cond_4

    goto :goto_3

    :cond_4
    :try_start_3
    const-string p1, "af_siteid"

    .line 9
    invoke-virtual {v0, p1, p3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0

    .line 10
    :goto_3
    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x65

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr p1, v2

    goto :goto_5

    .line 11
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 12
    :goto_5
    invoke-virtual {v0, v1}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_5

    .line 13
    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "preInstallName"

    invoke-static {p2, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_5
    const-string p1, "Cannot set preinstall attribution data without a media source"

    .line 14
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    return-void
.end method

.method public final varargs setResolveDeepLinkURLs([Ljava/lang/String;)V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x55

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x48

    if-eqz v0, :cond_0

    const/16 v0, 0x49

    goto :goto_0

    :cond_0
    const/16 v0, 0x48

    :goto_0
    const/4 v2, 0x0

    const/4 v3, 0x1

    const-string v4, "setResolveDeepLinkURLs %s"

    if-eq v0, v1, :cond_1

    new-array v0, v2, [Ljava/lang/Object;

    .line 2
    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v3

    invoke-static {v4, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    goto :goto_1

    :cond_1
    new-array v0, v3, [Ljava/lang/Object;

    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v2

    invoke-static {v4, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    :goto_1
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/appsflyer/internal/i;->values:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    .line 4
    sget-object v0, Lcom/appsflyer/internal/i;->values:Ljava/util/List;

    invoke-static {p1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x55

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final varargs setSharingFilter([Ljava/lang/String;)V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0xb

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->setSharingFilterForPartners([Ljava/lang/String;)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x7

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final setSharingFilterForAllPartners()V
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x4d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const-string v0, "all"

    filled-new-array {v0}, [Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/appsflyer/internal/ab;->setSharingFilterForPartners([Ljava/lang/String;)V

    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x6b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_1

    return-void

    :cond_1
    const/4 v0, 0x0

    :try_start_0
    array-length v0, v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception v0

    throw v0
.end method

.method public final varargs setSharingFilterForPartners([Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lcom/appsflyer/internal/x;

    invoke-direct {v0, p1}, Lcom/appsflyer/internal/x;-><init>([Ljava/lang/String;)V

    iput-object v0, p0, Lcom/appsflyer/internal/ab;->AFLogger:Lcom/appsflyer/internal/x;

    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0xf

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    const/16 v0, 0x2d

    if-nez p1, :cond_0

    const/16 p1, 0x2d

    goto :goto_0

    :cond_0
    const/16 p1, 0x3c

    :goto_0
    if-eq p1, v0, :cond_1

    return-void

    :cond_1
    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final varargs setUserEmails(Lcom/appsflyer/AppsFlyerProperties$EmailsCryptType;[Ljava/lang/String;)V
    .locals 11

    .line 6
    new-instance v0, Ljava/util/ArrayList;

    array-length v1, p2

    const/4 v2, 0x1

    add-int/2addr v1, v2

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 7
    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 9
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v1

    array-length v3, p2

    add-int/2addr v3, v2

    new-array v3, v3, [Ljava/lang/String;

    invoke-interface {v0, v3}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Ljava/lang/String;

    const-string v3, "setUserEmails"

    invoke-virtual {v1, v3, v0}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 10
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {p1}, Lcom/appsflyer/AppsFlyerProperties$EmailsCryptType;->getValue()I

    move-result v1

    const-string v3, "userEmailsCryptType"

    invoke-virtual {v0, v3, v1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;I)V

    .line 11
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 12
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 13
    array-length v3, p2

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v7, v5

    const/4 v6, 0x0

    :goto_0
    if-ge v6, v3, :cond_3

    .line 14
    sget v7, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v7, v7, 0x5f

    rem-int/lit16 v8, v7, 0x80

    sput v8, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    const/4 v8, 0x2

    rem-int/2addr v7, v8

    if-nez v7, :cond_0

    const/4 v7, 0x0

    goto :goto_1

    :cond_0
    const/4 v7, 0x1

    :goto_1
    if-eq v7, v2, :cond_1

    aget-object v7, p2, v6

    .line 15
    sget-object v9, Lcom/appsflyer/internal/ab$10;->AFInAppEventParameterName:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    aget v9, v9, v10

    :try_start_0
    array-length v10, v5
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eq v9, v8, :cond_2

    goto :goto_2

    :catchall_0
    move-exception p1

    .line 16
    throw p1

    .line 17
    :cond_1
    aget-object v7, p2, v6

    .line 18
    sget-object v9, Lcom/appsflyer/internal/ab$10;->AFInAppEventParameterName:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v10

    aget v9, v9, v10

    if-eq v9, v8, :cond_2

    .line 19
    :goto_2
    invoke-static {v7}, Lcom/appsflyer/internal/ai;->AFInAppEventParameterName(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v1, v7}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    .line 20
    sget v7, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v7, v7, 0x9

    rem-int/lit16 v9, v7, 0x80

    sput v9, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/2addr v7, v8

    const-string v7, "sha256_el_arr"

    goto :goto_3

    .line 21
    :cond_2
    invoke-virtual {v1, v7}, Ljava/util/AbstractCollection;->add(Ljava/lang/Object;)Z

    const-string v7, "plain_el_arr"

    :goto_3
    add-int/lit8 v6, v6, 0x1

    goto :goto_0

    .line 22
    :cond_3
    invoke-interface {v0, v7, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1, v0}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 24
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object p2

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Lcom/appsflyer/AppsFlyerProperties;->setUserEmails(Ljava/lang/String;)V

    return-void
.end method

.method public final varargs setUserEmails([Ljava/lang/String;)V
    .locals 3

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x77

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x23

    if-nez v0, :cond_0

    const/16 v0, 0x2c

    goto :goto_0

    :cond_0
    const/16 v0, 0x23

    :goto_0
    const-string v2, "setUserEmails"

    if-eq v0, v1, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    invoke-virtual {v0, v2, p1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    sget-object v0, Lcom/appsflyer/AppsFlyerProperties$EmailsCryptType;->NONE:Lcom/appsflyer/AppsFlyerProperties$EmailsCryptType;

    invoke-virtual {p0, v0, p1}, Lcom/appsflyer/internal/ab;->setUserEmails(Lcom/appsflyer/AppsFlyerProperties$EmailsCryptType;[Ljava/lang/String;)V

    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    throw p1

    .line 4
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    invoke-virtual {v0, v2, p1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 5
    sget-object v0, Lcom/appsflyer/AppsFlyerProperties$EmailsCryptType;->NONE:Lcom/appsflyer/AppsFlyerProperties$EmailsCryptType;

    invoke-virtual {p0, v0, p1}, Lcom/appsflyer/internal/ab;->setUserEmails(Lcom/appsflyer/AppsFlyerProperties$EmailsCryptType;[Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public final start(Landroid/content/Context;)V
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, Lcom/appsflyer/internal/ab;->start(Landroid/content/Context;Ljava/lang/String;)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x7

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final start(Landroid/content/Context;Ljava/lang/String;)V
    .locals 3

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x4d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0xb

    if-eqz v0, :cond_0

    const/16 v0, 0xb

    goto :goto_0

    :cond_0
    const/16 v0, 0xc

    :goto_0
    const/4 v2, 0x0

    invoke-virtual {p0, p1, p2, v2}, Lcom/appsflyer/internal/ab;->start(Landroid/content/Context;Ljava/lang/String;Lcom/appsflyer/attribution/AppsFlyerRequestListener;)V

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    :try_start_0
    div-int/lit8 v1, v1, 0x0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final start(Landroid/content/Context;Ljava/lang/String;Lcom/appsflyer/attribution/AppsFlyerRequestListener;)V
    .locals 8

    .line 3
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    const/4 v1, 0x2

    rem-int/2addr v0, v1

    const/4 v2, 0x0

    if-nez v0, :cond_0

    .line 4
    sget-object v0, Lcom/appsflyer/internal/af;->AFInAppEventParameterName:Lcom/appsflyer/internal/af$a;

    :try_start_0
    array-length v3, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_1

    goto :goto_0

    :catchall_0
    move-exception p1

    .line 5
    throw p1

    .line 6
    :cond_0
    sget-object v0, Lcom/appsflyer/internal/af;->AFInAppEventParameterName:Lcom/appsflyer/internal/af$a;

    if-eqz v0, :cond_1

    :goto_0
    return-void

    .line 7
    :cond_1
    iget-boolean v0, p0, Lcom/appsflyer/internal/ab;->onAppOpenAttribution:Z

    const/16 v3, 0x58

    if-nez v0, :cond_2

    const/16 v0, 0x58

    goto :goto_1

    :cond_2
    const/16 v0, 0x9

    :goto_1
    if-eq v0, v3, :cond_3

    goto :goto_5

    .line 8
    :cond_3
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    const/16 v3, 0x41

    add-int/2addr v0, v3

    rem-int/lit16 v4, v0, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v0, v1

    const-string v0, "ERROR: AppsFlyer SDK is not initialized! The API call \'start()\' must be called after the \'init(String, AppsFlyerConversionListener)\' API method, which should be called on the Application\'s onCreate."

    .line 9
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    if-nez p2, :cond_4

    const/16 v0, 0x3c

    goto :goto_2

    :cond_4
    const/16 v0, 0x41

    :goto_2
    if-eq v0, v3, :cond_8

    const/16 p1, 0x3e

    if-eqz p3, :cond_5

    const/16 p2, 0x3e

    goto :goto_3

    :cond_5
    const/16 p2, 0x5d

    :goto_3
    if-eq p2, p1, :cond_6

    goto :goto_4

    .line 10
    :cond_6
    sget p1, Lcom/appsflyer/attribution/RequestError;->NO_DEV_KEY:I

    sget-object p2, Lcom/appsflyer/internal/av;->AFKeystoreWrapper:Ljava/lang/String;

    invoke-interface {p3, p1, p2}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    .line 11
    :goto_4
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x6b

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr p1, v1

    if-nez p1, :cond_7

    :try_start_1
    invoke-super {v2}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return-void

    :catchall_1
    move-exception p1

    throw p1

    :cond_7
    return-void

    .line 12
    :cond_8
    :goto_5
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz p1, :cond_9

    const/4 v5, 0x0

    goto :goto_6

    :cond_9
    const/4 v5, 0x1

    :goto_6
    if-eq v5, v4, :cond_b

    .line 13
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    const/16 v5, 0x22

    if-eqz p1, :cond_a

    const/16 v6, 0x45

    goto :goto_7

    :cond_a
    const/16 v6, 0x22

    :goto_7
    if-eq v6, v5, :cond_b

    .line 14
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    iput-object v5, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 15
    :cond_b
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v0

    invoke-interface {v0}, Lcom/appsflyer/internal/az;->afInfoLog()Lcom/appsflyer/internal/cm;

    move-result-object v0

    .line 16
    invoke-static {p1}, Lcom/appsflyer/internal/k;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/ci;

    move-result-object v5

    invoke-virtual {v0, v5}, Lcom/appsflyer/internal/cm;->values(Lcom/appsflyer/internal/ci;)V

    .line 17
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v5

    check-cast v5, Landroid/app/Application;

    iput-object v5, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    .line 18
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v5

    new-array v6, v4, [Ljava/lang/String;

    aput-object p2, v6, v3

    const-string v7, "start"

    invoke-virtual {v5, v7, v6}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    new-array v1, v1, [Ljava/lang/Object;

    const-string v5, "6.6.1"

    aput-object v5, v1, v3

    .line 19
    sget-object v3, Lcom/appsflyer/internal/ab;->valueOf:Ljava/lang/String;

    aput-object v3, v1, v4

    const-string v3, "Starting AppsFlyer: (v%s.%s)"

    invoke-static {v3, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 20
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v3, "Build Number: "

    invoke-direct {v1, v3}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v3, Lcom/appsflyer/internal/ab;->valueOf:Ljava/lang/String;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 21
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v1

    iget-object v3, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    invoke-virtual {v3}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    invoke-virtual {v1, v3}, Lcom/appsflyer/AppsFlyerProperties;->loadProperties(Landroid/content/Context;)V

    .line 22
    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_c

    .line 23
    iget-object v1, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v1}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v1

    .line 24
    iput-object p2, v1, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    .line 25
    invoke-static {p2}, Lcom/appsflyer/internal/ae;->values(Ljava/lang/String;)V

    goto :goto_8

    .line 26
    :cond_c
    iget-object v1, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v1}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v1

    .line 27
    iget-object v1, v1, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    .line 28
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-eqz v1, :cond_e

    const-string p1, "ERROR: AppsFlyer SDK is not initialized! You must provide AppsFlyer Dev-Key either in the \'init\' API method (should be called on Application\'s onCreate),or in the start() API (should be called on Activity\'s onCreate)."

    .line 29
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afWarnLog(Ljava/lang/String;)V

    if-eqz p3, :cond_d

    .line 30
    sget p1, Lcom/appsflyer/attribution/RequestError;->NO_DEV_KEY:I

    sget-object p2, Lcom/appsflyer/internal/av;->AFKeystoreWrapper:Ljava/lang/String;

    invoke-interface {p3, p1, p2}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    :cond_d
    return-void

    .line 31
    :cond_e
    :goto_8
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v1

    invoke-interface {v1}, Lcom/appsflyer/internal/az;->AFLogger()Lcom/appsflyer/internal/by;

    move-result-object v1

    invoke-virtual {v1, v2}, Lcom/appsflyer/internal/by;->valueOf(Lcom/appsflyer/internal/bz;)V

    .line 32
    iget-object v1, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    invoke-virtual {v1}, Landroid/content/ContextWrapper;->getBaseContext()Landroid/content/Context;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/internal/ab;->afErrorLog(Landroid/content/Context;)V

    .line 33
    iget-boolean v1, p0, Lcom/appsflyer/internal/ab;->AppsFlyerInAppPurchaseValidatorListener:Z

    if-eqz v1, :cond_f

    .line 34
    iget-object v1, p0, Lcom/appsflyer/internal/ab;->onAttributionFailure:Landroid/app/Application;

    invoke-virtual {v1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName(Landroid/content/Context;)V

    .line 35
    :cond_f
    new-instance v1, Lcom/appsflyer/internal/ab$4;

    invoke-direct {v1, p0, v0, p2, p3}, Lcom/appsflyer/internal/ab$4;-><init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/cm;Ljava/lang/String;Lcom/appsflyer/attribution/AppsFlyerRequestListener;)V

    iget-object p2, p0, Lcom/appsflyer/internal/ab;->stop:Ljava/util/concurrent/Executor;

    invoke-static {p1, v1, p2}, Lcom/appsflyer/internal/af;->valueOf(Landroid/content/Context;Lcom/appsflyer/internal/af$a;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public final stop(ZLandroid/content/Context;)V
    .locals 6

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x61

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    .line 3
    :try_start_0
    array-length v2, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/16 v2, 0x39

    if-eqz p2, :cond_0

    const/16 v3, 0x39

    goto :goto_0

    :cond_0
    const/16 v3, 0xc

    :goto_0
    if-eq v3, v2, :cond_3

    goto :goto_3

    :catchall_0
    move-exception p1

    .line 4
    throw p1

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/16 v2, 0x2e

    if-eqz p2, :cond_2

    const/16 v3, 0x27

    goto :goto_1

    :cond_2
    const/16 v3, 0x2e

    :goto_1
    if-eq v3, v2, :cond_7

    .line 6
    :cond_3
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    const/16 v2, 0x25

    if-eqz p2, :cond_4

    const/16 v3, 0x25

    goto :goto_2

    :cond_4
    const/16 v3, 0x2f

    :goto_2
    if-eq v3, v2, :cond_5

    goto :goto_3

    .line 7
    :cond_5
    sget v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v2, v2, 0x53

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v2, v2, 0x2

    if-eqz v2, :cond_6

    .line 8
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iput-object v2, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    :try_start_1
    array-length v0, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_3

    :catchall_1
    move-exception p1

    .line 9
    throw p1

    .line 10
    :cond_6
    invoke-virtual {p2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    iput-object v1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 11
    :cond_7
    :goto_3
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v0}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v0

    .line 12
    iput-boolean p1, v0, Lcom/appsflyer/internal/cd;->values:Z

    .line 13
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {v0}, Lcom/appsflyer/internal/bc;->init()Lcom/appsflyer/internal/o;

    move-result-object v0

    .line 14
    :try_start_2
    new-instance v1, Ljava/io/File;

    .line 15
    iget-object v0, v0, Lcom/appsflyer/internal/o;->AFInAppEventParameterName:Lcom/appsflyer/internal/ay;

    .line 16
    iget-object v0, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 17
    invoke-virtual {v0}, Landroid/content/Context;->getFilesDir()Ljava/io/File;

    move-result-object v0

    const-string v2, "AFRequestCache"

    invoke-direct {v1, v0, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 18
    invoke-virtual {v1}, Ljava/io/File;->exists()Z

    move-result v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-nez v0, :cond_8

    .line 19
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x6d

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    .line 20
    :try_start_3
    invoke-virtual {v1}, Ljava/io/File;->mkdir()Z

    goto :goto_5

    .line 21
    :cond_8
    invoke-virtual {v1}, Ljava/io/File;->listFiles()[Ljava/io/File;

    move-result-object v0

    if-nez v0, :cond_9

    goto :goto_5

    .line 22
    :cond_9
    array-length v1, v0
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_0

    const/4 v2, 0x0

    .line 23
    sget v3, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v3, v3, 0x11

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v3, v3, 0x2

    :goto_4
    if-ge v2, v1, :cond_a

    .line 24
    :try_start_4
    aget-object v3, v0, v2

    .line 25
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "CACHE: Found cached request"

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 26
    new-instance v4, Ljava/lang/StringBuilder;

    const-string v5, "CACHE: Deleting "

    invoke-direct {v4, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v3}, Ljava/io/File;->getName()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, " from cache"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v4}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 27
    invoke-virtual {v3}, Ljava/io/File;->delete()Z
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :catch_0
    move-exception v0

    const-string v1, "CACHE: Could not cache request"

    .line 28
    invoke-static {v1, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :cond_a
    :goto_5
    if-eqz p1, :cond_b

    .line 29
    invoke-virtual {p0, p2}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object p1

    const-string p2, "is_stop_tracking_used"

    const/4 v0, 0x1

    invoke-interface {p1, p2, v0}, Lcom/appsflyer/internal/bz;->AFInAppEventParameterName(Ljava/lang/String;Z)V

    :cond_b
    return-void
.end method

.method public final subscribeForDeepLink(Lcom/appsflyer/deeplink/DeepLinkListener;)V
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x37

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x5c

    if-nez v0, :cond_0

    const/16 v0, 0x5c

    goto :goto_0

    :cond_0
    const/16 v0, 0x55

    :goto_0
    const-wide/16 v2, 0x3

    if-eq v0, v1, :cond_1

    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    invoke-virtual {p0, p1, v0, v1}, Lcom/appsflyer/internal/ab;->subscribeForDeepLink(Lcom/appsflyer/deeplink/DeepLinkListener;J)V

    goto :goto_1

    :cond_1
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    invoke-virtual {p0, p1, v0, v1}, Lcom/appsflyer/internal/ab;->subscribeForDeepLink(Lcom/appsflyer/deeplink/DeepLinkListener;J)V

    const/4 p1, 0x0

    :try_start_0
    array-length p1, p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x71

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final subscribeForDeepLink(Lcom/appsflyer/deeplink/DeepLinkListener;J)V
    .locals 2

    .line 2
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x2b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x42

    if-nez v0, :cond_0

    const/16 v0, 0x42

    goto :goto_0

    :cond_0
    const/16 v0, 0x4a

    :goto_0
    if-eq v0, v1, :cond_1

    .line 3
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    move-result-object v0

    iput-object p1, v0, Lcom/appsflyer/internal/i;->AFInAppEventParameterName:Lcom/appsflyer/deeplink/DeepLinkListener;

    .line 4
    sput-wide p2, Lcom/appsflyer/internal/ar;->getLevel:J

    goto :goto_1

    .line 5
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/i;->AFInAppEventParameterName()Lcom/appsflyer/internal/i;

    move-result-object v0

    iput-object p1, v0, Lcom/appsflyer/internal/i;->AFInAppEventParameterName:Lcom/appsflyer/deeplink/DeepLinkListener;

    .line 6
    sput-wide p2, Lcom/appsflyer/internal/ar;->getLevel:J

    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x33

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    return-void

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final unregisterConversionListener()V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x5b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x54

    if-eqz v0, :cond_0

    const/16 v0, 0x16

    goto :goto_0

    :cond_0
    const/16 v0, 0x54

    :goto_0
    const/4 v2, 0x0

    const/4 v3, 0x0

    const-string v4, "unregisterConversionListener"

    if-eq v0, v1, :cond_1

    .line 2
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v1, v3, [Ljava/lang/String;

    invoke-virtual {v0, v4, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 3
    :goto_1
    sput-object v2, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName:Lcom/appsflyer/AppsFlyerConversionListener;

    goto :goto_2

    .line 4
    :cond_1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0

    new-array v1, v3, [Ljava/lang/String;

    invoke-virtual {v0, v4, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    :goto_2
    return-void
.end method

.method public final updateServerUninstallToken(Landroid/content/Context;Ljava/lang/String;)V
    .locals 5

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x6d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    const/4 v1, 0x2

    rem-int/2addr v0, v1

    const/16 v2, 0x3e

    if-nez v0, :cond_0

    const/16 v0, 0x23

    goto :goto_0

    :cond_0
    const/16 v0, 0x3e

    :goto_0
    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v0, v2, :cond_2

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/4 v2, 0x0

    .line 3
    :try_start_0
    array-length v2, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    const/4 v2, 0x1

    :goto_1
    if-eq v2, v4, :cond_7

    goto :goto_3

    :catchall_0
    move-exception p1

    .line 4
    throw p1

    .line 5
    :cond_2
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    if-eqz p1, :cond_3

    const/4 v2, 0x2

    goto :goto_2

    :cond_3
    const/16 v2, 0x63

    :goto_2
    if-eq v2, v1, :cond_4

    goto :goto_5

    .line 6
    :cond_4
    :goto_3
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p1, :cond_5

    goto :goto_4

    :cond_5
    const/4 v3, 0x1

    :goto_4
    if-eqz v3, :cond_6

    goto :goto_5

    .line 7
    :cond_6
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    iput-object v2, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 8
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x41

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/2addr v0, v1

    :cond_7
    :goto_5
    new-instance v0, Lcom/appsflyer/internal/cf;

    invoke-direct {v0, p1}, Lcom/appsflyer/internal/cf;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, p2}, Lcom/appsflyer/internal/cf;->AFInAppEventType(Ljava/lang/String;)V

    return-void
.end method

.method public final validateAndLogInAppPurchase(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    move-object v0, p1

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    .line 1
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v1

    const/4 v2, 0x6

    new-array v2, v2, [Ljava/lang/String;

    const/4 v3, 0x0

    aput-object p2, v2, v3

    const/4 v3, 0x1

    aput-object p3, v2, v3

    const/4 v3, 0x2

    aput-object v5, v2, v3

    const/4 v3, 0x3

    aput-object v6, v2, v3

    const/4 v3, 0x4

    aput-object v7, v2, v3

    if-nez p7, :cond_0

    const-string v3, ""

    goto :goto_0

    :cond_0
    invoke-virtual/range {p7 .. p7}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    :goto_0
    const/4 v4, 0x5

    aput-object v3, v2, v4

    const-string v3, "validateAndTrackInAppPurchase"

    invoke-virtual {v1, v3, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;[Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v1

    if-nez v1, :cond_1

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "Validate in app called with parameters: "

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    :cond_1
    if-eqz p2, :cond_4

    if-eqz v6, :cond_4

    if-eqz p3, :cond_4

    if-eqz v7, :cond_4

    if-nez v5, :cond_2

    goto :goto_1

    .line 4
    :cond_2
    new-instance v9, Ljava/lang/Thread;

    new-instance v10, Lcom/appsflyer/internal/ac;

    .line 5
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    move-object v11, p0

    iget-object v2, v11, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    .line 6
    invoke-virtual {v2}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v2

    .line 7
    iget-object v2, v2, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    .line 8
    instance-of v3, v0, Landroid/app/Activity;

    if-eqz v3, :cond_3

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    :cond_3
    move-object v0, v10

    move-object v3, p2

    move-object v4, p3

    move-object/from16 v5, p4

    move-object/from16 v6, p5

    move-object/from16 v7, p6

    move-object/from16 v8, p7

    invoke-direct/range {v0 .. v8}, Lcom/appsflyer/internal/ac;-><init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V

    invoke-direct {v9, v10}, Ljava/lang/Thread;-><init>(Ljava/lang/Runnable;)V

    invoke-virtual {v9}, Ljava/lang/Thread;->start()V

    goto :goto_2

    :cond_4
    :goto_1
    move-object v11, p0

    .line 9
    sget-object v0, Lcom/appsflyer/internal/ab;->values:Lcom/appsflyer/AppsFlyerInAppPurchaseValidatorListener;

    if-eqz v0, :cond_5

    const-string v1, "Please provide purchase parameters"

    .line 10
    invoke-interface {v0, v1}, Lcom/appsflyer/AppsFlyerInAppPurchaseValidatorListener;->onValidateInAppFailure(Ljava/lang/String;)V

    :cond_5
    :goto_2
    return-void
.end method

.method public final valueOf(Landroid/content/Context;)Ljava/lang/String;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 30
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x25

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eq v0, v2, :cond_2

    .line 31
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v1, 0x1

    :goto_1
    if-eqz v1, :cond_3

    goto :goto_2

    :cond_2
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/4 v1, 0x0

    .line 32
    :try_start_0
    invoke-super {v1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p1, :cond_4

    .line 33
    :cond_3
    iget-object v0, v0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    if-eqz p1, :cond_4

    .line 34
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x61

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    .line 35
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iput-object p1, v0, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 36
    :cond_4
    :goto_2
    iget-object p1, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    invoke-virtual {p1}, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object p1

    invoke-virtual {p1}, Lcom/appsflyer/internal/au;->values()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :catchall_0
    move-exception p1

    throw p1
.end method

.method public final valueOf()Z
    .locals 5

    .line 3
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x33

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x4b

    if-nez v0, :cond_0

    const/16 v0, 0x4b

    goto :goto_0

    :cond_0
    const/16 v0, 0x19

    :goto_0
    const-string v2, "waitForCustomerId"

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eq v0, v1, :cond_2

    invoke-static {v2, v4}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_3

    goto :goto_3

    :cond_2
    invoke-static {v2, v4}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_7

    :cond_3
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFInAppEventParameterName()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    const/4 v0, 0x1

    goto :goto_2

    :cond_4
    const/4 v0, 0x0

    :goto_2
    if-eq v0, v3, :cond_5

    goto :goto_3

    :cond_5
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x71

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_6

    const/16 v0, 0x24

    :try_start_0
    div-int/2addr v0, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v3

    :catchall_0
    move-exception v0

    throw v0

    :cond_6
    return v3

    :cond_7
    :goto_3
    return v4
.end method

.method public final values()Lcom/appsflyer/internal/az;
    .locals 2

    .line 3
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x79

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x2f

    if-eqz v0, :cond_0

    const/16 v0, 0x2f

    goto :goto_0

    :cond_0
    const/16 v0, 0x46

    :goto_0
    if-eq v0, v1, :cond_1

    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/ab;->getSdkVersion:Lcom/appsflyer/internal/bc;

    const/16 v1, 0x5c

    :try_start_0
    div-int/lit8 v1, v1, 0x0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return-object v0

    :catchall_0
    move-exception v0

    throw v0
.end method

.method public final values(Landroid/content/Context;Landroid/content/Intent;)V
    .locals 5

    .line 4
    sget v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v0, v0, 0x51

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x24

    if-nez v0, :cond_0

    const/16 v0, 0x24

    goto :goto_0

    :cond_0
    const/16 v0, 0x62

    :goto_0
    const-string v2, "appsflyer_preinstall"

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-eq v0, v1, :cond_1

    .line 5
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    goto :goto_2

    :cond_1
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x32

    :try_start_0
    div-int/2addr v1, v4
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_2

    const/4 v0, 0x1

    goto :goto_1

    :cond_2
    const/4 v0, 0x0

    :goto_1
    if-eq v0, v3, :cond_3

    goto :goto_3

    .line 6
    :cond_3
    :goto_2
    invoke-virtual {p2, v2}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Ljava/lang/String;)V

    :cond_4
    :goto_3
    const-string v0, "****** onReceive called *******"

    .line 7
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 8
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    const-string v0, "referrer"

    .line 9
    invoke-virtual {p2, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 10
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Play store referrer: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    if-eqz p2, :cond_6

    .line 11
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object v1

    invoke-interface {v1, v0, p2}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v1, "AF_REFERRER"

    .line 13
    invoke-virtual {v0, v1, p2}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    iput-object p2, v0, Lcom/appsflyer/AppsFlyerProperties;->values:Ljava/lang/String;

    .line 15
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    invoke-virtual {v0}, Lcom/appsflyer/AppsFlyerProperties;->AFInAppEventParameterName()Z

    move-result v0

    if-eqz v0, :cond_5

    goto :goto_4

    :cond_5
    const/4 v3, 0x0

    :goto_4
    if-eqz v3, :cond_6

    const-string v0, "onReceive: isLaunchCalled"

    .line 16
    invoke-static {v0}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;)V

    .line 17
    sget-object v0, Lcom/appsflyer/internal/cn;->AFInAppEventParameterName:Lcom/appsflyer/internal/cn;

    invoke-direct {p0, p1, v0}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper(Landroid/content/Context;Lcom/appsflyer/internal/cn;)V

    .line 18
    invoke-direct {p0, p1, p2}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;Ljava/lang/String;)V

    :cond_6
    sget p1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 p1, p1, 0x2f

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_7

    const/4 p1, 0x0

    :try_start_1
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_7
    return-void

    :catchall_1
    move-exception p1

    throw p1
.end method

.method public final values(Landroid/content/Context;Ljava/lang/String;)V
    .locals 13

    const-string v0, "extraReferrers"

    .line 39
    invoke-static {p2}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "received a new (extra) referrer: "

    invoke-virtual {v2, v1}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/appsflyer/AFLogger;->afDebugLog(Ljava/lang/String;)V

    .line 40
    :try_start_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    .line 41
    invoke-static {p1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    const/4 v4, 0x0

    .line 42
    invoke-interface {v3, v0, v4}, Landroid/content/SharedPreferences;->getString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-nez v3, :cond_0

    .line 43
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3}, Lorg/json/JSONObject;-><init>()V

    .line 44
    new-instance v5, Lorg/json/JSONArray;

    invoke-direct {v5}, Lorg/json/JSONArray;-><init>()V

    goto :goto_1

    .line 45
    :cond_0
    new-instance v5, Lorg/json/JSONObject;

    invoke-direct {v5, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    .line 46
    invoke-virtual {v5, p2}, Lorg/json/JSONObject;->has(Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_1

    .line 47
    new-instance v3, Lorg/json/JSONArray;

    invoke-virtual {v5, p2}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Ljava/lang/String;

    invoke-direct {v3, v6}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    goto :goto_0

    .line 48
    :cond_1
    new-instance v3, Lorg/json/JSONArray;

    invoke-direct {v3}, Lorg/json/JSONArray;-><init>()V

    :goto_0
    move-object v12, v5

    move-object v5, v3

    move-object v3, v12

    .line 49
    :goto_1
    invoke-virtual {v5}, Lorg/json/JSONArray;->length()I

    move-result v6
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    int-to-long v6, v6

    const-wide/16 v8, 0x5

    const/16 v10, 0x1d

    cmp-long v11, v6, v8

    if-gez v11, :cond_2

    const/16 v6, 0x1d

    goto :goto_2

    :cond_2
    const/16 v6, 0x4f

    :goto_2
    if-eq v6, v10, :cond_3

    goto :goto_4

    .line 50
    :cond_3
    sget v6, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v6, v6, 0x43

    rem-int/lit16 v7, v6, 0x80

    sput v7, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v6, v6, 0x2

    const/4 v7, 0x1

    if-nez v6, :cond_4

    const/4 v6, 0x1

    goto :goto_3

    :cond_4
    const/4 v6, 0x0

    :goto_3
    if-eq v6, v7, :cond_5

    .line 51
    :try_start_1
    invoke-virtual {v5, v1, v2}, Lorg/json/JSONArray;->put(J)Lorg/json/JSONArray;

    goto :goto_4

    :cond_5
    invoke-virtual {v5, v1, v2}, Lorg/json/JSONArray;->put(J)Lorg/json/JSONArray;

    invoke-super {v4}, Ljava/lang/Object;->hashCode()I

    .line 52
    :goto_4
    invoke-virtual {v3}, Lorg/json/JSONObject;->length()I

    move-result v1
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    int-to-long v1, v1

    const-wide/16 v6, 0x4

    cmp-long v4, v1, v6

    if-ltz v4, :cond_6

    .line 53
    sget v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    add-int/lit8 v1, v1, 0x43

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    rem-int/lit8 v1, v1, 0x2

    .line 54
    :try_start_2
    invoke-static {v3}, Lcom/appsflyer/internal/ab;->values(Lorg/json/JSONObject;)V

    .line 55
    :cond_6
    invoke-virtual {v5}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, p2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 56
    invoke-virtual {p0, p1}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Landroid/content/Context;)Lcom/appsflyer/internal/bz;

    move-result-object p1

    invoke-virtual {v3}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-interface {p1, v0, v1}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    .line 57
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Couldn\'t save referrer - "

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ": "

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2, p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    :catch_0
    return-void
.end method

.method public final waitForCustomerUserId(Z)V
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 v0, v0, 0x29

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    invoke-static {p1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v0

    const-string v1, "initAfterCustomerUserID: "

    invoke-virtual {v1, v0}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/appsflyer/AFLogger;->afInfoLog(Ljava/lang/String;Z)V

    const-string v0, "waitForCustomerId"

    .line 3
    invoke-static {v0, p1}, Lcom/appsflyer/internal/ab;->values(Ljava/lang/String;Z)V

    sget p1, Lcom/appsflyer/internal/ab;->enableLocationCollection:I

    add-int/lit8 p1, p1, 0x71

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/ab;->setAndroidIdData:I

    rem-int/lit8 p1, p1, 0x2

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-eqz v1, :cond_1

    const/4 p1, 0x0

    :try_start_0
    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_1
    return-void
.end method

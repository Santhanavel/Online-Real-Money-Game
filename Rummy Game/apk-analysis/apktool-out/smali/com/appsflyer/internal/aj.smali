.class public final Lcom/appsflyer/internal/aj;
.super Ljava/lang/Object;
.source ""


# static fields
.field private static AFKeystoreWrapper:Lcom/appsflyer/internal/aj; = null

.field private static AFVersionDeclaration:I = 0x1

.field private static afDebugLog:[C

.field private static afErrorLog:C

.field private static afWarnLog:I


# instance fields
.field private AFInAppEventParameterName:I

.field private AFInAppEventType:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private AFLogger:Z

.field private afInfoLog:Ljava/lang/String;

.field private afRDLog:Z

.field private valueOf:Z

.field private final values:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/16 v0, 0x9

    new-array v0, v0, [C

    fill-array-data v0, :array_0

    sput-object v0, Lcom/appsflyer/internal/aj;->afDebugLog:[C

    const/4 v0, 0x3

    sput-char v0, Lcom/appsflyer/internal/aj;->afErrorLog:C

    return-void

    nop

    :array_0
    .array-data 2
        0x62s
        0x72s
        0x61s
        0x6es
        0x64s
        0x63s
        0x65s
        0x66s
        0x67s
    .end array-data
.end method

.method private constructor <init>()V
    .locals 4

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/aj;->AFInAppEventType:Ljava/util/List;

    const/4 v0, 0x1

    .line 3
    iput-boolean v0, p0, Lcom/appsflyer/internal/aj;->valueOf:Z

    .line 4
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    iput-object v1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "-1"

    .line 5
    iput-object v1, p0, Lcom/appsflyer/internal/aj;->afInfoLog:Ljava/lang/String;

    .line 6
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v1

    const-string v2, "disableProxy"

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    xor-int/2addr v0, v1

    iput-boolean v0, p0, Lcom/appsflyer/internal/aj;->afRDLog:Z

    .line 7
    iput v3, p0, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName:I

    .line 8
    iput-boolean v3, p0, Lcom/appsflyer/internal/aj;->AFLogger:Z

    return-void
.end method

.method private static AFInAppEventParameterName(Ljava/lang/String;BI)Ljava/lang/String;
    .locals 8

    if-eqz p0, :cond_0

    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    :cond_0
    check-cast p0, [C

    .line 13
    sget-object v0, Lcom/appsflyer/internal/dt;->AFLogger:Ljava/lang/Object;

    monitor-enter v0

    .line 14
    :try_start_0
    sget-object v1, Lcom/appsflyer/internal/aj;->afDebugLog:[C

    .line 15
    sget-char v2, Lcom/appsflyer/internal/aj;->afErrorLog:C

    .line 16
    new-array v3, p2, [C

    .line 17
    rem-int/lit8 v4, p2, 0x2

    if-eqz v4, :cond_1

    add-int/lit8 p2, p2, -0x1

    .line 18
    aget-char v4, p0, p2

    sub-int/2addr v4, p1

    int-to-char v4, v4

    aput-char v4, v3, p2

    :cond_1
    const/4 v4, 0x1

    if-le p2, v4, :cond_5

    const/4 v5, 0x0

    .line 19
    sput v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    :goto_0
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    if-ge v5, p2, :cond_5

    .line 20
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    aget-char v5, p0, v5

    sput-char v5, Lcom/appsflyer/internal/dt;->valueOf:C

    .line 21
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    aget-char v5, p0, v5

    sput-char v5, Lcom/appsflyer/internal/dt;->values:C

    .line 22
    sget-char v5, Lcom/appsflyer/internal/dt;->valueOf:C

    sget-char v6, Lcom/appsflyer/internal/dt;->values:C

    if-ne v5, v6, :cond_2

    .line 23
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    sget-char v6, Lcom/appsflyer/internal/dt;->valueOf:C

    sub-int/2addr v6, p1

    int-to-char v6, v6

    aput-char v6, v3, v5

    .line 24
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    sget-char v6, Lcom/appsflyer/internal/dt;->values:C

    sub-int/2addr v6, p1

    int-to-char v6, v6

    aput-char v6, v3, v5

    goto/16 :goto_1

    .line 25
    :cond_2
    sget-char v5, Lcom/appsflyer/internal/dt;->valueOf:C

    div-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    .line 26
    sget-char v5, Lcom/appsflyer/internal/dt;->valueOf:C

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->afDebugLog:I

    .line 27
    sget-char v5, Lcom/appsflyer/internal/dt;->values:C

    div-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    .line 28
    sget-char v5, Lcom/appsflyer/internal/dt;->values:C

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->afErrorLog:I

    .line 29
    sget v5, Lcom/appsflyer/internal/dt;->afDebugLog:I

    sget v6, Lcom/appsflyer/internal/dt;->afErrorLog:I

    if-ne v5, v6, :cond_3

    .line 30
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    add-int/2addr v5, v2

    sub-int/2addr v5, v4

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    .line 31
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    add-int/2addr v5, v2

    sub-int/2addr v5, v4

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    .line 32
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    mul-int v5, v5, v2

    sget v6, Lcom/appsflyer/internal/dt;->afDebugLog:I

    add-int/2addr v5, v6

    .line 33
    sget v6, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    mul-int v6, v6, v2

    sget v7, Lcom/appsflyer/internal/dt;->afErrorLog:I

    add-int/2addr v6, v7

    .line 34
    sget v7, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    aget-char v5, v1, v5

    aput-char v5, v3, v7

    .line 35
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    aget-char v6, v1, v6

    aput-char v6, v3, v5

    goto :goto_1

    .line 36
    :cond_3
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    sget v6, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    if-ne v5, v6, :cond_4

    .line 37
    sget v5, Lcom/appsflyer/internal/dt;->afDebugLog:I

    add-int/2addr v5, v2

    sub-int/2addr v5, v4

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->afDebugLog:I

    .line 38
    sget v5, Lcom/appsflyer/internal/dt;->afErrorLog:I

    add-int/2addr v5, v2

    sub-int/2addr v5, v4

    rem-int/2addr v5, v2

    sput v5, Lcom/appsflyer/internal/dt;->afErrorLog:I

    .line 39
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    mul-int v5, v5, v2

    sget v6, Lcom/appsflyer/internal/dt;->afDebugLog:I

    add-int/2addr v5, v6

    .line 40
    sget v6, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    mul-int v6, v6, v2

    sget v7, Lcom/appsflyer/internal/dt;->afErrorLog:I

    add-int/2addr v6, v7

    .line 41
    sget v7, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    aget-char v5, v1, v5

    aput-char v5, v3, v7

    .line 42
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    aget-char v6, v1, v6

    aput-char v6, v3, v5

    goto :goto_1

    .line 43
    :cond_4
    sget v5, Lcom/appsflyer/internal/dt;->AFInAppEventParameterName:I

    mul-int v5, v5, v2

    sget v6, Lcom/appsflyer/internal/dt;->afErrorLog:I

    add-int/2addr v5, v6

    .line 44
    sget v6, Lcom/appsflyer/internal/dt;->AFInAppEventType:I

    mul-int v6, v6, v2

    sget v7, Lcom/appsflyer/internal/dt;->afDebugLog:I

    add-int/2addr v6, v7

    .line 45
    sget v7, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    aget-char v5, v1, v5

    aput-char v5, v3, v7

    .line 46
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/2addr v5, v4

    aget-char v6, v1, v6

    aput-char v6, v3, v5

    .line 47
    :goto_1
    sget v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    add-int/lit8 v5, v5, 0x2

    sput v5, Lcom/appsflyer/internal/dt;->AFKeystoreWrapper:I

    goto/16 :goto_0

    .line 48
    :cond_5
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v3}, Ljava/lang/String;-><init>([C)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 49
    monitor-exit v0

    throw p0
.end method

.method private declared-synchronized AFInAppEventType(Ljava/lang/String;Landroid/content/pm/PackageManager;)V
    .locals 6

    monitor-enter p0

    .line 17
    :try_start_0
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x1f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    .line 18
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v0

    const-string v1, "remote_debug_static_data"

    .line 19
    invoke-virtual {v0, v1}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    .line 20
    iget-object v3, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    invoke-interface {v3}, Ljava/util/Map;->clear()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz v2, :cond_0

    .line 21
    :try_start_1
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    new-instance p2, Lorg/json/JSONObject;

    invoke-direct {p2, v2}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-static {p2}, Lcom/appsflyer/internal/k;->AFInAppEventParameterName(Lorg/json/JSONObject;)Ljava/util/Map;

    move-result-object p2

    invoke-interface {p1, p2}, Ljava/util/Map;->putAll(Ljava/util/Map;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    goto :goto_0

    .line 22
    :cond_0
    :try_start_2
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v2

    const-string v3, "advertiserId"

    .line 23
    invoke-virtual {v0, v3}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, v2, Lcom/appsflyer/internal/ab;->afRDLog:Ljava/lang/String;

    iget-object v5, v2, Lcom/appsflyer/internal/ab;->afDebugLog:Ljava/lang/String;

    .line 24
    invoke-direct {p0, v3, v4, v5}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 25
    new-instance v3, Ljava/lang/StringBuilder;

    const-string v4, "6.6.1."

    invoke-direct {v3, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    sget-object v4, Lcom/appsflyer/internal/ab;->valueOf:Ljava/lang/String;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    .line 26
    invoke-virtual {v2}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v2

    invoke-interface {v2}, Lcom/appsflyer/internal/az;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v2

    .line 27
    iget-object v2, v2, Lcom/appsflyer/internal/cd;->AFKeystoreWrapper:Ljava/lang/String;

    const-string v4, "KSAppsFlyerId"

    .line 28
    invoke-virtual {v0, v4}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "uid"

    .line 29
    invoke-virtual {v0, v5}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    .line 30
    invoke-direct {p0, v3, v2, v4, v5}, Lcom/appsflyer/internal/aj;->AFInAppEventType(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/4 v2, 0x0

    .line 31
    :try_start_3
    invoke-virtual {p2, p1, v2}, Landroid/content/pm/PackageManager;->getPackageInfo(Ljava/lang/String;I)Landroid/content/pm/PackageInfo;

    move-result-object p2

    iget p2, p2, Landroid/content/pm/PackageInfo;->versionCode:I

    const-string v2, "channel"

    .line 32
    invoke-virtual {v0, v2}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "preInstallName"

    .line 33
    invoke-virtual {v0, v3}, Lcom/appsflyer/AppsFlyerProperties;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 34
    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p0, p1, p2, v2, v3}, Lcom/appsflyer/internal/aj;->values(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 35
    :try_start_4
    sget p1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 p1, p1, 0x69

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 p1, p1, 0x2

    .line 36
    :catchall_0
    new-instance p1, Lorg/json/JSONObject;

    iget-object p2, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    invoke-direct {p1, p2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Lcom/appsflyer/AppsFlyerProperties;->set(Ljava/lang/String;Ljava/lang/String;)V

    .line 37
    :catchall_1
    :goto_0
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string p2, "launch_counter"

    iget-object v0, p0, Lcom/appsflyer/internal/aj;->afInfoLog:Ljava/lang/String;

    invoke-interface {p1, p2, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    monitor-exit p0

    return-void

    :catchall_2
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method private declared-synchronized AFInAppEventType(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    monitor-enter p0

    .line 7
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "sdk_version"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x0

    const/4 v0, 0x1

    if-eqz p2, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    const/4 v1, 0x1

    :goto_0
    if-eq v1, v0, :cond_2

    .line 8
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    const/4 v1, 0x1

    :goto_1
    if-eq v1, v0, :cond_2

    .line 9
    iget-object v1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v2, "devkey"

    invoke-interface {v1, v2, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 10
    :try_start_1
    sget p2, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 p2, p2, 0x53

    rem-int/lit16 v1, p2, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 p2, p2, 0x2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :cond_2
    if-eqz p3, :cond_4

    .line 11
    :try_start_2
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p2

    const/16 v1, 0xc

    if-lez p2, :cond_3

    const/16 p2, 0xb

    goto :goto_2

    :cond_3
    const/16 p2, 0xc

    :goto_2
    if-eq p2, v1, :cond_4

    .line 12
    iget-object p2, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "originalAppsFlyerId"

    invoke-interface {p2, v1, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_4
    if-eqz p4, :cond_7

    .line 13
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    if-lez p2, :cond_7

    .line 14
    :try_start_3
    sget p2, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 p2, p2, 0x5

    rem-int/lit16 p3, p2, 0x80

    sput p3, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 p2, p2, 0x2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    if-eqz p2, :cond_5

    goto :goto_3

    :cond_5
    const/4 p1, 0x1

    :goto_3
    if-eqz p1, :cond_6

    .line 15
    :try_start_4
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string p2, "uid"

    invoke-interface {p1, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_4

    :cond_6
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string p2, "uid"

    invoke-interface {p1, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x0

    invoke-super {p1}, Ljava/lang/Object;->hashCode()I
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    goto :goto_4

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1

    :cond_7
    :goto_4
    monitor-exit p0

    return-void

    .line 16
    :catchall_1
    monitor-exit p0

    return-void
.end method

.method private static AFKeystoreWrapper(Ljava/lang/String;[Ljava/lang/StackTraceElement;)[Ljava/lang/String;
    .locals 5

    .line 15
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x4f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    const/4 v1, 0x2

    rem-int/2addr v0, v1

    const/16 v0, 0x58

    if-nez p1, :cond_0

    const/16 v2, 0x4a

    goto :goto_0

    :cond_0
    const/16 v2, 0x58

    :goto_0
    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eq v2, v0, :cond_1

    sget p1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 p1, p1, 0x77

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/2addr p1, v1

    new-array p1, v4, [Ljava/lang/String;

    aput-object p0, p1, v3

    return-object p1

    .line 16
    :cond_1
    array-length v0, p1

    add-int/2addr v0, v4

    new-array v0, v0, [Ljava/lang/String;

    .line 17
    aput-object p0, v0, v3

    .line 18
    :goto_1
    array-length p0, p1

    if-ge v4, p0, :cond_2

    const/4 p0, 0x2

    goto :goto_2

    :cond_2
    const/4 p0, 0x5

    :goto_2
    if-eq p0, v1, :cond_3

    return-object v0

    .line 19
    :cond_3
    aget-object p0, p1, v4

    invoke-virtual {p0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    aput-object p0, v0, v4

    add-int/lit8 v4, v4, 0x1

    .line 20
    sget p0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 p0, p0, 0x21

    rem-int/lit16 v2, p0, 0x80

    sput v2, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/2addr p0, v1

    goto :goto_1
.end method

.method private AFLogger()Z
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/appsflyer/internal/aj;->afRDLog:Z

    const/16 v1, 0x19

    if-eqz v0, :cond_0

    const/16 v0, 0x19

    goto :goto_0

    :cond_0
    const/16 v0, 0x1f

    :goto_0
    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    goto :goto_2

    :cond_1
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0xb

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    iget-boolean v0, p0, Lcom/appsflyer/internal/aj;->valueOf:Z

    if-nez v0, :cond_4

    iget-boolean v0, p0, Lcom/appsflyer/internal/aj;->AFLogger:Z

    const/16 v1, 0x45

    if-eqz v0, :cond_2

    const/16 v0, 0x45

    goto :goto_1

    :cond_2
    const/16 v0, 0x42

    :goto_1
    if-eq v0, v1, :cond_4

    :goto_2
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    if-nez v0, :cond_3

    const/16 v0, 0x1b

    :try_start_0
    div-int/2addr v0, v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v2

    :catchall_0
    move-exception v0

    throw v0

    :cond_3
    return v2

    :cond_4
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x29

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-eqz v0, :cond_5

    const/4 v2, 0x1

    :cond_5
    if-eq v2, v1, :cond_6

    return v1

    :cond_6
    const/4 v0, 0x0

    :try_start_1
    array-length v0, v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    return v1

    :catchall_1
    move-exception v0

    throw v0
.end method

.method private declared-synchronized afDebugLog()Ljava/util/Map;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x71

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "data"

    iget-object v2, p0, Lcom/appsflyer/internal/aj;->AFInAppEventType:Ljava/util/List;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-direct {p0}, Lcom/appsflyer/internal/aj;->afInfoLog()V

    .line 4
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    sget v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v1, v1, 0x7

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v1, v1, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/16 v2, 0xd

    if-eqz v1, :cond_0

    const/16 v1, 0x1b

    goto :goto_0

    :cond_0
    const/16 v1, 0xd

    :goto_0
    if-eq v1, v2, :cond_1

    const/16 v1, 0x46

    :try_start_1
    div-int/lit8 v1, v1, 0x0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_1
    monitor-exit p0

    return-object v0

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private declared-synchronized afInfoLog()V
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/aj;->AFInAppEventType:Ljava/util/List;

    const/4 v0, 0x0

    .line 2
    iput v0, p0, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName:I

    sget v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v1, v1, 0x5

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v1, v1, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v1, :cond_0

    const/4 v0, 0x1

    :cond_0
    if-eqz v0, :cond_1

    const/4 v0, 0x0

    :try_start_1
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    :try_start_2
    throw v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_1
    monitor-exit p0

    return-void

    :catchall_1
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private declared-synchronized valueOf(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 8

    monitor-enter p0

    .line 3
    :try_start_0
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x15

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 4
    :try_start_1
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "\u0001\u0002\u0000\u0005v"

    const-string v2, ""

    const-string v3, ""

    const/4 v4, 0x0

    invoke-static {v2, v3, v4}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;Ljava/lang/CharSequence;I)I

    move-result v2

    rsub-int/lit8 v2, v2, 0x12

    int-to-byte v2, v2

    invoke-static {}, Landroid/os/Process;->getElapsedCpuTime()J

    move-result-wide v3

    const-wide/16 v5, 0x0

    cmp-long v7, v3, v5

    rsub-int/lit8 v3, v7, 0x6

    invoke-static {v1, v2, v3}, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName(Ljava/lang/String;BI)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "model"

    sget-object v2, Landroid/os/Build;->MODEL:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "platform"

    const-string v2, "Android"

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 7
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "platform_version"

    sget-object v2, Landroid/os/Build$VERSION;->RELEASE:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    if-eqz p1, :cond_1

    .line 8
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    const/16 v1, 0x5c

    if-lez v0, :cond_0

    const/16 v0, 0x19

    goto :goto_0

    :cond_0
    const/16 v0, 0x5c

    :goto_0
    if-eq v0, v1, :cond_1

    .line 9
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "advertiserId"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :try_start_2
    sget p1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 p1, p1, 0x47

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 p1, p1, 0x2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_1
    if-eqz p2, :cond_4

    .line 11
    :try_start_3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    const/16 v0, 0x22

    if-lez p1, :cond_2

    const/16 p1, 0x22

    goto :goto_1

    :cond_2
    const/16 p1, 0x8

    :goto_1
    if-eq p1, v0, :cond_3

    goto :goto_2

    .line 12
    :cond_3
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v0, "imei"

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_4
    :goto_2
    if-eqz p3, :cond_6

    .line 13
    :try_start_4
    sget p1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 p1, p1, 0x2f

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 p1, p1, 0x2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    if-nez p1, :cond_5

    :try_start_5
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p1

    const/4 p2, 0x0

    invoke-super {p2}, Ljava/lang/Object;->hashCode()I

    if-lez p1, :cond_6

    goto :goto_3

    .line 14
    :cond_5
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_6

    .line 15
    :goto_3
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string p2, "android_id"

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :cond_6
    monitor-exit p0

    return-void

    .line 16
    :catchall_0
    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method private varargs declared-synchronized valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V
    .locals 3

    monitor-enter p0

    .line 18
    :try_start_0
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    const/16 v1, 0x57

    add-int/2addr v0, v1

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    .line 19
    invoke-direct {p0}, Lcom/appsflyer/internal/aj;->AFLogger()Z

    move-result v0

    const/16 v2, 0x14

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/16 v1, 0x14

    :goto_0
    if-eq v1, v2, :cond_5

    .line 20
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x3

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x12

    if-eqz v0, :cond_1

    const/16 v0, 0x12

    goto :goto_1

    :cond_1
    const/16 v0, 0x28

    :goto_1
    const v2, 0x18000

    if-eq v0, v1, :cond_2

    .line 21
    iget v0, p0, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName:I

    if-lt v0, v2, :cond_3

    goto/16 :goto_3

    .line 22
    :cond_2
    iget v0, p0, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    const/4 v1, 0x0

    :try_start_1
    array-length v1, v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-lt v0, v2, :cond_3

    goto/16 :goto_3

    .line 23
    :cond_3
    :try_start_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-string v2, ", "

    .line 24
    invoke-static {v2, p3}, Landroid/text/TextUtils;->join(Ljava/lang/CharSequence;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    if-eqz p1, :cond_4

    .line 25
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    move-result-wide v0

    invoke-virtual {v2, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " _/AppsFlyer_6.6.1 ["

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "] "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    goto :goto_2

    .line 26
    :cond_4
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Thread;->getId()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v0, " "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "/AppsFlyer_6.6.1 "

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    .line 27
    :goto_2
    iget-object p2, p0, Lcom/appsflyer/internal/aj;->AFInAppEventType:Ljava/util/List;

    invoke-interface {p2, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 28
    iget p2, p0, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName:I

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result p1

    shl-int/lit8 p1, p1, 0x1

    add-int/2addr p2, p1

    iput p2, p0, Lcom/appsflyer/internal/aj;->AFInAppEventParameterName:I
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    monitor-exit p0

    return-void

    .line 29
    :catchall_0
    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    :try_start_3
    throw p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    :cond_5
    :goto_3
    monitor-exit p0

    return-void

    :catchall_2
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public static values()Lcom/appsflyer/internal/aj;
    .locals 2
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    .line 1
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x5b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    sget-object v0, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper:Lcom/appsflyer/internal/aj;

    if-nez v0, :cond_0

    .line 3
    new-instance v0, Lcom/appsflyer/internal/aj;

    invoke-direct {v0}, Lcom/appsflyer/internal/aj;-><init>()V

    sput-object v0, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper:Lcom/appsflyer/internal/aj;

    .line 4
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x3f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    :cond_0
    sget-object v0, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper:Lcom/appsflyer/internal/aj;

    return-object v0
.end method

.method private declared-synchronized values(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 5

    monitor-enter p0

    .line 5
    :try_start_0
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    const/16 v1, 0x23

    add-int/2addr v0, v1

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v0, :cond_1

    .line 6
    :try_start_1
    invoke-super {v3}, Ljava/lang/Object;->hashCode()I

    if-eqz p1, :cond_0

    const/16 v0, 0x23

    goto :goto_0

    :cond_0
    const/16 v0, 0x62

    :goto_0
    if-eq v0, v1, :cond_2

    goto :goto_2

    :cond_1
    if-eqz p1, :cond_5

    :cond_2
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v0

    if-lez v0, :cond_3

    const/4 v0, 0x0

    goto :goto_1

    :cond_3
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_4

    goto :goto_2

    .line 7
    :cond_4
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v1, "app_id"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 8
    :try_start_2
    sget p1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/2addr p1, v4

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 p1, p1, 0x2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_5
    :goto_2
    if-eqz p2, :cond_6

    .line 9
    :try_start_3
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_6

    .line 10
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string v0, "app_version"

    invoke-interface {p1, v0, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :cond_6
    if-eqz p3, :cond_9

    .line 11
    :try_start_4
    sget p1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 p1, p1, 0x31

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 p1, p1, 0x2
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    const/16 p2, 0x51

    if-nez p1, :cond_7

    const/16 p1, 0x51

    goto :goto_3

    :cond_7
    const/16 p1, 0x63

    :goto_3
    if-eq p1, p2, :cond_8

    .line 12
    :try_start_5
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_9

    goto :goto_4

    .line 13
    :cond_8
    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p1

    invoke-super {v3}, Ljava/lang/Object;->hashCode()I

    if-lez p1, :cond_9

    .line 14
    :goto_4
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string p2, "channel"

    invoke-interface {p1, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_0

    :cond_9
    if-eqz p4, :cond_a

    const/4 p1, 0x0

    goto :goto_5

    :cond_a
    const/4 p1, 0x1

    :goto_5
    if-eq p1, v4, :cond_e

    .line 15
    :try_start_6
    sget p1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 p1, p1, 0x5

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 p1, p1, 0x2
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    if-nez p1, :cond_b

    :try_start_7
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p1

    array-length p2, v3

    if-lez p1, :cond_e

    goto :goto_7

    .line 16
    :cond_b
    invoke-virtual {p4}, Ljava/lang/String;->length()I

    move-result p1

    if-lez p1, :cond_c

    goto :goto_6

    :cond_c
    const/4 v2, 0x1

    :goto_6
    if-eqz v2, :cond_d

    goto :goto_8

    .line 17
    :cond_d
    :goto_7
    iget-object p1, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    const-string p2, "preInstall"

    invoke-interface {p1, p2, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_0

    goto :goto_8

    .line 18
    :catchall_0
    monitor-exit p0

    return-void

    .line 19
    :cond_e
    :goto_8
    monitor-exit p0

    return-void

    :catchall_1
    move-exception p1

    monitor-exit p0

    throw p1
.end method


# virtual methods
.method final declared-synchronized AFInAppEventParameterName()V
    .locals 4

    monitor-enter p0

    :try_start_0
    const-string v0, "r_debugging_off"

    .line 1
    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string v2, "yyyy-MM-dd HH:mm:ssZ"

    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-direct {v1, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    new-array v3, v2, [Ljava/lang/String;

    invoke-direct {p0, v0, v1, v3}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    .line 2
    iput-boolean v2, p0, Lcom/appsflyer/internal/aj;->AFLogger:Z

    .line 3
    iput-boolean v2, p0, Lcom/appsflyer/internal/aj;->valueOf:Z

    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x65

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final AFInAppEventParameterName(Ljava/lang/String;Ljava/lang/String;)V
    .locals 4

    .line 12
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x2b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0xc

    if-nez v0, :cond_0

    const/16 v0, 0x8

    goto :goto_0

    :cond_0
    const/16 v0, 0xc

    :goto_0
    const-string v2, "server_request"

    const/4 v3, 0x0

    if-eq v0, v1, :cond_1

    new-array v0, v3, [Ljava/lang/String;

    aput-object p2, v0, v3

    invoke-direct {p0, v2, p1, v0}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    aput-object p2, v0, v3

    invoke-direct {p0, v2, p1, v0}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    :goto_1
    sget p1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 p1, p1, 0x47

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 p1, p1, 0x2

    return-void
.end method

.method public final AFInAppEventParameterName(Ljava/lang/Throwable;)V
    .locals 5

    .line 4
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x3d

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    .line 5
    invoke-virtual {p1}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v0

    .line 6
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    if-nez v0, :cond_0

    const/4 v3, 0x0

    goto :goto_0

    :cond_0
    const/4 v3, 0x1

    :goto_0
    if-eq v3, v2, :cond_1

    .line 7
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    goto :goto_1

    :cond_1
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    .line 8
    sget v3, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v3, v3, 0x23

    rem-int/lit16 v4, v3, 0x80

    sput v4, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v3, v3, 0x2

    :goto_1
    const/16 v3, 0x5a

    if-nez v0, :cond_2

    const/16 v4, 0x5a

    goto :goto_2

    :cond_2
    const/4 v4, 0x6

    :goto_2
    if-eq v4, v3, :cond_3

    .line 9
    invoke-virtual {v0}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    goto :goto_3

    :cond_3
    invoke-virtual {p1}, Ljava/lang/Throwable;->getStackTrace()[Ljava/lang/StackTraceElement;

    move-result-object p1

    .line 10
    :goto_3
    invoke-static {v2, p1}, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper(Ljava/lang/String;[Ljava/lang/StackTraceElement;)[Ljava/lang/String;

    move-result-object p1

    const-string v0, "exception"

    .line 11
    invoke-direct {p0, v0, v1, p1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    return-void
.end method

.method final declared-synchronized AFInAppEventType()V
    .locals 3

    monitor-enter p0

    .line 2
    :try_start_0
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x27

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v1, 0x1

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    .line 3
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 4
    sput-object v2, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper:Lcom/appsflyer/internal/aj;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    array-length v0, v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception v0

    :try_start_2
    throw v0

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/appsflyer/internal/aj;->values:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->clear()V

    .line 6
    sput-object v2, Lcom/appsflyer/internal/aj;->AFKeystoreWrapper:Lcom/appsflyer/internal/aj;

    :goto_1
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0xd

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/16 v1, 0x1b

    if-nez v0, :cond_2

    const/16 v0, 0x1b

    goto :goto_2

    :cond_2
    const/16 v0, 0x34

    :goto_2
    if-eq v0, v1, :cond_3

    monitor-exit p0

    return-void

    :cond_3
    :try_start_3
    array-length v0, v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    monitor-exit p0

    return-void

    :catchall_1
    move-exception v0

    :try_start_4
    throw v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method final declared-synchronized AFInAppEventType(Ljava/lang/String;)V
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x67

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x55

    if-nez v0, :cond_0

    const/16 v0, 0x55

    goto :goto_0

    :cond_0
    const/16 v0, 0x4e

    :goto_0
    const/4 v2, 0x0

    if-eq v0, v1, :cond_1

    iput-object p1, p0, Lcom/appsflyer/internal/aj;->afInfoLog:Ljava/lang/String;

    goto :goto_1

    :cond_1
    iput-object p1, p0, Lcom/appsflyer/internal/aj;->afInfoLog:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    :try_start_1
    array-length p1, v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :goto_1
    :try_start_2
    sget p1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 p1, p1, 0x5b

    rem-int/lit16 v0, p1, 0x80

    sput v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 p1, p1, 0x2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/4 v0, 0x5

    if-eqz p1, :cond_2

    const/4 p1, 0x5

    goto :goto_2

    :cond_2
    const/16 p1, 0x58

    :goto_2
    if-eq p1, v0, :cond_3

    monitor-exit p0

    return-void

    :cond_3
    :try_start_3
    array-length p1, v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    :try_start_4
    throw p1

    :catchall_1
    move-exception p1

    throw p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    :catchall_2
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method final declared-synchronized AFKeystoreWrapper()V
    .locals 2

    monitor-enter p0

    .line 21
    :try_start_0
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x21

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x0

    .line 22
    iput-boolean v0, p0, Lcom/appsflyer/internal/aj;->valueOf:Z

    .line 23
    invoke-direct {p0}, Lcom/appsflyer/internal/aj;->afInfoLog()V

    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x25

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final AFKeystoreWrapper(Ljava/lang/String;ILjava/lang/String;)V
    .locals 5

    .line 13
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x63

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    const/4 v1, 0x2

    rem-int/2addr v0, v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    const-string v4, "server_response"

    if-eqz v0, :cond_1

    new-array v0, v1, [Ljava/lang/String;

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    aput-object p2, v0, v2

    aput-object p3, v0, v3

    invoke-direct {p0, v4, p1, v0}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    new-array v0, v1, [Ljava/lang/String;

    invoke-static {p2}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p2

    aput-object p2, v0, v3

    aput-object p3, v0, v2

    invoke-direct {p0, v4, p1, v0}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method final AFKeystoreWrapper(Ljava/lang/String;Landroid/content/pm/PackageManager;)V
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x77

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    .line 2
    :try_start_0
    invoke-direct {p0, p1, p2}, Lcom/appsflyer/internal/aj;->AFInAppEventType(Ljava/lang/String;Landroid/content/pm/PackageManager;)V

    .line 3
    invoke-direct {p0}, Lcom/appsflyer/internal/aj;->afDebugLog()Ljava/util/Map;

    move-result-object p1

    .line 4
    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object p2

    .line 5
    invoke-virtual {p2}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object p2

    .line 6
    invoke-interface {p2}, Lcom/appsflyer/internal/az;->AFInAppEventParameterName()Lcom/appsflyer/internal/ba;

    move-result-object p2

    .line 7
    invoke-virtual {p2, p1}, Lcom/appsflyer/internal/ba;->AFInAppEventParameterName(Ljava/util/Map;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    const/4 p2, 0x0

    .line 8
    iget-object v0, p1, Lcom/appsflyer/internal/bb;->AFInAppEventParameterName:Ljava/util/concurrent/atomic/AtomicBoolean;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->getAndSet(Z)Z

    move-result v0

    if-nez v0, :cond_0

    .line 9
    iget-object v0, p1, Lcom/appsflyer/internal/bb;->valueOf:Ljava/util/concurrent/ExecutorService;

    new-instance v1, Lcom/appsflyer/internal/bb$2;

    invoke-direct {v1, p1, p2}, Lcom/appsflyer/internal/bb$2;-><init>(Lcom/appsflyer/internal/bb;Lcom/appsflyer/internal/bf;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 10
    sget p1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 p1, p1, 0x29

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 p1, p1, 0x2

    return-void

    .line 11
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "Http call is already executed"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    .line 12
    invoke-static {p1}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/Throwable;)V

    return-void
.end method

.method public final AFKeystoreWrapper(Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    .line 14
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x6b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x1

    new-array v1, v0, [Ljava/lang/String;

    const/4 v2, 0x0

    aput-object p2, v1, v2

    const/4 p2, 0x0

    invoke-direct {p0, p2, p1, v1}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    sget p1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 p1, p1, 0x3f

    rem-int/lit16 v1, p1, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 p1, p1, 0x2

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    if-eqz v0, :cond_1

    :try_start_0
    array-length p1, p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_1
    return-void
.end method

.method final afErrorLog()Z
    .locals 4

    .line 1
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x9

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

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

    iget-boolean v0, p0, Lcom/appsflyer/internal/aj;->AFLogger:Z

    goto :goto_1

    :cond_1
    iget-boolean v0, p0, Lcom/appsflyer/internal/aj;->AFLogger:Z

    const/4 v1, 0x0

    :try_start_0
    array-length v1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_1
    sget v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v1, v1, 0x55

    rem-int/lit16 v3, v1, 0x80

    sput v3, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v1, v1, 0x2

    const/16 v3, 0x4b

    if-eqz v1, :cond_2

    const/16 v1, 0x51

    goto :goto_2

    :cond_2
    const/16 v1, 0x4b

    :goto_2
    if-eq v1, v3, :cond_3

    const/16 v1, 0x43

    :try_start_1
    div-int/2addr v1, v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return v0

    :catchall_0
    move-exception v0

    throw v0

    :cond_3
    return v0

    :catchall_1
    move-exception v0

    throw v0
.end method

.method final afRDLog()V
    .locals 2

    .line 1
    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x69

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    const/4 v0, 0x0

    iput-boolean v0, p0, Lcom/appsflyer/internal/aj;->afRDLog:Z

    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x1f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    return-void
.end method

.method final declared-synchronized valueOf()V
    .locals 4

    monitor-enter p0

    const/4 v0, 0x1

    .line 1
    :try_start_0
    iput-boolean v0, p0, Lcom/appsflyer/internal/aj;->AFLogger:Z

    const-string v0, "r_debugging_on"

    .line 2
    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string v2, "yyyy-MM-dd HH:mm:ssZ"

    sget-object v3, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-direct {v1, v2, v3}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/text/Format;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Ljava/lang/String;

    invoke-direct {p0, v0, v1, v2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    sget v0, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    add-int/lit8 v0, v0, 0x45

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method final varargs valueOf(Ljava/lang/String;[Ljava/lang/String;)V
    .locals 2

    .line 17
    sget v0, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 v0, v0, 0x75

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 v0, v0, 0x2

    const-string v0, "public_api_call"

    invoke-direct {p0, v0, p1, p2}, Lcom/appsflyer/internal/aj;->valueOf(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)V

    sget p1, Lcom/appsflyer/internal/aj;->afWarnLog:I

    add-int/lit8 p1, p1, 0xf

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/aj;->AFVersionDeclaration:I

    rem-int/lit8 p1, p1, 0x2

    const/4 p2, 0x0

    if-nez p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eqz p1, :cond_1

    const/16 p1, 0x1e

    :try_start_0
    div-int/2addr p1, p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-void

    :catchall_0
    move-exception p1

    throw p1

    :cond_1
    return-void
.end method

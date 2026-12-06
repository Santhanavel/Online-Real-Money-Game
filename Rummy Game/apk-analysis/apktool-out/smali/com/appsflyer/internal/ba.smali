.class public final Lcom/appsflyer/internal/ba;
.super Ljava/lang/Object;
.source ""


# static fields
.field private static AFInAppEventParameterName:Ljava/lang/String; = null

.field private static AFInAppEventType:Ljava/lang/String; = null

.field private static AFKeystoreWrapper:Ljava/lang/String; = null

.field private static AFLogger$LogLevel:[S = null

.field private static AFVersionDeclaration:I = 0x0

.field private static afErrorLog:I = 0x0

.field private static afRDLog:I = 0x0

.field private static afWarnLog:I = 0x1

.field private static getLevel:I

.field private static init:[B

.field private static valueOf:Ljava/lang/String;

.field private static values:Ljava/lang/String;


# instance fields
.field private final AFLogger:Lcom/appsflyer/AppsFlyerProperties;

.field private final afDebugLog:Lcom/appsflyer/internal/z;

.field private final afInfoLog:Lcom/appsflyer/internal/au;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    invoke-static {}, Lcom/appsflyer/internal/ba;->AFInAppEventType()V

    const-string v0, "https://%smonitorsdk.%s/remote-debug?app_id="

    .line 1
    sput-object v0, Lcom/appsflyer/internal/ba;->AFInAppEventParameterName:Ljava/lang/String;

    const-string v0, "https://cdn-settings.appsflyersdk.com/android/v1/%s/settings"

    .line 2
    sput-object v0, Lcom/appsflyer/internal/ba;->AFInAppEventType:Ljava/lang/String;

    const-string v0, "https://cdn-testsettings.appsflyersdk.com/android/v1/%s/settings"

    .line 3
    sput-object v0, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper:Ljava/lang/String;

    const-string v0, "https://%sgcdsdk.%s/install_data/v4.0/"

    .line 4
    sput-object v0, Lcom/appsflyer/internal/ba;->values:Ljava/lang/String;

    const-string v0, "https://%sonelink.%s/shortlink-sdk/v2"

    .line 5
    sput-object v0, Lcom/appsflyer/internal/ba;->valueOf:Ljava/lang/String;

    sget v0, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 v0, v0, 0x2f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    return-void
.end method

.method public constructor <init>(Lcom/appsflyer/internal/z;Lcom/appsflyer/internal/au;Lcom/appsflyer/AppsFlyerProperties;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/appsflyer/internal/ba;->afDebugLog:Lcom/appsflyer/internal/z;

    .line 3
    iput-object p2, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 4
    iput-object p3, p0, Lcom/appsflyer/internal/ba;->AFLogger:Lcom/appsflyer/AppsFlyerProperties;

    return-void
.end method

.method private AFInAppEventParameterName()Z
    .locals 4

    .line 12
    iget-object v0, p0, Lcom/appsflyer/internal/ba;->AFLogger:Lcom/appsflyer/AppsFlyerProperties;

    const-string v1, "http_cache"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lcom/appsflyer/AppsFlyerProperties;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    :goto_0
    if-eq v0, v2, :cond_3

    sget v0, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 v0, v0, 0x4d

    rem-int/lit16 v3, v0, 0x80

    sput v3, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v3, 0x51

    if-nez v0, :cond_1

    const/16 v0, 0x25

    goto :goto_1

    :cond_1
    const/16 v0, 0x51

    :goto_1
    if-eq v0, v3, :cond_2

    return v1

    :cond_2
    return v2

    :cond_3
    sget v0, Lcom/appsflyer/internal/ba;->afWarnLog:I

    add-int/lit8 v0, v0, 0x33

    rem-int/lit16 v2, v0, 0x80

    sput v2, Lcom/appsflyer/internal/ba;->getLevel:I

    rem-int/lit8 v0, v0, 0x2

    if-eqz v0, :cond_4

    const/4 v0, 0x0

    :try_start_0
    invoke-super {v0}, Ljava/lang/Object;->hashCode()I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return v1

    :catchall_0
    move-exception v0

    throw v0

    :cond_4
    return v1
.end method

.method private AFInAppEventType(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;)Lcom/appsflyer/internal/bb;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/appsflyer/internal/aa;",
            "Lcom/appsflyer/internal/bi<",
            "TT;>;)",
            "Lcom/appsflyer/internal/bb<",
            "TT;>;"
        }
    .end annotation

    .line 9
    sget v0, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 v0, v0, 0x13

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/lit8 v0, v0, 0x2

    const/16 v1, 0x54

    if-nez v0, :cond_0

    const/16 v0, 0x54

    goto :goto_0

    :cond_0
    const/16 v0, 0x4d

    :goto_0
    if-eq v0, v1, :cond_1

    .line 10
    invoke-direct {p0}, Lcom/appsflyer/internal/ba;->AFInAppEventParameterName()Z

    move-result v0

    .line 11
    invoke-direct {p0, p1, p2, v0}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;Z)Lcom/appsflyer/internal/bb;

    move-result-object p1

    goto :goto_1

    .line 12
    :cond_1
    invoke-direct {p0}, Lcom/appsflyer/internal/ba;->AFInAppEventParameterName()Z

    move-result v0

    .line 13
    invoke-direct {p0, p1, p2, v0}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;Z)Lcom/appsflyer/internal/bb;

    move-result-object p1

    const/4 p2, 0x0

    :try_start_0
    array-length p2, p2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :goto_1
    return-object p1

    :catchall_0
    move-exception p1

    throw p1
.end method

.method private AFInAppEventType(Ljava/util/Map;)Ljava/util/Map;
    .locals 5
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

    .line 14
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0, p1}, Ljava/util/HashMap;-><init>(Ljava/util/Map;)V

    .line 15
    iget-object p1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 16
    iget-object p1, p1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 17
    iget-object p1, p1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 18
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "app_id"

    .line 19
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    invoke-static {}, Lcom/appsflyer/internal/au;->AFKeystoreWrapper()Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x0

    if-eqz p1, :cond_2

    .line 21
    sget v2, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 v2, v2, 0x3d

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/lit8 v2, v2, 0x2

    if-nez v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    const-string v3, "cuid"

    if-eqz v2, :cond_1

    invoke-interface {v0, v3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :try_start_0
    array-length p1, v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    move-exception p1

    throw p1

    .line 22
    :cond_1
    invoke-interface {v0, v3, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 24
    iget-object p1, p1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 25
    iget-object p1, p1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 26
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 27
    invoke-static {p1, v2}, Lcom/appsflyer/internal/ad;->AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "app_version_name"

    .line 28
    invoke-interface {v0, v2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 29
    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    .line 30
    iget-object v2, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 31
    iget-object v2, v2, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 32
    iget-object v2, v2, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 33
    new-instance v3, Ljava/util/HashMap;

    invoke-direct {v3}, Ljava/util/HashMap;-><init>()V

    invoke-static {v2, v3}, Lcom/appsflyer/internal/aa;->AFInAppEventParameterName(Landroid/content/Context;Ljava/util/Map;)Lcom/appsflyer/internal/g;

    move-result-object v2

    const/16 v3, 0x24

    if-eqz v2, :cond_3

    const/16 v4, 0x24

    goto :goto_2

    :cond_3
    const/16 v4, 0x3e

    :goto_2
    if-eq v4, v3, :cond_4

    goto :goto_3

    .line 34
    :cond_4
    sget v1, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 v1, v1, 0x1f

    rem-int/lit16 v3, v1, 0x80

    sput v3, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/lit8 v1, v1, 0x2

    .line 35
    iget-object v1, v2, Lcom/appsflyer/internal/g;->AFInAppEventType:Ljava/lang/String;

    :goto_3
    const/16 v2, 0x2c

    if-eqz v1, :cond_5

    const/16 v3, 0x5b

    goto :goto_4

    :cond_5
    const/16 v3, 0x2c

    :goto_4
    if-eq v3, v2, :cond_6

    const-string v2, "advertising_id"

    .line 36
    invoke-interface {p1, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    :cond_6
    iget-object v1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 38
    new-instance v2, Ljava/lang/ref/WeakReference;

    .line 39
    iget-object v1, v1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 40
    iget-object v1, v1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 41
    invoke-direct {v2, v1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {v2}, Lcom/appsflyer/internal/ag;->values(Ljava/lang/ref/WeakReference;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "appsflyer_id"

    .line 42
    invoke-interface {p1, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 43
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    sget v2, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "os_version"

    invoke-interface {p1, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 44
    sget-object v1, Lcom/appsflyer/internal/ab;->AFInAppEventType:Ljava/lang/String;

    const-string v2, "sdk_version"

    invoke-interface {p1, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "device_data"

    .line 45
    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method static AFInAppEventType()V
    .locals 1

    const v0, 0x793e8a41

    sput v0, Lcom/appsflyer/internal/ba;->afErrorLog:I

    const/16 v0, 0xb

    sput v0, Lcom/appsflyer/internal/ba;->afRDLog:I

    const v0, 0x7ad1c1d

    sput v0, Lcom/appsflyer/internal/ba;->AFVersionDeclaration:I

    const/16 v0, 0x11

    new-array v0, v0, [B

    fill-array-data v0, :array_0

    sput-object v0, Lcom/appsflyer/internal/ba;->init:[B

    return-void

    :array_0
    .array-data 1
        0x46t
        0x50t
        0x54t
        0x66t
        0x46t
        0x5at
        0x51t
        0x69t
        0x79t
        0x1at
        0x78t
        0x4t
        0x1bt
        -0x3t
        0x1et
        0x0t
        0x0t
    .end array-data
.end method

.method private AFKeystoreWrapper(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;Z)Lcom/appsflyer/internal/bb;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/appsflyer/internal/aa;",
            "Lcom/appsflyer/internal/bi<",
            "TT;>;Z)",
            "Lcom/appsflyer/internal/bb<",
            "TT;>;"
        }
    .end annotation

    .line 39
    iput-boolean p3, p1, Lcom/appsflyer/internal/aa;->afErrorLog:Z

    .line 40
    iget-object p3, p0, Lcom/appsflyer/internal/ba;->afDebugLog:Lcom/appsflyer/internal/z;

    .line 41
    new-instance v0, Lcom/appsflyer/internal/bb;

    iget-object v1, p3, Lcom/appsflyer/internal/z;->AFInAppEventParameterName:Ljava/util/concurrent/ExecutorService;

    iget-object p3, p3, Lcom/appsflyer/internal/z;->AFInAppEventType:Lcom/appsflyer/internal/bd;

    invoke-direct {v0, p1, v1, p3, p2}, Lcom/appsflyer/internal/bb;-><init>(Lcom/appsflyer/internal/aa;Ljava/util/concurrent/ExecutorService;Lcom/appsflyer/internal/bd;Lcom/appsflyer/internal/bi;)V

    sget p1, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 p1, p1, 0x35

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/lit8 p1, p1, 0x2

    return-object v0
.end method

.method private static AFKeystoreWrapper(SIIBI)Ljava/lang/String;
    .locals 6

    .line 42
    sget-object v0, Lcom/appsflyer/internal/ds;->afDebugLog:Ljava/lang/Object;

    monitor-enter v0

    .line 43
    :try_start_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    .line 44
    sget v2, Lcom/appsflyer/internal/ba;->afRDLog:I

    add-int/2addr p4, v2

    const/4 v2, -0x1

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-ne p4, v2, :cond_0

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    :goto_0
    if-eqz v2, :cond_2

    .line 45
    sget-object p4, Lcom/appsflyer/internal/ba;->init:[B

    if-eqz p4, :cond_1

    .line 46
    sget-object p4, Lcom/appsflyer/internal/ba;->init:[B

    sget v5, Lcom/appsflyer/internal/ba;->afErrorLog:I

    add-int/2addr v5, p1

    aget-byte p4, p4, v5

    sget v5, Lcom/appsflyer/internal/ba;->afRDLog:I

    add-int/2addr p4, v5

    int-to-byte p4, p4

    goto :goto_1

    .line 47
    :cond_1
    sget-object p4, Lcom/appsflyer/internal/ba;->AFLogger$LogLevel:[S

    sget v5, Lcom/appsflyer/internal/ba;->afErrorLog:I

    add-int/2addr v5, p1

    aget-short p4, p4, v5

    sget v5, Lcom/appsflyer/internal/ba;->afRDLog:I

    add-int/2addr p4, v5

    int-to-short p4, p4

    :cond_2
    :goto_1
    if-lez p4, :cond_5

    add-int/2addr p1, p4

    add-int/lit8 p1, p1, -0x2

    .line 48
    sget v5, Lcom/appsflyer/internal/ba;->afErrorLog:I

    add-int/2addr p1, v5

    if-eqz v2, :cond_3

    const/4 v3, 0x1

    :cond_3
    add-int/2addr p1, v3

    sput p1, Lcom/appsflyer/internal/ds;->valueOf:I

    .line 49
    sput-byte p3, Lcom/appsflyer/internal/ds;->values:B

    .line 50
    sget p1, Lcom/appsflyer/internal/ba;->AFVersionDeclaration:I

    add-int/2addr p2, p1

    int-to-char p1, p2

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    .line 51
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 52
    sget-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventType:C

    .line 53
    sput v4, Lcom/appsflyer/internal/ds;->AFKeystoreWrapper:I

    :goto_2
    sget p1, Lcom/appsflyer/internal/ds;->AFKeystoreWrapper:I

    if-ge p1, p4, :cond_5

    .line 54
    sget-object p1, Lcom/appsflyer/internal/ba;->init:[B

    if-eqz p1, :cond_4

    .line 55
    sget-object p1, Lcom/appsflyer/internal/ba;->init:[B

    sget p2, Lcom/appsflyer/internal/ds;->valueOf:I

    add-int/lit8 p3, p2, -0x1

    sput p3, Lcom/appsflyer/internal/ds;->valueOf:I

    aget-byte p1, p1, p2

    .line 56
    sget-char p2, Lcom/appsflyer/internal/ds;->AFInAppEventType:C

    add-int/2addr p1, p0

    int-to-byte p1, p1

    sget-byte p3, Lcom/appsflyer/internal/ds;->values:B

    xor-int/2addr p1, p3

    add-int/2addr p2, p1

    int-to-char p1, p2

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    goto :goto_3

    .line 57
    :cond_4
    sget-object p1, Lcom/appsflyer/internal/ba;->AFLogger$LogLevel:[S

    sget p2, Lcom/appsflyer/internal/ds;->valueOf:I

    add-int/lit8 p3, p2, -0x1

    sput p3, Lcom/appsflyer/internal/ds;->valueOf:I

    aget-short p1, p1, p2

    .line 58
    sget-char p2, Lcom/appsflyer/internal/ds;->AFInAppEventType:C

    add-int/2addr p1, p0

    int-to-short p1, p1

    sget-byte p3, Lcom/appsflyer/internal/ds;->values:B

    xor-int/2addr p1, p3

    add-int/2addr p2, p1

    int-to-char p1, p2

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    .line 59
    :goto_3
    sget-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    .line 60
    sget-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventParameterName:C

    sput-char p1, Lcom/appsflyer/internal/ds;->AFInAppEventType:C

    .line 61
    sget p1, Lcom/appsflyer/internal/ds;->AFKeystoreWrapper:I

    add-int/2addr p1, v4

    sput p1, Lcom/appsflyer/internal/ds;->AFKeystoreWrapper:I

    goto :goto_2

    .line 62
    :cond_5
    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object p0

    :catchall_0
    move-exception p0

    .line 63
    monitor-exit v0

    throw p0
.end method

.method private AFKeystoreWrapper()Ljava/util/Map;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 18
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "build_number"

    const-string v2, "6.6.1"

    .line 19
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 20
    iget-object v1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 21
    iget-object v1, v1, Lcom/appsflyer/internal/au;->AFInAppEventParameterName:Lcom/appsflyer/internal/bz;

    const-string v2, "appsFlyerCount"

    invoke-interface {v1, v2}, Lcom/appsflyer/internal/bz;->AFInAppEventType(Ljava/lang/String;)I

    move-result v1

    .line 22
    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "counter"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    sget-object v1, Landroid/os/Build;->MODEL:Ljava/lang/String;

    const-string v2, "model"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 v1, 0x30

    const-string v2, ""

    .line 24
    invoke-static {v2, v1}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;C)I

    move-result v1

    add-int/lit8 v1, v1, -0xd

    int-to-short v1, v1

    const v3, -0x793e8a36

    invoke-static {v2}, Landroid/text/TextUtils;->getTrimmedLength(Ljava/lang/CharSequence;)I

    move-result v2

    add-int/2addr v2, v3

    const v3, -0x7ad1bbb

    const/4 v4, 0x0

    invoke-static {v4}, Landroid/graphics/Color;->red(I)I

    move-result v4

    sub-int/2addr v3, v4

    const-wide/16 v4, 0x0

    invoke-static {v4, v5}, Landroid/widget/ExpandableListView;->getPackedPositionGroup(J)I

    move-result v4

    int-to-byte v4, v4

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v5

    shr-int/lit8 v5, v5, 0x16

    rsub-int/lit8 v5, v5, -0x6

    invoke-static {v1, v2, v3, v4, v5}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper(SIIBI)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v1

    sget-object v2, Landroid/os/Build;->BRAND:Ljava/lang/String;

    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    invoke-static {v1}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object v1

    const-string v2, "sdk"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 26
    iget-object v1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 27
    iget-object v1, v1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 28
    iget-object v1, v1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 29
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    .line 30
    invoke-static {v1, v2}, Lcom/appsflyer/internal/ad;->AFKeystoreWrapper(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "app_version_name"

    .line 31
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    iget-object v1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 33
    iget-object v1, v1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 34
    iget-object v1, v1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 35
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const-string v2, "app_id"

    .line 36
    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 37
    new-instance v1, Lcom/appsflyer/internal/an;

    invoke-direct {v1}, Lcom/appsflyer/internal/an;-><init>()V

    invoke-virtual {v1}, Lcom/appsflyer/internal/an;->valueOf()Ljava/lang/String;

    move-result-object v1

    const-string v2, "platformextension"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 38
    sget v1, Lcom/appsflyer/internal/ba;->afWarnLog:I

    add-int/lit8 v1, v1, 0x4d

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ba;->getLevel:I

    rem-int/lit8 v1, v1, 0x2

    return-object v0
.end method

.method private static varargs values(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p2}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object p2

    invoke-direct {v0, p2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    const/4 p2, 0x1

    const-string v1, "v2"

    .line 2
    invoke-interface {v0, p2, v1}, Ljava/util/List;->add(ILjava/lang/Object;)V

    const/4 p2, 0x0

    new-array p2, p2, [Ljava/lang/String;

    .line 3
    invoke-interface {v0, p2}, Ljava/util/List;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p2

    check-cast p2, [Ljava/lang/String;

    invoke-static {p2}, Lcom/appsflyer/internal/ai;->valueOf([Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 4
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p0

    .line 5
    invoke-static {p2, p0}, Lcom/appsflyer/internal/ai;->values(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    sget p1, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 p1, p1, 0x23

    rem-int/lit16 p2, p1, 0x80

    sput p2, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/lit8 p1, p1, 0x2

    return-object p0
.end method


# virtual methods
.method public final AFInAppEventParameterName(Ljava/util/Map;)Lcom/appsflyer/internal/bb;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/appsflyer/internal/bb<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/appsflyer/internal/ba;->AFInAppEventParameterName:Ljava/lang/String;

    const/4 v2, 0x2

    new-array v3, v2, [Ljava/lang/Object;

    const/4 v4, 0x0

    .line 2
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v5

    invoke-virtual {v5}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    const/4 v4, 0x1

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v5

    invoke-virtual {v5}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 4
    iget-object v1, v1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 5
    iget-object v1, v1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 6
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 8
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object v5

    .line 9
    new-instance p1, Lcom/appsflyer/internal/aa;

    .line 10
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v7

    const/4 v8, 0x0

    const-string v6, "POST"

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, Lcom/appsflyer/internal/aa;-><init>(Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Z)V

    .line 11
    new-instance v0, Lcom/appsflyer/internal/bh;

    invoke-direct {v0}, Lcom/appsflyer/internal/bh;-><init>()V

    invoke-direct {p0, p1, v0}, Lcom/appsflyer/internal/ba;->AFInAppEventType(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    sget v0, Lcom/appsflyer/internal/ba;->afWarnLog:I

    add-int/lit8 v0, v0, 0x1b

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ba;->getLevel:I

    rem-int/2addr v0, v2

    return-object p1
.end method

.method public final AFInAppEventType(ZLjava/lang/String;I)Lcom/appsflyer/internal/bb;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            "I)",
            "Lcom/appsflyer/internal/bb<",
            "Lcom/appsflyer/internal/ae;",
            ">;"
        }
    .end annotation

    .line 1
    sget p3, Lcom/appsflyer/internal/ba;->afWarnLog:I

    const/4 v0, 0x1

    add-int/2addr p3, v0

    rem-int/lit16 v1, p3, 0x80

    sput v1, Lcom/appsflyer/internal/ba;->getLevel:I

    rem-int/lit8 p3, p3, 0x2

    const/4 p3, 0x0

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    if-eq p1, v0, :cond_1

    .line 2
    sget-object p1, Lcom/appsflyer/internal/ba;->AFInAppEventType:Ljava/lang/String;

    .line 3
    sget v1, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 v1, v1, 0x73

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/lit8 v1, v1, 0x2

    goto :goto_1

    .line 4
    :cond_1
    sget-object p1, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper:Ljava/lang/String;

    :goto_1
    new-array v0, v0, [Ljava/lang/Object;

    aput-object p2, v0, p3

    .line 5
    invoke-static {p1, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 6
    new-instance p2, Lcom/appsflyer/internal/aa;

    const-string p3, "GET"

    invoke-direct {p2, p1, p3}, Lcom/appsflyer/internal/aa;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    const/16 p1, 0x5dc

    .line 7
    iput p1, p2, Lcom/appsflyer/internal/aa;->afDebugLog:I

    .line 8
    new-instance p1, Lcom/appsflyer/internal/bm;

    invoke-direct {p1}, Lcom/appsflyer/internal/bm;-><init>()V

    invoke-direct {p0, p2, p1}, Lcom/appsflyer/internal/ba;->AFInAppEventType(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    return-object p1
.end method

.method public final AFKeystoreWrapper(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;)Lcom/appsflyer/internal/bb;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/util/UUID;",
            "Ljava/lang/String;",
            ")",
            "Lcom/appsflyer/internal/bb<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p4

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    const-string v1, "ttl"

    const-string v2, "-1"

    .line 3
    invoke-interface {v0, v1, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "uuid"

    .line 4
    invoke-interface {v0, v1, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v1, "data"

    .line 5
    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    invoke-direct {p0}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper()Ljava/util/Map;

    move-result-object p2

    const-string v1, "meta"

    invoke-interface {v0, v1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const/16 p2, 0x5e

    if-eqz p3, :cond_0

    const/16 v1, 0x5e

    goto :goto_0

    :cond_0
    const/16 v1, 0x3c

    :goto_0
    const/4 v2, 0x2

    if-eq v1, p2, :cond_1

    goto :goto_1

    .line 7
    :cond_1
    sget p2, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 p2, p2, 0x59

    rem-int/lit16 v1, p2, 0x80

    sput v1, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/2addr p2, v2

    const-string p2, "brand_domain"

    .line 8
    invoke-interface {v0, p2, p3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    sget p2, Lcom/appsflyer/internal/ba;->getLevel:I

    add-int/lit8 p2, p2, 0x31

    rem-int/lit16 p3, p2, 0x80

    sput p3, Lcom/appsflyer/internal/ba;->afWarnLog:I

    rem-int/2addr p2, v2

    .line 10
    :goto_1
    invoke-static {v0}, Lcom/appsflyer/internal/k;->valueOf(Ljava/util/Map;)Lorg/json/JSONObject;

    move-result-object p2

    invoke-virtual {p2}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v6, "POST"

    .line 11
    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    .line 12
    invoke-static {}, Landroid/os/Process;->myTid()I

    move-result p3

    shr-int/lit8 p3, p3, 0x16

    rsub-int/lit8 p3, p3, -0x53

    int-to-short p3, p3

    const v0, -0x793e8a41

    const/4 v1, 0x0

    invoke-static {v1, v1}, Landroid/view/View;->combineMeasuredStates(II)I

    move-result v3

    add-int/2addr v3, v0

    const v0, -0x7ad1bdc

    const-string v4, ""

    invoke-static {v4, v1}, Landroid/text/TextUtils;->getOffsetBefore(Ljava/lang/CharSequence;I)I

    move-result v4

    sub-int/2addr v0, v4

    const/high16 v4, 0x1000000

    invoke-static {v1, v1, v1}, Landroid/graphics/Color;->rgb(III)I

    move-result v5

    add-int/2addr v5, v4

    int-to-byte v4, v5

    invoke-static {}, Landroid/os/Process;->myPid()I

    move-result v5

    shr-int/lit8 v5, v5, 0x16

    const/4 v9, 0x1

    rsub-int/lit8 v5, v5, 0x1

    invoke-static {p3, v3, v0, v4, v5}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper(SIIBI)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object p3

    new-array v0, v2, [Ljava/lang/String;

    aput-object v6, v0, v1

    aput-object p2, v0, v9

    invoke-static {p5, p4, v0}, Lcom/appsflyer/internal/ba;->values(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-interface {v7, p3, p4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 13
    new-instance p3, Lcom/appsflyer/internal/aa;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    sget-object p5, Lcom/appsflyer/internal/ba;->valueOf:Ljava/lang/String;

    new-array v0, v2, [Ljava/lang/Object;

    .line 14
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v2

    invoke-virtual {v2}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v1

    invoke-virtual {v1}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v9

    invoke-static {p5, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p5

    .line 15
    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p5, "/"

    invoke-virtual {p4, p5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    const-string p1, "UTF-8"

    .line 16
    invoke-static {p1}, Ljava/nio/charset/Charset;->forName(Ljava/lang/String;)Ljava/nio/charset/Charset;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/String;->getBytes(Ljava/nio/charset/Charset;)[B

    move-result-object v5

    const/4 v8, 0x0

    move-object v3, p3

    invoke-direct/range {v3 .. v8}, Lcom/appsflyer/internal/aa;-><init>(Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Z)V

    .line 17
    new-instance p1, Lcom/appsflyer/internal/bh;

    invoke-direct {p1}, Lcom/appsflyer/internal/bh;-><init>()V

    invoke-direct {p0, p3, p1, v9}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;Z)Lcom/appsflyer/internal/bb;

    move-result-object p1

    return-object p1
.end method

.method public final valueOf(Ljava/lang/String;)Lcom/appsflyer/internal/bb;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Lcom/appsflyer/internal/bb<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 34
    new-instance v6, Lcom/appsflyer/internal/aa;

    const/4 v2, 0x0

    .line 35
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v4

    const/4 v5, 0x0

    const-string v3, "GET"

    move-object v0, v6

    move-object v1, p1

    invoke-direct/range {v0 .. v5}, Lcom/appsflyer/internal/aa;-><init>(Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Z)V

    const/16 p1, 0x2710

    .line 36
    iput p1, v6, Lcom/appsflyer/internal/aa;->afDebugLog:I

    const/4 p1, 0x0

    .line 37
    iput-boolean p1, v6, Lcom/appsflyer/internal/aa;->afRDLog:Z

    .line 38
    new-instance p1, Lcom/appsflyer/internal/bh;

    invoke-direct {p1}, Lcom/appsflyer/internal/bh;-><init>()V

    invoke-direct {p0, v6, p1}, Lcom/appsflyer/internal/ba;->AFInAppEventType(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    sget v0, Lcom/appsflyer/internal/ba;->afWarnLog:I

    add-int/lit8 v0, v0, 0x2f

    rem-int/lit16 v1, v0, 0x80

    sput v1, Lcom/appsflyer/internal/ba;->getLevel:I

    rem-int/lit8 v0, v0, 0x2

    return-object p1
.end method

.method public final valueOf(Ljava/lang/String;Ljava/lang/String;)Lcom/appsflyer/internal/bb;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lcom/appsflyer/internal/bb<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Lcom/appsflyer/internal/ba;->values:Ljava/lang/String;

    const/4 v2, 0x2

    new-array v3, v2, [Ljava/lang/Object;

    const/4 v4, 0x0

    .line 2
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v5

    invoke-virtual {v5}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    const/4 v4, 0x1

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v5

    invoke-virtual {v5}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v5

    aput-object v5, v3, v4

    invoke-static {v1, v3}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 4
    iget-object v1, v1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 5
    iget-object v1, v1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 6
    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 7
    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "?devkey="

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "&device_id="

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lcom/appsflyer/internal/ba;->afInfoLog:Lcom/appsflyer/internal/au;

    .line 8
    new-instance p2, Ljava/lang/ref/WeakReference;

    .line 9
    iget-object p1, p1, Lcom/appsflyer/internal/au;->values:Lcom/appsflyer/internal/ay;

    .line 10
    iget-object p1, p1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 11
    invoke-direct {p2, p1}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {p2}, Lcom/appsflyer/internal/ag;->values(Ljava/lang/ref/WeakReference;)Ljava/lang/String;

    move-result-object p1

    .line 12
    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 13
    new-instance v7, Ljava/util/HashMap;

    invoke-direct {v7}, Ljava/util/HashMap;-><init>()V

    const-string p1, "Connection"

    const-string p2, "close"

    .line 14
    invoke-interface {v7, p1, p2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 15
    new-instance p1, Lcom/appsflyer/internal/aa;

    const/4 v5, 0x0

    const/4 v8, 0x0

    const-string v6, "GET"

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, Lcom/appsflyer/internal/aa;-><init>(Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Z)V

    const/16 p2, 0x2710

    .line 16
    iput p2, p1, Lcom/appsflyer/internal/aa;->afDebugLog:I

    .line 17
    new-instance p2, Lcom/appsflyer/internal/bg;

    invoke-direct {p2}, Lcom/appsflyer/internal/bg;-><init>()V

    invoke-direct {p0, p1, p2}, Lcom/appsflyer/internal/ba;->AFInAppEventType(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    sget p2, Lcom/appsflyer/internal/ba;->afWarnLog:I

    add-int/lit8 p2, p2, 0x4f

    rem-int/lit16 v0, p2, 0x80

    sput v0, Lcom/appsflyer/internal/ba;->getLevel:I

    rem-int/2addr p2, v2

    return-object p1
.end method

.method public final valueOf(Ljava/lang/String;Ljava/lang/String;Ljava/util/UUID;Ljava/lang/String;)Lcom/appsflyer/internal/bb;
    .locals 15
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/UUID;",
            "Ljava/lang/String;",
            ")",
            "Lcom/appsflyer/internal/bb<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    move-object/from16 v0, p1

    move-object/from16 v1, p2

    const-string v3, "GET"

    .line 18
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    .line 19
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v5, Lcom/appsflyer/internal/ba;->valueOf:Ljava/lang/String;

    const/4 v6, 0x2

    new-array v7, v6, [Ljava/lang/Object;

    .line 20
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v8

    invoke-virtual {v8}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x0

    aput-object v8, v7, v9

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v8

    invoke-virtual {v8}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v8

    const/4 v10, 0x1

    aput-object v8, v7, v10

    invoke-static {v5, v7}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    .line 21
    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "/"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "?id="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    .line 22
    invoke-direct {p0}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper()Ljava/util/Map;

    move-result-object v5

    const-string v7, "build_number"

    .line 23
    invoke-interface {v5, v7}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v7

    .line 24
    new-instance v8, Ljava/util/HashMap;

    invoke-direct {v8}, Ljava/util/HashMap;-><init>()V

    .line 25
    invoke-virtual/range {p3 .. p3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v11

    const-string v12, "Af-UUID"

    invoke-interface {v8, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v11, "Af-Meta-Sdk-Ver"

    .line 26
    invoke-interface {v8, v11, v7}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v11, "counter"

    .line 27
    invoke-interface {v5, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "Af-Meta-Counter"

    invoke-interface {v8, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v11, "model"

    .line 28
    invoke-interface {v5, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "Af-Meta-Model"

    invoke-interface {v8, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v11, "platformextension"

    .line 29
    invoke-interface {v5, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    invoke-static {v11}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v11

    const-string v12, "Af-Meta-Platform"

    invoke-interface {v8, v12, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v11, "sdk"

    .line 30
    invoke-interface {v5, v11}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v5

    invoke-static {v5}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v5

    const-string v11, "Af-Meta-System-Version"

    invoke-interface {v8, v11, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v5, ""

    .line 31
    invoke-static {v5}, Landroid/text/TextUtils;->getTrimmedLength(Ljava/lang/CharSequence;)I

    move-result v11

    add-int/lit8 v11, v11, -0x53

    int-to-short v11, v11

    const v12, -0x793e8a41

    invoke-static {v9, v9}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v13

    sub-int/2addr v12, v13

    const v13, -0x7ad1bdd

    const/16 v14, 0x30

    invoke-static {v5, v14, v9, v9}, Landroid/text/TextUtils;->indexOf(Ljava/lang/CharSequence;CII)I

    move-result v5

    sub-int/2addr v13, v5

    invoke-static {v9, v9}, Landroid/view/Gravity;->getAbsoluteGravity(II)I

    move-result v5

    int-to-byte v5, v5

    invoke-static {v9}, Landroid/view/KeyEvent;->normalizeMetaState(I)I

    move-result v14

    rsub-int/lit8 v14, v14, 0x1

    invoke-static {v11, v12, v13, v5, v14}, Lcom/appsflyer/internal/ba;->AFKeystoreWrapper(SIIBI)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5}, Ljava/lang/String;->intern()Ljava/lang/String;

    move-result-object v5

    const/4 v11, 0x5

    new-array v11, v11, [Ljava/lang/String;

    aput-object v3, v11, v9

    aput-object v2, v11, v10

    aput-object v0, v11, v6

    const/4 v0, 0x3

    aput-object v1, v11, v0

    const/4 v0, 0x4

    aput-object v7, v11, v0

    move-object/from16 v0, p4

    invoke-static {v0, v2, v11}, Lcom/appsflyer/internal/ba;->values(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {v8, v5, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 32
    new-instance v7, Lcom/appsflyer/internal/aa;

    const/4 v2, 0x0

    const/4 v5, 0x0

    move-object v0, v7

    move-object v1, v4

    move-object v4, v8

    invoke-direct/range {v0 .. v5}, Lcom/appsflyer/internal/aa;-><init>(Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Z)V

    .line 33
    new-instance v0, Lcom/appsflyer/internal/bk;

    invoke-direct {v0}, Lcom/appsflyer/internal/bk;-><init>()V

    move-object v1, p0

    invoke-direct {p0, v7, v0}, Lcom/appsflyer/internal/ba;->AFInAppEventType(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;)Lcom/appsflyer/internal/bb;

    move-result-object v0

    sget v2, Lcom/appsflyer/internal/ba;->afWarnLog:I

    add-int/lit8 v2, v2, 0x73

    rem-int/lit16 v3, v2, 0x80

    sput v3, Lcom/appsflyer/internal/ba;->getLevel:I

    rem-int/2addr v2, v6

    return-object v0
.end method

.method public final values(Ljava/util/Map;)Lcom/appsflyer/internal/bb;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)",
            "Lcom/appsflyer/internal/bb<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/Object;

    const/4 v2, 0x0

    .line 6
    invoke-static {}, Lcom/appsflyer/AppsFlyerLib;->getInstance()Lcom/appsflyer/AppsFlyerLib;

    move-result-object v3

    invoke-virtual {v3}, Lcom/appsflyer/AppsFlyerLib;->getHostPrefix()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    const/4 v2, 0x1

    invoke-static {}, Lcom/appsflyer/internal/ab;->AFKeystoreWrapper()Lcom/appsflyer/internal/ab;

    move-result-object v3

    invoke-virtual {v3}, Lcom/appsflyer/internal/ab;->getHostName()Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    const-string v2, "https://%sars.%s/api/v1/android/validate_subscription"

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    .line 7
    invoke-direct {p0, p1}, Lcom/appsflyer/internal/ba;->AFInAppEventType(Ljava/util/Map;)Ljava/util/Map;

    move-result-object p1

    .line 8
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    invoke-virtual {v1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->getBytes()[B

    move-result-object v5

    .line 9
    new-instance p1, Lcom/appsflyer/internal/aa;

    .line 10
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v7

    const/4 v8, 0x0

    const-string v6, "POST"

    move-object v3, p1

    invoke-direct/range {v3 .. v8}, Lcom/appsflyer/internal/aa;-><init>(Ljava/lang/String;[BLjava/lang/String;Ljava/util/Map;Z)V

    .line 11
    new-instance v1, Lcom/appsflyer/internal/bh;

    invoke-direct {v1}, Lcom/appsflyer/internal/bh;-><init>()V

    invoke-direct {p0, p1, v1}, Lcom/appsflyer/internal/ba;->AFInAppEventType(Lcom/appsflyer/internal/aa;Lcom/appsflyer/internal/bi;)Lcom/appsflyer/internal/bb;

    move-result-object p1

    sget v1, Lcom/appsflyer/internal/ba;->afWarnLog:I

    add-int/lit8 v1, v1, 0x75

    rem-int/lit16 v2, v1, 0x80

    sput v2, Lcom/appsflyer/internal/ba;->getLevel:I

    rem-int/2addr v1, v0

    return-object p1
.end method

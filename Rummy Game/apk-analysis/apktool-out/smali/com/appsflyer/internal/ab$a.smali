.class final Lcom/appsflyer/internal/ab$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/appsflyer/internal/ab;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = "a"
.end annotation


# instance fields
.field private synthetic AFInAppEventType:Lcom/appsflyer/internal/ab;

.field private final valueOf:Lcom/appsflyer/internal/h;


# direct methods
.method private constructor <init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V
    .locals 0

    .line 2
    iput-object p1, p0, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p2, p0, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    return-void
.end method

.method synthetic constructor <init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;B)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/appsflyer/internal/ab$a;-><init>(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 16

    move-object/from16 v1, p0

    .line 1
    iget-object v0, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    invoke-virtual {v0}, Lcom/appsflyer/internal/h;->AFKeystoreWrapper()Z

    move-result v0

    .line 2
    iget-object v2, v1, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    invoke-virtual {v2}, Lcom/appsflyer/internal/ab;->isStopped()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 3
    iget-object v0, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    .line 4
    iget-object v0, v0, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    if-eqz v0, :cond_0

    .line 5
    sget v2, Lcom/appsflyer/attribution/RequestError;->STOP_TRACKING:I

    sget-object v3, Lcom/appsflyer/internal/av;->AFInAppEventType:Ljava/lang/String;

    invoke-interface {v0, v2, v3}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    :cond_0
    return-void

    .line 6
    :cond_1
    iget-object v2, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    invoke-virtual {v2}, Lcom/appsflyer/internal/h;->AFInAppEventParameterName()Ljava/util/Map;

    move-result-object v2

    .line 7
    iget-object v3, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    .line 8
    iget-object v4, v3, Lcom/appsflyer/internal/h;->init:Ljava/lang/String;

    .line 9
    iget v5, v3, Lcom/appsflyer/internal/h;->afWarnLog:I

    .line 10
    iget-object v3, v3, Lcom/appsflyer/internal/h;->values:Landroid/app/Application;

    const/4 v6, 0x0

    new-array v7, v6, [B

    const/4 v8, 0x2

    const/4 v9, 0x1

    if-eqz v0, :cond_8

    if-gt v5, v8, :cond_8

    .line 11
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 12
    iget-object v10, v1, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    invoke-virtual {v10}, Lcom/appsflyer/internal/ab;->AFInAppEventType()[Lcom/appsflyer/internal/dc;

    move-result-object v10

    array-length v11, v10

    const/4 v12, 0x0

    :goto_0
    if-ge v12, v11, :cond_6

    aget-object v13, v10, v12

    .line 13
    instance-of v14, v13, Lcom/appsflyer/internal/db;

    .line 14
    sget-object v15, Lcom/appsflyer/internal/ab$10;->valueOf:[I

    .line 15
    iget-object v6, v13, Lcom/appsflyer/internal/dc;->AFKeystoreWrapper:Lcom/appsflyer/internal/dc$d;

    .line 16
    invoke-virtual {v6}, Ljava/lang/Enum;->ordinal()I

    move-result v6

    aget v6, v15, v6

    if-eq v6, v9, :cond_3

    if-eq v6, v8, :cond_2

    goto :goto_1

    :cond_2
    if-ne v5, v8, :cond_5

    if-nez v14, :cond_5

    .line 17
    new-instance v6, Ljava/util/HashMap;

    invoke-direct {v6}, Ljava/util/HashMap;-><init>()V

    const-string v14, "source"

    .line 18
    iget-object v15, v13, Lcom/appsflyer/internal/dc;->values:Ljava/lang/String;

    .line 19
    invoke-interface {v6, v14, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v14, "response"

    const-string v15, "TIMEOUT"

    .line 20
    invoke-interface {v6, v14, v15}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v14, "type"

    .line 21
    iget-object v13, v13, Lcom/appsflyer/internal/dc;->afRDLog:Ljava/lang/String;

    .line 22
    invoke-interface {v6, v14, v13}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 23
    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    if-eqz v14, :cond_4

    const-string v6, "rfr"

    .line 24
    move-object v14, v13

    check-cast v14, Lcom/appsflyer/internal/db;

    iget-object v14, v14, Lcom/appsflyer/internal/db;->AFInAppEventType:Ljava/util/Map;

    invoke-interface {v2, v6, v14}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 25
    invoke-static {v3}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v6

    .line 26
    invoke-interface {v6}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    const-string v14, "newGPReferrerSent"

    .line 27
    invoke-interface {v6, v14, v9}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v6

    .line 28
    invoke-interface {v6}, Landroid/content/SharedPreferences$Editor;->apply()V

    .line 29
    :cond_4
    iget-object v6, v13, Lcom/appsflyer/internal/dc;->AFInAppEventParameterName:Ljava/util/Map;

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_5
    :goto_1
    add-int/lit8 v12, v12, 0x1

    const/4 v6, 0x0

    goto :goto_0

    .line 30
    :cond_6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-nez v5, :cond_7

    const-string v5, "referrers"

    invoke-interface {v2, v5, v0}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 31
    :cond_7
    iget-object v0, v1, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    invoke-static {v0}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Lcom/appsflyer/internal/ab;)Ljava/util/Map;

    move-result-object v0

    if-eqz v0, :cond_8

    const-string v0, "fb_ddl"

    .line 32
    iget-object v5, v1, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    invoke-static {v5}, Lcom/appsflyer/internal/ab;->AFInAppEventType(Lcom/appsflyer/internal/ab;)Ljava/util/Map;

    move-result-object v5

    invoke-interface {v2, v0, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 33
    :cond_8
    iget-object v0, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    instance-of v0, v0, Lcom/appsflyer/internal/cq;

    if-nez v0, :cond_9

    .line 34
    iget-object v0, v1, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    invoke-static {v0}, Lcom/appsflyer/internal/ab;->values(Lcom/appsflyer/internal/ab;)Lcom/appsflyer/internal/bc;

    move-result-object v0

    invoke-virtual {v0}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v0

    .line 35
    new-instance v5, Lcom/appsflyer/internal/c$a;

    iget-object v6, v0, Lcom/appsflyer/internal/cd;->AFInAppEventParameterName:Lcom/appsflyer/internal/ay;

    .line 36
    iget-object v6, v6, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    .line 37
    invoke-direct {v5, v2, v6}, Lcom/appsflyer/internal/c$a;-><init>(Ljava/util/Map;Landroid/content/Context;)V

    .line 38
    invoke-interface {v2, v5}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    .line 39
    invoke-virtual {v0}, Lcom/appsflyer/internal/cd;->AFInAppEventType()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v2, v0}, Ljava/util/Map;->putAll(Ljava/util/Map;)V

    :cond_9
    const/4 v5, 0x0

    .line 40
    :try_start_0
    iget-object v0, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    instance-of v0, v0, Lcom/appsflyer/internal/cq;

    if-eqz v0, :cond_a

    const-string v0, "af_key"

    .line 41
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    goto :goto_2

    :cond_a
    const-string v0, "appsflyerKey"

    .line 42
    invoke-interface {v2, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    .line 43
    :goto_2
    iget-object v6, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    .line 44
    iput-object v0, v6, Lcom/appsflyer/internal/h;->afDebugLog:Ljava/lang/String;

    .line 45
    monitor-enter v2
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_1
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 46
    :try_start_1
    iget-object v6, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    :try_start_2
    new-array v10, v8, [Ljava/lang/Object;

    aput-object v0, v10, v9

    const/4 v0, 0x0

    aput-object v6, v10, v0

    invoke-static {v0}, Landroid/graphics/ImageFormat;->getBitsPerPixel(I)I

    move-result v6

    rsub-int v0, v6, 0x4628

    int-to-char v0, v0

    const-wide/16 v11, 0x0

    invoke-static {v11, v12}, Landroid/widget/ExpandableListView;->getPackedPositionChild(J)I

    move-result v6

    add-int/lit8 v6, v6, 0x19

    invoke-static {}, Landroid/view/ViewConfiguration;->getJumpTapTimeout()I

    move-result v11

    shr-int/lit8 v11, v11, 0x10

    rsub-int/lit8 v11, v11, 0x30

    invoke-static {v0, v6, v11}, Lcom/appsflyer/internal/b;->AFInAppEventParameterName(CII)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Class;

    const-string v6, "values"

    new-array v8, v8, [Ljava/lang/Class;

    const-class v11, Lcom/appsflyer/internal/h;

    const/4 v12, 0x0

    aput-object v11, v8, v12

    const-class v11, Ljava/lang/String;

    aput-object v11, v8, v9

    invoke-virtual {v0, v6, v8}, Ljava/lang/Class;->getMethod(Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v0

    invoke-virtual {v0, v5, v10}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    move-object v6, v0

    check-cast v6, [B
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 47
    :try_start_3
    monitor-exit v2
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 48
    :try_start_4
    iget-object v0, v1, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    iget-object v2, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    .line 49
    iput-object v6, v2, Lcom/appsflyer/internal/h;->afErrorLog:[B

    .line 50
    invoke-static {v0, v2}, Lcom/appsflyer/internal/ab;->values(Lcom/appsflyer/internal/ab;Lcom/appsflyer/internal/h;)V
    :try_end_4
    .catch Ljava/io/IOException; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    return-void

    :catch_0
    move-exception v0

    move-object v7, v6

    goto :goto_4

    :catchall_0
    move-exception v0

    move-object v7, v6

    goto :goto_3

    :catchall_1
    move-exception v0

    .line 51
    :try_start_5
    invoke-virtual {v0}, Ljava/lang/Throwable;->getCause()Ljava/lang/Throwable;

    move-result-object v6

    if-eqz v6, :cond_b

    throw v6

    :cond_b
    throw v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    :catchall_2
    move-exception v0

    .line 52
    :goto_3
    :try_start_6
    monitor-exit v2

    throw v0
    :try_end_6
    .catch Ljava/io/IOException; {:try_start_6 .. :try_end_6} :catch_1
    .catchall {:try_start_6 .. :try_end_6} :catchall_3

    :catchall_3
    move-exception v0

    .line 53
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0, v9}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;Z)V

    .line 54
    iget-object v2, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    .line 55
    iget-object v2, v2, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    if-eqz v2, :cond_c

    .line 56
    sget v3, Lcom/appsflyer/attribution/RequestError;->NETWORK_FAILURE:I

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v2, v3, v0}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    :cond_c
    return-void

    :catch_1
    move-exception v0

    :goto_4
    const-string v2, "Exception while sending request to server. "

    .line 57
    invoke-static {v2, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    if-eqz v7, :cond_d

    if-eqz v3, :cond_d

    const-string v2, "&isCachedRequest=true&timeincache="

    .line 58
    invoke-virtual {v4, v2}, Ljava/lang/String;->contains(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_d

    .line 59
    iget-object v2, v1, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    invoke-virtual {v2}, Lcom/appsflyer/internal/ab;->values()Lcom/appsflyer/internal/az;

    move-result-object v2

    invoke-interface {v2}, Lcom/appsflyer/internal/az;->init()Lcom/appsflyer/internal/o;

    move-result-object v2

    new-instance v3, Lcom/appsflyer/internal/k;

    const-string v6, "6.6.1"

    invoke-direct {v3, v4, v7, v6}, Lcom/appsflyer/internal/k;-><init>(Ljava/lang/String;[BLjava/lang/String;)V

    invoke-virtual {v2, v3}, Lcom/appsflyer/internal/o;->AFInAppEventParameterName(Lcom/appsflyer/internal/k;)Ljava/lang/String;

    .line 60
    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, Lcom/appsflyer/AFLogger;->afErrorLog(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 61
    :cond_d
    iget-object v2, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    .line 62
    iget-object v2, v2, Lcom/appsflyer/internal/h;->valueOf:Lcom/appsflyer/attribution/AppsFlyerRequestListener;

    if-eqz v2, :cond_e

    .line 63
    sget v3, Lcom/appsflyer/attribution/RequestError;->NETWORK_FAILURE:I

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v2, v3, v4}, Lcom/appsflyer/attribution/AppsFlyerRequestListener;->onError(ILjava/lang/String;)V

    .line 64
    :cond_e
    iget-object v2, v1, Lcom/appsflyer/internal/ab$a;->AFInAppEventType:Lcom/appsflyer/internal/ab;

    .line 65
    invoke-static {v2}, Lcom/appsflyer/internal/ab;->values(Lcom/appsflyer/internal/ab;)Lcom/appsflyer/internal/bc;

    move-result-object v2

    iget-object v3, v1, Lcom/appsflyer/internal/ab$a;->valueOf:Lcom/appsflyer/internal/h;

    .line 66
    invoke-static {v2, v3, v5, v0}, Lcom/appsflyer/internal/cl;->AFInAppEventType(Lcom/appsflyer/internal/az;Lcom/appsflyer/internal/h;Ljava/lang/Integer;Ljava/lang/Throwable;)V

    return-void
.end method

.class public final Lcom/appsflyer/internal/u;
.super Ljava/lang/Object;
.source ""


# static fields
.field private static volatile AFLogger:Lcom/appsflyer/internal/u;

.field private static final afErrorLog:Ljava/util/BitSet;

.field private static final afInfoLog:Landroid/os/Handler;


# instance fields
.field final AFInAppEventParameterName:Ljava/lang/Runnable;

.field final AFInAppEventType:Ljava/lang/Runnable;

.field AFKeystoreWrapper:Z

.field private final AFLogger$LogLevel:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/appsflyer/internal/y;",
            "Lcom/appsflyer/internal/y;",
            ">;"
        }
    .end annotation
.end field

.field private final AFVersionDeclaration:Landroid/hardware/SensorManager;

.field final afDebugLog:Ljava/util/concurrent/Executor;

.field final afRDLog:Ljava/lang/Runnable;

.field private afWarnLog:Z

.field private getLevel:I

.field private final init:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Lcom/appsflyer/internal/y;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation
.end field

.field private final onInstallConversionDataLoadedNative:Ljava/lang/Runnable;

.field private onInstallConversionFailureNative:J

.field final valueOf:Landroid/os/Handler;

.field final values:Ljava/lang/Object;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/BitSet;

    const/4 v1, 0x6

    invoke-direct {v0, v1}, Ljava/util/BitSet;-><init>(I)V

    sput-object v0, Lcom/appsflyer/internal/u;->afErrorLog:Ljava/util/BitSet;

    .line 2
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, Lcom/appsflyer/internal/u;->afInfoLog:Landroid/os/Handler;

    .line 3
    sget-object v0, Lcom/appsflyer/internal/u;->afErrorLog:Ljava/util/BitSet;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 4
    sget-object v0, Lcom/appsflyer/internal/u;->afErrorLog:Ljava/util/BitSet;

    const/4 v1, 0x2

    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    .line 5
    sget-object v0, Lcom/appsflyer/internal/u;->afErrorLog:Ljava/util/BitSet;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Ljava/util/BitSet;->set(I)V

    return-void
.end method

.method private constructor <init>(Landroid/hardware/SensorManager;Landroid/os/Handler;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/u;->values:Ljava/lang/Object;

    .line 3
    new-instance v0, Ljava/util/HashMap;

    sget-object v1, Lcom/appsflyer/internal/u;->afErrorLog:Ljava/util/BitSet;

    invoke-virtual {v1}, Ljava/util/BitSet;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    iput-object v0, p0, Lcom/appsflyer/internal/u;->AFLogger$LogLevel:Ljava/util/Map;

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    sget-object v1, Lcom/appsflyer/internal/u;->afErrorLog:Ljava/util/BitSet;

    invoke-virtual {v1}, Ljava/util/BitSet;->size()I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/concurrent/ConcurrentHashMap;-><init>(I)V

    iput-object v0, p0, Lcom/appsflyer/internal/u;->init:Ljava/util/Map;

    .line 5
    new-instance v0, Lcom/appsflyer/internal/u$5;

    invoke-direct {v0, p0}, Lcom/appsflyer/internal/u$5;-><init>(Lcom/appsflyer/internal/u;)V

    iput-object v0, p0, Lcom/appsflyer/internal/u;->AFInAppEventType:Ljava/lang/Runnable;

    .line 6
    new-instance v0, Lcom/appsflyer/internal/u$2;

    invoke-direct {v0, p0}, Lcom/appsflyer/internal/u$2;-><init>(Lcom/appsflyer/internal/u;)V

    iput-object v0, p0, Lcom/appsflyer/internal/u;->AFInAppEventParameterName:Ljava/lang/Runnable;

    .line 7
    new-instance v0, Lcom/appsflyer/internal/u$1;

    invoke-direct {v0, p0}, Lcom/appsflyer/internal/u$1;-><init>(Lcom/appsflyer/internal/u;)V

    iput-object v0, p0, Lcom/appsflyer/internal/u;->afRDLog:Ljava/lang/Runnable;

    const/4 v0, 0x1

    .line 8
    iput v0, p0, Lcom/appsflyer/internal/u;->getLevel:I

    const-wide/16 v0, 0x0

    .line 9
    iput-wide v0, p0, Lcom/appsflyer/internal/u;->onInstallConversionFailureNative:J

    .line 10
    new-instance v0, Lcom/appsflyer/internal/u$3;

    invoke-direct {v0, p0}, Lcom/appsflyer/internal/u$3;-><init>(Lcom/appsflyer/internal/u;)V

    iput-object v0, p0, Lcom/appsflyer/internal/u;->onInstallConversionDataLoadedNative:Ljava/lang/Runnable;

    .line 11
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/u;->afDebugLog:Ljava/util/concurrent/Executor;

    .line 12
    iput-object p1, p0, Lcom/appsflyer/internal/u;->AFVersionDeclaration:Landroid/hardware/SensorManager;

    .line 13
    iput-object p2, p0, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    return-void
.end method

.method static synthetic AFInAppEventParameterName(Lcom/appsflyer/internal/u;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/appsflyer/internal/u;->getLevel:I

    return p0
.end method

.method static synthetic AFInAppEventParameterName(I)Z
    .locals 0

    .line 2
    invoke-static {p0}, Lcom/appsflyer/internal/u;->AFInAppEventType(I)Z

    move-result p0

    return p0
.end method

.method static synthetic AFInAppEventType(Lcom/appsflyer/internal/u;)Landroid/hardware/SensorManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/appsflyer/internal/u;->AFVersionDeclaration:Landroid/hardware/SensorManager;

    return-object p0
.end method

.method private static AFInAppEventType(I)Z
    .locals 1

    if-ltz p0, :cond_0

    .line 3
    sget-object v0, Lcom/appsflyer/internal/u;->afErrorLog:Ljava/util/BitSet;

    invoke-virtual {v0, p0}, Ljava/util/BitSet;->get(I)Z

    move-result p0

    if-eqz p0, :cond_0

    const/4 p0, 0x1

    return p0

    :cond_0
    const/4 p0, 0x0

    return p0
.end method

.method static synthetic AFInAppEventType(Lcom/appsflyer/internal/u;Z)Z
    .locals 0

    .line 2
    iput-boolean p1, p0, Lcom/appsflyer/internal/u;->afWarnLog:Z

    return p1
.end method

.method static synthetic AFKeystoreWrapper(Lcom/appsflyer/internal/u;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/appsflyer/internal/u;->onInstallConversionDataLoadedNative:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic afInfoLog(Lcom/appsflyer/internal/u;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/appsflyer/internal/u;->init:Ljava/util/Map;

    return-object p0
.end method

.method static synthetic valueOf(Lcom/appsflyer/internal/u;I)I
    .locals 0

    .line 1
    iput p1, p0, Lcom/appsflyer/internal/u;->getLevel:I

    return p1
.end method

.method private static valueOf(Landroid/hardware/SensorManager;Landroid/os/Handler;)Lcom/appsflyer/internal/u;
    .locals 2

    .line 3
    sget-object v0, Lcom/appsflyer/internal/u;->AFLogger:Lcom/appsflyer/internal/u;

    if-nez v0, :cond_1

    .line 4
    const-class v0, Lcom/appsflyer/internal/u;

    monitor-enter v0

    .line 5
    :try_start_0
    sget-object v1, Lcom/appsflyer/internal/u;->AFLogger:Lcom/appsflyer/internal/u;

    if-nez v1, :cond_0

    .line 6
    new-instance v1, Lcom/appsflyer/internal/u;

    invoke-direct {v1, p0, p1}, Lcom/appsflyer/internal/u;-><init>(Landroid/hardware/SensorManager;Landroid/os/Handler;)V

    .line 7
    sput-object v1, Lcom/appsflyer/internal/u;->AFLogger:Lcom/appsflyer/internal/u;

    .line 8
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0

    .line 9
    :cond_1
    :goto_0
    sget-object p0, Lcom/appsflyer/internal/u;->AFLogger:Lcom/appsflyer/internal/u;

    return-object p0
.end method

.method private valueOf()Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 10
    iget-object v0, p0, Lcom/appsflyer/internal/u;->values:Ljava/lang/Object;

    monitor-enter v0

    .line 11
    :try_start_0
    iget-object v1, p0, Lcom/appsflyer/internal/u;->AFLogger$LogLevel:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_0

    iget-boolean v1, p0, Lcom/appsflyer/internal/u;->afWarnLog:Z

    if-eqz v1, :cond_0

    .line 12
    iget-object v1, p0, Lcom/appsflyer/internal/u;->AFLogger$LogLevel:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/appsflyer/internal/y;

    .line 13
    iget-object v3, p0, Lcom/appsflyer/internal/u;->init:Ljava/util/Map;

    const/4 v4, 0x0

    .line 14
    invoke-virtual {v2, v3, v4}, Lcom/appsflyer/internal/y;->values(Ljava/util/Map;Z)V

    goto :goto_0

    .line 15
    :cond_0
    iget-object v1, p0, Lcom/appsflyer/internal/u;->init:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 16
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    monitor-exit v0

    return-object v1

    .line 17
    :cond_1
    new-instance v1, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v2, p0, Lcom/appsflyer/internal/u;->init:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v1

    :catchall_0
    move-exception v1

    .line 18
    monitor-exit v0

    throw v1
.end method

.method static synthetic valueOf(Lcom/appsflyer/internal/u;)Ljava/util/concurrent/Executor;
    .locals 0

    .line 2
    iget-object p0, p0, Lcom/appsflyer/internal/u;->afDebugLog:Ljava/util/concurrent/Executor;

    return-object p0
.end method

.method static values(Landroid/content/Context;)Lcom/appsflyer/internal/u;
    .locals 1

    .line 2
    sget-object v0, Lcom/appsflyer/internal/u;->AFLogger:Lcom/appsflyer/internal/u;

    if-eqz v0, :cond_0

    .line 3
    sget-object p0, Lcom/appsflyer/internal/u;->AFLogger:Lcom/appsflyer/internal/u;

    return-object p0

    .line 4
    :cond_0
    invoke-virtual {p0}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object p0

    const-string v0, "sensor"

    .line 5
    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/hardware/SensorManager;

    .line 6
    sget-object v0, Lcom/appsflyer/internal/u;->afInfoLog:Landroid/os/Handler;

    invoke-static {p0, v0}, Lcom/appsflyer/internal/u;->valueOf(Landroid/hardware/SensorManager;Landroid/os/Handler;)Lcom/appsflyer/internal/u;

    move-result-object p0

    return-object p0
.end method

.method static synthetic values(Lcom/appsflyer/internal/u;)Ljava/util/Map;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/appsflyer/internal/u;->AFLogger$LogLevel:Ljava/util/Map;

    return-object p0
.end method


# virtual methods
.method final AFInAppEventParameterName()Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    .line 3
    iget-object v0, p0, Lcom/appsflyer/internal/u;->AFLogger$LogLevel:Ljava/util/Map;

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Collection;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/appsflyer/internal/y;

    .line 4
    iget-object v2, p0, Lcom/appsflyer/internal/u;->init:Ljava/util/Map;

    const/4 v3, 0x1

    .line 5
    invoke-virtual {v1, v2, v3}, Lcom/appsflyer/internal/y;->values(Ljava/util/Map;Z)V

    goto :goto_0

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/u;->init:Ljava/util/Map;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/Map;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    .line 7
    :cond_1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    iget-object v1, p0, Lcom/appsflyer/internal/u;->init:Ljava/util/Map;

    invoke-interface {v1}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0

    .line 8
    :cond_2
    :goto_1
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-static {}, Ljava/util/Collections;->emptyList()Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0
.end method

.method final AFInAppEventType()Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 4
    new-instance v0, Ljava/util/concurrent/ConcurrentHashMap;

    invoke-direct {v0}, Ljava/util/concurrent/ConcurrentHashMap;-><init>()V

    .line 5
    invoke-direct {p0}, Lcom/appsflyer/internal/u;->valueOf()Ljava/util/List;

    move-result-object v1

    .line 6
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    const-string v3, "sensors"

    if-nez v2, :cond_0

    .line 7
    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 8
    :cond_0
    invoke-virtual {p0}, Lcom/appsflyer/internal/u;->AFInAppEventParameterName()Ljava/util/List;

    move-result-object v1

    .line 9
    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    .line 10
    invoke-interface {v0, v3, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :cond_1
    :goto_0
    return-object v0
.end method

.method final AFKeystoreWrapper()V
    .locals 7

    .line 2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    .line 3
    iget-wide v2, p0, Lcom/appsflyer/internal/u;->onInstallConversionFailureNative:J

    const-wide/16 v4, 0x0

    cmp-long v6, v2, v4

    if-eqz v6, :cond_0

    .line 4
    iget v4, p0, Lcom/appsflyer/internal/u;->getLevel:I

    add-int/lit8 v4, v4, 0x1

    iput v4, p0, Lcom/appsflyer/internal/u;->getLevel:I

    sub-long/2addr v2, v0

    const-wide/16 v4, 0x1f4

    cmp-long v6, v2, v4

    if-gez v6, :cond_1

    .line 5
    iget-object v2, p0, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    iget-object v3, p0, Lcom/appsflyer/internal/u;->AFInAppEventParameterName:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 6
    iget-object v2, p0, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    iget-object v3, p0, Lcom/appsflyer/internal/u;->AFInAppEventType:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    .line 7
    :cond_0
    iget-object v2, p0, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    iget-object v3, p0, Lcom/appsflyer/internal/u;->afRDLog:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 8
    iget-object v2, p0, Lcom/appsflyer/internal/u;->valueOf:Landroid/os/Handler;

    iget-object v3, p0, Lcom/appsflyer/internal/u;->AFInAppEventType:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 9
    :cond_1
    :goto_0
    iput-wide v0, p0, Lcom/appsflyer/internal/u;->onInstallConversionFailureNative:J

    return-void
.end method

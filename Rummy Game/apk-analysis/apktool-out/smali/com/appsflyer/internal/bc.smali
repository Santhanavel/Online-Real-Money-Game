.class public final Lcom/appsflyer/internal/bc;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Lcom/appsflyer/internal/az;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/appsflyer/internal/bc$e;
    }
.end annotation


# instance fields
.field private AFInAppEventParameterName:Ljava/util/concurrent/ExecutorService;

.field private final AFInAppEventType:I

.field private AFKeystoreWrapper:Lcom/appsflyer/internal/z;

.field private AFLogger:Lcom/appsflyer/internal/by;

.field private AFVersionDeclaration:Lcom/appsflyer/internal/o;

.field private afDebugLog:Lcom/appsflyer/internal/cm;

.field private afErrorLog:Lcom/appsflyer/internal/dg;

.field private afInfoLog:Lcom/appsflyer/internal/au;

.field private afRDLog:Lcom/appsflyer/internal/ad;

.field private init:Lcom/appsflyer/internal/cd;

.field private valueOf:Lcom/appsflyer/PurchaseHandler;

.field public final values:Lcom/appsflyer/internal/ay;


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x1e

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    long-to-int v1, v0

    iput v1, p0, Lcom/appsflyer/internal/bc;->AFInAppEventType:I

    .line 3
    new-instance v0, Lcom/appsflyer/internal/ay;

    invoke-direct {v0}, Lcom/appsflyer/internal/ay;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    return-void
.end method

.method private declared-synchronized AFLogger$LogLevel()Lcom/appsflyer/internal/z;
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper:Lcom/appsflyer/internal/z;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/appsflyer/internal/z;

    .line 3
    new-instance v1, Lcom/appsflyer/internal/bd;

    iget v2, p0, Lcom/appsflyer/internal/bc;->AFInAppEventType:I

    invoke-direct {v1, v2}, Lcom/appsflyer/internal/bd;-><init>(I)V

    .line 4
    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->AFInAppEventType()Ljava/util/concurrent/ExecutorService;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/appsflyer/internal/z;-><init>(Lcom/appsflyer/internal/bd;Ljava/util/concurrent/ExecutorService;)V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper:Lcom/appsflyer/internal/z;

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper:Lcom/appsflyer/internal/z;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private declared-synchronized AFVersionDeclaration()Lcom/appsflyer/internal/ad;
    .locals 9

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->afRDLog:Lcom/appsflyer/internal/ad;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Ljava/util/concurrent/ThreadPoolExecutor;

    const/4 v2, 0x0

    const/4 v3, 0x1

    const-wide/16 v4, 0x12c

    sget-object v6, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v7, Lcom/appsflyer/internal/bc$2;

    invoke-direct {v7}, Lcom/appsflyer/internal/bc$2;-><init>()V

    new-instance v8, Lcom/appsflyer/internal/bc$e;

    invoke-direct {v8}, Lcom/appsflyer/internal/bc$e;-><init>()V

    move-object v1, v0

    invoke-direct/range {v1 .. v8}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;Ljava/util/concurrent/ThreadFactory;)V

    .line 3
    sget-object v1, Lcom/appsflyer/internal/d;->a:Lcom/appsflyer/internal/d;

    invoke-virtual {v0, v1}, Ljava/util/concurrent/ThreadPoolExecutor;->setRejectedExecutionHandler(Ljava/util/concurrent/RejectedExecutionHandler;)V

    .line 4
    new-instance v0, Lcom/appsflyer/internal/ad;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/appsflyer/internal/ad;-><init>(B)V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->afRDLog:Lcom/appsflyer/internal/ad;

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->afRDLog:Lcom/appsflyer/internal/ad;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public static synthetic a(Ljava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 0

    invoke-static {p0, p1}, Lcom/appsflyer/internal/bc;->valueOf(Ljava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;)V

    return-void
.end method

.method private declared-synchronized afWarnLog()Lcom/appsflyer/internal/ay;
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private static synthetic valueOf(Ljava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 0

    .line 9
    :try_start_0
    invoke-virtual {p1}, Ljava/util/concurrent/ThreadPoolExecutor;->getQueue()Ljava/util/concurrent/BlockingQueue;

    move-result-object p1

    invoke-interface {p1, p0}, Ljava/util/concurrent/BlockingQueue;->put(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/lang/InterruptedException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    .line 10
    :catch_0
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Thread;->interrupt()V

    return-void
.end method


# virtual methods
.method public final AFInAppEventParameterName()Lcom/appsflyer/internal/ba;
    .locals 4

    .line 1
    new-instance v0, Lcom/appsflyer/internal/ba;

    .line 2
    invoke-direct {p0}, Lcom/appsflyer/internal/bc;->AFLogger$LogLevel()Lcom/appsflyer/internal/z;

    move-result-object v1

    .line 3
    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object v2

    .line 4
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v3

    invoke-direct {v0, v1, v2, v3}, Lcom/appsflyer/internal/ba;-><init>(Lcom/appsflyer/internal/z;Lcom/appsflyer/internal/au;Lcom/appsflyer/AppsFlyerProperties;)V

    return-object v0
.end method

.method public final declared-synchronized AFInAppEventType()Ljava/util/concurrent/ExecutorService;
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->AFInAppEventParameterName:Ljava/util/concurrent/ExecutorService;

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Ljava/util/concurrent/Executors;->newCachedThreadPool()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->AFInAppEventParameterName:Ljava/util/concurrent/ExecutorService;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->AFInAppEventParameterName:Ljava/util/concurrent/ExecutorService;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized AFKeystoreWrapper()Lcom/appsflyer/internal/au;
    .locals 4

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->afInfoLog:Lcom/appsflyer/internal/au;

    if-nez v0, :cond_1

    .line 2
    new-instance v0, Lcom/appsflyer/internal/au;

    invoke-direct {p0}, Lcom/appsflyer/internal/bc;->afWarnLog()Lcom/appsflyer/internal/ay;

    move-result-object v1

    .line 3
    new-instance v2, Lcom/appsflyer/internal/at;

    .line 4
    iget-object v3, p0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    .line 5
    iget-object v3, v3, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    if-eqz v3, :cond_0

    .line 6
    invoke-static {v3}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v3

    invoke-direct {v2, v3}, Lcom/appsflyer/internal/at;-><init>(Landroid/content/SharedPreferences;)V

    .line 7
    invoke-direct {v0, v1, v2}, Lcom/appsflyer/internal/au;-><init>(Lcom/appsflyer/internal/ay;Lcom/appsflyer/internal/bz;)V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->afInfoLog:Lcom/appsflyer/internal/au;

    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Context must be set via setContext method before calling this dependency."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 9
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->afInfoLog:Lcom/appsflyer/internal/au;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized AFLogger()Lcom/appsflyer/internal/by;
    .locals 11

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->AFLogger:Lcom/appsflyer/internal/by;

    if-nez v0, :cond_0

    .line 2
    new-instance v5, Lcom/appsflyer/internal/cb;

    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->values()Lcom/appsflyer/internal/bz;

    move-result-object v0

    invoke-direct {v5, v0}, Lcom/appsflyer/internal/cb;-><init>(Lcom/appsflyer/internal/bz;)V

    .line 3
    new-instance v7, Lcom/appsflyer/internal/ce;

    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object v0

    invoke-direct {v7, v0, v5}, Lcom/appsflyer/internal/ce;-><init>(Lcom/appsflyer/internal/au;Lcom/appsflyer/internal/cb;)V

    .line 4
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v8

    .line 5
    new-instance v0, Lcom/appsflyer/internal/by;

    new-instance v2, Lcom/appsflyer/internal/bx;

    invoke-direct {v2}, Lcom/appsflyer/internal/bx;-><init>()V

    .line 6
    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object v3

    .line 7
    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->afRDLog()Lcom/appsflyer/internal/cd;

    move-result-object v4

    .line 8
    new-instance v6, Lcom/appsflyer/internal/ba;

    .line 9
    invoke-direct {p0}, Lcom/appsflyer/internal/bc;->AFLogger$LogLevel()Lcom/appsflyer/internal/z;

    move-result-object v1

    .line 10
    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object v9

    .line 11
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v10

    invoke-direct {v6, v1, v9, v10}, Lcom/appsflyer/internal/ba;-><init>(Lcom/appsflyer/internal/z;Lcom/appsflyer/internal/au;Lcom/appsflyer/AppsFlyerProperties;)V

    .line 12
    invoke-direct {p0}, Lcom/appsflyer/internal/bc;->AFVersionDeclaration()Lcom/appsflyer/internal/ad;

    move-result-object v9

    move-object v1, v0

    invoke-direct/range {v1 .. v9}, Lcom/appsflyer/internal/by;-><init>(Lcom/appsflyer/internal/bx;Lcom/appsflyer/internal/au;Lcom/appsflyer/internal/cd;Lcom/appsflyer/internal/cb;Lcom/appsflyer/internal/ba;Lcom/appsflyer/internal/ce;Ljava/util/concurrent/Executor;Lcom/appsflyer/internal/ad;)V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->AFLogger:Lcom/appsflyer/internal/by;

    .line 13
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->AFLogger:Lcom/appsflyer/internal/by;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized afDebugLog()Lcom/appsflyer/internal/dg;
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->afErrorLog:Lcom/appsflyer/internal/dg;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/appsflyer/internal/dg;

    invoke-direct {v0}, Lcom/appsflyer/internal/dg;-><init>()V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->afErrorLog:Lcom/appsflyer/internal/dg;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->afErrorLog:Lcom/appsflyer/internal/dg;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized afErrorLog()Lcom/appsflyer/internal/aj;
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-static {}, Lcom/appsflyer/internal/aj;->values()Lcom/appsflyer/internal/aj;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized afInfoLog()Lcom/appsflyer/internal/cm;
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->afDebugLog:Lcom/appsflyer/internal/cm;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/appsflyer/internal/cm;

    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->values()Lcom/appsflyer/internal/bz;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/appsflyer/internal/cm;-><init>(Lcom/appsflyer/internal/bz;)V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->afDebugLog:Lcom/appsflyer/internal/cm;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->afDebugLog:Lcom/appsflyer/internal/cm;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized afRDLog()Lcom/appsflyer/internal/cd;
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->init:Lcom/appsflyer/internal/cd;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/appsflyer/internal/cd;

    invoke-direct {p0}, Lcom/appsflyer/internal/bc;->afWarnLog()Lcom/appsflyer/internal/ay;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/appsflyer/internal/cd;-><init>(Lcom/appsflyer/internal/ay;)V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->init:Lcom/appsflyer/internal/cd;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->init:Lcom/appsflyer/internal/cd;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized init()Lcom/appsflyer/internal/o;
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->AFVersionDeclaration:Lcom/appsflyer/internal/o;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/appsflyer/internal/o;

    invoke-direct {p0}, Lcom/appsflyer/internal/bc;->afWarnLog()Lcom/appsflyer/internal/ay;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/appsflyer/internal/o;-><init>(Lcom/appsflyer/internal/ay;)V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->AFVersionDeclaration:Lcom/appsflyer/internal/o;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->AFVersionDeclaration:Lcom/appsflyer/internal/o;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final declared-synchronized valueOf()Lcom/appsflyer/PurchaseHandler;
    .locals 5

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->valueOf:Lcom/appsflyer/PurchaseHandler;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/appsflyer/PurchaseHandler;

    .line 3
    new-instance v1, Lcom/appsflyer/internal/ba;

    .line 4
    invoke-direct {p0}, Lcom/appsflyer/internal/bc;->AFLogger$LogLevel()Lcom/appsflyer/internal/z;

    move-result-object v2

    .line 5
    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object v3

    .line 6
    invoke-static {}, Lcom/appsflyer/AppsFlyerProperties;->getInstance()Lcom/appsflyer/AppsFlyerProperties;

    move-result-object v4

    invoke-direct {v1, v2, v3, v4}, Lcom/appsflyer/internal/ba;-><init>(Lcom/appsflyer/internal/z;Lcom/appsflyer/internal/au;Lcom/appsflyer/AppsFlyerProperties;)V

    .line 7
    invoke-virtual {p0}, Lcom/appsflyer/internal/bc;->AFKeystoreWrapper()Lcom/appsflyer/internal/au;

    move-result-object v2

    invoke-direct {v0, v1, v2}, Lcom/appsflyer/PurchaseHandler;-><init>(Lcom/appsflyer/internal/ba;Lcom/appsflyer/internal/au;)V

    iput-object v0, p0, Lcom/appsflyer/internal/bc;->valueOf:Lcom/appsflyer/PurchaseHandler;

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/appsflyer/internal/bc;->valueOf:Lcom/appsflyer/PurchaseHandler;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public final values()Lcom/appsflyer/internal/bz;
    .locals 2

    .line 1
    new-instance v0, Lcom/appsflyer/internal/at;

    .line 2
    iget-object v1, p0, Lcom/appsflyer/internal/bc;->values:Lcom/appsflyer/internal/ay;

    .line 3
    iget-object v1, v1, Lcom/appsflyer/internal/ay;->valueOf:Landroid/content/Context;

    if-eqz v1, :cond_0

    .line 4
    invoke-static {v1}, Lcom/appsflyer/internal/ab;->values(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/appsflyer/internal/at;-><init>(Landroid/content/SharedPreferences;)V

    return-object v0

    .line 5
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Context must be set via setContext method before calling this dependency."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

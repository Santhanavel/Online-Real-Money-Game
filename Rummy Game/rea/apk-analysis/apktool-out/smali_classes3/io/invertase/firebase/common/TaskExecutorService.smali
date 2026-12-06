.class public Lio/invertase/firebase/common/TaskExecutorService;
.super Ljava/lang/Object;
.source "TaskExecutorService.java"


# static fields
.field private static final KEEP_ALIVE_SECONDS_KEY:Ljava/lang/String; = "android_task_executor_keep_alive_seconds"

.field private static final MAXIMUM_POOL_SIZE_KEY:Ljava/lang/String; = "android_task_executor_maximum_pool_size"

.field private static final executors:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/ExecutorService;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final executeInFallback:Ljava/util/concurrent/RejectedExecutionHandler;

.field private final keepAliveSeconds:I

.field private final maximumPoolSize:I

.field private final name:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    return-void
.end method

.method constructor <init>(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lio/invertase/firebase/common/e;

    invoke-direct {v0, p0}, Lio/invertase/firebase/common/e;-><init>(Lio/invertase/firebase/common/TaskExecutorService;)V

    iput-object v0, p0, Lio/invertase/firebase/common/TaskExecutorService;->executeInFallback:Ljava/util/concurrent/RejectedExecutionHandler;

    .line 3
    iput-object p1, p0, Lio/invertase/firebase/common/TaskExecutorService;->name:Ljava/lang/String;

    .line 4
    invoke-static {}, Lio/invertase/firebase/common/ReactNativeFirebaseJSON;->getSharedInstance()Lio/invertase/firebase/common/ReactNativeFirebaseJSON;

    move-result-object p1

    const-string v0, "android_task_executor_maximum_pool_size"

    const/4 v1, 0x1

    .line 5
    invoke-virtual {p1, v0, v1}, Lio/invertase/firebase/common/ReactNativeFirebaseJSON;->getIntValue(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, Lio/invertase/firebase/common/TaskExecutorService;->maximumPoolSize:I

    const-string v0, "android_task_executor_keep_alive_seconds"

    const/4 v1, 0x3

    .line 6
    invoke-virtual {p1, v0, v1}, Lio/invertase/firebase/common/ReactNativeFirebaseJSON;->getIntValue(Ljava/lang/String;I)I

    move-result p1

    iput p1, p0, Lio/invertase/firebase/common/TaskExecutorService;->keepAliveSeconds:I

    return-void
.end method

.method private getNewExecutor(Z)Ljava/util/concurrent/ExecutorService;
    .locals 7

    if-eqz p1, :cond_0

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    return-object p1

    .line 2
    :cond_0
    new-instance p1, Ljava/util/concurrent/ThreadPoolExecutor;

    const/4 v1, 0x0

    iget v2, p0, Lio/invertase/firebase/common/TaskExecutorService;->maximumPoolSize:I

    iget v0, p0, Lio/invertase/firebase/common/TaskExecutorService;->keepAliveSeconds:I

    int-to-long v3, v0

    sget-object v5, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    new-instance v6, Ljava/util/concurrent/SynchronousQueue;

    invoke-direct {v6}, Ljava/util/concurrent/SynchronousQueue;-><init>()V

    move-object v0, p1

    invoke-direct/range {v0 .. v6}, Ljava/util/concurrent/ThreadPoolExecutor;-><init>(IIJLjava/util/concurrent/TimeUnit;Ljava/util/concurrent/BlockingQueue;)V

    .line 3
    iget-object v0, p0, Lio/invertase/firebase/common/TaskExecutorService;->executeInFallback:Ljava/util/concurrent/RejectedExecutionHandler;

    invoke-virtual {p1, v0}, Ljava/util/concurrent/ThreadPoolExecutor;->setRejectedExecutionHandler(Ljava/util/concurrent/RejectedExecutionHandler;)V

    return-object p1
.end method


# virtual methods
.method public synthetic a(Ljava/lang/Runnable;Ljava/util/concurrent/ThreadPoolExecutor;)V
    .locals 1

    .line 1
    invoke-virtual {p2}, Ljava/util/concurrent/ThreadPoolExecutor;->isShutdown()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p2}, Ljava/util/concurrent/ThreadPoolExecutor;->isTerminated()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-virtual {p2}, Ljava/util/concurrent/ThreadPoolExecutor;->isTerminating()Z

    move-result p2

    if-eqz p2, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p0}, Lio/invertase/firebase/common/TaskExecutorService;->getTransactionalExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object p2

    .line 3
    invoke-interface {p2, p1}, Ljava/util/concurrent/ExecutorService;->execute(Ljava/lang/Runnable;)V

    :cond_1
    :goto_0
    return-void
.end method

.method public getExecutor()Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 1
    iget v0, p0, Lio/invertase/firebase/common/TaskExecutorService;->maximumPoolSize:I

    const/4 v1, 0x1

    if-gt v0, v1, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    const-string v0, ""

    .line 2
    invoke-virtual {p0, v1, v0}, Lio/invertase/firebase/common/TaskExecutorService;->getExecutor(ZLjava/lang/String;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    return-object v0
.end method

.method public getExecutor(ZLjava/lang/String;)Ljava/util/concurrent/ExecutorService;
    .locals 2

    .line 3
    invoke-virtual {p0, p1, p2}, Lio/invertase/firebase/common/TaskExecutorService;->getExecutorName(ZLjava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 4
    sget-object v0, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    monitor-enter v0

    .line 5
    :try_start_0
    sget-object v1, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    invoke-interface {v1, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/concurrent/ExecutorService;

    if-nez v1, :cond_0

    .line 6
    invoke-direct {p0, p1}, Lio/invertase/firebase/common/TaskExecutorService;->getNewExecutor(Z)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    .line 7
    sget-object v1, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    invoke-interface {v1, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 8
    monitor-exit v0

    return-object p1

    .line 9
    :cond_0
    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception p1

    .line 10
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public getExecutorName(ZLjava/lang/String;)Ljava/lang/String;
    .locals 1

    if-eqz p1, :cond_0

    .line 1
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, Lio/invertase/firebase/common/TaskExecutorService;->name:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "TransactionalExecutor"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, Lio/invertase/firebase/common/TaskExecutorService;->name:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "Executor"

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public getTransactionalExecutor()Ljava/util/concurrent/ExecutorService;
    .locals 2

    const/4 v0, 0x1

    const-string v1, ""

    .line 1
    invoke-virtual {p0, v0, v1}, Lio/invertase/firebase/common/TaskExecutorService;->getExecutor(ZLjava/lang/String;)Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    return-object v0
.end method

.method public getTransactionalExecutor(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;
    .locals 1

    .line 2
    iget v0, p0, Lio/invertase/firebase/common/TaskExecutorService;->maximumPoolSize:I

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const-string p1, ""

    :goto_0
    const/4 v0, 0x1

    .line 3
    invoke-virtual {p0, v0, p1}, Lio/invertase/firebase/common/TaskExecutorService;->getExecutor(ZLjava/lang/String;)Ljava/util/concurrent/ExecutorService;

    move-result-object p1

    return-object p1
.end method

.method public removeExecutor(Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    monitor-enter v0

    .line 2
    :try_start_0
    sget-object v1, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/concurrent/ExecutorService;

    if-eqz v1, :cond_0

    .line 3
    invoke-interface {v1}, Ljava/util/concurrent/ExecutorService;->shutdownNow()Ljava/util/List;

    .line 4
    sget-object v1, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    invoke-interface {v1, p1}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public shutdown()V
    .locals 4

    .line 1
    sget-object v0, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    monitor-enter v0

    .line 2
    :try_start_0
    new-instance v1, Ljava/util/ArrayList;

    sget-object v2, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    invoke-interface {v2}, Ljava/util/Map;->keySet()Ljava/util/Set;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 3
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 4
    iget-object v3, p0, Lio/invertase/firebase/common/TaskExecutorService;->name:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v3

    if-nez v3, :cond_0

    .line 5
    sget-object v3, Lio/invertase/firebase/common/TaskExecutorService;->executors:Ljava/util/Map;

    invoke-interface {v3, v2}, Ljava/util/Map;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p0, v2}, Lio/invertase/firebase/common/TaskExecutorService;->removeExecutor(Ljava/lang/String;)V

    goto :goto_0

    .line 7
    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

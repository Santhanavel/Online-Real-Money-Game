.class Lp1/b/b/a/e$a;
.super Ljava/lang/Object;
.source "DiskStorageCache.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lp1/b/b/a/e;-><init>(Lp1/b/b/a/d;Lp1/b/b/a/h;Lp1/b/b/a/e$c;Lcom/facebook/cache/common/CacheEventListener;Lcom/facebook/cache/common/CacheErrorLogger;Lp1/b/d/a/b;Ljava/util/concurrent/Executor;Z)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lp1/b/b/a/e;


# direct methods
.method constructor <init>(Lp1/b/b/a/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp1/b/b/a/e$a;->a:Lp1/b/b/a/e;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lp1/b/b/a/e$a;->a:Lp1/b/b/a/e;

    invoke-static {v0}, Lp1/b/b/a/e;->h(Lp1/b/b/a/e;)Ljava/lang/Object;

    move-result-object v0

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lp1/b/b/a/e$a;->a:Lp1/b/b/a/e;

    invoke-static {v1}, Lp1/b/b/a/e;->i(Lp1/b/b/a/e;)Z

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    iget-object v0, p0, Lp1/b/b/a/e$a;->a:Lp1/b/b/a/e;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lp1/b/b/a/e;->j(Lp1/b/b/a/e;Z)Z

    .line 5
    iget-object v0, p0, Lp1/b/b/a/e$a;->a:Lp1/b/b/a/e;

    invoke-static {v0}, Lp1/b/b/a/e;->k(Lp1/b/b/a/e;)Ljava/util/concurrent/CountDownLatch;

    move-result-object v0

    invoke-virtual {v0}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :catchall_0
    move-exception v1

    .line 6
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method

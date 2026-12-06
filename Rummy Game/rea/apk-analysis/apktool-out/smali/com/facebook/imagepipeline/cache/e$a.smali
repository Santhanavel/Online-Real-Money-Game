.class Lcom/facebook/imagepipeline/cache/e$a;
.super Ljava/lang/Object;
.source "BufferedDiskCache.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/cache/e;->o(Lcom/facebook/cache/common/b;Ljava/util/concurrent/atomic/AtomicBoolean;)Lbolts/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/facebook/imagepipeline/image/d;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Ljava/util/concurrent/atomic/AtomicBoolean;

.field final synthetic c:Lcom/facebook/cache/common/b;

.field final synthetic d:Lcom/facebook/imagepipeline/cache/e;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/cache/e;Ljava/lang/Object;Ljava/util/concurrent/atomic/AtomicBoolean;Lcom/facebook/cache/common/b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/cache/e$a;->d:Lcom/facebook/imagepipeline/cache/e;

    iput-object p2, p0, Lcom/facebook/imagepipeline/cache/e$a;->a:Ljava/lang/Object;

    iput-object p3, p0, Lcom/facebook/imagepipeline/cache/e$a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    iput-object p4, p0, Lcom/facebook/imagepipeline/cache/e$a;->c:Lcom/facebook/cache/common/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Lcom/facebook/imagepipeline/image/d;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/cache/e$a;->a:Ljava/lang/Object;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/facebook/imagepipeline/g/a;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 2
    :try_start_0
    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v2}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v2

    if-nez v2, :cond_4

    .line 3
    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$a;->d:Lcom/facebook/imagepipeline/cache/e;

    invoke-static {v2}, Lcom/facebook/imagepipeline/cache/e;->b(Lcom/facebook/imagepipeline/cache/e;)Lcom/facebook/imagepipeline/cache/x;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/imagepipeline/cache/e$a;->c:Lcom/facebook/cache/common/b;

    invoke-virtual {v2, v3}, Lcom/facebook/imagepipeline/cache/x;->c(Lcom/facebook/cache/common/b;)Lcom/facebook/imagepipeline/image/d;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 4
    invoke-static {}, Lcom/facebook/imagepipeline/cache/e;->c()Ljava/lang/Class;

    move-result-object v1

    const-string v3, "Found image for %s in staging area"

    iget-object v4, p0, Lcom/facebook/imagepipeline/cache/e$a;->c:Lcom/facebook/cache/common/b;

    invoke-interface {v4}, Lcom/facebook/cache/common/b;->c()Ljava/lang/String;

    move-result-object v4

    invoke-static {v1, v3, v4}, Lp1/b/d/d/a;->v(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    iget-object v1, p0, Lcom/facebook/imagepipeline/cache/e$a;->d:Lcom/facebook/imagepipeline/cache/e;

    invoke-static {v1}, Lcom/facebook/imagepipeline/cache/e;->d(Lcom/facebook/imagepipeline/cache/e;)Lcom/facebook/imagepipeline/cache/o;

    move-result-object v1

    iget-object v3, p0, Lcom/facebook/imagepipeline/cache/e$a;->c:Lcom/facebook/cache/common/b;

    invoke-interface {v1, v3}, Lcom/facebook/imagepipeline/cache/o;->m(Lcom/facebook/cache/common/b;)V

    goto :goto_0

    .line 6
    :cond_0
    invoke-static {}, Lcom/facebook/imagepipeline/cache/e;->c()Ljava/lang/Class;

    move-result-object v2

    const-string v3, "Did not find image for %s in staging area"

    iget-object v4, p0, Lcom/facebook/imagepipeline/cache/e$a;->c:Lcom/facebook/cache/common/b;

    invoke-interface {v4}, Lcom/facebook/cache/common/b;->c()Ljava/lang/String;

    move-result-object v4

    invoke-static {v2, v3, v4}, Lp1/b/d/d/a;->v(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    .line 7
    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$a;->d:Lcom/facebook/imagepipeline/cache/e;

    invoke-static {v2}, Lcom/facebook/imagepipeline/cache/e;->d(Lcom/facebook/imagepipeline/cache/e;)Lcom/facebook/imagepipeline/cache/o;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/imagepipeline/cache/e$a;->c:Lcom/facebook/cache/common/b;

    invoke-interface {v2, v3}, Lcom/facebook/imagepipeline/cache/o;->h(Lcom/facebook/cache/common/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 8
    :try_start_1
    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$a;->d:Lcom/facebook/imagepipeline/cache/e;

    iget-object v3, p0, Lcom/facebook/imagepipeline/cache/e$a;->c:Lcom/facebook/cache/common/b;

    invoke-static {v2, v3}, Lcom/facebook/imagepipeline/cache/e;->e(Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/cache/common/b;)Lcom/facebook/common/memory/PooledByteBuffer;

    move-result-object v2
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    if-nez v2, :cond_1

    .line 9
    invoke-static {v0}, Lcom/facebook/imagepipeline/g/a;->f(Ljava/lang/Object;)V

    return-object v1

    .line 10
    :cond_1
    :try_start_2
    invoke-static {v2}, Lcom/facebook/common/references/a;->x(Ljava/io/Closeable;)Lcom/facebook/common/references/a;

    move-result-object v2
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 11
    :try_start_3
    new-instance v3, Lcom/facebook/imagepipeline/image/d;

    invoke-direct {v3, v2}, Lcom/facebook/imagepipeline/image/d;-><init>(Lcom/facebook/common/references/a;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    .line 12
    :try_start_4
    invoke-static {v2}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_0
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    move-object v2, v3

    .line 13
    :goto_0
    :try_start_5
    invoke-static {}, Ljava/lang/Thread;->interrupted()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 14
    invoke-static {}, Lcom/facebook/imagepipeline/cache/e;->c()Ljava/lang/Class;

    move-result-object v1

    const-string v3, "Host thread was interrupted, decreasing reference count"

    invoke-static {v1, v3}, Lp1/b/d/d/a;->u(Ljava/lang/Class;Ljava/lang/String;)V

    if-eqz v2, :cond_2

    .line 15
    invoke-virtual {v2}, Lcom/facebook/imagepipeline/image/d;->close()V

    .line 16
    :cond_2
    new-instance v1, Ljava/lang/InterruptedException;

    invoke-direct {v1}, Ljava/lang/InterruptedException;-><init>()V

    throw v1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 17
    :cond_3
    invoke-static {v0}, Lcom/facebook/imagepipeline/g/a;->f(Ljava/lang/Object;)V

    return-object v2

    :catchall_0
    move-exception v3

    .line 18
    :try_start_6
    invoke-static {v2}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    .line 19
    throw v3
    :try_end_6
    .catch Ljava/lang/Exception; {:try_start_6 .. :try_end_6} :catch_0
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    .line 20
    :catch_0
    invoke-static {v0}, Lcom/facebook/imagepipeline/g/a;->f(Ljava/lang/Object;)V

    return-object v1

    .line 21
    :cond_4
    :try_start_7
    new-instance v1, Ljava/util/concurrent/CancellationException;

    invoke-direct {v1}, Ljava/util/concurrent/CancellationException;-><init>()V

    throw v1
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_1

    :catchall_1
    move-exception v1

    .line 22
    :try_start_8
    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$a;->a:Ljava/lang/Object;

    invoke-static {v2, v1}, Lcom/facebook/imagepipeline/g/a;->c(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 23
    throw v1
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_2

    :catchall_2
    move-exception v1

    .line 24
    invoke-static {v0}, Lcom/facebook/imagepipeline/g/a;->f(Ljava/lang/Object;)V

    .line 25
    throw v1
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/cache/e$a;->a()Lcom/facebook/imagepipeline/image/d;

    move-result-object v0

    return-object v0
.end method

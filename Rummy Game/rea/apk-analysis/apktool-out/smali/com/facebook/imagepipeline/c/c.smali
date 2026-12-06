.class public Lcom/facebook/imagepipeline/c/c;
.super Ljava/lang/Object;
.source "DiskStorageCacheFactory.java"

# interfaces
.implements Lcom/facebook/imagepipeline/c/g;


# instance fields
.field private a:Lcom/facebook/imagepipeline/c/d;


# direct methods
.method public constructor <init>(Lcom/facebook/imagepipeline/c/d;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/facebook/imagepipeline/c/c;->a:Lcom/facebook/imagepipeline/c/d;

    return-void
.end method

.method public static b(Lp1/b/b/a/c;Lp1/b/b/a/d;)Lp1/b/b/a/e;
    .locals 1

    .line 1
    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-static {p0, p1, v0}, Lcom/facebook/imagepipeline/c/c;->c(Lp1/b/b/a/c;Lp1/b/b/a/d;Ljava/util/concurrent/Executor;)Lp1/b/b/a/e;

    move-result-object p0

    return-object p0
.end method

.method public static c(Lp1/b/b/a/c;Lp1/b/b/a/d;Ljava/util/concurrent/Executor;)Lp1/b/b/a/e;
    .locals 10

    .line 1
    new-instance v7, Lp1/b/b/a/e$c;

    .line 2
    invoke-virtual {p0}, Lp1/b/b/a/c;->k()J

    move-result-wide v1

    .line 3
    invoke-virtual {p0}, Lp1/b/b/a/c;->j()J

    move-result-wide v3

    .line 4
    invoke-virtual {p0}, Lp1/b/b/a/c;->f()J

    move-result-wide v5

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Lp1/b/b/a/e$c;-><init>(JJJ)V

    .line 5
    new-instance v9, Lp1/b/b/a/e;

    .line 6
    invoke-virtual {p0}, Lp1/b/b/a/c;->h()Lp1/b/b/a/h;

    move-result-object v2

    .line 7
    invoke-virtual {p0}, Lp1/b/b/a/c;->e()Lcom/facebook/cache/common/CacheEventListener;

    move-result-object v4

    .line 8
    invoke-virtual {p0}, Lp1/b/b/a/c;->d()Lcom/facebook/cache/common/CacheErrorLogger;

    move-result-object v5

    .line 9
    invoke-virtual {p0}, Lp1/b/b/a/c;->g()Lp1/b/d/a/b;

    move-result-object v6

    .line 10
    invoke-virtual {p0}, Lp1/b/b/a/c;->i()Z

    move-result v8

    move-object v0, v9

    move-object v1, p1

    move-object v3, v7

    move-object v7, p2

    invoke-direct/range {v0 .. v8}, Lp1/b/b/a/e;-><init>(Lp1/b/b/a/d;Lp1/b/b/a/h;Lp1/b/b/a/e$c;Lcom/facebook/cache/common/CacheEventListener;Lcom/facebook/cache/common/CacheErrorLogger;Lp1/b/d/a/b;Ljava/util/concurrent/Executor;Z)V

    return-object v9
.end method


# virtual methods
.method public a(Lp1/b/b/a/c;)Lp1/b/b/a/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/c;->a:Lcom/facebook/imagepipeline/c/d;

    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/c/d;->a(Lp1/b/b/a/c;)Lp1/b/b/a/d;

    move-result-object v0

    invoke-static {p1, v0}, Lcom/facebook/imagepipeline/c/c;->b(Lp1/b/b/a/c;Lp1/b/b/a/d;)Lp1/b/b/a/e;

    move-result-object p1

    return-object p1
.end method

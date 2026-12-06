.class public Lcom/facebook/imagepipeline/backends/okhttp3/b;
.super Lcom/facebook/imagepipeline/producers/c;
.source "OkHttpNetworkFetcher.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/imagepipeline/backends/okhttp3/b$c;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/imagepipeline/producers/c<",
        "Lcom/facebook/imagepipeline/backends/okhttp3/b$c;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lokhttp3/f$a;

.field private final b:Lokhttp3/e;

.field private c:Ljava/util/concurrent/Executor;


# direct methods
.method public constructor <init>(Lokhttp3/c0;)V
    .locals 1

    .line 1
    invoke-virtual {p1}, Lokhttp3/c0;->n()Lokhttp3/r;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/r;->d()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    invoke-direct {p0, p1, v0}, Lcom/facebook/imagepipeline/backends/okhttp3/b;-><init>(Lokhttp3/f$a;Ljava/util/concurrent/Executor;)V

    return-void
.end method

.method public constructor <init>(Lokhttp3/f$a;Ljava/util/concurrent/Executor;)V
    .locals 1

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, p1, p2, v0}, Lcom/facebook/imagepipeline/backends/okhttp3/b;-><init>(Lokhttp3/f$a;Ljava/util/concurrent/Executor;Z)V

    return-void
.end method

.method public constructor <init>(Lokhttp3/f$a;Ljava/util/concurrent/Executor;Z)V
    .locals 0

    .line 3
    invoke-direct {p0}, Lcom/facebook/imagepipeline/producers/c;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b;->a:Lokhttp3/f$a;

    .line 5
    iput-object p2, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b;->c:Ljava/util/concurrent/Executor;

    if-eqz p3, :cond_0

    .line 6
    new-instance p1, Lokhttp3/e$a;

    invoke-direct {p1}, Lokhttp3/e$a;-><init>()V

    invoke-virtual {p1}, Lokhttp3/e$a;->e()Lokhttp3/e$a;

    invoke-virtual {p1}, Lokhttp3/e$a;->a()Lokhttp3/e;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    iput-object p1, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b;->b:Lokhttp3/e;

    return-void
.end method

.method static synthetic f(Lcom/facebook/imagepipeline/backends/okhttp3/b;)Ljava/util/concurrent/Executor;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b;->c:Ljava/util/concurrent/Executor;

    return-object p0
.end method

.method static synthetic g(Lcom/facebook/imagepipeline/backends/okhttp3/b;Lokhttp3/f;Ljava/lang/Exception;Lcom/facebook/imagepipeline/producers/j0$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/imagepipeline/backends/okhttp3/b;->l(Lokhttp3/f;Ljava/lang/Exception;Lcom/facebook/imagepipeline/producers/j0$a;)V

    return-void
.end method

.method private l(Lokhttp3/f;Ljava/lang/Exception;Lcom/facebook/imagepipeline/producers/j0$a;)V
    .locals 0

    .line 1
    invoke-interface {p1}, Lokhttp3/f;->a0()Z

    move-result p1

    if-eqz p1, :cond_0

    .line 2
    invoke-interface {p3}, Lcom/facebook/imagepipeline/producers/j0$a;->a()V

    goto :goto_0

    .line 3
    :cond_0
    invoke-interface {p3, p2}, Lcom/facebook/imagepipeline/producers/j0$a;->onFailure(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public bridge synthetic a(Lcom/facebook/imagepipeline/producers/w;I)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/imagepipeline/backends/okhttp3/b;->m(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;I)V

    return-void
.end method

.method public bridge synthetic c(Lcom/facebook/imagepipeline/producers/w;I)Ljava/util/Map;
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/imagepipeline/backends/okhttp3/b;->k(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;I)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d(Lcom/facebook/imagepipeline/producers/w;Lcom/facebook/imagepipeline/producers/j0$a;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/imagepipeline/backends/okhttp3/b;->i(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;)V

    return-void
.end method

.method public bridge synthetic e(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)Lcom/facebook/imagepipeline/producers/w;
    .locals 0

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/facebook/imagepipeline/backends/okhttp3/b;->h(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)Lcom/facebook/imagepipeline/backends/okhttp3/b$c;

    move-result-object p1

    return-object p1
.end method

.method public h(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)Lcom/facebook/imagepipeline/backends/okhttp3/b$c;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/l<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;",
            "Lcom/facebook/imagepipeline/producers/o0;",
            ")",
            "Lcom/facebook/imagepipeline/backends/okhttp3/b$c;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;

    invoke-direct {v0, p1, p2}, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;-><init>(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V

    return-object v0
.end method

.method public i(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;)V
    .locals 3

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iput-wide v0, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->f:J

    .line 2
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/producers/w;->g()Landroid/net/Uri;

    move-result-object v0

    .line 3
    :try_start_0
    new-instance v1, Lokhttp3/d0$a;

    invoke-direct {v1}, Lokhttp3/d0$a;-><init>()V

    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    invoke-virtual {v1}, Lokhttp3/d0$a;->d()Lokhttp3/d0$a;

    .line 4
    iget-object v0, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b;->b:Lokhttp3/e;

    if-eqz v0, :cond_0

    .line 5
    iget-object v0, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b;->b:Lokhttp3/e;

    invoke-virtual {v1, v0}, Lokhttp3/d0$a;->c(Lokhttp3/e;)Lokhttp3/d0$a;

    .line 6
    :cond_0
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/producers/w;->b()Lcom/facebook/imagepipeline/producers/o0;

    move-result-object v0

    invoke-interface {v0}, Lcom/facebook/imagepipeline/producers/o0;->e()Lcom/facebook/imagepipeline/request/ImageRequest;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/request/ImageRequest;->b()Lcom/facebook/imagepipeline/common/a;

    move-result-object v0

    if-eqz v0, :cond_1

    const-string v2, "Range"

    .line 7
    invoke-virtual {v0}, Lcom/facebook/imagepipeline/common/a;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v2, v0}, Lokhttp3/d0$a;->a(Ljava/lang/String;Ljava/lang/String;)Lokhttp3/d0$a;

    .line 8
    :cond_1
    invoke-virtual {v1}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object v0

    invoke-virtual {p0, p1, p2, v0}, Lcom/facebook/imagepipeline/backends/okhttp3/b;->j(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;Lokhttp3/d0;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    .line 9
    invoke-interface {p2, p1}, Lcom/facebook/imagepipeline/producers/j0$a;->onFailure(Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method protected j(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;Lokhttp3/d0;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b;->a:Lokhttp3/f$a;

    invoke-interface {v0, p3}, Lokhttp3/f$a;->a(Lokhttp3/d0;)Lokhttp3/f;

    move-result-object p3

    .line 2
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/producers/w;->b()Lcom/facebook/imagepipeline/producers/o0;

    move-result-object v0

    new-instance v1, Lcom/facebook/imagepipeline/backends/okhttp3/b$a;

    invoke-direct {v1, p0, p3}, Lcom/facebook/imagepipeline/backends/okhttp3/b$a;-><init>(Lcom/facebook/imagepipeline/backends/okhttp3/b;Lokhttp3/f;)V

    .line 3
    invoke-interface {v0, v1}, Lcom/facebook/imagepipeline/producers/o0;->f(Lcom/facebook/imagepipeline/producers/p0;)V

    .line 4
    new-instance v0, Lcom/facebook/imagepipeline/backends/okhttp3/b$b;

    invoke-direct {v0, p0, p1, p2}, Lcom/facebook/imagepipeline/backends/okhttp3/b$b;-><init>(Lcom/facebook/imagepipeline/backends/okhttp3/b;Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;)V

    invoke-static {p3, v0}, Lcom/google/firebase/perf/network/FirebasePerfOkHttpClient;->enqueue(Lokhttp3/f;Lokhttp3/g;)V

    return-void
.end method

.method public k(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;I)Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/backends/okhttp3/b$c;",
            "I)",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/HashMap;

    const/4 v1, 0x4

    invoke-direct {v0, v1}, Ljava/util/HashMap;-><init>(I)V

    .line 2
    iget-wide v1, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->g:J

    iget-wide v3, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->f:J

    sub-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v1

    const-string v2, "queue_time"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    iget-wide v1, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->h:J

    iget-wide v3, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->g:J

    sub-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object v1

    const-string v2, "fetch_time"

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 4
    iget-wide v1, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->h:J

    iget-wide v3, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->f:J

    sub-long/2addr v1, v3

    invoke-static {v1, v2}, Ljava/lang/Long;->toString(J)Ljava/lang/String;

    move-result-object p1

    const-string v1, "total_time"

    invoke-interface {v0, v1, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 5
    invoke-static {p2}, Ljava/lang/Integer;->toString(I)Ljava/lang/String;

    move-result-object p1

    const-string p2, "image_size"

    invoke-interface {v0, p2, p1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method public m(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;I)V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iput-wide v0, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->h:J

    return-void
.end method

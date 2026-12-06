.class Lcom/facebook/react/modules/fresco/b;
.super Lcom/facebook/imagepipeline/backends/okhttp3/b;
.source "ReactOkHttpNetworkFetcher.java"


# instance fields
.field private final d:Lokhttp3/c0;


# direct methods
.method public constructor <init>(Lokhttp3/c0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/backends/okhttp3/b;-><init>(Lokhttp3/c0;)V

    .line 2
    iput-object p1, p0, Lcom/facebook/react/modules/fresco/b;->d:Lokhttp3/c0;

    .line 3
    invoke-virtual {p1}, Lokhttp3/c0;->n()Lokhttp3/r;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/r;->d()Ljava/util/concurrent/ExecutorService;

    return-void
.end method

.method private n(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReadableMap;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_0
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableMap;->keySetIterator()Lcom/facebook/react/bridge/ReadableMapKeySetIterator;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    .line 3
    :goto_0
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->hasNextKey()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 4
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableMapKeySetIterator;->nextKey()Ljava/lang/String;

    move-result-object v2

    .line 5
    invoke-interface {p1, v2}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    .line 6
    invoke-interface {v1, v2, v3}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_0

    :cond_1
    return-object v1
.end method


# virtual methods
.method public bridge synthetic d(Lcom/facebook/imagepipeline/producers/w;Lcom/facebook/imagepipeline/producers/j0$a;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/react/modules/fresco/b;->i(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;)V

    return-void
.end method

.method public i(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;)V
    .locals 4

    .line 1
    invoke-static {}, Landroid/os/SystemClock;->elapsedRealtime()J

    move-result-wide v0

    iput-wide v0, p1, Lcom/facebook/imagepipeline/backends/okhttp3/b$c;->f:J

    .line 2
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/producers/w;->g()Landroid/net/Uri;

    move-result-object v0

    .line 3
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/producers/w;->b()Lcom/facebook/imagepipeline/producers/o0;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/imagepipeline/producers/o0;->e()Lcom/facebook/imagepipeline/request/ImageRequest;

    move-result-object v1

    instance-of v1, v1, Lcom/facebook/react/modules/fresco/a;

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/producers/w;->b()Lcom/facebook/imagepipeline/producers/o0;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/imagepipeline/producers/o0;->e()Lcom/facebook/imagepipeline/request/ImageRequest;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/modules/fresco/a;

    .line 5
    invoke-virtual {v1}, Lcom/facebook/react/modules/fresco/a;->y()Lcom/facebook/react/bridge/ReadableMap;

    move-result-object v1

    invoke-direct {p0, v1}, Lcom/facebook/react/modules/fresco/b;->n(Lcom/facebook/react/bridge/ReadableMap;)Ljava/util/Map;

    move-result-object v1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    :goto_0
    if-nez v1, :cond_1

    .line 6
    invoke-static {}, Ljava/util/Collections;->emptyMap()Ljava/util/Map;

    move-result-object v1

    .line 7
    :cond_1
    new-instance v2, Lokhttp3/d0$a;

    invoke-direct {v2}, Lokhttp3/d0$a;-><init>()V

    new-instance v3, Lokhttp3/e$a;

    invoke-direct {v3}, Lokhttp3/e$a;-><init>()V

    .line 8
    invoke-virtual {v3}, Lokhttp3/e$a;->e()Lokhttp3/e$a;

    invoke-virtual {v3}, Lokhttp3/e$a;->a()Lokhttp3/e;

    move-result-object v3

    invoke-virtual {v2, v3}, Lokhttp3/d0$a;->c(Lokhttp3/e;)Lokhttp3/d0$a;

    .line 9
    invoke-virtual {v0}, Landroid/net/Uri;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lokhttp3/d0$a;->l(Ljava/lang/String;)Lokhttp3/d0$a;

    .line 10
    invoke-static {v1}, Lokhttp3/w;->e(Ljava/util/Map;)Lokhttp3/w;

    move-result-object v0

    invoke-virtual {v2, v0}, Lokhttp3/d0$a;->f(Lokhttp3/w;)Lokhttp3/d0$a;

    .line 11
    invoke-virtual {v2}, Lokhttp3/d0$a;->d()Lokhttp3/d0$a;

    .line 12
    invoke-virtual {v2}, Lokhttp3/d0$a;->b()Lokhttp3/d0;

    move-result-object v0

    .line 13
    invoke-virtual {p0, p1, p2, v0}, Lcom/facebook/imagepipeline/backends/okhttp3/b;->j(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;Lokhttp3/d0;)V

    return-void
.end method

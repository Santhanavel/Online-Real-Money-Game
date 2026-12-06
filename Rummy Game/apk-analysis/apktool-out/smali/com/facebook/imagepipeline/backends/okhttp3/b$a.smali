.class Lcom/facebook/imagepipeline/backends/okhttp3/b$a;
.super Lcom/facebook/imagepipeline/producers/e;
.source "OkHttpNetworkFetcher.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/backends/okhttp3/b;->j(Lcom/facebook/imagepipeline/backends/okhttp3/b$c;Lcom/facebook/imagepipeline/producers/j0$a;Lokhttp3/d0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lokhttp3/f;

.field final synthetic b:Lcom/facebook/imagepipeline/backends/okhttp3/b;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/backends/okhttp3/b;Lokhttp3/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b$a;->b:Lcom/facebook/imagepipeline/backends/okhttp3/b;

    iput-object p2, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b$a;->a:Lokhttp3/f;

    invoke-direct {p0}, Lcom/facebook/imagepipeline/producers/e;-><init>()V

    return-void
.end method


# virtual methods
.method public a()V
    .locals 2

    .line 1
    invoke-static {}, Landroid/os/Looper;->myLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    if-eq v0, v1, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b$a;->a:Lokhttp3/f;

    invoke-interface {v0}, Lokhttp3/f;->cancel()V

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/backends/okhttp3/b$a;->b:Lcom/facebook/imagepipeline/backends/okhttp3/b;

    invoke-static {v0}, Lcom/facebook/imagepipeline/backends/okhttp3/b;->f(Lcom/facebook/imagepipeline/backends/okhttp3/b;)Ljava/util/concurrent/Executor;

    move-result-object v0

    new-instance v1, Lcom/facebook/imagepipeline/backends/okhttp3/b$a$a;

    invoke-direct {v1, p0}, Lcom/facebook/imagepipeline/backends/okhttp3/b$a$a;-><init>(Lcom/facebook/imagepipeline/backends/okhttp3/b$a;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    :goto_0
    return-void
.end method

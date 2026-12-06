.class Lcom/facebook/imagepipeline/cache/e$b;
.super Ljava/lang/Object;
.source "BufferedDiskCache.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/imagepipeline/cache/e;->p(Lcom/facebook/cache/common/b;Lcom/facebook/imagepipeline/image/d;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ljava/lang/Object;

.field final synthetic b:Lcom/facebook/cache/common/b;

.field final synthetic c:Lcom/facebook/imagepipeline/image/d;

.field final synthetic d:Lcom/facebook/imagepipeline/cache/e;


# direct methods
.method constructor <init>(Lcom/facebook/imagepipeline/cache/e;Ljava/lang/Object;Lcom/facebook/cache/common/b;Lcom/facebook/imagepipeline/image/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/cache/e$b;->d:Lcom/facebook/imagepipeline/cache/e;

    iput-object p2, p0, Lcom/facebook/imagepipeline/cache/e$b;->a:Ljava/lang/Object;

    iput-object p3, p0, Lcom/facebook/imagepipeline/cache/e$b;->b:Lcom/facebook/cache/common/b;

    iput-object p4, p0, Lcom/facebook/imagepipeline/cache/e$b;->c:Lcom/facebook/imagepipeline/image/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/cache/e$b;->a:Ljava/lang/Object;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Lcom/facebook/imagepipeline/g/a;->e(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/facebook/imagepipeline/cache/e$b;->d:Lcom/facebook/imagepipeline/cache/e;

    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$b;->b:Lcom/facebook/cache/common/b;

    iget-object v3, p0, Lcom/facebook/imagepipeline/cache/e$b;->c:Lcom/facebook/imagepipeline/image/d;

    invoke-static {v1, v2, v3}, Lcom/facebook/imagepipeline/cache/e;->f(Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/cache/common/b;Lcom/facebook/imagepipeline/image/d;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    iget-object v1, p0, Lcom/facebook/imagepipeline/cache/e$b;->d:Lcom/facebook/imagepipeline/cache/e;

    invoke-static {v1}, Lcom/facebook/imagepipeline/cache/e;->b(Lcom/facebook/imagepipeline/cache/e;)Lcom/facebook/imagepipeline/cache/x;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$b;->b:Lcom/facebook/cache/common/b;

    iget-object v3, p0, Lcom/facebook/imagepipeline/cache/e$b;->c:Lcom/facebook/imagepipeline/image/d;

    invoke-virtual {v1, v2, v3}, Lcom/facebook/imagepipeline/cache/x;->h(Lcom/facebook/cache/common/b;Lcom/facebook/imagepipeline/image/d;)Z

    .line 4
    iget-object v1, p0, Lcom/facebook/imagepipeline/cache/e$b;->c:Lcom/facebook/imagepipeline/image/d;

    invoke-static {v1}, Lcom/facebook/imagepipeline/image/d;->c(Lcom/facebook/imagepipeline/image/d;)V

    .line 5
    invoke-static {v0}, Lcom/facebook/imagepipeline/g/a;->f(Ljava/lang/Object;)V

    return-void

    :catchall_0
    move-exception v1

    .line 6
    :try_start_1
    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$b;->a:Ljava/lang/Object;

    invoke-static {v2, v1}, Lcom/facebook/imagepipeline/g/a;->c(Ljava/lang/Object;Ljava/lang/Throwable;)V

    .line 7
    throw v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :catchall_1
    move-exception v1

    .line 8
    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$b;->d:Lcom/facebook/imagepipeline/cache/e;

    invoke-static {v2}, Lcom/facebook/imagepipeline/cache/e;->b(Lcom/facebook/imagepipeline/cache/e;)Lcom/facebook/imagepipeline/cache/x;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/imagepipeline/cache/e$b;->b:Lcom/facebook/cache/common/b;

    iget-object v4, p0, Lcom/facebook/imagepipeline/cache/e$b;->c:Lcom/facebook/imagepipeline/image/d;

    invoke-virtual {v2, v3, v4}, Lcom/facebook/imagepipeline/cache/x;->h(Lcom/facebook/cache/common/b;Lcom/facebook/imagepipeline/image/d;)Z

    .line 9
    iget-object v2, p0, Lcom/facebook/imagepipeline/cache/e$b;->c:Lcom/facebook/imagepipeline/image/d;

    invoke-static {v2}, Lcom/facebook/imagepipeline/image/d;->c(Lcom/facebook/imagepipeline/image/d;)V

    .line 10
    invoke-static {v0}, Lcom/facebook/imagepipeline/g/a;->f(Ljava/lang/Object;)V

    .line 11
    throw v1
.end method

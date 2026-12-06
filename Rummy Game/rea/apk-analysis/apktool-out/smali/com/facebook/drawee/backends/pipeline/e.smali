.class public Lcom/facebook/drawee/backends/pipeline/e;
.super Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;
.source "PipelineDraweeControllerBuilder.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder<",
        "Lcom/facebook/drawee/backends/pipeline/e;",
        "Lcom/facebook/imagepipeline/request/ImageRequest;",
        "Lcom/facebook/common/references/a<",
        "Lcom/facebook/imagepipeline/image/b;",
        ">;",
        "Lcom/facebook/imagepipeline/image/f;",
        ">;"
    }
.end annotation


# instance fields
.field private final t:Lcom/facebook/imagepipeline/c/h;

.field private final u:Lcom/facebook/drawee/backends/pipeline/g;

.field private v:Lp1/b/d/c/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;"
        }
    .end annotation
.end field

.field private w:Lcom/facebook/drawee/backends/pipeline/i/b;

.field private x:Lcom/facebook/drawee/backends/pipeline/i/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/facebook/drawee/backends/pipeline/g;Lcom/facebook/imagepipeline/c/h;Ljava/util/Set;Ljava/util/Set;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/facebook/drawee/backends/pipeline/g;",
            "Lcom/facebook/imagepipeline/c/h;",
            "Ljava/util/Set<",
            "Lcom/facebook/drawee/controller/c;",
            ">;",
            "Ljava/util/Set<",
            "Lcom/facebook/fresco/ui/common/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p4, p5}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;-><init>(Landroid/content/Context;Ljava/util/Set;Ljava/util/Set;)V

    .line 2
    iput-object p3, p0, Lcom/facebook/drawee/backends/pipeline/e;->t:Lcom/facebook/imagepipeline/c/h;

    .line 3
    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/e;->u:Lcom/facebook/drawee/backends/pipeline/g;

    return-void
.end method

.method public static H(Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder$CacheLevel;)Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/e$a;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_2

    const/4 v1, 0x2

    if-eq v0, v1, :cond_1

    const/4 v1, 0x3

    if-ne v0, v1, :cond_0

    .line 2
    sget-object p0, Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;->BITMAP_MEMORY_CACHE:Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    return-object p0

    .line 3
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cache level"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p0, "is not supported. "

    invoke-virtual {v1, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 4
    :cond_1
    sget-object p0, Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;->DISK_CACHE:Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    return-object p0

    .line 5
    :cond_2
    sget-object p0, Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;->FULL_FETCH:Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    return-object p0
.end method

.method private I()Lcom/facebook/cache/common/b;
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->n()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 2
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/e;->t:Lcom/facebook/imagepipeline/c/h;

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/h;->k()Lcom/facebook/imagepipeline/cache/f;

    move-result-object v1

    if-eqz v1, :cond_1

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0}, Lcom/facebook/imagepipeline/request/ImageRequest;->h()Lcom/facebook/imagepipeline/request/b;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 4
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->f()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Lcom/facebook/imagepipeline/cache/f;->c(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;)Lcom/facebook/cache/common/b;

    move-result-object v0

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->f()Ljava/lang/Object;

    move-result-object v2

    invoke-interface {v1, v0, v2}, Lcom/facebook/imagepipeline/cache/f;->a(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;)Lcom/facebook/cache/common/b;

    move-result-object v0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :goto_0
    return-object v0
.end method


# virtual methods
.method protected J(Lcom/facebook/drawee/c/a;Ljava/lang/String;Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder$CacheLevel;)Lcom/facebook/datasource/b;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/drawee/c/a;",
            "Ljava/lang/String;",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder$CacheLevel;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/e;->t:Lcom/facebook/imagepipeline/c/h;

    .line 2
    invoke-static {p5}, Lcom/facebook/drawee/backends/pipeline/e;->H(Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder$CacheLevel;)Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    move-result-object v3

    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/drawee/backends/pipeline/e;->K(Lcom/facebook/drawee/c/a;)Lcom/facebook/imagepipeline/h/e;

    move-result-object v4

    move-object v1, p3

    move-object v2, p4

    move-object v5, p2

    .line 4
    invoke-virtual/range {v0 .. v5}, Lcom/facebook/imagepipeline/c/h;->g(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Lcom/facebook/imagepipeline/h/e;Ljava/lang/String;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method protected K(Lcom/facebook/drawee/c/a;)Lcom/facebook/imagepipeline/h/e;
    .locals 1

    .line 1
    instance-of v0, p1, Lcom/facebook/drawee/backends/pipeline/d;

    if-eqz v0, :cond_0

    .line 2
    check-cast p1, Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {p1}, Lcom/facebook/drawee/backends/pipeline/d;->o0()Lcom/facebook/imagepipeline/h/e;

    move-result-object p1

    return-object p1

    :cond_0
    const/4 p1, 0x0

    return-object p1
.end method

.method protected L()Lcom/facebook/drawee/backends/pipeline/d;
    .locals 8

    .line 1
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "PipelineDraweeControllerBuilder#obtainController"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->p()Lcom/facebook/drawee/c/a;

    move-result-object v0

    .line 4
    invoke-static {}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->e()Ljava/lang/String;

    move-result-object v3

    .line 5
    instance-of v1, v0, Lcom/facebook/drawee/backends/pipeline/d;

    if-eqz v1, :cond_1

    .line 6
    check-cast v0, Lcom/facebook/drawee/backends/pipeline/d;

    goto :goto_0

    .line 7
    :cond_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/e;->u:Lcom/facebook/drawee/backends/pipeline/g;

    invoke-virtual {v0}, Lcom/facebook/drawee/backends/pipeline/g;->c()Lcom/facebook/drawee/backends/pipeline/d;

    move-result-object v0

    .line 8
    :goto_0
    invoke-virtual {p0, v0, v3}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->x(Lcom/facebook/drawee/c/a;Ljava/lang/String;)Lp1/b/d/c/n;

    move-result-object v2

    .line 9
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/e;->I()Lcom/facebook/cache/common/b;

    move-result-object v4

    .line 10
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->f()Ljava/lang/Object;

    move-result-object v5

    iget-object v6, p0, Lcom/facebook/drawee/backends/pipeline/e;->v:Lp1/b/d/c/f;

    iget-object v7, p0, Lcom/facebook/drawee/backends/pipeline/e;->w:Lcom/facebook/drawee/backends/pipeline/i/b;

    move-object v1, v0

    .line 11
    invoke-virtual/range {v1 .. v7}, Lcom/facebook/drawee/backends/pipeline/d;->q0(Lp1/b/d/c/n;Ljava/lang/String;Lcom/facebook/cache/common/b;Ljava/lang/Object;Lp1/b/d/c/f;Lcom/facebook/drawee/backends/pipeline/i/b;)V

    .line 12
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/e;->x:Lcom/facebook/drawee/backends/pipeline/i/f;

    sget-object v2, Lp1/b/d/c/o;->a:Lp1/b/d/c/n;

    invoke-virtual {v0, v1, p0, v2}, Lcom/facebook/drawee/backends/pipeline/d;->r0(Lcom/facebook/drawee/backends/pipeline/i/f;Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;Lp1/b/d/c/n;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 13
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 14
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_2
    return-object v0

    :catchall_0
    move-exception v0

    .line 15
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v1

    if-eqz v1, :cond_3

    .line 16
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 17
    :cond_3
    throw v0
.end method

.method public M(Lcom/facebook/drawee/backends/pipeline/i/f;)Lcom/facebook/drawee/backends/pipeline/e;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/e;->x:Lcom/facebook/drawee/backends/pipeline/i/f;

    .line 2
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->r()Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    move-object p1, p0

    check-cast p1, Lcom/facebook/drawee/backends/pipeline/e;

    return-object p1
.end method

.method public N(Landroid/net/Uri;)Lcom/facebook/drawee/backends/pipeline/e;
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->C(Ljava/lang/Object;)Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    move-object p1, p0

    check-cast p1, Lcom/facebook/drawee/backends/pipeline/e;

    return-object p1

    .line 2
    :cond_0
    invoke-static {p1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder;->s(Landroid/net/Uri;)Lcom/facebook/imagepipeline/request/ImageRequestBuilder;

    move-result-object p1

    .line 3
    invoke-static {}, Lcom/facebook/imagepipeline/common/e;->b()Lcom/facebook/imagepipeline/common/e;

    move-result-object v0

    invoke-virtual {p1, v0}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder;->F(Lcom/facebook/imagepipeline/common/e;)Lcom/facebook/imagepipeline/request/ImageRequestBuilder;

    .line 4
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder;->a()Lcom/facebook/imagepipeline/request/ImageRequest;

    move-result-object p1

    .line 5
    invoke-super {p0, p1}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->C(Ljava/lang/Object;)Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    move-object p1, p0

    check-cast p1, Lcom/facebook/drawee/backends/pipeline/e;

    return-object p1
.end method

.method public bridge synthetic a(Landroid/net/Uri;)Lcom/facebook/drawee/c/d;
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/drawee/backends/pipeline/e;->N(Landroid/net/Uri;)Lcom/facebook/drawee/backends/pipeline/e;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic i(Lcom/facebook/drawee/c/a;Ljava/lang/String;Ljava/lang/Object;Ljava/lang/Object;Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder$CacheLevel;)Lcom/facebook/datasource/b;
    .locals 0

    .line 1
    check-cast p3, Lcom/facebook/imagepipeline/request/ImageRequest;

    invoke-virtual/range {p0 .. p5}, Lcom/facebook/drawee/backends/pipeline/e;->J(Lcom/facebook/drawee/c/a;Ljava/lang/String;Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder$CacheLevel;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic w()Lcom/facebook/drawee/controller/a;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/backends/pipeline/e;->L()Lcom/facebook/drawee/backends/pipeline/d;

    move-result-object v0

    return-object v0
.end method

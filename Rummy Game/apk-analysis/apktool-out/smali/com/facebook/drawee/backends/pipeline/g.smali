.class public Lcom/facebook/drawee/backends/pipeline/g;
.super Ljava/lang/Object;
.source "PipelineDraweeControllerFactory.java"


# instance fields
.field private a:Landroid/content/res/Resources;

.field private b:Lcom/facebook/drawee/components/a;

.field private c:Lcom/facebook/imagepipeline/f/a;

.field private d:Ljava/util/concurrent/Executor;

.field private e:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation
.end field

.field private f:Lp1/b/d/c/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;"
        }
    .end annotation
.end field

.field private g:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/content/res/Resources;Lcom/facebook/drawee/components/a;Lcom/facebook/imagepipeline/f/a;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/cache/s;Lp1/b/d/c/f;Lp1/b/d/c/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lcom/facebook/drawee/components/a;",
            "Lcom/facebook/imagepipeline/f/a;",
            "Ljava/util/concurrent/Executor;",
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;",
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/g;->a:Landroid/content/res/Resources;

    .line 2
    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/g;->b:Lcom/facebook/drawee/components/a;

    .line 3
    iput-object p3, p0, Lcom/facebook/drawee/backends/pipeline/g;->c:Lcom/facebook/imagepipeline/f/a;

    .line 4
    iput-object p4, p0, Lcom/facebook/drawee/backends/pipeline/g;->d:Ljava/util/concurrent/Executor;

    .line 5
    iput-object p5, p0, Lcom/facebook/drawee/backends/pipeline/g;->e:Lcom/facebook/imagepipeline/cache/s;

    .line 6
    iput-object p6, p0, Lcom/facebook/drawee/backends/pipeline/g;->f:Lp1/b/d/c/f;

    .line 7
    iput-object p7, p0, Lcom/facebook/drawee/backends/pipeline/g;->g:Lp1/b/d/c/n;

    return-void
.end method

.method protected b(Landroid/content/res/Resources;Lcom/facebook/drawee/components/a;Lcom/facebook/imagepipeline/f/a;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/cache/s;Lp1/b/d/c/f;)Lcom/facebook/drawee/backends/pipeline/d;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/res/Resources;",
            "Lcom/facebook/drawee/components/a;",
            "Lcom/facebook/imagepipeline/f/a;",
            "Ljava/util/concurrent/Executor;",
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;",
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;)",
            "Lcom/facebook/drawee/backends/pipeline/d;"
        }
    .end annotation

    .line 1
    new-instance v7, Lcom/facebook/drawee/backends/pipeline/d;

    move-object v0, v7

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object v6, p6

    invoke-direct/range {v0 .. v6}, Lcom/facebook/drawee/backends/pipeline/d;-><init>(Landroid/content/res/Resources;Lcom/facebook/drawee/components/a;Lcom/facebook/imagepipeline/f/a;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/cache/s;Lp1/b/d/c/f;)V

    return-object v7
.end method

.method public c()Lcom/facebook/drawee/backends/pipeline/d;
    .locals 7

    .line 1
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/g;->a:Landroid/content/res/Resources;

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/g;->b:Lcom/facebook/drawee/components/a;

    iget-object v3, p0, Lcom/facebook/drawee/backends/pipeline/g;->c:Lcom/facebook/imagepipeline/f/a;

    iget-object v4, p0, Lcom/facebook/drawee/backends/pipeline/g;->d:Ljava/util/concurrent/Executor;

    iget-object v5, p0, Lcom/facebook/drawee/backends/pipeline/g;->e:Lcom/facebook/imagepipeline/cache/s;

    iget-object v6, p0, Lcom/facebook/drawee/backends/pipeline/g;->f:Lp1/b/d/c/f;

    move-object v0, p0

    .line 2
    invoke-virtual/range {v0 .. v6}, Lcom/facebook/drawee/backends/pipeline/g;->b(Landroid/content/res/Resources;Lcom/facebook/drawee/components/a;Lcom/facebook/imagepipeline/f/a;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/cache/s;Lp1/b/d/c/f;)Lcom/facebook/drawee/backends/pipeline/d;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/g;->g:Lp1/b/d/c/n;

    if-eqz v1, :cond_0

    .line 4
    invoke-interface {v1}, Lp1/b/d/c/n;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/Boolean;

    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v1

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/backends/pipeline/d;->A0(Z)V

    :cond_0
    return-object v0
.end method

.class public Lcom/facebook/drawee/backends/pipeline/f;
.super Ljava/lang/Object;
.source "PipelineDraweeControllerBuilderSupplier.java"

# interfaces
.implements Lp1/b/d/c/n;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lp1/b/d/c/n<",
        "Lcom/facebook/drawee/backends/pipeline/e;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lcom/facebook/imagepipeline/c/h;

.field private final c:Lcom/facebook/drawee/backends/pipeline/g;

.field private final d:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/facebook/drawee/controller/c;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/facebook/fresco/ui/common/b;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Lcom/facebook/drawee/backends/pipeline/i/f;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/facebook/drawee/backends/pipeline/b;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/imagepipeline/c/l;->l()Lcom/facebook/imagepipeline/c/l;

    move-result-object v0

    invoke-direct {p0, p1, v0, p2}, Lcom/facebook/drawee/backends/pipeline/f;-><init>(Landroid/content/Context;Lcom/facebook/imagepipeline/c/l;Lcom/facebook/drawee/backends/pipeline/b;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/facebook/imagepipeline/c/l;Lcom/facebook/drawee/backends/pipeline/b;)V
    .locals 6

    const/4 v3, 0x0

    const/4 v4, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v5, p3

    .line 2
    invoke-direct/range {v0 .. v5}, Lcom/facebook/drawee/backends/pipeline/f;-><init>(Landroid/content/Context;Lcom/facebook/imagepipeline/c/l;Ljava/util/Set;Ljava/util/Set;Lcom/facebook/drawee/backends/pipeline/b;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lcom/facebook/imagepipeline/c/l;Ljava/util/Set;Ljava/util/Set;Lcom/facebook/drawee/backends/pipeline/b;)V
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/facebook/imagepipeline/c/l;",
            "Ljava/util/Set<",
            "Lcom/facebook/drawee/controller/c;",
            ">;",
            "Ljava/util/Set<",
            "Lcom/facebook/fresco/ui/common/b;",
            ">;",
            "Lcom/facebook/drawee/backends/pipeline/b;",
            ")V"
        }
    .end annotation

    .line 3
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 4
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/f;->a:Landroid/content/Context;

    .line 5
    invoke-virtual {p2}, Lcom/facebook/imagepipeline/c/l;->j()Lcom/facebook/imagepipeline/c/h;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/f;->b:Lcom/facebook/imagepipeline/c/h;

    if-eqz p5, :cond_0

    .line 6
    invoke-virtual {p5}, Lcom/facebook/drawee/backends/pipeline/b;->d()Lcom/facebook/drawee/backends/pipeline/g;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 7
    invoke-virtual {p5}, Lcom/facebook/drawee/backends/pipeline/b;->d()Lcom/facebook/drawee/backends/pipeline/g;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/f;->c:Lcom/facebook/drawee/backends/pipeline/g;

    goto :goto_0

    .line 8
    :cond_0
    new-instance v0, Lcom/facebook/drawee/backends/pipeline/g;

    invoke-direct {v0}, Lcom/facebook/drawee/backends/pipeline/g;-><init>()V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/f;->c:Lcom/facebook/drawee/backends/pipeline/g;

    .line 9
    :goto_0
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/f;->c:Lcom/facebook/drawee/backends/pipeline/g;

    .line 10
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    .line 11
    invoke-static {}, Lcom/facebook/drawee/components/a;->b()Lcom/facebook/drawee/components/a;

    move-result-object v3

    .line 12
    invoke-virtual {p2, p1}, Lcom/facebook/imagepipeline/c/l;->b(Landroid/content/Context;)Lcom/facebook/imagepipeline/f/a;

    move-result-object v4

    .line 13
    invoke-static {}, Lp1/b/d/b/f;->g()Lp1/b/d/b/f;

    move-result-object v5

    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/f;->b:Lcom/facebook/imagepipeline/c/h;

    .line 14
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/c/h;->j()Lcom/facebook/imagepipeline/cache/s;

    move-result-object v6

    const/4 p1, 0x0

    if-eqz p5, :cond_1

    .line 15
    invoke-virtual {p5}, Lcom/facebook/drawee/backends/pipeline/b;->a()Lp1/b/d/c/f;

    move-result-object p2

    move-object v7, p2

    goto :goto_1

    :cond_1
    move-object v7, p1

    :goto_1
    if-eqz p5, :cond_2

    .line 16
    invoke-virtual {p5}, Lcom/facebook/drawee/backends/pipeline/b;->b()Lp1/b/d/c/n;

    move-result-object p2

    move-object v8, p2

    goto :goto_2

    :cond_2
    move-object v8, p1

    .line 17
    :goto_2
    invoke-virtual/range {v1 .. v8}, Lcom/facebook/drawee/backends/pipeline/g;->a(Landroid/content/res/Resources;Lcom/facebook/drawee/components/a;Lcom/facebook/imagepipeline/f/a;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/cache/s;Lp1/b/d/c/f;Lp1/b/d/c/n;)V

    .line 18
    iput-object p3, p0, Lcom/facebook/drawee/backends/pipeline/f;->d:Ljava/util/Set;

    .line 19
    iput-object p4, p0, Lcom/facebook/drawee/backends/pipeline/f;->e:Ljava/util/Set;

    if-eqz p5, :cond_3

    .line 20
    invoke-virtual {p5}, Lcom/facebook/drawee/backends/pipeline/b;->c()Lcom/facebook/drawee/backends/pipeline/i/f;

    move-result-object p1

    :cond_3
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/f;->f:Lcom/facebook/drawee/backends/pipeline/i/f;

    return-void
.end method


# virtual methods
.method public a()Lcom/facebook/drawee/backends/pipeline/e;
    .locals 7

    .line 1
    new-instance v6, Lcom/facebook/drawee/backends/pipeline/e;

    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/f;->a:Landroid/content/Context;

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/f;->c:Lcom/facebook/drawee/backends/pipeline/g;

    iget-object v3, p0, Lcom/facebook/drawee/backends/pipeline/f;->b:Lcom/facebook/imagepipeline/c/h;

    iget-object v4, p0, Lcom/facebook/drawee/backends/pipeline/f;->d:Ljava/util/Set;

    iget-object v5, p0, Lcom/facebook/drawee/backends/pipeline/f;->e:Ljava/util/Set;

    move-object v0, v6

    invoke-direct/range {v0 .. v5}, Lcom/facebook/drawee/backends/pipeline/e;-><init>(Landroid/content/Context;Lcom/facebook/drawee/backends/pipeline/g;Lcom/facebook/imagepipeline/c/h;Ljava/util/Set;Ljava/util/Set;)V

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/f;->f:Lcom/facebook/drawee/backends/pipeline/i/f;

    invoke-virtual {v6, v0}, Lcom/facebook/drawee/backends/pipeline/e;->M(Lcom/facebook/drawee/backends/pipeline/i/f;)Lcom/facebook/drawee/backends/pipeline/e;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic get()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/backends/pipeline/f;->a()Lcom/facebook/drawee/backends/pipeline/e;

    move-result-object v0

    return-object v0
.end method

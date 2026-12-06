.class public Lcom/facebook/drawee/backends/pipeline/i/g;
.super Ljava/lang/Object;
.source "ImagePerfMonitor.java"

# interfaces
.implements Lcom/facebook/drawee/backends/pipeline/i/h;


# instance fields
.field private final a:Lcom/facebook/drawee/backends/pipeline/d;

.field private final b:Lcom/facebook/common/time/b;

.field private final c:Lcom/facebook/drawee/backends/pipeline/i/i;

.field private final d:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private e:Lcom/facebook/drawee/backends/pipeline/i/c;

.field private f:Lcom/facebook/drawee/backends/pipeline/i/b;

.field private g:Lcom/facebook/drawee/backends/pipeline/i/j/c;

.field private h:Lcom/facebook/drawee/backends/pipeline/i/j/a;

.field private i:Lcom/facebook/imagepipeline/h/c;

.field private j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/facebook/drawee/backends/pipeline/i/f;",
            ">;"
        }
    .end annotation
.end field

.field private k:Z


# direct methods
.method public constructor <init>(Lcom/facebook/common/time/b;Lcom/facebook/drawee/backends/pipeline/d;Lp1/b/d/c/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/common/time/b;",
            "Lcom/facebook/drawee/backends/pipeline/d;",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->b:Lcom/facebook/common/time/b;

    .line 3
    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    .line 4
    new-instance p1, Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-direct {p1}, Lcom/facebook/drawee/backends/pipeline/i/i;-><init>()V

    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->c:Lcom/facebook/drawee/backends/pipeline/i/i;

    .line 5
    iput-object p3, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->d:Lp1/b/d/c/n;

    return-void
.end method

.method private h()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->h:Lcom/facebook/drawee/backends/pipeline/i/j/a;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/facebook/drawee/backends/pipeline/i/j/a;

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->b:Lcom/facebook/common/time/b;

    iget-object v3, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->c:Lcom/facebook/drawee/backends/pipeline/i/i;

    iget-object v5, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->d:Lp1/b/d/c/n;

    sget-object v6, Lp1/b/d/c/o;->a:Lp1/b/d/c/n;

    move-object v1, v0

    move-object v4, p0

    invoke-direct/range {v1 .. v6}, Lcom/facebook/drawee/backends/pipeline/i/j/a;-><init>(Lcom/facebook/common/time/b;Lcom/facebook/drawee/backends/pipeline/i/i;Lcom/facebook/drawee/backends/pipeline/i/h;Lp1/b/d/c/n;Lp1/b/d/c/n;)V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->h:Lcom/facebook/drawee/backends/pipeline/i/j/a;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->g:Lcom/facebook/drawee/backends/pipeline/i/j/c;

    if-nez v0, :cond_1

    .line 4
    new-instance v0, Lcom/facebook/drawee/backends/pipeline/i/j/c;

    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->b:Lcom/facebook/common/time/b;

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->c:Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-direct {v0, v1, v2}, Lcom/facebook/drawee/backends/pipeline/i/j/c;-><init>(Lcom/facebook/common/time/b;Lcom/facebook/drawee/backends/pipeline/i/i;)V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->g:Lcom/facebook/drawee/backends/pipeline/i/j/c;

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->f:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-nez v0, :cond_2

    .line 6
    new-instance v0, Lcom/facebook/drawee/backends/pipeline/i/j/b;

    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->c:Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-direct {v0, v1, p0}, Lcom/facebook/drawee/backends/pipeline/i/j/b;-><init>(Lcom/facebook/drawee/backends/pipeline/i/i;Lcom/facebook/drawee/backends/pipeline/i/g;)V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->f:Lcom/facebook/drawee/backends/pipeline/i/b;

    .line 7
    :cond_2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->e:Lcom/facebook/drawee/backends/pipeline/i/c;

    if-nez v0, :cond_3

    .line 8
    new-instance v0, Lcom/facebook/drawee/backends/pipeline/i/c;

    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    .line 9
    invoke-virtual {v1}, Lcom/facebook/drawee/controller/a;->w()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->f:Lcom/facebook/drawee/backends/pipeline/i/b;

    invoke-direct {v0, v1, v2}, Lcom/facebook/drawee/backends/pipeline/i/c;-><init>(Ljava/lang/String;Lcom/facebook/drawee/backends/pipeline/i/b;)V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->e:Lcom/facebook/drawee/backends/pipeline/i/c;

    goto :goto_0

    .line 10
    :cond_3
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {v1}, Lcom/facebook/drawee/controller/a;->w()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/c;->l(Ljava/lang/String;)V

    .line 11
    :goto_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->i:Lcom/facebook/imagepipeline/h/c;

    if-nez v0, :cond_4

    .line 12
    new-instance v0, Lcom/facebook/imagepipeline/h/c;

    const/4 v1, 0x2

    new-array v1, v1, [Lcom/facebook/imagepipeline/h/e;

    const/4 v2, 0x0

    iget-object v3, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->g:Lcom/facebook/drawee/backends/pipeline/i/j/c;

    aput-object v3, v1, v2

    const/4 v2, 0x1

    iget-object v3, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->e:Lcom/facebook/drawee/backends/pipeline/i/c;

    aput-object v3, v1, v2

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/h/c;-><init>([Lcom/facebook/imagepipeline/h/e;)V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->i:Lcom/facebook/imagepipeline/h/c;

    :cond_4
    return-void
.end method


# virtual methods
.method public a(Lcom/facebook/drawee/backends/pipeline/i/i;I)V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->k:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->j:Ljava/util/List;

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    .line 2
    :cond_0
    invoke-virtual {p1}, Lcom/facebook/drawee/backends/pipeline/i/i;->B()Lcom/facebook/drawee/backends/pipeline/i/e;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/drawee/backends/pipeline/i/f;

    .line 4
    invoke-interface {v1, p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/f;->b(Lcom/facebook/drawee/backends/pipeline/i/e;I)V

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method

.method public b(Lcom/facebook/drawee/backends/pipeline/i/i;I)V
    .locals 2

    .line 1
    invoke-virtual {p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/i;->o(I)V

    .line 2
    iget-boolean v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->k:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->j:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_0

    goto :goto_1

    :cond_0
    const/4 v0, 0x3

    if-ne p2, v0, :cond_1

    .line 3
    invoke-virtual {p0}, Lcom/facebook/drawee/backends/pipeline/i/g;->d()V

    .line 4
    :cond_1
    invoke-virtual {p1}, Lcom/facebook/drawee/backends/pipeline/i/i;->B()Lcom/facebook/drawee/backends/pipeline/i/e;

    move-result-object p1

    .line 5
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->j:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/drawee/backends/pipeline/i/f;

    .line 6
    invoke-interface {v1, p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/f;->a(Lcom/facebook/drawee/backends/pipeline/i/e;I)V

    goto :goto_0

    :cond_2
    :goto_1
    return-void
.end method

.method public c(Lcom/facebook/drawee/backends/pipeline/i/f;)V
    .locals 1

    if-nez p1, :cond_0

    return-void

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->j:Ljava/util/List;

    if-nez v0, :cond_1

    .line 2
    new-instance v0, Ljava/util/concurrent/CopyOnWriteArrayList;

    invoke-direct {v0}, Ljava/util/concurrent/CopyOnWriteArrayList;-><init>()V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->j:Ljava/util/List;

    .line 3
    :cond_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->j:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public d()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {v0}, Lcom/facebook/drawee/controller/a;->c()Lcom/facebook/drawee/c/b;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lcom/facebook/drawee/c/b;->f()Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_0

    .line 3
    invoke-interface {v0}, Lcom/facebook/drawee/c/b;->f()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/drawable/Drawable;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    .line 4
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->c:Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v2

    invoke-virtual {v1, v2}, Lcom/facebook/drawee/backends/pipeline/i/i;->v(I)V

    .line 5
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->c:Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    invoke-virtual {v1, v0}, Lcom/facebook/drawee/backends/pipeline/i/i;->u(I)V

    :cond_0
    return-void
.end method

.method public e()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->j:Ljava/util/List;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_0
    return-void
.end method

.method public f()V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/backends/pipeline/i/g;->e()V

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, v0}, Lcom/facebook/drawee/backends/pipeline/i/g;->g(Z)V

    .line 3
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->c:Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-virtual {v0}, Lcom/facebook/drawee/backends/pipeline/i/i;->b()V

    return-void
.end method

.method public g(Z)V
    .locals 1

    .line 1
    iput-boolean p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->k:Z

    if-eqz p1, :cond_2

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/g;->h()V

    .line 3
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->f:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-eqz p1, :cond_0

    .line 4
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->h0(Lcom/facebook/drawee/backends/pipeline/i/b;)V

    .line 5
    :cond_0
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->h:Lcom/facebook/drawee/backends/pipeline/i/j/a;

    if-eqz p1, :cond_1

    .line 6
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/controller/a;->l(Lcom/facebook/fresco/ui/common/b;)V

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->i:Lcom/facebook/imagepipeline/h/c;

    if-eqz p1, :cond_5

    .line 8
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->i0(Lcom/facebook/imagepipeline/h/e;)V

    goto :goto_0

    .line 9
    :cond_2
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->f:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-eqz p1, :cond_3

    .line 10
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->x0(Lcom/facebook/drawee/backends/pipeline/i/b;)V

    .line 11
    :cond_3
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->h:Lcom/facebook/drawee/backends/pipeline/i/j/a;

    if-eqz p1, :cond_4

    .line 12
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/controller/a;->R(Lcom/facebook/fresco/ui/common/b;)V

    .line 13
    :cond_4
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->i:Lcom/facebook/imagepipeline/h/c;

    if-eqz p1, :cond_5

    .line 14
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->a:Lcom/facebook/drawee/backends/pipeline/d;

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->y0(Lcom/facebook/imagepipeline/h/e;)V

    :cond_5
    :goto_0
    return-void
.end method

.method public i(Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder<",
            "Lcom/facebook/drawee/backends/pipeline/e;",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;",
            "Lcom/facebook/imagepipeline/image/f;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/g;->c:Lcom/facebook/drawee/backends/pipeline/i/i;

    .line 2
    invoke-virtual {p1}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->n()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 3
    invoke-virtual {p1}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->o()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 4
    invoke-virtual {p1}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->m()[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 5
    invoke-virtual {v0, v1, v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/i;->i(Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/request/ImageRequest;[Lcom/facebook/imagepipeline/request/ImageRequest;)V

    return-void
.end method

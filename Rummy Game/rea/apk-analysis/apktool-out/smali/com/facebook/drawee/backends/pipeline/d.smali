.class public Lcom/facebook/drawee/backends/pipeline/d;
.super Lcom/facebook/drawee/controller/a;
.source "PipelineDraweeController.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/drawee/controller/a<",
        "Lcom/facebook/common/references/a<",
        "Lcom/facebook/imagepipeline/image/b;",
        ">;",
        "Lcom/facebook/imagepipeline/image/f;",
        ">;"
    }
.end annotation


# static fields
.field private static final M:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field private final A:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation
.end field

.field private B:Lcom/facebook/cache/common/b;

.field private C:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;>;"
        }
    .end annotation
.end field

.field private D:Z

.field private E:Lp1/b/d/c/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;"
        }
    .end annotation
.end field

.field private F:Lcom/facebook/drawee/backends/pipeline/i/g;

.field private G:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/e;",
            ">;"
        }
    .end annotation
.end field

.field private H:Lcom/facebook/drawee/backends/pipeline/i/b;

.field private I:Lcom/facebook/drawee/backends/pipeline/h/b;

.field private J:Lcom/facebook/imagepipeline/request/ImageRequest;

.field private K:[Lcom/facebook/imagepipeline/request/ImageRequest;

.field private L:Lcom/facebook/imagepipeline/request/ImageRequest;

.field private final y:Lcom/facebook/imagepipeline/f/a;

.field private final z:Lp1/b/d/c/f;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/facebook/drawee/backends/pipeline/d;

    sput-object v0, Lcom/facebook/drawee/backends/pipeline/d;->M:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Landroid/content/res/Resources;Lcom/facebook/drawee/components/a;Lcom/facebook/imagepipeline/f/a;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/cache/s;Lp1/b/d/c/f;)V
    .locals 1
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
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, p2, p4, v0, v0}, Lcom/facebook/drawee/controller/a;-><init>(Lcom/facebook/drawee/components/a;Ljava/util/concurrent/Executor;Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    new-instance p2, Lcom/facebook/drawee/backends/pipeline/a;

    invoke-direct {p2, p1, p3}, Lcom/facebook/drawee/backends/pipeline/a;-><init>(Landroid/content/res/Resources;Lcom/facebook/imagepipeline/f/a;)V

    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/d;->y:Lcom/facebook/imagepipeline/f/a;

    .line 3
    iput-object p6, p0, Lcom/facebook/drawee/backends/pipeline/d;->z:Lp1/b/d/c/f;

    .line 4
    iput-object p5, p0, Lcom/facebook/drawee/backends/pipeline/d;->A:Lcom/facebook/imagepipeline/cache/s;

    return-void
.end method

.method private p0(Lp1/b/d/c/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/n<",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;>;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->C:Lp1/b/d/c/n;

    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->t0(Lcom/facebook/imagepipeline/image/b;)V

    return-void
.end method

.method private s0(Lp1/b/d/c/f;Lcom/facebook/imagepipeline/image/b;)Landroid/graphics/drawable/Drawable;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;",
            "Lcom/facebook/imagepipeline/image/b;",
            ")",
            "Landroid/graphics/drawable/Drawable;"
        }
    .end annotation

    const/4 v0, 0x0

    if-nez p1, :cond_0

    return-object v0

    .line 1
    :cond_0
    invoke-virtual {p1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/imagepipeline/f/a;

    .line 2
    invoke-interface {v1, p2}, Lcom/facebook/imagepipeline/f/a;->a(Lcom/facebook/imagepipeline/image/b;)Z

    move-result v2

    if-eqz v2, :cond_1

    .line 3
    invoke-interface {v1, p2}, Lcom/facebook/imagepipeline/f/a;->b(Lcom/facebook/imagepipeline/image/b;)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    if-eqz v1, :cond_1

    return-object v1

    :cond_2
    return-object v0
.end method

.method private t0(Lcom/facebook/imagepipeline/image/b;)V
    .locals 3

    .line 1
    iget-boolean v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->D:Z

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/a;->s()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    if-nez v0, :cond_1

    .line 3
    new-instance v0, Lcom/facebook/drawee/a/a;

    invoke-direct {v0}, Lcom/facebook/drawee/a/a;-><init>()V

    .line 4
    new-instance v1, Lcom/facebook/drawee/a/b/a;

    invoke-direct {v1, v0}, Lcom/facebook/drawee/a/b/a;-><init>(Lcom/facebook/drawee/a/b/b;)V

    .line 5
    new-instance v2, Lcom/facebook/drawee/backends/pipeline/h/b;

    invoke-direct {v2}, Lcom/facebook/drawee/backends/pipeline/h/b;-><init>()V

    iput-object v2, p0, Lcom/facebook/drawee/backends/pipeline/d;->I:Lcom/facebook/drawee/backends/pipeline/h/b;

    .line 6
    invoke-virtual {p0, v1}, Lcom/facebook/drawee/controller/a;->k(Lcom/facebook/drawee/controller/c;)V

    .line 7
    invoke-virtual {p0, v0}, Lcom/facebook/drawee/controller/a;->Z(Landroid/graphics/drawable/Drawable;)V

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-nez v0, :cond_2

    .line 9
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->I:Lcom/facebook/drawee/backends/pipeline/h/b;

    invoke-virtual {p0, v0}, Lcom/facebook/drawee/backends/pipeline/d;->h0(Lcom/facebook/drawee/backends/pipeline/i/b;)V

    .line 10
    :cond_2
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/a;->s()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    instance-of v0, v0, Lcom/facebook/drawee/a/a;

    if-eqz v0, :cond_3

    .line 11
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/a;->s()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    check-cast v0, Lcom/facebook/drawee/a/a;

    invoke-virtual {p0, p1, v0}, Lcom/facebook/drawee/backends/pipeline/d;->B0(Lcom/facebook/imagepipeline/image/b;Lcom/facebook/drawee/a/a;)V

    :cond_3
    return-void
.end method


# virtual methods
.method protected A()Landroid/net/Uri;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->J:Lcom/facebook/imagepipeline/request/ImageRequest;

    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/d;->L:Lcom/facebook/imagepipeline/request/ImageRequest;

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/d;->K:[Lcom/facebook/imagepipeline/request/ImageRequest;

    sget-object v3, Lcom/facebook/imagepipeline/request/ImageRequest;->w:Lp1/b/d/c/e;

    invoke-static {v0, v1, v2, v3}, Lcom/facebook/fresco/ui/common/f;->a(Ljava/lang/Object;Ljava/lang/Object;[Ljava/lang/Object;Lp1/b/d/c/e;)Landroid/net/Uri;

    move-result-object v0

    return-object v0
.end method

.method public A0(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->D:Z

    return-void
.end method

.method protected B0(Lcom/facebook/imagepipeline/image/b;Lcom/facebook/drawee/a/a;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/a;->w()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Lcom/facebook/drawee/a/a;->i(Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0}, Lcom/facebook/drawee/controller/a;->c()Lcom/facebook/drawee/c/b;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 3
    invoke-interface {v0}, Lcom/facebook/drawee/c/b;->f()Landroid/graphics/drawable/Drawable;

    move-result-object v0

    invoke-static {v0}, Lcom/facebook/drawee/drawable/p;->a(Landroid/graphics/drawable/Drawable;)Lcom/facebook/drawee/drawable/o;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 4
    invoke-virtual {v0}, Lcom/facebook/drawee/drawable/o;->l()Lcom/facebook/drawee/drawable/p$b;

    move-result-object v0

    move-object v1, v0

    .line 5
    :cond_0
    invoke-virtual {p2, v1}, Lcom/facebook/drawee/a/a;->m(Lcom/facebook/drawee/drawable/p$b;)V

    .line 6
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->I:Lcom/facebook/drawee/backends/pipeline/h/b;

    invoke-virtual {v0}, Lcom/facebook/drawee/backends/pipeline/h/b;->b()I

    move-result v0

    .line 7
    invoke-static {v0}, Lcom/facebook/drawee/backends/pipeline/i/d;->b(I)Ljava/lang/String;

    move-result-object v1

    .line 8
    invoke-static {v0}, Lcom/facebook/drawee/backends/pipeline/h/a;->a(I)I

    move-result v0

    .line 9
    invoke-virtual {p2, v1, v0}, Lcom/facebook/drawee/a/a;->l(Ljava/lang/String;I)V

    if-eqz p1, :cond_1

    .line 10
    invoke-interface {p1}, Lcom/facebook/imagepipeline/image/f;->b()I

    move-result v0

    invoke-interface {p1}, Lcom/facebook/imagepipeline/image/f;->a()I

    move-result v1

    invoke-virtual {p2, v0, v1}, Lcom/facebook/drawee/a/a;->j(II)V

    .line 11
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/image/b;->f()I

    move-result p1

    invoke-virtual {p2, p1}, Lcom/facebook/drawee/a/a;->k(I)V

    goto :goto_0

    .line 12
    :cond_1
    invoke-virtual {p2}, Lcom/facebook/drawee/a/a;->h()V

    :goto_0
    return-void
.end method

.method public bridge synthetic J(Ljava/lang/Object;)Ljava/util/Map;
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/imagepipeline/image/f;

    invoke-virtual {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->u0(Lcom/facebook/imagepipeline/image/f;)Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic L(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/facebook/common/references/a;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/drawee/backends/pipeline/d;->v0(Ljava/lang/String;Lcom/facebook/common/references/a;)V

    return-void
.end method

.method protected O(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    instance-of v0, p1, Lp1/b/f/a/a;

    if-eqz v0, :cond_0

    .line 2
    check-cast p1, Lp1/b/f/a/a;

    invoke-interface {p1}, Lp1/b/f/a/a;->a()V

    :cond_0
    return-void
.end method

.method protected bridge synthetic Q(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/common/references/a;

    invoke-virtual {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->w0(Lcom/facebook/common/references/a;)V

    return-void
.end method

.method public f(Lcom/facebook/drawee/c/b;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/drawee/controller/a;->f(Lcom/facebook/drawee/c/b;)V

    const/4 p1, 0x0

    .line 2
    invoke-direct {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->t0(Lcom/facebook/imagepipeline/image/b;)V

    return-void
.end method

.method public declared-synchronized h0(Lcom/facebook/drawee/backends/pipeline/i/b;)V
    .locals 4

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    instance-of v0, v0, Lcom/facebook/drawee/backends/pipeline/i/a;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    check-cast v0, Lcom/facebook/drawee/backends/pipeline/i/a;

    .line 3
    invoke-virtual {v0, p1}, Lcom/facebook/drawee/backends/pipeline/i/a;->b(Lcom/facebook/drawee/backends/pipeline/i/b;)V

    goto :goto_0

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-eqz v0, :cond_1

    .line 5
    new-instance v0, Lcom/facebook/drawee/backends/pipeline/i/a;

    const/4 v1, 0x2

    new-array v1, v1, [Lcom/facebook/drawee/backends/pipeline/i/b;

    const/4 v2, 0x0

    iget-object v3, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    aput-object v3, v1, v2

    const/4 v2, 0x1

    aput-object p1, v1, v2

    invoke-direct {v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/a;-><init>([Lcom/facebook/drawee/backends/pipeline/i/b;)V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    goto :goto_0

    .line 6
    :cond_1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    :goto_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized i0(Lcom/facebook/imagepipeline/h/e;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->G:Ljava/util/Set;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->G:Ljava/util/Set;

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->G:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method protected j0()V
    .locals 1

    .line 1
    monitor-enter p0

    const/4 v0, 0x0

    .line 2
    :try_start_0
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method protected k0(Lcom/facebook/common/references/a;)Landroid/graphics/drawable/Drawable;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;)",
            "Landroid/graphics/drawable/Drawable;"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "PipelineDraweeController#createDrawable"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    invoke-static {p1}, Lcom/facebook/common/references/a;->s(Lcom/facebook/common/references/a;)Z

    move-result v0

    invoke-static {v0}, Lp1/b/d/c/k;->i(Z)V

    .line 4
    invoke-virtual {p1}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/imagepipeline/image/b;

    .line 5
    invoke-direct {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->t0(Lcom/facebook/imagepipeline/image/b;)V

    .line 6
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->E:Lp1/b/d/c/f;

    .line 7
    invoke-direct {p0, v0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->s0(Lp1/b/d/c/f;Lcom/facebook/imagepipeline/image/b;)Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_2

    .line 8
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 9
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_1
    return-object v0

    .line 10
    :cond_2
    :try_start_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->z:Lp1/b/d/c/f;

    invoke-direct {p0, v0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->s0(Lp1/b/d/c/f;Lcom/facebook/imagepipeline/image/b;)Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    if-eqz v0, :cond_4

    .line 11
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 12
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_3
    return-object v0

    .line 13
    :cond_4
    :try_start_2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->y:Lcom/facebook/imagepipeline/f/a;

    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/f/a;->b(Lcom/facebook/imagepipeline/image/b;)Landroid/graphics/drawable/Drawable;

    move-result-object v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    if-eqz v0, :cond_6

    .line 14
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_5

    .line 15
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_5
    return-object v0

    .line 16
    :cond_6
    :try_start_3
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Unrecognized image class: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v0, p1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :catchall_0
    move-exception p1

    .line 17
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_7

    .line 18
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 19
    :cond_7
    throw p1
.end method

.method protected l0()Lcom/facebook/common/references/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "PipelineDraweeController#getCachedImage"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->A:Lcom/facebook/imagepipeline/cache/s;

    const/4 v1, 0x0

    if-eqz v0, :cond_5

    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->B:Lcom/facebook/cache/common/b;

    if-nez v0, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->A:Lcom/facebook/imagepipeline/cache/s;

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/d;->B:Lcom/facebook/cache/common/b;

    invoke-interface {v0, v2}, Lcom/facebook/imagepipeline/cache/s;->get(Ljava/lang/Object;)Lcom/facebook/common/references/a;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 5
    invoke-virtual {v0}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/imagepipeline/image/b;

    invoke-virtual {v2}, Lcom/facebook/imagepipeline/image/b;->c()Lcom/facebook/imagepipeline/image/h;

    move-result-object v2

    invoke-interface {v2}, Lcom/facebook/imagepipeline/image/h;->a()Z

    move-result v2

    if-nez v2, :cond_3

    .line 6
    invoke-virtual {v0}, Lcom/facebook/common/references/a;->close()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 7
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 8
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_2
    return-object v1

    .line 9
    :cond_3
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v1

    if-eqz v1, :cond_4

    .line 10
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_4
    return-object v0

    .line 11
    :cond_5
    :goto_0
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_6

    .line 12
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_6
    return-object v1

    :catchall_0
    move-exception v0

    .line 13
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v1

    if-eqz v1, :cond_7

    .line 14
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 15
    :cond_7
    throw v0
.end method

.method protected bridge synthetic m(Ljava/lang/Object;)Landroid/graphics/drawable/Drawable;
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/common/references/a;

    invoke-virtual {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->k0(Lcom/facebook/common/references/a;)Landroid/graphics/drawable/Drawable;

    move-result-object p1

    return-object p1
.end method

.method protected m0(Lcom/facebook/common/references/a;)I
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;)I"
        }
    .end annotation

    if-eqz p1, :cond_0

    .line 1
    invoke-virtual {p1}, Lcom/facebook/common/references/a;->m()I

    move-result p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method

.method protected n0(Lcom/facebook/common/references/a;)Lcom/facebook/imagepipeline/image/f;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;)",
            "Lcom/facebook/imagepipeline/image/f;"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/facebook/common/references/a;->s(Lcom/facebook/common/references/a;)Z

    move-result v0

    invoke-static {v0}, Lp1/b/d/c/k;->i(Z)V

    .line 2
    invoke-virtual {p1}, Lcom/facebook/common/references/a;->l()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/imagepipeline/image/f;

    return-object p1
.end method

.method protected bridge synthetic o()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/backends/pipeline/d;->l0()Lcom/facebook/common/references/a;

    move-result-object v0

    return-object v0
.end method

.method public declared-synchronized o0()Lcom/facebook/imagepipeline/h/e;
    .locals 3

    monitor-enter p0

    const/4 v0, 0x0

    .line 1
    :try_start_0
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-eqz v1, :cond_0

    .line 2
    new-instance v0, Lcom/facebook/drawee/backends/pipeline/i/c;

    invoke-virtual {p0}, Lcom/facebook/drawee/controller/a;->w()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    invoke-direct {v0, v1, v2}, Lcom/facebook/drawee/backends/pipeline/i/c;-><init>(Ljava/lang/String;Lcom/facebook/drawee/backends/pipeline/i/b;)V

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/d;->G:Ljava/util/Set;

    if-eqz v1, :cond_2

    .line 4
    new-instance v1, Lcom/facebook/imagepipeline/h/c;

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/d;->G:Ljava/util/Set;

    invoke-direct {v1, v2}, Lcom/facebook/imagepipeline/h/c;-><init>(Ljava/util/Set;)V

    if-eqz v0, :cond_1

    .line 5
    invoke-virtual {v1, v0}, Lcom/facebook/imagepipeline/h/c;->l(Lcom/facebook/imagepipeline/h/e;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :cond_1
    monitor-exit p0

    return-object v1

    .line 7
    :cond_2
    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public q0(Lp1/b/d/c/n;Ljava/lang/String;Lcom/facebook/cache/common/b;Ljava/lang/Object;Lp1/b/d/c/f;Lcom/facebook/drawee/backends/pipeline/i/b;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/n<",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;>;",
            "Ljava/lang/String;",
            "Lcom/facebook/cache/common/b;",
            "Ljava/lang/Object;",
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;",
            "Lcom/facebook/drawee/backends/pipeline/i/b;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "PipelineDraweeController#initialize"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    invoke-super {p0, p2, p4}, Lcom/facebook/drawee/controller/a;->D(Ljava/lang/String;Ljava/lang/Object;)V

    .line 4
    invoke-direct {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->p0(Lp1/b/d/c/n;)V

    .line 5
    iput-object p3, p0, Lcom/facebook/drawee/backends/pipeline/d;->B:Lcom/facebook/cache/common/b;

    .line 6
    invoke-virtual {p0, p5}, Lcom/facebook/drawee/backends/pipeline/d;->z0(Lp1/b/d/c/f;)V

    .line 7
    invoke-virtual {p0}, Lcom/facebook/drawee/backends/pipeline/d;->j0()V

    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->t0(Lcom/facebook/imagepipeline/image/b;)V

    .line 9
    invoke-virtual {p0, p6}, Lcom/facebook/drawee/backends/pipeline/d;->h0(Lcom/facebook/drawee/backends/pipeline/i/b;)V

    .line 10
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 11
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_1
    return-void
.end method

.method protected declared-synchronized r0(Lcom/facebook/drawee/backends/pipeline/i/f;Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;Lp1/b/d/c/n;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/drawee/backends/pipeline/i/f;",
            "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder<",
            "Lcom/facebook/drawee/backends/pipeline/e;",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;",
            "Lcom/facebook/imagepipeline/image/f;",
            ">;",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->F:Lcom/facebook/drawee/backends/pipeline/i/g;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->F:Lcom/facebook/drawee/backends/pipeline/i/g;

    invoke-virtual {v0}, Lcom/facebook/drawee/backends/pipeline/i/g;->f()V

    :cond_0
    if-eqz p1, :cond_2

    .line 3
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->F:Lcom/facebook/drawee/backends/pipeline/i/g;

    if-nez v0, :cond_1

    .line 4
    new-instance v0, Lcom/facebook/drawee/backends/pipeline/i/g;

    invoke-static {}, Lcom/facebook/common/time/AwakeTimeSinceBootClock;->get()Lcom/facebook/common/time/AwakeTimeSinceBootClock;

    move-result-object v1

    invoke-direct {v0, v1, p0, p3}, Lcom/facebook/drawee/backends/pipeline/i/g;-><init>(Lcom/facebook/common/time/b;Lcom/facebook/drawee/backends/pipeline/d;Lp1/b/d/c/n;)V

    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->F:Lcom/facebook/drawee/backends/pipeline/i/g;

    .line 5
    :cond_1
    iget-object p3, p0, Lcom/facebook/drawee/backends/pipeline/d;->F:Lcom/facebook/drawee/backends/pipeline/i/g;

    invoke-virtual {p3, p1}, Lcom/facebook/drawee/backends/pipeline/i/g;->c(Lcom/facebook/drawee/backends/pipeline/i/f;)V

    .line 6
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->F:Lcom/facebook/drawee/backends/pipeline/i/g;

    const/4 p3, 0x1

    invoke-virtual {p1, p3}, Lcom/facebook/drawee/backends/pipeline/i/g;->g(Z)V

    .line 7
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->F:Lcom/facebook/drawee/backends/pipeline/i/g;

    invoke-virtual {p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/g;->i(Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;)V

    .line 8
    :cond_2
    invoke-virtual {p2}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->n()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/imagepipeline/request/ImageRequest;

    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->J:Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 9
    invoke-virtual {p2}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->m()[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [Lcom/facebook/imagepipeline/request/ImageRequest;

    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->K:[Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 10
    invoke-virtual {p2}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->o()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/facebook/imagepipeline/request/ImageRequest;

    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->L:Lcom/facebook/imagepipeline/request/ImageRequest;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 11
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method protected t()Lcom/facebook/datasource/b;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;"
        }
    .end annotation

    .line 1
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "PipelineDraweeController#getDataSource"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    :cond_0
    const/4 v0, 0x2

    .line 3
    invoke-static {v0}, Lp1/b/d/d/a;->t(I)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 4
    sget-object v0, Lcom/facebook/drawee/backends/pipeline/d;->M:Ljava/lang/Class;

    invoke-static {p0}, Ljava/lang/System;->identityHashCode(Ljava/lang/Object;)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    const-string v2, "controller %x: getDataSource"

    invoke-static {v0, v2, v1}, Lp1/b/d/d/a;->v(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->C:Lp1/b/d/c/n;

    invoke-interface {v0}, Lp1/b/d/c/n;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/facebook/datasource/b;

    .line 6
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 7
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_2
    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    invoke-static {p0}, Lp1/b/d/c/j;->c(Ljava/lang/Object;)Lp1/b/d/c/j$b;

    move-result-object v0

    .line 2
    invoke-super {p0}, Lcom/facebook/drawee/controller/a;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "super"

    invoke-virtual {v0, v2, v1}, Lp1/b/d/c/j$b;->b(Ljava/lang/String;Ljava/lang/Object;)Lp1/b/d/c/j$b;

    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/d;->C:Lp1/b/d/c/n;

    const-string v2, "dataSourceSupplier"

    .line 3
    invoke-virtual {v0, v2, v1}, Lp1/b/d/c/j$b;->b(Ljava/lang/String;Ljava/lang/Object;)Lp1/b/d/c/j$b;

    .line 4
    invoke-virtual {v0}, Lp1/b/d/c/j$b;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u0(Lcom/facebook/imagepipeline/image/f;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/image/f;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return-object p1

    .line 1
    :cond_0
    invoke-interface {p1}, Lcom/facebook/imagepipeline/image/e;->getExtras()Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method protected v0(Ljava/lang/String;Lcom/facebook/common/references/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-super {p0, p1, p2}, Lcom/facebook/drawee/controller/a;->L(Ljava/lang/String;Ljava/lang/Object;)V

    .line 2
    monitor-enter p0

    .line 3
    :try_start_0
    iget-object p2, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-eqz p2, :cond_0

    .line 4
    iget-object p2, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    const/4 v0, 0x6

    const/4 v1, 0x1

    const-string v2, "PipelineDraweeController"

    invoke-interface {p2, p1, v0, v1, v2}, Lcom/facebook/drawee/backends/pipeline/i/b;->a(Ljava/lang/String;IZLjava/lang/String;)V

    .line 5
    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method protected w0(Lcom/facebook/common/references/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    return-void
.end method

.method public declared-synchronized x0(Lcom/facebook/drawee/backends/pipeline/i/b;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    instance-of v0, v0, Lcom/facebook/drawee/backends/pipeline/i/a;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    check-cast v0, Lcom/facebook/drawee/backends/pipeline/i/a;

    .line 3
    invoke-virtual {v0, p1}, Lcom/facebook/drawee/backends/pipeline/i/a;->c(Lcom/facebook/drawee/backends/pipeline/i/b;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit p0

    return-void

    .line 5
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;

    if-ne v0, p1, :cond_1

    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->H:Lcom/facebook/drawee/backends/pipeline/i/b;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    :cond_1
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method protected bridge synthetic y(Ljava/lang/Object;)I
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/common/references/a;

    invoke-virtual {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->m0(Lcom/facebook/common/references/a;)I

    move-result p1

    return p1
.end method

.method public declared-synchronized y0(Lcom/facebook/imagepipeline/h/e;)V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->G:Ljava/util/Set;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez v0, :cond_0

    .line 2
    monitor-exit p0

    return-void

    .line 3
    :cond_0
    :try_start_1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/d;->G:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 4
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method protected bridge synthetic z(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lcom/facebook/common/references/a;

    invoke-virtual {p0, p1}, Lcom/facebook/drawee/backends/pipeline/d;->n0(Lcom/facebook/common/references/a;)Lcom/facebook/imagepipeline/image/f;

    move-result-object p1

    return-object p1
.end method

.method public z0(Lp1/b/d/c/f;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/f<",
            "Lcom/facebook/imagepipeline/f/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/d;->E:Lp1/b/d/c/f;

    return-void
.end method

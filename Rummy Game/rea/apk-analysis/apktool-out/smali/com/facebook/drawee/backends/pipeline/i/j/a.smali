.class public Lcom/facebook/drawee/backends/pipeline/i/j/a;
.super Lcom/facebook/fresco/ui/common/a;
.source "ImagePerfControllerListener2.java"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/drawee/backends/pipeline/i/j/a$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/facebook/fresco/ui/common/a<",
        "Lcom/facebook/imagepipeline/image/f;",
        ">;",
        "Ljava/lang/Object<",
        "Lcom/facebook/imagepipeline/image/f;",
        ">;",
        "Ljava/io/Closeable;"
    }
.end annotation


# instance fields
.field private final a:Lcom/facebook/common/time/b;

.field private final b:Lcom/facebook/drawee/backends/pipeline/i/i;

.field private final c:Lcom/facebook/drawee/backends/pipeline/i/h;

.field private final d:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private f:Landroid/os/Handler;


# direct methods
.method public constructor <init>(Lcom/facebook/common/time/b;Lcom/facebook/drawee/backends/pipeline/i/i;Lcom/facebook/drawee/backends/pipeline/i/h;Lp1/b/d/c/n;Lp1/b/d/c/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/common/time/b;",
            "Lcom/facebook/drawee/backends/pipeline/i/i;",
            "Lcom/facebook/drawee/backends/pipeline/i/h;",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/facebook/fresco/ui/common/a;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->a:Lcom/facebook/common/time/b;

    .line 3
    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->b:Lcom/facebook/drawee/backends/pipeline/i/i;

    .line 4
    iput-object p3, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->c:Lcom/facebook/drawee/backends/pipeline/i/h;

    .line 5
    iput-object p4, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->d:Lp1/b/d/c/n;

    .line 6
    iput-object p5, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->e:Lp1/b/d/c/n;

    return-void
.end method

.method private D(Lcom/facebook/drawee/backends/pipeline/i/i;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->z()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->f:Landroid/os/Handler;

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    move-result-object v0

    const/4 v1, 0x1

    .line 3
    iput v1, v0, Landroid/os/Message;->what:I

    .line 4
    iput p2, v0, Landroid/os/Message;->arg1:I

    .line 5
    iput-object p1, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 6
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->f:Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->c:Lcom/facebook/drawee/backends/pipeline/i/h;

    invoke-interface {v0, p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/h;->b(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    :goto_0
    return-void
.end method

.method private E(Lcom/facebook/drawee/backends/pipeline/i/i;I)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->z()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->f:Landroid/os/Handler;

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->obtainMessage()Landroid/os/Message;

    move-result-object v0

    const/4 v1, 0x2

    .line 3
    iput v1, v0, Landroid/os/Message;->what:I

    .line 4
    iput p2, v0, Landroid/os/Message;->arg1:I

    .line 5
    iput-object p1, v0, Landroid/os/Message;->obj:Ljava/lang/Object;

    .line 6
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->f:Landroid/os/Handler;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->sendMessage(Landroid/os/Message;)Z

    goto :goto_0

    .line 7
    :cond_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->c:Lcom/facebook/drawee/backends/pipeline/i/h;

    invoke-interface {v0, p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/h;->a(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    :goto_0
    return-void
.end method

.method private declared-synchronized l()V
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->f:Landroid/os/Handler;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v0, :cond_0

    .line 2
    monitor-exit p0

    return-void

    .line 3
    :cond_0
    :try_start_1
    new-instance v0, Landroid/os/HandlerThread;

    const-string v1, "ImagePerfControllerListener2Thread"

    invoke-direct {v0, v1}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 4
    invoke-virtual {v0}, Landroid/os/HandlerThread;->start()V

    .line 5
    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Landroid/os/Looper;

    .line 6
    new-instance v1, Lcom/facebook/drawee/backends/pipeline/i/j/a$a;

    iget-object v2, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->c:Lcom/facebook/drawee/backends/pipeline/i/h;

    invoke-direct {v1, v0, v2}, Lcom/facebook/drawee/backends/pipeline/i/j/a$a;-><init>(Landroid/os/Looper;Lcom/facebook/drawee/backends/pipeline/i/h;)V

    iput-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->f:Landroid/os/Handler;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private m()Lcom/facebook/drawee/backends/pipeline/i/i;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->e:Lp1/b/d/c/n;

    invoke-interface {v0}, Lp1/b/d/c/n;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-direct {v0}, Lcom/facebook/drawee/backends/pipeline/i/i;-><init>()V

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->b:Lcom/facebook/drawee/backends/pipeline/i/i;

    :goto_0
    return-object v0
.end method

.method private w(Lcom/facebook/drawee/backends/pipeline/i/i;J)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p1, v0}, Lcom/facebook/drawee/backends/pipeline/i/i;->A(Z)V

    .line 2
    invoke-virtual {p1, p2, p3}, Lcom/facebook/drawee/backends/pipeline/i/i;->t(J)V

    const/4 p2, 0x2

    .line 3
    invoke-direct {p0, p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->E(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    return-void
.end method

.method private z()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->d:Lp1/b/d/c/n;

    invoke-interface {v0}, Lp1/b/d/c/n;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->f:Landroid/os/Handler;

    if-nez v1, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->l()V

    :cond_0
    return v0
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/Object;Lcom/facebook/fresco/ui/common/b$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->a:Lcom/facebook/common/time/b;

    invoke-interface {v0}, Lcom/facebook/common/time/b;->now()J

    move-result-wide v0

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->m()Lcom/facebook/drawee/backends/pipeline/i/i;

    move-result-object v2

    .line 3
    invoke-virtual {v2}, Lcom/facebook/drawee/backends/pipeline/i/i;->c()V

    .line 4
    invoke-virtual {v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/i;->k(J)V

    .line 5
    invoke-virtual {v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/i;->h(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v2, p2}, Lcom/facebook/drawee/backends/pipeline/i/i;->d(Ljava/lang/Object;)V

    .line 7
    invoke-virtual {v2, p3}, Lcom/facebook/drawee/backends/pipeline/i/i;->m(Lcom/facebook/fresco/ui/common/b$a;)V

    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->D(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    .line 9
    invoke-virtual {p0, v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->x(Lcom/facebook/drawee/backends/pipeline/i/i;J)V

    return-void
.end method

.method public c(Ljava/lang/String;Ljava/lang/Throwable;Lcom/facebook/fresco/ui/common/b$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->a:Lcom/facebook/common/time/b;

    invoke-interface {v0}, Lcom/facebook/common/time/b;->now()J

    move-result-wide v0

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->m()Lcom/facebook/drawee/backends/pipeline/i/i;

    move-result-object v2

    .line 3
    invoke-virtual {v2, p3}, Lcom/facebook/drawee/backends/pipeline/i/i;->m(Lcom/facebook/fresco/ui/common/b$a;)V

    .line 4
    invoke-virtual {v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/i;->f(J)V

    .line 5
    invoke-virtual {v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/i;->h(Ljava/lang/String;)V

    .line 6
    invoke-virtual {v2, p2}, Lcom/facebook/drawee/backends/pipeline/i/i;->l(Ljava/lang/Throwable;)V

    const/4 p1, 0x5

    .line 7
    invoke-direct {p0, v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->D(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    .line 8
    invoke-direct {p0, v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->w(Lcom/facebook/drawee/backends/pipeline/i/i;J)V

    return-void
.end method

.method public close()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->y()V

    return-void
.end method

.method public f(Ljava/lang/String;Lcom/facebook/fresco/ui/common/b$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->a:Lcom/facebook/common/time/b;

    invoke-interface {v0}, Lcom/facebook/common/time/b;->now()J

    move-result-wide v0

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->m()Lcom/facebook/drawee/backends/pipeline/i/i;

    move-result-object v2

    .line 3
    invoke-virtual {v2, p2}, Lcom/facebook/drawee/backends/pipeline/i/i;->m(Lcom/facebook/fresco/ui/common/b$a;)V

    .line 4
    invoke-virtual {v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/i;->h(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v2}, Lcom/facebook/drawee/backends/pipeline/i/i;->a()I

    move-result p1

    const/4 p2, 0x3

    if-eq p1, p2, :cond_0

    const/4 p2, 0x5

    if-eq p1, p2, :cond_0

    const/4 p2, 0x6

    if-eq p1, p2, :cond_0

    .line 6
    invoke-virtual {v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/i;->e(J)V

    const/4 p1, 0x4

    .line 7
    invoke-direct {p0, v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->D(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    .line 8
    :cond_0
    invoke-direct {p0, v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->w(Lcom/facebook/drawee/backends/pipeline/i/i;J)V

    return-void
.end method

.method public bridge synthetic g(Ljava/lang/String;Ljava/lang/Object;Lcom/facebook/fresco/ui/common/b$a;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/facebook/imagepipeline/image/f;

    invoke-virtual {p0, p1, p2, p3}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->p(Ljava/lang/String;Lcom/facebook/imagepipeline/image/f;Lcom/facebook/fresco/ui/common/b$a;)V

    return-void
.end method

.method public bridge synthetic onIntermediateImageSet(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p2, Lcom/facebook/imagepipeline/image/f;

    invoke-virtual {p0, p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->s(Ljava/lang/String;Lcom/facebook/imagepipeline/image/f;)V

    return-void
.end method

.method public p(Ljava/lang/String;Lcom/facebook/imagepipeline/image/f;Lcom/facebook/fresco/ui/common/b$a;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->a:Lcom/facebook/common/time/b;

    invoke-interface {v0}, Lcom/facebook/common/time/b;->now()J

    move-result-wide v0

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->m()Lcom/facebook/drawee/backends/pipeline/i/i;

    move-result-object v2

    .line 3
    invoke-virtual {v2, p3}, Lcom/facebook/drawee/backends/pipeline/i/i;->m(Lcom/facebook/fresco/ui/common/b$a;)V

    .line 4
    invoke-virtual {v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/i;->g(J)V

    .line 5
    invoke-virtual {v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/i;->r(J)V

    .line 6
    invoke-virtual {v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/i;->h(Ljava/lang/String;)V

    .line 7
    invoke-virtual {v2, p2}, Lcom/facebook/drawee/backends/pipeline/i/i;->n(Lcom/facebook/imagepipeline/image/f;)V

    const/4 p1, 0x3

    .line 8
    invoke-direct {p0, v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->D(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    return-void
.end method

.method public s(Ljava/lang/String;Lcom/facebook/imagepipeline/image/f;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/j/a;->a:Lcom/facebook/common/time/b;

    invoke-interface {v0}, Lcom/facebook/common/time/b;->now()J

    move-result-wide v0

    .line 2
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->m()Lcom/facebook/drawee/backends/pipeline/i/i;

    move-result-object v2

    .line 3
    invoke-virtual {v2, v0, v1}, Lcom/facebook/drawee/backends/pipeline/i/i;->j(J)V

    .line 4
    invoke-virtual {v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/i;->h(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v2, p2}, Lcom/facebook/drawee/backends/pipeline/i/i;->n(Lcom/facebook/imagepipeline/image/f;)V

    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, v2, p1}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->D(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    return-void
.end method

.method public x(Lcom/facebook/drawee/backends/pipeline/i/i;J)V
    .locals 1

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p1, v0}, Lcom/facebook/drawee/backends/pipeline/i/i;->A(Z)V

    .line 2
    invoke-virtual {p1, p2, p3}, Lcom/facebook/drawee/backends/pipeline/i/i;->z(J)V

    .line 3
    invoke-direct {p0, p1, v0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->E(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    return-void
.end method

.method public y()V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/drawee/backends/pipeline/i/j/a;->m()Lcom/facebook/drawee/backends/pipeline/i/i;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/drawee/backends/pipeline/i/i;->b()V

    return-void
.end method

.class public abstract Lcom/facebook/imagepipeline/d/a;
.super Lcom/facebook/datasource/AbstractDataSource;
.source "AbstractProducerToDataSourceAdapter.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/facebook/datasource/AbstractDataSource<",
        "TT;>;",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private final i:Lcom/facebook/imagepipeline/producers/u0;

.field private final j:Lcom/facebook/imagepipeline/h/d;


# direct methods
.method protected constructor <init>(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/producers/u0;Lcom/facebook/imagepipeline/h/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "TT;>;",
            "Lcom/facebook/imagepipeline/producers/u0;",
            "Lcom/facebook/imagepipeline/h/d;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/facebook/datasource/AbstractDataSource;-><init>()V

    .line 2
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "AbstractProducerToDataSourceAdapter()"

    .line 3
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 4
    :cond_0
    iput-object p2, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    .line 5
    iput-object p3, p0, Lcom/facebook/imagepipeline/d/a;->j:Lcom/facebook/imagepipeline/h/d;

    .line 6
    invoke-direct {p0}, Lcom/facebook/imagepipeline/d/a;->F()V

    .line 7
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p3

    if-eqz p3, :cond_1

    const-string p3, "AbstractProducerToDataSourceAdapter()->onRequestStart"

    .line 8
    invoke-static {p3}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 9
    :cond_1
    iget-object p3, p0, Lcom/facebook/imagepipeline/d/a;->j:Lcom/facebook/imagepipeline/h/d;

    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    invoke-interface {p3, v0}, Lcom/facebook/imagepipeline/h/d;->b(Lcom/facebook/imagepipeline/producers/o0;)V

    .line 10
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p3

    if-eqz p3, :cond_2

    .line 11
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 12
    :cond_2
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p3

    if-eqz p3, :cond_3

    const-string p3, "AbstractProducerToDataSourceAdapter()->produceResult"

    .line 13
    invoke-static {p3}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 14
    :cond_3
    invoke-direct {p0}, Lcom/facebook/imagepipeline/d/a;->A()Lcom/facebook/imagepipeline/producers/l;

    move-result-object p3

    invoke-interface {p1, p3, p2}, Lcom/facebook/imagepipeline/producers/n0;->b(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V

    .line 15
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_4

    .line 16
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 17
    :cond_4
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_5

    .line 18
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_5
    return-void
.end method

.method private A()Lcom/facebook/imagepipeline/producers/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/imagepipeline/producers/l<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/d/a$a;

    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/d/a$a;-><init>(Lcom/facebook/imagepipeline/d/a;)V

    return-object v0
.end method

.method private declared-synchronized C()V
    .locals 1

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/datasource/AbstractDataSource;->j()Z

    move-result v0

    invoke-static {v0}, Lp1/b/d/c/k;->i(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 2
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private D(Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    invoke-virtual {p0, v0}, Lcom/facebook/imagepipeline/d/a;->B(Lcom/facebook/imagepipeline/producers/o0;)Ljava/util/Map;

    move-result-object v0

    invoke-super {p0, p1, v0}, Lcom/facebook/datasource/AbstractDataSource;->p(Ljava/lang/Throwable;Ljava/util/Map;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a;->j:Lcom/facebook/imagepipeline/h/d;

    iget-object v1, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    invoke-interface {v0, v1, p1}, Lcom/facebook/imagepipeline/h/d;->h(Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/Throwable;)V

    :cond_0
    return-void
.end method

.method private F()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/producers/d;->getExtras()Ljava/util/Map;

    move-result-object v0

    invoke-virtual {p0, v0}, Lcom/facebook/datasource/AbstractDataSource;->n(Ljava/util/Map;)V

    return-void
.end method

.method static synthetic w(Lcom/facebook/imagepipeline/d/a;)Lcom/facebook/imagepipeline/producers/u0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    return-object p0
.end method

.method static synthetic x(Lcom/facebook/imagepipeline/d/a;Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/d/a;->D(Ljava/lang/Throwable;)V

    return-void
.end method

.method static synthetic y(Lcom/facebook/imagepipeline/d/a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/d/a;->C()V

    return-void
.end method

.method static synthetic z(Lcom/facebook/imagepipeline/d/a;F)Z
    .locals 0

    .line 1
    invoke-virtual {p0, p1}, Lcom/facebook/datasource/AbstractDataSource;->r(F)Z

    move-result p0

    return p0
.end method


# virtual methods
.method protected B(Lcom/facebook/imagepipeline/producers/o0;)Ljava/util/Map;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/o0;",
            ")",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-interface {p1}, Lcom/facebook/imagepipeline/producers/o0;->getExtras()Ljava/util/Map;

    move-result-object p1

    return-object p1
.end method

.method protected E(Ljava/lang/Object;ILcom/facebook/imagepipeline/producers/o0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;I",
            "Lcom/facebook/imagepipeline/producers/o0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p2}, Lcom/facebook/imagepipeline/producers/b;->d(I)Z

    move-result p2

    .line 2
    invoke-virtual {p0, p3}, Lcom/facebook/imagepipeline/d/a;->B(Lcom/facebook/imagepipeline/producers/o0;)Ljava/util/Map;

    move-result-object p3

    invoke-super {p0, p1, p2, p3}, Lcom/facebook/datasource/AbstractDataSource;->t(Ljava/lang/Object;ZLjava/util/Map;)Z

    move-result p1

    if-eqz p1, :cond_0

    if-eqz p2, :cond_0

    .line 3
    iget-object p1, p0, Lcom/facebook/imagepipeline/d/a;->j:Lcom/facebook/imagepipeline/h/d;

    iget-object p2, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    invoke-interface {p1, p2}, Lcom/facebook/imagepipeline/h/d;->f(Lcom/facebook/imagepipeline/producers/o0;)V

    :cond_0
    return-void
.end method

.method public close()Z
    .locals 2

    .line 1
    invoke-super {p0}, Lcom/facebook/datasource/AbstractDataSource;->close()Z

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return v0

    .line 2
    :cond_0
    invoke-super {p0}, Lcom/facebook/datasource/AbstractDataSource;->isFinished()Z

    move-result v0

    if-nez v0, :cond_1

    .line 3
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a;->j:Lcom/facebook/imagepipeline/h/d;

    iget-object v1, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    invoke-interface {v0, v1}, Lcom/facebook/imagepipeline/h/d;->i(Lcom/facebook/imagepipeline/producers/o0;)V

    .line 4
    iget-object v0, p0, Lcom/facebook/imagepipeline/d/a;->i:Lcom/facebook/imagepipeline/producers/u0;

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/producers/d;->v()V

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

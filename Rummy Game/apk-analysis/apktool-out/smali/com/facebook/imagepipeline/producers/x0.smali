.class public Lcom/facebook/imagepipeline/producers/x0;
.super Ljava/lang/Object;
.source "ThreadHandoffProducer.java"

# interfaces
.implements Lcom/facebook/imagepipeline/producers/n0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lcom/facebook/imagepipeline/producers/n0<",
        "TT;>;"
    }
.end annotation


# instance fields
.field private final a:Lcom/facebook/imagepipeline/producers/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/producers/n0<",
            "TT;>;"
        }
    .end annotation
.end field

.field private final b:Lcom/facebook/imagepipeline/producers/y0;


# direct methods
.method public constructor <init>(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/producers/y0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "TT;>;",
            "Lcom/facebook/imagepipeline/producers/y0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p1, Lcom/facebook/imagepipeline/producers/n0;

    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/x0;->a:Lcom/facebook/imagepipeline/producers/n0;

    .line 3
    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/x0;->b:Lcom/facebook/imagepipeline/producers/y0;

    return-void
.end method

.method static synthetic c(Lcom/facebook/imagepipeline/producers/x0;)Lcom/facebook/imagepipeline/producers/n0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/x0;->a:Lcom/facebook/imagepipeline/producers/n0;

    return-object p0
.end method

.method static synthetic d(Lcom/facebook/imagepipeline/producers/x0;)Lcom/facebook/imagepipeline/producers/y0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/x0;->b:Lcom/facebook/imagepipeline/producers/y0;

    return-object p0
.end method

.method private static e(Lcom/facebook/imagepipeline/producers/o0;)Ljava/lang/String;
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/imagepipeline/g/a;->b()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "ThreadHandoffProducer_produceResults_"

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    invoke-interface {p0}, Lcom/facebook/imagepipeline/producers/o0;->a()Ljava/lang/String;

    move-result-object p0

    invoke-virtual {v0, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    goto :goto_0

    :cond_0
    const/4 p0, 0x0

    :goto_0
    return-object p0
.end method


# virtual methods
.method public b(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/l<",
            "TT;>;",
            "Lcom/facebook/imagepipeline/producers/o0;",
            ")V"
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "ThreadHandoffProducer#produceResults"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    invoke-interface {p2}, Lcom/facebook/imagepipeline/producers/o0;->o()Lcom/facebook/imagepipeline/producers/q0;

    move-result-object v6

    .line 4
    new-instance v9, Lcom/facebook/imagepipeline/producers/x0$a;

    const-string v5, "BackgroundThreadHandoffProducer"

    move-object v0, v9

    move-object v1, p0

    move-object v2, p1

    move-object v3, v6

    move-object v4, p2

    move-object v7, p2

    move-object v8, p1

    invoke-direct/range {v0 .. v8}, Lcom/facebook/imagepipeline/producers/x0$a;-><init>(Lcom/facebook/imagepipeline/producers/x0;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/q0;Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/q0;Lcom/facebook/imagepipeline/producers/o0;Lcom/facebook/imagepipeline/producers/l;)V

    .line 5
    new-instance p1, Lcom/facebook/imagepipeline/producers/x0$b;

    invoke-direct {p1, p0, v9}, Lcom/facebook/imagepipeline/producers/x0$b;-><init>(Lcom/facebook/imagepipeline/producers/x0;Lcom/facebook/imagepipeline/producers/v0;)V

    invoke-interface {p2, p1}, Lcom/facebook/imagepipeline/producers/o0;->f(Lcom/facebook/imagepipeline/producers/p0;)V

    .line 6
    iget-object p1, p0, Lcom/facebook/imagepipeline/producers/x0;->b:Lcom/facebook/imagepipeline/producers/y0;

    .line 7
    invoke-static {p2}, Lcom/facebook/imagepipeline/producers/x0;->e(Lcom/facebook/imagepipeline/producers/o0;)Ljava/lang/String;

    move-result-object p2

    invoke-static {v9, p2}, Lcom/facebook/imagepipeline/g/a;->a(Ljava/lang/Runnable;Ljava/lang/String;)Ljava/lang/Runnable;

    move-result-object p2

    .line 8
    invoke-interface {p1, p2}, Lcom/facebook/imagepipeline/producers/y0;->b(Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_1

    .line 10
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_1
    return-void

    :catchall_0
    move-exception p1

    .line 11
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p2

    if-eqz p2, :cond_2

    .line 12
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 13
    :cond_2
    throw p1
.end method

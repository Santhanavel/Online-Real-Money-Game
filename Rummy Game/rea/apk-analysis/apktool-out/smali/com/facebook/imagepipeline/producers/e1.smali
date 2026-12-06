.class public Lcom/facebook/imagepipeline/producers/e1;
.super Ljava/lang/Object;
.source "WebpTranscodeProducer.java"

# interfaces
.implements Lcom/facebook/imagepipeline/producers/n0;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/imagepipeline/producers/e1$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/facebook/imagepipeline/producers/n0<",
        "Lcom/facebook/imagepipeline/image/d;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Ljava/util/concurrent/Executor;

.field private final b:Lcom/facebook/common/memory/g;

.field private final c:Lcom/facebook/imagepipeline/producers/n0;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Lcom/facebook/imagepipeline/producers/n0;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lcom/facebook/common/memory/g;",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p1, Ljava/util/concurrent/Executor;

    iput-object p1, p0, Lcom/facebook/imagepipeline/producers/e1;->a:Ljava/util/concurrent/Executor;

    .line 3
    invoke-static {p2}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p2, Lcom/facebook/common/memory/g;

    iput-object p2, p0, Lcom/facebook/imagepipeline/producers/e1;->b:Lcom/facebook/common/memory/g;

    .line 4
    invoke-static {p3}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p3, Lcom/facebook/imagepipeline/producers/n0;

    iput-object p3, p0, Lcom/facebook/imagepipeline/producers/e1;->c:Lcom/facebook/imagepipeline/producers/n0;

    return-void
.end method

.method static synthetic c(Lcom/facebook/imagepipeline/image/d;)Lcom/facebook/common/util/TriState;
    .locals 0

    .line 1
    invoke-static {p0}, Lcom/facebook/imagepipeline/producers/e1;->h(Lcom/facebook/imagepipeline/image/d;)Lcom/facebook/common/util/TriState;

    move-result-object p0

    return-object p0
.end method

.method static synthetic d(Lcom/facebook/imagepipeline/producers/e1;Lcom/facebook/imagepipeline/image/d;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2, p3}, Lcom/facebook/imagepipeline/producers/e1;->i(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V

    return-void
.end method

.method static synthetic e(Lcom/facebook/imagepipeline/producers/e1;)Lcom/facebook/common/memory/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/producers/e1;->b:Lcom/facebook/common/memory/g;

    return-object p0
.end method

.method static synthetic f(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/common/memory/i;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-static {p0, p1}, Lcom/facebook/imagepipeline/producers/e1;->g(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/common/memory/i;)V

    return-void
.end method

.method private static g(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/common/memory/i;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Ljava/io/InputStream;

    .line 2
    invoke-static {v0}, Lp1/b/h/d;->c(Ljava/io/InputStream;)Lp1/b/h/c;

    move-result-object v1

    .line 3
    sget-object v2, Lp1/b/h/b;->f:Lp1/b/h/c;

    if-eq v1, v2, :cond_3

    sget-object v2, Lp1/b/h/b;->h:Lp1/b/h/c;

    if-ne v1, v2, :cond_0

    goto :goto_1

    .line 4
    :cond_0
    sget-object v2, Lp1/b/h/b;->g:Lp1/b/h/c;

    if-eq v1, v2, :cond_2

    sget-object v2, Lp1/b/h/b;->i:Lp1/b/h/c;

    if-ne v1, v2, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "Wrong image format"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 6
    :cond_2
    :goto_0
    invoke-static {}, Lcom/facebook/imagepipeline/nativecode/f;->a()Lcom/facebook/imagepipeline/nativecode/e;

    move-result-object v1

    invoke-interface {v1, v0, p1}, Lcom/facebook/imagepipeline/nativecode/e;->b(Ljava/io/InputStream;Ljava/io/OutputStream;)V

    .line 7
    sget-object p1, Lp1/b/h/b;->b:Lp1/b/h/c;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/image/d;->y0(Lp1/b/h/c;)V

    goto :goto_2

    .line 8
    :cond_3
    :goto_1
    invoke-static {}, Lcom/facebook/imagepipeline/nativecode/f;->a()Lcom/facebook/imagepipeline/nativecode/e;

    move-result-object v1

    const/16 v2, 0x50

    .line 9
    invoke-interface {v1, v0, p1, v2}, Lcom/facebook/imagepipeline/nativecode/e;->a(Ljava/io/InputStream;Ljava/io/OutputStream;I)V

    .line 10
    sget-object p1, Lp1/b/h/b;->a:Lp1/b/h/c;

    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/image/d;->y0(Lp1/b/h/c;)V

    :goto_2
    return-void
.end method

.method private static h(Lcom/facebook/imagepipeline/image/d;)Lcom/facebook/common/util/TriState;
    .locals 1

    .line 1
    invoke-static {p0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/image/d;->y()Ljava/io/InputStream;

    move-result-object p0

    invoke-static {p0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 3
    invoke-static {p0}, Lp1/b/h/d;->c(Ljava/io/InputStream;)Lp1/b/h/c;

    move-result-object p0

    .line 4
    invoke-static {p0}, Lp1/b/h/b;->a(Lp1/b/h/c;)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    invoke-static {}, Lcom/facebook/imagepipeline/nativecode/f;->a()Lcom/facebook/imagepipeline/nativecode/e;

    move-result-object v0

    if-nez v0, :cond_0

    .line 6
    sget-object p0, Lcom/facebook/common/util/TriState;->NO:Lcom/facebook/common/util/TriState;

    return-object p0

    .line 7
    :cond_0
    invoke-interface {v0, p0}, Lcom/facebook/imagepipeline/nativecode/e;->c(Lp1/b/h/c;)Z

    move-result p0

    xor-int/lit8 p0, p0, 0x1

    invoke-static {p0}, Lcom/facebook/common/util/TriState;->valueOf(Z)Lcom/facebook/common/util/TriState;

    move-result-object p0

    return-object p0

    .line 8
    :cond_1
    sget-object v0, Lp1/b/h/c;->b:Lp1/b/h/c;

    if-ne p0, v0, :cond_2

    .line 9
    sget-object p0, Lcom/facebook/common/util/TriState;->UNSET:Lcom/facebook/common/util/TriState;

    return-object p0

    .line 10
    :cond_2
    sget-object p0, Lcom/facebook/common/util/TriState;->NO:Lcom/facebook/common/util/TriState;

    return-object p0
.end method

.method private i(Lcom/facebook/imagepipeline/image/d;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/image/d;",
            "Lcom/facebook/imagepipeline/producers/l<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;",
            "Lcom/facebook/imagepipeline/producers/o0;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-static {p1}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    invoke-static {p1}, Lcom/facebook/imagepipeline/image/d;->b(Lcom/facebook/imagepipeline/image/d;)Lcom/facebook/imagepipeline/image/d;

    move-result-object v6

    .line 3
    new-instance p1, Lcom/facebook/imagepipeline/producers/e1$a;

    .line 4
    invoke-interface {p3}, Lcom/facebook/imagepipeline/producers/o0;->o()Lcom/facebook/imagepipeline/producers/q0;

    move-result-object v3

    const-string v5, "WebpTranscodeProducer"

    move-object v0, p1

    move-object v1, p0

    move-object v2, p2

    move-object v4, p3

    invoke-direct/range {v0 .. v6}, Lcom/facebook/imagepipeline/producers/e1$a;-><init>(Lcom/facebook/imagepipeline/producers/e1;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/q0;Lcom/facebook/imagepipeline/producers/o0;Ljava/lang/String;Lcom/facebook/imagepipeline/image/d;)V

    .line 5
    iget-object p2, p0, Lcom/facebook/imagepipeline/producers/e1;->a:Ljava/util/concurrent/Executor;

    invoke-interface {p2, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method


# virtual methods
.method public b(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/l<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;",
            "Lcom/facebook/imagepipeline/producers/o0;",
            ")V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/producers/e1;->c:Lcom/facebook/imagepipeline/producers/n0;

    new-instance v1, Lcom/facebook/imagepipeline/producers/e1$b;

    invoke-direct {v1, p0, p1, p2}, Lcom/facebook/imagepipeline/producers/e1$b;-><init>(Lcom/facebook/imagepipeline/producers/e1;Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V

    invoke-interface {v0, v1, p2}, Lcom/facebook/imagepipeline/producers/n0;->b(Lcom/facebook/imagepipeline/producers/l;Lcom/facebook/imagepipeline/producers/o0;)V

    return-void
.end method

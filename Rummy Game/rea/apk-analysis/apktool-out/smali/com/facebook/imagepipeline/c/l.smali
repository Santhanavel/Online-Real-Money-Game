.class public Lcom/facebook/imagepipeline/c/l;
.super Ljava/lang/Object;
.source "ImagePipelineFactory.java"


# static fields
.field private static final t:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field

.field private static u:Lcom/facebook/imagepipeline/c/l;

.field private static v:Z

.field private static w:Lcom/facebook/imagepipeline/c/h;


# instance fields
.field private final a:Lcom/facebook/imagepipeline/producers/y0;

.field private final b:Lcom/facebook/imagepipeline/c/j;

.field private final c:Lcom/facebook/imagepipeline/c/a;

.field private d:Lcom/facebook/imagepipeline/cache/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/i<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation
.end field

.field private e:Lcom/facebook/imagepipeline/cache/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/p<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation
.end field

.field private f:Lcom/facebook/imagepipeline/cache/i;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/i<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private g:Lcom/facebook/imagepipeline/cache/p;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/p<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private h:Lcom/facebook/imagepipeline/cache/e;

.field private i:Lp1/b/b/a/i;

.field private j:Lcom/facebook/imagepipeline/decoder/b;

.field private k:Lcom/facebook/imagepipeline/c/h;

.field private l:Lcom/facebook/imagepipeline/k/d;

.field private m:Lcom/facebook/imagepipeline/c/o;

.field private n:Lcom/facebook/imagepipeline/c/p;

.field private o:Lcom/facebook/imagepipeline/cache/e;

.field private p:Lp1/b/b/a/i;

.field private q:Lcom/facebook/imagepipeline/b/f;

.field private r:Lcom/facebook/imagepipeline/platform/d;

.field private s:Lcom/facebook/imagepipeline/a/a/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lcom/facebook/imagepipeline/c/l;

    sput-object v0, Lcom/facebook/imagepipeline/c/l;->t:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/imagepipeline/c/j;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "ImagePipelineConfig()"

    .line 3
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 4
    :cond_0
    invoke-static {p1}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v0, p1

    check-cast v0, Lcom/facebook/imagepipeline/c/j;

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 5
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/c/k;->t()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Lcom/facebook/imagepipeline/producers/v;

    .line 6
    invoke-interface {p1}, Lcom/facebook/imagepipeline/c/j;->E()Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->b()Ljava/util/concurrent/Executor;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/producers/v;-><init>(Ljava/util/concurrent/Executor;)V

    goto :goto_0

    :cond_1
    new-instance v0, Lcom/facebook/imagepipeline/producers/z0;

    .line 7
    invoke-interface {p1}, Lcom/facebook/imagepipeline/c/j;->E()Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->b()Ljava/util/concurrent/Executor;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/producers/z0;-><init>(Ljava/util/concurrent/Executor;)V

    :goto_0
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->a:Lcom/facebook/imagepipeline/producers/y0;

    .line 8
    invoke-interface {p1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/c/k;->b()I

    move-result v0

    .line 9
    invoke-static {v0}, Lcom/facebook/common/references/a;->J(I)V

    .line 10
    new-instance v0, Lcom/facebook/imagepipeline/c/a;

    .line 11
    invoke-interface {p1}, Lcom/facebook/imagepipeline/c/j;->f()Lcom/facebook/imagepipeline/e/a;

    move-result-object p1

    invoke-direct {v0, p1}, Lcom/facebook/imagepipeline/c/a;-><init>(Lcom/facebook/imagepipeline/e/a;)V

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->c:Lcom/facebook/imagepipeline/c/a;

    .line 12
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_2

    .line 13
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_2
    return-void
.end method

.method private a()Lcom/facebook/imagepipeline/c/h;
    .locals 17

    move-object/from16 v0, p0

    .line 1
    new-instance v16, Lcom/facebook/imagepipeline/c/h;

    .line 2
    invoke-direct/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->r()Lcom/facebook/imagepipeline/c/p;

    move-result-object v2

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->k()Ljava/util/Set;

    move-result-object v3

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 4
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->b()Ljava/util/Set;

    move-result-object v4

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 5
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->d()Lp1/b/d/c/n;

    move-result-object v5

    .line 6
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->e()Lcom/facebook/imagepipeline/cache/p;

    move-result-object v6

    .line 7
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->h()Lcom/facebook/imagepipeline/cache/p;

    move-result-object v7

    .line 8
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->m()Lcom/facebook/imagepipeline/cache/e;

    move-result-object v8

    .line 9
    invoke-direct/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->s()Lcom/facebook/imagepipeline/cache/e;

    move-result-object v9

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 10
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->l()Lcom/facebook/imagepipeline/cache/f;

    move-result-object v10

    iget-object v11, v0, Lcom/facebook/imagepipeline/c/l;->a:Lcom/facebook/imagepipeline/producers/y0;

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 11
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->i()Lp1/b/d/c/n;

    move-result-object v12

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 12
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->v()Lp1/b/d/c/n;

    move-result-object v13

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 13
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->z()Lp1/b/c/a;

    move-result-object v14

    iget-object v15, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    move-object/from16 v1, v16

    invoke-direct/range {v1 .. v15}, Lcom/facebook/imagepipeline/c/h;-><init>(Lcom/facebook/imagepipeline/c/p;Ljava/util/Set;Ljava/util/Set;Lp1/b/d/c/n;Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/y0;Lp1/b/d/c/n;Lp1/b/d/c/n;Lp1/b/c/a;Lcom/facebook/imagepipeline/c/j;)V

    return-object v16
.end method

.method private c()Lcom/facebook/imagepipeline/a/a/a;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->s:Lcom/facebook/imagepipeline/a/a/a;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->o()Lcom/facebook/imagepipeline/b/f;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->E()Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    .line 4
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->d()Lcom/facebook/imagepipeline/cache/i;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 5
    invoke-interface {v3}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v3

    invoke-virtual {v3}, Lcom/facebook/imagepipeline/c/k;->A()Z

    move-result v3

    iget-object v4, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 6
    invoke-interface {v4}, Lcom/facebook/imagepipeline/c/j;->t()Lp1/b/d/b/d;

    move-result-object v4

    .line 7
    invoke-static {v0, v1, v2, v3, v4}, Lcom/facebook/imagepipeline/a/a/b;->a(Lcom/facebook/imagepipeline/b/f;Lcom/facebook/imagepipeline/c/f;Lcom/facebook/imagepipeline/cache/i;ZLjava/util/concurrent/ExecutorService;)Lcom/facebook/imagepipeline/a/a/a;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->s:Lcom/facebook/imagepipeline/a/a/a;

    .line 8
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->s:Lcom/facebook/imagepipeline/a/a/a;

    return-object v0
.end method

.method private i()Lcom/facebook/imagepipeline/decoder/b;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->j:Lcom/facebook/imagepipeline/decoder/b;

    if-nez v0, :cond_3

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->B()Lcom/facebook/imagepipeline/decoder/b;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->B()Lcom/facebook/imagepipeline/decoder/b;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->j:Lcom/facebook/imagepipeline/decoder/b;

    goto :goto_1

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/facebook/imagepipeline/c/l;->c()Lcom/facebook/imagepipeline/a/a/a;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 5
    invoke-interface {v0}, Lcom/facebook/imagepipeline/a/a/a;->b()Lcom/facebook/imagepipeline/decoder/b;

    move-result-object v1

    .line 6
    invoke-interface {v0}, Lcom/facebook/imagepipeline/a/a/a;->c()Lcom/facebook/imagepipeline/decoder/b;

    move-result-object v0

    goto :goto_0

    :cond_1
    move-object v0, v1

    .line 7
    :goto_0
    iget-object v2, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->x()Lcom/facebook/imagepipeline/decoder/c;

    move-result-object v2

    if-nez v2, :cond_2

    .line 8
    new-instance v2, Lcom/facebook/imagepipeline/decoder/a;

    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->p()Lcom/facebook/imagepipeline/platform/d;

    move-result-object v3

    invoke-direct {v2, v1, v0, v3}, Lcom/facebook/imagepipeline/decoder/a;-><init>(Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/platform/d;)V

    iput-object v2, p0, Lcom/facebook/imagepipeline/c/l;->j:Lcom/facebook/imagepipeline/decoder/b;

    goto :goto_1

    .line 9
    :cond_2
    new-instance v2, Lcom/facebook/imagepipeline/decoder/a;

    .line 10
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->p()Lcom/facebook/imagepipeline/platform/d;

    move-result-object v3

    iget-object v4, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 11
    invoke-interface {v4}, Lcom/facebook/imagepipeline/c/j;->x()Lcom/facebook/imagepipeline/decoder/c;

    move-result-object v4

    invoke-virtual {v4}, Lcom/facebook/imagepipeline/decoder/c;->a()Ljava/util/Map;

    move-result-object v4

    invoke-direct {v2, v1, v0, v3, v4}, Lcom/facebook/imagepipeline/decoder/a;-><init>(Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/platform/d;Ljava/util/Map;)V

    iput-object v2, p0, Lcom/facebook/imagepipeline/c/l;->j:Lcom/facebook/imagepipeline/decoder/b;

    .line 12
    invoke-static {}, Lp1/b/h/d;->d()Lp1/b/h/d;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 13
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->x()Lcom/facebook/imagepipeline/decoder/c;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/decoder/c;->b()Ljava/util/List;

    move-result-object v1

    .line 14
    invoke-virtual {v0, v1}, Lp1/b/h/d;->f(Ljava/util/List;)V

    .line 15
    :cond_3
    :goto_1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->j:Lcom/facebook/imagepipeline/decoder/b;

    return-object v0
.end method

.method private k()Lcom/facebook/imagepipeline/k/d;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->l:Lcom/facebook/imagepipeline/k/d;

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->v()Lcom/facebook/imagepipeline/k/d;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->u()Ljava/lang/Integer;

    move-result-object v0

    if-nez v0, :cond_0

    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 4
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/c/k;->w()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    new-instance v0, Lcom/facebook/imagepipeline/k/h;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 6
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->f()I

    move-result v1

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/k/h;-><init>(I)V

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->l:Lcom/facebook/imagepipeline/k/d;

    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, Lcom/facebook/imagepipeline/k/f;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 8
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->f()I

    move-result v3

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 9
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->l()Z

    move-result v4

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 10
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->v()Lcom/facebook/imagepipeline/k/d;

    move-result-object v5

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 11
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->u()Ljava/lang/Integer;

    move-result-object v6

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 12
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->s()Z

    move-result v7

    move-object v2, v0

    invoke-direct/range {v2 .. v7}, Lcom/facebook/imagepipeline/k/f;-><init>(IZLcom/facebook/imagepipeline/k/d;Ljava/lang/Integer;Z)V

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->l:Lcom/facebook/imagepipeline/k/d;

    .line 13
    :cond_1
    :goto_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->l:Lcom/facebook/imagepipeline/k/d;

    return-object v0
.end method

.method public static l()Lcom/facebook/imagepipeline/c/l;
    .locals 2

    .line 1
    sget-object v0, Lcom/facebook/imagepipeline/c/l;->u:Lcom/facebook/imagepipeline/c/l;

    const-string v1, "ImagePipelineFactory was not initialized!"

    invoke-static {v0, v1}, Lp1/b/d/c/k;->h(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lcom/facebook/imagepipeline/c/l;

    return-object v0
.end method

.method private q()Lcom/facebook/imagepipeline/c/o;
    .locals 26

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->m:Lcom/facebook/imagepipeline/c/o;

    if-nez v1, :cond_0

    .line 2
    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    .line 4
    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->h()Lcom/facebook/imagepipeline/c/k$d;

    move-result-object v2

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 5
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->getContext()Landroid/content/Context;

    move-result-object v3

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 6
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/memory/c0;->k()Lcom/facebook/common/memory/a;

    move-result-object v4

    .line 7
    invoke-direct/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->i()Lcom/facebook/imagepipeline/decoder/b;

    move-result-object v5

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 8
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->o()Lcom/facebook/imagepipeline/decoder/d;

    move-result-object v6

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 9
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->s()Z

    move-result v7

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 10
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->m()Z

    move-result v8

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 11
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->o()Z

    move-result v9

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 12
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->E()Lcom/facebook/imagepipeline/c/f;

    move-result-object v10

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 13
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    iget-object v11, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v11}, Lcom/facebook/imagepipeline/c/j;->c()I

    move-result v11

    invoke-virtual {v1, v11}, Lcom/facebook/imagepipeline/memory/c0;->i(I)Lcom/facebook/common/memory/g;

    move-result-object v11

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 14
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/memory/c0;->j()Lcom/facebook/common/memory/j;

    move-result-object v12

    .line 15
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->e()Lcom/facebook/imagepipeline/cache/p;

    move-result-object v13

    .line 16
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->h()Lcom/facebook/imagepipeline/cache/p;

    move-result-object v14

    .line 17
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->m()Lcom/facebook/imagepipeline/cache/e;

    move-result-object v15

    .line 18
    invoke-direct/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->s()Lcom/facebook/imagepipeline/cache/e;

    move-result-object v16

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 19
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->l()Lcom/facebook/imagepipeline/cache/f;

    move-result-object v17

    .line 20
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->o()Lcom/facebook/imagepipeline/b/f;

    move-result-object v18

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 21
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->e()I

    move-result v19

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 22
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->d()I

    move-result v20

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 23
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->c()Z

    move-result v21

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 24
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->f()I

    move-result v22

    .line 25
    invoke-virtual/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->f()Lcom/facebook/imagepipeline/c/a;

    move-result-object v23

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 26
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->B()Z

    move-result v24

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 27
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->j()I

    move-result v25

    .line 28
    invoke-interface/range {v2 .. v25}, Lcom/facebook/imagepipeline/c/k$d;->a(Landroid/content/Context;Lcom/facebook/common/memory/a;Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/decoder/d;ZZZLcom/facebook/imagepipeline/c/f;Lcom/facebook/common/memory/g;Lcom/facebook/common/memory/j;Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/b/f;IIZILcom/facebook/imagepipeline/c/a;ZI)Lcom/facebook/imagepipeline/c/o;

    move-result-object v1

    iput-object v1, v0, Lcom/facebook/imagepipeline/c/l;->m:Lcom/facebook/imagepipeline/c/o;

    .line 29
    :cond_0
    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->m:Lcom/facebook/imagepipeline/c/o;

    return-object v1
.end method

.method private r()Lcom/facebook/imagepipeline/c/p;
    .locals 18

    move-object/from16 v0, p0

    .line 1
    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x18

    if-lt v1, v2, :cond_0

    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->k()Z

    move-result v1

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    const/4 v10, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    const/4 v10, 0x0

    .line 3
    :goto_0
    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->n:Lcom/facebook/imagepipeline/c/p;

    if-nez v1, :cond_1

    .line 4
    new-instance v1, Lcom/facebook/imagepipeline/c/p;

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 5
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->getContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v3

    .line 6
    invoke-direct/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->q()Lcom/facebook/imagepipeline/c/o;

    move-result-object v4

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 7
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->h()Lcom/facebook/imagepipeline/producers/j0;

    move-result-object v5

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 8
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->m()Z

    move-result v6

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 9
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v2

    invoke-virtual {v2}, Lcom/facebook/imagepipeline/c/k;->y()Z

    move-result v7

    iget-object v8, v0, Lcom/facebook/imagepipeline/c/l;->a:Lcom/facebook/imagepipeline/producers/y0;

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 10
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->s()Z

    move-result v9

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 11
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v2

    invoke-virtual {v2}, Lcom/facebook/imagepipeline/c/k;->x()Z

    move-result v11

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 12
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->y()Z

    move-result v12

    .line 13
    invoke-direct/range {p0 .. p0}, Lcom/facebook/imagepipeline/c/l;->k()Lcom/facebook/imagepipeline/k/d;

    move-result-object v13

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 14
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v2

    invoke-virtual {v2}, Lcom/facebook/imagepipeline/c/k;->r()Z

    move-result v14

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 15
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v2

    invoke-virtual {v2}, Lcom/facebook/imagepipeline/c/k;->p()Z

    move-result v15

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 16
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v2

    invoke-virtual {v2}, Lcom/facebook/imagepipeline/c/k;->C()Z

    move-result v16

    iget-object v2, v0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 17
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v2

    invoke-virtual {v2}, Lcom/facebook/imagepipeline/c/k;->a()Z

    move-result v17

    move-object v2, v1

    invoke-direct/range {v2 .. v17}, Lcom/facebook/imagepipeline/c/p;-><init>(Landroid/content/ContentResolver;Lcom/facebook/imagepipeline/c/o;Lcom/facebook/imagepipeline/producers/j0;ZZLcom/facebook/imagepipeline/producers/y0;ZZZZLcom/facebook/imagepipeline/k/d;ZZZZ)V

    iput-object v1, v0, Lcom/facebook/imagepipeline/c/l;->n:Lcom/facebook/imagepipeline/c/p;

    .line 18
    :cond_1
    iget-object v1, v0, Lcom/facebook/imagepipeline/c/l;->n:Lcom/facebook/imagepipeline/c/p;

    return-object v1
.end method

.method private s()Lcom/facebook/imagepipeline/cache/e;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->o:Lcom/facebook/imagepipeline/cache/e;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/facebook/imagepipeline/cache/e;

    .line 3
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->t()Lp1/b/b/a/i;

    move-result-object v2

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 4
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v3}, Lcom/facebook/imagepipeline/c/j;->c()I

    move-result v3

    invoke-virtual {v1, v3}, Lcom/facebook/imagepipeline/memory/c0;->i(I)Lcom/facebook/common/memory/g;

    move-result-object v3

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 5
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/memory/c0;->j()Lcom/facebook/common/memory/j;

    move-result-object v4

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 6
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->E()Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v5

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 7
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->E()Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->d()Ljava/util/concurrent/Executor;

    move-result-object v6

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 8
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->q()Lcom/facebook/imagepipeline/cache/o;

    move-result-object v7

    move-object v1, v0

    invoke-direct/range {v1 .. v7}, Lcom/facebook/imagepipeline/cache/e;-><init>(Lp1/b/b/a/i;Lcom/facebook/common/memory/g;Lcom/facebook/common/memory/j;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/cache/o;)V

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->o:Lcom/facebook/imagepipeline/cache/e;

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->o:Lcom/facebook/imagepipeline/cache/e;

    return-object v0
.end method

.method public static declared-synchronized u(Landroid/content/Context;)V
    .locals 2

    const-class v0, Lcom/facebook/imagepipeline/c/l;

    monitor-enter v0

    .line 1
    :try_start_0
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v1

    if-eqz v1, :cond_0

    const-string v1, "ImagePipelineFactory#initialize"

    .line 2
    invoke-static {v1}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    invoke-static {p0}, Lcom/facebook/imagepipeline/c/i;->J(Landroid/content/Context;)Lcom/facebook/imagepipeline/c/i$b;

    move-result-object p0

    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/i$b;->K()Lcom/facebook/imagepipeline/c/i;

    move-result-object p0

    invoke-static {p0}, Lcom/facebook/imagepipeline/c/l;->v(Lcom/facebook/imagepipeline/c/j;)V

    .line 4
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p0

    if-eqz p0, :cond_1

    .line 5
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 6
    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static declared-synchronized v(Lcom/facebook/imagepipeline/c/j;)V
    .locals 3

    const-class v0, Lcom/facebook/imagepipeline/c/l;

    monitor-enter v0

    .line 1
    :try_start_0
    sget-object v1, Lcom/facebook/imagepipeline/c/l;->u:Lcom/facebook/imagepipeline/c/l;

    if-eqz v1, :cond_0

    .line 2
    sget-object v1, Lcom/facebook/imagepipeline/c/l;->t:Ljava/lang/Class;

    const-string v2, "ImagePipelineFactory has already been initialized! `ImagePipelineFactory.initialize(...)` should only be called once to avoid unexpected behavior."

    invoke-static {v1, v2}, Lp1/b/d/d/a;->B(Ljava/lang/Class;Ljava/lang/String;)V

    .line 3
    :cond_0
    new-instance v1, Lcom/facebook/imagepipeline/c/l;

    invoke-direct {v1, p0}, Lcom/facebook/imagepipeline/c/l;-><init>(Lcom/facebook/imagepipeline/c/j;)V

    sput-object v1, Lcom/facebook/imagepipeline/c/l;->u:Lcom/facebook/imagepipeline/c/l;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method


# virtual methods
.method public b(Landroid/content/Context;)Lcom/facebook/imagepipeline/f/a;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/imagepipeline/c/l;->c()Lcom/facebook/imagepipeline/a/a/a;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    .line 2
    :cond_0
    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/a/a/a;->a(Landroid/content/Context;)Lcom/facebook/imagepipeline/f/a;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method public d()Lcom/facebook/imagepipeline/cache/i;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/imagepipeline/cache/i<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->d:Lcom/facebook/imagepipeline/cache/i;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->g()Lcom/facebook/imagepipeline/cache/a;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 4
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->A()Lp1/b/d/c/n;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 5
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/j;->w()Lcom/facebook/common/memory/c;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 6
    invoke-interface {v3}, Lcom/facebook/imagepipeline/c/j;->n()Lcom/facebook/imagepipeline/cache/s$a;

    move-result-object v3

    iget-object v4, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 7
    invoke-interface {v4}, Lcom/facebook/imagepipeline/c/j;->r()Lcom/facebook/imagepipeline/cache/i$b;

    move-result-object v4

    .line 8
    invoke-interface {v0, v1, v2, v3, v4}, Lcom/facebook/imagepipeline/cache/a;->a(Lp1/b/d/c/n;Lcom/facebook/common/memory/c;Lcom/facebook/imagepipeline/cache/s$a;Lcom/facebook/imagepipeline/cache/i$b;)Lcom/facebook/imagepipeline/cache/i;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->d:Lcom/facebook/imagepipeline/cache/i;

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->d:Lcom/facebook/imagepipeline/cache/i;

    return-object v0
.end method

.method public e()Lcom/facebook/imagepipeline/cache/p;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/imagepipeline/cache/p<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->e:Lcom/facebook/imagepipeline/cache/p;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->d()Lcom/facebook/imagepipeline/cache/i;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 4
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->q()Lcom/facebook/imagepipeline/cache/o;

    move-result-object v1

    .line 5
    invoke-static {v0, v1}, Lcom/facebook/imagepipeline/cache/q;->a(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/o;)Lcom/facebook/imagepipeline/cache/p;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->e:Lcom/facebook/imagepipeline/cache/p;

    .line 6
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->e:Lcom/facebook/imagepipeline/cache/p;

    return-object v0
.end method

.method public f()Lcom/facebook/imagepipeline/c/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->c:Lcom/facebook/imagepipeline/c/a;

    return-object v0
.end method

.method public g()Lcom/facebook/imagepipeline/cache/i;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/imagepipeline/cache/i<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->f:Lcom/facebook/imagepipeline/cache/i;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->D()Lp1/b/d/c/n;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->w()Lcom/facebook/common/memory/c;

    move-result-object v1

    .line 4
    invoke-static {v0, v1}, Lcom/facebook/imagepipeline/cache/m;->a(Lp1/b/d/c/n;Lcom/facebook/common/memory/c;)Lcom/facebook/imagepipeline/cache/i;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->f:Lcom/facebook/imagepipeline/cache/i;

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->f:Lcom/facebook/imagepipeline/cache/i;

    return-object v0
.end method

.method public h()Lcom/facebook/imagepipeline/cache/p;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/imagepipeline/cache/p<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->g:Lcom/facebook/imagepipeline/cache/p;

    if-nez v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->i()Lcom/facebook/imagepipeline/cache/s;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 4
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->i()Lcom/facebook/imagepipeline/cache/s;

    move-result-object v0

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->g()Lcom/facebook/imagepipeline/cache/i;

    move-result-object v0

    .line 6
    :goto_0
    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 7
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->q()Lcom/facebook/imagepipeline/cache/o;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/facebook/imagepipeline/cache/n;->a(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/o;)Lcom/facebook/imagepipeline/cache/p;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->g:Lcom/facebook/imagepipeline/cache/p;

    .line 8
    :cond_1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->g:Lcom/facebook/imagepipeline/cache/p;

    return-object v0
.end method

.method public j()Lcom/facebook/imagepipeline/c/h;
    .locals 1

    .line 1
    sget-boolean v0, Lcom/facebook/imagepipeline/c/l;->v:Z

    if-eqz v0, :cond_1

    .line 2
    sget-object v0, Lcom/facebook/imagepipeline/c/l;->w:Lcom/facebook/imagepipeline/c/h;

    if-nez v0, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/facebook/imagepipeline/c/l;->a()Lcom/facebook/imagepipeline/c/h;

    move-result-object v0

    sput-object v0, Lcom/facebook/imagepipeline/c/l;->w:Lcom/facebook/imagepipeline/c/h;

    .line 4
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->k:Lcom/facebook/imagepipeline/c/h;

    .line 5
    :cond_0
    sget-object v0, Lcom/facebook/imagepipeline/c/l;->w:Lcom/facebook/imagepipeline/c/h;

    return-object v0

    .line 6
    :cond_1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->k:Lcom/facebook/imagepipeline/c/h;

    if-nez v0, :cond_2

    .line 7
    invoke-direct {p0}, Lcom/facebook/imagepipeline/c/l;->a()Lcom/facebook/imagepipeline/c/h;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->k:Lcom/facebook/imagepipeline/c/h;

    .line 8
    :cond_2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->k:Lcom/facebook/imagepipeline/c/h;

    return-object v0
.end method

.method public m()Lcom/facebook/imagepipeline/cache/e;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->h:Lcom/facebook/imagepipeline/cache/e;

    if-nez v0, :cond_0

    .line 2
    new-instance v0, Lcom/facebook/imagepipeline/cache/e;

    .line 3
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->n()Lp1/b/b/a/i;

    move-result-object v2

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 4
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v3}, Lcom/facebook/imagepipeline/c/j;->c()I

    move-result v3

    invoke-virtual {v1, v3}, Lcom/facebook/imagepipeline/memory/c0;->i(I)Lcom/facebook/common/memory/g;

    move-result-object v3

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 5
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/memory/c0;->j()Lcom/facebook/common/memory/j;

    move-result-object v4

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 6
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->E()Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v5

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 7
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->E()Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->d()Ljava/util/concurrent/Executor;

    move-result-object v6

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 8
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->q()Lcom/facebook/imagepipeline/cache/o;

    move-result-object v7

    move-object v1, v0

    invoke-direct/range {v1 .. v7}, Lcom/facebook/imagepipeline/cache/e;-><init>(Lp1/b/b/a/i;Lcom/facebook/common/memory/g;Lcom/facebook/common/memory/j;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/cache/o;)V

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->h:Lcom/facebook/imagepipeline/cache/e;

    .line 9
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->h:Lcom/facebook/imagepipeline/cache/e;

    return-object v0
.end method

.method public n()Lp1/b/b/a/i;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->i:Lp1/b/b/a/i;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->j()Lp1/b/b/a/c;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->e()Lcom/facebook/imagepipeline/c/g;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/facebook/imagepipeline/c/g;->a(Lp1/b/b/a/c;)Lp1/b/b/a/i;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->i:Lp1/b/b/a/i;

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->i:Lp1/b/b/a/i;

    return-object v0
.end method

.method public o()Lcom/facebook/imagepipeline/b/f;
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->q:Lcom/facebook/imagepipeline/b/f;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v0

    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->p()Lcom/facebook/imagepipeline/platform/d;

    move-result-object v1

    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/l;->f()Lcom/facebook/imagepipeline/c/a;

    move-result-object v2

    .line 4
    invoke-static {v0, v1, v2}, Lcom/facebook/imagepipeline/b/g;->a(Lcom/facebook/imagepipeline/memory/c0;Lcom/facebook/imagepipeline/platform/d;Lcom/facebook/imagepipeline/c/a;)Lcom/facebook/imagepipeline/b/f;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->q:Lcom/facebook/imagepipeline/b/f;

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->q:Lcom/facebook/imagepipeline/b/f;

    return-object v0
.end method

.method public p()Lcom/facebook/imagepipeline/platform/d;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->r:Lcom/facebook/imagepipeline/platform/d;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    .line 3
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->C()Lcom/facebook/imagepipeline/c/k;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/c/k;->u()Z

    move-result v1

    .line 4
    invoke-static {v0, v1}, Lcom/facebook/imagepipeline/platform/e;->a(Lcom/facebook/imagepipeline/memory/c0;Z)Lcom/facebook/imagepipeline/platform/d;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->r:Lcom/facebook/imagepipeline/platform/d;

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->r:Lcom/facebook/imagepipeline/platform/d;

    return-object v0
.end method

.method public t()Lp1/b/b/a/i;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->p:Lp1/b/b/a/i;

    if-nez v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/j;->p()Lp1/b/b/a/c;

    move-result-object v0

    .line 3
    iget-object v1, p0, Lcom/facebook/imagepipeline/c/l;->b:Lcom/facebook/imagepipeline/c/j;

    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/j;->e()Lcom/facebook/imagepipeline/c/g;

    move-result-object v1

    invoke-interface {v1, v0}, Lcom/facebook/imagepipeline/c/g;->a(Lp1/b/b/a/c;)Lp1/b/b/a/i;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/l;->p:Lp1/b/b/a/i;

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/l;->p:Lp1/b/b/a/i;

    return-object v0
.end method

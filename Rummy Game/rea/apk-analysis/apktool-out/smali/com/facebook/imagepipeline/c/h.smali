.class public Lcom/facebook/imagepipeline/c/h;
.super Ljava/lang/Object;
.source "ImagePipeline.java"


# static fields
.field private static final m:Ljava/util/concurrent/CancellationException;


# instance fields
.field private final a:Lcom/facebook/imagepipeline/c/p;

.field private final b:Lcom/facebook/imagepipeline/h/e;

.field private final c:Lcom/facebook/imagepipeline/h/d;

.field private final d:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final e:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Lcom/facebook/imagepipeline/cache/e;

.field private final h:Lcom/facebook/imagepipeline/cache/e;

.field private final i:Lcom/facebook/imagepipeline/cache/f;

.field private j:Ljava/util/concurrent/atomic/AtomicLong;

.field private final k:Lp1/b/c/a;

.field private final l:Lcom/facebook/imagepipeline/c/j;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Ljava/util/concurrent/CancellationException;

    const-string v1, "Prefetching is not enabled"

    invoke-direct {v0, v1}, Ljava/util/concurrent/CancellationException;-><init>(Ljava/lang/String;)V

    sput-object v0, Lcom/facebook/imagepipeline/c/h;->m:Ljava/util/concurrent/CancellationException;

    return-void
.end method

.method public constructor <init>(Lcom/facebook/imagepipeline/c/p;Ljava/util/Set;Ljava/util/Set;Lp1/b/d/c/n;Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/y0;Lp1/b/d/c/n;Lp1/b/d/c/n;Lp1/b/c/a;Lcom/facebook/imagepipeline/c/j;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/c/p;",
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/e;",
            ">;",
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/d;",
            ">;",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;",
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;",
            "Lcom/facebook/imagepipeline/cache/e;",
            "Lcom/facebook/imagepipeline/cache/e;",
            "Lcom/facebook/imagepipeline/cache/f;",
            "Lcom/facebook/imagepipeline/producers/y0;",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lp1/b/c/a;",
            "Lcom/facebook/imagepipeline/c/j;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance p10, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {p10}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    iput-object p10, p0, Lcom/facebook/imagepipeline/c/h;->j:Ljava/util/concurrent/atomic/AtomicLong;

    .line 3
    iput-object p1, p0, Lcom/facebook/imagepipeline/c/h;->a:Lcom/facebook/imagepipeline/c/p;

    .line 4
    new-instance p1, Lcom/facebook/imagepipeline/h/c;

    invoke-direct {p1, p2}, Lcom/facebook/imagepipeline/h/c;-><init>(Ljava/util/Set;)V

    iput-object p1, p0, Lcom/facebook/imagepipeline/c/h;->b:Lcom/facebook/imagepipeline/h/e;

    .line 5
    new-instance p1, Lcom/facebook/imagepipeline/h/b;

    invoke-direct {p1, p3}, Lcom/facebook/imagepipeline/h/b;-><init>(Ljava/util/Set;)V

    iput-object p1, p0, Lcom/facebook/imagepipeline/c/h;->c:Lcom/facebook/imagepipeline/h/d;

    .line 6
    iput-object p4, p0, Lcom/facebook/imagepipeline/c/h;->d:Lp1/b/d/c/n;

    .line 7
    iput-object p5, p0, Lcom/facebook/imagepipeline/c/h;->e:Lcom/facebook/imagepipeline/cache/s;

    .line 8
    iput-object p6, p0, Lcom/facebook/imagepipeline/c/h;->f:Lcom/facebook/imagepipeline/cache/s;

    .line 9
    iput-object p7, p0, Lcom/facebook/imagepipeline/c/h;->g:Lcom/facebook/imagepipeline/cache/e;

    .line 10
    iput-object p8, p0, Lcom/facebook/imagepipeline/c/h;->h:Lcom/facebook/imagepipeline/cache/e;

    .line 11
    iput-object p9, p0, Lcom/facebook/imagepipeline/c/h;->i:Lcom/facebook/imagepipeline/cache/f;

    .line 12
    iput-object p13, p0, Lcom/facebook/imagepipeline/c/h;->k:Lp1/b/c/a;

    .line 13
    iput-object p14, p0, Lcom/facebook/imagepipeline/c/h;->l:Lcom/facebook/imagepipeline/c/j;

    return-void
.end method

.method private r(Landroid/net/Uri;)Lp1/b/d/c/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/net/Uri;",
            ")",
            "Lp1/b/d/c/l<",
            "Lcom/facebook/cache/common/b;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/c/h$b;

    invoke-direct {v0, p0, p1}, Lcom/facebook/imagepipeline/c/h$b;-><init>(Lcom/facebook/imagepipeline/c/h;Landroid/net/Uri;)V

    return-object v0
.end method

.method private v(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Ljava/lang/Object;Lcom/facebook/imagepipeline/h/e;Ljava/lang/String;)Lcom/facebook/datasource/b;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "TT;>;>;",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;",
            "Ljava/lang/Object;",
            "Lcom/facebook/imagepipeline/h/e;",
            "Ljava/lang/String;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "TT;>;>;"
        }
    .end annotation

    move-object v1, p0

    .line 1
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "ImagePipeline#submitFetchRequest"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    new-instance v0, Lcom/facebook/imagepipeline/producers/z;

    move-object/from16 v3, p2

    move-object/from16 v2, p5

    .line 4
    invoke-virtual {p0, v3, v2}, Lcom/facebook/imagepipeline/c/h;->l(Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/imagepipeline/h/e;

    move-result-object v2

    iget-object v4, v1, Lcom/facebook/imagepipeline/c/h;->c:Lcom/facebook/imagepipeline/h/d;

    invoke-direct {v0, v2, v4}, Lcom/facebook/imagepipeline/producers/z;-><init>(Lcom/facebook/imagepipeline/h/e;Lcom/facebook/imagepipeline/h/d;)V

    .line 5
    iget-object v2, v1, Lcom/facebook/imagepipeline/c/h;->k:Lp1/b/c/a;

    const/4 v4, 0x0

    move-object/from16 v7, p4

    if-eqz v2, :cond_1

    .line 6
    invoke-interface {v2, v7, v4}, Lp1/b/c/a;->a(Ljava/lang/Object;Z)V

    .line 7
    :cond_1
    :try_start_0
    invoke-virtual/range {p2 .. p2}, Lcom/facebook/imagepipeline/request/ImageRequest;->g()Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    move-result-object v2

    move-object/from16 v5, p3

    .line 8
    invoke-static {v2, v5}, Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;->getMax(Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;)Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    move-result-object v8

    .line 9
    new-instance v13, Lcom/facebook/imagepipeline/producers/u0;

    .line 10
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/h;->i()Ljava/lang/String;

    move-result-object v5

    const/4 v9, 0x0

    .line 11
    invoke-virtual/range {p2 .. p2}, Lcom/facebook/imagepipeline/request/ImageRequest;->l()Z

    move-result v2

    if-nez v2, :cond_3

    .line 12
    invoke-virtual/range {p2 .. p2}, Lcom/facebook/imagepipeline/request/ImageRequest;->r()Landroid/net/Uri;

    move-result-object v2

    invoke-static {v2}, Lcom/facebook/common/util/d;->l(Landroid/net/Uri;)Z

    move-result v2

    if-nez v2, :cond_2

    goto :goto_0

    :cond_2
    const/4 v10, 0x0

    goto :goto_1

    :cond_3
    :goto_0
    const/4 v2, 0x1

    const/4 v10, 0x1

    .line 13
    :goto_1
    invoke-virtual/range {p2 .. p2}, Lcom/facebook/imagepipeline/request/ImageRequest;->k()Lcom/facebook/imagepipeline/common/Priority;

    move-result-object v11

    iget-object v12, v1, Lcom/facebook/imagepipeline/c/h;->l:Lcom/facebook/imagepipeline/c/j;

    move-object v2, v13

    move-object/from16 v3, p2

    move-object v4, v5

    move-object/from16 v5, p6

    move-object v6, v0

    move-object/from16 v7, p4

    invoke-direct/range {v2 .. v12}, Lcom/facebook/imagepipeline/producers/u0;-><init>(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/q0;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;ZZLcom/facebook/imagepipeline/common/Priority;Lcom/facebook/imagepipeline/c/j;)V

    move-object v2, p1

    .line 14
    invoke-static {p1, v13, v0}, Lcom/facebook/imagepipeline/d/c;->H(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/producers/u0;Lcom/facebook/imagepipeline/h/d;)Lcom/facebook/datasource/b;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 15
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v2

    if-eqz v2, :cond_4

    .line 16
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_4
    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_2

    :catch_0
    move-exception v0

    .line 17
    :try_start_1
    invoke-static {v0}, Lcom/facebook/datasource/c;->b(Ljava/lang/Throwable;)Lcom/facebook/datasource/b;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 18
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v2

    if-eqz v2, :cond_5

    .line 19
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_5
    return-object v0

    .line 20
    :goto_2
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v2

    if-eqz v2, :cond_6

    .line 21
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 22
    :cond_6
    throw v0
.end method

.method private w(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Ljava/lang/Object;Lcom/facebook/imagepipeline/common/Priority;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/datasource/b;
    .locals 13
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Ljava/lang/Void;",
            ">;",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;",
            "Ljava/lang/Object;",
            "Lcom/facebook/imagepipeline/common/Priority;",
            "Lcom/facebook/imagepipeline/h/e;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    move-object v1, p0

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/z;

    move-object v3, p2

    move-object/from16 v2, p6

    .line 2
    invoke-virtual {p0, p2, v2}, Lcom/facebook/imagepipeline/c/h;->l(Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/imagepipeline/h/e;

    move-result-object v2

    iget-object v4, v1, Lcom/facebook/imagepipeline/c/h;->c:Lcom/facebook/imagepipeline/h/d;

    invoke-direct {v0, v2, v4}, Lcom/facebook/imagepipeline/producers/z;-><init>(Lcom/facebook/imagepipeline/h/e;Lcom/facebook/imagepipeline/h/d;)V

    .line 3
    iget-object v2, v1, Lcom/facebook/imagepipeline/c/h;->k:Lp1/b/c/a;

    if-eqz v2, :cond_0

    const/4 v4, 0x1

    move-object/from16 v6, p4

    .line 4
    invoke-interface {v2, v6, v4}, Lp1/b/c/a;->a(Ljava/lang/Object;Z)V

    goto :goto_0

    :cond_0
    move-object/from16 v6, p4

    .line 5
    :goto_0
    :try_start_0
    invoke-virtual {p2}, Lcom/facebook/imagepipeline/request/ImageRequest;->g()Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    move-result-object v2

    move-object/from16 v4, p3

    .line 6
    invoke-static {v2, v4}, Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;->getMax(Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;)Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    move-result-object v7

    .line 7
    new-instance v12, Lcom/facebook/imagepipeline/producers/u0;

    .line 8
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/h;->i()Ljava/lang/String;

    move-result-object v4

    const/4 v8, 0x1

    const/4 v9, 0x0

    iget-object v11, v1, Lcom/facebook/imagepipeline/c/h;->l:Lcom/facebook/imagepipeline/c/j;

    move-object v2, v12

    move-object v3, p2

    move-object v5, v0

    move-object/from16 v6, p4

    move-object/from16 v10, p5

    invoke-direct/range {v2 .. v11}, Lcom/facebook/imagepipeline/producers/u0;-><init>(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/String;Lcom/facebook/imagepipeline/producers/q0;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;ZZLcom/facebook/imagepipeline/common/Priority;Lcom/facebook/imagepipeline/c/j;)V

    move-object v2, p1

    .line 9
    invoke-static {p1, v12, v0}, Lcom/facebook/imagepipeline/d/d;->G(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/producers/u0;Lcom/facebook/imagepipeline/h/d;)Lcom/facebook/datasource/b;

    move-result-object v0
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    move-exception v0

    .line 10
    invoke-static {v0}, Lcom/facebook/datasource/c;->b(Ljava/lang/Throwable;)Lcom/facebook/datasource/b;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public a()V
    .locals 0

    .line 1
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/h;->c()V

    .line 2
    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/h;->b()V

    return-void
.end method

.method public b()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->g:Lcom/facebook/imagepipeline/cache/e;

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/cache/e;->j()Lbolts/e;

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->h:Lcom/facebook/imagepipeline/cache/e;

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/cache/e;->j()Lbolts/e;

    return-void
.end method

.method public c()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/c/h$a;

    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/c/h$a;-><init>(Lcom/facebook/imagepipeline/c/h;)V

    .line 2
    iget-object v1, p0, Lcom/facebook/imagepipeline/c/h;->e:Lcom/facebook/imagepipeline/cache/s;

    invoke-interface {v1, v0}, Lcom/facebook/imagepipeline/cache/s;->d(Lp1/b/d/c/l;)I

    .line 3
    iget-object v1, p0, Lcom/facebook/imagepipeline/c/h;->f:Lcom/facebook/imagepipeline/cache/s;

    invoke-interface {v1, v0}, Lcom/facebook/imagepipeline/cache/s;->d(Lp1/b/d/c/l;)I

    return-void
.end method

.method public d(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;)Lcom/facebook/datasource/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;->FULL_FETCH:Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    invoke-virtual {p0, p1, p2, v0}, Lcom/facebook/imagepipeline/c/h;->e(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method public e(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;)Lcom/facebook/datasource/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            "Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/facebook/imagepipeline/c/h;->f(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method public f(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/datasource/b;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            "Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;",
            "Lcom/facebook/imagepipeline/h/e;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;"
        }
    .end annotation

    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 1
    invoke-virtual/range {v0 .. v5}, Lcom/facebook/imagepipeline/c/h;->g(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Lcom/facebook/imagepipeline/h/e;Ljava/lang/String;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method public g(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Lcom/facebook/imagepipeline/h/e;Ljava/lang/String;)Lcom/facebook/datasource/b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            "Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;",
            "Lcom/facebook/imagepipeline/h/e;",
            "Ljava/lang/String;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;"
        }
    .end annotation

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->a:Lcom/facebook/imagepipeline/c/p;

    .line 2
    invoke-virtual {v0, p1}, Lcom/facebook/imagepipeline/c/p;->g(Lcom/facebook/imagepipeline/request/ImageRequest;)Lcom/facebook/imagepipeline/producers/n0;

    move-result-object v2

    move-object v1, p0

    move-object v3, p1

    move-object v4, p3

    move-object v5, p2

    move-object v6, p4

    move-object v7, p5

    .line 3
    invoke-direct/range {v1 .. v7}, Lcom/facebook/imagepipeline/c/h;->v(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Ljava/lang/Object;Lcom/facebook/imagepipeline/h/e;Ljava/lang/String;)Lcom/facebook/datasource/b;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 4
    invoke-static {p1}, Lcom/facebook/datasource/c;->b(Ljava/lang/Throwable;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method public h(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;)Lcom/facebook/datasource/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;->BITMAP_MEMORY_CACHE:Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    invoke-virtual {p0, p1, p2, v0}, Lcom/facebook/imagepipeline/c/h;->e(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method public i()Ljava/lang/String;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->j:Ljava/util/concurrent/atomic/AtomicLong;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicLong;->getAndIncrement()J

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/String;->valueOf(J)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public j()Lcom/facebook/imagepipeline/cache/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->e:Lcom/facebook/imagepipeline/cache/s;

    return-object v0
.end method

.method public k()Lcom/facebook/imagepipeline/cache/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->i:Lcom/facebook/imagepipeline/cache/f;

    return-object v0
.end method

.method public l(Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/imagepipeline/h/e;
    .locals 6

    const/4 v0, 0x2

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-nez p2, :cond_1

    .line 1
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/request/ImageRequest;->m()Lcom/facebook/imagepipeline/h/e;

    move-result-object p2

    if-nez p2, :cond_0

    .line 2
    iget-object p1, p0, Lcom/facebook/imagepipeline/c/h;->b:Lcom/facebook/imagepipeline/h/e;

    return-object p1

    .line 3
    :cond_0
    new-instance p2, Lcom/facebook/imagepipeline/h/c;

    new-array v0, v0, [Lcom/facebook/imagepipeline/h/e;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/h;->b:Lcom/facebook/imagepipeline/h/e;

    aput-object v3, v0, v2

    invoke-virtual {p1}, Lcom/facebook/imagepipeline/request/ImageRequest;->m()Lcom/facebook/imagepipeline/h/e;

    move-result-object p1

    aput-object p1, v0, v1

    invoke-direct {p2, v0}, Lcom/facebook/imagepipeline/h/c;-><init>([Lcom/facebook/imagepipeline/h/e;)V

    return-object p2

    .line 4
    :cond_1
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/request/ImageRequest;->m()Lcom/facebook/imagepipeline/h/e;

    move-result-object v3

    if-nez v3, :cond_2

    .line 5
    new-instance p1, Lcom/facebook/imagepipeline/h/c;

    new-array v0, v0, [Lcom/facebook/imagepipeline/h/e;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/h;->b:Lcom/facebook/imagepipeline/h/e;

    aput-object v3, v0, v2

    aput-object p2, v0, v1

    invoke-direct {p1, v0}, Lcom/facebook/imagepipeline/h/c;-><init>([Lcom/facebook/imagepipeline/h/e;)V

    return-object p1

    .line 6
    :cond_2
    new-instance v3, Lcom/facebook/imagepipeline/h/c;

    const/4 v4, 0x3

    new-array v4, v4, [Lcom/facebook/imagepipeline/h/e;

    iget-object v5, p0, Lcom/facebook/imagepipeline/c/h;->b:Lcom/facebook/imagepipeline/h/e;

    aput-object v5, v4, v2

    aput-object p2, v4, v1

    .line 7
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/request/ImageRequest;->m()Lcom/facebook/imagepipeline/h/e;

    move-result-object p1

    aput-object p1, v4, v0

    invoke-direct {v3, v4}, Lcom/facebook/imagepipeline/h/c;-><init>([Lcom/facebook/imagepipeline/h/e;)V

    return-object v3
.end method

.method public m(Landroid/net/Uri;)Z
    .locals 1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    .line 1
    :cond_0
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/c/h;->r(Landroid/net/Uri;)Lp1/b/d/c/l;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->e:Lcom/facebook/imagepipeline/cache/s;

    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/cache/s;->e(Lp1/b/d/c/l;)Z

    move-result p1

    return p1
.end method

.method public n(Lcom/facebook/imagepipeline/request/ImageRequest;)Z
    .locals 2

    if-nez p1, :cond_0

    const/4 p1, 0x0

    return p1

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->i:Lcom/facebook/imagepipeline/cache/f;

    const/4 v1, 0x0

    invoke-interface {v0, p1, v1}, Lcom/facebook/imagepipeline/cache/f;->a(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;)Lcom/facebook/cache/common/b;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->e:Lcom/facebook/imagepipeline/cache/s;

    invoke-interface {v0, p1}, Lcom/facebook/imagepipeline/cache/s;->get(Ljava/lang/Object;)Lcom/facebook/common/references/a;

    move-result-object p1

    .line 3
    :try_start_0
    invoke-static {p1}, Lcom/facebook/common/references/a;->s(Lcom/facebook/common/references/a;)Z

    move-result v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-static {p1}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    return v0

    :catchall_0
    move-exception v0

    invoke-static {p1}, Lcom/facebook/common/references/a;->g(Lcom/facebook/common/references/a;)V

    .line 5
    throw v0
.end method

.method public o(Landroid/net/Uri;)Z
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;->SMALL:Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;

    invoke-virtual {p0, p1, v0}, Lcom/facebook/imagepipeline/c/h;->p(Landroid/net/Uri;Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;)Z

    move-result v0

    if-nez v0, :cond_1

    sget-object v0, Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;->DEFAULT:Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/facebook/imagepipeline/c/h;->p(Landroid/net/Uri;Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public p(Landroid/net/Uri;Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;)Z
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder;->s(Landroid/net/Uri;)Lcom/facebook/imagepipeline/request/ImageRequestBuilder;

    move-result-object p1

    invoke-virtual {p1, p2}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder;->v(Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;)Lcom/facebook/imagepipeline/request/ImageRequestBuilder;

    invoke-virtual {p1}, Lcom/facebook/imagepipeline/request/ImageRequestBuilder;->a()Lcom/facebook/imagepipeline/request/ImageRequest;

    move-result-object p1

    .line 2
    invoke-virtual {p0, p1}, Lcom/facebook/imagepipeline/c/h;->q(Lcom/facebook/imagepipeline/request/ImageRequest;)Z

    move-result p1

    return p1
.end method

.method public q(Lcom/facebook/imagepipeline/request/ImageRequest;)Z
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->i:Lcom/facebook/imagepipeline/cache/f;

    const/4 v1, 0x0

    invoke-interface {v0, p1, v1}, Lcom/facebook/imagepipeline/cache/f;->d(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;)Lcom/facebook/cache/common/b;

    move-result-object v0

    .line 2
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/request/ImageRequest;->c()Lcom/facebook/imagepipeline/request/ImageRequest$CacheChoice;

    move-result-object p1

    .line 3
    sget-object v1, Lcom/facebook/imagepipeline/c/h$c;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    const/4 v1, 0x1

    if-eq p1, v1, :cond_1

    const/4 v1, 0x2

    if-eq p1, v1, :cond_0

    const/4 p1, 0x0

    return p1

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/facebook/imagepipeline/c/h;->h:Lcom/facebook/imagepipeline/cache/e;

    invoke-virtual {p1, v0}, Lcom/facebook/imagepipeline/cache/e;->l(Lcom/facebook/cache/common/b;)Z

    move-result p1

    return p1

    .line 5
    :cond_1
    iget-object p1, p0, Lcom/facebook/imagepipeline/c/h;->g:Lcom/facebook/imagepipeline/cache/e;

    invoke-virtual {p1, v0}, Lcom/facebook/imagepipeline/cache/e;->l(Lcom/facebook/cache/common/b;)Z

    move-result p1

    return p1
.end method

.method public s(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;)Lcom/facebook/datasource/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/facebook/imagepipeline/common/Priority;->MEDIUM:Lcom/facebook/imagepipeline/common/Priority;

    invoke-virtual {p0, p1, p2, v0}, Lcom/facebook/imagepipeline/c/h;->t(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/common/Priority;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method public t(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/common/Priority;)Lcom/facebook/datasource/b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            "Lcom/facebook/imagepipeline/common/Priority;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lcom/facebook/imagepipeline/c/h;->u(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/common/Priority;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

.method public u(Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/common/Priority;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/datasource/b;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/request/ImageRequest;",
            "Ljava/lang/Object;",
            "Lcom/facebook/imagepipeline/common/Priority;",
            "Lcom/facebook/imagepipeline/h/e;",
            ")",
            "Lcom/facebook/datasource/b<",
            "Ljava/lang/Void;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->d:Lp1/b/d/c/n;

    invoke-interface {v0}, Lp1/b/d/c/n;->get()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_0

    .line 2
    sget-object p1, Lcom/facebook/imagepipeline/c/h;->m:Ljava/util/concurrent/CancellationException;

    invoke-static {p1}, Lcom/facebook/datasource/c;->b(Ljava/lang/Throwable;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    :try_start_0
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/h;->a:Lcom/facebook/imagepipeline/c/p;

    .line 4
    invoke-virtual {v0, p1}, Lcom/facebook/imagepipeline/c/p;->i(Lcom/facebook/imagepipeline/request/ImageRequest;)Lcom/facebook/imagepipeline/producers/n0;

    move-result-object v2

    .line 5
    sget-object v4, Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;->FULL_FETCH:Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;

    move-object v1, p0

    move-object v3, p1

    move-object v5, p2

    move-object v6, p3

    move-object v7, p4

    invoke-direct/range {v1 .. v7}, Lcom/facebook/imagepipeline/c/h;->w(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/request/ImageRequest$RequestLevel;Ljava/lang/Object;Lcom/facebook/imagepipeline/common/Priority;Lcom/facebook/imagepipeline/h/e;)Lcom/facebook/datasource/b;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 6
    invoke-static {p1}, Lcom/facebook/datasource/c;->b(Ljava/lang/Throwable;)Lcom/facebook/datasource/b;

    move-result-object p1

    return-object p1
.end method

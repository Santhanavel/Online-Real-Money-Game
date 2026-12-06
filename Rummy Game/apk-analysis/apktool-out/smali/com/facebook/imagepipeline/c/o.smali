.class public Lcom/facebook/imagepipeline/c/o;
.super Ljava/lang/Object;
.source "ProducerFactory.java"


# instance fields
.field protected a:Landroid/content/ContentResolver;

.field protected b:Landroid/content/res/Resources;

.field protected c:Landroid/content/res/AssetManager;

.field protected final d:Lcom/facebook/common/memory/a;

.field protected final e:Lcom/facebook/imagepipeline/decoder/b;

.field protected final f:Lcom/facebook/imagepipeline/decoder/d;

.field protected final g:Z

.field protected final h:Z

.field protected final i:Z

.field protected final j:Lcom/facebook/imagepipeline/c/f;

.field protected final k:Lcom/facebook/common/memory/g;

.field protected final l:Lcom/facebook/imagepipeline/cache/e;

.field protected final m:Lcom/facebook/imagepipeline/cache/e;

.field protected final n:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field protected final o:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation
.end field

.field protected final p:Lcom/facebook/imagepipeline/cache/f;

.field protected final q:Lcom/facebook/imagepipeline/cache/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/d<",
            "Lcom/facebook/cache/common/b;",
            ">;"
        }
    .end annotation
.end field

.field protected final r:Lcom/facebook/imagepipeline/cache/d;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/d<",
            "Lcom/facebook/cache/common/b;",
            ">;"
        }
    .end annotation
.end field

.field protected final s:Lcom/facebook/imagepipeline/b/f;

.field protected final t:I

.field protected final u:I

.field protected v:Z

.field protected final w:Lcom/facebook/imagepipeline/c/a;

.field protected final x:I

.field protected final y:Z


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/facebook/common/memory/a;Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/decoder/d;ZZZLcom/facebook/imagepipeline/c/f;Lcom/facebook/common/memory/g;Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/b/f;IIZILcom/facebook/imagepipeline/c/a;ZI)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lcom/facebook/common/memory/a;",
            "Lcom/facebook/imagepipeline/decoder/b;",
            "Lcom/facebook/imagepipeline/decoder/d;",
            "ZZZ",
            "Lcom/facebook/imagepipeline/c/f;",
            "Lcom/facebook/common/memory/g;",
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
            "Lcom/facebook/imagepipeline/b/f;",
            "IIZI",
            "Lcom/facebook/imagepipeline/c/a;",
            "ZI)V"
        }
    .end annotation

    move-object v0, p0

    move/from16 v1, p22

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v2

    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->a:Landroid/content/ContentResolver;

    .line 3
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->b:Landroid/content/res/Resources;

    .line 4
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    move-result-object v2

    invoke-virtual {v2}, Landroid/content/Context;->getAssets()Landroid/content/res/AssetManager;

    move-result-object v2

    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->c:Landroid/content/res/AssetManager;

    move-object v2, p2

    .line 5
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->d:Lcom/facebook/common/memory/a;

    move-object v2, p3

    .line 6
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->e:Lcom/facebook/imagepipeline/decoder/b;

    move-object v2, p4

    .line 7
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->f:Lcom/facebook/imagepipeline/decoder/d;

    move v2, p5

    .line 8
    iput-boolean v2, v0, Lcom/facebook/imagepipeline/c/o;->g:Z

    move v2, p6

    .line 9
    iput-boolean v2, v0, Lcom/facebook/imagepipeline/c/o;->h:Z

    move v2, p7

    .line 10
    iput-boolean v2, v0, Lcom/facebook/imagepipeline/c/o;->i:Z

    move-object v2, p8

    .line 11
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    move-object v2, p9

    .line 12
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    move-object v2, p10

    .line 13
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->o:Lcom/facebook/imagepipeline/cache/s;

    move-object v2, p11

    .line 14
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->n:Lcom/facebook/imagepipeline/cache/s;

    move-object v2, p12

    .line 15
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->l:Lcom/facebook/imagepipeline/cache/e;

    move-object/from16 v2, p13

    .line 16
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->m:Lcom/facebook/imagepipeline/cache/e;

    move-object/from16 v2, p14

    .line 17
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    move-object/from16 v2, p15

    .line 18
    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->s:Lcom/facebook/imagepipeline/b/f;

    .line 19
    new-instance v2, Lcom/facebook/imagepipeline/cache/d;

    invoke-direct {v2, v1}, Lcom/facebook/imagepipeline/cache/d;-><init>(I)V

    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->q:Lcom/facebook/imagepipeline/cache/d;

    .line 20
    new-instance v2, Lcom/facebook/imagepipeline/cache/d;

    invoke-direct {v2, v1}, Lcom/facebook/imagepipeline/cache/d;-><init>(I)V

    iput-object v2, v0, Lcom/facebook/imagepipeline/c/o;->r:Lcom/facebook/imagepipeline/cache/d;

    move/from16 v1, p16

    .line 21
    iput v1, v0, Lcom/facebook/imagepipeline/c/o;->t:I

    move/from16 v1, p17

    .line 22
    iput v1, v0, Lcom/facebook/imagepipeline/c/o;->u:I

    move/from16 v1, p18

    .line 23
    iput-boolean v1, v0, Lcom/facebook/imagepipeline/c/o;->v:Z

    move/from16 v1, p19

    .line 24
    iput v1, v0, Lcom/facebook/imagepipeline/c/o;->x:I

    move-object/from16 v1, p20

    .line 25
    iput-object v1, v0, Lcom/facebook/imagepipeline/c/o;->w:Lcom/facebook/imagepipeline/c/a;

    move/from16 v1, p21

    .line 26
    iput-boolean v1, v0, Lcom/facebook/imagepipeline/c/o;->y:Z

    return-void
.end method

.method public static a(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/a;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/a;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/a;

    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/producers/a;-><init>(Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public static h(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/k;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/k;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/k;

    invoke-direct {v0, p0, p1}, Lcom/facebook/imagepipeline/producers/k;-><init>(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method


# virtual methods
.method public A(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/l0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)",
            "Lcom/facebook/imagepipeline/producers/l0;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/l0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->o:Lcom/facebook/imagepipeline/cache/s;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/l0;-><init>(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public B(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/m0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)",
            "Lcom/facebook/imagepipeline/producers/m0;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/m0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->s:Lcom/facebook/imagepipeline/b/f;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v2}, Lcom/facebook/imagepipeline/c/f;->c()Ljava/util/concurrent/Executor;

    move-result-object v2

    invoke-direct {v0, p1, v1, v2}, Lcom/facebook/imagepipeline/producers/m0;-><init>(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/b/f;Ljava/util/concurrent/Executor;)V

    return-object v0
.end method

.method public C()Lcom/facebook/imagepipeline/producers/s0;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/s0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->a:Landroid/content/ContentResolver;

    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/s0;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Landroid/content/ContentResolver;)V

    return-object v0
.end method

.method public D(Lcom/facebook/imagepipeline/producers/n0;ZLcom/facebook/imagepipeline/k/d;)Lcom/facebook/imagepipeline/producers/t0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;Z",
            "Lcom/facebook/imagepipeline/k/d;",
            ")",
            "Lcom/facebook/imagepipeline/producers/t0;"
        }
    .end annotation

    .line 1
    new-instance v6, Lcom/facebook/imagepipeline/producers/t0;

    iget-object v0, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/f;->c()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    move-object v0, v6

    move-object v3, p1

    move v4, p2

    move-object v5, p3

    invoke-direct/range {v0 .. v5}, Lcom/facebook/imagepipeline/producers/t0;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Lcom/facebook/imagepipeline/producers/n0;ZLcom/facebook/imagepipeline/k/d;)V

    return-object v6
.end method

.method public E(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/w0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "TT;>;)",
            "Lcom/facebook/imagepipeline/producers/w0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/w0;

    invoke-direct {v0, p1}, Lcom/facebook/imagepipeline/producers/w0;-><init>(Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public F(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/a1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "TT;>;)",
            "Lcom/facebook/imagepipeline/producers/a1<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/a1;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->b()Ljava/util/concurrent/Executor;

    move-result-object v1

    const/4 v2, 0x5

    invoke-direct {v0, v2, v1, p1}, Lcom/facebook/imagepipeline/producers/a1;-><init>(ILjava/util/concurrent/Executor;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public G([Lcom/facebook/imagepipeline/producers/c1;)Lcom/facebook/imagepipeline/producers/b1;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([",
            "Lcom/facebook/imagepipeline/producers/c1<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/b1;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/b1;

    invoke-direct {v0, p1}, Lcom/facebook/imagepipeline/producers/b1;-><init>([Lcom/facebook/imagepipeline/producers/c1;)V

    return-object v0
.end method

.method public H(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/e1;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/e1;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/e1;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->c()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/e1;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public b(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/producers/y0;)Lcom/facebook/imagepipeline/producers/n0;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "TT;>;",
            "Lcom/facebook/imagepipeline/producers/y0;",
            ")",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "TT;>;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/x0;

    invoke-direct {v0, p1, p2}, Lcom/facebook/imagepipeline/producers/x0;-><init>(Lcom/facebook/imagepipeline/producers/n0;Lcom/facebook/imagepipeline/producers/y0;)V

    return-object v0
.end method

.method public c(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/f;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)",
            "Lcom/facebook/imagepipeline/producers/f;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/f;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->o:Lcom/facebook/imagepipeline/cache/s;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/f;-><init>(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public d(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)",
            "Lcom/facebook/imagepipeline/producers/g;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/g;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    invoke-direct {v0, v1, p1}, Lcom/facebook/imagepipeline/producers/g;-><init>(Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public e(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/h;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)",
            "Lcom/facebook/imagepipeline/producers/h;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/h;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->o:Lcom/facebook/imagepipeline/cache/s;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/h;-><init>(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public f(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/i;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)",
            "Lcom/facebook/imagepipeline/producers/i;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/i;

    iget v1, p0, Lcom/facebook/imagepipeline/c/o;->t:I

    iget v2, p0, Lcom/facebook/imagepipeline/c/o;->u:I

    iget-boolean v3, p0, Lcom/facebook/imagepipeline/c/o;->v:Z

    invoke-direct {v0, p1, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/i;-><init>(Lcom/facebook/imagepipeline/producers/n0;IIZ)V

    return-object v0
.end method

.method public g(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/j;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)",
            "Lcom/facebook/imagepipeline/producers/j;"
        }
    .end annotation

    .line 1
    new-instance v8, Lcom/facebook/imagepipeline/producers/j;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->n:Lcom/facebook/imagepipeline/cache/s;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->l:Lcom/facebook/imagepipeline/cache/e;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->m:Lcom/facebook/imagepipeline/cache/e;

    iget-object v4, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    iget-object v5, p0, Lcom/facebook/imagepipeline/c/o;->q:Lcom/facebook/imagepipeline/cache/d;

    iget-object v6, p0, Lcom/facebook/imagepipeline/c/o;->r:Lcom/facebook/imagepipeline/cache/d;

    move-object v0, v8

    move-object v7, p1

    invoke-direct/range {v0 .. v7}, Lcom/facebook/imagepipeline/producers/j;-><init>(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/cache/d;Lcom/facebook/imagepipeline/cache/d;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v8
.end method

.method public i(Lcom/facebook/imagepipeline/producers/j0;)Lcom/facebook/imagepipeline/producers/n0;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/j0;",
            ")",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;"
        }
    .end annotation

    const/4 p1, 0x0

    return-object p1
.end method

.method public j()Lcom/facebook/imagepipeline/producers/m;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/m;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/producers/m;-><init>(Lcom/facebook/common/memory/g;)V

    return-object v0
.end method

.method public k(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/n;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/n;"
        }
    .end annotation

    .line 1
    new-instance v13, Lcom/facebook/imagepipeline/producers/n;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->d:Lcom/facebook/common/memory/a;

    iget-object v0, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v0}, Lcom/facebook/imagepipeline/c/f;->a()Ljava/util/concurrent/Executor;

    move-result-object v2

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->e:Lcom/facebook/imagepipeline/decoder/b;

    iget-object v4, p0, Lcom/facebook/imagepipeline/c/o;->f:Lcom/facebook/imagepipeline/decoder/d;

    iget-boolean v5, p0, Lcom/facebook/imagepipeline/c/o;->g:Z

    iget-boolean v6, p0, Lcom/facebook/imagepipeline/c/o;->h:Z

    iget-boolean v7, p0, Lcom/facebook/imagepipeline/c/o;->i:Z

    iget v9, p0, Lcom/facebook/imagepipeline/c/o;->x:I

    iget-object v10, p0, Lcom/facebook/imagepipeline/c/o;->w:Lcom/facebook/imagepipeline/c/a;

    sget-object v12, Lp1/b/d/c/o;->a:Lp1/b/d/c/n;

    const/4 v11, 0x0

    move-object v0, v13

    move-object v8, p1

    invoke-direct/range {v0 .. v12}, Lcom/facebook/imagepipeline/producers/n;-><init>(Lcom/facebook/common/memory/a;Ljava/util/concurrent/Executor;Lcom/facebook/imagepipeline/decoder/b;Lcom/facebook/imagepipeline/decoder/d;ZZZLcom/facebook/imagepipeline/producers/n0;ILcom/facebook/imagepipeline/c/a;Ljava/lang/Runnable;Lp1/b/d/c/n;)V

    return-object v13
.end method

.method public l(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/o;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)",
            "Lcom/facebook/imagepipeline/producers/o;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/o;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->g()Ljava/util/concurrent/ScheduledExecutorService;

    move-result-object v1

    invoke-direct {v0, p1, v1}, Lcom/facebook/imagepipeline/producers/o;-><init>(Lcom/facebook/imagepipeline/producers/n0;Ljava/util/concurrent/ScheduledExecutorService;)V

    return-object v0
.end method

.method public m(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/q;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/q;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/q;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->l:Lcom/facebook/imagepipeline/cache/e;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->m:Lcom/facebook/imagepipeline/cache/e;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    invoke-direct {v0, v1, v2, v3, p1}, Lcom/facebook/imagepipeline/producers/q;-><init>(Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public n(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/r;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/r;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/r;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->l:Lcom/facebook/imagepipeline/cache/e;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->m:Lcom/facebook/imagepipeline/cache/e;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    invoke-direct {v0, v1, v2, v3, p1}, Lcom/facebook/imagepipeline/producers/r;-><init>(Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public o(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/s;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/s;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/s;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    iget-boolean v2, p0, Lcom/facebook/imagepipeline/c/o;->y:Z

    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/s;-><init>(Lcom/facebook/imagepipeline/cache/f;ZLcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public p(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/t;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/t;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/t;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->n:Lcom/facebook/imagepipeline/cache/s;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/t;-><init>(Lcom/facebook/imagepipeline/cache/s;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v0
.end method

.method public q(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/u;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/u;"
        }
    .end annotation

    .line 1
    new-instance v7, Lcom/facebook/imagepipeline/producers/u;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->l:Lcom/facebook/imagepipeline/cache/e;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->m:Lcom/facebook/imagepipeline/cache/e;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    iget-object v4, p0, Lcom/facebook/imagepipeline/c/o;->q:Lcom/facebook/imagepipeline/cache/d;

    iget-object v5, p0, Lcom/facebook/imagepipeline/c/o;->r:Lcom/facebook/imagepipeline/cache/d;

    move-object v0, v7

    move-object v6, p1

    invoke-direct/range {v0 .. v6}, Lcom/facebook/imagepipeline/producers/u;-><init>(Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/imagepipeline/cache/d;Lcom/facebook/imagepipeline/cache/d;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v7
.end method

.method public r()Lcom/facebook/imagepipeline/producers/a0;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/a0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->c:Landroid/content/res/AssetManager;

    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/a0;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Landroid/content/res/AssetManager;)V

    return-object v0
.end method

.method public s()Lcom/facebook/imagepipeline/producers/b0;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/b0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->a:Landroid/content/ContentResolver;

    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/b0;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Landroid/content/ContentResolver;)V

    return-object v0
.end method

.method public t()Lcom/facebook/imagepipeline/producers/c0;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/c0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->a:Landroid/content/ContentResolver;

    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/c0;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Landroid/content/ContentResolver;)V

    return-object v0
.end method

.method public u()Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->f()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->a:Landroid/content/ContentResolver;

    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/LocalExifThumbnailProducer;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Landroid/content/ContentResolver;)V

    return-object v0
.end method

.method public v()Lcom/facebook/imagepipeline/producers/e0;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/e0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    invoke-direct {v0, v1, v2}, Lcom/facebook/imagepipeline/producers/e0;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;)V

    return-object v0
.end method

.method public w()Lcom/facebook/imagepipeline/producers/f0;
    .locals 4

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/f0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->b:Landroid/content/res/Resources;

    invoke-direct {v0, v1, v2, v3}, Lcom/facebook/imagepipeline/producers/f0;-><init>(Ljava/util/concurrent/Executor;Lcom/facebook/common/memory/g;Landroid/content/res/Resources;)V

    return-object v0
.end method

.method public x()Lcom/facebook/imagepipeline/producers/g0;
    .locals 3

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/g0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->j:Lcom/facebook/imagepipeline/c/f;

    .line 2
    invoke-interface {v1}, Lcom/facebook/imagepipeline/c/f;->e()Ljava/util/concurrent/Executor;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->a:Landroid/content/ContentResolver;

    invoke-direct {v0, v1, v2}, Lcom/facebook/imagepipeline/producers/g0;-><init>(Ljava/util/concurrent/Executor;Landroid/content/ContentResolver;)V

    return-object v0
.end method

.method public y(Lcom/facebook/imagepipeline/producers/j0;)Lcom/facebook/imagepipeline/producers/n0;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/j0;",
            ")",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/producers/i0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->d:Lcom/facebook/common/memory/a;

    invoke-direct {v0, v1, v2, p1}, Lcom/facebook/imagepipeline/producers/i0;-><init>(Lcom/facebook/common/memory/g;Lcom/facebook/common/memory/a;Lcom/facebook/imagepipeline/producers/j0;)V

    return-object v0
.end method

.method public z(Lcom/facebook/imagepipeline/producers/n0;)Lcom/facebook/imagepipeline/producers/k0;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/imagepipeline/producers/n0<",
            "Lcom/facebook/imagepipeline/image/d;",
            ">;)",
            "Lcom/facebook/imagepipeline/producers/k0;"
        }
    .end annotation

    .line 1
    new-instance v6, Lcom/facebook/imagepipeline/producers/k0;

    iget-object v1, p0, Lcom/facebook/imagepipeline/c/o;->l:Lcom/facebook/imagepipeline/cache/e;

    iget-object v2, p0, Lcom/facebook/imagepipeline/c/o;->p:Lcom/facebook/imagepipeline/cache/f;

    iget-object v3, p0, Lcom/facebook/imagepipeline/c/o;->k:Lcom/facebook/common/memory/g;

    iget-object v4, p0, Lcom/facebook/imagepipeline/c/o;->d:Lcom/facebook/common/memory/a;

    move-object v0, v6

    move-object v5, p1

    invoke-direct/range {v0 .. v5}, Lcom/facebook/imagepipeline/producers/k0;-><init>(Lcom/facebook/imagepipeline/cache/e;Lcom/facebook/imagepipeline/cache/f;Lcom/facebook/common/memory/g;Lcom/facebook/common/memory/a;Lcom/facebook/imagepipeline/producers/n0;)V

    return-object v6
.end method

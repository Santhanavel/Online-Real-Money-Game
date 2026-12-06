.class public Lcom/facebook/imagepipeline/c/i;
.super Ljava/lang/Object;
.source "ImagePipelineConfig.java"

# interfaces
.implements Lcom/facebook/imagepipeline/c/j;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/imagepipeline/c/i$b;,
        Lcom/facebook/imagepipeline/c/i$c;
    }
.end annotation


# static fields
.field private static H:Lcom/facebook/imagepipeline/c/i$c;


# instance fields
.field private final A:Lcom/facebook/imagepipeline/c/k;

.field private final B:Z

.field private final C:Lp1/b/c/a;

.field private final D:Lcom/facebook/imagepipeline/e/a;

.field private final E:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private final F:Lp1/b/d/b/d;

.field private final G:Lcom/facebook/imagepipeline/cache/a;

.field private final a:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Lcom/facebook/imagepipeline/cache/t;",
            ">;"
        }
    .end annotation
.end field

.field private final b:Lcom/facebook/imagepipeline/cache/s$a;

.field private final c:Lcom/facebook/imagepipeline/cache/i$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/i$b<",
            "Lcom/facebook/cache/common/b;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Lcom/facebook/imagepipeline/cache/f;

.field private final e:Landroid/content/Context;

.field private final f:Z

.field private final g:Lcom/facebook/imagepipeline/c/g;

.field private final h:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Lcom/facebook/imagepipeline/cache/t;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Lcom/facebook/imagepipeline/c/f;

.field private final j:Lcom/facebook/imagepipeline/cache/o;

.field private final k:Lcom/facebook/imagepipeline/decoder/b;

.field private final l:Lcom/facebook/imagepipeline/k/d;

.field private final m:Ljava/lang/Integer;

.field private final n:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final o:Lp1/b/b/a/c;

.field private final p:Lcom/facebook/common/memory/c;

.field private final q:I

.field private final r:Lcom/facebook/imagepipeline/producers/j0;

.field private final s:I

.field private final t:Lcom/facebook/imagepipeline/memory/c0;

.field private final u:Lcom/facebook/imagepipeline/decoder/d;

.field private final v:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/e;",
            ">;"
        }
    .end annotation
.end field

.field private final w:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/d;",
            ">;"
        }
    .end annotation
.end field

.field private final x:Z

.field private final y:Lp1/b/b/a/c;

.field private final z:Lcom/facebook/imagepipeline/decoder/c;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/c/i$c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/c/i$c;-><init>(Lcom/facebook/imagepipeline/c/i$a;)V

    sput-object v0, Lcom/facebook/imagepipeline/c/i;->H:Lcom/facebook/imagepipeline/c/i$c;

    return-void
.end method

.method private constructor <init>(Lcom/facebook/imagepipeline/c/i$b;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "ImagePipelineConfig()"

    .line 4
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 5
    :cond_0
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->a(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/c/k$b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/c/k$b;->s()Lcom/facebook/imagepipeline/c/k;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->A:Lcom/facebook/imagepipeline/c/k;

    .line 6
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->l(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;

    move-result-object v0

    if-nez v0, :cond_1

    new-instance v0, Lcom/facebook/imagepipeline/cache/j;

    .line 7
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->w(Lcom/facebook/imagepipeline/c/i$b;)Landroid/content/Context;

    move-result-object v1

    const-string v2, "activity"

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    .line 8
    invoke-static {v1}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v1, Landroid/app/ActivityManager;

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/cache/j;-><init>(Landroid/app/ActivityManager;)V

    goto :goto_0

    .line 9
    :cond_1
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->l(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;

    move-result-object v0

    :goto_0
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->a:Lp1/b/d/c/n;

    .line 10
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->E(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/s$a;

    move-result-object v0

    if-nez v0, :cond_2

    new-instance v0, Lcom/facebook/imagepipeline/cache/c;

    invoke-direct {v0}, Lcom/facebook/imagepipeline/cache/c;-><init>()V

    goto :goto_1

    .line 11
    :cond_2
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->E(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/s$a;

    move-result-object v0

    :goto_1
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->b:Lcom/facebook/imagepipeline/cache/s$a;

    .line 12
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->F(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/i$b;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->c:Lcom/facebook/imagepipeline/cache/i$b;

    .line 13
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->G(Lcom/facebook/imagepipeline/c/i$b;)Landroid/graphics/Bitmap$Config;

    move-result-object v0

    if-nez v0, :cond_3

    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    goto :goto_2

    :cond_3
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->G(Lcom/facebook/imagepipeline/c/i$b;)Landroid/graphics/Bitmap$Config;

    .line 14
    :goto_2
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->H(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/f;

    move-result-object v0

    if-nez v0, :cond_4

    .line 15
    invoke-static {}, Lcom/facebook/imagepipeline/cache/k;->f()Lcom/facebook/imagepipeline/cache/k;

    move-result-object v0

    goto :goto_3

    .line 16
    :cond_4
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->H(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/f;

    move-result-object v0

    :goto_3
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->d:Lcom/facebook/imagepipeline/cache/f;

    .line 17
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->w(Lcom/facebook/imagepipeline/c/i$b;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Landroid/content/Context;

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->e:Landroid/content/Context;

    .line 18
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->I(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/c/g;

    move-result-object v0

    if-nez v0, :cond_5

    new-instance v0, Lcom/facebook/imagepipeline/c/c;

    new-instance v1, Lcom/facebook/imagepipeline/c/e;

    invoke-direct {v1}, Lcom/facebook/imagepipeline/c/e;-><init>()V

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/c/c;-><init>(Lcom/facebook/imagepipeline/c/d;)V

    goto :goto_4

    .line 19
    :cond_5
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->I(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/c/g;

    move-result-object v0

    :goto_4
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->g:Lcom/facebook/imagepipeline/c/g;

    .line 20
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->J(Lcom/facebook/imagepipeline/c/i$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/i;->f:Z

    .line 21
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->b(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;

    move-result-object v0

    if-nez v0, :cond_6

    new-instance v0, Lcom/facebook/imagepipeline/cache/l;

    invoke-direct {v0}, Lcom/facebook/imagepipeline/cache/l;-><init>()V

    goto :goto_5

    .line 22
    :cond_6
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->b(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;

    move-result-object v0

    :goto_5
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->h:Lp1/b/d/c/n;

    .line 23
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->c(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/o;

    move-result-object v0

    if-nez v0, :cond_7

    .line 24
    invoke-static {}, Lcom/facebook/imagepipeline/cache/w;->o()Lcom/facebook/imagepipeline/cache/w;

    move-result-object v0

    goto :goto_6

    .line 25
    :cond_7
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->c(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/o;

    move-result-object v0

    :goto_6
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->j:Lcom/facebook/imagepipeline/cache/o;

    .line 26
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->d(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/decoder/b;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->k:Lcom/facebook/imagepipeline/decoder/b;

    .line 27
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i;->H(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/k/d;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->l:Lcom/facebook/imagepipeline/k/d;

    .line 28
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->e(Lcom/facebook/imagepipeline/c/i$b;)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->m:Ljava/lang/Integer;

    .line 29
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->f(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;

    move-result-object v0

    if-nez v0, :cond_8

    new-instance v0, Lcom/facebook/imagepipeline/c/i$a;

    invoke-direct {v0, p0}, Lcom/facebook/imagepipeline/c/i$a;-><init>(Lcom/facebook/imagepipeline/c/i;)V

    goto :goto_7

    .line 30
    :cond_8
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->f(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;

    move-result-object v0

    :goto_7
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->n:Lp1/b/d/c/n;

    .line 31
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->g(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/b/a/c;

    move-result-object v0

    if-nez v0, :cond_9

    .line 32
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->w(Lcom/facebook/imagepipeline/c/i$b;)Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/facebook/imagepipeline/c/i;->G(Landroid/content/Context;)Lp1/b/b/a/c;

    move-result-object v0

    goto :goto_8

    .line 33
    :cond_9
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->g(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/b/a/c;

    move-result-object v0

    :goto_8
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->o:Lp1/b/b/a/c;

    .line 34
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->h(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/common/memory/c;

    move-result-object v0

    if-nez v0, :cond_a

    .line 35
    invoke-static {}, Lcom/facebook/common/memory/d;->b()Lcom/facebook/common/memory/d;

    move-result-object v0

    goto :goto_9

    .line 36
    :cond_a
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->h(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/common/memory/c;

    move-result-object v0

    :goto_9
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->p:Lcom/facebook/common/memory/c;

    .line 37
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->A:Lcom/facebook/imagepipeline/c/k;

    invoke-static {p1, v0}, Lcom/facebook/imagepipeline/c/i;->I(Lcom/facebook/imagepipeline/c/i$b;Lcom/facebook/imagepipeline/c/k;)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/c/i;->q:I

    .line 38
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->i(Lcom/facebook/imagepipeline/c/i$b;)I

    move-result v0

    if-gez v0, :cond_b

    const/16 v0, 0x7530

    goto :goto_a

    .line 39
    :cond_b
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->i(Lcom/facebook/imagepipeline/c/i$b;)I

    move-result v0

    :goto_a
    iput v0, p0, Lcom/facebook/imagepipeline/c/i;->s:I

    .line 40
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_c

    const-string v0, "ImagePipelineConfig->mNetworkFetcher"

    .line 41
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 42
    :cond_c
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->j(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/producers/j0;

    move-result-object v0

    if-nez v0, :cond_d

    new-instance v0, Lcom/facebook/imagepipeline/producers/x;

    iget v1, p0, Lcom/facebook/imagepipeline/c/i;->s:I

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/producers/x;-><init>(I)V

    goto :goto_b

    .line 43
    :cond_d
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->j(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/producers/j0;

    move-result-object v0

    :goto_b
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->r:Lcom/facebook/imagepipeline/producers/j0;

    .line 44
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_e

    .line 45
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 46
    :cond_e
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->k(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/b/f;

    .line 47
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->m(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v0

    if-nez v0, :cond_f

    new-instance v0, Lcom/facebook/imagepipeline/memory/c0;

    .line 48
    invoke-static {}, Lcom/facebook/imagepipeline/memory/b0;->n()Lcom/facebook/imagepipeline/memory/b0$b;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/imagepipeline/memory/b0$b;->m()Lcom/facebook/imagepipeline/memory/b0;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/memory/c0;-><init>(Lcom/facebook/imagepipeline/memory/b0;)V

    goto :goto_c

    .line 49
    :cond_f
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->m(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v0

    :goto_c
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->t:Lcom/facebook/imagepipeline/memory/c0;

    .line 50
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->n(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/decoder/d;

    move-result-object v0

    if-nez v0, :cond_10

    new-instance v0, Lcom/facebook/imagepipeline/decoder/f;

    invoke-direct {v0}, Lcom/facebook/imagepipeline/decoder/f;-><init>()V

    goto :goto_d

    .line 51
    :cond_10
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->n(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/decoder/d;

    move-result-object v0

    :goto_d
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->u:Lcom/facebook/imagepipeline/decoder/d;

    .line 52
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->o(Lcom/facebook/imagepipeline/c/i$b;)Ljava/util/Set;

    move-result-object v0

    if-nez v0, :cond_11

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    goto :goto_e

    .line 53
    :cond_11
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->o(Lcom/facebook/imagepipeline/c/i$b;)Ljava/util/Set;

    move-result-object v0

    :goto_e
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->v:Ljava/util/Set;

    .line 54
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->p(Lcom/facebook/imagepipeline/c/i$b;)Ljava/util/Set;

    move-result-object v0

    if-nez v0, :cond_12

    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    goto :goto_f

    .line 55
    :cond_12
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->p(Lcom/facebook/imagepipeline/c/i$b;)Ljava/util/Set;

    move-result-object v0

    :goto_f
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->w:Ljava/util/Set;

    .line 56
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->q(Lcom/facebook/imagepipeline/c/i$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/i;->x:Z

    .line 57
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->r(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/b/a/c;

    move-result-object v0

    if-nez v0, :cond_13

    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->o:Lp1/b/b/a/c;

    goto :goto_10

    .line 58
    :cond_13
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->r(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/b/a/c;

    move-result-object v0

    :goto_10
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->y:Lp1/b/b/a/c;

    .line 59
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->s(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/decoder/c;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->z:Lcom/facebook/imagepipeline/decoder/c;

    .line 60
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->t:Lcom/facebook/imagepipeline/memory/c0;

    invoke-virtual {v0}, Lcom/facebook/imagepipeline/memory/c0;->e()I

    move-result v0

    .line 61
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->t(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    if-nez v1, :cond_14

    new-instance v1, Lcom/facebook/imagepipeline/c/b;

    invoke-direct {v1, v0}, Lcom/facebook/imagepipeline/c/b;-><init>(I)V

    goto :goto_11

    .line 62
    :cond_14
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->t(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/c/f;

    move-result-object v1

    :goto_11
    iput-object v1, p0, Lcom/facebook/imagepipeline/c/i;->i:Lcom/facebook/imagepipeline/c/f;

    .line 63
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->u(Lcom/facebook/imagepipeline/c/i$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/i;->B:Z

    .line 64
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->v(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/c/a;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->C:Lp1/b/c/a;

    .line 65
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->x(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/e/a;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->D:Lcom/facebook/imagepipeline/e/a;

    .line 66
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->y(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/s;

    .line 67
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->z(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/a;

    move-result-object v0

    if-nez v0, :cond_15

    new-instance v0, Lcom/facebook/imagepipeline/cache/g;

    invoke-direct {v0}, Lcom/facebook/imagepipeline/cache/g;-><init>()V

    goto :goto_12

    .line 68
    :cond_15
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->z(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/a;

    move-result-object v0

    :goto_12
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->G:Lcom/facebook/imagepipeline/cache/a;

    .line 69
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->A(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/s;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i;->E:Lcom/facebook/imagepipeline/cache/s;

    .line 70
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/i$b;->B(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/b/d;

    move-result-object p1

    iput-object p1, p0, Lcom/facebook/imagepipeline/c/i;->F:Lp1/b/d/b/d;

    .line 71
    iget-object p1, p0, Lcom/facebook/imagepipeline/c/i;->A:Lcom/facebook/imagepipeline/c/k;

    invoke-virtual {p1}, Lcom/facebook/imagepipeline/c/k;->m()Lp1/b/d/g/b;

    move-result-object p1

    if-eqz p1, :cond_16

    .line 72
    new-instance v0, Lcom/facebook/imagepipeline/b/d;

    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/i;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/b/d;-><init>(Lcom/facebook/imagepipeline/memory/c0;)V

    .line 73
    iget-object v1, p0, Lcom/facebook/imagepipeline/c/i;->A:Lcom/facebook/imagepipeline/c/k;

    invoke-static {p1, v1, v0}, Lcom/facebook/imagepipeline/c/i;->K(Lp1/b/d/g/b;Lcom/facebook/imagepipeline/c/k;Lp1/b/d/g/a;)V

    goto :goto_13

    .line 74
    :cond_16
    iget-object p1, p0, Lcom/facebook/imagepipeline/c/i;->A:Lcom/facebook/imagepipeline/c/k;

    invoke-virtual {p1}, Lcom/facebook/imagepipeline/c/k;->y()Z

    move-result p1

    if-eqz p1, :cond_17

    sget-boolean p1, Lp1/b/d/g/c;->a:Z

    if-eqz p1, :cond_17

    .line 75
    invoke-static {}, Lp1/b/d/g/c;->i()Lp1/b/d/g/b;

    move-result-object p1

    if-eqz p1, :cond_17

    .line 76
    new-instance v0, Lcom/facebook/imagepipeline/b/d;

    invoke-virtual {p0}, Lcom/facebook/imagepipeline/c/i;->a()Lcom/facebook/imagepipeline/memory/c0;

    move-result-object v1

    invoke-direct {v0, v1}, Lcom/facebook/imagepipeline/b/d;-><init>(Lcom/facebook/imagepipeline/memory/c0;)V

    .line 77
    iget-object v1, p0, Lcom/facebook/imagepipeline/c/i;->A:Lcom/facebook/imagepipeline/c/k;

    invoke-static {p1, v1, v0}, Lcom/facebook/imagepipeline/c/i;->K(Lp1/b/d/g/b;Lcom/facebook/imagepipeline/c/k;Lp1/b/d/g/a;)V

    .line 78
    :cond_17
    :goto_13
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result p1

    if-eqz p1, :cond_18

    .line 79
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_18
    return-void
.end method

.method synthetic constructor <init>(Lcom/facebook/imagepipeline/c/i$b;Lcom/facebook/imagepipeline/c/i$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/c/i;-><init>(Lcom/facebook/imagepipeline/c/i$b;)V

    return-void
.end method

.method public static F()Lcom/facebook/imagepipeline/c/i$c;
    .locals 1

    .line 1
    sget-object v0, Lcom/facebook/imagepipeline/c/i;->H:Lcom/facebook/imagepipeline/c/i$c;

    return-object v0
.end method

.method private static G(Landroid/content/Context;)Lp1/b/b/a/c;
    .locals 1

    .line 1
    :try_start_0
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "DiskCacheConfig.getDefaultMainDiskCacheConfig"

    .line 2
    invoke-static {v0}, Lcom/facebook/imagepipeline/j/b;->a(Ljava/lang/String;)V

    .line 3
    :cond_0
    invoke-static {p0}, Lp1/b/b/a/c;->m(Landroid/content/Context;)Lp1/b/b/a/c$b;

    move-result-object p0

    invoke-virtual {p0}, Lp1/b/b/a/c$b;->n()Lp1/b/b/a/c;

    move-result-object p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    :cond_1
    return-object p0

    :catchall_0
    move-exception p0

    .line 6
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->d()Z

    move-result v0

    if-eqz v0, :cond_2

    .line 7
    invoke-static {}, Lcom/facebook/imagepipeline/j/b;->b()V

    .line 8
    :cond_2
    throw p0
.end method

.method private static H(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/k/d;
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/facebook/imagepipeline/c/i$b;->C(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/k/d;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-static {p0}, Lcom/facebook/imagepipeline/c/i$b;->e(Lcom/facebook/imagepipeline/c/i$b;)Ljava/lang/Integer;

    move-result-object v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "You can\'t define a custom ImageTranscoderFactory and provide an ImageTranscoderType"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 3
    :cond_1
    :goto_0
    invoke-static {p0}, Lcom/facebook/imagepipeline/c/i$b;->C(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/k/d;

    move-result-object v0

    if-eqz v0, :cond_2

    .line 4
    invoke-static {p0}, Lcom/facebook/imagepipeline/c/i$b;->C(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/k/d;

    move-result-object p0

    return-object p0

    :cond_2
    const/4 p0, 0x0

    return-object p0
.end method

.method private static I(Lcom/facebook/imagepipeline/c/i$b;Lcom/facebook/imagepipeline/c/k;)I
    .locals 4

    .line 1
    invoke-static {p0}, Lcom/facebook/imagepipeline/c/i$b;->D(Lcom/facebook/imagepipeline/c/i$b;)Ljava/lang/Integer;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-static {p0}, Lcom/facebook/imagepipeline/c/i$b;->D(Lcom/facebook/imagepipeline/c/i$b;)Ljava/lang/Integer;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/Integer;->intValue()I

    move-result p0

    return p0

    .line 3
    :cond_0
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/c/k;->g()J

    move-result-wide v0

    const-wide/16 v2, 0x2

    cmp-long p0, v0, v2

    if-nez p0, :cond_1

    sget p0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1b

    if-lt p0, v0, :cond_1

    const/4 p0, 0x2

    return p0

    .line 4
    :cond_1
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/c/k;->g()J

    move-result-wide v0

    const-wide/16 v2, 0x1

    cmp-long p0, v0, v2

    if-nez p0, :cond_2

    const/4 p0, 0x1

    return p0

    .line 5
    :cond_2
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/c/k;->g()J

    move-result-wide p0

    const-wide/16 v0, 0x0

    const/4 v2, 0x0

    cmp-long v3, p0, v0

    if-nez v3, :cond_3

    :cond_3
    return v2
.end method

.method public static J(Landroid/content/Context;)Lcom/facebook/imagepipeline/c/i$b;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/c/i$b;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/facebook/imagepipeline/c/i$b;-><init>(Landroid/content/Context;Lcom/facebook/imagepipeline/c/i$a;)V

    return-object v0
.end method

.method private static K(Lp1/b/d/g/b;Lcom/facebook/imagepipeline/c/k;Lp1/b/d/g/a;)V
    .locals 0

    .line 1
    sput-object p0, Lp1/b/d/g/c;->b:Lp1/b/d/g/b;

    .line 2
    invoke-virtual {p1}, Lcom/facebook/imagepipeline/c/k;->n()Lp1/b/d/g/b$a;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    invoke-interface {p0, p1}, Lp1/b/d/g/b;->b(Lp1/b/d/g/b$a;)V

    :cond_0
    if-eqz p2, :cond_1

    .line 4
    invoke-interface {p0, p2}, Lp1/b/d/g/b;->a(Lp1/b/d/g/a;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public A()Lp1/b/d/c/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lp1/b/d/c/n<",
            "Lcom/facebook/imagepipeline/cache/t;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->a:Lp1/b/d/c/n;

    return-object v0
.end method

.method public B()Lcom/facebook/imagepipeline/decoder/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->k:Lcom/facebook/imagepipeline/decoder/b;

    return-object v0
.end method

.method public C()Lcom/facebook/imagepipeline/c/k;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->A:Lcom/facebook/imagepipeline/c/k;

    return-object v0
.end method

.method public D()Lp1/b/d/c/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lp1/b/d/c/n<",
            "Lcom/facebook/imagepipeline/cache/t;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->h:Lp1/b/d/c/n;

    return-object v0
.end method

.method public E()Lcom/facebook/imagepipeline/c/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->i:Lcom/facebook/imagepipeline/c/f;

    return-object v0
.end method

.method public a()Lcom/facebook/imagepipeline/memory/c0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->t:Lcom/facebook/imagepipeline/memory/c0;

    return-object v0
.end method

.method public b()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/d;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->w:Ljava/util/Set;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public c()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/c/i;->q:I

    return v0
.end method

.method public d()Lp1/b/d/c/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->n:Lp1/b/d/c/n;

    return-object v0
.end method

.method public e()Lcom/facebook/imagepipeline/c/g;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->g:Lcom/facebook/imagepipeline/c/g;

    return-object v0
.end method

.method public f()Lcom/facebook/imagepipeline/e/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->D:Lcom/facebook/imagepipeline/e/a;

    return-object v0
.end method

.method public g()Lcom/facebook/imagepipeline/cache/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->G:Lcom/facebook/imagepipeline/cache/a;

    return-object v0
.end method

.method public getContext()Landroid/content/Context;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->e:Landroid/content/Context;

    return-object v0
.end method

.method public h()Lcom/facebook/imagepipeline/producers/j0;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->r:Lcom/facebook/imagepipeline/producers/j0;

    return-object v0
.end method

.method public i()Lcom/facebook/imagepipeline/cache/s;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->E:Lcom/facebook/imagepipeline/cache/s;

    return-object v0
.end method

.method public j()Lp1/b/b/a/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->o:Lp1/b/b/a/c;

    return-object v0
.end method

.method public k()Ljava/util/Set;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/e;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->v:Ljava/util/Set;

    invoke-static {v0}, Ljava/util/Collections;->unmodifiableSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v0

    return-object v0
.end method

.method public l()Lcom/facebook/imagepipeline/cache/f;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->d:Lcom/facebook/imagepipeline/cache/f;

    return-object v0
.end method

.method public m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/i;->x:Z

    return v0
.end method

.method public n()Lcom/facebook/imagepipeline/cache/s$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->b:Lcom/facebook/imagepipeline/cache/s$a;

    return-object v0
.end method

.method public o()Lcom/facebook/imagepipeline/decoder/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->u:Lcom/facebook/imagepipeline/decoder/d;

    return-object v0
.end method

.method public p()Lp1/b/b/a/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->y:Lp1/b/b/a/c;

    return-object v0
.end method

.method public q()Lcom/facebook/imagepipeline/cache/o;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->j:Lcom/facebook/imagepipeline/cache/o;

    return-object v0
.end method

.method public r()Lcom/facebook/imagepipeline/cache/i$b;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/facebook/imagepipeline/cache/i$b<",
            "Lcom/facebook/cache/common/b;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->c:Lcom/facebook/imagepipeline/cache/i$b;

    return-object v0
.end method

.method public s()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/i;->f:Z

    return v0
.end method

.method public t()Lp1/b/d/b/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->F:Lp1/b/d/b/d;

    return-object v0
.end method

.method public u()Ljava/lang/Integer;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->m:Ljava/lang/Integer;

    return-object v0
.end method

.method public v()Lcom/facebook/imagepipeline/k/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->l:Lcom/facebook/imagepipeline/k/d;

    return-object v0
.end method

.method public w()Lcom/facebook/common/memory/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->p:Lcom/facebook/common/memory/c;

    return-object v0
.end method

.method public x()Lcom/facebook/imagepipeline/decoder/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->z:Lcom/facebook/imagepipeline/decoder/c;

    return-object v0
.end method

.method public y()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/i;->B:Z

    return v0
.end method

.method public z()Lp1/b/c/a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/i;->C:Lp1/b/c/a;

    return-object v0
.end method

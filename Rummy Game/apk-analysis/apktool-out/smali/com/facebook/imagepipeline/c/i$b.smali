.class public Lcom/facebook/imagepipeline/c/i$b;
.super Ljava/lang/Object;
.source "ImagePipelineConfig.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/imagepipeline/c/i;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private A:Lcom/facebook/imagepipeline/decoder/c;

.field private B:I

.field private final C:Lcom/facebook/imagepipeline/c/k$b;

.field private D:Z

.field private E:Lp1/b/c/a;

.field private F:Lcom/facebook/imagepipeline/e/a;

.field private G:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;"
        }
    .end annotation
.end field

.field private H:Lcom/facebook/imagepipeline/cache/s;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/s<",
            "Lcom/facebook/cache/common/b;",
            "Lcom/facebook/common/memory/PooledByteBuffer;",
            ">;"
        }
    .end annotation
.end field

.field private I:Lp1/b/d/b/d;

.field private J:Lcom/facebook/imagepipeline/cache/a;

.field private a:Landroid/graphics/Bitmap$Config;

.field private b:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Lcom/facebook/imagepipeline/cache/t;",
            ">;"
        }
    .end annotation
.end field

.field private c:Lcom/facebook/imagepipeline/cache/i$b;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/facebook/imagepipeline/cache/i$b<",
            "Lcom/facebook/cache/common/b;",
            ">;"
        }
    .end annotation
.end field

.field private d:Lcom/facebook/imagepipeline/cache/s$a;

.field private e:Lcom/facebook/imagepipeline/cache/f;

.field private final f:Landroid/content/Context;

.field private g:Z

.field private h:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Lcom/facebook/imagepipeline/cache/t;",
            ">;"
        }
    .end annotation
.end field

.field private i:Lcom/facebook/imagepipeline/c/f;

.field private j:Lcom/facebook/imagepipeline/cache/o;

.field private k:Lcom/facebook/imagepipeline/decoder/b;

.field private l:Lcom/facebook/imagepipeline/k/d;

.field private m:Ljava/lang/Integer;

.field private n:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private o:Lp1/b/b/a/c;

.field private p:Lcom/facebook/common/memory/c;

.field private q:Ljava/lang/Integer;

.field private r:Lcom/facebook/imagepipeline/producers/j0;

.field private s:Lcom/facebook/imagepipeline/b/f;

.field private t:Lcom/facebook/imagepipeline/memory/c0;

.field private u:Lcom/facebook/imagepipeline/decoder/d;

.field private v:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/e;",
            ">;"
        }
    .end annotation
.end field

.field private w:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/d;",
            ">;"
        }
    .end annotation
.end field

.field private x:Z

.field private y:Lp1/b/b/a/c;

.field private z:Lcom/facebook/imagepipeline/c/g;


# direct methods
.method private constructor <init>(Landroid/content/Context;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    .line 3
    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/i$b;->g:Z

    const/4 v0, 0x0

    .line 4
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i$b;->m:Ljava/lang/Integer;

    .line 5
    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i$b;->q:Ljava/lang/Integer;

    const/4 v0, 0x1

    .line 6
    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/i$b;->x:Z

    const/4 v1, -0x1

    .line 7
    iput v1, p0, Lcom/facebook/imagepipeline/c/i$b;->B:I

    .line 8
    new-instance v1, Lcom/facebook/imagepipeline/c/k$b;

    invoke-direct {v1, p0}, Lcom/facebook/imagepipeline/c/k$b;-><init>(Lcom/facebook/imagepipeline/c/i$b;)V

    iput-object v1, p0, Lcom/facebook/imagepipeline/c/i$b;->C:Lcom/facebook/imagepipeline/c/k$b;

    .line 9
    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/i$b;->D:Z

    .line 10
    new-instance v0, Lcom/facebook/imagepipeline/e/b;

    invoke-direct {v0}, Lcom/facebook/imagepipeline/e/b;-><init>()V

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/i$b;->F:Lcom/facebook/imagepipeline/e/a;

    .line 11
    invoke-static {p1}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p1, Landroid/content/Context;

    iput-object p1, p0, Lcom/facebook/imagepipeline/c/i$b;->f:Landroid/content/Context;

    return-void
.end method

.method synthetic constructor <init>(Landroid/content/Context;Lcom/facebook/imagepipeline/c/i$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/c/i$b;-><init>(Landroid/content/Context;)V

    return-void
.end method

.method static synthetic A(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->H:Lcom/facebook/imagepipeline/cache/s;

    return-object p0
.end method

.method static synthetic B(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/b/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->I:Lp1/b/d/b/d;

    return-object p0
.end method

.method static synthetic C(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/k/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->l:Lcom/facebook/imagepipeline/k/d;

    return-object p0
.end method

.method static synthetic D(Lcom/facebook/imagepipeline/c/i$b;)Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->q:Ljava/lang/Integer;

    return-object p0
.end method

.method static synthetic E(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/s$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->d:Lcom/facebook/imagepipeline/cache/s$a;

    return-object p0
.end method

.method static synthetic F(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/i$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->c:Lcom/facebook/imagepipeline/cache/i$b;

    return-object p0
.end method

.method static synthetic G(Lcom/facebook/imagepipeline/c/i$b;)Landroid/graphics/Bitmap$Config;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->a:Landroid/graphics/Bitmap$Config;

    return-object p0
.end method

.method static synthetic H(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->e:Lcom/facebook/imagepipeline/cache/f;

    return-object p0
.end method

.method static synthetic I(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/c/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->z:Lcom/facebook/imagepipeline/c/g;

    return-object p0
.end method

.method static synthetic J(Lcom/facebook/imagepipeline/c/i$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/i$b;->g:Z

    return p0
.end method

.method static synthetic a(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/c/k$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->C:Lcom/facebook/imagepipeline/c/k$b;

    return-object p0
.end method

.method static synthetic b(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->h:Lp1/b/d/c/n;

    return-object p0
.end method

.method static synthetic c(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/o;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->j:Lcom/facebook/imagepipeline/cache/o;

    return-object p0
.end method

.method static synthetic d(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/decoder/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->k:Lcom/facebook/imagepipeline/decoder/b;

    return-object p0
.end method

.method static synthetic e(Lcom/facebook/imagepipeline/c/i$b;)Ljava/lang/Integer;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->m:Ljava/lang/Integer;

    return-object p0
.end method

.method static synthetic f(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->n:Lp1/b/d/c/n;

    return-object p0
.end method

.method static synthetic g(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/b/a/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->o:Lp1/b/b/a/c;

    return-object p0
.end method

.method static synthetic h(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/common/memory/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->p:Lcom/facebook/common/memory/c;

    return-object p0
.end method

.method static synthetic i(Lcom/facebook/imagepipeline/c/i$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/imagepipeline/c/i$b;->B:I

    return p0
.end method

.method static synthetic j(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/producers/j0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->r:Lcom/facebook/imagepipeline/producers/j0;

    return-object p0
.end method

.method static synthetic k(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/b/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->s:Lcom/facebook/imagepipeline/b/f;

    return-object p0
.end method

.method static synthetic l(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/d/c/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->b:Lp1/b/d/c/n;

    return-object p0
.end method

.method static synthetic m(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/memory/c0;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->t:Lcom/facebook/imagepipeline/memory/c0;

    return-object p0
.end method

.method static synthetic n(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/decoder/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->u:Lcom/facebook/imagepipeline/decoder/d;

    return-object p0
.end method

.method static synthetic o(Lcom/facebook/imagepipeline/c/i$b;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->v:Ljava/util/Set;

    return-object p0
.end method

.method static synthetic p(Lcom/facebook/imagepipeline/c/i$b;)Ljava/util/Set;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->w:Ljava/util/Set;

    return-object p0
.end method

.method static synthetic q(Lcom/facebook/imagepipeline/c/i$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/i$b;->x:Z

    return p0
.end method

.method static synthetic r(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/b/a/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->y:Lp1/b/b/a/c;

    return-object p0
.end method

.method static synthetic s(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/decoder/c;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->A:Lcom/facebook/imagepipeline/decoder/c;

    return-object p0
.end method

.method static synthetic t(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/c/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->i:Lcom/facebook/imagepipeline/c/f;

    return-object p0
.end method

.method static synthetic u(Lcom/facebook/imagepipeline/c/i$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/i$b;->D:Z

    return p0
.end method

.method static synthetic v(Lcom/facebook/imagepipeline/c/i$b;)Lp1/b/c/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->E:Lp1/b/c/a;

    return-object p0
.end method

.method static synthetic w(Lcom/facebook/imagepipeline/c/i$b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->f:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic x(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/e/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->F:Lcom/facebook/imagepipeline/e/a;

    return-object p0
.end method

.method static synthetic y(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/s;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->G:Lcom/facebook/imagepipeline/cache/s;

    return-object p0
.end method

.method static synthetic z(Lcom/facebook/imagepipeline/c/i$b;)Lcom/facebook/imagepipeline/cache/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/i$b;->J:Lcom/facebook/imagepipeline/cache/a;

    return-object p0
.end method


# virtual methods
.method public K()Lcom/facebook/imagepipeline/c/i;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/c/i;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/facebook/imagepipeline/c/i;-><init>(Lcom/facebook/imagepipeline/c/i$b;Lcom/facebook/imagepipeline/c/i$a;)V

    return-object v0
.end method

.method public L(Z)Lcom/facebook/imagepipeline/c/i$b;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/i$b;->g:Z

    return-object p0
.end method

.method public M(Lcom/facebook/imagepipeline/producers/j0;)Lcom/facebook/imagepipeline/c/i$b;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/c/i$b;->r:Lcom/facebook/imagepipeline/producers/j0;

    return-object p0
.end method

.method public N(Ljava/util/Set;)Lcom/facebook/imagepipeline/c/i$b;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Set<",
            "Lcom/facebook/imagepipeline/h/e;",
            ">;)",
            "Lcom/facebook/imagepipeline/c/i$b;"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/facebook/imagepipeline/c/i$b;->v:Ljava/util/Set;

    return-object p0
.end method

.class public Lcom/facebook/imagepipeline/c/k$b;
.super Ljava/lang/Object;
.source "ImagePipelineExperiments.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/imagepipeline/c/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation


# instance fields
.field private A:I

.field private B:Z

.field private C:Z

.field private a:Z

.field private b:Lp1/b/d/g/b$a;

.field private c:Z

.field private d:Lp1/b/d/g/b;

.field private e:Z

.field private f:Z

.field private g:I

.field private h:I

.field public i:Z

.field private j:I

.field private k:Z

.field private l:Z

.field private m:Lcom/facebook/imagepipeline/c/k$d;

.field public n:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public o:Z

.field public p:Z

.field public q:I

.field public r:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field public s:Z

.field public t:J

.field private u:Z

.field public v:Z

.field public w:Z

.field public x:Z

.field private y:Z

.field private z:Z


# direct methods
.method public constructor <init>(Lcom/facebook/imagepipeline/c/i$b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 p1, 0x0

    .line 2
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->a:Z

    .line 3
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->c:Z

    .line 4
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->e:Z

    .line 5
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->f:Z

    .line 6
    iput p1, p0, Lcom/facebook/imagepipeline/c/k$b;->g:I

    .line 7
    iput p1, p0, Lcom/facebook/imagepipeline/c/k$b;->h:I

    .line 8
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->i:Z

    const/16 v0, 0x800

    .line 9
    iput v0, p0, Lcom/facebook/imagepipeline/c/k$b;->j:I

    .line 10
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->k:Z

    .line 11
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->l:Z

    .line 12
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    invoke-static {v0}, Lp1/b/d/c/o;->a(Ljava/lang/Object;)Lp1/b/d/c/n;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/k$b;->r:Lp1/b/d/c/n;

    const-wide/16 v0, 0x0

    .line 13
    iput-wide v0, p0, Lcom/facebook/imagepipeline/c/k$b;->t:J

    const/4 v0, 0x1

    .line 14
    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k$b;->w:Z

    .line 15
    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k$b;->x:Z

    .line 16
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->y:Z

    .line 17
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->z:Z

    const/16 v0, 0x14

    .line 18
    iput v0, p0, Lcom/facebook/imagepipeline/c/k$b;->A:I

    .line 19
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->B:Z

    .line 20
    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k$b;->C:Z

    return-void
.end method

.method static synthetic a(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->a:Z

    return p0
.end method

.method static synthetic b(Lcom/facebook/imagepipeline/c/k$b;)Lp1/b/d/g/b$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/k$b;->b:Lp1/b/d/g/b$a;

    return-object p0
.end method

.method static synthetic c(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->l:Z

    return p0
.end method

.method static synthetic d(Lcom/facebook/imagepipeline/c/k$b;)Lcom/facebook/imagepipeline/c/k$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/k$b;->m:Lcom/facebook/imagepipeline/c/k$d;

    return-object p0
.end method

.method static synthetic e(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->u:Z

    return p0
.end method

.method static synthetic f(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->y:Z

    return p0
.end method

.method static synthetic g(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->z:Z

    return p0
.end method

.method static synthetic h(Lcom/facebook/imagepipeline/c/k$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/imagepipeline/c/k$b;->A:I

    return p0
.end method

.method static synthetic i(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->B:Z

    return p0
.end method

.method static synthetic j(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->C:Z

    return p0
.end method

.method static synthetic k(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->c:Z

    return p0
.end method

.method static synthetic l(Lcom/facebook/imagepipeline/c/k$b;)Lp1/b/d/g/b;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/imagepipeline/c/k$b;->d:Lp1/b/d/g/b;

    return-object p0
.end method

.method static synthetic m(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->e:Z

    return p0
.end method

.method static synthetic n(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->f:Z

    return p0
.end method

.method static synthetic o(Lcom/facebook/imagepipeline/c/k$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/imagepipeline/c/k$b;->g:I

    return p0
.end method

.method static synthetic p(Lcom/facebook/imagepipeline/c/k$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/imagepipeline/c/k$b;->h:I

    return p0
.end method

.method static synthetic q(Lcom/facebook/imagepipeline/c/k$b;)I
    .locals 0

    .line 1
    iget p0, p0, Lcom/facebook/imagepipeline/c/k$b;->j:I

    return p0
.end method

.method static synthetic r(Lcom/facebook/imagepipeline/c/k$b;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lcom/facebook/imagepipeline/c/k$b;->k:Z

    return p0
.end method


# virtual methods
.method public s()Lcom/facebook/imagepipeline/c/k;
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/imagepipeline/c/k;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/facebook/imagepipeline/c/k;-><init>(Lcom/facebook/imagepipeline/c/k$b;Lcom/facebook/imagepipeline/c/k$a;)V

    return-object v0
.end method

.class public Lcom/facebook/imagepipeline/c/k;
.super Ljava/lang/Object;
.source "ImagePipelineExperiments.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/imagepipeline/c/k$c;,
        Lcom/facebook/imagepipeline/c/k$d;,
        Lcom/facebook/imagepipeline/c/k$b;
    }
.end annotation


# instance fields
.field private final A:I

.field private final B:Z

.field private final C:Z

.field private final a:Z

.field private final b:Lp1/b/d/g/b$a;

.field private final c:Z

.field private final d:Lp1/b/d/g/b;

.field private final e:Z

.field private final f:Z

.field private final g:I

.field private final h:I

.field private i:Z

.field private final j:I

.field private final k:Z

.field private final l:Z

.field private final m:Lcom/facebook/imagepipeline/c/k$d;

.field private final n:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final o:Z

.field private final p:Z

.field private final q:I

.field private final r:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private final s:Z

.field private final t:J

.field private u:Z

.field private v:Z

.field private w:Z

.field private final x:Z

.field private final y:Z

.field private final z:Z


# direct methods
.method private constructor <init>(Lcom/facebook/imagepipeline/c/k$b;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->a(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->a:Z

    .line 4
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->b(Lcom/facebook/imagepipeline/c/k$b;)Lp1/b/d/g/b$a;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/k;->b:Lp1/b/d/g/b$a;

    .line 5
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->k(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->c:Z

    .line 6
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->l(Lcom/facebook/imagepipeline/c/k$b;)Lp1/b/d/g/b;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/k;->d:Lp1/b/d/g/b;

    .line 7
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->m(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->e:Z

    .line 8
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->n(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->f:Z

    .line 9
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->o(Lcom/facebook/imagepipeline/c/k$b;)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/c/k;->g:I

    .line 10
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->p(Lcom/facebook/imagepipeline/c/k$b;)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/c/k;->h:I

    .line 11
    iget-boolean v0, p1, Lcom/facebook/imagepipeline/c/k$b;->i:Z

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->i:Z

    .line 12
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->q(Lcom/facebook/imagepipeline/c/k$b;)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/c/k;->j:I

    .line 13
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->r(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->k:Z

    .line 14
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->c(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->l:Z

    .line 15
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->d(Lcom/facebook/imagepipeline/c/k$b;)Lcom/facebook/imagepipeline/c/k$d;

    move-result-object v0

    if-nez v0, :cond_0

    .line 16
    new-instance v0, Lcom/facebook/imagepipeline/c/k$c;

    invoke-direct {v0}, Lcom/facebook/imagepipeline/c/k$c;-><init>()V

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/k;->m:Lcom/facebook/imagepipeline/c/k$d;

    goto :goto_0

    .line 17
    :cond_0
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->d(Lcom/facebook/imagepipeline/c/k$b;)Lcom/facebook/imagepipeline/c/k$d;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/k;->m:Lcom/facebook/imagepipeline/c/k$d;

    .line 18
    :goto_0
    iget-object v0, p1, Lcom/facebook/imagepipeline/c/k$b;->n:Lp1/b/d/c/n;

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/k;->n:Lp1/b/d/c/n;

    .line 19
    iget-boolean v0, p1, Lcom/facebook/imagepipeline/c/k$b;->o:Z

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->o:Z

    .line 20
    iget-boolean v0, p1, Lcom/facebook/imagepipeline/c/k$b;->p:Z

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->p:Z

    .line 21
    iget v0, p1, Lcom/facebook/imagepipeline/c/k$b;->q:I

    iput v0, p0, Lcom/facebook/imagepipeline/c/k;->q:I

    .line 22
    iget-object v0, p1, Lcom/facebook/imagepipeline/c/k$b;->r:Lp1/b/d/c/n;

    iput-object v0, p0, Lcom/facebook/imagepipeline/c/k;->r:Lp1/b/d/c/n;

    .line 23
    iget-boolean v0, p1, Lcom/facebook/imagepipeline/c/k$b;->s:Z

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->s:Z

    .line 24
    iget-wide v0, p1, Lcom/facebook/imagepipeline/c/k$b;->t:J

    iput-wide v0, p0, Lcom/facebook/imagepipeline/c/k;->t:J

    .line 25
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->e(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->u:Z

    .line 26
    iget-boolean v0, p1, Lcom/facebook/imagepipeline/c/k$b;->v:Z

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->v:Z

    .line 27
    iget-boolean v0, p1, Lcom/facebook/imagepipeline/c/k$b;->w:Z

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->w:Z

    .line 28
    iget-boolean v0, p1, Lcom/facebook/imagepipeline/c/k$b;->x:Z

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->x:Z

    .line 29
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->f(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->y:Z

    .line 30
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->g(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->z:Z

    .line 31
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->h(Lcom/facebook/imagepipeline/c/k$b;)I

    move-result v0

    iput v0, p0, Lcom/facebook/imagepipeline/c/k;->A:I

    .line 32
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->i(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result v0

    iput-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->B:Z

    .line 33
    invoke-static {p1}, Lcom/facebook/imagepipeline/c/k$b;->j(Lcom/facebook/imagepipeline/c/k$b;)Z

    move-result p1

    iput-boolean p1, p0, Lcom/facebook/imagepipeline/c/k;->C:Z

    return-void
.end method

.method synthetic constructor <init>(Lcom/facebook/imagepipeline/c/k$b;Lcom/facebook/imagepipeline/c/k$a;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/imagepipeline/c/k;-><init>(Lcom/facebook/imagepipeline/c/k$b;)V

    return-void
.end method


# virtual methods
.method public A()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->p:Z

    return v0
.end method

.method public B()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->u:Z

    return v0
.end method

.method public C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->B:Z

    return v0
.end method

.method public a()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->C:Z

    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/c/k;->q:I

    return v0
.end method

.method public c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->i:Z

    return v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/c/k;->h:I

    return v0
.end method

.method public e()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/c/k;->g:I

    return v0
.end method

.method public f()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/c/k;->j:I

    return v0
.end method

.method public g()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/facebook/imagepipeline/c/k;->t:J

    return-wide v0
.end method

.method public h()Lcom/facebook/imagepipeline/c/k$d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/k;->m:Lcom/facebook/imagepipeline/c/k$d;

    return-object v0
.end method

.method public i()Lp1/b/d/c/n;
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
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/k;->r:Lp1/b/d/c/n;

    return-object v0
.end method

.method public j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/imagepipeline/c/k;->A:I

    return v0
.end method

.method public k()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->f:Z

    return v0
.end method

.method public l()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->e:Z

    return v0
.end method

.method public m()Lp1/b/d/g/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/k;->d:Lp1/b/d/g/b;

    return-object v0
.end method

.method public n()Lp1/b/d/g/b$a;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/k;->b:Lp1/b/d/g/b$a;

    return-object v0
.end method

.method public o()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->c:Z

    return v0
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->z:Z

    return v0
.end method

.method public q()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->w:Z

    return v0
.end method

.method public r()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->y:Z

    return v0
.end method

.method public s()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->x:Z

    return v0
.end method

.method public t()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->s:Z

    return v0
.end method

.method public u()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->o:Z

    return v0
.end method

.method public v()Lp1/b/d/c/n;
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
    iget-object v0, p0, Lcom/facebook/imagepipeline/c/k;->n:Lp1/b/d/c/n;

    return-object v0
.end method

.method public w()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->k:Z

    return v0
.end method

.method public x()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->l:Z

    return v0
.end method

.method public y()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->a:Z

    return v0
.end method

.method public z()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/imagepipeline/c/k;->v:Z

    return v0
.end method

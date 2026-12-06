.class public Lcom/facebook/drawee/backends/pipeline/i/i;
.super Ljava/lang/Object;
.source "ImagePerfState.java"


# instance fields
.field private A:Ljava/lang/String;

.field private B:Lcom/facebook/fresco/ui/common/c;

.field private C:Lcom/facebook/fresco/ui/common/b$a;

.field private a:Ljava/lang/String;

.field private b:Ljava/lang/String;

.field private c:Lcom/facebook/imagepipeline/request/ImageRequest;

.field private d:Ljava/lang/Object;

.field private e:Lcom/facebook/imagepipeline/image/f;

.field private f:Lcom/facebook/imagepipeline/request/ImageRequest;

.field private g:Lcom/facebook/imagepipeline/request/ImageRequest;

.field private h:[Lcom/facebook/imagepipeline/request/ImageRequest;

.field private i:J

.field private j:J

.field private k:J

.field private l:J

.field private m:J

.field private n:J

.field private o:J

.field private p:I

.field private q:Ljava/lang/String;

.field private r:Z

.field private s:I

.field private t:I

.field private u:Ljava/lang/Throwable;

.field private v:I

.field private w:I

.field private x:J

.field private y:J

.field private z:J


# direct methods
.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-wide/16 v0, -0x1

    .line 2
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->i:J

    .line 3
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->j:J

    .line 4
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->k:J

    .line 5
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->l:J

    .line 6
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->m:J

    .line 7
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->n:J

    .line 8
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->o:J

    const/4 v2, 0x1

    .line 9
    iput v2, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->p:I

    const/4 v2, -0x1

    .line 10
    iput v2, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->s:I

    .line 11
    iput v2, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->t:I

    .line 12
    iput v2, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->v:I

    .line 13
    iput v2, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->w:I

    .line 14
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->x:J

    .line 15
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->y:J

    .line 16
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->z:J

    return-void
.end method


# virtual methods
.method public A(Z)V
    .locals 0

    if-eqz p1, :cond_0

    const/4 p1, 0x1

    goto :goto_0

    :cond_0
    const/4 p1, 0x2

    .line 1
    :goto_0
    iput p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->w:I

    return-void
.end method

.method public B()Lcom/facebook/drawee/backends/pipeline/i/e;
    .locals 43

    move-object/from16 v0, p0

    .line 1
    new-instance v40, Lcom/facebook/drawee/backends/pipeline/i/e;

    move-object/from16 v1, v40

    iget-object v2, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->a:Ljava/lang/String;

    iget-object v3, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->b:Ljava/lang/String;

    iget-object v4, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->c:Lcom/facebook/imagepipeline/request/ImageRequest;

    iget-object v5, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->d:Ljava/lang/Object;

    iget-object v6, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->e:Lcom/facebook/imagepipeline/image/f;

    iget-object v7, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->f:Lcom/facebook/imagepipeline/request/ImageRequest;

    iget-object v8, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->g:Lcom/facebook/imagepipeline/request/ImageRequest;

    iget-object v9, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->h:[Lcom/facebook/imagepipeline/request/ImageRequest;

    iget-wide v10, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->i:J

    iget-wide v12, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->j:J

    iget-wide v14, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->k:J

    move-object/from16 v41, v1

    move-object/from16 v42, v2

    iget-wide v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->l:J

    move-wide/from16 v16, v1

    iget-wide v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->m:J

    move-wide/from16 v18, v1

    iget-wide v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->n:J

    move-wide/from16 v20, v1

    iget-wide v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->o:J

    move-wide/from16 v22, v1

    iget v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->p:I

    move/from16 v24, v1

    iget-object v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->q:Ljava/lang/String;

    move-object/from16 v25, v1

    iget-boolean v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->r:Z

    move/from16 v26, v1

    iget v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->s:I

    move/from16 v27, v1

    iget v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->t:I

    move/from16 v28, v1

    iget-object v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->u:Ljava/lang/Throwable;

    move-object/from16 v29, v1

    iget v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->w:I

    move/from16 v30, v1

    iget-wide v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->x:J

    move-wide/from16 v31, v1

    iget-wide v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->y:J

    move-wide/from16 v33, v1

    iget-object v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->A:Ljava/lang/String;

    move-object/from16 v35, v1

    iget-wide v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->z:J

    move-wide/from16 v36, v1

    iget-object v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->B:Lcom/facebook/fresco/ui/common/c;

    move-object/from16 v38, v1

    iget-object v1, v0, Lcom/facebook/drawee/backends/pipeline/i/i;->C:Lcom/facebook/fresco/ui/common/b$a;

    move-object/from16 v39, v1

    move-object/from16 v1, v41

    move-object/from16 v2, v42

    invoke-direct/range {v1 .. v39}, Lcom/facebook/drawee/backends/pipeline/i/e;-><init>(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/imagepipeline/request/ImageRequest;Ljava/lang/Object;Lcom/facebook/imagepipeline/image/f;Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/request/ImageRequest;[Lcom/facebook/imagepipeline/request/ImageRequest;JJJJJJJILjava/lang/String;ZIILjava/lang/Throwable;IJJLjava/lang/String;JLcom/facebook/fresco/ui/common/c;Lcom/facebook/fresco/ui/common/b$a;)V

    return-object v40
.end method

.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->v:I

    return v0
.end method

.method public b()V
    .locals 2

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->b:Ljava/lang/String;

    .line 2
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->c:Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 3
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->d:Ljava/lang/Object;

    .line 4
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->e:Lcom/facebook/imagepipeline/image/f;

    .line 5
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->f:Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 6
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->g:Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 7
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->h:[Lcom/facebook/imagepipeline/request/ImageRequest;

    const/4 v1, 0x1

    .line 8
    iput v1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->p:I

    .line 9
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->q:Ljava/lang/String;

    const/4 v1, 0x0

    .line 10
    iput-boolean v1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->r:Z

    const/4 v1, -0x1

    .line 11
    iput v1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->s:I

    .line 12
    iput v1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->t:I

    .line 13
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->u:Ljava/lang/Throwable;

    .line 14
    iput v1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->v:I

    .line 15
    iput v1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->w:I

    .line 16
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->A:Ljava/lang/String;

    .line 17
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->B:Lcom/facebook/fresco/ui/common/c;

    .line 18
    iput-object v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->C:Lcom/facebook/fresco/ui/common/b$a;

    .line 19
    invoke-virtual {p0}, Lcom/facebook/drawee/backends/pipeline/i/i;->c()V

    return-void
.end method

.method public c()V
    .locals 2

    const-wide/16 v0, -0x1

    .line 1
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->n:J

    .line 2
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->o:J

    .line 3
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->i:J

    .line 4
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->k:J

    .line 5
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->l:J

    .line 6
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->m:J

    .line 7
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->x:J

    .line 8
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->y:J

    .line 9
    iput-wide v0, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->z:J

    return-void
.end method

.method public d(Ljava/lang/Object;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->d:Ljava/lang/Object;

    return-void
.end method

.method public e(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->m:J

    return-void
.end method

.method public f(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->l:J

    return-void
.end method

.method public g(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->k:J

    return-void
.end method

.method public h(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->a:Ljava/lang/String;

    return-void
.end method

.method public i(Lcom/facebook/imagepipeline/request/ImageRequest;Lcom/facebook/imagepipeline/request/ImageRequest;[Lcom/facebook/imagepipeline/request/ImageRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->f:Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 2
    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->g:Lcom/facebook/imagepipeline/request/ImageRequest;

    .line 3
    iput-object p3, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->h:[Lcom/facebook/imagepipeline/request/ImageRequest;

    return-void
.end method

.method public j(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->j:J

    return-void
.end method

.method public k(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->i:J

    return-void
.end method

.method public l(Ljava/lang/Throwable;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->u:Ljava/lang/Throwable;

    return-void
.end method

.method public m(Lcom/facebook/fresco/ui/common/b$a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->C:Lcom/facebook/fresco/ui/common/b$a;

    return-void
.end method

.method public n(Lcom/facebook/imagepipeline/image/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->e:Lcom/facebook/imagepipeline/image/f;

    return-void
.end method

.method public o(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->v:I

    return-void
.end method

.method public p(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->p:I

    return-void
.end method

.method public q(Lcom/facebook/imagepipeline/request/ImageRequest;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->c:Lcom/facebook/imagepipeline/request/ImageRequest;

    return-void
.end method

.method public r(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->o:J

    return-void
.end method

.method public s(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->n:J

    return-void
.end method

.method public t(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->y:J

    return-void
.end method

.method public u(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->t:I

    return-void
.end method

.method public v(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->s:I

    return-void
.end method

.method public w(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->r:Z

    return-void
.end method

.method public x(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->b:Ljava/lang/String;

    return-void
.end method

.method public y(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->q:Ljava/lang/String;

    return-void
.end method

.method public z(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/facebook/drawee/backends/pipeline/i/i;->x:J

    return-void
.end method

.class public Lorg/webrtc/v1;
.super Ljava/lang/Object;
.source "TextureBufferImpl.java"

# interfaces
.implements Lorg/webrtc/VideoFrame$TextureBuffer;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/v1$b;
    }
.end annotation


# instance fields
.field private final a:I

.field private final b:I

.field private final c:I

.field private final d:I

.field private final e:Lorg/webrtc/VideoFrame$TextureBuffer$Type;

.field private final f:I

.field private final g:Landroid/graphics/Matrix;

.field private final h:Landroid/os/Handler;

.field private final i:Lorg/webrtc/e2;

.field private final j:Lorg/webrtc/o1;

.field private final k:Lorg/webrtc/v1$b;


# direct methods
.method private constructor <init>(IIIILorg/webrtc/VideoFrame$TextureBuffer$Type;ILandroid/graphics/Matrix;Landroid/os/Handler;Lorg/webrtc/e2;Lorg/webrtc/v1$b;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput p1, p0, Lorg/webrtc/v1;->a:I

    .line 4
    iput p2, p0, Lorg/webrtc/v1;->b:I

    .line 5
    iput p3, p0, Lorg/webrtc/v1;->c:I

    .line 6
    iput p4, p0, Lorg/webrtc/v1;->d:I

    .line 7
    iput-object p5, p0, Lorg/webrtc/v1;->e:Lorg/webrtc/VideoFrame$TextureBuffer$Type;

    .line 8
    iput p6, p0, Lorg/webrtc/v1;->f:I

    .line 9
    iput-object p7, p0, Lorg/webrtc/v1;->g:Landroid/graphics/Matrix;

    .line 10
    iput-object p8, p0, Lorg/webrtc/v1;->h:Landroid/os/Handler;

    .line 11
    iput-object p9, p0, Lorg/webrtc/v1;->i:Lorg/webrtc/e2;

    .line 12
    new-instance p1, Lorg/webrtc/o1;

    new-instance p2, Lorg/webrtc/s;

    invoke-direct {p2, p0, p10}, Lorg/webrtc/s;-><init>(Lorg/webrtc/v1;Lorg/webrtc/v1$b;)V

    invoke-direct {p1, p2}, Lorg/webrtc/o1;-><init>(Ljava/lang/Runnable;)V

    iput-object p1, p0, Lorg/webrtc/v1;->j:Lorg/webrtc/o1;

    .line 13
    iput-object p10, p0, Lorg/webrtc/v1;->k:Lorg/webrtc/v1$b;

    return-void
.end method

.method constructor <init>(IILorg/webrtc/VideoFrame$TextureBuffer$Type;ILandroid/graphics/Matrix;Landroid/os/Handler;Lorg/webrtc/e2;Lorg/webrtc/v1$b;)V
    .locals 11

    move-object v0, p0

    move v1, p1

    move v2, p2

    move v3, p1

    move v4, p2

    move-object v5, p3

    move v6, p4

    move-object/from16 v7, p5

    move-object/from16 v8, p6

    move-object/from16 v9, p7

    move-object/from16 v10, p8

    .line 1
    invoke-direct/range {v0 .. v10}, Lorg/webrtc/v1;-><init>(IIIILorg/webrtc/VideoFrame$TextureBuffer$Type;ILandroid/graphics/Matrix;Landroid/os/Handler;Lorg/webrtc/e2;Lorg/webrtc/v1$b;)V

    return-void
.end method

.method static synthetic n(Lorg/webrtc/v1;)Lorg/webrtc/v1$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/v1;->k:Lorg/webrtc/v1$b;

    return-object p0
.end method

.method private p(Landroid/graphics/Matrix;IIII)Lorg/webrtc/v1;
    .locals 13

    move-object v0, p0

    .line 1
    new-instance v8, Landroid/graphics/Matrix;

    iget-object v1, v0, Lorg/webrtc/v1;->g:Landroid/graphics/Matrix;

    invoke-direct {v8, v1}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    move-object v1, p1

    .line 2
    invoke-virtual {v8, p1}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 3
    invoke-virtual {p0}, Lorg/webrtc/v1;->l()V

    .line 4
    new-instance v12, Lorg/webrtc/v1;

    iget-object v6, v0, Lorg/webrtc/v1;->e:Lorg/webrtc/VideoFrame$TextureBuffer$Type;

    iget v7, v0, Lorg/webrtc/v1;->f:I

    iget-object v9, v0, Lorg/webrtc/v1;->h:Landroid/os/Handler;

    iget-object v10, v0, Lorg/webrtc/v1;->i:Lorg/webrtc/e2;

    new-instance v11, Lorg/webrtc/v1$a;

    invoke-direct {v11, p0}, Lorg/webrtc/v1$a;-><init>(Lorg/webrtc/v1;)V

    move-object v1, v12

    move v2, p2

    move/from16 v3, p3

    move/from16 v4, p4

    move/from16 v5, p5

    invoke-direct/range {v1 .. v11}, Lorg/webrtc/v1;-><init>(IIIILorg/webrtc/VideoFrame$TextureBuffer$Type;ILandroid/graphics/Matrix;Landroid/os/Handler;Lorg/webrtc/e2;Lorg/webrtc/v1$b;)V

    return-object v12
.end method


# virtual methods
.method public a()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/v1;->d:I

    return v0
.end method

.method public b()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/v1;->c:I

    return v0
.end method

.method public c()Lorg/webrtc/VideoFrame$a;
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/v1;->h:Landroid/os/Handler;

    new-instance v1, Lorg/webrtc/r;

    invoke-direct {v1, p0}, Lorg/webrtc/r;-><init>(Lorg/webrtc/v1;)V

    invoke-static {v0, v1}, Lorg/webrtc/w1;->e(Landroid/os/Handler;Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/VideoFrame$a;

    return-object v0
.end method

.method public d()I
    .locals 1

    .line 1
    iget v0, p0, Lorg/webrtc/v1;->f:I

    return v0
.end method

.method public f()Landroid/graphics/Matrix;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/v1;->g:Landroid/graphics/Matrix;

    return-object v0
.end method

.method public getType()Lorg/webrtc/VideoFrame$TextureBuffer$Type;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/v1;->e:Lorg/webrtc/VideoFrame$TextureBuffer$Type;

    return-object v0
.end method

.method public i(IIIIII)Lorg/webrtc/VideoFrame$Buffer;
    .locals 6

    .line 1
    new-instance v1, Landroid/graphics/Matrix;

    invoke-direct {v1}, Landroid/graphics/Matrix;-><init>()V

    .line 2
    iget v0, p0, Lorg/webrtc/v1;->d:I

    add-int/2addr p2, p4

    sub-int p2, v0, p2

    int-to-float p1, p1

    .line 3
    iget v2, p0, Lorg/webrtc/v1;->c:I

    int-to-float v2, v2

    div-float/2addr p1, v2

    int-to-float p2, p2

    int-to-float v0, v0

    div-float/2addr p2, v0

    invoke-virtual {v1, p1, p2}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    int-to-float p1, p3

    .line 4
    iget p2, p0, Lorg/webrtc/v1;->c:I

    int-to-float p2, p2

    div-float/2addr p1, p2

    int-to-float p2, p4

    iget v0, p0, Lorg/webrtc/v1;->d:I

    int-to-float v0, v0

    div-float/2addr p2, v0

    invoke-virtual {v1, p1, p2}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 5
    iget p1, p0, Lorg/webrtc/v1;->a:I

    mul-int p1, p1, p3

    int-to-float p1, p1

    iget p2, p0, Lorg/webrtc/v1;->c:I

    int-to-float p2, p2

    div-float/2addr p1, p2

    .line 6
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result v2

    iget p1, p0, Lorg/webrtc/v1;->b:I

    mul-int p1, p1, p4

    int-to-float p1, p1

    iget p2, p0, Lorg/webrtc/v1;->d:I

    int-to-float p2, p2

    div-float/2addr p1, p2

    .line 7
    invoke-static {p1}, Ljava/lang/Math;->round(F)I

    move-result v3

    move-object v0, p0

    move v4, p5

    move v5, p6

    .line 8
    invoke-direct/range {v0 .. v5}, Lorg/webrtc/v1;->p(Landroid/graphics/Matrix;IIII)Lorg/webrtc/v1;

    move-result-object p1

    return-object p1
.end method

.method public l()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/v1;->k:Lorg/webrtc/v1$b;

    invoke-interface {v0, p0}, Lorg/webrtc/v1$b;->b(Lorg/webrtc/v1;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/v1;->j:Lorg/webrtc/o1;

    invoke-virtual {v0}, Lorg/webrtc/o1;->b()V

    return-void
.end method

.method public o(Landroid/graphics/Matrix;II)Lorg/webrtc/v1;
    .locals 6

    move-object v0, p0

    move-object v1, p1

    move v2, p2

    move v3, p3

    move v4, p2

    move v5, p3

    .line 1
    invoke-direct/range {v0 .. v5}, Lorg/webrtc/v1;->p(Landroid/graphics/Matrix;IIII)Lorg/webrtc/v1;

    move-result-object p1

    return-object p1
.end method

.method public synthetic q(Lorg/webrtc/v1$b;)V
    .locals 0

    .line 1
    invoke-interface {p1, p0}, Lorg/webrtc/v1$b;->a(Lorg/webrtc/v1;)V

    return-void
.end method

.method public synthetic r()Lorg/webrtc/VideoFrame$a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lorg/webrtc/v1;->i:Lorg/webrtc/e2;

    invoke-virtual {v0, p0}, Lorg/webrtc/e2;->a(Lorg/webrtc/VideoFrame$TextureBuffer;)Lorg/webrtc/VideoFrame$a;

    move-result-object v0

    return-object v0
.end method

.method public release()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/v1;->k:Lorg/webrtc/v1$b;

    invoke-interface {v0, p0}, Lorg/webrtc/v1$b;->c(Lorg/webrtc/v1;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/v1;->j:Lorg/webrtc/o1;

    invoke-virtual {v0}, Lorg/webrtc/o1;->a()V

    return-void
.end method

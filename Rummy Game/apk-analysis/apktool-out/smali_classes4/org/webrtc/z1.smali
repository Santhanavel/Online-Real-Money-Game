.class public Lorg/webrtc/z1;
.super Ljava/lang/Object;
.source "VideoFrameDrawer.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/z1$b;
    }
.end annotation


# static fields
.field static final g:[F


# instance fields
.field private final a:[F

.field private b:I

.field private c:I

.field private final d:Lorg/webrtc/z1$b;

.field private e:Lorg/webrtc/VideoFrame;

.field private final f:Landroid/graphics/Matrix;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    const/4 v0, 0x6

    new-array v0, v0, [F

    .line 1
    fill-array-data v0, :array_0

    sput-object v0, Lorg/webrtc/z1;->g:[F

    return-void

    nop

    :array_0
    .array-data 4
        0x0
        0x0
        0x3f800000    # 1.0f
        0x0
        0x0
        0x3f800000    # 1.0f
    .end array-data
.end method

.method public constructor <init>()V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x6

    new-array v0, v0, [F

    .line 2
    iput-object v0, p0, Lorg/webrtc/z1;->a:[F

    .line 3
    new-instance v0, Landroid/graphics/Point;

    invoke-direct {v0}, Landroid/graphics/Point;-><init>()V

    .line 4
    new-instance v0, Lorg/webrtc/z1$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lorg/webrtc/z1$b;-><init>(Lorg/webrtc/z1$a;)V

    iput-object v0, p0, Lorg/webrtc/z1;->d:Lorg/webrtc/z1$b;

    .line 5
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    return-void
.end method

.method private a(IILandroid/graphics/Matrix;)V
    .locals 7

    if-nez p3, :cond_0

    .line 1
    iput p1, p0, Lorg/webrtc/z1;->b:I

    .line 2
    iput p2, p0, Lorg/webrtc/z1;->c:I

    return-void

    .line 3
    :cond_0
    iget-object v0, p0, Lorg/webrtc/z1;->a:[F

    sget-object v1, Lorg/webrtc/z1;->g:[F

    invoke-virtual {p3, v0, v1}, Landroid/graphics/Matrix;->mapPoints([F[F)V

    const/4 p3, 0x0

    const/4 v0, 0x0

    :goto_0
    const/4 v1, 0x3

    const/4 v2, 0x1

    if-ge v0, v1, :cond_1

    .line 4
    iget-object v1, p0, Lorg/webrtc/z1;->a:[F

    mul-int/lit8 v3, v0, 0x2

    add-int/lit8 v4, v3, 0x0

    aget v5, v1, v4

    int-to-float v6, p1

    mul-float v5, v5, v6

    aput v5, v1, v4

    add-int/2addr v3, v2

    .line 5
    aget v2, v1, v3

    int-to-float v4, p2

    mul-float v2, v2, v4

    aput v2, v1, v3

    add-int/lit8 v0, v0, 0x1

    goto :goto_0

    .line 6
    :cond_1
    iget-object p1, p0, Lorg/webrtc/z1;->a:[F

    aget p2, p1, p3

    aget v0, p1, v2

    const/4 v3, 0x2

    aget v3, p1, v3

    aget p1, p1, v1

    invoke-static {p2, v0, v3, p1}, Lorg/webrtc/z1;->b(FFFF)I

    move-result p1

    iput p1, p0, Lorg/webrtc/z1;->b:I

    .line 7
    iget-object p1, p0, Lorg/webrtc/z1;->a:[F

    aget p2, p1, p3

    aget p3, p1, v2

    const/4 v0, 0x4

    aget v0, p1, v0

    const/4 v1, 0x5

    aget p1, p1, v1

    invoke-static {p2, p3, v0, p1}, Lorg/webrtc/z1;->b(FFFF)I

    move-result p1

    iput p1, p0, Lorg/webrtc/z1;->c:I

    return-void
.end method

.method private static b(FFFF)I
    .locals 2

    sub-float/2addr p2, p0

    float-to-double v0, p2

    sub-float/2addr p3, p1

    float-to-double p0, p3

    .line 1
    invoke-static {v0, v1, p0, p1}, Ljava/lang/Math;->hypot(DD)D

    move-result-wide p0

    invoke-static {p0, p1}, Ljava/lang/Math;->round(D)J

    move-result-wide p0

    long-to-int p1, p0

    return p1
.end method

.method public static d(Lorg/webrtc/RendererCommon$b;Lorg/webrtc/VideoFrame$TextureBuffer;Landroid/graphics/Matrix;IIIIII)V
    .locals 10

    .line 1
    new-instance v0, Landroid/graphics/Matrix;

    invoke-interface {p1}, Lorg/webrtc/VideoFrame$TextureBuffer;->f()Landroid/graphics/Matrix;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/graphics/Matrix;-><init>(Landroid/graphics/Matrix;)V

    move-object v1, p2

    .line 2
    invoke-virtual {v0, p2}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    .line 3
    invoke-static {v0}, Lorg/webrtc/RendererCommon;->b(Landroid/graphics/Matrix;)[F

    move-result-object v3

    .line 4
    sget-object v0, Lorg/webrtc/z1$a;->a:[I

    invoke-interface {p1}, Lorg/webrtc/VideoFrame$TextureBuffer;->getType()Lorg/webrtc/VideoFrame$TextureBuffer$Type;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    .line 5
    invoke-interface {p1}, Lorg/webrtc/VideoFrame$TextureBuffer;->d()I

    move-result v2

    move-object v1, p0

    move v4, p3

    move v5, p4

    move v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-interface/range {v1 .. v9}, Lorg/webrtc/RendererCommon$b;->a(I[FIIIIII)V

    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "Unknown texture type."

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 7
    :cond_1
    invoke-interface {p1}, Lorg/webrtc/VideoFrame$TextureBuffer;->d()I

    move-result v2

    move-object v1, p0

    move v4, p3

    move v5, p4

    move v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-interface/range {v1 .. v9}, Lorg/webrtc/RendererCommon$b;->b(I[FIIIIII)V

    :goto_0
    return-void
.end method


# virtual methods
.method public c(Lorg/webrtc/VideoFrame;Lorg/webrtc/RendererCommon$b;Landroid/graphics/Matrix;IIII)V
    .locals 11

    move-object v0, p0

    move-object v1, p1

    move-object v2, p3

    .line 1
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->c()I

    move-result v3

    .line 2
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->b()I

    move-result v4

    .line 3
    invoke-direct {p0, v3, v4, p3}, Lorg/webrtc/z1;->a(IILandroid/graphics/Matrix;)V

    .line 4
    iget v3, v0, Lorg/webrtc/z1;->b:I

    if-lez v3, :cond_5

    iget v3, v0, Lorg/webrtc/z1;->c:I

    if-gtz v3, :cond_0

    goto/16 :goto_1

    .line 5
    :cond_0
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v3

    instance-of v3, v3, Lorg/webrtc/VideoFrame$TextureBuffer;

    .line 6
    iget-object v4, v0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    invoke-virtual {v4}, Landroid/graphics/Matrix;->reset()V

    .line 7
    iget-object v4, v0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    const/high16 v5, 0x3f000000    # 0.5f

    invoke-virtual {v4, v5, v5}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    if-nez v3, :cond_1

    .line 8
    iget-object v4, v0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    const/high16 v5, 0x3f800000    # 1.0f

    const/high16 v6, -0x40800000    # -1.0f

    invoke-virtual {v4, v5, v6}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 9
    :cond_1
    iget-object v4, v0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->d()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v4, v5}, Landroid/graphics/Matrix;->preRotate(F)Z

    .line 10
    iget-object v4, v0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    const/high16 v5, -0x41000000    # -0.5f

    invoke-virtual {v4, v5, v5}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    if-eqz v2, :cond_2

    .line 11
    iget-object v4, v0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    invoke-virtual {v4, p3}, Landroid/graphics/Matrix;->preConcat(Landroid/graphics/Matrix;)Z

    :cond_2
    if-eqz v3, :cond_3

    const/4 v2, 0x0

    .line 12
    iput-object v2, v0, Lorg/webrtc/z1;->e:Lorg/webrtc/VideoFrame;

    .line 13
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v1

    move-object v3, v1

    check-cast v3, Lorg/webrtc/VideoFrame$TextureBuffer;

    iget-object v4, v0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    iget v5, v0, Lorg/webrtc/z1;->b:I

    iget v6, v0, Lorg/webrtc/z1;->c:I

    move-object v2, p2

    move v7, p4

    move/from16 v8, p5

    move/from16 v9, p6

    move/from16 v10, p7

    invoke-static/range {v2 .. v10}, Lorg/webrtc/z1;->d(Lorg/webrtc/RendererCommon$b;Lorg/webrtc/VideoFrame$TextureBuffer;Landroid/graphics/Matrix;IIIIII)V

    goto :goto_0

    .line 14
    :cond_3
    iget-object v2, v0, Lorg/webrtc/z1;->e:Lorg/webrtc/VideoFrame;

    if-eq v1, v2, :cond_4

    .line 15
    iput-object v1, v0, Lorg/webrtc/z1;->e:Lorg/webrtc/VideoFrame;

    .line 16
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v1

    invoke-interface {v1}, Lorg/webrtc/VideoFrame$Buffer;->c()Lorg/webrtc/VideoFrame$a;

    move-result-object v1

    .line 17
    iget-object v2, v0, Lorg/webrtc/z1;->d:Lorg/webrtc/z1$b;

    invoke-virtual {v2, v1}, Lorg/webrtc/z1$b;->c(Lorg/webrtc/VideoFrame$a;)[I

    .line 18
    invoke-interface {v1}, Lorg/webrtc/VideoFrame$Buffer;->release()V

    .line 19
    :cond_4
    iget-object v1, v0, Lorg/webrtc/z1;->d:Lorg/webrtc/z1$b;

    invoke-virtual {v1}, Lorg/webrtc/z1$b;->a()[I

    move-result-object v3

    iget-object v1, v0, Lorg/webrtc/z1;->f:Landroid/graphics/Matrix;

    .line 20
    invoke-static {v1}, Lorg/webrtc/RendererCommon;->b(Landroid/graphics/Matrix;)[F

    move-result-object v4

    iget v5, v0, Lorg/webrtc/z1;->b:I

    iget v6, v0, Lorg/webrtc/z1;->c:I

    move-object v2, p2

    move v7, p4

    move/from16 v8, p5

    move/from16 v9, p6

    move/from16 v10, p7

    .line 21
    invoke-interface/range {v2 .. v10}, Lorg/webrtc/RendererCommon$b;->c([I[FIIIIII)V

    :goto_0
    return-void

    .line 22
    :cond_5
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Illegal frame size: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v0, Lorg/webrtc/z1;->b:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "x"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v2, v0, Lorg/webrtc/z1;->c:I

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "VideoFrameDrawer"

    invoke-static {v2, v1}, Lorg/webrtc/Logging;->i(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public e(Lorg/webrtc/VideoFrame$Buffer;II)Lorg/webrtc/VideoFrame$Buffer;
    .locals 0

    .line 1
    invoke-interface {p1}, Lorg/webrtc/VideoFrame$Buffer;->l()V

    return-object p1
.end method

.method public f()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/z1;->d:Lorg/webrtc/z1$b;

    invoke-virtual {v0}, Lorg/webrtc/z1$b;->b()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lorg/webrtc/z1;->e:Lorg/webrtc/VideoFrame;

    return-void
.end method

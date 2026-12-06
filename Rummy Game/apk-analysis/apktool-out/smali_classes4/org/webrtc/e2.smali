.class public final Lorg/webrtc/e2;
.super Ljava/lang/Object;
.source "YuvConverter.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/e2$b;
    }
.end annotation


# instance fields
.field private final a:Lorg/webrtc/w1$g;

.field private final b:Lorg/webrtc/u0;

.field private final c:Lorg/webrtc/e2$b;

.field private final d:Lorg/webrtc/GlGenericDrawer;

.field private final e:Lorg/webrtc/z1;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/z1;

    invoke-direct {v0}, Lorg/webrtc/z1;-><init>()V

    invoke-direct {p0, v0}, Lorg/webrtc/e2;-><init>(Lorg/webrtc/z1;)V

    return-void
.end method

.method public constructor <init>(Lorg/webrtc/z1;)V
    .locals 3

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lorg/webrtc/w1$g;

    invoke-direct {v0}, Lorg/webrtc/w1$g;-><init>()V

    iput-object v0, p0, Lorg/webrtc/e2;->a:Lorg/webrtc/w1$g;

    .line 4
    new-instance v0, Lorg/webrtc/u0;

    const/16 v1, 0x1908

    invoke-direct {v0, v1}, Lorg/webrtc/u0;-><init>(I)V

    iput-object v0, p0, Lorg/webrtc/e2;->b:Lorg/webrtc/u0;

    .line 5
    new-instance v0, Lorg/webrtc/e2$b;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lorg/webrtc/e2$b;-><init>(Lorg/webrtc/e2$a;)V

    iput-object v0, p0, Lorg/webrtc/e2;->c:Lorg/webrtc/e2$b;

    .line 6
    new-instance v0, Lorg/webrtc/GlGenericDrawer;

    iget-object v1, p0, Lorg/webrtc/e2;->c:Lorg/webrtc/e2$b;

    const-string v2, "uniform vec2 xUnit;\nuniform vec4 coeffs;\n\nvoid main() {\n  gl_FragColor.r = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 1.5 * xUnit).rgb);\n  gl_FragColor.g = coeffs.a + dot(coeffs.rgb,\n      sample(tc - 0.5 * xUnit).rgb);\n  gl_FragColor.b = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 0.5 * xUnit).rgb);\n  gl_FragColor.a = coeffs.a + dot(coeffs.rgb,\n      sample(tc + 1.5 * xUnit).rgb);\n}\n"

    invoke-direct {v0, v2, v1}, Lorg/webrtc/GlGenericDrawer;-><init>(Ljava/lang/String;Lorg/webrtc/GlGenericDrawer$a;)V

    iput-object v0, p0, Lorg/webrtc/e2;->d:Lorg/webrtc/GlGenericDrawer;

    .line 7
    iput-object p1, p0, Lorg/webrtc/e2;->e:Lorg/webrtc/z1;

    .line 8
    iget-object p1, p0, Lorg/webrtc/e2;->a:Lorg/webrtc/w1$g;

    invoke-virtual {p1}, Lorg/webrtc/w1$g;->b()V

    return-void
.end method

.method private b(Lorg/webrtc/VideoFrame$TextureBuffer;)Lorg/webrtc/VideoFrame$a;
    .locals 18

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    .line 1
    iget-object v2, v0, Lorg/webrtc/e2;->e:Lorg/webrtc/z1;

    .line 2
    invoke-interface/range {p1 .. p1}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v3

    invoke-interface/range {p1 .. p1}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result v4

    .line 3
    invoke-virtual {v2, v1, v3, v4}, Lorg/webrtc/z1;->e(Lorg/webrtc/VideoFrame$Buffer;II)Lorg/webrtc/VideoFrame$Buffer;

    check-cast v1, Lorg/webrtc/VideoFrame$TextureBuffer;

    .line 4
    invoke-interface {v1}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v2

    .line 5
    invoke-interface {v1}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result v3

    add-int/lit8 v4, v2, 0x7

    .line 6
    div-int/lit8 v4, v4, 0x8

    mul-int/lit8 v14, v4, 0x8

    add-int/lit8 v4, v3, 0x1

    .line 7
    div-int/lit8 v4, v4, 0x2

    add-int v5, v3, v4

    mul-int v6, v14, v5

    .line 8
    invoke-static {v6}, Lorg/webrtc/JniCommon;->nativeAllocateByteBuffer(I)Ljava/nio/ByteBuffer;

    move-result-object v15

    .line 9
    div-int/lit8 v13, v14, 0x4

    .line 10
    new-instance v12, Landroid/graphics/Matrix;

    invoke-direct {v12}, Landroid/graphics/Matrix;-><init>()V

    const/high16 v6, 0x3f000000    # 0.5f

    .line 11
    invoke-virtual {v12, v6, v6}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    const/high16 v6, 0x3f800000    # 1.0f

    const/high16 v7, -0x40800000    # -1.0f

    .line 12
    invoke-virtual {v12, v6, v7}, Landroid/graphics/Matrix;->preScale(FF)Z

    const/high16 v6, -0x41000000    # -0.5f

    .line 13
    invoke-virtual {v12, v6, v6}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 14
    iget-object v6, v0, Lorg/webrtc/e2;->b:Lorg/webrtc/u0;

    invoke-virtual {v6, v13, v5}, Lorg/webrtc/u0;->f(II)V

    .line 15
    iget-object v5, v0, Lorg/webrtc/e2;->b:Lorg/webrtc/u0;

    invoke-virtual {v5}, Lorg/webrtc/u0;->a()I

    move-result v5

    const v11, 0x8d40

    invoke-static {v11, v5}, Landroid/opengl/GLES20;->glBindFramebuffer(II)V

    const-string v5, "glBindFramebuffer"

    .line 16
    invoke-static {v5}, Lorg/webrtc/GlUtil;->a(Ljava/lang/String;)V

    .line 17
    iget-object v5, v0, Lorg/webrtc/e2;->c:Lorg/webrtc/e2$b;

    invoke-virtual {v5}, Lorg/webrtc/e2$b;->e()V

    .line 18
    iget-object v5, v0, Lorg/webrtc/e2;->d:Lorg/webrtc/GlGenericDrawer;

    const/4 v10, 0x0

    const/16 v16, 0x0

    move-object v6, v1

    move-object v7, v12

    move v8, v2

    move v9, v3

    move/from16 v11, v16

    move-object/from16 v16, v12

    move v12, v13

    move/from16 v17, v13

    move v13, v3

    invoke-static/range {v5 .. v13}, Lorg/webrtc/z1;->d(Lorg/webrtc/RendererCommon$b;Lorg/webrtc/VideoFrame$TextureBuffer;Landroid/graphics/Matrix;IIIIII)V

    .line 19
    iget-object v5, v0, Lorg/webrtc/e2;->c:Lorg/webrtc/e2$b;

    invoke-virtual {v5}, Lorg/webrtc/e2$b;->c()V

    .line 20
    iget-object v5, v0, Lorg/webrtc/e2;->d:Lorg/webrtc/GlGenericDrawer;

    div-int/lit8 v17, v17, 0x2

    move-object/from16 v7, v16

    move v11, v3

    move/from16 v12, v17

    move v13, v4

    invoke-static/range {v5 .. v13}, Lorg/webrtc/z1;->d(Lorg/webrtc/RendererCommon$b;Lorg/webrtc/VideoFrame$TextureBuffer;Landroid/graphics/Matrix;IIIIII)V

    .line 21
    iget-object v5, v0, Lorg/webrtc/e2;->c:Lorg/webrtc/e2$b;

    invoke-virtual {v5}, Lorg/webrtc/e2$b;->d()V

    .line 22
    iget-object v5, v0, Lorg/webrtc/e2;->d:Lorg/webrtc/GlGenericDrawer;

    move/from16 v10, v17

    invoke-static/range {v5 .. v13}, Lorg/webrtc/z1;->d(Lorg/webrtc/RendererCommon$b;Lorg/webrtc/VideoFrame$TextureBuffer;Landroid/graphics/Matrix;IIIIII)V

    .line 23
    iget-object v5, v0, Lorg/webrtc/e2;->b:Lorg/webrtc/u0;

    invoke-virtual {v5}, Lorg/webrtc/u0;->d()I

    move-result v9

    iget-object v5, v0, Lorg/webrtc/e2;->b:Lorg/webrtc/u0;

    invoke-virtual {v5}, Lorg/webrtc/u0;->b()I

    move-result v10

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v11, 0x1908

    const/16 v12, 0x1401

    move-object v13, v15

    invoke-static/range {v7 .. v13}, Landroid/opengl/GLES20;->glReadPixels(IIIIIILjava/nio/Buffer;)V

    const-string v5, "YuvConverter.convert"

    .line 24
    invoke-static {v5}, Lorg/webrtc/GlUtil;->a(Ljava/lang/String;)V

    const/4 v5, 0x0

    const v6, 0x8d40

    .line 25
    invoke-static {v6, v5}, Landroid/opengl/GLES20;->glBindFramebuffer(II)V

    mul-int v6, v14, v3

    add-int/2addr v6, v5

    .line 26
    div-int/lit8 v7, v14, 0x2

    add-int v8, v6, v7

    .line 27
    invoke-virtual {v15, v5}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    .line 28
    invoke-virtual {v15, v6}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 29
    invoke-virtual {v15}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object v5

    .line 30
    invoke-virtual {v15, v6}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    add-int/lit8 v4, v4, -0x1

    mul-int v4, v4, v14

    add-int/2addr v4, v7

    add-int/2addr v6, v4

    .line 31
    invoke-virtual {v15, v6}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 32
    invoke-virtual {v15}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object v6

    .line 33
    invoke-virtual {v15, v8}, Ljava/nio/ByteBuffer;->position(I)Ljava/nio/Buffer;

    add-int/2addr v8, v4

    .line 34
    invoke-virtual {v15, v8}, Ljava/nio/ByteBuffer;->limit(I)Ljava/nio/Buffer;

    .line 35
    invoke-virtual {v15}, Ljava/nio/ByteBuffer;->slice()Ljava/nio/ByteBuffer;

    move-result-object v8

    .line 36
    invoke-interface {v1}, Lorg/webrtc/VideoFrame$Buffer;->release()V

    .line 37
    new-instance v10, Lorg/webrtc/t;

    invoke-direct {v10, v15}, Lorg/webrtc/t;-><init>(Ljava/nio/ByteBuffer;)V

    move-object v4, v5

    move v5, v14

    move v7, v14

    move v9, v14

    invoke-static/range {v2 .. v10}, Lorg/webrtc/JavaI420Buffer;->r(IILjava/nio/ByteBuffer;ILjava/nio/ByteBuffer;ILjava/nio/ByteBuffer;ILjava/lang/Runnable;)Lorg/webrtc/JavaI420Buffer;

    move-result-object v1

    return-object v1
.end method

.method static synthetic c(Ljava/nio/ByteBuffer;)V
    .locals 0

    .line 1
    invoke-static {p0}, Lorg/webrtc/JniCommon;->nativeFreeByteBuffer(Ljava/nio/ByteBuffer;)V

    return-void
.end method


# virtual methods
.method public a(Lorg/webrtc/VideoFrame$TextureBuffer;)Lorg/webrtc/VideoFrame$a;
    .locals 2

    .line 1
    :try_start_0
    invoke-direct {p0, p1}, Lorg/webrtc/e2;->b(Lorg/webrtc/VideoFrame$TextureBuffer;)Lorg/webrtc/VideoFrame$a;

    move-result-object p1
    :try_end_0
    .catch Landroid/opengl/GLException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    const-string v0, "YuvConverter"

    const-string v1, "Failed to convert TextureBuffer"

    .line 2
    invoke-static {v0, v1, p1}, Lorg/webrtc/Logging;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    const/4 p1, 0x0

    return-object p1
.end method

.method public d()V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/e2;->a:Lorg/webrtc/w1$g;

    invoke-virtual {v0}, Lorg/webrtc/w1$g;->a()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/e2;->d:Lorg/webrtc/GlGenericDrawer;

    invoke-virtual {v0}, Lorg/webrtc/GlGenericDrawer;->release()V

    .line 3
    iget-object v0, p0, Lorg/webrtc/e2;->b:Lorg/webrtc/u0;

    invoke-virtual {v0}, Lorg/webrtc/u0;->e()V

    .line 4
    iget-object v0, p0, Lorg/webrtc/e2;->e:Lorg/webrtc/z1;

    invoke-virtual {v0}, Lorg/webrtc/z1;->f()V

    .line 5
    iget-object v0, p0, Lorg/webrtc/e2;->a:Lorg/webrtc/w1$g;

    invoke-virtual {v0}, Lorg/webrtc/w1$g;->b()V

    return-void
.end method

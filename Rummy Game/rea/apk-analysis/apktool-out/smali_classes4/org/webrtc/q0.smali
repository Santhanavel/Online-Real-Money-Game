.class public Lorg/webrtc/q0;
.super Ljava/lang/Object;
.source "EglRenderer.java"

# interfaces
.implements Lorg/webrtc/VideoSink;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/q0$g;,
        Lorg/webrtc/q0$c;,
        Lorg/webrtc/q0$f;,
        Lorg/webrtc/q0$d;,
        Lorg/webrtc/q0$e;
    }
.end annotation


# instance fields
.field private final A:Lorg/webrtc/u0;

.field private final B:Ljava/lang/Runnable;

.field private final C:Lorg/webrtc/q0$c;

.field protected final a:Ljava/lang/String;

.field private final b:Ljava/lang/Object;

.field private c:Landroid/os/Handler;

.field private final d:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lorg/webrtc/q0$f;",
            ">;"
        }
    .end annotation
.end field

.field private volatile e:Lorg/webrtc/q0$d;

.field private final f:Ljava/lang/Object;

.field private g:J

.field private h:J

.field private i:Lorg/webrtc/m0;

.field private final j:Lorg/webrtc/z1;

.field private k:Lorg/webrtc/RendererCommon$b;

.field private l:Z

.field private final m:Landroid/graphics/Matrix;

.field private final n:Ljava/lang/Object;

.field private o:Lorg/webrtc/VideoFrame;

.field private final p:Ljava/lang/Object;

.field private q:F

.field private r:Z

.field private s:Z

.field private final t:Ljava/lang/Object;

.field private u:I

.field private v:I

.field private w:I

.field private x:J

.field private y:J

.field private z:J


# direct methods
.method public constructor <init>(Ljava/lang/String;)V
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/z1;

    invoke-direct {v0}, Lorg/webrtc/z1;-><init>()V

    invoke-direct {p0, p1, v0}, Lorg/webrtc/q0;-><init>(Ljava/lang/String;Lorg/webrtc/z1;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Lorg/webrtc/z1;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/webrtc/q0;->b:Ljava/lang/Object;

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lorg/webrtc/q0;->d:Ljava/util/ArrayList;

    .line 5
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/webrtc/q0;->f:Ljava/lang/Object;

    .line 6
    new-instance v0, Landroid/graphics/Matrix;

    invoke-direct {v0}, Landroid/graphics/Matrix;-><init>()V

    iput-object v0, p0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    .line 7
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/webrtc/q0;->n:Ljava/lang/Object;

    .line 8
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/webrtc/q0;->p:Ljava/lang/Object;

    .line 9
    new-instance v0, Ljava/lang/Object;

    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    iput-object v0, p0, Lorg/webrtc/q0;->t:Ljava/lang/Object;

    .line 10
    new-instance v0, Lorg/webrtc/u0;

    const/16 v1, 0x1908

    invoke-direct {v0, v1}, Lorg/webrtc/u0;-><init>(I)V

    iput-object v0, p0, Lorg/webrtc/q0;->A:Lorg/webrtc/u0;

    .line 11
    new-instance v0, Lorg/webrtc/q0$a;

    invoke-direct {v0, p0}, Lorg/webrtc/q0$a;-><init>(Lorg/webrtc/q0;)V

    iput-object v0, p0, Lorg/webrtc/q0;->B:Ljava/lang/Runnable;

    .line 12
    new-instance v0, Lorg/webrtc/q0$c;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lorg/webrtc/q0$c;-><init>(Lorg/webrtc/q0;Lorg/webrtc/q0$a;)V

    iput-object v0, p0, Lorg/webrtc/q0;->C:Lorg/webrtc/q0$c;

    .line 13
    iput-object p1, p0, Lorg/webrtc/q0;->a:Ljava/lang/String;

    .line 14
    iput-object p2, p0, Lorg/webrtc/q0;->j:Lorg/webrtc/z1;

    return-void
.end method

.method static synthetic b(Lorg/webrtc/q0;)Lorg/webrtc/m0;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    return-object p0
.end method

.method static synthetic c(Lorg/webrtc/q0;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/q0;->t()V

    return-void
.end method

.method static synthetic d(Lorg/webrtc/q0;)Ljava/lang/Object;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/q0;->b:Ljava/lang/Object;

    return-object p0
.end method

.method static synthetic e(Lorg/webrtc/q0;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic f(Lorg/webrtc/q0;Landroid/os/Handler;)Landroid/os/Handler;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    return-object p1
.end method

.method static synthetic g(Lorg/webrtc/q0;)Ljava/lang/Runnable;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/q0;->B:Ljava/lang/Runnable;

    return-object p0
.end method

.method private h(JI)Ljava/lang/String;
    .locals 4

    if-gtz p3, :cond_0

    const-string p1, "NA"

    goto :goto_0

    .line 1
    :cond_0
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    sget-object v1, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    int-to-long v2, p3

    div-long/2addr p1, v2

    invoke-virtual {v1, p1, p2}, Ljava/util/concurrent/TimeUnit;->toMicros(J)J

    move-result-wide p1

    invoke-virtual {v0, p1, p2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string p1, " us"

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    return-object p1
.end method

.method private j(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0;->C:Lorg/webrtc/q0$c;

    invoke-virtual {v0, p1}, Lorg/webrtc/q0$c;->a(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Lorg/webrtc/q0;->C:Lorg/webrtc/q0$c;

    invoke-direct {p0, p1}, Lorg/webrtc/q0;->v(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static synthetic q(Lorg/webrtc/q0;)V
    .locals 0

    invoke-direct {p0}, Lorg/webrtc/q0;->y()V

    return-void
.end method

.method private r(Ljava/lang/String;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lorg/webrtc/q0;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "EglRenderer"

    invoke-static {v0, p1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private s(Ljava/lang/String;Ljava/lang/Throwable;)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lorg/webrtc/q0;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "EglRenderer"

    invoke-static {v0, p1, p2}, Lorg/webrtc/Logging;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private t()V
    .locals 11

    .line 1
    new-instance v0, Ljava/text/DecimalFormat;

    const-string v1, "#.0"

    invoke-direct {v0, v1}, Ljava/text/DecimalFormat;-><init>(Ljava/lang/String;)V

    .line 2
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    .line 3
    iget-object v3, p0, Lorg/webrtc/q0;->t:Ljava/lang/Object;

    monitor-enter v3

    .line 4
    :try_start_0
    iget-wide v4, p0, Lorg/webrtc/q0;->x:J

    sub-long v4, v1, v4

    const-wide/16 v6, 0x0

    cmp-long v8, v4, v6

    if-lez v8, :cond_1

    .line 5
    iget-wide v6, p0, Lorg/webrtc/q0;->h:J

    const-wide v8, 0x7fffffffffffffffL

    cmp-long v10, v6, v8

    if-nez v10, :cond_0

    iget v6, p0, Lorg/webrtc/q0;->u:I

    if-nez v6, :cond_0

    goto/16 :goto_0

    .line 6
    :cond_0
    iget v6, p0, Lorg/webrtc/q0;->w:I

    int-to-long v6, v6

    sget-object v8, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v9, 0x1

    invoke-virtual {v8, v9, v10}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v8

    mul-long v6, v6, v8

    long-to-float v6, v6

    long-to-float v7, v4

    div-float/2addr v6, v7

    .line 7
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Duration: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    sget-object v8, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-virtual {v8, v4, v5}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v4

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v4, " ms. Frames received: "

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v4, p0, Lorg/webrtc/q0;->u:I

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ". Dropped: "

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v4, p0, Lorg/webrtc/q0;->v:I

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ". Rendered: "

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v4, p0, Lorg/webrtc/q0;->w:I

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ". Render fps: "

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    float-to-double v4, v6

    .line 8
    invoke-virtual {v0, v4, v5}, Ljava/text/DecimalFormat;->format(D)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ". Average render time: "

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, p0, Lorg/webrtc/q0;->y:J

    iget v0, p0, Lorg/webrtc/q0;->w:I

    .line 9
    invoke-direct {p0, v4, v5, v0}, Lorg/webrtc/q0;->h(JI)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ". Average swapBuffer time: "

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v4, p0, Lorg/webrtc/q0;->z:J

    iget v0, p0, Lorg/webrtc/q0;->w:I

    .line 10
    invoke-direct {p0, v4, v5, v0}, Lorg/webrtc/q0;->h(JI)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, "."

    invoke-virtual {v7, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    .line 11
    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 12
    invoke-direct {p0, v1, v2}, Lorg/webrtc/q0;->z(J)V

    .line 13
    monitor-exit v3

    return-void

    .line 14
    :cond_1
    :goto_0
    monitor-exit v3

    return-void

    :catchall_0
    move-exception v0

    .line 15
    monitor-exit v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v0
.end method

.method private u(Lorg/webrtc/VideoFrame;Z)V
    .locals 15

    move-object v0, p0

    .line 1
    iget-object v1, v0, Lorg/webrtc/q0;->d:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v1

    if-eqz v1, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v1, v0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    invoke-virtual {v1}, Landroid/graphics/Matrix;->reset()V

    .line 3
    iget-object v1, v0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    const/high16 v2, 0x3f000000    # 0.5f

    invoke-virtual {v1, v2, v2}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 4
    iget-object v1, v0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    iget-boolean v2, v0, Lorg/webrtc/q0;->r:Z

    const/high16 v3, -0x40800000    # -1.0f

    const/high16 v4, 0x3f800000    # 1.0f

    if-eqz v2, :cond_1

    const/high16 v2, -0x40800000    # -1.0f

    goto :goto_0

    :cond_1
    const/high16 v2, 0x3f800000    # 1.0f

    :goto_0
    iget-boolean v5, v0, Lorg/webrtc/q0;->s:Z

    if-eqz v5, :cond_2

    const/high16 v5, -0x40800000    # -1.0f

    goto :goto_1

    :cond_2
    const/high16 v5, 0x3f800000    # 1.0f

    :goto_1
    invoke-virtual {v1, v2, v5}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 5
    iget-object v1, v0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    invoke-virtual {v1, v4, v3}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 6
    iget-object v1, v0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    const/high16 v2, -0x41000000    # -0.5f

    invoke-virtual {v1, v2, v2}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 7
    iget-object v1, v0, Lorg/webrtc/q0;->d:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 8
    :goto_2
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_6

    .line 9
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/webrtc/q0$f;

    if-nez p2, :cond_3

    .line 10
    iget-boolean v3, v2, Lorg/webrtc/q0$f;->d:Z

    if-eqz v3, :cond_3

    goto :goto_2

    .line 11
    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->remove()V

    .line 12
    iget v3, v2, Lorg/webrtc/q0$f;->b:F

    invoke-virtual/range {p1 .. p1}, Lorg/webrtc/VideoFrame;->c()I

    move-result v4

    int-to-float v4, v4

    mul-float v3, v3, v4

    float-to-int v3, v3

    .line 13
    iget v4, v2, Lorg/webrtc/q0$f;->b:F

    invoke-virtual/range {p1 .. p1}, Lorg/webrtc/VideoFrame;->b()I

    move-result v5

    int-to-float v5, v5

    mul-float v4, v4, v5

    float-to-int v12, v4

    if-eqz v3, :cond_5

    if-nez v12, :cond_4

    goto :goto_3

    .line 14
    :cond_4
    iget-object v4, v0, Lorg/webrtc/q0;->A:Lorg/webrtc/u0;

    invoke-virtual {v4, v3, v12}, Lorg/webrtc/u0;->f(II)V

    .line 15
    iget-object v4, v0, Lorg/webrtc/q0;->A:Lorg/webrtc/u0;

    invoke-virtual {v4}, Lorg/webrtc/u0;->a()I

    move-result v4

    const v13, 0x8d40

    invoke-static {v13, v4}, Landroid/opengl/GLES20;->glBindFramebuffer(II)V

    const v4, 0x8ce0

    const/16 v5, 0xde1

    .line 16
    iget-object v6, v0, Lorg/webrtc/q0;->A:Lorg/webrtc/u0;

    .line 17
    invoke-virtual {v6}, Lorg/webrtc/u0;->c()I

    move-result v6

    const/4 v14, 0x0

    .line 18
    invoke-static {v13, v4, v5, v6, v14}, Landroid/opengl/GLES20;->glFramebufferTexture2D(IIIII)V

    const/4 v4, 0x0

    .line 19
    invoke-static {v4, v4, v4, v4}, Landroid/opengl/GLES20;->glClearColor(FFFF)V

    const/16 v4, 0x4000

    .line 20
    invoke-static {v4}, Landroid/opengl/GLES20;->glClear(I)V

    .line 21
    iget-object v4, v0, Lorg/webrtc/q0;->j:Lorg/webrtc/z1;

    iget-object v6, v2, Lorg/webrtc/q0$f;->c:Lorg/webrtc/RendererCommon$b;

    iget-object v7, v0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    const/4 v8, 0x0

    const/4 v9, 0x0

    move-object/from16 v5, p1

    move v10, v3

    move v11, v12

    invoke-virtual/range {v4 .. v11}, Lorg/webrtc/z1;->c(Lorg/webrtc/VideoFrame;Lorg/webrtc/RendererCommon$b;Landroid/graphics/Matrix;IIII)V

    mul-int v4, v3, v12

    mul-int/lit8 v4, v4, 0x4

    .line 22
    invoke-static {v4}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    move-result-object v11

    .line 23
    invoke-static {v14, v14, v3, v12}, Landroid/opengl/GLES20;->glViewport(IIII)V

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/16 v8, 0x1908

    const/16 v9, 0x1401

    move v6, v3

    move v7, v12

    move-object v10, v11

    .line 24
    invoke-static/range {v4 .. v10}, Landroid/opengl/GLES20;->glReadPixels(IIIIIILjava/nio/Buffer;)V

    .line 25
    invoke-static {v13, v14}, Landroid/opengl/GLES20;->glBindFramebuffer(II)V

    const-string v4, "EglRenderer.notifyCallbacks"

    .line 26
    invoke-static {v4}, Lorg/webrtc/GlUtil;->a(Ljava/lang/String;)V

    .line 27
    sget-object v4, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v3, v12, v4}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v3

    .line 28
    invoke-virtual {v3, v11}, Landroid/graphics/Bitmap;->copyPixelsFromBuffer(Ljava/nio/Buffer;)V

    .line 29
    iget-object v2, v2, Lorg/webrtc/q0$f;->a:Lorg/webrtc/q0$e;

    invoke-interface {v2, v3}, Lorg/webrtc/q0$e;->a(Landroid/graphics/Bitmap;)V

    goto/16 :goto_2

    .line 30
    :cond_5
    :goto_3
    iget-object v2, v2, Lorg/webrtc/q0$f;->a:Lorg/webrtc/q0$e;

    const/4 v3, 0x0

    invoke-interface {v2, v3}, Lorg/webrtc/q0$e;->a(Landroid/graphics/Bitmap;)V

    goto/16 :goto_2

    :cond_6
    return-void
.end method

.method private v(Ljava/lang/Runnable;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0;->b:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    if-eqz v1, :cond_0

    .line 3
    iget-object v1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    invoke-virtual {v1, p1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 4
    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method private y()V
    .locals 14

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0;->n:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    if-nez v1, :cond_0

    .line 3
    monitor-exit v0

    return-void

    .line 4
    :cond_0
    iget-object v1, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    const/4 v2, 0x0

    .line 5
    iput-object v2, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    .line 6
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 7
    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    if-eqz v0, :cond_c

    invoke-interface {v0}, Lorg/webrtc/m0;->k()Z

    move-result v0

    if-nez v0, :cond_1

    goto/16 :goto_b

    .line 8
    :cond_1
    iget-object v0, p0, Lorg/webrtc/q0;->f:Ljava/lang/Object;

    monitor-enter v0

    .line 9
    :try_start_1
    iget-wide v2, p0, Lorg/webrtc/q0;->h:J

    const-wide v4, 0x7fffffffffffffffL

    const/4 v6, 0x0

    const/4 v10, 0x1

    cmp-long v7, v2, v4

    if-nez v7, :cond_2

    :goto_0
    const/4 v11, 0x0

    goto :goto_2

    .line 10
    :cond_2
    iget-wide v2, p0, Lorg/webrtc/q0;->h:J

    const-wide/16 v4, 0x0

    cmp-long v7, v2, v4

    if-gtz v7, :cond_3

    :goto_1
    const/4 v11, 0x1

    goto :goto_2

    .line 11
    :cond_3
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    .line 12
    iget-wide v4, p0, Lorg/webrtc/q0;->g:J

    cmp-long v7, v2, v4

    if-gez v7, :cond_4

    const-string v2, "Skipping frame rendering - fps reduction is active."

    .line 13
    invoke-direct {p0, v2}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    goto :goto_0

    .line 14
    :cond_4
    iget-wide v4, p0, Lorg/webrtc/q0;->g:J

    iget-wide v6, p0, Lorg/webrtc/q0;->h:J

    add-long/2addr v4, v6

    iput-wide v4, p0, Lorg/webrtc/q0;->g:J

    .line 15
    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->max(JJ)J

    move-result-wide v2

    iput-wide v2, p0, Lorg/webrtc/q0;->g:J

    goto :goto_1

    .line 16
    :goto_2
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    .line 17
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v12

    .line 18
    invoke-virtual {v1}, Lorg/webrtc/VideoFrame;->c()I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {v1}, Lorg/webrtc/VideoFrame;->b()I

    move-result v2

    int-to-float v2, v2

    div-float/2addr v0, v2

    .line 19
    iget-object v2, p0, Lorg/webrtc/q0;->p:Ljava/lang/Object;

    monitor-enter v2

    .line 20
    :try_start_2
    iget v3, p0, Lorg/webrtc/q0;->q:F

    const/4 v4, 0x0

    cmpl-float v3, v3, v4

    if-eqz v3, :cond_5

    iget v3, p0, Lorg/webrtc/q0;->q:F

    goto :goto_3

    :cond_5
    move v3, v0

    .line 21
    :goto_3
    monitor-exit v2
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    const/high16 v2, 0x3f800000    # 1.0f

    cmpl-float v5, v0, v3

    if-lez v5, :cond_6

    div-float/2addr v3, v0

    const/high16 v0, 0x3f800000    # 1.0f

    goto :goto_4

    :cond_6
    div-float/2addr v0, v3

    const/high16 v3, 0x3f800000    # 1.0f

    .line 22
    :goto_4
    iget-object v5, p0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    invoke-virtual {v5}, Landroid/graphics/Matrix;->reset()V

    .line 23
    iget-object v5, p0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    const/high16 v6, 0x3f000000    # 0.5f

    invoke-virtual {v5, v6, v6}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    .line 24
    iget-object v5, p0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    iget-boolean v6, p0, Lorg/webrtc/q0;->r:Z

    const/high16 v7, -0x40800000    # -1.0f

    if-eqz v6, :cond_7

    const/high16 v6, -0x40800000    # -1.0f

    goto :goto_5

    :cond_7
    const/high16 v6, 0x3f800000    # 1.0f

    :goto_5
    iget-boolean v8, p0, Lorg/webrtc/q0;->s:Z

    if-eqz v8, :cond_8

    const/high16 v2, -0x40800000    # -1.0f

    :cond_8
    invoke-virtual {v5, v6, v2}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 25
    iget-object v2, p0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    invoke-virtual {v2, v3, v0}, Landroid/graphics/Matrix;->preScale(FF)Z

    .line 26
    iget-object v0, p0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    const/high16 v2, -0x41000000    # -0.5f

    invoke-virtual {v0, v2, v2}, Landroid/graphics/Matrix;->preTranslate(FF)Z

    if-eqz v11, :cond_a

    .line 27
    :try_start_3
    invoke-static {v4, v4, v4, v4}, Landroid/opengl/GLES20;->glClearColor(FFFF)V

    const/16 v0, 0x4000

    .line 28
    invoke-static {v0}, Landroid/opengl/GLES20;->glClear(I)V

    .line 29
    iget-object v2, p0, Lorg/webrtc/q0;->j:Lorg/webrtc/z1;

    iget-object v4, p0, Lorg/webrtc/q0;->k:Lorg/webrtc/RendererCommon$b;

    iget-object v5, p0, Lorg/webrtc/q0;->m:Landroid/graphics/Matrix;

    const/4 v6, 0x0

    const/4 v7, 0x0

    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    .line 30
    invoke-interface {v0}, Lorg/webrtc/m0;->a()I

    move-result v8

    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    invoke-interface {v0}, Lorg/webrtc/m0;->h()I

    move-result v9

    move-object v3, v1

    .line 31
    invoke-virtual/range {v2 .. v9}, Lorg/webrtc/z1;->c(Lorg/webrtc/VideoFrame;Lorg/webrtc/RendererCommon$b;Landroid/graphics/Matrix;IIII)V

    .line 32
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    .line 33
    iget-boolean v0, p0, Lorg/webrtc/q0;->l:Z

    if-eqz v0, :cond_9

    .line 34
    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    invoke-virtual {v1}, Lorg/webrtc/VideoFrame;->e()J

    move-result-wide v4

    invoke-interface {v0, v4, v5}, Lorg/webrtc/m0;->i(J)V

    goto :goto_6

    .line 35
    :cond_9
    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    invoke-interface {v0}, Lorg/webrtc/m0;->d()V

    .line 36
    :goto_6
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v4

    .line 37
    iget-object v0, p0, Lorg/webrtc/q0;->t:Ljava/lang/Object;

    monitor-enter v0
    :try_end_3
    .catch Lorg/webrtc/GlUtil$GlOutOfMemoryException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 38
    :try_start_4
    iget v6, p0, Lorg/webrtc/q0;->w:I

    add-int/2addr v6, v10

    iput v6, p0, Lorg/webrtc/q0;->w:I

    .line 39
    iget-wide v6, p0, Lorg/webrtc/q0;->y:J

    sub-long v8, v4, v12

    add-long/2addr v6, v8

    iput-wide v6, p0, Lorg/webrtc/q0;->y:J

    .line 40
    iget-wide v6, p0, Lorg/webrtc/q0;->z:J

    sub-long/2addr v4, v2

    add-long/2addr v6, v4

    iput-wide v6, p0, Lorg/webrtc/q0;->z:J

    .line 41
    monitor-exit v0

    goto :goto_7

    :catchall_0
    move-exception v2

    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :try_start_5
    throw v2

    .line 42
    :cond_a
    :goto_7
    invoke-direct {p0, v1, v11}, Lorg/webrtc/q0;->u(Lorg/webrtc/VideoFrame;Z)V
    :try_end_5
    .catch Lorg/webrtc/GlUtil$GlOutOfMemoryException; {:try_start_5 .. :try_end_5} :catch_0
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    .line 43
    :goto_8
    invoke-virtual {v1}, Lorg/webrtc/VideoFrame;->f()V

    goto :goto_9

    :catchall_1
    move-exception v0

    goto :goto_a

    :catch_0
    move-exception v0

    :try_start_6
    const-string v2, "Error while drawing frame"

    .line 44
    invoke-direct {p0, v2, v0}, Lorg/webrtc/q0;->s(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 45
    iget-object v0, p0, Lorg/webrtc/q0;->e:Lorg/webrtc/q0$d;

    if-eqz v0, :cond_b

    .line 46
    invoke-interface {v0}, Lorg/webrtc/q0$d;->a()V

    .line 47
    :cond_b
    iget-object v0, p0, Lorg/webrtc/q0;->k:Lorg/webrtc/RendererCommon$b;

    invoke-interface {v0}, Lorg/webrtc/RendererCommon$b;->release()V

    .line 48
    iget-object v0, p0, Lorg/webrtc/q0;->j:Lorg/webrtc/z1;

    invoke-virtual {v0}, Lorg/webrtc/z1;->f()V

    .line 49
    iget-object v0, p0, Lorg/webrtc/q0;->A:Lorg/webrtc/u0;

    invoke-virtual {v0}, Lorg/webrtc/u0;->e()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_1

    goto :goto_8

    :goto_9
    return-void

    .line 50
    :goto_a
    invoke-virtual {v1}, Lorg/webrtc/VideoFrame;->f()V

    .line 51
    throw v0

    :catchall_2
    move-exception v0

    .line 52
    :try_start_7
    monitor-exit v2
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_2

    throw v0

    :catchall_3
    move-exception v1

    .line 53
    :try_start_8
    monitor-exit v0
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_3

    throw v1

    :cond_c
    :goto_b
    const-string v0, "Dropping frame - No surface"

    .line 54
    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 55
    invoke-virtual {v1}, Lorg/webrtc/VideoFrame;->f()V

    return-void

    :catchall_4
    move-exception v1

    .line 56
    :try_start_9
    monitor-exit v0
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_4

    throw v1
.end method

.method private z(J)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0;->t:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iput-wide p1, p0, Lorg/webrtc/q0;->x:J

    const/4 p1, 0x0

    .line 3
    iput p1, p0, Lorg/webrtc/q0;->u:I

    .line 4
    iput p1, p0, Lorg/webrtc/q0;->v:I

    .line 5
    iput p1, p0, Lorg/webrtc/q0;->w:I

    const-wide/16 p1, 0x0

    .line 6
    iput-wide p1, p0, Lorg/webrtc/q0;->y:J

    .line 7
    iput-wide p1, p0, Lorg/webrtc/q0;->z:J

    .line 8
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method


# virtual methods
.method public A(F)V
    .locals 6

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "setFpsReduction: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/q0;->f:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-wide v1, p0, Lorg/webrtc/q0;->h:J

    const/4 v3, 0x0

    cmpg-float v3, p1, v3

    if-gtz v3, :cond_0

    const-wide v3, 0x7fffffffffffffffL

    .line 4
    iput-wide v3, p0, Lorg/webrtc/q0;->h:J

    goto :goto_0

    .line 5
    :cond_0
    sget-object v3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v4, 0x1

    invoke-virtual {v3, v4, v5}, Ljava/util/concurrent/TimeUnit;->toNanos(J)J

    move-result-wide v3

    long-to-float v3, v3

    div-float/2addr v3, p1

    float-to-long v3, v3

    iput-wide v3, p0, Lorg/webrtc/q0;->h:J

    .line 6
    :goto_0
    iget-wide v3, p0, Lorg/webrtc/q0;->h:J

    cmp-long p1, v3, v1

    if-eqz p1, :cond_1

    .line 7
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v1

    iput-wide v1, p0, Lorg/webrtc/q0;->g:J

    .line 8
    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public B(F)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "setLayoutAspectRatio: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(F)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/q0;->p:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    iput p1, p0, Lorg/webrtc/q0;->q:F

    .line 4
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public C(Z)V
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "setMirrorHorizontally: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/q0;->p:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    iput-boolean p1, p0, Lorg/webrtc/q0;->r:Z

    .line 4
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public a(Lorg/webrtc/VideoFrame;)V
    .locals 5

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0;->t:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget v1, p0, Lorg/webrtc/q0;->u:I

    const/4 v2, 0x1

    add-int/2addr v1, v2

    iput v1, p0, Lorg/webrtc/q0;->u:I

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_3

    .line 4
    iget-object v1, p0, Lorg/webrtc/q0;->b:Ljava/lang/Object;

    monitor-enter v1

    .line 5
    :try_start_1
    iget-object v0, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    if-nez v0, :cond_0

    const-string p1, "Dropping frame - Not initialized or already released."

    .line 6
    invoke-direct {p0, p1}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 7
    monitor-exit v1

    return-void

    .line 8
    :cond_0
    iget-object v0, p0, Lorg/webrtc/q0;->n:Ljava/lang/Object;

    monitor-enter v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_2

    .line 9
    :try_start_2
    iget-object v3, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    if-eqz v3, :cond_1

    const/4 v3, 0x1

    goto :goto_0

    :cond_1
    const/4 v3, 0x0

    :goto_0
    if-eqz v3, :cond_2

    .line 10
    iget-object v4, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    invoke-virtual {v4}, Lorg/webrtc/VideoFrame;->f()V

    .line 11
    :cond_2
    iput-object p1, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    .line 12
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->g()V

    .line 13
    iget-object p1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    new-instance v4, Lorg/webrtc/j;

    invoke-direct {v4, p0}, Lorg/webrtc/j;-><init>(Lorg/webrtc/q0;)V

    invoke-virtual {p1, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 14
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 15
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    if-eqz v3, :cond_3

    .line 16
    iget-object p1, p0, Lorg/webrtc/q0;->t:Ljava/lang/Object;

    monitor-enter p1

    .line 17
    :try_start_4
    iget v0, p0, Lorg/webrtc/q0;->v:I

    add-int/2addr v0, v2

    iput v0, p0, Lorg/webrtc/q0;->v:I

    .line 18
    monitor-exit p1

    goto :goto_1

    :catchall_0
    move-exception v0

    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    throw v0

    :cond_3
    :goto_1
    return-void

    :catchall_1
    move-exception p1

    .line 19
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_1

    :try_start_6
    throw p1

    :catchall_2
    move-exception p1

    .line 20
    monitor-exit v1
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    throw p1

    :catchall_3
    move-exception p1

    .line 21
    :try_start_7
    monitor-exit v0
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    throw p1
.end method

.method public i(Landroid/view/Surface;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/q0;->j(Ljava/lang/Object;)V

    return-void
.end method

.method public k(Lorg/webrtc/m0$b;[ILorg/webrtc/RendererCommon$b;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, p2, p3, v0}, Lorg/webrtc/q0;->l(Lorg/webrtc/m0$b;[ILorg/webrtc/RendererCommon$b;Z)V

    return-void
.end method

.method public l(Lorg/webrtc/m0$b;[ILorg/webrtc/RendererCommon$b;Z)V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0;->b:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    if-nez v1, :cond_0

    const-string v1, "Initializing EglRenderer"

    .line 3
    invoke-direct {p0, v1}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 4
    iput-object p3, p0, Lorg/webrtc/q0;->k:Lorg/webrtc/RendererCommon$b;

    .line 5
    iput-boolean p4, p0, Lorg/webrtc/q0;->l:Z

    .line 6
    new-instance p3, Landroid/os/HandlerThread;

    new-instance p4, Ljava/lang/StringBuilder;

    invoke-direct {p4}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, Lorg/webrtc/q0;->a:Ljava/lang/String;

    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, "EglRenderer"

    invoke-virtual {p4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p4}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 7
    invoke-virtual {p3}, Landroid/os/HandlerThread;->start()V

    .line 8
    new-instance p4, Lorg/webrtc/q0$g;

    .line 9
    invoke-virtual {p3}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object p3

    new-instance v1, Lorg/webrtc/q0$b;

    invoke-direct {v1, p0}, Lorg/webrtc/q0$b;-><init>(Lorg/webrtc/q0;)V

    invoke-direct {p4, p3, v1}, Lorg/webrtc/q0$g;-><init>(Landroid/os/Looper;Ljava/lang/Runnable;)V

    iput-object p4, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    .line 10
    new-instance p3, Lorg/webrtc/g;

    invoke-direct {p3, p0, p1, p2}, Lorg/webrtc/g;-><init>(Lorg/webrtc/q0;Lorg/webrtc/m0$b;[I)V

    invoke-static {p4, p3}, Lorg/webrtc/w1;->f(Landroid/os/Handler;Ljava/lang/Runnable;)V

    .line 11
    iget-object p1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    iget-object p2, p0, Lorg/webrtc/q0;->C:Lorg/webrtc/q0$c;

    invoke-virtual {p1, p2}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 12
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide p1

    .line 13
    invoke-direct {p0, p1, p2}, Lorg/webrtc/q0;->z(J)V

    .line 14
    iget-object p1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    iget-object p2, p0, Lorg/webrtc/q0;->B:Ljava/lang/Runnable;

    sget-object p3, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    const-wide/16 v1, 0x4

    .line 15
    invoke-virtual {p3, v1, v2}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide p3

    .line 16
    invoke-virtual {p1, p2, p3, p4}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 17
    monitor-exit v0

    return-void

    .line 18
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object p3, p0, Lorg/webrtc/q0;->a:Ljava/lang/String;

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p3, "Already initialized"

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :catchall_0
    move-exception p1

    .line 19
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public synthetic m(Lorg/webrtc/m0$b;[I)V
    .locals 1

    if-nez p1, :cond_0

    const-string p1, "EglBase10.create context"

    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 2
    invoke-static {p2}, Lorg/webrtc/l0;->e([I)Lorg/webrtc/n0;

    move-result-object p1

    iput-object p1, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    goto :goto_0

    :cond_0
    const-string v0, "EglBase.create shared context"

    .line 3
    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 4
    invoke-static {p1, p2}, Lorg/webrtc/l0;->c(Lorg/webrtc/m0$b;[I)Lorg/webrtc/m0;

    move-result-object p1

    iput-object p1, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    :goto_0
    return-void
.end method

.method public synthetic n(Ljava/util/concurrent/CountDownLatch;)V
    .locals 2

    .line 1
    sget-object v0, Lorg/webrtc/m0;->a:Ljava/lang/Object;

    monitor-enter v0

    const/4 v1, 0x0

    .line 2
    :try_start_0
    invoke-static {v1}, Landroid/opengl/GLES20;->glUseProgram(I)V

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    iget-object v0, p0, Lorg/webrtc/q0;->k:Lorg/webrtc/RendererCommon$b;

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    .line 5
    invoke-interface {v0}, Lorg/webrtc/RendererCommon$b;->release()V

    .line 6
    iput-object v1, p0, Lorg/webrtc/q0;->k:Lorg/webrtc/RendererCommon$b;

    .line 7
    :cond_0
    iget-object v0, p0, Lorg/webrtc/q0;->j:Lorg/webrtc/z1;

    invoke-virtual {v0}, Lorg/webrtc/z1;->f()V

    .line 8
    iget-object v0, p0, Lorg/webrtc/q0;->A:Lorg/webrtc/u0;

    invoke-virtual {v0}, Lorg/webrtc/u0;->e()V

    .line 9
    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    if-eqz v0, :cond_1

    const-string v0, "eglBase detach and release."

    .line 10
    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 11
    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    invoke-interface {v0}, Lorg/webrtc/m0;->g()V

    .line 12
    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    invoke-interface {v0}, Lorg/webrtc/m0;->release()V

    .line 13
    iput-object v1, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    .line 14
    :cond_1
    iget-object v0, p0, Lorg/webrtc/q0;->d:Ljava/util/ArrayList;

    invoke-virtual {v0}, Ljava/util/ArrayList;->clear()V

    .line 15
    invoke-virtual {p1}, Ljava/util/concurrent/CountDownLatch;->countDown()V

    return-void

    :catchall_0
    move-exception p1

    .line 16
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method public synthetic o(Landroid/os/Looper;)V
    .locals 1

    const-string v0, "Quitting render thread."

    .line 1
    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 2
    invoke-virtual {p1}, Landroid/os/Looper;->quit()V

    return-void
.end method

.method public synthetic p(Ljava/lang/Runnable;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    if-eqz v0, :cond_0

    .line 2
    invoke-interface {v0}, Lorg/webrtc/m0;->g()V

    .line 3
    iget-object v0, p0, Lorg/webrtc/q0;->i:Lorg/webrtc/m0;

    invoke-interface {v0}, Lorg/webrtc/m0;->j()V

    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void
.end method

.method public w()V
    .locals 5

    const-string v0, "Releasing."

    .line 1
    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 2
    new-instance v0, Ljava/util/concurrent/CountDownLatch;

    const/4 v1, 0x1

    invoke-direct {v0, v1}, Ljava/util/concurrent/CountDownLatch;-><init>(I)V

    .line 3
    iget-object v1, p0, Lorg/webrtc/q0;->b:Ljava/lang/Object;

    monitor-enter v1

    .line 4
    :try_start_0
    iget-object v2, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    if-nez v2, :cond_0

    const-string v0, "Already released"

    .line 5
    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    .line 6
    monitor-exit v1

    return-void

    .line 7
    :cond_0
    iget-object v2, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    iget-object v3, p0, Lorg/webrtc/q0;->B:Ljava/lang/Runnable;

    invoke-virtual {v2, v3}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 8
    iget-object v2, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    new-instance v3, Lorg/webrtc/h;

    invoke-direct {v3, p0, v0}, Lorg/webrtc/h;-><init>(Lorg/webrtc/q0;Ljava/util/concurrent/CountDownLatch;)V

    invoke-virtual {v2, v3}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    .line 9
    iget-object v2, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    invoke-virtual {v2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v2

    .line 10
    iget-object v3, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    new-instance v4, Lorg/webrtc/f;

    invoke-direct {v4, p0, v2}, Lorg/webrtc/f;-><init>(Lorg/webrtc/q0;Landroid/os/Looper;)V

    invoke-virtual {v3, v4}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    const/4 v2, 0x0

    .line 11
    iput-object v2, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    .line 12
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 13
    invoke-static {v0}, Lorg/webrtc/w1;->a(Ljava/util/concurrent/CountDownLatch;)V

    .line 14
    iget-object v0, p0, Lorg/webrtc/q0;->n:Ljava/lang/Object;

    monitor-enter v0

    .line 15
    :try_start_1
    iget-object v1, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    if-eqz v1, :cond_1

    .line 16
    iget-object v1, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    invoke-virtual {v1}, Lorg/webrtc/VideoFrame;->f()V

    .line 17
    iput-object v2, p0, Lorg/webrtc/q0;->o:Lorg/webrtc/VideoFrame;

    .line 18
    :cond_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-string v0, "Releasing done."

    .line 19
    invoke-direct {p0, v0}, Lorg/webrtc/q0;->r(Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception v1

    .line 20
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    throw v1

    :catchall_1
    move-exception v0

    .line 21
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    throw v0
.end method

.method public x(Ljava/lang/Runnable;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lorg/webrtc/q0;->C:Lorg/webrtc/q0$c;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lorg/webrtc/q0$c;->a(Ljava/lang/Object;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/q0;->b:Ljava/lang/Object;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    if-eqz v1, :cond_0

    .line 4
    iget-object v1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    iget-object v2, p0, Lorg/webrtc/q0;->C:Lorg/webrtc/q0$c;

    invoke-virtual {v1, v2}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 5
    iget-object v1, p0, Lorg/webrtc/q0;->c:Landroid/os/Handler;

    new-instance v2, Lorg/webrtc/i;

    invoke-direct {v2, p0, p1}, Lorg/webrtc/i;-><init>(Lorg/webrtc/q0;Ljava/lang/Runnable;)V

    invoke-virtual {v1, v2}, Landroid/os/Handler;->postAtFrontOfQueue(Ljava/lang/Runnable;)Z

    .line 6
    monitor-exit v0

    return-void

    .line 7
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    invoke-interface {p1}, Ljava/lang/Runnable;->run()V

    return-void

    :catchall_0
    move-exception p1

    .line 9
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

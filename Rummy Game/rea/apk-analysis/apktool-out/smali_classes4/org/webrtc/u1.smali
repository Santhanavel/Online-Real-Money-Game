.class public Lorg/webrtc/u1;
.super Ljava/lang/Object;
.source "SurfaceTextureHelper.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/u1$d;
    }
.end annotation


# instance fields
.field private final a:Lorg/webrtc/v1$b;

.field private final b:Landroid/os/Handler;

.field private final c:Lorg/webrtc/m0;

.field private final d:Landroid/graphics/SurfaceTexture;

.field private final e:I

.field private final f:Lorg/webrtc/e2;

.field private final g:Lorg/webrtc/TimestampAligner;

.field private final h:Lorg/webrtc/u1$d;

.field private i:Lorg/webrtc/VideoSink;

.field private j:Z

.field private volatile k:Z

.field private l:Z

.field private m:I

.field private n:I

.field private o:I

.field private p:Lorg/webrtc/VideoSink;

.field final q:Ljava/lang/Runnable;


# direct methods
.method private constructor <init>(Lorg/webrtc/m0$b;Landroid/os/Handler;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;)V
    .locals 2

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    new-instance v0, Lorg/webrtc/u1$b;

    invoke-direct {v0, p0}, Lorg/webrtc/u1$b;-><init>(Lorg/webrtc/u1;)V

    iput-object v0, p0, Lorg/webrtc/u1;->a:Lorg/webrtc/v1$b;

    .line 4
    new-instance v0, Lorg/webrtc/u1$c;

    invoke-direct {v0, p0}, Lorg/webrtc/u1$c;-><init>(Lorg/webrtc/u1;)V

    iput-object v0, p0, Lorg/webrtc/u1;->q:Ljava/lang/Runnable;

    .line 5
    invoke-virtual {p2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_1

    .line 6
    iput-object p2, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    if-eqz p3, :cond_0

    .line 7
    new-instance p3, Lorg/webrtc/TimestampAligner;

    invoke-direct {p3}, Lorg/webrtc/TimestampAligner;-><init>()V

    goto :goto_0

    :cond_0
    const/4 p3, 0x0

    :goto_0
    iput-object p3, p0, Lorg/webrtc/u1;->g:Lorg/webrtc/TimestampAligner;

    .line 8
    iput-object p4, p0, Lorg/webrtc/u1;->f:Lorg/webrtc/e2;

    .line 9
    iput-object p5, p0, Lorg/webrtc/u1;->h:Lorg/webrtc/u1$d;

    .line 10
    sget-object p3, Lorg/webrtc/m0;->c:[I

    invoke-static {p1, p3}, Lorg/webrtc/l0;->c(Lorg/webrtc/m0$b;[I)Lorg/webrtc/m0;

    move-result-object p1

    iput-object p1, p0, Lorg/webrtc/u1;->c:Lorg/webrtc/m0;

    .line 11
    :try_start_0
    invoke-interface {p1}, Lorg/webrtc/m0;->l()V

    .line 12
    iget-object p1, p0, Lorg/webrtc/u1;->c:Lorg/webrtc/m0;

    invoke-interface {p1}, Lorg/webrtc/m0;->f()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    const p1, 0x8d65

    .line 13
    invoke-static {p1}, Lorg/webrtc/GlUtil;->c(I)I

    move-result p1

    iput p1, p0, Lorg/webrtc/u1;->e:I

    .line 14
    new-instance p1, Landroid/graphics/SurfaceTexture;

    iget p3, p0, Lorg/webrtc/u1;->e:I

    invoke-direct {p1, p3}, Landroid/graphics/SurfaceTexture;-><init>(I)V

    iput-object p1, p0, Lorg/webrtc/u1;->d:Landroid/graphics/SurfaceTexture;

    .line 15
    new-instance p3, Lorg/webrtc/m;

    invoke-direct {p3, p0}, Lorg/webrtc/m;-><init>(Lorg/webrtc/u1;)V

    invoke-static {p1, p3, p2}, Lorg/webrtc/u1;->t(Landroid/graphics/SurfaceTexture;Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;Landroid/os/Handler;)V

    return-void

    :catch_0
    move-exception p1

    .line 16
    iget-object p3, p0, Lorg/webrtc/u1;->c:Lorg/webrtc/m0;

    invoke-interface {p3}, Lorg/webrtc/m0;->release()V

    .line 17
    invoke-virtual {p2}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object p2

    invoke-virtual {p2}, Landroid/os/Looper;->quit()V

    .line 18
    throw p1

    .line 19
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "SurfaceTextureHelper must be created on the handler thread"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method synthetic constructor <init>(Lorg/webrtc/m0$b;Landroid/os/Handler;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;Lorg/webrtc/u1$a;)V
    .locals 0

    .line 1
    invoke-direct/range {p0 .. p5}, Lorg/webrtc/u1;-><init>(Lorg/webrtc/m0$b;Landroid/os/Handler;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;)V

    return-void
.end method

.method static synthetic a(Lorg/webrtc/u1;)Lorg/webrtc/u1$d;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/u1;->h:Lorg/webrtc/u1$d;

    return-object p0
.end method

.method static synthetic b(Lorg/webrtc/u1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/u1;->s()V

    return-void
.end method

.method static synthetic c(Lorg/webrtc/u1;)Lorg/webrtc/VideoSink;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/u1;->p:Lorg/webrtc/VideoSink;

    return-object p0
.end method

.method static synthetic d(Lorg/webrtc/u1;Lorg/webrtc/VideoSink;)Lorg/webrtc/VideoSink;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/u1;->p:Lorg/webrtc/VideoSink;

    return-object p1
.end method

.method static synthetic e(Lorg/webrtc/u1;Lorg/webrtc/VideoSink;)Lorg/webrtc/VideoSink;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/u1;->i:Lorg/webrtc/VideoSink;

    return-object p1
.end method

.method static synthetic f(Lorg/webrtc/u1;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lorg/webrtc/u1;->j:Z

    return p0
.end method

.method static synthetic g(Lorg/webrtc/u1;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/webrtc/u1;->j:Z

    return p1
.end method

.method static synthetic h(Lorg/webrtc/u1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/u1;->y()V

    return-void
.end method

.method public static i(Ljava/lang/String;Lorg/webrtc/m0$b;)Lorg/webrtc/u1;
    .locals 3

    .line 1
    new-instance v0, Lorg/webrtc/e2;

    invoke-direct {v0}, Lorg/webrtc/e2;-><init>()V

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p0, p1, v1, v0, v2}, Lorg/webrtc/u1;->j(Ljava/lang/String;Lorg/webrtc/m0$b;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;)Lorg/webrtc/u1;

    move-result-object p0

    return-object p0
.end method

.method public static j(Ljava/lang/String;Lorg/webrtc/m0$b;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;)Lorg/webrtc/u1;
    .locals 9

    .line 1
    new-instance v0, Landroid/os/HandlerThread;

    invoke-direct {v0, p0}, Landroid/os/HandlerThread;-><init>(Ljava/lang/String;)V

    .line 2
    invoke-virtual {v0}, Landroid/os/HandlerThread;->start()V

    .line 3
    new-instance v8, Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/HandlerThread;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-direct {v8, v0}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    .line 4
    new-instance v0, Lorg/webrtc/u1$a;

    move-object v1, v0

    move-object v2, p1

    move-object v3, v8

    move v4, p2

    move-object v5, p3

    move-object v6, p4

    move-object v7, p0

    invoke-direct/range {v1 .. v7}, Lorg/webrtc/u1$a;-><init>(Lorg/webrtc/m0$b;Landroid/os/Handler;ZLorg/webrtc/e2;Lorg/webrtc/u1$d;Ljava/lang/String;)V

    invoke-static {v8, v0}, Lorg/webrtc/w1;->e(Landroid/os/Handler;Ljava/util/concurrent/Callable;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Lorg/webrtc/u1;

    return-object p0
.end method

.method private r()V
    .locals 4

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_2

    .line 2
    iget-boolean v0, p0, Lorg/webrtc/u1;->k:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lorg/webrtc/u1;->l:Z

    if-eqz v0, :cond_1

    .line 3
    iget-object v0, p0, Lorg/webrtc/u1;->f:Lorg/webrtc/e2;

    invoke-virtual {v0}, Lorg/webrtc/e2;->d()V

    const/4 v0, 0x1

    new-array v1, v0, [I

    .line 4
    iget v2, p0, Lorg/webrtc/u1;->e:I

    const/4 v3, 0x0

    aput v2, v1, v3

    invoke-static {v0, v1, v3}, Landroid/opengl/GLES20;->glDeleteTextures(I[II)V

    .line 5
    iget-object v0, p0, Lorg/webrtc/u1;->d:Landroid/graphics/SurfaceTexture;

    invoke-virtual {v0}, Landroid/graphics/SurfaceTexture;->release()V

    .line 6
    iget-object v0, p0, Lorg/webrtc/u1;->c:Lorg/webrtc/m0;

    invoke-interface {v0}, Lorg/webrtc/m0;->release()V

    .line 7
    iget-object v0, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->quit()V

    .line 8
    iget-object v0, p0, Lorg/webrtc/u1;->g:Lorg/webrtc/TimestampAligner;

    if-eqz v0, :cond_0

    .line 9
    invoke-virtual {v0}, Lorg/webrtc/TimestampAligner;->b()V

    :cond_0
    return-void

    .line 10
    :cond_1
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Unexpected release."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0

    .line 11
    :cond_2
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Wrong thread."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private s()V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    new-instance v1, Lorg/webrtc/n;

    invoke-direct {v1, p0}, Lorg/webrtc/n;-><init>(Lorg/webrtc/u1;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void
.end method

.method private static t(Landroid/graphics/SurfaceTexture;Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;Landroid/os/Handler;)V
    .locals 2
    .annotation build Landroid/annotation/TargetApi;
        value = 0x15
    .end annotation

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x15

    if-lt v0, v1, :cond_0

    .line 2
    invoke-virtual {p0, p1, p2}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;Landroid/os/Handler;)V

    goto :goto_0

    .line 3
    :cond_0
    invoke-virtual {p0, p1}, Landroid/graphics/SurfaceTexture;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    :goto_0
    return-void
.end method

.method private x()V
    .locals 13

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    invoke-virtual {v0}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v0

    invoke-virtual {v0}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v0

    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_6

    .line 2
    iget-boolean v0, p0, Lorg/webrtc/u1;->l:Z

    if-nez v0, :cond_5

    iget-boolean v0, p0, Lorg/webrtc/u1;->j:Z

    if-eqz v0, :cond_5

    iget-boolean v0, p0, Lorg/webrtc/u1;->k:Z

    if-nez v0, :cond_5

    iget-object v0, p0, Lorg/webrtc/u1;->i:Lorg/webrtc/VideoSink;

    if-nez v0, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    iget v0, p0, Lorg/webrtc/u1;->n:I

    if-eqz v0, :cond_4

    iget v0, p0, Lorg/webrtc/u1;->o:I

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lorg/webrtc/u1;->k:Z

    const/4 v0, 0x0

    .line 5
    iput-boolean v0, p0, Lorg/webrtc/u1;->j:Z

    .line 6
    invoke-direct {p0}, Lorg/webrtc/u1;->y()V

    const/16 v0, 0x10

    new-array v0, v0, [F

    .line 7
    iget-object v1, p0, Lorg/webrtc/u1;->d:Landroid/graphics/SurfaceTexture;

    invoke-virtual {v1, v0}, Landroid/graphics/SurfaceTexture;->getTransformMatrix([F)V

    .line 8
    iget-object v1, p0, Lorg/webrtc/u1;->d:Landroid/graphics/SurfaceTexture;

    invoke-virtual {v1}, Landroid/graphics/SurfaceTexture;->getTimestamp()J

    move-result-wide v1

    .line 9
    iget-object v3, p0, Lorg/webrtc/u1;->g:Lorg/webrtc/TimestampAligner;

    if-eqz v3, :cond_2

    .line 10
    invoke-virtual {v3, v1, v2}, Lorg/webrtc/TimestampAligner;->c(J)J

    move-result-wide v1

    .line 11
    :cond_2
    new-instance v12, Lorg/webrtc/v1;

    iget v4, p0, Lorg/webrtc/u1;->n:I

    iget v5, p0, Lorg/webrtc/u1;->o:I

    sget-object v6, Lorg/webrtc/VideoFrame$TextureBuffer$Type;->OES:Lorg/webrtc/VideoFrame$TextureBuffer$Type;

    iget v7, p0, Lorg/webrtc/u1;->e:I

    .line 12
    invoke-static {v0}, Lorg/webrtc/RendererCommon;->c([F)Landroid/graphics/Matrix;

    move-result-object v8

    iget-object v9, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    iget-object v10, p0, Lorg/webrtc/u1;->f:Lorg/webrtc/e2;

    iget-object v11, p0, Lorg/webrtc/u1;->a:Lorg/webrtc/v1$b;

    move-object v3, v12

    invoke-direct/range {v3 .. v11}, Lorg/webrtc/v1;-><init>(IILorg/webrtc/VideoFrame$TextureBuffer$Type;ILandroid/graphics/Matrix;Landroid/os/Handler;Lorg/webrtc/e2;Lorg/webrtc/v1$b;)V

    .line 13
    iget-object v0, p0, Lorg/webrtc/u1;->h:Lorg/webrtc/u1$d;

    if-eqz v0, :cond_3

    .line 14
    invoke-interface {v0, v12}, Lorg/webrtc/u1$d;->d(Lorg/webrtc/VideoFrame$TextureBuffer;)V

    .line 15
    :cond_3
    new-instance v0, Lorg/webrtc/VideoFrame;

    iget v3, p0, Lorg/webrtc/u1;->m:I

    invoke-direct {v0, v12, v3, v1, v2}, Lorg/webrtc/VideoFrame;-><init>(Lorg/webrtc/VideoFrame$Buffer;IJ)V

    .line 16
    iget-object v1, p0, Lorg/webrtc/u1;->i:Lorg/webrtc/VideoSink;

    invoke-interface {v1, v0}, Lorg/webrtc/VideoSink;->a(Lorg/webrtc/VideoFrame;)V

    .line 17
    invoke-virtual {v0}, Lorg/webrtc/VideoFrame;->f()V

    return-void

    :cond_4
    :goto_0
    const-string v0, "SurfaceTextureHelper"

    const-string v1, "Texture size has not been set."

    .line 18
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->i(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    :goto_1
    return-void

    .line 19
    :cond_6
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Wrong thread."

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private y()V
    .locals 2

    .line 1
    sget-object v0, Lorg/webrtc/m0;->a:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lorg/webrtc/u1;->d:Landroid/graphics/SurfaceTexture;

    invoke-virtual {v1}, Landroid/graphics/SurfaceTexture;->updateTexImage()V

    .line 3
    monitor-exit v0

    return-void

    :catchall_0
    move-exception v1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method


# virtual methods
.method public k()Landroid/os/Handler;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    return-object v0
.end method

.method public l()Landroid/graphics/SurfaceTexture;
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1;->d:Landroid/graphics/SurfaceTexture;

    return-object v0
.end method

.method public m()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lorg/webrtc/u1;->k:Z

    return v0
.end method

.method public synthetic n(Landroid/graphics/SurfaceTexture;)V
    .locals 1

    .line 1
    iget-boolean p1, p0, Lorg/webrtc/u1;->j:Z

    if-eqz p1, :cond_0

    const-string p1, "SurfaceTextureHelper"

    const-string v0, "A frame is already pending, dropping frame."

    .line 2
    invoke-static {p1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    const/4 p1, 0x1

    .line 3
    iput-boolean p1, p0, Lorg/webrtc/u1;->j:Z

    .line 4
    invoke-direct {p0}, Lorg/webrtc/u1;->x()V

    return-void
.end method

.method public synthetic o()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-boolean v0, p0, Lorg/webrtc/u1;->k:Z

    .line 2
    iget-boolean v0, p0, Lorg/webrtc/u1;->l:Z

    if-eqz v0, :cond_0

    .line 3
    invoke-direct {p0}, Lorg/webrtc/u1;->r()V

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lorg/webrtc/u1;->x()V

    :goto_0
    return-void
.end method

.method public synthetic p(II)V
    .locals 0

    .line 1
    iput p1, p0, Lorg/webrtc/u1;->n:I

    .line 2
    iput p2, p0, Lorg/webrtc/u1;->o:I

    .line 3
    invoke-direct {p0}, Lorg/webrtc/u1;->x()V

    return-void
.end method

.method public synthetic q()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Lorg/webrtc/u1;->i:Lorg/webrtc/VideoSink;

    .line 2
    iput-object v0, p0, Lorg/webrtc/u1;->p:Lorg/webrtc/VideoSink;

    return-void
.end method

.method public u(II)V
    .locals 2

    if-lez p1, :cond_1

    if-lez p2, :cond_0

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1;->d:Landroid/graphics/SurfaceTexture;

    invoke-virtual {v0, p1, p2}, Landroid/graphics/SurfaceTexture;->setDefaultBufferSize(II)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    new-instance v1, Lorg/webrtc/p;

    invoke-direct {v1, p0, p1, p2}, Lorg/webrtc/p;-><init>(Lorg/webrtc/u1;II)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Texture height must be positive, but was "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 4
    :cond_1
    new-instance p2, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Texture width must be positive, but was "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p2, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p2
.end method

.method public v(Lorg/webrtc/VideoSink;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lorg/webrtc/u1;->i:Lorg/webrtc/VideoSink;

    if-nez v0, :cond_0

    iget-object v0, p0, Lorg/webrtc/u1;->p:Lorg/webrtc/VideoSink;

    if-nez v0, :cond_0

    .line 2
    iput-object p1, p0, Lorg/webrtc/u1;->p:Lorg/webrtc/VideoSink;

    .line 3
    iget-object p1, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    iget-object v0, p0, Lorg/webrtc/u1;->q:Ljava/lang/Runnable;

    invoke-virtual {p1, v0}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    return-void

    .line 4
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "SurfaceTextureHelper listener has already been set."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public w()V
    .locals 2

    const-string v0, "SurfaceTextureHelper"

    const-string v1, "stopListening()"

    .line 1
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    iget-object v1, p0, Lorg/webrtc/u1;->q:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    .line 3
    iget-object v0, p0, Lorg/webrtc/u1;->b:Landroid/os/Handler;

    new-instance v1, Lorg/webrtc/o;

    invoke-direct {v1, p0}, Lorg/webrtc/o;-><init>(Lorg/webrtc/u1;)V

    invoke-static {v0, v1}, Lorg/webrtc/w1;->f(Landroid/os/Handler;Ljava/lang/Runnable;)V

    return-void
.end method

.class public Lorg/webrtc/p1;
.super Ljava/lang/Object;
.source "ScreenCapturerAndroid.java"

# interfaces
.implements Lorg/webrtc/x1;
.implements Lorg/webrtc/VideoSink;


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x15
.end annotation


# instance fields
.field private final a:Landroid/content/Intent;

.field private final b:Landroid/media/projection/MediaProjection$Callback;

.field private c:I

.field private d:I

.field private e:Landroid/hardware/display/VirtualDisplay;

.field private f:Lorg/webrtc/u1;

.field private g:Lorg/webrtc/h0;

.field private h:J

.field private i:Landroid/media/projection/MediaProjection;

.field private j:Z

.field private k:Landroid/media/projection/MediaProjectionManager;


# direct methods
.method public constructor <init>(Landroid/content/Intent;Landroid/media/projection/MediaProjection$Callback;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lorg/webrtc/p1;->a:Landroid/content/Intent;

    .line 3
    iput-object p2, p0, Lorg/webrtc/p1;->b:Landroid/media/projection/MediaProjection$Callback;

    return-void
.end method

.method static synthetic g(Lorg/webrtc/p1;)Lorg/webrtc/u1;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/p1;->f:Lorg/webrtc/u1;

    return-object p0
.end method

.method static synthetic h(Lorg/webrtc/p1;)Lorg/webrtc/h0;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/p1;->g:Lorg/webrtc/h0;

    return-object p0
.end method

.method static synthetic i(Lorg/webrtc/p1;)Landroid/hardware/display/VirtualDisplay;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/p1;->e:Landroid/hardware/display/VirtualDisplay;

    return-object p0
.end method

.method static synthetic j(Lorg/webrtc/p1;Landroid/hardware/display/VirtualDisplay;)Landroid/hardware/display/VirtualDisplay;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/p1;->e:Landroid/hardware/display/VirtualDisplay;

    return-object p1
.end method

.method static synthetic k(Lorg/webrtc/p1;)Landroid/media/projection/MediaProjection;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/p1;->i:Landroid/media/projection/MediaProjection;

    return-object p0
.end method

.method static synthetic l(Lorg/webrtc/p1;Landroid/media/projection/MediaProjection;)Landroid/media/projection/MediaProjection;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/p1;->i:Landroid/media/projection/MediaProjection;

    return-object p1
.end method

.method static synthetic m(Lorg/webrtc/p1;)Landroid/media/projection/MediaProjection$Callback;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/p1;->b:Landroid/media/projection/MediaProjection$Callback;

    return-object p0
.end method

.method static synthetic n(Lorg/webrtc/p1;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/p1;->p()V

    return-void
.end method

.method private o()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lorg/webrtc/p1;->j:Z

    if-nez v0, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/RuntimeException;

    const-string v1, "capturer is disposed."

    invoke-direct {v0, v1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method private p()V
    .locals 12

    .line 1
    iget-object v0, p0, Lorg/webrtc/p1;->f:Lorg/webrtc/u1;

    iget v1, p0, Lorg/webrtc/p1;->c:I

    iget v2, p0, Lorg/webrtc/p1;->d:I

    invoke-virtual {v0, v1, v2}, Lorg/webrtc/u1;->u(II)V

    .line 2
    iget-object v3, p0, Lorg/webrtc/p1;->i:Landroid/media/projection/MediaProjection;

    iget v5, p0, Lorg/webrtc/p1;->c:I

    iget v6, p0, Lorg/webrtc/p1;->d:I

    new-instance v9, Landroid/view/Surface;

    iget-object v0, p0, Lorg/webrtc/p1;->f:Lorg/webrtc/u1;

    .line 3
    invoke-virtual {v0}, Lorg/webrtc/u1;->l()Landroid/graphics/SurfaceTexture;

    move-result-object v0

    invoke-direct {v9, v0}, Landroid/view/Surface;-><init>(Landroid/graphics/SurfaceTexture;)V

    const-string v4, "WebRTC_ScreenCapture"

    const/16 v7, 0x190

    const/4 v8, 0x3

    const/4 v10, 0x0

    const/4 v11, 0x0

    .line 4
    invoke-virtual/range {v3 .. v11}, Landroid/media/projection/MediaProjection;->createVirtualDisplay(Ljava/lang/String;IIIILandroid/view/Surface;Landroid/hardware/display/VirtualDisplay$Callback;Landroid/os/Handler;)Landroid/hardware/display/VirtualDisplay;

    move-result-object v0

    iput-object v0, p0, Lorg/webrtc/p1;->e:Landroid/hardware/display/VirtualDisplay;

    return-void
.end method


# virtual methods
.method public a(Lorg/webrtc/VideoFrame;)V
    .locals 4

    .line 1
    iget-wide v0, p0, Lorg/webrtc/p1;->h:J

    const-wide/16 v2, 0x1

    add-long/2addr v0, v2

    iput-wide v0, p0, Lorg/webrtc/p1;->h:J

    .line 2
    iget-object v0, p0, Lorg/webrtc/p1;->g:Lorg/webrtc/h0;

    invoke-interface {v0, p1}, Lorg/webrtc/h0;->a(Lorg/webrtc/VideoFrame;)V

    return-void
.end method

.method public declared-synchronized c(III)V
    .locals 0

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lorg/webrtc/p1;->o()V

    .line 2
    iput p1, p0, Lorg/webrtc/p1;->c:I

    .line 3
    iput p2, p0, Lorg/webrtc/p1;->d:I

    .line 4
    iget-object p1, p0, Lorg/webrtc/p1;->e:Landroid/hardware/display/VirtualDisplay;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-nez p1, :cond_0

    .line 5
    monitor-exit p0

    return-void

    .line 6
    :cond_0
    :try_start_1
    iget-object p1, p0, Lorg/webrtc/p1;->f:Lorg/webrtc/u1;

    invoke-virtual {p1}, Lorg/webrtc/u1;->k()Landroid/os/Handler;

    move-result-object p1

    new-instance p2, Lorg/webrtc/p1$b;

    invoke-direct {p2, p0}, Lorg/webrtc/p1$b;-><init>(Lorg/webrtc/p1;)V

    invoke-static {p1, p2}, Lorg/webrtc/w1;->f(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 7
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized d()V
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lorg/webrtc/p1;->o()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/p1;->f:Lorg/webrtc/u1;

    invoke-virtual {v0}, Lorg/webrtc/u1;->k()Landroid/os/Handler;

    move-result-object v0

    new-instance v1, Lorg/webrtc/p1$a;

    invoke-direct {v1, p0}, Lorg/webrtc/p1$a;-><init>(Lorg/webrtc/p1;)V

    invoke-static {v0, v1}, Lorg/webrtc/w1;->f(Landroid/os/Handler;Ljava/lang/Runnable;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method public declared-synchronized e(III)V
    .locals 0

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lorg/webrtc/p1;->o()V

    .line 2
    iput p1, p0, Lorg/webrtc/p1;->c:I

    .line 3
    iput p2, p0, Lorg/webrtc/p1;->d:I

    .line 4
    iget-object p1, p0, Lorg/webrtc/p1;->k:Landroid/media/projection/MediaProjectionManager;

    const/4 p2, -0x1

    iget-object p3, p0, Lorg/webrtc/p1;->a:Landroid/content/Intent;

    invoke-virtual {p1, p2, p3}, Landroid/media/projection/MediaProjectionManager;->getMediaProjection(ILandroid/content/Intent;)Landroid/media/projection/MediaProjection;

    move-result-object p1

    iput-object p1, p0, Lorg/webrtc/p1;->i:Landroid/media/projection/MediaProjection;

    .line 5
    iget-object p2, p0, Lorg/webrtc/p1;->b:Landroid/media/projection/MediaProjection$Callback;

    iget-object p3, p0, Lorg/webrtc/p1;->f:Lorg/webrtc/u1;

    invoke-virtual {p3}, Lorg/webrtc/u1;->k()Landroid/os/Handler;

    move-result-object p3

    invoke-virtual {p1, p2, p3}, Landroid/media/projection/MediaProjection;->registerCallback(Landroid/media/projection/MediaProjection$Callback;Landroid/os/Handler;)V

    .line 6
    invoke-direct {p0}, Lorg/webrtc/p1;->p()V

    .line 7
    iget-object p1, p0, Lorg/webrtc/p1;->g:Lorg/webrtc/h0;

    const/4 p2, 0x1

    invoke-interface {p1, p2}, Lorg/webrtc/h0;->d(Z)V

    .line 8
    iget-object p1, p0, Lorg/webrtc/p1;->f:Lorg/webrtc/u1;

    invoke-virtual {p1, p0}, Lorg/webrtc/u1;->v(Lorg/webrtc/VideoSink;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method public declared-synchronized f(Lorg/webrtc/u1;Landroid/content/Context;Lorg/webrtc/h0;)V
    .locals 0

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lorg/webrtc/p1;->o()V

    if-eqz p3, :cond_1

    .line 2
    iput-object p3, p0, Lorg/webrtc/p1;->g:Lorg/webrtc/h0;

    if-eqz p1, :cond_0

    .line 3
    iput-object p1, p0, Lorg/webrtc/p1;->f:Lorg/webrtc/u1;

    const-string p1, "media_projection"

    .line 4
    invoke-virtual {p2, p1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/media/projection/MediaProjectionManager;

    iput-object p1, p0, Lorg/webrtc/p1;->k:Landroid/media/projection/MediaProjectionManager;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    monitor-exit p0

    return-void

    .line 6
    :cond_0
    :try_start_1
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "surfaceTextureHelper not set."

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 7
    :cond_1
    new-instance p1, Ljava/lang/RuntimeException;

    const-string p2, "capturerObserver not set."

    invoke-direct {p1, p2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    throw p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

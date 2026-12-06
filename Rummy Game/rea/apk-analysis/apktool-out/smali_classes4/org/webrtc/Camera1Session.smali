.class Lorg/webrtc/Camera1Session;
.super Ljava/lang/Object;
.source "Camera1Session.java"

# interfaces
.implements Lorg/webrtc/CameraSession;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/Camera1Session$SessionState;
    }
.end annotation


# static fields
.field private static final m:Lorg/webrtc/Histogram;

.field private static final n:Lorg/webrtc/Histogram;

.field private static final o:Lorg/webrtc/Histogram;


# instance fields
.field private final a:Landroid/os/Handler;

.field private final b:Lorg/webrtc/CameraSession$b;

.field private final c:Z

.field private final d:Landroid/content/Context;

.field private final e:Lorg/webrtc/u1;

.field private final f:I

.field private final g:Landroid/hardware/Camera;

.field private final h:Landroid/hardware/Camera$CameraInfo;

.field private final i:Lorg/webrtc/d0$c;

.field private final j:J

.field private k:Lorg/webrtc/Camera1Session$SessionState;

.field private l:Z


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const-string v0, "WebRTC.Android.Camera1.StartTimeMs"

    const/4 v1, 0x1

    const/16 v2, 0x2710

    const/16 v3, 0x32

    .line 1
    invoke-static {v0, v1, v2, v3}, Lorg/webrtc/Histogram;->b(Ljava/lang/String;III)Lorg/webrtc/Histogram;

    move-result-object v0

    sput-object v0, Lorg/webrtc/Camera1Session;->m:Lorg/webrtc/Histogram;

    const-string v0, "WebRTC.Android.Camera1.StopTimeMs"

    .line 2
    invoke-static {v0, v1, v2, v3}, Lorg/webrtc/Histogram;->b(Ljava/lang/String;III)Lorg/webrtc/Histogram;

    move-result-object v0

    sput-object v0, Lorg/webrtc/Camera1Session;->n:Lorg/webrtc/Histogram;

    .line 3
    sget-object v0, Lorg/webrtc/d0;->a:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const-string v1, "WebRTC.Android.Camera1.Resolution"

    .line 5
    invoke-static {v1, v0}, Lorg/webrtc/Histogram;->c(Ljava/lang/String;I)Lorg/webrtc/Histogram;

    move-result-object v0

    sput-object v0, Lorg/webrtc/Camera1Session;->o:Lorg/webrtc/Histogram;

    return-void
.end method

.method private constructor <init>(Lorg/webrtc/CameraSession$b;ZLandroid/content/Context;Lorg/webrtc/u1;ILandroid/hardware/Camera;Landroid/hardware/Camera$CameraInfo;Lorg/webrtc/d0$c;J)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Create new camera1 session on camera "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Camera1Session"

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lorg/webrtc/Camera1Session;->a:Landroid/os/Handler;

    .line 4
    iput-object p1, p0, Lorg/webrtc/Camera1Session;->b:Lorg/webrtc/CameraSession$b;

    .line 5
    iput-boolean p2, p0, Lorg/webrtc/Camera1Session;->c:Z

    .line 6
    iput-object p3, p0, Lorg/webrtc/Camera1Session;->d:Landroid/content/Context;

    .line 7
    iput-object p4, p0, Lorg/webrtc/Camera1Session;->e:Lorg/webrtc/u1;

    .line 8
    iput p5, p0, Lorg/webrtc/Camera1Session;->f:I

    .line 9
    iput-object p6, p0, Lorg/webrtc/Camera1Session;->g:Landroid/hardware/Camera;

    .line 10
    iput-object p7, p0, Lorg/webrtc/Camera1Session;->h:Landroid/hardware/Camera$CameraInfo;

    .line 11
    iput-object p8, p0, Lorg/webrtc/Camera1Session;->i:Lorg/webrtc/d0$c;

    .line 12
    iput-wide p9, p0, Lorg/webrtc/Camera1Session;->j:J

    .line 13
    iget p1, p8, Lorg/webrtc/d0$c;->a:I

    iget p2, p8, Lorg/webrtc/d0$c;->b:I

    invoke-virtual {p4, p1, p2}, Lorg/webrtc/u1;->u(II)V

    .line 14
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->u()V

    return-void
.end method

.method static synthetic a(Lorg/webrtc/Camera1Session;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->v()V

    return-void
.end method

.method static synthetic b(Lorg/webrtc/Camera1Session;)Lorg/webrtc/CameraSession$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera1Session;->b:Lorg/webrtc/CameraSession$b;

    return-object p0
.end method

.method static synthetic c(Lorg/webrtc/Camera1Session;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera1Session;->a:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic d(Lorg/webrtc/Camera1Session;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->m()V

    return-void
.end method

.method static synthetic e(Lorg/webrtc/Camera1Session;)Landroid/hardware/Camera;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera1Session;->g:Landroid/hardware/Camera;

    return-object p0
.end method

.method static synthetic f(Lorg/webrtc/Camera1Session;)Lorg/webrtc/Camera1Session$SessionState;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera1Session;->k:Lorg/webrtc/Camera1Session$SessionState;

    return-object p0
.end method

.method static synthetic g(Lorg/webrtc/Camera1Session;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lorg/webrtc/Camera1Session;->l:Z

    return p0
.end method

.method static synthetic h(Lorg/webrtc/Camera1Session;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/webrtc/Camera1Session;->l:Z

    return p1
.end method

.method static synthetic i(Lorg/webrtc/Camera1Session;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/webrtc/Camera1Session;->j:J

    return-wide v0
.end method

.method static synthetic j()Lorg/webrtc/Histogram;
    .locals 1

    .line 1
    sget-object v0, Lorg/webrtc/Camera1Session;->m:Lorg/webrtc/Histogram;

    return-object v0
.end method

.method static synthetic k(Lorg/webrtc/Camera1Session;)Lorg/webrtc/d0$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera1Session;->i:Lorg/webrtc/d0$c;

    return-object p0
.end method

.method static synthetic l(Lorg/webrtc/Camera1Session;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->q()I

    move-result p0

    return p0
.end method

.method private m()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    iget-object v1, p0, Lorg/webrtc/Camera1Session;->a:Landroid/os/Handler;

    invoke-virtual {v1}, Landroid/os/Handler;->getLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-virtual {v1}, Landroid/os/Looper;->getThread()Ljava/lang/Thread;

    move-result-object v1

    if-ne v0, v1, :cond_0

    return-void

    .line 2
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    const-string v1, "Wrong thread"

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public static n(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;ZLandroid/content/Context;Lorg/webrtc/u1;Ljava/lang/String;III)V
    .locals 14

    move-object v1, p0

    move/from16 v0, p2

    move/from16 v2, p6

    move/from16 v3, p7

    .line 1
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v11

    .line 2
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Open camera "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-object/from16 v5, p5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v6, "Camera1Session"

    invoke-static {v6, v4}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-interface {p1}, Lorg/webrtc/CameraSession$b;->d()V

    .line 4
    :try_start_0
    invoke-static/range {p5 .. p5}, Lorg/webrtc/a0;->i(Ljava/lang/String;)I

    move-result v7
    :try_end_0
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_5

    .line 5
    :try_start_1
    invoke-static {v7}, Landroid/hardware/Camera;->open(I)Landroid/hardware/Camera;

    move-result-object v8
    :try_end_1
    .catch Ljava/lang/RuntimeException; {:try_start_1 .. :try_end_1} :catch_4

    if-nez v8, :cond_0

    .line 6
    sget-object v0, Lorg/webrtc/CameraSession$FailureType;->ERROR:Lorg/webrtc/CameraSession$FailureType;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Camera.open returned null for camera id = "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v7}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p0, v0, v2}, Lorg/webrtc/CameraSession$a;->b(Lorg/webrtc/CameraSession$FailureType;Ljava/lang/String;)V

    return-void

    .line 7
    :cond_0
    :try_start_2
    invoke-virtual/range {p4 .. p4}, Lorg/webrtc/u1;->l()Landroid/graphics/SurfaceTexture;

    move-result-object v4

    invoke-virtual {v8, v4}, Landroid/hardware/Camera;->setPreviewTexture(Landroid/graphics/SurfaceTexture;)V
    :try_end_2
    .catch Ljava/io/IOException; {:try_start_2 .. :try_end_2} :catch_3
    .catch Ljava/lang/RuntimeException; {:try_start_2 .. :try_end_2} :catch_2

    .line 8
    new-instance v9, Landroid/hardware/Camera$CameraInfo;

    invoke-direct {v9}, Landroid/hardware/Camera$CameraInfo;-><init>()V

    .line 9
    invoke-static {v7, v9}, Landroid/hardware/Camera;->getCameraInfo(ILandroid/hardware/Camera$CameraInfo;)V

    .line 10
    :try_start_3
    invoke-virtual {v8}, Landroid/hardware/Camera;->getParameters()Landroid/hardware/Camera$Parameters;

    move-result-object v4

    move/from16 v5, p8

    .line 11
    invoke-static {v4, v2, v3, v5}, Lorg/webrtc/Camera1Session;->o(Landroid/hardware/Camera$Parameters;III)Lorg/webrtc/d0$c;

    move-result-object v10

    .line 12
    invoke-static {v4, v2, v3}, Lorg/webrtc/Camera1Session;->p(Landroid/hardware/Camera$Parameters;II)Lorg/webrtc/q1;

    move-result-object v2

    .line 13
    invoke-static {v8, v4, v10, v2, v0}, Lorg/webrtc/Camera1Session;->w(Landroid/hardware/Camera;Landroid/hardware/Camera$Parameters;Lorg/webrtc/d0$c;Lorg/webrtc/q1;Z)V
    :try_end_3
    .catch Ljava/lang/RuntimeException; {:try_start_3 .. :try_end_3} :catch_1

    const/4 v2, 0x0

    if-nez v0, :cond_1

    .line 14
    invoke-virtual {v10}, Lorg/webrtc/d0$c;->a()I

    move-result v3

    const/4 v4, 0x0

    :goto_0
    const/4 v5, 0x3

    if-ge v4, v5, :cond_1

    .line 15
    invoke-static {v3}, Ljava/nio/ByteBuffer;->allocateDirect(I)Ljava/nio/ByteBuffer;

    move-result-object v5

    .line 16
    invoke-virtual {v5}, Ljava/nio/ByteBuffer;->array()[B

    move-result-object v5

    invoke-virtual {v8, v5}, Landroid/hardware/Camera;->addCallbackBuffer([B)V

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    .line 17
    :cond_1
    :try_start_4
    invoke-virtual {v8, v2}, Landroid/hardware/Camera;->setDisplayOrientation(I)V
    :try_end_4
    .catch Ljava/lang/RuntimeException; {:try_start_4 .. :try_end_4} :catch_0

    .line 18
    new-instance v13, Lorg/webrtc/Camera1Session;

    move-object v2, v13

    move-object v3, p1

    move/from16 v4, p2

    move-object/from16 v5, p3

    move-object/from16 v6, p4

    invoke-direct/range {v2 .. v12}, Lorg/webrtc/Camera1Session;-><init>(Lorg/webrtc/CameraSession$b;ZLandroid/content/Context;Lorg/webrtc/u1;ILandroid/hardware/Camera;Landroid/hardware/Camera$CameraInfo;Lorg/webrtc/d0$c;J)V

    invoke-interface {p0, v13}, Lorg/webrtc/CameraSession$a;->a(Lorg/webrtc/CameraSession;)V

    return-void

    :catch_0
    move-exception v0

    move-object v2, v0

    .line 19
    invoke-virtual {v8}, Landroid/hardware/Camera;->release()V

    .line 20
    sget-object v0, Lorg/webrtc/CameraSession$FailureType;->ERROR:Lorg/webrtc/CameraSession$FailureType;

    invoke-virtual {v2}, Ljava/lang/RuntimeException;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p0, v0, v2}, Lorg/webrtc/CameraSession$a;->b(Lorg/webrtc/CameraSession$FailureType;Ljava/lang/String;)V

    return-void

    :catch_1
    move-exception v0

    .line 21
    invoke-virtual {v8}, Landroid/hardware/Camera;->release()V

    .line 22
    sget-object v2, Lorg/webrtc/CameraSession$FailureType;->ERROR:Lorg/webrtc/CameraSession$FailureType;

    invoke-virtual {v0}, Ljava/lang/RuntimeException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, v2, v0}, Lorg/webrtc/CameraSession$a;->b(Lorg/webrtc/CameraSession$FailureType;Ljava/lang/String;)V

    return-void

    :catch_2
    move-exception v0

    goto :goto_1

    :catch_3
    move-exception v0

    .line 23
    :goto_1
    invoke-virtual {v8}, Landroid/hardware/Camera;->release()V

    .line 24
    sget-object v2, Lorg/webrtc/CameraSession$FailureType;->ERROR:Lorg/webrtc/CameraSession$FailureType;

    invoke-virtual {v0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p0, v2, v0}, Lorg/webrtc/CameraSession$a;->b(Lorg/webrtc/CameraSession$FailureType;Ljava/lang/String;)V

    return-void

    :catch_4
    move-exception v0

    move-object v2, v0

    .line 25
    sget-object v0, Lorg/webrtc/CameraSession$FailureType;->ERROR:Lorg/webrtc/CameraSession$FailureType;

    invoke-virtual {v2}, Ljava/lang/RuntimeException;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p0, v0, v2}, Lorg/webrtc/CameraSession$a;->b(Lorg/webrtc/CameraSession$FailureType;Ljava/lang/String;)V

    return-void

    :catch_5
    move-exception v0

    move-object v2, v0

    .line 26
    sget-object v0, Lorg/webrtc/CameraSession$FailureType;->ERROR:Lorg/webrtc/CameraSession$FailureType;

    invoke-virtual {v2}, Ljava/lang/IllegalArgumentException;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-interface {p0, v0, v2}, Lorg/webrtc/CameraSession$a;->b(Lorg/webrtc/CameraSession$FailureType;Ljava/lang/String;)V

    return-void
.end method

.method private static o(Landroid/hardware/Camera$Parameters;III)Lorg/webrtc/d0$c;
    .locals 3

    .line 1
    invoke-virtual {p0}, Landroid/hardware/Camera$Parameters;->getSupportedPreviewFpsRange()Ljava/util/List;

    move-result-object v0

    invoke-static {v0}, Lorg/webrtc/a0;->f(Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Available fps ranges: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Camera1Session"

    invoke-static {v2, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-static {v0, p3}, Lorg/webrtc/d0;->a(Ljava/util/List;I)Lorg/webrtc/d0$c$a;

    move-result-object p3

    .line 4
    invoke-virtual {p0}, Landroid/hardware/Camera$Parameters;->getSupportedPreviewSizes()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lorg/webrtc/a0;->g(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    .line 5
    invoke-static {p0, p1, p2}, Lorg/webrtc/d0;->b(Ljava/util/List;II)Lorg/webrtc/q1;

    move-result-object p0

    .line 6
    sget-object p1, Lorg/webrtc/Camera1Session;->o:Lorg/webrtc/Histogram;

    invoke-static {p1, p0}, Lorg/webrtc/d0;->c(Lorg/webrtc/Histogram;Lorg/webrtc/q1;)V

    .line 7
    new-instance p1, Lorg/webrtc/d0$c;

    iget p2, p0, Lorg/webrtc/q1;->a:I

    iget p0, p0, Lorg/webrtc/q1;->b:I

    invoke-direct {p1, p2, p0, p3}, Lorg/webrtc/d0$c;-><init>(IILorg/webrtc/d0$c$a;)V

    return-object p1
.end method

.method private static p(Landroid/hardware/Camera$Parameters;II)Lorg/webrtc/q1;
    .locals 0

    .line 1
    invoke-virtual {p0}, Landroid/hardware/Camera$Parameters;->getSupportedPictureSizes()Ljava/util/List;

    move-result-object p0

    invoke-static {p0}, Lorg/webrtc/a0;->g(Ljava/util/List;)Ljava/util/List;

    move-result-object p0

    .line 2
    invoke-static {p0, p1, p2}, Lorg/webrtc/d0;->b(Ljava/util/List;II)Lorg/webrtc/q1;

    move-result-object p0

    return-object p0
.end method

.method private q()I
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/Camera1Session;->d:Landroid/content/Context;

    invoke-static {v0}, Lorg/webrtc/f0;->b(Landroid/content/Context;)I

    move-result v0

    .line 2
    iget-object v1, p0, Lorg/webrtc/Camera1Session;->h:Landroid/hardware/Camera$CameraInfo;

    iget v1, v1, Landroid/hardware/Camera$CameraInfo;->facing:I

    if-nez v1, :cond_0

    rsub-int v0, v0, 0x168

    .line 3
    :cond_0
    iget-object v1, p0, Lorg/webrtc/Camera1Session;->h:Landroid/hardware/Camera$CameraInfo;

    iget v1, v1, Landroid/hardware/Camera$CameraInfo;->orientation:I

    add-int/2addr v1, v0

    rem-int/lit16 v1, v1, 0x168

    return v1
.end method

.method private s()V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/Camera1Session;->g:Landroid/hardware/Camera;

    new-instance v1, Lorg/webrtc/Camera1Session$b;

    invoke-direct {v1, p0}, Lorg/webrtc/Camera1Session$b;-><init>(Lorg/webrtc/Camera1Session;)V

    invoke-virtual {v0, v1}, Landroid/hardware/Camera;->setPreviewCallbackWithBuffer(Landroid/hardware/Camera$PreviewCallback;)V

    return-void
.end method

.method private t()V
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/Camera1Session;->e:Lorg/webrtc/u1;

    new-instance v1, Lorg/webrtc/d;

    invoke-direct {v1, p0}, Lorg/webrtc/d;-><init>(Lorg/webrtc/Camera1Session;)V

    invoke-virtual {v0, v1}, Lorg/webrtc/u1;->v(Lorg/webrtc/VideoSink;)V

    return-void
.end method

.method private u()V
    .locals 2

    const-string v0, "Camera1Session"

    const-string v1, "Start capturing"

    .line 1
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->m()V

    .line 3
    sget-object v0, Lorg/webrtc/Camera1Session$SessionState;->RUNNING:Lorg/webrtc/Camera1Session$SessionState;

    iput-object v0, p0, Lorg/webrtc/Camera1Session;->k:Lorg/webrtc/Camera1Session$SessionState;

    .line 4
    iget-object v0, p0, Lorg/webrtc/Camera1Session;->g:Landroid/hardware/Camera;

    new-instance v1, Lorg/webrtc/Camera1Session$a;

    invoke-direct {v1, p0}, Lorg/webrtc/Camera1Session$a;-><init>(Lorg/webrtc/Camera1Session;)V

    invoke-virtual {v0, v1}, Landroid/hardware/Camera;->setErrorCallback(Landroid/hardware/Camera$ErrorCallback;)V

    .line 5
    iget-boolean v0, p0, Lorg/webrtc/Camera1Session;->c:Z

    if-eqz v0, :cond_0

    .line 6
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->t()V

    goto :goto_0

    .line 7
    :cond_0
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->s()V

    .line 8
    :goto_0
    :try_start_0
    iget-object v0, p0, Lorg/webrtc/Camera1Session;->g:Landroid/hardware/Camera;

    invoke-virtual {v0}, Landroid/hardware/Camera;->startPreview()V
    :try_end_0
    .catch Ljava/lang/RuntimeException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 9
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->v()V

    .line 10
    iget-object v1, p0, Lorg/webrtc/Camera1Session;->b:Lorg/webrtc/CameraSession$b;

    invoke-virtual {v0}, Ljava/lang/RuntimeException;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-interface {v1, p0, v0}, Lorg/webrtc/CameraSession$b;->b(Lorg/webrtc/CameraSession;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method private v()V
    .locals 3

    const-string v0, "Camera1Session"

    const-string v1, "Stop internal"

    .line 1
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->m()V

    .line 3
    iget-object v1, p0, Lorg/webrtc/Camera1Session;->k:Lorg/webrtc/Camera1Session$SessionState;

    sget-object v2, Lorg/webrtc/Camera1Session$SessionState;->STOPPED:Lorg/webrtc/Camera1Session$SessionState;

    if-ne v1, v2, :cond_0

    const-string v1, "Camera is already stopped"

    .line 4
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 5
    :cond_0
    iput-object v2, p0, Lorg/webrtc/Camera1Session;->k:Lorg/webrtc/Camera1Session$SessionState;

    .line 6
    iget-object v1, p0, Lorg/webrtc/Camera1Session;->e:Lorg/webrtc/u1;

    invoke-virtual {v1}, Lorg/webrtc/u1;->w()V

    .line 7
    iget-object v1, p0, Lorg/webrtc/Camera1Session;->g:Landroid/hardware/Camera;

    invoke-virtual {v1}, Landroid/hardware/Camera;->stopPreview()V

    .line 8
    iget-object v1, p0, Lorg/webrtc/Camera1Session;->g:Landroid/hardware/Camera;

    invoke-virtual {v1}, Landroid/hardware/Camera;->release()V

    .line 9
    iget-object v1, p0, Lorg/webrtc/Camera1Session;->b:Lorg/webrtc/CameraSession$b;

    invoke-interface {v1, p0}, Lorg/webrtc/CameraSession$b;->a(Lorg/webrtc/CameraSession;)V

    const-string v1, "Stop done"

    .line 10
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private static w(Landroid/hardware/Camera;Landroid/hardware/Camera$Parameters;Lorg/webrtc/d0$c;Lorg/webrtc/q1;Z)V
    .locals 3

    .line 1
    invoke-virtual {p1}, Landroid/hardware/Camera$Parameters;->getSupportedFocusModes()Ljava/util/List;

    move-result-object v0

    .line 2
    iget-object v1, p2, Lorg/webrtc/d0$c;->c:Lorg/webrtc/d0$c$a;

    iget v2, v1, Lorg/webrtc/d0$c$a;->a:I

    iget v1, v1, Lorg/webrtc/d0$c$a;->b:I

    invoke-virtual {p1, v2, v1}, Landroid/hardware/Camera$Parameters;->setPreviewFpsRange(II)V

    .line 3
    iget v1, p2, Lorg/webrtc/d0$c;->a:I

    iget v2, p2, Lorg/webrtc/d0$c;->b:I

    invoke-virtual {p1, v1, v2}, Landroid/hardware/Camera$Parameters;->setPreviewSize(II)V

    .line 4
    iget v1, p3, Lorg/webrtc/q1;->a:I

    iget p3, p3, Lorg/webrtc/q1;->b:I

    invoke-virtual {p1, v1, p3}, Landroid/hardware/Camera$Parameters;->setPictureSize(II)V

    if-nez p4, :cond_0

    .line 5
    invoke-static {p2}, Ljava/util/Objects;->requireNonNull(Ljava/lang/Object;)Ljava/lang/Object;

    const/16 p2, 0x11

    invoke-virtual {p1, p2}, Landroid/hardware/Camera$Parameters;->setPreviewFormat(I)V

    .line 6
    :cond_0
    invoke-virtual {p1}, Landroid/hardware/Camera$Parameters;->isVideoStabilizationSupported()Z

    move-result p2

    if-eqz p2, :cond_1

    const/4 p2, 0x1

    .line 7
    invoke-virtual {p1, p2}, Landroid/hardware/Camera$Parameters;->setVideoStabilization(Z)V

    :cond_1
    if-eqz v0, :cond_2

    const-string p2, "continuous-video"

    .line 8
    invoke-interface {v0, p2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_2

    .line 9
    invoke-virtual {p1, p2}, Landroid/hardware/Camera$Parameters;->setFocusMode(Ljava/lang/String;)V

    .line 10
    :cond_2
    invoke-virtual {p0, p1}, Landroid/hardware/Camera;->setParameters(Landroid/hardware/Camera$Parameters;)V

    return-void
.end method


# virtual methods
.method public synthetic r(Lorg/webrtc/VideoFrame;)V
    .locals 6

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->m()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/Camera1Session;->k:Lorg/webrtc/Camera1Session$SessionState;

    sget-object v1, Lorg/webrtc/Camera1Session$SessionState;->RUNNING:Lorg/webrtc/Camera1Session$SessionState;

    if-eq v0, v1, :cond_0

    const-string p1, "Camera1Session"

    const-string v0, "Texture frame captured but camera is no longer running."

    .line 3
    invoke-static {p1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 4
    :cond_0
    iget-boolean v0, p0, Lorg/webrtc/Camera1Session;->l:Z

    const/4 v1, 0x1

    if-nez v0, :cond_1

    .line 5
    sget-object v0, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    .line 6
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v2

    iget-wide v4, p0, Lorg/webrtc/Camera1Session;->j:J

    sub-long/2addr v2, v4

    invoke-virtual {v0, v2, v3}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v2

    long-to-int v0, v2

    .line 7
    sget-object v2, Lorg/webrtc/Camera1Session;->m:Lorg/webrtc/Histogram;

    invoke-virtual {v2, v0}, Lorg/webrtc/Histogram;->a(I)V

    .line 8
    iput-boolean v1, p0, Lorg/webrtc/Camera1Session;->l:Z

    .line 9
    :cond_1
    new-instance v0, Lorg/webrtc/VideoFrame;

    .line 10
    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v2

    check-cast v2, Lorg/webrtc/v1;

    iget-object v3, p0, Lorg/webrtc/Camera1Session;->h:Landroid/hardware/Camera$CameraInfo;

    iget v3, v3, Landroid/hardware/Camera$CameraInfo;->facing:I

    const/4 v4, 0x0

    if-ne v3, v1, :cond_2

    goto :goto_0

    :cond_2
    const/4 v1, 0x0

    .line 11
    :goto_0
    invoke-static {v2, v1, v4}, Lorg/webrtc/f0;->a(Lorg/webrtc/v1;ZI)Lorg/webrtc/VideoFrame$TextureBuffer;

    move-result-object v1

    .line 12
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->q()I

    move-result v2

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->e()J

    move-result-wide v3

    invoke-direct {v0, v1, v2, v3, v4}, Lorg/webrtc/VideoFrame;-><init>(Lorg/webrtc/VideoFrame$Buffer;IJ)V

    .line 13
    iget-object p1, p0, Lorg/webrtc/Camera1Session;->b:Lorg/webrtc/CameraSession$b;

    invoke-interface {p1, p0, v0}, Lorg/webrtc/CameraSession$b;->e(Lorg/webrtc/CameraSession;Lorg/webrtc/VideoFrame;)V

    .line 14
    invoke-virtual {v0}, Lorg/webrtc/VideoFrame;->f()V

    return-void
.end method

.method public stop()V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Stop camera1 session on camera "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lorg/webrtc/Camera1Session;->f:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Camera1Session"

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->m()V

    .line 3
    iget-object v0, p0, Lorg/webrtc/Camera1Session;->k:Lorg/webrtc/Camera1Session$SessionState;

    sget-object v1, Lorg/webrtc/Camera1Session$SessionState;->STOPPED:Lorg/webrtc/Camera1Session$SessionState;

    if-eq v0, v1, :cond_0

    .line 4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    .line 5
    invoke-direct {p0}, Lorg/webrtc/Camera1Session;->v()V

    .line 6
    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3

    sub-long/2addr v3, v0

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    long-to-int v1, v0

    .line 7
    sget-object v0, Lorg/webrtc/Camera1Session;->n:Lorg/webrtc/Histogram;

    invoke-virtual {v0, v1}, Lorg/webrtc/Histogram;->a(I)V

    :cond_0
    return-void
.end method

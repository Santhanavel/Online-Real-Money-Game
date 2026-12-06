.class Lorg/webrtc/Camera2Session;
.super Ljava/lang/Object;
.source "Camera2Session.java"

# interfaces
.implements Lorg/webrtc/CameraSession;


# annotations
.annotation build Landroid/annotation/TargetApi;
    value = 0x15
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lorg/webrtc/Camera2Session$b;,
        Lorg/webrtc/Camera2Session$d;,
        Lorg/webrtc/Camera2Session$c;,
        Lorg/webrtc/Camera2Session$SessionState;
    }
.end annotation


# static fields
.field private static final v:Lorg/webrtc/Histogram;

.field private static final w:Lorg/webrtc/Histogram;

.field private static final x:Lorg/webrtc/Histogram;


# instance fields
.field private final a:Landroid/os/Handler;

.field private final b:Lorg/webrtc/CameraSession$a;

.field private final c:Lorg/webrtc/CameraSession$b;

.field private final d:Landroid/content/Context;

.field private final e:Landroid/hardware/camera2/CameraManager;

.field private final f:Lorg/webrtc/u1;

.field private final g:Ljava/lang/String;

.field private final h:I

.field private final i:I

.field private final j:I

.field private k:Landroid/hardware/camera2/CameraCharacteristics;

.field private l:I

.field private m:Z

.field private n:I

.field private o:Lorg/webrtc/d0$c;

.field private p:Landroid/hardware/camera2/CameraDevice;

.field private q:Landroid/view/Surface;

.field private r:Landroid/hardware/camera2/CameraCaptureSession;

.field private s:Lorg/webrtc/Camera2Session$SessionState;

.field private t:Z

.field private final u:J


# direct methods
.method static constructor <clinit>()V
    .locals 4

    const-string v0, "WebRTC.Android.Camera2.StartTimeMs"

    const/4 v1, 0x1

    const/16 v2, 0x2710

    const/16 v3, 0x32

    .line 1
    invoke-static {v0, v1, v2, v3}, Lorg/webrtc/Histogram;->b(Ljava/lang/String;III)Lorg/webrtc/Histogram;

    move-result-object v0

    sput-object v0, Lorg/webrtc/Camera2Session;->v:Lorg/webrtc/Histogram;

    const-string v0, "WebRTC.Android.Camera2.StopTimeMs"

    .line 2
    invoke-static {v0, v1, v2, v3}, Lorg/webrtc/Histogram;->b(Ljava/lang/String;III)Lorg/webrtc/Histogram;

    move-result-object v0

    sput-object v0, Lorg/webrtc/Camera2Session;->w:Lorg/webrtc/Histogram;

    .line 3
    sget-object v0, Lorg/webrtc/d0;->a:Ljava/util/ArrayList;

    .line 4
    invoke-virtual {v0}, Ljava/util/ArrayList;->size()I

    move-result v0

    const-string v1, "WebRTC.Android.Camera2.Resolution"

    .line 5
    invoke-static {v1, v0}, Lorg/webrtc/Histogram;->c(Ljava/lang/String;I)Lorg/webrtc/Histogram;

    move-result-object v0

    sput-object v0, Lorg/webrtc/Camera2Session;->x:Lorg/webrtc/Histogram;

    return-void
.end method

.method private constructor <init>(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;Landroid/content/Context;Landroid/hardware/camera2/CameraManager;Lorg/webrtc/u1;Ljava/lang/String;III)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    sget-object v0, Lorg/webrtc/Camera2Session$SessionState;->RUNNING:Lorg/webrtc/Camera2Session$SessionState;

    iput-object v0, p0, Lorg/webrtc/Camera2Session;->s:Lorg/webrtc/Camera2Session$SessionState;

    .line 3
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Create new camera2 session on camera "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Camera2Session"

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    iput-wide v0, p0, Lorg/webrtc/Camera2Session;->u:J

    .line 5
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    iput-object v0, p0, Lorg/webrtc/Camera2Session;->a:Landroid/os/Handler;

    .line 6
    iput-object p1, p0, Lorg/webrtc/Camera2Session;->b:Lorg/webrtc/CameraSession$a;

    .line 7
    iput-object p2, p0, Lorg/webrtc/Camera2Session;->c:Lorg/webrtc/CameraSession$b;

    .line 8
    iput-object p3, p0, Lorg/webrtc/Camera2Session;->d:Landroid/content/Context;

    .line 9
    iput-object p4, p0, Lorg/webrtc/Camera2Session;->e:Landroid/hardware/camera2/CameraManager;

    .line 10
    iput-object p5, p0, Lorg/webrtc/Camera2Session;->f:Lorg/webrtc/u1;

    .line 11
    iput-object p6, p0, Lorg/webrtc/Camera2Session;->g:Ljava/lang/String;

    .line 12
    iput p7, p0, Lorg/webrtc/Camera2Session;->h:I

    .line 13
    iput p8, p0, Lorg/webrtc/Camera2Session;->i:I

    .line 14
    iput p9, p0, Lorg/webrtc/Camera2Session;->j:I

    .line 15
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->F()V

    return-void
.end method

.method public static A(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;Landroid/content/Context;Landroid/hardware/camera2/CameraManager;Lorg/webrtc/u1;Ljava/lang/String;III)V
    .locals 10

    .line 1
    new-instance v0, Lorg/webrtc/Camera2Session;

    move-object v1, p0

    move-object v2, p1

    move-object v3, p2

    move-object v4, p3

    move-object v5, p4

    move-object v6, p5

    move/from16 v7, p6

    move/from16 v8, p7

    move/from16 v9, p8

    invoke-direct/range {v0 .. v9}, Lorg/webrtc/Camera2Session;-><init>(Lorg/webrtc/CameraSession$a;Lorg/webrtc/CameraSession$b;Landroid/content/Context;Landroid/hardware/camera2/CameraManager;Lorg/webrtc/u1;Ljava/lang/String;III)V

    return-void
.end method

.method private B()V
    .locals 5

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->z()V

    .line 2
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->k:Landroid/hardware/camera2/CameraCharacteristics;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->CONTROL_AE_AVAILABLE_TARGET_FPS_RANGES:Landroid/hardware/camera2/CameraCharacteristics$Key;

    .line 3
    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Landroid/util/Range;

    .line 4
    invoke-static {v0}, Lorg/webrtc/c0;->i([Landroid/util/Range;)I

    move-result v1

    iput v1, p0, Lorg/webrtc/Camera2Session;->n:I

    .line 5
    invoke-static {v0, v1}, Lorg/webrtc/c0;->f([Landroid/util/Range;I)Ljava/util/List;

    move-result-object v0

    .line 6
    iget-object v1, p0, Lorg/webrtc/Camera2Session;->k:Landroid/hardware/camera2/CameraCharacteristics;

    invoke-static {v1}, Lorg/webrtc/c0;->l(Landroid/hardware/camera2/CameraCharacteristics;)Ljava/util/List;

    move-result-object v1

    .line 7
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Available preview sizes: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "Camera2Session"

    invoke-static {v3, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Available fps ranges: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    .line 10
    :cond_0
    iget v2, p0, Lorg/webrtc/Camera2Session;->j:I

    .line 11
    invoke-static {v0, v2}, Lorg/webrtc/d0;->a(Ljava/util/List;I)Lorg/webrtc/d0$c$a;

    move-result-object v0

    .line 12
    iget v2, p0, Lorg/webrtc/Camera2Session;->h:I

    iget v4, p0, Lorg/webrtc/Camera2Session;->i:I

    invoke-static {v1, v2, v4}, Lorg/webrtc/d0;->b(Ljava/util/List;II)Lorg/webrtc/q1;

    move-result-object v1

    .line 13
    sget-object v2, Lorg/webrtc/Camera2Session;->x:Lorg/webrtc/Histogram;

    invoke-static {v2, v1}, Lorg/webrtc/d0;->c(Lorg/webrtc/Histogram;Lorg/webrtc/q1;)V

    .line 14
    new-instance v2, Lorg/webrtc/d0$c;

    iget v4, v1, Lorg/webrtc/q1;->a:I

    iget v1, v1, Lorg/webrtc/q1;->b:I

    invoke-direct {v2, v4, v1, v0}, Lorg/webrtc/d0$c;-><init>(IILorg/webrtc/d0$c$a;)V

    iput-object v2, p0, Lorg/webrtc/Camera2Session;->o:Lorg/webrtc/d0$c;

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Using capture format: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/webrtc/Camera2Session;->o:Lorg/webrtc/d0$c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v3, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_1
    :goto_0
    const-string v0, "No supported capture formats."

    .line 16
    invoke-direct {p0, v0}, Lorg/webrtc/Camera2Session;->E(Ljava/lang/String;)V

    return-void
.end method

.method private C()I
    .locals 2

    .line 1
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->d:Landroid/content/Context;

    invoke-static {v0}, Lorg/webrtc/f0;->b(Landroid/content/Context;)I

    move-result v0

    .line 2
    iget-boolean v1, p0, Lorg/webrtc/Camera2Session;->m:Z

    if-nez v1, :cond_0

    rsub-int v0, v0, 0x168

    .line 3
    :cond_0
    iget v1, p0, Lorg/webrtc/Camera2Session;->l:I

    add-int/2addr v1, v0

    rem-int/lit16 v1, v1, 0x168

    return v1
.end method

.method private D()V
    .locals 4

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->z()V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Opening camera "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/webrtc/Camera2Session;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Camera2Session"

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->c:Lorg/webrtc/CameraSession$b;

    invoke-interface {v0}, Lorg/webrtc/CameraSession$b;->d()V

    .line 4
    :try_start_0
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->e:Landroid/hardware/camera2/CameraManager;

    iget-object v1, p0, Lorg/webrtc/Camera2Session;->g:Ljava/lang/String;

    new-instance v2, Lorg/webrtc/Camera2Session$c;

    const/4 v3, 0x0

    invoke-direct {v2, p0, v3}, Lorg/webrtc/Camera2Session$c;-><init>(Lorg/webrtc/Camera2Session;Lorg/webrtc/Camera2Session$a;)V

    iget-object v3, p0, Lorg/webrtc/Camera2Session;->a:Landroid/os/Handler;

    invoke-virtual {v0, v1, v2, v3}, Landroid/hardware/camera2/CameraManager;->openCamera(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V
    :try_end_0
    .catch Landroid/hardware/camera2/CameraAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception v0

    goto :goto_0

    :catch_1
    move-exception v0

    .line 5
    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Failed to open camera: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/webrtc/Camera2Session;->E(Ljava/lang/String;)V

    return-void
.end method

.method private E(Ljava/lang/String;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->z()V

    .line 2
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Error: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Camera2Session"

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->r:Landroid/hardware/camera2/CameraCaptureSession;

    if-nez v0, :cond_0

    iget-object v0, p0, Lorg/webrtc/Camera2Session;->s:Lorg/webrtc/Camera2Session$SessionState;

    sget-object v1, Lorg/webrtc/Camera2Session$SessionState;->STOPPED:Lorg/webrtc/Camera2Session$SessionState;

    if-eq v0, v1, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    .line 4
    :goto_0
    sget-object v1, Lorg/webrtc/Camera2Session$SessionState;->STOPPED:Lorg/webrtc/Camera2Session$SessionState;

    iput-object v1, p0, Lorg/webrtc/Camera2Session;->s:Lorg/webrtc/Camera2Session$SessionState;

    .line 5
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->G()V

    if-eqz v0, :cond_1

    .line 6
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->b:Lorg/webrtc/CameraSession$a;

    sget-object v1, Lorg/webrtc/CameraSession$FailureType;->ERROR:Lorg/webrtc/CameraSession$FailureType;

    invoke-interface {v0, v1, p1}, Lorg/webrtc/CameraSession$a;->b(Lorg/webrtc/CameraSession$FailureType;Ljava/lang/String;)V

    goto :goto_1

    .line 7
    :cond_1
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->c:Lorg/webrtc/CameraSession$b;

    invoke-interface {v0, p0, p1}, Lorg/webrtc/CameraSession$b;->b(Lorg/webrtc/CameraSession;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method private F()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->z()V

    const-string v0, "Camera2Session"

    const-string v1, "start"

    .line 2
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    :try_start_0
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->e:Landroid/hardware/camera2/CameraManager;

    iget-object v1, p0, Lorg/webrtc/Camera2Session;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraManager;->getCameraCharacteristics(Ljava/lang/String;)Landroid/hardware/camera2/CameraCharacteristics;

    move-result-object v0

    iput-object v0, p0, Lorg/webrtc/Camera2Session;->k:Landroid/hardware/camera2/CameraCharacteristics;
    :try_end_0
    .catch Landroid/hardware/camera2/CameraAccessException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/IllegalArgumentException; {:try_start_0 .. :try_end_0} :catch_0

    .line 4
    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->SENSOR_ORIENTATION:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iput v0, p0, Lorg/webrtc/Camera2Session;->l:I

    .line 5
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->k:Landroid/hardware/camera2/CameraCharacteristics;

    sget-object v1, Landroid/hardware/camera2/CameraCharacteristics;->LENS_FACING:Landroid/hardware/camera2/CameraCharacteristics$Key;

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraCharacteristics;->get(Landroid/hardware/camera2/CameraCharacteristics$Key;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Integer;

    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-nez v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    iput-boolean v0, p0, Lorg/webrtc/Camera2Session;->m:Z

    .line 6
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->B()V

    .line 7
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->o:Lorg/webrtc/d0$c;

    if-nez v0, :cond_1

    return-void

    .line 8
    :cond_1
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->D()V

    return-void

    :catch_0
    move-exception v0

    goto :goto_1

    :catch_1
    move-exception v0

    .line 9
    :goto_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "getCameraCharacteristics(): "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, v0}, Lorg/webrtc/Camera2Session;->E(Ljava/lang/String;)V

    return-void
.end method

.method private G()V
    .locals 3

    const-string v0, "Camera2Session"

    const-string v1, "Stop internal"

    .line 1
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->z()V

    .line 3
    iget-object v1, p0, Lorg/webrtc/Camera2Session;->f:Lorg/webrtc/u1;

    invoke-virtual {v1}, Lorg/webrtc/u1;->w()V

    .line 4
    iget-object v1, p0, Lorg/webrtc/Camera2Session;->r:Landroid/hardware/camera2/CameraCaptureSession;

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 5
    invoke-virtual {v1}, Landroid/hardware/camera2/CameraCaptureSession;->close()V

    .line 6
    iput-object v2, p0, Lorg/webrtc/Camera2Session;->r:Landroid/hardware/camera2/CameraCaptureSession;

    .line 7
    :cond_0
    iget-object v1, p0, Lorg/webrtc/Camera2Session;->q:Landroid/view/Surface;

    if-eqz v1, :cond_1

    .line 8
    invoke-virtual {v1}, Landroid/view/Surface;->release()V

    .line 9
    iput-object v2, p0, Lorg/webrtc/Camera2Session;->q:Landroid/view/Surface;

    .line 10
    :cond_1
    iget-object v1, p0, Lorg/webrtc/Camera2Session;->p:Landroid/hardware/camera2/CameraDevice;

    if-eqz v1, :cond_2

    .line 11
    invoke-virtual {v1}, Landroid/hardware/camera2/CameraDevice;->close()V

    .line 12
    iput-object v2, p0, Lorg/webrtc/Camera2Session;->p:Landroid/hardware/camera2/CameraDevice;

    :cond_2
    const-string v1, "Stop done"

    .line 13
    invoke-static {v0, v1}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic a(Lorg/webrtc/Camera2Session;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->z()V

    return-void
.end method

.method static synthetic b(Lorg/webrtc/Camera2Session;)Landroid/hardware/camera2/CameraCaptureSession;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->r:Landroid/hardware/camera2/CameraCaptureSession;

    return-object p0
.end method

.method static synthetic c(Lorg/webrtc/Camera2Session;)Landroid/view/Surface;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->q:Landroid/view/Surface;

    return-object p0
.end method

.method static synthetic d(Lorg/webrtc/Camera2Session;Landroid/view/Surface;)Landroid/view/Surface;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/Camera2Session;->q:Landroid/view/Surface;

    return-object p1
.end method

.method static synthetic e(Lorg/webrtc/Camera2Session;Landroid/hardware/camera2/CameraCaptureSession;)Landroid/hardware/camera2/CameraCaptureSession;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/Camera2Session;->r:Landroid/hardware/camera2/CameraCaptureSession;

    return-object p1
.end method

.method static synthetic f(Lorg/webrtc/Camera2Session;)Landroid/os/Handler;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->a:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic g(Lorg/webrtc/Camera2Session;)I
    .locals 0

    .line 1
    iget p0, p0, Lorg/webrtc/Camera2Session;->n:I

    return p0
.end method

.method static synthetic h(Lorg/webrtc/Camera2Session;)Landroid/hardware/camera2/CameraCharacteristics;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->k:Landroid/hardware/camera2/CameraCharacteristics;

    return-object p0
.end method

.method static synthetic i(Lorg/webrtc/Camera2Session;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lorg/webrtc/Camera2Session;->t:Z

    return p0
.end method

.method static synthetic j(Lorg/webrtc/Camera2Session;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lorg/webrtc/Camera2Session;->t:Z

    return p1
.end method

.method static synthetic k(Lorg/webrtc/Camera2Session;)J
    .locals 2

    .line 1
    iget-wide v0, p0, Lorg/webrtc/Camera2Session;->u:J

    return-wide v0
.end method

.method static synthetic l()Lorg/webrtc/Histogram;
    .locals 1

    .line 1
    sget-object v0, Lorg/webrtc/Camera2Session;->v:Lorg/webrtc/Histogram;

    return-object v0
.end method

.method static synthetic m(Lorg/webrtc/Camera2Session;)Z
    .locals 0

    .line 1
    iget-boolean p0, p0, Lorg/webrtc/Camera2Session;->m:Z

    return p0
.end method

.method static synthetic n(Lorg/webrtc/Camera2Session;)Lorg/webrtc/Camera2Session$SessionState;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->s:Lorg/webrtc/Camera2Session$SessionState;

    return-object p0
.end method

.method static synthetic o(Lorg/webrtc/Camera2Session;)I
    .locals 0

    .line 1
    iget p0, p0, Lorg/webrtc/Camera2Session;->l:I

    return p0
.end method

.method static synthetic p(Lorg/webrtc/Camera2Session;Lorg/webrtc/Camera2Session$SessionState;)Lorg/webrtc/Camera2Session$SessionState;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/Camera2Session;->s:Lorg/webrtc/Camera2Session$SessionState;

    return-object p1
.end method

.method static synthetic q(Lorg/webrtc/Camera2Session;)I
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->C()I

    move-result p0

    return p0
.end method

.method static synthetic r(Lorg/webrtc/Camera2Session;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->G()V

    return-void
.end method

.method static synthetic s(Lorg/webrtc/Camera2Session;)Lorg/webrtc/CameraSession$a;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->b:Lorg/webrtc/CameraSession$a;

    return-object p0
.end method

.method static synthetic t(Lorg/webrtc/Camera2Session;)Lorg/webrtc/CameraSession$b;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->c:Lorg/webrtc/CameraSession$b;

    return-object p0
.end method

.method static synthetic u(Lorg/webrtc/Camera2Session;Ljava/lang/String;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lorg/webrtc/Camera2Session;->E(Ljava/lang/String;)V

    return-void
.end method

.method static synthetic v(Lorg/webrtc/Camera2Session;)Landroid/hardware/camera2/CameraDevice;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->p:Landroid/hardware/camera2/CameraDevice;

    return-object p0
.end method

.method static synthetic w(Lorg/webrtc/Camera2Session;Landroid/hardware/camera2/CameraDevice;)Landroid/hardware/camera2/CameraDevice;
    .locals 0

    .line 1
    iput-object p1, p0, Lorg/webrtc/Camera2Session;->p:Landroid/hardware/camera2/CameraDevice;

    return-object p1
.end method

.method static synthetic x(Lorg/webrtc/Camera2Session;)Lorg/webrtc/d0$c;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->o:Lorg/webrtc/d0$c;

    return-object p0
.end method

.method static synthetic y(Lorg/webrtc/Camera2Session;)Lorg/webrtc/u1;
    .locals 0

    .line 1
    iget-object p0, p0, Lorg/webrtc/Camera2Session;->f:Lorg/webrtc/u1;

    return-object p0
.end method

.method private z()V
    .locals 2

    .line 1
    invoke-static {}, Ljava/lang/Thread;->currentThread()Ljava/lang/Thread;

    move-result-object v0

    iget-object v1, p0, Lorg/webrtc/Camera2Session;->a:Landroid/os/Handler;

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


# virtual methods
.method public stop()V
    .locals 5

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Stop camera2 session on camera "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lorg/webrtc/Camera2Session;->g:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Camera2Session"

    invoke-static {v1, v0}, Lorg/webrtc/Logging;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->z()V

    .line 3
    iget-object v0, p0, Lorg/webrtc/Camera2Session;->s:Lorg/webrtc/Camera2Session$SessionState;

    sget-object v1, Lorg/webrtc/Camera2Session$SessionState;->STOPPED:Lorg/webrtc/Camera2Session$SessionState;

    if-eq v0, v1, :cond_0

    .line 4
    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v0

    .line 5
    sget-object v2, Lorg/webrtc/Camera2Session$SessionState;->STOPPED:Lorg/webrtc/Camera2Session$SessionState;

    iput-object v2, p0, Lorg/webrtc/Camera2Session;->s:Lorg/webrtc/Camera2Session$SessionState;

    .line 6
    invoke-direct {p0}, Lorg/webrtc/Camera2Session;->G()V

    .line 7
    sget-object v2, Ljava/util/concurrent/TimeUnit;->NANOSECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {}, Ljava/lang/System;->nanoTime()J

    move-result-wide v3

    sub-long/2addr v3, v0

    invoke-virtual {v2, v3, v4}, Ljava/util/concurrent/TimeUnit;->toMillis(J)J

    move-result-wide v0

    long-to-int v1, v0

    .line 8
    sget-object v0, Lorg/webrtc/Camera2Session;->w:Lorg/webrtc/Histogram;

    invoke-virtual {v0, v1}, Lorg/webrtc/Histogram;->a(I)V

    :cond_0
    return-void
.end method

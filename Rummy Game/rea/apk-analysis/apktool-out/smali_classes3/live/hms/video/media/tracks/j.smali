.class public final Llive/hms/video/media/tracks/j;
.super Ljava/lang/Object;
.source "HMSVideoCapturer.kt"

# interfaces
.implements Llive/hms/video/media/tracks/b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/media/tracks/j$b;
    }
.end annotation


# instance fields
.field private a:Lorg/webrtc/b2;

.field private b:Llive/hms/video/media/settings/HMSVideoTrackSettings;

.field private final c:Llive/hms/video/b/c;

.field private final d:Lorg/webrtc/g0;

.field private final e:Lorg/webrtc/u1;

.field private final f:Lorg/webrtc/e0;

.field private g:Ljava/lang/String;

.field private h:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lorg/webrtc/b2;Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/b/c;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settings"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsEventsService"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Llive/hms/video/media/tracks/j;->a:Lorg/webrtc/b2;

    .line 3
    iput-object p3, p0, Llive/hms/video/media/tracks/j;->b:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 4
    iput-object p4, p0, Llive/hms/video/media/tracks/j;->c:Llive/hms/video/b/c;

    .line 5
    sget-object p2, Llive/hms/video/utils/r;->a:Llive/hms/video/utils/r;

    invoke-virtual {p2}, Llive/hms/video/utils/r;->a()Lorg/webrtc/m0$b;

    move-result-object p2

    const-string p3, "local-camera-capturer-thread"

    .line 6
    invoke-static {p3, p2}, Lorg/webrtc/u1;->i(Ljava/lang/String;Lorg/webrtc/m0$b;)Lorg/webrtc/u1;

    move-result-object p2

    const-string p3, "create(\n    LOCAL_CAMERA_CAPTURER_THREAD,\n    SharedEglContext.context\n  )"

    invoke-static {p2, p3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Llive/hms/video/media/tracks/j;->e:Lorg/webrtc/u1;

    .line 7
    invoke-static {p1}, Lorg/webrtc/c0;->m(Landroid/content/Context;)Z

    move-result p2

    if-eqz p2, :cond_0

    .line 8
    new-instance p2, Llive/hms/video/utils/m;

    invoke-direct {p2, p1}, Llive/hms/video/utils/m;-><init>(Landroid/content/Context;)V

    goto :goto_0

    .line 9
    :cond_0
    new-instance p2, Lorg/webrtc/a0;

    const/4 p3, 0x0

    invoke-direct {p2, p3}, Lorg/webrtc/a0;-><init>(Z)V

    .line 10
    :goto_0
    iput-object p2, p0, Llive/hms/video/media/tracks/j;->f:Lorg/webrtc/e0;

    const/4 p2, 0x0

    const/4 p3, 0x1

    .line 11
    invoke-static {p0, p2, p3, p2}, Llive/hms/video/media/tracks/j;->d(Llive/hms/video/media/tracks/j;Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    const-string p4, "getDeviceId()"

    invoke-static {p2, p4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    .line 12
    iget-object p4, p0, Llive/hms/video/media/tracks/j;->f:Lorg/webrtc/e0;

    invoke-interface {p4, p2}, Lorg/webrtc/e0;->d(Ljava/lang/String;)Z

    move-result p2

    if-ne p2, p3, :cond_1

    .line 13
    sget-object p2, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;->FRONT:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    goto :goto_1

    :cond_1
    if-nez p2, :cond_2

    .line 14
    sget-object p2, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;->BACK:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    .line 15
    :goto_1
    iput-object p2, p0, Llive/hms/video/media/tracks/j;->h:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    .line 16
    iget-object p2, p0, Llive/hms/video/media/tracks/j;->f:Lorg/webrtc/e0;

    .line 17
    iget-object p3, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    .line 18
    new-instance p4, Llive/hms/video/media/tracks/j$a;

    invoke-direct {p4, p0}, Llive/hms/video/media/tracks/j$a;-><init>(Llive/hms/video/media/tracks/j;)V

    .line 19
    invoke-interface {p2, p3, p4}, Lorg/webrtc/e0;->b(Ljava/lang/String;Lorg/webrtc/g0$a;)Lorg/webrtc/g0;

    move-result-object p2

    const-string p3, "enumerator.createCapturer(\n      currentCameraDeviceId,\n      object : CameraVideoCapturer.CameraEventsHandler {\n        val logPrefix = \"DeviceName=$currentCameraDeviceId CameraVideoCapturer.CameraEventsHandler.\"\n\n        override fun onCameraError(errorDescription: String?) {\n          // TODO: Raise an error?\n          HMSLogger.e(TAG, \"${logPrefix}onCameraError: $errorDescription\")\n        }\n\n        override fun onCameraDisconnected() {\n          HMSLogger.d(TAG, \"${logPrefix}onCameraDisconnected\")\n        }\n\n        override fun onCameraFreezed(errorDescription: String?) {\n          HMSLogger.d(TAG, \"${logPrefix}onCameraFreezed: $errorDescription\")\n        }\n\n        override fun onCameraOpening(cameraName: String?) {\n          HMSLogger.d(TAG, \"${logPrefix}onCameraOpening: $cameraName\")\n        }\n\n        override fun onFirstFrameAvailable() {\n          HMSLogger.d(TAG, \"${logPrefix}onFirstFrameAvailable\")\n        }\n\n        override fun onCameraClosed() {\n          HMSLogger.d(TAG, \"${logPrefix}onCameraClosed\")\n        }\n      })"

    invoke-static {p2, p3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p2, p0, Llive/hms/video/media/tracks/j;->d:Lorg/webrtc/g0;

    .line 20
    iget-object p3, p0, Llive/hms/video/media/tracks/j;->e:Lorg/webrtc/u1;

    .line 21
    iget-object p4, p0, Llive/hms/video/media/tracks/j;->a:Lorg/webrtc/b2;

    invoke-virtual {p4}, Lorg/webrtc/b2;->h()Lorg/webrtc/h0;

    move-result-object p4

    .line 22
    invoke-interface {p2, p3, p1, p4}, Lorg/webrtc/x1;->f(Lorg/webrtc/u1;Landroid/content/Context;Lorg/webrtc/h0;)V

    return-void

    .line 23
    :cond_2
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.method public static final synthetic a(Llive/hms/video/media/tracks/j;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    return-object p0
.end method

.method private final b()Lkotlin/k;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/k<",
            "Lorg/webrtc/q1;",
            "Lorg/webrtc/d0$c$a;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 3
    iget-object v2, p0, Llive/hms/video/media/tracks/j;->f:Lorg/webrtc/e0;

    iget-object v3, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    invoke-interface {v2, v3}, Lorg/webrtc/e0;->c(Ljava/lang/String;)Ljava/util/List;

    move-result-object v2

    const-string v3, "enumerator.getSupportedFormats(currentCameraDeviceId)"

    invoke-static {v2, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lorg/webrtc/d0$c;

    .line 5
    new-instance v4, Lorg/webrtc/q1;

    iget v5, v3, Lorg/webrtc/d0$c;->a:I

    iget v6, v3, Lorg/webrtc/d0$c;->b:I

    invoke-direct {v4, v5, v6}, Lorg/webrtc/q1;-><init>(II)V

    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    new-instance v4, Lorg/webrtc/d0$c$a;

    .line 7
    iget-object v3, v3, Lorg/webrtc/d0$c;->c:Lorg/webrtc/d0$c$a;

    iget v5, v3, Lorg/webrtc/d0$c$a;->a:I

    .line 8
    iget v3, v3, Lorg/webrtc/d0$c$a;->b:I

    .line 9
    invoke-direct {v4, v5, v3}, Lorg/webrtc/d0$c$a;-><init>(II)V

    .line 10
    invoke-virtual {v1, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 11
    :cond_0
    invoke-virtual {v0}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    invoke-virtual {v1}, Ljava/util/ArrayList;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    .line 12
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "[Device="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v4, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, "] Supported Sizes: "

    invoke-virtual {v2, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v4, "HMSVideoCapturer"

    invoke-static {v4, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v5, "] Supported FrameRate Ranges: "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v4, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    iget-object v2, p0, Llive/hms/video/media/tracks/j;->b:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    invoke-virtual {v2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->f()Llive/hms/video/media/settings/f;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/media/settings/f;->b()I

    move-result v2

    .line 15
    iget-object v5, p0, Llive/hms/video/media/tracks/j;->b:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    invoke-virtual {v5}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->f()Llive/hms/video/media/settings/f;

    move-result-object v5

    invoke-virtual {v5}, Llive/hms/video/media/settings/f;->a()I

    move-result v5

    .line 16
    invoke-static {v0, v2, v5}, Lorg/webrtc/d0;->b(Ljava/util/List;II)Lorg/webrtc/q1;

    move-result-object v0

    .line 17
    iget-object v2, p0, Llive/hms/video/media/tracks/j;->b:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    invoke-virtual {v2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e()I

    move-result v2

    .line 18
    invoke-static {v1, v2}, Lorg/webrtc/d0;->a(Ljava/util/List;I)Lorg/webrtc/d0$c$a;

    move-result-object v1

    .line 19
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v3, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "] Using Size="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " FrameRate Range="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    .line 20
    invoke-static {v4, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 21
    new-instance v2, Lkotlin/k;

    invoke-direct {v2, v0, v1}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    return-object v2

    .line 22
    :cond_1
    sget-object v3, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 23
    sget-object v4, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    .line 24
    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Camera occupied. Sizes was "

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " and fpsRanges are "

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v0, " both must be non-empty."

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x38

    const/4 v11, 0x0

    const-string v5, "camera"

    .line 25
    invoke-static/range {v3 .. v11}, Llive/hms/video/error/ErrorFactory$c;->b(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v0

    .line 26
    iget-object v1, p0, Llive/hms/video/media/tracks/j;->c:Llive/hms/video/b/c;

    sget-object v2, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v2, v0}, Llive/hms/video/b/b;->p(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object v2

    invoke-virtual {v1, v2}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 27
    invoke-virtual {v1}, Llive/hms/video/b/c;->d()V

    .line 28
    throw v0
.end method

.method public static synthetic d(Llive/hms/video/media/tracks/j;Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;ILjava/lang/Object;)Ljava/lang/String;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    .line 1
    iget-object p1, p0, Llive/hms/video/media/tracks/j;->b:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->b()Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    move-result-object p1

    :cond_0
    invoke-virtual {p0, p1}, Llive/hms/video/media/tracks/j;->c(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final c(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;)Ljava/lang/String;
    .locals 11

    const-string v0, "face"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :try_start_0
    iget-object v0, p0, Llive/hms/video/media/tracks/j;->f:Lorg/webrtc/e0;

    invoke-interface {v0}, Lorg/webrtc/e0;->a()[Ljava/lang/String;

    move-result-object v0

    const-string v1, "enumerator.deviceNames"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x0

    .line 2
    array-length v2, v0

    :cond_0
    if-ge v1, v2, :cond_3

    aget-object v3, v0, v1

    add-int/lit8 v1, v1, 0x1

    .line 3
    sget-object v4, Llive/hms/video/media/tracks/j$b;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v5

    aget v4, v4, v5

    const/4 v5, 0x1

    if-eq v4, v5, :cond_2

    const/4 v5, 0x2

    if-ne v4, v5, :cond_1

    .line 4
    iget-object v4, p0, Llive/hms/video/media/tracks/j;->f:Lorg/webrtc/e0;

    invoke-interface {v4, v3}, Lorg/webrtc/e0;->e(Ljava/lang/String;)Z

    move-result v4

    goto :goto_0

    :cond_1
    new-instance v0, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {v0}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw v0

    .line 5
    :cond_2
    iget-object v4, p0, Llive/hms/video/media/tracks/j;->f:Lorg/webrtc/e0;

    invoke-interface {v4, v3}, Lorg/webrtc/e0;->d(Ljava/lang/String;)Z

    move-result v4

    :goto_0
    if-eqz v4, :cond_0

    return-object v3

    .line 6
    :cond_3
    new-instance v0, Ljava/util/NoSuchElementException;

    const-string v1, "Array contains no element matching the predicate."

    invoke-direct {v0, v1}, Ljava/util/NoSuchElementException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catch Ljava/util/NoSuchElementException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Landroid/util/AndroidException; {:try_start_0 .. :try_end_0} :catch_0

    :catch_0
    move-exception p1

    .line 7
    sget-object v0, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 8
    sget-object v1, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    .line 9
    invoke-virtual {p1}, Landroid/util/AndroidException;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x30

    const/4 v8, 0x0

    const-string v2, "camera"

    .line 10
    invoke-static/range {v0 .. v8}, Llive/hms/video/error/ErrorFactory$c;->b(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 11
    iget-object v0, p0, Llive/hms/video/media/tracks/j;->c:Llive/hms/video/b/c;

    sget-object v1, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v1, p1}, Llive/hms/video/b/b;->p(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {v0}, Llive/hms/video/b/c;->d()V

    .line 12
    throw p1

    .line 13
    :catch_1
    sget-object v2, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 14
    sget-object v3, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    .line 15
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "No camera device found for "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " among "

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Llive/hms/video/media/tracks/j;->f:Lorg/webrtc/e0;

    invoke-interface {p1}, Lorg/webrtc/e0;->a()[Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x38

    const/4 v10, 0x0

    const-string v4, "camera"

    .line 16
    invoke-static/range {v2 .. v10}, Llive/hms/video/error/ErrorFactory$c;->b(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 17
    iget-object v0, p0, Llive/hms/video/media/tracks/j;->c:Llive/hms/video/b/c;

    sget-object v1, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v1, p1}, Llive/hms/video/b/b;->p(Llive/hms/video/error/HMSException;)Llive/hms/video/b/a;

    move-result-object v1

    invoke-virtual {v0, v1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    invoke-virtual {v0}, Llive/hms/video/b/c;->d()V

    .line 18
    throw p1
.end method

.method public final e(Llive/hms/video/media/settings/HMSVideoTrackSettings;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/settings/HMSVideoTrackSettings;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/j;->b:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 2
    iput-object p1, p0, Llive/hms/video/media/tracks/j;->b:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 3
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->f()Llive/hms/video/media/settings/f;

    move-result-object v1

    invoke-virtual {v0}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->f()Llive/hms/video/media/settings/f;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e()I

    move-result v1

    invoke-virtual {v0}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e()I

    move-result v2

    if-eq v1, v2, :cond_1

    .line 5
    :cond_0
    invoke-direct {p0}, Llive/hms/video/media/tracks/j;->b()Lkotlin/k;

    move-result-object v1

    .line 6
    invoke-virtual {v1}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lorg/webrtc/q1;

    .line 7
    invoke-virtual {v1}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/webrtc/d0$c$a;

    .line 8
    iget-object v3, p0, Llive/hms/video/media/tracks/j;->d:Lorg/webrtc/g0;

    iget v4, v2, Lorg/webrtc/q1;->a:I

    iget v2, v2, Lorg/webrtc/q1;->b:I

    iget v1, v1, Lorg/webrtc/d0$c$a;->b:I

    invoke-interface {v3, v4, v2, v1}, Lorg/webrtc/x1;->c(III)V

    .line 9
    :cond_1
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->b()Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    move-result-object v1

    invoke-virtual {v0}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->b()Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    move-result-object v0

    if-eq v1, v0, :cond_3

    .line 10
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->b()Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0, p2}, Llive/hms/video/media/tracks/j;->g(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_2

    return-object p1

    :cond_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 11
    :cond_3
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final f(Ljava/lang/String;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Llive/hms/video/e/d;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Llive/hms/video/media/tracks/j$d;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Llive/hms/video/media/tracks/j$d;

    iget v1, v0, Llive/hms/video/media/tracks/j$d;->c:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/media/tracks/j$d;->c:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/media/tracks/j$d;

    invoke-direct {v0, p0, p3}, Llive/hms/video/media/tracks/j$d;-><init>(Llive/hms/video/media/tracks/j;Lkotlin/t/d;)V

    :goto_0
    iget-object p3, v0, Llive/hms/video/media/tracks/j$d;->a:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/media/tracks/j$d;->c:I

    const-string v3, "HMSVideoCapturer"

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    invoke-static {p3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p3, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    invoke-static {p1, p3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_3

    .line 5
    sget-object p2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    .line 6
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "switchCamera: Ignoring request to switch from "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    iget-object v0, p0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    .line 8
    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, " -> "

    invoke-virtual {p3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 9
    invoke-virtual {p2, v3, p1}, Llive/hms/video/utils/HMSLogger;->o(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_3
    const/4 p3, 0x0

    .line 11
    invoke-static {p3, v4, p3}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object p3

    .line 12
    iget-object v2, p0, Llive/hms/video/media/tracks/j;->d:Lorg/webrtc/g0;

    new-instance v5, Llive/hms/video/media/tracks/j$e;

    invoke-direct {v5, p2, p3}, Llive/hms/video/media/tracks/j$e;-><init>(Llive/hms/video/e/d;Lkotlinx/coroutines/w;)V

    invoke-interface {v2, v5, p1}, Lorg/webrtc/g0;->b(Lorg/webrtc/g0$c;Ljava/lang/String;)V

    .line 13
    iput v4, v0, Llive/hms/video/media/tracks/j$d;->c:I

    invoke-interface {p3, v0}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p3

    if-ne p3, v1, :cond_4

    return-object v1

    .line 14
    :cond_4
    :goto_1
    check-cast p3, Ljava/lang/String;

    if-eqz p3, :cond_5

    const-string p1, "Implement onAction to be made aware of these. "

    .line 15
    invoke-static {p1, p3}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {v3, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 16
    :cond_5
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final g(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;",
            "Llive/hms/video/e/d;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p3, Llive/hms/video/media/tracks/j$c;

    if-eqz v0, :cond_0

    move-object v0, p3

    check-cast v0, Llive/hms/video/media/tracks/j$c;

    iget v1, v0, Llive/hms/video/media/tracks/j$c;->f:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/media/tracks/j$c;->f:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/media/tracks/j$c;

    invoke-direct {v0, p0, p3}, Llive/hms/video/media/tracks/j$c;-><init>(Llive/hms/video/media/tracks/j;Lkotlin/t/d;)V

    :goto_0
    iget-object p3, v0, Llive/hms/video/media/tracks/j$c;->d:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/media/tracks/j$c;->f:I

    const-string v3, "deviceId"

    const/4 v4, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v4, :cond_1

    iget-object p1, v0, Llive/hms/video/media/tracks/j$c;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/String;

    iget-object p2, v0, Llive/hms/video/media/tracks/j$c;->b:Ljava/lang/Object;

    check-cast p2, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    iget-object v0, v0, Llive/hms/video/media/tracks/j$c;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/media/tracks/j;

    invoke-static {p3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    move-object p3, p1

    move-object p1, p2

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p3}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0, p1}, Llive/hms/video/media/tracks/j;->c(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;)Ljava/lang/String;

    move-result-object p3

    .line 5
    invoke-static {p3, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p0, v0, Llive/hms/video/media/tracks/j$c;->a:Ljava/lang/Object;

    iput-object p1, v0, Llive/hms/video/media/tracks/j$c;->b:Ljava/lang/Object;

    iput-object p3, v0, Llive/hms/video/media/tracks/j$c;->c:Ljava/lang/Object;

    iput v4, v0, Llive/hms/video/media/tracks/j$c;->f:I

    invoke-virtual {p0, p3, p2, v0}, Llive/hms/video/media/tracks/j;->f(Ljava/lang/String;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    .line 6
    :goto_1
    iput-object p1, v0, Llive/hms/video/media/tracks/j;->h:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    .line 7
    invoke-static {p3, v3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p3, v0, Llive/hms/video/media/tracks/j;->g:Ljava/lang/String;

    .line 8
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final h(Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/d;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/j;->h:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    sget-object v1, Llive/hms/video/media/tracks/j$b;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    .line 2
    sget-object v0, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;->FRONT:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 3
    :cond_1
    sget-object v0, Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;->BACK:Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;

    .line 4
    :goto_0
    invoke-virtual {p0, v0, p1, p2}, Llive/hms/video/media/tracks/j;->g(Llive/hms/video/media/settings/HMSVideoTrackSettings$CameraFacing;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_2

    return-object p1

    :cond_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public start()V
    .locals 4

    .line 1
    invoke-direct {p0}, Llive/hms/video/media/tracks/j;->b()Lkotlin/k;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Lkotlin/k;->c()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/webrtc/q1;

    .line 3
    invoke-virtual {v0}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/d0$c$a;

    .line 4
    iget-object v2, p0, Llive/hms/video/media/tracks/j;->d:Lorg/webrtc/g0;

    iget v3, v1, Lorg/webrtc/q1;->a:I

    iget v1, v1, Lorg/webrtc/q1;->b:I

    iget v0, v0, Lorg/webrtc/d0$c$a;->b:I

    invoke-interface {v2, v3, v1, v0}, Lorg/webrtc/x1;->e(III)V

    return-void
.end method

.method public stop()V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/j;->d:Lorg/webrtc/g0;

    invoke-interface {v0}, Lorg/webrtc/x1;->d()V

    return-void
.end method

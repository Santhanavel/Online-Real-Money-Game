.class public final Llive/hms/video/services/HMSScreenCaptureService;
.super Landroid/app/Service;
.source "HMSScreenCaptureService.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/services/HMSScreenCaptureService$a;
    }
.end annotation


# instance fields
.field private final a:Ljava/lang/String;

.field private b:Lorg/webrtc/p1;

.field private final c:Landroid/os/IBinder;

.field private d:Landroid/app/Notification;

.field private final e:Lkotlinx/coroutines/flow/u;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/u<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private f:I


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    .line 1
    invoke-direct {p0}, Landroid/app/Service;-><init>()V

    .line 2
    const-class v0, Llive/hms/video/services/HMSScreenCaptureService;

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->a:Ljava/lang/String;

    .line 3
    new-instance v0, Llive/hms/video/services/HMSScreenCaptureService$a;

    invoke-direct {v0, p0}, Llive/hms/video/services/HMSScreenCaptureService$a;-><init>(Llive/hms/video/services/HMSScreenCaptureService;)V

    iput-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->c:Landroid/os/IBinder;

    const/4 v0, 0x0

    const/4 v1, 0x0

    const/4 v2, 0x7

    .line 4
    invoke-static {v0, v0, v1, v2, v1}, Lkotlinx/coroutines/flow/z;->b(IILkotlinx/coroutines/channels/BufferOverflow;ILjava/lang/Object;)Lkotlinx/coroutines/flow/u;

    move-result-object v0

    iput-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->e:Lkotlinx/coroutines/flow/u;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/services/HMSScreenCaptureService;Lorg/webrtc/VideoFrame;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/services/HMSScreenCaptureService;->b(Lorg/webrtc/VideoFrame;)V

    return-void
.end method

.method private final b(Lorg/webrtc/VideoFrame;)V
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-string v2, "applicationContext"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Llive/hms/video/utils/l;->d(Landroid/content/Context;)I

    move-result v0

    .line 2
    sget-object v1, Llive/hms/video/utils/l;->a:Llive/hms/video/utils/l;

    iget v2, p0, Llive/hms/video/services/HMSScreenCaptureService;->f:I

    invoke-virtual {v1, v0, v2}, Llive/hms/video/utils/l;->h(II)Z

    move-result v1

    if-eqz v1, :cond_1

    .line 3
    iput v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->f:I

    .line 4
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->b:Lorg/webrtc/p1;

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object v1

    invoke-interface {v1}, Lorg/webrtc/VideoFrame$Buffer;->b()I

    move-result v1

    invoke-virtual {p1}, Lorg/webrtc/VideoFrame;->a()Lorg/webrtc/VideoFrame$Buffer;

    move-result-object p1

    invoke-interface {p1}, Lorg/webrtc/VideoFrame$Buffer;->a()I

    move-result p1

    const/16 v2, 0x1e

    invoke-virtual {v0, v1, p1, v2}, Lorg/webrtc/p1;->c(III)V

    goto :goto_0

    :cond_0
    const-string p1, "capturer"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_1
    :goto_0
    return-void
.end method

.method private final c()V
    .locals 4

    .line 1
    new-instance v0, Landroid/app/NotificationChannel;

    .line 2
    iget-object v1, p0, Llive/hms/video/services/HMSScreenCaptureService;->d:Landroid/app/Notification;

    const-string v2, "ScreenCapture channel"

    if-nez v1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Landroid/app/Notification;->getChannelId()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_0

    :cond_1
    move-object v2, v1

    :goto_0
    const/4 v1, 0x3

    const-string v3, "Screen Capture Service Channel"

    .line 3
    invoke-direct {v0, v2, v3, v1}, Landroid/app/NotificationChannel;-><init>(Ljava/lang/String;Ljava/lang/CharSequence;I)V

    .line 4
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v1

    const-class v2, Landroid/app/NotificationManager;

    invoke-virtual {v1, v2}, Landroid/content/Context;->getSystemService(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/app/NotificationManager;

    .line 5
    invoke-virtual {v1, v0}, Landroid/app/NotificationManager;->createNotificationChannel(Landroid/app/NotificationChannel;)V

    return-void
.end method


# virtual methods
.method public final d()Lkotlinx/coroutines/flow/u;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlinx/coroutines/flow/u<",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->e:Lkotlinx/coroutines/flow/u;

    return-object v0
.end method

.method public final e(Landroid/content/Intent;Llive/hms/video/media/settings/HMSVideoTrackSettings;Lorg/webrtc/b2;)V
    .locals 5

    const-string v0, "hmsVideoTrackSettings"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lorg/webrtc/p1;

    .line 2
    new-instance v1, Llive/hms/video/services/HMSScreenCaptureService$c;

    invoke-direct {v1}, Llive/hms/video/services/HMSScreenCaptureService$c;-><init>()V

    .line 3
    invoke-direct {v0, p1, v1}, Lorg/webrtc/p1;-><init>(Landroid/content/Intent;Landroid/media/projection/MediaProjection$Callback;)V

    iput-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->b:Lorg/webrtc/p1;

    const/4 p1, 0x0

    const-string v1, "capturer"

    if-eqz v0, :cond_1

    .line 4
    sget-object v2, Llive/hms/video/utils/r;->a:Llive/hms/video/utils/r;

    invoke-virtual {v2}, Llive/hms/video/utils/r;->a()Lorg/webrtc/m0$b;

    move-result-object v2

    const-string v3, "local-screen-capturer-thread"

    .line 5
    invoke-static {v3, v2}, Lorg/webrtc/u1;->i(Ljava/lang/String;Lorg/webrtc/m0$b;)Lorg/webrtc/u1;

    move-result-object v2

    .line 6
    invoke-virtual {p0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v3

    new-instance v4, Llive/hms/video/services/HMSScreenCaptureService$d;

    invoke-direct {v4, p3, p0}, Llive/hms/video/services/HMSScreenCaptureService$d;-><init>(Lorg/webrtc/b2;Llive/hms/video/services/HMSScreenCaptureService;)V

    .line 7
    invoke-virtual {v0, v2, v3, v4}, Lorg/webrtc/p1;->f(Lorg/webrtc/u1;Landroid/content/Context;Lorg/webrtc/h0;)V

    .line 8
    iget-object p3, p0, Llive/hms/video/services/HMSScreenCaptureService;->b:Lorg/webrtc/p1;

    if-eqz p3, :cond_0

    invoke-virtual {p2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->f()Llive/hms/video/media/settings/f;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/media/settings/f;->b()I

    move-result p1

    .line 9
    invoke-virtual {p2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->f()Llive/hms/video/media/settings/f;

    move-result-object p2

    invoke-virtual {p2}, Llive/hms/video/media/settings/f;->a()I

    move-result p2

    const/16 v0, 0x1e

    .line 10
    invoke-virtual {p3, p1, p2, v0}, Lorg/webrtc/p1;->e(III)V

    return-void

    :cond_0
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_1
    invoke-static {v1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw p1
.end method

.method public final f()V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->b:Lorg/webrtc/p1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lorg/webrtc/p1;->d()V

    .line 2
    invoke-virtual {p0}, Landroid/app/Service;->stopSelf()V

    return-void

    :cond_0
    const-string v0, "capturer"

    .line 3
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public onBind(Landroid/content/Intent;)Landroid/os/IBinder;
    .locals 3

    if-nez p1, :cond_0

    const/4 p1, 0x0

    goto :goto_0

    :cond_0
    const-string v0, "hms_screenshare_notification_extra"

    .line 1
    invoke-virtual {p1, v0}, Landroid/content/Intent;->getParcelableExtra(Ljava/lang/String;)Landroid/os/Parcelable;

    move-result-object p1

    check-cast p1, Landroid/app/Notification;

    :goto_0
    iput-object p1, p0, Llive/hms/video/services/HMSScreenCaptureService;->d:Landroid/app/Notification;

    .line 2
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->a:Ljava/lang/String;

    const-string v1, "TAG"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Llive/hms/video/services/HMSScreenCaptureService;->d:Landroid/app/Notification;

    if-nez v1, :cond_1

    const/4 v1, 0x1

    goto :goto_1

    :cond_1
    const/4 v1, 0x0

    :goto_1
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "Is customer intent null? "

    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1a

    if-lt p1, v0, :cond_2

    .line 4
    invoke-direct {p0}, Llive/hms/video/services/HMSScreenCaptureService;->c()V

    :cond_2
    const/16 p1, 0x7b

    .line 5
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->d:Landroid/app/Notification;

    if-nez v0, :cond_3

    new-instance v0, Landroidx/core/app/i$e;

    const-string v1, "ScreenCapture channel"

    invoke-direct {v0, p0, v1}, Landroidx/core/app/i$e;-><init>(Landroid/content/Context;Ljava/lang/String;)V

    const-string v1, "Service running in background"

    .line 6
    invoke-virtual {v0, v1}, Landroidx/core/app/i$e;->r(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    const-string v1, "Screen Capture is running in background"

    .line 7
    invoke-virtual {v0, v1}, Landroidx/core/app/i$e;->q(Ljava/lang/CharSequence;)Landroidx/core/app/i$e;

    .line 8
    invoke-virtual {v0}, Landroidx/core/app/i$e;->d()Landroid/app/Notification;

    move-result-object v0

    const-string v1, "Builder(this, NOTIFICATION_CHANNEL_ID)\n                .setContentTitle(\"Service running in background\")\n                .setContentText(\"Screen Capture is running in background\")\n                .build()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 9
    :cond_3
    invoke-virtual {p0, p1, v0}, Landroid/app/Service;->startForeground(ILandroid/app/Notification;)V

    .line 10
    iget-object p1, p0, Llive/hms/video/services/HMSScreenCaptureService;->c:Landroid/os/IBinder;

    return-object p1
.end method

.method public onDestroy()V
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v1, p0, Llive/hms/video/services/HMSScreenCaptureService;->a:Ljava/lang/String;

    const-string v2, "TAG"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "Being destroyed from the service"

    invoke-virtual {v0, v1, v2}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Llive/hms/video/services/HMSScreenCaptureService;->b:Lorg/webrtc/p1;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lorg/webrtc/p1;->d()V

    .line 3
    invoke-super {p0}, Landroid/app/Service;->onDestroy()V

    return-void

    :cond_0
    const-string v0, "capturer"

    .line 4
    invoke-static {v0}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 v0, 0x0

    throw v0
.end method

.method public onStartCommand(Landroid/content/Intent;II)I
    .locals 6

    .line 1
    invoke-super {p0, p1, p2, p3}, Landroid/app/Service;->onStartCommand(Landroid/content/Intent;II)I

    move-result p2

    const/4 p3, 0x0

    if-nez p1, :cond_0

    move-object p1, p3

    goto :goto_0

    .line 2
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object p1

    :goto_0
    const-string v0, "AudioCaptureService:Stop"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 3
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v1, 0x0

    const/4 v2, 0x0

    new-instance v3, Llive/hms/video/services/HMSScreenCaptureService$b;

    invoke-direct {v3, p0, p3}, Llive/hms/video/services/HMSScreenCaptureService$b;-><init>(Llive/hms/video/services/HMSScreenCaptureService;Lkotlin/t/d;)V

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    :cond_1
    return p2
.end method

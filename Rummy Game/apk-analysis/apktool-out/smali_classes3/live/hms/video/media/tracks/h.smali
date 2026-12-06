.class public final Llive/hms/video/media/tracks/h;
.super Ljava/lang/Object;
.source "HMSScreenCapturer.kt"

# interfaces
.implements Llive/hms/video/media/tracks/b;


# instance fields
.field private final a:Landroid/content/Context;

.field private final b:Lorg/webrtc/b2;

.field private final c:Landroid/content/Intent;

.field private final d:Llive/hms/video/media/settings/HMSVideoTrackSettings;

.field private e:Lkotlinx/coroutines/z1;

.field private f:Llive/hms/video/services/HMSScreenCaptureService;

.field private final g:Landroid/content/Intent;

.field private final h:Llive/hms/video/media/tracks/h$a;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Lorg/webrtc/b2;Landroid/content/Intent;Llive/hms/video/media/settings/HMSVideoTrackSettings;Landroid/app/Notification;Lkotlin/u/c/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Lorg/webrtc/b2;",
            "Landroid/content/Intent;",
            "Llive/hms/video/media/settings/HMSVideoTrackSettings;",
            "Landroid/app/Notification;",
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsVideoTrackSettings"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "endScreenShare"

    invoke-static {p6, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/media/tracks/h;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Llive/hms/video/media/tracks/h;->b:Lorg/webrtc/b2;

    .line 4
    iput-object p3, p0, Llive/hms/video/media/tracks/h;->c:Landroid/content/Intent;

    .line 5
    iput-object p4, p0, Llive/hms/video/media/tracks/h;->d:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 6
    new-instance p1, Landroid/content/Intent;

    iget-object p2, p0, Llive/hms/video/media/tracks/h;->a:Landroid/content/Context;

    const-class p3, Llive/hms/video/services/HMSScreenCaptureService;

    invoke-direct {p1, p2, p3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p2, "hms_screenshare_notification_extra"

    .line 7
    invoke-virtual {p1, p2, p5}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 8
    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    .line 9
    iput-object p1, p0, Llive/hms/video/media/tracks/h;->g:Landroid/content/Intent;

    .line 10
    new-instance p1, Llive/hms/video/media/tracks/h$a;

    invoke-direct {p1, p0, p6}, Llive/hms/video/media/tracks/h$a;-><init>(Llive/hms/video/media/tracks/h;Lkotlin/u/c/a;)V

    iput-object p1, p0, Llive/hms/video/media/tracks/h;->h:Llive/hms/video/media/tracks/h$a;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/media/tracks/h;)Llive/hms/video/services/HMSScreenCaptureService;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/media/tracks/h;->f:Llive/hms/video/services/HMSScreenCaptureService;

    return-object p0
.end method

.method public static final synthetic b(Llive/hms/video/media/tracks/h;)Llive/hms/video/media/settings/HMSVideoTrackSettings;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/media/tracks/h;->d:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    return-object p0
.end method

.method public static final synthetic c(Llive/hms/video/media/tracks/h;)Landroid/content/Intent;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/media/tracks/h;->c:Landroid/content/Intent;

    return-object p0
.end method

.method public static final synthetic d(Llive/hms/video/media/tracks/h;)Lorg/webrtc/b2;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/media/tracks/h;->b:Lorg/webrtc/b2;

    return-object p0
.end method

.method public static final synthetic e(Llive/hms/video/media/tracks/h;Llive/hms/video/services/HMSScreenCaptureService;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/h;->f:Llive/hms/video/services/HMSScreenCaptureService;

    return-void
.end method

.method public static final synthetic f(Llive/hms/video/media/tracks/h;Lkotlinx/coroutines/z1;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/h;->e:Lkotlinx/coroutines/z1;

    return-void
.end method

.method private final g()V
    .locals 4

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/h;->a:Landroid/content/Context;

    iget-object v1, p0, Llive/hms/video/media/tracks/h;->g:Landroid/content/Intent;

    iget-object v2, p0, Llive/hms/video/media/tracks/h;->h:Llive/hms/video/media/tracks/h$a;

    const/4 v3, 0x1

    invoke-virtual {v0, v1, v2, v3}, Landroid/content/Context;->bindService(Landroid/content/Intent;Landroid/content/ServiceConnection;I)Z

    return-void
.end method


# virtual methods
.method public start()V
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/media/tracks/h;->g()V

    return-void
.end method

.method public stop()V
    .locals 3

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/h;->e:Lkotlinx/coroutines/z1;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v2, 0x1

    invoke-static {v0, v1, v2, v1}, Lkotlinx/coroutines/z1$a;->a(Lkotlinx/coroutines/z1;Ljava/util/concurrent/CancellationException;ILjava/lang/Object;)V

    .line 2
    :goto_0
    iget-object v0, p0, Llive/hms/video/media/tracks/h;->f:Llive/hms/video/services/HMSScreenCaptureService;

    if-nez v0, :cond_1

    goto :goto_1

    .line 3
    :cond_1
    invoke-virtual {v0}, Llive/hms/video/services/HMSScreenCaptureService;->f()V

    .line 4
    iget-object v0, p0, Llive/hms/video/media/tracks/h;->a:Landroid/content/Context;

    iget-object v2, p0, Llive/hms/video/media/tracks/h;->h:Llive/hms/video/media/tracks/h$a;

    invoke-virtual {v0, v2}, Landroid/content/Context;->unbindService(Landroid/content/ServiceConnection;)V

    .line 5
    :goto_1
    iput-object v1, p0, Llive/hms/video/media/tracks/h;->f:Llive/hms/video/services/HMSScreenCaptureService;

    .line 6
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v1, "HMSScreenCapturer"

    const-string v2, "destroyed from capturer"

    invoke-virtual {v0, v1, v2}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

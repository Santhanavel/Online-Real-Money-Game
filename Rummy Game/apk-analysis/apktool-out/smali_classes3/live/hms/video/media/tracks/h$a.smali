.class public final Llive/hms/video/media/tracks/h$a;
.super Ljava/lang/Object;
.source "HMSScreenCapturer.kt"

# interfaces
.implements Landroid/content/ServiceConnection;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/media/tracks/h;-><init>(Landroid/content/Context;Lorg/webrtc/b2;Landroid/content/Intent;Llive/hms/video/media/settings/HMSVideoTrackSettings;Landroid/app/Notification;Lkotlin/u/c/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/media/tracks/h;

.field final synthetic b:Lkotlin/u/c/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Llive/hms/video/media/tracks/h;Lkotlin/u/c/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/h;",
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/media/tracks/h$a;->a:Llive/hms/video/media/tracks/h;

    iput-object p2, p0, Llive/hms/video/media/tracks/h$a;->b:Lkotlin/u/c/a;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onServiceConnected(Landroid/content/ComponentName;Landroid/os/IBinder;)V
    .locals 6

    .line 1
    iget-object p1, p0, Llive/hms/video/media/tracks/h$a;->a:Llive/hms/video/media/tracks/h;

    if-eqz p2, :cond_1

    check-cast p2, Llive/hms/video/services/HMSScreenCaptureService$a;

    invoke-virtual {p2}, Llive/hms/video/services/HMSScreenCaptureService$a;->a()Llive/hms/video/services/HMSScreenCaptureService;

    move-result-object p2

    invoke-static {p1, p2}, Llive/hms/video/media/tracks/h;->e(Llive/hms/video/media/tracks/h;Llive/hms/video/services/HMSScreenCaptureService;)V

    .line 2
    iget-object p1, p0, Llive/hms/video/media/tracks/h$a;->a:Llive/hms/video/media/tracks/h;

    invoke-static {p1}, Llive/hms/video/media/tracks/h;->a(Llive/hms/video/media/tracks/h;)Llive/hms/video/services/HMSScreenCaptureService;

    move-result-object p1

    if-nez p1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object p2, p0, Llive/hms/video/media/tracks/h$a;->a:Llive/hms/video/media/tracks/h;

    invoke-static {p2}, Llive/hms/video/media/tracks/h;->c(Llive/hms/video/media/tracks/h;)Landroid/content/Intent;

    move-result-object p2

    .line 4
    iget-object v0, p0, Llive/hms/video/media/tracks/h$a;->a:Llive/hms/video/media/tracks/h;

    invoke-static {v0}, Llive/hms/video/media/tracks/h;->b(Llive/hms/video/media/tracks/h;)Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v0

    .line 5
    iget-object v1, p0, Llive/hms/video/media/tracks/h$a;->a:Llive/hms/video/media/tracks/h;

    invoke-static {v1}, Llive/hms/video/media/tracks/h;->d(Llive/hms/video/media/tracks/h;)Lorg/webrtc/b2;

    move-result-object v1

    .line 6
    invoke-virtual {p1, p2, v0, v1}, Llive/hms/video/services/HMSScreenCaptureService;->e(Landroid/content/Intent;Llive/hms/video/media/settings/HMSVideoTrackSettings;Lorg/webrtc/b2;)V

    .line 7
    :goto_0
    iget-object p1, p0, Llive/hms/video/media/tracks/h$a;->a:Llive/hms/video/media/tracks/h;

    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v1, 0x0

    const/4 v2, 0x0

    new-instance v3, Llive/hms/video/media/tracks/h$a$a;

    iget-object p2, p0, Llive/hms/video/media/tracks/h$a;->b:Lkotlin/u/c/a;

    const/4 v4, 0x0

    invoke-direct {v3, p1, p2, v4}, Llive/hms/video/media/tracks/h$a$a;-><init>(Llive/hms/video/media/tracks/h;Lkotlin/u/c/a;Lkotlin/t/d;)V

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    move-result-object p2

    invoke-static {p1, p2}, Llive/hms/video/media/tracks/h;->f(Llive/hms/video/media/tracks/h;Lkotlinx/coroutines/z1;)V

    return-void

    .line 8
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type live.hms.video.services.HMSScreenCaptureService.LocalBinder"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public onServiceDisconnected(Landroid/content/ComponentName;)V
    .locals 1

    .line 1
    iget-object p1, p0, Llive/hms/video/media/tracks/h$a;->a:Llive/hms/video/media/tracks/h;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Llive/hms/video/media/tracks/h;->e(Llive/hms/video/media/tracks/h;Llive/hms/video/services/HMSScreenCaptureService;)V

    return-void
.end method

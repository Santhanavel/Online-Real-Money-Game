.class final Llive/hms/video/media/tracks/g$c;
.super Lkotlin/t/j/a/k;
.source "HMSRemoteVideoTrack.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/media/tracks/g;->q(Lorg/webrtc/VideoSink;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/o0;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.media.tracks.HMSRemoteVideoTrack$removeSink$1"
    f = "HMSRemoteVideoTrack.kt"
    l = {
        0x5a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/media/tracks/g;

.field final synthetic d:Lorg/webrtc/VideoSink;


# direct methods
.method constructor <init>(Llive/hms/video/media/tracks/g;Lorg/webrtc/VideoSink;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/g;",
            "Lorg/webrtc/VideoSink;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/media/tracks/g$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/media/tracks/g$c;->c:Llive/hms/video/media/tracks/g;

    iput-object p2, p0, Llive/hms/video/media/tracks/g$c;->d:Lorg/webrtc/VideoSink;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/media/tracks/g$c;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/media/tracks/g$c;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/media/tracks/g$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance p1, Llive/hms/video/media/tracks/g$c;

    iget-object v0, p0, Llive/hms/video/media/tracks/g$c;->c:Llive/hms/video/media/tracks/g;

    iget-object v1, p0, Llive/hms/video/media/tracks/g$c;->d:Lorg/webrtc/VideoSink;

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/media/tracks/g$c;-><init>(Llive/hms/video/media/tracks/g;Lorg/webrtc/VideoSink;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/media/tracks/g$c;->b:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/media/tracks/g$c;->c:Llive/hms/video/media/tracks/g;

    invoke-static {p1}, Llive/hms/video/media/tracks/g;->t(Llive/hms/video/media/tracks/g;)Lkotlin/u/c/q;

    move-result-object p1

    invoke-static {v2}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object v1

    iget-object v4, p0, Llive/hms/video/media/tracks/g$c;->c:Llive/hms/video/media/tracks/g;

    iput v3, p0, Llive/hms/video/media/tracks/g$c;->b:I

    invoke-interface {p1, v1, v4, p0}, Lkotlin/u/c/q;->e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_3

    .line 5
    iget-object p1, p0, Llive/hms/video/media/tracks/g$c;->c:Llive/hms/video/media/tracks/g;

    invoke-virtual {p1}, Llive/hms/video/media/tracks/g;->p()Z

    move-result p1

    if-eqz p1, :cond_3

    .line 6
    iget-object p1, p0, Llive/hms/video/media/tracks/g$c;->c:Llive/hms/video/media/tracks/g;

    invoke-virtual {p1, v2}, Llive/hms/video/media/tracks/g;->r(Z)V

    .line 7
    :cond_3
    iget-object p1, p0, Llive/hms/video/media/tracks/g$c;->c:Llive/hms/video/media/tracks/g;

    sget-object v0, Llive/hms/video/media/settings/HMSSimulcastLayer;->NONE:Llive/hms/video/media/settings/HMSSimulcastLayer;

    invoke-virtual {p1, v0}, Llive/hms/video/media/tracks/g;->A(Llive/hms/video/media/settings/HMSSimulcastLayer;)V

    .line 8
    iget-object p1, p0, Llive/hms/video/media/tracks/g$c;->c:Llive/hms/video/media/tracks/g;

    iget-object v0, p0, Llive/hms/video/media/tracks/g$c;->d:Lorg/webrtc/VideoSink;

    invoke-static {p1, v0}, Llive/hms/video/media/tracks/g;->u(Llive/hms/video/media/tracks/g;Lorg/webrtc/VideoSink;)V

    .line 9
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/media/tracks/g$c;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.class final Llive/hms/video/f/a$s;
.super Lkotlin/t/j/a/k;
.source "HMSTransport.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a;-><init>(Landroid/content/Context;Llive/hms/video/f/c;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;Llive/hms/video/media/settings/e;Llive/hms/video/a/h/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/l<",
        "Lkotlin/t/d<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.transport.HMSTransport$retrySubscribeIceFailedTask$1"
    f = "HMSTransport.kt"
    l = {
        0xc8
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field c:I

.field final synthetic d:Llive/hms/video/f/a;


# direct methods
.method constructor <init>(Llive/hms/video/f/a;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/f/a;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/f/a$s;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/a$s;->d:Llive/hms/video/f/a;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$s;->create(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/f/a$s;

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, v0}, Llive/hms/video/f/a$s;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance v0, Llive/hms/video/f/a$s;

    iget-object v1, p0, Llive/hms/video/f/a$s;->d:Llive/hms/video/f/a;

    invoke-direct {v0, v1, p1}, Llive/hms/video/f/a$s;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/t/d;

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$s;->a(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 13

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/f/a$s;->c:I

    const/4 v2, 0x0

    const-string v3, "subscribe-renegotiation-callback"

    const/4 v4, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v4, :cond_0

    iget v0, p0, Llive/hms/video/f/a$s;->b:I

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_0 .. :try_end_0} :catch_0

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
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    .line 5
    iget-object v1, p0, Llive/hms/video/f/a$s;->d:Llive/hms/video/f/a;

    invoke-static {v1}, Llive/hms/video/f/a;->J(Llive/hms/video/f/a;)Llive/hms/video/a/h/a;

    move-result-object v1

    const-string v5, "subscribeConnection"

    const/4 v6, 0x0

    if-eqz v1, :cond_5

    invoke-virtual {v1}, Llive/hms/video/a/b;->h()Lorg/webrtc/PeerConnection$IceConnectionState;

    move-result-object v1

    const-string v7, "retrySubscribeIceFailedTask: Subscribe IceState="

    invoke-static {v7, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v7, "HMSTransport"

    .line 6
    invoke-virtual {p1, v7, v1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object p1, p0, Llive/hms/video/f/a$s;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->J(Llive/hms/video/f/a;)Llive/hms/video/a/h/a;

    move-result-object p1

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Llive/hms/video/a/b;->h()Lorg/webrtc/PeerConnection$IceConnectionState;

    move-result-object p1

    sget-object v1, Lorg/webrtc/PeerConnection$IceConnectionState;->CONNECTED:Lorg/webrtc/PeerConnection$IceConnectionState;

    if-eq p1, v1, :cond_2

    .line 8
    invoke-static {v6, v4, v6}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object p1

    .line 9
    iget-object v1, p0, Llive/hms/video/f/a$s;->d:Llive/hms/video/f/a;

    invoke-static {v1}, Llive/hms/video/f/a;->B(Llive/hms/video/f/a;)Ljava/util/HashMap;

    move-result-object v1

    new-instance v5, Llive/hms/video/transport/models/c;

    .line 10
    sget-object v9, Llive/hms/video/error/HMSAction;->RestartIce:Llive/hms/video/error/HMSAction;

    const/4 v10, 0x0

    const/4 v11, 0x4

    const/4 v12, 0x0

    move-object v7, v5

    move-object v8, p1

    .line 11
    invoke-direct/range {v7 .. v12}, Llive/hms/video/transport/models/c;-><init>(Lkotlinx/coroutines/w;Llive/hms/video/error/HMSAction;Ljava/util/HashMap;ILkotlin/u/d/g;)V

    invoke-interface {v1, v3, v5}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-wide/32 v7, 0xea60

    .line 12
    :try_start_1
    new-instance v1, Llive/hms/video/f/a$s$a;

    invoke-direct {v1, p1, v6}, Llive/hms/video/f/a$s$a;-><init>(Lkotlinx/coroutines/w;Lkotlin/t/d;)V

    iput v4, p0, Llive/hms/video/f/a$s;->b:I

    iput v4, p0, Llive/hms/video/f/a$s;->c:I

    invoke-static {v7, v8, v1, p0}, Lkotlinx/coroutines/z2;->c(JLkotlin/u/c/p;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1
    :try_end_1
    .catch Lkotlinx/coroutines/TimeoutCancellationException; {:try_start_1 .. :try_end_1} :catch_0

    if-ne p1, v0, :cond_2

    return-object v0

    .line 13
    :catch_0
    iget-object p1, p0, Llive/hms/video/f/a$s;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->B(Llive/hms/video/f/a;)Ljava/util/HashMap;

    move-result-object p1

    invoke-virtual {p1, v3}, Ljava/util/HashMap;->remove(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 v0, 0x0

    goto :goto_0

    :cond_2
    const/4 v0, 0x1

    :goto_0
    if-eqz v0, :cond_3

    const/4 v2, 0x1

    .line 14
    :cond_3
    invoke-static {v2}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    .line 15
    :cond_4
    invoke-static {v5}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v6

    .line 16
    :cond_5
    invoke-static {v5}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v6
.end method

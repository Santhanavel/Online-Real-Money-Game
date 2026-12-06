.class final Llive/hms/video/f/a$p;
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
    c = "live.hms.video.transport.HMSTransport$retryPublishIceFailedTask$1"
    f = "HMSTransport.kt"
    l = {
        0x8e,
        0x8f
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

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
            "Llive/hms/video/f/a$p;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/a$p;->d:Llive/hms/video/f/a;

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

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$p;->create(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/f/a$p;

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, v0}, Llive/hms/video/f/a$p;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance v0, Llive/hms/video/f/a$p;

    iget-object v1, p0, Llive/hms/video/f/a$p;->d:Llive/hms/video/f/a;

    invoke-direct {v0, v1, p1}, Llive/hms/video/f/a$p;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/t/d;

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$p;->a(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 12

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/f/a$p;->c:I

    const/4 v2, 0x2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v4, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    iget-object v1, p0, Llive/hms/video/f/a$p;->b:Ljava/lang/Object;

    check-cast v1, Lkotlinx/coroutines/w;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/f/a$p;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->E(Llive/hms/video/f/a;)Llive/hms/video/a/f/a;

    move-result-object p1

    if-eqz p1, :cond_5

    invoke-virtual {p1}, Llive/hms/video/a/b;->h()Lorg/webrtc/PeerConnection$IceConnectionState;

    move-result-object p1

    sget-object v1, Lorg/webrtc/PeerConnection$IceConnectionState;->CONNECTED:Lorg/webrtc/PeerConnection$IceConnectionState;

    if-eq p1, v1, :cond_4

    .line 5
    invoke-static {v3, v4, v3}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v1

    .line 6
    iget-object p1, p0, Llive/hms/video/f/a$p;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->B(Llive/hms/video/f/a;)Ljava/util/HashMap;

    move-result-object p1

    new-instance v11, Llive/hms/video/transport/models/c;

    .line 7
    sget-object v7, Llive/hms/video/error/HMSAction;->RestartIce:Llive/hms/video/error/HMSAction;

    const/4 v8, 0x0

    const/4 v9, 0x4

    const/4 v10, 0x0

    move-object v5, v11

    move-object v6, v1

    .line 8
    invoke-direct/range {v5 .. v10}, Llive/hms/video/transport/models/c;-><init>(Lkotlinx/coroutines/w;Llive/hms/video/error/HMSAction;Ljava/util/HashMap;ILkotlin/u/d/g;)V

    const-string v5, "publish-renegotiation-callback"

    invoke-interface {p1, v5, v11}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 9
    iget-object p1, p0, Llive/hms/video/f/a$p;->d:Llive/hms/video/f/a;

    sget-object v5, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    invoke-virtual {v5}, Llive/hms/video/c/g;->b()Lorg/webrtc/MediaConstraints;

    move-result-object v5

    iput-object v1, p0, Llive/hms/video/f/a$p;->b:Ljava/lang/Object;

    iput v4, p0, Llive/hms/video/f/a$p;->c:I

    invoke-static {p1, v5, p0}, Llive/hms/video/f/a;->N(Llive/hms/video/f/a;Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_3

    return-object v0

    .line 10
    :cond_3
    :goto_0
    iput-object v3, p0, Llive/hms/video/f/a$p;->b:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/f/a$p;->c:I

    invoke-interface {v1, p0}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    .line 11
    :cond_4
    :goto_1
    invoke-static {v4}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1

    :cond_5
    const-string p1, "publishConnection"

    .line 12
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    throw v3
.end method

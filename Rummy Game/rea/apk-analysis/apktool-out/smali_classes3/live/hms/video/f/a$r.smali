.class final Llive/hms/video/f/a$r;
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
    c = "live.hms.video.transport.HMSTransport$retrySignalDisconnectTask$1"
    f = "HMSTransport.kt"
    l = {
        0x9e,
        0xa0,
        0xac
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
            "Llive/hms/video/f/a$r;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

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

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$r;->create(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/f/a$r;

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, v0}, Llive/hms/video/f/a$r;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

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

    new-instance v0, Llive/hms/video/f/a$r;

    iget-object v1, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

    invoke-direct {v0, v1, p1}, Llive/hms/video/f/a$r;-><init>(Llive/hms/video/f/a;Lkotlin/t/d;)V

    return-object v0
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/t/d;

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$r;->a(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 9

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/f/a$r;->c:I

    const/4 v2, 0x3

    const/4 v3, 0x2

    const/4 v4, 0x0

    const/4 v5, 0x1

    if-eqz v1, :cond_3

    if-eq v1, v5, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_3

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    iget v1, p0, Llive/hms/video/f/a$r;->b:I

    :try_start_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_0
    .catch Llive/hms/video/error/HMSException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :cond_2
    iget v1, p0, Llive/hms/video/f/a$r;->b:I

    :try_start_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V
    :try_end_1
    .catch Llive/hms/video/error/HMSException; {:try_start_1 .. :try_end_1} :catch_0

    goto :goto_0

    :cond_3
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->I(Llive/hms/video/f/a;)Llive/hms/video/signal/a;

    move-result-object p1

    invoke-interface {p1}, Llive/hms/video/signal/a;->isConnected()Z

    move-result p1

    if-nez p1, :cond_6

    .line 5
    :try_start_2
    iget-object p1, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->I(Llive/hms/video/f/a;)Llive/hms/video/signal/a;

    move-result-object p1

    iput v5, p0, Llive/hms/video/f/a$r;->b:I

    iput v5, p0, Llive/hms/video/f/a$r;->c:I

    invoke-interface {p1, p0}, Llive/hms/video/signal/a;->n(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_4

    return-object v0

    :cond_4
    const/4 v1, 0x1

    .line 6
    :goto_0
    iget-object p1, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->C(Llive/hms/video/f/a;)Llive/hms/video/transport/models/a;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    iget-object v6, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

    .line 7
    invoke-virtual {p1}, Llive/hms/video/transport/models/a;->c()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p1}, Llive/hms/video/transport/models/a;->a()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p1}, Llive/hms/video/transport/models/a;->b()Ljava/lang/String;

    move-result-object p1

    iput v1, p0, Llive/hms/video/f/a$r;->b:I

    iput v3, p0, Llive/hms/video/f/a$r;->c:I

    invoke-static {v6, v7, v8, p1, p0}, Llive/hms/video/f/a;->K(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_5

    return-object v0

    :cond_5
    :goto_1
    check-cast p1, Llive/hms/video/signal/c/b;
    :try_end_2
    .catch Llive/hms/video/error/HMSException; {:try_start_2 .. :try_end_2} :catch_0

    goto :goto_2

    :catch_0
    const/4 v1, 0x0

    goto :goto_2

    :cond_6
    const/4 v1, 0x1

    .line 8
    :goto_2
    iget-object p1, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->E(Llive/hms/video/f/a;)Llive/hms/video/a/f/a;

    move-result-object p1

    if-eqz p1, :cond_a

    .line 9
    iget-object p1, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->E(Llive/hms/video/f/a;)Llive/hms/video/a/f/a;

    move-result-object p1

    if-eqz p1, :cond_9

    invoke-virtual {p1}, Llive/hms/video/a/b;->h()Lorg/webrtc/PeerConnection$IceConnectionState;

    move-result-object p1

    sget-object v3, Lorg/webrtc/PeerConnection$IceConnectionState;->CLOSED:Lorg/webrtc/PeerConnection$IceConnectionState;

    if-eq p1, v3, :cond_a

    if-eqz v1, :cond_8

    .line 10
    iget-object p1, p0, Llive/hms/video/f/a$r;->d:Llive/hms/video/f/a;

    invoke-static {p1}, Llive/hms/video/f/a;->F(Llive/hms/video/f/a;)Lkotlin/u/c/l;

    move-result-object p1

    iput v2, p0, Llive/hms/video/f/a$r;->c:I

    invoke-interface {p1, p0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_7

    return-object v0

    :cond_7
    :goto_3
    check-cast p1, Ljava/lang/Boolean;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-eqz p1, :cond_8

    const/4 v1, 0x1

    goto :goto_4

    :cond_8
    const/4 v1, 0x0

    goto :goto_4

    :cond_9
    const-string p1, "publishConnection"

    .line 11
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1

    :cond_a
    :goto_4
    if-eqz v1, :cond_b

    const/4 v4, 0x1

    .line 12
    :cond_b
    invoke-static {v4}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

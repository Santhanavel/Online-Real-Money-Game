.class public final Llive/hms/video/a/f/a;
.super Llive/hms/video/a/b;
.source "HMSPublishConnection.kt"


# instance fields
.field private final d:Llive/hms/video/a/f/a$c;

.field private final e:Lorg/webrtc/PeerConnection;

.field private final f:Llive/hms/video/a/c;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Llive/hms/video/signal/a;Lorg/webrtc/PeerConnection$RTCConfiguration;Llive/hms/video/a/f/b;)V
    .locals 2

    const-string v0, "signal"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "observer"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/connection/models/HMSConnectionRole;->PUBLISH:Llive/hms/video/connection/models/HMSConnectionRole;

    invoke-direct {p0, v0, p1}, Llive/hms/video/a/b;-><init>(Llive/hms/video/connection/models/HMSConnectionRole;Llive/hms/video/signal/a;)V

    .line 2
    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v0

    new-instance v1, Llive/hms/video/a/f/a$c;

    invoke-direct {v1, p0, p1, p3, v0}, Llive/hms/video/a/f/a$c;-><init>(Llive/hms/video/a/f/a;Llive/hms/video/signal/a;Llive/hms/video/a/f/b;Llive/hms/video/connection/models/HMSConnectionRole;)V

    iput-object v1, p0, Llive/hms/video/a/f/a;->d:Llive/hms/video/a/f/a$c;

    .line 3
    sget-object p1, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {p1}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object p1

    .line 4
    iget-object p3, p0, Llive/hms/video/a/f/a;->d:Llive/hms/video/a/f/a$c;

    invoke-virtual {p1, p2, p3}, Lorg/webrtc/PeerConnectionFactory;->j(Lorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/PeerConnection$Observer;)Lorg/webrtc/PeerConnection;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string p2, "HMSPeerConnectionFactory.factory\n    .createPeerConnection(config, nativeObserver)!!"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Llive/hms/video/a/f/a;->e:Lorg/webrtc/PeerConnection;

    .line 5
    new-instance p1, Lorg/webrtc/DataChannel$Init;

    invoke-direct {p1}, Lorg/webrtc/DataChannel$Init;-><init>()V

    .line 6
    invoke-virtual {p0}, Llive/hms/video/a/f/a;->i()Lorg/webrtc/PeerConnection;

    move-result-object p2

    const-string p3, "ion-sfu"

    invoke-virtual {p2, p3, p1}, Lorg/webrtc/PeerConnection;->e(Ljava/lang/String;Lorg/webrtc/DataChannel$Init;)Lorg/webrtc/DataChannel;

    move-result-object p1

    .line 7
    sget-object p2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string p3, "HMSPublishConnection"

    const-string v0, "Created data-channel `ion-sfu`"

    invoke-virtual {p2, p3, v0}, Llive/hms/video/utils/HMSLogger;->e(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    new-instance p2, Llive/hms/video/a/c;

    const-string p3, "channel"

    invoke-static {p1, p3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance p3, Llive/hms/video/a/f/a$a;

    invoke-direct {p3}, Llive/hms/video/a/f/a$a;-><init>()V

    .line 9
    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v0

    const-string v1, "role="

    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 10
    invoke-direct {p2, p1, p3, v0}, Llive/hms/video/a/c;-><init>(Lorg/webrtc/DataChannel;Llive/hms/video/a/c$b;Ljava/lang/String;)V

    iput-object p2, p0, Llive/hms/video/a/f/a;->f:Llive/hms/video/a/c;

    return-void
.end method


# virtual methods
.method public c(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p1, Llive/hms/video/a/f/a$b;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/a/f/a$b;

    iget v1, v0, Llive/hms/video/a/f/a$b;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/a/f/a$b;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/a/f/a$b;

    invoke-direct {v0, p0, p1}, Llive/hms/video/a/f/a$b;-><init>(Llive/hms/video/a/f/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/a/f/a$b;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/a/f/a$b;->d:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Llive/hms/video/a/f/a$b;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/a/f/a;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iput-object p0, v0, Llive/hms/video/a/f/a$b;->a:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/a/f/a$b;->d:I

    invoke-super {p0, v0}, Llive/hms/video/a/b;->c(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    .line 5
    :goto_1
    iget-object p1, v0, Llive/hms/video/a/f/a;->f:Llive/hms/video/a/c;

    invoke-virtual {p1}, Llive/hms/video/a/c;->a()V

    .line 6
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public i()Lorg/webrtc/PeerConnection;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/f/a;->e:Lorg/webrtc/PeerConnection;

    return-object v0
.end method

.class public final Llive/hms/video/a/h/a;
.super Llive/hms/video/a/b;
.source "HMSSubscribeConnection.kt"


# instance fields
.field private d:Llive/hms/video/a/c;

.field private final e:Llive/hms/video/a/h/a$b;

.field private final f:Lorg/webrtc/PeerConnection;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Llive/hms/video/signal/a;Lorg/webrtc/PeerConnection$RTCConfiguration;Llive/hms/video/a/h/b;Llive/hms/video/a/h/c;)V
    .locals 7

    const-string v0, "signal"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "config"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "observer"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "remoteTrackFactory"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/connection/models/HMSConnectionRole;->SUBSCRIBE:Llive/hms/video/connection/models/HMSConnectionRole;

    invoke-direct {p0, v0, p1}, Llive/hms/video/a/b;-><init>(Llive/hms/video/connection/models/HMSConnectionRole;Llive/hms/video/signal/a;)V

    .line 2
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v6

    new-instance v0, Llive/hms/video/a/h/a$b;

    move-object v1, v0

    move-object v2, p3

    move-object v3, p0

    move-object v4, p4

    move-object v5, p1

    invoke-direct/range {v1 .. v6}, Llive/hms/video/a/h/a$b;-><init>(Llive/hms/video/a/h/b;Llive/hms/video/a/h/a;Llive/hms/video/a/h/c;Llive/hms/video/signal/a;Llive/hms/video/connection/models/HMSConnectionRole;)V

    iput-object v0, p0, Llive/hms/video/a/h/a;->e:Llive/hms/video/a/h/a$b;

    .line 5
    sget-object p1, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {p1}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object p1

    .line 6
    iget-object p3, p0, Llive/hms/video/a/h/a;->e:Llive/hms/video/a/h/a$b;

    invoke-virtual {p1, p2, p3}, Lorg/webrtc/PeerConnectionFactory;->j(Lorg/webrtc/PeerConnection$RTCConfiguration;Lorg/webrtc/PeerConnection$Observer;)Lorg/webrtc/PeerConnection;

    move-result-object p1

    invoke-static {p1}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    const-string p2, "HMSPeerConnectionFactory.factory\n    .createPeerConnection(config, nativeObserver)!!"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Llive/hms/video/a/h/a;->f:Lorg/webrtc/PeerConnection;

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

    instance-of v0, p1, Llive/hms/video/a/h/a$a;

    if-eqz v0, :cond_0

    move-object v0, p1

    check-cast v0, Llive/hms/video/a/h/a$a;

    iget v1, v0, Llive/hms/video/a/h/a$a;->d:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/a/h/a$a;->d:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/a/h/a$a;

    invoke-direct {v0, p0, p1}, Llive/hms/video/a/h/a$a;-><init>(Llive/hms/video/a/h/a;Lkotlin/t/d;)V

    :goto_0
    iget-object p1, v0, Llive/hms/video/a/h/a$a;->b:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/a/h/a$a;->d:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object v0, v0, Llive/hms/video/a/h/a$a;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/a/h/a;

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
    iput-object p0, v0, Llive/hms/video/a/h/a$a;->a:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/a/h/a$a;->d:I

    invoke-super {p0, v0}, Llive/hms/video/a/b;->c(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_3

    return-object v1

    :cond_3
    move-object v0, p0

    .line 5
    :goto_1
    iget-object p1, v0, Llive/hms/video/a/h/a;->d:Llive/hms/video/a/c;

    if-nez p1, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {p1}, Llive/hms/video/a/c;->a()V

    .line 6
    :goto_2
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public i()Lorg/webrtc/PeerConnection;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/h/a;->f:Lorg/webrtc/PeerConnection;

    return-object v0
.end method

.class public abstract Llive/hms/video/a/b;
.super Ljava/lang/Object;
.source "HMSConnection.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/a/b$a;
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/connection/models/HMSConnectionRole;

.field private final b:Llive/hms/video/signal/a;

.field private final c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Lorg/webrtc/IceCandidate;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Llive/hms/video/connection/models/HMSConnectionRole;Llive/hms/video/signal/a;)V
    .locals 1

    const-string v0, "role"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "signal"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/a/b;->a:Llive/hms/video/connection/models/HMSConnectionRole;

    .line 3
    iput-object p2, p0, Llive/hms/video/a/b;->b:Llive/hms/video/signal/a;

    .line 4
    sget-object p2, Llive/hms/video/a/b$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, p2, p1

    const/4 p2, 0x1

    if-eq p1, p2, :cond_1

    const/4 p2, 0x2

    if-ne p1, p2, :cond_0

    .line 5
    sget-object p1, Llive/hms/video/error/ErrorFactory$Action;->SUBSCRIBE:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    :cond_0
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 6
    :cond_1
    sget-object p1, Llive/hms/video/error/ErrorFactory$Action;->PUBLISH:Llive/hms/video/error/ErrorFactory$Action;

    .line 7
    :goto_0
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Llive/hms/video/a/b;->c:Ljava/util/ArrayList;

    return-void
.end method

.method static synthetic d(Llive/hms/video/a/b;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object p0

    invoke-virtual {p0}, Lorg/webrtc/PeerConnection;->c()V

    .line 2
    sget-object p0, Lkotlin/q;->a:Lkotlin/q;

    return-object p0
.end method


# virtual methods
.method public final a(Lorg/webrtc/IceCandidate;)Z
    .locals 1

    const-string v0, "candidate"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/webrtc/PeerConnection;->a(Lorg/webrtc/IceCandidate;)Z

    move-result p1

    return p1
.end method

.method public final b(Lorg/webrtc/MediaStreamTrack;Lorg/webrtc/RtpTransceiver$RtpTransceiverInit;)Lorg/webrtc/RtpTransceiver;
    .locals 1

    const-string v0, "track"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "init"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v0

    invoke-virtual {v0, p1, p2}, Lorg/webrtc/PeerConnection;->b(Lorg/webrtc/MediaStreamTrack;Lorg/webrtc/RtpTransceiver$RtpTransceiverInit;)Lorg/webrtc/RtpTransceiver;

    move-result-object p1

    const-string p2, "nativeConnection.addTransceiver(track, init)"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public c(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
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

    invoke-static {p0, p1}, Llive/hms/video/a/b;->d(Llive/hms/video/a/b;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final e(Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/webrtc/MediaConstraints;",
            "Lkotlin/t/d<",
            "-",
            "Lorg/webrtc/SessionDescription;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "[role="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "] createAnswer: constraints="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "HMSConnection"

    invoke-virtual {v0, v2, v1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v1

    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    new-instance v3, Llive/hms/video/a/b$b;

    invoke-direct {v3, v0, p0, v2}, Llive/hms/video/a/b$b;-><init>(Lkotlinx/coroutines/w;Llive/hms/video/a/b;Llive/hms/video/connection/models/HMSConnectionRole;)V

    invoke-virtual {v1, v3, p1}, Lorg/webrtc/PeerConnection;->d(Lorg/webrtc/SdpObserver;Lorg/webrtc/MediaConstraints;)V

    .line 4
    invoke-interface {v0, p2}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final f(Lorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/webrtc/MediaConstraints;",
            "Lkotlin/t/d<",
            "-",
            "Lorg/webrtc/SessionDescription;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "[role="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "] createOffer: constraints="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "HMSConnection"

    invoke-virtual {v0, v2, v1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 2
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v0

    .line 3
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v1

    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    new-instance v3, Llive/hms/video/a/b$c;

    invoke-direct {v3, p0, v0, v2}, Llive/hms/video/a/b$c;-><init>(Llive/hms/video/a/b;Lkotlinx/coroutines/w;Llive/hms/video/connection/models/HMSConnectionRole;)V

    invoke-virtual {v1, v3, p1}, Lorg/webrtc/PeerConnection;->g(Lorg/webrtc/SdpObserver;Lorg/webrtc/MediaConstraints;)V

    .line 4
    invoke-interface {v0, p2}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final g()Ljava/util/ArrayList;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/ArrayList<",
            "Lorg/webrtc/IceCandidate;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/a/b;->c:Ljava/util/ArrayList;

    return-object v0
.end method

.method public final h()Lorg/webrtc/PeerConnection$IceConnectionState;
    .locals 2

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v0

    invoke-virtual {v0}, Lorg/webrtc/PeerConnection;->k()Lorg/webrtc/PeerConnection$IceConnectionState;

    move-result-object v0

    const-string v1, "nativeConnection.iceConnectionState()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public abstract i()Lorg/webrtc/PeerConnection;
.end method

.method public final j()Lorg/webrtc/SessionDescription;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v0

    invoke-virtual {v0}, Lorg/webrtc/PeerConnection;->h()Lorg/webrtc/SessionDescription;

    move-result-object v0

    return-object v0
.end method

.method public final k()Llive/hms/video/connection/models/HMSConnectionRole;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/b;->a:Llive/hms/video/connection/models/HMSConnectionRole;

    return-object v0
.end method

.method public final l()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lorg/webrtc/RtpSender;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v0

    invoke-virtual {v0}, Lorg/webrtc/PeerConnection;->i()Ljava/util/List;

    move-result-object v0

    const-string v1, "nativeConnection.senders"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final m()Llive/hms/video/signal/a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/a/b;->b:Llive/hms/video/signal/a;

    return-object v0
.end method

.method public final n(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lorg/webrtc/n1;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 1
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v0

    .line 2
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v1

    new-instance v2, Llive/hms/video/a/a;

    invoke-direct {v2, v0}, Llive/hms/video/a/a;-><init>(Lkotlinx/coroutines/w;)V

    invoke-virtual {v1, v2}, Lorg/webrtc/PeerConnection;->j(Lorg/webrtc/RTCStatsCollectorCallback;)V

    .line 3
    invoke-interface {v0, p1}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final o(Lorg/webrtc/RtpSender;)Z
    .locals 1

    const-string v0, "sender"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/webrtc/PeerConnection;->l(Lorg/webrtc/RtpSender;)Z

    move-result p1

    return p1
.end method

.method public final p(Lorg/webrtc/SessionDescription;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/webrtc/SessionDescription;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "[role="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "] setLocalDescription with type="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    iget-object v2, p1, Lorg/webrtc/SessionDescription;->a:Lorg/webrtc/SessionDescription$Type;

    .line 4
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " [size="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    iget-object v2, p1, Lorg/webrtc/SessionDescription;->b:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    .line 6
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "] description="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    iget-object v2, p1, Lorg/webrtc/SessionDescription;->b:Ljava/lang/String;

    .line 8
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "HMSConnection"

    .line 9
    invoke-virtual {v0, v2, v1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 10
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v0

    .line 11
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v1

    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    new-instance v3, Llive/hms/video/a/b$d;

    invoke-direct {v3, v0, p0, v2}, Llive/hms/video/a/b$d;-><init>(Lkotlinx/coroutines/w;Llive/hms/video/a/b;Llive/hms/video/connection/models/HMSConnectionRole;)V

    invoke-virtual {v1, v3, p1}, Lorg/webrtc/PeerConnection;->m(Lorg/webrtc/SdpObserver;Lorg/webrtc/SessionDescription;)V

    .line 12
    invoke-interface {v0, p2}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public final q(Lorg/webrtc/SessionDescription;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lorg/webrtc/SessionDescription;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    .line 2
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "[role="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "] setRemoteDescription with type="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 3
    iget-object v2, p1, Lorg/webrtc/SessionDescription;->a:Lorg/webrtc/SessionDescription$Type;

    .line 4
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " [size="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 5
    iget-object v2, p1, Lorg/webrtc/SessionDescription;->b:Ljava/lang/String;

    invoke-virtual {v2}, Ljava/lang/String;->length()I

    move-result v2

    .line 6
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v2, "] description="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    iget-object v2, p1, Lorg/webrtc/SessionDescription;->b:Ljava/lang/String;

    .line 8
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "HMSConnection"

    .line 9
    invoke-virtual {v0, v2, v1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    .line 10
    invoke-static {v0, v1, v0}, Lkotlinx/coroutines/y;->b(Lkotlinx/coroutines/z1;ILjava/lang/Object;)Lkotlinx/coroutines/w;

    move-result-object v0

    .line 11
    invoke-virtual {p0}, Llive/hms/video/a/b;->i()Lorg/webrtc/PeerConnection;

    move-result-object v1

    invoke-virtual {p0}, Llive/hms/video/a/b;->k()Llive/hms/video/connection/models/HMSConnectionRole;

    move-result-object v2

    new-instance v3, Llive/hms/video/a/b$e;

    invoke-direct {v3, v0, p0, v2}, Llive/hms/video/a/b$e;-><init>(Lkotlinx/coroutines/w;Llive/hms/video/a/b;Llive/hms/video/connection/models/HMSConnectionRole;)V

    invoke-virtual {v1, v3, p1}, Lorg/webrtc/PeerConnection;->n(Lorg/webrtc/SdpObserver;Lorg/webrtc/SessionDescription;)V

    .line 12
    invoke-interface {v0, p2}, Lkotlinx/coroutines/v0;->s(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object p2

    if-ne p1, p2, :cond_0

    return-object p1

    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

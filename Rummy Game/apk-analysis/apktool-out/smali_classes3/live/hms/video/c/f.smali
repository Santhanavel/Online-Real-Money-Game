.class public final Llive/hms/video/c/f;
.super Ljava/lang/Object;
.source "IceCandidateFactory.kt"


# static fields
.field public static final a:Llive/hms/video/c/f;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Llive/hms/video/c/f;

    invoke-direct {v0}, Llive/hms/video/c/f;-><init>()V

    sput-object v0, Llive/hms/video/c/f;->a:Llive/hms/video/c/f;

    const-string v1, "stun:stun.stunprotocol.org:3478"

    .line 1
    invoke-static {v1}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-virtual {v0, v1}, Llive/hms/video/c/f;->a(Ljava/util/List;)Lorg/webrtc/PeerConnection$b;

    move-result-object v0

    .line 2
    invoke-static {v0}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Ljava/util/List;)Lorg/webrtc/PeerConnection$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lorg/webrtc/PeerConnection$b;"
        }
    .end annotation

    const-string v0, "urls"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "Building stun server with urls="

    .line 1
    invoke-static {v0, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "IceCandidateFactory"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lorg/webrtc/PeerConnection$b;->a(Ljava/util/List;)Lorg/webrtc/PeerConnection$b$a;

    move-result-object p1

    .line 3
    invoke-virtual {p1}, Lorg/webrtc/PeerConnection$b$a;->a()Lorg/webrtc/PeerConnection$b;

    move-result-object p1

    const-string v0, "builder.createIceServer()"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

.method public final b(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/PeerConnection$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ")",
            "Lorg/webrtc/PeerConnection$b;"
        }
    .end annotation

    const-string v0, "urls"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "username"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "password"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "Building turn server with urls="

    .line 1
    invoke-static {v0, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "IceCandidateFactory"

    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {p1}, Lorg/webrtc/PeerConnection$b;->a(Ljava/util/List;)Lorg/webrtc/PeerConnection$b$a;

    move-result-object p1

    .line 3
    invoke-virtual {p1, p2}, Lorg/webrtc/PeerConnection$b$a;->c(Ljava/lang/String;)Lorg/webrtc/PeerConnection$b$a;

    .line 4
    invoke-virtual {p1, p3}, Lorg/webrtc/PeerConnection$b$a;->b(Ljava/lang/String;)Lorg/webrtc/PeerConnection$b$a;

    .line 5
    invoke-virtual {p1}, Lorg/webrtc/PeerConnection$b$a;->a()Lorg/webrtc/PeerConnection$b;

    move-result-object p1

    const-string p2, "builder.createIceServer()"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object p1
.end method

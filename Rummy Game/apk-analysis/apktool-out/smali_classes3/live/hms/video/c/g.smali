.class public final Llive/hms/video/c/g;
.super Ljava/lang/Object;
.source "MediaConstraintsFactory.kt"


# static fields
.field public static final a:Llive/hms/video/c/g;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/c/g;

    invoke-direct {v0}, Llive/hms/video/c/g;-><init>()V

    sput-object v0, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;
    .locals 1

    .line 1
    new-instance v0, Lorg/webrtc/MediaConstraints$a;

    invoke-direct {v0, p1, p2}, Lorg/webrtc/MediaConstraints$a;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public final b()Lorg/webrtc/MediaConstraints;
    .locals 5

    .line 1
    new-instance v0, Lorg/webrtc/MediaConstraints;

    invoke-direct {v0}, Lorg/webrtc/MediaConstraints;-><init>()V

    .line 2
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->a:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "OfferToReceiveAudio"

    const-string v4, "false"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->a:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "OfferToReceiveVideo"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->a:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "IceRestart"

    const-string v4, "true"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public final c()Lorg/webrtc/MediaConstraints;
    .locals 5

    .line 1
    new-instance v0, Lorg/webrtc/MediaConstraints;

    invoke-direct {v0}, Lorg/webrtc/MediaConstraints;-><init>()V

    .line 2
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->b:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "googNoiseSuppression"

    const-string v4, "true"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->b:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "googEchoCancellation"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public final d()Lorg/webrtc/MediaConstraints;
    .locals 5

    .line 1
    new-instance v0, Lorg/webrtc/MediaConstraints;

    invoke-direct {v0}, Lorg/webrtc/MediaConstraints;-><init>()V

    .line 2
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->a:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "OfferToReceiveAudio"

    const-string v4, "false"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->a:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "OfferToReceiveVideo"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public final e()Lorg/webrtc/MediaConstraints;
    .locals 5

    .line 1
    new-instance v0, Lorg/webrtc/MediaConstraints;

    invoke-direct {v0}, Lorg/webrtc/MediaConstraints;-><init>()V

    .line 2
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->a:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "OfferToReceiveAudio"

    const-string v4, "false"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    iget-object v1, v0, Lorg/webrtc/MediaConstraints;->a:Ljava/util/List;

    sget-object v2, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    const-string v3, "OfferToReceiveVideo"

    invoke-direct {v2, v3, v4}, Llive/hms/video/c/g;->a(Ljava/lang/String;Ljava/lang/String;)Lorg/webrtc/MediaConstraints$a;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

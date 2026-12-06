.class public final Llive/hms/video/c/d;
.super Ljava/lang/Object;
.source "HMSPeerConnectionFactory.kt"


# static fields
.field public static final a:Llive/hms/video/c/d;

.field static final synthetic b:[Lkotlin/reflect/h;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "[",
            "Lkotlin/reflect/h<",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private static final c:Lkotlin/v/c;

.field private static final d:Lkotlin/v/c;

.field private static final e:Lkotlin/v/c;

.field private static final f:Lkotlin/v/c;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    const-class v0, Llive/hms/video/c/d;

    const/4 v1, 0x4

    new-array v1, v1, [Lkotlin/reflect/h;

    .line 1
    new-instance v2, Lkotlin/u/d/o;

    invoke-static {v0}, Lkotlin/u/d/y;->b(Ljava/lang/Class;)Lkotlin/reflect/b;

    move-result-object v3

    const-string v4, "videoEncoderFactory"

    const-string v5, "getVideoEncoderFactory()Lorg/webrtc/VideoEncoderFactory;"

    invoke-direct {v2, v3, v4, v5}, Lkotlin/u/d/o;-><init>(Lkotlin/reflect/c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v2}, Lkotlin/u/d/y;->d(Lkotlin/u/d/n;)Lkotlin/reflect/e;

    const/4 v3, 0x0

    aput-object v2, v1, v3

    .line 2
    new-instance v2, Lkotlin/u/d/o;

    invoke-static {v0}, Lkotlin/u/d/y;->b(Ljava/lang/Class;)Lkotlin/reflect/b;

    move-result-object v3

    const-string v4, "videoDecoderFactory"

    const-string v5, "getVideoDecoderFactory()Lorg/webrtc/VideoDecoderFactory;"

    invoke-direct {v2, v3, v4, v5}, Lkotlin/u/d/o;-><init>(Lkotlin/reflect/c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v2}, Lkotlin/u/d/y;->d(Lkotlin/u/d/n;)Lkotlin/reflect/e;

    const/4 v3, 0x1

    aput-object v2, v1, v3

    .line 3
    new-instance v2, Lkotlin/u/d/o;

    invoke-static {v0}, Lkotlin/u/d/y;->b(Ljava/lang/Class;)Lkotlin/reflect/b;

    move-result-object v3

    const-string v4, "factory"

    const-string v5, "getFactory()Lorg/webrtc/PeerConnectionFactory;"

    invoke-direct {v2, v3, v4, v5}, Lkotlin/u/d/o;-><init>(Lkotlin/reflect/c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v2}, Lkotlin/u/d/y;->d(Lkotlin/u/d/n;)Lkotlin/reflect/e;

    const/4 v3, 0x2

    aput-object v2, v1, v3

    .line 4
    new-instance v2, Lkotlin/u/d/o;

    invoke-static {v0}, Lkotlin/u/d/y;->b(Ljava/lang/Class;)Lkotlin/reflect/b;

    move-result-object v0

    const-string v3, "analyticsEventsService"

    const-string v4, "getAnalyticsEventsService()Llive/hms/video/events/AnalyticsEventsService;"

    invoke-direct {v2, v0, v3, v4}, Lkotlin/u/d/o;-><init>(Lkotlin/reflect/c;Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {v2}, Lkotlin/u/d/y;->d(Lkotlin/u/d/n;)Lkotlin/reflect/e;

    const/4 v0, 0x3

    aput-object v2, v1, v0

    sput-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    new-instance v0, Llive/hms/video/c/d;

    invoke-direct {v0}, Llive/hms/video/c/d;-><init>()V

    sput-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    .line 5
    sget-object v0, Lkotlin/v/a;->a:Lkotlin/v/a;

    invoke-virtual {v0}, Lkotlin/v/a;->a()Lkotlin/v/c;

    move-result-object v0

    sput-object v0, Llive/hms/video/c/d;->c:Lkotlin/v/c;

    .line 6
    sget-object v0, Lkotlin/v/a;->a:Lkotlin/v/a;

    invoke-virtual {v0}, Lkotlin/v/a;->a()Lkotlin/v/c;

    move-result-object v0

    sput-object v0, Llive/hms/video/c/d;->d:Lkotlin/v/c;

    .line 7
    sget-object v0, Lkotlin/v/a;->a:Lkotlin/v/a;

    invoke-virtual {v0}, Lkotlin/v/a;->a()Lkotlin/v/c;

    move-result-object v0

    sput-object v0, Llive/hms/video/c/d;->e:Lkotlin/v/c;

    .line 8
    sget-object v0, Lkotlin/v/a;->a:Lkotlin/v/a;

    invoke-virtual {v0}, Lkotlin/v/a;->a()Lkotlin/v/c;

    move-result-object v0

    sput-object v0, Llive/hms/video/c/d;->f:Lkotlin/v/c;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method private final a()Llive/hms/video/b/c;
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/c/d;->f:Lkotlin/v/c;

    sget-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    const/4 v2, 0x3

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1}, Lkotlin/v/c;->b(Ljava/lang/Object;Lkotlin/reflect/h;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Llive/hms/video/b/c;

    return-object v0
.end method

.method private static final f(Ljava/lang/String;Lorg/webrtc/Logging$Severity;Ljava/lang/String;)V
    .locals 2

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    const-string v1, "severity"

    .line 2
    invoke-static {p1, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "tag"

    .line 3
    invoke-static {p2, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v1, "message"

    .line 4
    invoke-static {p0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-virtual {v0, p1, p2, p0}, Llive/hms/video/utils/HMSLogger;->q(Lorg/webrtc/Logging$Severity;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic g(Ljava/lang/String;Lorg/webrtc/Logging$Severity;Ljava/lang/String;)V
    .locals 0

    invoke-static {p0, p1, p2}, Llive/hms/video/c/d;->f(Ljava/lang/String;Lorg/webrtc/Logging$Severity;Ljava/lang/String;)V

    return-void
.end method

.method private final h(Landroid/content/Context;)V
    .locals 3

    .line 1
    invoke-static {p1}, Landroid/preference/PreferenceManager;->getDefaultSharedPreferences(Landroid/content/Context;)Landroid/content/SharedPreferences;

    move-result-object p1

    const-string v0, "aec_event"

    const/4 v1, 0x0

    .line 2
    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v1

    if-nez v1, :cond_0

    .line 3
    invoke-static {}, Lorg/webrtc/audio/JavaAudioDeviceModule;->c()Z

    move-result v1

    .line 4
    sget-object v2, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    invoke-virtual {v2, v1}, Llive/hms/video/b/b;->a(Z)Llive/hms/video/b/a;

    move-result-object v1

    .line 5
    invoke-direct {p0}, Llive/hms/video/c/d;->a()Llive/hms/video/b/c;

    move-result-object v2

    invoke-virtual {v2, v1}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 6
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    const/4 v1, 0x1

    invoke-interface {p1, v0, v1}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    :cond_0
    return-void
.end method

.method private final i(Llive/hms/video/b/c;)V
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/c/d;->f:Lkotlin/v/c;

    sget-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    const/4 v2, 0x3

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1, p1}, Lkotlin/v/c;->a(Ljava/lang/Object;Lkotlin/reflect/h;Ljava/lang/Object;)V

    return-void
.end method

.method private final j(Lorg/webrtc/PeerConnectionFactory;)V
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/c/d;->e:Lkotlin/v/c;

    sget-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    const/4 v2, 0x2

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1, p1}, Lkotlin/v/c;->a(Ljava/lang/Object;Lkotlin/reflect/h;Ljava/lang/Object;)V

    return-void
.end method

.method private final k(Lorg/webrtc/VideoDecoderFactory;)V
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/c/d;->d:Lkotlin/v/c;

    sget-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    const/4 v2, 0x1

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1, p1}, Lkotlin/v/c;->a(Ljava/lang/Object;Lkotlin/reflect/h;Ljava/lang/Object;)V

    return-void
.end method

.method private final l(Lorg/webrtc/VideoEncoderFactory;)V
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/c/d;->c:Lkotlin/v/c;

    sget-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1, p1}, Lkotlin/v/c;->a(Ljava/lang/Object;Lkotlin/reflect/h;Ljava/lang/Object;)V

    return-void
.end method


# virtual methods
.method public final b()Lorg/webrtc/PeerConnectionFactory;
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/c/d;->e:Lkotlin/v/c;

    sget-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    const/4 v2, 0x2

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1}, Lkotlin/v/c;->b(Ljava/lang/Object;Lkotlin/reflect/h;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/PeerConnectionFactory;

    return-object v0
.end method

.method public final c()Lorg/webrtc/VideoDecoderFactory;
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/c/d;->d:Lkotlin/v/c;

    sget-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    const/4 v2, 0x1

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1}, Lkotlin/v/c;->b(Ljava/lang/Object;Lkotlin/reflect/h;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/VideoDecoderFactory;

    return-object v0
.end method

.method public final d()Lorg/webrtc/VideoEncoderFactory;
    .locals 3

    .line 1
    sget-object v0, Llive/hms/video/c/d;->c:Lkotlin/v/c;

    sget-object v1, Llive/hms/video/c/d;->b:[Lkotlin/reflect/h;

    const/4 v2, 0x0

    aget-object v1, v1, v2

    invoke-interface {v0, p0, v1}, Lkotlin/v/c;->b(Ljava/lang/Object;Lkotlin/reflect/h;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lorg/webrtc/VideoEncoderFactory;

    return-object v0
.end method

.method public final e(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/b/c;)V
    .locals 7

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsTrackSettings"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsEventsService"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p1}, Lorg/webrtc/PeerConnectionFactory$c;->a(Landroid/content/Context;)Lorg/webrtc/PeerConnectionFactory$c$a;

    move-result-object v0

    const-string v1, "WebRTC-H264HighProfile/Enabled/WebRTC-MediaCodecVideoEncoder-AutomaticResize/Enabled/WebRTC-UseDifferentiatedCellularCosts/Enabled/"

    .line 2
    invoke-virtual {v0, v1}, Lorg/webrtc/PeerConnectionFactory$c$a;->b(Ljava/lang/String;)Lorg/webrtc/PeerConnectionFactory$c$a;

    .line 3
    sget-object v1, Llive/hms/video/c/b;->a:Llive/hms/video/c/b;

    .line 4
    sget-object v2, Lorg/webrtc/Logging$Severity;->LS_VERBOSE:Lorg/webrtc/Logging$Severity;

    .line 5
    invoke-virtual {v0, v1, v2}, Lorg/webrtc/PeerConnectionFactory$c$a;->c(Lorg/webrtc/y0;Lorg/webrtc/Logging$Severity;)Lorg/webrtc/PeerConnectionFactory$c$a;

    .line 6
    invoke-virtual {v0}, Lorg/webrtc/PeerConnectionFactory$c$a;->a()Lorg/webrtc/PeerConnectionFactory$c;

    move-result-object v0

    .line 7
    invoke-static {v0}, Lorg/webrtc/PeerConnectionFactory;->o(Lorg/webrtc/PeerConnectionFactory$c;)V

    .line 8
    invoke-static {}, Lorg/webrtc/NetworkMonitor;->b()Lorg/webrtc/NetworkMonitor;

    move-result-object v0

    sget-object v1, Llive/hms/video/c/a;->a:Llive/hms/video/c/a;

    .line 9
    invoke-virtual {v0, v1}, Lorg/webrtc/NetworkMonitor;->c(Lorg/webrtc/f1;)V

    .line 10
    invoke-direct {p0, p3}, Llive/hms/video/c/d;->i(Llive/hms/video/b/c;)V

    .line 11
    invoke-static {}, Lorg/webrtc/PeerConnectionFactory;->c()Lorg/webrtc/PeerConnectionFactory$b;

    move-result-object p3

    .line 12
    new-instance v0, Lorg/webrtc/PeerConnectionFactory$Options;

    invoke-direct {v0}, Lorg/webrtc/PeerConnectionFactory$Options;-><init>()V

    .line 13
    invoke-virtual {p3, v0}, Lorg/webrtc/PeerConnectionFactory$b;->c(Lorg/webrtc/PeerConnectionFactory$Options;)Lorg/webrtc/PeerConnectionFactory$b;

    .line 14
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    new-instance v1, Llive/hms/video/c/e;

    .line 15
    sget-object v2, Llive/hms/video/utils/r;->a:Llive/hms/video/utils/r;

    invoke-virtual {v2}, Llive/hms/video/utils/r;->a()Lorg/webrtc/m0$b;

    move-result-object v2

    const/4 v3, 0x1

    .line 16
    invoke-direct {v1, v2, v3, v3}, Llive/hms/video/c/e;-><init>(Lorg/webrtc/m0$b;ZZ)V

    invoke-direct {v0, v1}, Llive/hms/video/c/d;->l(Lorg/webrtc/VideoEncoderFactory;)V

    .line 17
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    new-instance v1, Lorg/webrtc/j0;

    sget-object v2, Llive/hms/video/utils/r;->a:Llive/hms/video/utils/r;

    invoke-virtual {v2}, Llive/hms/video/utils/r;->a()Lorg/webrtc/m0$b;

    move-result-object v2

    invoke-direct {v1, v2}, Lorg/webrtc/j0;-><init>(Lorg/webrtc/m0$b;)V

    invoke-direct {v0, v1}, Llive/hms/video/c/d;->k(Lorg/webrtc/VideoDecoderFactory;)V

    .line 18
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v0}, Llive/hms/video/c/d;->d()Lorg/webrtc/VideoEncoderFactory;

    move-result-object v0

    invoke-interface {v0}, Lorg/webrtc/VideoEncoderFactory;->a()[Lorg/webrtc/y1;

    move-result-object v0

    const-string v1, "videoEncoderFactory.supportedCodecs"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 19
    new-instance v1, Ljava/util/ArrayList;

    array-length v2, v0

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 20
    array-length v2, v0

    const/4 v4, 0x0

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v2, :cond_0

    aget-object v6, v0, v5

    add-int/lit8 v5, v5, 0x1

    .line 21
    iget-object v6, v6, Lorg/webrtc/y1;->a:Ljava/lang/String;

    invoke-interface {v1, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const-string v0, "Encoder supported Codecs: "

    invoke-static {v0, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "HMSPeerConnectionFactory"

    .line 22
    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 23
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v0}, Llive/hms/video/c/d;->c()Lorg/webrtc/VideoDecoderFactory;

    move-result-object v0

    invoke-interface {v0}, Lorg/webrtc/VideoDecoderFactory;->a()[Lorg/webrtc/y1;

    move-result-object v0

    const-string v2, "videoDecoderFactory.supportedCodecs"

    invoke-static {v0, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 24
    new-instance v2, Ljava/util/ArrayList;

    array-length v5, v0

    invoke-direct {v2, v5}, Ljava/util/ArrayList;-><init>(I)V

    .line 25
    array-length v5, v0

    :goto_1
    if-ge v4, v5, :cond_1

    aget-object v6, v0, v4

    add-int/lit8 v4, v4, 0x1

    .line 26
    iget-object v6, v6, Lorg/webrtc/y1;->a:Ljava/lang/String;

    invoke-interface {v2, v6}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    const-string v0, "Decoder supported Codecs: "

    invoke-static {v0, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    .line 27
    invoke-static {v1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 28
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v0}, Llive/hms/video/c/d;->d()Lorg/webrtc/VideoEncoderFactory;

    move-result-object v0

    invoke-virtual {p3, v0}, Lorg/webrtc/PeerConnectionFactory$b;->e(Lorg/webrtc/VideoEncoderFactory;)Lorg/webrtc/PeerConnectionFactory$b;

    .line 29
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v0}, Llive/hms/video/c/d;->c()Lorg/webrtc/VideoDecoderFactory;

    move-result-object v0

    invoke-virtual {p3, v0}, Lorg/webrtc/PeerConnectionFactory$b;->d(Lorg/webrtc/VideoDecoderFactory;)Lorg/webrtc/PeerConnectionFactory$b;

    .line 30
    new-instance v0, Llive/hms/video/c/d$a;

    invoke-direct {v0}, Llive/hms/video/c/d$a;-><init>()V

    .line 31
    new-instance v1, Llive/hms/video/c/d$b;

    invoke-direct {v1}, Llive/hms/video/c/d$b;-><init>()V

    .line 32
    invoke-static {p1}, Lorg/webrtc/audio/JavaAudioDeviceModule;->b(Landroid/content/Context;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;

    move-result-object v2

    .line 33
    invoke-virtual {p2}, Llive/hms/video/media/settings/e;->a()Llive/hms/video/media/settings/b;

    move-result-object p2

    if-nez p2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p2}, Llive/hms/video/media/settings/b;->d()Z

    move-result v3

    :goto_2
    invoke-virtual {v2, v3}, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->e(Z)Lorg/webrtc/audio/JavaAudioDeviceModule$f;

    .line 34
    invoke-virtual {v2, v0}, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->b(Lorg/webrtc/audio/JavaAudioDeviceModule$b;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;

    .line 35
    invoke-virtual {v2, v1}, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->d(Lorg/webrtc/audio/JavaAudioDeviceModule$d;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;

    .line 36
    new-instance p2, Llive/hms/video/c/d$c;

    invoke-direct {p2}, Llive/hms/video/c/d$c;-><init>()V

    invoke-virtual {v2, p2}, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->c(Lorg/webrtc/audio/JavaAudioDeviceModule$c;)Lorg/webrtc/audio/JavaAudioDeviceModule$f;

    .line 37
    invoke-virtual {v2}, Lorg/webrtc/audio/JavaAudioDeviceModule$f;->a()Lorg/webrtc/audio/JavaAudioDeviceModule;

    move-result-object p2

    .line 38
    invoke-virtual {p3, p2}, Lorg/webrtc/PeerConnectionFactory$b;->b(Lorg/webrtc/audio/a;)Lorg/webrtc/PeerConnectionFactory$b;

    .line 39
    invoke-virtual {p3}, Lorg/webrtc/PeerConnectionFactory$b;->a()Lorg/webrtc/PeerConnectionFactory;

    move-result-object p2

    const-string p3, "builder.setAudioDeviceModule(javaAudioDeviceModule)\n      .createPeerConnectionFactory()"

    invoke-static {p2, p3}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 40
    invoke-direct {p0, p2}, Llive/hms/video/c/d;->j(Lorg/webrtc/PeerConnectionFactory;)V

    .line 41
    invoke-direct {p0, p1}, Llive/hms/video/c/d;->h(Landroid/content/Context;)V

    return-void
.end method

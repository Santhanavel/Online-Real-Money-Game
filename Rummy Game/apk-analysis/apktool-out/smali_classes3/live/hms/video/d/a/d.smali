.class public final Llive/hms/video/d/a/d;
.super Ljava/lang/Object;
.source "HMSStreamFactory.kt"


# static fields
.field public static final a:Llive/hms/video/d/a/d;

.field private static b:Lorg/webrtc/b2;

.field private static c:Llive/hms/video/plugin/video/a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Llive/hms/video/d/a/d;

    invoke-direct {v0}, Llive/hms/video/d/a/d;-><init>()V

    sput-object v0, Llive/hms/video/d/a/d;->a:Llive/hms/video/d/a/d;

    return-void
.end method

.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic e(Llive/hms/video/d/a/d;ZILjava/lang/Object;)Lorg/webrtc/VideoTrack;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 1
    :cond_0
    invoke-virtual {p0, p1}, Llive/hms/video/d/a/d;->d(Z)Lorg/webrtc/VideoTrack;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    sget-object v0, Llive/hms/video/d/a/d;->c:Llive/hms/video/plugin/video/a;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 2
    sput-object v1, Llive/hms/video/d/a/d;->c:Llive/hms/video/plugin/video/a;

    return-void

    .line 3
    :cond_0
    invoke-virtual {v0}, Llive/hms/video/plugin/video/a;->a()V

    throw v1
.end method

.method public final b(Llive/hms/video/media/settings/b;)Lorg/webrtc/AudioTrack;
    .locals 4

    const-string v0, "settings"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x1

    .line 1
    invoke-static {v0}, Lorg/webrtc/voiceengine/a;->a(Z)V

    .line 2
    invoke-static {v0}, Lorg/webrtc/voiceengine/a;->b(Z)V

    .line 3
    invoke-static {v0}, Lorg/webrtc/voiceengine/a;->c(Z)V

    .line 4
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    .line 5
    invoke-virtual {v0}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object v0

    .line 6
    sget-object v1, Llive/hms/video/c/g;->a:Llive/hms/video/c/g;

    invoke-virtual {v1}, Llive/hms/video/c/g;->c()Lorg/webrtc/MediaConstraints;

    move-result-object v1

    invoke-virtual {v0, v1}, Lorg/webrtc/PeerConnectionFactory;->f(Lorg/webrtc/MediaConstraints;)Lorg/webrtc/y;

    move-result-object v0

    .line 7
    sget-object v1, Llive/hms/video/utils/o;->a:Llive/hms/video/utils/o;

    invoke-virtual {v1}, Llive/hms/video/utils/o;->a()Ljava/lang/String;

    move-result-object v1

    .line 8
    sget-object v2, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v2}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object v2

    invoke-virtual {v2, v1, v0}, Lorg/webrtc/PeerConnectionFactory;->g(Ljava/lang/String;Lorg/webrtc/y;)Lorg/webrtc/AudioTrack;

    move-result-object v0

    .line 9
    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->e()D

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Lorg/webrtc/AudioTrack;->h(D)V

    const-string p1, "Initialized local AudioTrack with id="

    .line 10
    invoke-static {p1, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "HMSStreamHelper"

    invoke-static {v1, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "track"

    .line 11
    invoke-static {v0, p1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0
.end method

.method public final c(Landroid/content/Context;Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/b/c;)Llive/hms/video/media/tracks/j;
    .locals 2

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settings"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsEventsService"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Llive/hms/video/media/tracks/j;

    sget-object v1, Llive/hms/video/d/a/d;->b:Lorg/webrtc/b2;

    if-eqz v1, :cond_0

    invoke-direct {v0, p1, v1, p2, p3}, Llive/hms/video/media/tracks/j;-><init>(Landroid/content/Context;Lorg/webrtc/b2;Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/b/c;)V

    return-object v0

    :cond_0
    const-string p1, "videoSource"

    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final d(Z)Lorg/webrtc/VideoTrack;
    .locals 2

    .line 1
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v0}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object v0

    invoke-virtual {v0, p1}, Lorg/webrtc/PeerConnectionFactory;->l(Z)Lorg/webrtc/b2;

    move-result-object p1

    const-string v0, "HMSPeerConnectionFactory.factory.createVideoSource(isScreenShare)"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object p1, Llive/hms/video/d/a/d;->b:Lorg/webrtc/b2;

    .line 2
    sget-object p1, Llive/hms/video/utils/o;->a:Llive/hms/video/utils/o;

    invoke-virtual {p1}, Llive/hms/video/utils/o;->e()Ljava/lang/String;

    move-result-object p1

    .line 3
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v0}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object v0

    sget-object v1, Llive/hms/video/d/a/d;->b:Lorg/webrtc/b2;

    if-eqz v1, :cond_0

    invoke-virtual {v0, p1, v1}, Lorg/webrtc/PeerConnectionFactory;->n(Ljava/lang/String;Lorg/webrtc/b2;)Lorg/webrtc/VideoTrack;

    move-result-object v0

    const-string v1, "Initialized local VideoTrack with id="

    .line 4
    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "HMSStreamHelper"

    invoke-static {v1, p1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    const-string p1, "track"

    .line 5
    invoke-static {v0, p1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    return-object v0

    :cond_0
    const-string p1, "videoSource"

    .line 6
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

.method public final f(Landroid/content/Context;Landroid/content/Intent;Llive/hms/video/media/settings/HMSVideoTrackSettings;Landroid/app/Notification;Lkotlin/u/c/a;)Llive/hms/video/media/tracks/b;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/content/Intent;",
            "Llive/hms/video/media/settings/HMSVideoTrackSettings;",
            "Landroid/app/Notification;",
            "Lkotlin/u/c/a<",
            "Lkotlin/q;",
            ">;)",
            "Llive/hms/video/media/tracks/b;"
        }
    .end annotation

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "hmsVideoTrackSettings"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "endScreenShare"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/d/a/d;->b:Lorg/webrtc/b2;

    if-nez v0, :cond_0

    .line 2
    sget-object v0, Llive/hms/video/c/d;->a:Llive/hms/video/c/d;

    invoke-virtual {v0}, Llive/hms/video/c/d;->b()Lorg/webrtc/PeerConnectionFactory;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lorg/webrtc/PeerConnectionFactory;->l(Z)Lorg/webrtc/b2;

    move-result-object v0

    const-string v1, "HMSPeerConnectionFactory.factory.createVideoSource(false)"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    sput-object v0, Llive/hms/video/d/a/d;->b:Lorg/webrtc/b2;

    .line 3
    :cond_0
    new-instance v0, Llive/hms/video/media/tracks/h;

    .line 4
    sget-object v4, Llive/hms/video/d/a/d;->b:Lorg/webrtc/b2;

    if-eqz v4, :cond_1

    move-object v2, v0

    move-object v3, p1

    move-object v5, p2

    move-object v6, p3

    move-object v7, p4

    move-object v8, p5

    .line 5
    invoke-direct/range {v2 .. v8}, Llive/hms/video/media/tracks/h;-><init>(Landroid/content/Context;Lorg/webrtc/b2;Landroid/content/Intent;Llive/hms/video/media/settings/HMSVideoTrackSettings;Landroid/app/Notification;Lkotlin/u/c/a;)V

    return-object v0

    :cond_1
    const-string p1, "videoSource"

    .line 6
    invoke-static {p1}, Lkotlin/u/d/l;->q(Ljava/lang/String;)V

    const/4 p1, 0x0

    throw p1
.end method

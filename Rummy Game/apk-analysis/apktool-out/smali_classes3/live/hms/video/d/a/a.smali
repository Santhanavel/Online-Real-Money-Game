.class public final Llive/hms/video/d/a/a;
.super Llive/hms/video/d/a/b;
.source "HMSLocalStream.kt"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Lorg/webrtc/MediaStream;)V
    .locals 1

    const-string v0, "nativeStream"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/d/a/b;-><init>(Lorg/webrtc/MediaStream;)V

    return-void
.end method


# virtual methods
.method public final d(Llive/hms/video/a/f/a;Llive/hms/video/media/tracks/i;)Lorg/webrtc/RtpTransceiver;
    .locals 4

    const-string v0, "connection"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "track"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p2}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v0

    sget-object v1, Llive/hms/video/media/tracks/HMSTrackType;->VIDEO:Llive/hms/video/media/tracks/HMSTrackType;

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-ne v0, v1, :cond_0

    .line 2
    new-instance v0, Lorg/webrtc/RtpParameters$a;

    invoke-direct {v0, v3, v2, v3}, Lorg/webrtc/RtpParameters$a;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    .line 3
    move-object v1, p2

    check-cast v1, Llive/hms/video/media/tracks/e;

    invoke-virtual {v1}, Llive/hms/video/media/tracks/e;->u()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->d()I

    .line 4
    invoke-virtual {v1}, Llive/hms/video/media/tracks/e;->u()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e()I

    .line 5
    invoke-static {v0}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Lorg/webrtc/RtpParameters$a;

    invoke-direct {v0, v3, v2, v3}, Lorg/webrtc/RtpParameters$a;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    .line 7
    move-object v1, p2

    check-cast v1, Llive/hms/video/media/tracks/c;

    invoke-virtual {v1}, Llive/hms/video/media/tracks/c;->p()Llive/hms/video/media/settings/b;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/media/settings/b;->c()I

    .line 8
    invoke-static {v0}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    .line 9
    :goto_0
    new-instance v1, Lorg/webrtc/RtpTransceiver$RtpTransceiverInit;

    .line 10
    sget-object v2, Lorg/webrtc/RtpTransceiver$RtpTransceiverDirection;->SEND_ONLY:Lorg/webrtc/RtpTransceiver$RtpTransceiverDirection;

    .line 11
    invoke-virtual {p0}, Llive/hms/video/d/a/b;->b()Lorg/webrtc/MediaStream;

    move-result-object v3

    invoke-virtual {v3}, Lorg/webrtc/MediaStream;->d()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object v3

    .line 12
    invoke-direct {v1, v2, v3, v0}, Lorg/webrtc/RtpTransceiver$RtpTransceiverInit;-><init>(Lorg/webrtc/RtpTransceiver$RtpTransceiverDirection;Ljava/util/List;Ljava/util/List;)V

    .line 13
    invoke-virtual {p2}, Llive/hms/video/media/tracks/i;->b()Lorg/webrtc/MediaStreamTrack;

    move-result-object v2

    invoke-virtual {p1, v2, v1}, Llive/hms/video/a/b;->b(Lorg/webrtc/MediaStreamTrack;Lorg/webrtc/RtpTransceiver$RtpTransceiverInit;)Lorg/webrtc/RtpTransceiver;

    move-result-object p1

    .line 14
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "[streamId="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/d/a/b;->b()Lorg/webrtc/MediaStream;

    move-result-object v2

    invoke-virtual {v2}, Lorg/webrtc/MediaStream;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "] publishTrack trackId="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 15
    invoke-virtual {p2}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v2

    .line 16
    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " kind="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 17
    invoke-virtual {p2}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object p2

    .line 18
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " sendEncodings="

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, ", Added transceiver: mid="

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {p1}, Lorg/webrtc/RtpTransceiver;->b()Ljava/lang/String;

    move-result-object p2

    .line 20
    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "HMSLocalStream"

    .line 21
    invoke-static {v0, p2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    return-object p1
.end method

.method public final e(Llive/hms/video/a/f/a;Llive/hms/video/media/tracks/i;)V
    .locals 4

    const-string v0, "connection"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "track"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p1}, Llive/hms/video/a/b;->l()Ljava/util/List;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lorg/webrtc/RtpSender;

    .line 3
    invoke-virtual {v1}, Lorg/webrtc/RtpSender;->d()Lorg/webrtc/RtpParameters;

    .line 4
    invoke-virtual {v1}, Lorg/webrtc/RtpSender;->f()Lorg/webrtc/MediaStreamTrack;

    move-result-object v2

    if-eqz v2, :cond_0

    .line 5
    invoke-virtual {v2}, Lorg/webrtc/MediaStreamTrack;->e()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2}, Llive/hms/video/media/tracks/i;->b()Lorg/webrtc/MediaStreamTrack;

    move-result-object v3

    invoke-virtual {v3}, Lorg/webrtc/MediaStreamTrack;->e()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 6
    invoke-virtual {p1, v1}, Llive/hms/video/a/b;->o(Lorg/webrtc/RtpSender;)Z

    .line 7
    invoke-virtual {p0}, Llive/hms/video/d/a/b;->c()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->remove(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    return-void

    .line 8
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Cannot find "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, " in locally stored tracks"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 9
    :cond_2
    invoke-virtual {p0}, Llive/hms/video/d/a/b;->a()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Cannot find sender track in streamId="

    invoke-static {p2, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string p2, "HMSLocalStream"

    invoke-static {p2, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

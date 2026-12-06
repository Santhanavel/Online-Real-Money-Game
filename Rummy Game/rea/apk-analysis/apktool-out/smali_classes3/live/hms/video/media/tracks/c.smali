.class public final Llive/hms/video/media/tracks/c;
.super Llive/hms/video/media/tracks/a;
.source "HMSLocalAudioTrack.kt"

# interfaces
.implements Llive/hms/video/media/tracks/d;


# instance fields
.field private final i:Llive/hms/video/d/a/a;

.field private j:Llive/hms/video/signal/a;

.field private k:Lorg/webrtc/RtpTransceiver;

.field private l:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "-",
            "Llive/hms/video/media/tracks/d;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field private m:Llive/hms/video/media/settings/b;

.field private n:D


# direct methods
.method public constructor <init>(Llive/hms/video/d/a/a;Lorg/webrtc/AudioTrack;Llive/hms/video/media/settings/b;Ljava/lang/String;)V
    .locals 2

    const-string v0, "stream"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nativeTrack"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settings"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2, p4}, Llive/hms/video/media/tracks/a;-><init>(Llive/hms/video/d/a/b;Lorg/webrtc/AudioTrack;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Llive/hms/video/media/tracks/c;->i:Llive/hms/video/d/a/a;

    .line 3
    iput-object p3, p0, Llive/hms/video/media/tracks/c;->m:Llive/hms/video/media/settings/b;

    .line 4
    invoke-virtual {p0}, Llive/hms/video/media/tracks/c;->r()Llive/hms/video/d/a/a;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/d/a/b;->c()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 5
    invoke-virtual {p3}, Llive/hms/video/media/settings/b;->e()D

    move-result-wide v0

    invoke-virtual {p2, v0, v1}, Lorg/webrtc/AudioTrack;->h(D)V

    .line 6
    invoke-virtual {p3}, Llive/hms/video/media/settings/b;->e()D

    move-result-wide p1

    iput-wide p1, p0, Llive/hms/video/media/tracks/c;->n:D

    return-void
.end method


# virtual methods
.method public bridge synthetic d()Llive/hms/video/d/a/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/c;->r()Llive/hms/video/d/a/a;

    move-result-object v0

    return-object v0
.end method

.method public final o()Lkotlin/u/c/l;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lkotlin/u/c/l<",
            "Llive/hms/video/media/tracks/d;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/c;->l:Lkotlin/u/c/l;

    return-object v0
.end method

.method public final p()Llive/hms/video/media/settings/b;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/c;->m:Llive/hms/video/media/settings/b;

    return-object v0
.end method

.method public final q()Llive/hms/video/signal/a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/c;->j:Llive/hms/video/signal/a;

    return-object v0
.end method

.method public r()Llive/hms/video/d/a/a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/c;->i:Llive/hms/video/d/a/a;

    return-object v0
.end method

.method public final s()Lorg/webrtc/RtpTransceiver;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/c;->k:Lorg/webrtc/RtpTransceiver;

    return-object v0
.end method

.method public final t()D
    .locals 2

    .line 1
    iget-wide v0, p0, Llive/hms/video/media/tracks/c;->n:D

    return-wide v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSLocalAudioTrack{trackId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", isEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->g()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", settings="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/media/tracks/c;->m:Llive/hms/video/media/settings/b;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public u(Z)V
    .locals 7

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v0

    if-ne v0, p1, :cond_0

    return-void

    .line 2
    :cond_0
    invoke-virtual {p0, p1}, Llive/hms/video/media/tracks/i;->m(Z)V

    .line 3
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v2, 0x0

    const/4 v3, 0x0

    new-instance v4, Llive/hms/video/media/tracks/c$a;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, v0}, Llive/hms/video/media/tracks/c$a;-><init>(Llive/hms/video/media/tracks/c;ZLkotlin/t/d;)V

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final v(Lkotlin/u/c/l;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/l<",
            "-",
            "Llive/hms/video/media/tracks/d;",
            "Lkotlin/q;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/c;->l:Lkotlin/u/c/l;

    return-void
.end method

.method public final w(Llive/hms/video/media/settings/b;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/settings/b;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/c;->p()Llive/hms/video/media/settings/b;

    move-result-object p2

    invoke-virtual {p2}, Llive/hms/video/media/settings/b;->b()Llive/hms/video/media/codec/HMSAudioCodec;

    move-result-object p2

    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->b()Llive/hms/video/media/codec/HMSAudioCodec;

    move-result-object v0

    if-ne p2, v0, :cond_1

    .line 2
    invoke-virtual {p0}, Llive/hms/video/media/tracks/c;->s()Lorg/webrtc/RtpTransceiver;

    move-result-object p2

    if-eqz p2, :cond_0

    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->c()I

    move-result p2

    invoke-virtual {p0}, Llive/hms/video/media/tracks/c;->p()Llive/hms/video/media/settings/b;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/media/settings/b;->c()I

    move-result v0

    if-eq p2, v0, :cond_0

    .line 3
    new-instance p2, Lorg/webrtc/RtpParameters$a;

    const/4 v0, 0x1

    const/4 v1, 0x0

    invoke-direct {p2, v1, v0, v1}, Lorg/webrtc/RtpParameters$a;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->c()I

    move-result v0

    mul-int/lit16 v0, v0, 0x3e8

    invoke-static {v0}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    .line 5
    invoke-virtual {p0}, Llive/hms/video/media/tracks/c;->s()Lorg/webrtc/RtpTransceiver;

    move-result-object v0

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v0}, Lorg/webrtc/RtpTransceiver;->c()Lorg/webrtc/RtpSender;

    move-result-object v0

    invoke-virtual {v0}, Lorg/webrtc/RtpSender;->d()Lorg/webrtc/RtpParameters;

    move-result-object v0

    .line 6
    iget-object v1, v0, Lorg/webrtc/RtpParameters;->a:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->clear()V

    .line 7
    iget-object v1, v0, Lorg/webrtc/RtpParameters;->a:Ljava/util/List;

    invoke-interface {v1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    invoke-virtual {p0}, Llive/hms/video/media/tracks/c;->s()Lorg/webrtc/RtpTransceiver;

    move-result-object p2

    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p2}, Lorg/webrtc/RtpTransceiver;->c()Lorg/webrtc/RtpSender;

    move-result-object p2

    invoke-virtual {p2, v0}, Lorg/webrtc/RtpSender;->e(Lorg/webrtc/RtpParameters;)Z

    .line 9
    :cond_0
    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->e()D

    move-result-wide v0

    invoke-virtual {p0, v0, v1}, Llive/hms/video/media/tracks/c;->z(D)V

    .line 10
    iput-object p1, p0, Llive/hms/video/media/tracks/c;->m:Llive/hms/video/media/settings/b;

    .line 11
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 12
    :cond_1
    sget-object v0, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 13
    sget-object v1, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    .line 14
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot change from "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/media/tracks/c;->p()Llive/hms/video/media/settings/b;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/media/settings/b;->b()Llive/hms/video/media/codec/HMSAudioCodec;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " to "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Llive/hms/video/media/settings/b;->b()Llive/hms/video/media/codec/HMSAudioCodec;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " for "

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xc

    const/4 v6, 0x0

    .line 15
    invoke-static/range {v0 .. v6}, Llive/hms/video/error/ErrorFactory$c;->d(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    throw p1
.end method

.method public final x(Llive/hms/video/signal/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/c;->j:Llive/hms/video/signal/a;

    return-void
.end method

.method public final y(Lorg/webrtc/RtpTransceiver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/c;->k:Lorg/webrtc/RtpTransceiver;

    return-void
.end method

.method public final z(D)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->b()Lorg/webrtc/MediaStreamTrack;

    move-result-object v0

    check-cast v0, Lorg/webrtc/AudioTrack;

    invoke-virtual {v0, p1, p2}, Lorg/webrtc/AudioTrack;->h(D)V

    .line 2
    iput-wide p1, p0, Llive/hms/video/media/tracks/c;->n:D

    return-void
.end method

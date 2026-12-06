.class public final Llive/hms/video/media/tracks/f;
.super Llive/hms/video/media/tracks/a;
.source "HMSRemoteAudioTrack.kt"


# instance fields
.field private final i:Llive/hms/video/d/a/c;

.field private j:D


# direct methods
.method public static final synthetic o(Llive/hms/video/media/tracks/f;ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Llive/hms/video/media/tracks/i;->k(ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public bridge synthetic d()Llive/hms/video/d/a/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/f;->p()Llive/hms/video/d/a/c;

    move-result-object v0

    return-object v0
.end method

.method public p()Llive/hms/video/d/a/c;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/f;->i:Llive/hms/video/d/a/c;

    return-object v0
.end method

.method public final q()D
    .locals 2

    .line 1
    iget-wide v0, p0, Llive/hms/video/media/tracks/f;->j:D

    return-wide v0
.end method

.method public r()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->g()Z

    move-result v0

    return v0
.end method

.method public s(Z)V
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/media/tracks/f$a;

    const/4 v1, 0x0

    invoke-direct {v3, p0, p1, v1}, Llive/hms/video/media/tracks/f$a;-><init>(Llive/hms/video/media/tracks/f;ZLkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final t(D)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->b()Lorg/webrtc/MediaStreamTrack;

    move-result-object v0

    check-cast v0, Lorg/webrtc/AudioTrack;

    invoke-virtual {v0, p1, p2}, Lorg/webrtc/AudioTrack;->h(D)V

    .line 2
    iput-wide p1, p0, Llive/hms/video/media/tracks/f;->j:D

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSRemoteAudioTrack{trackId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", isEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->g()Z

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

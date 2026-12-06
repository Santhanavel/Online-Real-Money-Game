.class public abstract Llive/hms/video/media/tracks/i;
.super Ljava/lang/Object;
.source "HMSTrack.kt"


# instance fields
.field private final a:Llive/hms/video/d/a/b;

.field private final b:Lorg/webrtc/MediaStreamTrack;

.field private c:Ljava/lang/String;

.field private final d:Ljava/lang/String;

.field private e:Ljava/lang/String;

.field private f:Z

.field private g:Z


# direct methods
.method public constructor <init>(Llive/hms/video/d/a/b;Lorg/webrtc/MediaStreamTrack;Ljava/lang/String;)V
    .locals 1

    const-string v0, "stream"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nativeTrack"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/media/tracks/i;->a:Llive/hms/video/d/a/b;

    .line 3
    iput-object p2, p0, Llive/hms/video/media/tracks/i;->b:Lorg/webrtc/MediaStreamTrack;

    .line 4
    iput-object p3, p0, Llive/hms/video/media/tracks/i;->c:Ljava/lang/String;

    .line 5
    invoke-virtual {p2}, Lorg/webrtc/MediaStreamTrack;->e()Ljava/lang/String;

    move-result-object p1

    const-string p2, "nativeTrack.id()"

    invoke-static {p1, p2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Llive/hms/video/media/tracks/i;->d:Ljava/lang/String;

    .line 6
    new-instance p1, Ljava/lang/String;

    invoke-direct {p1}, Ljava/lang/String;-><init>()V

    iput-object p1, p0, Llive/hms/video/media/tracks/i;->e:Ljava/lang/String;

    .line 7
    iget-object p1, p0, Llive/hms/video/media/tracks/i;->b:Lorg/webrtc/MediaStreamTrack;

    invoke-virtual {p1}, Lorg/webrtc/MediaStreamTrack;->c()Z

    move-result p1

    iput-boolean p1, p0, Llive/hms/video/media/tracks/i;->g:Z

    return-void
.end method

.method private final j(Z)V
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/i;->b:Lorg/webrtc/MediaStreamTrack;

    invoke-virtual {v0, p1}, Lorg/webrtc/MediaStreamTrack;->f(Z)Z

    .line 2
    iput-boolean p1, p0, Llive/hms/video/media/tracks/i;->g:Z

    return-void
.end method

.method static synthetic l(Llive/hms/video/media/tracks/i;ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Llive/hms/video/media/tracks/i;->j(Z)V

    .line 2
    sget-object p0, Lkotlin/q;->a:Lkotlin/q;

    return-object p0
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/i;->e:Ljava/lang/String;

    return-object v0
.end method

.method public final b()Lorg/webrtc/MediaStreamTrack;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/i;->b:Lorg/webrtc/MediaStreamTrack;

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/i;->c:Ljava/lang/String;

    return-object v0
.end method

.method public d()Llive/hms/video/d/a/b;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/i;->a:Llive/hms/video/d/a/b;

    return-object v0
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/i;->d:Ljava/lang/String;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/i;->d:Ljava/lang/String;

    if-eqz p1, :cond_0

    check-cast p1, Llive/hms/video/media/tracks/i;

    iget-object p1, p1, Llive/hms/video/media/tracks/i;->d:Ljava/lang/String;

    invoke-static {v0, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_0
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type live.hms.video.media.tracks.HMSTrack"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public abstract f()Llive/hms/video/media/tracks/HMSTrackType;
.end method

.method public final g()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Llive/hms/video/media/tracks/i;->g:Z

    return v0
.end method

.method public final h()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Llive/hms/video/media/tracks/i;->f:Z

    return v0
.end method

.method public final i(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/i;->e:Ljava/lang/String;

    return-void
.end method

.method public k(ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-static {p0, p1, p2}, Llive/hms/video/media/tracks/i;->l(Llive/hms/video/media/tracks/i;ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final m(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Llive/hms/video/media/tracks/i;->f:Z

    return-void
.end method

.method public final n(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/i;->c:Ljava/lang/String;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSTrack(trackId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/media/tracks/i;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", isEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Llive/hms/video/media/tracks/i;->g:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", type="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

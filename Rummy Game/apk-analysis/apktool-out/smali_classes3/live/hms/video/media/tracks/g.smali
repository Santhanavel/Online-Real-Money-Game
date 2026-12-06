.class public final Llive/hms/video/media/tracks/g;
.super Llive/hms/video/media/tracks/k;
.source "HMSRemoteVideoTrack.kt"


# instance fields
.field private final j:Llive/hms/video/d/a/c;

.field private final k:Lkotlin/u/c/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/q<",
            "Ljava/lang/Boolean;",
            "Llive/hms/video/media/tracks/g;",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private final l:Ljava/lang/String;

.field private m:Llive/hms/video/media/settings/HMSSimulcastLayer;

.field private n:Z


# direct methods
.method public static final synthetic s(Llive/hms/video/media/tracks/g;Lorg/webrtc/VideoSink;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Llive/hms/video/media/tracks/k;->o(Lorg/webrtc/VideoSink;)V

    return-void
.end method

.method public static final synthetic t(Llive/hms/video/media/tracks/g;)Lkotlin/u/c/q;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/media/tracks/g;->k:Lkotlin/u/c/q;

    return-object p0
.end method

.method public static final synthetic u(Llive/hms/video/media/tracks/g;Lorg/webrtc/VideoSink;)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Llive/hms/video/media/tracks/k;->q(Lorg/webrtc/VideoSink;)V

    return-void
.end method

.method public static final synthetic v(Llive/hms/video/media/tracks/g;ZLkotlin/t/d;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-super {p0, p1, p2}, Llive/hms/video/media/tracks/i;->k(ZLkotlin/t/d;)Ljava/lang/Object;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final A(Llive/hms/video/media/settings/HMSSimulcastLayer;)V
    .locals 7

    const-string v0, "layer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/media/tracks/g$d;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, v0}, Llive/hms/video/media/tracks/g$d;-><init>(Llive/hms/video/media/tracks/g;Llive/hms/video/media/settings/HMSSimulcastLayer;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    .line 2
    iput-object p1, p0, Llive/hms/video/media/tracks/g;->m:Llive/hms/video/media/settings/HMSSimulcastLayer;

    return-void
.end method

.method public B(Z)V
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/media/tracks/g$b;

    const/4 v1, 0x0

    invoke-direct {v3, p0, p1, v1}, Llive/hms/video/media/tracks/g$b;-><init>(Llive/hms/video/media/tracks/g;ZLkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public bridge synthetic d()Llive/hms/video/d/a/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/g;->x()Llive/hms/video/d/a/c;

    move-result-object v0

    return-object v0
.end method

.method public o(Lorg/webrtc/VideoSink;)V
    .locals 7

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/media/tracks/g$a;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, v0}, Llive/hms/video/media/tracks/g$a;-><init>(Llive/hms/video/media/tracks/g;Lorg/webrtc/VideoSink;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public p()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Llive/hms/video/media/tracks/g;->n:Z

    return v0
.end method

.method public q(Lorg/webrtc/VideoSink;)V
    .locals 7

    const-string v0, "sink"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v1, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v4, Llive/hms/video/media/tracks/g$c;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, v0}, Llive/hms/video/media/tracks/g$c;-><init>(Llive/hms/video/media/tracks/g;Lorg/webrtc/VideoSink;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public r(Z)V
    .locals 1

    .line 1
    iget-boolean v0, p0, Llive/hms/video/media/tracks/g;->n:Z

    if-eq p1, v0, :cond_1

    .line 2
    iput-boolean p1, p0, Llive/hms/video/media/tracks/g;->n:Z

    if-eqz p1, :cond_0

    .line 3
    sget-object p1, Llive/hms/video/media/settings/HMSSimulcastLayer;->NONE:Llive/hms/video/media/settings/HMSSimulcastLayer;

    iput-object p1, p0, Llive/hms/video/media/tracks/g;->m:Llive/hms/video/media/settings/HMSSimulcastLayer;

    goto :goto_0

    .line 4
    :cond_0
    sget-object p1, Llive/hms/video/media/settings/HMSSimulcastLayer;->HIGH:Llive/hms/video/media/settings/HMSSimulcastLayer;

    iput-object p1, p0, Llive/hms/video/media/tracks/g;->m:Llive/hms/video/media/settings/HMSSimulcastLayer;

    :cond_1
    :goto_0
    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSRemoteVideoTrack{trackId="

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

.method public final w()Llive/hms/video/media/settings/HMSSimulcastLayer;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/g;->m:Llive/hms/video/media/settings/HMSSimulcastLayer;

    return-object v0
.end method

.method public x()Llive/hms/video/d/a/c;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/g;->j:Llive/hms/video/d/a/c;

    return-object v0
.end method

.method public final y()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/g;->l:Ljava/lang/String;

    return-object v0
.end method

.method public z()Z
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/i;->g()Z

    move-result v0

    return v0
.end method

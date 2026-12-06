.class public final Llive/hms/video/media/tracks/e;
.super Llive/hms/video/media/tracks/k;
.source "HMSLocalVideoTrack.kt"

# interfaces
.implements Llive/hms/video/media/tracks/d;


# instance fields
.field private final j:Llive/hms/video/d/a/a;

.field private final k:Llive/hms/video/media/tracks/b;

.field private l:Llive/hms/video/signal/a;

.field private m:Lorg/webrtc/RtpTransceiver;

.field private n:Lkotlin/u/c/l;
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

.field private o:Llive/hms/video/media/settings/HMSVideoTrackSettings;


# direct methods
.method public constructor <init>(Llive/hms/video/d/a/a;Lorg/webrtc/VideoTrack;Llive/hms/video/media/settings/HMSVideoTrackSettings;Llive/hms/video/media/tracks/b;Ljava/lang/String;)V
    .locals 1

    const-string v0, "stream"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "nativeTrack"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "settings"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "capturer"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "source"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1, p2, p5}, Llive/hms/video/media/tracks/k;-><init>(Llive/hms/video/d/a/b;Lorg/webrtc/VideoTrack;Ljava/lang/String;)V

    .line 2
    iput-object p1, p0, Llive/hms/video/media/tracks/e;->j:Llive/hms/video/d/a/a;

    .line 3
    iput-object p4, p0, Llive/hms/video/media/tracks/e;->k:Llive/hms/video/media/tracks/b;

    .line 4
    iput-object p3, p0, Llive/hms/video/media/tracks/e;->o:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 5
    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->w()Llive/hms/video/d/a/a;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/d/a/b;->c()Ljava/util/ArrayList;

    move-result-object p1

    invoke-virtual {p1, p0}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    iget-object p1, p0, Llive/hms/video/media/tracks/e;->k:Llive/hms/video/media/tracks/b;

    invoke-interface {p1}, Llive/hms/video/media/tracks/b;->start()V

    return-void
.end method

.method public static synthetic F(Llive/hms/video/media/tracks/e;Llive/hms/video/e/d;ILjava/lang/Object;)Lkotlinx/coroutines/z1;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 1
    :cond_0
    invoke-virtual {p0, p1}, Llive/hms/video/media/tracks/e;->E(Llive/hms/video/e/d;)Lkotlinx/coroutines/z1;

    move-result-object p0

    return-object p0
.end method

.method public static final synthetic s(Llive/hms/video/media/tracks/e;)Llive/hms/video/media/tracks/b;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/media/tracks/e;->k:Llive/hms/video/media/tracks/b;

    return-object p0
.end method


# virtual methods
.method public final A(Llive/hms/video/media/settings/HMSVideoTrackSettings;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/settings/HMSVideoTrackSettings;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    instance-of v0, p2, Llive/hms/video/media/tracks/e$b;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/media/tracks/e$b;

    iget v1, v0, Llive/hms/video/media/tracks/e$b;->e:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/media/tracks/e$b;->e:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/media/tracks/e$b;

    invoke-direct {v0, p0, p2}, Llive/hms/video/media/tracks/e$b;-><init>(Llive/hms/video/media/tracks/e;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/media/tracks/e$b;->c:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    .line 1
    iget v2, v0, Llive/hms/video/media/tracks/e$b;->e:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    iget-object p1, v0, Llive/hms/video/media/tracks/e$b;->b:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/media/settings/HMSVideoTrackSettings;

    iget-object v0, v0, Llive/hms/video/media/tracks/e$b;->a:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/media/tracks/e;

    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_1

    .line 2
    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_2
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->u()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object p2

    invoke-virtual {p2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c()Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object p2

    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c()Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object v2

    if-ne p2, v2, :cond_6

    .line 5
    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->x()Lorg/webrtc/RtpTransceiver;

    move-result-object p2

    if-eqz p2, :cond_4

    .line 6
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->d()I

    move-result p2

    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->u()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->d()I

    move-result v2

    if-ne p2, v2, :cond_3

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e()I

    move-result p2

    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->u()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e()I

    move-result v2

    if-eq p2, v2, :cond_4

    .line 8
    :cond_3
    new-instance p2, Lorg/webrtc/RtpParameters$a;

    const/4 v2, 0x0

    invoke-direct {p2, v2, v3, v2}, Lorg/webrtc/RtpParameters$a;-><init>(Ljava/lang/String;ZLjava/lang/Double;)V

    .line 9
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->d()I

    move-result v2

    mul-int/lit16 v2, v2, 0x3e8

    invoke-static {v2}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    .line 10
    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->e()I

    move-result v2

    invoke-static {v2}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    .line 11
    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->x()Lorg/webrtc/RtpTransceiver;

    move-result-object v2

    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v2}, Lorg/webrtc/RtpTransceiver;->c()Lorg/webrtc/RtpSender;

    move-result-object v2

    invoke-virtual {v2}, Lorg/webrtc/RtpSender;->d()Lorg/webrtc/RtpParameters;

    move-result-object v2

    .line 12
    iget-object v4, v2, Lorg/webrtc/RtpParameters;->a:Ljava/util/List;

    invoke-interface {v4}, Ljava/util/List;->clear()V

    .line 13
    iget-object v4, v2, Lorg/webrtc/RtpParameters;->a:Ljava/util/List;

    invoke-interface {v4, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 14
    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->x()Lorg/webrtc/RtpTransceiver;

    move-result-object p2

    invoke-static {p2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {p2}, Lorg/webrtc/RtpTransceiver;->c()Lorg/webrtc/RtpSender;

    move-result-object p2

    invoke-virtual {p2, v2}, Lorg/webrtc/RtpSender;->e(Lorg/webrtc/RtpParameters;)Z

    .line 15
    :cond_4
    iget-object p2, p0, Llive/hms/video/media/tracks/e;->k:Llive/hms/video/media/tracks/b;

    check-cast p2, Llive/hms/video/media/tracks/j;

    iput-object p0, v0, Llive/hms/video/media/tracks/e$b;->a:Ljava/lang/Object;

    iput-object p1, v0, Llive/hms/video/media/tracks/e$b;->b:Ljava/lang/Object;

    iput v3, v0, Llive/hms/video/media/tracks/e$b;->e:I

    invoke-virtual {p2, p1, v0}, Llive/hms/video/media/tracks/j;->e(Llive/hms/video/media/settings/HMSVideoTrackSettings;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p2

    if-ne p2, v1, :cond_5

    return-object v1

    :cond_5
    move-object v0, p0

    .line 16
    :goto_1
    iput-object p1, v0, Llive/hms/video/media/tracks/e;->o:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    .line 17
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    .line 18
    :cond_6
    sget-object v0, Llive/hms/video/error/ErrorFactory$c;->a:Llive/hms/video/error/ErrorFactory$c;

    .line 19
    sget-object v1, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    .line 20
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot change from "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->u()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c()Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, " to "

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Llive/hms/video/media/settings/HMSVideoTrackSettings;->c()Llive/hms/video/media/codec/HMSVideoCodec;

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

    .line 21
    invoke-static/range {v0 .. v6}, Llive/hms/video/error/ErrorFactory$c;->d(Llive/hms/video/error/ErrorFactory$c;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    throw p1
.end method

.method public final B(Llive/hms/video/signal/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/e;->l:Llive/hms/video/signal/a;

    return-void
.end method

.method public final C(Lorg/webrtc/RtpTransceiver;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/media/tracks/e;->m:Lorg/webrtc/RtpTransceiver;

    return-void
.end method

.method public final D()V
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/media/tracks/e$c;

    const/4 v1, 0x0

    invoke-direct {v3, p0, v1}, Llive/hms/video/media/tracks/e$c;-><init>(Llive/hms/video/media/tracks/e;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final E(Llive/hms/video/e/d;)Lkotlinx/coroutines/z1;
    .locals 6

    .line 1
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    new-instance v3, Llive/hms/video/media/tracks/e$d;

    const/4 v1, 0x0

    invoke-direct {v3, p0, p1, v1}, Llive/hms/video/media/tracks/e$d;-><init>(Llive/hms/video/media/tracks/e;Llive/hms/video/e/d;Lkotlin/t/d;)V

    const/4 v2, 0x0

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic d()Llive/hms/video/d/a/b;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/media/tracks/e;->w()Llive/hms/video/d/a/a;

    move-result-object v0

    return-object v0
.end method

.method public final t()Lkotlin/u/c/l;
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
    iget-object v0, p0, Llive/hms/video/media/tracks/e;->n:Lkotlin/u/c/l;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSLocalVideoTrack{trackId="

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

    iget-object v1, p0, Llive/hms/video/media/tracks/e;->o:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", capturer="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/media/tracks/e;->k:Llive/hms/video/media/tracks/b;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x7d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u()Llive/hms/video/media/settings/HMSVideoTrackSettings;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/e;->o:Llive/hms/video/media/settings/HMSVideoTrackSettings;

    return-object v0
.end method

.method public final v()Llive/hms/video/signal/a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/e;->l:Llive/hms/video/signal/a;

    return-object v0
.end method

.method public w()Llive/hms/video/d/a/a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/e;->j:Llive/hms/video/d/a/a;

    return-object v0
.end method

.method public final x()Lorg/webrtc/RtpTransceiver;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/tracks/e;->m:Lorg/webrtc/RtpTransceiver;

    return-object v0
.end method

.method public y(Z)V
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

    new-instance v4, Llive/hms/video/media/tracks/e$a;

    const/4 v0, 0x0

    invoke-direct {v4, p0, p1, v0}, Llive/hms/video/media/tracks/e$a;-><init>(Llive/hms/video/media/tracks/e;ZLkotlin/t/d;)V

    const/4 v5, 0x3

    const/4 v6, 0x0

    invoke-static/range {v1 .. v6}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

.method public final z(Lkotlin/u/c/l;)V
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
    iput-object p1, p0, Llive/hms/video/media/tracks/e;->n:Lkotlin/u/c/l;

    return-void
.end method

.class final Llive/hms/video/media/tracks/g$d;
.super Lkotlin/t/j/a/k;
.source "HMSRemoteVideoTrack.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/media/tracks/g;->A(Llive/hms/video/media/settings/HMSSimulcastLayer;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/o0;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.media.tracks.HMSRemoteVideoTrack$setLayer$1"
    f = "HMSRemoteVideoTrack.kt"
    l = {
        0x63
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/media/tracks/g;

.field final synthetic d:Llive/hms/video/media/settings/HMSSimulcastLayer;


# direct methods
.method constructor <init>(Llive/hms/video/media/tracks/g;Llive/hms/video/media/settings/HMSSimulcastLayer;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/g;",
            "Llive/hms/video/media/settings/HMSSimulcastLayer;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/media/tracks/g$d;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/media/tracks/g$d;->c:Llive/hms/video/media/tracks/g;

    iput-object p2, p0, Llive/hms/video/media/tracks/g$d;->d:Llive/hms/video/media/settings/HMSSimulcastLayer;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/media/tracks/g$d;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/media/tracks/g$d;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/media/tracks/g$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance p1, Llive/hms/video/media/tracks/g$d;

    iget-object v0, p0, Llive/hms/video/media/tracks/g$d;->c:Llive/hms/video/media/tracks/g;

    iget-object v1, p0, Llive/hms/video/media/tracks/g$d;->d:Llive/hms/video/media/settings/HMSSimulcastLayer;

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/media/tracks/g$d;-><init>(Llive/hms/video/media/tracks/g;Llive/hms/video/media/settings/HMSSimulcastLayer;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/media/tracks/g$d;->b:I

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    if-ne v0, v1, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Llive/hms/video/media/tracks/g$d;->c:Llive/hms/video/media/tracks/g;

    invoke-virtual {p1}, Llive/hms/video/media/tracks/g;->x()Llive/hms/video/d/a/c;

    move-result-object p1

    iget-object v0, p0, Llive/hms/video/media/tracks/g$d;->d:Llive/hms/video/media/settings/HMSSimulcastLayer;

    iput v1, p0, Llive/hms/video/media/tracks/g$d;->b:I

    invoke-virtual {p1, v0, p0}, Llive/hms/video/d/a/c;->d(Llive/hms/video/media/settings/HMSSimulcastLayer;Lkotlin/t/d;)Ljava/lang/Object;

    const/4 p1, 0x0

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/media/tracks/g$d;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.class final Llive/hms/video/a/d/m$c;
.super Lkotlin/t/j/a/k;
.source "TrackDegradation.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/m;->T(Llive/hms/video/media/tracks/g;Llive/hms/video/e/p;)V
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
    c = "live.hms.video.connection.degredation.TrackDegradation$fireDegradeUpdateForTrack$1"
    f = "TrackDegradation.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/media/tracks/g;

.field final synthetic d:Llive/hms/video/e/p;

.field final synthetic e:Llive/hms/video/a/d/m;


# direct methods
.method constructor <init>(Llive/hms/video/media/tracks/g;Llive/hms/video/e/p;Llive/hms/video/a/d/m;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/media/tracks/g;",
            "Llive/hms/video/e/p;",
            "Llive/hms/video/a/d/m;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/m$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/d/m$c;->c:Llive/hms/video/media/tracks/g;

    iput-object p2, p0, Llive/hms/video/a/d/m$c;->d:Llive/hms/video/e/p;

    iput-object p3, p0, Llive/hms/video/a/d/m$c;->e:Llive/hms/video/a/d/m;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p4}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/m$c;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/a/d/m$c;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/a/d/m$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 3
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

    new-instance p1, Llive/hms/video/a/d/m$c;

    iget-object v0, p0, Llive/hms/video/a/d/m$c;->c:Llive/hms/video/media/tracks/g;

    iget-object v1, p0, Llive/hms/video/a/d/m$c;->d:Llive/hms/video/e/p;

    iget-object v2, p0, Llive/hms/video/a/d/m$c;->e:Llive/hms/video/a/d/m;

    invoke-direct {p1, v0, v1, v2, p2}, Llive/hms/video/a/d/m$c;-><init>(Llive/hms/video/media/tracks/g;Llive/hms/video/e/p;Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 4

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/a/d/m$c;->b:I

    if-nez v0, :cond_1

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Llive/hms/video/a/d/m$c;->c:Llive/hms/video/media/tracks/g;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Llive/hms/video/media/tracks/g;->r(Z)V

    .line 3
    iget-object p1, p0, Llive/hms/video/a/d/m$c;->c:Llive/hms/video/media/tracks/g;

    sget-object v0, Llive/hms/video/media/settings/HMSSimulcastLayer;->NONE:Llive/hms/video/media/settings/HMSSimulcastLayer;

    invoke-virtual {p1, v0}, Llive/hms/video/media/tracks/g;->A(Llive/hms/video/media/settings/HMSSimulcastLayer;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/a/d/m$c;->d:Llive/hms/video/e/p;

    iget-object v0, p0, Llive/hms/video/a/d/m$c;->c:Llive/hms/video/media/tracks/g;

    invoke-virtual {v0}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Llive/hms/video/e/p;->r(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 5
    iget-object v0, p0, Llive/hms/video/a/d/m$c;->e:Llive/hms/video/a/d/m;

    invoke-static {v0}, Llive/hms/video/a/d/m;->f(Llive/hms/video/a/d/m;)Lkotlin/u/c/l;

    move-result-object v0

    new-instance v1, Llive/hms/video/sdk/models/x$h;

    sget-object v2, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_DEGRADED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    iget-object v3, p0, Llive/hms/video/a/d/m$c;->c:Llive/hms/video/media/tracks/g;

    invoke-direct {v1, v2, v3, p1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-static {v1}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 6
    :cond_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/m$c;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.class final Llive/hms/video/a/d/m$d$b;
.super Lkotlin/t/j/a/k;
.source "TrackDegradation.kt"

# interfaces
.implements Lkotlin/u/c/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/m$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/q<",
        "Llive/hms/video/a/d/d;",
        "Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;",
        "Lkotlin/t/d<",
        "-",
        "Llive/hms/video/sdk/managers/r$b;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3$2"
    f = "TrackDegradation.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field synthetic c:Ljava/lang/Object;

.field synthetic d:Ljava/lang/Object;


# direct methods
.method constructor <init>(Lkotlin/t/d;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/m$d$b;",
            ">;)V"
        }
    .end annotation

    const/4 v0, 0x3

    invoke-direct {p0, v0, p1}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/a/d/d;Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/d;",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/sdk/managers/r$b;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Llive/hms/video/a/d/m$d$b;

    invoke-direct {v0, p3}, Llive/hms/video/a/d/m$d$b;-><init>(Lkotlin/t/d;)V

    iput-object p1, v0, Llive/hms/video/a/d/m$d$b;->c:Ljava/lang/Object;

    iput-object p2, v0, Llive/hms/video/a/d/m$d$b;->d:Ljava/lang/Object;

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {v0, p1}, Llive/hms/video/a/d/m$d$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Llive/hms/video/a/d/d;

    check-cast p2, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    check-cast p3, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2, p3}, Llive/hms/video/a/d/m$d$b;->a(Llive/hms/video/a/d/d;Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/a/d/m$d$b;->b:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Llive/hms/video/a/d/m$d$b;->c:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/a/d/d;

    iget-object v0, p0, Llive/hms/video/a/d/m$d$b;->d:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    .line 2
    new-instance v1, Llive/hms/video/sdk/managers/r$b;

    invoke-direct {v1, p1, v0}, Llive/hms/video/sdk/managers/r$b;-><init>(Llive/hms/video/a/d/d;Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;)V

    return-object v1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

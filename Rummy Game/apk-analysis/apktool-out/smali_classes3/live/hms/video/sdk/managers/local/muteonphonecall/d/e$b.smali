.class final Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;
.super Lkotlin/t/j/a/k;
.source "PhoneMutingUseCase.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->g(Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;Lkotlin/u/c/a;Lkotlinx/coroutines/flow/e;Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.managers.local.muteonphonecall.helpers.PhoneMutingUseCase$execute$2"
    f = "PhoneMutingUseCase.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

.field final synthetic e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

.field final synthetic f:Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;

.field final synthetic g:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Llive/hms/video/sdk/models/enums/HMSRoomUpdate;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;Lkotlin/u/c/l;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;",
            "Lkotlin/u/c/l<",
            "-",
            "Llive/hms/video/sdk/models/enums/HMSRoomUpdate;",
            "Lkotlin/q;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    iput-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

    iput-object p3, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->f:Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;

    iput-object p4, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->g:Lkotlin/u/c/l;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 7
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

    new-instance v6, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;

    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    iget-object v2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

    iget-object v3, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->f:Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;

    iget-object v4, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->g:Lkotlin/u/c/l;

    move-object v0, v6

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;Lkotlin/u/c/l;Lkotlin/t/d;)V

    iput-object p1, v6, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->c:Ljava/lang/Object;

    return-object v6
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->b:I

    if-nez v0, :cond_5

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->c:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;

    .line 2
    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/d$a;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/d/d$a;

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

    invoke-interface {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;->d()Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {p1, v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->d(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Ljava/lang/Boolean;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

    invoke-interface {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;->a()Ljava/lang/Boolean;

    move-result-object v0

    invoke-static {p1, v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->e(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Ljava/lang/Boolean;)V

    .line 5
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->f:Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;

    invoke-interface {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    move-result-object v0

    invoke-static {p1, v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->f(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;)V

    .line 6
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

    const/4 v0, 0x0

    invoke-interface {p1, v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;->b(Z)V

    .line 7
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

    invoke-interface {p1, v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;->c(Z)V

    .line 8
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->f:Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;

    sget-object v1, Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;->PEERS_MUTE:Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    invoke-interface {p1, v1, v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;->b(Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;Z)V

    .line 9
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->g:Lkotlin/u/c/l;

    sget-object v0, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->ROOM_MUTED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-interface {p1, v0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_3

    .line 10
    :cond_0
    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/d$b;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/d/d$b;

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_4

    .line 11
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    invoke-static {p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;)Ljava/lang/Boolean;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    .line 12
    invoke-interface {v0, p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;->b(Z)V

    .line 13
    :goto_0
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    invoke-static {p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->b(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;)Ljava/lang/Boolean;

    move-result-object p1

    if-nez p1, :cond_2

    goto :goto_1

    :cond_2
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->e:Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    .line 14
    invoke-interface {v0, p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;->c(Z)V

    .line 15
    :goto_1
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    invoke-static {p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->c(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;)Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->f:Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;

    const/4 v1, 0x1

    .line 16
    invoke-interface {v0, p1, v1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;->b(Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;Z)V

    .line 17
    :goto_2
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->g:Lkotlin/u/c/l;

    sget-object v0, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->ROOM_UNMUTED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-interface {p1, v0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 18
    :cond_4
    :goto_3
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

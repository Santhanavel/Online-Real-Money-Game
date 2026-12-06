.class public final Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;
.super Ljava/lang/Object;
.source "PhoneMutingUseCase.kt"


# instance fields
.field private a:Ljava/lang/Boolean;

.field private b:Ljava/lang/Boolean;

.field private c:Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->a:Ljava/lang/Boolean;

    return-object p0
.end method

.method public static final synthetic b(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->b:Ljava/lang/Boolean;

    return-object p0
.end method

.method public static final synthetic c(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;)Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->c:Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    return-object p0
.end method

.method public static final synthetic d(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->a:Ljava/lang/Boolean;

    return-void
.end method

.method public static final synthetic e(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->b:Ljava/lang/Boolean;

    return-void
.end method

.method public static final synthetic f(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->c:Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    return-void
.end method


# virtual methods
.method public final g(Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;Lkotlin/u/c/a;Lkotlinx/coroutines/flow/e;Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;",
            "Lkotlin/u/c/a<",
            "Ljava/lang/Boolean;",
            ">;",
            "Lkotlinx/coroutines/flow/e<",
            "+",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;",
            "Lkotlin/u/c/l<",
            "-",
            "Llive/hms/video/sdk/models/enums/HMSRoomUpdate;",
            "Lkotlin/q;",
            ">;)",
            "Lkotlinx/coroutines/flow/e<",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;"
        }
    .end annotation

    const-string v0, "localMc"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "peerMc"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "enabled"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "audioFocusFlow"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fireRoomMuteUpdate"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {p4}, Lkotlinx/coroutines/flow/g;->h(Lkotlinx/coroutines/flow/e;)Lkotlinx/coroutines/flow/e;

    move-result-object p4

    .line 2
    new-instance v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a;

    invoke-direct {v0, p4, p3}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$a;-><init>(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/a;)V

    .line 3
    new-instance p3, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;

    const/4 v6, 0x0

    move-object v1, p3

    move-object v2, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p5

    invoke-direct/range {v1 .. v6}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e$b;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;Lkotlin/u/c/l;Lkotlin/t/d;)V

    invoke-static {v0, p3}, Lkotlinx/coroutines/flow/g;->u(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    return-object p1
.end method

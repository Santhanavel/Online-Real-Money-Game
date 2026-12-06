.class public final Llive/hms/video/sdk/managers/local/muteonphonecall/b;
.super Ljava/lang/Object;
.source "MuteOnPhoneCallManager.kt"


# instance fields
.field private final a:Llive/hms/video/e/p;

.field private final b:Lkotlinx/coroutines/flow/e;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/flow/e<",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/lang/String;


# direct methods
.method public constructor <init>(Llive/hms/video/e/p;Lkotlinx/coroutines/flow/e;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/p;",
            "Lkotlinx/coroutines/flow/e<",
            "+",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;)V"
        }
    .end annotation

    const-string v0, "store"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "audioFocusFlow"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a:Llive/hms/video/e/p;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->b:Lkotlinx/coroutines/flow/e;

    const-string p1, "MuteOnPhoneCallManager"

    .line 4
    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->c:Ljava/lang/String;

    return-void
.end method

.method public static final synthetic a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a:Llive/hms/video/e/p;

    return-object p0
.end method

.method public static final synthetic b(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->c:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic c(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;
    .locals 0

    .line 1
    invoke-direct {p0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->e()Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    move-result-object p0

    return-object p0
.end method

.method private final e()Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;
    .locals 9

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->c:Ljava/lang/String;

    const-string v2, "Checking if peers are muted"

    invoke-virtual {v0, v1, v2}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a:Llive/hms/video/e/p;

    invoke-virtual {v0}, Llive/hms/video/e/p;->u()Ljava/util/List;

    move-result-object v0

    .line 3
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lkotlin/collections/m;->r(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 5
    check-cast v2, Lkotlin/k;

    .line 6
    invoke-virtual {v2}, Lkotlin/k;->d()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/e/p$c;

    invoke-virtual {v2}, Llive/hms/video/e/p$c;->b()Llive/hms/video/media/tracks/i;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 7
    :cond_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-interface {v1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    instance-of v3, v2, Llive/hms/video/media/tracks/f;

    if-eqz v3, :cond_1

    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    .line 9
    :cond_2
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->c:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Received "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, " to check"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 10
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :cond_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_5

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    move-object v3, v2

    check-cast v3, Llive/hms/video/media/tracks/f;

    invoke-virtual {v3}, Llive/hms/video/media/tracks/f;->q()D

    move-result-wide v3

    const-wide/16 v5, 0x0

    const/4 v7, 0x1

    cmpg-double v8, v3, v5

    if-nez v8, :cond_4

    const/4 v3, 0x1

    goto :goto_2

    :cond_4
    const/4 v3, 0x0

    :goto_2
    xor-int/2addr v3, v7

    if-eqz v3, :cond_3

    goto :goto_3

    :cond_5
    const/4 v2, 0x0

    :goto_3
    if-eqz v2, :cond_6

    .line 11
    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;->PEERS_UNMUTED:Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    goto :goto_4

    .line 12
    :cond_6
    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-eqz v0, :cond_7

    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;->NO_PEERS:Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    goto :goto_4

    .line 13
    :cond_7
    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;->PEERS_MUTE:Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    .line 14
    :goto_4
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->c:Ljava/lang/String;

    const-string v3, "Done checking if peers are muted"

    invoke-virtual {v1, v2, v3}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method


# virtual methods
.method public final d(Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;)",
            "Lkotlinx/coroutines/flow/e<",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;"
        }
    .end annotation

    const-string v0, "fireUpdates"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v2, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;

    invoke-direct {v2, p0, p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$d;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/b;Lkotlin/u/c/l;)V

    .line 2
    new-instance v3, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;

    invoke-direct {v3, p0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)V

    .line 3
    new-instance v1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;

    invoke-direct {v1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;-><init>()V

    .line 4
    new-instance v4, Llive/hms/video/sdk/managers/local/muteonphonecall/b$a;

    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a:Llive/hms/video/e/p;

    invoke-direct {v4, v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$a;-><init>(Ljava/lang/Object;)V

    .line 5
    iget-object v5, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->b:Lkotlinx/coroutines/flow/e;

    .line 6
    new-instance v6, Llive/hms/video/sdk/managers/local/muteonphonecall/b$b;

    invoke-direct {v6, p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$b;-><init>(Lkotlin/u/c/l;)V

    .line 7
    invoke-virtual/range {v1 .. v6}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/e;->g(Llive/hms/video/sdk/managers/local/muteonphonecall/d/b;Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;Lkotlin/u/c/a;Lkotlinx/coroutines/flow/e;Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    .line 8
    new-instance v0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/b;Lkotlin/t/d;)V

    invoke-static {p1, v0}, Lkotlinx/coroutines/flow/g;->d(Lkotlinx/coroutines/flow/e;Lkotlin/u/c/q;)Lkotlinx/coroutines/flow/e;

    move-result-object p1

    return-object p1
.end method

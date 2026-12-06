.class public final Llive/hms/video/sdk/managers/d;
.super Ljava/lang/Object;
.source "InitialPeerListManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$p;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/e/p;

.field private final b:Llive/hms/video/sdk/managers/l;

.field private final c:Llive/hms/video/sdk/managers/e;

.field private final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Llive/hms/video/e/p;Llive/hms/video/sdk/managers/l;Llive/hms/video/sdk/managers/e;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onTrackAddManager"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onPeerJoinManager"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/managers/d;->a:Llive/hms/video/e/p;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/managers/d;->b:Llive/hms/video/sdk/managers/l;

    .line 4
    iput-object p3, p0, Llive/hms/video/sdk/managers/d;->c:Llive/hms/video/sdk/managers/e;

    .line 5
    const-class p1, Llive/hms/video/sdk/managers/d;

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Llive/hms/video/sdk/managers/d;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/d;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$p;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$p;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "params"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    iget-object v1, p0, Llive/hms/video/sdk/managers/d;->d:Ljava/lang/String;

    const-string v2, "TAG"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$p;->d()Llive/hms/video/sdk/models/k$h;

    move-result-object v3

    const/4 v4, 0x0

    if-nez v3, :cond_0

    move-object v3, v4

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Llive/hms/video/sdk/models/k$h;->e()Ljava/lang/String;

    move-result-object v3

    :goto_0
    const-string v5, "session id : "

    invoke-static {v5, v3}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-static {v1, v3}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v1, p0, Llive/hms/video/sdk/managers/d;->d:Ljava/lang/String;

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$p;->d()Llive/hms/video/sdk/models/k$h;

    move-result-object v2

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Llive/hms/video/sdk/models/k$h;->d()Ljava/lang/String;

    move-result-object v4

    :goto_1
    const-string v2, "room id : "

    invoke-static {v2, v4}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$p;->b()[Llive/hms/video/sdk/models/k$l;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    :cond_2
    if-ge v4, v2, :cond_3

    aget-object v5, v1, v4

    add-int/lit8 v4, v4, 0x1

    .line 5
    iget-object v6, p0, Llive/hms/video/sdk/managers/d;->c:Llive/hms/video/sdk/managers/e;

    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$l;->g()Llive/hms/video/sdk/models/k$n;

    move-result-object v7

    invoke-virtual {v6, v7}, Llive/hms/video/sdk/managers/e;->b(Llive/hms/video/sdk/models/k$n;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 6
    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$l;->f()[Llive/hms/video/sdk/models/k$z;

    move-result-object v6

    .line 7
    array-length v7, v6

    const/4 v8, 0x0

    :goto_2
    if-ge v8, v7, :cond_2

    aget-object v9, v6, v8

    add-int/lit8 v8, v8, 0x1

    .line 8
    iget-object v10, p0, Llive/hms/video/sdk/managers/d;->b:Llive/hms/video/sdk/managers/l;

    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$l;->d()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v9, v11}, Llive/hms/video/sdk/managers/l;->d(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)[Llive/hms/video/sdk/models/x;

    move-result-object v9

    invoke-static {v0, v9}, Lkotlin/collections/m;->v(Ljava/util/Collection;[Ljava/lang/Object;)Z

    goto :goto_2

    .line 9
    :cond_3
    new-instance v1, Llive/hms/video/sdk/managers/t;

    invoke-direct {v1}, Llive/hms/video/sdk/managers/t;-><init>()V

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$p;->d()Llive/hms/video/sdk/models/k$h;

    move-result-object p1

    invoke-virtual {p0}, Llive/hms/video/sdk/managers/d;->a()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v1, p1, v2}, Llive/hms/video/sdk/managers/t;->a(Llive/hms/video/sdk/models/k$h;Llive/hms/video/e/p;)Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-object v0
.end method

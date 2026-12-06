.class public final Llive/hms/video/sdk/managers/o;
.super Ljava/lang/Object;
.source "ReconnectPeerListManager.kt"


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

.field private final c:Llive/hms/video/sdk/managers/m;

.field private final d:Llive/hms/video/sdk/managers/e;

.field private final e:Llive/hms/video/sdk/managers/f;

.field private final f:Llive/hms/video/sdk/managers/n;

.field private final g:Llive/hms/video/sdk/managers/i;


# direct methods
.method public constructor <init>(Llive/hms/video/e/p;Llive/hms/video/sdk/managers/l;Llive/hms/video/sdk/managers/m;Llive/hms/video/sdk/managers/e;Llive/hms/video/sdk/managers/f;Llive/hms/video/sdk/managers/n;Llive/hms/video/sdk/managers/i;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onTrackAddManager"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onTrackRemoveManager"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onPeerJoinManager"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onPeerLeaveManager"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onTrackUpdateManager"

    invoke-static {p6, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "onPeerUpdateManager"

    invoke-static {p7, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/managers/o;->a:Llive/hms/video/e/p;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/managers/o;->b:Llive/hms/video/sdk/managers/l;

    .line 4
    iput-object p3, p0, Llive/hms/video/sdk/managers/o;->c:Llive/hms/video/sdk/managers/m;

    .line 5
    iput-object p4, p0, Llive/hms/video/sdk/managers/o;->d:Llive/hms/video/sdk/managers/e;

    .line 6
    iput-object p5, p0, Llive/hms/video/sdk/managers/o;->e:Llive/hms/video/sdk/managers/f;

    .line 7
    iput-object p6, p0, Llive/hms/video/sdk/managers/o;->f:Llive/hms/video/sdk/managers/n;

    .line 8
    iput-object p7, p0, Llive/hms/video/sdk/managers/o;->g:Llive/hms/video/sdk/managers/i;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/o;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$p;)Ljava/util/List;
    .locals 13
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
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/o;->a()Llive/hms/video/e/p;

    move-result-object v1

    new-instance v2, Llive/hms/video/sdk/managers/o$a;

    invoke-direct {v2, p1}, Llive/hms/video/sdk/managers/o$a;-><init>(Llive/hms/video/sdk/models/k$p;)V

    invoke-virtual {v1, v2}, Llive/hms/video/e/p;->f(Lkotlin/u/c/l;)[Llive/hms/video/sdk/models/n;

    move-result-object v1

    .line 3
    array-length v2, v1

    const/4 v3, 0x0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v2, :cond_0

    aget-object v5, v1, v4

    add-int/lit8 v4, v4, 0x1

    .line 4
    new-instance v6, Llive/hms/video/sdk/models/k$o;

    .line 5
    invoke-virtual {v5}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v7

    .line 6
    invoke-virtual {v5}, Llive/hms/video/sdk/models/l;->e()Llive/hms/video/sdk/models/z/b;

    move-result-object v8

    invoke-virtual {v8}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v8

    .line 7
    new-instance v9, Llive/hms/video/sdk/models/k$m;

    .line 8
    invoke-virtual {v5}, Llive/hms/video/sdk/models/l;->g()Ljava/lang/String;

    move-result-object v10

    .line 9
    invoke-virtual {v5}, Llive/hms/video/sdk/models/l;->f()Ljava/lang/String;

    move-result-object v5

    const-string v11, ""

    .line 10
    invoke-direct {v9, v10, v5, v11}, Llive/hms/video/sdk/models/k$m;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-direct {v6, v7, v8, v9}, Llive/hms/video/sdk/models/k$o;-><init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/k$m;)V

    .line 12
    iget-object v5, p0, Llive/hms/video/sdk/managers/o;->e:Llive/hms/video/sdk/managers/f;

    invoke-virtual {v5, v6}, Llive/hms/video/sdk/managers/f;->b(Llive/hms/video/sdk/models/k$o;)Ljava/util/List;

    move-result-object v5

    invoke-interface {v0, v5}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    .line 13
    :cond_0
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$p;->b()[Llive/hms/video/sdk/models/k$l;

    move-result-object v1

    array-length v2, v1

    const/4 v4, 0x0

    :cond_1
    if-ge v4, v2, :cond_9

    aget-object v5, v1, v4

    add-int/lit8 v4, v4, 0x1

    .line 14
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/o;->a()Llive/hms/video/e/p;

    move-result-object v6

    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$l;->d()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v6, v7}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v6

    if-nez v6, :cond_2

    const/4 v6, 0x0

    goto/16 :goto_5

    .line 15
    :cond_2
    new-instance v7, Ljava/util/ArrayList;

    invoke-virtual {v6}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v8

    invoke-direct {v7, v8}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    .line 16
    invoke-virtual {v6}, Llive/hms/video/sdk/models/l;->b()Llive/hms/video/media/tracks/a;

    move-result-object v8

    if-nez v8, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 17
    :goto_1
    invoke-virtual {v6}, Llive/hms/video/sdk/models/l;->k()Llive/hms/video/media/tracks/k;

    move-result-object v8

    if-nez v8, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v7, v8}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    :goto_2
    invoke-interface {v7}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :cond_5
    :goto_3
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v8

    check-cast v8, Llive/hms/video/media/tracks/i;

    .line 19
    invoke-virtual {v8}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v5, v9}, Llive/hms/video/sdk/models/k$l;->a(Ljava/lang/String;)Z

    move-result v9

    if-nez v9, :cond_5

    .line 20
    iget-object v9, p0, Llive/hms/video/sdk/managers/o;->c:Llive/hms/video/sdk/managers/m;

    const-string v10, "track"

    invoke-static {v8, v10}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v9, v8}, Llive/hms/video/sdk/managers/m;->b(Llive/hms/video/media/tracks/i;)Ljava/util/List;

    move-result-object v8

    invoke-interface {v0, v8}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_3

    .line 21
    :cond_6
    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$l;->f()[Llive/hms/video/sdk/models/k$z;

    move-result-object v7

    .line 22
    array-length v8, v7

    const/4 v9, 0x0

    :goto_4
    if-ge v9, v8, :cond_8

    aget-object v10, v7, v9

    add-int/lit8 v9, v9, 0x1

    .line 23
    invoke-virtual {v10}, Llive/hms/video/sdk/models/k$z;->c()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v6, v11}, Llive/hms/video/sdk/models/l;->j(Ljava/lang/String;)Llive/hms/video/media/tracks/i;

    move-result-object v11

    if-nez v11, :cond_7

    .line 24
    iget-object v11, p0, Llive/hms/video/sdk/managers/o;->b:Llive/hms/video/sdk/managers/l;

    invoke-virtual {v6}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v10, v12}, Llive/hms/video/sdk/managers/l;->d(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)[Llive/hms/video/sdk/models/x;

    move-result-object v10

    invoke-static {v0, v10}, Lkotlin/collections/m;->v(Ljava/util/Collection;[Ljava/lang/Object;)Z

    goto :goto_4

    .line 25
    :cond_7
    iget-object v11, p0, Llive/hms/video/sdk/managers/o;->f:Llive/hms/video/sdk/managers/n;

    invoke-virtual {v6}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v12

    invoke-virtual {v11, v10, v12}, Llive/hms/video/sdk/managers/n;->b(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)Ljava/util/List;

    move-result-object v10

    invoke-interface {v0, v10}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_4

    .line 26
    :cond_8
    iget-object v6, p0, Llive/hms/video/sdk/managers/o;->g:Llive/hms/video/sdk/managers/i;

    invoke-virtual {v6, v5}, Llive/hms/video/sdk/managers/i;->b(Llive/hms/video/sdk/models/k$l;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    move-result v6

    invoke-static {v6}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v6

    :goto_5
    if-nez v6, :cond_1

    .line 27
    iget-object v6, p0, Llive/hms/video/sdk/managers/o;->d:Llive/hms/video/sdk/managers/e;

    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$l;->g()Llive/hms/video/sdk/models/k$n;

    move-result-object v7

    invoke-virtual {v6, v7}, Llive/hms/video/sdk/managers/e;->b(Llive/hms/video/sdk/models/k$n;)Ljava/util/List;

    move-result-object v6

    invoke-interface {v0, v6}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 28
    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$l;->f()[Llive/hms/video/sdk/models/k$z;

    move-result-object v6

    .line 29
    array-length v7, v6

    const/4 v8, 0x0

    :goto_6
    if-ge v8, v7, :cond_1

    aget-object v9, v6, v8

    add-int/lit8 v8, v8, 0x1

    .line 30
    iget-object v10, p0, Llive/hms/video/sdk/managers/o;->b:Llive/hms/video/sdk/managers/l;

    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$l;->d()Ljava/lang/String;

    move-result-object v11

    invoke-virtual {v10, v9, v11}, Llive/hms/video/sdk/managers/l;->d(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)[Llive/hms/video/sdk/models/x;

    move-result-object v9

    invoke-static {v0, v9}, Lkotlin/collections/m;->v(Ljava/util/Collection;[Ljava/lang/Object;)Z

    goto :goto_6

    .line 31
    :cond_9
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$p;->d()Llive/hms/video/sdk/models/k$h;

    move-result-object v1

    if-nez v1, :cond_a

    goto :goto_7

    :cond_a
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$p;->a()I

    move-result v2

    invoke-virtual {v1, v2}, Llive/hms/video/sdk/models/k$h;->h(I)V

    .line 32
    :goto_7
    new-instance v1, Llive/hms/video/sdk/managers/t;

    invoke-direct {v1}, Llive/hms/video/sdk/managers/t;-><init>()V

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$p;->d()Llive/hms/video/sdk/models/k$h;

    move-result-object p1

    invoke-virtual {p0}, Llive/hms/video/sdk/managers/o;->a()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v1, p1, v2}, Llive/hms/video/sdk/managers/t;->a(Llive/hms/video/sdk/models/k$h;Llive/hms/video/e/p;)Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    return-object v0
.end method

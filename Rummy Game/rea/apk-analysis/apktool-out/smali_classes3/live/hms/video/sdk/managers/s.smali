.class public final Llive/hms/video/sdk/managers/s;
.super Ljava/lang/Object;
.source "TrackUpdateRequestedManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$c0;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/e/p;


# direct methods
.method public constructor <init>(Llive/hms/video/e/p;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/sdk/managers/s;->a:Llive/hms/video/e/p;

    return-void
.end method

.method private final b(ZLjava/lang/String;Llive/hms/video/media/tracks/i;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/lang/String;",
            "Llive/hms/video/media/tracks/i;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/s;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v1

    .line 3
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/s;->a()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v2, p2}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object p2

    if-eqz v1, :cond_3

    if-eqz p3, :cond_3

    if-eqz p1, :cond_2

    .line 4
    instance-of v2, p3, Llive/hms/video/media/tracks/c;

    if-eqz v2, :cond_0

    .line 5
    move-object v2, p3

    check-cast v2, Llive/hms/video/media/tracks/c;

    invoke-virtual {v2, p1}, Llive/hms/video/media/tracks/c;->u(Z)V

    goto :goto_0

    .line 6
    :cond_0
    instance-of v2, p3, Llive/hms/video/media/tracks/e;

    if-eqz v2, :cond_1

    .line 7
    move-object v2, p3

    check-cast v2, Llive/hms/video/media/tracks/e;

    invoke-virtual {v2, p1}, Llive/hms/video/media/tracks/e;->y(Z)V

    .line 8
    :cond_1
    :goto_0
    new-instance v2, Llive/hms/video/sdk/models/x$h;

    sget-object v3, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_MUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    invoke-direct {v2, v3, p3, v1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    :cond_2
    new-instance v1, Llive/hms/video/sdk/models/x$e;

    invoke-direct {v1, p3, p2, p1}, Llive/hms/video/sdk/models/x$e;-><init>(Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;Z)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_3
    return-object v0
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/s;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public final c(Llive/hms/video/sdk/models/k$c;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$c;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "params"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/media/tracks/HMSTrackType;->Companion:Llive/hms/video/media/tracks/HMSTrackType$a;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c;->d()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Llive/hms/video/media/tracks/HMSTrackType$a;->a(Ljava/lang/String;)Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v0

    .line 2
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/s;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    :goto_0
    move-object v3, v2

    goto :goto_7

    .line 3
    :cond_0
    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->a()[Llive/hms/video/media/tracks/i;

    move-result-object v1

    if-nez v1, :cond_1

    goto :goto_0

    .line 4
    :cond_1
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 5
    array-length v4, v1

    const/4 v5, 0x0

    const/4 v6, 0x0

    :cond_2
    :goto_1
    if-ge v6, v4, :cond_a

    aget-object v7, v1, v6

    add-int/lit8 v6, v6, 0x1

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c;->c()Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x1

    if-eqz v8, :cond_4

    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    move-result v8

    if-nez v8, :cond_3

    goto :goto_2

    :cond_3
    const/4 v8, 0x0

    goto :goto_3

    :cond_4
    :goto_2
    const/4 v8, 0x1

    :goto_3
    if-nez v8, :cond_5

    invoke-virtual {v7}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v8

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c;->c()Ljava/lang/String;

    move-result-object v10

    invoke-static {v8, v10}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    .line 7
    :cond_5
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c;->d()Ljava/lang/String;

    move-result-object v8

    if-eqz v8, :cond_7

    invoke-interface {v8}, Ljava/lang/CharSequence;->length()I

    move-result v8

    if-nez v8, :cond_6

    goto :goto_4

    :cond_6
    const/4 v8, 0x0

    goto :goto_5

    :cond_7
    :goto_4
    const/4 v8, 0x1

    :goto_5
    if-nez v8, :cond_9

    invoke-virtual {v7}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v8

    if-ne v8, v0, :cond_8

    goto :goto_6

    :cond_8
    const/4 v9, 0x0

    :cond_9
    :goto_6
    if-eqz v9, :cond_2

    .line 8
    invoke-interface {v3, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_a
    :goto_7
    if-nez v3, :cond_b

    goto :goto_9

    .line 9
    :cond_b
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 10
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_8
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_c

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 11
    check-cast v1, Llive/hms/video/media/tracks/i;

    .line 12
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c;->a()Z

    move-result v3

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c;->b()Ljava/lang/String;

    move-result-object v4

    invoke-direct {p0, v3, v4, v1}, Llive/hms/video/sdk/managers/s;->b(ZLjava/lang/String;Llive/hms/video/media/tracks/i;)Ljava/util/List;

    move-result-object v1

    .line 13
    invoke-static {v2, v1}, Lkotlin/collections/m;->u(Ljava/util/Collection;Ljava/lang/Iterable;)Z

    goto :goto_8

    :cond_c
    :goto_9
    if-nez v2, :cond_d

    .line 14
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object v2

    :cond_d
    return-object v2
.end method

.method public d(Llive/hms/video/sdk/models/k$c0;)Ljava/util/List;
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$c0;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "params"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/s;->a()Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/sdk/models/l;->a()[Llive/hms/video/media/tracks/i;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    array-length v3, v0

    :cond_2
    if-ge v2, v3, :cond_3

    aget-object v4, v0, v2

    add-int/lit8 v2, v2, 0x1

    invoke-virtual {v4}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c0;->b()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    move-object v1, v4

    .line 2
    :cond_3
    :goto_0
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c0;->c()Z

    move-result v0

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$c0;->a()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, v0, p1, v1}, Llive/hms/video/sdk/managers/s;->b(ZLjava/lang/String;Llive/hms/video/media/tracks/i;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

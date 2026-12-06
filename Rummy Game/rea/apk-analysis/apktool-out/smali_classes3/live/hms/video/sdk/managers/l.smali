.class public final Llive/hms/video/sdk/managers/l;
.super Ljava/lang/Object;
.source "OnTrackAddManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/sdk/managers/l$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$a0;",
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

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/managers/l;->a:Llive/hms/video/e/p;

    return-void
.end method

.method private final a(Llive/hms/video/sdk/models/n;Llive/hms/video/media/tracks/i;)V
    .locals 2

    .line 1
    invoke-virtual {p2}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object v0

    const-string v1, "regular"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p2}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v0

    sget-object v1, Llive/hms/video/sdk/managers/l$a;->a:[I

    invoke-virtual {v0}, Ljava/lang/Enum;->ordinal()I

    move-result v0

    aget v0, v1, v0

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    check-cast p2, Llive/hms/video/media/tracks/g;

    invoke-virtual {p1, p2}, Llive/hms/video/sdk/models/n;->t(Llive/hms/video/media/tracks/g;)V

    goto :goto_0

    .line 3
    :cond_1
    check-cast p2, Llive/hms/video/media/tracks/f;

    invoke-virtual {p1, p2}, Llive/hms/video/sdk/models/n;->s(Llive/hms/video/media/tracks/f;)V

    goto :goto_0

    .line 4
    :cond_2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1, p2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :goto_0
    return-void
.end method


# virtual methods
.method public b()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/l;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public c(Llive/hms/video/sdk/models/k$a0;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$a0;",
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
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$a0;->b()[Llive/hms/video/sdk/models/k$z;

    move-result-object v1

    array-length v2, v1

    const/4 v3, 0x0

    :goto_0
    if-ge v3, v2, :cond_0

    aget-object v4, v1, v3

    add-int/lit8 v3, v3, 0x1

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$a0;->a()Llive/hms/video/sdk/models/k$b0;

    move-result-object v5

    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$b0;->a()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p0, v4, v5}, Llive/hms/video/sdk/managers/l;->d(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)[Llive/hms/video/sdk/models/x;

    move-result-object v4

    invoke-static {v0, v4}, Lkotlin/collections/m;->v(Ljava/util/Collection;[Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

.method public final d(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)[Llive/hms/video/sdk/models/x;
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "peerId"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/l;->b()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1, p2}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto :goto_1

    .line 3
    :cond_0
    move-object v3, v1

    check-cast v3, Llive/hms/video/sdk/models/n;

    .line 4
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/l;->b()Llive/hms/video/e/p;

    move-result-object v4

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$z;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Llive/hms/video/e/p;->y(Ljava/lang/String;)Llive/hms/video/media/tracks/i;

    move-result-object v4

    if-nez v4, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/l;->b()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v2, p1}, Llive/hms/video/e/p;->M(Llive/hms/video/sdk/models/k$z;)Z

    .line 6
    invoke-direct {p0, v3, v4}, Llive/hms/video/sdk/managers/l;->a(Llive/hms/video/sdk/models/n;Llive/hms/video/media/tracks/i;)V

    .line 7
    new-instance v2, Llive/hms/video/sdk/models/x$h;

    sget-object v3, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_ADDED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    invoke-direct {v2, v3, v4, v1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :goto_0
    if-nez v2, :cond_2

    .line 8
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/l;->b()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1, p1, p2}, Llive/hms/video/e/p;->c(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)V

    .line 9
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    move-object v2, p1

    :cond_2
    :goto_1
    const/4 p1, 0x0

    new-array p1, p1, [Llive/hms/video/sdk/models/x;

    .line 10
    invoke-interface {v0, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    if-eqz p1, :cond_3

    check-cast p1, [Llive/hms/video/sdk/models/x;

    return-object p1

    :cond_3
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

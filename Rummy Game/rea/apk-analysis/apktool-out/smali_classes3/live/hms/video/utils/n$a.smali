.class public final Llive/hms/video/utils/n$a;
.super Ljava/lang/Object;
.source "HmsUtilities.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/utils/n;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Llive/hms/video/utils/n$a;-><init>()V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/sdk/models/q;)Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/q;",
            ")",
            "Ljava/util/ArrayList<",
            "Llive/hms/video/media/tracks/a;",
            ">;"
        }
    .end annotation

    const-string v0, "room"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->g()[Llive/hms/video/sdk/models/l;

    move-result-object p1

    .line 3
    array-length v1, p1

    const/4 v2, 0x0

    :cond_0
    if-ge v2, v1, :cond_3

    aget-object v3, p1, v2

    add-int/lit8 v2, v2, 0x1

    .line 4
    invoke-virtual {v3}, Llive/hms/video/sdk/models/l;->b()Llive/hms/video/media/tracks/a;

    move-result-object v4

    if-nez v4, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    :goto_0
    invoke-virtual {v3}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v3

    .line 7
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llive/hms/video/media/tracks/i;

    .line 8
    instance-of v5, v4, Llive/hms/video/media/tracks/a;

    if-eqz v5, :cond_2

    .line 9
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    return-object v0
.end method

.method public final b(Llive/hms/video/sdk/models/q;)Ljava/util/ArrayList;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/q;",
            ")",
            "Ljava/util/ArrayList<",
            "Llive/hms/video/media/tracks/k;",
            ">;"
        }
    .end annotation

    const-string v0, "room"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/q;->g()[Llive/hms/video/sdk/models/l;

    move-result-object p1

    .line 3
    array-length v1, p1

    const/4 v2, 0x0

    :cond_0
    if-ge v2, v1, :cond_3

    aget-object v3, p1, v2

    add-int/lit8 v2, v2, 0x1

    .line 4
    invoke-virtual {v3}, Llive/hms/video/sdk/models/l;->k()Llive/hms/video/media/tracks/k;

    move-result-object v4

    if-nez v4, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 6
    :goto_0
    invoke-virtual {v3}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v3

    .line 7
    invoke-interface {v3}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llive/hms/video/media/tracks/i;

    .line 8
    instance-of v5, v4, Llive/hms/video/media/tracks/k;

    if-eqz v5, :cond_2

    .line 9
    invoke-virtual {v0, v4}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_3
    return-object v0
.end method

.method public final c(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/a;
    .locals 2

    const-string v0, "trackId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "room"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0, p2}, Llive/hms/video/utils/n$a;->a(Llive/hms/video/sdk/models/q;)Ljava/util/ArrayList;

    move-result-object p2

    .line 2
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Llive/hms/video/media/tracks/a;

    .line 3
    invoke-virtual {v1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 4
    :goto_0
    check-cast v0, Llive/hms/video/media/tracks/a;

    return-object v0
.end method

.method public final d(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/l;
    .locals 4

    const-string v0, "peerId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "room"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p2}, Llive/hms/video/sdk/models/q;->g()[Llive/hms/video/sdk/models/l;

    move-result-object p2

    .line 2
    array-length v0, p2

    const/4 v1, 0x0

    :cond_0
    if-ge v1, v0, :cond_1

    aget-object v2, p2, v1

    add-int/lit8 v1, v1, 0x1

    .line 3
    invoke-virtual {v2}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    goto :goto_0

    :cond_1
    const/4 v2, 0x0

    :goto_0
    return-object v2
.end method

.method public final e(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/i;
    .locals 1

    const-string v0, "trackId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "room"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0, p1, p2}, Llive/hms/video/utils/n$a;->c(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/a;

    move-result-object v0

    if-nez v0, :cond_1

    .line 2
    invoke-virtual {p0, p1, p2}, Llive/hms/video/utils/n$a;->f(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/k;

    move-result-object p1

    if-nez p1, :cond_0

    const/4 p1, 0x0

    :cond_0
    return-object p1

    :cond_1
    return-object v0
.end method

.method public final f(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/k;
    .locals 2

    const-string v0, "trackId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "room"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0, p2}, Llive/hms/video/utils/n$a;->b(Llive/hms/video/sdk/models/q;)Ljava/util/ArrayList;

    move-result-object p2

    .line 2
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :cond_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Llive/hms/video/media/tracks/k;

    .line 3
    invoke-virtual {v1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    .line 4
    :goto_0
    check-cast v0, Llive/hms/video/media/tracks/k;

    return-object v0
.end method

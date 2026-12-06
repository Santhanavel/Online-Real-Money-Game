.class public final Llive/hms/video/a/d/p;
.super Ljava/lang/Object;
.source "VideoTrackPrioritization.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/a/d/p$a;
    }
.end annotation


# instance fields
.field private final a:Lkotlin/u/c/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/a<",
            "Ljava/util/Collection<",
            "Llive/hms/video/media/tracks/g;",
            ">;>;"
        }
    .end annotation
.end field

.field private final b:Ljava/util/Comparator;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Comparator<",
            "Llive/hms/video/a/d/p$a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lkotlin/u/c/a;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/a<",
            "+",
            "Ljava/util/Collection<",
            "Llive/hms/video/media/tracks/g;",
            ">;>;)V"
        }
    .end annotation

    const-string v0, "getAllActiveVideoTracks"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/a/d/p;->a:Lkotlin/u/c/a;

    .line 2
    sget-object p1, Llive/hms/video/a/d/a;->a:Llive/hms/video/a/d/a;

    iput-object p1, p0, Llive/hms/video/a/d/p;->b:Ljava/util/Comparator;

    return-void
.end method

.method private final a(Llive/hms/video/e/p;Llive/hms/video/media/tracks/i;)I
    .locals 0

    .line 1
    invoke-virtual {p2}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Llive/hms/video/e/p;->r(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object p1

    const/4 p2, 0x0

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Llive/hms/video/sdk/models/l;->e()Llive/hms/video/sdk/models/z/b;

    move-result-object p1

    if-nez p1, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->c()I

    move-result p2

    :goto_0
    return p2
.end method

.method private final b(Llive/hms/video/media/tracks/i;)Z
    .locals 1

    .line 1
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->c()Ljava/lang/String;

    move-result-object p1

    const-string v0, "screen"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public static synthetic c(Llive/hms/video/a/d/p$a;Llive/hms/video/a/d/p$a;)I
    .locals 0

    invoke-static {p0, p1}, Llive/hms/video/a/d/p;->e(Llive/hms/video/a/d/p$a;Llive/hms/video/a/d/p$a;)I

    move-result p0

    return p0
.end method

.method private static final e(Llive/hms/video/a/d/p$a;Llive/hms/video/a/d/p$a;)I
    .locals 1

    const-string v0, "o1"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "o2"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/a/d/p$a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1}, Llive/hms/video/a/d/p$a;->c()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p1}, Llive/hms/video/a/d/p$a;->a()I

    move-result p1

    invoke-virtual {p0}, Llive/hms/video/a/d/p$a;->a()I

    move-result p0

    :goto_0
    sub-int/2addr p1, p0

    goto :goto_1

    .line 3
    :cond_0
    invoke-virtual {p0}, Llive/hms/video/a/d/p$a;->c()Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 p1, -0x1

    goto :goto_1

    .line 4
    :cond_1
    invoke-virtual {p1}, Llive/hms/video/a/d/p$a;->c()Z

    move-result v0

    if-eqz v0, :cond_2

    const/4 p1, 0x1

    goto :goto_1

    .line 5
    :cond_2
    invoke-virtual {p1}, Llive/hms/video/a/d/p$a;->a()I

    move-result p1

    invoke-virtual {p0}, Llive/hms/video/a/d/p$a;->a()I

    move-result p0

    goto :goto_0

    :goto_1
    return p1
.end method


# virtual methods
.method public final d(Llive/hms/video/e/p;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/p;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/media/tracks/g;",
            ">;"
        }
    .end annotation

    const-string v0, "sdkStore"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/a/d/p;->a:Lkotlin/u/c/a;

    invoke-interface {v0}, Lkotlin/u/c/a;->c()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/Collection;

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lkotlin/collections/m;->r(Ljava/lang/Iterable;I)I

    move-result v3

    invoke-direct {v1, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    .line 4
    check-cast v3, Llive/hms/video/media/tracks/g;

    .line 5
    new-instance v4, Llive/hms/video/a/d/p$a;

    invoke-virtual {v3}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v5

    .line 6
    invoke-direct {p0, v3}, Llive/hms/video/a/d/p;->b(Llive/hms/video/media/tracks/i;)Z

    move-result v6

    .line 7
    invoke-direct {p0, p1, v3}, Llive/hms/video/a/d/p;->a(Llive/hms/video/e/p;Llive/hms/video/media/tracks/i;)I

    move-result v7

    .line 8
    invoke-direct {v4, v5, v6, v7, v3}, Llive/hms/video/a/d/p$a;-><init>(Ljava/lang/String;ZILlive/hms/video/media/tracks/g;)V

    invoke-interface {v1, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Llive/hms/video/a/d/p;->b:Ljava/util/Comparator;

    invoke-static {v1, p1}, Lkotlin/collections/m;->X(Ljava/lang/Iterable;Ljava/util/Comparator;)Ljava/util/List;

    move-result-object p1

    .line 10
    new-instance v0, Ljava/util/ArrayList;

    invoke-static {p1, v2}, Lkotlin/collections/m;->r(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 11
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    .line 12
    check-cast v1, Llive/hms/video/a/d/p$a;

    .line 13
    invoke-virtual {v1}, Llive/hms/video/a/d/p$a;->b()Llive/hms/video/media/tracks/g;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    return-object v0
.end method

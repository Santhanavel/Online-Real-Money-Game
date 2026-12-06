.class public final Llive/hms/video/a/d/k;
.super Llive/hms/video/a/d/n;
.source "SubscribeVideoTrackDegrader.kt"

# interfaces
.implements Llive/hms/video/a/d/f;


# instance fields
.field private final b:Llive/hms/video/e/p;

.field private final c:Lkotlin/u/c/l;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/c/l<",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation
.end field

.field private final d:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

.field private final e:Llive/hms/video/a/d/j;

.field private final f:Llive/hms/video/a/d/p;

.field private final g:Ljava/lang/String;


# direct methods
.method public constructor <init>(Llive/hms/video/e/p;Lkotlin/u/c/l;Llive/hms/video/sdk/managers/local/muteonphonecall/a;Llive/hms/video/a/d/j;Llive/hms/video/a/d/p;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/p;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/util/List<",
            "+",
            "Llive/hms/video/sdk/models/x;",
            ">;",
            "Lkotlin/q;",
            ">;",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/a;",
            "Llive/hms/video/a/d/j;",
            "Llive/hms/video/a/d/p;",
            ")V"
        }
    .end annotation

    const-string v0, "sdkStore"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "fireUpdates"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "centralTrackStatus"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "subscribeDegradationAnalyticsGenerator"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "videoTrackPrioritization"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 5
    invoke-direct {p0, p1}, Llive/hms/video/a/d/n;-><init>(Llive/hms/video/e/p;)V

    .line 6
    iput-object p1, p0, Llive/hms/video/a/d/k;->b:Llive/hms/video/e/p;

    .line 7
    iput-object p2, p0, Llive/hms/video/a/d/k;->c:Lkotlin/u/c/l;

    .line 8
    iput-object p3, p0, Llive/hms/video/a/d/k;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    .line 9
    iput-object p4, p0, Llive/hms/video/a/d/k;->e:Llive/hms/video/a/d/j;

    .line 10
    iput-object p5, p0, Llive/hms/video/a/d/k;->f:Llive/hms/video/a/d/p;

    const-string p1, "ActiveVideoCounter"

    .line 11
    iput-object p1, p0, Llive/hms/video/a/d/k;->g:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Llive/hms/video/e/p;Lkotlin/u/c/l;Llive/hms/video/sdk/managers/local/muteonphonecall/a;Llive/hms/video/a/d/j;Llive/hms/video/a/d/p;ILkotlin/u/d/g;)V
    .locals 6

    and-int/lit8 p6, p6, 0x10

    if-eqz p6, :cond_0

    .line 1
    new-instance p5, Llive/hms/video/a/d/p;

    .line 2
    new-instance p6, Llive/hms/video/a/d/k$a;

    invoke-direct {p6, p3}, Llive/hms/video/a/d/k$a;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/a;)V

    .line 3
    invoke-direct {p5, p6}, Llive/hms/video/a/d/p;-><init>(Lkotlin/u/c/a;)V

    :cond_0
    move-object v5, p5

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    .line 4
    invoke-direct/range {v0 .. v5}, Llive/hms/video/a/d/k;-><init>(Llive/hms/video/e/p;Lkotlin/u/c/l;Llive/hms/video/sdk/managers/local/muteonphonecall/a;Llive/hms/video/a/d/j;Llive/hms/video/a/d/p;)V

    return-void
.end method


# virtual methods
.method public a(ILkotlin/t/d;)Ljava/lang/Object;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p2, p0, Llive/hms/video/a/d/k;->g:Ljava/lang/String;

    invoke-static {p1}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v1, "The allowed videos is "

    invoke-static {v1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p2, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object p2, p0, Llive/hms/video/a/d/k;->f:Llive/hms/video/a/d/p;

    iget-object v0, p0, Llive/hms/video/a/d/k;->b:Llive/hms/video/e/p;

    invoke-virtual {p2, v0}, Llive/hms/video/a/d/p;->d(Llive/hms/video/e/p;)Ljava/util/List;

    move-result-object p2

    .line 3
    iget-object v0, p0, Llive/hms/video/a/d/k;->g:Ljava/lang/String;

    const-string v1, "Tracks sorted by priority"

    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 5
    invoke-interface {p2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p2

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_3

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llive/hms/video/media/tracks/g;

    if-ge v2, p1, :cond_1

    .line 6
    invoke-virtual {p0, v1, v3}, Llive/hms/video/a/d/n;->c(ZLlive/hms/video/media/tracks/g;)Llive/hms/video/sdk/models/x$h;

    move-result-object v4

    if-nez v4, :cond_0

    goto :goto_1

    .line 7
    :cond_0
    invoke-interface {v0, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-result v4

    invoke-static {v4}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    :goto_1
    add-int/lit8 v2, v2, 0x1

    .line 8
    invoke-virtual {v3}, Llive/hms/video/media/tracks/g;->y()Ljava/lang/String;

    move-result-object v4

    const-string v5, "Setting not degraded"

    invoke-static {v4, v5}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    iget-object v4, p0, Llive/hms/video/a/d/k;->e:Llive/hms/video/a/d/j;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v5

    invoke-virtual {v3}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v5, v6, v1, v3}, Llive/hms/video/a/d/j;->c(JZLjava/lang/String;)V

    goto :goto_3

    :cond_1
    const/4 v4, 0x1

    .line 10
    invoke-virtual {p0, v4, v3}, Llive/hms/video/a/d/n;->c(ZLlive/hms/video/media/tracks/g;)Llive/hms/video/sdk/models/x$h;

    move-result-object v5

    if-nez v5, :cond_2

    goto :goto_2

    .line 11
    :cond_2
    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    move-result v5

    invoke-static {v5}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    .line 12
    :goto_2
    invoke-virtual {v3}, Llive/hms/video/media/tracks/g;->y()Ljava/lang/String;

    move-result-object v5

    const-string v6, "Setting degraded"

    invoke-static {v5, v6}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    iget-object v5, p0, Llive/hms/video/a/d/k;->e:Llive/hms/video/a/d/j;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v6

    invoke-virtual {v3}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v5, v6, v7, v4, v3}, Llive/hms/video/a/d/j;->c(JZLjava/lang/String;)V

    .line 14
    :goto_3
    iget-object v3, p0, Llive/hms/video/a/d/k;->g:Ljava/lang/String;

    const-string v4, "Degradation/Restoration applied."

    invoke-static {v3, v4}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 15
    :cond_3
    iget-object p1, p0, Llive/hms/video/a/d/k;->c:Lkotlin/u/c/l;

    invoke-interface {p1, v0}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 16
    iget-object p1, p0, Llive/hms/video/a/d/k;->e:Llive/hms/video/a/d/j;

    invoke-virtual {p1}, Llive/hms/video/a/d/j;->d()V

    .line 17
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public b(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Integer;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Llive/hms/video/a/d/k;->g:Ljava/lang/String;

    const-string v0, "Getting total videos"

    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object p1, p0, Llive/hms/video/a/d/k;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/a;

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/a;->a()Ljava/util/Collection;

    move-result-object p1

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0xa

    invoke-static {p1, v1}, Lkotlin/collections/m;->r(Ljava/lang/Iterable;I)I

    move-result v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    .line 4
    invoke-interface {p1}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object p1

    const/4 v1, 0x0

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 5
    check-cast v2, Llive/hms/video/media/tracks/g;

    add-int/lit8 v1, v1, 0x1

    .line 6
    iget-object v3, p0, Llive/hms/video/a/d/k;->g:Ljava/lang/String;

    const-string v4, "Including track "

    invoke-static {v4, v2}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v3, v2}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    sget-object v2, Lkotlin/q;->a:Lkotlin/q;

    invoke-interface {v0, v2}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 8
    :cond_0
    iget-object p1, p0, Llive/hms/video/a/d/k;->g:Ljava/lang/String;

    invoke-static {v1}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    move-result-object v0

    const-string v2, "Videos found: "

    invoke-static {v2, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 9
    invoke-static {v1}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    move-result-object p1

    return-object p1
.end method

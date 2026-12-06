.class public final Llive/hms/video/sdk/managers/n;
.super Ljava/lang/Object;
.source "OnTrackUpdateManager.kt"


# annotations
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
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>(Llive/hms/video/e/p;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/managers/n;->a:Llive/hms/video/e/p;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/n;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public final b(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$z;",
            "Ljava/lang/String;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "peerId"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/n;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1, p2}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v1

    const-string v2, "OnTrackUpdateManager"

    const/4 v3, 0x0

    if-nez v1, :cond_0

    goto/16 :goto_4

    .line 3
    :cond_0
    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->l()Z

    move-result v4

    const/4 v5, 0x1

    xor-int/2addr v4, v5

    const-string v6, "Failed requirement."

    if-eqz v4, :cond_c

    .line 4
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/n;->a()Llive/hms/video/e/p;

    move-result-object v4

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$z;->c()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v4, v7}, Llive/hms/video/e/p;->y(Ljava/lang/String;)Llive/hms/video/media/tracks/i;

    move-result-object v4

    if-nez v4, :cond_1

    move-object v4, v3

    goto :goto_2

    .line 5
    :cond_1
    instance-of v7, v4, Llive/hms/video/media/tracks/f;

    if-nez v7, :cond_3

    instance-of v7, v4, Llive/hms/video/media/tracks/g;

    if-eqz v7, :cond_2

    goto :goto_0

    :cond_2
    const/4 v5, 0x0

    :cond_3
    :goto_0
    if-eqz v5, :cond_b

    .line 6
    invoke-virtual {v4}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v5

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$z;->e()Z

    move-result v6

    if-eq v5, v6, :cond_5

    .line 7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$z;->e()Z

    move-result v5

    if-eqz v5, :cond_4

    .line 8
    sget-object v5, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_MUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    goto :goto_1

    .line 9
    :cond_4
    sget-object v5, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_UNMUTED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    .line 10
    :goto_1
    new-instance v6, Llive/hms/video/sdk/models/x$h;

    invoke-direct {v6, v5, v4, v1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 11
    :cond_5
    invoke-virtual {v4}, Llive/hms/video/media/tracks/i;->a()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$z;->a()Ljava/lang/String;

    move-result-object v6

    invoke-static {v5, v6}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-nez v5, :cond_6

    .line 12
    new-instance v5, Llive/hms/video/sdk/models/x$h;

    sget-object v6, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_DESCRIPTION_CHANGED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    invoke-direct {v5, v6, v4, v1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    :cond_6
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/n;->a()Llive/hms/video/e/p;

    move-result-object v4

    invoke-virtual {v4, p1}, Llive/hms/video/e/p;->M(Llive/hms/video/sdk/models/k$z;)Z

    move-result v4

    invoke-static {v4}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v4

    :goto_2
    if-nez v4, :cond_8

    .line 14
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/n;->a()Llive/hms/video/e/p;

    move-result-object v4

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$z;->c()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Llive/hms/video/e/p;->z(Ljava/lang/String;)Llive/hms/video/e/p$b;

    move-result-object v4

    if-nez v4, :cond_7

    goto :goto_3

    .line 15
    :cond_7
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/n;->a()Llive/hms/video/e/p;

    move-result-object v3

    invoke-virtual {v3, p2, p1}, Llive/hms/video/e/p;->N(Ljava/lang/String;Llive/hms/video/sdk/models/k$z;)Z

    move-result p2

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    :goto_3
    if-nez v3, :cond_9

    .line 16
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "onTrackUpdateNotification: Cannot find track for "

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", peer="

    invoke-virtual {p2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 17
    invoke-static {v2, p2}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    move-object v3, p2

    goto :goto_4

    :cond_8
    move-object v3, v4

    :cond_9
    :goto_4
    if-nez v3, :cond_a

    .line 18
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "onTrackUpdateNotification: Cannot find respective peer for track="

    invoke-virtual {p2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " , store="

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/n;->a()Llive/hms/video/e/p;

    move-result-object p1

    .line 20
    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 21
    invoke-static {v2, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_a
    return-object v0

    .line 22
    :cond_b
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 23
    :cond_c
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-virtual {v6}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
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

    invoke-virtual {p0, v4, v5}, Llive/hms/video/sdk/managers/n;->b(Llive/hms/video/sdk/models/k$z;Ljava/lang/String;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v0, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    :cond_0
    return-object v0
.end method

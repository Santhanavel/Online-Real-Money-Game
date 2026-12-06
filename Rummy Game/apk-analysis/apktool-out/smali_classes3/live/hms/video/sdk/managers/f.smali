.class public final Llive/hms/video/sdk/managers/f;
.super Ljava/lang/Object;
.source "OnPeerLeaveManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$o;",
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
    iput-object p1, p0, Llive/hms/video/sdk/managers/f;->a:Llive/hms/video/e/p;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/f;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$o;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$o;",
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
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/f;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$o;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    goto/16 :goto_3

    .line 3
    :cond_0
    move-object v3, v1

    check-cast v3, Llive/hms/video/sdk/models/n;

    .line 4
    invoke-virtual {v3}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object v4

    if-nez v4, :cond_1

    goto :goto_0

    .line 5
    :cond_1
    new-instance v5, Llive/hms/video/sdk/models/x$h;

    sget-object v6, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_REMOVED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    invoke-direct {v5, v6, v4, v1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/f;->a()Llive/hms/video/e/p;

    move-result-object v5

    invoke-virtual {v5, v4}, Llive/hms/video/e/p;->E(Llive/hms/video/media/tracks/i;)Z

    .line 7
    :goto_0
    invoke-virtual {v3}, Llive/hms/video/sdk/models/n;->r()Llive/hms/video/media/tracks/g;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_1

    .line 8
    :cond_2
    new-instance v5, Llive/hms/video/sdk/models/x$h;

    sget-object v6, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_REMOVED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    invoke-direct {v5, v6, v4, v1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-interface {v0, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 9
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/f;->a()Llive/hms/video/e/p;

    move-result-object v5

    invoke-virtual {v5, v4}, Llive/hms/video/e/p;->E(Llive/hms/video/media/tracks/i;)Z

    .line 10
    :goto_1
    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v4

    .line 11
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_2
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_3

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Llive/hms/video/media/tracks/i;

    .line 12
    new-instance v6, Llive/hms/video/sdk/models/x$h;

    sget-object v7, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_REMOVED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    invoke-direct {v6, v7, v5, v1}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    invoke-interface {v0, v6}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 13
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/f;->a()Llive/hms/video/e/p;

    move-result-object v6

    invoke-virtual {v6, v5}, Llive/hms/video/e/p;->E(Llive/hms/video/media/tracks/i;)Z

    goto :goto_2

    .line 14
    :cond_3
    invoke-virtual {v3, v2}, Llive/hms/video/sdk/models/n;->s(Llive/hms/video/media/tracks/f;)V

    .line 15
    invoke-virtual {v3, v2}, Llive/hms/video/sdk/models/n;->t(Llive/hms/video/media/tracks/g;)V

    .line 16
    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/List;->clear()V

    .line 17
    new-instance v2, Llive/hms/video/sdk/models/x$f;

    sget-object v3, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->PEER_LEFT:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    invoke-direct {v2, v3, v1}, Llive/hms/video/sdk/models/x$f;-><init>(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    invoke-interface {v0, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 18
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/f;->a()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v2, v1}, Llive/hms/video/e/p;->F(Llive/hms/video/sdk/models/l;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    :goto_3
    if-nez v2, :cond_4

    .line 19
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Received "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, " for non-existent peer, store="

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/sdk/managers/f;->a()Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "OnPeerLeaveManager"

    invoke-static {v1, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    return-object v0
.end method

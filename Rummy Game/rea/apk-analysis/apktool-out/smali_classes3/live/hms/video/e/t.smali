.class public final Llive/hms/video/e/t;
.super Ljava/lang/Object;
.source "TrackLayerUpdateManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$k;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/e/p;

.field private final b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Llive/hms/video/e/p;)V
    .locals 1

    const-string v0, "store"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/e/t;->a:Llive/hms/video/e/p;

    const-string p1, "TrackLayerUpdateManager"

    .line 2
    iput-object p1, p0, Llive/hms/video/e/t;->b:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/t;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$k;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$k;",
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
    sget-object v1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v2, p0, Llive/hms/video/e/t;->b:Ljava/lang/String;

    const-string v3, "OnTrackLayerUpdate params: "

    invoke-static {v3, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$k;->a()Ljava/util/Map;

    move-result-object p1

    if-nez p1, :cond_0

    goto/16 :goto_4

    .line 4
    :cond_0
    invoke-interface {p1}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/util/Map$Entry;

    .line 5
    invoke-interface {v1}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-interface {v1}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/sdk/models/y;

    .line 6
    invoke-virtual {p0}, Llive/hms/video/e/t;->a()Llive/hms/video/e/p;

    move-result-object v3

    invoke-virtual {v3, v2}, Llive/hms/video/e/p;->y(Ljava/lang/String;)Llive/hms/video/media/tracks/i;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_0

    .line 7
    :cond_2
    instance-of v3, v2, Llive/hms/video/media/tracks/g;

    if-eqz v3, :cond_1

    .line 8
    invoke-virtual {v1}, Llive/hms/video/sdk/models/y;->a()Llive/hms/video/media/settings/HMSSimulcastLayer;

    move-result-object v3

    move-object v4, v2

    check-cast v4, Llive/hms/video/media/tracks/g;

    invoke-virtual {v4}, Llive/hms/video/media/tracks/g;->w()Llive/hms/video/media/settings/HMSSimulcastLayer;

    move-result-object v5

    if-eq v3, v5, :cond_1

    .line 9
    invoke-virtual {v1}, Llive/hms/video/sdk/models/y;->a()Llive/hms/video/media/settings/HMSSimulcastLayer;

    move-result-object v1

    sget-object v3, Llive/hms/video/media/settings/HMSSimulcastLayer;->NONE:Llive/hms/video/media/settings/HMSSimulcastLayer;

    if-ne v1, v3, :cond_3

    const/4 v1, 0x1

    goto :goto_1

    :cond_3
    const/4 v1, 0x0

    .line 10
    :goto_1
    invoke-virtual {v4}, Llive/hms/video/media/tracks/g;->p()Z

    move-result v3

    .line 11
    invoke-virtual {v4, v1}, Llive/hms/video/media/tracks/g;->r(Z)V

    if-eq v1, v3, :cond_1

    .line 12
    invoke-virtual {p0}, Llive/hms/video/e/t;->a()Llive/hms/video/e/p;

    move-result-object v3

    invoke-virtual {v2}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Llive/hms/video/e/p;->r(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v3

    if-nez v3, :cond_4

    const/4 v1, 0x0

    goto :goto_3

    :cond_4
    if-eqz v1, :cond_5

    .line 13
    sget-object v1, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_DEGRADED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    goto :goto_2

    :cond_5
    sget-object v1, Llive/hms/video/sdk/models/enums/HMSTrackUpdate;->TRACK_RESTORED:Llive/hms/video/sdk/models/enums/HMSTrackUpdate;

    .line 14
    :goto_2
    new-instance v4, Llive/hms/video/sdk/models/x$h;

    invoke-direct {v4, v1, v2, v3}, Llive/hms/video/sdk/models/x$h;-><init>(Llive/hms/video/sdk/models/enums/HMSTrackUpdate;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    move-object v1, v4

    :goto_3
    if-eqz v1, :cond_1

    .line 15
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 16
    :cond_6
    :goto_4
    sget-object p1, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v1, p0, Llive/hms/video/e/t;->b:Ljava/lang/String;

    const-string v2, "Updates: "

    invoke-static {v2, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v2}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

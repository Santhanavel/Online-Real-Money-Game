.class public final Llive/hms/video/sdk/managers/i;
.super Ljava/lang/Object;
.source "OnPeerUpdateManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$l;",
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
    iput-object p1, p0, Llive/hms/video/sdk/managers/i;->a:Llive/hms/video/e/p;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/i;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$l;)Ljava/util/List;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$l;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "remotePeer"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/i;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$l;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v1

    const/4 v2, 0x0

    if-nez v1, :cond_0

    :goto_0
    move-object v3, v2

    goto :goto_1

    .line 3
    :cond_0
    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->e()Llive/hms/video/sdk/models/z/b;

    move-result-object v3

    if-nez v3, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v3}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v3

    .line 4
    :goto_1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$l;->e()Ljava/lang/String;

    move-result-object v4

    if-nez v1, :cond_2

    move-object v5, v2

    goto :goto_2

    .line 5
    :cond_2
    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->g()Ljava/lang/String;

    move-result-object v5

    .line 6
    :goto_2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$l;->c()Llive/hms/video/sdk/models/k$m;

    move-result-object v6

    invoke-virtual {v6}, Llive/hms/video/sdk/models/k$m;->c()Ljava/lang/String;

    move-result-object v6

    if-nez v1, :cond_3

    goto :goto_3

    .line 7
    :cond_3
    invoke-virtual {v1}, Llive/hms/video/sdk/models/l;->f()Ljava/lang/String;

    move-result-object v2

    .line 8
    :goto_3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$l;->c()Llive/hms/video/sdk/models/k$m;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$m;->b()Ljava/lang/String;

    move-result-object p1

    if-nez v1, :cond_4

    goto :goto_6

    .line 9
    :cond_4
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/i;->a()Llive/hms/video/e/p;

    move-result-object v7

    invoke-virtual {v7}, Llive/hms/video/e/p;->w()Ljava/util/Map;

    move-result-object v7

    if-eqz v7, :cond_6

    invoke-interface {v7}, Ljava/util/Map;->isEmpty()Z

    move-result v7

    if-eqz v7, :cond_5

    goto :goto_4

    :cond_5
    const/4 v7, 0x0

    goto :goto_5

    :cond_6
    :goto_4
    const/4 v7, 0x1

    :goto_5
    if-nez v7, :cond_9

    .line 10
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/i;->a()Llive/hms/video/e/p;

    move-result-object v7

    invoke-virtual {v7}, Llive/hms/video/e/p;->w()Ljava/util/Map;

    move-result-object v7

    invoke-interface {v7, v4}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    invoke-static {v7}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    check-cast v7, Llive/hms/video/sdk/models/z/b;

    invoke-virtual {v1, v7}, Llive/hms/video/sdk/models/l;->m(Llive/hms/video/sdk/models/z/b;)V

    .line 11
    invoke-static {v4, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_7

    .line 12
    new-instance v3, Llive/hms/video/sdk/models/x$f;

    .line 13
    sget-object v4, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->ROLE_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 14
    invoke-direct {v3, v4, v1}, Llive/hms/video/sdk/models/x$f;-><init>(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 15
    :cond_7
    invoke-static {v2, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_8

    if-eqz p1, :cond_8

    .line 16
    invoke-virtual {v1, p1}, Llive/hms/video/sdk/models/l;->n(Ljava/lang/String;)V

    .line 17
    new-instance p1, Llive/hms/video/sdk/models/x$f;

    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->METADATA_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    invoke-direct {p1, v2, v1}, Llive/hms/video/sdk/models/x$f;-><init>(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 18
    :cond_8
    invoke-static {v5, v6}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    .line 19
    invoke-virtual {v1, v6}, Llive/hms/video/sdk/models/l;->o(Ljava/lang/String;)V

    .line 20
    new-instance p1, Llive/hms/video/sdk/models/x$f;

    sget-object v2, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NAME_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    invoke-direct {p1, v2, v1}, Llive/hms/video/sdk/models/x$f;-><init>(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    invoke-virtual {v0, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_9
    :goto_6
    return-object v0
.end method

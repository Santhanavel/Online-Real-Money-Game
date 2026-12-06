.class public final Llive/hms/video/sdk/managers/c;
.super Ljava/lang/Object;
.source "HLSUpdateManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$e;",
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

    iput-object p1, p0, Llive/hms/video/sdk/managers/c;->a:Llive/hms/video/e/p;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/c;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$e;)Ljava/util/List;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$e;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "params"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/c;->a()Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v0

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 4
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->b()Llive/hms/video/sdk/models/v;

    move-result-object v2

    .line 5
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->c()Llive/hms/video/sdk/models/e;

    move-result-object v3

    .line 6
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$e;->c()Ljava/util/ArrayList;

    move-result-object v4

    const/4 v5, 0x0

    const/4 v6, 0x0

    if-nez v4, :cond_1

    :goto_0
    move-object v4, v5

    goto :goto_1

    :cond_1
    invoke-static {v4, v6}, Lkotlin/collections/m;->H(Ljava/util/List;I)Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llive/hms/video/sdk/models/f;

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v4}, Llive/hms/video/sdk/models/f;->d()Ljava/lang/Long;

    move-result-object v4

    .line 7
    :goto_1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$e;->a()Llive/hms/video/sdk/models/k$g;

    move-result-object v7

    const/4 v8, 0x1

    if-nez v7, :cond_4

    :cond_3
    const/4 v7, 0x0

    goto :goto_2

    :cond_4
    invoke-virtual {v7}, Llive/hms/video/sdk/models/k$g;->a()Z

    move-result v7

    if-ne v7, v8, :cond_3

    const/4 v7, 0x1

    .line 8
    :goto_2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$e;->a()Llive/hms/video/sdk/models/k$g;

    move-result-object v9

    if-nez v9, :cond_6

    :cond_5
    const/4 v9, 0x0

    goto :goto_3

    :cond_6
    invoke-virtual {v9}, Llive/hms/video/sdk/models/k$g;->b()Z

    move-result v9

    if-ne v9, v8, :cond_5

    const/4 v9, 0x1

    .line 9
    :goto_3
    new-instance v10, Llive/hms/video/sdk/models/g;

    invoke-direct {v10, v7, v9}, Llive/hms/video/sdk/models/g;-><init>(ZZ)V

    .line 10
    new-instance v11, Llive/hms/video/sdk/models/v;

    if-nez v7, :cond_8

    if-eqz v9, :cond_7

    goto :goto_4

    :cond_7
    const/4 v7, 0x0

    goto :goto_5

    :cond_8
    :goto_4
    const/4 v7, 0x1

    .line 11
    :goto_5
    invoke-static {v7}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v7

    .line 12
    invoke-direct {v11, v7, v4, v10}, Llive/hms/video/sdk/models/v;-><init>(Ljava/lang/Boolean;Ljava/lang/Long;Llive/hms/video/sdk/models/g;)V

    if-nez v2, :cond_9

    move-object v4, v5

    goto :goto_6

    .line 13
    :cond_9
    invoke-virtual {v2}, Llive/hms/video/sdk/models/v;->b()Ljava/lang/Boolean;

    move-result-object v4

    :goto_6
    invoke-virtual {v11}, Llive/hms/video/sdk/models/v;->b()Ljava/lang/Boolean;

    move-result-object v7

    invoke-static {v4, v7}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v4

    if-nez v4, :cond_b

    if-nez v2, :cond_a

    invoke-virtual {v11}, Llive/hms/video/sdk/models/v;->b()Ljava/lang/Boolean;

    move-result-object v2

    sget-object v4, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v2, v4}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_b

    .line 14
    :cond_a
    new-instance v2, Llive/hms/video/sdk/models/x$g;

    sget-object v4, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->HLS_RECORDING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v2, v4}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 15
    invoke-virtual {v0, v11}, Llive/hms/video/sdk/models/q;->n(Llive/hms/video/sdk/models/v;)V

    .line 16
    :cond_b
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$e;->b()Z

    move-result v2

    if-eqz v2, :cond_12

    .line 17
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->c()Llive/hms/video/sdk/models/e;

    move-result-object v2

    if-nez v2, :cond_c

    move-object v2, v5

    goto :goto_7

    :cond_c
    invoke-virtual {v2}, Llive/hms/video/sdk/models/e;->b()Ljava/util/ArrayList;

    move-result-object v2

    :goto_7
    if-nez v2, :cond_d

    .line 18
    new-instance v2, Llive/hms/video/sdk/models/e;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$e;->b()Z

    move-result v4

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$e;->c()Ljava/util/ArrayList;

    move-result-object p1

    invoke-direct {v2, v4, p1}, Llive/hms/video/sdk/models/e;-><init>(ZLjava/util/ArrayList;)V

    invoke-virtual {v0, v2}, Llive/hms/video/sdk/models/q;->o(Llive/hms/video/sdk/models/e;)V

    goto :goto_b

    .line 19
    :cond_d
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->c()Llive/hms/video/sdk/models/e;

    move-result-object v2

    if-nez v2, :cond_e

    move-object v2, v5

    goto :goto_8

    :cond_e
    invoke-virtual {v2}, Llive/hms/video/sdk/models/e;->b()Ljava/util/ArrayList;

    move-result-object v2

    .line 20
    :goto_8
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$e;->c()Ljava/util/ArrayList;

    move-result-object v4

    if-nez v4, :cond_f

    goto :goto_a

    .line 21
    :cond_f
    invoke-interface {v4}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :goto_9
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v7

    if-eqz v7, :cond_11

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Llive/hms/video/sdk/models/f;

    if-nez v2, :cond_10

    goto :goto_9

    .line 22
    :cond_10
    invoke-virtual {v2, v7}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_9

    .line 23
    :cond_11
    :goto_a
    new-instance v4, Llive/hms/video/sdk/models/e;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$e;->b()Z

    move-result p1

    invoke-direct {v4, p1, v2}, Llive/hms/video/sdk/models/e;-><init>(ZLjava/util/ArrayList;)V

    invoke-virtual {v0, v4}, Llive/hms/video/sdk/models/q;->o(Llive/hms/video/sdk/models/e;)V

    goto :goto_b

    .line 24
    :cond_12
    new-instance p1, Llive/hms/video/sdk/models/e;

    invoke-direct {p1, v6, v5}, Llive/hms/video/sdk/models/e;-><init>(ZLjava/util/ArrayList;)V

    invoke-virtual {v0, p1}, Llive/hms/video/sdk/models/q;->o(Llive/hms/video/sdk/models/e;)V

    :goto_b
    if-nez v3, :cond_13

    move-object p1, v5

    goto :goto_c

    .line 25
    :cond_13
    invoke-virtual {v3}, Llive/hms/video/sdk/models/e;->a()Z

    move-result p1

    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    :goto_c
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->c()Llive/hms/video/sdk/models/e;

    move-result-object v2

    if-nez v2, :cond_14

    goto :goto_d

    :cond_14
    invoke-virtual {v2}, Llive/hms/video/sdk/models/e;->a()Z

    move-result v2

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v5

    :goto_d
    invoke-static {p1, v5}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_18

    if-nez v3, :cond_17

    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->c()Llive/hms/video/sdk/models/e;

    move-result-object p1

    if-nez p1, :cond_15

    goto :goto_e

    :cond_15
    invoke-virtual {p1}, Llive/hms/video/sdk/models/e;->a()Z

    move-result p1

    if-ne p1, v8, :cond_16

    const/4 v6, 0x1

    :cond_16
    :goto_e
    if-eqz v6, :cond_18

    .line 26
    :cond_17
    new-instance p1, Llive/hms/video/sdk/models/x$g;

    sget-object v0, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->HLS_STREAMING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {p1, v0}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_18
    return-object v1
.end method

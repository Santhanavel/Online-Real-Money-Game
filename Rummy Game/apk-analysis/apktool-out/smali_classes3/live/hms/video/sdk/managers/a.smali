.class public final Llive/hms/video/sdk/managers/a;
.super Ljava/lang/Object;
.source "ActiveSpeakerManager.kt"

# interfaces
.implements Ljava/io/Closeable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$x;",
        ">;",
        "Ljava/io/Closeable;"
    }
.end annotation


# instance fields
.field private final a:Llive/hms/video/e/p;

.field private b:Llive/hms/video/e/e;

.field private c:Llive/hms/video/sdk/models/l;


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
    iput-object p1, p0, Llive/hms/video/sdk/managers/a;->a:Llive/hms/video/e/p;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/a;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$x;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$x;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "params"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/a;->b:Llive/hms/video/e/e;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_1

    :cond_0
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$x;->a()Ljava/util/List;

    move-result-object v2

    .line 2
    new-instance v3, Ljava/util/ArrayList;

    const/16 v4, 0xa

    invoke-static {v2, v4}, Lkotlin/collections/m;->r(Ljava/lang/Iterable;I)I

    move-result v4

    invoke-direct {v3, v4}, Ljava/util/ArrayList;-><init>(I)V

    .line 3
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    .line 4
    check-cast v4, Llive/hms/video/sdk/models/u;

    .line 5
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/a;->a()Llive/hms/video/e/p;

    move-result-object v5

    invoke-virtual {v4, v5}, Llive/hms/video/sdk/models/u;->b(Llive/hms/video/e/p;)Llive/hms/video/sdk/models/t;

    move-result-object v4

    invoke-interface {v3, v4}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_1
    new-array v2, v1, [Llive/hms/video/sdk/models/t;

    .line 6
    invoke-interface {v3, v2}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v2

    if-eqz v2, :cond_a

    check-cast v2, [Llive/hms/video/sdk/models/t;

    .line 7
    invoke-interface {v0, v2}, Llive/hms/video/e/e;->a([Llive/hms/video/sdk/models/t;)V

    .line 8
    :goto_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    .line 9
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/a;->a()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v2

    const-string v3, "ActiveSpeakerManager"

    const/4 v4, 0x0

    if-nez v2, :cond_2

    goto/16 :goto_6

    .line 10
    :cond_2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$x;->a()Ljava/util/List;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/List;->isEmpty()Z

    move-result v5

    if-eqz v5, :cond_3

    .line 11
    new-instance p1, Llive/hms/video/sdk/models/x$f;

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NO_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    invoke-direct {p1, v1, v2}, Llive/hms/video/sdk/models/x$f;-><init>(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 12
    iput-object v4, p0, Llive/hms/video/sdk/managers/a;->c:Llive/hms/video/sdk/models/l;

    goto :goto_5

    .line 13
    :cond_3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$x;->a()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Llive/hms/video/sdk/models/u;

    .line 14
    invoke-virtual {p1}, Llive/hms/video/sdk/models/u;->a()Ljava/lang/String;

    move-result-object v1

    if-nez v2, :cond_4

    move-object v5, v4

    goto :goto_2

    :cond_4
    invoke-virtual {v2}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v5

    :goto_2
    invoke-static {v1, v5}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_5

    goto :goto_3

    .line 15
    :cond_5
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/a;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/u;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v2

    :goto_3
    if-nez v2, :cond_6

    goto :goto_4

    .line 16
    :cond_6
    iget-object v1, p0, Llive/hms/video/sdk/managers/a;->c:Llive/hms/video/sdk/models/l;

    invoke-static {v2, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    .line 17
    new-instance v1, Llive/hms/video/sdk/models/x$f;

    .line 18
    sget-object v4, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->BECAME_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 19
    invoke-direct {v1, v4, v2}, Llive/hms/video/sdk/models/x$f;-><init>(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    .line 20
    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 21
    iput-object v2, p0, Llive/hms/video/sdk/managers/a;->c:Llive/hms/video/sdk/models/l;

    .line 22
    :cond_7
    sget-object v4, Lkotlin/q;->a:Lkotlin/q;

    :goto_4
    if-nez v4, :cond_8

    .line 23
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "onActiveSpeakerInfoReceived: no peer found for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", store="

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 24
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/a;->a()Llive/hms/video/e/p;

    move-result-object p1

    .line 25
    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 26
    invoke-static {v3, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 27
    :cond_8
    :goto_5
    sget-object v4, Lkotlin/q;->a:Lkotlin/q;

    :goto_6
    if-nez v4, :cond_9

    const-string p1, "Local Peer is null"

    .line 28
    invoke-static {v3, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_9
    return-object v0

    .line 29
    :cond_a
    new-instance p1, Ljava/lang/NullPointerException;

    const-string v0, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>"

    invoke-direct {p1, v0}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final c(Llive/hms/video/e/e;)V
    .locals 0

    .line 1
    iput-object p1, p0, Llive/hms/video/sdk/managers/a;->b:Llive/hms/video/e/e;

    return-void
.end method

.method public close()V
    .locals 1

    const/4 v0, 0x0

    .line 1
    iput-object v0, p0, Llive/hms/video/sdk/managers/a;->b:Llive/hms/video/e/e;

    .line 2
    iput-object v0, p0, Llive/hms/video/sdk/managers/a;->c:Llive/hms/video/sdk/models/l;

    return-void
.end method

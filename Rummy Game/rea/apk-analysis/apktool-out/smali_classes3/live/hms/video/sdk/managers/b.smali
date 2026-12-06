.class public final Llive/hms/video/sdk/managers/b;
.super Ljava/lang/Object;
.source "BroadcastManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$i;",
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
    iput-object p1, p0, Llive/hms/video/sdk/managers/b;->a:Llive/hms/video/e/p;

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;)Llive/hms/video/sdk/models/z/b;
    .locals 3

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/b;->b()Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->w()Ljava/util/Map;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/Map;->values()Ljava/util/Collection;

    move-result-object v0

    invoke-static {v0}, Lkotlin/collections/m;->a0(Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v0

    .line 2
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    move-object v2, v1

    check-cast v2, Llive/hms/video/sdk/models/z/b;

    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    :goto_0
    check-cast v1, Llive/hms/video/sdk/models/z/b;

    return-object v1
.end method

.method public b()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/b;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public c(Llive/hms/video/sdk/models/k$i;)Ljava/util/List;
    .locals 11
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$i;",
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
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/b;->b()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$i;->b()Llive/hms/video/sdk/models/k$b;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/sdk/models/k$b;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v9

    if-nez v9, :cond_0

    const/4 v1, 0x0

    goto/16 :goto_2

    .line 3
    :cond_0
    new-instance v1, Llive/hms/video/sdk/models/j;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x7

    const/4 v7, 0x0

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, Llive/hms/video/sdk/models/j;-><init>(Llive/hms/video/sdk/models/l;Ljava/util/List;Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;ILkotlin/u/d/g;)V

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$i;->c()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 5
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;->PEER:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    invoke-virtual {v1, v2}, Llive/hms/video/sdk/models/j;->f(Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;)V

    .line 6
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/b;->b()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v2

    invoke-virtual {v1, v2}, Llive/hms/video/sdk/models/j;->d(Llive/hms/video/sdk/models/l;)V

    .line 7
    :cond_1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$i;->d()Ljava/util/ArrayList;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_1

    .line 8
    :cond_2
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    .line 9
    invoke-interface {v2}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 10
    invoke-virtual {p0, v4}, Llive/hms/video/sdk/managers/b;->a(Ljava/lang/String;)Llive/hms/video/sdk/models/z/b;

    move-result-object v4

    if-nez v4, :cond_3

    goto :goto_0

    .line 11
    :cond_3
    invoke-interface {v3, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_0

    .line 12
    :cond_4
    sget-object v2, Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;->ROLES:Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;

    invoke-virtual {v1, v2}, Llive/hms/video/sdk/models/j;->f(Llive/hms/video/sdk/models/enums/HMSMessageRecipientType;)V

    .line 13
    invoke-virtual {v1, v3}, Llive/hms/video/sdk/models/j;->e(Ljava/util/List;)V

    .line 14
    :goto_1
    new-instance v2, Llive/hms/video/sdk/models/x$a;

    .line 15
    new-instance v10, Llive/hms/video/sdk/models/i;

    .line 16
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$i;->a()Llive/hms/video/sdk/models/k$a;

    move-result-object v3

    invoke-virtual {v3}, Llive/hms/video/sdk/models/k$a;->a()Ljava/lang/String;

    move-result-object v4

    .line 17
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$i;->a()Llive/hms/video/sdk/models/k$a;

    move-result-object v3

    invoke-virtual {v3}, Llive/hms/video/sdk/models/k$a;->b()Ljava/lang/String;

    move-result-object v5

    .line 18
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$i;->e()J

    move-result-wide v7

    move-object v3, v10

    move-object v6, v1

    .line 19
    invoke-direct/range {v3 .. v9}, Llive/hms/video/sdk/models/i;-><init>(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/j;JLlive/hms/video/sdk/models/l;)V

    .line 20
    invoke-direct {v2, v10}, Llive/hms/video/sdk/models/x$a;-><init>(Llive/hms/video/sdk/models/i;)V

    .line 21
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    move-result v1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    :goto_2
    if-nez v1, :cond_5

    .line 22
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Cannot find peer for "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p1, ", store="

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Llive/hms/video/sdk/managers/b;->b()Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "BroadcastManager"

    invoke-static {v1, p1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    return-object v0
.end method

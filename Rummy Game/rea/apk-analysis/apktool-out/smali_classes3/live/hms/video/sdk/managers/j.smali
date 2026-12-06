.class public final Llive/hms/video/sdk/managers/j;
.super Ljava/lang/Object;
.source "OnPolicyChangeManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$s;",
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
    iput-object p1, p0, Llive/hms/video/sdk/managers/j;->a:Llive/hms/video/e/p;

    return-void
.end method

.method private final b(Llive/hms/video/sdk/models/k$s;Llive/hms/video/sdk/models/z/b;)Llive/hms/video/sdk/models/z/e;
    .locals 0

    const/4 p1, 0x0

    if-nez p2, :cond_0

    goto :goto_0

    .line 1
    :cond_0
    invoke-virtual {p2}, Llive/hms/video/sdk/models/z/b;->e()Llive/hms/video/sdk/models/z/f;

    move-result-object p2

    if-nez p2, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {p2}, Llive/hms/video/sdk/models/z/f;->b()Llive/hms/video/sdk/models/z/e;

    move-result-object p1

    :goto_0
    return-object p1
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/j;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public c(Llive/hms/video/sdk/models/k$s;)Ljava/util/List;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$s;",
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
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/e/p;->w()Ljava/util/Map;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/Map;->isEmpty()Z

    move-result v1

    if-nez v1, :cond_3

    .line 3
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/e/p;->v()Llive/hms/video/sdk/models/z/b;

    move-result-object v1

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$s;->b()Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$s;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/sdk/models/z/b;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move-object v4, v3

    goto :goto_0

    .line 5
    :cond_0
    invoke-virtual {v2}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v4

    :goto_0
    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Llive/hms/video/sdk/models/z/b;->a()Ljava/lang/String;

    move-result-object v3

    :goto_1
    invoke-static {v4, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    .line 6
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v1

    if-nez v1, :cond_2

    goto :goto_2

    .line 7
    :cond_2
    invoke-static {v2}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    invoke-virtual {v1, v2}, Llive/hms/video/sdk/models/l;->m(Llive/hms/video/sdk/models/z/b;)V

    .line 8
    new-instance v2, Llive/hms/video/sdk/models/x$f;

    .line 9
    sget-object v3, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->ROLE_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 10
    invoke-direct {v2, v3, v1}, Llive/hms/video/sdk/models/x$f;-><init>(Llive/hms/video/sdk/models/enums/HMSPeerUpdate;Llive/hms/video/sdk/models/l;)V

    .line 11
    invoke-virtual {v0, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 12
    :cond_3
    :goto_2
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$s;->b()Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$s;->a()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/util/HashMap;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/sdk/models/z/b;

    invoke-virtual {v1, v2}, Llive/hms/video/e/p;->I(Llive/hms/video/sdk/models/z/b;)V

    .line 13
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$s;->b()Ljava/util/HashMap;

    move-result-object v2

    invoke-virtual {v1, v2}, Llive/hms/video/e/p;->J(Ljava/util/Map;)V

    .line 14
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1}, Llive/hms/video/e/p;->v()Llive/hms/video/sdk/models/z/b;

    move-result-object v1

    if-nez v1, :cond_4

    goto :goto_3

    .line 15
    :cond_4
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/e/p;->n()Llive/hms/video/sdk/models/h;

    move-result-object v2

    if-nez v2, :cond_5

    goto :goto_3

    :cond_5
    invoke-virtual {v2, v1}, Llive/hms/video/sdk/models/l;->m(Llive/hms/video/sdk/models/z/b;)V

    .line 16
    :goto_3
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {p0}, Llive/hms/video/sdk/managers/j;->a()Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual {v2}, Llive/hms/video/e/p;->v()Llive/hms/video/sdk/models/z/b;

    move-result-object v2

    invoke-direct {p0, p1, v2}, Llive/hms/video/sdk/managers/j;->b(Llive/hms/video/sdk/models/k$s;Llive/hms/video/sdk/models/z/b;)Llive/hms/video/sdk/models/z/e;

    move-result-object p1

    invoke-virtual {v1, p1}, Llive/hms/video/e/p;->K(Llive/hms/video/sdk/models/z/e;)V

    return-object v0
.end method

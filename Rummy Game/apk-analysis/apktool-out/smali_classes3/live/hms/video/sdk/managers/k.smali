.class public final Llive/hms/video/sdk/managers/k;
.super Ljava/lang/Object;
.source "OnRoleChangeRequestManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$j;",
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

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/managers/k;->a:Llive/hms/video/e/p;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/k;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$j;)Ljava/util/List;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$j;",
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
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$j;->c()Ljava/lang/String;

    move-result-object v1

    .line 3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$j;->b()Ljava/lang/String;

    move-result-object v2

    .line 4
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/k;->a()Llive/hms/video/e/p;

    move-result-object v3

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$j;->a()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v3, p1}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object p1

    .line 5
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/k;->a()Llive/hms/video/e/p;

    move-result-object v3

    invoke-virtual {v3}, Llive/hms/video/e/p;->w()Ljava/util/Map;

    move-result-object v3

    invoke-interface {v3, v2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/sdk/models/z/b;

    if-nez v2, :cond_0

    goto :goto_0

    .line 6
    :cond_0
    new-instance v3, Llive/hms/video/sdk/models/x$d;

    invoke-direct {v3, p1, v2, v1}, Llive/hms/video/sdk/models/x$d;-><init>(Llive/hms/video/sdk/models/l;Llive/hms/video/sdk/models/z/b;Ljava/lang/String;)V

    .line 7
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :goto_0
    return-object v0
.end method

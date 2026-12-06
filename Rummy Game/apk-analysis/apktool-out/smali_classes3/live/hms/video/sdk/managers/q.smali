.class public final Llive/hms/video/sdk/managers/q;
.super Ljava/lang/Object;
.source "RtmpUpdateManager.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$v;",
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

    iput-object p1, p0, Llive/hms/video/sdk/managers/q;->a:Llive/hms/video/e/p;

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/q;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$v;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$v;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "params"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/q;->a()Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v0

    if-eqz v0, :cond_6

    .line 2
    instance-of v1, p1, Llive/hms/video/sdk/models/k$v$a;

    const/4 v2, 0x0

    if-eqz v1, :cond_2

    .line 3
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->i()Llive/hms/video/sdk/models/r;

    move-result-object v1

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Llive/hms/video/sdk/models/r;->d()Ljava/lang/Long;

    move-result-object v1

    .line 4
    :goto_0
    new-instance v3, Llive/hms/video/sdk/models/r;

    const/4 v4, 0x1

    check-cast p1, Llive/hms/video/sdk/models/k$v$a;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$v$a;->a()Llive/hms/video/sdk/models/k$w;

    move-result-object v5

    if-nez v5, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$w;->a()Llive/hms/video/error/HMSException;

    move-result-object v2

    :goto_1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$v$a;->b()Ljava/lang/Long;

    move-result-object p1

    invoke-direct {v3, v4, v2, p1, v1}, Llive/hms/video/sdk/models/r;-><init>(ZLlive/hms/video/error/HMSException;Ljava/lang/Long;Ljava/lang/Long;)V

    invoke-virtual {v0, v3}, Llive/hms/video/sdk/models/q;->s(Llive/hms/video/sdk/models/r;)V

    goto :goto_4

    .line 5
    :cond_2
    instance-of v1, p1, Llive/hms/video/sdk/models/k$v$b;

    if-eqz v1, :cond_5

    .line 6
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->i()Llive/hms/video/sdk/models/r;

    move-result-object v1

    if-nez v1, :cond_3

    move-object v1, v2

    goto :goto_2

    :cond_3
    invoke-virtual {v1}, Llive/hms/video/sdk/models/r;->c()Ljava/lang/Long;

    move-result-object v1

    .line 7
    :goto_2
    new-instance v3, Llive/hms/video/sdk/models/r;

    const/4 v4, 0x0

    check-cast p1, Llive/hms/video/sdk/models/k$v$b;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$v$b;->a()Llive/hms/video/sdk/models/k$w;

    move-result-object v5

    if-nez v5, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {v5}, Llive/hms/video/sdk/models/k$w;->a()Llive/hms/video/error/HMSException;

    move-result-object v2

    :goto_3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$v$b;->b()Ljava/lang/Long;

    move-result-object p1

    invoke-direct {v3, v4, v2, v1, p1}, Llive/hms/video/sdk/models/r;-><init>(ZLlive/hms/video/error/HMSException;Ljava/lang/Long;Ljava/lang/Long;)V

    invoke-virtual {v0, v3}, Llive/hms/video/sdk/models/q;->s(Llive/hms/video/sdk/models/r;)V

    .line 8
    :cond_5
    :goto_4
    new-instance p1, Llive/hms/video/sdk/models/x$g;

    sget-object v0, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->RTMP_STREAMING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {p1, v0}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-static {p1}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    goto :goto_5

    .line 9
    :cond_6
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object p1

    :goto_5
    return-object p1
.end method

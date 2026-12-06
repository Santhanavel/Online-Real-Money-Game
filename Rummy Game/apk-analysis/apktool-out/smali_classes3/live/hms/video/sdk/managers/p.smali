.class public final Llive/hms/video/sdk/managers/p;
.super Ljava/lang/Object;
.source "RecordingUpdateManager.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/sdk/managers/p$a;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/lang/Object<",
        "Llive/hms/video/sdk/models/k$t;",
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

    iput-object p1, p0, Llive/hms/video/sdk/managers/p;->a:Llive/hms/video/e/p;

    return-void
.end method

.method private final c(Llive/hms/video/sdk/models/RecordingType;ZLjava/lang/Long;Llive/hms/video/sdk/models/k$w;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/RecordingType;",
            "Z",
            "Ljava/lang/Long;",
            "Llive/hms/video/sdk/models/k$w;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/p;->a()Llive/hms/video/e/p;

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
    sget-object v1, Llive/hms/video/sdk/managers/p$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result p1

    aget p1, v1, p1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq p1, v1, :cond_7

    const/4 v1, 0x2

    if-ne p1, v1, :cond_6

    if-eqz p2, :cond_1

    move-object p1, p3

    goto :goto_0

    .line 4
    :cond_1
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->a()Llive/hms/video/sdk/models/a;

    move-result-object p1

    if-nez p1, :cond_2

    move-object p1, v2

    goto :goto_0

    :cond_2
    invoke-virtual {p1}, Llive/hms/video/sdk/models/a;->c()Ljava/lang/Long;

    move-result-object p1

    :goto_0
    if-nez p2, :cond_3

    goto :goto_1

    .line 5
    :cond_3
    invoke-virtual {v0}, Llive/hms/video/sdk/models/q;->a()Llive/hms/video/sdk/models/a;

    move-result-object p3

    if-nez p3, :cond_4

    move-object p3, v2

    goto :goto_1

    :cond_4
    invoke-virtual {p3}, Llive/hms/video/sdk/models/a;->d()Ljava/lang/Long;

    move-result-object p3

    .line 6
    :goto_1
    new-instance v1, Llive/hms/video/sdk/models/a;

    if-nez p4, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {p4}, Llive/hms/video/sdk/models/k$w;->a()Llive/hms/video/error/HMSException;

    move-result-object v2

    :goto_2
    invoke-direct {v1, p2, v2, p1, p3}, Llive/hms/video/sdk/models/a;-><init>(ZLlive/hms/video/error/HMSException;Ljava/lang/Long;Ljava/lang/Long;)V

    invoke-virtual {v0, v1}, Llive/hms/video/sdk/models/q;->m(Llive/hms/video/sdk/models/a;)V

    .line 7
    new-instance p1, Llive/hms/video/sdk/models/x$g;

    sget-object p2, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->BROWSER_RECORDING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {p1, p2}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    goto :goto_3

    :cond_6
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 8
    :cond_7
    new-instance p1, Llive/hms/video/sdk/models/s;

    invoke-direct {p1, p2, v2, p3}, Llive/hms/video/sdk/models/s;-><init>(ZLlive/hms/video/error/HMSException;Ljava/lang/Long;)V

    invoke-virtual {v0, p1}, Llive/hms/video/sdk/models/q;->t(Llive/hms/video/sdk/models/s;)V

    .line 9
    new-instance p1, Llive/hms/video/sdk/models/x$g;

    sget-object p2, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->SERVER_RECORDING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {p1, p2}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    .line 10
    :goto_3
    invoke-static {p1}, Lkotlin/collections/m;->d(Ljava/lang/Object;)Ljava/util/List;

    move-result-object p1

    return-object p1
.end method


# virtual methods
.method public a()Llive/hms/video/e/p;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/p;->a:Llive/hms/video/e/p;

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/models/k$t;)Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$t;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    const-string v0, "params"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    instance-of v0, p1, Llive/hms/video/sdk/models/k$t$a;

    if-eqz v0, :cond_0

    check-cast p1, Llive/hms/video/sdk/models/k$t$a;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$t$a;->c()Llive/hms/video/sdk/models/RecordingType;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$t$a;->b()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$t$a;->a()Llive/hms/video/sdk/models/k$w;

    move-result-object p1

    invoke-direct {p0, v0, v1, v2, p1}, Llive/hms/video/sdk/managers/p;->c(Llive/hms/video/sdk/models/RecordingType;ZLjava/lang/Long;Llive/hms/video/sdk/models/k$w;)Ljava/util/List;

    move-result-object p1

    goto :goto_0

    .line 2
    :cond_0
    instance-of v0, p1, Llive/hms/video/sdk/models/k$t$b;

    if-eqz v0, :cond_1

    check-cast p1, Llive/hms/video/sdk/models/k$t$b;

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$t$b;->c()Llive/hms/video/sdk/models/RecordingType;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$t$b;->b()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {p1}, Llive/hms/video/sdk/models/k$t$b;->a()Llive/hms/video/sdk/models/k$w;

    move-result-object p1

    invoke-direct {p0, v0, v1, v2, p1}, Llive/hms/video/sdk/managers/p;->c(Llive/hms/video/sdk/models/RecordingType;ZLjava/lang/Long;Llive/hms/video/sdk/models/k$w;)Ljava/util/List;

    move-result-object p1

    :goto_0
    return-object p1

    :cond_1
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

.class final Llive/hms/video/e/k$b;
.super Lkotlin/u/d/m;
.source "InconsistencyDetector.kt"

# interfaces
.implements Lkotlin/u/c/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/k;->e()Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/q<",
        "Ljava/lang/String;",
        "Llive/hms/video/sdk/models/k$z;",
        "Ljava/lang/Long;",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/k;

.field final synthetic b:J

.field final synthetic c:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Llive/hms/video/error/HMSException;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Llive/hms/video/e/k;JLjava/util/ArrayList;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/k;",
            "J",
            "Ljava/util/ArrayList<",
            "Llive/hms/video/error/HMSException;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/k$b;->a:Llive/hms/video/e/k;

    iput-wide p2, p0, Llive/hms/video/e/k$b;->b:J

    iput-object p4, p0, Llive/hms/video/e/k$b;->c:Ljava/util/ArrayList;

    const/4 p1, 0x3

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Ljava/lang/String;Llive/hms/video/sdk/models/k$z;J)V
    .locals 11

    const-string v0, "peerId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "trackData"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Llive/hms/video/e/k$b;->a:Llive/hms/video/e/k;

    invoke-static {v0}, Llive/hms/video/e/k;->c(Llive/hms/video/e/k;)Llive/hms/video/e/p;

    move-result-object v0

    invoke-virtual {p2}, Llive/hms/video/sdk/models/k$z;->c()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Llive/hms/video/e/p;->y(Ljava/lang/String;)Llive/hms/video/media/tracks/i;

    move-result-object v0

    .line 2
    iget-object v1, p0, Llive/hms/video/e/k$b;->a:Llive/hms/video/e/k;

    invoke-static {v1}, Llive/hms/video/e/k;->c(Llive/hms/video/e/k;)Llive/hms/video/e/p;

    move-result-object v1

    invoke-virtual {v1, p1}, Llive/hms/video/e/p;->q(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object p1

    .line 3
    iget-wide v1, p0, Llive/hms/video/e/k$b;->b:J

    const-wide/16 v3, 0x1388

    add-long/2addr p3, v3

    cmp-long v3, v1, p3

    if-lez v3, :cond_0

    if-nez v0, :cond_0

    .line 4
    sget-object v4, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    .line 5
    sget-object v5, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    .line 6
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Could not find RTC Track for track-data="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, ", peer="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    .line 7
    iget-object v1, p0, Llive/hms/video/e/k$b;->a:Llive/hms/video/e/k;

    invoke-static {v1}, Llive/hms/video/e/k;->b(Llive/hms/video/e/k;)Ljava/util/HashMap;

    move-result-object v8

    const/4 v9, 0x4

    const/4 v10, 0x0

    .line 8
    invoke-static/range {v4 .. v10}, Llive/hms/video/error/ErrorFactory$a;->j(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v1

    .line 9
    iget-object v2, p0, Llive/hms/video/e/k$b;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 10
    :cond_0
    iget-wide v1, p0, Llive/hms/video/e/k$b;->b:J

    cmp-long v3, v1, p3

    if-lez v3, :cond_1

    if-nez p1, :cond_1

    .line 11
    sget-object v4, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    .line 12
    sget-object v5, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    .line 13
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Could not find peer for track-data="

    invoke-virtual {p1, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string p2, ", track="

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x0

    .line 14
    iget-object p1, p0, Llive/hms/video/e/k$b;->a:Llive/hms/video/e/k;

    invoke-static {p1}, Llive/hms/video/e/k;->b(Llive/hms/video/e/k;)Ljava/util/HashMap;

    move-result-object v8

    const/4 v9, 0x4

    const/4 v10, 0x0

    .line 15
    invoke-static/range {v4 .. v10}, Llive/hms/video/error/ErrorFactory$a;->h(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object p1

    .line 16
    iget-object p2, p0, Llive/hms/video/e/k$b;->c:Ljava/util/ArrayList;

    invoke-virtual {p2, p1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Ljava/lang/String;

    check-cast p2, Llive/hms/video/sdk/models/k$z;

    check-cast p3, Ljava/lang/Number;

    invoke-virtual {p3}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual {p0, p1, p2, v0, v1}, Llive/hms/video/e/k$b;->a(Ljava/lang/String;Llive/hms/video/sdk/models/k$z;J)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

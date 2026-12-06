.class final Llive/hms/video/e/k$a;
.super Lkotlin/u/d/m;
.source "InconsistencyDetector.kt"

# interfaces
.implements Lkotlin/u/c/p;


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
        "Lkotlin/u/c/p<",
        "Llive/hms/video/media/tracks/i;",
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

    iput-object p1, p0, Llive/hms/video/e/k$a;->a:Llive/hms/video/e/k;

    iput-wide p2, p0, Llive/hms/video/e/k$a;->b:J

    iput-object p4, p0, Llive/hms/video/e/k$a;->c:Ljava/util/ArrayList;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/media/tracks/i;J)V
    .locals 17

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    const-string v2, "track"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v2, v0, Llive/hms/video/e/k$a;->a:Llive/hms/video/e/k;

    invoke-static {v2}, Llive/hms/video/e/k;->c(Llive/hms/video/e/k;)Llive/hms/video/e/p;

    move-result-object v2

    invoke-virtual/range {p1 .. p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Llive/hms/video/e/p;->z(Ljava/lang/String;)Llive/hms/video/e/p$b;

    move-result-object v2

    .line 2
    iget-object v3, v0, Llive/hms/video/e/k$a;->a:Llive/hms/video/e/k;

    invoke-static {v3}, Llive/hms/video/e/k;->c(Llive/hms/video/e/k;)Llive/hms/video/e/p;

    move-result-object v3

    invoke-virtual/range {p1 .. p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Llive/hms/video/e/p;->B(Ljava/lang/String;)Z

    move-result v3

    .line 3
    iget-object v4, v0, Llive/hms/video/e/k$a;->a:Llive/hms/video/e/k;

    invoke-static {v4}, Llive/hms/video/e/k;->c(Llive/hms/video/e/k;)Llive/hms/video/e/p;

    move-result-object v4

    invoke-virtual/range {p1 .. p1}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Llive/hms/video/e/p;->r(Ljava/lang/String;)Llive/hms/video/sdk/models/l;

    move-result-object v4

    .line 4
    iget-wide v5, v0, Llive/hms/video/e/k$a;->b:J

    const-wide/16 v7, 0x1388

    add-long v7, p2, v7

    cmp-long v9, v5, v7

    if-lez v9, :cond_0

    if-nez v3, :cond_0

    .line 5
    sget-object v10, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    .line 6
    sget-object v11, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    .line 7
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Could not find track metadata for track="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v5, ", peer="

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x0

    .line 8
    iget-object v3, v0, Llive/hms/video/e/k$a;->a:Llive/hms/video/e/k;

    invoke-static {v3}, Llive/hms/video/e/k;->b(Llive/hms/video/e/k;)Ljava/util/HashMap;

    move-result-object v14

    const/4 v15, 0x4

    const/16 v16, 0x0

    .line 9
    invoke-static/range {v10 .. v16}, Llive/hms/video/error/ErrorFactory$a;->l(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v3

    .line 10
    iget-object v5, v0, Llive/hms/video/e/k$a;->c:Ljava/util/ArrayList;

    invoke-virtual {v5, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    .line 11
    :cond_0
    iget-wide v5, v0, Llive/hms/video/e/k$a;->b:J

    cmp-long v3, v5, v7

    if-lez v3, :cond_1

    if-nez v4, :cond_1

    .line 12
    sget-object v5, Llive/hms/video/error/ErrorFactory$a;->a:Llive/hms/video/error/ErrorFactory$a;

    .line 13
    sget-object v6, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    .line 14
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Could not find peer for track="

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", trackData="

    invoke-virtual {v3, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x0

    .line 15
    iget-object v1, v0, Llive/hms/video/e/k$a;->a:Llive/hms/video/e/k;

    invoke-static {v1}, Llive/hms/video/e/k;->b(Llive/hms/video/e/k;)Ljava/util/HashMap;

    move-result-object v9

    const/4 v10, 0x4

    const/4 v11, 0x0

    .line 16
    invoke-static/range {v5 .. v11}, Llive/hms/video/error/ErrorFactory$a;->h(Llive/hms/video/error/ErrorFactory$a;Llive/hms/video/error/ErrorFactory$Action;Ljava/lang/String;Ljava/lang/Throwable;Ljava/util/HashMap;ILjava/lang/Object;)Llive/hms/video/error/HMSException;

    move-result-object v1

    .line 17
    iget-object v2, v0, Llive/hms/video/e/k$a;->c:Ljava/util/ArrayList;

    invoke-virtual {v2, v1}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    :cond_1
    return-void
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    .line 1
    check-cast p1, Llive/hms/video/media/tracks/i;

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->longValue()J

    move-result-wide v0

    invoke-virtual {p0, p1, v0, v1}, Llive/hms/video/e/k$a;->a(Llive/hms/video/media/tracks/i;J)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

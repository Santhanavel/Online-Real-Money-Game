.class public final Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
.super Ljava/lang/Object;
.source "FraudDetectionBootup.kt"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field private error:Ljava/lang/String;

.field private result:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;


# direct methods
.method public constructor <init>()V
    .locals 6

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x7

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    return-void
.end method

.method public constructor <init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/gameskraft/fraudsdk/WORKER_STATUS;",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    const-string v0, "workerStatus"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    .line 3
    iput-object p2, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    .line 4
    iput-object p3, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    const/4 v0, 0x0

    if-eqz p5, :cond_0

    move-object p1, v0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    .line 5
    sget-object p2, Lcom/gameskraft/fraudsdk/WORKER_STATUS;->PENDING:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILjava/lang/Object;)Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->copy(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    return-object v0
.end method

.method public final component2()Lcom/gameskraft/fraudsdk/WORKER_STATUS;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    return-object v0
.end method

.method public final component3()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;)Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;",
            "Lcom/gameskraft/fraudsdk/WORKER_STATUS;",
            "Ljava/lang/String;",
            ")",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "workerStatus"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-direct {v0, p1, p2, p3}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    iget-object p1, p1, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getError()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    return-object v0
.end method

.method public final getResult()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()TT;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    return-object v0
.end method

.method public final getWorkerStatus()Lcom/gameskraft/fraudsdk/WORKER_STATUS;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v2}, Ljava/lang/Enum;->hashCode()I

    move-result v2

    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    return v0
.end method

.method public final setError(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    return-void
.end method

.method public final setResult(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    return-void
.end method

.method public final setWorkerStatus(Lcom/gameskraft/fraudsdk/WORKER_STATUS;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "FD_DATA_DETAIL_TYPE(result="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->result:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", workerStatus="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->workerStatus:Lcom/gameskraft/fraudsdk/WORKER_STATUS;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", error="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->error:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

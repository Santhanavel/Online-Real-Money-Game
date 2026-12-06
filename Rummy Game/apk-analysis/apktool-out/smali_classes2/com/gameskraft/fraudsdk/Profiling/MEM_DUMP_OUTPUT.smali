.class public final Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
.super Ljava/lang/Object;
.source "AppProfiler.kt"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# instance fields
.field private heapUsageVector:Ljava/util/Vector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Vector<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private installationId:Ljava/lang/String;

.field private maxDuration:J

.field private memUsageVector:Ljava/util/Vector;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Vector<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation
.end field

.field private startTime:J


# direct methods
.method public constructor <init>()V
    .locals 10

    const/4 v1, 0x0

    const/4 v2, 0x0

    const-wide/16 v3, 0x0

    const-wide/16 v5, 0x0

    const/4 v7, 0x0

    const/16 v8, 0x1f

    const/4 v9, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v9}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;-><init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;ILkotlin/u/d/g;)V

    return-void
.end method

.method public constructor <init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Vector<",
            "Ljava/lang/Double;",
            ">;",
            "Ljava/util/Vector<",
            "Ljava/lang/Long;",
            ">;JJ",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    .line 3
    iput-object p2, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    .line 4
    iput-wide p3, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    .line 5
    iput-wide p5, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    .line 6
    iput-object p7, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;ILkotlin/u/d/g;)V
    .locals 5

    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    .line 7
    new-instance p1, Ljava/util/Vector;

    invoke-direct {p1}, Ljava/util/Vector;-><init>()V

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    .line 8
    new-instance p2, Ljava/util/Vector;

    invoke-direct {p2}, Ljava/util/Vector;-><init>()V

    :cond_1
    move-object p9, p2

    and-int/lit8 p2, p8, 0x4

    const-wide/16 v0, 0x0

    if-eqz p2, :cond_2

    move-wide v2, v0

    goto :goto_0

    :cond_2
    move-wide v2, p3

    :goto_0
    and-int/lit8 p2, p8, 0x8

    if-eqz p2, :cond_3

    goto :goto_1

    :cond_3
    move-wide v0, p5

    :goto_1
    and-int/lit8 p2, p8, 0x10

    if-eqz p2, :cond_4

    const/4 p7, 0x0

    :cond_4
    move-object v4, p7

    move-object p2, p0

    move-object p3, p1

    move-object p4, p9

    move-wide p5, v2

    move-wide p7, v0

    move-object p9, v4

    .line 9
    invoke-direct/range {p2 .. p9}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;-><init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;ILjava/lang/Object;)Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 5

    and-int/lit8 p9, p8, 0x1

    if-eqz p9, :cond_0

    iget-object p1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    :cond_0
    and-int/lit8 p9, p8, 0x2

    if-eqz p9, :cond_1

    iget-object p2, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    :cond_1
    move-object p9, p2

    and-int/lit8 p2, p8, 0x4

    if-eqz p2, :cond_2

    iget-wide p3, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    :cond_2
    move-wide v0, p3

    and-int/lit8 p2, p8, 0x8

    if-eqz p2, :cond_3

    iget-wide p5, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    :cond_3
    move-wide v2, p5

    and-int/lit8 p2, p8, 0x10

    if-eqz p2, :cond_4

    iget-object p7, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    :cond_4
    move-object v4, p7

    move-object p2, p0

    move-object p3, p1

    move-object p4, p9

    move-wide p5, v0

    move-wide p7, v2

    move-object p9, v4

    invoke-virtual/range {p2 .. p9}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->copy(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;)Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Ljava/util/Vector;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Vector<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    return-object v0
.end method

.method public final component2()Ljava/util/Vector;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Vector<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    return-object v0
.end method

.method public final component3()J
    .locals 2

    iget-wide v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    return-wide v0
.end method

.method public final component4()J
    .locals 2

    iget-wide v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    return-wide v0
.end method

.method public final component5()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;)Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Vector<",
            "Ljava/lang/Double;",
            ">;",
            "Ljava/util/Vector<",
            "Ljava/lang/Long;",
            ">;JJ",
            "Ljava/lang/String;",
            ")",
            "Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;"
        }
    .end annotation

    new-instance v8, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    move-object v0, v8

    move-object v1, p1

    move-object v2, p2

    move-wide v3, p3

    move-wide v5, p5

    move-object/from16 v7, p7

    invoke-direct/range {v0 .. v7}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;-><init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;)V

    return-object v8
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    iget-wide v5, p1, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget-wide v3, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    iget-wide v5, p1, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    iget-object p1, p1, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public final getHeapUsageVector()Ljava/util/Vector;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Vector<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    return-object v0
.end method

.method public final getInstallationId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    return-object v0
.end method

.method public final getMaxDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    return-wide v0
.end method

.method public final getMemUsageVector()Ljava/util/Vector;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Vector<",
            "Ljava/lang/Double;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    return-object v0
.end method

.method public final getStartTime()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    return-wide v0
.end method

.method public hashCode()I
    .locals 4

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/util/Vector;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    if-nez v2, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/util/Vector;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v2, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    invoke-static {v2, v3}, Ld;->a(J)I

    move-result v2

    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v2, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    invoke-static {v2, v3}, Ld;->a(J)I

    move-result v2

    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    return v0
.end method

.method public final setHeapUsageVector(Ljava/util/Vector;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Vector<",
            "Ljava/lang/Long;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    return-void
.end method

.method public final setInstallationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    return-void
.end method

.method public final setMaxDuration(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    return-void
.end method

.method public final setMemUsageVector(Ljava/util/Vector;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Vector<",
            "Ljava/lang/Double;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    return-void
.end method

.method public final setStartTime(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "MEM_DUMP_OUTPUT(memUsageVector="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->memUsageVector:Ljava/util/Vector;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", heapUsageVector="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->heapUsageVector:Ljava/util/Vector;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", startTime="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->startTime:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", maxDuration="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->maxDuration:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", installationId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->installationId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

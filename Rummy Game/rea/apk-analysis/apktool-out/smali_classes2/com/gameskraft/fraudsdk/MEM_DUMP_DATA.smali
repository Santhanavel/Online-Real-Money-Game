.class public final Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;
.super Ljava/lang/Object;
.source "FraudDetectionBootup.kt"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# instance fields
.field private all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

.field private installationId:Ljava/lang/String;

.field private less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

.field private no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;


# direct methods
.method public constructor <init>()V
    .locals 7

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/16 v5, 0xf

    const/4 v6, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;-><init>(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;ILkotlin/u/d/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;)V
    .locals 1

    const-string v0, "all_workers"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "less_cpu_intense_workers"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "no_workers"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    .line 3
    iput-object p2, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    .line 4
    iput-object p3, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    .line 5
    iput-object p4, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    return-void
.end method

.method public synthetic constructor <init>(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;ILkotlin/u/d/g;)V
    .locals 13

    and-int/lit8 v0, p5, 0x1

    if-eqz v0, :cond_0

    .line 6
    new-instance v0, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    const/4 v2, 0x0

    const/4 v3, 0x0

    const-wide/16 v4, 0x0

    const-wide/16 v6, 0x0

    const/4 v8, 0x0

    const/16 v9, 0x1f

    const/4 v10, 0x0

    move-object v1, v0

    invoke-direct/range {v1 .. v10}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;-><init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_0

    :cond_0
    move-object v0, p1

    :goto_0
    and-int/lit8 v1, p5, 0x2

    if-eqz v1, :cond_1

    .line 7
    new-instance v1, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const-wide/16 v5, 0x0

    const-wide/16 v7, 0x0

    const/4 v9, 0x0

    const/16 v10, 0x1f

    const/4 v11, 0x0

    move-object v2, v1

    invoke-direct/range {v2 .. v11}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;-><init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_1

    :cond_1
    move-object v1, p2

    :goto_1
    and-int/lit8 v2, p5, 0x4

    if-eqz v2, :cond_2

    .line 8
    new-instance v2, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const-wide/16 v6, 0x0

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const/16 v11, 0x1f

    const/4 v12, 0x0

    move-object v3, v2

    invoke-direct/range {v3 .. v12}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;-><init>(Ljava/util/Vector;Ljava/util/Vector;JJLjava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_2

    :cond_2
    move-object/from16 v2, p3

    :goto_2
    and-int/lit8 v3, p5, 0x8

    if-eqz v3, :cond_3

    const/4 v3, 0x0

    move-object v4, p0

    goto :goto_3

    :cond_3
    move-object v4, p0

    move-object/from16 v3, p4

    .line 9
    :goto_3
    invoke-direct {p0, v0, v1, v2, v3}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;-><init>(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;ILjava/lang/Object;)Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    iget-object p1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    iget-object p2, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    :cond_1
    and-int/lit8 p6, p5, 0x4

    if-eqz p6, :cond_2

    iget-object p3, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    :cond_2
    and-int/lit8 p5, p5, 0x8

    if-eqz p5, :cond_3

    iget-object p4, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    :cond_3
    invoke-virtual {p0, p1, p2, p3, p4}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->copy(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;)Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-object v0
.end method

.method public final component2()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-object v0
.end method

.method public final component3()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-object v0
.end method

.method public final component4()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    return-object v0
.end method

.method public final copy(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;)Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;
    .locals 1

    const-string v0, "all_workers"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "less_cpu_intense_workers"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "no_workers"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;

    invoke-direct {v0, p1, p2, p3, p4}, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;-><init>(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;Ljava/lang/String;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    iget-object p1, p1, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_5

    return v2

    :cond_5
    return v0
.end method

.method public final getAll_workers()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-object v0
.end method

.method public final getInstallationId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    return-object v0
.end method

.method public final getLess_cpu_intense_workers()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-object v0
.end method

.method public final getNo_workers()Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-object v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public final setAll_workers(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-void
.end method

.method public final setInstallationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    return-void
.end method

.method public final setLess_cpu_intense_workers(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-void
.end method

.method public final setNo_workers(Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "MEM_DUMP_DATA(all_workers="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->all_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", less_cpu_intense_workers="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->less_cpu_intense_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", no_workers="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->no_workers:Lcom/gameskraft/fraudsdk/Profiling/MEM_DUMP_OUTPUT;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", installationId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/MEM_DUMP_DATA;->installationId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

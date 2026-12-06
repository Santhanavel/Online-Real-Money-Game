.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/b;
.source "HardwareFingerprintRawData.kt"


# instance fields
.field private final a:Ljava/lang/String;

.field private final b:Ljava/lang/String;

.field private final c:J

.field private final d:J

.field private final e:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/d0;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/s;",
            ">;"
        }
    .end annotation
.end field

.field private final h:Ljava/lang/String;

.field private final i:Ljava/lang/String;

.field private final j:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/c;",
            ">;"
        }
    .end annotation
.end field

.field private final k:Ljava/lang/String;

.field private final l:Ljava/lang/String;

.field private final m:I


# direct methods
.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;JJLjava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;I)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "JJ",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/d0;",
            ">;",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/s;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/c;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object/from16 v3, p7

    move-object/from16 v4, p8

    move-object/from16 v5, p9

    move-object/from16 v6, p10

    move-object/from16 v7, p11

    move-object/from16 v8, p12

    move-object/from16 v9, p13

    move-object/from16 v10, p14

    const-string v11, "manufacturerName"

    invoke-static {p1, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "modelName"

    invoke-static {p2, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "procCpuInfo"

    invoke-static {v3, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "sensors"

    invoke-static {v4, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "inputDevices"

    invoke-static {v5, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "batteryHealth"

    invoke-static {v6, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "batteryFullCapacity"

    invoke-static {v7, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "cameraList"

    invoke-static {v8, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "glesVersion"

    invoke-static {v9, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v11, "abiType"

    invoke-static {v10, v11}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/b;-><init>()V

    .line 2
    iput-object v1, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->a:Ljava/lang/String;

    .line 3
    iput-object v2, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b:Ljava/lang/String;

    move-wide v1, p3

    .line 4
    iput-wide v1, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->c:J

    move-wide/from16 v1, p5

    .line 5
    iput-wide v1, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->d:J

    .line 6
    iput-object v3, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->e:Ljava/util/Map;

    .line 7
    iput-object v4, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->f:Ljava/util/List;

    .line 8
    iput-object v5, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->g:Ljava/util/List;

    .line 9
    iput-object v6, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->h:Ljava/lang/String;

    .line 10
    iput-object v7, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->i:Ljava/lang/String;

    .line 11
    iput-object v8, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->j:Ljava/util/List;

    .line 12
    iput-object v9, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->k:Ljava/lang/String;

    .line 13
    iput-object v10, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->l:Ljava/lang/String;

    move/from16 v1, p15

    .line 14
    iput v1, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->m:I

    return-void
.end method


# virtual methods
.method public final a()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->l:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$a;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$a;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final b()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->i:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$b;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$b;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final c()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->h:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$c;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$c;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/c;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->j:Ljava/util/List;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$d;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$d;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/util/List;)V

    return-object v2
.end method

.method public final e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->m:I

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$e;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$e;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;I)V

    return-object v2
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->a:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-wide v3, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->c:J

    iget-wide v5, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->c:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_4

    return v2

    :cond_4
    iget-wide v3, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->d:J

    iget-wide v5, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->d:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->e:Ljava/util/Map;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->e:Ljava/util/Map;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->f:Ljava/util/List;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->f:Ljava/util/List;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->g:Ljava/util/List;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->g:Ljava/util/List;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->h:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->h:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->i:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->i:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->j:Ljava/util/List;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->j:Ljava/util/List;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->k:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->k:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->l:Ljava/lang/String;

    iget-object v3, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->l:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    return v2

    :cond_d
    iget v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->m:I

    iget p1, p1, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->m:I

    if-eq v1, p1, :cond_e

    return v2

    :cond_e
    return v0
.end method

.method public final f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->l:Ljava/lang/String;

    return-object v0
.end method

.method public final g()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->i:Ljava/lang/String;

    return-object v0
.end method

.method public final h()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->h:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->c:J

    invoke-static {v1, v2}, Ld;->a(J)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->d:J

    invoke-static {v1, v2}, Ld;->a(J)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->e:Ljava/util/Map;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->f:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->g:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->h:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->i:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->j:Ljava/util/List;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->k:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->l:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->m:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final i()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->j:Ljava/util/List;

    return-object v0
.end method

.method public final j()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->m:I

    return v0
.end method

.method public final k()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->k:Ljava/lang/String;

    return-object v0
.end method

.method public final l()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final m()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b:Ljava/lang/String;

    return-object v0
.end method

.method public final n()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->e:Ljava/util/Map;

    return-object v0
.end method

.method public final o()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/d0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->f:Ljava/util/List;

    return-object v0
.end method

.method public final p()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->d:J

    return-wide v0
.end method

.method public final q()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->c:J

    return-wide v0
.end method

.method public final r()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->k:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$f;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$f;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final s()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/s;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->g:Ljava/util/List;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$g;

    invoke-direct {v2, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$g;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/util/List;)V

    return-object v2
.end method

.method public final t()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->a:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$h;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$h;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HardwareFingerprintRawData(manufacturerName="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", modelName="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", totalRAM="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->c:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", totalInternalStorageSpace="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->d:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", procCpuInfo="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->e:Ljava/util/Map;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", sensors="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->f:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", inputDevices="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->g:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", batteryHealth="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->h:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", batteryFullCapacity="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->i:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", cameraList="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->j:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", glesVersion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->k:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", abiType="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->l:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", coresCount="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->m:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public final u()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b:Ljava/lang/String;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$i;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$i;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/lang/String;)V

    return-object v2
.end method

.method public final v()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->e:Ljava/util/Map;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$j;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$j;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/util/Map;)V

    return-object v2
.end method

.method public final w()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/d0;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->f:Ljava/util/List;

    .line 3
    new-instance v2, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$k;

    invoke-direct {v2, p0, v0, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$k;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;Ljava/util/List;)V

    return-object v2
.end method

.method public final x()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-wide v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->d:J

    .line 3
    new-instance v3, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$l;

    invoke-direct {v3, p0, v0, v1, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$l;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;J)V

    return-object v3
.end method

.method public final y()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;
    .locals 4
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    iget-wide v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->c:J

    .line 3
    new-instance v3, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$m;

    invoke-direct {v3, p0, v0, v1, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a$m;-><init>(Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;J)V

    return-object v3
.end method

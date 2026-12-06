.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/e;
.source "HardwareSignalGroupProvider.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/e<",
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

.field private final c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;


# direct methods
.method public constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/h;Lcom/fingerprintjs/android/fingerprint/info_providers/w;Lcom/fingerprintjs/android/fingerprint/info_providers/y;Lcom/fingerprintjs/android/fingerprint/info_providers/e0;Lcom/fingerprintjs/android/fingerprint/info_providers/t;Lcom/fingerprintjs/android/fingerprint/info_providers/a;Lcom/fingerprintjs/android/fingerprint/info_providers/d;Lcom/fingerprintjs/android/fingerprint/info_providers/q;Lcom/fingerprintjs/android/fingerprint/j/b/a;I)V
    .locals 25

    move-object/from16 v0, p0

    move-object/from16 v1, p9

    const-string v2, "cpuInfoProvider"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "memInfoProvider"

    move-object/from16 v4, p2

    invoke-static {v4, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "osBuildInfoProvider"

    move-object/from16 v5, p3

    invoke-static {v5, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "sensorsDataSource"

    move-object/from16 v6, p4

    invoke-static {v6, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "inputDeviceDataSource"

    move-object/from16 v7, p5

    invoke-static {v7, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "batteryInfoProvider"

    move-object/from16 v8, p6

    invoke-static {v8, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "cameraInfoProvider"

    move-object/from16 v9, p7

    invoke-static {v9, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "gpuInfoProvider"

    move-object/from16 v10, p8

    invoke-static {v10, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "hasher"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v2, p10

    .line 1
    invoke-direct {v0, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;-><init>(I)V

    .line 2
    iput-object v1, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 3
    new-instance v15, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    .line 4
    invoke-interface/range {p3 .. p3}, Lcom/fingerprintjs/android/fingerprint/info_providers/y;->f()Ljava/lang/String;

    move-result-object v2

    .line 5
    invoke-interface/range {p3 .. p3}, Lcom/fingerprintjs/android/fingerprint/info_providers/y;->b()Ljava/lang/String;

    move-result-object v5

    .line 6
    invoke-interface/range {p2 .. p2}, Lcom/fingerprintjs/android/fingerprint/info_providers/w;->b()J

    move-result-wide v11

    .line 7
    invoke-interface/range {p2 .. p2}, Lcom/fingerprintjs/android/fingerprint/info_providers/w;->a()J

    move-result-wide v13

    .line 8
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/h;->a()Ljava/util/Map;

    move-result-object v16

    .line 9
    invoke-interface/range {p4 .. p4}, Lcom/fingerprintjs/android/fingerprint/info_providers/e0;->a()Ljava/util/List;

    move-result-object v17

    .line 10
    invoke-interface/range {p5 .. p5}, Lcom/fingerprintjs/android/fingerprint/info_providers/t;->a()Ljava/util/List;

    move-result-object v18

    .line 11
    invoke-interface/range {p6 .. p6}, Lcom/fingerprintjs/android/fingerprint/info_providers/a;->b()Ljava/lang/String;

    move-result-object v19

    .line 12
    invoke-interface/range {p6 .. p6}, Lcom/fingerprintjs/android/fingerprint/info_providers/a;->a()Ljava/lang/String;

    move-result-object v20

    .line 13
    invoke-interface/range {p7 .. p7}, Lcom/fingerprintjs/android/fingerprint/info_providers/d;->a()Ljava/util/List;

    move-result-object v21

    .line 14
    invoke-interface/range {p8 .. p8}, Lcom/fingerprintjs/android/fingerprint/info_providers/q;->a()Ljava/lang/String;

    move-result-object v22

    .line 15
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/h;->b()Ljava/lang/String;

    move-result-object v23

    .line 16
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/h;->c()I

    move-result v24

    move-object v1, v15

    move-object v3, v5

    move-wide v4, v11

    move-wide v6, v13

    move-object/from16 v8, v16

    move-object/from16 v9, v17

    move-object/from16 v10, v18

    move-object/from16 v11, v19

    move-object/from16 v12, v20

    move-object/from16 v13, v21

    move-object/from16 v14, v22

    move-object v0, v15

    move-object/from16 v15, v23

    move/from16 v16, v24

    .line 17
    invoke-direct/range {v1 .. v16}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;-><init>(Ljava/lang/String;Ljava/lang/String;JJLjava/util/Map;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;I)V

    move-object v1, v0

    move-object/from16 v0, p0

    iput-object v1, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    return-void
.end method

.method private final e()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "+",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    const/4 v0, 0x7

    new-array v0, v0, [Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    .line 1
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->t()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->u()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 3
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->y()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 4
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->x()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    .line 5
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->v()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 6
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->w()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x5

    aput-object v1, v0, v2

    .line 7
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->s()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x6

    aput-object v1, v0, v2

    .line 8
    invoke-static {v0}, Lkotlin/collections/m;->k([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

.method private final f()Ljava/util/List;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/signal_providers/a<",
            "+",
            "Ljava/lang/Object;",
            ">;>;"
        }
    .end annotation

    const/16 v0, 0xd

    new-array v0, v0, [Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    .line 1
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->t()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->u()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 3
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->y()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 4
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->x()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    .line 5
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->v()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 6
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->w()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x5

    aput-object v1, v0, v2

    .line 7
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->s()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x6

    aput-object v1, v0, v2

    .line 8
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x7

    aput-object v1, v0, v2

    .line 9
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->c()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x8

    aput-object v1, v0, v2

    .line 10
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->r()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x9

    aput-object v1, v0, v2

    .line 11
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->a()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xa

    aput-object v1, v0, v2

    .line 12
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xb

    aput-object v1, v0, v2

    .line 13
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/a;->d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xc

    aput-object v1, v0, v2

    .line 14
    invoke-static {v0}, Lkotlin/collections/m;->k([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public b(Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;
    .locals 3

    const-string v0, "stabilityLevel"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 2
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->d()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->f()Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->f()Ljava/util/List;

    move-result-object v1

    goto :goto_0

    .line 5
    :cond_1
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/h/b;->e()Ljava/util/List;

    move-result-object v1

    .line 6
    :goto_0
    invoke-virtual {p0, v1, p1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-interface {v0, p1}, Lcom/fingerprintjs/android/fingerprint/j/b/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

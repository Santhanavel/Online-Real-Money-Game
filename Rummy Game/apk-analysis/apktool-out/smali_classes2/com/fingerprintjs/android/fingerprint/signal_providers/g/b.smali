.class public final Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;
.super Lcom/fingerprintjs/android/fingerprint/signal_providers/e;
.source "DeviceStateSignalGroupProvider.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/e<",
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;",
        ">;"
    }
.end annotation


# instance fields
.field private final b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

.field private final c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;


# direct methods
.method public constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/g0;Lcom/fingerprintjs/android/fingerprint/info_providers/j;Lcom/fingerprintjs/android/fingerprint/info_providers/l;Lcom/fingerprintjs/android/fingerprint/info_providers/o;Lcom/fingerprintjs/android/fingerprint/j/b/a;I)V
    .locals 33

    move-object/from16 v0, p0

    move-object/from16 v1, p5

    const-string v2, "settingsDataSource"

    move-object/from16 v3, p1

    invoke-static {v3, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "devicePersonalizationInfoProvider"

    move-object/from16 v4, p2

    invoke-static {v4, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "deviceSecurityInfoProvider"

    move-object/from16 v5, p3

    invoke-static {v5, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "fingerprintSensorInfoProvider"

    move-object/from16 v6, p4

    invoke-static {v6, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "hasher"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move/from16 v2, p6

    .line 1
    invoke-direct {v0, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;-><init>(I)V

    .line 2
    iput-object v1, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 3
    new-instance v1, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    move-object v7, v1

    .line 4
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->a()Ljava/lang/String;

    move-result-object v8

    .line 5
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->o()Ljava/lang/String;

    move-result-object v9

    .line 6
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->j()Ljava/lang/String;

    move-result-object v10

    .line 7
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->f()Ljava/lang/String;

    move-result-object v11

    .line 8
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->n()Ljava/lang/String;

    move-result-object v12

    .line 9
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->p()Ljava/lang/String;

    move-result-object v13

    .line 10
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->e()Ljava/lang/String;

    move-result-object v14

    .line 11
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->d()Ljava/lang/String;

    move-result-object v15

    .line 12
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->g()Ljava/lang/String;

    move-result-object v16

    .line 13
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->q()Ljava/lang/String;

    move-result-object v17

    .line 14
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->i()Ljava/lang/String;

    move-result-object v18

    .line 15
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->b()Ljava/lang/String;

    move-result-object v19

    .line 16
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->c()Ljava/lang/String;

    move-result-object v20

    .line 17
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->k()Ljava/lang/String;

    move-result-object v21

    .line 18
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->l()Ljava/lang/String;

    move-result-object v22

    .line 19
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->m()Ljava/lang/String;

    move-result-object v23

    .line 20
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->h()Ljava/lang/String;

    move-result-object v24

    .line 21
    invoke-interface/range {p1 .. p1}, Lcom/fingerprintjs/android/fingerprint/info_providers/g0;->r()Ljava/lang/String;

    move-result-object v25

    .line 22
    invoke-interface/range {p3 .. p3}, Lcom/fingerprintjs/android/fingerprint/info_providers/l;->c()Z

    move-result v26

    .line 23
    invoke-interface/range {p4 .. p4}, Lcom/fingerprintjs/android/fingerprint/info_providers/o;->getStatus()Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;

    move-result-object v2

    invoke-virtual {v2}, Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;->getStringDescription()Ljava/lang/String;

    move-result-object v27

    .line 24
    invoke-interface/range {p2 .. p2}, Lcom/fingerprintjs/android/fingerprint/info_providers/j;->b()Ljava/lang/String;

    move-result-object v28

    .line 25
    invoke-interface/range {p2 .. p2}, Lcom/fingerprintjs/android/fingerprint/info_providers/j;->c()[Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Lkotlin/collections/f;->G([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v29

    .line 26
    invoke-interface/range {p2 .. p2}, Lcom/fingerprintjs/android/fingerprint/info_providers/j;->e()Ljava/lang/String;

    move-result-object v30

    .line 27
    invoke-interface/range {p2 .. p2}, Lcom/fingerprintjs/android/fingerprint/info_providers/j;->d()Ljava/lang/String;

    move-result-object v31

    .line 28
    invoke-interface/range {p2 .. p2}, Lcom/fingerprintjs/android/fingerprint/info_providers/j;->a()Ljava/lang/String;

    move-result-object v32

    .line 29
    invoke-direct/range {v7 .. v32}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    iput-object v1, v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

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

    const/16 v0, 0x16

    new-array v0, v0, [Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    .line 1
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->i()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 3
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->K()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 4
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->W()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    .line 5
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->X()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 6
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x5

    aput-object v1, v0, v2

    .line 7
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->a()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x6

    aput-object v1, v0, v2

    .line 8
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->g()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x7

    aput-object v1, v0, v2

    .line 9
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->P()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x8

    aput-object v1, v0, v2

    .line 10
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->V()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x9

    aput-object v1, v0, v2

    .line 11
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->c()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xa

    aput-object v1, v0, v2

    .line 12
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->f()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xb

    aput-object v1, v0, v2

    .line 13
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->j()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xc

    aput-object v1, v0, v2

    .line 14
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->l()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xd

    aput-object v1, v0, v2

    .line 15
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->Q()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xe

    aput-object v1, v0, v2

    .line 16
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->S()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xf

    aput-object v1, v0, v2

    .line 17
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->R()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x10

    aput-object v1, v0, v2

    .line 18
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->T()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x11

    aput-object v1, v0, v2

    .line 19
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->L()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x12

    aput-object v1, v0, v2

    .line 20
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->k()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x13

    aput-object v1, v0, v2

    .line 21
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->O()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x14

    aput-object v1, v0, v2

    .line 22
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x15

    aput-object v1, v0, v2

    .line 23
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

    const/16 v0, 0x16

    new-array v0, v0, [Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    .line 1
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->b()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    .line 2
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->i()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x1

    aput-object v1, v0, v2

    .line 3
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->K()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x2

    aput-object v1, v0, v2

    .line 4
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->W()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x3

    aput-object v1, v0, v2

    .line 5
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->X()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x4

    aput-object v1, v0, v2

    .line 6
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->e()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x5

    aput-object v1, v0, v2

    .line 7
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->a()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x6

    aput-object v1, v0, v2

    .line 8
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->g()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/4 v2, 0x7

    aput-object v1, v0, v2

    .line 9
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->V()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x8

    aput-object v1, v0, v2

    .line 10
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->c()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x9

    aput-object v1, v0, v2

    .line 11
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->f()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xa

    aput-object v1, v0, v2

    .line 12
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->j()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xb

    aput-object v1, v0, v2

    .line 13
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->l()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xc

    aput-object v1, v0, v2

    .line 14
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->Q()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xd

    aput-object v1, v0, v2

    .line 15
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->T()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xe

    aput-object v1, v0, v2

    .line 16
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->L()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0xf

    aput-object v1, v0, v2

    .line 17
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->k()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x10

    aput-object v1, v0, v2

    .line 18
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->O()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x11

    aput-object v1, v0, v2

    .line 19
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->d()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x12

    aput-object v1, v0, v2

    .line 20
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->N()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x13

    aput-object v1, v0, v2

    .line 21
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->U()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x14

    aput-object v1, v0, v2

    .line 22
    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->c:Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;

    invoke-virtual {v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/a;->h()Lcom/fingerprintjs/android/fingerprint/signal_providers/a;

    move-result-object v1

    const/16 v2, 0x15

    aput-object v1, v0, v2

    .line 23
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
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->b:Lcom/fingerprintjs/android/fingerprint/j/b/a;

    .line 2
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->d()I

    move-result v1

    const/4 v2, 0x1

    if-eq v1, v2, :cond_1

    const/4 v2, 0x2

    if-eq v1, v2, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->f()Ljava/util/List;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->f()Ljava/util/List;

    move-result-object v1

    invoke-virtual {p0, v1, p1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 5
    :cond_1
    invoke-direct {p0}, Lcom/fingerprintjs/android/fingerprint/signal_providers/g/b;->e()Ljava/util/List;

    move-result-object p1

    sget-object v1, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->UNIQUE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    invoke-virtual {p0, p1, v1}, Lcom/fingerprintjs/android/fingerprint/signal_providers/e;->a(Ljava/util/List;Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;)Ljava/lang/String;

    move-result-object p1

    .line 6
    :goto_0
    invoke-interface {v0, p1}, Lcom/fingerprintjs/android/fingerprint/j/b/a;->a(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

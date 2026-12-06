.class public final Llive/hms/video/e/c;
.super Ljava/lang/Object;
.source "BundleToStatsObserver.kt"


# instance fields
.field private final a:Llive/hms/video/a/g/a;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Llive/hms/video/a/g/a;

    invoke-direct {v0}, Llive/hms/video/a/g/a;-><init>()V

    iput-object v0, p0, Llive/hms/video/e/c;->a:Llive/hms/video/a/g/a;

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/a/d/i;Llive/hms/video/a/g/i;Lkotlin/u/c/l;Lkotlin/u/c/l;Lkotlin/u/c/a;)V
    .locals 48
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/i;",
            "Llive/hms/video/a/g/i;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/lang/String;",
            "+",
            "Llive/hms/video/media/tracks/i;",
            ">;",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/lang/String;",
            "+",
            "Llive/hms/video/sdk/models/l;",
            ">;",
            "Lkotlin/u/c/a<",
            "Llive/hms/video/sdk/models/h;",
            ">;)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p2

    move-object/from16 v2, p3

    move-object/from16 v3, p4

    const-string v4, "bundle"

    move-object/from16 v5, p1

    invoke-static {v5, v4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "hmsStatsObserver"

    invoke-static {v1, v4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "getTrackForId"

    invoke-static {v2, v4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "getRemotePeerForTrackId"

    invoke-static {v3, v4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "getLocalPeer"

    move-object/from16 v6, p5

    invoke-static {v6, v4}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v4, Llive/hms/video/e/m;

    const-wide/16 v8, 0x0

    const/4 v10, 0x0

    const-wide/16 v11, 0x0

    const/4 v13, 0x7

    const/4 v14, 0x0

    move-object v7, v4

    invoke-direct/range {v7 .. v14}, Llive/hms/video/e/m;-><init>(JLjava/util/List;JILkotlin/u/d/g;)V

    .line 2
    new-instance v7, Llive/hms/video/e/m;

    const-wide/16 v16, 0x0

    const/16 v18, 0x0

    const-wide/16 v19, 0x0

    const/16 v21, 0x7

    const/16 v22, 0x0

    move-object v15, v7

    invoke-direct/range {v15 .. v22}, Llive/hms/video/e/m;-><init>(JLjava/util/List;JILkotlin/u/d/g;)V

    .line 3
    new-instance v15, Llive/hms/video/e/s;

    const-wide/16 v9, 0x0

    const/4 v11, 0x0

    const-wide/16 v12, 0x0

    const/4 v14, 0x7

    const/16 v16, 0x0

    move-object v8, v15

    move-object/from16 v17, v15

    move-object/from16 v15, v16

    invoke-direct/range {v8 .. v15}, Llive/hms/video/e/s;-><init>(JLjava/util/List;JILkotlin/u/d/g;)V

    .line 4
    new-instance v8, Llive/hms/video/e/s;

    const/16 v21, 0x0

    const-wide/16 v22, 0x0

    const/16 v24, 0x7

    const/16 v25, 0x0

    move-object/from16 v18, v8

    invoke-direct/range {v18 .. v25}, Llive/hms/video/e/s;-><init>(JLjava/util/List;JILkotlin/u/d/g;)V

    .line 5
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/a/d/i;->a()Ljava/util/Map;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v5

    invoke-interface {v5}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v5

    const-wide/16 v11, 0x0

    const-wide/16 v13, 0x0

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v15

    if-eqz v15, :cond_15

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Ljava/util/Map$Entry;

    .line 6
    invoke-interface {v15}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v16

    move-object/from16 v9, v16

    check-cast v9, Llive/hms/video/a/d/r;

    .line 7
    instance-of v10, v9, Llive/hms/video/a/d/g;

    if-eqz v10, :cond_0

    move-object/from16 p1, v5

    :goto_1
    move-wide/from16 v24, v11

    move-wide/from16 v26, v13

    :goto_2
    move-object/from16 v10, v17

    :goto_3
    move-object/from16 v17, v7

    move-object v7, v8

    move-object v8, v1

    goto/16 :goto_10

    .line 8
    :cond_0
    instance-of v10, v9, Llive/hms/video/a/d/l$a$b;

    const/16 v16, 0x0

    const-wide/16 v20, 0x0

    if-eqz v10, :cond_4

    .line 9
    iget-object v10, v0, Llive/hms/video/e/c;->a:Llive/hms/video/a/g/a;

    move-object/from16 p1, v5

    move-object v5, v9

    check-cast v5, Llive/hms/video/a/d/l;

    invoke-virtual {v10, v5}, Llive/hms/video/a/g/a;->a(Llive/hms/video/a/d/l;)D

    move-result-wide v22

    .line 10
    check-cast v9, Llive/hms/video/a/d/l$a$b;

    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$b;->a()Ljava/math/BigInteger;

    move-result-object v5

    if-nez v5, :cond_1

    move-wide/from16 v24, v20

    goto :goto_4

    :cond_1
    invoke-virtual {v5}, Ljava/math/BigInteger;->longValue()J

    move-result-wide v24

    .line 11
    :goto_4
    new-instance v5, Llive/hms/video/a/g/c;

    .line 12
    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$b;->g()Ljava/lang/Double;

    move-result-object v27

    .line 13
    invoke-static/range {v24 .. v25}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v28

    .line 14
    invoke-static/range {v22 .. v23}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v29

    .line 15
    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$b;->f()Llive/hms/video/media/settings/f;

    move-result-object v30

    .line 16
    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$b;->d()Ljava/lang/Number;

    move-result-object v10

    if-nez v10, :cond_2

    goto :goto_5

    :cond_2
    invoke-virtual {v10}, Ljava/lang/Number;->doubleValue()D

    move-result-wide v31

    invoke-static/range {v31 .. v32}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v16

    :goto_5
    move-object/from16 v31, v16

    move-object/from16 v26, v5

    .line 17
    invoke-direct/range {v26 .. v31}, Llive/hms/video/a/g/c;-><init>(Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;Llive/hms/video/media/settings/f;Ljava/lang/Double;)V

    .line 18
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v10

    invoke-interface {v2, v10}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v10

    check-cast v10, Llive/hms/video/media/tracks/i;

    .line 19
    invoke-interface/range {p5 .. p5}, Lkotlin/u/c/a;->c()Ljava/lang/Object;

    move-result-object v15

    check-cast v15, Llive/hms/video/sdk/models/l;

    .line 20
    invoke-interface {v1, v5, v10, v15}, Llive/hms/video/a/g/i;->c(Llive/hms/video/a/g/c;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    .line 21
    invoke-virtual {v7}, Llive/hms/video/e/m;->a()Ljava/util/List;

    move-result-object v5

    invoke-static/range {v22 .. v23}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v10

    invoke-interface {v5, v10}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 22
    invoke-virtual {v7}, Llive/hms/video/e/m;->b()J

    move-result-wide v15

    add-long v5, v15, v24

    invoke-virtual {v7, v5, v6}, Llive/hms/video/e/m;->d(J)V

    .line 23
    invoke-virtual {v7}, Llive/hms/video/e/m;->c()J

    move-result-wide v5

    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$b;->e()Ljava/lang/Long;

    move-result-object v9

    if-nez v9, :cond_3

    goto :goto_6

    :cond_3
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v20

    :goto_6
    add-long v5, v5, v20

    invoke-virtual {v7, v5, v6}, Llive/hms/video/e/m;->e(J)V

    goto/16 :goto_1

    :cond_4
    move-object/from16 p1, v5

    .line 24
    instance-of v5, v9, Llive/hms/video/a/d/l$a$a;

    if-eqz v5, :cond_8

    .line 25
    iget-object v5, v0, Llive/hms/video/e/c;->a:Llive/hms/video/a/g/a;

    move-object v6, v9

    check-cast v6, Llive/hms/video/a/d/l;

    invoke-virtual {v5, v6}, Llive/hms/video/a/g/a;->a(Llive/hms/video/a/d/l;)D

    move-result-wide v5

    .line 26
    check-cast v9, Llive/hms/video/a/d/l$a$a;

    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$a;->a()Ljava/math/BigInteger;

    move-result-object v10

    if-nez v10, :cond_5

    move-wide/from16 v22, v20

    goto :goto_7

    :cond_5
    invoke-virtual {v10}, Ljava/math/BigInteger;->longValue()J

    move-result-wide v22

    .line 27
    :goto_7
    new-instance v10, Llive/hms/video/a/g/b;

    move-wide/from16 v24, v11

    .line 28
    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$a;->e()Ljava/lang/Double;

    move-result-object v11

    .line 29
    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$a;->a()Ljava/math/BigInteger;

    move-result-object v12

    if-nez v12, :cond_6

    goto :goto_8

    :cond_6
    invoke-virtual {v12}, Ljava/math/BigInteger;->longValue()J

    move-result-wide v26

    invoke-static/range {v26 .. v27}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v16

    :goto_8
    move-wide/from16 v26, v13

    move-object/from16 v12, v16

    .line 30
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v13

    .line 31
    invoke-direct {v10, v11, v12, v13}, Llive/hms/video/a/g/b;-><init>(Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;)V

    .line 32
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v11

    invoke-interface {v2, v11}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v11

    check-cast v11, Llive/hms/video/media/tracks/i;

    .line 33
    invoke-interface/range {p5 .. p5}, Lkotlin/u/c/a;->c()Ljava/lang/Object;

    move-result-object v12

    check-cast v12, Llive/hms/video/sdk/models/l;

    .line 34
    invoke-interface {v1, v10, v11, v12}, Llive/hms/video/a/g/i;->a(Llive/hms/video/a/g/b;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    .line 35
    invoke-virtual {v4}, Llive/hms/video/e/m;->a()Ljava/util/List;

    move-result-object v10

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    invoke-interface {v10, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    invoke-virtual {v4}, Llive/hms/video/e/m;->b()J

    move-result-wide v5

    add-long v5, v5, v22

    invoke-virtual {v4, v5, v6}, Llive/hms/video/e/m;->d(J)V

    .line 37
    invoke-virtual {v4}, Llive/hms/video/e/m;->c()J

    move-result-wide v5

    invoke-virtual {v9}, Llive/hms/video/a/d/l$a$a;->d()Ljava/lang/Long;

    move-result-object v9

    if-nez v9, :cond_7

    goto :goto_9

    :cond_7
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v20

    :goto_9
    add-long v5, v5, v20

    invoke-virtual {v4, v5, v6}, Llive/hms/video/e/m;->e(J)V

    goto/16 :goto_2

    :cond_8
    move-wide/from16 v24, v11

    move-wide/from16 v26, v13

    .line 38
    instance-of v5, v9, Llive/hms/video/a/d/b;

    if-eqz v5, :cond_b

    .line 39
    iget-object v5, v0, Llive/hms/video/e/c;->a:Llive/hms/video/a/g/a;

    move-object v6, v9

    check-cast v6, Llive/hms/video/a/d/l;

    invoke-virtual {v5, v6}, Llive/hms/video/a/g/a;->a(Llive/hms/video/a/d/l;)D

    move-result-wide v5

    .line 40
    check-cast v9, Llive/hms/video/a/d/b;

    invoke-virtual {v9}, Llive/hms/video/a/d/b;->a()Ljava/math/BigInteger;

    move-result-object v10

    if-nez v10, :cond_9

    move-wide/from16 v10, v20

    goto :goto_a

    :cond_9
    invoke-virtual {v10}, Ljava/math/BigInteger;->longValue()J

    move-result-wide v10

    .line 41
    :goto_a
    new-instance v12, Llive/hms/video/a/g/f;

    .line 42
    invoke-virtual {v9}, Llive/hms/video/a/d/b;->d()Ljava/lang/Double;

    move-result-object v29

    .line 43
    invoke-static {v10, v11}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v30

    .line 44
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v31

    .line 45
    invoke-virtual {v9}, Llive/hms/video/a/d/b;->h()Ljava/lang/Long;

    move-result-object v32

    .line 46
    invoke-virtual {v9}, Llive/hms/video/a/d/b;->g()Ljava/lang/Integer;

    move-result-object v33

    move-object/from16 v28, v12

    .line 47
    invoke-direct/range {v28 .. v33}, Llive/hms/video/a/g/f;-><init>(Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;)V

    .line 48
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v13

    invoke-interface {v2, v13}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v13

    check-cast v13, Llive/hms/video/media/tracks/i;

    .line 49
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v14

    invoke-interface {v3, v14}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v14

    check-cast v14, Llive/hms/video/sdk/models/l;

    .line 50
    invoke-interface {v1, v12, v13, v14}, Llive/hms/video/a/g/i;->b(Llive/hms/video/a/g/f;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    .line 51
    invoke-virtual/range {v17 .. v17}, Llive/hms/video/e/s;->b()J

    move-result-wide v12

    add-long/2addr v12, v10

    move-object/from16 v10, v17

    invoke-virtual {v10, v12, v13}, Llive/hms/video/e/s;->d(J)V

    .line 52
    invoke-virtual {v10}, Llive/hms/video/e/s;->a()Ljava/util/List;

    move-result-object v11

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v5

    invoke-interface {v11, v5}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 53
    invoke-virtual {v10}, Llive/hms/video/e/s;->c()J

    move-result-wide v5

    invoke-virtual {v9}, Llive/hms/video/a/d/b;->h()Ljava/lang/Long;

    move-result-object v9

    if-nez v9, :cond_a

    goto :goto_b

    :cond_a
    invoke-virtual {v9}, Ljava/lang/Long;->longValue()J

    move-result-wide v20

    :goto_b
    add-long v5, v5, v20

    invoke-virtual {v10, v5, v6}, Llive/hms/video/e/s;->e(J)V

    goto/16 :goto_3

    :cond_b
    move-object/from16 v10, v17

    .line 54
    instance-of v5, v9, Llive/hms/video/a/d/o;

    if-eqz v5, :cond_f

    .line 55
    iget-object v5, v0, Llive/hms/video/e/c;->a:Llive/hms/video/a/g/a;

    move-object v6, v9

    check-cast v6, Llive/hms/video/a/d/l;

    invoke-virtual {v5, v6}, Llive/hms/video/a/g/a;->a(Llive/hms/video/a/d/l;)D

    move-result-wide v5

    .line 56
    check-cast v9, Llive/hms/video/a/d/o;

    invoke-virtual {v9}, Llive/hms/video/a/d/o;->a()Ljava/math/BigInteger;

    move-result-object v11

    if-nez v11, :cond_c

    move-wide/from16 v11, v20

    goto :goto_c

    :cond_c
    invoke-virtual {v11}, Ljava/math/BigInteger;->longValue()J

    move-result-wide v11

    .line 57
    :goto_c
    invoke-virtual {v9}, Llive/hms/video/a/d/o;->e()Ljava/lang/Long;

    move-result-object v13

    if-eqz v13, :cond_d

    invoke-virtual {v9}, Llive/hms/video/a/d/o;->d()Ljava/lang/Long;

    move-result-object v13

    if-eqz v13, :cond_d

    .line 58
    new-instance v13, Llive/hms/video/media/settings/f;

    invoke-virtual {v9}, Llive/hms/video/a/d/o;->e()Ljava/lang/Long;

    move-result-object v14

    move-object/from16 v17, v7

    move-object/from16 v22, v8

    invoke-virtual {v14}, Ljava/lang/Long;->longValue()J

    move-result-wide v7

    long-to-int v8, v7

    invoke-virtual {v9}, Llive/hms/video/a/d/o;->d()Ljava/lang/Long;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/Long;->longValue()J

    move-result-wide v0

    long-to-int v1, v0

    invoke-direct {v13, v8, v1}, Llive/hms/video/media/settings/f;-><init>(II)V

    move-object/from16 v34, v13

    goto :goto_d

    :cond_d
    move-object/from16 v17, v7

    move-object/from16 v22, v8

    move-object/from16 v34, v16

    .line 59
    :goto_d
    new-instance v0, Llive/hms/video/a/g/g;

    .line 60
    invoke-virtual {v9}, Llive/hms/video/a/d/o;->g()Ljava/lang/Double;

    move-result-object v29

    .line 61
    invoke-static {v11, v12}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v30

    .line 62
    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v31

    .line 63
    invoke-virtual {v9}, Llive/hms/video/a/d/o;->k()Ljava/lang/Long;

    move-result-object v32

    .line 64
    invoke-virtual {v9}, Llive/hms/video/a/d/o;->j()Ljava/lang/Integer;

    move-result-object v33

    .line 65
    invoke-virtual {v9}, Llive/hms/video/a/d/o;->f()Ljava/lang/Double;

    move-result-object v35

    move-object/from16 v28, v0

    .line 66
    invoke-direct/range {v28 .. v35}, Llive/hms/video/a/g/g;-><init>(Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Double;Ljava/lang/Long;Ljava/lang/Integer;Llive/hms/video/media/settings/f;Ljava/lang/Double;)V

    .line 67
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v1

    invoke-interface {v2, v1}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Llive/hms/video/media/tracks/i;

    .line 68
    invoke-interface {v15}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v7

    invoke-interface {v3, v7}, Lkotlin/u/c/l;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v7

    check-cast v7, Llive/hms/video/sdk/models/l;

    move-object/from16 v8, p2

    .line 69
    invoke-interface {v8, v0, v1, v7}, Llive/hms/video/a/g/i;->d(Llive/hms/video/a/g/g;Llive/hms/video/media/tracks/i;Llive/hms/video/sdk/models/l;)V

    .line 70
    invoke-virtual/range {v22 .. v22}, Llive/hms/video/e/s;->b()J

    move-result-wide v0

    add-long/2addr v0, v11

    move-object/from16 v7, v22

    invoke-virtual {v7, v0, v1}, Llive/hms/video/e/s;->d(J)V

    .line 71
    invoke-virtual {v7}, Llive/hms/video/e/s;->a()Ljava/util/List;

    move-result-object v0

    invoke-static {v5, v6}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 72
    invoke-virtual {v7}, Llive/hms/video/e/s;->c()J

    move-result-wide v0

    invoke-virtual {v9}, Llive/hms/video/a/d/o;->k()Ljava/lang/Long;

    move-result-object v5

    if-nez v5, :cond_e

    goto :goto_e

    :cond_e
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v20

    :goto_e
    add-long v0, v0, v20

    invoke-virtual {v7, v0, v1}, Llive/hms/video/e/s;->e(J)V

    goto :goto_10

    :cond_f
    move-object/from16 v17, v7

    move-object v7, v8

    move-object v8, v1

    .line 73
    instance-of v0, v9, Llive/hms/video/a/d/c$a;

    if-eqz v0, :cond_11

    .line 74
    check-cast v9, Llive/hms/video/a/d/c$a;

    invoke-virtual {v9}, Llive/hms/video/a/d/c$a;->b()Ljava/lang/Double;

    move-result-object v0

    if-nez v0, :cond_10

    const-wide/16 v11, 0x0

    goto :goto_11

    :cond_10
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    move-wide v11, v0

    goto :goto_11

    .line 75
    :cond_11
    instance-of v0, v9, Llive/hms/video/a/d/c$b;

    if-eqz v0, :cond_13

    .line 76
    check-cast v9, Llive/hms/video/a/d/c$b;

    invoke-virtual {v9}, Llive/hms/video/a/d/c$b;->b()Ljava/lang/Double;

    move-result-object v0

    if-nez v0, :cond_12

    const-wide/16 v13, 0x0

    goto :goto_f

    :cond_12
    invoke-virtual {v0}, Ljava/lang/Double;->doubleValue()D

    move-result-wide v0

    move-wide v13, v0

    :goto_f
    move-wide/from16 v11, v24

    goto :goto_12

    .line 77
    :cond_13
    sget-boolean v0, Lkotlin/r;->b:Z

    if-nez v0, :cond_14

    :goto_10
    move-wide/from16 v11, v24

    :goto_11
    move-wide/from16 v13, v26

    .line 78
    :goto_12
    new-instance v0, Llive/hms/video/a/g/d;

    .line 79
    invoke-virtual/range {v17 .. v17}, Llive/hms/video/e/m;->b()J

    move-result-wide v21

    .line 80
    invoke-virtual {v7}, Llive/hms/video/e/s;->b()J

    move-result-wide v23

    .line 81
    invoke-virtual {v7}, Llive/hms/video/e/s;->c()J

    move-result-wide v25

    const-wide/16 v27, 0x0

    .line 82
    invoke-virtual/range {v17 .. v17}, Llive/hms/video/e/m;->a()Ljava/util/List;

    move-result-object v1

    .line 83
    invoke-static {v1}, Lkotlin/collections/m;->A(Ljava/lang/Iterable;)D

    move-result-wide v29

    .line 84
    invoke-virtual {v7}, Llive/hms/video/e/s;->a()Ljava/util/List;

    move-result-object v1

    .line 85
    invoke-static {v1}, Lkotlin/collections/m;->A(Ljava/lang/Iterable;)D

    move-result-wide v31

    add-double v5, v13, v11

    const/4 v1, 0x2

    int-to-double v1, v1

    div-double v1, v5, v1

    move-object/from16 v20, v0

    move-wide/from16 v33, v1

    .line 86
    invoke-direct/range {v20 .. v34}, Llive/hms/video/a/g/d;-><init>(JJJJDDD)V

    .line 87
    new-instance v5, Llive/hms/video/a/g/d;

    .line 88
    invoke-virtual {v4}, Llive/hms/video/e/m;->b()J

    move-result-wide v34

    .line 89
    invoke-virtual {v10}, Llive/hms/video/e/s;->b()J

    move-result-wide v36

    .line 90
    invoke-virtual {v10}, Llive/hms/video/e/s;->c()J

    move-result-wide v38

    const-wide/16 v40, 0x0

    .line 91
    invoke-virtual {v4}, Llive/hms/video/e/m;->a()Ljava/util/List;

    move-result-object v6

    invoke-static {v6}, Lkotlin/collections/m;->A(Ljava/lang/Iterable;)D

    move-result-wide v42

    .line 92
    invoke-virtual {v10}, Llive/hms/video/e/s;->a()Ljava/util/List;

    move-result-object v6

    .line 93
    invoke-static {v6}, Lkotlin/collections/m;->A(Ljava/lang/Iterable;)D

    move-result-wide v44

    move-object/from16 v33, v5

    move-wide/from16 v46, v1

    .line 94
    invoke-direct/range {v33 .. v47}, Llive/hms/video/a/g/d;-><init>(JJJJDDD)V

    .line 95
    new-instance v6, Llive/hms/video/a/g/d;

    .line 96
    invoke-virtual {v5}, Llive/hms/video/a/g/d;->b()J

    move-result-wide v15

    invoke-virtual {v0}, Llive/hms/video/a/g/d;->b()J

    move-result-wide v20

    add-long v34, v15, v20

    .line 97
    invoke-virtual {v5}, Llive/hms/video/a/g/d;->a()J

    move-result-wide v15

    invoke-virtual {v0}, Llive/hms/video/a/g/d;->a()J

    move-result-wide v20

    add-long v36, v15, v20

    .line 98
    invoke-virtual {v5}, Llive/hms/video/a/g/d;->d()J

    move-result-wide v15

    invoke-virtual {v0}, Llive/hms/video/a/g/d;->d()J

    move-result-wide v20

    add-long v38, v15, v20

    .line 99
    invoke-virtual {v5}, Llive/hms/video/a/g/d;->c()J

    move-result-wide v15

    invoke-virtual {v0}, Llive/hms/video/a/g/d;->c()J

    move-result-wide v20

    add-long v40, v15, v20

    .line 100
    invoke-virtual {v4}, Llive/hms/video/e/m;->a()Ljava/util/List;

    move-result-object v9

    invoke-virtual/range {v17 .. v17}, Llive/hms/video/e/m;->a()Ljava/util/List;

    move-result-object v15

    invoke-static {v9, v15}, Lkotlin/collections/m;->R(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    .line 101
    invoke-static {v9}, Lkotlin/collections/m;->A(Ljava/lang/Iterable;)D

    move-result-wide v42

    .line 102
    invoke-virtual {v10}, Llive/hms/video/e/s;->a()Ljava/util/List;

    move-result-object v9

    invoke-virtual {v7}, Llive/hms/video/e/s;->a()Ljava/util/List;

    move-result-object v15

    invoke-static {v9, v15}, Lkotlin/collections/m;->R(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v9

    .line 103
    invoke-static {v9}, Lkotlin/collections/m;->A(Ljava/lang/Iterable;)D

    move-result-wide v44

    move-object/from16 v33, v6

    .line 104
    invoke-direct/range {v33 .. v47}, Llive/hms/video/a/g/d;-><init>(JJJJDDD)V

    .line 105
    new-instance v1, Llive/hms/video/a/g/e;

    invoke-direct {v1, v6, v5, v0}, Llive/hms/video/a/g/e;-><init>(Llive/hms/video/a/g/d;Llive/hms/video/a/g/d;Llive/hms/video/a/g/d;)V

    .line 106
    invoke-interface {v8, v1}, Llive/hms/video/a/g/i;->e(Llive/hms/video/a/g/e;)V

    move-object/from16 v0, p0

    move-object/from16 v5, p1

    move-object/from16 v2, p3

    move-object/from16 v6, p5

    move-object v1, v8

    move-object v8, v7

    move-object/from16 v7, v17

    move-object/from16 v17, v10

    goto/16 :goto_0

    .line 107
    :cond_14
    new-instance v0, Ljava/lang/AssertionError;

    const-string v1, "Should not have reached here"

    invoke-direct {v0, v1}, Ljava/lang/AssertionError;-><init>(Ljava/lang/Object;)V

    throw v0

    :cond_15
    return-void
.end method

.class public final Llive/hms/video/sdk/managers/t;
.super Ljava/lang/Object;
.source "UseCaseUpdateHmsRoom.kt"


# instance fields
.field private final a:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "UseCaseUpdateRecordingStreaming"

    .line 2
    iput-object v0, p0, Llive/hms/video/sdk/managers/t;->a:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/sdk/models/k$h;Llive/hms/video/e/p;)Ljava/util/List;
    .locals 24
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/models/k$h;",
            "Llive/hms/video/e/p;",
            ")",
            "Ljava/util/List<",
            "Llive/hms/video/sdk/models/x;",
            ">;"
        }
    .end annotation

    move-object/from16 v0, p0

    const-string v1, "store"

    move-object/from16 v2, p2

    invoke-static {v2, v1}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 2
    invoke-virtual/range {p2 .. p2}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v3

    if-eqz p1, :cond_2d

    if-eqz v3, :cond_2d

    .line 3
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->f()J

    move-result-wide v4

    invoke-static {v4, v5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v3, v4}, Llive/hms/video/sdk/models/q;->v(Ljava/lang/Long;)V

    .line 4
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->c()Llive/hms/video/e/v/a/c;

    move-result-object v4

    if-nez v4, :cond_0

    :goto_0
    const/4 v4, 0x0

    goto :goto_1

    :cond_0
    invoke-virtual {v4}, Llive/hms/video/e/v/a/c;->c()Llive/hms/video/e/v/a/d;

    move-result-object v4

    if-nez v4, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v4}, Llive/hms/video/e/v/a/d;->a()Ljava/lang/Boolean;

    move-result-object v4

    if-nez v4, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    .line 5
    :goto_1
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->c()Llive/hms/video/e/v/a/c;

    move-result-object v6

    if-nez v6, :cond_3

    :goto_2
    const/4 v6, 0x0

    goto :goto_3

    :cond_3
    invoke-virtual {v6}, Llive/hms/video/e/v/a/c;->a()Llive/hms/video/e/v/a/a;

    move-result-object v6

    if-nez v6, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v6}, Llive/hms/video/e/v/a/a;->a()Ljava/lang/Boolean;

    move-result-object v6

    if-nez v6, :cond_5

    goto :goto_2

    :cond_5
    invoke-virtual {v6}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v6

    .line 6
    :goto_3
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->g()Llive/hms/video/sdk/models/k$y;

    move-result-object v7

    if-nez v7, :cond_6

    :goto_4
    const/4 v7, 0x0

    goto :goto_5

    :cond_6
    invoke-virtual {v7}, Llive/hms/video/sdk/models/k$y;->b()Llive/hms/video/sdk/models/k$u;

    move-result-object v7

    if-nez v7, :cond_7

    goto :goto_4

    :cond_7
    invoke-virtual {v7}, Llive/hms/video/sdk/models/k$u;->a()Z

    move-result v7

    .line 7
    :goto_5
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->g()Llive/hms/video/sdk/models/k$y;

    move-result-object v8

    if-nez v8, :cond_8

    :goto_6
    const/4 v8, 0x0

    goto :goto_7

    :cond_8
    invoke-virtual {v8}, Llive/hms/video/sdk/models/k$y;->a()Llive/hms/video/sdk/models/k$f;

    move-result-object v8

    if-nez v8, :cond_9

    goto :goto_6

    :cond_9
    invoke-virtual {v8}, Llive/hms/video/sdk/models/k$f;->a()Z

    move-result v8

    .line 8
    :goto_7
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->c()Llive/hms/video/e/v/a/c;

    move-result-object v9

    if-nez v9, :cond_a

    :goto_8
    const/4 v9, 0x0

    goto :goto_9

    :cond_a
    invoke-virtual {v9}, Llive/hms/video/e/v/a/c;->b()Llive/hms/video/e/v/a/b;

    move-result-object v9

    if-nez v9, :cond_b

    goto :goto_8

    :cond_b
    invoke-virtual {v9}, Llive/hms/video/e/v/a/b;->a()Ljava/lang/Boolean;

    move-result-object v9

    if-nez v9, :cond_c

    goto :goto_8

    :cond_c
    invoke-virtual {v9}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v9

    .line 9
    :goto_9
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->g()Llive/hms/video/sdk/models/k$y;

    move-result-object v10

    if-nez v10, :cond_d

    :goto_a
    const/4 v10, 0x0

    goto :goto_b

    :cond_d
    invoke-virtual {v10}, Llive/hms/video/sdk/models/k$y;->a()Llive/hms/video/sdk/models/k$f;

    move-result-object v10

    if-nez v10, :cond_e

    goto :goto_a

    :cond_e
    invoke-virtual {v10}, Llive/hms/video/sdk/models/k$f;->b()Ljava/util/ArrayList;

    move-result-object v10

    .line 10
    :goto_b
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->a()Ljava/lang/String;

    move-result-object v12

    .line 11
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->b()I

    move-result v13

    .line 12
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->d()Ljava/lang/String;

    move-result-object v14

    .line 13
    invoke-virtual {v3}, Llive/hms/video/sdk/models/q;->a()Llive/hms/video/sdk/models/a;

    move-result-object v15

    const/4 v5, 0x1

    if-nez v15, :cond_10

    :cond_f
    const/4 v15, 0x0

    goto :goto_c

    :cond_10
    invoke-virtual {v15}, Llive/hms/video/sdk/models/a;->b()Z

    move-result v15

    if-ne v15, v5, :cond_f

    const/4 v15, 0x1

    .line 14
    :goto_c
    invoke-virtual {v3}, Llive/hms/video/sdk/models/q;->i()Llive/hms/video/sdk/models/r;

    move-result-object v17

    if-nez v17, :cond_12

    :cond_11
    const/4 v11, 0x0

    goto :goto_d

    :cond_12
    invoke-virtual/range {v17 .. v17}, Llive/hms/video/sdk/models/r;->b()Z

    move-result v11

    if-ne v11, v5, :cond_11

    const/4 v11, 0x1

    .line 15
    :goto_d
    invoke-virtual {v3}, Llive/hms/video/sdk/models/q;->j()Llive/hms/video/sdk/models/s;

    move-result-object v17

    if-nez v17, :cond_14

    :cond_13
    const/4 v2, 0x0

    goto :goto_e

    :cond_14
    invoke-virtual/range {v17 .. v17}, Llive/hms/video/sdk/models/s;->b()Z

    move-result v2

    if-ne v2, v5, :cond_13

    const/4 v2, 0x1

    .line 16
    :goto_e
    invoke-virtual {v3}, Llive/hms/video/sdk/models/q;->c()Llive/hms/video/sdk/models/e;

    move-result-object v17

    move/from16 v18, v9

    if-nez v17, :cond_16

    :cond_15
    const/4 v5, 0x0

    goto :goto_f

    :cond_16
    invoke-virtual/range {v17 .. v17}, Llive/hms/video/sdk/models/e;->a()Z

    move-result v9

    if-ne v9, v5, :cond_15

    .line 17
    :goto_f
    invoke-virtual {v3}, Llive/hms/video/sdk/models/q;->b()Llive/hms/video/sdk/models/v;

    move-result-object v9

    if-nez v9, :cond_17

    move/from16 v16, v13

    const/4 v9, 0x0

    goto :goto_10

    :cond_17
    invoke-virtual {v9}, Llive/hms/video/sdk/models/v;->b()Ljava/lang/Boolean;

    move-result-object v9

    move/from16 v16, v13

    sget-object v13, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {v9, v13}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v9

    .line 18
    :goto_10
    invoke-virtual {v3}, Llive/hms/video/sdk/models/q;->e()Ljava/lang/String;

    move-result-object v13

    move/from16 v17, v9

    .line 19
    invoke-virtual {v3}, Llive/hms/video/sdk/models/q;->f()I

    move-result v9

    move/from16 v19, v9

    .line 20
    invoke-virtual {v3}, Llive/hms/video/sdk/models/q;->h()Ljava/lang/String;

    move-result-object v9

    move-object/from16 v20, v12

    .line 21
    new-instance v12, Llive/hms/video/sdk/models/r;

    .line 22
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->g()Llive/hms/video/sdk/models/k$y;

    move-result-object v21

    if-nez v21, :cond_18

    :goto_11
    move-object/from16 v22, v13

    const/4 v13, 0x0

    goto :goto_12

    :cond_18
    invoke-virtual/range {v21 .. v21}, Llive/hms/video/sdk/models/k$y;->b()Llive/hms/video/sdk/models/k$u;

    move-result-object v21

    if-nez v21, :cond_19

    goto :goto_11

    :cond_19
    invoke-virtual/range {v21 .. v21}, Llive/hms/video/sdk/models/k$u;->b()Ljava/lang/Long;

    move-result-object v21

    move-object/from16 v22, v13

    move-object/from16 v13, v21

    .line 23
    :goto_12
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->g()Llive/hms/video/sdk/models/k$y;

    move-result-object v21

    if-nez v21, :cond_1a

    :goto_13
    move-object/from16 v23, v9

    move-object/from16 v21, v14

    const/4 v9, 0x0

    :goto_14
    const/4 v14, 0x0

    goto :goto_15

    :cond_1a
    invoke-virtual/range {v21 .. v21}, Llive/hms/video/sdk/models/k$y;->b()Llive/hms/video/sdk/models/k$u;

    move-result-object v21

    if-nez v21, :cond_1b

    goto :goto_13

    :cond_1b
    invoke-virtual/range {v21 .. v21}, Llive/hms/video/sdk/models/k$u;->c()Ljava/lang/Long;

    move-result-object v21

    move-object/from16 v23, v9

    move-object/from16 v9, v21

    move-object/from16 v21, v14

    goto :goto_14

    .line 24
    :goto_15
    invoke-direct {v12, v7, v14, v13, v9}, Llive/hms/video/sdk/models/r;-><init>(ZLlive/hms/video/error/HMSException;Ljava/lang/Long;Ljava/lang/Long;)V

    invoke-virtual {v3, v12}, Llive/hms/video/sdk/models/q;->s(Llive/hms/video/sdk/models/r;)V

    .line 25
    new-instance v9, Llive/hms/video/sdk/models/a;

    .line 26
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->c()Llive/hms/video/e/v/a/c;

    move-result-object v12

    if-nez v12, :cond_1c

    :goto_16
    const/4 v14, 0x0

    goto :goto_17

    :cond_1c
    invoke-virtual {v12}, Llive/hms/video/e/v/a/c;->a()Llive/hms/video/e/v/a/a;

    move-result-object v12

    if-nez v12, :cond_1d

    goto :goto_16

    :cond_1d
    invoke-virtual {v12}, Llive/hms/video/e/v/a/a;->b()Ljava/lang/Long;

    move-result-object v14

    .line 27
    :goto_17
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->c()Llive/hms/video/e/v/a/c;

    move-result-object v12

    if-nez v12, :cond_1e

    :goto_18
    const/4 v12, 0x0

    :goto_19
    const/4 v13, 0x0

    goto :goto_1a

    :cond_1e
    invoke-virtual {v12}, Llive/hms/video/e/v/a/c;->a()Llive/hms/video/e/v/a/a;

    move-result-object v12

    if-nez v12, :cond_1f

    goto :goto_18

    :cond_1f
    invoke-virtual {v12}, Llive/hms/video/e/v/a/a;->c()Ljava/lang/Long;

    move-result-object v12

    goto :goto_19

    .line 28
    :goto_1a
    invoke-direct {v9, v6, v13, v14, v12}, Llive/hms/video/sdk/models/a;-><init>(ZLlive/hms/video/error/HMSException;Ljava/lang/Long;Ljava/lang/Long;)V

    invoke-virtual {v3, v9}, Llive/hms/video/sdk/models/q;->m(Llive/hms/video/sdk/models/a;)V

    .line 29
    new-instance v9, Llive/hms/video/sdk/models/s;

    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->c()Llive/hms/video/e/v/a/c;

    move-result-object v12

    if-nez v12, :cond_20

    :goto_1b
    move-object v14, v13

    goto :goto_1c

    :cond_20
    invoke-virtual {v12}, Llive/hms/video/e/v/a/c;->c()Llive/hms/video/e/v/a/d;

    move-result-object v12

    if-nez v12, :cond_21

    goto :goto_1b

    :cond_21
    invoke-virtual {v12}, Llive/hms/video/e/v/a/d;->b()Ljava/lang/Long;

    move-result-object v14

    :goto_1c
    invoke-direct {v9, v4, v13, v14}, Llive/hms/video/sdk/models/s;-><init>(ZLlive/hms/video/error/HMSException;Ljava/lang/Long;)V

    .line 30
    invoke-virtual {v3, v9}, Llive/hms/video/sdk/models/q;->t(Llive/hms/video/sdk/models/s;)V

    .line 31
    new-instance v9, Llive/hms/video/sdk/models/e;

    invoke-direct {v9, v8, v10}, Llive/hms/video/sdk/models/e;-><init>(ZLjava/util/ArrayList;)V

    invoke-virtual {v3, v9}, Llive/hms/video/sdk/models/q;->o(Llive/hms/video/sdk/models/e;)V

    .line 32
    new-instance v9, Llive/hms/video/sdk/models/v;

    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->c()Llive/hms/video/e/v/a/c;

    move-result-object v10

    if-nez v10, :cond_22

    goto :goto_1d

    :cond_22
    invoke-virtual {v10}, Llive/hms/video/e/v/a/c;->b()Llive/hms/video/e/v/a/b;

    move-result-object v10

    move-object v13, v10

    :goto_1d
    invoke-direct {v9, v13}, Llive/hms/video/sdk/models/v;-><init>(Llive/hms/video/e/v/a/b;)V

    invoke-virtual {v3, v9}, Llive/hms/video/sdk/models/q;->n(Llive/hms/video/sdk/models/v;)V

    .line 33
    invoke-virtual/range {p1 .. p1}, Llive/hms/video/sdk/models/k$h;->e()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v3, v9}, Llive/hms/video/sdk/models/q;->u(Ljava/lang/String;)V

    .line 34
    sget-object v3, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v9, v0, Llive/hms/video/sdk/managers/t;->a:Ljava/lang/String;

    const-string v10, "Set room values"

    invoke-virtual {v3, v9, v10}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    if-eq v15, v6, :cond_23

    .line 35
    new-instance v3, Llive/hms/video/sdk/models/x$g;

    sget-object v6, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->BROWSER_RECORDING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v3, v6}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_23
    if-eq v2, v4, :cond_24

    .line 36
    new-instance v2, Llive/hms/video/sdk/models/x$g;

    sget-object v3, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->SERVER_RECORDING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v2, v3}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_24
    if-eq v11, v7, :cond_25

    .line 37
    new-instance v2, Llive/hms/video/sdk/models/x$g;

    sget-object v3, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->RTMP_STREAMING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v2, v3}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_25
    if-eq v5, v8, :cond_26

    .line 38
    new-instance v2, Llive/hms/video/sdk/models/x$g;

    sget-object v3, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->HLS_STREAMING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v2, v3}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_26
    move-object/from16 v2, v21

    move-object/from16 v3, v23

    .line 39
    invoke-static {v3, v2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_28

    .line 40
    new-instance v3, Llive/hms/video/sdk/models/x$g;

    sget-object v4, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->ROOM_ID_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v3, v4}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 41
    invoke-virtual/range {p2 .. p2}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v3

    if-nez v3, :cond_27

    goto :goto_1e

    :cond_27
    invoke-virtual {v3, v2}, Llive/hms/video/sdk/models/q;->r(Ljava/lang/String;)V

    :cond_28
    :goto_1e
    move-object/from16 v2, v20

    move-object/from16 v3, v22

    .line 42
    invoke-static {v3, v2}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_2a

    .line 43
    new-instance v3, Llive/hms/video/sdk/models/x$g;

    sget-object v4, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->ROOM_NAME_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v3, v4}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 44
    invoke-virtual/range {p2 .. p2}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v3

    if-nez v3, :cond_29

    goto :goto_1f

    :cond_29
    invoke-virtual {v3, v2}, Llive/hms/video/sdk/models/q;->p(Ljava/lang/String;)V

    :cond_2a
    :goto_1f
    move/from16 v2, v16

    move/from16 v3, v19

    if-eq v3, v2, :cond_2c

    .line 45
    new-instance v3, Llive/hms/video/sdk/models/x$g;

    sget-object v4, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->ROOM_PEER_COUNT_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v3, v4}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 46
    invoke-virtual/range {p2 .. p2}, Llive/hms/video/e/p;->A()Llive/hms/video/sdk/models/q;

    move-result-object v3

    if-nez v3, :cond_2b

    goto :goto_20

    :cond_2b
    invoke-virtual {v3, v2}, Llive/hms/video/sdk/models/q;->q(I)V

    :cond_2c
    :goto_20
    move/from16 v9, v17

    move/from16 v5, v18

    if-eq v9, v5, :cond_2e

    .line 47
    new-instance v2, Llive/hms/video/sdk/models/x$g;

    sget-object v3, Llive/hms/video/sdk/models/enums/HMSRoomUpdate;->HLS_RECORDING_STATE_UPDATED:Llive/hms/video/sdk/models/enums/HMSRoomUpdate;

    invoke-direct {v2, v3}, Llive/hms/video/sdk/models/x$g;-><init>(Llive/hms/video/sdk/models/enums/HMSRoomUpdate;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    goto :goto_21

    .line 48
    :cond_2d
    sget-object v2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v3, v0, Llive/hms/video/sdk/managers/t;->a:Ljava/lang/String;

    const-string v4, "Did NOT room values"

    invoke-virtual {v2, v3, v4}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2e
    :goto_21
    return-object v1
.end method

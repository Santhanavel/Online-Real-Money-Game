.class Lcom/clevertap/android/sdk/m;
.super Ljava/lang/Object;
.source "CleverTapFactory.java"


# direct methods
.method static a(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/t;
    .locals 26

    move-object/from16 v14, p0

    .line 1
    new-instance v15, Lcom/clevertap/android/sdk/t;

    invoke-direct {v15, v14}, Lcom/clevertap/android/sdk/t;-><init>(Landroid/content/Context;)V

    .line 2
    new-instance v13, Lcom/clevertap/android/sdk/s;

    invoke-direct {v13}, Lcom/clevertap/android/sdk/s;-><init>()V

    .line 3
    invoke-virtual {v15, v13}, Lcom/clevertap/android/sdk/t;->y(Lcom/clevertap/android/sdk/s;)V

    .line 4
    new-instance v12, Lcom/clevertap/android/sdk/validation/Validator;

    invoke-direct {v12}, Lcom/clevertap/android/sdk/validation/Validator;-><init>()V

    .line 5
    new-instance v11, Lcom/clevertap/android/sdk/validation/d;

    invoke-direct {v11}, Lcom/clevertap/android/sdk/validation/d;-><init>()V

    .line 6
    invoke-virtual {v15, v11}, Lcom/clevertap/android/sdk/t;->K(Lcom/clevertap/android/sdk/validation/d;)V

    .line 7
    new-instance v10, Lcom/clevertap/android/sdk/j;

    invoke-direct {v10}, Lcom/clevertap/android/sdk/j;-><init>()V

    .line 8
    invoke-virtual {v15, v10}, Lcom/clevertap/android/sdk/t;->u(Lcom/clevertap/android/sdk/j;)V

    .line 9
    new-instance v9, Lcom/clevertap/android/sdk/task/e;

    invoke-direct {v9}, Lcom/clevertap/android/sdk/task/e;-><init>()V

    .line 10
    invoke-virtual {v15, v9}, Lcom/clevertap/android/sdk/t;->G(Lcom/clevertap/android/sdk/task/e;)V

    .line 11
    new-instance v8, Lcom/clevertap/android/sdk/n;

    move-object/from16 v0, p1

    invoke-direct {v8, v0}, Lcom/clevertap/android/sdk/n;-><init>(Lcom/clevertap/android/sdk/n;)V

    .line 12
    invoke-virtual {v15, v8}, Lcom/clevertap/android/sdk/t;->w(Lcom/clevertap/android/sdk/n;)V

    .line 13
    new-instance v7, Lcom/clevertap/android/sdk/events/c;

    invoke-direct {v7, v14, v8, v13}, Lcom/clevertap/android/sdk/events/c;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/s;)V

    .line 14
    invoke-virtual {v15, v7}, Lcom/clevertap/android/sdk/t;->B(Lcom/clevertap/android/sdk/events/c;)V

    .line 15
    new-instance v6, Lcom/clevertap/android/sdk/b0;

    invoke-direct {v6, v14, v8}, Lcom/clevertap/android/sdk/b0;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V

    .line 16
    invoke-virtual {v15, v6}, Lcom/clevertap/android/sdk/t;->D(Lcom/clevertap/android/sdk/b0;)V

    .line 17
    new-instance v5, Lcom/clevertap/android/sdk/u;

    move-object/from16 v0, p2

    invoke-direct {v5, v14, v8, v0, v13}, Lcom/clevertap/android/sdk/u;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;Lcom/clevertap/android/sdk/s;)V

    .line 18
    invoke-virtual {v15, v5}, Lcom/clevertap/android/sdk/t;->A(Lcom/clevertap/android/sdk/u;)V

    .line 19
    new-instance v4, Lcom/clevertap/android/sdk/l;

    invoke-direct {v4, v8, v5}, Lcom/clevertap/android/sdk/l;-><init>(Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;)V

    .line 20
    invoke-virtual {v15, v4}, Lcom/clevertap/android/sdk/t;->v(Lcom/clevertap/android/sdk/d;)V

    .line 21
    new-instance v3, Lcom/clevertap/android/sdk/f0;

    invoke-direct {v3, v8, v13, v12, v6}, Lcom/clevertap/android/sdk/f0;-><init>(Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/validation/Validator;Lcom/clevertap/android/sdk/b0;)V

    .line 22
    invoke-virtual {v15, v3}, Lcom/clevertap/android/sdk/t;->J(Lcom/clevertap/android/sdk/f0;)V

    .line 23
    new-instance v2, Lcom/clevertap/android/sdk/db/b;

    invoke-direct {v2, v8, v10}, Lcom/clevertap/android/sdk/db/b;-><init>(Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/j;)V

    .line 24
    invoke-virtual {v15, v2}, Lcom/clevertap/android/sdk/t;->z(Lcom/clevertap/android/sdk/db/a;)V

    .line 25
    new-instance v1, Lcom/clevertap/android/sdk/r;

    move-object v0, v1

    move-object/from16 v16, v12

    move-object v12, v1

    move-object/from16 v1, p0

    move-object/from16 v17, v2

    move-object v2, v8

    move-object/from16 v18, v3

    move-object v3, v10

    move-object/from16 v19, v4

    move-object/from16 v20, v5

    move-object/from16 v21, v6

    move-object/from16 v6, v17

    invoke-direct/range {v0 .. v6}, Lcom/clevertap/android/sdk/r;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/db/a;)V

    .line 26
    invoke-virtual {v15, v12}, Lcom/clevertap/android/sdk/t;->x(Lcom/clevertap/android/sdk/r;)V

    .line 27
    invoke-static {v8}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->a()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v0

    .line 28
    new-instance v1, Lcom/clevertap/android/sdk/m$a;

    invoke-direct {v1, v15, v12, v8, v14}, Lcom/clevertap/android/sdk/m$a;-><init>(Lcom/clevertap/android/sdk/t;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/n;Landroid/content/Context;)V

    const-string v2, "initFCManager"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    .line 29
    new-instance v6, Lcom/clevertap/android/sdk/n0/b;

    move-object v0, v6

    move-object/from16 v1, p0

    move-object v2, v8

    move-object/from16 v3, v20

    move-object v4, v13

    move-object v5, v11

    move-object v14, v6

    move-object v6, v12

    move-object/from16 v22, v7

    move-object/from16 v7, v17

    move-object/from16 p1, v8

    move-object/from16 v8, v19

    move-object/from16 v23, v9

    move-object v9, v10

    move-object/from16 v24, v10

    move-object/from16 v10, v16

    move-object/from16 v25, v11

    move-object/from16 v11, v21

    invoke-direct/range {v0 .. v11}, Lcom/clevertap/android/sdk/n0/b;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/validation/d;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/db/a;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/validation/Validator;Lcom/clevertap/android/sdk/b0;)V

    .line 30
    invoke-virtual {v15, v14}, Lcom/clevertap/android/sdk/t;->H(Lcom/clevertap/android/sdk/n0/a;)V

    .line 31
    new-instance v11, Lcom/clevertap/android/sdk/events/d;

    move-object v0, v11

    move-object/from16 v1, v17

    move-object/from16 v2, p0

    move-object/from16 v3, p1

    move-object/from16 v4, v22

    move-object/from16 v5, v18

    move-object/from16 v6, v19

    move-object/from16 v7, v23

    move-object/from16 v8, v20

    move-object/from16 v9, v25

    move-object v10, v14

    move-object v14, v11

    move-object v11, v13

    move-object/from16 v22, v12

    move-object/from16 v12, v24

    move-object/from16 p2, v13

    move-object/from16 v13, v21

    invoke-direct/range {v0 .. v13}, Lcom/clevertap/android/sdk/events/d;-><init>(Lcom/clevertap/android/sdk/db/a;Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/events/c;Lcom/clevertap/android/sdk/f0;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/task/e;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;Lcom/clevertap/android/sdk/n0/b;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/b0;)V

    .line 32
    invoke-virtual {v15, v14}, Lcom/clevertap/android/sdk/t;->t(Lcom/clevertap/android/sdk/events/a;)V

    .line 33
    new-instance v12, Lcom/clevertap/android/sdk/AnalyticsManager;

    move-object v0, v12

    move-object/from16 v1, p0

    move-object/from16 v2, p1

    move-object v3, v14

    move-object/from16 v4, v16

    move-object/from16 v5, v25

    move-object/from16 v6, p2

    move-object/from16 v7, v21

    move-object/from16 v9, v19

    move-object/from16 v10, v22

    move-object/from16 v11, v24

    invoke-direct/range {v0 .. v11}, Lcom/clevertap/android/sdk/AnalyticsManager;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/events/a;Lcom/clevertap/android/sdk/validation/Validator;Lcom/clevertap/android/sdk/validation/d;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/b0;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/j;)V

    .line 34
    invoke-virtual {v15, v12}, Lcom/clevertap/android/sdk/t;->s(Lcom/clevertap/android/sdk/AnalyticsManager;)V

    .line 35
    new-instance v8, Lcom/clevertap/android/sdk/inapp/InAppController;

    move-object v0, v8

    move-object/from16 v3, v23

    move-object/from16 v4, v22

    move-object/from16 v5, v19

    move-object v6, v12

    move-object/from16 v7, p2

    invoke-direct/range {v0 .. v7}, Lcom/clevertap/android/sdk/inapp/InAppController;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/task/e;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/AnalyticsManager;Lcom/clevertap/android/sdk/s;)V

    .line 36
    invoke-virtual {v15, v8}, Lcom/clevertap/android/sdk/t;->C(Lcom/clevertap/android/sdk/inapp/InAppController;)V

    .line 37
    invoke-virtual {v15}, Lcom/clevertap/android/sdk/t;->g()Lcom/clevertap/android/sdk/r;

    move-result-object v0

    invoke-virtual {v0, v8}, Lcom/clevertap/android/sdk/r;->o(Lcom/clevertap/android/sdk/inapp/InAppController;)V

    .line 38
    invoke-static/range {p1 .. p1}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object v0

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/task/b;->a()Lcom/clevertap/android/sdk/task/Task;

    move-result-object v7

    .line 39
    new-instance v9, Lcom/clevertap/android/sdk/m$b;

    move-object v0, v9

    move-object/from16 v2, v22

    move-object/from16 v3, p1

    move-object/from16 v4, v20

    invoke-direct/range {v0 .. v6}, Lcom/clevertap/android/sdk/m$b;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/AnalyticsManager;)V

    const-string v0, "initFeatureFlags"

    invoke-virtual {v7, v0, v9}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    .line 40
    new-instance v0, Lcom/clevertap/android/sdk/c0;

    move-object/from16 v10, p0

    move-object/from16 v13, p1

    move-object/from16 v11, p2

    invoke-direct {v0, v10, v13, v11, v14}, Lcom/clevertap/android/sdk/c0;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/events/a;)V

    .line 41
    invoke-virtual {v15, v0}, Lcom/clevertap/android/sdk/t;->E(Lcom/clevertap/android/sdk/e;)V

    move-object/from16 v0, p0

    move-object v1, v13

    move-object/from16 v2, v17

    move-object/from16 v3, v25

    move-object v4, v12

    move-object/from16 v5, v22

    .line 42
    invoke-static/range {v0 .. v5}, Lcom/clevertap/android/sdk/pushnotification/k;->M(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/db/a;Lcom/clevertap/android/sdk/validation/d;Lcom/clevertap/android/sdk/AnalyticsManager;Lcom/clevertap/android/sdk/r;)Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v6

    .line 43
    invoke-virtual {v15, v6}, Lcom/clevertap/android/sdk/t;->I(Lcom/clevertap/android/sdk/pushnotification/k;)V

    .line 44
    new-instance v9, Lcom/clevertap/android/sdk/a;

    move-object v0, v9

    move-object/from16 v1, p0

    move-object v2, v13

    move-object v3, v12

    move-object v4, v11

    move-object/from16 v5, v18

    move-object/from16 v7, v19

    move-object v10, v9

    move-object v9, v14

    invoke-direct/range {v0 .. v9}, Lcom/clevertap/android/sdk/a;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/AnalyticsManager;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/f0;Lcom/clevertap/android/sdk/pushnotification/k;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/inapp/InAppController;Lcom/clevertap/android/sdk/events/a;)V

    .line 45
    invoke-virtual {v15, v10}, Lcom/clevertap/android/sdk/t;->r(Lcom/clevertap/android/sdk/a;)V

    .line 46
    new-instance v10, Lcom/clevertap/android/sdk/m0/f;

    move-object v0, v10

    move-object/from16 v3, v20

    move-object/from16 v4, v25

    move-object v5, v14

    move-object v6, v12

    move-object v7, v11

    move-object/from16 v8, v22

    move-object/from16 v9, v18

    move-object v14, v10

    move-object/from16 v10, v21

    move-object/from16 v11, v19

    move-object/from16 v12, v17

    move-object/from16 v13, v24

    invoke-direct/range {v0 .. v13}, Lcom/clevertap/android/sdk/m0/f;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;Lcom/clevertap/android/sdk/events/a;Lcom/clevertap/android/sdk/AnalyticsManager;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/f0;Lcom/clevertap/android/sdk/b0;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/db/b;Lcom/clevertap/android/sdk/j;)V

    .line 47
    invoke-virtual {v15, v14}, Lcom/clevertap/android/sdk/t;->F(Lcom/clevertap/android/sdk/m0/f;)V

    return-object v15
.end method

.method static b(Landroid/content/Context;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/AnalyticsManager;)V
    .locals 5

    .line 1
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ":async_deviceID"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Initializing Feature Flags with device Id = "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 2
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 3
    invoke-virtual {v0, v1, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 5
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p0

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Feature Flag is not enabled for this instance"

    invoke-virtual {p0, p1, p2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 6
    :cond_0
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object p3

    .line 7
    invoke-static {p0, p3, p2, p4, p5}, Lcom/clevertap/android/sdk/k0/b;->a(Landroid/content/Context;Ljava/lang/String;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/c;)Lcom/clevertap/android/sdk/k0/a;

    move-result-object p0

    invoke-virtual {p1, p0}, Lcom/clevertap/android/sdk/r;->l(Lcom/clevertap/android/sdk/k0/a;)V

    .line 8
    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p0

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "Feature Flags initialized"

    invoke-virtual {p0, p1, p2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.class public Lcom/clevertap/android/sdk/n0/b;
.super Lcom/clevertap/android/sdk/n0/a;
.source "NetworkManager.java"


# static fields
.field private static n:Ljavax/net/ssl/SSLSocketFactory;

.field private static o:Ljavax/net/ssl/SSLContext;


# instance fields
.field private final a:Lcom/clevertap/android/sdk/d;

.field private b:Lcom/clevertap/android/sdk/o0/c;

.field private final c:Lcom/clevertap/android/sdk/n;

.field private final d:Landroid/content/Context;

.field private final e:Lcom/clevertap/android/sdk/r;

.field private final f:Lcom/clevertap/android/sdk/s;

.field private g:I

.field private final h:Lcom/clevertap/android/sdk/db/a;

.field private final i:Lcom/clevertap/android/sdk/u;

.field private final j:Lcom/clevertap/android/sdk/d0;

.field private k:I

.field private final l:Lcom/clevertap/android/sdk/validation/d;

.field private m:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/validation/d;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/db/a;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/validation/Validator;Lcom/clevertap/android/sdk/b0;)V
    .locals 17

    move-object/from16 v6, p0

    move-object/from16 v14, p2

    move-object/from16 v15, p3

    move-object/from16 v0, p4

    move-object/from16 v5, p6

    move-object/from16 v4, p8

    .line 1
    invoke-direct/range {p0 .. p0}, Lcom/clevertap/android/sdk/n0/a;-><init>()V

    const/4 v3, 0x0

    .line 2
    iput v3, v6, Lcom/clevertap/android/sdk/n0/b;->g:I

    .line 3
    iput v3, v6, Lcom/clevertap/android/sdk/n0/b;->k:I

    .line 4
    iput v3, v6, Lcom/clevertap/android/sdk/n0/b;->m:I

    move-object/from16 v2, p1

    .line 5
    iput-object v2, v6, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    .line 6
    iput-object v14, v6, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    .line 7
    iput-object v15, v6, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    .line 8
    iput-object v4, v6, Lcom/clevertap/android/sdk/n0/b;->a:Lcom/clevertap/android/sdk/d;

    .line 9
    invoke-virtual/range {p2 .. p2}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v1

    iput-object v1, v6, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    .line 10
    iput-object v0, v6, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    move-object/from16 v1, p5

    .line 11
    iput-object v1, v6, Lcom/clevertap/android/sdk/n0/b;->l:Lcom/clevertap/android/sdk/validation/d;

    .line 12
    iput-object v5, v6, Lcom/clevertap/android/sdk/n0/b;->e:Lcom/clevertap/android/sdk/r;

    move-object/from16 v1, p7

    .line 13
    iput-object v1, v6, Lcom/clevertap/android/sdk/n0/b;->h:Lcom/clevertap/android/sdk/db/a;

    .line 14
    new-instance v7, Lcom/clevertap/android/sdk/o0/e;

    invoke-direct {v7}, Lcom/clevertap/android/sdk/o0/e;-><init>()V

    .line 15
    new-instance v8, Lcom/clevertap/android/sdk/o0/i;

    invoke-direct {v8, v7, v14, v4}, Lcom/clevertap/android/sdk/o0/i;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/d;)V

    .line 16
    new-instance v7, Lcom/clevertap/android/sdk/o0/m;

    invoke-direct {v7, v8, v14, v0, v5}, Lcom/clevertap/android/sdk/o0/m;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/r;)V

    .line 17
    new-instance v0, Lcom/clevertap/android/sdk/o0/h;

    invoke-direct {v0, v7, v14, v5}, Lcom/clevertap/android/sdk/o0/h;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/r;)V

    .line 18
    new-instance v8, Lcom/clevertap/android/sdk/o0/g;

    invoke-direct {v8, v0, v14, v4, v5}, Lcom/clevertap/android/sdk/o0/g;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/r;)V

    .line 19
    new-instance v16, Lcom/clevertap/android/sdk/o0/n;

    move-object/from16 v7, v16

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v11, p7

    move-object/from16 v12, p8

    move-object/from16 v13, p6

    invoke-direct/range {v7 .. v13}, Lcom/clevertap/android/sdk/o0/n;-><init>(Lcom/clevertap/android/sdk/o0/c;Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/db/a;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/r;)V

    .line 20
    new-instance v7, Lcom/clevertap/android/sdk/o0/k;

    move-object v0, v7

    move-object/from16 v1, v16

    move-object/from16 v2, p2

    const/4 v8, 0x0

    move-object/from16 v3, p9

    move-object v9, v5

    invoke-direct/range {v0 .. v5}, Lcom/clevertap/android/sdk/o0/k;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/j;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/r;)V

    .line 21
    new-instance v1, Lcom/clevertap/android/sdk/o0/f;

    invoke-direct {v1, v7, v14}, Lcom/clevertap/android/sdk/o0/f;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;)V

    .line 22
    new-instance v7, Lcom/clevertap/android/sdk/o0/a;

    move-object v0, v7

    move-object/from16 v3, p0

    move-object/from16 v4, p10

    invoke-direct/range {v0 .. v5}, Lcom/clevertap/android/sdk/o0/a;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/n0/b;Lcom/clevertap/android/sdk/validation/Validator;Lcom/clevertap/android/sdk/r;)V

    .line 23
    new-instance v0, Lcom/clevertap/android/sdk/o0/l;

    invoke-direct {v0, v7, v14, v15, v6}, Lcom/clevertap/android/sdk/o0/l;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/n0/b;)V

    .line 24
    new-instance v1, Lcom/clevertap/android/sdk/o0/j;

    invoke-direct {v1, v0, v14, v9, v8}, Lcom/clevertap/android/sdk/o0/j;-><init>(Lcom/clevertap/android/sdk/o0/c;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/r;Z)V

    .line 25
    new-instance v0, Lcom/clevertap/android/sdk/o0/b;

    move-object/from16 p4, v0

    move-object/from16 p5, p1

    move-object/from16 p6, p2

    move-object/from16 p7, p3

    move-object/from16 p8, p0

    move-object/from16 p9, p11

    move-object/from16 p10, v1

    invoke-direct/range {p4 .. p10}, Lcom/clevertap/android/sdk/o0/b;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/n0/b;Lcom/clevertap/android/sdk/b0;Lcom/clevertap/android/sdk/o0/c;)V

    .line 26
    invoke-virtual {v6, v0}, Lcom/clevertap/android/sdk/n0/b;->C(Lcom/clevertap/android/sdk/o0/c;)V

    return-void
.end method

.method private I(Landroid/content/Context;Z)V
    .locals 5

    const-string v0, "comms_mtd"

    if-eqz p2, :cond_0

    .line 1
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    const-wide/16 v3, 0x3e8

    div-long/2addr v1, v3

    long-to-int p2, v1

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {v1, v0}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, p2}, Lcom/clevertap/android/sdk/g0;->o(Landroid/content/Context;Ljava/lang/String;I)V

    const/4 p2, 0x0

    .line 3
    invoke-virtual {p0, p1, p2}, Lcom/clevertap/android/sdk/n0/b;->D(Landroid/content/Context;Ljava/lang/String;)V

    .line 4
    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {p2}, Lcom/clevertap/android/sdk/task/a;->a(Lcom/clevertap/android/sdk/n;)Lcom/clevertap/android/sdk/task/b;

    move-result-object p2

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/task/b;->c()Lcom/clevertap/android/sdk/task/Task;

    move-result-object p2

    .line 5
    new-instance v0, Lcom/clevertap/android/sdk/n0/b$a;

    invoke-direct {v0, p0, p1}, Lcom/clevertap/android/sdk/n0/b$a;-><init>(Lcom/clevertap/android/sdk/n0/b;Landroid/content/Context;)V

    const-string p1, "CommsManager#setMuted"

    invoke-virtual {p2, p1, v0}, Lcom/clevertap/android/sdk/task/Task;->d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    goto :goto_0

    .line 6
    :cond_0
    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-static {p2, v0}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    const/4 v0, 0x0

    invoke-static {p1, p2, v0}, Lcom/clevertap/android/sdk/g0;->o(Landroid/content/Context;Ljava/lang/String;I)V

    :goto_0
    return-void
.end method

.method static synthetic e(Lcom/clevertap/android/sdk/n0/b;)Lcom/clevertap/android/sdk/db/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/n0/b;->h:Lcom/clevertap/android/sdk/db/a;

    return-object p0
.end method

.method private g()Lorg/json/JSONObject;
    .locals 8

    const/4 v0, 0x0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n0/b;->r()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_0

    return-object v0

    .line 2
    :cond_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    invoke-static {v2, v1}, Lcom/clevertap/android/sdk/g0;->h(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object v2

    invoke-interface {v2}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Map;->isEmpty()Z

    move-result v2

    if-nez v2, :cond_1

    .line 3
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    invoke-static {v2, v1}, Lcom/clevertap/android/sdk/g0;->h(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object v2

    goto :goto_0

    .line 4
    :cond_1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/n0/b;->q()Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v1, v2}, Lcom/clevertap/android/sdk/n0/b;->y(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object v2

    .line 5
    :goto_0
    invoke-interface {v2}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    move-result-object v2

    .line 6
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v3

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    .line 7
    :cond_2
    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_3

    .line 8
    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/util/Map$Entry;

    .line 9
    invoke-interface {v4}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 10
    instance-of v5, v4, Ljava/lang/Number;

    if-eqz v5, :cond_2

    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    const/4 v5, -0x1

    if-ne v4, v5, :cond_2

    .line 11
    invoke-interface {v3}, Ljava/util/Iterator;->remove()V

    goto :goto_1

    .line 12
    :cond_3
    new-instance v3, Lorg/json/JSONObject;

    invoke-direct {v3, v2}, Lorg/json/JSONObject;-><init>(Ljava/util/Map;)V

    .line 13
    iget-object v4, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v5, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Fetched ARP for namespace key: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, " values: "

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    .line 15
    invoke-virtual {v4, v5, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    return-object v3

    :catchall_0
    move-exception v1

    .line 16
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v4, "Failed to construct ARP object"

    invoke-virtual {v2, v3, v4, v1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-object v0
.end method

.method private n()J
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_i"

    const/4 v3, 0x0

    const-string v4, "IJ"

    invoke-static {v0, v1, v2, v3, v4}, Lcom/clevertap/android/sdk/g0;->f(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;ILjava/lang/String;)J

    move-result-wide v0

    return-wide v0
.end method

.method private o()J
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_j"

    const/4 v3, 0x0

    const-string v4, "IJ"

    invoke-static {v0, v1, v2, v3, v4}, Lcom/clevertap/android/sdk/g0;->f(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;ILjava/lang/String;)J

    move-result-wide v0

    return-wide v0
.end method

.method private q()Ljava/lang/String;
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Old ARP Key = ARP:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ARP:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private static s(Ljavax/net/ssl/SSLContext;)Ljavax/net/ssl/SSLSocketFactory;
    .locals 1

    if-nez p0, :cond_0

    const/4 p0, 0x0

    return-object p0

    .line 1
    :cond_0
    sget-object v0, Lcom/clevertap/android/sdk/n0/b;->n:Ljavax/net/ssl/SSLSocketFactory;

    if-nez v0, :cond_1

    .line 2
    :try_start_0
    invoke-virtual {p0}, Ljavax/net/ssl/SSLContext;->getSocketFactory()Ljavax/net/ssl/SSLSocketFactory;

    move-result-object p0

    sput-object p0, Lcom/clevertap/android/sdk/n0/b;->n:Ljavax/net/ssl/SSLSocketFactory;

    const-string p0, "Pinning SSL session to DigiCertGlobalRoot CA certificate"

    .line 3
    invoke-static {p0}, Lcom/clevertap/android/sdk/d0;->a(Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p0

    const-string v0, "Issue in pinning SSL,"

    .line 4
    invoke-static {v0, p0}, Lcom/clevertap/android/sdk/d0;->d(Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 5
    :cond_1
    :goto_0
    sget-object p0, Lcom/clevertap/android/sdk/n0/b;->n:Ljavax/net/ssl/SSLSocketFactory;

    return-object p0
.end method

.method private static declared-synchronized t()Ljavax/net/ssl/SSLContext;
    .locals 2

    const-class v0, Lcom/clevertap/android/sdk/n0/b;

    monitor-enter v0

    .line 1
    :try_start_0
    sget-object v1, Lcom/clevertap/android/sdk/n0/b;->o:Ljavax/net/ssl/SSLContext;

    if-nez v1, :cond_0

    .line 2
    new-instance v1, Lcom/clevertap/android/sdk/n0/c;

    invoke-direct {v1}, Lcom/clevertap/android/sdk/n0/c;-><init>()V

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n0/c;->a()Ljavax/net/ssl/SSLContext;

    move-result-object v1

    sput-object v1, Lcom/clevertap/android/sdk/n0/b;->o:Ljavax/net/ssl/SSLContext;

    .line 3
    :cond_0
    sget-object v1, Lcom/clevertap/android/sdk/n0/b;->o:Ljavax/net/ssl/SSLContext;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    monitor-exit v0

    throw v1
.end method

.method public static x(Landroid/content/Context;)Z
    .locals 2

    const/4 v0, 0x1

    :try_start_0
    const-string v1, "connectivity"

    .line 1
    invoke-virtual {p0, v1}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/net/ConnectivityManager;

    if-nez p0, :cond_0

    return v0

    .line 2
    :cond_0
    invoke-virtual {p0}, Landroid/net/ConnectivityManager;->getActiveNetworkInfo()Landroid/net/NetworkInfo;

    move-result-object p0

    if-eqz p0, :cond_1

    .line 3
    invoke-virtual {p0}, Landroid/net/NetworkInfo;->isConnected()Z

    move-result p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz p0, :cond_1

    goto :goto_0

    :cond_1
    const/4 v0, 0x0

    :catchall_0
    :goto_0
    return v0
.end method

.method private y(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences;
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    invoke-static {v0, p2}, Lcom/clevertap/android/sdk/g0;->h(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p2

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    invoke-static {v0, p1}, Lcom/clevertap/android/sdk/g0;->h(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object v0

    .line 3
    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v1

    .line 4
    invoke-interface {p2}, Landroid/content/SharedPreferences;->getAll()Ljava/util/Map;

    move-result-object v2

    .line 5
    invoke-interface {v2}, Ljava/util/Map;->entrySet()Ljava/util/Set;

    move-result-object v2

    invoke-interface {v2}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_0
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/util/Map$Entry;

    .line 6
    invoke-interface {v3}, Ljava/util/Map$Entry;->getValue()Ljava/lang/Object;

    move-result-object v4

    .line 7
    instance-of v5, v4, Ljava/lang/Number;

    if-eqz v5, :cond_0

    .line 8
    check-cast v4, Ljava/lang/Number;

    invoke-virtual {v4}, Ljava/lang/Number;->intValue()I

    move-result v4

    .line 9
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putInt(Ljava/lang/String;I)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 10
    :cond_0
    instance-of v5, v4, Ljava/lang/String;

    const-string v6, "ARP update for key "

    if-eqz v5, :cond_2

    .line 11
    check-cast v4, Ljava/lang/String;

    invoke-virtual {v4}, Ljava/lang/String;->length()I

    move-result v5

    const/16 v7, 0x64

    if-ge v5, v7, :cond_1

    .line 12
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putString(Ljava/lang/String;Ljava/lang/String;)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 13
    :cond_1
    iget-object v4, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v5, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 14
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " rejected (string value too long)"

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 15
    invoke-virtual {v4, v5, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 16
    :cond_2
    instance-of v5, v4, Ljava/lang/Boolean;

    if-eqz v5, :cond_3

    .line 17
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    check-cast v4, Ljava/lang/Boolean;

    invoke-virtual {v4}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v4

    invoke-interface {v1, v3, v4}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    goto :goto_0

    .line 18
    :cond_3
    iget-object v4, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v5, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v7, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 19
    invoke-interface {v3}, Ljava/util/Map$Entry;->getKey()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " rejected (invalid data type)"

    invoke-virtual {v7, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    .line 20
    invoke-virtual {v4, v5, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_0

    .line 21
    :cond_4
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Completed ARP update for namespace key: "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, ""

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v2, v3, p1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 22
    invoke-static {v1}, Lcom/clevertap/android/sdk/g0;->l(Landroid/content/SharedPreferences$Editor;)V

    .line 23
    invoke-interface {p2}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->clear()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    invoke-interface {p1}, Landroid/content/SharedPreferences$Editor;->apply()V

    return-object v0
.end method


# virtual methods
.method A(Landroid/content/Context;Ljavax/net/ssl/HttpsURLConnection;)Z
    .locals 5

    const-string v0, "X-WZRK-MUTE"

    .line 1
    invoke-virtual {p2, v0}, Ljavax/net/ssl/HttpsURLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-lez v3, :cond_1

    const-string v3, "true"

    .line 3
    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 4
    invoke-direct {p0, p1, v2}, Lcom/clevertap/android/sdk/n0/b;->I(Landroid/content/Context;Z)V

    return v1

    .line 5
    :cond_0
    invoke-direct {p0, p1, v1}, Lcom/clevertap/android/sdk/n0/b;->I(Landroid/content/Context;Z)V

    :cond_1
    const-string v0, "X-WZRK-RD"

    .line 6
    invoke-virtual {p2, v0}, Ljavax/net/ssl/HttpsURLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 7
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Getting domain from header - "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    if-eqz v0, :cond_4

    .line 8
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/String;->length()I

    move-result v3

    if-nez v3, :cond_2

    goto :goto_0

    :cond_2
    const-string v3, "X-WZRK-SPIKY-RD"

    .line 9
    invoke-virtual {p2, v3}, Ljavax/net/ssl/HttpsURLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    .line 10
    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Getting spiky domain from header - "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    .line 11
    invoke-direct {p0, p1, v1}, Lcom/clevertap/android/sdk/n0/b;->I(Landroid/content/Context;Z)V

    .line 12
    invoke-virtual {p0, p1, v0}, Lcom/clevertap/android/sdk/n0/b;->D(Landroid/content/Context;Ljava/lang/String;)V

    .line 13
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Setting spiky domain from header as -"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    if-nez p2, :cond_3

    .line 14
    invoke-virtual {p0, p1, v0}, Lcom/clevertap/android/sdk/n0/b;->K(Landroid/content/Context;Ljava/lang/String;)V

    goto :goto_0

    .line 15
    :cond_3
    invoke-virtual {p0, p1, p2}, Lcom/clevertap/android/sdk/n0/b;->K(Landroid/content/Context;Ljava/lang/String;)V

    :cond_4
    :goto_0
    return v2
.end method

.method B(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;Lorg/json/JSONArray;)Z
    .locals 9

    const/4 v0, 0x0

    if-eqz p3, :cond_d

    .line 1
    invoke-virtual {p3}, Lorg/json/JSONArray;->length()I

    move-result v1

    if-gtz v1, :cond_0

    goto/16 :goto_2

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    .line 3
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string p3, "CleverTap Id not finalized, unable to send queue"

    invoke-virtual {p1, p2, p3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return v0

    :cond_1
    const/4 v1, 0x0

    const/4 v2, 0x1

    .line 4
    :try_start_0
    invoke-virtual {p0, v0, p2}, Lcom/clevertap/android/sdk/n0/b;->l(ZLcom/clevertap/android/sdk/events/EventGroup;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_2

    .line 5
    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    const-string v3, "Problem configuring queue endpoint, unable to send queue"

    invoke-virtual {p2, p3, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return v0

    .line 6
    :cond_2
    invoke-virtual {p0, p2}, Lcom/clevertap/android/sdk/n0/b;->f(Ljava/lang/String;)Ljavax/net/ssl/HttpsURLConnection;

    move-result-object v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_4

    .line 7
    :try_start_1
    invoke-virtual {p0, p1, p3}, Lcom/clevertap/android/sdk/n0/b;->w(Landroid/content/Context;Lorg/json/JSONArray;)Ljava/lang/String;

    move-result-object v4

    if-nez v4, :cond_4

    .line 8
    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    const-string v1, "Problem configuring queue request, unable to send queue"

    invoke-virtual {p2, p3, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_3

    if-eqz v3, :cond_3

    .line 9
    :try_start_2
    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 10
    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->disconnect()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catchall_0
    :cond_3
    return v0

    .line 11
    :cond_4
    :try_start_3
    iget-object v5, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v6, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v6}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Send queue contains "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p3}, Lorg/json/JSONArray;->length()I

    move-result p3

    invoke-virtual {v7, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string p3, " items: "

    invoke-virtual {v7, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {v5, v6, p3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    iget-object p3, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v5, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v5

    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Sending queue to: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, v5, p2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-virtual {v3, v2}, Ljavax/net/ssl/HttpsURLConnection;->setDoOutput(Z)V

    .line 14
    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->getOutputStream()Ljava/io/OutputStream;

    move-result-object p2

    const-string p3, "UTF-8"

    invoke-virtual {v4, p3}, Ljava/lang/String;->getBytes(Ljava/lang/String;)[B

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/io/OutputStream;->write([B)V

    .line 15
    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->getResponseCode()I

    move-result p2

    const/16 p3, 0xc8

    if-ne p2, p3, :cond_a

    const-string p2, "X-WZRK-RD"

    .line 16
    invoke-virtual {v3, p2}, Ljavax/net/ssl/HttpsURLConnection;->getHeaderField(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_6

    .line 17
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/String;->length()I

    move-result p3

    if-lez p3, :cond_6

    .line 18
    invoke-virtual {p0, p2}, Lcom/clevertap/android/sdk/n0/b;->u(Ljava/lang/String;)Z

    move-result p3

    if-eqz p3, :cond_6

    .line 19
    invoke-virtual {p0, p1, p2}, Lcom/clevertap/android/sdk/n0/b;->D(Landroid/content/Context;Ljava/lang/String;)V

    .line 20
    iget-object p3, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "The domain has changed to "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, ". The request will be retried shortly."

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p3, v1, p2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_3

    if-eqz v3, :cond_5

    .line 21
    :try_start_4
    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 22
    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->disconnect()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    :catchall_1
    :cond_5
    return v0

    .line 23
    :cond_6
    :try_start_5
    invoke-virtual {p0, p1, v3}, Lcom/clevertap/android/sdk/n0/b;->A(Landroid/content/Context;Ljavax/net/ssl/HttpsURLConnection;)Z

    move-result p2

    if-eqz p2, :cond_8

    .line 24
    new-instance p2, Ljava/io/BufferedReader;

    new-instance p3, Ljava/io/InputStreamReader;

    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v4

    const-string v5, "utf-8"

    invoke-direct {p3, v4, v5}, Ljava/io/InputStreamReader;-><init>(Ljava/io/InputStream;Ljava/lang/String;)V

    invoke-direct {p2, p3}, Ljava/io/BufferedReader;-><init>(Ljava/io/Reader;)V

    .line 25
    new-instance p3, Ljava/lang/StringBuilder;

    invoke-direct {p3}, Ljava/lang/StringBuilder;-><init>()V

    .line 26
    :goto_0
    invoke-virtual {p2}, Ljava/io/BufferedReader;->readLine()Ljava/lang/String;

    move-result-object v4

    if-eqz v4, :cond_7

    .line 27
    invoke-virtual {p3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 28
    :cond_7
    invoke-virtual {p3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    .line 29
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n0/b;->h()Lcom/clevertap/android/sdk/o0/c;

    move-result-object p3

    iget-object v4, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    invoke-virtual {p3, v1, p2, v4}, Lcom/clevertap/android/sdk/o0/c;->a(Lorg/json/JSONObject;Ljava/lang/String;Landroid/content/Context;)V

    .line 30
    :cond_8
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n0/b;->i()I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/clevertap/android/sdk/n0/b;->H(I)V

    .line 31
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n0/b;->i()I

    move-result p2

    invoke-virtual {p0, p2}, Lcom/clevertap/android/sdk/n0/b;->E(I)V

    .line 32
    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    const-string v1, "Queue sent successfully"

    invoke-virtual {p2, p3, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    iput v0, p0, Lcom/clevertap/android/sdk/n0/b;->m:I

    .line 34
    iput v0, p0, Lcom/clevertap/android/sdk/n0/b;->k:I
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_3

    if-eqz v3, :cond_9

    .line 35
    :try_start_6
    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 36
    invoke-virtual {v3}, Ljavax/net/ssl/HttpsURLConnection;->disconnect()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_2

    :catchall_2
    :cond_9
    return v2

    .line 37
    :cond_a
    :try_start_7
    new-instance p3, Ljava/io/IOException;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Response code is not 200. It is "

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p3, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p3
    :try_end_7
    .catchall {:try_start_7 .. :try_end_7} :catchall_3

    :catchall_3
    move-exception p2

    move-object v1, v3

    goto :goto_1

    :catchall_4
    move-exception p2

    .line 38
    :goto_1
    :try_start_8
    iget-object p3, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v4, "An exception occurred while sending the queue, will retry: "

    invoke-virtual {p3, v3, v4, p2}, Lcom/clevertap/android/sdk/d0;->g(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 39
    iget p2, p0, Lcom/clevertap/android/sdk/n0/b;->m:I

    add-int/2addr p2, v2

    iput p2, p0, Lcom/clevertap/android/sdk/n0/b;->m:I

    .line 40
    iget p2, p0, Lcom/clevertap/android/sdk/n0/b;->k:I

    add-int/2addr p2, v2

    iput p2, p0, Lcom/clevertap/android/sdk/n0/b;->k:I

    .line 41
    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->a:Lcom/clevertap/android/sdk/d;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/d;->c()Lcom/clevertap/android/sdk/v;

    move-result-object p2

    invoke-interface {p2, p1}, Lcom/clevertap/android/sdk/v;->a(Landroid/content/Context;)V
    :try_end_8
    .catchall {:try_start_8 .. :try_end_8} :catchall_6

    if-eqz v1, :cond_b

    .line 42
    :try_start_9
    invoke-virtual {v1}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 43
    invoke-virtual {v1}, Ljavax/net/ssl/HttpsURLConnection;->disconnect()V
    :try_end_9
    .catchall {:try_start_9 .. :try_end_9} :catchall_5

    :catchall_5
    :cond_b
    return v0

    :catchall_6
    move-exception p1

    if-eqz v1, :cond_c

    .line 44
    :try_start_a
    invoke-virtual {v1}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p2

    invoke-virtual {p2}, Ljava/io/InputStream;->close()V

    .line 45
    invoke-virtual {v1}, Ljavax/net/ssl/HttpsURLConnection;->disconnect()V
    :try_end_a
    .catchall {:try_start_a .. :try_end_a} :catchall_7

    .line 46
    :catchall_7
    :cond_c
    throw p1

    :cond_d
    :goto_2
    return v0
.end method

.method C(Lcom/clevertap/android/sdk/o0/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->b:Lcom/clevertap/android/sdk/o0/c;

    return-void
.end method

.method D(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Setting domain to "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v1, "comms_dmn"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, p2}, Lcom/clevertap/android/sdk/g0;->q(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method E(I)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n0/b;->m()I

    move-result v0

    if-lez v0, :cond_0

    return-void

    .line 2
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_first_ts"

    invoke-static {v1, v2}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lcom/clevertap/android/sdk/g0;->o(Landroid/content/Context;Ljava/lang/String;I)V

    return-void
.end method

.method public F(Landroid/content/Context;J)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CommitPrefEdits"
        }
    .end annotation

    const-string v0, "IJ"

    .line 1
    invoke-static {p1, v0}, Lcom/clevertap/android/sdk/g0;->h(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 2
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v1, "comms_i"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0, p2, p3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 4
    invoke-static {p1}, Lcom/clevertap/android/sdk/g0;->l(Landroid/content/SharedPreferences$Editor;)V

    return-void
.end method

.method public G(Landroid/content/Context;J)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "CommitPrefEdits"
        }
    .end annotation

    const-string v0, "IJ"

    .line 1
    invoke-static {p1, v0}, Lcom/clevertap/android/sdk/g0;->h(Landroid/content/Context;Ljava/lang/String;)Landroid/content/SharedPreferences;

    move-result-object p1

    .line 2
    invoke-interface {p1}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v1, "comms_j"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1, v0, p2, p3}, Landroid/content/SharedPreferences$Editor;->putLong(Ljava/lang/String;J)Landroid/content/SharedPreferences$Editor;

    .line 4
    invoke-static {p1}, Lcom/clevertap/android/sdk/g0;->l(Landroid/content/SharedPreferences$Editor;)V

    return-void
.end method

.method H(I)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_last_ts"

    invoke-static {v1, v2}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lcom/clevertap/android/sdk/g0;->o(Landroid/content/Context;Ljava/lang/String;I)V

    return-void
.end method

.method J(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/clevertap/android/sdk/n0/b;->m:I

    return-void
.end method

.method K(Landroid/content/Context;Ljava/lang/String;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Setting spiky domain to "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v1, "comms_dmn_spiky"

    invoke-static {v0, v1}, Lcom/clevertap/android/sdk/g0;->t(Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0, p2}, Lcom/clevertap/android/sdk/g0;->q(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public a(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;)V
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object v0

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    .line 2
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Somebody has invoked me to send the queue to CleverTap servers"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    const/4 v1, 0x1

    :goto_0
    if-eqz v1, :cond_4

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->h:Lcom/clevertap/android/sdk/db/a;

    const/16 v2, 0x32

    invoke-virtual {v1, p1, v2, v0, p2}, Lcom/clevertap/android/sdk/db/a;->b(Landroid/content/Context;ILcom/clevertap/android/sdk/db/c;Lcom/clevertap/android/sdk/events/EventGroup;)Lcom/clevertap/android/sdk/db/c;

    move-result-object v0

    const-string v1, "No events in the queue, failing"

    if-eqz v0, :cond_3

    .line 4
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/db/c;->d()Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v2

    if-eqz v2, :cond_0

    goto :goto_2

    .line 5
    :cond_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/db/c;->a()Lorg/json/JSONArray;

    move-result-object v2

    if-eqz v2, :cond_2

    .line 6
    invoke-virtual {v2}, Lorg/json/JSONArray;->length()I

    move-result v3

    if-gtz v3, :cond_1

    goto :goto_1

    .line 7
    :cond_1
    invoke-virtual {p0, p1, p2, v2}, Lcom/clevertap/android/sdk/n0/b;->B(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;Lorg/json/JSONArray;)Z

    move-result v1

    goto :goto_0

    .line 8
    :cond_2
    :goto_1
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_3

    .line 9
    :cond_3
    :goto_2
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/n;->m()Lcom/clevertap/android/sdk/d0;

    move-result-object p1

    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    :goto_3
    return-void
.end method

.method public b()I
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Network retry #"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v3, p0, Lcom/clevertap/android/sdk/n0/b;->k:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget v0, p0, Lcom/clevertap/android/sdk/n0/b;->k:I

    const/16 v1, 0xa

    const/16 v2, 0x3e8

    if-ge v0, v1, :cond_0

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Failure count is "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v4, p0, Lcom/clevertap/android/sdk/n0/b;->k:I

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v4, ". Setting delay frequency to 1s"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return v2

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->e()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v3, "Setting delay frequency to 1s"

    invoke-virtual {v0, v1, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return v2

    .line 6
    :cond_1
    new-instance v0, Ljava/security/SecureRandom;

    invoke-direct {v0}, Ljava/security/SecureRandom;-><init>()V

    .line 7
    invoke-virtual {v0, v1}, Ljava/security/SecureRandom;->nextInt(I)I

    move-result v0

    add-int/lit8 v0, v0, 0x1

    mul-int/lit16 v0, v0, 0x3e8

    add-int/lit8 v0, v0, 0x0

    const v1, 0x927c0

    const-string v3, "Setting delay frequency to "

    if-ge v0, v1, :cond_2

    .line 8
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return v0

    .line 9
    :cond_2
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v3}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V

    return v2
.end method

.method public c(Lcom/clevertap/android/sdk/events/EventGroup;Ljava/lang/Runnable;)V
    .locals 2

    const/4 v0, 0x0

    .line 1
    iput v0, p0, Lcom/clevertap/android/sdk/n0/b;->m:I

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-virtual {p0, v0, v1}, Lcom/clevertap/android/sdk/n0/b;->D(Landroid/content/Context;Ljava/lang/String;)V

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    invoke-virtual {p0, v0, p1, p2}, Lcom/clevertap/android/sdk/n0/b;->z(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;Ljava/lang/Runnable;)V

    return-void
.end method

.method public d(Lcom/clevertap/android/sdk/events/EventGroup;)Z
    .locals 1

    .line 1
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/n0/b;->k(Lcom/clevertap/android/sdk/events/EventGroup;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 2
    iget p1, p0, Lcom/clevertap/android/sdk/n0/b;->m:I

    const/4 v0, 0x5

    if-le p1, v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method f(Ljava/lang/String;)Ljavax/net/ssl/HttpsURLConnection;
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 2
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p1

    invoke-static {p1}, Lcom/google/firebase/perf/network/FirebasePerfUrlConnection;->instrument(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/net/URLConnection;

    check-cast p1, Ljavax/net/ssl/HttpsURLConnection;

    const/16 v0, 0x2710

    .line 3
    invoke-virtual {p1, v0}, Ljavax/net/ssl/HttpsURLConnection;->setConnectTimeout(I)V

    .line 4
    invoke-virtual {p1, v0}, Ljavax/net/ssl/HttpsURLConnection;->setReadTimeout(I)V

    const-string v0, "Content-Type"

    const-string v1, "application/json; charset=utf-8"

    .line 5
    invoke-virtual {p1, v0, v1}, Ljavax/net/ssl/HttpsURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "X-CleverTap-Account-ID"

    invoke-virtual {p1, v1, v0}, Ljavax/net/ssl/HttpsURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->f()Ljava/lang/String;

    move-result-object v0

    const-string v1, "X-CleverTap-Token"

    invoke-virtual {p1, v1, v0}, Ljavax/net/ssl/HttpsURLConnection;->setRequestProperty(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 8
    invoke-virtual {p1, v0}, Ljavax/net/ssl/HttpsURLConnection;->setInstanceFollowRedirects(Z)V

    .line 9
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->v()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 10
    invoke-static {}, Lcom/clevertap/android/sdk/n0/b;->t()Ljavax/net/ssl/SSLContext;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 11
    invoke-static {v0}, Lcom/clevertap/android/sdk/n0/b;->s(Ljavax/net/ssl/SSLContext;)Ljavax/net/ssl/SSLSocketFactory;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljavax/net/ssl/HttpsURLConnection;->setSSLSocketFactory(Ljavax/net/ssl/SSLSocketFactory;)V

    :cond_0
    return-object p1
.end method

.method h()Lcom/clevertap/android/sdk/o0/c;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->b:Lcom/clevertap/android/sdk/o0/c;

    return-object v0
.end method

.method i()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/n0/b;->g:I

    return v0
.end method

.method j(ZLcom/clevertap/android/sdk/events/EventGroup;)Ljava/lang/String;
    .locals 1

    .line 1
    invoke-virtual {p0, p2}, Lcom/clevertap/android/sdk/n0/b;->k(Lcom/clevertap/android/sdk/events/EventGroup;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_1

    .line 2
    invoke-virtual {p2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    if-eqz v0, :cond_2

    if-nez p1, :cond_2

    const/4 p1, 0x0

    return-object p1

    :cond_2
    if-eqz v0, :cond_3

    const-string p1, "wzrkt.com/hello"

    goto :goto_2

    .line 3
    :cond_3
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, "/a1"

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_2
    return-object p1
.end method

.method k(Lcom/clevertap/android/sdk/events/EventGroup;)Ljava/lang/String;
    .locals 4

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->e()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 2
    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/String;->length()I

    move-result v1

    if-lez v1, :cond_1

    const/4 v1, 0x0

    .line 3
    invoke-virtual {p0, v1}, Lcom/clevertap/android/sdk/n0/b;->J(I)V

    .line 4
    sget-object v1, Lcom/clevertap/android/sdk/events/EventGroup;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {p1, v1}, Ljava/lang/Enum;->equals(Ljava/lang/Object;)Z

    move-result v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v2, "wzrkt.com"

    const-string v3, "."

    if-eqz v1, :cond_0

    .line 5
    :try_start_1
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p1, Lcom/clevertap/android/sdk/events/EventGroup;->httpResource:Ljava/lang/String;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 6
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    return-object p1

    :catchall_0
    nop

    .line 7
    :cond_1
    sget-object v0, Lcom/clevertap/android/sdk/events/EventGroup;->PUSH_NOTIFICATION_VIEWED:Lcom/clevertap/android/sdk/events/EventGroup;

    invoke-virtual {p1, v0}, Ljava/lang/Enum;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_2

    .line 8
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_dmn_spiky"

    invoke-static {p1, v1, v2, v0}, Lcom/clevertap/android/sdk/g0;->k(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 9
    :cond_2
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_dmn"

    invoke-static {p1, v1, v2, v0}, Lcom/clevertap/android/sdk/g0;->k(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method l(ZLcom/clevertap/android/sdk/events/EventGroup;)Ljava/lang/String;
    .locals 4

    .line 1
    invoke-virtual {p0, p1, p2}, Lcom/clevertap/android/sdk/n0/b;->j(ZLcom/clevertap/android/sdk/events/EventGroup;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x0

    if-nez p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string v1, "Unable to configure endpoint, domain is null"

    invoke-virtual {p1, p2, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    .line 3
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    if-nez v1, :cond_1

    .line 4
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string v1, "Unable to configure endpoint, accountID is null"

    invoke-virtual {p1, p2, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0

    .line 5
    :cond_1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "https://"

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "?os=Android&t="

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/u;->N()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 6
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "&z="

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 7
    invoke-virtual {p0, p2}, Lcom/clevertap/android/sdk/n0/b;->d(Lcom/clevertap/android/sdk/events/EventGroup;)Z

    move-result p2

    if-eqz p2, :cond_2

    return-object p1

    .line 8
    :cond_2
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    const-wide/16 v2, 0x3e8

    div-long/2addr v0, v2

    long-to-int p2, v0

    iput p2, p0, Lcom/clevertap/android/sdk/n0/b;->g:I

    .line 9
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, "&ts="

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n0/b;->i()I

    move-result p1

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method m()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_first_ts"

    const/4 v3, 0x0

    invoke-static {v0, v1, v2, v3}, Lcom/clevertap/android/sdk/g0;->d(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method p()I
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_last_ts"

    const/4 v3, 0x0

    invoke-static {v0, v1, v2, v3}, Lcom/clevertap/android/sdk/g0;->d(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;I)I

    move-result v0

    return v0
.end method

.method public r()Ljava/lang/String;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    return-object v0

    .line 2
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "New ARP Key = ARP:"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v4, ":"

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v5}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v3, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "ARP:"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method u(Ljava/lang/String;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    const-string v2, "comms_dmn"

    const/4 v3, 0x0

    invoke-static {v0, v1, v2, v3}, Lcom/clevertap/android/sdk/g0;->k(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    xor-int/lit8 p1, p1, 0x1

    return p1
.end method

.method public v()V
    .locals 1

    .line 1
    iget v0, p0, Lcom/clevertap/android/sdk/n0/b;->m:I

    add-int/lit8 v0, v0, 0x1

    iput v0, p0, Lcom/clevertap/android/sdk/n0/b;->m:I

    return-void
.end method

.method w(Landroid/content/Context;Lorg/json/JSONArray;)Ljava/lang/String;
    .locals 7

    .line 1
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_0

    const-string v2, ""

    .line 3
    invoke-virtual {v1, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-nez v2, :cond_0

    const-string v2, "g"

    .line 4
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    goto :goto_0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v2

    const-string v3, "CRITICAL: Couldn\'t finalise on a device ID! Using error device ID instead!"

    invoke-virtual {v1, v2, v3}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    const-string v1, "type"

    const-string v2, "meta"

    .line 6
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 7
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/u;->p()Lorg/json/JSONObject;

    move-result-object v1

    const-string v2, "af"

    .line 8
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 9
    invoke-direct {p0}, Lcom/clevertap/android/sdk/n0/b;->n()J

    move-result-wide v1

    const-wide/16 v3, 0x0

    cmp-long v5, v1, v3

    if-lez v5, :cond_1

    const-string v5, "_i"

    .line 10
    invoke-virtual {v0, v5, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 11
    :cond_1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/n0/b;->o()J

    move-result-wide v1

    cmp-long v5, v1, v3

    if-lez v5, :cond_2

    const-string v3, "_j"

    .line 12
    invoke-virtual {v0, v3, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    .line 13
    :cond_2
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    .line 14
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/n;->f()Ljava/lang/String;

    move-result-object v2

    if-eqz v1, :cond_f

    if-nez v2, :cond_3

    goto/16 :goto_6

    :cond_3
    const-string v3, "id"

    .line 15
    invoke-virtual {v0, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "tk"

    .line 16
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "l_ts"

    .line 17
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n0/b;->p()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "f_ts"

    .line 18
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/n0/b;->m()I

    move-result v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    const-string v1, "ct_pi"

    .line 19
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    iget-object v3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    iget-object v4, p0, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    iget-object v5, p0, Lcom/clevertap/android/sdk/n0/b;->l:Lcom/clevertap/android/sdk/validation/d;

    .line 20
    invoke-static {v2, v3, v4, v5}, Lcom/clevertap/android/sdk/m0/c;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;)Lcom/clevertap/android/sdk/m0/b;

    move-result-object v2

    .line 21
    invoke-interface {v2}, Lcom/clevertap/android/sdk/m0/b;->b()Lcom/clevertap/android/sdk/m0/d;

    move-result-object v2

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/m0/d;->toString()Ljava/lang/String;

    move-result-object v2

    .line 22
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v1, "ddnd"

    .line 23
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->i:Lcom/clevertap/android/sdk/u;

    .line 24
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/u;->K()Z

    move-result v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-eqz v2, :cond_5

    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/r;->i()Lcom/clevertap/android/sdk/pushnotification/k;

    move-result-object v2

    .line 25
    invoke-virtual {v2}, Lcom/clevertap/android/sdk/pushnotification/k;->J()Z

    move-result v2

    if-nez v2, :cond_4

    goto :goto_1

    :cond_4
    const/4 v2, 0x0

    goto :goto_2

    :cond_5
    :goto_1
    const/4 v2, 0x1

    .line 26
    :goto_2
    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 27
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->x()Z

    move-result v1

    if-eqz v1, :cond_6

    const-string v1, "bk"

    .line 28
    invoke-virtual {v0, v1, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;I)Lorg/json/JSONObject;

    .line 29
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1, v3}, Lcom/clevertap/android/sdk/s;->J(Z)V

    :cond_6
    const-string v1, "rtl"

    .line 30
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->h:Lcom/clevertap/android/sdk/db/a;

    iget-object v5, p0, Lcom/clevertap/android/sdk/n0/b;->d:Landroid/content/Context;

    invoke-virtual {v2, v5}, Lcom/clevertap/android/sdk/db/a;->c(Landroid/content/Context;)Lcom/clevertap/android/sdk/db/DBAdapter;

    move-result-object v2

    invoke-static {v2}, Lcom/clevertap/android/sdk/p0/a;->d(Lcom/clevertap/android/sdk/db/DBAdapter;)Lorg/json/JSONArray;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 31
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->B()Z

    move-result v1

    if-nez v1, :cond_7

    const-string v1, "rct"

    .line 32
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->p()J

    move-result-wide v5

    invoke-virtual {v0, v1, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    const-string v1, "ait"

    .line 33
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->f()J

    move-result-wide v5

    invoke-virtual {v0, v1, v5, v6}, Lorg/json/JSONObject;->put(Ljava/lang/String;J)Lorg/json/JSONObject;

    :cond_7
    const-string v1, "frs"

    .line 34
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->z()Z

    move-result v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    .line 35
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1, v3}, Lcom/clevertap/android/sdk/s;->P(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 36
    :try_start_1
    invoke-direct {p0}, Lcom/clevertap/android/sdk/n0/b;->g()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_8

    .line 37
    invoke-virtual {v1}, Lorg/json/JSONObject;->length()I

    move-result v2

    if-lez v2, :cond_8

    const-string v2, "arp"

    .line 38
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_3

    :catchall_0
    move-exception v1

    .line 39
    :try_start_2
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v5, "Failed to attach ARP"

    invoke-virtual {v2, v3, v5, v1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 40
    :cond_8
    :goto_3
    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 41
    :try_start_3
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->r()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_9

    const-string v3, "us"

    .line 42
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 43
    :cond_9
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->o()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_a

    const-string v3, "um"

    .line 44
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 45
    :cond_a
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/s;->g()Ljava/lang/String;

    move-result-object v2

    if-eqz v2, :cond_b

    const-string v3, "uc"

    .line 46
    invoke-virtual {v1, v3, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 47
    :cond_b
    invoke-virtual {v1}, Lorg/json/JSONObject;->length()I

    move-result v2

    if-lez v2, :cond_c

    const-string v2, "ref"

    .line 48
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_4

    :catchall_1
    move-exception v1

    .line 49
    :try_start_4
    iget-object v2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v3

    const-string v5, "Failed to attach ref"

    invoke-virtual {v2, v3, v5, v1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 50
    :cond_c
    :goto_4
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->f:Lcom/clevertap/android/sdk/s;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/s;->s()Lorg/json/JSONObject;

    move-result-object v1

    if-eqz v1, :cond_d

    .line 51
    invoke-virtual {v1}, Lorg/json/JSONObject;->length()I

    move-result v2

    if-lez v2, :cond_d

    const-string v2, "wzrk_ref"

    .line 52
    invoke-virtual {v0, v2, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 53
    :cond_d
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v1

    if-eqz v1, :cond_e

    const-string v1, "Attaching InAppFC to Header"

    .line 54
    invoke-static {v1}, Lcom/clevertap/android/sdk/d0;->n(Ljava/lang/String;)V

    .line 55
    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->e:Lcom/clevertap/android/sdk/r;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/r;->h()Lcom/clevertap/android/sdk/x;

    move-result-object v1

    invoke-virtual {v1, p1, v0}, Lcom/clevertap/android/sdk/x;->c(Landroid/content/Context;Lorg/json/JSONObject;)V

    goto :goto_5

    .line 56
    :cond_e
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "controllerManager.getInAppFCManager() is NULL, not Attaching InAppFC to Header"

    invoke-virtual {p1, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 57
    :goto_5
    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "["

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v0, ", "

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, v4}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    .line 58
    :cond_f
    :goto_6
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    .line 59
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Account ID/token not found, unable to configure queue request"

    invoke-virtual {p1, v0, v1}, Lcom/clevertap/android/sdk/d0;->f(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    const/4 p1, 0x0

    return-object p1

    :catchall_2
    move-exception p1

    .line 60
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "CommsManager: Failed to attach header"

    invoke-virtual {v0, v1, v2, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 61
    invoke-virtual {p2}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method z(Landroid/content/Context;Lcom/clevertap/android/sdk/events/EventGroup;Ljava/lang/Runnable;)V
    .locals 4

    const/4 v0, 0x1

    .line 1
    invoke-virtual {p0, v0, p2}, Lcom/clevertap/android/sdk/n0/b;->l(ZLcom/clevertap/android/sdk/events/EventGroup;)Ljava/lang/String;

    move-result-object p2

    if-nez p2, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Unable to perform handshake, endpoint is null"

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Performing handshake with "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 4
    :try_start_0
    invoke-virtual {p0, p2}, Lcom/clevertap/android/sdk/n0/b;->f(Ljava/lang/String;)Ljavax/net/ssl/HttpsURLConnection;

    move-result-object v0

    .line 5
    invoke-virtual {v0}, Ljavax/net/ssl/HttpsURLConnection;->getResponseCode()I

    move-result p2

    const/16 v1, 0xc8

    if-eq p2, v1, :cond_2

    .line 6
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    .line 7
    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Invalid HTTP status code received for handshake - "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p3, p2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    if-eqz v0, :cond_1

    .line 8
    :try_start_1
    invoke-virtual {v0}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 9
    invoke-virtual {v0}, Ljavax/net/ssl/HttpsURLConnection;->disconnect()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :cond_1
    return-void

    .line 10
    :cond_2
    :try_start_2
    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object v1, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Received success from handshake :)"

    invoke-virtual {p2, v1, v2}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p0, p1, v0}, Lcom/clevertap/android/sdk/n0/b;->A(Landroid/content/Context;Ljavax/net/ssl/HttpsURLConnection;)Z

    move-result p1

    if-eqz p1, :cond_3

    .line 12
    iget-object p1, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p2

    const-string v1, "We are not muted"

    invoke-virtual {p1, p2, v1}, Lcom/clevertap/android/sdk/d0;->s(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-interface {p3}, Ljava/lang/Runnable;->run()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    :cond_3
    if-eqz v0, :cond_4

    .line 14
    :try_start_3
    invoke-virtual {v0}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1

    :goto_0
    invoke-virtual {p1}, Ljava/io/InputStream;->close()V

    .line 15
    invoke-virtual {v0}, Ljavax/net/ssl/HttpsURLConnection;->disconnect()V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_2

    goto :goto_1

    :catchall_1
    move-exception p1

    .line 16
    :try_start_4
    iget-object p2, p0, Lcom/clevertap/android/sdk/n0/b;->j:Lcom/clevertap/android/sdk/d0;

    iget-object p3, p0, Lcom/clevertap/android/sdk/n0/b;->c:Lcom/clevertap/android/sdk/n;

    invoke-virtual {p3}, Lcom/clevertap/android/sdk/n;->d()Ljava/lang/String;

    move-result-object p3

    const-string v1, "Failed to perform handshake!"

    invoke-virtual {p2, p3, v1, p1}, Lcom/clevertap/android/sdk/d0;->t(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_3

    if-eqz v0, :cond_4

    .line 17
    :try_start_5
    invoke-virtual {v0}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p1
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    goto :goto_0

    :catchall_2
    :cond_4
    :goto_1
    return-void

    :catchall_3
    move-exception p1

    if-eqz v0, :cond_5

    :try_start_6
    invoke-virtual {v0}, Ljavax/net/ssl/HttpsURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object p2

    invoke-virtual {p2}, Ljava/io/InputStream;->close()V

    .line 18
    invoke-virtual {v0}, Ljavax/net/ssl/HttpsURLConnection;->disconnect()V
    :try_end_6
    .catchall {:try_start_6 .. :try_end_6} :catchall_4

    .line 19
    :catchall_4
    :cond_5
    throw p1
.end method

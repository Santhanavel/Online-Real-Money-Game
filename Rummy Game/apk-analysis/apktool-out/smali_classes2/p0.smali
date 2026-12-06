.class public Lp0;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final b:Ljava/lang/String; = "p0"


# instance fields
.field protected a:Lo0;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lo0;

    invoke-direct {v0}, Lo0;-><init>()V

    iput-object v0, p0, Lp0;->a:Lo0;

    return-void
.end method

.method private static b([Lak;Landroid/content/Context;)Lf1;
    .locals 8

    sget-object v0, Lp0;->b:Ljava/lang/String;

    const-string v1, "Try finding a common access token for requested scopes"

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    if-eqz p0, :cond_5

    array-length v1, p0

    if-nez v1, :cond_0

    goto :goto_2

    :cond_0
    invoke-static {p1}, Ls;->t(Landroid/content/Context;)Ls;

    move-result-object p1

    const/4 v1, 0x0

    aget-object v1, p0, v1

    invoke-virtual {v1}, Lak;->n()J

    move-result-wide v1

    invoke-virtual {p1, v1, v2}, Ls;->r(J)Lah;

    move-result-object v1

    check-cast v1, Lf1;

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    const/4 v2, 0x1

    :goto_0
    array-length v3, p0

    if-ge v2, v3, :cond_4

    aget-object v3, p0, v2

    invoke-virtual {v3}, Lak;->n()J

    move-result-wide v3

    invoke-virtual {p1, v3, v4}, Ls;->r(J)Lah;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lo;->a()J

    move-result-wide v3

    invoke-virtual {v1}, Lo;->a()J

    move-result-wide v5

    cmp-long v7, v3, v5

    if-eqz v7, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    sget-object p0, Lp0;->b:Ljava/lang/String;

    const-string p1, "Common access token not found!"

    invoke-static {p0, p1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-object v0

    :cond_4
    sget-object p0, Lp0;->b:Ljava/lang/String;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "accessAtzToken="

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Common access token found."

    invoke-static {p0, v0, p1}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    return-object v1

    :cond_5
    :goto_2
    return-object v0
.end method

.method private static c([Lak;Landroid/content/Context;)Lg1;
    .locals 8

    sget-object v0, Lp0;->b:Ljava/lang/String;

    const-string v1, "Try finding a common refresh token for requested scopes"

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    if-eqz p0, :cond_5

    array-length v1, p0

    if-nez v1, :cond_0

    goto :goto_2

    :cond_0
    invoke-static {p1}, Ls;->t(Landroid/content/Context;)Ls;

    move-result-object p1

    const/4 v1, 0x0

    aget-object v1, p0, v1

    invoke-virtual {v1}, Lak;->r()J

    move-result-wide v1

    invoke-virtual {p1, v1, v2}, Ls;->r(J)Lah;

    move-result-object v1

    check-cast v1, Lg1;

    if-nez v1, :cond_1

    return-object v0

    :cond_1
    const/4 v2, 0x1

    :goto_0
    array-length v3, p0

    if-ge v2, v3, :cond_4

    aget-object v3, p0, v2

    invoke-virtual {v3}, Lak;->r()J

    move-result-wide v3

    invoke-virtual {p1, v3, v4}, Ls;->r(J)Lah;

    move-result-object v3

    if-eqz v3, :cond_3

    invoke-virtual {v3}, Lo;->a()J

    move-result-wide v3

    invoke-virtual {v1}, Lo;->a()J

    move-result-wide v5

    cmp-long v7, v3, v5

    if-eqz v7, :cond_2

    goto :goto_1

    :cond_2
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_3
    :goto_1
    sget-object p0, Lp0;->b:Ljava/lang/String;

    const-string p1, "Common refresh token not found!"

    invoke-static {p0, p1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    return-object v0

    :cond_4
    sget-object p0, Lp0;->b:Ljava/lang/String;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v0, "refreshAtzToken="

    invoke-virtual {p1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Common refresh token found."

    invoke-static {p0, v0, p1}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    return-object v1

    :cond_5
    :goto_2
    return-object v0
.end method

.method private d(Lg1;Ljava/lang/String;[Ljava/lang/String;Lf1;Landroid/content/Context;Lag;)Ljava/lang/String;
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    move-object v8, p0

    move-object/from16 v0, p1

    move-object/from16 v3, p3

    move-object/from16 v1, p4

    move-object/from16 v9, p5

    sget-object v2, Lp0;->b:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "token="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    const-string v6, "Updating existing token"

    invoke-static {v2, v6, v4}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    const/4 v10, 0x0

    if-eqz v0, :cond_6

    if-eqz v3, :cond_5

    :try_start_0
    array-length v2, v3

    if-nez v2, :cond_0

    goto/16 :goto_1

    :cond_0
    iget-object v2, v8, Lp0;->a:Lo0;

    move-object/from16 v4, p6

    invoke-virtual {v2, v0, v3, v9, v4}, Lo0;->c(Lg1;[Ljava/lang/String;Landroid/content/Context;Lag;)[Lah;

    move-result-object v2

    const/4 v6, 0x0

    aget-object v11, v2, v6

    const/4 v7, 0x1

    aget-object v12, v2, v7

    if-eqz v12, :cond_1

    sget-object v12, Lp0;->b:Ljava/lang/String;

    const-string v13, "Refresh token"

    new-instance v14, Ljava/lang/StringBuilder;

    invoke-direct {v14}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v14, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v14, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v14}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v14

    invoke-static {v12, v13, v14}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    aget-object v12, v2, v7

    invoke-direct {p0, v12, v0, v9}, Lp0;->g(Lah;Lah;Landroid/content/Context;)V

    aget-object v0, v2, v7

    check-cast v0, Lg1;

    :cond_1
    if-eqz v11, :cond_7

    sget-object v2, Lp0;->b:Ljava/lang/String;

    const-string v12, "Refreshed token"

    new-instance v13, Ljava/lang/StringBuilder;

    invoke-direct {v13}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v13, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v13, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v13}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v2, v12, v5}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    if-eqz v1, :cond_2

    invoke-virtual/range {p4 .. p4}, Lo;->a()J

    move-result-wide v1

    invoke-virtual {v11, v1, v2}, Lo;->e(J)V

    goto :goto_0

    :cond_2
    const/4 v6, 0x1

    :goto_0
    invoke-static/range {p5 .. p5}, Lw;->t(Landroid/content/Context;)Lw;

    move-result-object v1

    invoke-virtual {v1}, Lq;->a()I

    invoke-virtual {v11, v9}, Lo;->h(Landroid/content/Context;)Z

    move-result v1

    if-eqz v1, :cond_4

    if-eqz v6, :cond_3

    invoke-virtual/range {p6 .. p6}, Lag;->l()Ljava/lang/String;

    move-result-object v2

    move-object v5, v11

    check-cast v5, Lf1;

    move-object v1, p0

    move-object/from16 v3, p3

    move-object/from16 v4, p5

    move-object v6, v0

    move-object/from16 v7, p2

    invoke-direct/range {v1 .. v7}, Lp0;->i(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;Lf1;Lg1;Ljava/lang/String;)V

    :cond_3
    sget-object v0, Lp0;->b:Ljava/lang/String;

    const-string v1, "Update success!"

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto :goto_2

    :cond_4
    new-instance v0, Ljava/io/IOException;

    const-string v1, "Updating token failed unexpectedly!"

    invoke-direct {v0, v1}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    :catchall_0
    move-exception v0

    invoke-static/range {p5 .. p5}, Lk;->f(Landroid/content/Context;)V

    throw v0

    :cond_5
    :goto_1
    invoke-static/range {p5 .. p5}, Lk;->f(Landroid/content/Context;)V

    return-object v10

    :cond_6
    move-object v11, v10

    :cond_7
    :goto_2
    invoke-static/range {p5 .. p5}, Lk;->f(Landroid/content/Context;)V

    if-eqz v11, :cond_8

    invoke-virtual {v11}, Lah;->q()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_8
    return-object v10
.end method

.method private g(Lah;Lah;Landroid/content/Context;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    invoke-virtual {p2}, Lo;->a()J

    move-result-wide v0

    invoke-virtual {p1, v0, v1}, Lo;->e(J)V

    invoke-virtual {p1, p3}, Lo;->f(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Ljava/io/IOException;

    const-string p2, "Updating token failed unexpectedly!"

    invoke-direct {p1, p2}, Ljava/io/IOException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private h(Landroid/content/Context;Lah;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    invoke-virtual {p2, p1}, Lo;->b(Landroid/content/Context;)J

    move-result-wide v0

    const-wide/16 v2, -0x1

    cmp-long p1, v0, v2

    if-eqz p1, :cond_0

    return-void

    :cond_0
    new-instance p1, Lcom/amazon/identity/auth/device/AuthError;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Unable to insert "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Lah;->v()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p2, " token into db"

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    sget-object v0, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_DATA_STORAGE:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    invoke-direct {p1, p2, v0}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    throw p1
.end method

.method private i(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;Lf1;Lg1;Ljava/lang/String;)V
    .locals 6

    invoke-virtual {p0, p6, p1, p2, p3}, Lp0;->k(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)[Lak;

    move-result-object p1

    array-length p2, p1

    const/4 p6, 0x0

    :goto_0
    if-ge p6, p2, :cond_3

    aget-object v0, p1, p6

    invoke-virtual {v0}, Lo;->a()J

    move-result-wide v1

    const-wide/16 v3, -0x1

    cmp-long v5, v1, v3

    if-nez v5, :cond_0

    invoke-virtual {p4}, Lo;->a()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lak;->p(J)V

    invoke-virtual {p5}, Lo;->a()J

    move-result-wide v1

    invoke-virtual {v0, v1, v2}, Lak;->t(J)V

    sget-object v1, Lp0;->b:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Inserting "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, " : rowid="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Lo;->b(Landroid/content/Context;)J

    move-result-wide v3

    invoke-virtual {v2, v3, v4}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    :goto_1
    invoke-static {v1, v0}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    goto/16 :goto_2

    :cond_0
    invoke-virtual {p4, p3}, Lah;->j(Landroid/content/Context;)Ls;

    move-result-object v1

    invoke-virtual {v0}, Lak;->n()J

    move-result-wide v2

    invoke-virtual {v1, v2, v3}, Lq;->e(J)Lo;

    move-result-object v1

    check-cast v1, Lah;

    const-string v2, " : "

    if-eqz v1, :cond_1

    sget-object v3, Lp0;->b:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "accessAtzToken="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Lo;->i(Landroid/content/Context;)Z

    move-result v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v4, "Deleting old access token."

    invoke-static {v3, v4, v1}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    invoke-virtual {p4}, Lo;->a()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lak;->p(J)V

    invoke-virtual {p5, p3}, Lah;->j(Landroid/content/Context;)Ls;

    move-result-object v1

    invoke-virtual {v0}, Lak;->r()J

    move-result-wide v3

    invoke-virtual {v1, v3, v4}, Lq;->e(J)Lo;

    move-result-object v1

    check-cast v1, Lah;

    if-eqz v1, :cond_2

    sget-object v3, Lp0;->b:Ljava/lang/String;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "refreshAtzToken="

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p3}, Lo;->i(Landroid/content/Context;)Z

    move-result v1

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v4, "Deleting old refresh token "

    invoke-static {v3, v4, v1}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    :cond_2
    invoke-virtual {p5}, Lo;->a()J

    move-result-wide v3

    invoke-virtual {v0, v3, v4}, Lak;->t(J)V

    sget-object v1, Lp0;->b:Ljava/lang/String;

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    const-string v4, "Updating "

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0, p3}, Lo;->f(Landroid/content/Context;)Z

    move-result v0

    invoke-virtual {v3, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    goto/16 :goto_1

    :goto_2
    add-int/lit8 p6, p6, 0x1

    goto/16 :goto_0

    :cond_3
    return-void
.end method

.method private j(Lf1;Landroid/os/Bundle;)Z
    .locals 2

    const/16 v0, 0x12c

    if-eqz p2, :cond_0

    sget-object v1, Lch$b;->y:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p2, v1, v0}, Landroid/os/Bundle;->getInt(Ljava/lang/String;I)I

    move-result v0

    :cond_0
    if-eqz p1, :cond_1

    invoke-virtual {p1, v0}, Lah;->p(I)Z

    move-result p1

    if-eqz p1, :cond_1

    const/4 p1, 0x1

    goto :goto_0

    :cond_1
    const/4 p1, 0x0

    :goto_0
    return p1
.end method


# virtual methods
.method public a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lag;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 16
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    move-object/from16 v7, p0

    move-object/from16 v2, p4

    move-object/from16 v3, p6

    move-object/from16 v6, p8

    if-eqz v2, :cond_4

    array-length v0, v2

    if-eqz v0, :cond_4

    sget-object v0, Lp0;->b:Ljava/lang/String;

    const-string v1, "Vending new tokens from Code"

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v8, v7, Lp0;->a:Lo0;

    move-object/from16 v9, p1

    move-object/from16 v10, p2

    move-object/from16 v11, p3

    move-object/from16 v12, p4

    move-object/from16 v13, p5

    move-object/from16 v14, p6

    move-object/from16 v15, p7

    invoke-virtual/range {v8 .. v15}, Lo0;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;Lag;)[Lah;

    move-result-object v0

    if-eqz v0, :cond_3

    const/4 v1, 0x0

    aget-object v1, v0, v1

    move-object v8, v1

    check-cast v8, Lf1;

    if-eqz v8, :cond_2

    invoke-direct {v7, v3, v8}, Lp0;->h(Landroid/content/Context;Lah;)V

    const/4 v1, 0x1

    aget-object v0, v0, v1

    move-object v5, v0

    check-cast v5, Lg1;

    if-eqz v5, :cond_1

    invoke-direct {v7, v3, v5}, Lp0;->h(Landroid/content/Context;Lah;)V

    invoke-virtual/range {p7 .. p7}, Lag;->l()Ljava/lang/String;

    move-result-object v1

    move-object/from16 v0, p0

    move-object/from16 v2, p4

    move-object/from16 v3, p6

    move-object v4, v8

    move-object v9, v6

    move-object/from16 v6, p5

    invoke-direct/range {v0 .. v6}, Lp0;->i(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;Lf1;Lg1;Ljava/lang/String;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    sget-object v1, Lch$b;->h:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    const-string v2, "authorized"

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v8, :cond_0

    if-eqz v9, :cond_0

    sget-object v1, Lch$a;->b:Lch$a;

    iget-object v1, v1, Lch$a;->a:Ljava/lang/String;

    invoke-virtual {v9, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    sget-object v1, Lch$b;->a:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v8}, Lah;->q()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_0
    return-object v0

    :cond_1
    new-instance v0, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v1, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_SERVER_REPSONSE:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v2, "Refresh Atz token was null from server communication"

    invoke-direct {v0, v2, v1}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    throw v0

    :cond_2
    new-instance v0, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v1, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_SERVER_REPSONSE:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v2, "Access Atz token was null from server communication"

    invoke-direct {v0, v2, v1}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    throw v0

    :cond_3
    new-instance v0, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v1, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_SERVER_REPSONSE:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v2, "No tokens returned"

    invoke-direct {v0, v2, v1}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    throw v0

    :cond_4
    new-instance v0, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v1, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_BAD_API_PARAM:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v2, "No scopes provided in parameters"

    invoke-direct {v0, v2, v1}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    throw v0
.end method

.method public e(Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;Landroid/os/Bundle;Lag;)Ljava/lang/String;
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;,
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    sget-object v0, Lp0;->b:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Vending out token: appId="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p5}, Lag;->l()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ", scopes="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p2}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "directedId="

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v1, v2}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    if-eqz p2, :cond_0

    array-length v0, p2

    if-nez v0, :cond_1

    :cond_0
    sget-object v0, Lp0;->b:Ljava/lang/String;

    const-string v1, "Vend token - No scopes passed in"

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    :cond_1
    invoke-virtual {p5}, Lag;->l()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, p1, v0, p2, p3}, Lp0;->k(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)[Lak;

    move-result-object v0

    invoke-static {v0, p3}, Lp0;->b([Lak;Landroid/content/Context;)Lf1;

    move-result-object v5

    invoke-static {v0, p3}, Lp0;->c([Lak;Landroid/content/Context;)Lg1;

    move-result-object v2

    invoke-direct {p0, v5, p4}, Lp0;->j(Lf1;Landroid/os/Bundle;)Z

    move-result p4

    if-eqz p4, :cond_2

    sget-object p1, Lp0;->b:Ljava/lang/String;

    const-string p2, "Common token still has acceptable life, returning it back to caller"

    invoke-static {p1, p2}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {v5}, Lah;->q()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_2
    move-object v1, p0

    move-object v3, p1

    move-object v4, p2

    move-object v6, p3

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Lp0;->d(Lg1;Ljava/lang/String;[Ljava/lang/String;Lf1;Landroid/content/Context;Lag;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public f(Landroid/content/Context;)Ljava/util/List;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            ")",
            "Ljava/util/List<",
            "Lak;",
            ">;"
        }
    .end annotation

    invoke-static {p1}, Lx;->t(Landroid/content/Context;)Lx;

    move-result-object p1

    invoke-virtual {p1}, Lq;->k()Ljava/util/List;

    move-result-object p1

    return-object p1
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;Landroid/content/Context;)[Lak;
    .locals 7

    array-length v0, p3

    new-array v1, v0, [Lak;

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v0, :cond_1

    invoke-static {p4}, Lx;->t(Landroid/content/Context;)Lx;

    move-result-object v3

    aget-object v4, p3, v2

    invoke-virtual {v3, v4, p2, p1}, Lx;->s(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lak;

    move-result-object v3

    if-eqz v3, :cond_0

    aput-object v3, v1, v2

    goto :goto_1

    :cond_0
    sget-object v4, Lp0;->b:Ljava/lang/String;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "RequestedScope shouldn\'t be null!!!! - "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, ", but continuing anyway..."

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v4, v3}, Lq1;->j(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v3, Lak;

    aget-object v4, p3, v2

    invoke-direct {v3, v4, p2, p1}, Lak;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    aput-object v3, v1, v2

    :goto_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_1
    return-object v1
.end method

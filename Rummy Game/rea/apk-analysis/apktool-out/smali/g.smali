.class public Lg;
.super Lc2;
.source "SourceFile"


# static fields
.field private static final d:Ljava/lang/String; = "g"


# instance fields
.field private b:Lk;

.field private c:Lj2;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    new-instance v0, Lk;

    invoke-direct {v0}, Lk;-><init>()V

    invoke-direct {p0, v0}, Lg;-><init>(Lk;)V

    return-void
.end method

.method public constructor <init>(Lk;)V
    .locals 1

    invoke-direct {p0}, Lc2;-><init>()V

    invoke-static {}, Lj2;->e()Lj2;

    move-result-object v0

    iput-object v0, p0, Lg;->c:Lj2;

    iput-object p1, p0, Lg;->b:Lk;

    return-void
.end method

.method static synthetic a()Ljava/lang/String;
    .locals 1

    sget-object v0, Lg;->d:Ljava/lang/String;

    return-object v0
.end method

.method private p(Landroid/content/Context;[Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    new-instance v0, Lg$c;

    invoke-direct {v0, p0, p2, p3}, Lg$c;-><init>(Lg;[Ljava/lang/String;Landroid/os/Bundle;)V

    iget-object p2, p0, Lg;->b:Lk;

    invoke-virtual {v0, p1, p2}, Lj1;->a(Landroid/content/Context;Lk;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Landroid/os/Bundle;

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    :goto_0
    return-object p1
.end method

.method static synthetic q(Landroid/content/Context;[Ljava/lang/String;La2;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;,
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-static {p0, p1, p2, p3}, Lg;->w(Landroid/content/Context;[Ljava/lang/String;La2;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object p0

    return-object p0
.end method

.method private r(Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    sget-object v0, Lch$b;->t:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Lch$b;->r:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v1, Lch$b;->s:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p1, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_0

    new-instance v2, Landroid/os/Bundle;

    invoke-direct {v2}, Landroid/os/Bundle;-><init>()V

    const-string v3, "code_challenge"

    invoke-virtual {v2, v3, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v0, "code_challenge_method"

    invoke-virtual {v2, v0, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    new-instance p1, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v0, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_MISSING_CODE_CHALLENGE:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v1, "Must provide code challenge parameter."

    invoke-direct {p1, v1, v0}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    throw p1

    :cond_1
    iget-object v0, p0, Lg;->c:Lj2;

    invoke-virtual {v0}, Lj2;->a()Landroid/os/Bundle;

    move-result-object v2

    :goto_0
    sget-object v0, Lch$b;->q:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v0, Lch$b;->q:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "scope_data"

    invoke-virtual {v2, v1, v0}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    sget-object v0, Lch$b;->i:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "client_id"

    invoke-virtual {v2, v0, p1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v2
.end method

.method static synthetic s(Lg;Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;Ln;Landroid/os/Bundle;Lag;)V
    .locals 0
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    invoke-direct/range {p0 .. p7}, Lg;->v(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;Ln;Landroid/os/Bundle;Lag;)V

    return-void
.end method

.method private t(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ln;)V
    .locals 12

    new-instance v7, Lp0;

    invoke-direct {v7}, Lp0;-><init>()V

    new-instance v8, Lz1;

    invoke-direct {v8}, Lz1;-><init>()V

    new-instance v10, Lg$b;

    move-object v11, p0

    move-object/from16 v0, p6

    invoke-direct {v10, p0, v0}, Lg$b;-><init>(Lg;Ln;)V

    const/4 v5, 0x0

    const/4 v6, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object/from16 v4, p4

    move-object/from16 v9, p5

    invoke-virtual/range {v0 .. v10}, Lc2;->h(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;ZLjava/lang/String;Lp0;Lz1;Landroid/os/Bundle;Ln;)V

    return-void
.end method

.method private v(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;Ln;Landroid/os/Bundle;Lag;)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    sget-object v0, Lch$b;->w:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p6, v0}, Landroid/os/Bundle;->getBundle(Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    const-string v1, "client_id"

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->remove(Ljava/lang/String;)V

    new-instance v0, Le2;

    move-object v1, v0

    move-object v2, p1

    move-object v3, p3

    move-object v4, p4

    move-object v5, p6

    move-object v6, p7

    move-object v7, p5

    invoke-direct/range {v1 .. v7}, Le2;-><init>(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Ljava/lang/String;[Ljava/lang/String;Landroid/os/Bundle;Lag;Ln;)V

    invoke-static {p2}, Lv1;->b(Landroid/content/Context;)Lv1;

    move-result-object v1

    invoke-virtual {v1, v0, p2}, Lv1;->e(Lf;Landroid/content/Context;)V

    return-void
.end method

.method private static w(Landroid/content/Context;[Ljava/lang/String;La2;Landroid/os/Bundle;)Landroid/os/Bundle;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;,
            Landroid/os/RemoteException;
        }
    .end annotation

    invoke-virtual {p0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p2, p3, v0, p1}, La2;->d0(Landroid/os/Bundle;Ljava/lang/String;[Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object p1

    if-eqz p1, :cond_0

    invoke-virtual {p0}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object p0

    invoke-virtual {p1, p0}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    :cond_0
    return-object p1
.end method


# virtual methods
.method public u(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ZLp0;Ln;Landroid/os/Bundle;)V
    .locals 15
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/identity/auth/device/AuthError;
        }
    .end annotation

    move-object v12, p0

    move-object/from16 v0, p2

    move-object/from16 v7, p4

    move-object/from16 v9, p9

    move-object/from16 v1, p10

    invoke-static {}, Le1;->b()Z

    move-result v2

    if-nez v2, :cond_8

    new-instance v2, Lz1;

    invoke-direct {v2}, Lz1;-><init>()V

    move-object/from16 v3, p3

    invoke-virtual {v2, v3, v0}, Lz1;->a(Ljava/lang/String;Landroid/content/Context;)Lag;

    move-result-object v11

    move-object/from16 v2, p8

    invoke-virtual {v2, v0}, Lp0;->f(Landroid/content/Context;)Ljava/util/List;

    move-result-object v2

    move-object/from16 v4, p6

    invoke-static {v0, v4, v2}, Lc2;->l(Landroid/content/Context;[Ljava/lang/String;Ljava/util/List;)[Ljava/lang/String;

    move-result-object v8

    sget-object v4, Lch$b;->u:Lch$b;

    iget-object v4, v4, Lch$b;->a:Ljava/lang/String;

    const/4 v5, 0x0

    invoke-virtual {v1, v4, v5}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v4

    sget-object v6, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    if-ne v1, v6, :cond_0

    new-instance v1, Landroid/os/Bundle;

    invoke-direct {v1}, Landroid/os/Bundle;-><init>()V

    :cond_0
    move-object v10, v1

    sget-object v1, Lch$b;->v:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v10, v1, v5}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    sget-object v1, Lch$b;->x:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    const/4 v13, 0x1

    invoke-virtual {v10, v1, v13}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    sget-object v1, Lch$a;->a:Lch$a;

    iget-object v1, v1, Lch$a;->a:Ljava/lang/String;

    invoke-static/range {p2 .. p2}, Lcom/amazon/identity/auth/device/api/authorization/a;->b(Landroid/content/Context;)Lcom/amazon/identity/auth/device/api/authorization/Region;

    move-result-object v6

    invoke-virtual {v6}, Lcom/amazon/identity/auth/device/api/authorization/Region;->getStringValue()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v10, v1, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lch$b;->i:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v10, v1, v7}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    sget-object v1, Lch$b;->z:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    const-string v6, "LWAAndroidSDK3.0.1"

    invoke-virtual {v10, v1, v6}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :try_start_0
    sget-object v1, Lch$b;->w:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    invoke-direct {p0, v10}, Lg;->r(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v6

    invoke-virtual {v10, v1, v6}, Landroid/os/Bundle;->putBundle(Ljava/lang/String;Landroid/os/Bundle;)V
    :try_end_0
    .catch Lcom/amazon/identity/auth/device/AuthError; {:try_start_0 .. :try_end_0} :catch_0

    sget-object v1, Landroid/os/Bundle;->EMPTY:Landroid/os/Bundle;

    if-nez v4, :cond_2

    invoke-static/range {p2 .. p2}, Ly1;->e(Landroid/content/Context;)Z

    move-result v6

    if-nez v6, :cond_1

    if-eqz v2, :cond_1

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-nez v2, :cond_2

    :cond_1
    invoke-direct {p0, v0, v8, v10}, Lg;->p(Landroid/content/Context;[Ljava/lang/String;Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v1

    :cond_2
    move-object v6, v1

    const-string v1, "code"

    invoke-virtual {v6, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_4

    invoke-virtual {v6, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v2

    if-nez v2, :cond_4

    sget-object v2, Lch$b;->t:Lch$b;

    iget-object v2, v2, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v10, v2, v5}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;Z)Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-virtual {v6, v1}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object/from16 v1, p5

    invoke-static {v0, v7, v1, v9}, Lc2;->j(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ln;)V

    return-void

    :cond_3
    iget-object v1, v12, Lg;->c:Lj2;

    invoke-virtual {v1}, Lj2;->b()Ljava/lang/String;

    move-result-object v4

    move-object v1, p0

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object v5, v6

    move-object v6, v10

    move-object/from16 v7, p9

    invoke-direct/range {v1 .. v7}, Lg;->t(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;Landroid/os/Bundle;Ln;)V

    invoke-static {v0, v13}, Ly1;->d(Landroid/content/Context;Z)V

    goto/16 :goto_0

    :cond_4
    const-string v1, "AUTH_ERROR_EXECEPTION"

    invoke-virtual {v6, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_5

    sget-object v2, Lch$b;->h:Lch$b;

    iget-object v2, v2, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v6, v2}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_5

    sget-object v2, Lch$b;->f:Lch$b;

    iget-object v2, v2, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v6, v2}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-nez v2, :cond_5

    invoke-static/range {p2 .. p2}, Lw;->t(Landroid/content/Context;)Lw;

    move-result-object v1

    invoke-virtual {v1}, Lq;->a()I

    new-instance v13, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v13, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    new-instance v14, Lg$a;

    move-object v1, v14

    move-object v2, p0

    move/from16 v3, p7

    move-object/from16 v5, p1

    move-object/from16 v6, p2

    move-object/from16 v7, p4

    move-object/from16 v9, p9

    invoke-direct/range {v1 .. v11}, Lg$a;-><init>(Lg;ZZLcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;Ln;Landroid/os/Bundle;Lag;)V

    invoke-virtual {v13, v14}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_0

    :cond_5
    invoke-virtual/range {p2 .. p2}, Landroid/content/Context;->getClassLoader()Ljava/lang/ClassLoader;

    move-result-object v2

    invoke-virtual {v6, v2}, Landroid/os/Bundle;->setClassLoader(Ljava/lang/ClassLoader;)V

    sget-object v2, Lch$b;->f:Lch$b;

    iget-object v2, v2, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v6, v2}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_6

    invoke-interface {v9, v6}, Ln;->a(Landroid/os/Bundle;)V

    goto :goto_0

    :cond_6
    invoke-virtual {v6, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_7

    invoke-static {v6}, Lcom/amazon/identity/auth/device/AuthError;->j(Landroid/os/Bundle;)Lcom/amazon/identity/auth/device/AuthError;

    move-result-object v0

    invoke-interface {v9, v0}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    goto :goto_0

    :cond_7
    invoke-static/range {p2 .. p2}, Lv;->f(Landroid/content/Context;)V

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    sget-object v1, Lch$b;->h:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    const-string v2, "authorized via service"

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v9, v0}, Ln;->d(Landroid/os/Bundle;)V

    :goto_0
    return-void

    :catch_0
    move-exception v0

    invoke-interface {v9, v0}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void

    :cond_8
    sget-object v0, Lg;->d:Ljava/lang/String;

    const-string v1, "authorize started on main thread"

    invoke-static {v0, v1}, Lq1;->h(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Ljava/lang/IllegalStateException;

    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

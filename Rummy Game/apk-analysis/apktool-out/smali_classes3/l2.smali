.class public Ll2;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final c:Ljava/lang/String; = "l2"

.field private static final d:Lz1;

.field private static final e:Lp0;

.field private static f:Ll2;


# instance fields
.field private a:Ljava/lang/String;

.field private b:Lag;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    new-instance v0, Lz1;

    invoke-direct {v0}, Lz1;-><init>()V

    sput-object v0, Ll2;->d:Lz1;

    new-instance v0, Lp0;

    invoke-direct {v0}, Lp0;-><init>()V

    sput-object v0, Ll2;->e:Lp0;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Ll2;->d:Lz1;

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Lz1;->a(Ljava/lang/String;Landroid/content/Context;)Lag;

    move-result-object v0

    iput-object v0, p0, Ll2;->b:Lag;

    if-eqz v0, :cond_0

    invoke-virtual {v0}, Lag;->y()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v0, p0, Ll2;->b:Lag;

    invoke-virtual {v0}, Lag;->y()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, Ll2;->a:Ljava/lang/String;

    invoke-direct {p0, p1}, Ll2;->i(Landroid/content/Context;)V

    return-void

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "Invalid API Key"

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method static synthetic a()Lp0;
    .locals 1

    sget-object v0, Ll2;->e:Lp0;

    return-object v0
.end method

.method static synthetic e(Ll2;)Ljava/lang/String;
    .locals 0

    iget-object p0, p0, Ll2;->a:Ljava/lang/String;

    return-object p0
.end method

.method public static h(Landroid/content/Context;)Ll2;
    .locals 2

    sget-object v0, Ll2;->f:Ll2;

    if-nez v0, :cond_1

    const-class v0, Ll2;

    monitor-enter v0

    :try_start_0
    sget-object v1, Ll2;->f:Ll2;

    if-nez v1, :cond_0

    new-instance v1, Ll2;

    invoke-direct {v1, p0}, Ll2;-><init>(Landroid/content/Context;)V

    sput-object v1, Ll2;->f:Ll2;

    :cond_0
    monitor-exit v0

    goto :goto_0

    :catchall_0
    move-exception p0

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p0

    :cond_1
    :goto_0
    sget-object p0, Ll2;->f:Ll2;

    return-object p0
.end method

.method private i(Landroid/content/Context;)V
    .locals 1

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lk1;->c(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "development"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object p1, Lz;->a:Lz;

    :goto_0
    invoke-static {p1}, Lh1;->d(Lz;)V

    goto :goto_1

    :cond_0
    const-string v0, "gamma"

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    sget-object p1, Lz;->b:Lz;

    goto :goto_0

    :cond_1
    :goto_1
    return-void
.end method


# virtual methods
.method public b(Landroid/content/Context;)Lcom/amazon/identity/auth/device/api/authorization/Region;
    .locals 2

    invoke-static {p1}, Ly1;->b(Landroid/content/Context;)Lcom/amazon/identity/auth/device/api/authorization/Region;

    move-result-object v0

    sget-object v1, Lcom/amazon/identity/auth/device/api/authorization/Region;->AUTO:Lcom/amazon/identity/auth/device/api/authorization/Region;

    if-ne v1, v0, :cond_0

    new-instance v0, Lk2;

    iget-object v1, p0, Ll2;->b:Lag;

    invoke-direct {v0, p1, v1}, Lk2;-><init>(Landroid/content/Context;Lag;)V

    invoke-virtual {v0}, Lk2;->a()Lcom/amazon/identity/auth/device/api/authorization/Region;

    move-result-object p1

    return-object p1

    :cond_0
    return-object v0
.end method

.method public c()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Ll2;->a:Ljava/lang/String;

    return-object v0
.end method

.method public d(Landroid/content/Context;)Ljava/lang/String;
    .locals 1

    sget-object v0, Ll2;->d:Lz1;

    invoke-virtual {v0, p1}, Lz1;->c(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public f(Landroid/content/Context;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/c/a;)Ljava/util/concurrent/Future;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/os/Bundle;",
            "Lcom/amazon/identity/auth/device/c/a;",
            ")",
            "Ljava/util/concurrent/Future<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    sget-object v0, Ll2;->c:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " calling getProfile"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, La1;

    invoke-direct {v0, p3}, La1;-><init>(Lcom/amazon/identity/auth/device/c/a;)V

    sget-object p3, Le1;->b:Ljava/util/concurrent/Executor;

    new-instance v1, Ll2$b;

    invoke-direct {v1, p0, p1, v0, p2}, Ll2$b;-><init>(Ll2;Landroid/content/Context;La1;Landroid/os/Bundle;)V

    invoke-interface {p3, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-object v0
.end method

.method public g(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;[Ljava/lang/String;Landroid/os/Bundle;Ln;)Ljava/util/concurrent/Future;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;",
            "Landroid/content/Context;",
            "[",
            "Ljava/lang/String;",
            "Landroid/os/Bundle;",
            "Ln;",
            ")",
            "Ljava/util/concurrent/Future<",
            "Landroid/os/Bundle;",
            ">;"
        }
    .end annotation

    if-eqz p3, :cond_0

    array-length v0, p3

    if-eqz v0, :cond_0

    sget-object v0, Ll2;->c:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " calling authorize: scopes="

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-static {p3}, Ljava/util/Arrays;->toString([Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    sget-object v0, Le1;->b:Ljava/util/concurrent/Executor;

    new-instance v8, Ll2$a;

    move-object v1, v8

    move-object v2, p0

    move-object v3, p2

    move-object v4, p5

    move-object v5, p4

    move-object v6, p1

    move-object v7, p3

    invoke-direct/range {v1 .. v7}, Ll2$a;-><init>(Ll2;Landroid/content/Context;Ln;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;[Ljava/lang/String;)V

    invoke-interface {v0, v8}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    const/4 p1, 0x0

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "scopes must not be null or empty!"

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public j(Landroid/content/Context;Lcom/amazon/identity/auth/device/api/authorization/Region;)V
    .locals 1

    invoke-static {}, Lh1;->a()Lcom/amazon/identity/auth/device/api/authorization/Region;

    move-result-object v0

    if-eq v0, p2, :cond_0

    invoke-static {p1, p2}, Ly1;->c(Landroid/content/Context;Lcom/amazon/identity/auth/device/api/authorization/Region;)V

    invoke-static {p2}, Lh1;->c(Lcom/amazon/identity/auth/device/api/authorization/Region;)V

    :cond_0
    return-void
.end method

.method public k(Landroid/content/Context;)Z
    .locals 1

    sget-object v0, Ll2;->d:Lz1;

    invoke-virtual {v0, p1}, Lz1;->e(Landroid/content/Context;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_0

    iget-object p1, p0, Ll2;->a:Ljava/lang/String;

    if-eqz p1, :cond_0

    const/4 v0, 0x1

    :cond_0
    return v0
.end method

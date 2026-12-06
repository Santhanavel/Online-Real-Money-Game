.class public Lp1/b/b/a/f;
.super Ljava/lang/Object;
.source "DynamicDefaultDiskStorage.java"

# interfaces
.implements Lp1/b/b/a/d;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp1/b/b/a/f$a;
    }
.end annotation


# static fields
.field private static final f:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# instance fields
.field private final a:I

.field private final b:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private final c:Ljava/lang/String;

.field private final d:Lcom/facebook/cache/common/CacheErrorLogger;

.field volatile e:Lp1/b/b/a/f$a;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    const-class v0, Lp1/b/b/a/f;

    sput-object v0, Lp1/b/b/a/f;->f:Ljava/lang/Class;

    return-void
.end method

.method public constructor <init>(ILp1/b/d/c/n;Ljava/lang/String;Lcom/facebook/cache/common/CacheErrorLogger;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I",
            "Lp1/b/d/c/n<",
            "Ljava/io/File;",
            ">;",
            "Ljava/lang/String;",
            "Lcom/facebook/cache/common/CacheErrorLogger;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Lp1/b/b/a/f;->a:I

    .line 3
    iput-object p4, p0, Lp1/b/b/a/f;->d:Lcom/facebook/cache/common/CacheErrorLogger;

    .line 4
    iput-object p2, p0, Lp1/b/b/a/f;->b:Lp1/b/d/c/n;

    .line 5
    iput-object p3, p0, Lp1/b/b/a/f;->c:Ljava/lang/String;

    .line 6
    new-instance p1, Lp1/b/b/a/f$a;

    const/4 p2, 0x0

    invoke-direct {p1, p2, p2}, Lp1/b/b/a/f$a;-><init>(Ljava/io/File;Lp1/b/b/a/d;)V

    iput-object p1, p0, Lp1/b/b/a/f;->e:Lp1/b/b/a/f$a;

    return-void
.end method

.method private l()V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/io/File;

    iget-object v1, p0, Lp1/b/b/a/f;->b:Lp1/b/d/c/n;

    invoke-interface {v1}, Lp1/b/d/c/n;->get()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/io/File;

    iget-object v2, p0, Lp1/b/b/a/f;->c:Ljava/lang/String;

    invoke-direct {v0, v1, v2}, Ljava/io/File;-><init>(Ljava/io/File;Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0, v0}, Lp1/b/b/a/f;->k(Ljava/io/File;)V

    .line 3
    new-instance v1, Lp1/b/b/a/a;

    iget v2, p0, Lp1/b/b/a/f;->a:I

    iget-object v3, p0, Lp1/b/b/a/f;->d:Lcom/facebook/cache/common/CacheErrorLogger;

    invoke-direct {v1, v0, v2, v3}, Lp1/b/b/a/a;-><init>(Ljava/io/File;ILcom/facebook/cache/common/CacheErrorLogger;)V

    .line 4
    new-instance v2, Lp1/b/b/a/f$a;

    invoke-direct {v2, v0, v1}, Lp1/b/b/a/f$a;-><init>(Ljava/io/File;Lp1/b/b/a/d;)V

    iput-object v2, p0, Lp1/b/b/a/f;->e:Lp1/b/b/a/f$a;

    return-void
.end method

.method private o()Z
    .locals 2

    .line 1
    iget-object v0, p0, Lp1/b/b/a/f;->e:Lp1/b/b/a/f$a;

    .line 2
    iget-object v1, v0, Lp1/b/b/a/f$a;->a:Lp1/b/b/a/d;

    if-eqz v1, :cond_1

    iget-object v0, v0, Lp1/b/b/a/f$a;->b:Ljava/io/File;

    if-eqz v0, :cond_1

    .line 3
    invoke-virtual {v0}, Ljava/io/File;->exists()Z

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
    return v0
.end method


# virtual methods
.method public a()V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0}, Lp1/b/b/a/d;->a()V

    return-void
.end method

.method public b()Z
    .locals 1

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0}, Lp1/b/b/a/d;->b()Z

    move-result v0
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    return v0

    :catch_0
    const/4 v0, 0x0

    return v0
.end method

.method public c()V
    .locals 3

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0}, Lp1/b/b/a/d;->c()V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 2
    sget-object v1, Lp1/b/b/a/f;->f:Ljava/lang/Class;

    const-string v2, "purgeUnexpectedResources"

    invoke-static {v1, v2, v0}, Lp1/b/d/d/a;->f(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Throwable;)V

    :goto_0
    return-void
.end method

.method public d(Ljava/lang/String;Ljava/lang/Object;)Lp1/b/b/a/d$b;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lp1/b/b/a/d;->d(Ljava/lang/String;Ljava/lang/Object;)Lp1/b/b/a/d$b;

    move-result-object p1

    return-object p1
.end method

.method public e(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lp1/b/b/a/d;->e(Ljava/lang/String;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public f(Ljava/lang/String;Ljava/lang/Object;)Z
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lp1/b/b/a/d;->f(Ljava/lang/String;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method public g(Ljava/lang/String;Ljava/lang/Object;)Lp1/b/a/a;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0, p1, p2}, Lp1/b/b/a/d;->g(Ljava/lang/String;Ljava/lang/Object;)Lp1/b/a/a;

    move-result-object p1

    return-object p1
.end method

.method public h()Ljava/util/Collection;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Collection<",
            "Lp1/b/b/a/d$a;",
            ">;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0}, Lp1/b/b/a/d;->h()Ljava/util/Collection;

    move-result-object v0

    return-object v0
.end method

.method public i(Ljava/lang/String;)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0, p1}, Lp1/b/b/a/d;->i(Ljava/lang/String;)J

    move-result-wide v0

    return-wide v0
.end method

.method public j(Lp1/b/b/a/d$a;)J
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lp1/b/b/a/f;->n()Lp1/b/b/a/d;

    move-result-object v0

    invoke-interface {v0, p1}, Lp1/b/b/a/d;->j(Lp1/b/b/a/d$a;)J

    move-result-wide v0

    return-wide v0
.end method

.method k(Ljava/io/File;)V
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    .line 1
    :try_start_0
    invoke-static {p1}, Lcom/facebook/common/file/FileUtils;->a(Ljava/io/File;)V
    :try_end_0
    .catch Lcom/facebook/common/file/FileUtils$CreateDirectoryException; {:try_start_0 .. :try_end_0} :catch_0

    .line 2
    sget-object v0, Lp1/b/b/a/f;->f:Ljava/lang/Class;

    invoke-virtual {p1}, Ljava/io/File;->getAbsolutePath()Ljava/lang/String;

    move-result-object p1

    const-string v1, "Created cache directory %s"

    invoke-static {v0, v1, p1}, Lp1/b/d/d/a;->a(Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Object;)V

    return-void

    :catch_0
    move-exception p1

    .line 3
    iget-object v0, p0, Lp1/b/b/a/f;->d:Lcom/facebook/cache/common/CacheErrorLogger;

    sget-object v1, Lcom/facebook/cache/common/CacheErrorLogger$CacheErrorCategory;->WRITE_CREATE_DIR:Lcom/facebook/cache/common/CacheErrorLogger$CacheErrorCategory;

    sget-object v2, Lp1/b/b/a/f;->f:Ljava/lang/Class;

    const-string v3, "createRootDirectoryIfNecessary"

    invoke-interface {v0, v1, v2, v3, p1}, Lcom/facebook/cache/common/CacheErrorLogger;->a(Lcom/facebook/cache/common/CacheErrorLogger$CacheErrorCategory;Ljava/lang/Class;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 4
    throw p1
.end method

.method m()V
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/b/b/a/f;->e:Lp1/b/b/a/f$a;

    iget-object v0, v0, Lp1/b/b/a/f$a;->a:Lp1/b/b/a/d;

    if-eqz v0, :cond_0

    iget-object v0, p0, Lp1/b/b/a/f;->e:Lp1/b/b/a/f$a;

    iget-object v0, v0, Lp1/b/b/a/f$a;->b:Ljava/io/File;

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lp1/b/b/a/f;->e:Lp1/b/b/a/f$a;

    iget-object v0, v0, Lp1/b/b/a/f$a;->b:Ljava/io/File;

    invoke-static {v0}, Lcom/facebook/common/file/a;->b(Ljava/io/File;)Z

    :cond_0
    return-void
.end method

.method declared-synchronized n()Lp1/b/b/a/d;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-direct {p0}, Lp1/b/b/a/f;->o()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lp1/b/b/a/f;->m()V

    .line 3
    invoke-direct {p0}, Lp1/b/b/a/f;->l()V

    .line 4
    :cond_0
    iget-object v0, p0, Lp1/b/b/a/f;->e:Lp1/b/b/a/f$a;

    iget-object v0, v0, Lp1/b/b/a/f$a;->a:Lp1/b/b/a/d;

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lp1/b/b/a/d;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit p0

    return-object v0

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

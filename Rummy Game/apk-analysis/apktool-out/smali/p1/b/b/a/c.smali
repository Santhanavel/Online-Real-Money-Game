.class public Lp1/b/b/a/c;
.super Ljava/lang/Object;
.source "DiskCacheConfig.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lp1/b/b/a/c$b;
    }
.end annotation


# instance fields
.field private final a:I

.field private final b:Ljava/lang/String;

.field private final c:Lp1/b/d/c/n;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lp1/b/d/c/n<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation
.end field

.field private final d:J

.field private final e:J

.field private final f:J

.field private final g:Lp1/b/b/a/h;

.field private final h:Lcom/facebook/cache/common/CacheErrorLogger;

.field private final i:Lcom/facebook/cache/common/CacheEventListener;

.field private final j:Lp1/b/d/a/b;

.field private final k:Landroid/content/Context;

.field private final l:Z


# direct methods
.method protected constructor <init>(Lp1/b/b/a/c$b;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    invoke-static {p1}, Lp1/b/b/a/c$b;->a(Lp1/b/b/a/c$b;)Landroid/content/Context;

    move-result-object v0

    iput-object v0, p0, Lp1/b/b/a/c;->k:Landroid/content/Context;

    .line 3
    invoke-static {p1}, Lp1/b/b/a/c$b;->b(Lp1/b/b/a/c$b;)Lp1/b/d/c/n;

    move-result-object v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lp1/b/b/a/c;->k:Landroid/content/Context;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 v0, 0x1

    :goto_1
    const-string v1, "Either a non-null context or a base directory path or supplier must be provided."

    .line 4
    invoke-static {v0, v1}, Lp1/b/d/c/k;->j(ZLjava/lang/Object;)V

    .line 5
    invoke-static {p1}, Lp1/b/b/a/c$b;->b(Lp1/b/b/a/c$b;)Lp1/b/d/c/n;

    move-result-object v0

    if-nez v0, :cond_2

    iget-object v0, p0, Lp1/b/b/a/c;->k:Landroid/content/Context;

    if-eqz v0, :cond_2

    .line 6
    new-instance v0, Lp1/b/b/a/c$a;

    invoke-direct {v0, p0}, Lp1/b/b/a/c$a;-><init>(Lp1/b/b/a/c;)V

    invoke-static {p1, v0}, Lp1/b/b/a/c$b;->d(Lp1/b/b/a/c$b;Lp1/b/d/c/n;)Lp1/b/d/c/n;

    .line 7
    :cond_2
    invoke-static {p1}, Lp1/b/b/a/c$b;->g(Lp1/b/b/a/c$b;)I

    move-result v0

    iput v0, p0, Lp1/b/b/a/c;->a:I

    .line 8
    invoke-static {p1}, Lp1/b/b/a/c$b;->h(Lp1/b/b/a/c$b;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Ljava/lang/String;

    iput-object v0, p0, Lp1/b/b/a/c;->b:Ljava/lang/String;

    .line 9
    invoke-static {p1}, Lp1/b/b/a/c$b;->b(Lp1/b/b/a/c$b;)Lp1/b/d/c/n;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lp1/b/d/c/n;

    iput-object v0, p0, Lp1/b/b/a/c;->c:Lp1/b/d/c/n;

    .line 10
    invoke-static {p1}, Lp1/b/b/a/c$b;->i(Lp1/b/b/a/c$b;)J

    move-result-wide v0

    iput-wide v0, p0, Lp1/b/b/a/c;->d:J

    .line 11
    invoke-static {p1}, Lp1/b/b/a/c$b;->j(Lp1/b/b/a/c$b;)J

    move-result-wide v0

    iput-wide v0, p0, Lp1/b/b/a/c;->e:J

    .line 12
    invoke-static {p1}, Lp1/b/b/a/c$b;->k(Lp1/b/b/a/c$b;)J

    move-result-wide v0

    iput-wide v0, p0, Lp1/b/b/a/c;->f:J

    .line 13
    invoke-static {p1}, Lp1/b/b/a/c$b;->l(Lp1/b/b/a/c$b;)Lp1/b/b/a/h;

    move-result-object v0

    invoke-static {v0}, Lp1/b/d/c/k;->g(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v0, Lp1/b/b/a/h;

    iput-object v0, p0, Lp1/b/b/a/c;->g:Lp1/b/b/a/h;

    .line 14
    invoke-static {p1}, Lp1/b/b/a/c$b;->m(Lp1/b/b/a/c$b;)Lcom/facebook/cache/common/CacheErrorLogger;

    move-result-object v0

    if-nez v0, :cond_3

    .line 15
    invoke-static {}, Lcom/facebook/cache/common/e;->b()Lcom/facebook/cache/common/e;

    move-result-object v0

    goto :goto_2

    .line 16
    :cond_3
    invoke-static {p1}, Lp1/b/b/a/c$b;->m(Lp1/b/b/a/c$b;)Lcom/facebook/cache/common/CacheErrorLogger;

    move-result-object v0

    :goto_2
    iput-object v0, p0, Lp1/b/b/a/c;->h:Lcom/facebook/cache/common/CacheErrorLogger;

    .line 17
    invoke-static {p1}, Lp1/b/b/a/c$b;->c(Lp1/b/b/a/c$b;)Lcom/facebook/cache/common/CacheEventListener;

    move-result-object v0

    if-nez v0, :cond_4

    .line 18
    invoke-static {}, Lcom/facebook/cache/common/f;->i()Lcom/facebook/cache/common/f;

    move-result-object v0

    goto :goto_3

    .line 19
    :cond_4
    invoke-static {p1}, Lp1/b/b/a/c$b;->c(Lp1/b/b/a/c$b;)Lcom/facebook/cache/common/CacheEventListener;

    move-result-object v0

    :goto_3
    iput-object v0, p0, Lp1/b/b/a/c;->i:Lcom/facebook/cache/common/CacheEventListener;

    .line 20
    invoke-static {p1}, Lp1/b/b/a/c$b;->e(Lp1/b/b/a/c$b;)Lp1/b/d/a/b;

    move-result-object v0

    if-nez v0, :cond_5

    .line 21
    invoke-static {}, Lp1/b/d/a/c;->b()Lp1/b/d/a/c;

    move-result-object v0

    goto :goto_4

    .line 22
    :cond_5
    invoke-static {p1}, Lp1/b/b/a/c$b;->e(Lp1/b/b/a/c$b;)Lp1/b/d/a/b;

    move-result-object v0

    :goto_4
    iput-object v0, p0, Lp1/b/b/a/c;->j:Lp1/b/d/a/b;

    .line 23
    invoke-static {p1}, Lp1/b/b/a/c$b;->f(Lp1/b/b/a/c$b;)Z

    move-result p1

    iput-boolean p1, p0, Lp1/b/b/a/c;->l:Z

    return-void
.end method

.method static synthetic a(Lp1/b/b/a/c;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lp1/b/b/a/c;->k:Landroid/content/Context;

    return-object p0
.end method

.method public static m(Landroid/content/Context;)Lp1/b/b/a/c$b;
    .locals 2

    .line 1
    new-instance v0, Lp1/b/b/a/c$b;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lp1/b/b/a/c$b;-><init>(Landroid/content/Context;Lp1/b/b/a/c$a;)V

    return-object v0
.end method


# virtual methods
.method public b()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/b/b/a/c;->b:Ljava/lang/String;

    return-object v0
.end method

.method public c()Lp1/b/d/c/n;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lp1/b/d/c/n<",
            "Ljava/io/File;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lp1/b/b/a/c;->c:Lp1/b/d/c/n;

    return-object v0
.end method

.method public d()Lcom/facebook/cache/common/CacheErrorLogger;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/b/b/a/c;->h:Lcom/facebook/cache/common/CacheErrorLogger;

    return-object v0
.end method

.method public e()Lcom/facebook/cache/common/CacheEventListener;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/b/b/a/c;->i:Lcom/facebook/cache/common/CacheEventListener;

    return-object v0
.end method

.method public f()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lp1/b/b/a/c;->d:J

    return-wide v0
.end method

.method public g()Lp1/b/d/a/b;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/b/b/a/c;->j:Lp1/b/d/a/b;

    return-object v0
.end method

.method public h()Lp1/b/b/a/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lp1/b/b/a/c;->g:Lp1/b/b/a/h;

    return-object v0
.end method

.method public i()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lp1/b/b/a/c;->l:Z

    return v0
.end method

.method public j()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lp1/b/b/a/c;->e:J

    return-wide v0
.end method

.method public k()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lp1/b/b/a/c;->f:J

    return-wide v0
.end method

.method public l()I
    .locals 1

    .line 1
    iget v0, p0, Lp1/b/b/a/c;->a:I

    return v0
.end method

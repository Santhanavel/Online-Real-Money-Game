.class public Lcom/google/firebase/crashlytics/e;
.super Ljava/lang/Object;
.source "AnalyticsDeferredProxy.java"


# instance fields
.field private final a:Lcom/google/firebase/m/a;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/firebase/m/a<",
            "Lcom/google/firebase/analytics/a/a;",
            ">;"
        }
    .end annotation
.end field

.field private volatile b:Lcom/google/firebase/crashlytics/h/h/a;

.field private volatile c:Lcom/google/firebase/crashlytics/h/i/b;

.field private final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/firebase/crashlytics/h/i/a;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/google/firebase/m/a;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/m/a<",
            "Lcom/google/firebase/analytics/a/a;",
            ">;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/h/i/c;

    invoke-direct {v0}, Lcom/google/firebase/crashlytics/h/i/c;-><init>()V

    new-instance v1, Lcom/google/firebase/crashlytics/h/h/f;

    invoke-direct {v1}, Lcom/google/firebase/crashlytics/h/h/f;-><init>()V

    invoke-direct {p0, p1, v0, v1}, Lcom/google/firebase/crashlytics/e;-><init>(Lcom/google/firebase/m/a;Lcom/google/firebase/crashlytics/h/i/b;Lcom/google/firebase/crashlytics/h/h/a;)V

    return-void
.end method

.method public constructor <init>(Lcom/google/firebase/m/a;Lcom/google/firebase/crashlytics/h/i/b;Lcom/google/firebase/crashlytics/h/h/a;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/firebase/m/a<",
            "Lcom/google/firebase/analytics/a/a;",
            ">;",
            "Lcom/google/firebase/crashlytics/h/i/b;",
            "Lcom/google/firebase/crashlytics/h/h/a;",
            ")V"
        }
    .end annotation

    .line 2
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 3
    iput-object p1, p0, Lcom/google/firebase/crashlytics/e;->a:Lcom/google/firebase/m/a;

    .line 4
    iput-object p2, p0, Lcom/google/firebase/crashlytics/e;->c:Lcom/google/firebase/crashlytics/h/i/b;

    .line 5
    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/crashlytics/e;->d:Ljava/util/List;

    .line 6
    iput-object p3, p0, Lcom/google/firebase/crashlytics/e;->b:Lcom/google/firebase/crashlytics/h/h/a;

    .line 7
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/e;->c()V

    return-void
.end method

.method private c()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/e;->a:Lcom/google/firebase/m/a;

    new-instance v1, Lcom/google/firebase/crashlytics/c;

    invoke-direct {v1, p0}, Lcom/google/firebase/crashlytics/c;-><init>(Lcom/google/firebase/crashlytics/e;)V

    invoke-interface {v0, v1}, Lcom/google/firebase/m/a;->a(Lcom/google/firebase/m/a$a;)V

    return-void
.end method

.method private static g(Lcom/google/firebase/analytics/a/a;Lcom/google/firebase/crashlytics/f;)Lcom/google/firebase/analytics/a/a$a;
    .locals 2

    const-string v0, "clx"

    .line 1
    invoke-interface {p0, v0, p1}, Lcom/google/firebase/analytics/a/a;->g(Ljava/lang/String;Lcom/google/firebase/analytics/a/a$b;)Lcom/google/firebase/analytics/a/a$a;

    move-result-object v0

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "Could not register AnalyticsConnectorListener with Crashlytics origin."

    .line 3
    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    const-string v0, "crash"

    .line 4
    invoke-interface {p0, v0, p1}, Lcom/google/firebase/analytics/a/a;->g(Ljava/lang/String;Lcom/google/firebase/analytics/a/a$b;)Lcom/google/firebase/analytics/a/a$a;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 5
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p0

    const-string p1, "A new version of the Google Analytics for Firebase SDK is now available. For improved performance and compatibility with Crashlytics, please update to the latest version."

    .line 6
    invoke-virtual {p0, p1}, Lcom/google/firebase/crashlytics/h/f;->k(Ljava/lang/String;)V

    :cond_0
    return-object v0
.end method


# virtual methods
.method public a()Lcom/google/firebase/crashlytics/h/h/a;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/a;

    invoke-direct {v0, p0}, Lcom/google/firebase/crashlytics/a;-><init>(Lcom/google/firebase/crashlytics/e;)V

    return-object v0
.end method

.method public b()Lcom/google/firebase/crashlytics/h/i/b;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/b;

    invoke-direct {v0, p0}, Lcom/google/firebase/crashlytics/b;-><init>(Lcom/google/firebase/crashlytics/e;)V

    return-object v0
.end method

.method public synthetic d(Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/e;->b:Lcom/google/firebase/crashlytics/h/h/a;

    invoke-interface {v0, p1, p2}, Lcom/google/firebase/crashlytics/h/h/a;->a(Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method

.method public synthetic e(Lcom/google/firebase/crashlytics/h/i/a;)V
    .locals 1

    .line 1
    monitor-enter p0

    .line 2
    :try_start_0
    iget-object v0, p0, Lcom/google/firebase/crashlytics/e;->c:Lcom/google/firebase/crashlytics/h/i/b;

    instance-of v0, v0, Lcom/google/firebase/crashlytics/h/i/c;

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/google/firebase/crashlytics/e;->d:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    :cond_0
    iget-object v0, p0, Lcom/google/firebase/crashlytics/e;->c:Lcom/google/firebase/crashlytics/h/i/b;

    invoke-interface {v0, p1}, Lcom/google/firebase/crashlytics/h/i/b;->a(Lcom/google/firebase/crashlytics/h/i/a;)V

    .line 5
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public synthetic f(Lcom/google/firebase/m/b;)V
    .locals 5

    .line 1
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object v0

    const-string v1, "AnalyticsConnector now available."

    invoke-virtual {v0, v1}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 2
    invoke-interface {p1}, Lcom/google/firebase/m/b;->get()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/firebase/analytics/a/a;

    .line 3
    new-instance v0, Lcom/google/firebase/crashlytics/h/h/e;

    invoke-direct {v0, p1}, Lcom/google/firebase/crashlytics/h/h/e;-><init>(Lcom/google/firebase/analytics/a/a;)V

    .line 4
    new-instance v1, Lcom/google/firebase/crashlytics/f;

    invoke-direct {v1}, Lcom/google/firebase/crashlytics/f;-><init>()V

    .line 5
    invoke-static {p1, v1}, Lcom/google/firebase/crashlytics/e;->g(Lcom/google/firebase/analytics/a/a;Lcom/google/firebase/crashlytics/f;)Lcom/google/firebase/analytics/a/a$a;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 6
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p1

    const-string v2, "Registered Firebase Analytics listener."

    invoke-virtual {p1, v2}, Lcom/google/firebase/crashlytics/h/f;->b(Ljava/lang/String;)V

    .line 7
    new-instance p1, Lcom/google/firebase/crashlytics/h/h/d;

    invoke-direct {p1}, Lcom/google/firebase/crashlytics/h/h/d;-><init>()V

    .line 8
    new-instance v2, Lcom/google/firebase/crashlytics/h/h/c;

    const/16 v3, 0x1f4

    sget-object v4, Ljava/util/concurrent/TimeUnit;->MILLISECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-direct {v2, v0, v3, v4}, Lcom/google/firebase/crashlytics/h/h/c;-><init>(Lcom/google/firebase/crashlytics/h/h/e;ILjava/util/concurrent/TimeUnit;)V

    .line 9
    monitor-enter p0

    .line 10
    :try_start_0
    iget-object v0, p0, Lcom/google/firebase/crashlytics/e;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/firebase/crashlytics/h/i/a;

    .line 11
    invoke-virtual {p1, v3}, Lcom/google/firebase/crashlytics/h/h/d;->a(Lcom/google/firebase/crashlytics/h/i/a;)V

    goto :goto_0

    .line 12
    :cond_0
    invoke-virtual {v1, p1}, Lcom/google/firebase/crashlytics/f;->d(Lcom/google/firebase/crashlytics/h/h/b;)V

    .line 13
    invoke-virtual {v1, v2}, Lcom/google/firebase/crashlytics/f;->e(Lcom/google/firebase/crashlytics/h/h/b;)V

    .line 14
    iput-object p1, p0, Lcom/google/firebase/crashlytics/e;->c:Lcom/google/firebase/crashlytics/h/i/b;

    .line 15
    iput-object v2, p0, Lcom/google/firebase/crashlytics/e;->b:Lcom/google/firebase/crashlytics/h/h/a;

    .line 16
    monitor-exit p0

    goto :goto_1

    :catchall_0
    move-exception p1

    monitor-exit p0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1

    .line 17
    :cond_1
    invoke-static {}, Lcom/google/firebase/crashlytics/h/f;->f()Lcom/google/firebase/crashlytics/h/f;

    move-result-object p1

    const-string v0, "Could not register Firebase Analytics listener; a listener is already registered."

    .line 18
    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/h/f;->k(Ljava/lang/String;)V

    :goto_1
    return-void
.end method

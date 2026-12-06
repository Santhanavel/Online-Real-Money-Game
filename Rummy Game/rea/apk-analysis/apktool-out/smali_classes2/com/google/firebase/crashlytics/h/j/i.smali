.class public Lcom/google/firebase/crashlytics/h/j/i;
.super Ljava/lang/Object;
.source "UserMetadata.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/crashlytics/h/j/i$a;
    }
.end annotation


# instance fields
.field private final a:Lcom/google/firebase/crashlytics/h/j/f;

.field private final b:Lcom/google/firebase/crashlytics/internal/common/n;

.field private final c:Ljava/lang/String;

.field private final d:Lcom/google/firebase/crashlytics/h/j/i$a;

.field private final e:Lcom/google/firebase/crashlytics/h/j/i$a;

.field private final f:Ljava/util/concurrent/atomic/AtomicMarkableReference;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/concurrent/atomic/AtomicMarkableReference<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Lcom/google/firebase/crashlytics/h/l/f;Lcom/google/firebase/crashlytics/internal/common/n;)V
    .locals 3

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Lcom/google/firebase/crashlytics/h/j/i$a;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Lcom/google/firebase/crashlytics/h/j/i$a;-><init>(Lcom/google/firebase/crashlytics/h/j/i;Z)V

    iput-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->d:Lcom/google/firebase/crashlytics/h/j/i$a;

    .line 3
    new-instance v0, Lcom/google/firebase/crashlytics/h/j/i$a;

    const/4 v2, 0x1

    invoke-direct {v0, p0, v2}, Lcom/google/firebase/crashlytics/h/j/i$a;-><init>(Lcom/google/firebase/crashlytics/h/j/i;Z)V

    iput-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->e:Lcom/google/firebase/crashlytics/h/j/i$a;

    .line 4
    new-instance v0, Ljava/util/concurrent/atomic/AtomicMarkableReference;

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;-><init>(Ljava/lang/Object;Z)V

    iput-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    .line 5
    iput-object p1, p0, Lcom/google/firebase/crashlytics/h/j/i;->c:Ljava/lang/String;

    .line 6
    new-instance p1, Lcom/google/firebase/crashlytics/h/j/f;

    invoke-direct {p1, p2}, Lcom/google/firebase/crashlytics/h/j/f;-><init>(Lcom/google/firebase/crashlytics/h/l/f;)V

    iput-object p1, p0, Lcom/google/firebase/crashlytics/h/j/i;->a:Lcom/google/firebase/crashlytics/h/j/f;

    .line 7
    iput-object p3, p0, Lcom/google/firebase/crashlytics/h/j/i;->b:Lcom/google/firebase/crashlytics/internal/common/n;

    return-void
.end method

.method static synthetic a(Lcom/google/firebase/crashlytics/h/j/i;)Lcom/google/firebase/crashlytics/internal/common/n;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/h/j/i;->b:Lcom/google/firebase/crashlytics/internal/common/n;

    return-object p0
.end method

.method static synthetic b(Lcom/google/firebase/crashlytics/h/j/i;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/h/j/i;->c:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic c(Lcom/google/firebase/crashlytics/h/j/i;)Lcom/google/firebase/crashlytics/h/j/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/google/firebase/crashlytics/h/j/i;->a:Lcom/google/firebase/crashlytics/h/j/f;

    return-object p0
.end method

.method public static h(Ljava/lang/String;Lcom/google/firebase/crashlytics/h/l/f;Lcom/google/firebase/crashlytics/internal/common/n;)Lcom/google/firebase/crashlytics/h/j/i;
    .locals 3

    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/h/j/f;

    invoke-direct {v0, p1}, Lcom/google/firebase/crashlytics/h/j/f;-><init>(Lcom/google/firebase/crashlytics/h/l/f;)V

    .line 2
    new-instance v1, Lcom/google/firebase/crashlytics/h/j/i;

    invoke-direct {v1, p0, p1, p2}, Lcom/google/firebase/crashlytics/h/j/i;-><init>(Ljava/lang/String;Lcom/google/firebase/crashlytics/h/l/f;Lcom/google/firebase/crashlytics/internal/common/n;)V

    .line 3
    iget-object p1, v1, Lcom/google/firebase/crashlytics/h/j/i;->d:Lcom/google/firebase/crashlytics/h/j/i$a;

    iget-object p1, p1, Lcom/google/firebase/crashlytics/h/j/i$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/firebase/crashlytics/h/j/d;

    const/4 p2, 0x0

    invoke-virtual {v0, p0, p2}, Lcom/google/firebase/crashlytics/h/j/f;->g(Ljava/lang/String;Z)Ljava/util/Map;

    move-result-object v2

    invoke-virtual {p1, v2}, Lcom/google/firebase/crashlytics/h/j/d;->e(Ljava/util/Map;)V

    .line 4
    iget-object p1, v1, Lcom/google/firebase/crashlytics/h/j/i;->e:Lcom/google/firebase/crashlytics/h/j/i$a;

    iget-object p1, p1, Lcom/google/firebase/crashlytics/h/j/i$a;->a:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    invoke-virtual {p1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lcom/google/firebase/crashlytics/h/j/d;

    const/4 v2, 0x1

    invoke-virtual {v0, p0, v2}, Lcom/google/firebase/crashlytics/h/j/f;->g(Ljava/lang/String;Z)Ljava/util/Map;

    move-result-object v2

    invoke-virtual {p1, v2}, Lcom/google/firebase/crashlytics/h/j/d;->e(Ljava/util/Map;)V

    .line 5
    iget-object p1, v1, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    invoke-virtual {v0, p0}, Lcom/google/firebase/crashlytics/h/j/f;->h(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p1, p0, p2}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->set(Ljava/lang/Object;Z)V

    return-object v1
.end method

.method public static i(Ljava/lang/String;Lcom/google/firebase/crashlytics/h/l/f;)Ljava/lang/String;
    .locals 1

    .line 1
    new-instance v0, Lcom/google/firebase/crashlytics/h/j/f;

    invoke-direct {v0, p1}, Lcom/google/firebase/crashlytics/h/j/f;-><init>(Lcom/google/firebase/crashlytics/h/l/f;)V

    invoke-virtual {v0, p0}, Lcom/google/firebase/crashlytics/h/j/f;->h(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method private j()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->isMarked()Z

    move-result v1

    const/4 v2, 0x0

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {p0}, Lcom/google/firebase/crashlytics/h/j/i;->f()Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x1

    .line 4
    iget-object v4, p0, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    invoke-virtual {v4, v1, v2}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->set(Ljava/lang/Object;Z)V

    const/4 v2, 0x1

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 5
    :goto_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    if-eqz v2, :cond_1

    .line 6
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->a:Lcom/google/firebase/crashlytics/h/j/f;

    iget-object v2, p0, Lcom/google/firebase/crashlytics/h/j/i;->c:Ljava/lang/String;

    invoke-virtual {v0, v2, v1}, Lcom/google/firebase/crashlytics/h/j/f;->m(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void

    :catchall_0
    move-exception v1

    .line 7
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v1
.end method


# virtual methods
.method public d()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->d:Lcom/google/firebase/crashlytics/h/j/i$a;

    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/h/j/i$a;->a()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public e()Ljava/util/Map;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->e:Lcom/google/firebase/crashlytics/h/j/i$a;

    invoke-virtual {v0}, Lcom/google/firebase/crashlytics/h/j/i$a;->a()Ljava/util/Map;

    move-result-object v0

    return-object v0
.end method

.method public f()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public synthetic g()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Lcom/google/firebase/crashlytics/h/j/i;->j()V

    const/4 v0, 0x0

    return-object v0
.end method

.method public k(Ljava/lang/String;Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->d:Lcom/google/firebase/crashlytics/h/j/i$a;

    invoke-virtual {v0, p1, p2}, Lcom/google/firebase/crashlytics/h/j/i$a;->e(Ljava/lang/String;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public l(Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->d:Lcom/google/firebase/crashlytics/h/j/i$a;

    invoke-virtual {v0, p1}, Lcom/google/firebase/crashlytics/h/j/i$a;->f(Ljava/util/Map;)V

    return-void
.end method

.method public m(Ljava/lang/String;)V
    .locals 3

    const/16 v0, 0x400

    .line 1
    invoke-static {p1, v0}, Lcom/google/firebase/crashlytics/h/j/d;->c(Ljava/lang/String;I)Ljava/lang/String;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    invoke-virtual {v1}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->getReference()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    .line 4
    invoke-static {p1, v1}, Lcom/google/firebase/crashlytics/internal/common/CommonUtils;->A(Ljava/lang/String;Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 5
    monitor-exit v0

    return-void

    .line 6
    :cond_0
    iget-object v1, p0, Lcom/google/firebase/crashlytics/h/j/i;->f:Ljava/util/concurrent/atomic/AtomicMarkableReference;

    const/4 v2, 0x1

    invoke-virtual {v1, p1, v2}, Ljava/util/concurrent/atomic/AtomicMarkableReference;->set(Ljava/lang/Object;Z)V

    .line 7
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    iget-object p1, p0, Lcom/google/firebase/crashlytics/h/j/i;->b:Lcom/google/firebase/crashlytics/internal/common/n;

    new-instance v0, Lcom/google/firebase/crashlytics/h/j/b;

    invoke-direct {v0, p0}, Lcom/google/firebase/crashlytics/h/j/b;-><init>(Lcom/google/firebase/crashlytics/h/j/i;)V

    invoke-virtual {p1, v0}, Lcom/google/firebase/crashlytics/internal/common/n;->h(Ljava/util/concurrent/Callable;)Lcom/google/android/gms/tasks/Task;

    return-void

    :catchall_0
    move-exception p1

    .line 9
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

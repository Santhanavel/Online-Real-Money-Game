.class public Lcom/clevertap/android/sdk/task/Task;
.super Ljava/lang/Object;
.source "Task.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/clevertap/android/sdk/task/Task$STATE;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field protected final a:Lcom/clevertap/android/sdk/n;

.field protected final b:Ljava/util/concurrent/Executor;

.field protected final c:Ljava/util/concurrent/Executor;

.field protected final d:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Object<",
            "Ljava/lang/Exception;",
            ">;>;"
        }
    .end annotation
.end field

.field protected e:Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TTResult;"
        }
    .end annotation
.end field

.field protected final f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/clevertap/android/sdk/task/i<",
            "TTResult;>;>;"
        }
    .end annotation
.end field

.field private final g:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/n;Ljava/util/concurrent/Executor;Ljava/util/concurrent/Executor;Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/task/Task;->d:Ljava/util/List;

    .line 3
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/task/Task;->f:Ljava/util/List;

    .line 4
    sget-object v0, Lcom/clevertap/android/sdk/task/Task$STATE;->READY_TO_RUN:Lcom/clevertap/android/sdk/task/Task$STATE;

    .line 5
    iput-object p2, p0, Lcom/clevertap/android/sdk/task/Task;->c:Ljava/util/concurrent/Executor;

    .line 6
    iput-object p3, p0, Lcom/clevertap/android/sdk/task/Task;->b:Ljava/util/concurrent/Executor;

    .line 7
    iput-object p1, p0, Lcom/clevertap/android/sdk/task/Task;->a:Lcom/clevertap/android/sdk/n;

    .line 8
    iput-object p4, p0, Lcom/clevertap/android/sdk/task/Task;->g:Ljava/lang/String;

    return-void
.end method

.method static synthetic a(Lcom/clevertap/android/sdk/task/Task;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/task/Task;->g:Ljava/lang/String;

    return-object p0
.end method

.method private e(Ljava/lang/String;Ljava/util/concurrent/Callable;)Ljava/lang/Runnable;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Callable<",
            "TTResult;>;)",
            "Ljava/lang/Runnable;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/clevertap/android/sdk/task/Task$a;

    invoke-direct {v0, p0, p1, p2}, Lcom/clevertap/android/sdk/task/Task$a;-><init>(Lcom/clevertap/android/sdk/task/Task;Ljava/lang/String;Ljava/util/concurrent/Callable;)V

    return-object v0
.end method


# virtual methods
.method public b(Lcom/clevertap/android/sdk/task/g;)Lcom/clevertap/android/sdk/task/Task;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/clevertap/android/sdk/task/g<",
            "TTResult;>;)",
            "Lcom/clevertap/android/sdk/task/Task<",
            "TTResult;>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/task/Task;->b:Ljava/util/concurrent/Executor;

    invoke-virtual {p0, v0, p1}, Lcom/clevertap/android/sdk/task/Task;->c(Ljava/util/concurrent/Executor;Lcom/clevertap/android/sdk/task/g;)Lcom/clevertap/android/sdk/task/Task;

    return-object p0
.end method

.method public c(Ljava/util/concurrent/Executor;Lcom/clevertap/android/sdk/task/g;)Lcom/clevertap/android/sdk/task/Task;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lcom/clevertap/android/sdk/task/g<",
            "TTResult;>;)",
            "Lcom/clevertap/android/sdk/task/Task<",
            "TTResult;>;"
        }
    .end annotation

    if-eqz p2, :cond_0

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/task/Task;->f:Ljava/util/List;

    new-instance v1, Lcom/clevertap/android/sdk/task/i;

    iget-object v2, p0, Lcom/clevertap/android/sdk/task/Task;->a:Lcom/clevertap/android/sdk/n;

    invoke-direct {v1, p1, p2, v2}, Lcom/clevertap/android/sdk/task/i;-><init>(Ljava/util/concurrent/Executor;Lcom/clevertap/android/sdk/task/g;Lcom/clevertap/android/sdk/n;)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_0
    return-object p0
.end method

.method public d(Ljava/lang/String;Ljava/util/concurrent/Callable;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Callable<",
            "TTResult;>;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/task/Task;->c:Ljava/util/concurrent/Executor;

    invoke-direct {p0, p1, p2}, Lcom/clevertap/android/sdk/task/Task;->e(Ljava/lang/String;Ljava/util/concurrent/Callable;)Ljava/lang/Runnable;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.method f(Ljava/lang/Exception;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/task/Task$STATE;->FAILED:Lcom/clevertap/android/sdk/task/Task$STATE;

    invoke-virtual {p0, v0}, Lcom/clevertap/android/sdk/task/Task;->i(Lcom/clevertap/android/sdk/task/Task$STATE;)V

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/task/Task;->d:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/clevertap/android/sdk/task/c;

    .line 3
    invoke-virtual {v1, p1}, Lcom/clevertap/android/sdk/task/c;->a(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method g(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTResult;)V"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/clevertap/android/sdk/task/Task$STATE;->SUCCESS:Lcom/clevertap/android/sdk/task/Task$STATE;

    invoke-virtual {p0, v0}, Lcom/clevertap/android/sdk/task/Task;->i(Lcom/clevertap/android/sdk/task/Task$STATE;)V

    .line 2
    invoke-virtual {p0, p1}, Lcom/clevertap/android/sdk/task/Task;->h(Ljava/lang/Object;)V

    .line 3
    iget-object p1, p0, Lcom/clevertap/android/sdk/task/Task;->f:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_0
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/clevertap/android/sdk/task/c;

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/task/Task;->e:Ljava/lang/Object;

    invoke-virtual {v0, v1}, Lcom/clevertap/android/sdk/task/c;->a(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    return-void
.end method

.method h(Ljava/lang/Object;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTResult;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/task/Task;->e:Ljava/lang/Object;

    return-void
.end method

.method i(Lcom/clevertap/android/sdk/task/Task$STATE;)V
    .locals 0

    return-void
.end method

.method public j(Ljava/lang/String;Ljava/util/concurrent/Callable;)Ljava/util/concurrent/Future;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/concurrent/Callable<",
            "TTResult;>;)",
            "Ljava/util/concurrent/Future<",
            "*>;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/task/Task;->c:Ljava/util/concurrent/Executor;

    instance-of v1, v0, Ljava/util/concurrent/ExecutorService;

    if-eqz v1, :cond_0

    .line 2
    check-cast v0, Ljava/util/concurrent/ExecutorService;

    invoke-direct {p0, p1, p2}, Lcom/clevertap/android/sdk/task/Task;->e(Ljava/lang/String;Ljava/util/concurrent/Callable;)Ljava/lang/Runnable;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/concurrent/ExecutorService;->submit(Ljava/lang/Runnable;)Ljava/util/concurrent/Future;

    move-result-object p1

    return-object p1

    .line 3
    :cond_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "Can\'t use this method without ExecutorService, Use Execute alternatively "

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

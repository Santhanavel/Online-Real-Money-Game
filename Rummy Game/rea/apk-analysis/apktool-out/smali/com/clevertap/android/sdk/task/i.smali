.class Lcom/clevertap/android/sdk/task/i;
.super Lcom/clevertap/android/sdk/task/c;
.source "SuccessExecutable.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<TResult:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/clevertap/android/sdk/task/c<",
        "TTResult;>;"
    }
.end annotation


# instance fields
.field private final b:Lcom/clevertap/android/sdk/task/g;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/clevertap/android/sdk/task/g<",
            "TTResult;>;"
        }
    .end annotation
.end field


# direct methods
.method protected constructor <init>(Ljava/util/concurrent/Executor;Lcom/clevertap/android/sdk/task/g;Lcom/clevertap/android/sdk/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/concurrent/Executor;",
            "Lcom/clevertap/android/sdk/task/g<",
            "TTResult;>;",
            "Lcom/clevertap/android/sdk/n;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/task/c;-><init>(Ljava/util/concurrent/Executor;)V

    .line 2
    iput-object p2, p0, Lcom/clevertap/android/sdk/task/i;->b:Lcom/clevertap/android/sdk/task/g;

    return-void
.end method

.method static synthetic b(Lcom/clevertap/android/sdk/task/i;)Lcom/clevertap/android/sdk/task/g;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/clevertap/android/sdk/task/i;->b:Lcom/clevertap/android/sdk/task/g;

    return-object p0
.end method


# virtual methods
.method a(Ljava/lang/Object;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TTResult;)V"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/task/c;->a:Ljava/util/concurrent/Executor;

    new-instance v1, Lcom/clevertap/android/sdk/task/i$a;

    invoke-direct {v1, p0, p1}, Lcom/clevertap/android/sdk/task/i$a;-><init>(Lcom/clevertap/android/sdk/task/i;Ljava/lang/Object;)V

    invoke-interface {v0, v1}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method

.class final Lcom/google/firebase/crash/g;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Lcom/google/android/gms/internal/crash/k;",
        ">;"
    }
.end annotation


# instance fields
.field private final synthetic a:Lcom/google/firebase/crash/f;


# direct methods
.method constructor <init>(Lcom/google/firebase/crash/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/firebase/crash/g;->a:Lcom/google/firebase/crash/f;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/google/firebase/crash/g;->a:Lcom/google/firebase/crash/f;

    invoke-virtual {v0}, Lcom/google/firebase/crash/f;->c()Lcom/google/android/gms/internal/crash/k;

    move-result-object v0

    return-object v0
.end method

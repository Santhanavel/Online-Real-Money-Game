.class public interface abstract Lkotlinx/coroutines/z1;
.super Ljava/lang/Object;
.source "Job.kt"

# interfaces
.implements Lkotlin/t/g$b;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lkotlinx/coroutines/z1$b;,
        Lkotlinx/coroutines/z1$a;
    }
.end annotation


# static fields
.field public static final Q:Lkotlinx/coroutines/z1$b;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    sget-object v0, Lkotlinx/coroutines/z1$b;->a:Lkotlinx/coroutines/z1$b;

    sput-object v0, Lkotlinx/coroutines/z1;->Q:Lkotlinx/coroutines/z1$b;

    .line 1
    invoke-static {}, Lkotlinx/coroutines/k0;->b()V

    return-void
.end method


# virtual methods
.method public abstract H()Z
.end method

.method public abstract L(Lkotlinx/coroutines/v;)Lkotlinx/coroutines/t;
.end method

.method public abstract a()Z
.end method

.method public abstract b(Ljava/util/concurrent/CancellationException;)V
.end method

.method public abstract isCancelled()Z
.end method

.method public abstract l(Lkotlin/t/d;)Ljava/lang/Object;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation
.end method

.method public abstract m(ZZLkotlin/u/c/l;)Lkotlinx/coroutines/f1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(ZZ",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lkotlin/q;",
            ">;)",
            "Lkotlinx/coroutines/f1;"
        }
    .end annotation
.end method

.method public abstract p()Ljava/util/concurrent/CancellationException;
.end method

.method public abstract start()Z
.end method

.method public abstract x(Lkotlin/u/c/l;)Lkotlinx/coroutines/f1;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/c/l<",
            "-",
            "Ljava/lang/Throwable;",
            "Lkotlin/q;",
            ">;)",
            "Lkotlinx/coroutines/f1;"
        }
    .end annotation
.end method

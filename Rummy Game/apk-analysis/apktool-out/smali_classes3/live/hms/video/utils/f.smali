.class public final Llive/hms/video/utils/f;
.super Ljava/lang/Object;
.source "CoroutineExceptionTracker.kt"


# direct methods
.method public static final a(Ljava/lang/String;)Lkotlinx/coroutines/j0;
    .locals 2

    const-string v0, "tag"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lkotlinx/coroutines/j0;->P:Lkotlinx/coroutines/j0$a;

    new-instance v1, Llive/hms/video/utils/f$a;

    invoke-direct {v1, v0, p0}, Llive/hms/video/utils/f$a;-><init>(Lkotlinx/coroutines/j0$a;Ljava/lang/String;)V

    return-object v1
.end method

.class final Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;
.super Lkotlin/t/j/a/k;
.source "MuteOnPhoneCallManager.kt"

# interfaces
.implements Lkotlin/u/c/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/b;->d(Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/q<",
        "Lkotlinx/coroutines/flow/f<",
        "-",
        "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
        ">;",
        "Ljava/lang/Throwable;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.managers.local.muteonphonecall.MuteOnPhoneCallManager$onPhoneCallManager$3"
    f = "MuteOnPhoneCallManager.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field synthetic c:Ljava/lang/Object;

.field final synthetic d:Llive/hms/video/sdk/managers/local/muteonphonecall/b;


# direct methods
.method constructor <init>(Llive/hms/video/sdk/managers/local/muteonphonecall/b;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/b;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/flow/f;Ljava/lang/Throwable;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "-",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;",
            "Ljava/lang/Throwable;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p1, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;

    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-direct {p1, v0, p3}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;-><init>(Llive/hms/video/sdk/managers/local/muteonphonecall/b;Lkotlin/t/d;)V

    iput-object p2, p1, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;->c:Ljava/lang/Object;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    const/4 p1, 0x0

    throw p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/flow/f;

    check-cast p2, Ljava/lang/Throwable;

    check-cast p3, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2, p3}, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;->a(Lkotlinx/coroutines/flow/f;Ljava/lang/Throwable;Lkotlin/t/d;)Ljava/lang/Object;

    const/4 p1, 0x0

    throw p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;->b:I

    if-eqz v0, :cond_0

    .line 2
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_0
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;->c:Ljava/lang/Object;

    check-cast p1, Ljava/lang/Throwable;

    .line 4
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$c;->d:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->b(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Got coroutine exception "

    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Llive/hms/video/utils/HMSLogger;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    throw p1
.end method

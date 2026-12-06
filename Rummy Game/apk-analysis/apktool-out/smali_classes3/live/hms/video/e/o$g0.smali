.class final Llive/hms/video/e/o$g0;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;-><init>(Landroid/content/Context;Llive/hms/video/media/settings/e;Llive/hms/video/media/settings/c;Llive/hms/video/e/p;Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;)V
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
        "Llive/hms/video/a/d/i;",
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
    c = "live.hms.video.sdk.SDKDelegate$statsFlow$2"
    f = "SDKDelegate.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$g0;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$g0;->c:Llive/hms/video/e/o;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/flow/f;Ljava/lang/Throwable;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/flow/f<",
            "-",
            "Llive/hms/video/a/d/i;",
            ">;",
            "Ljava/lang/Throwable;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance p1, Llive/hms/video/e/o$g0;

    iget-object p2, p0, Llive/hms/video/e/o$g0;->c:Llive/hms/video/e/o;

    invoke-direct {p1, p2, p3}, Llive/hms/video/e/o$g0;-><init>(Llive/hms/video/e/o;Lkotlin/t/d;)V

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$g0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/flow/f;

    check-cast p2, Ljava/lang/Throwable;

    check-cast p3, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2, p3}, Llive/hms/video/e/o$g0;->a(Lkotlinx/coroutines/flow/f;Ljava/lang/Throwable;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/e/o$g0;->b:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Llive/hms/video/e/o$g0;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->S(Llive/hms/video/e/o;)Llive/hms/video/a/d/q;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Llive/hms/video/a/d/q;->c(Z)V

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.class final Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;
.super Lkotlin/t/j/a/k;
.source "HmsAudioMangerFlowHelper.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;->a(Llive/hms/video/audio/AudioChangeEvent;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/o0;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.managers.local.muteonphonecall.helpers.HmsAudioMangerFlowHelperKt$audioFocusFlow$1$focusChangeTransformer$1$onAudioFocusChange$1"
    f = "HmsAudioMangerFlowHelper.kt"
    l = {}
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/b/c;

.field final synthetic d:Ljava/lang/String;


# direct methods
.method constructor <init>(Llive/hms/video/b/c;Ljava/lang/String;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/b/c;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->c:Llive/hms/video/b/c;

    iput-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->d:Ljava/lang/String;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/o0;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Object;",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance p1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;

    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->c:Llive/hms/video/b/c;

    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->d:Ljava/lang/String;

    invoke-direct {p1, v0, v1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;-><init>(Llive/hms/video/b/c;Ljava/lang/String;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    .line 1
    iget v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->b:I

    if-nez v0, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 2
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->c:Llive/hms/video/b/c;

    .line 3
    sget-object v0, Llive/hms/video/b/b;->a:Llive/hms/video/b/b;

    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Llive/hms/video/b/b;->f(Ljava/lang/String;)Llive/hms/video/b/a;

    move-result-object v0

    invoke-virtual {p1, v0}, Llive/hms/video/b/c;->f(Llive/hms/video/b/a;)Llive/hms/video/b/c;

    .line 4
    invoke-virtual {p1}, Llive/hms/video/b/c;->d()V

    .line 5
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1

    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.class final Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;
.super Lkotlin/t/j/a/k;
.source "HmsAudioMangerFlowHelper.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/d/a;->a(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/b/c;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/p<",
        "Lkotlinx/coroutines/channels/q<",
        "-",
        "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
        ">;",
        "Lkotlin/t/d<",
        "-",
        "Lkotlin/q;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.sdk.managers.local.muteonphonecall.helpers.HmsAudioMangerFlowHelperKt$audioFocusFlow$1"
    f = "HmsAudioMangerFlowHelper.kt"
    l = {
        0x2c
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field private synthetic c:Ljava/lang/Object;

.field final synthetic d:Llive/hms/video/audio/HMSAudioManager;

.field final synthetic e:Llive/hms/video/b/c;


# direct methods
.method constructor <init>(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/b/c;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/audio/HMSAudioManager;",
            "Llive/hms/video/b/c;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->d:Llive/hms/video/audio/HMSAudioManager;

    iput-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->e:Llive/hms/video/b/c;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p3}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlinx/coroutines/channels/q;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/q<",
            "-",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;",
            "Lkotlin/t/d<",
            "-",
            "Lkotlin/q;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 3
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

    new-instance v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;

    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->d:Llive/hms/video/audio/HMSAudioManager;

    iget-object v2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->e:Llive/hms/video/b/c;

    invoke-direct {v0, v1, v2, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;-><init>(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/b/c;Lkotlin/t/d;)V

    iput-object p1, v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->c:Ljava/lang/Object;

    return-object v0
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 5

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto :goto_0

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->c:Ljava/lang/Object;

    check-cast p1, Lkotlinx/coroutines/channels/q;

    .line 4
    new-instance v1, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;

    iget-object v3, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->e:Llive/hms/video/b/c;

    invoke-direct {v1, p1, v3}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;-><init>(Lkotlinx/coroutines/channels/q;Llive/hms/video/b/c;)V

    .line 5
    iget-object v3, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->d:Llive/hms/video/audio/HMSAudioManager;

    invoke-virtual {v3, v1}, Llive/hms/video/audio/HMSAudioManager;->d(Llive/hms/video/audio/a;)V

    .line 6
    new-instance v3, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$a;

    iget-object v4, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->d:Llive/hms/video/audio/HMSAudioManager;

    invoke-direct {v3, v4, v1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$a;-><init>(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;)V

    iput v2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->b:I

    invoke-static {p1, v3, p0}, Lkotlinx/coroutines/channels/o;->a(Lkotlinx/coroutines/channels/q;Lkotlin/u/c/a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 7
    :cond_2
    :goto_0
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/channels/q;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->a(Lkotlinx/coroutines/channels/q;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

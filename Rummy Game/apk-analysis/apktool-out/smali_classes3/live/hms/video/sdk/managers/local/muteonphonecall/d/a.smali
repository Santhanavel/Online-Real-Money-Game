.class public final Llive/hms/video/sdk/managers/local/muteonphonecall/d/a;
.super Ljava/lang/Object;
.source "HmsAudioMangerFlowHelper.kt"


# direct methods
.method public static final a(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/b/c;)Lkotlinx/coroutines/flow/e;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/audio/HMSAudioManager;",
            "Llive/hms/video/b/c;",
            ")",
            "Lkotlinx/coroutines/flow/e<",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "analyticsEventsService"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;

    const/4 v1, 0x0

    invoke-direct {v0, p0, p1, v1}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;-><init>(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/b/c;Lkotlin/t/d;)V

    invoke-static {v0}, Lkotlinx/coroutines/flow/g;->c(Lkotlin/u/c/p;)Lkotlinx/coroutines/flow/e;

    move-result-object p0

    return-object p0
.end method

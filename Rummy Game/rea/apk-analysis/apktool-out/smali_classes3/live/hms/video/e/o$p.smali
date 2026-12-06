.class final Llive/hms/video/e/o$p;
.super Lkotlin/u/d/m;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/a;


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
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Llive/hms/video/sdk/managers/local/muteonphonecall/b;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/e/o;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/e/o$p;->a:Llive/hms/video/e/o;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/sdk/managers/local/muteonphonecall/b;
    .locals 4

    .line 1
    new-instance v0, Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    .line 2
    iget-object v1, p0, Llive/hms/video/e/o$p;->a:Llive/hms/video/e/o;

    invoke-static {v1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object v1

    .line 3
    iget-object v2, p0, Llive/hms/video/e/o$p;->a:Llive/hms/video/e/o;

    invoke-static {v2}, Llive/hms/video/e/o;->i(Llive/hms/video/e/o;)Llive/hms/video/audio/HMSAudioManager;

    move-result-object v2

    iget-object v3, p0, Llive/hms/video/e/o$p;->a:Llive/hms/video/e/o;

    invoke-static {v3}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v3

    invoke-interface {v3}, Llive/hms/video/f/b;->v()Llive/hms/video/b/c;

    move-result-object v3

    invoke-static {v2, v3}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a;->a(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/b/c;)Lkotlinx/coroutines/flow/e;

    move-result-object v2

    .line 4
    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;-><init>(Llive/hms/video/e/p;Lkotlinx/coroutines/flow/e;)V

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/e/o$p;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    move-result-object v0

    return-object v0
.end method

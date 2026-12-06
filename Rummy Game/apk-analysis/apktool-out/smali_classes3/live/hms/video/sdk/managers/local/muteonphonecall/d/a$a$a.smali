.class final Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$a;
.super Lkotlin/u/d/m;
.source "HmsAudioMangerFlowHelper.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Lkotlin/q;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/audio/HMSAudioManager;

.field final synthetic b:Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;


# direct methods
.method constructor <init>(Llive/hms/video/audio/HMSAudioManager;Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$a;->a:Llive/hms/video/audio/HMSAudioManager;

    iput-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$a;->b:Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()V
    .locals 2

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$a;->a:Llive/hms/video/audio/HMSAudioManager;

    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$a;->b:Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;

    invoke-virtual {v0, v1}, Llive/hms/video/audio/HMSAudioManager;->i(Llive/hms/video/audio/a;)V

    return-void
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$a;->a()V

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    return-object v0
.end method

.class public final Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;
.super Ljava/lang/Object;
.source "HmsAudioMangerFlowHelper.kt"

# interfaces
.implements Llive/hms/video/audio/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$a;
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/channels/q;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlinx/coroutines/channels/q<",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic b:Llive/hms/video/b/c;


# direct methods
.method constructor <init>(Lkotlinx/coroutines/channels/q;Llive/hms/video/b/c;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlinx/coroutines/channels/q<",
            "-",
            "Llive/hms/video/sdk/managers/local/muteonphonecall/d/d;",
            ">;",
            "Llive/hms/video/b/c;",
            ")V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;->a:Lkotlinx/coroutines/channels/q;

    iput-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;->b:Llive/hms/video/b/c;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Llive/hms/video/audio/AudioChangeEvent;)V
    .locals 6

    const-string v0, "event"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    const/4 v1, 0x2

    if-eq v0, v1, :cond_0

    .line 2
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    .line 3
    :cond_0
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;->a:Lkotlinx/coroutines/channels/q;

    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/d$a;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/d/d$a;

    invoke-static {p1, v0}, Lkotlinx/coroutines/channels/i;->b(Lkotlinx/coroutines/channels/w;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "false"

    goto :goto_0

    .line 4
    :cond_1
    iget-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;->a:Lkotlinx/coroutines/channels/q;

    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/d$b;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/d/d$b;

    invoke-static {p1, v0}, Lkotlinx/coroutines/channels/i;->b(Lkotlinx/coroutines/channels/w;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p1, "true"

    .line 5
    :goto_0
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v1, 0x0

    const/4 v2, 0x0

    new-instance v3, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;

    iget-object v4, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b;->b:Llive/hms/video/b/c;

    const/4 v5, 0x0

    invoke-direct {v3, v4, p1, v5}, Llive/hms/video/sdk/managers/local/muteonphonecall/d/a$a$b$b;-><init>(Llive/hms/video/b/c;Ljava/lang/String;Lkotlin/t/d;)V

    const/4 v4, 0x3

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    return-void
.end method

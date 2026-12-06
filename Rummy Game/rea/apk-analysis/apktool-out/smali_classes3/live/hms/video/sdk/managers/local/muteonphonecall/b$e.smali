.class public final Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;
.super Ljava/lang/Object;
.source "MuteOnPhoneCallManager.kt"

# interfaces
.implements Llive/hms/video/sdk/managers/local/muteonphonecall/d/c;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/sdk/managers/local/muteonphonecall/b;->d(Lkotlin/u/c/l;)Lkotlinx/coroutines/flow/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/sdk/managers/local/muteonphonecall/b$e$a;
    }
.end annotation


# instance fields
.field final synthetic a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;


# direct methods
.method constructor <init>(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->c(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;

    move-result-object v0

    return-object v0
.end method

.method public b(Llive/hms/video/sdk/managers/local/muteonphonecall/PeersMuteState;Z)V
    .locals 4

    const-string v0, "setMuteState"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v1, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v1}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->b(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "Audio mute/unmute of all remote tracks? "

    invoke-static {v2, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    sget-object v0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e$a;->a:[I

    invoke-virtual {p1}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    const/4 v1, 0x1

    const/4 v2, 0x0

    if-eq v0, v1, :cond_2

    const/4 v3, 0x2

    if-eq v0, v3, :cond_1

    const/4 p2, 0x3

    if-eq v0, p2, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    iget-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object p2

    invoke-virtual {p2, v2}, Llive/hms/video/e/p;->H(Z)V

    .line 4
    iget-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object p2

    invoke-virtual {p2, v2}, Llive/hms/video/e/p;->D(Z)V

    goto :goto_0

    .line 5
    :cond_1
    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object v0

    xor-int/2addr p2, v1

    invoke-virtual {v0, p2}, Llive/hms/video/e/p;->H(Z)V

    .line 6
    iget-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object p2

    invoke-virtual {p2, v1}, Llive/hms/video/e/p;->D(Z)V

    goto :goto_0

    .line 7
    :cond_2
    iget-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object p2

    invoke-virtual {p2, v2}, Llive/hms/video/e/p;->H(Z)V

    .line 8
    iget-object p2, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {p2}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->a(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Llive/hms/video/e/p;

    move-result-object p2

    invoke-virtual {p2, v2}, Llive/hms/video/e/p;->D(Z)V

    .line 9
    :goto_0
    sget-object p2, Llive/hms/video/utils/HMSLogger;->a:Llive/hms/video/utils/HMSLogger;

    iget-object v0, p0, Llive/hms/video/sdk/managers/local/muteonphonecall/b$e;->a:Llive/hms/video/sdk/managers/local/muteonphonecall/b;

    invoke-static {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/b;->b(Llive/hms/video/sdk/managers/local/muteonphonecall/b;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "Completed Audio mute/unmute of all remote tracks? "

    invoke-static {v1, p1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, v0, p1}, Llive/hms/video/utils/HMSLogger;->n(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

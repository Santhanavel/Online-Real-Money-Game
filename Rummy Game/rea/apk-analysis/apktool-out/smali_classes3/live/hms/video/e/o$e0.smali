.class final Llive/hms/video/e/o$e0;
.super Lkotlin/t/j/a/k;
.source "SDKDelegate.kt"

# interfaces
.implements Lkotlin/u/c/p;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/e/o;->V0(Llive/hms/video/e/d;Landroid/content/Intent;Landroid/app/Notification;)V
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
    c = "live.hms.video.sdk.SDKDelegate$startScreenshare$1"
    f = "SDKDelegate.kt"
    l = {
        0x1ae,
        0x1b5
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/e/o;

.field final synthetic d:Landroid/content/Intent;

.field final synthetic e:Landroid/app/Notification;

.field final synthetic f:Llive/hms/video/e/d;


# direct methods
.method constructor <init>(Llive/hms/video/e/o;Landroid/content/Intent;Landroid/app/Notification;Llive/hms/video/e/d;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/e/o;",
            "Landroid/content/Intent;",
            "Landroid/app/Notification;",
            "Llive/hms/video/e/d;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/e/o$e0;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/e/o$e0;->c:Llive/hms/video/e/o;

    iput-object p2, p0, Llive/hms/video/e/o$e0;->d:Landroid/content/Intent;

    iput-object p3, p0, Llive/hms/video/e/o$e0;->e:Landroid/app/Notification;

    iput-object p4, p0, Llive/hms/video/e/o$e0;->f:Llive/hms/video/e/d;

    const/4 p1, 0x2

    invoke-direct {p0, p1, p5}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$e0;->create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/e/o$e0;

    sget-object p2, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, p2}, Llive/hms/video/e/o$e0;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Ljava/lang/Object;Lkotlin/t/d;)Lkotlin/t/d;
    .locals 6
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

    new-instance p1, Llive/hms/video/e/o$e0;

    iget-object v1, p0, Llive/hms/video/e/o$e0;->c:Llive/hms/video/e/o;

    iget-object v2, p0, Llive/hms/video/e/o$e0;->d:Landroid/content/Intent;

    iget-object v3, p0, Llive/hms/video/e/o$e0;->e:Landroid/app/Notification;

    iget-object v4, p0, Llive/hms/video/e/o$e0;->f:Llive/hms/video/e/d;

    move-object v0, p1

    move-object v5, p2

    invoke-direct/range {v0 .. v5}, Llive/hms/video/e/o$e0;-><init>(Llive/hms/video/e/o;Landroid/content/Intent;Landroid/app/Notification;Llive/hms/video/e/d;Lkotlin/t/d;)V

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/e/o$e0;->b:I

    const/4 v2, 0x2

    const/4 v3, 0x1

    if-eqz v1, :cond_2

    if-eq v1, v3, :cond_1

    if-ne v1, v2, :cond_0

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_4

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_3

    :cond_2
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 4
    iget-object p1, p0, Llive/hms/video/e/o$e0;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->L(Llive/hms/video/e/o;)Llive/hms/video/e/p;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/e/p;->v()Llive/hms/video/sdk/models/z/b;

    move-result-object p1

    .line 5
    new-instance v1, Llive/hms/video/media/settings/e$a;

    invoke-direct {v1}, Llive/hms/video/media/settings/e$a;-><init>()V

    .line 6
    new-instance v4, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    invoke-direct {v4}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;-><init>()V

    const/16 v5, 0x1e

    if-nez p1, :cond_3

    goto :goto_0

    .line 7
    :cond_3
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object v6

    if-nez v6, :cond_4

    goto :goto_0

    :cond_4
    invoke-virtual {v6}, Llive/hms/video/sdk/models/z/d;->c()Llive/hms/video/sdk/models/z/g;

    move-result-object v6

    if-nez v6, :cond_5

    goto :goto_0

    :cond_5
    invoke-virtual {v6}, Llive/hms/video/sdk/models/z/g;->c()I

    move-result v6

    invoke-static {v6}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    move-result-object v6

    if-nez v6, :cond_6

    goto :goto_0

    :cond_6
    invoke-virtual {v6}, Ljava/lang/Integer;->intValue()I

    move-result v5

    :goto_0
    invoke-virtual {v4, v5}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->e(I)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 8
    new-instance v5, Llive/hms/video/media/settings/f;

    const/16 v6, 0x780

    if-nez p1, :cond_7

    goto :goto_1

    .line 9
    :cond_7
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object v7

    if-nez v7, :cond_8

    goto :goto_1

    :cond_8
    invoke-virtual {v7}, Llive/hms/video/sdk/models/z/d;->c()Llive/hms/video/sdk/models/z/g;

    move-result-object v7

    if-nez v7, :cond_9

    goto :goto_1

    :cond_9
    invoke-virtual {v7}, Llive/hms/video/sdk/models/z/g;->e()I

    move-result v7

    invoke-static {v7}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    move-result-object v7

    if-nez v7, :cond_a

    goto :goto_1

    :cond_a
    invoke-virtual {v7}, Ljava/lang/Integer;->intValue()I

    move-result v6

    :goto_1
    const/16 v7, 0x438

    if-nez p1, :cond_b

    goto :goto_2

    .line 10
    :cond_b
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/b;->d()Llive/hms/video/sdk/models/z/d;

    move-result-object p1

    if-nez p1, :cond_c

    goto :goto_2

    :cond_c
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/d;->c()Llive/hms/video/sdk/models/z/g;

    move-result-object p1

    if-nez p1, :cond_d

    goto :goto_2

    :cond_d
    invoke-virtual {p1}, Llive/hms/video/sdk/models/z/g;->d()I

    move-result p1

    invoke-static {p1}, Lkotlin/t/j/a/b;->c(I)Ljava/lang/Integer;

    move-result-object p1

    if-nez p1, :cond_e

    goto :goto_2

    :cond_e
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v7

    .line 11
    :goto_2
    invoke-direct {v5, v6, v7}, Llive/hms/video/media/settings/f;-><init>(II)V

    .line 12
    invoke-virtual {v4, v5}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->f(Llive/hms/video/media/settings/f;)Llive/hms/video/media/settings/HMSVideoTrackSettings$a;

    .line 13
    invoke-virtual {v4}, Llive/hms/video/media/settings/HMSVideoTrackSettings$a;->a()Llive/hms/video/media/settings/HMSVideoTrackSettings;

    move-result-object p1

    .line 14
    invoke-virtual {v1, p1}, Llive/hms/video/media/settings/e$a;->c(Llive/hms/video/media/settings/HMSVideoTrackSettings;)Llive/hms/video/media/settings/e$a;

    .line 15
    invoke-virtual {v1}, Llive/hms/video/media/settings/e$a;->b()Llive/hms/video/media/settings/e;

    move-result-object v6

    .line 16
    iget-object p1, p0, Llive/hms/video/e/o$e0;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->P(Llive/hms/video/e/o;)Llive/hms/video/f/b;

    move-result-object v4

    .line 17
    iget-object p1, p0, Llive/hms/video/e/o$e0;->c:Llive/hms/video/e/o;

    invoke-static {p1}, Llive/hms/video/e/o;->d(Llive/hms/video/e/o;)Landroid/content/Context;

    move-result-object v5

    .line 18
    iget-object v7, p0, Llive/hms/video/e/o$e0;->d:Landroid/content/Intent;

    .line 19
    iget-object v8, p0, Llive/hms/video/e/o$e0;->e:Landroid/app/Notification;

    .line 20
    iput v3, p0, Llive/hms/video/e/o$e0;->b:I

    move-object v9, p0

    invoke-interface/range {v4 .. v9}, Llive/hms/video/f/b;->t(Landroid/content/Context;Llive/hms/video/media/settings/e;Landroid/content/Intent;Landroid/app/Notification;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_f

    return-object v0

    .line 21
    :cond_f
    :goto_3
    check-cast p1, Llive/hms/video/media/tracks/i;

    if-nez p1, :cond_10

    goto :goto_4

    .line 22
    :cond_10
    iget-object v1, p0, Llive/hms/video/e/o$e0;->c:Llive/hms/video/e/o;

    iget-object v3, p0, Llive/hms/video/e/o$e0;->f:Llive/hms/video/e/d;

    .line 23
    iput v2, p0, Llive/hms/video/e/o$e0;->b:I

    invoke-static {v1, p1, v3, p0}, Llive/hms/video/e/o;->Y(Llive/hms/video/e/o;Llive/hms/video/media/tracks/i;Llive/hms/video/e/d;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_11

    return-object v0

    .line 24
    :cond_11
    :goto_4
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

.method public bridge synthetic l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlinx/coroutines/o0;

    check-cast p2, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2}, Llive/hms/video/e/o$e0;->a(Lkotlinx/coroutines/o0;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

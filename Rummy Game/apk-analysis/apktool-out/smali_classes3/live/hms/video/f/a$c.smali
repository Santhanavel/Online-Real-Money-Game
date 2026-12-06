.class final Llive/hms/video/f/a$c;
.super Lkotlin/t/j/a/k;
.source "HMSTransport.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a;->z(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/enums/RetrySchedulerState;Llive/hms/video/sdk/models/w;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/l<",
        "Lkotlin/t/d<",
        "-",
        "Ljava/lang/Boolean;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.transport.HMSTransport$connect$task$1"
    f = "HMSTransport.kt"
    l = {
        0x26a
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:Ljava/lang/Object;

.field c:I

.field final synthetic d:Lkotlin/u/d/x;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lkotlin/u/d/x<",
            "Llive/hms/video/signal/c/b;",
            ">;"
        }
    .end annotation
.end field

.field final synthetic e:Llive/hms/video/f/a;

.field final synthetic f:Ljava/lang/String;

.field final synthetic g:Ljava/lang/String;

.field final synthetic h:Ljava/lang/String;


# direct methods
.method constructor <init>(Lkotlin/u/d/x;Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/u/d/x<",
            "Llive/hms/video/signal/c/b;",
            ">;",
            "Llive/hms/video/f/a;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/f/a$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/a$c;->d:Lkotlin/u/d/x;

    iput-object p2, p0, Llive/hms/video/f/a$c;->e:Llive/hms/video/f/a;

    iput-object p3, p0, Llive/hms/video/f/a$c;->f:Ljava/lang/String;

    iput-object p4, p0, Llive/hms/video/f/a$c;->g:Ljava/lang/String;

    iput-object p5, p0, Llive/hms/video/f/a$c;->h:Ljava/lang/String;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p6}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Lkotlin/t/d;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "-",
            "Ljava/lang/Boolean;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$c;->create(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/f/a$c;

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, v0}, Llive/hms/video/f/a$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Lkotlin/t/d;)Lkotlin/t/d;
    .locals 8
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/d<",
            "*>;)",
            "Lkotlin/t/d<",
            "Lkotlin/q;",
            ">;"
        }
    .end annotation

    new-instance v7, Llive/hms/video/f/a$c;

    iget-object v1, p0, Llive/hms/video/f/a$c;->d:Lkotlin/u/d/x;

    iget-object v2, p0, Llive/hms/video/f/a$c;->e:Llive/hms/video/f/a;

    iget-object v3, p0, Llive/hms/video/f/a$c;->f:Ljava/lang/String;

    iget-object v4, p0, Llive/hms/video/f/a$c;->g:Ljava/lang/String;

    iget-object v5, p0, Llive/hms/video/f/a$c;->h:Ljava/lang/String;

    move-object v0, v7

    move-object v6, p1

    invoke-direct/range {v0 .. v6}, Llive/hms/video/f/a$c;-><init>(Lkotlin/u/d/x;Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)V

    return-object v7
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/t/d;

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$c;->a(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/f/a$c;->c:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Llive/hms/video/f/a$c;->b:Ljava/lang/Object;

    check-cast v0, Lkotlin/u/d/x;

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

    .line 4
    iget-object p1, p0, Llive/hms/video/f/a$c;->d:Lkotlin/u/d/x;

    iget-object v1, p0, Llive/hms/video/f/a$c;->e:Llive/hms/video/f/a;

    iget-object v3, p0, Llive/hms/video/f/a$c;->f:Ljava/lang/String;

    iget-object v4, p0, Llive/hms/video/f/a$c;->g:Ljava/lang/String;

    iget-object v5, p0, Llive/hms/video/f/a$c;->h:Ljava/lang/String;

    iput-object p1, p0, Llive/hms/video/f/a$c;->b:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/f/a$c;->c:I

    invoke-static {v1, v3, v4, v5, p0}, Llive/hms/video/f/a;->K(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v1

    if-ne v1, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    move-object p1, v1

    .line 5
    :goto_0
    iput-object p1, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    .line 6
    invoke-static {v2}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

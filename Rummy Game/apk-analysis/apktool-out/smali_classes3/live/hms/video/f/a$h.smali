.class final Llive/hms/video/f/a$h;
.super Lkotlin/t/j/a/k;
.source "HMSTransport.kt"

# interfaces
.implements Lkotlin/u/c/l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/f/a;->w(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/t/d;)Ljava/lang/Object;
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
    c = "live.hms.video.transport.HMSTransport$join$task$1"
    f = "HMSTransport.kt"
    l = {
        0x2da
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field final synthetic c:Llive/hms/video/f/a;

.field final synthetic d:Ljava/lang/String;

.field final synthetic e:Ljava/lang/String;

.field final synthetic f:Llive/hms/video/connection/models/a;

.field final synthetic g:Z

.field final synthetic h:Lorg/webrtc/MediaConstraints;


# direct methods
.method constructor <init>(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/f/a;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Llive/hms/video/connection/models/a;",
            "Z",
            "Lorg/webrtc/MediaConstraints;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/f/a$h;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/f/a$h;->c:Llive/hms/video/f/a;

    iput-object p2, p0, Llive/hms/video/f/a$h;->d:Ljava/lang/String;

    iput-object p3, p0, Llive/hms/video/f/a$h;->e:Ljava/lang/String;

    iput-object p4, p0, Llive/hms/video/f/a$h;->f:Llive/hms/video/connection/models/a;

    iput-boolean p5, p0, Llive/hms/video/f/a$h;->g:Z

    iput-object p6, p0, Llive/hms/video/f/a$h;->h:Lorg/webrtc/MediaConstraints;

    const/4 p1, 0x1

    invoke-direct {p0, p1, p7}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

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

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$h;->create(Lkotlin/t/d;)Lkotlin/t/d;

    move-result-object p1

    check-cast p1, Llive/hms/video/f/a$h;

    sget-object v0, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {p1, v0}, Llive/hms/video/f/a$h;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final create(Lkotlin/t/d;)Lkotlin/t/d;
    .locals 9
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

    new-instance v8, Llive/hms/video/f/a$h;

    iget-object v1, p0, Llive/hms/video/f/a$h;->c:Llive/hms/video/f/a;

    iget-object v2, p0, Llive/hms/video/f/a$h;->d:Ljava/lang/String;

    iget-object v3, p0, Llive/hms/video/f/a$h;->e:Ljava/lang/String;

    iget-object v4, p0, Llive/hms/video/f/a$h;->f:Llive/hms/video/connection/models/a;

    iget-boolean v5, p0, Llive/hms/video/f/a$h;->g:Z

    iget-object v6, p0, Llive/hms/video/f/a$h;->h:Lorg/webrtc/MediaConstraints;

    move-object v0, v8

    move-object v7, p1

    invoke-direct/range {v0 .. v7}, Llive/hms/video/f/a$h;-><init>(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)V

    return-object v8
.end method

.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Lkotlin/t/d;

    invoke-virtual {p0, p1}, Llive/hms/video/f/a$h;->a(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/f/a$h;->b:I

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

    .line 4
    iget-object v3, p0, Llive/hms/video/f/a$h;->c:Llive/hms/video/f/a;

    .line 5
    iget-object v4, p0, Llive/hms/video/f/a$h;->d:Ljava/lang/String;

    iget-object v5, p0, Llive/hms/video/f/a$h;->e:Ljava/lang/String;

    iget-object v6, p0, Llive/hms/video/f/a$h;->f:Llive/hms/video/connection/models/a;

    iget-boolean v7, p0, Llive/hms/video/f/a$h;->g:Z

    iget-object v8, p0, Llive/hms/video/f/a$h;->h:Lorg/webrtc/MediaConstraints;

    .line 6
    iput v2, p0, Llive/hms/video/f/a$h;->b:I

    move-object v9, p0

    invoke-static/range {v3 .. v9}, Llive/hms/video/f/a;->L(Llive/hms/video/f/a;Ljava/lang/String;Ljava/lang/String;Llive/hms/video/connection/models/a;ZLorg/webrtc/MediaConstraints;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_2

    return-object v0

    .line 7
    :cond_2
    :goto_0
    invoke-static {v2}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object p1

    return-object p1
.end method

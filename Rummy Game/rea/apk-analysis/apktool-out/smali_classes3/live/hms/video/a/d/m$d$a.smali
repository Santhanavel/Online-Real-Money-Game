.class final Llive/hms/video/a/d/m$d$a;
.super Lkotlin/t/j/a/k;
.source "TrackDegradation.kt"

# interfaces
.implements Lkotlin/u/c/q;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/m$d;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/t/j/a/k;",
        "Lkotlin/u/c/q<",
        "Llive/hms/video/a/d/d;",
        "Llive/hms/video/a/d/m$a;",
        "Lkotlin/t/d<",
        "-",
        "Llive/hms/video/a/d/d;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3$1"
    f = "TrackDegradation.kt"
    l = {
        0x94
    }
    m = "invokeSuspend"
.end annotation


# instance fields
.field b:I

.field synthetic c:Ljava/lang/Object;

.field synthetic d:Ljava/lang/Object;

.field final synthetic e:Llive/hms/video/a/d/m;


# direct methods
.method constructor <init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/m;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/m$d$a;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/d/m$d$a;->e:Llive/hms/video/a/d/m;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/a/d/d;Llive/hms/video/a/d/m$a;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/a/d/d;",
            "Llive/hms/video/a/d/m$a;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/a/d/d;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Llive/hms/video/a/d/m$d$a;

    iget-object v1, p0, Llive/hms/video/a/d/m$d$a;->e:Llive/hms/video/a/d/m;

    invoke-direct {v0, v1, p3}, Llive/hms/video/a/d/m$d$a;-><init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    iput-object p1, v0, Llive/hms/video/a/d/m$d$a;->c:Ljava/lang/Object;

    iput-object p2, v0, Llive/hms/video/a/d/m$d$a;->d:Ljava/lang/Object;

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {v0, p1}, Llive/hms/video/a/d/m$d$a;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Llive/hms/video/a/d/d;

    check-cast p2, Llive/hms/video/a/d/m$a;

    check-cast p3, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2, p3}, Llive/hms/video/a/d/m$d$a;->a(Llive/hms/video/a/d/d;Llive/hms/video/a/d/m$a;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 7

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/a/d/m$d$a;->b:I

    const/4 v2, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v2, :cond_0

    iget-object v0, p0, Llive/hms/video/a/d/m$d$a;->d:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/a/d/m$a;

    iget-object v1, p0, Llive/hms/video/a/d/m$d$a;->c:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/a/d/d;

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

    iget-object p1, p0, Llive/hms/video/a/d/m$d$a;->c:Ljava/lang/Object;

    move-object v1, p1

    check-cast v1, Llive/hms/video/a/d/d;

    iget-object p1, p0, Llive/hms/video/a/d/m$d$a;->d:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/a/d/m$a;

    .line 4
    iget-object v3, p0, Llive/hms/video/a/d/m$d$a;->e:Llive/hms/video/a/d/m;

    invoke-static {v3}, Llive/hms/video/a/d/m;->F(Llive/hms/video/a/d/m;)Llive/hms/video/a/d/f;

    move-result-object v3

    iput-object v1, p0, Llive/hms/video/a/d/m$d$a;->c:Ljava/lang/Object;

    iput-object p1, p0, Llive/hms/video/a/d/m$d$a;->d:Ljava/lang/Object;

    iput v2, p0, Llive/hms/video/a/d/m$d$a;->b:I

    invoke-interface {v3, p0}, Llive/hms/video/a/d/f;->b(Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object v2

    if-ne v2, v0, :cond_2

    return-object v0

    :cond_2
    move-object v0, p1

    move-object p1, v2

    :goto_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    const/4 v2, 0x0

    const/4 v3, 0x2

    const/4 v4, 0x0

    .line 5
    invoke-static {v1, p1, v2, v3, v4}, Llive/hms/video/a/d/d;->b(Llive/hms/video/a/d/d;IIILjava/lang/Object;)Llive/hms/video/a/d/d;

    move-result-object v1

    .line 6
    instance-of v5, v0, Llive/hms/video/a/d/m$a$a;

    if-eqz v5, :cond_4

    check-cast v0, Llive/hms/video/a/d/m$a$a;

    invoke-virtual {v0}, Llive/hms/video/a/d/m$a$a;->c()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Llive/hms/video/a/d/m$d$a;->e:Llive/hms/video/a/d/m;

    invoke-static {v0, v1}, Llive/hms/video/a/d/m;->a(Llive/hms/video/a/d/m;Llive/hms/video/a/d/d;)Llive/hms/video/a/d/d;

    move-result-object v0

    goto :goto_2

    :cond_3
    :goto_1
    move-object v0, v4

    goto :goto_2

    .line 7
    :cond_4
    instance-of v5, v0, Llive/hms/video/a/d/m$a$c;

    if-eqz v5, :cond_5

    check-cast v0, Llive/hms/video/a/d/m$a$c;

    invoke-virtual {v0}, Llive/hms/video/a/d/m$a$c;->c()Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, Llive/hms/video/a/d/m$d$a;->e:Llive/hms/video/a/d/m;

    invoke-static {v0, v1}, Llive/hms/video/a/d/m;->G(Llive/hms/video/a/d/m;Llive/hms/video/a/d/d;)Llive/hms/video/a/d/d;

    move-result-object v0

    goto :goto_2

    .line 8
    :cond_5
    instance-of v5, v0, Llive/hms/video/a/d/m$a$b;

    if-eqz v5, :cond_6

    .line 9
    sget-object v0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v5, "Was invalid"

    invoke-virtual {v0, v5}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    goto :goto_1

    .line 10
    :cond_6
    instance-of v0, v0, Llive/hms/video/a/d/m$a$d;

    if-eqz v0, :cond_8

    invoke-virtual {v1, p1, p1}, Llive/hms/video/a/d/d;->a(II)Llive/hms/video/a/d/d;

    move-result-object v0

    :goto_2
    if-nez v0, :cond_7

    goto :goto_3

    :cond_7
    move-object v1, v0

    .line 11
    :goto_3
    iget-object v0, p0, Llive/hms/video/a/d/m$d$a;->e:Llive/hms/video/a/d/m;

    invoke-static {v0}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object v0

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "Sending "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v6, ", with maxVideos: "

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-static {v0, v5}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-static {v1, p1, v2, v3, v4}, Llive/hms/video/a/d/d;->b(Llive/hms/video/a/d/d;IIILjava/lang/Object;)Llive/hms/video/a/d/d;

    move-result-object p1

    return-object p1

    .line 13
    :cond_8
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1
.end method

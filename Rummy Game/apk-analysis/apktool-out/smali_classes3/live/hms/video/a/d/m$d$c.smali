.class final Llive/hms/video/a/d/m$d$c;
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
        "Llive/hms/video/sdk/managers/r$a;",
        "Llive/hms/video/sdk/managers/r$b;",
        "Lkotlin/t/d<",
        "-",
        "Llive/hms/video/sdk/managers/r$a;",
        ">;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/t/j/a/f;
    c = "live.hms.video.connection.degredation.TrackDegradation$getCurrentVideosWithDegradationEnabled$3$3"
    f = "TrackDegradation.kt"
    l = {
        0xf9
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
            "Llive/hms/video/a/d/m$d$c;",
            ">;)V"
        }
    .end annotation

    iput-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    const/4 p1, 0x3

    invoke-direct {p0, p1, p2}, Lkotlin/t/j/a/k;-><init>(ILkotlin/t/d;)V

    return-void
.end method


# virtual methods
.method public final a(Llive/hms/video/sdk/managers/r$a;Llive/hms/video/sdk/managers/r$b;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Llive/hms/video/sdk/managers/r$a;",
            "Llive/hms/video/sdk/managers/r$b;",
            "Lkotlin/t/d<",
            "-",
            "Llive/hms/video/sdk/managers/r$a;",
            ">;)",
            "Ljava/lang/Object;"
        }
    .end annotation

    new-instance v0, Llive/hms/video/a/d/m$d$c;

    iget-object v1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-direct {v0, v1, p3}, Llive/hms/video/a/d/m$d$c;-><init>(Llive/hms/video/a/d/m;Lkotlin/t/d;)V

    iput-object p1, v0, Llive/hms/video/a/d/m$d$c;->c:Ljava/lang/Object;

    iput-object p2, v0, Llive/hms/video/a/d/m$d$c;->d:Ljava/lang/Object;

    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    invoke-virtual {v0, p1}, Llive/hms/video/a/d/m$d$c;->invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public bridge synthetic e(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    check-cast p1, Llive/hms/video/sdk/managers/r$a;

    check-cast p2, Llive/hms/video/sdk/managers/r$b;

    check-cast p3, Lkotlin/t/d;

    invoke-virtual {p0, p1, p2, p3}, Llive/hms/video/a/d/m$d$c;->a(Llive/hms/video/sdk/managers/r$a;Llive/hms/video/sdk/managers/r$b;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v0

    .line 1
    iget v1, p0, Llive/hms/video/a/d/m$d$c;->b:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-eqz v1, :cond_1

    if-ne v1, v3, :cond_0

    iget-object v0, p0, Llive/hms/video/a/d/m$d$c;->c:Ljava/lang/Object;

    check-cast v0, Llive/hms/video/sdk/managers/r$b;

    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_3

    .line 2
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 3
    :cond_1
    invoke-static {p1}, Lkotlin/m;->b(Ljava/lang/Object;)V

    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->c:Ljava/lang/Object;

    check-cast p1, Llive/hms/video/sdk/managers/r$a;

    iget-object v1, p0, Llive/hms/video/a/d/m$d$c;->d:Ljava/lang/Object;

    check-cast v1, Llive/hms/video/sdk/managers/r$b;

    .line 4
    invoke-virtual {p1}, Llive/hms/video/sdk/managers/r$a;->b()I

    move-result v4

    .line 5
    iget-object v5, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {v5}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object v5

    .line 6
    new-instance v6, Ljava/lang/StringBuilder;

    invoke-direct {v6}, Ljava/lang/StringBuilder;-><init>()V

    const-string v7, "Current Slots "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v7, ", is trackDegraded: "

    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object v7

    if-nez v7, :cond_2

    :goto_0
    move-object v7, v2

    goto :goto_1

    :cond_2
    invoke-virtual {v7}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->c()Llive/hms/video/media/tracks/g;

    move-result-object v7

    if-nez v7, :cond_3

    goto :goto_0

    :cond_3
    invoke-virtual {v7}, Llive/hms/video/media/tracks/g;->p()Z

    move-result v7

    invoke-static {v7}, Lkotlin/t/j/a/b;->a(Z)Ljava/lang/Boolean;

    move-result-object v7

    :goto_1
    invoke-virtual {v6, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v6

    .line 7
    invoke-static {v5, v6}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 8
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object v5

    if-eqz v5, :cond_a

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/r$a;->a()Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object v6

    invoke-virtual {v6}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->b()J

    move-result-wide v6

    if-nez v5, :cond_4

    goto :goto_2

    :cond_4
    invoke-virtual {v5}, Ljava/lang/Long;->longValue()J

    move-result-wide v8

    cmp-long v5, v8, v6

    if-eqz v5, :cond_a

    .line 9
    :goto_2
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->a()Z

    move-result v0

    if-eqz v0, :cond_8

    .line 10
    iget-object v0, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {v0}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object v0

    const-string v3, "Track was added"

    invoke-static {v0, v3}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-virtual {p1}, Llive/hms/video/sdk/managers/r$a;->b()I

    move-result p1

    if-lez p1, :cond_5

    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->c()Llive/hms/video/media/tracks/g;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/media/tracks/g;->p()Z

    move-result p1

    if-eqz p1, :cond_6

    :cond_5
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    .line 12
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->b()Llive/hms/video/a/d/d;

    move-result-object v0

    .line 13
    invoke-virtual {p1, v0}, Llive/hms/video/a/d/m;->i0(Llive/hms/video/a/d/d;)Z

    move-result p1

    if-eqz p1, :cond_7

    :cond_6
    add-int/lit8 v4, v4, -0x1

    .line 14
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->c()Llive/hms/video/media/tracks/g;

    move-result-object p1

    .line 15
    sget-object v0, Llive/hms/video/media/settings/HMSSimulcastLayer;->HIGH:Llive/hms/video/media/settings/HMSSimulcastLayer;

    .line 16
    invoke-virtual {p1, v0}, Llive/hms/video/media/tracks/g;->A(Llive/hms/video/media/settings/HMSSimulcastLayer;)V

    goto/16 :goto_5

    .line 17
    :cond_7
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "CTS not turning on the video"

    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 18
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    .line 19
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object v0

    invoke-virtual {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->c()Llive/hms/video/media/tracks/g;

    move-result-object v0

    .line 20
    iget-object v3, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {v3}, Llive/hms/video/a/d/m;->y(Llive/hms/video/a/d/m;)Llive/hms/video/e/p;

    move-result-object v3

    .line 21
    invoke-virtual {p1, v0, v3}, Llive/hms/video/a/d/m;->T(Llive/hms/video/media/tracks/g;Llive/hms/video/e/p;)V

    goto/16 :goto_5

    .line 22
    :cond_8
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->c()Llive/hms/video/media/tracks/g;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/media/tracks/g;->p()Z

    move-result p1

    if-nez p1, :cond_9

    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->c()Llive/hms/video/media/tracks/g;

    move-result-object p1

    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result p1

    if-nez p1, :cond_9

    add-int/lit8 v4, v4, 0x1

    .line 23
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "Track was removed"

    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 24
    :cond_9
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "Track was not removed because it was already degraded etc."

    .line 25
    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    .line 26
    :cond_a
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object p1

    .line 27
    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "Only applying degradation "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->b()Llive/hms/video/a/d/d;

    move-result-object v5

    invoke-virtual {v5}, Llive/hms/video/a/d/d;->d()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v5, " < "

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->b()Llive/hms/video/a/d/d;

    move-result-object v5

    invoke-virtual {v5}, Llive/hms/video/a/d/d;->c()I

    move-result v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v4

    .line 28
    invoke-static {p1, v4}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 29
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->F(Llive/hms/video/a/d/m;)Llive/hms/video/a/d/f;

    move-result-object p1

    .line 30
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->b()Llive/hms/video/a/d/d;

    move-result-object v4

    invoke-virtual {v4}, Llive/hms/video/a/d/d;->d()I

    move-result v4

    iput-object v1, p0, Llive/hms/video/a/d/m$d$c;->c:Ljava/lang/Object;

    iput v3, p0, Llive/hms/video/a/d/m$d$c;->b:I

    invoke-interface {p1, v4, p0}, Llive/hms/video/a/d/f;->a(ILkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v0, :cond_b

    return-object v0

    :cond_b
    move-object v0, v1

    .line 31
    :goto_3
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-virtual {v0}, Llive/hms/video/sdk/managers/r$b;->b()Llive/hms/video/a/d/d;

    move-result-object v1

    invoke-virtual {p1, v1}, Llive/hms/video/a/d/m;->i0(Llive/hms/video/a/d/d;)Z

    move-result p1

    if-eqz p1, :cond_c

    const/16 p1, 0x3e8

    const/16 v4, 0x3e8

    goto :goto_4

    :cond_c
    const/4 p1, 0x0

    const/4 v4, 0x0

    :goto_4
    move-object v1, v0

    .line 32
    :goto_5
    iget-object p1, p0, Llive/hms/video/a/d/m$d$c;->e:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object p1

    const-string v0, "Complete"

    invoke-static {p1, v0}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    .line 33
    new-instance p1, Llive/hms/video/sdk/managers/r$a;

    .line 34
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/r$b;->a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    move-result-object v0

    if-nez v0, :cond_d

    goto :goto_6

    :cond_d
    invoke-virtual {v0}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->b()J

    move-result-wide v2

    invoke-static {v2, v3}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    move-result-object v2

    .line 35
    :goto_6
    invoke-direct {p1, v1, v2, v4}, Llive/hms/video/sdk/managers/r$a;-><init>(Llive/hms/video/sdk/managers/r$b;Ljava/lang/Long;I)V

    return-object p1
.end method

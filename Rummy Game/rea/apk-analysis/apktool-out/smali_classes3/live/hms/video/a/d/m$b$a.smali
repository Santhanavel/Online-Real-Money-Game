.class public final Llive/hms/video/a/d/m$b$a;
.super Ljava/lang/Object;
.source "Emitters.kt"

# interfaces
.implements Lkotlinx/coroutines/flow/f;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Llive/hms/video/a/d/m$b;->a(Lkotlinx/coroutines/flow/f;Lkotlin/t/d;)Ljava/lang/Object;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lkotlinx/coroutines/flow/f;",
        "Ljava/lang/Object;"
    }
.end annotation


# instance fields
.field final synthetic a:Lkotlinx/coroutines/flow/f;

.field final synthetic b:Llive/hms/video/a/d/m;


# direct methods
.method public constructor <init>(Lkotlinx/coroutines/flow/f;Llive/hms/video/a/d/m;)V
    .locals 0

    iput-object p1, p0, Llive/hms/video/a/d/m$b$a;->a:Lkotlinx/coroutines/flow/f;

    iput-object p2, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;
    .locals 10

    instance-of v0, p2, Llive/hms/video/a/d/m$b$a$a;

    if-eqz v0, :cond_0

    move-object v0, p2

    check-cast v0, Llive/hms/video/a/d/m$b$a$a;

    iget v1, v0, Llive/hms/video/a/d/m$b$a$a;->b:I

    const/high16 v2, -0x80000000

    and-int v3, v1, v2

    if-eqz v3, :cond_0

    sub-int/2addr v1, v2

    iput v1, v0, Llive/hms/video/a/d/m$b$a$a;->b:I

    goto :goto_0

    :cond_0
    new-instance v0, Llive/hms/video/a/d/m$b$a$a;

    invoke-direct {v0, p0, p2}, Llive/hms/video/a/d/m$b$a$a;-><init>(Llive/hms/video/a/d/m$b$a;Lkotlin/t/d;)V

    :goto_0
    iget-object p2, v0, Llive/hms/video/a/d/m$b$a$a;->a:Ljava/lang/Object;

    invoke-static {}, Lkotlin/coroutines/intrinsics/a;->d()Ljava/lang/Object;

    move-result-object v1

    iget v2, v0, Llive/hms/video/a/d/m$b$a$a;->b:I

    const/4 v3, 0x1

    if-eqz v2, :cond_2

    if-ne v2, v3, :cond_1

    .line 1
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    goto/16 :goto_6

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "call to \'resume\' before \'invoke\' with coroutine"

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 2
    :cond_2
    invoke-static {p2}, Lkotlin/m;->b(Ljava/lang/Object;)V

    .line 3
    iget-object p2, p0, Llive/hms/video/a/d/m$b$a;->a:Lkotlinx/coroutines/flow/f;

    .line 4
    check-cast p1, Lkotlin/q;

    .line 5
    iget-object p1, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->x(Llive/hms/video/a/d/m;)Lkotlinx/coroutines/flow/x;

    move-result-object p1

    invoke-interface {p1}, Lkotlinx/coroutines/flow/x;->c()Ljava/util/List;

    move-result-object p1

    invoke-static {p1}, Lkotlin/collections/m;->O(Ljava/util/List;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Llive/hms/video/a/d/i;

    const-wide/16 v4, 0x0

    if-nez p1, :cond_3

    goto :goto_1

    :cond_3
    invoke-virtual {p1}, Llive/hms/video/a/d/i;->b()J

    move-result-wide v6

    invoke-static {v6, v7}, Lkotlin/t/j/a/b;->d(J)Ljava/lang/Long;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_1

    :cond_4
    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v4

    .line 6
    :goto_1
    iget-object p1, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->c(Llive/hms/video/a/d/m;)Llive/hms/video/a/d/m$a;

    move-result-object p1

    .line 7
    iget-object v2, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v2}, Llive/hms/video/a/d/m;->b(Llive/hms/video/a/d/m;)J

    move-result-wide v6

    sub-long v6, v4, v6

    iget-object v2, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v2}, Llive/hms/video/a/d/m;->D(Llive/hms/video/a/d/m;)J

    move-result-wide v8

    cmp-long v2, v6, v8

    if-lez v2, :cond_5

    const/4 v2, 0x1

    goto :goto_2

    :cond_5
    const/4 v2, 0x0

    .line 8
    :goto_2
    iget-object v6, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v6}, Llive/hms/video/a/d/m;->z(Llive/hms/video/a/d/m;)Ljava/lang/String;

    move-result-object v6

    .line 9
    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    const-string v8, "Degrade?: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v2}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v8, " Loss: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v8}, Llive/hms/video/a/d/m;->b(Llive/hms/video/a/d/m;)J

    move-result-wide v8

    sub-long v8, v4, v8

    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, " New loss: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v7, v4, v5}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, " - Current Loss: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v8}, Llive/hms/video/a/d/m;->b(Llive/hms/video/a/d/m;)J

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v8, " > threshold: "

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v8, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v8}, Llive/hms/video/a/d/m;->D(Llive/hms/video/a/d/m;)J

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    .line 10
    invoke-static {v6, v7}, Llive/hms/video/utils/HMSLogger;->a(Ljava/lang/String;Ljava/lang/String;)V

    if-eqz v2, :cond_b

    .line 11
    iget-object v2, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    .line 12
    instance-of v6, p1, Llive/hms/video/a/d/m$a$a;

    if-eqz v6, :cond_7

    .line 13
    check-cast p1, Llive/hms/video/a/d/m$a$a;

    invoke-virtual {p1}, Llive/hms/video/a/d/m$a$a;->c()Z

    move-result v6

    if-eqz v6, :cond_6

    .line 14
    new-instance p1, Llive/hms/video/a/d/m$a$a;

    iget-object v6, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v6}, Llive/hms/video/a/d/m;->m(Llive/hms/video/a/d/m;)I

    move-result v6

    sub-int/2addr v6, v3

    invoke-direct {p1, v6}, Llive/hms/video/a/d/m$a$a;-><init>(I)V

    goto :goto_3

    .line 15
    :cond_6
    invoke-virtual {p1}, Llive/hms/video/a/d/m$a$a;->b()I

    move-result v6

    sub-int/2addr v6, v3

    invoke-virtual {p1, v6}, Llive/hms/video/a/d/m$a$a;->a(I)Llive/hms/video/a/d/m$a$a;

    move-result-object p1

    goto :goto_3

    .line 16
    :cond_7
    instance-of v6, p1, Llive/hms/video/a/d/m$a$c;

    if-eqz v6, :cond_8

    new-instance p1, Llive/hms/video/a/d/m$a$a;

    .line 17
    invoke-static {v2}, Llive/hms/video/a/d/m;->m(Llive/hms/video/a/d/m;)I

    move-result v6

    .line 18
    invoke-direct {p1, v6}, Llive/hms/video/a/d/m$a$a;-><init>(I)V

    goto :goto_3

    .line 19
    :cond_8
    instance-of v6, p1, Llive/hms/video/a/d/m$a$b;

    if-eqz v6, :cond_9

    sget-object p1, Llive/hms/video/a/d/m$a$b;->a:Llive/hms/video/a/d/m$a$b;

    goto :goto_3

    .line 20
    :cond_9
    sget-object v6, Llive/hms/video/a/d/m$a$d;->a:Llive/hms/video/a/d/m$a$d;

    invoke-static {p1, v6}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_a

    new-instance p1, Llive/hms/video/a/d/m$a$a;

    .line 21
    iget-object v6, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v6}, Llive/hms/video/a/d/m;->m(Llive/hms/video/a/d/m;)I

    move-result v6

    .line 22
    invoke-direct {p1, v6}, Llive/hms/video/a/d/m$a$a;-><init>(I)V

    .line 23
    :goto_3
    invoke-static {v2, p1}, Llive/hms/video/a/d/m;->J(Llive/hms/video/a/d/m;Llive/hms/video/a/d/m$a;)V

    goto :goto_5

    .line 24
    :cond_a
    new-instance p1, Lkotlin/NoWhenBranchMatchedException;

    invoke-direct {p1}, Lkotlin/NoWhenBranchMatchedException;-><init>()V

    throw p1

    .line 25
    :cond_b
    instance-of v2, p1, Llive/hms/video/a/d/m$a$a;

    if-eqz v2, :cond_c

    .line 26
    iget-object p1, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    new-instance v2, Llive/hms/video/a/d/m$a$c;

    invoke-static {p1}, Llive/hms/video/a/d/m;->s(Llive/hms/video/a/d/m;)I

    move-result v6

    invoke-direct {v2, v6}, Llive/hms/video/a/d/m$a$c;-><init>(I)V

    invoke-static {p1, v2}, Llive/hms/video/a/d/m;->J(Llive/hms/video/a/d/m;Llive/hms/video/a/d/m$a;)V

    goto :goto_5

    .line 27
    :cond_c
    instance-of v2, p1, Llive/hms/video/a/d/m$a$c;

    if-eqz v2, :cond_e

    .line 28
    iget-object v2, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    check-cast p1, Llive/hms/video/a/d/m$a$c;

    invoke-virtual {p1}, Llive/hms/video/a/d/m$a$c;->c()Z

    move-result v6

    if-eqz v6, :cond_d

    .line 29
    new-instance p1, Llive/hms/video/a/d/m$a$c;

    iget-object v6, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {v6}, Llive/hms/video/a/d/m;->s(Llive/hms/video/a/d/m;)I

    move-result v6

    invoke-direct {p1, v6}, Llive/hms/video/a/d/m$a$c;-><init>(I)V

    goto :goto_4

    .line 30
    :cond_d
    invoke-virtual {p1}, Llive/hms/video/a/d/m$a$c;->b()I

    move-result v6

    sub-int/2addr v6, v3

    invoke-virtual {p1, v6}, Llive/hms/video/a/d/m$a$c;->a(I)Llive/hms/video/a/d/m$a$c;

    move-result-object p1

    .line 31
    :goto_4
    invoke-static {v2, p1}, Llive/hms/video/a/d/m;->J(Llive/hms/video/a/d/m;Llive/hms/video/a/d/m$a;)V

    .line 32
    :cond_e
    :goto_5
    iget-object p1, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {p1, v4, v5}, Llive/hms/video/a/d/m;->H(Llive/hms/video/a/d/m;J)V

    .line 33
    iget-object p1, p0, Llive/hms/video/a/d/m$b$a;->b:Llive/hms/video/a/d/m;

    invoke-static {p1}, Llive/hms/video/a/d/m;->c(Llive/hms/video/a/d/m;)Llive/hms/video/a/d/m$a;

    move-result-object p1

    iput v3, v0, Llive/hms/video/a/d/m$b$a$a;->b:I

    invoke-interface {p2, p1, v0}, Lkotlinx/coroutines/flow/f;->b(Ljava/lang/Object;Lkotlin/t/d;)Ljava/lang/Object;

    move-result-object p1

    if-ne p1, v1, :cond_f

    return-object v1

    :cond_f
    :goto_6
    sget-object p1, Lkotlin/q;->a:Lkotlin/q;

    return-object p1
.end method

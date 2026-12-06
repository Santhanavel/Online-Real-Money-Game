.class public final Lkotlin/t/e$a;
.super Ljava/lang/Object;
.source "ContinuationInterceptor.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lkotlin/t/e;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# direct methods
.method public static a(Lkotlin/t/e;Lkotlin/t/g$c;)Lkotlin/t/g$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lkotlin/t/g$b;",
            ">(",
            "Lkotlin/t/e;",
            "Lkotlin/t/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    const-string v0, "this"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    instance-of v0, p1, Lkotlin/t/b;

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 2
    check-cast p1, Lkotlin/t/b;

    invoke-interface {p0}, Lkotlin/t/g$b;->getKey()Lkotlin/t/g$c;

    move-result-object v0

    invoke-virtual {p1, v0}, Lkotlin/t/b;->a(Lkotlin/t/g$c;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1, p0}, Lkotlin/t/b;->b(Lkotlin/t/g$b;)Lkotlin/t/g$b;

    move-result-object p0

    instance-of p1, p0, Lkotlin/t/g$b;

    if-eqz p1, :cond_0

    move-object v1, p0

    :cond_0
    return-object v1

    .line 3
    :cond_1
    sget-object v0, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    if-ne v0, p1, :cond_2

    goto :goto_0

    :cond_2
    move-object p0, v1

    :goto_0
    return-object p0
.end method

.method public static b(Lkotlin/t/e;Lkotlin/t/g$c;)Lkotlin/t/g;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/e;",
            "Lkotlin/t/g$c<",
            "*>;)",
            "Lkotlin/t/g;"
        }
    .end annotation

    const-string v0, "this"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    instance-of v0, p1, Lkotlin/t/b;

    if-eqz v0, :cond_1

    .line 2
    check-cast p1, Lkotlin/t/b;

    invoke-interface {p0}, Lkotlin/t/g$b;->getKey()Lkotlin/t/g$c;

    move-result-object v0

    invoke-virtual {p1, v0}, Lkotlin/t/b;->a(Lkotlin/t/g$c;)Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1, p0}, Lkotlin/t/b;->b(Lkotlin/t/g$b;)Lkotlin/t/g$b;

    move-result-object p1

    if-eqz p1, :cond_0

    sget-object p0, Lkotlin/t/h;->a:Lkotlin/t/h;

    :cond_0
    return-object p0

    .line 3
    :cond_1
    sget-object v0, Lkotlin/t/e;->O:Lkotlin/t/e$b;

    if-ne v0, p1, :cond_2

    sget-object p0, Lkotlin/t/h;->a:Lkotlin/t/h;

    :cond_2
    return-object p0
.end method

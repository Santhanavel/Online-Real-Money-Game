.class public final Lkotlin/t/c;
.super Ljava/lang/Object;
.source "CoroutineContextImpl.kt"

# interfaces
.implements Lkotlin/t/g;
.implements Ljava/io/Serializable;


# instance fields
.field private final a:Lkotlin/t/g;

.field private final b:Lkotlin/t/g$b;


# direct methods
.method public constructor <init>(Lkotlin/t/g;Lkotlin/t/g$b;)V
    .locals 1

    const-string v0, "left"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "element"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lkotlin/t/c;->a:Lkotlin/t/g;

    .line 3
    iput-object p2, p0, Lkotlin/t/c;->b:Lkotlin/t/g$b;

    return-void
.end method

.method private final d(Lkotlin/t/g$b;)Z
    .locals 1

    .line 1
    invoke-interface {p1}, Lkotlin/t/g$b;->getKey()Lkotlin/t/g$c;

    move-result-object v0

    invoke-virtual {p0, v0}, Lkotlin/t/c;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v0

    invoke-static {v0, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    return p1
.end method

.method private final e(Lkotlin/t/c;)Z
    .locals 1

    .line 1
    :goto_0
    iget-object v0, p1, Lkotlin/t/c;->b:Lkotlin/t/g$b;

    invoke-direct {p0, v0}, Lkotlin/t/c;->d(Lkotlin/t/g$b;)Z

    move-result v0

    if-nez v0, :cond_0

    const/4 p1, 0x0

    return p1

    .line 2
    :cond_0
    iget-object p1, p1, Lkotlin/t/c;->a:Lkotlin/t/g;

    .line 3
    instance-of v0, p1, Lkotlin/t/c;

    if-eqz v0, :cond_1

    .line 4
    check-cast p1, Lkotlin/t/c;

    goto :goto_0

    .line 5
    :cond_1
    check-cast p1, Lkotlin/t/g$b;

    invoke-direct {p0, p1}, Lkotlin/t/c;->d(Lkotlin/t/g$b;)Z

    move-result p1

    return p1
.end method

.method private final g()I
    .locals 3

    const/4 v0, 0x2

    move-object v1, p0

    .line 1
    :goto_0
    iget-object v1, v1, Lkotlin/t/c;->a:Lkotlin/t/g;

    instance-of v2, v1, Lkotlin/t/c;

    if-eqz v2, :cond_0

    check-cast v1, Lkotlin/t/c;

    goto :goto_1

    :cond_0
    const/4 v1, 0x0

    :goto_1
    if-nez v1, :cond_1

    return v0

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_0
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-eq p0, p1, :cond_1

    .line 1
    instance-of v0, p1, Lkotlin/t/c;

    if-eqz v0, :cond_0

    check-cast p1, Lkotlin/t/c;

    invoke-direct {p1}, Lkotlin/t/c;->g()I

    move-result v0

    invoke-direct {p0}, Lkotlin/t/c;->g()I

    move-result v1

    if-ne v0, v1, :cond_0

    invoke-direct {p1, p0}, Lkotlin/t/c;->e(Lkotlin/t/c;)Z

    move-result p1

    if-eqz p1, :cond_0

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    :goto_0
    const/4 p1, 0x1

    :goto_1
    return p1
.end method

.method public fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<R:",
            "Ljava/lang/Object;",
            ">(TR;",
            "Lkotlin/u/c/p<",
            "-TR;-",
            "Lkotlin/t/g$b;",
            "+TR;>;)TR;"
        }
    .end annotation

    const-string v0, "operation"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-object v0, p0, Lkotlin/t/c;->a:Lkotlin/t/g;

    invoke-interface {v0, p1, p2}, Lkotlin/t/g;->fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object p1

    iget-object v0, p0, Lkotlin/t/c;->b:Lkotlin/t/g$b;

    invoke-interface {p2, p1, v0}, Lkotlin/u/c/p;->l(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public get(Lkotlin/t/g$c;)Lkotlin/t/g$b;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<E::",
            "Lkotlin/t/g$b;",
            ">(",
            "Lkotlin/t/g$c<",
            "TE;>;)TE;"
        }
    .end annotation

    const-string v0, "key"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    move-object v0, p0

    .line 1
    :goto_0
    iget-object v1, v0, Lkotlin/t/c;->b:Lkotlin/t/g$b;

    invoke-interface {v1, p1}, Lkotlin/t/g$b;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v1

    if-nez v1, :cond_1

    .line 2
    iget-object v0, v0, Lkotlin/t/c;->a:Lkotlin/t/g;

    .line 3
    instance-of v1, v0, Lkotlin/t/c;

    if-eqz v1, :cond_0

    .line 4
    check-cast v0, Lkotlin/t/c;

    goto :goto_0

    .line 5
    :cond_0
    invoke-interface {v0, p1}, Lkotlin/t/g;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object p1

    return-object p1

    :cond_1
    return-object v1
.end method

.method public hashCode()I
    .locals 2

    .line 1
    iget-object v0, p0, Lkotlin/t/c;->a:Lkotlin/t/g;

    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    iget-object v1, p0, Lkotlin/t/c;->b:Lkotlin/t/g$b;

    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public minusKey(Lkotlin/t/g$c;)Lkotlin/t/g;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lkotlin/t/g$c<",
            "*>;)",
            "Lkotlin/t/g;"
        }
    .end annotation

    const-string v0, "key"

    .line 1
    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, Lkotlin/t/c;->b:Lkotlin/t/g$b;

    invoke-interface {v0, p1}, Lkotlin/t/g$b;->get(Lkotlin/t/g$c;)Lkotlin/t/g$b;

    move-result-object v0

    if-nez v0, :cond_2

    .line 2
    iget-object v0, p0, Lkotlin/t/c;->a:Lkotlin/t/g;

    invoke-interface {v0, p1}, Lkotlin/t/g;->minusKey(Lkotlin/t/g$c;)Lkotlin/t/g;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lkotlin/t/c;->a:Lkotlin/t/g;

    if-ne p1, v0, :cond_0

    move-object p1, p0

    goto :goto_0

    .line 4
    :cond_0
    sget-object v0, Lkotlin/t/h;->a:Lkotlin/t/h;

    if-ne p1, v0, :cond_1

    iget-object p1, p0, Lkotlin/t/c;->b:Lkotlin/t/g$b;

    goto :goto_0

    .line 5
    :cond_1
    new-instance v0, Lkotlin/t/c;

    iget-object v1, p0, Lkotlin/t/c;->b:Lkotlin/t/g$b;

    invoke-direct {v0, p1, v1}, Lkotlin/t/c;-><init>(Lkotlin/t/g;Lkotlin/t/g$b;)V

    move-object p1, v0

    :goto_0
    return-object p1

    .line 6
    :cond_2
    iget-object p1, p0, Lkotlin/t/c;->a:Lkotlin/t/g;

    return-object p1
.end method

.method public plus(Lkotlin/t/g;)Lkotlin/t/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, Lkotlin/t/g$a;->a(Lkotlin/t/g;Lkotlin/t/g;)Lkotlin/t/g;

    move-result-object p1

    return-object p1
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const/16 v1, 0x5b

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    sget-object v1, Lkotlin/t/c$a;->a:Lkotlin/t/c$a;

    const-string v2, ""

    invoke-virtual {p0, v2, v1}, Lkotlin/t/c;->fold(Ljava/lang/Object;Lkotlin/u/c/p;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x5d

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

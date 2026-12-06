.class Lkotlin/y/h;
.super Lkotlin/y/g;
.source "Sequences.kt"


# direct methods
.method public static a(Ljava/util/Iterator;)Lkotlin/y/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Ljava/util/Iterator<",
            "+TT;>;)",
            "Lkotlin/y/d<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lkotlin/y/h$a;

    invoke-direct {v0, p0}, Lkotlin/y/h$a;-><init>(Ljava/util/Iterator;)V

    invoke-static {v0}, Lkotlin/y/h;->b(Lkotlin/y/d;)Lkotlin/y/d;

    move-result-object p0

    return-object p0
.end method

.method public static final b(Lkotlin/y/d;)Lkotlin/y/d;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Lkotlin/y/d<",
            "+TT;>;)",
            "Lkotlin/y/d<",
            "TT;>;"
        }
    .end annotation

    const-string v0, "<this>"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    instance-of v0, p0, Lkotlin/y/a;

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    new-instance v0, Lkotlin/y/a;

    invoke-direct {v0, p0}, Lkotlin/y/a;-><init>(Lkotlin/y/d;)V

    move-object p0, v0

    :goto_0
    return-object p0
.end method

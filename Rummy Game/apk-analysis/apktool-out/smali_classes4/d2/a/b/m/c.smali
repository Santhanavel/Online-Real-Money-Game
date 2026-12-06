.class public Ld2/a/b/m/c;
.super Ld2/a/b/m/f;
.source "DefaultMapper.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ld2/a/b/m/f<",
        "TT;>;"
    }
.end annotation


# direct methods
.method protected constructor <init>(Ld2/a/b/m/e;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Ld2/a/b/m/f;-><init>(Ld2/a/b/m/e;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/Object;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ld2/a/b/a;

    invoke-virtual {p1, p2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public c()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Ld2/a/b/a;

    invoke-direct {v0}, Ld2/a/b/a;-><init>()V

    return-object v0
.end method

.method public d()Ljava/lang/Object;
    .locals 1

    .line 1
    new-instance v0, Ld2/a/b/d;

    invoke-direct {v0}, Ld2/a/b/d;-><init>()V

    return-object v0
.end method

.method public e(Ljava/lang/Object;Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Ld2/a/b/d;

    invoke-virtual {p1, p2, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-void
.end method

.method public f(Ljava/lang/String;)Ld2/a/b/m/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ld2/a/b/m/f<",
            "Ld2/a/b/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Ld2/a/b/m/f;->a:Ld2/a/b/m/e;

    iget-object p1, p1, Ld2/a/b/m/e;->b:Ld2/a/b/m/f;

    return-object p1
.end method

.method public g(Ljava/lang/String;)Ld2/a/b/m/f;
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")",
            "Ld2/a/b/m/f<",
            "Ld2/a/b/c;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object p1, p0, Ld2/a/b/m/f;->a:Ld2/a/b/m/e;

    iget-object p1, p1, Ld2/a/b/m/e;->b:Ld2/a/b/m/f;

    return-object p1
.end method

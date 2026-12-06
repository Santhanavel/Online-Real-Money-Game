.class public Lcom/facebook/react/common/g/a;
.super Ljava/lang/Object;
.source "OkHttpCallUtil.java"


# direct methods
.method public static a(Lokhttp3/c0;Ljava/lang/Object;)V
    .locals 3

    .line 1
    invoke-virtual {p0}, Lokhttp3/c0;->n()Lokhttp3/r;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/r;->j()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_1

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lokhttp3/f;

    .line 2
    invoke-interface {v1}, Lokhttp3/f;->H()Lokhttp3/d0;

    move-result-object v2

    invoke-virtual {v2}, Lokhttp3/d0;->j()Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_0

    .line 3
    invoke-interface {v1}, Lokhttp3/f;->cancel()V

    return-void

    .line 4
    :cond_1
    invoke-virtual {p0}, Lokhttp3/c0;->n()Lokhttp3/r;

    move-result-object p0

    invoke-virtual {p0}, Lokhttp3/r;->k()Ljava/util/List;

    move-result-object p0

    invoke-interface {p0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p0

    :cond_2
    invoke-interface {p0}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-interface {p0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lokhttp3/f;

    .line 5
    invoke-interface {v0}, Lokhttp3/f;->H()Lokhttp3/d0;

    move-result-object v1

    invoke-virtual {v1}, Lokhttp3/d0;->j()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 6
    invoke-interface {v0}, Lokhttp3/f;->cancel()V

    :cond_3
    return-void
.end method

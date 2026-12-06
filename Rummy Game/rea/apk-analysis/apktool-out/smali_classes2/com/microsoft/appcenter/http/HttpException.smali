.class public Lcom/microsoft/appcenter/http/HttpException;
.super Ljava/io/IOException;
.source "HttpException.java"


# instance fields
.field private final a:Lcom/microsoft/appcenter/http/a;


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_2

    .line 1
    const-class v0, Lcom/microsoft/appcenter/http/HttpException;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_1

    goto :goto_0

    .line 2
    :cond_1
    check-cast p1, Lcom/microsoft/appcenter/http/HttpException;

    .line 3
    iget-object v0, p0, Lcom/microsoft/appcenter/http/HttpException;->a:Lcom/microsoft/appcenter/http/a;

    iget-object p1, p1, Lcom/microsoft/appcenter/http/HttpException;->a:Lcom/microsoft/appcenter/http/a;

    invoke-virtual {v0, p1}, Lcom/microsoft/appcenter/http/a;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public hashCode()I
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/microsoft/appcenter/http/HttpException;->a:Lcom/microsoft/appcenter/http/a;

    invoke-virtual {v0}, Lcom/microsoft/appcenter/http/a;->hashCode()I

    move-result v0

    return v0
.end method

.class public final Llive/hms/video/e/v/a/c;
.super Ljava/lang/Object;
.source "Recording.kt"


# instance fields
.field private final a:Llive/hms/video/e/v/a/d;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "sfu"
    .end annotation
.end field

.field private final b:Llive/hms/video/e/v/a/a;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "browser"
    .end annotation
.end field

.field private final c:Llive/hms/video/e/v/a/b;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hls"
    .end annotation
.end field


# virtual methods
.method public final a()Llive/hms/video/e/v/a/a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/v/a/c;->b:Llive/hms/video/e/v/a/a;

    return-object v0
.end method

.method public final b()Llive/hms/video/e/v/a/b;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/v/a/c;->c:Llive/hms/video/e/v/a/b;

    return-object v0
.end method

.method public final c()Llive/hms/video/e/v/a/d;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/e/v/a/c;->a:Llive/hms/video/e/v/a/d;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/e/v/a/c;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/e/v/a/c;

    iget-object v1, p0, Llive/hms/video/e/v/a/c;->a:Llive/hms/video/e/v/a/d;

    iget-object v3, p1, Llive/hms/video/e/v/a/c;->a:Llive/hms/video/e/v/a/d;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/e/v/a/c;->b:Llive/hms/video/e/v/a/a;

    iget-object v3, p1, Llive/hms/video/e/v/a/c;->b:Llive/hms/video/e/v/a/a;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Llive/hms/video/e/v/a/c;->c:Llive/hms/video/e/v/a/b;

    iget-object p1, p1, Llive/hms/video/e/v/a/c;->c:Llive/hms/video/e/v/a/b;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Llive/hms/video/e/v/a/c;->a:Llive/hms/video/e/v/a/d;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/e/v/a/d;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Llive/hms/video/e/v/a/c;->b:Llive/hms/video/e/v/a/a;

    if-nez v2, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Llive/hms/video/e/v/a/a;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Llive/hms/video/e/v/a/c;->c:Llive/hms/video/e/v/a/b;

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Llive/hms/video/e/v/a/b;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Recording(sfu="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/e/v/a/c;->a:Llive/hms/video/e/v/a/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", browser="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/e/v/a/c;->b:Llive/hms/video/e/v/a/a;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", hls="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/e/v/a/c;->c:Llive/hms/video/e/v/a/b;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

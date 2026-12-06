.class public final Llive/hms/video/sdk/models/k$y;
.super Ljava/lang/Object;
.source "HMSNotifications.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/sdk/models/k;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "y"
.end annotation


# instance fields
.field private final a:Llive/hms/video/sdk/models/k$u;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "rtmp"
    .end annotation
.end field

.field private final b:Llive/hms/video/sdk/models/k$f;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hls"
    .end annotation
.end field


# virtual methods
.method public final a()Llive/hms/video/sdk/models/k$f;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/k$y;->b:Llive/hms/video/sdk/models/k$f;

    return-object v0
.end method

.method public final b()Llive/hms/video/sdk/models/k$u;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/k$y;->a:Llive/hms/video/sdk/models/k$u;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/sdk/models/k$y;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/sdk/models/k$y;

    iget-object v1, p0, Llive/hms/video/sdk/models/k$y;->a:Llive/hms/video/sdk/models/k$u;

    iget-object v3, p1, Llive/hms/video/sdk/models/k$y;->a:Llive/hms/video/sdk/models/k$u;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/sdk/models/k$y;->b:Llive/hms/video/sdk/models/k$f;

    iget-object p1, p1, Llive/hms/video/sdk/models/k$y;->b:Llive/hms/video/sdk/models/k$f;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Llive/hms/video/sdk/models/k$y;->a:Llive/hms/video/sdk/models/k$u;

    invoke-virtual {v0}, Llive/hms/video/sdk/models/k$u;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/k$y;->b:Llive/hms/video/sdk/models/k$f;

    invoke-virtual {v1}, Llive/hms/video/sdk/models/k$f;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Streaming(rtmp="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/k$y;->a:Llive/hms/video/sdk/models/k$u;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", hls="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/k$y;->b:Llive/hms/video/sdk/models/k$f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

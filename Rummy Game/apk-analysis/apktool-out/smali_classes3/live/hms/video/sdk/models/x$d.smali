.class public final Llive/hms/video/sdk/models/x$d;
.super Llive/hms/video/sdk/models/x;
.source "SDKUpdate.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/sdk/models/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "d"
.end annotation


# instance fields
.field private final b:Llive/hms/video/sdk/models/l;

.field private final c:Llive/hms/video/sdk/models/z/b;

.field private final d:Ljava/lang/String;


# direct methods
.method public constructor <init>(Llive/hms/video/sdk/models/l;Llive/hms/video/sdk/models/z/b;Ljava/lang/String;)V
    .locals 1

    const-string v0, "suggestedRole"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "token"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Llive/hms/video/sdk/models/x;-><init>(Lkotlin/u/d/g;)V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/models/x$d;->b:Llive/hms/video/sdk/models/l;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/models/x$d;->c:Llive/hms/video/sdk/models/z/b;

    .line 4
    iput-object p3, p0, Llive/hms/video/sdk/models/x$d;->d:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/sdk/models/l;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/x$d;->b:Llive/hms/video/sdk/models/l;

    return-object v0
.end method

.method public final b()Llive/hms/video/sdk/models/z/b;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/x$d;->c:Llive/hms/video/sdk/models/z/b;

    return-object v0
.end method

.method public final c()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/x$d;->d:Ljava/lang/String;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/sdk/models/x$d;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/sdk/models/x$d;

    iget-object v1, p0, Llive/hms/video/sdk/models/x$d;->b:Llive/hms/video/sdk/models/l;

    iget-object v3, p1, Llive/hms/video/sdk/models/x$d;->b:Llive/hms/video/sdk/models/l;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/sdk/models/x$d;->c:Llive/hms/video/sdk/models/z/b;

    iget-object v3, p1, Llive/hms/video/sdk/models/x$d;->c:Llive/hms/video/sdk/models/z/b;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Llive/hms/video/sdk/models/x$d;->d:Ljava/lang/String;

    iget-object p1, p1, Llive/hms/video/sdk/models/x$d;->d:Ljava/lang/String;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Llive/hms/video/sdk/models/x$d;->b:Llive/hms/video/sdk/models/l;

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/x$d;->c:Llive/hms/video/sdk/models/z/b;

    invoke-virtual {v1}, Llive/hms/video/sdk/models/z/b;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/x$d;->d:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSRoleChangeRequest(requestedBy="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/x$d;->b:Llive/hms/video/sdk/models/l;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", suggestedRole="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/x$d;->c:Llive/hms/video/sdk/models/z/b;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", token="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/x$d;->d:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

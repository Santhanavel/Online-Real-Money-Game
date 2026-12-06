.class public final Llive/hms/video/sdk/models/z/b;
.super Ljava/lang/Object;
.source "HMSRole.kt"


# instance fields
.field private final a:Ljava/lang/String;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "name"
    .end annotation
.end field

.field private b:Llive/hms/video/sdk/models/z/d;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "publishParams"
    .end annotation
.end field

.field private final c:Llive/hms/video/sdk/models/z/f;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "subscribeParams"
    .end annotation
.end field

.field private final d:Llive/hms/video/sdk/models/z/c;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "permissions"
    .end annotation
.end field

.field private final e:I
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "priority"
    .end annotation
.end field


# direct methods
.method public constructor <init>(Ljava/lang/String;Llive/hms/video/sdk/models/z/d;Llive/hms/video/sdk/models/z/f;Llive/hms/video/sdk/models/z/c;I)V
    .locals 1

    const-string v0, "name"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "permission"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/models/z/b;->a:Ljava/lang/String;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/models/z/b;->b:Llive/hms/video/sdk/models/z/d;

    .line 4
    iput-object p3, p0, Llive/hms/video/sdk/models/z/b;->c:Llive/hms/video/sdk/models/z/f;

    .line 5
    iput-object p4, p0, Llive/hms/video/sdk/models/z/b;->d:Llive/hms/video/sdk/models/z/c;

    .line 6
    iput p5, p0, Llive/hms/video/sdk/models/z/b;->e:I

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/z/b;->a:Ljava/lang/String;

    return-object v0
.end method

.method public final b()Llive/hms/video/sdk/models/z/c;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/z/b;->d:Llive/hms/video/sdk/models/z/c;

    return-object v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/sdk/models/z/b;->e:I

    return v0
.end method

.method public final d()Llive/hms/video/sdk/models/z/d;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/z/b;->b:Llive/hms/video/sdk/models/z/d;

    return-object v0
.end method

.method public final e()Llive/hms/video/sdk/models/z/f;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/z/b;->c:Llive/hms/video/sdk/models/z/f;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/sdk/models/z/b;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/sdk/models/z/b;

    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->a:Ljava/lang/String;

    iget-object v3, p1, Llive/hms/video/sdk/models/z/b;->a:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->b:Llive/hms/video/sdk/models/z/d;

    iget-object v3, p1, Llive/hms/video/sdk/models/z/b;->b:Llive/hms/video/sdk/models/z/d;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->c:Llive/hms/video/sdk/models/z/f;

    iget-object v3, p1, Llive/hms/video/sdk/models/z/b;->c:Llive/hms/video/sdk/models/z/f;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->d:Llive/hms/video/sdk/models/z/c;

    iget-object v3, p1, Llive/hms/video/sdk/models/z/b;->d:Llive/hms/video/sdk/models/z/c;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget v1, p0, Llive/hms/video/sdk/models/z/b;->e:I

    iget p1, p1, Llive/hms/video/sdk/models/z/b;->e:I

    if-eq v1, p1, :cond_6

    return v2

    :cond_6
    return v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Llive/hms/video/sdk/models/z/b;->a:Ljava/lang/String;

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->b:Llive/hms/video/sdk/models/z/d;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Llive/hms/video/sdk/models/z/d;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->c:Llive/hms/video/sdk/models/z/f;

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Llive/hms/video/sdk/models/z/f;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->d:Llive/hms/video/sdk/models/z/c;

    invoke-virtual {v1}, Llive/hms/video/sdk/models/z/c;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Llive/hms/video/sdk/models/z/b;->e:I

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSRole(name="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", publishParams="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->b:Llive/hms/video/sdk/models/z/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", subscribeParams="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->c:Llive/hms/video/sdk/models/z/f;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", permission="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/models/z/b;->d:Llive/hms/video/sdk/models/z/c;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", priority="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Llive/hms/video/sdk/models/z/b;->e:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

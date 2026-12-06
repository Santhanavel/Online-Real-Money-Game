.class public final Llive/hms/video/sdk/managers/r$b;
.super Ljava/lang/Object;
.source "TrackDegradationManager.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/sdk/managers/r;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "b"
.end annotation


# instance fields
.field private final a:Llive/hms/video/a/d/d;

.field private final b:Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;


# direct methods
.method public constructor <init>(Llive/hms/video/a/d/d;Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;)V
    .locals 1

    const-string v0, "videosToDisplay"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/sdk/managers/r$b;->a:Llive/hms/video/a/d/d;

    .line 3
    iput-object p2, p0, Llive/hms/video/sdk/managers/r$b;->b:Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/r$b;->b:Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    return-object v0
.end method

.method public final b()Llive/hms/video/a/d/d;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/managers/r$b;->a:Llive/hms/video/a/d/d;

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/sdk/managers/r$b;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/sdk/managers/r$b;

    iget-object v1, p0, Llive/hms/video/sdk/managers/r$b;->a:Llive/hms/video/a/d/d;

    iget-object v3, p1, Llive/hms/video/sdk/managers/r$b;->a:Llive/hms/video/a/d/d;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/sdk/managers/r$b;->b:Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    iget-object p1, p1, Llive/hms/video/sdk/managers/r$b;->b:Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Llive/hms/video/sdk/managers/r$b;->a:Llive/hms/video/a/d/d;

    invoke-virtual {v0}, Llive/hms/video/a/d/d;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/sdk/managers/r$b;->b:Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "TotalDegradationInfo(videosToDisplay="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/managers/r$b;->a:Llive/hms/video/a/d/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", latestTrackInfo="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/sdk/managers/r$b;->b:Llive/hms/video/sdk/managers/local/muteonphonecall/a$a;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

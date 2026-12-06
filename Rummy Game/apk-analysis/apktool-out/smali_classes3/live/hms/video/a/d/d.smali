.class public final Llive/hms/video/a/d/d;
.super Ljava/lang/Object;
.source "TrackDegradation.kt"


# instance fields
.field private final a:I

.field private final b:I


# direct methods
.method public constructor <init>(II)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput p1, p0, Llive/hms/video/a/d/d;->a:I

    .line 3
    iput p2, p0, Llive/hms/video/a/d/d;->b:I

    return-void
.end method

.method public static synthetic b(Llive/hms/video/a/d/d;IIILjava/lang/Object;)Llive/hms/video/a/d/d;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget p1, p0, Llive/hms/video/a/d/d;->a:I

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget p2, p0, Llive/hms/video/a/d/d;->b:I

    :cond_1
    invoke-virtual {p0, p1, p2}, Llive/hms/video/a/d/d;->a(II)Llive/hms/video/a/d/d;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final a(II)Llive/hms/video/a/d/d;
    .locals 1

    new-instance v0, Llive/hms/video/a/d/d;

    invoke-direct {v0, p1, p2}, Llive/hms/video/a/d/d;-><init>(II)V

    return-object v0
.end method

.method public final c()I
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/a/d/d;->a:I

    return v0
.end method

.method public final d()I
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/a/d/d;->b:I

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/a/d/d;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/a/d/d;

    iget v1, p0, Llive/hms/video/a/d/d;->a:I

    iget v3, p1, Llive/hms/video/a/d/d;->a:I

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget v1, p0, Llive/hms/video/a/d/d;->b:I

    iget p1, p1, Llive/hms/video/a/d/d;->b:I

    if-eq v1, p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget v0, p0, Llive/hms/video/a/d/d;->a:I

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Llive/hms/video/a/d/d;->b:I

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "CurrentVideosToDisplay(maxVideosToDisplay="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Llive/hms/video/a/d/d;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", numVideosToDisplay="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Llive/hms/video/a/d/d;->b:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

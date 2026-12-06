.class public final Llive/hms/video/a/d/m$a$a;
.super Llive/hms/video/a/d/m$a;
.source "TrackDegradation.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/a/d/m$a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "a"
.end annotation


# instance fields
.field private final a:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-direct {p0, v0}, Llive/hms/video/a/d/m$a;-><init>(Lkotlin/u/d/g;)V

    .line 2
    iput p1, p0, Llive/hms/video/a/d/m$a$a;->a:I

    return-void
.end method


# virtual methods
.method public final a(I)Llive/hms/video/a/d/m$a$a;
    .locals 1

    new-instance v0, Llive/hms/video/a/d/m$a$a;

    invoke-direct {v0, p1}, Llive/hms/video/a/d/m$a$a;-><init>(I)V

    return-object v0
.end method

.method public final b()I
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/a/d/m$a$a;->a:I

    return v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget v0, p0, Llive/hms/video/a/d/m$a$a;->a:I

    if-gtz v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/a/d/m$a$a;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/a/d/m$a$a;

    iget v1, p0, Llive/hms/video/a/d/m$a$a;->a:I

    iget p1, p1, Llive/hms/video/a/d/m$a$a;->a:I

    if-eq v1, p1, :cond_2

    return v2

    :cond_2
    return v0
.end method

.method public hashCode()I
    .locals 1

    iget v0, p0, Llive/hms/video/a/d/m$a$a;->a:I

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "ConsideringDegrade(gracePeriodInTicks="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Llive/hms/video/a/d/m$a$a;->a:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.class public final Llive/hms/video/a/g/e;
.super Ljava/lang/Object;
.source "HMSStatsObserver.kt"


# instance fields
.field private final a:Llive/hms/video/a/g/d;

.field private final b:Llive/hms/video/a/g/d;

.field private final c:Llive/hms/video/a/g/d;


# direct methods
.method public constructor <init>(Llive/hms/video/a/g/d;Llive/hms/video/a/g/d;Llive/hms/video/a/g/d;)V
    .locals 1

    const-string v0, "combined"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "audio"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "video"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Llive/hms/video/a/g/e;->a:Llive/hms/video/a/g/d;

    .line 3
    iput-object p2, p0, Llive/hms/video/a/g/e;->b:Llive/hms/video/a/g/d;

    .line 4
    iput-object p3, p0, Llive/hms/video/a/g/e;->c:Llive/hms/video/a/g/d;

    return-void
.end method


# virtual methods
.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/a/g/e;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/a/g/e;

    iget-object v1, p0, Llive/hms/video/a/g/e;->a:Llive/hms/video/a/g/d;

    iget-object v3, p1, Llive/hms/video/a/g/e;->a:Llive/hms/video/a/g/d;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Llive/hms/video/a/g/e;->b:Llive/hms/video/a/g/d;

    iget-object v3, p1, Llive/hms/video/a/g/e;->b:Llive/hms/video/a/g/d;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Llive/hms/video/a/g/e;->c:Llive/hms/video/a/g/d;

    iget-object p1, p1, Llive/hms/video/a/g/e;->c:Llive/hms/video/a/g/d;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget-object v0, p0, Llive/hms/video/a/g/e;->a:Llive/hms/video/a/g/d;

    invoke-virtual {v0}, Llive/hms/video/a/g/d;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/a/g/e;->b:Llive/hms/video/a/g/d;

    invoke-virtual {v1}, Llive/hms/video/a/g/d;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/a/g/e;->c:Llive/hms/video/a/g/d;

    invoke-virtual {v1}, Llive/hms/video/a/g/d;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSRTCStatsReport(combined="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/a/g/e;->a:Llive/hms/video/a/g/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", audio="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/a/g/e;->b:Llive/hms/video/a/g/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", video="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/a/g/e;->c:Llive/hms/video/a/g/d;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

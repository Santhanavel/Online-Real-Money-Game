.class public final Llive/hms/video/media/settings/c;
.super Ljava/lang/Object;
.source "HMSLogSettings.kt"


# instance fields
.field private final a:J

.field private final b:Z

.field private final c:Llive/hms/video/utils/HMSLogger$LogLevel;


# direct methods
.method public constructor <init>()V
    .locals 7

    const-wide/16 v1, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x7

    const/4 v6, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v6}, Llive/hms/video/media/settings/c;-><init>(JZLlive/hms/video/utils/HMSLogger$LogLevel;ILkotlin/u/d/g;)V

    return-void
.end method

.method public constructor <init>(JZLlive/hms/video/utils/HMSLogger$LogLevel;)V
    .locals 1

    const-string v0, "level"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-wide p1, p0, Llive/hms/video/media/settings/c;->a:J

    .line 3
    iput-boolean p3, p0, Llive/hms/video/media/settings/c;->b:Z

    .line 4
    iput-object p4, p0, Llive/hms/video/media/settings/c;->c:Llive/hms/video/utils/HMSLogger$LogLevel;

    return-void
.end method

.method public synthetic constructor <init>(JZLlive/hms/video/utils/HMSLogger$LogLevel;ILkotlin/u/d/g;)V
    .locals 0

    and-int/lit8 p6, p5, 0x1

    if-eqz p6, :cond_0

    const-wide/32 p1, 0xf4240

    :cond_0
    and-int/lit8 p6, p5, 0x2

    if-eqz p6, :cond_1

    const/4 p3, 0x0

    :cond_1
    and-int/lit8 p5, p5, 0x4

    if-eqz p5, :cond_2

    .line 5
    sget-object p4, Llive/hms/video/utils/HMSLogger$LogLevel;->DEBUG:Llive/hms/video/utils/HMSLogger$LogLevel;

    .line 6
    :cond_2
    invoke-direct {p0, p1, p2, p3, p4}, Llive/hms/video/media/settings/c;-><init>(JZLlive/hms/video/utils/HMSLogger$LogLevel;)V

    return-void
.end method


# virtual methods
.method public final a()Llive/hms/video/utils/HMSLogger$LogLevel;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/media/settings/c;->c:Llive/hms/video/utils/HMSLogger$LogLevel;

    return-object v0
.end method

.method public final b()J
    .locals 2

    .line 1
    iget-wide v0, p0, Llive/hms/video/media/settings/c;->a:J

    return-wide v0
.end method

.method public final c()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Llive/hms/video/media/settings/c;->b:Z

    return v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Llive/hms/video/media/settings/c;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Llive/hms/video/media/settings/c;

    iget-wide v3, p0, Llive/hms/video/media/settings/c;->a:J

    iget-wide v5, p1, Llive/hms/video/media/settings/c;->a:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_2

    return v2

    :cond_2
    iget-boolean v1, p0, Llive/hms/video/media/settings/c;->b:Z

    iget-boolean v3, p1, Llive/hms/video/media/settings/c;->b:Z

    if-eq v1, v3, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Llive/hms/video/media/settings/c;->c:Llive/hms/video/utils/HMSLogger$LogLevel;

    iget-object p1, p1, Llive/hms/video/media/settings/c;->c:Llive/hms/video/utils/HMSLogger$LogLevel;

    if-eq v1, p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public hashCode()I
    .locals 2

    iget-wide v0, p0, Llive/hms/video/media/settings/c;->a:J

    invoke-static {v0, v1}, Ld;->a(J)I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Llive/hms/video/media/settings/c;->b:Z

    if-eqz v1, :cond_0

    const/4 v1, 0x1

    :cond_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Llive/hms/video/media/settings/c;->c:Llive/hms/video/utils/HMSLogger$LogLevel;

    invoke-virtual {v1}, Ljava/lang/Enum;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "HMSLogSettings(maxDirSizeInBytes="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Llive/hms/video/media/settings/c;->a:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", isLogStorageEnabled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Llive/hms/video/media/settings/c;->b:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", level="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Llive/hms/video/media/settings/c;->c:Llive/hms/video/utils/HMSLogger$LogLevel;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

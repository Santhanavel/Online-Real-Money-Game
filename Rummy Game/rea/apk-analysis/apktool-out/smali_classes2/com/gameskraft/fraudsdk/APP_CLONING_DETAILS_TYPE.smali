.class public final Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;
.super Ljava/lang/Object;
.source "FraudDetectionBootup.kt"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# instance fields
.field private detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

.field private reasons:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>(Lcom/gameskraft/fraudsdk/BOOL_STATUS;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/BOOL_STATUS;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    .line 3
    iput-object p2, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    return-void
.end method

.method public static synthetic copy$default(Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;Lcom/gameskraft/fraudsdk/BOOL_STATUS;Ljava/util/List;ILjava/lang/Object;)Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;
    .locals 0

    and-int/lit8 p4, p3, 0x1

    if-eqz p4, :cond_0

    iget-object p1, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    :cond_0
    and-int/lit8 p3, p3, 0x2

    if-eqz p3, :cond_1

    iget-object p2, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    :cond_1
    invoke-virtual {p0, p1, p2}, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->copy(Lcom/gameskraft/fraudsdk/BOOL_STATUS;Ljava/util/List;)Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Lcom/gameskraft/fraudsdk/BOOL_STATUS;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    return-object v0
.end method

.method public final component2()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    return-object v0
.end method

.method public final copy(Lcom/gameskraft/fraudsdk/BOOL_STATUS;Ljava/util/List;)Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/BOOL_STATUS;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;"
        }
    .end annotation

    new-instance v0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;

    invoke-direct {v0, p1, p2}, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;-><init>(Lcom/gameskraft/fraudsdk/BOOL_STATUS;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    iget-object p1, p1, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_3

    return v2

    :cond_3
    return v0
.end method

.method public final getDetected()Lcom/gameskraft/fraudsdk/BOOL_STATUS;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    return-object v0
.end method

.method public final getReasons()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Enum;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    if-nez v2, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    return v0
.end method

.method public final setDetected(Lcom/gameskraft/fraudsdk/BOOL_STATUS;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    return-void
.end method

.method public final setReasons(Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "APP_CLONING_DETAILS_TYPE(detected="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->detected:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", reasons="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;->reasons:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

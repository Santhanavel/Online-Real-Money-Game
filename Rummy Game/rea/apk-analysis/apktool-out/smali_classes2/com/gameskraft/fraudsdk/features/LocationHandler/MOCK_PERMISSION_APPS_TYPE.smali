.class public final Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;
.super Ljava/lang/Object;
.source "LocationSpoofDetector.kt"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# instance fields
.field private allMockLocationAppPackages:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private allMockLocationApps:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private areThereMockPermissionAppsInstalled:Z


# direct methods
.method public constructor <init>()V
    .locals 6

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x7

    const/4 v5, 0x0

    move-object v0, p0

    invoke-direct/range {v0 .. v5}, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;-><init>(ZLjava/util/List;Ljava/util/List;ILkotlin/u/d/g;)V

    return-void
.end method

.method public constructor <init>(ZLjava/util/List;Ljava/util/List;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    .line 3
    iput-object p2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    .line 4
    iput-object p3, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    return-void
.end method

.method public synthetic constructor <init>(ZLjava/util/List;Ljava/util/List;ILkotlin/u/d/g;)V
    .locals 1

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    const/4 p1, 0x0

    :cond_0
    and-int/lit8 p5, p4, 0x2

    const/4 v0, 0x0

    if-eqz p5, :cond_1

    move-object p2, v0

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    move-object p3, v0

    .line 5
    :cond_2
    invoke-direct {p0, p1, p2, p3}, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;-><init>(ZLjava/util/List;Ljava/util/List;)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;ZLjava/util/List;Ljava/util/List;ILjava/lang/Object;)Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;
    .locals 0

    and-int/lit8 p5, p4, 0x1

    if-eqz p5, :cond_0

    iget-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    :cond_0
    and-int/lit8 p5, p4, 0x2

    if-eqz p5, :cond_1

    iget-object p2, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    :cond_1
    and-int/lit8 p4, p4, 0x4

    if-eqz p4, :cond_2

    iget-object p3, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    :cond_2
    invoke-virtual {p0, p1, p2, p3}, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->copy(ZLjava/util/List;Ljava/util/List;)Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;

    move-result-object p0

    return-object p0
.end method


# virtual methods
.method public final component1()Z
    .locals 1

    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    return v0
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

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    return-object v0
.end method

.method public final component3()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    return-object v0
.end method

.method public final copy(ZLjava/util/List;Ljava/util/List;)Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(Z",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)",
            "Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;"
        }
    .end annotation

    new-instance v0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;

    invoke-direct {v0, p1, p2, p3}, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;-><init>(ZLjava/util/List;Ljava/util/List;)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;

    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    iget-boolean v3, p1, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    if-eq v1, v3, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    iget-object p1, p1, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_4

    return v2

    :cond_4
    return v0
.end method

.method public final getAllMockLocationAppPackages()Ljava/util/List;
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
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    return-object v0
.end method

.method public final getAllMockLocationApps()Ljava/util/List;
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
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    return-object v0
.end method

.method public final getAreThereMockPermissionAppsInstalled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    return v0
.end method

.method public hashCode()I
    .locals 3

    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    if-eqz v0, :cond_0

    const/4 v0, 0x1

    :cond_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    if-nez v1, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v1}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    return v0
.end method

.method public final setAllMockLocationAppPackages(Ljava/util/List;)V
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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    return-void
.end method

.method public final setAllMockLocationApps(Ljava/util/List;)V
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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    return-void
.end method

.method public final setAreThereMockPermissionAppsInstalled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "MOCK_PERMISSION_APPS_TYPE(areThereMockPermissionAppsInstalled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->areThereMockPermissionAppsInstalled:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", allMockLocationAppPackages="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", allMockLocationApps="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/features/LocationHandler/MOCK_PERMISSION_APPS_TYPE;->allMockLocationApps:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

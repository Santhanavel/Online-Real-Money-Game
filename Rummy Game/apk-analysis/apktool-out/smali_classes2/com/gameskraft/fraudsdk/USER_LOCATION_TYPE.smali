.class public final Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;
.super Ljava/lang/Object;
.source "FraudDetectionBootup.kt"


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

.field private areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

.field private canGetLocation:Ljava/lang/Boolean;

.field private isLocationMightBeMocked:Ljava/lang/Boolean;

.field private isMockSettingsON:Ljava/lang/Boolean;

.field private lat:Ljava/lang/Double;

.field private long:Ljava/lang/Double;


# direct methods
.method public constructor <init>(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Double;",
            "Ljava/lang/Double;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Boolean;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    .line 3
    iput-object p2, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    .line 4
    iput-object p3, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    .line 5
    iput-object p4, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    .line 6
    iput-object p5, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    .line 7
    iput-object p6, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    .line 8
    iput-object p7, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    .line 9
    iput-object p8, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    return-void
.end method

.method public static synthetic copy$default(Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;ILjava/lang/Object;)Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;
    .locals 9

    move-object v0, p0

    move/from16 v1, p9

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    goto :goto_0

    :cond_0
    move-object v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    goto :goto_1

    :cond_1
    move-object v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    goto :goto_2

    :cond_2
    move-object v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    goto :goto_3

    :cond_3
    move-object v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    goto :goto_4

    :cond_4
    move-object v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    goto :goto_5

    :cond_5
    move-object v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v1, v1, 0x80

    if-eqz v1, :cond_7

    iget-object v1, v0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    goto :goto_7

    :cond_7
    move-object/from16 v1, p8

    :goto_7
    move-object p1, v2

    move-object p2, v3

    move-object p3, v4

    move-object p4, v5

    move-object p5, v6

    move-object p6, v7

    move-object/from16 p7, v8

    move-object/from16 p8, v1

    invoke-virtual/range {p0 .. p8}, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->copy(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Ljava/lang/Double;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    return-object v0
.end method

.method public final component2()Ljava/lang/Double;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    return-object v0
.end method

.method public final component3()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final component4()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final component5()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final component6()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    return-object v0
.end method

.method public final component7()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    return-object v0
.end method

.method public final component8()Ljava/lang/Boolean;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final copy(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Double;",
            "Ljava/lang/Double;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/lang/Boolean;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Ljava/lang/Boolean;",
            ")",
            "Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;"
        }
    .end annotation

    new-instance v9, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;

    move-object v0, v9

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    invoke-direct/range {v0 .. v8}, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;-><init>(Ljava/lang/Double;Ljava/lang/Double;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Boolean;)V

    return-object v9
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 4

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    iget-object p1, p1, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    invoke-static {v1, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_9

    return v2

    :cond_9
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
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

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
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    return-object v0
.end method

.method public final getAreThereMockPermissionAppsInstalled()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final getCanGetLocation()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final getLat()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    return-object v0
.end method

.method public final getLong()Ljava/lang/Double;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    return-object v0
.end method

.method public hashCode()I
    .locals 3

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    const/4 v0, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    :goto_0
    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    if-nez v2, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_1
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    if-nez v2, :cond_2

    const/4 v2, 0x0

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_2
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    if-nez v2, :cond_3

    const/4 v2, 0x0

    goto :goto_3

    :cond_3
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_3
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    if-nez v2, :cond_4

    const/4 v2, 0x0

    goto :goto_4

    :cond_4
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_4
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    if-nez v2, :cond_5

    const/4 v2, 0x0

    goto :goto_5

    :cond_5
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_5
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    if-nez v2, :cond_6

    const/4 v2, 0x0

    goto :goto_6

    :cond_6
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v2

    :goto_6
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget-object v2, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    if-nez v2, :cond_7

    goto :goto_7

    :cond_7
    invoke-virtual {v2}, Ljava/lang/Object;->hashCode()I

    move-result v1

    :goto_7
    add-int/2addr v0, v1

    return v0
.end method

.method public final isLocationMightBeMocked()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    return-object v0
.end method

.method public final isMockSettingsON()Ljava/lang/Boolean;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    return-object v0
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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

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
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    return-void
.end method

.method public final setAreThereMockPermissionAppsInstalled(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    return-void
.end method

.method public final setCanGetLocation(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    return-void
.end method

.method public final setLat(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    return-void
.end method

.method public final setLocationMightBeMocked(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    return-void
.end method

.method public final setLong(Ljava/lang/Double;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    return-void
.end method

.method public final setMockSettingsON(Ljava/lang/Boolean;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "USER_LOCATION_TYPE(lat="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->lat:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", long="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->long:Ljava/lang/Double;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", canGetLocation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->canGetLocation:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isMockSettingsON="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isMockSettingsON:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", areThereMockPermissionAppsInstalled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->areThereMockPermissionAppsInstalled:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", allMockLocationAppPackages="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationAppPackages:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", allMockLocationApps="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->allMockLocationApps:Ljava/util/List;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isLocationMightBeMocked="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;->isLocationMightBeMocked:Ljava/lang/Boolean;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

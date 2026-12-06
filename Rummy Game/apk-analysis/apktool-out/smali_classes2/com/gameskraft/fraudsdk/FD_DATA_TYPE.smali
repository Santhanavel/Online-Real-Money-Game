.class public final Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;
.super Ljava/lang/Object;
.source "FraudDetectionBootup.kt"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation


# instance fields
.field private accessKey:Ljava/lang/String;

.field private allDataHash:Ljava/lang/String;

.field private allPackagesHash:Ljava/lang/String;

.field private apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private apkSignatureWithoutHM:Ljava/lang/String;

.field private appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;",
            ">;"
        }
    .end annotation
.end field

.field private appSessionId:Ljava/lang/String;

.field private brand:Ljava/lang/String;

.field private build_env:Ljava/lang/String;

.field private deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;",
            ">;"
        }
    .end annotation
.end field

.field private deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;"
        }
    .end annotation
.end field

.field private emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;",
            ">;"
        }
    .end annotation
.end field

.field private hmacKey:Ljava/lang/String;

.field private installationId:Ljava/lang/String;

.field private isAnyNewAppInstalled:Z

.field private isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/BOOL_STATUS;",
            ">;"
        }
    .end annotation
.end field

.field private mKey:Ljava/lang/String;

.field private memDumpDuration:J

.field private networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;",
            ">;"
        }
    .end annotation
.end field

.field private print_logs:Z

.field private releaseName:Ljava/lang/String;

.field private releaseVersion:Ljava/lang/String;

.field private sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private sdkHashStringWithoutHM:Ljava/lang/String;

.field private sdkVersion:Ljava/lang/String;

.field private serverApiVerssion:I

.field private successCounter:I

.field private userId:Ljava/lang/String;

.field private userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;",
            ">;"
        }
    .end annotation
.end field

.field private workManagerError:Ljava/lang/String;

.field private workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

.field private workerSessionId:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 36

    move-object/from16 v0, p0

    const/4 v1, 0x0

    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x0

    const/4 v14, 0x0

    const/4 v15, 0x0

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x0

    const/16 v20, 0x0

    const-wide/16 v21, 0x0

    const/16 v23, 0x0

    const/16 v24, 0x0

    const/16 v25, 0x0

    const/16 v26, 0x0

    const/16 v27, 0x0

    const/16 v28, 0x0

    const/16 v29, 0x0

    const/16 v30, 0x0

    const/16 v31, 0x0

    const/16 v32, 0x0

    const/16 v33, 0x0

    const/16 v34, -0x1

    const/16 v35, 0x0

    invoke-direct/range {v0 .. v35}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;-><init>(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILkotlin/u/d/g;)V

    return-void
.end method

.method public constructor <init>(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V
    .locals 16
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/BOOL_STATUS;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;",
            ">;",
            "Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IJ",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "I)V"
        }
    .end annotation

    move-object/from16 v0, p0

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p11

    move-object/from16 v11, p12

    move-object/from16 v12, p13

    move-object/from16 v13, p14

    move-object/from16 v14, p15

    move-object/from16 v15, p16

    move-object/from16 v0, p30

    const-string v0, "emulatorParams"

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isRooted"

    invoke-static {v2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkHashString"

    invoke-static {v3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userLocation"

    invoke-static {v4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "apkSignature"

    invoke-static {v5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkDetails"

    invoke-static {v6, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workManagerStatus"

    invoke-static {v7, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceDetails"

    invoke-static {v8, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appCloningDetails"

    invoke-static {v9, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "brand"

    invoke-static {v10, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "releaseVersion"

    invoke-static {v11, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "releaseName"

    invoke-static {v12, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkVersion"

    invoke-static {v13, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceFingerprint"

    invoke-static {v14, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workerSessionId"

    invoke-static {v15, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "build_env"

    move-object/from16 v15, p30

    invoke-static {v15, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct/range {p0 .. p0}, Ljava/lang/Object;-><init>()V

    move-object/from16 v0, p0

    .line 2
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    .line 3
    iput-object v2, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    .line 4
    iput-object v3, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    .line 5
    iput-object v4, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    .line 6
    iput-object v5, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    .line 7
    iput-object v6, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    .line 8
    iput-object v7, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    .line 9
    iput-object v8, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    .line 10
    iput-object v9, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-object/from16 v1, p10

    .line 11
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    .line 12
    iput-object v10, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    .line 13
    iput-object v11, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    .line 14
    iput-object v12, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    .line 15
    iput-object v13, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    .line 16
    iput-object v14, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    move-object/from16 v1, p16

    .line 17
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    move-object/from16 v1, p17

    .line 18
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    move-object/from16 v1, p18

    .line 19
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    move-object/from16 v1, p19

    .line 20
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    move/from16 v1, p20

    .line 21
    iput v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    move-wide/from16 v1, p21

    .line 22
    iput-wide v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    move-object/from16 v1, p23

    .line 23
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    move/from16 v1, p24

    .line 24
    iput-boolean v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    move-object/from16 v1, p25

    .line 25
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    move-object/from16 v1, p26

    .line 26
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    move-object/from16 v1, p27

    .line 27
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    move-object/from16 v1, p28

    .line 28
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    move-object/from16 v1, p29

    .line 29
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    .line 30
    iput-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    move/from16 v1, p31

    .line 31
    iput-boolean v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    move-object/from16 v1, p32

    .line 32
    iput-object v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    move/from16 v1, p33

    .line 33
    iput v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    return-void
.end method

.method public synthetic constructor <init>(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILkotlin/u/d/g;)V
    .locals 34

    move/from16 v0, p34

    and-int/lit8 v1, v0, 0x1

    if-eqz v1, :cond_0

    .line 34
    new-instance v1, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x7

    const/4 v7, 0x0

    move-object v2, v1

    invoke-direct/range {v2 .. v7}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_0

    :cond_0
    move-object/from16 v1, p1

    :goto_0
    and-int/lit8 v2, v0, 0x2

    if-eqz v2, :cond_1

    .line 35
    new-instance v2, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x7

    const/4 v8, 0x0

    move-object v3, v2

    invoke-direct/range {v3 .. v8}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_1

    :cond_1
    move-object/from16 v2, p2

    :goto_1
    and-int/lit8 v3, v0, 0x4

    if-eqz v3, :cond_2

    .line 36
    new-instance v3, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x7

    const/4 v9, 0x0

    move-object v4, v3

    invoke-direct/range {v4 .. v9}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_2

    :cond_2
    move-object/from16 v3, p3

    :goto_2
    and-int/lit8 v4, v0, 0x8

    if-eqz v4, :cond_3

    .line 37
    new-instance v4, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v6, 0x0

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x7

    const/4 v10, 0x0

    move-object v5, v4

    invoke-direct/range {v5 .. v10}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_3

    :cond_3
    move-object/from16 v4, p4

    :goto_3
    and-int/lit8 v5, v0, 0x10

    if-eqz v5, :cond_4

    .line 38
    new-instance v5, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x7

    const/4 v11, 0x0

    move-object v6, v5

    invoke-direct/range {v6 .. v11}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_4

    :cond_4
    move-object/from16 v5, p5

    :goto_4
    and-int/lit8 v6, v0, 0x20

    if-eqz v6, :cond_5

    .line 39
    new-instance v6, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v7, 0x0

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x7

    const/4 v11, 0x0

    move-object/from16 p1, v6

    move-object/from16 p2, v7

    move-object/from16 p3, v8

    move-object/from16 p4, v9

    move/from16 p5, v10

    move-object/from16 p6, v11

    invoke-direct/range {p1 .. p6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_5

    :cond_5
    move-object/from16 v6, p6

    :goto_5
    and-int/lit8 v7, v0, 0x40

    if-eqz v7, :cond_6

    .line 40
    sget-object v7, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->NOT_STARTED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    goto :goto_6

    :cond_6
    move-object/from16 v7, p7

    :goto_6
    and-int/lit16 v8, v0, 0x80

    if-eqz v8, :cond_7

    .line 41
    new-instance v8, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x7

    const/4 v13, 0x0

    move-object/from16 p1, v8

    move-object/from16 p2, v9

    move-object/from16 p3, v10

    move-object/from16 p4, v11

    move/from16 p5, v12

    move-object/from16 p6, v13

    invoke-direct/range {p1 .. p6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_7

    :cond_7
    move-object/from16 v8, p8

    :goto_7
    and-int/lit16 v9, v0, 0x100

    if-eqz v9, :cond_8

    .line 42
    new-instance v9, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/4 v10, 0x0

    const/4 v11, 0x0

    const/4 v12, 0x0

    const/4 v13, 0x7

    const/4 v14, 0x0

    move-object/from16 p1, v9

    move-object/from16 p2, v10

    move-object/from16 p3, v11

    move-object/from16 p4, v12

    move/from16 p5, v13

    move-object/from16 p6, v14

    invoke-direct/range {p1 .. p6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_8

    :cond_8
    move-object/from16 v9, p9

    :goto_8
    and-int/lit16 v10, v0, 0x200

    if-eqz v10, :cond_9

    .line 43
    sget-object v10, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v10}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v10

    goto :goto_9

    :cond_9
    move-object/from16 v10, p10

    :goto_9
    and-int/lit16 v11, v0, 0x400

    if-eqz v11, :cond_a

    .line 44
    sget-object v11, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v11}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v11

    goto :goto_a

    :cond_a
    move-object/from16 v11, p11

    :goto_a
    and-int/lit16 v12, v0, 0x800

    if-eqz v12, :cond_b

    .line 45
    sget-object v12, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v12}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v12

    goto :goto_b

    :cond_b
    move-object/from16 v12, p12

    :goto_b
    and-int/lit16 v13, v0, 0x1000

    if-eqz v13, :cond_c

    .line 46
    sget-object v13, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual {v13}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v13

    goto :goto_c

    :cond_c
    move-object/from16 v13, p13

    :goto_c
    and-int/lit16 v14, v0, 0x2000

    if-eqz v14, :cond_d

    const-string v14, "1.2"

    goto :goto_d

    :cond_d
    move-object/from16 v14, p14

    :goto_d
    and-int/lit16 v15, v0, 0x4000

    if-eqz v15, :cond_e

    .line 47
    new-instance v15, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    const/16 v16, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    const/16 v19, 0x7

    const/16 v20, 0x0

    move-object/from16 p1, v15

    move-object/from16 p2, v16

    move-object/from16 p3, v17

    move-object/from16 p4, v18

    move/from16 p5, v19

    move-object/from16 p6, v20

    invoke-direct/range {p1 .. p6}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Lcom/gameskraft/fraudsdk/WORKER_STATUS;Ljava/lang/String;ILkotlin/u/d/g;)V

    goto :goto_e

    :cond_e
    move-object/from16 v15, p15

    :goto_e
    const v16, 0x8000

    and-int v16, v0, v16

    if-eqz v16, :cond_f

    .line 48
    sget-object v16, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual/range {v16 .. v16}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v16

    goto :goto_f

    :cond_f
    move-object/from16 v16, p16

    :goto_f
    const/high16 v17, 0x10000

    and-int v17, v0, v17

    if-eqz v17, :cond_10

    .line 49
    sget-object v17, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual/range {v17 .. v17}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v17

    goto :goto_10

    :cond_10
    move-object/from16 v17, p17

    :goto_10
    const/high16 v18, 0x20000

    and-int v18, v0, v18

    if-eqz v18, :cond_11

    .line 50
    sget-object v18, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual/range {v18 .. v18}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v18

    goto :goto_11

    :cond_11
    move-object/from16 v18, p18

    :goto_11
    const/high16 v19, 0x40000

    and-int v19, v0, v19

    if-eqz v19, :cond_12

    .line 51
    sget-object v19, Lcom/gameskraft/fraudsdk/BOOL_STATUS;->UNKNOWN:Lcom/gameskraft/fraudsdk/BOOL_STATUS;

    invoke-virtual/range {v19 .. v19}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v19

    goto :goto_12

    :cond_12
    move-object/from16 v19, p19

    :goto_12
    const/high16 v20, 0x80000

    and-int v20, v0, v20

    const/16 v21, 0x0

    if-eqz v20, :cond_13

    const/16 v20, 0x0

    goto :goto_13

    :cond_13
    move/from16 v20, p20

    :goto_13
    const/high16 v22, 0x100000

    and-int v22, v0, v22

    if-eqz v22, :cond_14

    const-wide/16 v22, 0x0

    goto :goto_14

    :cond_14
    move-wide/from16 v22, p21

    :goto_14
    const/high16 v24, 0x200000

    and-int v24, v0, v24

    const/16 v25, 0x0

    if-eqz v24, :cond_15

    move-object/from16 v24, v25

    goto :goto_15

    :cond_15
    move-object/from16 v24, p23

    :goto_15
    const/high16 v26, 0x400000

    and-int v26, v0, v26

    if-eqz v26, :cond_16

    const/16 v26, 0x0

    goto :goto_16

    :cond_16
    move/from16 v26, p24

    :goto_16
    const/high16 v27, 0x800000

    and-int v27, v0, v27

    if-eqz v27, :cond_17

    move-object/from16 v27, v25

    goto :goto_17

    :cond_17
    move-object/from16 v27, p25

    :goto_17
    const/high16 v28, 0x1000000

    and-int v28, v0, v28

    if-eqz v28, :cond_18

    move-object/from16 v28, v25

    goto :goto_18

    :cond_18
    move-object/from16 v28, p26

    :goto_18
    const/high16 v29, 0x2000000

    and-int v29, v0, v29

    if-eqz v29, :cond_19

    move-object/from16 v29, v25

    goto :goto_19

    :cond_19
    move-object/from16 v29, p27

    :goto_19
    const/high16 v30, 0x4000000

    and-int v30, v0, v30

    if-eqz v30, :cond_1a

    move-object/from16 v30, v25

    goto :goto_1a

    :cond_1a
    move-object/from16 v30, p28

    :goto_1a
    const/high16 v31, 0x8000000

    and-int v31, v0, v31

    if-eqz v31, :cond_1b

    move-object/from16 v31, v25

    goto :goto_1b

    :cond_1b
    move-object/from16 v31, p29

    :goto_1b
    const/high16 v32, 0x10000000

    and-int v32, v0, v32

    if-eqz v32, :cond_1c

    .line 52
    sget-object v32, Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;->UNKNOWN:Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;

    invoke-virtual/range {v32 .. v32}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v32

    goto :goto_1c

    :cond_1c
    move-object/from16 v32, p30

    :goto_1c
    const/high16 v33, 0x20000000

    and-int v33, v0, v33

    if-eqz v33, :cond_1d

    goto :goto_1d

    :cond_1d
    move/from16 v21, p31

    :goto_1d
    const/high16 v33, 0x40000000    # 2.0f

    and-int v33, v0, v33

    if-eqz v33, :cond_1e

    goto :goto_1e

    :cond_1e
    move-object/from16 v25, p32

    :goto_1e
    const/high16 v33, -0x80000000

    and-int v0, v0, v33

    if-eqz v0, :cond_1f

    const/4 v0, 0x2

    goto :goto_1f

    :cond_1f
    move/from16 v0, p33

    :goto_1f
    move-object/from16 p1, p0

    move-object/from16 p2, v1

    move-object/from16 p3, v2

    move-object/from16 p4, v3

    move-object/from16 p5, v4

    move-object/from16 p6, v5

    move-object/from16 p7, v6

    move-object/from16 p8, v7

    move-object/from16 p9, v8

    move-object/from16 p10, v9

    move-object/from16 p11, v10

    move-object/from16 p12, v11

    move-object/from16 p13, v12

    move-object/from16 p14, v13

    move-object/from16 p15, v14

    move-object/from16 p16, v15

    move-object/from16 p17, v16

    move-object/from16 p18, v17

    move-object/from16 p19, v18

    move-object/from16 p20, v19

    move/from16 p21, v20

    move-wide/from16 p22, v22

    move-object/from16 p24, v24

    move/from16 p25, v26

    move-object/from16 p26, v27

    move-object/from16 p27, v28

    move-object/from16 p28, v29

    move-object/from16 p29, v30

    move-object/from16 p30, v31

    move-object/from16 p31, v32

    move/from16 p32, v21

    move-object/from16 p33, v25

    move/from16 p34, v0

    .line 53
    invoke-direct/range {p1 .. p34}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;-><init>(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V

    return-void
.end method

.method public static synthetic copy$default(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;IILjava/lang/Object;)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;
    .locals 17

    move-object/from16 v0, p0

    move/from16 v1, p34

    and-int/lit8 v2, v1, 0x1

    if-eqz v2, :cond_0

    iget-object v2, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_0

    :cond_0
    move-object/from16 v2, p1

    :goto_0
    and-int/lit8 v3, v1, 0x2

    if-eqz v3, :cond_1

    iget-object v3, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_1

    :cond_1
    move-object/from16 v3, p2

    :goto_1
    and-int/lit8 v4, v1, 0x4

    if-eqz v4, :cond_2

    iget-object v4, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_2

    :cond_2
    move-object/from16 v4, p3

    :goto_2
    and-int/lit8 v5, v1, 0x8

    if-eqz v5, :cond_3

    iget-object v5, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_3

    :cond_3
    move-object/from16 v5, p4

    :goto_3
    and-int/lit8 v6, v1, 0x10

    if-eqz v6, :cond_4

    iget-object v6, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_4

    :cond_4
    move-object/from16 v6, p5

    :goto_4
    and-int/lit8 v7, v1, 0x20

    if-eqz v7, :cond_5

    iget-object v7, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_5

    :cond_5
    move-object/from16 v7, p6

    :goto_5
    and-int/lit8 v8, v1, 0x40

    if-eqz v8, :cond_6

    iget-object v8, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    goto :goto_6

    :cond_6
    move-object/from16 v8, p7

    :goto_6
    and-int/lit16 v9, v1, 0x80

    if-eqz v9, :cond_7

    iget-object v9, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_7

    :cond_7
    move-object/from16 v9, p8

    :goto_7
    and-int/lit16 v10, v1, 0x100

    if-eqz v10, :cond_8

    iget-object v10, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_8

    :cond_8
    move-object/from16 v10, p9

    :goto_8
    and-int/lit16 v11, v1, 0x200

    if-eqz v11, :cond_9

    iget-object v11, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    goto :goto_9

    :cond_9
    move-object/from16 v11, p10

    :goto_9
    and-int/lit16 v12, v1, 0x400

    if-eqz v12, :cond_a

    iget-object v12, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    goto :goto_a

    :cond_a
    move-object/from16 v12, p11

    :goto_a
    and-int/lit16 v13, v1, 0x800

    if-eqz v13, :cond_b

    iget-object v13, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    goto :goto_b

    :cond_b
    move-object/from16 v13, p12

    :goto_b
    and-int/lit16 v14, v1, 0x1000

    if-eqz v14, :cond_c

    iget-object v14, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    goto :goto_c

    :cond_c
    move-object/from16 v14, p13

    :goto_c
    and-int/lit16 v15, v1, 0x2000

    if-eqz v15, :cond_d

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    goto :goto_d

    :cond_d
    move-object/from16 v15, p14

    :goto_d
    move-object/from16 p14, v15

    and-int/lit16 v15, v1, 0x4000

    if-eqz v15, :cond_e

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    goto :goto_e

    :cond_e
    move-object/from16 v15, p15

    :goto_e
    const v16, 0x8000

    and-int v16, v1, v16

    move-object/from16 p15, v15

    if-eqz v16, :cond_f

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    goto :goto_f

    :cond_f
    move-object/from16 v15, p16

    :goto_f
    const/high16 v16, 0x10000

    and-int v16, v1, v16

    move-object/from16 p16, v15

    if-eqz v16, :cond_10

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    goto :goto_10

    :cond_10
    move-object/from16 v15, p17

    :goto_10
    const/high16 v16, 0x20000

    and-int v16, v1, v16

    move-object/from16 p17, v15

    if-eqz v16, :cond_11

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    goto :goto_11

    :cond_11
    move-object/from16 v15, p18

    :goto_11
    const/high16 v16, 0x40000

    and-int v16, v1, v16

    move-object/from16 p18, v15

    if-eqz v16, :cond_12

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    goto :goto_12

    :cond_12
    move-object/from16 v15, p19

    :goto_12
    const/high16 v16, 0x80000

    and-int v16, v1, v16

    move-object/from16 p19, v15

    if-eqz v16, :cond_13

    iget v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    goto :goto_13

    :cond_13
    move/from16 v15, p20

    :goto_13
    const/high16 v16, 0x100000

    and-int v16, v1, v16

    move-object/from16 p13, v14

    move/from16 p20, v15

    if-eqz v16, :cond_14

    iget-wide v14, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    goto :goto_14

    :cond_14
    move-wide/from16 v14, p21

    :goto_14
    const/high16 v16, 0x200000

    and-int v16, v1, v16

    move-wide/from16 p21, v14

    if-eqz v16, :cond_15

    iget-object v14, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    goto :goto_15

    :cond_15
    move-object/from16 v14, p23

    :goto_15
    const/high16 v15, 0x400000

    and-int/2addr v15, v1

    if-eqz v15, :cond_16

    iget-boolean v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    goto :goto_16

    :cond_16
    move/from16 v15, p24

    :goto_16
    const/high16 v16, 0x800000

    and-int v16, v1, v16

    move/from16 p24, v15

    if-eqz v16, :cond_17

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    goto :goto_17

    :cond_17
    move-object/from16 v15, p25

    :goto_17
    const/high16 v16, 0x1000000

    and-int v16, v1, v16

    move-object/from16 p25, v15

    if-eqz v16, :cond_18

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    goto :goto_18

    :cond_18
    move-object/from16 v15, p26

    :goto_18
    const/high16 v16, 0x2000000

    and-int v16, v1, v16

    move-object/from16 p26, v15

    if-eqz v16, :cond_19

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    goto :goto_19

    :cond_19
    move-object/from16 v15, p27

    :goto_19
    const/high16 v16, 0x4000000

    and-int v16, v1, v16

    move-object/from16 p27, v15

    if-eqz v16, :cond_1a

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    goto :goto_1a

    :cond_1a
    move-object/from16 v15, p28

    :goto_1a
    const/high16 v16, 0x8000000

    and-int v16, v1, v16

    move-object/from16 p28, v15

    if-eqz v16, :cond_1b

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    goto :goto_1b

    :cond_1b
    move-object/from16 v15, p29

    :goto_1b
    const/high16 v16, 0x10000000

    and-int v16, v1, v16

    move-object/from16 p29, v15

    if-eqz v16, :cond_1c

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    goto :goto_1c

    :cond_1c
    move-object/from16 v15, p30

    :goto_1c
    const/high16 v16, 0x20000000

    and-int v16, v1, v16

    move-object/from16 p30, v15

    if-eqz v16, :cond_1d

    iget-boolean v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    goto :goto_1d

    :cond_1d
    move/from16 v15, p31

    :goto_1d
    const/high16 v16, 0x40000000    # 2.0f

    and-int v16, v1, v16

    move/from16 p31, v15

    if-eqz v16, :cond_1e

    iget-object v15, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    goto :goto_1e

    :cond_1e
    move-object/from16 v15, p32

    :goto_1e
    const/high16 v16, -0x80000000

    and-int v1, v1, v16

    if-eqz v1, :cond_1f

    iget v1, v0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    goto :goto_1f

    :cond_1f
    move/from16 v1, p33

    :goto_1f
    move-object/from16 p1, v2

    move-object/from16 p2, v3

    move-object/from16 p3, v4

    move-object/from16 p4, v5

    move-object/from16 p5, v6

    move-object/from16 p6, v7

    move-object/from16 p7, v8

    move-object/from16 p8, v9

    move-object/from16 p9, v10

    move-object/from16 p10, v11

    move-object/from16 p11, v12

    move-object/from16 p12, v13

    move-object/from16 p23, v14

    move-object/from16 p32, v15

    move/from16 p33, v1

    invoke-virtual/range {p0 .. p33}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->copy(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v0

    return-object v0
.end method


# virtual methods
.method public final component1()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final component10()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    return-object v0
.end method

.method public final component11()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    return-object v0
.end method

.method public final component12()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    return-object v0
.end method

.method public final component13()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    return-object v0
.end method

.method public final component14()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    return-object v0
.end method

.method public final component15()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final component16()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    return-object v0
.end method

.method public final component17()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    return-object v0
.end method

.method public final component18()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    return-object v0
.end method

.method public final component19()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    return-object v0
.end method

.method public final component2()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/BOOL_STATUS;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final component20()I
    .locals 1

    iget v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    return v0
.end method

.method public final component21()J
    .locals 2

    iget-wide v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    return-wide v0
.end method

.method public final component22()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    return-object v0
.end method

.method public final component23()Z
    .locals 1

    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    return v0
.end method

.method public final component24()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    return-object v0
.end method

.method public final component25()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    return-object v0
.end method

.method public final component26()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    return-object v0
.end method

.method public final component27()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    return-object v0
.end method

.method public final component28()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    return-object v0
.end method

.method public final component29()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    return-object v0
.end method

.method public final component3()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final component30()Z
    .locals 1

    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    return v0
.end method

.method public final component31()Ljava/lang/String;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    return-object v0
.end method

.method public final component32()I
    .locals 1

    iget v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    return v0
.end method

.method public final component4()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final component5()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final component6()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final component7()Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;
    .locals 1

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    return-object v0
.end method

.method public final component8()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final component9()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;",
            ">;"
        }
    .end annotation

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final copy(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;
    .locals 36
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/BOOL_STATUS;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;",
            ">;",
            "Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;",
            ">;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "IJ",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            "Z",
            "Ljava/lang/String;",
            "I)",
            "Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;"
        }
    .end annotation

    move-object/from16 v1, p1

    move-object/from16 v2, p2

    move-object/from16 v3, p3

    move-object/from16 v4, p4

    move-object/from16 v5, p5

    move-object/from16 v6, p6

    move-object/from16 v7, p7

    move-object/from16 v8, p8

    move-object/from16 v9, p9

    move-object/from16 v10, p10

    move-object/from16 v11, p11

    move-object/from16 v12, p12

    move-object/from16 v13, p13

    move-object/from16 v14, p14

    move-object/from16 v15, p15

    move-object/from16 v16, p16

    move-object/from16 v17, p17

    move-object/from16 v18, p18

    move-object/from16 v19, p19

    move/from16 v20, p20

    move-wide/from16 v21, p21

    move-object/from16 v23, p23

    move/from16 v24, p24

    move-object/from16 v25, p25

    move-object/from16 v26, p26

    move-object/from16 v27, p27

    move-object/from16 v28, p28

    move-object/from16 v29, p29

    move-object/from16 v30, p30

    move/from16 v31, p31

    move-object/from16 v32, p32

    move/from16 v33, p33

    const-string v0, "emulatorParams"

    move-object/from16 v34, v1

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isRooted"

    move-object/from16 v1, p2

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkHashString"

    move-object/from16 v1, p3

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "userLocation"

    move-object/from16 v1, p4

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "apkSignature"

    move-object/from16 v1, p5

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "networkDetails"

    move-object/from16 v1, p6

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workManagerStatus"

    move-object/from16 v1, p7

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceDetails"

    move-object/from16 v1, p8

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "appCloningDetails"

    move-object/from16 v1, p9

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "brand"

    move-object/from16 v1, p11

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "releaseVersion"

    move-object/from16 v1, p12

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "releaseName"

    move-object/from16 v1, p13

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkVersion"

    move-object/from16 v1, p14

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "deviceFingerprint"

    move-object/from16 v1, p15

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "workerSessionId"

    move-object/from16 v1, p16

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "build_env"

    move-object/from16 v1, p30

    invoke-static {v1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v35, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-object/from16 v0, v35

    move-object/from16 v1, v34

    invoke-direct/range {v0 .. v33}, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;-><init>(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IJLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;I)V

    return-object v35
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 7

    const/4 v0, 0x1

    if-ne p0, p1, :cond_0

    return v0

    :cond_0
    instance-of v1, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    const/4 v2, 0x0

    if-nez v1, :cond_1

    return v2

    :cond_1
    check-cast p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_2

    return v2

    :cond_2
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    return v2

    :cond_3
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_4

    return v2

    :cond_4
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_5

    return v2

    :cond_5
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_6

    return v2

    :cond_6
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_7

    return v2

    :cond_7
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    if-eq v1, v3, :cond_8

    return v2

    :cond_8
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_9

    return v2

    :cond_9
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_a

    return v2

    :cond_a
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_b

    return v2

    :cond_b
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_c

    return v2

    :cond_c
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_d

    return v2

    :cond_d
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_e

    return v2

    :cond_e
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_f

    return v2

    :cond_f
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_10

    return v2

    :cond_10
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_11

    return v2

    :cond_11
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_12

    return v2

    :cond_12
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_13

    return v2

    :cond_13
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_14

    return v2

    :cond_14
    iget v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    iget v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    if-eq v1, v3, :cond_15

    return v2

    :cond_15
    iget-wide v3, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    iget-wide v5, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    cmp-long v1, v3, v5

    if-eqz v1, :cond_16

    return v2

    :cond_16
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_17

    return v2

    :cond_17
    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    iget-boolean v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    if-eq v1, v3, :cond_18

    return v2

    :cond_18
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_19

    return v2

    :cond_19
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1a

    return v2

    :cond_1a
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1b

    return v2

    :cond_1b
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1c

    return v2

    :cond_1c
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1d

    return v2

    :cond_1d
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1e

    return v2

    :cond_1e
    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    iget-boolean v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    if-eq v1, v3, :cond_1f

    return v2

    :cond_1f
    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    iget-object v3, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    invoke-static {v1, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_20

    return v2

    :cond_20
    iget v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    iget p1, p1, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    if-eq v1, p1, :cond_21

    return v2

    :cond_21
    return v0
.end method

.method public final getAccessKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getAllDataHash()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    return-object v0
.end method

.method public final getAllPackagesHash()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    return-object v0
.end method

.method public final getApkSignature()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final getApkSignatureWithoutHM()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    return-object v0
.end method

.method public final getAppCloningDetails()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final getAppSessionId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    return-object v0
.end method

.method public final getBrand()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    return-object v0
.end method

.method public final getBuild_env()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    return-object v0
.end method

.method public final getDeviceDetails()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final getDeviceFingerprint()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final getEmulatorParams()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final getHmacKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getInstallationId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    return-object v0
.end method

.method public final getMKey()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    return-object v0
.end method

.method public final getMemDumpDuration()J
    .locals 2

    .line 1
    iget-wide v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    return-wide v0
.end method

.method public final getNetworkDetails()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final getPrint_logs()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    return v0
.end method

.method public final getReleaseName()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    return-object v0
.end method

.method public final getReleaseVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    return-object v0
.end method

.method public final getSdkHashString()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final getSdkHashStringWithoutHM()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    return-object v0
.end method

.method public final getSdkVersion()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    return-object v0
.end method

.method public final getServerApiVerssion()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    return v0
.end method

.method public final getSuccessCounter()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    return v0
.end method

.method public final getUserId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    return-object v0
.end method

.method public final getUserLocation()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final getWorkManagerError()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    return-object v0
.end method

.method public final getWorkManagerStatus()Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    return-object v0
.end method

.method public final getWorkerSessionId()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    return-object v0
.end method

.method public hashCode()I
    .locals 5

    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v0

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-virtual {v1}, Ljava/lang/Enum;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_0
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v1}, Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    if-nez v1, :cond_1

    const/4 v1, 0x0

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_1
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    if-nez v1, :cond_2

    const/4 v1, 0x0

    goto :goto_2

    :cond_2
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_2
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    if-nez v1, :cond_3

    const/4 v1, 0x0

    goto :goto_3

    :cond_3
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_3
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-wide v3, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    invoke-static {v3, v4}, Ld;->a(J)I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    if-nez v1, :cond_4

    const/4 v1, 0x0

    goto :goto_4

    :cond_4
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_4
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    const/4 v3, 0x1

    if-eqz v1, :cond_5

    const/4 v1, 0x1

    :cond_5
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    if-nez v1, :cond_6

    const/4 v1, 0x0

    goto :goto_5

    :cond_6
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_5
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    if-nez v1, :cond_7

    const/4 v1, 0x0

    goto :goto_6

    :cond_7
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_6
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    if-nez v1, :cond_8

    const/4 v1, 0x0

    goto :goto_7

    :cond_8
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_7
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    if-nez v1, :cond_9

    const/4 v1, 0x0

    goto :goto_8

    :cond_9
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_8
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    if-nez v1, :cond_a

    const/4 v1, 0x0

    goto :goto_9

    :cond_a
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    :goto_9
    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v1

    add-int/2addr v0, v1

    mul-int/lit8 v0, v0, 0x1f

    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    if-eqz v1, :cond_b

    goto :goto_a

    :cond_b
    move v3, v1

    :goto_a
    add-int/2addr v0, v3

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    if-nez v1, :cond_c

    goto :goto_b

    :cond_c
    invoke-virtual {v1}, Ljava/lang/String;->hashCode()I

    move-result v2

    :goto_b
    add-int/2addr v0, v2

    mul-int/lit8 v0, v0, 0x1f

    iget v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    add-int/2addr v0, v1

    return v0
.end method

.method public final isAnyNewAppInstalled()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    return v0
.end method

.method public final isRooted()Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/BOOL_STATUS;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-object v0
.end method

.method public final setAccessKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    return-void
.end method

.method public final setAllDataHash(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    return-void
.end method

.method public final setAllPackagesHash(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    return-void
.end method

.method public final setAnyNewAppInstalled(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    return-void
.end method

.method public final setApkSignature(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setApkSignatureWithoutHM(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    return-void
.end method

.method public final setAppCloningDetails(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/APP_CLONING_DETAILS_TYPE;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setAppSessionId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    return-void
.end method

.method public final setBrand(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    return-void
.end method

.method public final setBuild_env(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    return-void
.end method

.method public final setDeviceDetails(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setDeviceFingerprint(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/DEVICE_FINGERPRINT_TYPE;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setEmulatorParams(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setHmacKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    return-void
.end method

.method public final setInstallationId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    return-void
.end method

.method public final setMKey(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    return-void
.end method

.method public final setMemDumpDuration(J)V
    .locals 0

    .line 1
    iput-wide p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    return-void
.end method

.method public final setNetworkDetails(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/NETWORK_DETAILS_TYPE;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setPrint_logs(Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    return-void
.end method

.method public final setReleaseName(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    return-void
.end method

.method public final setReleaseVersion(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    return-void
.end method

.method public final setRooted(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/BOOL_STATUS;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setSdkHashString(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setSdkHashStringWithoutHM(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    return-void
.end method

.method public final setSdkVersion(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    return-void
.end method

.method public final setServerApiVerssion(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    return-void
.end method

.method public final setSuccessCounter(I)V
    .locals 0

    .line 1
    iput p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    return-void
.end method

.method public final setUserId(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    return-void
.end method

.method public final setUserLocation(Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE<",
            "Lcom/gameskraft/fraudsdk/USER_LOCATION_TYPE;",
            ">;)V"
        }
    .end annotation

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    return-void
.end method

.method public final setWorkManagerError(Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    return-void
.end method

.method public final setWorkManagerStatus(Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    return-void
.end method

.method public final setWorkerSessionId(Ljava/lang/String;)V
    .locals 1

    const-string v0, "<set-?>"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "FD_DATA_TYPE(emulatorParams="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->emulatorParams:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isRooted="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isRooted:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", sdkHashString="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashString:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", userLocation="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userLocation:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", apkSignature="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignature:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", networkDetails="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->networkDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", workManagerStatus="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerStatus:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", deviceDetails="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", appCloningDetails="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appCloningDetails:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", userId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->userId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", brand="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->brand:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", releaseVersion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseVersion:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", releaseName="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->releaseName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", sdkVersion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkVersion:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", deviceFingerprint="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->deviceFingerprint:Lcom/gameskraft/fraudsdk/FD_DATA_DETAIL_TYPE;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", workerSessionId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workerSessionId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", hmacKey="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->hmacKey:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", accessKey="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->accessKey:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", workManagerError="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->workManagerError:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", successCounter="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->successCounter:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const-string v1, ", memDumpDuration="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-wide v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->memDumpDuration:J

    invoke-virtual {v0, v1, v2}, Ljava/lang/StringBuilder;->append(J)Ljava/lang/StringBuilder;

    const-string v1, ", allPackagesHash="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allPackagesHash:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", isAnyNewAppInstalled="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->isAnyNewAppInstalled:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", allDataHash="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->allDataHash:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", apkSignatureWithoutHM="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->apkSignatureWithoutHM:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", sdkHashStringWithoutHM="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->sdkHashStringWithoutHM:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", installationId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->installationId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", appSessionId="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->appSessionId:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", build_env="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->build_env:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v1, ", print_logs="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->print_logs:Z

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string v1, ", mKey="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->mKey:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, ", serverApiVerssion="

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;->serverApiVerssion:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    const/16 v1, 0x29

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

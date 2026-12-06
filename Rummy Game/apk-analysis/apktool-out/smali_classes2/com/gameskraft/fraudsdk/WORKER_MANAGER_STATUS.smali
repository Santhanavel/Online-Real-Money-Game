.class public final enum Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;
.super Ljava/lang/Enum;
.source "FraudDetectionBootup.kt"


# annotations
.annotation build Landroidx/annotation/Keep;
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

.field public static final enum CALLED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

.field public static final enum FAILED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

.field public static final enum NOT_STARTED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

.field public static final enum PAUSED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

.field public static final enum RUNNING:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

.field public static final enum SUCCESS:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;


# direct methods
.method private static final synthetic $values()[Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;
    .locals 3

    const/4 v0, 0x6

    new-array v0, v0, [Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    sget-object v1, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->NOT_STARTED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->CALLED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->RUNNING:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->PAUSED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->SUCCESS:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const-string v1, "NOT_STARTED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->NOT_STARTED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    new-instance v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const-string v1, "CALLED"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->CALLED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    new-instance v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const-string v1, "RUNNING"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->RUNNING:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    new-instance v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const-string v1, "PAUSED"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->PAUSED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    new-instance v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const-string v1, "SUCCESS"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->SUCCESS:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    new-instance v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    const-string v1, "FAILED"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->FAILED:Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-static {}, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->$values()[Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    move-result-object v0

    sput-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->$VALUES:[Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;
    .locals 1

    const-class v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    return-object p0
.end method

.method public static values()[Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;
    .locals 1

    sget-object v0, Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;->$VALUES:[Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/gameskraft/fraudsdk/WORKER_MANAGER_STATUS;

    return-object v0
.end method

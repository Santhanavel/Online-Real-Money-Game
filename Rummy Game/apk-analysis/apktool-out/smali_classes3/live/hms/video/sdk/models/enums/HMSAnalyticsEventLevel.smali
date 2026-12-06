.class public final enum Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;
.super Ljava/lang/Enum;
.source "HMSAnalyticsEventLevel.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

.field public static final enum ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

.field public static final enum INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

.field public static final enum OFF:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

.field public static final enum VERBOSE:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;


# direct methods
.method private static final synthetic $values()[Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;
    .locals 3

    const/4 v0, 0x4

    new-array v0, v0, [Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->OFF:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->VERBOSE:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const-string v1, "OFF"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->OFF:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 2
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const-string v1, "ERROR"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->ERROR:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 3
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const-string v1, "INFO"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->INFO:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    .line 4
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    const-string v1, "VERBOSE"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->VERBOSE:Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    invoke-static {}, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->$values()[Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    move-result-object v0

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->$VALUES:[Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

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

.method public static valueOf(Ljava/lang/String;)Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;
    .locals 1

    const-class v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    return-object p0
.end method

.method public static values()[Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;
    .locals 1

    sget-object v0, Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;->$VALUES:[Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llive/hms/video/sdk/models/enums/HMSAnalyticsEventLevel;

    return-object v0
.end method

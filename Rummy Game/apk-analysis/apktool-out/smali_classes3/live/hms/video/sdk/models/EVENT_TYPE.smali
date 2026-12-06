.class public final enum Llive/hms/video/sdk/models/EVENT_TYPE;
.super Ljava/lang/Enum;
.source "PerformanceMeasurement.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Llive/hms/video/sdk/models/EVENT_TYPE;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Llive/hms/video/sdk/models/EVENT_TYPE;

.field public static final enum INIT_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

.field public static final enum JOIN_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

.field public static final enum LOCAL_AUDIO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

.field public static final enum LOCAL_VIDEO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

.field public static final enum POLICY_CHANGE:Llive/hms/video/sdk/models/EVENT_TYPE;

.field public static final enum PREVIEW_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

.field public static final enum WEB_SOCKET_CONNECT_TIME:Llive/hms/video/sdk/models/EVENT_TYPE;


# instance fields
.field private final value:Ljava/lang/String;


# direct methods
.method private static final synthetic $values()[Llive/hms/video/sdk/models/EVENT_TYPE;
    .locals 3

    const/4 v0, 0x7

    new-array v0, v0, [Llive/hms/video/sdk/models/EVENT_TYPE;

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->PREVIEW_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_AUDIO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_VIDEO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->INIT_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->POLICY_CHANGE:Llive/hms/video/sdk/models/EVENT_TYPE;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->WEB_SOCKET_CONNECT_TIME:Llive/hms/video/sdk/models/EVENT_TYPE;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/EVENT_TYPE;->JOIN_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 4

    .line 1
    new-instance v0, Llive/hms/video/sdk/models/EVENT_TYPE;

    const-string v1, "PREVIEW_CALL"

    const/4 v2, 0x0

    const-string v3, "preview"

    invoke-direct {v0, v1, v2, v3}, Llive/hms/video/sdk/models/EVENT_TYPE;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->PREVIEW_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    .line 2
    new-instance v0, Llive/hms/video/sdk/models/EVENT_TYPE;

    const-string v1, "LOCAL_AUDIO_TRACK"

    const/4 v2, 0x1

    const-string v3, "local_audio_track_time"

    invoke-direct {v0, v1, v2, v3}, Llive/hms/video/sdk/models/EVENT_TYPE;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_AUDIO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    .line 3
    new-instance v0, Llive/hms/video/sdk/models/EVENT_TYPE;

    const-string v1, "LOCAL_VIDEO_TRACK"

    const/4 v2, 0x2

    const-string v3, "local_video_track_time"

    invoke-direct {v0, v1, v2, v3}, Llive/hms/video/sdk/models/EVENT_TYPE;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->LOCAL_VIDEO_TRACK:Llive/hms/video/sdk/models/EVENT_TYPE;

    .line 4
    new-instance v0, Llive/hms/video/sdk/models/EVENT_TYPE;

    const-string v1, "INIT_CALL"

    const/4 v2, 0x3

    const-string v3, "init_response_time"

    invoke-direct {v0, v1, v2, v3}, Llive/hms/video/sdk/models/EVENT_TYPE;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->INIT_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    .line 5
    new-instance v0, Llive/hms/video/sdk/models/EVENT_TYPE;

    const-string v1, "POLICY_CHANGE"

    const/4 v2, 0x4

    const-string v3, "on-policy-change_time"

    invoke-direct {v0, v1, v2, v3}, Llive/hms/video/sdk/models/EVENT_TYPE;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->POLICY_CHANGE:Llive/hms/video/sdk/models/EVENT_TYPE;

    .line 6
    new-instance v0, Llive/hms/video/sdk/models/EVENT_TYPE;

    const-string v1, "WEB_SOCKET_CONNECT_TIME"

    const/4 v2, 0x5

    const-string v3, "ws_connect_time"

    invoke-direct {v0, v1, v2, v3}, Llive/hms/video/sdk/models/EVENT_TYPE;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->WEB_SOCKET_CONNECT_TIME:Llive/hms/video/sdk/models/EVENT_TYPE;

    .line 7
    new-instance v0, Llive/hms/video/sdk/models/EVENT_TYPE;

    const-string v1, "JOIN_CALL"

    const/4 v2, 0x6

    const-string v3, "join"

    invoke-direct {v0, v1, v2, v3}, Llive/hms/video/sdk/models/EVENT_TYPE;-><init>(Ljava/lang/String;ILjava/lang/String;)V

    sput-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->JOIN_CALL:Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-static {}, Llive/hms/video/sdk/models/EVENT_TYPE;->$values()[Llive/hms/video/sdk/models/EVENT_TYPE;

    move-result-object v0

    sput-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->$VALUES:[Llive/hms/video/sdk/models/EVENT_TYPE;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/String;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            ")V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, Llive/hms/video/sdk/models/EVENT_TYPE;->value:Ljava/lang/String;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Llive/hms/video/sdk/models/EVENT_TYPE;
    .locals 1

    const-class v0, Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llive/hms/video/sdk/models/EVENT_TYPE;

    return-object p0
.end method

.method public static values()[Llive/hms/video/sdk/models/EVENT_TYPE;
    .locals 1

    sget-object v0, Llive/hms/video/sdk/models/EVENT_TYPE;->$VALUES:[Llive/hms/video/sdk/models/EVENT_TYPE;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llive/hms/video/sdk/models/EVENT_TYPE;

    return-object v0
.end method


# virtual methods
.method public final getValue()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Llive/hms/video/sdk/models/EVENT_TYPE;->value:Ljava/lang/String;

    return-object v0
.end method

.class public final enum Llive/hms/video/signal/HMSSignalMethod;
.super Ljava/lang/Enum;
.source "HMSSignalMethod.kt"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Llive/hms/video/signal/HMSSignalMethod$a;,
        Llive/hms/video/signal/HMSSignalMethod$b;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Llive/hms/video/signal/HMSSignalMethod;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Llive/hms/video/signal/HMSSignalMethod;

.field public static final enum ANALYTICS:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "analytics"
    .end annotation
.end field

.field public static final enum ANSWER:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "answer"
    .end annotation
.end field

.field public static final enum BROADCAST:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "broadcast"
    .end annotation
.end field

.field public static final enum CHANGE_TRACK_MUTE_STATE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "change-track-mute-state-request"
    .end annotation
.end field

.field public static final Companion:Llive/hms/video/signal/HMSSignalMethod$a;

.field public static final enum END_ROOM:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "end-room"
    .end annotation
.end field

.field public static final enum HLS_START:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hls-start"
    .end annotation
.end field

.field public static final enum HLS_STOP:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "hls-stop"
    .end annotation
.end field

.field public static final enum JOIN:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "join"
    .end annotation
.end field

.field public static final enum LEAVE:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "leave"
    .end annotation
.end field

.field public static final enum OFFER:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "offer"
    .end annotation
.end field

.field public static final enum PEER_LEAVE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "on-peer-leave-request"
    .end annotation
.end field

.field public static final enum PEER_UPDATE:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "peer-update"
    .end annotation
.end field

.field public static final enum ROLE_CHANGE:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "role-change"
    .end annotation
.end field

.field public static final enum ROLE_CHANGE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "role-change-request"
    .end annotation
.end field

.field public static final enum RTMP_START:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "rtmp-start"
    .end annotation
.end field

.field public static final enum RTMP_STOP:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "rtmp-stop"
    .end annotation
.end field

.field public static final enum SDK_NOTIFICATION:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "sdk-notification"
    .end annotation
.end field

.field public static final enum SERVER_ERROR:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "on-error"
    .end annotation
.end field

.field public static final enum TRACK_UPDATE:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "track-update"
    .end annotation
.end field

.field public static final enum TRACK_UPDATE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "track-update-request"
    .end annotation
.end field

.field public static final enum TRICKLE:Llive/hms/video/signal/HMSSignalMethod;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "trickle"
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Llive/hms/video/signal/HMSSignalMethod;
    .locals 3

    const/16 v0, 0x15

    new-array v0, v0, [Llive/hms/video/signal/HMSSignalMethod;

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->JOIN:Llive/hms/video/signal/HMSSignalMethod;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->OFFER:Llive/hms/video/signal/HMSSignalMethod;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->ANSWER:Llive/hms/video/signal/HMSSignalMethod;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->TRICKLE:Llive/hms/video/signal/HMSSignalMethod;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->TRACK_UPDATE:Llive/hms/video/signal/HMSSignalMethod;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->ANALYTICS:Llive/hms/video/signal/HMSSignalMethod;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->SERVER_ERROR:Llive/hms/video/signal/HMSSignalMethod;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->SDK_NOTIFICATION:Llive/hms/video/signal/HMSSignalMethod;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->LEAVE:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->ROLE_CHANGE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0x9

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->ROLE_CHANGE:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0xa

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->PEER_LEAVE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0xb

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->END_ROOM:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0xc

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->BROADCAST:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0xd

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->TRACK_UPDATE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0xe

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->CHANGE_TRACK_MUTE_STATE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0xf

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->RTMP_START:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0x10

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->RTMP_STOP:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0x11

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->HLS_START:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0x12

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->HLS_STOP:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0x13

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/signal/HMSSignalMethod;->PEER_UPDATE:Llive/hms/video/signal/HMSSignalMethod;

    const/16 v2, 0x14

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "JOIN"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->JOIN:Llive/hms/video/signal/HMSSignalMethod;

    .line 2
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "OFFER"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->OFFER:Llive/hms/video/signal/HMSSignalMethod;

    .line 3
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "ANSWER"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->ANSWER:Llive/hms/video/signal/HMSSignalMethod;

    .line 4
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "TRICKLE"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->TRICKLE:Llive/hms/video/signal/HMSSignalMethod;

    .line 5
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "TRACK_UPDATE"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->TRACK_UPDATE:Llive/hms/video/signal/HMSSignalMethod;

    .line 6
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "ANALYTICS"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->ANALYTICS:Llive/hms/video/signal/HMSSignalMethod;

    .line 7
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "SERVER_ERROR"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->SERVER_ERROR:Llive/hms/video/signal/HMSSignalMethod;

    .line 8
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "SDK_NOTIFICATION"

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->SDK_NOTIFICATION:Llive/hms/video/signal/HMSSignalMethod;

    .line 9
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "LEAVE"

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->LEAVE:Llive/hms/video/signal/HMSSignalMethod;

    .line 10
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "ROLE_CHANGE_REQUEST"

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->ROLE_CHANGE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    .line 11
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "ROLE_CHANGE"

    const/16 v2, 0xa

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->ROLE_CHANGE:Llive/hms/video/signal/HMSSignalMethod;

    .line 12
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "PEER_LEAVE_REQUEST"

    const/16 v2, 0xb

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->PEER_LEAVE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    .line 13
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "END_ROOM"

    const/16 v2, 0xc

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->END_ROOM:Llive/hms/video/signal/HMSSignalMethod;

    .line 14
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "BROADCAST"

    const/16 v2, 0xd

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->BROADCAST:Llive/hms/video/signal/HMSSignalMethod;

    .line 15
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "TRACK_UPDATE_REQUEST"

    const/16 v2, 0xe

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->TRACK_UPDATE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    .line 16
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "CHANGE_TRACK_MUTE_STATE_REQUEST"

    const/16 v2, 0xf

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->CHANGE_TRACK_MUTE_STATE_REQUEST:Llive/hms/video/signal/HMSSignalMethod;

    .line 17
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "RTMP_START"

    const/16 v2, 0x10

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->RTMP_START:Llive/hms/video/signal/HMSSignalMethod;

    .line 18
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "RTMP_STOP"

    const/16 v2, 0x11

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->RTMP_STOP:Llive/hms/video/signal/HMSSignalMethod;

    .line 19
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "HLS_START"

    const/16 v2, 0x12

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->HLS_START:Llive/hms/video/signal/HMSSignalMethod;

    .line 20
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "HLS_STOP"

    const/16 v2, 0x13

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->HLS_STOP:Llive/hms/video/signal/HMSSignalMethod;

    .line 21
    new-instance v0, Llive/hms/video/signal/HMSSignalMethod;

    const-string v1, "PEER_UPDATE"

    const/16 v2, 0x14

    invoke-direct {v0, v1, v2}, Llive/hms/video/signal/HMSSignalMethod;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->PEER_UPDATE:Llive/hms/video/signal/HMSSignalMethod;

    invoke-static {}, Llive/hms/video/signal/HMSSignalMethod;->$values()[Llive/hms/video/signal/HMSSignalMethod;

    move-result-object v0

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->$VALUES:[Llive/hms/video/signal/HMSSignalMethod;

    new-instance v0, Llive/hms/video/signal/HMSSignalMethod$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Llive/hms/video/signal/HMSSignalMethod$a;-><init>(Lkotlin/u/d/g;)V

    sput-object v0, Llive/hms/video/signal/HMSSignalMethod;->Companion:Llive/hms/video/signal/HMSSignalMethod$a;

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

.method public static valueOf(Ljava/lang/String;)Llive/hms/video/signal/HMSSignalMethod;
    .locals 1

    const-class v0, Llive/hms/video/signal/HMSSignalMethod;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llive/hms/video/signal/HMSSignalMethod;

    return-object p0
.end method

.method public static values()[Llive/hms/video/signal/HMSSignalMethod;
    .locals 1

    sget-object v0, Llive/hms/video/signal/HMSSignalMethod;->$VALUES:[Llive/hms/video/signal/HMSSignalMethod;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llive/hms/video/signal/HMSSignalMethod;

    return-object v0
.end method


# virtual methods
.method public final toErrorAction()Llive/hms/video/error/ErrorFactory$Action;
    .locals 2

    .line 1
    sget-object v0, Llive/hms/video/signal/HMSSignalMethod$b;->a:[I

    invoke-virtual {p0}, Ljava/lang/Enum;->ordinal()I

    move-result v1

    aget v0, v0, v1

    packed-switch v0, :pswitch_data_0

    .line 2
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 3
    :pswitch_0
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 4
    :pswitch_1
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 5
    :pswitch_2
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 6
    :pswitch_3
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 7
    :pswitch_4
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->TRACK:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 8
    :pswitch_5
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->NONE:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 9
    :pswitch_6
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->SUBSCRIBE:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 10
    :pswitch_7
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->PUBLISH:Llive/hms/video/error/ErrorFactory$Action;

    goto :goto_0

    .line 11
    :pswitch_8
    sget-object v0, Llive/hms/video/error/ErrorFactory$Action;->JOIN:Llive/hms/video/error/ErrorFactory$Action;

    :goto_0
    return-object v0

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_8
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public toString()Ljava/lang/String;
    .locals 9

    .line 1
    invoke-virtual {p0}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v0

    .line 2
    sget-object v1, Ljava/util/Locale;->ROOT:Ljava/util/Locale;

    const-string v2, "ROOT"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0, v1}, Ljava/lang/String;->toLowerCase(Ljava/util/Locale;)Ljava/lang/String;

    move-result-object v3

    const-string v0, "this as java.lang.String).toLowerCase(locale)"

    invoke-static {v3, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v4, "_"

    const-string v5, "-"

    const/4 v6, 0x0

    const/4 v7, 0x4

    const/4 v8, 0x0

    .line 3
    invoke-static/range {v3 .. v8}, Lkotlin/text/g;->x(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

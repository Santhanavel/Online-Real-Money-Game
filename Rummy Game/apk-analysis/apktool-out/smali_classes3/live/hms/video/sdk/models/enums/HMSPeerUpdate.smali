.class public final enum Llive/hms/video/sdk/models/enums/HMSPeerUpdate;
.super Ljava/lang/Enum;
.source "HMSPeerUpdate.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Llive/hms/video/sdk/models/enums/HMSPeerUpdate;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum AUDIO_TOGGLED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum BECAME_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum METADATA_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum NAME_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum NETWORK_QUALITY_UPDATED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum NO_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum PEER_JOINED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum PEER_LEFT:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum RESIGNED_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum ROLE_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum STARTED_SPEAKING:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum STOPPED_SPEAKING:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

.field public static final enum VIDEO_TOGGLED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;


# direct methods
.method private static final synthetic $values()[Llive/hms/video/sdk/models/enums/HMSPeerUpdate;
    .locals 3

    const/16 v0, 0xd

    new-array v0, v0, [Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->PEER_JOINED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->PEER_LEFT:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->AUDIO_TOGGLED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->VIDEO_TOGGLED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->BECAME_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/4 v2, 0x4

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NO_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/4 v2, 0x5

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->RESIGNED_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/4 v2, 0x6

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->STARTED_SPEAKING:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/4 v2, 0x7

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->STOPPED_SPEAKING:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/16 v2, 0x8

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->ROLE_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/16 v2, 0x9

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NAME_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/16 v2, 0xa

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->METADATA_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/16 v2, 0xb

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NETWORK_QUALITY_UPDATED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const/16 v2, 0xc

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "PEER_JOINED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->PEER_JOINED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 2
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "PEER_LEFT"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->PEER_LEFT:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 3
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "AUDIO_TOGGLED"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->AUDIO_TOGGLED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 4
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "VIDEO_TOGGLED"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->VIDEO_TOGGLED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 5
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "BECAME_DOMINANT_SPEAKER"

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->BECAME_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 6
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "NO_DOMINANT_SPEAKER"

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NO_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 7
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "RESIGNED_DOMINANT_SPEAKER"

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->RESIGNED_DOMINANT_SPEAKER:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 8
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "STARTED_SPEAKING"

    const/4 v2, 0x7

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->STARTED_SPEAKING:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 9
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "STOPPED_SPEAKING"

    const/16 v2, 0x8

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->STOPPED_SPEAKING:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 10
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "ROLE_CHANGED"

    const/16 v2, 0x9

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->ROLE_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 11
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "NAME_CHANGED"

    const/16 v2, 0xa

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NAME_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 12
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "METADATA_CHANGED"

    const/16 v2, 0xb

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->METADATA_CHANGED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    .line 13
    new-instance v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    const-string v1, "NETWORK_QUALITY_UPDATED"

    const/16 v2, 0xc

    invoke-direct {v0, v1, v2}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->NETWORK_QUALITY_UPDATED:Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    invoke-static {}, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->$values()[Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    move-result-object v0

    sput-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->$VALUES:[Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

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

.method public static valueOf(Ljava/lang/String;)Llive/hms/video/sdk/models/enums/HMSPeerUpdate;
    .locals 1

    const-class v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    return-object p0
.end method

.method public static values()[Llive/hms/video/sdk/models/enums/HMSPeerUpdate;
    .locals 1

    sget-object v0, Llive/hms/video/sdk/models/enums/HMSPeerUpdate;->$VALUES:[Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llive/hms/video/sdk/models/enums/HMSPeerUpdate;

    return-object v0
.end method

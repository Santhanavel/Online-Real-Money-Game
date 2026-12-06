.class public final enum Llive/hms/video/audio/HMSAudioManager$AudioManagerState;
.super Ljava/lang/Enum;
.source "HMSAudioManager.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Llive/hms/video/audio/HMSAudioManager;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "AudioManagerState"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Llive/hms/video/audio/HMSAudioManager$AudioManagerState;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

.field public static final enum PREINITIALIZED:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

.field public static final enum RUNNING:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

.field public static final enum UNINITIALIZED:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    .line 1
    new-instance v0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    const-string v1, "UNINITIALIZED"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->UNINITIALIZED:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    .line 2
    new-instance v0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    const-string v1, "PREINITIALIZED"

    const/4 v3, 0x1

    invoke-direct {v0, v1, v3}, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->PREINITIALIZED:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    .line 3
    new-instance v0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    const-string v1, "RUNNING"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v4}, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->RUNNING:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    const/4 v1, 0x3

    new-array v1, v1, [Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    .line 4
    sget-object v5, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->UNINITIALIZED:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    aput-object v5, v1, v2

    sget-object v2, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->PREINITIALIZED:Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    aput-object v2, v1, v3

    aput-object v0, v1, v4

    sput-object v1, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->$VALUES:[Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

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

.method public static valueOf(Ljava/lang/String;)Llive/hms/video/audio/HMSAudioManager$AudioManagerState;
    .locals 1

    .line 1
    const-class v0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    return-object p0
.end method

.method public static values()[Llive/hms/video/audio/HMSAudioManager$AudioManagerState;
    .locals 1

    .line 1
    sget-object v0, Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->$VALUES:[Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    invoke-virtual {v0}, [Llive/hms/video/audio/HMSAudioManager$AudioManagerState;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llive/hms/video/audio/HMSAudioManager$AudioManagerState;

    return-object v0
.end method

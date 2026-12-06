.class public final enum Llive/hms/video/media/codec/HMSVideoCodec;
.super Ljava/lang/Enum;
.source "HMSVideoCodec.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Llive/hms/video/media/codec/HMSVideoCodec;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Llive/hms/video/media/codec/HMSVideoCodec;

.field public static final enum H264:Llive/hms/video/media/codec/HMSVideoCodec;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "h264"
    .end annotation
.end field

.field public static final enum VP8:Llive/hms/video/media/codec/HMSVideoCodec;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "vp8"
    .end annotation
.end field

.field public static final enum VP9:Llive/hms/video/media/codec/HMSVideoCodec;
    .annotation runtime Lcom/google/gson/annotations/SerializedName;
        value = "vp9"
    .end annotation
.end field


# direct methods
.method private static final synthetic $values()[Llive/hms/video/media/codec/HMSVideoCodec;
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Llive/hms/video/media/codec/HMSVideoCodec;

    sget-object v1, Llive/hms/video/media/codec/HMSVideoCodec;->VP8:Llive/hms/video/media/codec/HMSVideoCodec;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/media/codec/HMSVideoCodec;->VP9:Llive/hms/video/media/codec/HMSVideoCodec;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Llive/hms/video/media/codec/HMSVideoCodec;->H264:Llive/hms/video/media/codec/HMSVideoCodec;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Llive/hms/video/media/codec/HMSVideoCodec;

    const-string v1, "VP8"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Llive/hms/video/media/codec/HMSVideoCodec;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/media/codec/HMSVideoCodec;->VP8:Llive/hms/video/media/codec/HMSVideoCodec;

    .line 2
    new-instance v0, Llive/hms/video/media/codec/HMSVideoCodec;

    const-string v1, "VP9"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Llive/hms/video/media/codec/HMSVideoCodec;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/media/codec/HMSVideoCodec;->VP9:Llive/hms/video/media/codec/HMSVideoCodec;

    .line 3
    new-instance v0, Llive/hms/video/media/codec/HMSVideoCodec;

    const-string v1, "H264"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Llive/hms/video/media/codec/HMSVideoCodec;-><init>(Ljava/lang/String;I)V

    sput-object v0, Llive/hms/video/media/codec/HMSVideoCodec;->H264:Llive/hms/video/media/codec/HMSVideoCodec;

    invoke-static {}, Llive/hms/video/media/codec/HMSVideoCodec;->$values()[Llive/hms/video/media/codec/HMSVideoCodec;

    move-result-object v0

    sput-object v0, Llive/hms/video/media/codec/HMSVideoCodec;->$VALUES:[Llive/hms/video/media/codec/HMSVideoCodec;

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

.method public static valueOf(Ljava/lang/String;)Llive/hms/video/media/codec/HMSVideoCodec;
    .locals 1

    const-class v0, Llive/hms/video/media/codec/HMSVideoCodec;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Llive/hms/video/media/codec/HMSVideoCodec;

    return-object p0
.end method

.method public static values()[Llive/hms/video/media/codec/HMSVideoCodec;
    .locals 1

    sget-object v0, Llive/hms/video/media/codec/HMSVideoCodec;->$VALUES:[Llive/hms/video/media/codec/HMSVideoCodec;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Llive/hms/video/media/codec/HMSVideoCodec;

    return-object v0
.end method

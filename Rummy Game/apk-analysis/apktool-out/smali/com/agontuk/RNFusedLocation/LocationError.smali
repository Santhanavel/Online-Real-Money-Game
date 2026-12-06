.class public final enum Lcom/agontuk/RNFusedLocation/LocationError;
.super Ljava/lang/Enum;
.source "LocationError.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/agontuk/RNFusedLocation/LocationError;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/agontuk/RNFusedLocation/LocationError;

.field public static final enum INTERNAL_ERROR:Lcom/agontuk/RNFusedLocation/LocationError;

.field public static final enum PERMISSION_DENIED:Lcom/agontuk/RNFusedLocation/LocationError;

.field public static final enum PLAY_SERVICE_NOT_AVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

.field public static final enum POSITION_UNAVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

.field public static final enum SETTINGS_NOT_SATISFIED:Lcom/agontuk/RNFusedLocation/LocationError;

.field public static final enum TIMEOUT:Lcom/agontuk/RNFusedLocation/LocationError;


# instance fields
.field private final value:I


# direct methods
.method static constructor <clinit>()V
    .locals 9

    .line 1
    new-instance v0, Lcom/agontuk/RNFusedLocation/LocationError;

    const-string v1, "PERMISSION_DENIED"

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, Lcom/agontuk/RNFusedLocation/LocationError;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->PERMISSION_DENIED:Lcom/agontuk/RNFusedLocation/LocationError;

    .line 2
    new-instance v0, Lcom/agontuk/RNFusedLocation/LocationError;

    const-string v1, "POSITION_UNAVAILABLE"

    const/4 v4, 0x2

    invoke-direct {v0, v1, v3, v4}, Lcom/agontuk/RNFusedLocation/LocationError;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->POSITION_UNAVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

    .line 3
    new-instance v0, Lcom/agontuk/RNFusedLocation/LocationError;

    const-string v1, "TIMEOUT"

    const/4 v5, 0x3

    invoke-direct {v0, v1, v4, v5}, Lcom/agontuk/RNFusedLocation/LocationError;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->TIMEOUT:Lcom/agontuk/RNFusedLocation/LocationError;

    .line 4
    new-instance v0, Lcom/agontuk/RNFusedLocation/LocationError;

    const-string v1, "PLAY_SERVICE_NOT_AVAILABLE"

    const/4 v6, 0x4

    invoke-direct {v0, v1, v5, v6}, Lcom/agontuk/RNFusedLocation/LocationError;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->PLAY_SERVICE_NOT_AVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

    .line 5
    new-instance v0, Lcom/agontuk/RNFusedLocation/LocationError;

    const-string v1, "SETTINGS_NOT_SATISFIED"

    const/4 v7, 0x5

    invoke-direct {v0, v1, v6, v7}, Lcom/agontuk/RNFusedLocation/LocationError;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->SETTINGS_NOT_SATISFIED:Lcom/agontuk/RNFusedLocation/LocationError;

    .line 6
    new-instance v0, Lcom/agontuk/RNFusedLocation/LocationError;

    const-string v1, "INTERNAL_ERROR"

    const/4 v8, -0x1

    invoke-direct {v0, v1, v7, v8}, Lcom/agontuk/RNFusedLocation/LocationError;-><init>(Ljava/lang/String;II)V

    sput-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->INTERNAL_ERROR:Lcom/agontuk/RNFusedLocation/LocationError;

    const/4 v1, 0x6

    new-array v1, v1, [Lcom/agontuk/RNFusedLocation/LocationError;

    .line 7
    sget-object v8, Lcom/agontuk/RNFusedLocation/LocationError;->PERMISSION_DENIED:Lcom/agontuk/RNFusedLocation/LocationError;

    aput-object v8, v1, v2

    sget-object v2, Lcom/agontuk/RNFusedLocation/LocationError;->POSITION_UNAVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

    aput-object v2, v1, v3

    sget-object v2, Lcom/agontuk/RNFusedLocation/LocationError;->TIMEOUT:Lcom/agontuk/RNFusedLocation/LocationError;

    aput-object v2, v1, v4

    sget-object v2, Lcom/agontuk/RNFusedLocation/LocationError;->PLAY_SERVICE_NOT_AVAILABLE:Lcom/agontuk/RNFusedLocation/LocationError;

    aput-object v2, v1, v5

    sget-object v2, Lcom/agontuk/RNFusedLocation/LocationError;->SETTINGS_NOT_SATISFIED:Lcom/agontuk/RNFusedLocation/LocationError;

    aput-object v2, v1, v6

    aput-object v0, v1, v7

    sput-object v1, Lcom/agontuk/RNFusedLocation/LocationError;->$VALUES:[Lcom/agontuk/RNFusedLocation/LocationError;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(I)V"
        }
    .end annotation

    .line 1
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    .line 2
    iput p3, p0, Lcom/agontuk/RNFusedLocation/LocationError;->value:I

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)Lcom/agontuk/RNFusedLocation/LocationError;
    .locals 1

    .line 1
    const-class v0, Lcom/agontuk/RNFusedLocation/LocationError;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/agontuk/RNFusedLocation/LocationError;

    return-object p0
.end method

.method public static values()[Lcom/agontuk/RNFusedLocation/LocationError;
    .locals 1

    .line 1
    sget-object v0, Lcom/agontuk/RNFusedLocation/LocationError;->$VALUES:[Lcom/agontuk/RNFusedLocation/LocationError;

    invoke-virtual {v0}, [Lcom/agontuk/RNFusedLocation/LocationError;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/agontuk/RNFusedLocation/LocationError;

    return-object v0
.end method


# virtual methods
.method public getValue()I
    .locals 1

    .line 1
    iget v0, p0, Lcom/agontuk/RNFusedLocation/LocationError;->value:I

    return v0
.end method

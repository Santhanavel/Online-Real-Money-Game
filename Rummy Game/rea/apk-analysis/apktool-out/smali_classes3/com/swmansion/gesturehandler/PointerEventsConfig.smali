.class public final enum Lcom/swmansion/gesturehandler/PointerEventsConfig;
.super Ljava/lang/Enum;
.source "PointerEventsConfig.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/swmansion/gesturehandler/PointerEventsConfig;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/swmansion/gesturehandler/PointerEventsConfig;

.field public static final enum AUTO:Lcom/swmansion/gesturehandler/PointerEventsConfig;

.field public static final enum BOX_NONE:Lcom/swmansion/gesturehandler/PointerEventsConfig;

.field public static final enum BOX_ONLY:Lcom/swmansion/gesturehandler/PointerEventsConfig;

.field public static final enum NONE:Lcom/swmansion/gesturehandler/PointerEventsConfig;


# direct methods
.method private static final synthetic $values()[Lcom/swmansion/gesturehandler/PointerEventsConfig;
    .locals 3

    const/4 v0, 0x4

    new-array v0, v0, [Lcom/swmansion/gesturehandler/PointerEventsConfig;

    sget-object v1, Lcom/swmansion/gesturehandler/PointerEventsConfig;->NONE:Lcom/swmansion/gesturehandler/PointerEventsConfig;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/swmansion/gesturehandler/PointerEventsConfig;->BOX_NONE:Lcom/swmansion/gesturehandler/PointerEventsConfig;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lcom/swmansion/gesturehandler/PointerEventsConfig;->BOX_ONLY:Lcom/swmansion/gesturehandler/PointerEventsConfig;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    sget-object v1, Lcom/swmansion/gesturehandler/PointerEventsConfig;->AUTO:Lcom/swmansion/gesturehandler/PointerEventsConfig;

    const/4 v2, 0x3

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;

    const-string v1, "NONE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/swmansion/gesturehandler/PointerEventsConfig;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;->NONE:Lcom/swmansion/gesturehandler/PointerEventsConfig;

    .line 2
    new-instance v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;

    const-string v1, "BOX_NONE"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/swmansion/gesturehandler/PointerEventsConfig;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;->BOX_NONE:Lcom/swmansion/gesturehandler/PointerEventsConfig;

    .line 3
    new-instance v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;

    const-string v1, "BOX_ONLY"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/swmansion/gesturehandler/PointerEventsConfig;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;->BOX_ONLY:Lcom/swmansion/gesturehandler/PointerEventsConfig;

    .line 4
    new-instance v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;

    const-string v1, "AUTO"

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, Lcom/swmansion/gesturehandler/PointerEventsConfig;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;->AUTO:Lcom/swmansion/gesturehandler/PointerEventsConfig;

    invoke-static {}, Lcom/swmansion/gesturehandler/PointerEventsConfig;->$values()[Lcom/swmansion/gesturehandler/PointerEventsConfig;

    move-result-object v0

    sput-object v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;->$VALUES:[Lcom/swmansion/gesturehandler/PointerEventsConfig;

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

.method public static valueOf(Ljava/lang/String;)Lcom/swmansion/gesturehandler/PointerEventsConfig;
    .locals 1

    const-class v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, Lcom/swmansion/gesturehandler/PointerEventsConfig;

    return-object p0
.end method

.method public static values()[Lcom/swmansion/gesturehandler/PointerEventsConfig;
    .locals 1

    sget-object v0, Lcom/swmansion/gesturehandler/PointerEventsConfig;->$VALUES:[Lcom/swmansion/gesturehandler/PointerEventsConfig;

    invoke-virtual {v0}, [Ljava/lang/Object;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/swmansion/gesturehandler/PointerEventsConfig;

    return-object v0
.end method

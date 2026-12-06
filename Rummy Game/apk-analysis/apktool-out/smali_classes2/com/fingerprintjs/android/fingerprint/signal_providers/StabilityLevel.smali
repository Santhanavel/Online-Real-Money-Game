.class public final enum Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;
.super Ljava/lang/Enum;
.source "SignalGroupProvider.kt"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

.field public static final enum OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

.field public static final enum STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

.field public static final enum UNIQUE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;


# direct methods
.method private static final synthetic $values()[Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;
    .locals 3

    const/4 v0, 0x3

    new-array v0, v0, [Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    sget-object v1, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    const/4 v2, 0x0

    aput-object v1, v0, v2

    sget-object v1, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    const/4 v2, 0x1

    aput-object v1, v0, v2

    sget-object v1, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->UNIQUE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    const/4 v2, 0x2

    aput-object v1, v0, v2

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    const-string v1, "STABLE"

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->STABLE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 2
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    const-string v1, "OPTIMAL"

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->OPTIMAL:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    .line 3
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    const-string v1, "UNIQUE"

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;-><init>(Ljava/lang/String;I)V

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->UNIQUE:Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    invoke-static {}, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->$values()[Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    move-result-object v0

    sput-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->$VALUES:[Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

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

.method public static valueOf(Ljava/lang/String;)Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;
    .locals 1

    const-string v0, "value"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-class v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    .line 1
    check-cast p0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    return-object p0
.end method

.method public static values()[Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;
    .locals 2

    sget-object v0, Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;->$VALUES:[Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    array-length v1, v0

    invoke-static {v0, v1}, Ljava/util/Arrays;->copyOf([Ljava/lang/Object;I)[Ljava/lang/Object;

    move-result-object v0

    .line 1
    check-cast v0, [Lcom/fingerprintjs/android/fingerprint/signal_providers/StabilityLevel;

    return-object v0
.end method

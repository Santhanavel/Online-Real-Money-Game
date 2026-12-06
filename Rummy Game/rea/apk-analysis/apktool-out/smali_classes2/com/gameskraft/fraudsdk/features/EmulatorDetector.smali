.class public final Lcom/gameskraft/fraudsdk/features/EmulatorDetector;
.super Ljava/lang/Object;
.source "EmulatorDetector.kt"


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final getEmulatorParams()Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;
    .locals 9

    .line 1
    :try_start_0
    new-instance v8, Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;

    .line 2
    sget-object v1, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 3
    sget-object v2, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 4
    sget-object v3, Landroid/os/Build;->PRODUCT:Ljava/lang/String;

    .line 5
    sget-object v4, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 6
    sget-object v5, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 7
    sget-object v6, Landroid/os/Build;->HOST:Ljava/lang/String;

    .line 8
    sget-object v7, Landroid/os/Build;->DEVICE:Ljava/lang/String;

    move-object v0, v8

    .line 9
    invoke-direct/range {v0 .. v7}, Lcom/gameskraft/fraudsdk/EMULATOR_PARAMETERS_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object v8

    :catch_0
    move-exception v0

    .line 10
    new-instance v1, Ljava/lang/Exception;

    invoke-direct {v1, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw v1
.end method

.class public final Lcom/gameskraft/fraudsdk/features/DeviceDetails;
.super Ljava/lang/Object;
.source "DeviceDetails.kt"


# instance fields
.field private final appContext:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/DeviceDetails;->appContext:Landroid/content/Context;

    return-void
.end method


# virtual methods
.method public final getDeviceDetails()Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;
    .locals 23
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "HardwareIds"
        }
    .end annotation

    move-object/from16 v1, p0

    .line 1
    new-instance v2, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;

    const/4 v3, 0x0

    const/4 v4, 0x3

    invoke-direct {v2, v3, v3, v4, v3}, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 2
    :try_start_0
    iget-object v0, v1, Lcom/gameskraft/fraudsdk/features/DeviceDetails;->appContext:Landroid/content/Context;

    const-string v5, "phone"

    invoke-virtual {v0, v5}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Landroid/telephony/TelephonyManager;

    .line 3
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1b

    if-le v5, v6, :cond_2

    if-eqz v0, :cond_2

    .line 4
    iget-object v5, v1, Lcom/gameskraft/fraudsdk/features/DeviceDetails;->appContext:Landroid/content/Context;

    invoke-virtual {v5}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v5

    const-string v6, "appContext.packageManager"

    invoke-static {v5, v6}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v6, "android.permission.READ_PHONE_STATE"

    .line 5
    iget-object v7, v1, Lcom/gameskraft/fraudsdk/features/DeviceDetails;->appContext:Landroid/content/Context;

    invoke-virtual {v7}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {v5, v6, v7}, Landroid/content/pm/PackageManager;->checkPermission(Ljava/lang/String;Ljava/lang/String;)I

    move-result v5

    if-nez v5, :cond_1

    .line 6
    sget v5, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x1a

    if-lt v5, v6, :cond_0

    .line 7
    invoke-virtual {v0}, Landroid/telephony/TelephonyManager;->getImei()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V

    goto :goto_0

    :cond_0
    const-string v0, "Can\'t access IMEI number"

    .line 8
    invoke-virtual {v2, v0}, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    goto :goto_0

    :cond_1
    const-string v0, "Has no permission for READ_PHONE_STATE"

    .line 9
    invoke-virtual {v2, v0}, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception v0

    .line 10
    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 11
    :cond_2
    :goto_0
    new-instance v0, Lcom/google/gson/GsonBuilder;

    invoke-direct {v0}, Lcom/google/gson/GsonBuilder;-><init>()V

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->disableHtmlEscaping()Lcom/google/gson/GsonBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/gson/GsonBuilder;->create()Lcom/google/gson/Gson;

    move-result-object v5

    .line 12
    invoke-virtual {v5, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v22

    .line 13
    new-instance v2, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;

    invoke-direct {v2, v3, v3, v4, v3}, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;-><init>(Ljava/lang/Object;Ljava/lang/String;ILkotlin/u/d/g;)V

    .line 14
    :try_start_1
    iget-object v0, v1, Lcom/gameskraft/fraudsdk/features/DeviceDetails;->appContext:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v0

    const-string v4, "android_id"

    invoke-static {v0, v4}, Landroid/provider/Settings$Secure;->getString(Landroid/content/ContentResolver;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;->setResult(Ljava/lang/Object;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    goto :goto_1

    :catch_1
    move-exception v0

    .line 15
    invoke-virtual {v0}, Ljava/lang/Exception;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Lcom/gameskraft/fraudsdk/FD_SUB_DATA_DETAIL_TYPE;->setError(Ljava/lang/String;)V

    .line 16
    :goto_1
    invoke-virtual {v5, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v21

    .line 17
    :try_start_2
    sget-object v0, Landroid/os/Build;->SERIAL:Ljava/lang/String;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2

    .line 18
    :try_start_3
    sget-object v3, Landroid/os/Build$VERSION;->SDK:Ljava/lang/String;
    :try_end_3
    .catch Ljava/lang/Exception; {:try_start_3 .. :try_end_3} :catch_3

    goto :goto_2

    :catch_2
    move-object v0, v3

    :catch_3
    :goto_2
    move-object v7, v0

    move-object/from16 v16, v3

    .line 19
    :try_start_4
    new-instance v0, Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;

    .line 20
    sget-object v8, Landroid/os/Build;->MODEL:Ljava/lang/String;

    .line 21
    sget-object v9, Landroid/os/Build;->ID:Ljava/lang/String;

    .line 22
    sget-object v10, Landroid/os/Build;->MANUFACTURER:Ljava/lang/String;

    .line 23
    sget-object v11, Landroid/os/Build;->BRAND:Ljava/lang/String;

    .line 24
    sget-object v12, Landroid/os/Build;->TYPE:Ljava/lang/String;

    .line 25
    sget-object v13, Landroid/os/Build;->USER:Ljava/lang/String;

    const/4 v2, 0x1

    .line 26
    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v14

    .line 27
    sget-object v15, Landroid/os/Build$VERSION;->INCREMENTAL:Ljava/lang/String;

    .line 28
    sget-object v17, Landroid/os/Build;->BOARD:Ljava/lang/String;

    .line 29
    sget-object v18, Landroid/os/Build;->HOST:Ljava/lang/String;

    .line 30
    sget-object v19, Landroid/os/Build;->FINGERPRINT:Ljava/lang/String;

    .line 31
    sget-object v20, Landroid/os/Build$VERSION;->CODENAME:Ljava/lang/String;

    move-object v6, v0

    .line 32
    invoke-direct/range {v6 .. v22}, Lcom/gameskraft/fraudsdk/DEVICE_DETAIL_TYPE;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    :try_end_4
    .catch Ljava/lang/Exception; {:try_start_4 .. :try_end_4} :catch_4

    return-object v0

    :catch_4
    move-exception v0

    .line 33
    new-instance v2, Ljava/lang/Exception;

    invoke-direct {v2, v0}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw v2
.end method

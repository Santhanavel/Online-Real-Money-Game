.class public final Lcom/fingerprintjs/android/fingerprint/info_providers/b;
.super Ljava/lang/Object;
.source "BatteryInfoProvider.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/info_providers/a;


# instance fields
.field private final a:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    const-string v0, "applicationContext"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/b;->a:Landroid/content/Context;

    return-void
.end method

.method public static final synthetic c(Lcom/fingerprintjs/android/fingerprint/info_providers/b;)Landroid/content/Context;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/b;->a:Landroid/content/Context;

    return-object p0
.end method

.method private final d(I)Ljava/lang/String;
    .locals 0

    packed-switch p1, :pswitch_data_0

    const-string p1, "unknown"

    goto :goto_0

    :pswitch_0
    const-string p1, "cold"

    goto :goto_0

    :pswitch_1
    const-string p1, "unspecified failure"

    goto :goto_0

    :pswitch_2
    const-string p1, "over voltage"

    goto :goto_0

    :pswitch_3
    const-string p1, "dead"

    goto :goto_0

    :pswitch_4
    const-string p1, "overheat"

    goto :goto_0

    :pswitch_5
    const-string p1, "good"

    :goto_0
    return-object p1

    :pswitch_data_0
    .packed-switch 0x2
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "PrivateApi"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/b$a;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/b$a;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/b;)V

    const-string v1, ""

    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public b()Ljava/lang/String;
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/b;->a:Landroid/content/Context;

    .line 2
    new-instance v1, Landroid/content/IntentFilter;

    const-string v2, "android.intent.action.BATTERY_CHANGED"

    invoke-direct {v1, v2}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    const/4 v2, 0x0

    invoke-virtual {v0, v2, v1}, Landroid/content/Context;->registerReceiver(Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    move-result-object v0

    const-string v1, ""

    if-nez v0, :cond_0

    return-object v1

    :cond_0
    const-string v2, "health"

    const/4 v3, -0x1

    .line 3
    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    if-eq v0, v3, :cond_1

    .line 4
    invoke-direct {p0, v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/b;->d(I)Ljava/lang/String;

    move-result-object v1

    :cond_1
    return-object v1
.end method

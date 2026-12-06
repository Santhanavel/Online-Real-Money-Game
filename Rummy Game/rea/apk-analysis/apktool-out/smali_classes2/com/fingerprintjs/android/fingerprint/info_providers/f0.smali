.class public final Lcom/fingerprintjs/android/fingerprint/info_providers/f0;
.super Ljava/lang/Object;
.source "SensorsInfoProvider.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/info_providers/e0;


# instance fields
.field private final a:Landroid/hardware/SensorManager;


# direct methods
.method public constructor <init>(Landroid/hardware/SensorManager;)V
    .locals 1

    const-string v0, "sensorManager"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/f0;->a:Landroid/hardware/SensorManager;

    return-void
.end method

.method public static final synthetic b(Lcom/fingerprintjs/android/fingerprint/info_providers/f0;)Landroid/hardware/SensorManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/f0;->a:Landroid/hardware/SensorManager;

    return-object p0
.end method


# virtual methods
.method public a()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/d0;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/f0$a;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/f0$a;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/f0;)V

    .line 2
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object v1

    .line 3
    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

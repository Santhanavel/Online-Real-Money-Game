.class final Lcom/fingerprintjs/android/fingerprint/info_providers/f0$a;
.super Lkotlin/u/d/m;
.source "SensorsInfoProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/info_providers/f0;->a()Ljava/util/List;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Ljava/util/List<",
        "+",
        "Lcom/fingerprintjs/android/fingerprint/info_providers/d0;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/fingerprintjs/android/fingerprint/info_providers/f0;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/f0;)V
    .locals 0

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/f0$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/f0;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/d0;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/f0$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/f0;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/f0;->b(Lcom/fingerprintjs/android/fingerprint/info_providers/f0;)Landroid/hardware/SensorManager;

    move-result-object v0

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/hardware/SensorManager;->getSensorList(I)Ljava/util/List;

    move-result-object v0

    const-string v1, "sensorManager.getSensorList(Sensor.TYPE_ALL)"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    const/16 v2, 0xa

    invoke-static {v0, v2}, Lkotlin/collections/m;->r(Ljava/lang/Iterable;I)I

    move-result v2

    invoke-direct {v1, v2}, Ljava/util/ArrayList;-><init>(I)V

    .line 3
    invoke-interface {v0}, Ljava/lang/Iterable;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_0
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_0

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    .line 4
    check-cast v2, Landroid/hardware/Sensor;

    .line 5
    new-instance v3, Lcom/fingerprintjs/android/fingerprint/info_providers/d0;

    .line 6
    invoke-virtual {v2}, Landroid/hardware/Sensor;->getName()Ljava/lang/String;

    move-result-object v4

    const-string v5, "it.name"

    invoke-static {v4, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 7
    invoke-virtual {v2}, Landroid/hardware/Sensor;->getVendor()Ljava/lang/String;

    move-result-object v2

    const-string v5, "it.vendor"

    invoke-static {v2, v5}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-direct {v3, v4, v2}, Lcom/fingerprintjs/android/fingerprint/info_providers/d0;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v1, v3}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    return-object v1
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/f0$a;->a()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

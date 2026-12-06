.class final Lcom/fingerprintjs/android/fingerprint/info_providers/u$a;
.super Lkotlin/u/d/m;
.source "InputDevicesInfoProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/info_providers/u;->a()Ljava/util/List;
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
        "Lcom/fingerprintjs/android/fingerprint/info_providers/s;",
        ">;>;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/fingerprintjs/android/fingerprint/info_providers/u;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/u;)V
    .locals 0

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/u$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/u;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/util/List;
    .locals 9
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/fingerprintjs/android/fingerprint/info_providers/s;",
            ">;"
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/u$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/u;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/u;->b(Lcom/fingerprintjs/android/fingerprint/info_providers/u;)Landroid/hardware/input/InputManager;

    move-result-object v0

    invoke-virtual {v0}, Landroid/hardware/input/InputManager;->getInputDeviceIds()[I

    move-result-object v0

    const-string v1, "inputDeviceManager.inputDeviceIds"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/u$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/u;

    .line 2
    new-instance v2, Ljava/util/ArrayList;

    array-length v3, v0

    invoke-direct {v2, v3}, Ljava/util/ArrayList;-><init>(I)V

    .line 3
    array-length v3, v0

    const/4 v4, 0x0

    :goto_0
    if-ge v4, v3, :cond_0

    aget v5, v0, v4

    .line 4
    invoke-static {v1}, Lcom/fingerprintjs/android/fingerprint/info_providers/u;->b(Lcom/fingerprintjs/android/fingerprint/info_providers/u;)Landroid/hardware/input/InputManager;

    move-result-object v6

    invoke-virtual {v6, v5}, Landroid/hardware/input/InputManager;->getInputDevice(I)Landroid/view/InputDevice;

    move-result-object v5

    .line 5
    invoke-virtual {v5}, Landroid/view/InputDevice;->getVendorId()I

    move-result v6

    invoke-static {v6}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v6

    .line 6
    new-instance v7, Lcom/fingerprintjs/android/fingerprint/info_providers/s;

    .line 7
    invoke-virtual {v5}, Landroid/view/InputDevice;->getName()Ljava/lang/String;

    move-result-object v5

    const-string v8, "inputDevice.name"

    invoke-static {v5, v8}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 8
    invoke-direct {v7, v5, v6}, Lcom/fingerprintjs/android/fingerprint/info_providers/s;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    invoke-interface {v2, v7}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    add-int/lit8 v4, v4, 0x1

    goto :goto_0

    :cond_0
    return-object v2
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/u$a;->a()Ljava/util/List;

    move-result-object v0

    return-object v0
.end method

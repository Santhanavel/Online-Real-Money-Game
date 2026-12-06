.class final Lcom/fingerprintjs/android/fingerprint/info_providers/p$a;
.super Lkotlin/u/d/m;
.source "FingerprintSensorInfoProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/info_providers/p;->getStatus()Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/fingerprintjs/android/fingerprint/info_providers/p;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/p;)V
    .locals 0

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/p$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/p;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;
    .locals 2

    .line 1
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x17

    if-ge v0, v1, :cond_0

    .line 2
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;->NOT_SUPPORTED:Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;

    goto :goto_0

    .line 3
    :cond_0
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/p$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/p;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/p;->a(Lcom/fingerprintjs/android/fingerprint/info_providers/p;)Landroidx/core/a/a/a;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/core/a/a/a;->d()Z

    move-result v0

    if-nez v0, :cond_1

    .line 4
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;->NOT_SUPPORTED:Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;

    goto :goto_0

    .line 5
    :cond_1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/p$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/p;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/p;->a(Lcom/fingerprintjs/android/fingerprint/info_providers/p;)Landroidx/core/a/a/a;

    move-result-object v0

    invoke-virtual {v0}, Landroidx/core/a/a/a;->c()Z

    move-result v0

    if-nez v0, :cond_2

    .line 6
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;->SUPPORTED:Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;

    goto :goto_0

    .line 7
    :cond_2
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;->ENABLED:Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;

    :goto_0
    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/p$a;->a()Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;

    move-result-object v0

    return-object v0
.end method

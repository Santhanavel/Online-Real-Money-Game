.class public final Lcom/fingerprintjs/android/fingerprint/info_providers/p;
.super Ljava/lang/Object;
.source "FingerprintSensorInfoProvider.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/info_providers/o;


# instance fields
.field private final a:Landroidx/core/a/a/a;


# direct methods
.method public constructor <init>(Landroidx/core/a/a/a;)V
    .locals 1

    const-string v0, "fingerprintManager"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/p;->a:Landroidx/core/a/a/a;

    return-void
.end method

.method public static final synthetic a(Lcom/fingerprintjs/android/fingerprint/info_providers/p;)Landroidx/core/a/a/a;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/p;->a:Landroidx/core/a/a/a;

    return-object p0
.end method


# virtual methods
.method public getStatus()Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/p$a;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/p$a;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/p;)V

    .line 2
    sget-object v1, Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;->UNKNOWN:Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;

    .line 3
    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Lcom/fingerprintjs/android/fingerprint/info_providers/FingerprintSensorStatus;

    return-object v0
.end method

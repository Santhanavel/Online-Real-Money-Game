.class final Lcom/fingerprintjs/android/fingerprint/info_providers/m$a;
.super Lkotlin/u/d/m;
.source "DeviceSecurityInfoProvider.kt"

# interfaces
.implements Lkotlin/u/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/fingerprintjs/android/fingerprint/info_providers/m;->a()Ljava/lang/String;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/u/d/m;",
        "Lkotlin/u/c/a<",
        "Ljava/lang/String;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Lcom/fingerprintjs/android/fingerprint/info_providers/m;


# direct methods
.method constructor <init>(Lcom/fingerprintjs/android/fingerprint/info_providers/m;)V
    .locals 0

    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/m$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/m;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/u/d/m;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final a()Ljava/lang/String;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/m$a;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/m;

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/m;->d(Lcom/fingerprintjs/android/fingerprint/info_providers/m;)Landroid/app/admin/DevicePolicyManager;

    move-result-object v0

    invoke-virtual {v0}, Landroid/app/admin/DevicePolicyManager;->getStorageEncryptionStatus()I

    move-result v0

    invoke-static {v0}, Lcom/fingerprintjs/android/fingerprint/info_providers/n;->a(I)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public bridge synthetic c()Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/m$a;->a()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

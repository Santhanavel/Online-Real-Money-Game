.class public final Lcom/fingerprintjs/android/fingerprint/info_providers/m;
.super Ljava/lang/Object;
.source "DeviceSecurityInfoProvider.kt"

# interfaces
.implements Lcom/fingerprintjs/android/fingerprint/info_providers/l;


# instance fields
.field private final a:Landroid/app/admin/DevicePolicyManager;

.field private final b:Landroid/app/KeyguardManager;


# direct methods
.method public constructor <init>(Landroid/app/admin/DevicePolicyManager;Landroid/app/KeyguardManager;)V
    .locals 1

    const-string v0, "devicePolicyManager"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "keyguardManager"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/m;->a:Landroid/app/admin/DevicePolicyManager;

    .line 3
    iput-object p2, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/m;->b:Landroid/app/KeyguardManager;

    return-void
.end method

.method public static final synthetic d(Lcom/fingerprintjs/android/fingerprint/info_providers/m;)Landroid/app/admin/DevicePolicyManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/m;->a:Landroid/app/admin/DevicePolicyManager;

    return-object p0
.end method

.method public static final synthetic e(Lcom/fingerprintjs/android/fingerprint/info_providers/m;)Landroid/app/KeyguardManager;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/fingerprintjs/android/fingerprint/info_providers/m;->b:Landroid/app/KeyguardManager;

    return-object p0
.end method


# virtual methods
.method public a()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/m$a;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/m$a;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/m;)V

    const-string v1, ""

    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/String;

    return-object v0
.end method

.method public b()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lkotlin/k<",
            "Ljava/lang/String;",
            "Ljava/lang/String;",
            ">;>;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/fingerprintjs/android/fingerprint/info_providers/m$c;->a:Lcom/fingerprintjs/android/fingerprint/info_providers/m$c;

    .line 2
    invoke-static {}, Lkotlin/collections/m;->i()Ljava/util/List;

    move-result-object v1

    .line 3
    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/util/List;

    return-object v0
.end method

.method public c()Z
    .locals 2

    .line 1
    new-instance v0, Lcom/fingerprintjs/android/fingerprint/info_providers/m$b;

    invoke-direct {v0, p0}, Lcom/fingerprintjs/android/fingerprint/info_providers/m$b;-><init>(Lcom/fingerprintjs/android/fingerprint/info_providers/m;)V

    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 2
    invoke-static {v0, v1}, Lcom/fingerprintjs/android/fingerprint/j/a;->a(Lkotlin/u/c/a;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    return v0
.end method

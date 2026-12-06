.class public final Lb/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Lcom/amazon/identity/auth/device/api/authorization/Region;

.field public static final b:[Lcom/amazon/identity/auth/device/api/authorization/d;


# direct methods
.method public static constructor <clinit>()V
    .locals 4

    .line 1
    sget-object v0, Lcom/amazon/identity/auth/device/api/authorization/Region;->EU:Lcom/amazon/identity/auth/device/api/authorization/Region;

    sput-object v0, Lb/a;->a:Lcom/amazon/identity/auth/device/api/authorization/Region;

    const/4 v0, 0x2

    new-array v0, v0, [Lcom/amazon/identity/auth/device/api/authorization/d;

    const-string v1, "payments::conduct_silentpay"

    .line 2
    invoke-static {v1}, Lcom/amazon/identity/auth/device/api/authorization/e;->a(Ljava/lang/String;)Lcom/amazon/identity/auth/device/api/authorization/d;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    const-string v1, "profile:user_id"

    .line 3
    invoke-static {v1}, Lcom/amazon/identity/auth/device/api/authorization/e;->a(Ljava/lang/String;)Lcom/amazon/identity/auth/device/api/authorization/d;

    move-result-object v1

    const/4 v3, 0x1

    aput-object v1, v0, v3

    sput-object v0, Lb/a;->b:[Lcom/amazon/identity/auth/device/api/authorization/d;

    .line 4
    aget-object v1, v0, v2

    aget-object v0, v0, v3

    const-string v0, "prime:benefit_status"

    .line 5
    invoke-static {v0}, Lcom/amazon/identity/auth/device/api/authorization/e;->a(Ljava/lang/String;)Lcom/amazon/identity/auth/device/api/authorization/d;

    return-void
.end method

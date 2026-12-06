.class public final Lcom/appsflyer/internal/df;
.super Lcom/appsflyer/internal/de;
.source ""


# instance fields
.field private final AFInAppEventType:Lcom/appsflyer/internal/az;


# direct methods
.method public constructor <init>(Ljava/lang/Runnable;Lcom/appsflyer/internal/az;)V
    .locals 2

    const-string v0, "store"

    const-string v1, "huawei"

    .line 1
    invoke-direct {p0, v0, v1, p1}, Lcom/appsflyer/internal/de;-><init>(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Runnable;)V

    .line 2
    iput-object p2, p0, Lcom/appsflyer/internal/df;->AFInAppEventType:Lcom/appsflyer/internal/az;

    return-void
.end method


# virtual methods
.method public final AFInAppEventType(Landroid/content/Context;)V
    .locals 7

    .line 1
    new-instance v6, Lcom/appsflyer/internal/df$5;

    iget-object v3, p0, Lcom/appsflyer/internal/df;->AFInAppEventType:Lcom/appsflyer/internal/az;

    const-string v0, "FFE391E0EA186D0734ED601E4E70E3224B7309D48E2075BAC46D8C667EAE7212"

    const-string v1, "3BAF59A2E5331C30675FAB35FF5FFF0D116142D3D4664F1C3CB804068B40614F"

    filled-new-array {v0, v1}, [Ljava/lang/String;

    move-result-object v5

    const-string v4, "com.huawei.appmarket.commondata"

    move-object v0, v6

    move-object v1, p0

    move-object v2, p1

    invoke-direct/range {v0 .. v5}, Lcom/appsflyer/internal/df$5;-><init>(Lcom/appsflyer/internal/df;Landroid/content/Context;Lcom/appsflyer/internal/az;Ljava/lang/String;[Ljava/lang/String;)V

    .line 2
    invoke-virtual {p0, p1, v6}, Lcom/appsflyer/internal/de;->values(Landroid/content/Context;Lcom/appsflyer/internal/as;)V

    return-void
.end method

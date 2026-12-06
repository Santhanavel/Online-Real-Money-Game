.class public final Lcom/amazon/apay/hardened/a/b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/amazon/apay/hardened/a/b$a;
    }
.end annotation


# static fields
.field public static a:Landroidx/browser/customtabs/a;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static a(Lcom/amazon/apay/hardened/external/model/a;Landroid/content/Intent;)V
    .locals 2

    .line 1
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->f()Landroid/app/PendingIntent;

    move-result-object v0

    const-string v1, "COMPLETION_INTENT"

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 2
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->d()Landroid/app/PendingIntent;

    move-result-object v0

    const-string v1, "CANCEL_INTENT"

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Parcelable;)Landroid/content/Intent;

    .line 3
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->g()Landroid/content/Context;

    move-result-object p0

    .line 4
    invoke-virtual {p0, p1}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public static b(Lcom/amazon/apay/hardened/external/model/a;Lb/c;)V
    .locals 4

    .line 1
    new-instance v0, Lcom/amazon/apay/hardened/a/b$a;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/amazon/apay/hardened/a/b$a;-><init>(Lcom/amazon/apay/hardened/a/a;)V

    invoke-static {v0}, Ltimber/log/Timber;->plant(Ltimber/log/Timber$Tree;)V

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    const-string v2, "AmazonPayManager:init invoked: %s"

    .line 2
    invoke-static {v2, v0}, Ltimber/log/Timber;->d(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->g()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lu1/c;->f(Landroid/content/Context;)V

    .line 4
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->h()Landroidx/browser/customtabs/a;

    move-result-object v0

    sput-object v0, Lcom/amazon/apay/hardened/a/b;->a:Landroidx/browser/customtabs/a;

    .line 5
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->g()Landroid/content/Context;

    move-result-object v0

    .line 6
    invoke-static {v0}, Landroidx/work/t;->j(Landroid/content/Context;)Landroidx/work/t;

    move-result-object v2

    sput-object v2, Lc1/b;->c:Landroidx/work/t;

    .line 7
    new-instance v2, Lc1/c;

    const-string v3, "APAY_RECORDS"

    invoke-virtual {v0, v3, v1}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-direct {v2, v0}, Lc1/c;-><init>(Landroid/content/SharedPreferences;)V

    sput-object v2, Lc1/b;->b:Lc1/c;

    .line 8
    new-instance v0, Landroidx/work/n$a;

    const-class v1, Lcom/amazon/apay/hardened/worker/StorePackageVersionWorker;

    invoke-direct {v0, v1}, Landroidx/work/n$a;-><init>(Ljava/lang/Class;)V

    invoke-virtual {v0}, Landroidx/work/u$a;->b()Landroidx/work/u;

    move-result-object v0

    check-cast v0, Landroidx/work/n;

    .line 9
    sget-object v1, Lc1/b;->c:Landroidx/work/t;

    invoke-virtual {v1, v0}, Landroidx/work/t;->e(Landroidx/work/u;)Landroidx/work/o;

    .line 10
    new-instance v0, Lorg/json/JSONArray;

    invoke-direct {v0}, Lorg/json/JSONArray;-><init>()V

    .line 11
    sget-object v1, Lc1/b;->b:Lc1/c;

    invoke-virtual {v0}, Lorg/json/JSONArray;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "events"

    invoke-virtual {v1, v2, v0}, Lc1/c;->c(Ljava/lang/String;Ljava/lang/String;)V

    .line 12
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object p1

    const-string v0, "operation"

    invoke-static {v0, p1}, Lc1/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 13
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->i()Ljava/lang/String;

    move-result-object p1

    const-string v0, "operationId"

    invoke-static {v0, p1}, Lc1/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->e()Ljava/lang/String;

    move-result-object p0

    const-string p1, "clientId"

    invoke-static {p1, p0}, Lc1/b;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public static c(Lcom/amazon/apay/hardened/external/model/a;Ljava/lang/String;)V
    .locals 4

    .line 1
    sget-object v0, Lb/c;->c:Lb/c;

    invoke-static {p0, v0}, Lcom/amazon/apay/hardened/a/b;->b(Lcom/amazon/apay/hardened/external/model/a;Lb/c;)V

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/Object;

    const/4 v1, 0x0

    aput-object p1, v0, v1

    .line 2
    sget-object v2, Lcom/amazon/apay/hardened/a/b;->a:Landroidx/browser/customtabs/a;

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    const/4 v1, 0x1

    :cond_0
    invoke-static {v1}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v3

    const-string v1, "charge called with payUrl %s. Custom tab intent supplied: %s"

    invoke-static {v1, v0}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    .line 3
    invoke-static {p1}, Lu1/c;->g(Ljava/lang/String;)V

    .line 4
    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->f()Landroid/app/PendingIntent;

    move-result-object v0

    const-string v1, "CompletionIntent"

    invoke-static {v0, v1}, Lu1/c;->a(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 5
    new-instance v0, Landroid/content/Intent;

    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->g()Landroid/content/Context;

    move-result-object v1

    const-class v2, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "PAY_URL"

    .line 6
    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 7
    sget-object p1, Lb/c;->c:Lb/c;

    const-string v1, "operation"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    .line 8
    invoke-static {p0, v0}, Lcom/amazon/apay/hardened/a/b;->a(Lcom/amazon/apay/hardened/external/model/a;Landroid/content/Intent;)V

    return-void
.end method

.method public static d(Lcom/amazon/apay/hardened/external/model/a;Ljava/lang/String;)Landroid/content/Intent;
    .locals 4

    .line 1
    sget-object v0, Lb/c;->a:Lb/c;

    invoke-static {p0, v0}, Lcom/amazon/apay/hardened/a/b;->b(Lcom/amazon/apay/hardened/external/model/a;Lb/c;)V

    const/4 v0, 0x1

    new-array v1, v0, [Ljava/lang/Object;

    .line 2
    sget-object v2, Lcom/amazon/apay/hardened/a/b;->a:Landroidx/browser/customtabs/a;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    invoke-static {v0}, Ljava/lang/String;->valueOf(Z)Ljava/lang/String;

    move-result-object v0

    aput-object v0, v1, v3

    const-string v0, "getAuthorizationIntent called. Custom tab intent supplied: %s"

    invoke-static {v0, v1}, Ltimber/log/Timber;->i(Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "Code Challenge"

    .line 3
    invoke-static {p1, v0}, Lu1/c;->h(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    new-instance v0, Landroid/content/Intent;

    invoke-virtual {p0}, Lcom/amazon/apay/hardened/external/model/a;->g()Landroid/content/Context;

    move-result-object p0

    const-class v1, Lcom/amazon/apay/hardened/activity/APayBrowserActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p0, "codeChallenge"

    .line 5
    invoke-virtual {v0, p0, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 6
    sget-object p0, Lb/c;->a:Lb/c;

    const-string p1, "operation"

    invoke-virtual {v0, p1, p0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    return-object v0
.end method

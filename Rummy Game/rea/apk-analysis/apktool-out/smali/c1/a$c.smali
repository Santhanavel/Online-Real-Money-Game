.class public Lc1/a$c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lc1/a$b;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lc1/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "c"
.end annotation


# direct methods
.method public synthetic constructor <init>(Lc1/a$a;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static synthetic b(Landroid/content/Context;)Z
    .locals 2

    .line 1
    new-instance v0, Landroid/content/Intent;

    const-string v1, "android.support.customtabs.action.CustomTabsService"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    const-string v1, "com.android.chrome"

    .line 2
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 3
    invoke-virtual {p0}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object p0

    const/4 v1, 0x0

    .line 4
    invoke-virtual {p0, v0, v1}, Landroid/content/pm/PackageManager;->queryIntentServices(Landroid/content/Intent;I)Ljava/util/List;

    move-result-object p0

    if-eqz p0, :cond_0

    .line 5
    invoke-interface {p0}, Ljava/util/List;->size()I

    move-result p0

    if-lez p0, :cond_0

    const/4 v1, 0x1

    :cond_0
    return v1
.end method


# virtual methods
.method public a(Ljava/lang/String;Lcom/amazon/apay/hardened/external/model/a;)V
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/apay/hardened/external/model/APayError;
        }
    .end annotation

    const-string v0, "CustomTabInvoked"

    .line 1
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    .line 2
    :try_start_0
    invoke-virtual {p2}, Lcom/amazon/apay/hardened/external/model/a;->g()Landroid/content/Context;

    move-result-object v0

    .line 3
    invoke-virtual {p2}, Lcom/amazon/apay/hardened/external/model/a;->h()Landroidx/browser/customtabs/a;

    move-result-object p2

    .line 4
    iget-object v1, p2, Landroidx/browser/customtabs/a;->a:Landroid/content/Intent;

    const-string v2, "com.android.chrome"

    invoke-virtual {v1, v2}, Landroid/content/Intent;->setPackage(Ljava/lang/String;)Landroid/content/Intent;

    .line 5
    iget-object v1, p2, Landroidx/browser/customtabs/a;->a:Landroid/content/Intent;

    invoke-static {v1}, Lc1/a;->b(Landroid/content/Intent;)V

    .line 6
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p2, v0, p1}, Landroidx/browser/customtabs/a;->a(Landroid/content/Context;Landroid/net/Uri;)V
    :try_end_0
    .catch Ljava/lang/NoSuchMethodError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-void

    :catch_0
    move-exception p1

    const/4 p2, 0x1

    new-array p2, p2, [Ljava/lang/Object;

    .line 7
    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x0

    aput-object v0, p2, v1

    const-string v0, "Unable to launch url on custom tab: %s"

    invoke-static {p1, v0, p2}, Ltimber/log/Timber;->e(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 8
    new-instance p2, Lcom/amazon/apay/hardened/external/model/APayError;

    sget-object v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->BROWSING_EXPERIENCE:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    const-string v1, "CustomTabError"

    const-string v2, "Unable to launch url on custom tab."

    invoke-direct {p2, v0, v1, v2, p1}, Lcom/amazon/apay/hardened/external/model/APayError;-><init>(Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    :catch_1
    move-exception p1

    .line 9
    new-instance p2, Lcom/amazon/apay/hardened/external/model/APayError;

    sget-object v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->BROWSING_EXPERIENCE:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    const-string v1, "CustomTabNoSuchMethodError"

    const-string v2, "The current version of chrome custom tabs being used by your application is not compatible with the sdk. Please use version 25+."

    invoke-direct {p2, v0, v1, v2, p1}, Lcom/amazon/apay/hardened/external/model/APayError;-><init>(Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2
.end method

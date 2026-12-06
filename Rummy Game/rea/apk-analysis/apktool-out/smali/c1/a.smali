.class public final Lc1/a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lc1/a$d;,
        Lc1/a$c;,
        Lc1/a$b;
    }
.end annotation


# static fields
.field public static b:Lc1/a;


# instance fields
.field public a:Lc1/a$b;


# direct methods
.method public constructor <init>(Lc1/a$b;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lc1/a;->a:Lc1/a$b;

    return-void
.end method

.method public static declared-synchronized a(Landroid/content/Context;)Lc1/a;
    .locals 3

    const-class v0, Lc1/a;

    monitor-enter v0

    .line 1
    :try_start_0
    sget-object v1, Lc1/a;->b:Lc1/a;

    if-nez v1, :cond_1

    .line 2
    invoke-static {p0}, Lc1/a$c;->b(Landroid/content/Context;)Z

    move-result p0

    const/4 v1, 0x0

    if-eqz p0, :cond_0

    const-string p0, "ChromeCustomTabsSupported"

    .line 3
    invoke-static {p0}, Lc1/b;->a(Ljava/lang/String;)V

    .line 4
    new-instance p0, Lc1/a;

    new-instance v2, Lc1/a$c;

    invoke-direct {v2, v1}, Lc1/a$c;-><init>(Lc1/a$a;)V

    invoke-direct {p0, v2}, Lc1/a;-><init>(Lc1/a$b;)V

    sput-object p0, Lc1/a;->b:Lc1/a;

    goto :goto_0

    :cond_0
    const-string p0, "ChromeCustomTabsNotSupported"

    .line 5
    invoke-static {p0}, Lc1/b;->a(Ljava/lang/String;)V

    .line 6
    new-instance p0, Lc1/a;

    new-instance v2, Lc1/a$d;

    invoke-direct {v2, v1}, Lc1/a$d;-><init>(Lc1/a$a;)V

    invoke-direct {p0, v2}, Lc1/a;-><init>(Lc1/a$b;)V

    sput-object p0, Lc1/a;->b:Lc1/a;

    .line 7
    :cond_1
    :goto_0
    sget-object p0, Lc1/a;->b:Lc1/a;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    monitor-exit v0

    return-object p0

    :catchall_0
    move-exception p0

    monitor-exit v0

    throw p0
.end method

.method public static synthetic b(Landroid/content/Intent;)V
    .locals 3

    .line 1
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    const-string v1, "x-amz-sdk-version"

    const-string v2, "H.1.0.3"

    .line 2
    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "operationId"

    .line 3
    invoke-static {v1}, Lc1/b;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "x-amz-sdk-request-id"

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "clientId"

    .line 4
    invoke-static {v1}, Lc1/b;->c(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "x-amz-sdk-client-id"

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    const-string v1, "com.android.browser.headers"

    .line 5
    invoke-virtual {p0, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Landroid/os/Bundle;)Landroid/content/Intent;

    return-void
.end method


# virtual methods
.method public c(Lcom/amazon/apay/hardened/external/model/a;Ljava/lang/String;)Z
    .locals 4
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Lcom/amazon/apay/hardened/external/model/APayError;
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Lcom/amazon/apay/hardened/external/model/a;->h()Landroidx/browser/customtabs/a;

    move-result-object v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, Lcom/amazon/apay/hardened/external/model/a;->g()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lc1/a$c;->b(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    iget-object v0, p0, Lc1/a;->a:Lc1/a$b;

    instance-of v0, v0, Lc1/a$c;

    if-nez v0, :cond_2

    .line 3
    new-instance v0, Lc1/a$c;

    invoke-direct {v0, v1}, Lc1/a$c;-><init>(Lc1/a$a;)V

    iput-object v0, p0, Lc1/a;->a:Lc1/a$b;

    goto :goto_1

    .line 4
    :cond_1
    :goto_0
    new-instance v0, Lc1/a$d;

    invoke-direct {v0, v1}, Lc1/a$d;-><init>(Lc1/a$a;)V

    iput-object v0, p0, Lc1/a;->a:Lc1/a$b;

    .line 5
    :cond_2
    :goto_1
    :try_start_0
    iget-object v0, p0, Lc1/a;->a:Lc1/a$b;

    invoke-interface {v0, p2, p1}, Lc1/a$b;->a(Ljava/lang/String;Lcom/amazon/apay/hardened/external/model/a;)V

    const-string v0, "OpenUrlSuccess"

    .line 6
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    .line 7
    iget-object v0, p0, Lc1/a;->a:Lc1/a$b;

    instance-of p1, v0, Lc1/a$c;
    :try_end_0
    .catch Lcom/amazon/apay/hardened/external/model/APayError; {:try_start_0 .. :try_end_0} :catch_0

    return p1

    :catch_0
    move-exception v0

    .line 8
    iget-object v1, p0, Lc1/a;->a:Lc1/a$b;

    instance-of v1, v1, Lc1/a$c;

    if-eqz v1, :cond_3

    const/4 v1, 0x0

    new-array v2, v1, [Ljava/lang/Object;

    const-string v3, "Error while opening chrome custom tab, proceeding in device browser."

    .line 9
    invoke-static {v0, v3, v2}, Ltimber/log/Timber;->w(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    const-string v0, "ExternalBrowserFallback"

    .line 10
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    const-string v0, "ExternalBrowserInvoked"

    .line 11
    invoke-static {v0}, Lc1/b;->a(Ljava/lang/String;)V

    .line 12
    :try_start_1
    invoke-virtual {p1}, Lcom/amazon/apay/hardened/external/model/a;->g()Landroid/content/Context;

    move-result-object p1

    .line 13
    invoke-static {p2}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p2

    .line 14
    new-instance v0, Landroid/content/Intent;

    const-string v2, "android.intent.action.VIEW"

    invoke-direct {v0, v2, p2}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    const/high16 p2, 0x10000000

    .line 15
    invoke-virtual {v0, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    const/high16 p2, 0x40000000    # 2.0f

    .line 16
    invoke-virtual {v0, p2}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    .line 17
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, ".amazon.apay"

    invoke-virtual {p2, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v2, "com.android.browser.application_id"

    invoke-virtual {v0, v2, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 18
    invoke-static {v0}, Lc1/a;->b(Landroid/content/Intent;)V

    .line 19
    invoke-virtual {p1, v0}, Landroid/content/Context;->startActivity(Landroid/content/Intent;)V
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    return v1

    :catch_1
    move-exception p1

    const/4 p2, 0x1

    new-array p2, p2, [Ljava/lang/Object;

    .line 20
    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v1

    const-string v0, "Unable to launch url on browser: %s"

    invoke-static {p1, v0, p2}, Ltimber/log/Timber;->e(Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    .line 21
    new-instance p2, Lcom/amazon/apay/hardened/external/model/APayError;

    sget-object v0, Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;->BROWSING_EXPERIENCE:Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;

    const-string v1, "ExternalBrowserError"

    const-string v2, "Unable to launch url on browser."

    invoke-direct {p2, v0, v1, v2, p1}, Lcom/amazon/apay/hardened/external/model/APayError;-><init>(Lcom/amazon/apay/hardened/external/model/APayError$ErrorType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    throw p2

    .line 22
    :cond_3
    throw v0
.end method

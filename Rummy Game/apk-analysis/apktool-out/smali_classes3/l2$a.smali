.class Ll2$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll2;->g(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;[Ljava/lang/String;Landroid/os/Bundle;Ln;)Ljava/util/concurrent/Future;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Ln;

.field final synthetic c:Landroid/os/Bundle;

.field final synthetic d:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

.field final synthetic e:[Ljava/lang/String;

.field final synthetic f:Ll2;


# direct methods
.method constructor <init>(Ll2;Landroid/content/Context;Ln;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;[Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Ll2$a;->f:Ll2;

    iput-object p2, p0, Ll2$a;->a:Landroid/content/Context;

    iput-object p3, p0, Ll2$a;->b:Ln;

    iput-object p4, p0, Ll2$a;->c:Landroid/os/Bundle;

    iput-object p5, p0, Ll2$a;->d:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    iput-object p6, p0, Ll2$a;->e:[Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 13

    iget-object v0, p0, Ll2$a;->f:Ll2;

    iget-object v1, p0, Ll2$a;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Ll2;->k(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ll2$a;->b:Ln;

    new-instance v1, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v2, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_ACCESS_DENIED:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v3, "APIKey is invalid"

    invoke-direct {v1, v3, v2}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    invoke-interface {v0, v1}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void

    :cond_0
    iget-object v0, p0, Ll2$a;->c:Landroid/os/Bundle;

    if-nez v0, :cond_1

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    goto :goto_0

    :cond_1
    new-instance v0, Landroid/os/Bundle;

    iget-object v1, p0, Ll2$a;->c:Landroid/os/Bundle;

    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    :goto_0
    move-object v12, v0

    sget-object v0, Lch$b;->u:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v12, v0}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    sget-object v0, Lch$b;->u:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    iget-object v1, p0, Ll2$a;->a:Landroid/content/Context;

    invoke-static {v1}, Lcom/amazon/identity/auth/device/api/authorization/a;->c(Landroid/content/Context;)Z

    move-result v1

    invoke-virtual {v12, v0, v1}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_2
    new-instance v2, Lg;

    invoke-direct {v2}, Lg;-><init>()V

    :try_start_0
    iget-object v3, p0, Ll2$a;->d:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    iget-object v4, p0, Ll2$a;->a:Landroid/content/Context;

    iget-object v0, p0, Ll2$a;->a:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v5

    iget-object v0, p0, Ll2$a;->f:Ll2;

    invoke-static {v0}, Ll2;->e(Ll2;)Ljava/lang/String;

    move-result-object v6

    iget-object v0, p0, Ll2$a;->f:Ll2;

    iget-object v1, p0, Ll2$a;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Ll2;->d(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v7

    iget-object v8, p0, Ll2$a;->e:[Ljava/lang/String;

    const/4 v9, 0x1

    invoke-static {}, Ll2;->a()Lp0;

    move-result-object v10

    iget-object v11, p0, Ll2$a;->b:Ln;

    invoke-virtual/range {v2 .. v12}, Lg;->u(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ZLp0;Ln;Landroid/os/Bundle;)V
    :try_end_0
    .catch Lcom/amazon/identity/auth/device/AuthError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    iget-object v1, p0, Ll2$a;->b:Ln;

    invoke-interface {v1, v0}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    :goto_1
    return-void
.end method

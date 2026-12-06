.class Lg$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lg;->u(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[Ljava/lang/String;ZLp0;Ln;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Z

.field final synthetic b:Z

.field final synthetic c:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

.field final synthetic d:Landroid/content/Context;

.field final synthetic e:Ljava/lang/String;

.field final synthetic f:[Ljava/lang/String;

.field final synthetic g:Ln;

.field final synthetic h:Landroid/os/Bundle;

.field final synthetic i:Lag;

.field final synthetic j:Lg;


# direct methods
.method constructor <init>(Lg;ZZLcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;Ln;Landroid/os/Bundle;Lag;)V
    .locals 0

    iput-object p1, p0, Lg$a;->j:Lg;

    iput-boolean p2, p0, Lg$a;->a:Z

    iput-boolean p3, p0, Lg$a;->b:Z

    iput-object p4, p0, Lg$a;->c:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    iput-object p5, p0, Lg$a;->d:Landroid/content/Context;

    iput-object p6, p0, Lg$a;->e:Ljava/lang/String;

    iput-object p7, p0, Lg$a;->f:[Ljava/lang/String;

    iput-object p8, p0, Lg$a;->g:Ln;

    iput-object p9, p0, Lg$a;->h:Landroid/os/Bundle;

    iput-object p10, p0, Lg$a;->i:Lag;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 9

    :try_start_0
    iget-boolean v0, p0, Lg$a;->a:Z

    if-nez v0, :cond_1

    iget-boolean v0, p0, Lg$a;->b:Z

    if-eqz v0, :cond_0

    goto :goto_0

    :cond_0
    iget-object v0, p0, Lg$a;->g:Ln;

    new-instance v1, Lcom/amazon/identity/auth/device/AuthError;

    const-string v2, "WebView is not allowed for Authorization"

    sget-object v3, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_BAD_PARAM:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    invoke-direct {v1, v2, v3}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    invoke-interface {v0, v1}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    goto :goto_1

    :cond_1
    :goto_0
    iget-object v1, p0, Lg$a;->j:Lg;

    iget-object v2, p0, Lg$a;->c:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;

    iget-object v3, p0, Lg$a;->d:Landroid/content/Context;

    iget-object v4, p0, Lg$a;->e:Ljava/lang/String;

    iget-object v5, p0, Lg$a;->f:[Ljava/lang/String;

    iget-object v6, p0, Lg$a;->g:Ln;

    iget-object v7, p0, Lg$a;->h:Landroid/os/Bundle;

    iget-object v8, p0, Lg$a;->i:Lag;

    invoke-static/range {v1 .. v8}, Lg;->s(Lg;Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;Ljava/lang/String;[Ljava/lang/String;Ln;Landroid/os/Bundle;Lag;)V

    iget-object v0, p0, Lg$a;->d:Landroid/content/Context;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Ly1;->d(Landroid/content/Context;Z)V
    :try_end_0
    .catch Lcom/amazon/identity/auth/device/AuthError; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v0

    iget-object v1, p0, Lg$a;->g:Ln;

    invoke-interface {v1, v0}, Ln;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    :goto_1
    return-void
.end method

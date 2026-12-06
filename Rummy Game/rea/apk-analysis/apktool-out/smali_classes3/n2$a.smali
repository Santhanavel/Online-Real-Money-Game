.class final Ln2$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/amazon/identity/auth/device/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ln2;->f(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/c/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Landroid/os/Bundle;

.field final synthetic c:Lcom/amazon/identity/auth/device/c/a;

.field final synthetic d:Lag;


# direct methods
.method constructor <init>(Landroid/content/Context;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/c/a;Lag;)V
    .locals 0

    iput-object p1, p0, Ln2$a;->a:Landroid/content/Context;

    iput-object p2, p0, Ln2$a;->b:Landroid/os/Bundle;

    iput-object p3, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    iput-object p4, p0, Ln2$a;->d:Lag;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Ln2$a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public c(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 1

    iget-object v0, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    invoke-interface {v0, p1}, Lcom/amazon/identity/auth/device/c/a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 4

    sget-object v0, Lch$b;->a:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object p1, p0, Ln2$a;->a:Landroid/content/Context;

    invoke-static {p1}, Lw;->t(Landroid/content/Context;)Lw;

    move-result-object p1

    invoke-virtual {p1}, Lq;->a()I

    invoke-static {}, Ln2;->d()Ljava/lang/String;

    move-result-object p1

    const-string v0, "Not authorized for getProfile"

    invoke-static {p1, v0}, Lq1;->h(Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Ln2$a;->b:Landroid/os/Bundle;

    invoke-static {p1}, Ln2;->h(Landroid/os/Bundle;)Z

    move-result p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    new-instance v0, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v1, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_BAD_API_PARAM:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v2, "Profile request not valid for authorized scopes"

    invoke-direct {v0, v2, v1}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    invoke-interface {p1, v0}, Lcom/amazon/identity/auth/device/c/a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    goto :goto_0

    :cond_0
    iget-object p1, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    invoke-static {v1}, Ln2;->b(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/amazon/identity/auth/device/c/a;->d(Landroid/os/Bundle;)V

    :goto_0
    return-void

    :cond_1
    iget-object v0, p0, Ln2$a;->a:Landroid/content/Context;

    iget-object v2, p0, Ln2$a;->d:Lag;

    invoke-virtual {v2}, Lag;->l()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Ln2;->a(Landroid/content/Context;Ljava/lang/String;)Landroid/os/Bundle;

    move-result-object v0

    if-eqz v0, :cond_2

    invoke-static {}, Ln2;->d()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, Landroid/os/Bundle;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "Returning local profile information"

    invoke-static {p1, v2, v1}, Lq1;->b(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    iget-object p1, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    invoke-static {v0}, Ln2;->b(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/amazon/identity/auth/device/c/a;->d(Landroid/os/Bundle;)V

    return-void

    :cond_2
    :try_start_0
    iget-object v0, p0, Ln2$a;->a:Landroid/content/Context;

    iget-object v2, p0, Ln2$a;->b:Landroid/os/Bundle;

    iget-object v3, p0, Ln2$a;->d:Lag;

    invoke-static {v0, p1, v2, v3}, Ln2;->e(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Lag;)Lorg/json/JSONObject;

    move-result-object p1

    invoke-static {}, Ln2;->d()Ljava/lang/String;

    move-result-object v0

    const-string v2, "Returning remote profile information"

    invoke-static {v0, v2}, Lq1;->a(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    invoke-static {p1}, Ln2;->c(Lorg/json/JSONObject;)Landroid/os/Bundle;

    move-result-object v2

    invoke-static {v2}, Ln2;->b(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v2

    invoke-interface {v0, v2}, Lcom/amazon/identity/auth/device/c/a;->d(Landroid/os/Bundle;)V

    iget-object v0, p0, Ln2$a;->a:Landroid/content/Context;

    iget-object v2, p0, Ln2$a;->d:Lag;

    invoke-virtual {v2}, Lag;->l()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, p1}, Ln2;->g(Landroid/content/Context;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_2
    .catch Lcom/amazon/identity/auth/device/AuthError; {:try_start_0 .. :try_end_0} :catch_1
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto/16 :goto_3

    :catch_0
    move-exception p1

    invoke-static {}, Ln2;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Lorg/json/JSONException;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lq1;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v0, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    new-instance v1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p1}, Lorg/json/JSONException;->getMessage()Ljava/lang/String;

    move-result-object p1

    sget-object v2, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_JSON:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    invoke-direct {v1, p1, v2}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    goto :goto_2

    :catch_1
    move-exception p1

    sget-object v0, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_BAD_API_PARAM:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/AuthError;->m()Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/Enum;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-static {}, Ln2;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2}, Lq1;->h(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Ln2$a;->b:Landroid/os/Bundle;

    invoke-static {v0}, Ln2;->h(Landroid/os/Bundle;)Z

    move-result v0

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_3
    iget-object p1, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    invoke-static {v1}, Ln2;->b(Landroid/os/Bundle;)Landroid/os/Bundle;

    move-result-object v0

    invoke-interface {p1, v0}, Lcom/amazon/identity/auth/device/c/a;->d(Landroid/os/Bundle;)V

    goto :goto_3

    :cond_4
    sget-object v0, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_INVALID_TOKEN:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    invoke-virtual {p1}, Lcom/amazon/identity/auth/device/AuthError;->m()Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/Enum;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    invoke-static {}, Ln2;->d()Ljava/lang/String;

    move-result-object v0

    const-string v1, "Invalid token sent to the server. Cleaning up local state"

    invoke-static {v0, v1}, Lq1;->h(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, Ln2$a;->a:Landroid/content/Context;

    invoke-static {v0}, Lv;->f(Landroid/content/Context;)V

    goto :goto_1

    :cond_5
    invoke-static {}, Ln2;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Exception;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lq1;->h(Ljava/lang/String;Ljava/lang/String;)I

    :goto_1
    iget-object v0, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    invoke-interface {v0, p1}, Lcom/amazon/identity/auth/device/c/a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    goto :goto_3

    :catch_2
    move-exception p1

    invoke-static {}, Ln2;->d()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Lq1;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    iget-object v0, p0, Ln2$a;->c:Lcom/amazon/identity/auth/device/c/a;

    new-instance v1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p1}, Ljava/io/IOException;->getMessage()Ljava/lang/String;

    move-result-object p1

    sget-object v2, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_IO:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    invoke-direct {v1, p1, v2}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    :goto_2
    invoke-interface {v0, v1}, Lcom/amazon/identity/auth/device/c/a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    :goto_3
    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, Ln2$a;->d(Landroid/os/Bundle;)V

    return-void
.end method

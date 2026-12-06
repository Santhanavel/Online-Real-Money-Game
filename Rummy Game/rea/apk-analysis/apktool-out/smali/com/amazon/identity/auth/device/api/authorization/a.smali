.class public final Lcom/amazon/identity/auth/device/api/authorization/a;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field private static final a:Ljava/lang/String; = "com.amazon.identity.auth.device.api.authorization.a"

.field private static b:Ljava/lang/Boolean;


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public static a(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;)V
    .locals 12

    invoke-virtual {p0}, Lcom/amazon/identity/auth/device/b/c;->i()Landroid/content/Context;

    move-result-object v2

    sget-object v0, Lcom/amazon/identity/auth/device/api/authorization/a;->a:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, " calling authorize"

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    invoke-virtual {p0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->r()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    new-array v3, v1, [Ljava/lang/String;

    new-instance v4, Lorg/json/JSONObject;

    invoke-direct {v4}, Lorg/json/JSONObject;-><init>()V

    const/4 v5, 0x0

    :goto_0
    if-ge v5, v1, :cond_1

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/amazon/identity/auth/device/api/authorization/d;

    invoke-interface {v6}, Lcom/amazon/identity/auth/device/api/authorization/d;->getName()Ljava/lang/String;

    move-result-object v7

    aput-object v7, v3, v5

    invoke-interface {v6}, Lcom/amazon/identity/auth/device/api/authorization/d;->a()Lorg/json/JSONObject;

    move-result-object v8

    if-eqz v8, :cond_0

    :try_start_0
    invoke-interface {v6}, Lcom/amazon/identity/auth/device/api/authorization/d;->a()Lorg/json/JSONObject;

    move-result-object v8

    invoke-virtual {v4, v7, v8}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception v8

    sget-object v9, Lcom/amazon/identity/auth/device/api/authorization/a;->a:Ljava/lang/String;

    new-instance v10, Ljava/lang/StringBuilder;

    invoke-direct {v10}, Ljava/lang/StringBuilder;-><init>()V

    const-string v11, "Unable to serialize scope data for scope \""

    invoke-virtual {v10, v11}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v7, "\""

    invoke-virtual {v10, v7}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v10}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-interface {v6}, Lcom/amazon/identity/auth/device/api/authorization/d;->a()Lorg/json/JSONObject;

    move-result-object v6

    invoke-virtual {v6}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v6

    invoke-static {v9, v7, v6, v8}, Lq1;->c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)I

    :cond_0
    :goto_1
    add-int/lit8 v5, v5, 0x1

    goto :goto_0

    :cond_1
    new-instance v5, Landroid/os/Bundle;

    invoke-direct {v5}, Landroid/os/Bundle;-><init>()V

    invoke-virtual {v4}, Lorg/json/JSONObject;->length()I

    move-result v0

    if-lez v0, :cond_2

    sget-object v0, Lch$b;->q:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v4}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v0, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    invoke-virtual {p0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->q()Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$GrantType;

    move-result-object v0

    sget-object v1, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$GrantType;->AUTHORIZATION_CODE:Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest$GrantType;

    const/4 v4, 0x1

    if-ne v0, v1, :cond_3

    sget-object v0, Lch$b;->t:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v5, v0, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_3
    invoke-virtual {p0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->o()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_4

    sget-object v0, Lch$b;->r:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->o()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v0, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_4
    invoke-virtual {p0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->p()Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_5

    sget-object v0, Lch$b;->s:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p0}, Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;->p()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v5, v0, v1}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    sget-object v0, Lch$a;->b:Lch$a;

    iget-object v0, v0, Lch$a;->a:Ljava/lang/String;

    invoke-virtual {v5, v0, v4}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    invoke-static {v2}, Ll2;->h(Landroid/content/Context;)Ll2;

    move-result-object v0

    new-instance v6, Lcom/amazon/identity/auth/device/api/authorization/a$a;

    invoke-direct {v6, v2, p0}, Lcom/amazon/identity/auth/device/api/authorization/a$a;-><init>(Landroid/content/Context;Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;)V

    move-object v1, p0

    move-object v4, v5

    move-object v5, v6

    invoke-virtual/range {v0 .. v5}, Ll2;->g(Lcom/amazon/identity/auth/device/api/authorization/AuthorizeRequest;Landroid/content/Context;[Ljava/lang/String;Landroid/os/Bundle;Ln;)Ljava/util/concurrent/Future;

    return-void
.end method

.method public static b(Landroid/content/Context;)Lcom/amazon/identity/auth/device/api/authorization/Region;
    .locals 1

    invoke-static {p0}, Ll2;->h(Landroid/content/Context;)Ll2;

    move-result-object v0

    invoke-virtual {v0, p0}, Ll2;->b(Landroid/content/Context;)Lcom/amazon/identity/auth/device/api/authorization/Region;

    move-result-object p0

    return-object p0
.end method

.method public static c(Landroid/content/Context;)Z
    .locals 1

    sget-object v0, Lcom/amazon/identity/auth/device/api/authorization/a;->b:Ljava/lang/Boolean;

    if-nez v0, :cond_0

    invoke-static {p0}, Ly1;->f(Landroid/content/Context;)Z

    move-result p0

    invoke-static {p0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p0

    sput-object p0, Lcom/amazon/identity/auth/device/api/authorization/a;->b:Ljava/lang/Boolean;

    :cond_0
    sget-object p0, Lcom/amazon/identity/auth/device/api/authorization/a;->b:Ljava/lang/Boolean;

    invoke-virtual {p0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p0

    return p0
.end method

.method public static d(Landroid/content/Context;Lcom/amazon/identity/auth/device/api/authorization/Region;)V
    .locals 1

    invoke-static {p0}, Ll2;->h(Landroid/content/Context;)Ll2;

    move-result-object v0

    invoke-virtual {v0, p0, p1}, Ll2;->j(Landroid/content/Context;Lcom/amazon/identity/auth/device/api/authorization/Region;)V

    return-void
.end method

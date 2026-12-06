.class public abstract Lcom/amazon/identity/auth/device/api/authorization/b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/amazon/identity/auth/device/b/b;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lcom/amazon/identity/auth/device/b/b<",
        "Lcom/amazon/identity/auth/device/api/authorization/c;",
        "Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;",
        "Lcom/amazon/identity/auth/device/AuthError;",
        ">;"
    }
.end annotation


# static fields
.field private static final a:Ljava/lang/String; = "com.amazon.identity.auth.device.api.authorization.b"


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method public constructor <init>()V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static h(Landroid/content/Context;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/b/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/os/Bundle;",
            "Lcom/amazon/identity/auth/device/b/b<",
            "Lcom/amazon/identity/auth/device/api/authorization/c;",
            "Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;",
            "Lcom/amazon/identity/auth/device/AuthError;",
            ">;)V"
        }
    .end annotation

    sget-object v0, Lcom/amazon/identity/auth/device/api/authorization/b;->a:Ljava/lang/String;

    const-string v1, "Fetching User as part of authorize request"

    invoke-static {v0, v1}, Lq1;->i(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Lcom/amazon/identity/auth/device/api/authorization/b$b;

    invoke-direct {v0, p2, p1}, Lcom/amazon/identity/auth/device/api/authorization/b$b;-><init>(Lcom/amazon/identity/auth/device/b/b;Landroid/os/Bundle;)V

    invoke-static {p0, v0}, Lcom/amazon/identity/auth/device/api/authorization/User;->c(Landroid/content/Context;Lcom/amazon/identity/auth/device/a/a;)V

    return-void
.end method

.method static i(Landroid/content/Context;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/b/b;Z)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/os/Bundle;",
            "Lcom/amazon/identity/auth/device/b/b<",
            "Lcom/amazon/identity/auth/device/api/authorization/c;",
            "Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;",
            "Lcom/amazon/identity/auth/device/AuthError;",
            ">;Z)V"
        }
    .end annotation

    sget-object v0, Lch$b;->b:Lch$b;

    iget-object v0, v0, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_0

    if-eqz p3, :cond_0

    invoke-static {p0, p1, p2}, Lcom/amazon/identity/auth/device/api/authorization/b;->h(Landroid/content/Context;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/b/b;)V

    goto :goto_0

    :cond_0
    new-instance p0, Lcom/amazon/identity/auth/device/api/authorization/c;

    invoke-direct {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/c;-><init>(Landroid/os/Bundle;)V

    invoke-interface {p2, p0}, Lcom/amazon/identity/auth/device/b/b;->onSuccess(Ljava/lang/Object;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/b;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public abstract c(Lcom/amazon/identity/auth/device/AuthError;)V
.end method

.method public final e()Ljava/lang/String;
    .locals 1

    const-string v0, "com.amazon.identity.auth.device.authorization.request.authorize"

    return-object v0
.end method

.method public bridge synthetic f(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/b;->j(Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;)V

    return-void
.end method

.method public final g(Landroid/content/Context;Lcom/amazon/identity/auth/device/b/d;Landroid/net/Uri;)V
    .locals 2

    invoke-virtual {p2}, Lcom/amazon/identity/auth/device/b/d;->b()Landroid/os/Bundle;

    move-result-object p2

    const-string v0, "requestedScopes"

    invoke-virtual {p2, v0}, Landroid/os/Bundle;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    const-string v1, "shouldReturnUserData"

    invoke-virtual {p2, v1}, Landroid/os/Bundle;->getBoolean(Ljava/lang/String;)Z

    move-result p2

    new-instance v1, Lcom/amazon/identity/auth/device/api/authorization/b$a;

    invoke-direct {v1, p0, p1, p2}, Lcom/amazon/identity/auth/device/api/authorization/b$a;-><init>(Lcom/amazon/identity/auth/device/api/authorization/b;Landroid/content/Context;Z)V

    const/4 p2, 0x1

    invoke-static {p1, p3, v0, p2, v1}, Li2;->b(Landroid/content/Context;Landroid/net/Uri;[Ljava/lang/String;ZLn;)V

    return-void
.end method

.method public abstract j(Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;)V
.end method

.method public abstract k(Lcom/amazon/identity/auth/device/api/authorization/c;)V
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/api/authorization/c;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/b;->k(Lcom/amazon/identity/auth/device/api/authorization/c;)V

    return-void
.end method

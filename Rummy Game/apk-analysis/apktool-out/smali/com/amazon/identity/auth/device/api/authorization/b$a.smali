.class Lcom/amazon/identity/auth/device/api/authorization/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ln;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/amazon/identity/auth/device/api/authorization/b;->g(Landroid/content/Context;Lcom/amazon/identity/auth/device/b/d;Landroid/net/Uri;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Z

.field final synthetic c:Lcom/amazon/identity/auth/device/api/authorization/b;


# direct methods
.method constructor <init>(Lcom/amazon/identity/auth/device/api/authorization/b;Landroid/content/Context;Z)V
    .locals 0

    iput-object p1, p0, Lcom/amazon/identity/auth/device/api/authorization/b$a;->c:Lcom/amazon/identity/auth/device/api/authorization/b;

    iput-object p2, p0, Lcom/amazon/identity/auth/device/api/authorization/b$a;->a:Landroid/content/Context;

    iput-boolean p3, p0, Lcom/amazon/identity/auth/device/api/authorization/b$a;->b:Z

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Landroid/os/Bundle;)V
    .locals 2

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/b$a;->c:Lcom/amazon/identity/auth/device/api/authorization/b;

    new-instance v1, Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;

    invoke-direct {v1, p1}, Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;-><init>(Landroid/os/Bundle;)V

    invoke-virtual {v0, v1}, Lcom/amazon/identity/auth/device/api/authorization/b;->j(Lcom/amazon/identity/auth/device/api/authorization/AuthCancellation;)V

    return-void
.end method

.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/b$a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public c(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 1

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/b$a;->c:Lcom/amazon/identity/auth/device/api/authorization/b;

    invoke-virtual {v0, p1}, Lcom/amazon/identity/auth/device/api/authorization/b;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 3

    iget-object v0, p0, Lcom/amazon/identity/auth/device/api/authorization/b$a;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/amazon/identity/auth/device/api/authorization/b$a;->c:Lcom/amazon/identity/auth/device/api/authorization/b;

    iget-boolean v2, p0, Lcom/amazon/identity/auth/device/api/authorization/b$a;->b:Z

    invoke-static {v0, p1, v1, v2}, Lcom/amazon/identity/auth/device/api/authorization/b;->i(Landroid/content/Context;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/b/b;Z)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, Lcom/amazon/identity/auth/device/api/authorization/b$a;->d(Landroid/os/Bundle;)V

    return-void
.end method

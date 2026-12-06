.class Ll2$b;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll2;->f(Landroid/content/Context;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/c/a;)Ljava/util/concurrent/Future;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:La1;

.field final synthetic c:Landroid/os/Bundle;

.field final synthetic d:Ll2;


# direct methods
.method constructor <init>(Ll2;Landroid/content/Context;La1;Landroid/os/Bundle;)V
    .locals 0

    iput-object p1, p0, Ll2$b;->d:Ll2;

    iput-object p2, p0, Ll2$b;->a:Landroid/content/Context;

    iput-object p3, p0, Ll2$b;->b:La1;

    iput-object p4, p0, Ll2$b;->c:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    iget-object v0, p0, Ll2$b;->d:Ll2;

    iget-object v1, p0, Ll2$b;->a:Landroid/content/Context;

    invoke-virtual {v0, v1}, Ll2;->k(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_0

    iget-object v0, p0, Ll2$b;->b:La1;

    new-instance v1, Lcom/amazon/identity/auth/device/AuthError;

    sget-object v2, Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;->ERROR_ACCESS_DENIED:Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;

    const-string v3, "APIKey is invalid"

    invoke-direct {v1, v3, v2}, Lcom/amazon/identity/auth/device/AuthError;-><init>(Ljava/lang/String;Lcom/amazon/identity/auth/device/AuthError$ERROR_TYPE;)V

    invoke-virtual {v0, v1}, Lbz;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void

    :cond_0
    iget-object v0, p0, Ll2$b;->c:Landroid/os/Bundle;

    if-nez v0, :cond_1

    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    goto :goto_0

    :cond_1
    new-instance v0, Landroid/os/Bundle;

    iget-object v1, p0, Ll2$b;->c:Landroid/os/Bundle;

    invoke-direct {v0, v1}, Landroid/os/Bundle;-><init>(Landroid/os/Bundle;)V

    :goto_0
    sget-object v1, Lch$b;->u:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/os/Bundle;->containsKey(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_2

    sget-object v1, Lch$b;->u:Lch$b;

    iget-object v1, v1, Lch$b;->a:Ljava/lang/String;

    iget-object v2, p0, Ll2$b;->a:Landroid/content/Context;

    invoke-static {v2}, Lcom/amazon/identity/auth/device/api/authorization/a;->c(Landroid/content/Context;)Z

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putBoolean(Ljava/lang/String;Z)V

    :cond_2
    iget-object v1, p0, Ll2$b;->a:Landroid/content/Context;

    invoke-virtual {v1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ll2$b$a;

    invoke-direct {v3, p0}, Ll2$b$a;-><init>(Ll2$b;)V

    invoke-static {v1, v2, v0, v3}, Ln2;->f(Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;Lcom/amazon/identity/auth/device/c/a;)V

    return-void
.end method

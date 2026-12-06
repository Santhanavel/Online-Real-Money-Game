.class Ll2$b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lcom/amazon/identity/auth/device/c/a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Ll2$b;->run()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Ll2$b;


# direct methods
.method constructor <init>(Ll2$b;)V
    .locals 0

    iput-object p1, p0, Ll2$b$a;->a:Ll2$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public bridge synthetic b(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Lcom/amazon/identity/auth/device/AuthError;

    invoke-virtual {p0, p1}, Ll2$b$a;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public c(Lcom/amazon/identity/auth/device/AuthError;)V
    .locals 1

    iget-object v0, p0, Ll2$b$a;->a:Ll2$b;

    iget-object v0, v0, Ll2$b;->b:La1;

    invoke-virtual {v0, p1}, Lbz;->c(Lcom/amazon/identity/auth/device/AuthError;)V

    return-void
.end method

.method public d(Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Ll2$b$a;->a:Ll2$b;

    iget-object v0, v0, Ll2$b;->b:La1;

    invoke-virtual {v0, p1}, Lbz;->d(Landroid/os/Bundle;)V

    return-void
.end method

.method public bridge synthetic onSuccess(Ljava/lang/Object;)V
    .locals 0

    check-cast p1, Landroid/os/Bundle;

    invoke-virtual {p0, p1}, Ll2$b$a;->d(Landroid/os/Bundle;)V

    return-void
.end method

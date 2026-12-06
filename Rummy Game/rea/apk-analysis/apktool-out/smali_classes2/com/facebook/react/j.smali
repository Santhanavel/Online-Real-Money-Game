.class public Lcom/facebook/react/j;
.super Ljava/lang/Object;
.source "ReactDelegate.java"


# instance fields
.field private final a:Landroid/app/Activity;

.field private b:Lcom/facebook/react/s;

.field private c:Landroid/os/Bundle;

.field private d:Lcom/facebook/react/devsupport/d;

.field private e:Lcom/facebook/react/n;


# direct methods
.method public constructor <init>(Landroid/app/Activity;Lcom/facebook/react/n;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/facebook/react/j;->a:Landroid/app/Activity;

    .line 3
    iput-object p4, p0, Lcom/facebook/react/j;->c:Landroid/os/Bundle;

    .line 4
    new-instance p1, Lcom/facebook/react/devsupport/d;

    invoke-direct {p1}, Lcom/facebook/react/devsupport/d;-><init>()V

    iput-object p1, p0, Lcom/facebook/react/j;->d:Lcom/facebook/react/devsupport/d;

    .line 5
    iput-object p2, p0, Lcom/facebook/react/j;->e:Lcom/facebook/react/n;

    return-void
.end method

.method private c()Lcom/facebook/react/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/j;->e:Lcom/facebook/react/n;

    return-object v0
.end method


# virtual methods
.method protected abstract a()Lcom/facebook/react/s;
.end method

.method public b()Lcom/facebook/react/k;
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    return-object v0
.end method

.method public d()Lcom/facebook/react/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/j;->b:Lcom/facebook/react/s;

    return-object v0
.end method

.method public e(Ljava/lang/String;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/j;->b:Lcom/facebook/react/s;

    if-nez v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/j;->a()Lcom/facebook/react/s;

    move-result-object v0

    iput-object v0, p0, Lcom/facebook/react/j;->b:Lcom/facebook/react/s;

    .line 3
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v1

    invoke-virtual {v1}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v1

    iget-object v2, p0, Lcom/facebook/react/j;->c:Landroid/os/Bundle;

    .line 4
    invoke-virtual {v0, v1, p1, v2}, Lcom/facebook/react/s;->m(Lcom/facebook/react/k;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void

    .line 5
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Cannot loadApp while app is already running."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public f(IILandroid/content/Intent;Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->hasInstance()Z

    move-result v0

    if-eqz v0, :cond_0

    if-eqz p4, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object p4

    .line 3
    invoke-virtual {p4}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object p4

    iget-object v0, p0, Lcom/facebook/react/j;->a:Landroid/app/Activity;

    .line 4
    invoke-virtual {p4, v0, p1, p2, p3}, Lcom/facebook/react/k;->K(Landroid/app/Activity;IILandroid/content/Intent;)V

    :cond_0
    return-void
.end method

.method public g()Z
    .locals 1

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->hasInstance()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/k;->L()V

    const/4 v0, 0x1

    return v0

    :cond_0
    const/4 v0, 0x0

    return v0
.end method

.method public h()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/j;->b:Lcom/facebook/react/s;

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0}, Lcom/facebook/react/s;->o()V

    const/4 v0, 0x0

    .line 3
    iput-object v0, p0, Lcom/facebook/react/j;->b:Lcom/facebook/react/s;

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->hasInstance()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/react/j;->a:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Lcom/facebook/react/k;->N(Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public i()V
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->hasInstance()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/react/j;->a:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Lcom/facebook/react/k;->P(Landroid/app/Activity;)V

    :cond_0
    return-void
.end method

.method public j()V
    .locals 3

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->hasInstance()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v0, p0, Lcom/facebook/react/j;->a:Landroid/app/Activity;

    instance-of v0, v0, Lcom/facebook/react/modules/core/b;

    if-eqz v0, :cond_0

    .line 3
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object v0

    .line 4
    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/react/j;->a:Landroid/app/Activity;

    move-object v2, v1

    check-cast v2, Lcom/facebook/react/modules/core/b;

    .line 5
    invoke-virtual {v0, v1, v2}, Lcom/facebook/react/k;->R(Landroid/app/Activity;Lcom/facebook/react/modules/core/b;)V

    goto :goto_0

    .line 6
    :cond_0
    new-instance v0, Ljava/lang/ClassCastException;

    const-string v1, "Host Activity does not implement DefaultHardwareBackBtnHandler"

    invoke-direct {v0, v1}, Ljava/lang/ClassCastException;-><init>(Ljava/lang/String;)V

    throw v0

    :cond_1
    :goto_0
    return-void
.end method

.method public k(ILandroid/view/KeyEvent;)Z
    .locals 2

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object p2

    invoke-virtual {p2}, Lcom/facebook/react/n;->hasInstance()Z

    move-result p2

    if-eqz p2, :cond_1

    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object p2

    invoke-virtual {p2}, Lcom/facebook/react/n;->getUseDeveloperSupport()Z

    move-result p2

    if-eqz p2, :cond_1

    const/16 p2, 0x52

    const/4 v0, 0x1

    if-ne p1, p2, :cond_0

    .line 2
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/react/k;->e0()V

    return v0

    .line 3
    :cond_0
    iget-object p2, p0, Lcom/facebook/react/j;->d:Lcom/facebook/react/devsupport/d;

    .line 4
    invoke-static {p2}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast p2, Lcom/facebook/react/devsupport/d;

    iget-object v1, p0, Lcom/facebook/react/j;->a:Landroid/app/Activity;

    .line 5
    invoke-virtual {v1}, Landroid/app/Activity;->getCurrentFocus()Landroid/view/View;

    move-result-object v1

    invoke-virtual {p2, p1, v1}, Lcom/facebook/react/devsupport/d;->b(ILandroid/view/View;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 6
    invoke-direct {p0}, Lcom/facebook/react/j;->c()Lcom/facebook/react/n;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/react/k;->z()Lcom/facebook/react/devsupport/interfaces/d;

    move-result-object p1

    invoke-interface {p1}, Lcom/facebook/react/devsupport/interfaces/d;->i()V

    return v0

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

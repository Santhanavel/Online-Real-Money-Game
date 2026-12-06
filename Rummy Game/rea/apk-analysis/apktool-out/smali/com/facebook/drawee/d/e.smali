.class public Lcom/facebook/drawee/d/e;
.super Lcom/facebook/drawee/d/d;
.source "SimpleDraweeView.java"


# instance fields
.field private a:Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;


# direct methods
.method public static a(Lp1/b/d/c/n;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lp1/b/d/c/n<",
            "+",
            "Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;",
            ">;)V"
        }
    .end annotation

    return-void
.end method


# virtual methods
.method public b(ILjava/lang/Object;)V
    .locals 0

    .line 1
    invoke-static {p1}, Lcom/facebook/common/util/d;->d(I)Landroid/net/Uri;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, Lcom/facebook/drawee/d/e;->c(Landroid/net/Uri;Ljava/lang/Object;)V

    return-void
.end method

.method public c(Landroid/net/Uri;Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/e;->a:Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    .line 2
    invoke-virtual {v0, p2}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->A(Ljava/lang/Object;)Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    .line 3
    invoke-interface {v0, p1}, Lcom/facebook/drawee/c/d;->a(Landroid/net/Uri;)Lcom/facebook/drawee/c/d;

    move-result-object p1

    .line 4
    invoke-virtual {p0}, Lcom/facebook/drawee/d/c;->getController()Lcom/facebook/drawee/c/a;

    move-result-object p2

    invoke-interface {p1, p2}, Lcom/facebook/drawee/c/d;->b(Lcom/facebook/drawee/c/a;)Lcom/facebook/drawee/c/d;

    .line 5
    invoke-interface {p1}, Lcom/facebook/drawee/c/d;->F()Lcom/facebook/drawee/c/a;

    move-result-object p1

    .line 6
    invoke-virtual {p0, p1}, Lcom/facebook/drawee/d/c;->setController(Lcom/facebook/drawee/c/a;)V

    return-void
.end method

.method public d(Ljava/lang/String;Ljava/lang/Object;)V
    .locals 0

    if-eqz p1, :cond_0

    .line 1
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    goto :goto_0

    :cond_0
    const/4 p1, 0x0

    .line 2
    :goto_0
    invoke-virtual {p0, p1, p2}, Lcom/facebook/drawee/d/e;->c(Landroid/net/Uri;Ljava/lang/Object;)V

    return-void
.end method

.method protected getControllerBuilder()Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/e;->a:Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    return-object v0
.end method

.method public setActualImageResource(I)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/facebook/drawee/d/e;->b(ILjava/lang/Object;)V

    return-void
.end method

.method public setImageRequest(Lcom/facebook/imagepipeline/request/ImageRequest;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/drawee/d/e;->a:Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    .line 2
    invoke-virtual {v0, p1}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->C(Ljava/lang/Object;)Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    invoke-virtual {p0}, Lcom/facebook/drawee/d/c;->getController()Lcom/facebook/drawee/c/a;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->E(Lcom/facebook/drawee/c/a;)Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;

    invoke-virtual {v0}, Lcom/facebook/drawee/controller/AbstractDraweeControllerBuilder;->c()Lcom/facebook/drawee/controller/a;

    move-result-object p1

    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/drawee/d/c;->setController(Lcom/facebook/drawee/c/a;)V

    return-void
.end method

.method public setImageResource(I)V
    .locals 0

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/drawee/d/c;->setImageResource(I)V

    return-void
.end method

.method public setImageURI(Landroid/net/Uri;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-virtual {p0, p1, v0}, Lcom/facebook/drawee/d/e;->c(Landroid/net/Uri;Ljava/lang/Object;)V

    return-void
.end method

.method public setImageURI(Ljava/lang/String;)V
    .locals 1

    const/4 v0, 0x0

    .line 2
    invoke-virtual {p0, p1, v0}, Lcom/facebook/drawee/d/e;->d(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

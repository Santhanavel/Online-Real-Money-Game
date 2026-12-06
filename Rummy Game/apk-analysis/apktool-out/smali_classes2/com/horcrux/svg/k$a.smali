.class Lcom/horcrux/svg/k$a;
.super Lcom/facebook/imagepipeline/d/b;
.source "ImageView.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/horcrux/svg/k;->d(Lcom/facebook/imagepipeline/c/h;Lcom/facebook/imagepipeline/request/ImageRequest;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/horcrux/svg/k;


# direct methods
.method constructor <init>(Lcom/horcrux/svg/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/horcrux/svg/k$a;->a:Lcom/horcrux/svg/k;

    invoke-direct {p0}, Lcom/facebook/imagepipeline/d/b;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Lcom/facebook/datasource/b;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/horcrux/svg/k$a;->a:Lcom/horcrux/svg/k;

    invoke-static {v0}, Lcom/horcrux/svg/k;->a(Lcom/horcrux/svg/k;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2
    invoke-interface {p1}, Lcom/facebook/datasource/b;->b()Ljava/lang/Throwable;

    move-result-object p1

    new-array v0, v1, [Ljava/lang/Object;

    const-string v1, "ReactNative"

    const-string v2, "RNSVG: fetchDecodedImage failed!"

    invoke-static {v1, p1, v2, v0}, Lp1/b/d/d/a;->I(Ljava/lang/String;Ljava/lang/Throwable;Ljava/lang/String;[Ljava/lang/Object;)V

    return-void
.end method

.method public g(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/horcrux/svg/k$a;->a:Lcom/horcrux/svg/k;

    invoke-static {p1}, Lcom/horcrux/svg/k;->a(Lcom/horcrux/svg/k;)Ljava/util/concurrent/atomic/AtomicBoolean;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->set(Z)V

    .line 2
    iget-object p1, p0, Lcom/horcrux/svg/k$a;->a:Lcom/horcrux/svg/k;

    invoke-virtual {p1}, Lcom/horcrux/svg/VirtualView;->getSvgView()Lcom/horcrux/svg/SvgView;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    invoke-virtual {p1}, Lcom/horcrux/svg/SvgView;->invalidate()V

    :cond_0
    return-void
.end method

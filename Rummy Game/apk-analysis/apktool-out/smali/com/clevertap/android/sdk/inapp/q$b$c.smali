.class Lcom/clevertap/android/sdk/inapp/q$b$c;
.super Ljava/lang/Object;
.source "CTInAppNativeHalfInterstitialImageFragment.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inapp/q$b;->onGlobalLayout()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/inapp/q$b;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inapp/q$b;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/q$b$c;->a:Lcom/clevertap/android/sdk/inapp/q$b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/q$b$c;->a:Lcom/clevertap/android/sdk/inapp/q$b;

    iget-object v0, v0, Lcom/clevertap/android/sdk/inapp/q$b;->a:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-virtual {v0}, Landroid/widget/ImageView;->getMeasuredWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b$c;->a:Lcom/clevertap/android/sdk/inapp/q$b;

    iget-object v2, v1, Lcom/clevertap/android/sdk/inapp/q$b;->a:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    iget-object v1, v1, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/RelativeLayout;->getRight()I

    move-result v1

    sub-int/2addr v1, v0

    int-to-float v1, v1

    invoke-virtual {v2, v1}, Landroid/widget/ImageView;->setX(F)V

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b$c;->a:Lcom/clevertap/android/sdk/inapp/q$b;

    iget-object v2, v1, Lcom/clevertap/android/sdk/inapp/q$b;->a:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    iget-object v1, v1, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/RelativeLayout;->getTop()I

    move-result v1

    sub-int/2addr v1, v0

    int-to-float v0, v1

    invoke-virtual {v2, v0}, Landroid/widget/ImageView;->setY(F)V

    return-void
.end method

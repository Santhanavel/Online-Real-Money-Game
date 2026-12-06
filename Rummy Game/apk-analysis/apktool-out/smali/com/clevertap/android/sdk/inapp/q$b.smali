.class Lcom/clevertap/android/sdk/inapp/q$b;
.super Ljava/lang/Object;
.source "CTInAppNativeHalfInterstitialImageFragment.java"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inapp/q;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/customviews/CloseImageView;

.field final synthetic b:Lcom/clevertap/android/sdk/inapp/q;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inapp/q;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inapp/q$b;->a:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    iget-object v1, v1, Lcom/clevertap/android/sdk/inapp/a;->e:Lcom/clevertap/android/sdk/inapp/u;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inapp/u;->R()Z

    move-result v1

    const/16 v2, 0x11

    const v3, 0x3fa66666    # 1.3f

    if-eqz v1, :cond_1

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inapp/b;->p()Z

    move-result v1

    if-nez v1, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/RelativeLayout;->getMeasuredHeight()I

    move-result v1

    int-to-float v1, v1

    mul-float v1, v1, v3

    float-to-int v1, v1

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 5
    iput v2, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 6
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 7
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/clevertap/android/sdk/inapp/q$b$c;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/inapp/q$b$c;-><init>(Lcom/clevertap/android/sdk/inapp/q$b;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto/16 :goto_1

    .line 8
    :cond_1
    :goto_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inapp/b;->p()Z

    move-result v1

    if-eqz v1, :cond_2

    .line 9
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    const/16 v4, 0x8c

    invoke-virtual {v1, v4}, Lcom/clevertap/android/sdk/inapp/a;->l(I)I

    move-result v1

    iget-object v5, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    const/16 v6, 0x64

    invoke-virtual {v5, v6}, Lcom/clevertap/android/sdk/inapp/a;->l(I)I

    move-result v5

    iget-object v7, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    .line 10
    invoke-virtual {v7, v4}, Lcom/clevertap/android/sdk/inapp/a;->l(I)I

    move-result v4

    iget-object v7, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-virtual {v7, v6}, Lcom/clevertap/android/sdk/inapp/a;->l(I)I

    move-result v6

    .line 11
    invoke-virtual {v0, v1, v5, v4, v6}, Landroid/widget/FrameLayout$LayoutParams;->setMargins(IIII)V

    .line 12
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/RelativeLayout;->getMeasuredHeight()I

    move-result v1

    iget-object v4, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    const/16 v5, 0x82

    invoke-virtual {v4, v5}, Lcom/clevertap/android/sdk/inapp/a;->l(I)I

    move-result v4

    sub-int/2addr v1, v4

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->height:I

    int-to-float v1, v1

    mul-float v1, v1, v3

    float-to-int v1, v1

    .line 13
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->width:I

    .line 14
    iput v2, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 15
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 16
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/clevertap/android/sdk/inapp/q$b$a;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/inapp/q$b$a;-><init>(Lcom/clevertap/android/sdk/inapp/q$b;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    goto :goto_1

    .line 17
    :cond_2
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v1

    invoke-virtual {v1}, Landroid/widget/RelativeLayout;->getMeasuredHeight()I

    move-result v1

    int-to-float v1, v1

    mul-float v1, v1, v3

    float-to-int v1, v1

    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->width:I

    const/4 v1, 0x1

    .line 18
    iput v1, v0, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    .line 19
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v1

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    .line 20
    new-instance v0, Landroid/os/Handler;

    invoke-direct {v0}, Landroid/os/Handler;-><init>()V

    new-instance v1, Lcom/clevertap/android/sdk/inapp/q$b$b;

    invoke-direct {v1, p0}, Lcom/clevertap/android/sdk/inapp/q$b$b;-><init>(Lcom/clevertap/android/sdk/inapp/q$b;)V

    invoke-virtual {v0, v1}, Landroid/os/Handler;->post(Ljava/lang/Runnable;)Z

    .line 21
    :goto_1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/q$b;->b:Lcom/clevertap/android/sdk/inapp/q;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/q;->y(Lcom/clevertap/android/sdk/inapp/q;)Landroid/widget/RelativeLayout;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    return-void
.end method

.class Lcom/clevertap/android/sdk/inapp/s$a;
.super Ljava/lang/Object;
.source "CTInAppNativeInterstitialFragment.java"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inapp/s;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/widget/FrameLayout;

.field final synthetic b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

.field final synthetic c:Lcom/clevertap/android/sdk/inapp/s;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inapp/s;Landroid/widget/FrameLayout;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$a;->c:Lcom/clevertap/android/sdk/inapp/s;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inapp/s$a;->a:Landroid/widget/FrameLayout;

    iput-object p3, p0, Lcom/clevertap/android/sdk/inapp/s$a;->b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/s$a;->a:Landroid/widget/FrameLayout;

    sget v1, Lcom/clevertap/android/sdk/R$id;->interstitial_relative_layout:I

    .line 2
    invoke-virtual {v0, v1}, Landroid/widget/FrameLayout;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    .line 3
    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    check-cast v1, Landroid/widget/FrameLayout$LayoutParams;

    .line 4
    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/s$a;->c:Lcom/clevertap/android/sdk/inapp/s;

    iget-object v2, v2, Lcom/clevertap/android/sdk/inapp/a;->e:Lcom/clevertap/android/sdk/inapp/u;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inapp/u;->R()Z

    move-result v2

    if-eqz v2, :cond_0

    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/s$a;->c:Lcom/clevertap/android/sdk/inapp/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inapp/b;->p()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 5
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/s$a;->c:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/s;->A(Lcom/clevertap/android/sdk/inapp/s;)Landroid/widget/RelativeLayout;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/s$a;->a:Landroid/widget/FrameLayout;

    iget-object v4, p0, Lcom/clevertap/android/sdk/inapp/s$a;->b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-virtual {v0, v2, v1, v3, v4}, Lcom/clevertap/android/sdk/inapp/b;->u(Landroid/widget/RelativeLayout;Landroid/widget/FrameLayout$LayoutParams;Landroid/widget/FrameLayout;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V

    goto :goto_0

    .line 6
    :cond_0
    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/s$a;->c:Lcom/clevertap/android/sdk/inapp/s;

    invoke-virtual {v2}, Lcom/clevertap/android/sdk/inapp/b;->p()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 7
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/s$a;->c:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/s;->A(Lcom/clevertap/android/sdk/inapp/s;)Landroid/widget/RelativeLayout;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/s$a;->a:Landroid/widget/FrameLayout;

    iget-object v4, p0, Lcom/clevertap/android/sdk/inapp/s$a;->b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-virtual {v0, v2, v1, v3, v4}, Lcom/clevertap/android/sdk/inapp/b;->t(Landroid/widget/RelativeLayout;Landroid/widget/FrameLayout$LayoutParams;Landroid/widget/FrameLayout;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V

    goto :goto_0

    .line 8
    :cond_1
    iget-object v2, p0, Lcom/clevertap/android/sdk/inapp/s$a;->c:Lcom/clevertap/android/sdk/inapp/s;

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/s$a;->b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-virtual {v2, v0, v1, v3}, Lcom/clevertap/android/sdk/inapp/b;->s(Landroid/widget/RelativeLayout;Landroid/widget/FrameLayout$LayoutParams;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V

    .line 9
    :goto_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/s$a;->c:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/s;->A(Lcom/clevertap/android/sdk/inapp/s;)Landroid/widget/RelativeLayout;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    return-void
.end method

.class Lcom/clevertap/android/sdk/inapp/t$a;
.super Ljava/lang/Object;
.source "CTInAppNativeInterstitialImageFragment.java"

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inapp/t;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/widget/FrameLayout;

.field final synthetic b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

.field final synthetic c:Lcom/clevertap/android/sdk/inapp/t;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inapp/t;Landroid/widget/FrameLayout;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    iput-object p2, p0, Lcom/clevertap/android/sdk/inapp/t$a;->a:Landroid/widget/FrameLayout;

    iput-object p3, p0, Lcom/clevertap/android/sdk/inapp/t$a;->b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onGlobalLayout()V
    .locals 5

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/t;->y(Lcom/clevertap/android/sdk/inapp/t;)Landroid/widget/RelativeLayout;

    move-result-object v0

    .line 2
    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout$LayoutParams;

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    iget-object v1, v1, Lcom/clevertap/android/sdk/inapp/a;->e:Lcom/clevertap/android/sdk/inapp/u;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inapp/u;->R()Z

    move-result v1

    if-eqz v1, :cond_0

    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inapp/b;->p()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/t;->y(Lcom/clevertap/android/sdk/inapp/t;)Landroid/widget/RelativeLayout;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/t$a;->a:Landroid/widget/FrameLayout;

    iget-object v4, p0, Lcom/clevertap/android/sdk/inapp/t$a;->b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-virtual {v1, v2, v0, v3, v4}, Lcom/clevertap/android/sdk/inapp/b;->u(Landroid/widget/RelativeLayout;Landroid/widget/FrameLayout$LayoutParams;Landroid/widget/FrameLayout;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    invoke-virtual {v1}, Lcom/clevertap/android/sdk/inapp/b;->p()Z

    move-result v1

    if-eqz v1, :cond_1

    .line 6
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/t;->y(Lcom/clevertap/android/sdk/inapp/t;)Landroid/widget/RelativeLayout;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/t$a;->a:Landroid/widget/FrameLayout;

    iget-object v4, p0, Lcom/clevertap/android/sdk/inapp/t$a;->b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-virtual {v1, v2, v0, v3, v4}, Lcom/clevertap/android/sdk/inapp/b;->t(Landroid/widget/RelativeLayout;Landroid/widget/FrameLayout$LayoutParams;Landroid/widget/FrameLayout;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V

    goto :goto_0

    .line 7
    :cond_1
    iget-object v1, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    invoke-static {v1}, Lcom/clevertap/android/sdk/inapp/t;->y(Lcom/clevertap/android/sdk/inapp/t;)Landroid/widget/RelativeLayout;

    move-result-object v2

    iget-object v3, p0, Lcom/clevertap/android/sdk/inapp/t$a;->b:Lcom/clevertap/android/sdk/customviews/CloseImageView;

    invoke-virtual {v1, v2, v0, v3}, Lcom/clevertap/android/sdk/inapp/b;->s(Landroid/widget/RelativeLayout;Landroid/widget/FrameLayout$LayoutParams;Lcom/clevertap/android/sdk/customviews/CloseImageView;)V

    .line 8
    :goto_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/t$a;->c:Lcom/clevertap/android/sdk/inapp/t;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/t;->y(Lcom/clevertap/android/sdk/inapp/t;)Landroid/widget/RelativeLayout;

    move-result-object v0

    invoke-virtual {v0}, Landroid/widget/RelativeLayout;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    return-void
.end method

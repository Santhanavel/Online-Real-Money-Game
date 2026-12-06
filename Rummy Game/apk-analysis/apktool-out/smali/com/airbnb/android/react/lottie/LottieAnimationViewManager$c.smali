.class Lcom/airbnb/android/react/lottie/LottieAnimationViewManager$c;
.super Ljava/lang/Object;
.source "LottieAnimationViewManager.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;->receiveCommand(Lcom/airbnb/lottie/d;ILcom/facebook/react/bridge/ReadableArray;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/airbnb/lottie/d;


# direct methods
.method constructor <init>(Lcom/airbnb/android/react/lottie/LottieAnimationViewManager;Lcom/airbnb/lottie/d;)V
    .locals 0

    .line 1
    iput-object p2, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager$c;->a:Lcom/airbnb/lottie/d;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager$c;->a:Lcom/airbnb/lottie/d;

    invoke-static {v0}, Landroidx/core/view/w;->T(Landroid/view/View;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager$c;->a:Lcom/airbnb/lottie/d;

    invoke-virtual {v0}, Lcom/airbnb/lottie/d;->h()V

    .line 3
    iget-object v0, p0, Lcom/airbnb/android/react/lottie/LottieAnimationViewManager$c;->a:Lcom/airbnb/lottie/d;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Lcom/airbnb/lottie/d;->setProgress(F)V

    :cond_0
    return-void
.end method

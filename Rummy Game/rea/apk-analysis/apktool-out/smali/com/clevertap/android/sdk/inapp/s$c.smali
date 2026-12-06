.class Lcom/clevertap/android/sdk/inapp/s$c;
.super Ljava/lang/Object;
.source "CTInAppNativeInterstitialFragment.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inapp/s;->onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/inapp/s;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inapp/s;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$c;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$c;->a:Lcom/clevertap/android/sdk/inapp/s;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/clevertap/android/sdk/inapp/a;->g(Landroid/os/Bundle;)V

    .line 2
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$c;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {p1}, Lcom/clevertap/android/sdk/inapp/s;->B(Lcom/clevertap/android/sdk/inapp/s;)Lcom/clevertap/android/sdk/gif/GifImageView;

    move-result-object p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$c;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {p1}, Lcom/clevertap/android/sdk/inapp/s;->B(Lcom/clevertap/android/sdk/inapp/s;)Lcom/clevertap/android/sdk/gif/GifImageView;

    move-result-object p1

    invoke-virtual {p1}, Lcom/clevertap/android/sdk/gif/GifImageView;->i()V

    .line 4
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$c;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-virtual {p1}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    invoke-virtual {p1}, Landroid/app/Activity;->finish()V

    return-void
.end method

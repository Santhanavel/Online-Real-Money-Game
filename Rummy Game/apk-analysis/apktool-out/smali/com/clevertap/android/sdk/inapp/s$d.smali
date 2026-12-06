.class Lcom/clevertap/android/sdk/inapp/s$d;
.super Landroid/app/Dialog;
.source "CTInAppNativeInterstitialFragment.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inapp/s;->H()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/clevertap/android/sdk/inapp/s;


# direct methods
.method constructor <init>(Lcom/clevertap/android/sdk/inapp/s;Landroid/content/Context;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$d;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-direct {p0, p2, p3}, Landroid/app/Dialog;-><init>(Landroid/content/Context;I)V

    return-void
.end method


# virtual methods
.method public onBackPressed()V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/s$d;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/s;->C(Lcom/clevertap/android/sdk/inapp/s;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/inapp/s$d;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {v0}, Lcom/clevertap/android/sdk/inapp/s;->D(Lcom/clevertap/android/sdk/inapp/s;)V

    .line 3
    :cond_0
    invoke-super {p0}, Landroid/app/Dialog;->onBackPressed()V

    return-void
.end method

.class Lcom/clevertap/android/sdk/inapp/s$e;
.super Ljava/lang/Object;
.source "CTInAppNativeInterstitialFragment.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/inapp/s;->K()V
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
    iput-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$e;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$e;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {p1}, Lcom/clevertap/android/sdk/inapp/s;->C(Lcom/clevertap/android/sdk/inapp/s;)Z

    move-result p1

    if-nez p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$e;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {p1}, Lcom/clevertap/android/sdk/inapp/s;->E(Lcom/clevertap/android/sdk/inapp/s;)V

    goto :goto_0

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/clevertap/android/sdk/inapp/s$e;->a:Lcom/clevertap/android/sdk/inapp/s;

    invoke-static {p1}, Lcom/clevertap/android/sdk/inapp/s;->D(Lcom/clevertap/android/sdk/inapp/s;)V

    :goto_0
    return-void
.end method

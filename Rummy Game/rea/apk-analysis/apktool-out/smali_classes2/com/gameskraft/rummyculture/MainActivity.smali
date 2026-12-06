.class public Lcom/gameskraft/rummyculture/MainActivity;
.super Lcom/facebook/react/ReactActivity;
.source "MainActivity.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/gameskraft/rummyculture/MainActivity$IntentReciever;
    }
.end annotation


# static fields
.field public static mainActivityRef:Landroid/app/Activity;

.field public static reactContext:Lcom/facebook/react/bridge/ReactContext;


# direct methods
.method public constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/ReactActivity;-><init>()V

    return-void
.end method

.method private hideNavigationBar()V
    .locals 2

    .line 1
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x1002

    invoke-virtual {v0, v1}, Landroid/view/View;->setSystemUiVisibility(I)V

    return-void
.end method


# virtual methods
.method protected createReactActivityDelegate()Lcom/facebook/react/g;
    .locals 2

    .line 1
    new-instance v0, Lcom/gameskraft/rummyculture/MainActivity$IntentReciever;

    invoke-virtual {p0}, Lcom/gameskraft/rummyculture/MainActivity;->getMainComponentName()Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, p0, p0, v1}, Lcom/gameskraft/rummyculture/MainActivity$IntentReciever;-><init>(Lcom/gameskraft/rummyculture/MainActivity;Landroid/app/Activity;Ljava/lang/String;)V

    return-object v0
.end method

.method protected getMainComponentName()Ljava/lang/String;
    .locals 1

    const-string v0, "RummyCultureApp"

    return-object v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    const/4 p1, 0x0

    .line 1
    invoke-super {p0, p1}, Lcom/facebook/react/ReactActivity;->onCreate(Landroid/os/Bundle;)V

    .line 2
    invoke-virtual {p0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    const/16 v0, 0x10

    invoke-virtual {p1, v0}, Landroid/view/View;->setSystemUiVisibility(I)V

    const/4 p1, 0x1

    .line 3
    invoke-virtual {p0, p1}, Landroid/app/Activity;->setRequestedOrientation(I)V

    .line 4
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object p1

    invoke-static {p1}, Lcom/clevertap/react/CleverTapModule;->setInitialUri(Landroid/net/Uri;)V

    const-string p1, "NOTCH => "

    const-string v0, "onCreate"

    .line 5
    invoke-static {p1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 6
    invoke-virtual {p0}, Lcom/facebook/react/ReactActivity;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object p1

    .line 7
    new-instance v0, Lcom/gameskraft/rummyculture/MainActivity$1;

    invoke-direct {v0, p0}, Lcom/gameskraft/rummyculture/MainActivity$1;-><init>(Lcom/gameskraft/rummyculture/MainActivity;)V

    invoke-virtual {p1, v0}, Lcom/facebook/react/k;->m(Lcom/facebook/react/k$l;)V

    .line 8
    sput-object p0, Lcom/gameskraft/rummyculture/MainActivity;->mainActivityRef:Landroid/app/Activity;

    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 0

    .line 1
    invoke-super {p0, p1, p2, p3}, Lcom/facebook/react/ReactActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    .line 2
    invoke-static {p1, p2, p3}, Lin/juspay/hypersdkreact/HyperSdkReactModule;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    return-void
.end method

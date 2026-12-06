.class public Lcom/gameskraft/rummyculture/MainApplication;
.super Landroid/app/Application;
.source "MainApplication.java"

# interfaces
.implements Lcom/facebook/react/i;


# instance fields
.field private final mReactNativeHost:Lcom/facebook/react/n;


# direct methods
.method public constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Landroid/app/Application;-><init>()V

    .line 2
    new-instance v0, Lcom/gameskraft/rummyculture/MainApplication$1;

    invoke-direct {v0, p0, p0}, Lcom/gameskraft/rummyculture/MainApplication$1;-><init>(Lcom/gameskraft/rummyculture/MainApplication;Landroid/app/Application;)V

    iput-object v0, p0, Lcom/gameskraft/rummyculture/MainApplication;->mReactNativeHost:Lcom/facebook/react/n;

    return-void
.end method

.method private static initializeFlipper(Landroid/content/Context;Lcom/facebook/react/k;)V
    .locals 0

    return-void
.end method


# virtual methods
.method public getReactNativeHost()Lcom/facebook/react/n;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MainApplication;->mReactNativeHost:Lcom/facebook/react/n;

    return-object v0
.end method

.method public onCreate()V
    .locals 1

    .line 1
    invoke-static {p0}, Lcom/clevertap/android/sdk/b;->a(Landroid/app/Application;)V

    .line 2
    invoke-super {p0}, Landroid/app/Application;->onCreate()V

    const/4 v0, 0x0

    .line 3
    invoke-static {p0, v0}, Lcom/facebook/soloader/SoLoader;->f(Landroid/content/Context;Z)V

    .line 4
    invoke-virtual {p0}, Lcom/gameskraft/rummyculture/MainApplication;->getReactNativeHost()Lcom/facebook/react/n;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/n;->getReactInstanceManager()Lcom/facebook/react/k;

    move-result-object v0

    invoke-static {p0, v0}, Lcom/gameskraft/rummyculture/MainApplication;->initializeFlipper(Landroid/content/Context;Lcom/facebook/react/k;)V

    return-void
.end method

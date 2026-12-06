.class Lcom/gameskraft/rummyculture/MainApplication$1;
.super Lcom/facebook/react/n;
.source "MainApplication.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/gameskraft/rummyculture/MainApplication;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gameskraft/rummyculture/MainApplication;


# direct methods
.method constructor <init>(Lcom/gameskraft/rummyculture/MainApplication;Landroid/app/Application;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/rummyculture/MainApplication$1;->this$0:Lcom/gameskraft/rummyculture/MainApplication;

    invoke-direct {p0, p2}, Lcom/facebook/react/n;-><init>(Landroid/app/Application;)V

    return-void
.end method


# virtual methods
.method protected getJSBundleFile()Ljava/lang/String;
    .locals 1

    .line 1
    invoke-static {}, Lcom/microsoft/codepush/react/a;->i()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method protected getJSMainModuleName()Ljava/lang/String;
    .locals 1

    const-string v0, "index"

    return-object v0
.end method

.method protected getPackages()Ljava/util/List;
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Lcom/facebook/react/o;",
            ">;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/react/f;

    invoke-direct {v0, p0}, Lcom/facebook/react/f;-><init>(Lcom/facebook/react/n;)V

    invoke-virtual {v0}, Lcom/facebook/react/f;->c()Ljava/util/ArrayList;

    move-result-object v0

    .line 2
    new-instance v1, Lcom/gameskraft/rummyculture/MyAppPackage;

    invoke-direct {v1}, Lcom/gameskraft/rummyculture/MyAppPackage;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 3
    new-instance v1, Lcom/gameskraft/rummyculture/GetDimensionsPackage;

    invoke-direct {v1}, Lcom/gameskraft/rummyculture/GetDimensionsPackage;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 4
    new-instance v1, Lcom/gameskraft/rummyculture/InstalledAppRetrieverRNPackage;

    invoke-direct {v1}, Lcom/gameskraft/rummyculture/InstalledAppRetrieverRNPackage;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 5
    new-instance v1, Lcom/gameskraft/rummyculture/BackgroundTimerPackage;

    invoke-direct {v1}, Lcom/gameskraft/rummyculture/BackgroundTimerPackage;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    new-instance v1, Lcom/gameskraft/fraudsdk/FDsdkPakage;

    invoke-direct {v1}, Lcom/gameskraft/fraudsdk/FDsdkPakage;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 7
    new-instance v1, Lcom/gameskraft/rummyculture/packages/MiPushPackage;

    invoke-direct {v1}, Lcom/gameskraft/rummyculture/packages/MiPushPackage;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object v0
.end method

.method public getUseDeveloperSupport()Z
    .locals 1

    const/4 v0, 0x0

    return v0
.end method

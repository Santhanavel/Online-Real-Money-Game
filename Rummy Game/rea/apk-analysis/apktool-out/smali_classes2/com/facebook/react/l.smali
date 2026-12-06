.class public Lcom/facebook/react/l;
.super Ljava/lang/Object;
.source "ReactInstanceManagerBuilder.java"


# instance fields
.field private final a:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/facebook/react/o;",
            ">;"
        }
    .end annotation
.end field

.field private b:Ljava/lang/String;

.field private c:Lcom/facebook/react/bridge/JSBundleLoader;

.field private d:Ljava/lang/String;

.field private e:Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;

.field private f:Landroid/app/Application;

.field private g:Z

.field private h:Lcom/facebook/react/common/LifecycleState;

.field private i:Lcom/facebook/react/uimanager/l0;

.field private j:Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;

.field private k:Landroid/app/Activity;

.field private l:Lcom/facebook/react/modules/core/b;

.field private m:Lcom/facebook/react/devsupport/g;

.field private n:Z

.field private o:Lcom/facebook/react/devsupport/interfaces/a;

.field private p:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

.field private q:I

.field private r:I

.field private s:Lcom/facebook/react/bridge/JSIModulePackage;

.field private t:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation
.end field

.field private u:Lcom/facebook/react/r$a;


# direct methods
.method constructor <init>()V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, Lcom/facebook/react/l;->a:Ljava/util/List;

    const/4 v0, 0x1

    .line 3
    iput v0, p0, Lcom/facebook/react/l;->q:I

    const/4 v0, -0x1

    .line 4
    iput v0, p0, Lcom/facebook/react/l;->r:I

    return-void
.end method

.method private c(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Lcom/facebook/react/bridge/JavaScriptExecutorFactory;
    .locals 0

    .line 1
    new-instance p1, Lcom/facebook/v8/reactexecutor/a;

    invoke-direct {p1}, Lcom/facebook/v8/reactexecutor/a;-><init>()V

    return-object p1
.end method


# virtual methods
.method public a(Lcom/facebook/react/o;)Lcom/facebook/react/l;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/l;->a:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object p0
.end method

.method public b()Lcom/facebook/react/k;
    .locals 26

    move-object/from16 v0, p0

    .line 1
    iget-object v1, v0, Lcom/facebook/react/l;->f:Landroid/app/Application;

    const-string v2, "Application property has not been set with this builder"

    invoke-static {v1, v2}, Lcom/facebook/infer/annotation/a;->d(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 2
    iget-object v1, v0, Lcom/facebook/react/l;->h:Lcom/facebook/react/common/LifecycleState;

    sget-object v2, Lcom/facebook/react/common/LifecycleState;->RESUMED:Lcom/facebook/react/common/LifecycleState;

    if-ne v1, v2, :cond_0

    .line 3
    iget-object v1, v0, Lcom/facebook/react/l;->k:Landroid/app/Activity;

    const-string v2, "Activity needs to be set if initial lifecycle state is resumed"

    invoke-static {v1, v2}, Lcom/facebook/infer/annotation/a;->d(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    .line 4
    :cond_0
    iget-boolean v1, v0, Lcom/facebook/react/l;->g:Z

    const/4 v2, 0x1

    const/4 v3, 0x0

    if-nez v1, :cond_2

    iget-object v1, v0, Lcom/facebook/react/l;->b:Ljava/lang/String;

    if-nez v1, :cond_2

    iget-object v1, v0, Lcom/facebook/react/l;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    if-eqz v1, :cond_1

    goto :goto_0

    :cond_1
    const/4 v1, 0x0

    goto :goto_1

    :cond_2
    :goto_0
    const/4 v1, 0x1

    :goto_1
    const-string v4, "JS Bundle File or Asset URL has to be provided when dev support is disabled"

    invoke-static {v1, v4}, Lcom/facebook/infer/annotation/a;->b(ZLjava/lang/String;)V

    .line 5
    iget-object v1, v0, Lcom/facebook/react/l;->d:Ljava/lang/String;

    if-nez v1, :cond_4

    iget-object v1, v0, Lcom/facebook/react/l;->b:Ljava/lang/String;

    if-nez v1, :cond_4

    iget-object v1, v0, Lcom/facebook/react/l;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    if-eqz v1, :cond_3

    goto :goto_2

    :cond_3
    const/4 v2, 0x0

    :cond_4
    :goto_2
    const-string v1, "Either MainModulePath or JS Bundle File needs to be provided"

    invoke-static {v2, v1}, Lcom/facebook/infer/annotation/a;->b(ZLjava/lang/String;)V

    .line 6
    iget-object v1, v0, Lcom/facebook/react/l;->i:Lcom/facebook/react/uimanager/l0;

    if-nez v1, :cond_5

    .line 7
    new-instance v1, Lcom/facebook/react/uimanager/l0;

    invoke-direct {v1}, Lcom/facebook/react/uimanager/l0;-><init>()V

    iput-object v1, v0, Lcom/facebook/react/l;->i:Lcom/facebook/react/uimanager/l0;

    .line 8
    :cond_5
    iget-object v1, v0, Lcom/facebook/react/l;->f:Landroid/app/Application;

    invoke-virtual {v1}, Landroid/app/Application;->getPackageName()Ljava/lang/String;

    move-result-object v1

    .line 9
    invoke-static {}, Lcom/facebook/react/modules/systeminfo/a;->a()Ljava/lang/String;

    move-result-object v2

    .line 10
    new-instance v25, Lcom/facebook/react/k;

    iget-object v5, v0, Lcom/facebook/react/l;->f:Landroid/app/Application;

    iget-object v6, v0, Lcom/facebook/react/l;->k:Landroid/app/Activity;

    iget-object v7, v0, Lcom/facebook/react/l;->l:Lcom/facebook/react/modules/core/b;

    iget-object v4, v0, Lcom/facebook/react/l;->p:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    if-nez v4, :cond_6

    .line 11
    invoke-virtual {v5}, Landroid/app/Application;->getApplicationContext()Landroid/content/Context;

    move-result-object v4

    invoke-direct {v0, v1, v2, v4}, Lcom/facebook/react/l;->c(Ljava/lang/String;Ljava/lang/String;Landroid/content/Context;)Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    move-result-object v1

    move-object v8, v1

    goto :goto_3

    :cond_6
    move-object v8, v4

    :goto_3
    iget-object v1, v0, Lcom/facebook/react/l;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    if-nez v1, :cond_7

    iget-object v1, v0, Lcom/facebook/react/l;->b:Ljava/lang/String;

    if-eqz v1, :cond_7

    iget-object v2, v0, Lcom/facebook/react/l;->f:Landroid/app/Application;

    .line 12
    invoke-static {v2, v1, v3}, Lcom/facebook/react/bridge/JSBundleLoader;->createAssetLoader(Landroid/content/Context;Ljava/lang/String;Z)Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object v1

    goto :goto_4

    :cond_7
    iget-object v1, v0, Lcom/facebook/react/l;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    :goto_4
    move-object v9, v1

    iget-object v10, v0, Lcom/facebook/react/l;->d:Ljava/lang/String;

    iget-object v11, v0, Lcom/facebook/react/l;->a:Ljava/util/List;

    iget-boolean v12, v0, Lcom/facebook/react/l;->g:Z

    iget-object v13, v0, Lcom/facebook/react/l;->e:Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;

    iget-object v1, v0, Lcom/facebook/react/l;->h:Lcom/facebook/react/common/LifecycleState;

    const-string v2, "Initial lifecycle state was not set"

    .line 13
    invoke-static {v1, v2}, Lcom/facebook/infer/annotation/a;->d(Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/Object;

    move-object v14, v1

    check-cast v14, Lcom/facebook/react/common/LifecycleState;

    iget-object v15, v0, Lcom/facebook/react/l;->i:Lcom/facebook/react/uimanager/l0;

    iget-object v1, v0, Lcom/facebook/react/l;->j:Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;

    move-object/from16 v16, v1

    iget-object v1, v0, Lcom/facebook/react/l;->m:Lcom/facebook/react/devsupport/g;

    move-object/from16 v17, v1

    iget-boolean v1, v0, Lcom/facebook/react/l;->n:Z

    move/from16 v18, v1

    iget-object v1, v0, Lcom/facebook/react/l;->o:Lcom/facebook/react/devsupport/interfaces/a;

    move-object/from16 v19, v1

    iget v1, v0, Lcom/facebook/react/l;->q:I

    move/from16 v20, v1

    iget v1, v0, Lcom/facebook/react/l;->r:I

    move/from16 v21, v1

    iget-object v1, v0, Lcom/facebook/react/l;->s:Lcom/facebook/react/bridge/JSIModulePackage;

    move-object/from16 v22, v1

    iget-object v1, v0, Lcom/facebook/react/l;->t:Ljava/util/Map;

    move-object/from16 v23, v1

    iget-object v1, v0, Lcom/facebook/react/l;->u:Lcom/facebook/react/r$a;

    move-object/from16 v24, v1

    move-object/from16 v4, v25

    invoke-direct/range {v4 .. v24}, Lcom/facebook/react/k;-><init>(Landroid/content/Context;Landroid/app/Activity;Lcom/facebook/react/modules/core/b;Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;Ljava/lang/String;Ljava/util/List;ZLcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;Lcom/facebook/react/common/LifecycleState;Lcom/facebook/react/uimanager/l0;Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;Lcom/facebook/react/devsupport/g;ZLcom/facebook/react/devsupport/interfaces/a;IILcom/facebook/react/bridge/JSIModulePackage;Ljava/util/Map;Lcom/facebook/react/r$a;)V

    return-object v25
.end method

.method public d(Landroid/app/Application;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->f:Landroid/app/Application;

    return-object p0
.end method

.method public e(Ljava/lang/String;)Lcom/facebook/react/l;
    .locals 3

    const/4 v0, 0x0

    if-nez p1, :cond_0

    move-object p1, v0

    goto :goto_0

    .line 1
    :cond_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "assets://"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    :goto_0
    iput-object p1, p0, Lcom/facebook/react/l;->b:Ljava/lang/String;

    .line 2
    iput-object v0, p0, Lcom/facebook/react/l;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    return-object p0
.end method

.method public f(Lcom/facebook/react/common/LifecycleState;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->h:Lcom/facebook/react/common/LifecycleState;

    return-object p0
.end method

.method public g(Ljava/lang/String;)Lcom/facebook/react/l;
    .locals 1

    const-string v0, "assets://"

    .line 1
    invoke-virtual {p1, v0}, Ljava/lang/String;->startsWith(Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 2
    iput-object p1, p0, Lcom/facebook/react/l;->b:Ljava/lang/String;

    const/4 p1, 0x0

    .line 3
    iput-object p1, p0, Lcom/facebook/react/l;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    return-object p0

    .line 4
    :cond_0
    invoke-static {p1}, Lcom/facebook/react/bridge/JSBundleLoader;->createFileLoader(Ljava/lang/String;)Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object p1

    invoke-virtual {p0, p1}, Lcom/facebook/react/l;->h(Lcom/facebook/react/bridge/JSBundleLoader;)Lcom/facebook/react/l;

    return-object p0
.end method

.method public h(Lcom/facebook/react/bridge/JSBundleLoader;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->c:Lcom/facebook/react/bridge/JSBundleLoader;

    const/4 p1, 0x0

    .line 2
    iput-object p1, p0, Lcom/facebook/react/l;->b:Ljava/lang/String;

    return-object p0
.end method

.method public i(Lcom/facebook/react/bridge/JSIModulePackage;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->s:Lcom/facebook/react/bridge/JSIModulePackage;

    return-object p0
.end method

.method public j(Ljava/lang/String;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->d:Ljava/lang/String;

    return-object p0
.end method

.method public k(Lcom/facebook/react/bridge/JavaScriptExecutorFactory;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->p:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    return-object p0
.end method

.method public l(Lcom/facebook/react/r$a;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->u:Lcom/facebook/react/r$a;

    return-object p0
.end method

.method public m(Lcom/facebook/react/devsupport/g;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->m:Lcom/facebook/react/devsupport/g;

    return-object p0
.end method

.method public n(Lcom/facebook/react/uimanager/l0;)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/l;->i:Lcom/facebook/react/uimanager/l0;

    return-object p0
.end method

.method public o(Z)Lcom/facebook/react/l;
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/react/l;->g:Z

    return-object p0
.end method

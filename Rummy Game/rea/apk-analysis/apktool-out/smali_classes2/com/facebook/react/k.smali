.class public Lcom/facebook/react/k;
.super Ljava/lang/Object;
.source "ReactInstanceManager.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/react/k$k;,
        Lcom/facebook/react/k$l;
    }
.end annotation


# static fields
.field private static final y:Ljava/lang/String; = "k"


# instance fields
.field private final a:Ljava/util/Set;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Set<",
            "Lcom/facebook/react/uimanager/u;",
            ">;"
        }
    .end annotation
.end field

.field private volatile b:Lcom/facebook/react/common/LifecycleState;

.field private c:Lcom/facebook/react/k$k;

.field private volatile d:Ljava/lang/Thread;

.field private final e:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

.field private f:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private final g:Ljava/lang/String;

.field private final h:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/facebook/react/o;",
            ">;"
        }
    .end annotation
.end field

.field private final i:Lcom/facebook/react/devsupport/interfaces/d;

.field private final j:Z

.field private final k:Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;

.field private final l:Ljava/lang/Object;

.field private volatile m:Lcom/facebook/react/bridge/ReactContext;

.field private final mBundleLoader:Lcom/facebook/react/bridge/JSBundleLoader;

.field private final n:Landroid/content/Context;

.field private o:Lcom/facebook/react/modules/core/b;

.field private p:Landroid/app/Activity;

.field private final q:Ljava/util/Collection;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Collection<",
            "Lcom/facebook/react/k$l;",
            ">;"
        }
    .end annotation
.end field

.field private volatile r:Z

.field private volatile s:Ljava/lang/Boolean;

.field private final t:Lcom/facebook/react/d;

.field private final u:Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;

.field private final v:Lcom/facebook/react/bridge/JSIModulePackage;

.field private final w:Lcom/facebook/react/r$a;

.field private x:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/facebook/react/uimanager/ViewManager;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 0

    return-void
.end method

.method constructor <init>(Landroid/content/Context;Landroid/app/Activity;Lcom/facebook/react/modules/core/b;Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;Ljava/lang/String;Ljava/util/List;ZLcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;Lcom/facebook/react/common/LifecycleState;Lcom/facebook/react/uimanager/l0;Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;Lcom/facebook/react/devsupport/g;ZLcom/facebook/react/devsupport/interfaces/a;IILcom/facebook/react/bridge/JSIModulePackage;Ljava/util/Map;Lcom/facebook/react/r$a;)V
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Landroid/app/Activity;",
            "Lcom/facebook/react/modules/core/b;",
            "Lcom/facebook/react/bridge/JavaScriptExecutorFactory;",
            "Lcom/facebook/react/bridge/JSBundleLoader;",
            "Ljava/lang/String;",
            "Ljava/util/List<",
            "Lcom/facebook/react/o;",
            ">;Z",
            "Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;",
            "Lcom/facebook/react/common/LifecycleState;",
            "Lcom/facebook/react/uimanager/l0;",
            "Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;",
            "Lcom/facebook/react/devsupport/g;",
            "Z",
            "Lcom/facebook/react/devsupport/interfaces/a;",
            "II",
            "Lcom/facebook/react/bridge/JSIModulePackage;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;",
            "Lcom/facebook/react/r$a;",
            ")V"
        }
    .end annotation

    move-object v1, p0

    move-object v0, p1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v2, Ljava/util/HashSet;

    invoke-direct {v2}, Ljava/util/HashSet;-><init>()V

    .line 3
    invoke-static {v2}, Ljava/util/Collections;->synchronizedSet(Ljava/util/Set;)Ljava/util/Set;

    move-result-object v2

    iput-object v2, v1, Lcom/facebook/react/k;->a:Ljava/util/Set;

    const/4 v2, 0x0

    .line 4
    iput-object v2, v1, Lcom/facebook/react/k;->f:Ljava/util/List;

    .line 5
    new-instance v2, Ljava/lang/Object;

    invoke-direct {v2}, Ljava/lang/Object;-><init>()V

    iput-object v2, v1, Lcom/facebook/react/k;->l:Ljava/lang/Object;

    .line 6
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    .line 7
    invoke-static {v2}, Ljava/util/Collections;->synchronizedList(Ljava/util/List;)Ljava/util/List;

    move-result-object v2

    iput-object v2, v1, Lcom/facebook/react/k;->q:Ljava/util/Collection;

    const/4 v2, 0x0

    .line 8
    iput-boolean v2, v1, Lcom/facebook/react/k;->r:Z

    .line 9
    sget-object v2, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v2, v1, Lcom/facebook/react/k;->s:Ljava/lang/Boolean;

    .line 10
    sget-object v2, Lcom/facebook/react/k;->y:Ljava/lang/String;

    const-string v3, "ReactInstanceManager.ctor()"

    invoke-static {v2, v3}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 11
    invoke-static {p1}, Lcom/facebook/react/k;->D(Landroid/content/Context;)V

    .line 12
    invoke-static {p1}, Lcom/facebook/react/uimanager/c;->h(Landroid/content/Context;)V

    .line 13
    iput-object v0, v1, Lcom/facebook/react/k;->n:Landroid/content/Context;

    move-object v2, p2

    .line 14
    iput-object v2, v1, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    move-object v2, p3

    .line 15
    iput-object v2, v1, Lcom/facebook/react/k;->o:Lcom/facebook/react/modules/core/b;

    move-object/from16 v2, p4

    .line 16
    iput-object v2, v1, Lcom/facebook/react/k;->e:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    move-object/from16 v2, p5

    .line 17
    iput-object v2, v1, Lcom/facebook/react/k;->mBundleLoader:Lcom/facebook/react/bridge/JSBundleLoader;

    move-object/from16 v2, p6

    .line 18
    iput-object v2, v1, Lcom/facebook/react/k;->g:Ljava/lang/String;

    .line 19
    new-instance v2, Ljava/util/ArrayList;

    invoke-direct {v2}, Ljava/util/ArrayList;-><init>()V

    iput-object v2, v1, Lcom/facebook/react/k;->h:Ljava/util/List;

    move/from16 v5, p8

    .line 20
    iput-boolean v5, v1, Lcom/facebook/react/k;->j:Z

    const-string v2, "ReactInstanceManager.initDevSupportManager"

    const-wide/16 v10, 0x0

    .line 21
    invoke-static {v10, v11, v2}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V

    .line 22
    invoke-direct {p0}, Lcom/facebook/react/k;->r()Lcom/facebook/react/devsupport/f;

    move-result-object v3

    iget-object v4, v1, Lcom/facebook/react/k;->g:Ljava/lang/String;

    move-object v2, p1

    move-object/from16 v6, p13

    move-object/from16 v7, p15

    move/from16 v8, p16

    move-object/from16 v9, p19

    .line 23
    invoke-static/range {v2 .. v9}, Lcom/facebook/react/devsupport/b;->a(Landroid/content/Context;Lcom/facebook/react/devsupport/f;Ljava/lang/String;ZLcom/facebook/react/devsupport/g;Lcom/facebook/react/devsupport/interfaces/a;ILjava/util/Map;)Lcom/facebook/react/devsupport/interfaces/d;

    move-result-object v2

    iput-object v2, v1, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    .line 24
    invoke-static {v10, v11}, Lcom/facebook/systrace/Systrace;->g(J)V

    move-object/from16 v2, p9

    .line 25
    iput-object v2, v1, Lcom/facebook/react/k;->k:Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;

    move-object/from16 v2, p10

    .line 26
    iput-object v2, v1, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    .line 27
    new-instance v2, Lcom/facebook/react/d;

    invoke-direct {v2, p1}, Lcom/facebook/react/d;-><init>(Landroid/content/Context;)V

    iput-object v2, v1, Lcom/facebook/react/k;->t:Lcom/facebook/react/d;

    move-object/from16 v0, p12

    .line 28
    iput-object v0, v1, Lcom/facebook/react/k;->u:Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;

    move-object/from16 v0, p20

    .line 29
    iput-object v0, v1, Lcom/facebook/react/k;->w:Lcom/facebook/react/r$a;

    .line 30
    iget-object v2, v1, Lcom/facebook/react/k;->h:Ljava/util/List;

    monitor-enter v2

    .line 31
    :try_start_0
    invoke-static {}, Lp1/b/e/b/c;->a()Lp1/b/e/b/b;

    move-result-object v0

    sget-object v3, Lp1/b/e/c/a;->a:Lp1/b/e/a/a/a;

    const-string v4, "RNCore: Use Split Packages"

    .line 32
    invoke-interface {v0, v3, v4}, Lp1/b/e/b/b;->c(Lp1/b/e/a/a/a;Ljava/lang/String;)V

    .line 33
    iget-object v0, v1, Lcom/facebook/react/k;->h:Ljava/util/List;

    new-instance v3, Lcom/facebook/react/a;

    new-instance v4, Lcom/facebook/react/k$b;

    invoke-direct {v4, p0}, Lcom/facebook/react/k$b;-><init>(Lcom/facebook/react/k;)V

    move-object p1, v3

    move-object p2, p0

    move-object p3, v4

    move-object/from16 p4, p11

    move/from16 p5, p14

    move/from16 p6, p17

    invoke-direct/range {p1 .. p6}, Lcom/facebook/react/a;-><init>(Lcom/facebook/react/k;Lcom/facebook/react/modules/core/b;Lcom/facebook/react/uimanager/l0;ZI)V

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 34
    iget-boolean v0, v1, Lcom/facebook/react/k;->j:Z

    if-eqz v0, :cond_0

    .line 35
    iget-object v0, v1, Lcom/facebook/react/k;->h:Ljava/util/List;

    new-instance v3, Lcom/facebook/react/b;

    invoke-direct {v3}, Lcom/facebook/react/b;-><init>()V

    invoke-interface {v0, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 36
    :cond_0
    iget-object v0, v1, Lcom/facebook/react/k;->h:Ljava/util/List;

    move-object/from16 v3, p7

    invoke-interface {v0, v3}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    .line 37
    monitor-exit v2
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    move-object/from16 v0, p18

    .line 38
    iput-object v0, v1, Lcom/facebook/react/k;->v:Lcom/facebook/react/bridge/JSIModulePackage;

    .line 39
    invoke-static {}, Lcom/facebook/react/modules/core/ReactChoreographer;->j()V

    .line 40
    iget-boolean v0, v1, Lcom/facebook/react/k;->j:Z

    if-eqz v0, :cond_1

    .line 41
    iget-object v0, v1, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v0}, Lcom/facebook/react/devsupport/interfaces/d;->r()V

    :cond_1
    return-void

    :catchall_0
    move-exception v0

    .line 42
    :try_start_1
    monitor-exit v2
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0
.end method

.method static D(Landroid/content/Context;)V
    .locals 1

    const/4 v0, 0x0

    .line 1
    invoke-static {p0, v0}, Lcom/facebook/soloader/SoLoader;->f(Landroid/content/Context;Z)V

    return-void
.end method

.method private E()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k;->o:Lcom/facebook/react/modules/core/b;

    if-eqz v0, :cond_0

    .line 3
    invoke-interface {v0}, Lcom/facebook/react/modules/core/b;->invokeDefaultOnBackPressed()V

    :cond_0
    return-void
.end method

.method private F()V
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/react/k;->y:Ljava/lang/String;

    new-instance v1, Ljava/lang/RuntimeException;

    const-string v2, "ReactInstanceManager.destroy called"

    invoke-direct {v1, v2}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/String;)V

    invoke-static {v0, v2, v1}, Lp1/b/d/d/a;->d(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    return-void
.end method

.method private declared-synchronized G()V
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v1, Lcom/facebook/react/common/LifecycleState;->RESUMED:Lcom/facebook/react/common/LifecycleState;

    if-ne v0, v1, :cond_0

    const/4 v0, 0x1

    .line 2
    invoke-direct {p0, v0}, Lcom/facebook/react/k;->J(Z)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 3
    :cond_0
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private declared-synchronized H()V
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v1, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v2, Lcom/facebook/react/common/LifecycleState;->RESUMED:Lcom/facebook/react/common/LifecycleState;

    if-ne v1, v2, :cond_0

    .line 3
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    .line 4
    sget-object v1, Lcom/facebook/react/common/LifecycleState;->BEFORE_RESUME:Lcom/facebook/react/common/LifecycleState;

    iput-object v1, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v2, Lcom/facebook/react/common/LifecycleState;->BEFORE_RESUME:Lcom/facebook/react/common/LifecycleState;

    if-ne v1, v2, :cond_1

    .line 6
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->onHostDestroy()V

    .line 7
    :cond_1
    sget-object v0, Lcom/facebook/react/common/LifecycleState;->BEFORE_CREATE:Lcom/facebook/react/common/LifecycleState;

    iput-object v0, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private declared-synchronized I()V
    .locals 3

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_1

    .line 2
    iget-object v1, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v2, Lcom/facebook/react/common/LifecycleState;->BEFORE_CREATE:Lcom/facebook/react/common/LifecycleState;

    if-ne v1, v2, :cond_0

    .line 3
    iget-object v1, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    .line 4
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    goto :goto_0

    .line 5
    :cond_0
    iget-object v1, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v2, Lcom/facebook/react/common/LifecycleState;->RESUMED:Lcom/facebook/react/common/LifecycleState;

    if-ne v1, v2, :cond_1

    .line 6
    invoke-virtual {v0}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    .line 7
    :cond_1
    :goto_0
    sget-object v0, Lcom/facebook/react/common/LifecycleState;->BEFORE_RESUME:Lcom/facebook/react/common/LifecycleState;

    iput-object v0, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 8
    monitor-exit p0

    return-void

    :catchall_0
    move-exception v0

    monitor-exit p0

    throw v0
.end method

.method private declared-synchronized J(Z)V
    .locals 2

    monitor-enter p0

    .line 1
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_1

    if-nez p1, :cond_0

    .line 2
    iget-object p1, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v1, Lcom/facebook/react/common/LifecycleState;->BEFORE_RESUME:Lcom/facebook/react/common/LifecycleState;

    if-eq p1, v1, :cond_0

    iget-object p1, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v1, Lcom/facebook/react/common/LifecycleState;->BEFORE_CREATE:Lcom/facebook/react/common/LifecycleState;

    if-ne p1, v1, :cond_1

    .line 3
    :cond_0
    iget-object p1, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    invoke-virtual {v0, p1}, Lcom/facebook/react/bridge/ReactContext;->onHostResume(Landroid/app/Activity;)V

    .line 4
    :cond_1
    sget-object p1, Lcom/facebook/react/common/LifecycleState;->RESUMED:Lcom/facebook/react/common/LifecycleState;

    iput-object p1, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 5
    monitor-exit p0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit p0

    throw p1
.end method

.method private S()V
    .locals 2

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.onJSBundleLoadedFromServer()"

    .line 1
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    .line 3
    invoke-interface {v0}, Lcom/facebook/react/devsupport/interfaces/d;->l()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v1}, Lcom/facebook/react/devsupport/interfaces/d;->b()Ljava/lang/String;

    move-result-object v1

    .line 4
    invoke-static {v0, v1}, Lcom/facebook/react/bridge/JSBundleLoader;->createCachedBundleFromNetworkLoader(Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/react/bridge/JSBundleLoader;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/facebook/react/k;->e:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    invoke-direct {p0, v1, v0}, Lcom/facebook/react/k;->Y(Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;)V

    return-void
.end method

.method private V(Lcom/facebook/react/o;Lcom/facebook/react/e;)V
    .locals 5

    const-wide/16 v0, 0x0

    const-string v2, "processPackage"

    .line 1
    invoke-static {v0, v1, v2}, Lcom/facebook/systrace/a;->a(JLjava/lang/String;)Lcom/facebook/systrace/a$b;

    move-result-object v2

    .line 2
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v3

    const-string v4, "className"

    invoke-virtual {v2, v4, v3}, Lcom/facebook/systrace/a$b;->b(Ljava/lang/String;Ljava/lang/Object;)Lcom/facebook/systrace/a$b;

    .line 3
    invoke-virtual {v2}, Lcom/facebook/systrace/a$b;->c()V

    .line 4
    instance-of v2, p1, Lcom/facebook/react/q;

    if-eqz v2, :cond_0

    .line 5
    move-object v3, p1

    check-cast v3, Lcom/facebook/react/q;

    invoke-interface {v3}, Lcom/facebook/react/q;->a()V

    .line 6
    :cond_0
    invoke-virtual {p2, p1}, Lcom/facebook/react/e;->b(Lcom/facebook/react/o;)V

    if-eqz v2, :cond_1

    .line 7
    check-cast p1, Lcom/facebook/react/q;

    invoke-interface {p1}, Lcom/facebook/react/q;->b()V

    .line 8
    :cond_1
    invoke-static {v0, v1}, Lcom/facebook/systrace/a;->b(J)Lcom/facebook/systrace/a$b;

    move-result-object p1

    invoke-virtual {p1}, Lcom/facebook/systrace/a$b;->c()V

    return-void
.end method

.method private W(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;Z)Lcom/facebook/react/bridge/NativeModuleRegistry;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReactApplicationContext;",
            "Ljava/util/List<",
            "Lcom/facebook/react/o;",
            ">;Z)",
            "Lcom/facebook/react/bridge/NativeModuleRegistry;"
        }
    .end annotation

    .line 1
    new-instance v0, Lcom/facebook/react/e;

    invoke-direct {v0, p1, p0}, Lcom/facebook/react/e;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/k;)V

    .line 2
    sget-object p1, Lcom/facebook/react/bridge/ReactMarkerConstants;->PROCESS_PACKAGES_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p1}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 3
    iget-object p1, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    monitor-enter p1

    .line 4
    :try_start_0
    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_0
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const-wide/16 v2, 0x0

    if-eqz v1, :cond_2

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/o;

    if-eqz p3, :cond_0

    .line 5
    iget-object v4, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    invoke-interface {v4, v1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v4

    if-eqz v4, :cond_0

    goto :goto_0

    :cond_0
    const-string v4, "createAndProcessCustomReactPackage"

    .line 6
    invoke-static {v2, v3, v4}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    if-eqz p3, :cond_1

    .line 7
    :try_start_1
    iget-object v4, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    invoke-interface {v4, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 8
    :cond_1
    invoke-direct {p0, v1, v0}, Lcom/facebook/react/k;->V(Lcom/facebook/react/o;Lcom/facebook/react/e;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    :try_start_2
    invoke-static {v2, v3}, Lcom/facebook/systrace/Systrace;->g(J)V

    goto :goto_0

    :catchall_0
    move-exception p2

    invoke-static {v2, v3}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 10
    throw p2

    .line 11
    :cond_2
    monitor-exit p1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_2

    .line 12
    sget-object p1, Lcom/facebook/react/bridge/ReactMarkerConstants;->PROCESS_PACKAGES_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p1}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 13
    sget-object p1, Lcom/facebook/react/bridge/ReactMarkerConstants;->BUILD_NATIVE_MODULE_REGISTRY_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p1}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    const-string p1, "buildNativeModuleRegistry"

    .line 14
    invoke-static {v2, v3, p1}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V

    .line 15
    :try_start_3
    invoke-virtual {v0}, Lcom/facebook/react/e;->a()Lcom/facebook/react/bridge/NativeModuleRegistry;

    move-result-object p1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 16
    invoke-static {v2, v3}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 17
    sget-object p2, Lcom/facebook/react/bridge/ReactMarkerConstants;->BUILD_NATIVE_MODULE_REGISTRY_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    return-object p1

    :catchall_1
    move-exception p1

    .line 18
    invoke-static {v2, v3}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 19
    sget-object p2, Lcom/facebook/react/bridge/ReactMarkerConstants;->BUILD_NATIVE_MODULE_REGISTRY_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 20
    throw p1

    :catchall_2
    move-exception p2

    .line 21
    :try_start_4
    monitor-exit p1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_2

    throw p2
.end method

.method private Y(Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;)V
    .locals 2

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.recreateReactContextInBackground()"

    .line 1
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 3
    new-instance v0, Lcom/facebook/react/k$k;

    invoke-direct {v0, p0, p1, p2}, Lcom/facebook/react/k$k;-><init>(Lcom/facebook/react/k;Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;)V

    .line 4
    iget-object p1, p0, Lcom/facebook/react/k;->d:Ljava/lang/Thread;

    if-nez p1, :cond_0

    .line 5
    invoke-direct {p0, v0}, Lcom/facebook/react/k;->c0(Lcom/facebook/react/k$k;)V

    goto :goto_0

    .line 6
    :cond_0
    iput-object v0, p0, Lcom/facebook/react/k;->c:Lcom/facebook/react/k$k;

    :goto_0
    return-void
.end method

.method private Z()V
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/react/k;->y:Ljava/lang/String;

    const-string v1, "ReactInstanceManager.recreateReactContextInBackgroundFromBundleLoader()"

    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lp1/b/e/b/c;->a()Lp1/b/e/b/b;

    move-result-object v0

    sget-object v1, Lp1/b/e/c/a;->a:Lp1/b/e/a/a/a;

    const-string v2, "RNCore: load from BundleLoader"

    .line 3
    invoke-interface {v0, v1, v2}, Lp1/b/e/b/b;->c(Lp1/b/e/a/a/a;Ljava/lang/String;)V

    .line 4
    iget-object v0, p0, Lcom/facebook/react/k;->e:Lcom/facebook/react/bridge/JavaScriptExecutorFactory;

    iget-object v1, p0, Lcom/facebook/react/k;->mBundleLoader:Lcom/facebook/react/bridge/JSBundleLoader;

    invoke-direct {p0, v0, v1}, Lcom/facebook/react/k;->Y(Lcom/facebook/react/bridge/JavaScriptExecutorFactory;Lcom/facebook/react/bridge/JSBundleLoader;)V

    return-void
.end method

.method static synthetic a(Lcom/facebook/react/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/k;->E()V

    return-void
.end method

.method private a0()V
    .locals 3

    .line 1
    sget-object v0, Lcom/facebook/react/k;->y:Ljava/lang/String;

    const-string v1, "ReactInstanceManager.recreateReactContextInBackgroundInner()"

    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lp1/b/e/b/c;->a()Lp1/b/e/b/b;

    move-result-object v0

    sget-object v1, Lp1/b/e/c/a;->a:Lp1/b/e/a/a/a;

    const-string v2, "RNCore: recreateReactContextInBackground"

    .line 3
    invoke-interface {v0, v1, v2}, Lp1/b/e/b/b;->c(Lp1/b/e/a/a/a;Ljava/lang/String;)V

    .line 4
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 5
    iget-boolean v0, p0, Lcom/facebook/react/k;->j:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, Lcom/facebook/react/k;->g:Ljava/lang/String;

    if-eqz v0, :cond_1

    .line 6
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v0}, Lcom/facebook/react/devsupport/interfaces/d;->p()Lcom/facebook/react/modules/debug/c/a;

    move-result-object v0

    const-wide/16 v1, 0x0

    .line 7
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->h(J)Z

    move-result v1

    if-nez v1, :cond_1

    .line 8
    iget-object v1, p0, Lcom/facebook/react/k;->mBundleLoader:Lcom/facebook/react/bridge/JSBundleLoader;

    if-nez v1, :cond_0

    .line 9
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v0}, Lcom/facebook/react/devsupport/interfaces/d;->i()V

    goto :goto_0

    .line 10
    :cond_0
    iget-object v1, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    new-instance v2, Lcom/facebook/react/k$d;

    invoke-direct {v2, p0, v0}, Lcom/facebook/react/k$d;-><init>(Lcom/facebook/react/k;Lcom/facebook/react/modules/debug/c/a;)V

    invoke-interface {v1, v2}, Lcom/facebook/react/devsupport/interfaces/d;->w(Lcom/facebook/react/devsupport/interfaces/e;)V

    :goto_0
    return-void

    .line 11
    :cond_1
    invoke-direct {p0}, Lcom/facebook/react/k;->Z()V

    return-void
.end method

.method static synthetic b(Lcom/facebook/react/k;Z)Z
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/facebook/react/k;->r:Z

    return p1
.end method

.method static synthetic c(Lcom/facebook/react/k;Lcom/facebook/react/bridge/JavaScriptExecutor;Lcom/facebook/react/bridge/JSBundleLoader;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 0

    .line 1
    invoke-direct {p0, p1, p2}, Lcom/facebook/react/k;->s(Lcom/facebook/react/bridge/JavaScriptExecutor;Lcom/facebook/react/bridge/JSBundleLoader;)Lcom/facebook/react/bridge/ReactApplicationContext;

    move-result-object p0

    return-object p0
.end method

.method private c0(Lcom/facebook/react/k$k;)V
    .locals 4

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.runCreateReactContextOnNewThread()"

    .line 1
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 3
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->REACT_BRIDGE_LOADING_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 4
    iget-object v0, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    monitor-enter v0

    .line 5
    :try_start_0
    iget-object v1, p0, Lcom/facebook/react/k;->l:Ljava/lang/Object;

    monitor-enter v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 6
    :try_start_1
    iget-object v2, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    const/4 v3, 0x0

    if-eqz v2, :cond_0

    .line 7
    iget-object v2, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    invoke-direct {p0, v2}, Lcom/facebook/react/k;->f0(Lcom/facebook/react/bridge/ReactContext;)V

    .line 8
    iput-object v3, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    .line 9
    :cond_0
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :try_start_2
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 11
    new-instance v0, Ljava/lang/Thread;

    new-instance v1, Lcom/facebook/react/k$f;

    invoke-direct {v1, p0, p1}, Lcom/facebook/react/k$f;-><init>(Lcom/facebook/react/k;Lcom/facebook/react/k$k;)V

    const-string p1, "create_react_context"

    invoke-direct {v0, v3, v1, p1}, Ljava/lang/Thread;-><init>(Ljava/lang/ThreadGroup;Ljava/lang/Runnable;Ljava/lang/String;)V

    iput-object v0, p0, Lcom/facebook/react/k;->d:Ljava/lang/Thread;

    .line 12
    sget-object p1, Lcom/facebook/react/bridge/ReactMarkerConstants;->REACT_CONTEXT_THREAD_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p1}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 13
    iget-object p1, p0, Lcom/facebook/react/k;->d:Ljava/lang/Thread;

    invoke-virtual {p1}, Ljava/lang/Thread;->start()V

    return-void

    :catchall_0
    move-exception p1

    .line 14
    :try_start_3
    monitor-exit v1
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p1

    :catchall_1
    move-exception p1

    .line 15
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1
.end method

.method static synthetic d(Lcom/facebook/react/k;Ljava/lang/Thread;)Ljava/lang/Thread;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/k;->d:Ljava/lang/Thread;

    return-object p1
.end method

.method private d0(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 8

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.setupReactContext()"

    .line 1
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->PRE_SETUP_REACT_CONTEXT_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 3
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->SETUP_REACT_CONTEXT_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    const-string v0, "setupReactContext"

    const-wide/16 v1, 0x0

    .line 4
    invoke-static {v1, v2, v0}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V

    .line 5
    iget-object v0, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v3, p0, Lcom/facebook/react/k;->l:Ljava/lang/Object;

    monitor-enter v3
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    :try_start_1
    invoke-static {p1}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    move-object v4, p1

    check-cast v4, Lcom/facebook/react/bridge/ReactContext;

    iput-object v4, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    .line 8
    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 9
    :try_start_2
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object v3

    invoke-static {v3}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    check-cast v3, Lcom/facebook/react/bridge/CatalystInstance;

    .line 10
    invoke-interface {v3}, Lcom/facebook/react/bridge/CatalystInstance;->initialize()V

    .line 11
    iget-object v4, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v4, p1}, Lcom/facebook/react/devsupport/interfaces/d;->h(Lcom/facebook/react/bridge/ReactContext;)V

    .line 12
    iget-object v4, p0, Lcom/facebook/react/k;->t:Lcom/facebook/react/d;

    invoke-virtual {v4, v3}, Lcom/facebook/react/d;->a(Lcom/facebook/react/bridge/MemoryPressureListener;)V

    .line 13
    invoke-direct {p0}, Lcom/facebook/react/k;->G()V

    .line 14
    sget-object v3, Lcom/facebook/react/bridge/ReactMarkerConstants;->ATTACH_MEASURED_ROOT_VIEWS_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v3}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 15
    iget-object v3, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    invoke-interface {v3}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :cond_0
    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/facebook/react/uimanager/u;

    .line 16
    invoke-interface {v4}, Lcom/facebook/react/uimanager/u;->getState()Ljava/util/concurrent/atomic/AtomicInteger;

    move-result-object v5

    const/4 v6, 0x0

    const/4 v7, 0x1

    invoke-virtual {v5, v6, v7}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v5

    if-eqz v5, :cond_0

    .line 17
    invoke-direct {p0, v4}, Lcom/facebook/react/k;->o(Lcom/facebook/react/uimanager/u;)V

    goto :goto_0

    .line 18
    :cond_1
    sget-object v3, Lcom/facebook/react/bridge/ReactMarkerConstants;->ATTACH_MEASURED_ROOT_VIEWS_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v3}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 19
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 20
    iget-object v0, p0, Lcom/facebook/react/k;->q:Ljava/util/Collection;

    .line 21
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result v0

    new-array v0, v0, [Lcom/facebook/react/k$l;

    .line 22
    iget-object v3, p0, Lcom/facebook/react/k;->q:Ljava/util/Collection;

    .line 23
    invoke-interface {v3, v0}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [Lcom/facebook/react/k$l;

    .line 24
    new-instance v3, Lcom/facebook/react/k$g;

    invoke-direct {v3, p0, v0, p1}, Lcom/facebook/react/k$g;-><init>(Lcom/facebook/react/k;[Lcom/facebook/react/k$l;Lcom/facebook/react/bridge/ReactApplicationContext;)V

    invoke-static {v3}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 25
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 26
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->SETUP_REACT_CONTEXT_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 27
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->REACT_BRIDGE_LOADING_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 28
    new-instance v0, Lcom/facebook/react/k$h;

    invoke-direct {v0, p0}, Lcom/facebook/react/k$h;-><init>(Lcom/facebook/react/k;)V

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->runOnJSQueueThread(Ljava/lang/Runnable;)V

    .line 29
    new-instance v0, Lcom/facebook/react/k$i;

    invoke-direct {v0, p0}, Lcom/facebook/react/k$i;-><init>(Lcom/facebook/react/k;)V

    invoke-virtual {p1, v0}, Lcom/facebook/react/bridge/ReactContext;->runOnNativeModulesQueueThread(Ljava/lang/Runnable;)V

    return-void

    :catchall_0
    move-exception p1

    .line 30
    :try_start_3
    monitor-exit v3
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    :try_start_4
    throw p1

    :catchall_1
    move-exception p1

    .line 31
    monitor-exit v0
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw p1
.end method

.method static synthetic e(Lcom/facebook/react/k;)Lcom/facebook/react/k$k;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/k;->c:Lcom/facebook/react/k$k;

    return-object p0
.end method

.method static synthetic f(Lcom/facebook/react/k;Lcom/facebook/react/k$k;)Lcom/facebook/react/k$k;
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/k;->c:Lcom/facebook/react/k$k;

    return-object p1
.end method

.method private f0(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 3

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.tearDownReactContext()"

    .line 1
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 3
    iget-object v0, p0, Lcom/facebook/react/k;->b:Lcom/facebook/react/common/LifecycleState;

    sget-object v1, Lcom/facebook/react/common/LifecycleState;->RESUMED:Lcom/facebook/react/common/LifecycleState;

    if-ne v0, v1, :cond_0

    .line 4
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->onHostPause()V

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    monitor-enter v0

    .line 6
    :try_start_0
    iget-object v1, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    invoke-interface {v1}, Ljava/util/Set;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Lcom/facebook/react/uimanager/u;

    .line 7
    invoke-direct {p0, v2}, Lcom/facebook/react/k;->q(Lcom/facebook/react/uimanager/u;)V

    goto :goto_0

    .line 8
    :cond_1
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 9
    iget-object v0, p0, Lcom/facebook/react/k;->t:Lcom/facebook/react/d;

    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/facebook/react/d;->d(Lcom/facebook/react/bridge/MemoryPressureListener;)V

    .line 10
    invoke-virtual {p1}, Lcom/facebook/react/bridge/ReactContext;->destroy()V

    .line 11
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v0, p1}, Lcom/facebook/react/devsupport/interfaces/d;->u(Lcom/facebook/react/bridge/ReactContext;)V

    return-void

    :catchall_0
    move-exception p1

    .line 12
    :try_start_1
    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1
.end method

.method static synthetic g(Lcom/facebook/react/k;Lcom/facebook/react/k$k;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/k;->c0(Lcom/facebook/react/k$k;)V

    return-void
.end method

.method static synthetic h(Lcom/facebook/react/k;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 0

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/k;->d0(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    return-void
.end method

.method static synthetic i(Lcom/facebook/react/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/k;->S()V

    return-void
.end method

.method static synthetic j(Lcom/facebook/react/k;)Lcom/facebook/react/devsupport/interfaces/d;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    return-object p0
.end method

.method static synthetic k(Lcom/facebook/react/k;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/react/k;->Z()V

    return-void
.end method

.method static synthetic l(Lcom/facebook/react/k;)Ljava/lang/Boolean;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/facebook/react/k;->s:Ljava/lang/Boolean;

    return-object p0
.end method

.method private o(Lcom/facebook/react/uimanager/u;)V
    .locals 10

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.attachRootViewToInstance()"

    .line 1
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    const-wide/16 v0, 0x0

    const-string v2, "attachRootViewToInstance"

    .line 2
    invoke-static {v0, v1, v2}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V

    .line 3
    iget-object v2, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    .line 4
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getUIManagerType()I

    move-result v3

    invoke-static {v2, v3}, Lcom/facebook/react/uimanager/m0;->f(Lcom/facebook/react/bridge/ReactContext;I)Lcom/facebook/react/bridge/UIManager;

    move-result-object v4

    if-eqz v4, :cond_3

    .line 5
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getAppProperties()Landroid/os/Bundle;

    move-result-object v2

    .line 6
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getUIManagerType()I

    move-result v3

    const/4 v5, 0x2

    if-ne v3, v5, :cond_1

    .line 7
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getRootViewGroup()Landroid/view/ViewGroup;

    move-result-object v5

    .line 8
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getJSModuleName()Ljava/lang/String;

    move-result-object v6

    if-nez v2, :cond_0

    new-instance v2, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v2}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    goto :goto_0

    .line 9
    :cond_0
    invoke-static {v2}, Lcom/facebook/react/bridge/Arguments;->fromBundle(Landroid/os/Bundle;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    :goto_0
    move-object v7, v2

    .line 10
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getWidthMeasureSpec()I

    move-result v8

    .line 11
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getHeightMeasureSpec()I

    move-result v9

    .line 12
    invoke-interface/range {v4 .. v9}, Lcom/facebook/react/bridge/UIManager;->startSurface(Landroid/view/View;Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;II)I

    move-result v2

    .line 13
    invoke-interface {p1, v2}, Lcom/facebook/react/uimanager/u;->setRootViewTag(I)V

    const/4 v3, 0x1

    .line 14
    invoke-interface {p1, v3}, Lcom/facebook/react/uimanager/u;->setShouldLogContentAppeared(Z)V

    goto :goto_2

    .line 15
    :cond_1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getRootViewGroup()Landroid/view/ViewGroup;

    move-result-object v3

    if-nez v2, :cond_2

    new-instance v2, Lcom/facebook/react/bridge/WritableNativeMap;

    invoke-direct {v2}, Lcom/facebook/react/bridge/WritableNativeMap;-><init>()V

    goto :goto_1

    .line 16
    :cond_2
    invoke-static {v2}, Lcom/facebook/react/bridge/Arguments;->fromBundle(Landroid/os/Bundle;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v2

    .line 17
    :goto_1
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getInitialUITemplate()Ljava/lang/String;

    move-result-object v5

    .line 18
    invoke-interface {v4, v3, v2, v5}, Lcom/facebook/react/bridge/UIManager;->addRootView(Landroid/view/View;Lcom/facebook/react/bridge/WritableMap;Ljava/lang/String;)I

    move-result v2

    .line 19
    invoke-interface {p1, v2}, Lcom/facebook/react/uimanager/u;->setRootViewTag(I)V

    .line 20
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->b()V

    :goto_2
    const-string v3, "pre_rootView.onAttachedToReactInstance"

    .line 21
    invoke-static {v0, v1, v3, v2}, Lcom/facebook/systrace/Systrace;->a(JLjava/lang/String;I)V

    .line 22
    new-instance v3, Lcom/facebook/react/k$j;

    invoke-direct {v3, p0, v2, p1}, Lcom/facebook/react/k$j;-><init>(Lcom/facebook/react/k;ILcom/facebook/react/uimanager/u;)V

    invoke-static {v3}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    .line 23
    invoke-static {v0, v1}, Lcom/facebook/systrace/Systrace;->g(J)V

    return-void

    .line 24
    :cond_3
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string v0, "Unable to attach a rootView to ReactInstance when UIManager is not properly initialized."

    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public static p()Lcom/facebook/react/l;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/l;

    invoke-direct {v0}, Lcom/facebook/react/l;-><init>()V

    return-object v0
.end method

.method private q(Lcom/facebook/react/uimanager/u;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getState()Ljava/util/concurrent/atomic/AtomicInteger;

    move-result-object v0

    const/4 v1, 0x1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    .line 3
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getRootViewGroup()Landroid/view/ViewGroup;

    move-result-object p1

    .line 4
    invoke-virtual {p1}, Landroid/view/ViewGroup;->removeAllViews()V

    const/4 v0, -0x1

    .line 5
    invoke-virtual {p1, v0}, Landroid/view/ViewGroup;->setId(I)V

    return-void
.end method

.method private r()Lcom/facebook/react/devsupport/f;
    .locals 1

    .line 1
    new-instance v0, Lcom/facebook/react/k$c;

    invoke-direct {v0, p0}, Lcom/facebook/react/k$c;-><init>(Lcom/facebook/react/k;)V

    return-object v0
.end method

.method private s(Lcom/facebook/react/bridge/JavaScriptExecutor;Lcom/facebook/react/bridge/JSBundleLoader;)Lcom/facebook/react/bridge/ReactApplicationContext;
    .locals 7

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.createReactContext()"

    .line 1
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->CREATE_REACT_CONTEXT_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-virtual {p1}, Lcom/facebook/react/bridge/JavaScriptExecutor;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;Ljava/lang/String;)V

    .line 3
    new-instance v0, Lcom/facebook/react/bridge/ReactApplicationContext;

    iget-object v1, p0, Lcom/facebook/react/k;->n:Landroid/content/Context;

    invoke-direct {v0, v1}, Lcom/facebook/react/bridge/ReactApplicationContext;-><init>(Landroid/content/Context;)V

    .line 4
    iget-object v1, p0, Lcom/facebook/react/k;->u:Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;

    if-eqz v1, :cond_0

    goto :goto_0

    :cond_0
    iget-object v1, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    .line 5
    :goto_0
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->setNativeModuleCallExceptionHandler(Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;)V

    .line 6
    iget-object v2, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    const/4 v3, 0x0

    invoke-direct {p0, v0, v2, v3}, Lcom/facebook/react/k;->W(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/util/List;Z)Lcom/facebook/react/bridge/NativeModuleRegistry;

    move-result-object v2

    .line 7
    new-instance v3, Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;

    invoke-direct {v3}, Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;-><init>()V

    .line 8
    invoke-static {}, Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec;->createDefault()Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec;

    move-result-object v4

    invoke-virtual {v3, v4}, Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;->setReactQueueConfigurationSpec(Lcom/facebook/react/bridge/queue/ReactQueueConfigurationSpec;)Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;

    move-result-object v3

    .line 9
    invoke-virtual {v3, p1}, Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;->setJSExecutor(Lcom/facebook/react/bridge/JavaScriptExecutor;)Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;

    move-result-object p1

    .line 10
    invoke-virtual {p1, v2}, Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;->setRegistry(Lcom/facebook/react/bridge/NativeModuleRegistry;)Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;

    move-result-object p1

    .line 11
    invoke-virtual {p1, p2}, Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;->setJSBundleLoader(Lcom/facebook/react/bridge/JSBundleLoader;)Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;

    move-result-object p1

    .line 12
    invoke-virtual {p1, v1}, Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;->setNativeModuleCallExceptionHandler(Lcom/facebook/react/bridge/NativeModuleCallExceptionHandler;)Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;

    move-result-object p1

    .line 13
    sget-object p2, Lcom/facebook/react/bridge/ReactMarkerConstants;->CREATE_CATALYST_INSTANCE_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    const-wide/16 v1, 0x0

    const-string p2, "createCatalystInstance"

    .line 14
    invoke-static {v1, v2, p2}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V

    .line 15
    :try_start_0
    invoke-virtual {p1}, Lcom/facebook/react/bridge/CatalystInstanceImpl$Builder;->build()Lcom/facebook/react/bridge/CatalystInstanceImpl;

    move-result-object p1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 16
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 17
    sget-object p2, Lcom/facebook/react/bridge/ReactMarkerConstants;->CREATE_CATALYST_INSTANCE_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 18
    invoke-virtual {v0, p1}, Lcom/facebook/react/bridge/ReactContext;->initializeWithInstance(Lcom/facebook/react/bridge/CatalystInstance;)V

    .line 19
    sget-boolean p2, Lcom/facebook/react/v/a;->a:Z

    if-eqz p2, :cond_1

    iget-object p2, p0, Lcom/facebook/react/k;->w:Lcom/facebook/react/r$a;

    if-eqz p2, :cond_1

    .line 20
    iget-object v3, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    .line 21
    invoke-virtual {p2, v3}, Lcom/facebook/react/r$a;->b(Ljava/util/List;)Lcom/facebook/react/r$a;

    move-result-object p2

    .line 22
    invoke-virtual {p2, v0}, Lcom/facebook/react/r$a;->c(Lcom/facebook/react/bridge/ReactApplicationContext;)Lcom/facebook/react/r$a;

    move-result-object p2

    .line 23
    invoke-virtual {p2}, Lcom/facebook/react/r$a;->a()Lcom/facebook/react/r;

    move-result-object p2

    .line 24
    new-instance v3, Lcom/facebook/react/turbomodule/core/TurboModuleManager;

    .line 25
    invoke-interface {p1}, Lcom/facebook/react/bridge/CatalystInstance;->getRuntimeExecutor()Lcom/facebook/react/bridge/RuntimeExecutor;

    move-result-object v4

    .line 26
    invoke-interface {p1}, Lcom/facebook/react/bridge/CatalystInstance;->getJSCallInvokerHolder()Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;

    move-result-object v5

    .line 27
    invoke-interface {p1}, Lcom/facebook/react/bridge/CatalystInstance;->getNativeCallInvokerHolder()Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;

    move-result-object v6

    invoke-direct {v3, v4, p2, v5, v6}, Lcom/facebook/react/turbomodule/core/TurboModuleManager;-><init>(Lcom/facebook/react/bridge/RuntimeExecutor;Lcom/facebook/react/turbomodule/core/TurboModuleManagerDelegate;Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;Lcom/facebook/react/turbomodule/core/interfaces/CallInvokerHolder;)V

    .line 28
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/CatalystInstance;->setTurboModuleManager(Lcom/facebook/react/bridge/JSIModule;)V

    .line 29
    invoke-interface {v3}, Lcom/facebook/react/turbomodule/core/interfaces/TurboModuleRegistry;->getEagerInitModuleNames()Ljava/util/List;

    move-result-object p2

    invoke-interface {p2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p2

    :goto_1
    invoke-interface {p2}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_1

    invoke-interface {p2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Ljava/lang/String;

    .line 30
    invoke-interface {v3, v4}, Lcom/facebook/react/turbomodule/core/interfaces/TurboModuleRegistry;->getModule(Ljava/lang/String;)Lcom/facebook/react/turbomodule/core/interfaces/TurboModule;

    goto :goto_1

    .line 31
    :cond_1
    iget-object p2, p0, Lcom/facebook/react/k;->v:Lcom/facebook/react/bridge/JSIModulePackage;

    if-eqz p2, :cond_2

    .line 32
    invoke-interface {p1}, Lcom/facebook/react/bridge/CatalystInstance;->getJavaScriptContextHolder()Lcom/facebook/react/bridge/JavaScriptContextHolder;

    move-result-object v3

    .line 33
    invoke-interface {p2, v0, v3}, Lcom/facebook/react/bridge/JSIModulePackage;->getJSIModules(Lcom/facebook/react/bridge/ReactApplicationContext;Lcom/facebook/react/bridge/JavaScriptContextHolder;)Ljava/util/List;

    move-result-object p2

    .line 34
    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/CatalystInstance;->addJSIModules(Ljava/util/List;)V

    .line 35
    :cond_2
    sget-boolean p2, Lcom/facebook/react/v/a;->f:Z

    if-eqz p2, :cond_3

    .line 36
    sget-object p2, Lcom/facebook/react/bridge/JSIModuleType;->UIManager:Lcom/facebook/react/bridge/JSIModuleType;

    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/CatalystInstance;->getJSIModule(Lcom/facebook/react/bridge/JSIModuleType;)Lcom/facebook/react/bridge/JSIModule;

    .line 37
    :cond_3
    iget-object p2, p0, Lcom/facebook/react/k;->k:Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;

    if-eqz p2, :cond_4

    .line 38
    invoke-interface {p1, p2}, Lcom/facebook/react/bridge/CatalystInstance;->addBridgeIdleDebugListener(Lcom/facebook/react/bridge/NotThreadSafeBridgeIdleDebugListener;)V

    .line 39
    :cond_4
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->h(J)Z

    move-result p2

    const-string v3, "true"

    if-eqz p2, :cond_5

    const-string p2, "__RCTProfileIsProfiling"

    .line 40
    invoke-interface {p1, p2, v3}, Lcom/facebook/react/bridge/CatalystInstance;->setGlobalVariable(Ljava/lang/String;Ljava/lang/String;)V

    .line 41
    :cond_5
    sget-boolean p2, Lcom/facebook/react/v/a;->g:Z

    if-eqz p2, :cond_6

    .line 42
    new-instance p2, Lcom/facebook/react/uimanager/ComponentNameResolverManager;

    .line 43
    invoke-interface {p1}, Lcom/facebook/react/bridge/CatalystInstance;->getRuntimeExecutor()Lcom/facebook/react/bridge/RuntimeExecutor;

    move-result-object v4

    new-instance v5, Lcom/facebook/react/k$a;

    invoke-direct {v5, p0}, Lcom/facebook/react/k$a;-><init>(Lcom/facebook/react/k;)V

    invoke-direct {p2, v4, v5}, Lcom/facebook/react/uimanager/ComponentNameResolverManager;-><init>(Lcom/facebook/react/bridge/RuntimeExecutor;Ljava/lang/Object;)V

    const-string p2, "__fbStaticViewConfig"

    .line 44
    invoke-interface {p1, p2, v3}, Lcom/facebook/react/bridge/CatalystInstance;->setGlobalVariable(Ljava/lang/String;Ljava/lang/String;)V

    .line 45
    :cond_6
    sget-object p2, Lcom/facebook/react/bridge/ReactMarkerConstants;->PRE_RUN_JS_BUNDLE_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    const-string p2, "runJSBundle"

    .line 46
    invoke-static {v1, v2, p2}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V

    .line 47
    invoke-interface {p1}, Lcom/facebook/react/bridge/CatalystInstance;->runJSBundle()V

    .line 48
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->g(J)V

    return-object v0

    :catchall_0
    move-exception p1

    .line 49
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 50
    sget-object p2, Lcom/facebook/react/bridge/ReactMarkerConstants;->CREATE_CATALYST_INSTANCE_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {p2}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 51
    throw p1
.end method

.method private x(Lcom/facebook/react/uimanager/u;Lcom/facebook/react/bridge/CatalystInstance;)V
    .locals 2

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.detachViewFromInstance()"

    .line 1
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 3
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getUIManagerType()I

    move-result v0

    const/4 v1, 0x2

    if-ne v0, v1, :cond_0

    .line 4
    const-class v0, Lcom/facebook/react/modules/fabric/ReactFabric;

    .line 5
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/CatalystInstance;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p2

    check-cast p2, Lcom/facebook/react/modules/fabric/ReactFabric;

    .line 6
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getRootViewTag()I

    move-result p1

    invoke-interface {p2, p1}, Lcom/facebook/react/modules/fabric/ReactFabric;->unmountComponentAtNode(I)V

    goto :goto_0

    .line 7
    :cond_0
    const-class v0, Lcom/facebook/react/modules/appregistry/AppRegistry;

    .line 8
    invoke-interface {p2, v0}, Lcom/facebook/react/bridge/CatalystInstance;->getJSModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/JavaScriptModule;

    move-result-object p2

    check-cast p2, Lcom/facebook/react/modules/appregistry/AppRegistry;

    .line 9
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getRootViewTag()I

    move-result p1

    invoke-interface {p2, p1}, Lcom/facebook/react/modules/appregistry/AppRegistry;->unmountApplicationComponentAtRootTag(I)V

    :goto_0
    return-void
.end method


# virtual methods
.method public A(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/react/bridge/ReactApplicationContext;",
            ")",
            "Ljava/util/List<",
            "Lcom/facebook/react/uimanager/ViewManager;",
            ">;"
        }
    .end annotation

    .line 1
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->CREATE_VIEW_MANAGERS_START:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    const-string v0, "createAllViewManagers"

    const-wide/16 v1, 0x0

    .line 2
    invoke-static {v1, v2, v0}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V

    .line 3
    :try_start_0
    iget-object v0, p0, Lcom/facebook/react/k;->x:Ljava/util/List;

    if-nez v0, :cond_2

    .line 4
    iget-object v0, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    monitor-enter v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    :try_start_1
    iget-object v3, p0, Lcom/facebook/react/k;->x:Ljava/util/List;

    if-nez v3, :cond_1

    .line 6
    new-instance v3, Ljava/util/ArrayList;

    invoke-direct {v3}, Ljava/util/ArrayList;-><init>()V

    iput-object v3, p0, Lcom/facebook/react/k;->x:Ljava/util/List;

    .line 7
    iget-object v3, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    invoke-interface {v3}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_0
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_0

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/facebook/react/o;

    .line 8
    iget-object v5, p0, Lcom/facebook/react/k;->x:Ljava/util/List;

    invoke-interface {v4, p1}, Lcom/facebook/react/o;->createViewManagers(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object v4

    invoke-interface {v5, v4}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_0

    .line 9
    :cond_0
    iget-object p1, p0, Lcom/facebook/react/k;->x:Ljava/util/List;

    monitor-exit v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    .line 10
    :goto_1
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 11
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->CREATE_VIEW_MANAGERS_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    return-object p1

    .line 12
    :cond_1
    :try_start_2
    monitor-exit v0

    goto :goto_2

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :try_start_3
    throw p1

    .line 13
    :cond_2
    :goto_2
    iget-object p1, p0, Lcom/facebook/react/k;->x:Ljava/util/List;
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    goto :goto_1

    :catchall_1
    move-exception p1

    .line 14
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 15
    sget-object v0, Lcom/facebook/react/bridge/ReactMarkerConstants;->CREATE_VIEW_MANAGERS_END:Lcom/facebook/react/bridge/ReactMarkerConstants;

    invoke-static {v0}, Lcom/facebook/react/bridge/ReactMarker;->logMarker(Lcom/facebook/react/bridge/ReactMarkerConstants;)V

    .line 16
    throw p1
.end method

.method public B()Ljava/util/List;
    .locals 10
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation

    const-string v0, "ReactInstanceManager.getViewManagerNames"

    const-wide/16 v1, 0x0

    .line 1
    invoke-static {v1, v2, v0}, Lcom/facebook/systrace/Systrace;->c(JLjava/lang/String;)V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k;->f:Ljava/util/List;

    if-nez v0, :cond_5

    .line 3
    iget-object v0, p0, Lcom/facebook/react/k;->l:Ljava/lang/Object;

    monitor-enter v0

    .line 4
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v3

    check-cast v3, Lcom/facebook/react/bridge/ReactApplicationContext;

    if-eqz v3, :cond_4

    .line 5
    invoke-virtual {v3}, Lcom/facebook/react/bridge/ReactContext;->hasActiveReactInstance()Z

    move-result v4

    if-nez v4, :cond_0

    goto :goto_1

    .line 6
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 7
    iget-object v4, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    monitor-enter v4

    .line 8
    :try_start_1
    iget-object v0, p0, Lcom/facebook/react/k;->f:Ljava/util/List;

    if-nez v0, :cond_3

    .line 9
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    .line 10
    iget-object v5, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    invoke-interface {v5}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v5

    :goto_0
    invoke-interface {v5}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-eqz v6, :cond_2

    invoke-interface {v5}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, Lcom/facebook/react/o;

    const-string v7, "ReactInstanceManager.getViewManagerName"

    .line 11
    invoke-static {v1, v2, v7}, Lcom/facebook/systrace/a;->a(JLjava/lang/String;)Lcom/facebook/systrace/a$b;

    move-result-object v7

    const-string v8, "Package"

    .line 12
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v9

    invoke-virtual {v9}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v9

    invoke-virtual {v7, v8, v9}, Lcom/facebook/systrace/a$b;->b(Ljava/lang/String;Ljava/lang/Object;)Lcom/facebook/systrace/a$b;

    .line 13
    invoke-virtual {v7}, Lcom/facebook/systrace/a$b;->c()V

    .line 14
    instance-of v7, v6, Lcom/facebook/react/u;

    if-eqz v7, :cond_1

    .line 15
    check-cast v6, Lcom/facebook/react/u;

    .line 16
    invoke-interface {v6, v3}, Lcom/facebook/react/u;->b(Lcom/facebook/react/bridge/ReactApplicationContext;)Ljava/util/List;

    move-result-object v6

    if-eqz v6, :cond_1

    .line 17
    invoke-interface {v0, v6}, Ljava/util/Set;->addAll(Ljava/util/Collection;)Z

    .line 18
    :cond_1
    invoke-static {v1, v2}, Lcom/facebook/systrace/a;->b(J)Lcom/facebook/systrace/a$b;

    move-result-object v6

    invoke-virtual {v6}, Lcom/facebook/systrace/a$b;->c()V

    goto :goto_0

    .line 19
    :cond_2
    invoke-static {v1, v2}, Lcom/facebook/systrace/Systrace;->g(J)V

    .line 20
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1, v0}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v1, p0, Lcom/facebook/react/k;->f:Ljava/util/List;

    .line 21
    :cond_3
    monitor-exit v4

    goto :goto_2

    :catchall_0
    move-exception v0

    monitor-exit v4
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw v0

    :cond_4
    :goto_1
    const/4 v1, 0x0

    .line 22
    :try_start_2
    monitor-exit v0

    return-object v1

    :catchall_1
    move-exception v1

    .line 23
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw v1

    .line 24
    :cond_5
    :goto_2
    new-instance v0, Ljava/util/ArrayList;

    iget-object v1, p0, Lcom/facebook/react/k;->f:Ljava/util/List;

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    return-object v0
.end method

.method public C()Z
    .locals 1

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/k;->r:Z

    return v0
.end method

.method public K(Landroid/app/Activity;IILandroid/content/Intent;)V
    .locals 1

    .line 1
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 2
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/facebook/react/bridge/ReactContext;->onActivityResult(Landroid/app/Activity;IILandroid/content/Intent;)V

    :cond_0
    return-void
.end method

.method public L()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    if-nez v0, :cond_0

    .line 3
    sget-object v0, Lcom/facebook/react/k;->y:Ljava/lang/String;

    const-string v1, "Instance detached from instance manager"

    invoke-static {v0, v1}, Lp1/b/d/d/a;->F(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    invoke-direct {p0}, Lcom/facebook/react/k;->E()V

    goto :goto_0

    .line 5
    :cond_0
    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    .line 6
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v0

    check-cast v0, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    if-eqz v0, :cond_1

    .line 7
    invoke-virtual {v0}, Lcom/facebook/react/modules/core/DeviceEventManagerModule;->emitHardwareBackPressed()V

    :cond_1
    :goto_0
    return-void
.end method

.method public M()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iget-boolean v0, p0, Lcom/facebook/react/k;->j:Z

    if-eqz v0, :cond_0

    .line 3
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lcom/facebook/react/devsupport/interfaces/d;->k(Z)V

    .line 4
    :cond_0
    invoke-direct {p0}, Lcom/facebook/react/k;->H()V

    const/4 v0, 0x0

    .line 5
    iput-object v0, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    return-void
.end method

.method public N(Landroid/app/Activity;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    if-ne p1, v0, :cond_0

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/k;->M()V

    :cond_0
    return-void
.end method

.method public O()V
    .locals 2

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    const/4 v0, 0x0

    .line 2
    iput-object v0, p0, Lcom/facebook/react/k;->o:Lcom/facebook/react/modules/core/b;

    .line 3
    iget-boolean v0, p0, Lcom/facebook/react/k;->j:Z

    if-eqz v0, :cond_0

    .line 4
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    const/4 v1, 0x0

    invoke-interface {v0, v1}, Lcom/facebook/react/devsupport/interfaces/d;->k(Z)V

    .line 5
    :cond_0
    invoke-direct {p0}, Lcom/facebook/react/k;->I()V

    return-void
.end method

.method public P(Landroid/app/Activity;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    invoke-static {v0}, Lcom/facebook/infer/annotation/a;->c(Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    if-ne p1, v0, :cond_0

    const/4 v0, 0x1

    goto :goto_0

    :cond_0
    const/4 v0, 0x0

    :goto_0
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "Pausing an activity that is not the current activity, this is incorrect! Current activity: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    .line 3
    invoke-virtual {v2}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v2, " Paused activity: "

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 4
    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    .line 5
    invoke-static {v0, p1}, Lcom/facebook/infer/annotation/a;->b(ZLjava/lang/String;)V

    .line 6
    invoke-virtual {p0}, Lcom/facebook/react/k;->O()V

    return-void
.end method

.method public Q(Landroid/app/Activity;)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iput-object p1, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    .line 3
    iget-boolean v0, p0, Lcom/facebook/react/k;->j:Z

    if-eqz v0, :cond_1

    .line 4
    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p1

    .line 5
    invoke-static {p1}, Landroidx/core/view/w;->T(Landroid/view/View;)Z

    move-result v0

    if-nez v0, :cond_0

    .line 6
    new-instance v0, Lcom/facebook/react/k$e;

    invoke-direct {v0, p0, p1}, Lcom/facebook/react/k$e;-><init>(Lcom/facebook/react/k;Landroid/view/View;)V

    invoke-virtual {p1, v0}, Landroid/view/View;->addOnAttachStateChangeListener(Landroid/view/View$OnAttachStateChangeListener;)V

    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    const/4 v0, 0x1

    invoke-interface {p1, v0}, Lcom/facebook/react/devsupport/interfaces/d;->k(Z)V

    :cond_1
    :goto_0
    const/4 p1, 0x0

    .line 8
    invoke-direct {p0, p1}, Lcom/facebook/react/k;->J(Z)V

    return-void
.end method

.method public R(Landroid/app/Activity;Lcom/facebook/react/modules/core/b;)V
    .locals 0

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iput-object p2, p0, Lcom/facebook/react/k;->o:Lcom/facebook/react/modules/core/b;

    .line 3
    invoke-virtual {p0, p1}, Lcom/facebook/react/k;->Q(Landroid/app/Activity;)V

    return-void
.end method

.method public T(Landroid/content/Intent;)V
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-nez v0, :cond_0

    .line 3
    sget-object p1, Lcom/facebook/react/k;->y:Ljava/lang/String;

    const-string v0, "Instance detached from instance manager"

    invoke-static {p1, v0}, Lp1/b/d/d/a;->F(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {p1}, Landroid/content/Intent;->getAction()Ljava/lang/String;

    move-result-object v1

    .line 5
    invoke-virtual {p1}, Landroid/content/Intent;->getData()Landroid/net/Uri;

    move-result-object v2

    if-eqz v2, :cond_2

    const-string v3, "android.intent.action.VIEW"

    .line 6
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v3

    if-nez v3, :cond_1

    const-string v3, "android.nfc.action.NDEF_DISCOVERED"

    .line 7
    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    .line 8
    :cond_1
    const-class v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    .line 9
    invoke-virtual {v0, v1}, Lcom/facebook/react/bridge/ReactContext;->getNativeModule(Ljava/lang/Class;)Lcom/facebook/react/bridge/NativeModule;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/modules/core/DeviceEventManagerModule;

    if-eqz v1, :cond_2

    .line 10
    invoke-virtual {v1, v2}, Lcom/facebook/react/modules/core/DeviceEventManagerModule;->emitNewIntentReceived(Landroid/net/Uri;)V

    .line 11
    :cond_2
    iget-object v1, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    invoke-virtual {v0, v1, p1}, Lcom/facebook/react/bridge/ReactContext;->onNewIntent(Landroid/app/Activity;Landroid/content/Intent;)V

    :goto_0
    return-void
.end method

.method public U(Z)V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    if-eqz v0, :cond_0

    .line 3
    invoke-virtual {v0, p1}, Lcom/facebook/react/bridge/ReactContext;->onWindowFocusChange(Z)V

    :cond_0
    return-void
.end method

.method public X()V
    .locals 2

    .line 1
    iget-boolean v0, p0, Lcom/facebook/react/k;->r:Z

    const-string v1, "recreateReactContextInBackground should only be called after the initial createReactContextInBackground call."

    invoke-static {v0, v1}, Lcom/facebook/infer/annotation/a;->b(ZLjava/lang/String;)V

    .line 2
    invoke-direct {p0}, Lcom/facebook/react/k;->a0()V

    return-void
.end method

.method public b0(Lcom/facebook/react/k$l;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/k;->q:Ljava/util/Collection;

    invoke-interface {v0, p1}, Ljava/util/Collection;->remove(Ljava/lang/Object;)Z

    return-void
.end method

.method public e0()V
    .locals 1

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v0}, Lcom/facebook/react/devsupport/interfaces/d;->t()V

    return-void
.end method

.method public m(Lcom/facebook/react/k$l;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/k;->q:Ljava/util/Collection;

    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method public n(Lcom/facebook/react/uimanager/u;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    invoke-interface {v0, p1}, Ljava/util/Set;->add(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-direct {p0, p1}, Lcom/facebook/react/k;->q(Lcom/facebook/react/uimanager/u;)V

    .line 4
    :cond_0
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v0

    .line 5
    iget-object v1, p0, Lcom/facebook/react/k;->d:Ljava/lang/Thread;

    if-nez v1, :cond_1

    if-eqz v0, :cond_1

    .line 6
    invoke-interface {p1}, Lcom/facebook/react/uimanager/u;->getState()Ljava/util/concurrent/atomic/AtomicInteger;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Ljava/util/concurrent/atomic/AtomicInteger;->compareAndSet(II)Z

    move-result v0

    if-eqz v0, :cond_1

    .line 7
    invoke-direct {p0, p1}, Lcom/facebook/react/k;->o(Lcom/facebook/react/uimanager/u;)V

    :cond_1
    return-void
.end method

.method public t()V
    .locals 2

    .line 1
    sget-object v0, Lcom/facebook/react/k;->y:Ljava/lang/String;

    const-string v1, "ReactInstanceManager.createReactContextInBackground()"

    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 3
    iget-boolean v0, p0, Lcom/facebook/react/k;->r:Z

    if-nez v0, :cond_0

    const/4 v0, 0x1

    .line 4
    iput-boolean v0, p0, Lcom/facebook/react/k;->r:Z

    .line 5
    invoke-direct {p0}, Lcom/facebook/react/k;->a0()V

    :cond_0
    return-void
.end method

.method public u(Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/facebook/react/k;->l:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    check-cast v1, Lcom/facebook/react/bridge/ReactApplicationContext;

    const/4 v2, 0x0

    if-eqz v1, :cond_3

    .line 3
    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->hasActiveReactInstance()Z

    move-result v3

    if-nez v3, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    .line 5
    iget-object v3, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    monitor-enter v3

    .line 6
    :try_start_1
    iget-object v0, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/facebook/react/o;

    .line 7
    instance-of v5, v4, Lcom/facebook/react/u;

    if-eqz v5, :cond_1

    .line 8
    check-cast v4, Lcom/facebook/react/u;

    .line 9
    invoke-interface {v4, v1, p1}, Lcom/facebook/react/u;->a(Lcom/facebook/react/bridge/ReactApplicationContext;Ljava/lang/String;)Lcom/facebook/react/uimanager/ViewManager;

    move-result-object v4

    if-eqz v4, :cond_1

    .line 10
    monitor-exit v3

    return-object v4

    .line 11
    :cond_2
    monitor-exit v3

    return-object v2

    :catchall_0
    move-exception p1

    monitor-exit v3
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    .line 12
    :cond_3
    :goto_0
    :try_start_2
    monitor-exit v0

    return-object v2

    :catchall_1
    move-exception p1

    .line 13
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1
.end method

.method public v()V
    .locals 4

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    invoke-static {}, Lp1/b/e/b/c;->a()Lp1/b/e/b/b;

    move-result-object v0

    sget-object v1, Lp1/b/e/c/a;->a:Lp1/b/e/a/a/a;

    const-string v2, "RNCore: Destroy"

    invoke-interface {v0, v1, v2}, Lp1/b/e/b/b;->c(Lp1/b/e/a/a/a;Ljava/lang/String;)V

    .line 3
    invoke-direct {p0}, Lcom/facebook/react/k;->F()V

    .line 4
    iget-object v0, p0, Lcom/facebook/react/k;->s:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_0

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager.destroy called: bail out, already destroying"

    .line 5
    invoke-static {v0, v1}, Lp1/b/d/d/a;->i(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    .line 6
    :cond_0
    sget-object v0, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/facebook/react/k;->s:Ljava/lang/Boolean;

    .line 7
    iget-boolean v0, p0, Lcom/facebook/react/k;->j:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    .line 8
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v0, v1}, Lcom/facebook/react/devsupport/interfaces/d;->k(Z)V

    .line 9
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    invoke-interface {v0}, Lcom/facebook/react/devsupport/interfaces/d;->d()V

    .line 10
    :cond_1
    invoke-direct {p0}, Lcom/facebook/react/k;->H()V

    .line 11
    iget-object v0, p0, Lcom/facebook/react/k;->d:Ljava/lang/Thread;

    const/4 v2, 0x0

    if-eqz v0, :cond_2

    .line 12
    iput-object v2, p0, Lcom/facebook/react/k;->d:Ljava/lang/Thread;

    .line 13
    :cond_2
    iget-object v0, p0, Lcom/facebook/react/k;->t:Lcom/facebook/react/d;

    iget-object v3, p0, Lcom/facebook/react/k;->n:Landroid/content/Context;

    invoke-virtual {v0, v3}, Lcom/facebook/react/d;->b(Landroid/content/Context;)V

    .line 14
    iget-object v0, p0, Lcom/facebook/react/k;->l:Ljava/lang/Object;

    monitor-enter v0

    .line 15
    :try_start_0
    iget-object v3, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    if-eqz v3, :cond_3

    .line 16
    iget-object v3, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    invoke-virtual {v3}, Lcom/facebook/react/bridge/ReactContext;->destroy()V

    .line 17
    iput-object v2, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    .line 18
    :cond_3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_2

    .line 19
    iput-boolean v1, p0, Lcom/facebook/react/k;->r:Z

    .line 20
    iput-object v2, p0, Lcom/facebook/react/k;->p:Landroid/app/Activity;

    .line 21
    invoke-static {}, Lcom/facebook/react/views/imagehelper/ResourceDrawableIdHelper;->getInstance()Lcom/facebook/react/views/imagehelper/ResourceDrawableIdHelper;

    move-result-object v0

    invoke-virtual {v0}, Lcom/facebook/react/views/imagehelper/ResourceDrawableIdHelper;->clear()V

    .line 22
    sget-object v0, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    iput-object v0, p0, Lcom/facebook/react/k;->s:Ljava/lang/Boolean;

    .line 23
    iget-object v1, p0, Lcom/facebook/react/k;->s:Ljava/lang/Boolean;

    monitor-enter v1

    .line 24
    :try_start_1
    iget-object v0, p0, Lcom/facebook/react/k;->s:Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Object;->notifyAll()V

    .line 25
    monitor-exit v1
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 26
    iget-object v0, p0, Lcom/facebook/react/k;->h:Ljava/util/List;

    monitor-enter v0

    .line 27
    :try_start_2
    iput-object v2, p0, Lcom/facebook/react/k;->f:Ljava/util/List;

    .line 28
    monitor-exit v0
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v0, "ReactNative"

    const-string v1, "ReactInstanceManager has been destroyed"

    .line 29
    invoke-static {v0, v1}, Lp1/b/d/d/a;->b(Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :catchall_0
    move-exception v1

    .line 30
    :try_start_3
    monitor-exit v0
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    throw v1

    :catchall_1
    move-exception v0

    .line 31
    :try_start_4
    monitor-exit v1
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_1

    throw v0

    :catchall_2
    move-exception v1

    .line 32
    :try_start_5
    monitor-exit v0
    :try_end_5
    .catchall {:try_start_5 .. :try_end_5} :catchall_2

    throw v1
.end method

.method public w(Lcom/facebook/react/uimanager/u;)V
    .locals 3

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/UiThreadUtil;->assertOnUiThread()V

    .line 2
    iget-object v0, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    monitor-enter v0

    .line 3
    :try_start_0
    iget-object v1, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    invoke-interface {v1, p1}, Ljava/util/Set;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_0

    .line 4
    invoke-virtual {p0}, Lcom/facebook/react/k;->y()Lcom/facebook/react/bridge/ReactContext;

    move-result-object v1

    .line 5
    iget-object v2, p0, Lcom/facebook/react/k;->a:Ljava/util/Set;

    invoke-interface {v2, p1}, Ljava/util/Set;->remove(Ljava/lang/Object;)Z

    if-eqz v1, :cond_0

    .line 6
    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->hasActiveReactInstance()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 7
    invoke-virtual {v1}, Lcom/facebook/react/bridge/ReactContext;->getCatalystInstance()Lcom/facebook/react/bridge/CatalystInstance;

    move-result-object v1

    invoke-direct {p0, p1, v1}, Lcom/facebook/react/k;->x(Lcom/facebook/react/uimanager/u;Lcom/facebook/react/bridge/CatalystInstance;)V

    .line 8
    :cond_0
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public y()Lcom/facebook/react/bridge/ReactContext;
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/k;->l:Ljava/lang/Object;

    monitor-enter v0

    .line 2
    :try_start_0
    iget-object v1, p0, Lcom/facebook/react/k;->m:Lcom/facebook/react/bridge/ReactContext;

    monitor-exit v0

    return-object v1

    :catchall_0
    move-exception v1

    .line 3
    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw v1
.end method

.method public z()Lcom/facebook/react/devsupport/interfaces/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/k;->i:Lcom/facebook/react/devsupport/interfaces/d;

    return-object v0
.end method

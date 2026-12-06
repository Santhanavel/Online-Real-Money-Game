.class public final Lcom/reactnativehmssdk/f;
.super Ljava/lang/Object;
.source "HMSRNSDK.kt"


# instance fields
.field private a:Llive/hms/video/e/h;

.field private b:Lcom/facebook/react/bridge/Promise;

.field private c:Lcom/reactnativehmssdk/HMSManager;

.field private d:Llive/hms/video/sdk/models/p;

.field private e:Lcom/facebook/react/bridge/ReactApplicationContext;

.field private f:Z

.field private g:Ljava/lang/String;

.field private h:Lcom/reactnativehmssdk/f;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReadableMap;Lcom/reactnativehmssdk/HMSManager;Ljava/lang/String;Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    const-string v0, "HmsDelegate"

    invoke-static {p2, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "sdkId"

    invoke-static {p3, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "reactApplicationContext"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/reactnativehmssdk/f;->c:Lcom/reactnativehmssdk/HMSManager;

    .line 3
    iput-object p4, p0, Lcom/reactnativehmssdk/f;->e:Lcom/facebook/react/bridge/ReactApplicationContext;

    .line 4
    iput-object p3, p0, Lcom/reactnativehmssdk/f;->g:Ljava/lang/String;

    .line 5
    iput-object p0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    .line 6
    sget-object p2, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    invoke-virtual {p2, p1}, Lcom/reactnativehmssdk/e;->t(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/media/settings/e;

    move-result-object p1

    if-nez p1, :cond_0

    .line 7
    new-instance p1, Llive/hms/video/e/h$a;

    invoke-direct {p1, p4}, Llive/hms/video/e/h$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1}, Llive/hms/video/e/h$a;->a()Llive/hms/video/e/h;

    move-result-object p1

    iput-object p1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    goto :goto_0

    .line 8
    :cond_0
    new-instance p2, Llive/hms/video/e/h$a;

    invoke-direct {p2, p4}, Llive/hms/video/e/h$a;-><init>(Landroid/content/Context;)V

    invoke-virtual {p2, p1}, Llive/hms/video/e/h$a;->b(Llive/hms/video/media/settings/e;)Llive/hms/video/e/h$a;

    invoke-virtual {p2}, Llive/hms/video/e/h$a;->a()Llive/hms/video/e/h;

    move-result-object p1

    iput-object p1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    :goto_0
    return-void
.end method

.method private final C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V
    .locals 1

    if-nez p1, :cond_0

    goto :goto_0

    :cond_0
    const-string v0, "102"

    .line 1
    invoke-interface {p1, v0, p2}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method private static final S(Lcom/reactnativehmssdk/f;)V
    .locals 3

    const-string v0, "this$0"

    invoke-static {p0, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, Lcom/reactnativehmssdk/f;->e:Lcom/facebook/react/bridge/ReactApplicationContext;

    const-class v2, Lcom/reactnativehmssdk/HmsScreenshareActivity;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v1, 0x10000000

    .line 2
    invoke-virtual {v0, v1}, Landroid/content/Intent;->setFlags(I)Landroid/content/Intent;

    .line 3
    iget-object v1, p0, Lcom/reactnativehmssdk/f;->g:Ljava/lang/String;

    const-string v2, "id"

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    .line 4
    iget-object p0, p0, Lcom/reactnativehmssdk/f;->e:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-virtual {p0, v0}, Landroid/content/ContextWrapper;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public static final synthetic b(Lcom/reactnativehmssdk/f;)Ljava/lang/String;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactnativehmssdk/f;->g:Ljava/lang/String;

    return-object p0
.end method

.method public static final synthetic c(Lcom/reactnativehmssdk/f;)Lcom/reactnativehmssdk/f;
    .locals 0

    .line 1
    iget-object p0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    return-object p0
.end method

.method public static final synthetic d(Lcom/reactnativehmssdk/f;Z)V
    .locals 0

    .line 1
    iput-boolean p1, p0, Lcom/reactnativehmssdk/f;->f:Z

    return-void
.end method

.method public static final synthetic e(Lcom/reactnativehmssdk/f;Llive/hms/video/sdk/models/p;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/reactnativehmssdk/f;->d:Llive/hms/video/sdk/models/p;

    return-void
.end method

.method private final k(Ljava/lang/String;)V
    .locals 13

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Llive/hms/video/error/HMSException;

    const/16 v3, 0x66

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v11, 0xe0

    const/4 v12, 0x0

    move-object v2, v1

    move-object v4, p1

    move-object v5, p1

    move-object v6, p1

    move-object v7, p1

    invoke-direct/range {v2 .. v12}, Llive/hms/video/error/HMSException;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/HashMap;ILkotlin/u/d/g;)V

    const-string p1, "event"

    const-string v2, "ON_ERROR"

    .line 3
    invoke-interface {v0, p1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->g:Ljava/lang/String;

    const-string v3, "id"

    invoke-interface {v0, v3, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    sget-object p1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {p1, v1}, Lcom/reactnativehmssdk/d;->d(Llive/hms/video/error/HMSException;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "error"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 6
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->c:Lcom/reactnativehmssdk/HMSManager;

    invoke-virtual {p1, v2, v0}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public static synthetic n(Lcom/reactnativehmssdk/f;Llive/hms/video/sdk/models/i;ILjava/lang/Object;)Lcom/facebook/react/bridge/ReadableMap;
    .locals 0

    and-int/lit8 p2, p2, 0x1

    if-eqz p2, :cond_0

    const/4 p1, 0x0

    .line 1
    :cond_0
    invoke-virtual {p0, p1}, Lcom/reactnativehmssdk/f;->m(Llive/hms/video/sdk/models/i;)Lcom/facebook/react/bridge/ReadableMap;

    move-result-object p0

    return-object p0
.end method

.method private final o(Ljava/lang/String;)V
    .locals 13

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 2
    new-instance v1, Llive/hms/video/error/HMSException;

    const/16 v3, 0x66

    const-string v4, "REQUIRED_KEYS_NOT_FOUND"

    const-string v5, "SEND_ALL_REQUIRED_KEYS"

    const/4 v8, 0x0

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/16 v11, 0xe0

    const/4 v12, 0x0

    move-object v2, v1

    move-object v6, p1

    move-object v7, p1

    invoke-direct/range {v2 .. v12}, Llive/hms/video/error/HMSException;-><init>(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;ZLjava/util/HashMap;ILkotlin/u/d/g;)V

    const-string p1, "event"

    const-string v2, "ON_ERROR"

    .line 3
    invoke-interface {v0, p1, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->g:Ljava/lang/String;

    const-string v3, "id"

    invoke-interface {v0, v3, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 5
    sget-object p1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {p1, v1}, Lcom/reactnativehmssdk/d;->d(Llive/hms/video/error/HMSException;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    const-string v1, "error"

    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 6
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->c:Lcom/reactnativehmssdk/HMSManager;

    invoke-virtual {p1, v2, v0}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public static synthetic z(Lcom/reactnativehmssdk/f;)V
    .locals 0

    invoke-static {p0}, Lcom/reactnativehmssdk/f;->S(Lcom/reactnativehmssdk/f;)V

    return-void
.end method


# virtual methods
.method public final A(Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v1, Lcom/reactnativehmssdk/f$i;

    invoke-direct {v1, p0, p1}, Lcom/reactnativehmssdk/f$i;-><init>(Lcom/reactnativehmssdk/f;Lcom/facebook/react/bridge/Promise;)V

    .line 3
    invoke-virtual {v0, v1}, Llive/hms/video/e/h;->r(Llive/hms/video/e/d;)V

    :goto_0
    return-void
.end method

.method public final B(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 6

    const-string v0, "credentials"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lcom/reactnativehmssdk/f;->f:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    const-string v0, "PREVIEW_ALREADY_IN_PROGRESS"

    invoke-direct {p1, v0}, Lcom/reactnativehmssdk/f;->k(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    const/4 v2, 0x0

    .line 4
    new-instance v3, Lkotlin/k;

    const-string v4, "username"

    const-string v5, "String"

    invoke-direct {v3, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v3, v1, v2

    new-instance v2, Lkotlin/k;

    const-string v3, "authToken"

    invoke-direct {v2, v3, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v3, 0x1

    aput-object v2, v1, v3

    .line 5
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    .line 6
    iput-boolean v3, p0, Lcom/reactnativehmssdk/f;->f:Z

    .line 7
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/e;->k(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/sdk/models/b;

    move-result-object p1

    .line 8
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_1

    goto :goto_0

    .line 9
    :cond_1
    new-instance v1, Lcom/reactnativehmssdk/f$j;

    invoke-direct {v1, p0}, Lcom/reactnativehmssdk/f$j;-><init>(Lcom/reactnativehmssdk/f;)V

    .line 10
    invoke-virtual {v0, p1, v1}, Llive/hms/video/e/h;->s(Llive/hms/video/sdk/models/b;Llive/hms/video/e/g;)V

    goto :goto_0

    :cond_2
    const-string p1, "preview: "

    .line 11
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final D()V
    .locals 6

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    sget-object v1, Llive/hms/video/utils/n;->a:Llive/hms/video/utils/n$a;

    invoke-virtual {v1, v0}, Llive/hms/video/utils/n$a;->a(Llive/hms/video/sdk/models/q;)Ljava/util/ArrayList;

    move-result-object v1

    :goto_0
    if-eqz v1, :cond_4

    .line 2
    new-instance v0, Lkotlin/u/d/x;

    invoke-direct {v0}, Lkotlin/u/d/x;-><init>()V

    .line 3
    invoke-virtual {v1}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_3

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/media/tracks/a;

    .line 4
    iget-object v3, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v3, :cond_2

    goto :goto_1

    :cond_2
    const-string v4, "audioTrack"

    .line 5
    invoke-static {v2, v4}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v4, 0x1

    .line 6
    new-instance v5, Lcom/reactnativehmssdk/f$k;

    invoke-direct {v5, v0}, Lcom/reactnativehmssdk/f$k;-><init>(Lkotlin/u/d/x;)V

    .line 7
    invoke-virtual {v3, v2, v4, v5}, Llive/hms/video/e/h;->h(Llive/hms/video/media/tracks/i;ZLlive/hms/video/e/d;)V

    goto :goto_1

    .line 8
    :cond_3
    iget-object v0, v0, Lkotlin/u/d/x;->a:Ljava/lang/Object;

    if-eqz v0, :cond_4

    .line 9
    iget-object v1, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    check-cast v0, Llive/hms/video/error/HMSException;

    invoke-virtual {v1, v0}, Lcom/reactnativehmssdk/f;->l(Llive/hms/video/error/HMSException;)V

    :cond_4
    return-void
.end method

.method public final E(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "peerId"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    aput-object v2, v1, v5

    new-instance v2, Lkotlin/k;

    const-string v5, "reason"

    invoke-direct {v2, v5, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x1

    aput-object v2, v1, v4

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_5

    .line 4
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 5
    sget-object v1, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v2, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v2

    :goto_0
    invoke-virtual {v1, v0, v2}, Lcom/reactnativehmssdk/e;->n(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/n;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 6
    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v1, :cond_1

    goto :goto_1

    .line 7
    :cond_1
    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 8
    new-instance v2, Lcom/reactnativehmssdk/f$l;

    invoke-direct {v2, p2, p0}, Lcom/reactnativehmssdk/f$l;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 9
    invoke-virtual {v1, v0, p1, v2}, Llive/hms/video/e/h;->t(Llive/hms/video/sdk/models/n;Ljava/lang/String;Llive/hms/video/e/d;)V

    goto :goto_1

    .line 10
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type kotlin.String"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 11
    :cond_3
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    const-string v0, "PEER_NOT_FOUND"

    invoke-direct {p1, v0}, Lcom/reactnativehmssdk/f;->k(Ljava/lang/String;)V

    if-nez p2, :cond_4

    goto :goto_1

    :cond_4
    const-string p1, "101"

    .line 12
    invoke-interface {p2, p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    const-string p1, "removePeer: "

    .line 13
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 14
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 15
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public final F()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/e/h;->l()[Llive/hms/video/sdk/models/n;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_8

    .line 2
    invoke-static {v0}, Lkotlin/u/d/b;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_8

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Llive/hms/video/sdk/models/n;

    .line 3
    invoke-virtual {v2}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object v3

    if-nez v3, :cond_2

    move-object v3, v1

    goto :goto_1

    :cond_2
    invoke-virtual {v3}, Llive/hms/video/media/tracks/f;->r()Z

    move-result v3

    invoke-static {v3}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v3

    :goto_1
    const-wide/high16 v4, 0x4024000000000000L    # 10.0

    if-eqz v3, :cond_4

    .line 4
    invoke-virtual {v3}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v3

    if-eqz v3, :cond_4

    .line 5
    invoke-virtual {v2}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object v3

    if-nez v3, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {v3, v4, v5}, Llive/hms/video/media/tracks/f;->t(D)V

    .line 6
    :cond_4
    :goto_2
    invoke-virtual {v2}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v2

    .line 7
    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :cond_5
    :goto_3
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llive/hms/video/media/tracks/i;

    .line 8
    invoke-virtual {v3}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v6

    sget-object v7, Llive/hms/video/media/tracks/HMSTrackType;->AUDIO:Llive/hms/video/media/tracks/HMSTrackType;

    if-ne v6, v7, :cond_5

    .line 9
    instance-of v6, v3, Llive/hms/video/media/tracks/f;

    if-eqz v6, :cond_6

    check-cast v3, Llive/hms/video/media/tracks/f;

    goto :goto_4

    :cond_6
    move-object v3, v1

    :goto_4
    if-nez v3, :cond_7

    goto :goto_3

    :cond_7
    invoke-virtual {v3, v4, v5}, Llive/hms/video/media/tracks/f;->t(D)V

    goto :goto_3

    :cond_8
    return-void
.end method

.method public final G(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "message"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    aput-object v2, v1, v5

    new-instance v2, Lkotlin/k;

    const-string v5, "type"

    invoke-direct {v2, v5, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x1

    aput-object v2, v1, v4

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    .line 4
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "null cannot be cast to non-null type kotlin.String"

    if-eqz v1, :cond_2

    .line 6
    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    .line 7
    new-instance v2, Lcom/reactnativehmssdk/f$m;

    invoke-direct {v2, p0, p2}, Lcom/reactnativehmssdk/f$m;-><init>(Lcom/reactnativehmssdk/f;Lcom/facebook/react/bridge/Promise;)V

    .line 8
    invoke-virtual {v0, v1, p1, v2}, Llive/hms/video/e/h;->u(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/e/f;)V

    goto :goto_0

    .line 9
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 10
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    const-string p1, "sendBroadcastMessage: "

    .line 11
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 12
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 13
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final H(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 7

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x3

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "message"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    aput-object v2, v1, v5

    new-instance v2, Lkotlin/k;

    const-string v5, "peerId"

    invoke-direct {v2, v5, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v6, 0x1

    aput-object v2, v1, v6

    new-instance v2, Lkotlin/k;

    const-string v6, "type"

    invoke-direct {v2, v6, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x2

    aput-object v2, v1, v4

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_6

    .line 4
    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 5
    sget-object v1, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v2, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v2

    :goto_0
    invoke-virtual {v1, v0, v2}, Lcom/reactnativehmssdk/e;->l(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/l;

    move-result-object v0

    if-eqz v0, :cond_4

    .line 6
    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v1, :cond_1

    goto :goto_1

    .line 7
    :cond_1
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type kotlin.String"

    if-eqz v2, :cond_3

    .line 8
    invoke-interface {p1, v6}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 9
    new-instance v3, Lcom/reactnativehmssdk/f$n;

    invoke-direct {v3, p0, p2}, Lcom/reactnativehmssdk/f$n;-><init>(Lcom/reactnativehmssdk/f;Lcom/facebook/react/bridge/Promise;)V

    .line 10
    invoke-virtual {v1, v2, p1, v0, v3}, Llive/hms/video/e/h;->v(Ljava/lang/String;Ljava/lang/String;Llive/hms/video/sdk/models/l;Llive/hms/video/e/f;)V

    goto :goto_1

    .line 11
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 12
    :cond_3
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 13
    :cond_4
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    const-string v0, "PEER_NOT_FOUND"

    invoke-direct {p1, v0}, Lcom/reactnativehmssdk/f;->k(Ljava/lang/String;)V

    if-nez p2, :cond_5

    goto :goto_1

    :cond_5
    const-string p1, "101"

    .line 14
    invoke-interface {p2, p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_6
    const-string p1, "sendDirectMessage: "

    .line 15
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 17
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public final I(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 7

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x3

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "message"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    aput-object v2, v1, v5

    new-instance v2, Lkotlin/k;

    const-string v5, "roles"

    const-string v6, "Array"

    invoke-direct {v2, v5, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v6, 0x1

    aput-object v2, v1, v6

    new-instance v2, Lkotlin/k;

    const-string v6, "type"

    invoke-direct {v2, v6, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x2

    aput-object v2, v1, v4

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_6

    .line 4
    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object v0

    :goto_0
    instance-of v2, v0, Ljava/util/ArrayList;

    if-eqz v2, :cond_1

    goto :goto_1

    :cond_1
    move-object v0, v1

    .line 5
    :goto_1
    iget-object v2, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v2, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {v2}, Llive/hms/video/e/h;->m()Ljava/util/List;

    move-result-object v1

    .line 6
    :goto_2
    sget-object v2, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    invoke-virtual {v2, v0, v1}, Lcom/reactnativehmssdk/e;->q(Ljava/util/ArrayList;Ljava/util/List;)Ljava/util/List;

    move-result-object v0

    .line 7
    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v1, :cond_3

    goto :goto_3

    .line 8
    :cond_3
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type kotlin.String"

    if-eqz v2, :cond_5

    .line 9
    invoke-interface {p1, v6}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_4

    .line 10
    new-instance v3, Lcom/reactnativehmssdk/f$o;

    invoke-direct {v3, p0, p2}, Lcom/reactnativehmssdk/f$o;-><init>(Lcom/reactnativehmssdk/f;Lcom/facebook/react/bridge/Promise;)V

    .line 11
    invoke-virtual {v1, v2, p1, v0, v3}, Llive/hms/video/e/h;->w(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/f;)V

    goto :goto_3

    .line 12
    :cond_4
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 13
    :cond_5
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_6
    const-string p1, "sendGroupMessage: "

    .line 14
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 16
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_3
    return-void
.end method

.method public final J(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isMute"

    .line 1
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v0, p1}, Llive/hms/video/media/tracks/c;->u(Z)V

    :goto_0
    return-void
.end method

.method public final K(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 1

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "isMute"

    .line 1
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    .line 2
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v0, p1}, Llive/hms/video/media/tracks/e;->y(Z)V

    :goto_0
    return-void
.end method

.method public final L(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "trackId"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    new-instance v2, Lkotlin/k;

    const-string v4, "playbackAllowed"

    const-string v5, "Boolean"

    invoke-direct {v2, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x1

    aput-object v2, v1, v5

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    .line 4
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    .line 6
    sget-object v1, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v2, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v3, 0x0

    if-nez v2, :cond_0

    move-object v2, v3

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v2

    :goto_0
    invoke-virtual {v1, v0, v2}, Lcom/reactnativehmssdk/e;->m(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/f;

    move-result-object v1

    .line 7
    sget-object v2, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v4, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v4, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v4}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v3

    :goto_1
    invoke-virtual {v2, v0, v3}, Lcom/reactnativehmssdk/e;->o(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/g;

    move-result-object v0

    if-eqz v1, :cond_2

    .line 8
    invoke-virtual {v1, p1}, Llive/hms/video/media/tracks/f;->s(Z)V

    goto :goto_2

    :cond_2
    if-eqz v0, :cond_4

    .line 9
    invoke-virtual {v0, p1}, Llive/hms/video/media/tracks/g;->B(Z)V

    goto :goto_2

    :cond_3
    const-string p1, "setPlaybackAllowed: "

    .line 10
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    :cond_4
    :goto_2
    return-void
.end method

.method public final M(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x1

    new-array v2, v1, [Lkotlin/k;

    new-instance v3, Lkotlin/k;

    const-string v4, "mute"

    const-string v5, "Boolean"

    invoke-direct {v3, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    aput-object v3, v2, v5

    invoke-virtual {v0, p1, v2}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_7

    .line 2
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    .line 3
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v2, 0x0

    if-nez v0, :cond_0

    move-object v0, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/e/h;->l()[Llive/hms/video/sdk/models/n;

    move-result-object v0

    :goto_0
    if-eqz v0, :cond_8

    .line 4
    invoke-static {v0}, Lkotlin/u/d/b;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_4

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Llive/hms/video/sdk/models/n;

    .line 5
    invoke-virtual {v3}, Llive/hms/video/sdk/models/l;->i()Ljava/lang/String;

    move-result-object v3

    .line 6
    sget-object v4, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v5, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v5, :cond_1

    move-object v5, v2

    goto :goto_2

    :cond_1
    invoke-virtual {v5}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v5

    :goto_2
    invoke-virtual {v4, v3, v5}, Lcom/reactnativehmssdk/e;->n(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/n;

    move-result-object v3

    if-nez v3, :cond_2

    move-object v3, v2

    goto :goto_3

    .line 7
    :cond_2
    invoke-virtual {v3}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object v3

    :goto_3
    if-nez v3, :cond_3

    goto :goto_1

    :cond_3
    xor-int/lit8 v4, p1, 0x1

    invoke-virtual {v3, v4}, Llive/hms/video/media/tracks/f;->s(Z)V

    goto :goto_1

    .line 8
    :cond_4
    sget-object p1, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_5

    move-object v0, v2

    goto :goto_4

    :cond_5
    invoke-virtual {v0}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v0

    :goto_4
    invoke-virtual {p1, v0}, Lcom/reactnativehmssdk/d;->p(Llive/hms/video/sdk/models/h;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    .line 9
    sget-object v0, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v1, :cond_6

    goto :goto_5

    :cond_6
    invoke-virtual {v1}, Llive/hms/video/e/h;->l()[Llive/hms/video/sdk/models/n;

    move-result-object v2

    :goto_5
    invoke-virtual {v0, v2}, Lcom/reactnativehmssdk/d;->y([Llive/hms/video/sdk/models/n;)Lcom/facebook/react/bridge/WritableArray;

    move-result-object v0

    .line 10
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "createMap()"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "localPeer"

    .line 11
    invoke-interface {v1, v2, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    const-string p1, "remotePeers"

    .line 12
    invoke-interface {v1, p1, v0}, Lcom/facebook/react/bridge/WritableMap;->putArray(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableArray;)V

    .line 13
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->g:Ljava/lang/String;

    const-string v0, "id"

    invoke-interface {v1, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 14
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->c:Lcom/reactnativehmssdk/HMSManager;

    const-string v0, "ON_PEER_UPDATE"

    invoke-virtual {p1, v0, v1}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    goto :goto_6

    :cond_7
    const-string p1, "setPlaybackForAllAudio: "

    .line 15
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    :cond_8
    :goto_6
    return-void
.end method

.method public final N(Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/reactnativehmssdk/f;->b:Lcom/facebook/react/bridge/Promise;

    return-void
.end method

.method public final O(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 8

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "trackId"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    new-instance v2, Lkotlin/k;

    const-string v4, "volume"

    const-string v5, "Float"

    invoke-direct {v2, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x1

    aput-object v2, v1, v5

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_9

    .line 4
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getDouble(Ljava/lang/String;)D

    move-result-wide v1

    .line 6
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v3, 0x0

    if-nez p1, :cond_0

    move-object p1, v3

    goto :goto_0

    :cond_0
    invoke-virtual {p1}, Llive/hms/video/e/h;->l()[Llive/hms/video/sdk/models/n;

    move-result-object p1

    :goto_0
    if-eqz p1, :cond_8

    .line 7
    invoke-static {p1}, Lkotlin/u/d/b;->a([Ljava/lang/Object;)Ljava/util/Iterator;

    move-result-object p1

    :cond_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_7

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Llive/hms/video/sdk/models/n;

    .line 8
    invoke-virtual {v4}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object v5

    if-nez v5, :cond_2

    move-object v5, v3

    goto :goto_1

    :cond_2
    invoke-virtual {v5}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v5

    .line 9
    :goto_1
    invoke-static {v5, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_4

    .line 10
    invoke-virtual {v4}, Llive/hms/video/sdk/models/n;->q()Llive/hms/video/media/tracks/f;

    move-result-object p1

    if-nez p1, :cond_3

    goto :goto_2

    :cond_3
    invoke-virtual {p1, v1, v2}, Llive/hms/video/media/tracks/f;->t(D)V

    :goto_2
    return-void

    .line 11
    :cond_4
    invoke-virtual {v4}, Llive/hms/video/sdk/models/l;->c()Ljava/util/List;

    move-result-object v4

    invoke-interface {v4}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v4

    :cond_5
    invoke-interface {v4}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_1

    invoke-interface {v4}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Llive/hms/video/media/tracks/i;

    .line 12
    invoke-virtual {v5}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v6

    invoke-static {v6, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v6

    if-eqz v6, :cond_5

    invoke-virtual {v5}, Llive/hms/video/media/tracks/i;->f()Llive/hms/video/media/tracks/HMSTrackType;

    move-result-object v6

    sget-object v7, Llive/hms/video/media/tracks/HMSTrackType;->AUDIO:Llive/hms/video/media/tracks/HMSTrackType;

    if-ne v6, v7, :cond_5

    .line 13
    instance-of v6, v5, Llive/hms/video/media/tracks/f;

    if-eqz v6, :cond_6

    check-cast v5, Llive/hms/video/media/tracks/f;

    goto :goto_3

    :cond_6
    move-object v5, v3

    :goto_3
    if-eqz v5, :cond_5

    .line 14
    invoke-virtual {v5, v1, v2}, Llive/hms/video/media/tracks/f;->t(D)V

    return-void

    :cond_7
    const-string p1, "TRACKID_NOT_MATCHED"

    .line 15
    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/f;->k(Ljava/lang/String;)V

    goto :goto_4

    :cond_8
    const-string p1, "REMOTE_PEERS_NOT_FOUND"

    .line 16
    invoke-direct {p0, p1}, Lcom/reactnativehmssdk/f;->k(Ljava/lang/String;)V

    goto :goto_4

    :cond_9
    const-string p1, "setVolume: "

    .line 17
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 18
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    :goto_4
    return-void
.end method

.method public final P(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x1

    new-array v1, v1, [Lkotlin/k;

    new-instance v2, Lkotlin/k;

    const-string v3, "meetingURLVariants"

    const-string v4, "Array"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    .line 2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    invoke-interface {v0}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object v0

    :goto_0
    instance-of v2, v0, Ljava/util/ArrayList;

    if-eqz v2, :cond_1

    move-object v1, v0

    .line 3
    :cond_1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    invoke-virtual {v0, v1}, Lcom/reactnativehmssdk/e;->h(Ljava/util/ArrayList;)Ljava/util/List;

    move-result-object v0

    .line 4
    sget-object v1, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    invoke-virtual {v1, p1}, Lcom/reactnativehmssdk/e;->i(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/sdk/models/g;

    move-result-object p1

    .line 5
    new-instance v1, Llive/hms/video/sdk/models/c;

    invoke-direct {v1, v0, p1}, Llive/hms/video/sdk/models/c;-><init>(Ljava/util/List;Llive/hms/video/sdk/models/g;)V

    .line 6
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez p1, :cond_2

    goto :goto_1

    .line 7
    :cond_2
    new-instance v0, Lcom/reactnativehmssdk/f$p;

    invoke-direct {v0, p2, p0}, Lcom/reactnativehmssdk/f$p;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 8
    invoke-virtual {p1, v1, v0}, Llive/hms/video/e/h;->x(Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;)V

    goto :goto_1

    :cond_3
    const-string p1, "startHLSStreaming: "

    .line 9
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 11
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public final Q(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 12

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "record"

    const-string v4, "Boolean"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    new-instance v2, Lkotlin/k;

    const-string v4, "meetingURL"

    const-string v5, "String"

    invoke-direct {v2, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x1

    aput-object v2, v1, v5

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    .line 4
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v8

    .line 5
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    if-eqz v6, :cond_2

    const-string v0, "rtmpURLs"

    .line 6
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-nez p1, :cond_0

    .line 7
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createArray()Lcom/facebook/react/bridge/WritableArray;

    move-result-object p1

    .line 8
    :cond_0
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/e;->r(Lcom/facebook/react/bridge/ReadableArray;)Ljava/util/List;

    move-result-object v7

    .line 9
    new-instance p1, Llive/hms/video/sdk/models/m;

    const/4 v9, 0x0

    const/16 v10, 0x8

    const/4 v11, 0x0

    move-object v5, p1

    invoke-direct/range {v5 .. v11}, Llive/hms/video/sdk/models/m;-><init>(Ljava/lang/String;Ljava/util/List;ZLlive/hms/video/media/settings/d;ILkotlin/u/d/g;)V

    .line 10
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_1

    goto :goto_0

    .line 11
    :cond_1
    new-instance v1, Lcom/reactnativehmssdk/f$q;

    invoke-direct {v1, p2, p0}, Lcom/reactnativehmssdk/f$q;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 12
    invoke-virtual {v0, p1, v1}, Llive/hms/video/e/h;->y(Llive/hms/video/sdk/models/m;Llive/hms/video/e/d;)V

    goto :goto_0

    .line 13
    :cond_2
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type kotlin.String"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    const-string p1, "startRTMPOrRecording: "

    .line 14
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 15
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 16
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final R(Lcom/facebook/react/bridge/Promise;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/reactnativehmssdk/f;->b:Lcom/facebook/react/bridge/Promise;

    .line 2
    new-instance p1, Lcom/reactnativehmssdk/b;

    invoke-direct {p1, p0}, Lcom/reactnativehmssdk/b;-><init>(Lcom/reactnativehmssdk/f;)V

    invoke-static {p1}, Lcom/facebook/react/bridge/UiThreadUtil;->runOnUiThread(Ljava/lang/Runnable;)V

    return-void
.end method

.method public final T(Lcom/facebook/react/bridge/Promise;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    const/4 v1, 0x0

    .line 2
    new-instance v2, Lcom/reactnativehmssdk/f$r;

    invoke-direct {v2, p1, p0}, Lcom/reactnativehmssdk/f$r;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 3
    invoke-virtual {v0, v1, v2}, Llive/hms/video/e/h;->B(Llive/hms/video/sdk/models/c;Llive/hms/video/e/d;)V

    :goto_0
    return-void
.end method

.method public final U(Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v1, Lcom/reactnativehmssdk/f$s;

    invoke-direct {v1, p1, p0}, Lcom/reactnativehmssdk/f$s;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 3
    invoke-virtual {v0, v1}, Llive/hms/video/e/h;->C(Llive/hms/video/e/d;)V

    :goto_0
    return-void
.end method

.method public final V(Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    .line 2
    :cond_0
    new-instance v1, Lcom/reactnativehmssdk/f$t;

    invoke-direct {v1, p0, p1}, Lcom/reactnativehmssdk/f$t;-><init>(Lcom/reactnativehmssdk/f;Lcom/facebook/react/bridge/Promise;)V

    .line 3
    invoke-virtual {v0, v1}, Llive/hms/video/e/h;->D(Llive/hms/video/e/d;)V

    :goto_0
    return-void
.end method

.method public final W()V
    .locals 8

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v0

    if-nez v0, :cond_1

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->r()Llive/hms/video/media/tracks/e;

    move-result-object v0

    if-nez v0, :cond_2

    goto :goto_0

    :cond_2
    invoke-virtual {v0}, Llive/hms/video/media/tracks/i;->h()Z

    move-result v0

    if-nez v0, :cond_3

    const/4 v1, 0x1

    :cond_3
    :goto_0
    if-eqz v1, :cond_4

    .line 2
    sget-object v2, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v3, 0x0

    const/4 v4, 0x0

    new-instance v5, Lcom/reactnativehmssdk/f$u;

    const/4 v0, 0x0

    invoke-direct {v5, p0, v0}, Lcom/reactnativehmssdk/f$u;-><init>(Lcom/reactnativehmssdk/f;Lkotlin/t/d;)V

    const/4 v6, 0x3

    const/4 v7, 0x0

    invoke-static/range {v2 .. v7}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    :cond_4
    return-void
.end method

.method public final a(Lcom/facebook/react/bridge/Promise;)V
    .locals 3

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->d:Llive/hms/video/sdk/models/p;

    if-eqz v0, :cond_1

    .line 2
    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v1, :cond_0

    goto :goto_0

    .line 3
    :cond_0
    invoke-static {v0}, Lkotlin/u/d/l;->c(Ljava/lang/Object;)V

    .line 4
    new-instance v2, Lcom/reactnativehmssdk/f$a;

    invoke-direct {v2, p1, p0}, Lcom/reactnativehmssdk/f$a;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 5
    invoke-virtual {v1, v0, v2}, Llive/hms/video/e/h;->a(Llive/hms/video/sdk/models/p;Llive/hms/video/e/d;)V

    :goto_0
    const/4 p1, 0x0

    .line 6
    iput-object p1, p0, Lcom/reactnativehmssdk/f;->d:Llive/hms/video/sdk/models/p;

    goto :goto_1

    :cond_1
    const-string v0, "acceptRoleChange: recentRoleChangeRequest null"

    .line 7
    iget-object v1, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v1, v0}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 8
    invoke-direct {p0, p1, v0}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method public final f(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x1

    new-array v1, v1, [Lkotlin/k;

    new-instance v2, Lkotlin/k;

    const-string v3, "metadata"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    .line 2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_2

    .line 3
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    .line 4
    :cond_0
    new-instance v1, Lcom/reactnativehmssdk/f$b;

    invoke-direct {v1, p2, p0}, Lcom/reactnativehmssdk/f$b;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 5
    invoke-virtual {v0, p1, v1}, Llive/hms/video/e/h;->e(Ljava/lang/String;Llive/hms/video/e/d;)V

    goto :goto_0

    :cond_1
    const-string p1, "changeMetadata: "

    .line 6
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 7
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 8
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :cond_2
    :goto_0
    return-void
.end method

.method public final g(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x1

    new-array v1, v1, [Lkotlin/k;

    new-instance v2, Lkotlin/k;

    const-string v3, "name"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    .line 2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    const-string v0, ""

    .line 3
    invoke-static {p1, v0}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    .line 4
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    new-instance v1, Lcom/reactnativehmssdk/f$c;

    invoke-direct {v1, p2, p0}, Lcom/reactnativehmssdk/f$c;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 6
    invoke-virtual {v0, p1, v1}, Llive/hms/video/e/h;->f(Ljava/lang/String;Llive/hms/video/e/d;)V

    goto :goto_0

    .line 7
    :cond_1
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    const-string v0, "NAME_UNDEFINED"

    invoke-direct {p1, v0}, Lcom/reactnativehmssdk/f;->k(Ljava/lang/String;)V

    if-nez p2, :cond_2

    goto :goto_0

    :cond_2
    const-string p1, "101"

    .line 8
    invoke-interface {p2, p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    :cond_3
    const-string p1, "changeName: "

    .line 9
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 10
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 11
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final h(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 7

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x3

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "peerId"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    aput-object v2, v1, v5

    new-instance v2, Lkotlin/k;

    const-string v5, "role"

    invoke-direct {v2, v5, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x1

    aput-object v2, v1, v4

    new-instance v2, Lkotlin/k;

    const-string v4, "force"

    const-string v6, "Boolean"

    invoke-direct {v2, v4, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v6, 0x2

    aput-object v2, v1, v6

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_3

    .line 4
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-interface {p1, v5}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    .line 6
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    if-eqz v0, :cond_4

    if-eqz v1, :cond_4

    .line 7
    sget-object v2, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v3, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v4, 0x0

    if-nez v3, :cond_0

    move-object v3, v4

    goto :goto_0

    :cond_0
    invoke-virtual {v3}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v3

    :goto_0
    invoke-virtual {v2, v0, v3}, Lcom/reactnativehmssdk/e;->l(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/sdk/models/l;

    move-result-object v0

    .line 8
    sget-object v2, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v3, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Llive/hms/video/e/h;->m()Ljava/util/List;

    move-result-object v4

    :goto_1
    invoke-virtual {v2, v1, v4}, Lcom/reactnativehmssdk/e;->p(Ljava/lang/String;Ljava/util/List;)Llive/hms/video/sdk/models/z/b;

    move-result-object v1

    if-eqz v1, :cond_4

    if-eqz v0, :cond_4

    .line 9
    iget-object v2, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v2, :cond_2

    goto :goto_2

    .line 10
    :cond_2
    new-instance v3, Lcom/reactnativehmssdk/f$d;

    invoke-direct {v3, p2, p0}, Lcom/reactnativehmssdk/f$d;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 11
    invoke-virtual {v2, v0, v1, p1, v3}, Llive/hms/video/e/h;->g(Llive/hms/video/sdk/models/l;Llive/hms/video/sdk/models/z/b;ZLlive/hms/video/e/d;)V

    goto :goto_2

    :cond_3
    const-string p1, "changeRole: "

    .line 12
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 13
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 14
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :cond_4
    :goto_2
    return-void
.end method

.method public final i(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "trackId"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    new-instance v2, Lkotlin/k;

    const-string v4, "mute"

    const-string v5, "Boolean"

    invoke-direct {v2, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x1

    aput-object v2, v1, v5

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    .line 4
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    .line 5
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    .line 6
    sget-object v1, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v2, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v2, :cond_0

    const/4 v2, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v2}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v2

    :goto_0
    invoke-virtual {v1, v0, v2}, Lcom/reactnativehmssdk/e;->s(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/i;

    move-result-object v0

    if-eqz v0, :cond_3

    .line 7
    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v1, :cond_1

    goto :goto_1

    .line 8
    :cond_1
    new-instance v2, Lcom/reactnativehmssdk/f$e;

    invoke-direct {v2, p2, p0}, Lcom/reactnativehmssdk/f$e;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 9
    invoke-virtual {v1, v0, p1, v2}, Llive/hms/video/e/h;->h(Llive/hms/video/media/tracks/i;ZLlive/hms/video/e/d;)V

    goto :goto_1

    :cond_2
    const-string p1, "changeTrackState: "

    .line 10
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 12
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :cond_3
    :goto_1
    return-void
.end method

.method public final j(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 12

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x1

    new-array v2, v1, [Lkotlin/k;

    new-instance v3, Lkotlin/k;

    const-string v4, "mute"

    const-string v5, "Boolean"

    invoke-direct {v3, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x0

    aput-object v3, v2, v5

    invoke-virtual {v0, p1, v2}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_7

    .line 2
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result v7

    .line 3
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    new-array v2, v1, [Lkotlin/k;

    new-instance v3, Lkotlin/k;

    const-string v4, "type"

    const-string v6, "String"

    invoke-direct {v3, v4, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v3, v2, v5

    invoke-virtual {v0, p1, v2}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v0

    const/4 v2, 0x0

    if-eqz v0, :cond_1

    .line 4
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sget-object v3, Llive/hms/video/media/tracks/HMSTrackType;->AUDIO:Llive/hms/video/media/tracks/HMSTrackType;

    invoke-virtual {v3}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-static {v0, v3}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_0

    sget-object v0, Llive/hms/video/media/tracks/HMSTrackType;->AUDIO:Llive/hms/video/media/tracks/HMSTrackType;

    goto :goto_0

    .line 5
    :cond_0
    sget-object v0, Llive/hms/video/media/tracks/HMSTrackType;->VIDEO:Llive/hms/video/media/tracks/HMSTrackType;

    :goto_0
    move-object v8, v0

    goto :goto_1

    :cond_1
    move-object v8, v2

    .line 6
    :goto_1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    new-array v3, v1, [Lkotlin/k;

    new-instance v4, Lkotlin/k;

    const-string v9, "source"

    invoke-direct {v4, v9, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v4, v3, v5

    invoke-virtual {v0, p1, v3}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v0

    if-eqz v0, :cond_2

    .line 7
    invoke-interface {p1, v9}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    move-object v9, v0

    goto :goto_2

    :cond_2
    move-object v9, v2

    .line 8
    :goto_2
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    new-array v1, v1, [Lkotlin/k;

    new-instance v3, Lkotlin/k;

    const-string v4, "roles"

    const-string v6, "Array"

    invoke-direct {v3, v4, v6}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v3, v1, v5

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->a(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Z

    move-result v0

    if-eqz v0, :cond_4

    .line 9
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getArray(Ljava/lang/String;)Lcom/facebook/react/bridge/ReadableArray;

    move-result-object p1

    if-nez p1, :cond_3

    move-object p1, v2

    goto :goto_3

    :cond_3
    invoke-interface {p1}, Lcom/facebook/react/bridge/ReadableArray;->toArrayList()Ljava/util/ArrayList;

    move-result-object p1

    :goto_3
    instance-of v0, p1, Ljava/util/ArrayList;

    if-eqz v0, :cond_4

    goto :goto_4

    :cond_4
    move-object p1, v2

    .line 10
    :goto_4
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_5

    goto :goto_5

    :cond_5
    invoke-virtual {v0}, Llive/hms/video/e/h;->m()Ljava/util/List;

    move-result-object v2

    .line 11
    :goto_5
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    invoke-virtual {v0, p1, v2}, Lcom/reactnativehmssdk/e;->q(Ljava/util/ArrayList;Ljava/util/List;)Ljava/util/List;

    move-result-object v10

    .line 12
    iget-object v6, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v6, :cond_6

    goto :goto_6

    .line 13
    :cond_6
    new-instance v11, Lcom/reactnativehmssdk/f$f;

    invoke-direct {v11, p2, p0}, Lcom/reactnativehmssdk/f$f;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 14
    invoke-virtual/range {v6 .. v11}, Llive/hms/video/e/h;->i(ZLlive/hms/video/media/tracks/HMSTrackType;Ljava/lang/String;Ljava/util/List;Llive/hms/video/e/d;)V

    goto :goto_6

    :cond_7
    const-string p1, "changeTrackStateForRoles: "

    .line 15
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 16
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 17
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_6
    return-void
.end method

.method public final l(Llive/hms/video/error/HMSException;)V
    .locals 5

    const-string v0, "error"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v1

    const-string v2, "createMap()"

    invoke-static {v1, v2}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v2, "event"

    const-string v3, "ON_ERROR"

    .line 2
    invoke-interface {v1, v2, v3}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v2, p0, Lcom/reactnativehmssdk/f;->g:Ljava/lang/String;

    const-string v4, "id"

    invoke-interface {v1, v4, v2}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    .line 4
    sget-object v2, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    invoke-virtual {v2, p1}, Lcom/reactnativehmssdk/d;->d(Llive/hms/video/error/HMSException;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object p1

    invoke-interface {v1, v0, p1}, Lcom/facebook/react/bridge/WritableMap;->putMap(Ljava/lang/String;Lcom/facebook/react/bridge/ReadableMap;)V

    .line 5
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->c:Lcom/reactnativehmssdk/HMSManager;

    invoke-virtual {p1, v3, v1}, Lcom/reactnativehmssdk/HMSManager;->emitEvent(Ljava/lang/String;Lcom/facebook/react/bridge/WritableMap;)V

    return-void
.end method

.method public final m(Llive/hms/video/sdk/models/i;)Lcom/facebook/react/bridge/ReadableMap;
    .locals 3

    if-eqz p1, :cond_0

    .line 1
    invoke-virtual {p1}, Llive/hms/video/sdk/models/i;->a()Ljava/lang/String;

    move-result-object p1

    goto :goto_0

    :cond_0
    const-string p1, "function call executed successfully"

    .line 2
    :goto_0
    invoke-static {}, Lcom/facebook/react/bridge/Arguments;->createMap()Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    const-string v1, "createMap()"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    const/4 v1, 0x1

    const-string v2, "success"

    .line 3
    invoke-interface {v0, v2, v1}, Lcom/facebook/react/bridge/WritableMap;->putBoolean(Ljava/lang/String;Z)V

    const-string v1, "message"

    .line 4
    invoke-interface {v0, v1, p1}, Lcom/facebook/react/bridge/WritableMap;->putString(Ljava/lang/String;Ljava/lang/String;)V

    return-object v0
.end method

.method public final p(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 6

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    .line 2
    new-instance v2, Lkotlin/k;

    const-string v3, "lock"

    const-string v4, "Boolean"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    new-instance v2, Lkotlin/k;

    const-string v4, "reason"

    const-string v5, "String"

    invoke-direct {v2, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v5, 0x1

    aput-object v2, v1, v5

    .line 3
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_2

    .line 4
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_0

    goto :goto_0

    .line 5
    :cond_0
    invoke-interface {p1, v4}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v1, :cond_1

    .line 6
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getBoolean(Ljava/lang/String;)Z

    move-result p1

    .line 7
    new-instance v2, Lcom/reactnativehmssdk/f$g;

    invoke-direct {v2, p2, p0}, Lcom/reactnativehmssdk/f$g;-><init>(Lcom/facebook/react/bridge/Promise;Lcom/reactnativehmssdk/f;)V

    .line 8
    invoke-virtual {v0, v1, p1, v2}, Llive/hms/video/e/h;->j(Ljava/lang/String;ZLlive/hms/video/e/d;)V

    goto :goto_0

    .line 9
    :cond_1
    new-instance p1, Ljava/lang/NullPointerException;

    const-string p2, "null cannot be cast to non-null type kotlin.String"

    invoke-direct {p1, p2}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    const-string p1, "endRoom: "

    .line 10
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 12
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_0
    return-void
.end method

.method public final q()Lcom/reactnativehmssdk/HMSManager;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->c:Lcom/reactnativehmssdk/HMSManager;

    return-object v0
.end method

.method public final r()Llive/hms/video/e/h;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    return-object v0
.end method

.method public final s(Lcom/facebook/react/bridge/Promise;)V
    .locals 2

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/d;->a:Lcom/reactnativehmssdk/d;

    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v1, :cond_0

    const/4 v1, 0x0

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, v1}, Lcom/reactnativehmssdk/d;->C(Llive/hms/video/sdk/models/q;)Lcom/facebook/react/bridge/WritableMap;

    move-result-object v0

    if-nez p1, :cond_1

    goto :goto_1

    .line 2
    :cond_1
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method public final t()Lcom/facebook/react/bridge/Promise;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->b:Lcom/facebook/react/bridge/Promise;

    return-object v0
.end method

.method public final u(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x1

    new-array v1, v1, [Lkotlin/k;

    new-instance v2, Lkotlin/k;

    const-string v3, "trackId"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_8

    .line 2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v1, 0x0

    if-nez v0, :cond_0

    move-object v0, v1

    goto :goto_0

    :cond_0
    invoke-virtual {v0}, Llive/hms/video/e/h;->k()Llive/hms/video/sdk/models/h;

    move-result-object v0

    :goto_0
    if-nez v0, :cond_1

    :goto_1
    move-object v2, v1

    goto :goto_2

    .line 4
    :cond_1
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object v2

    if-nez v2, :cond_2

    goto :goto_1

    :cond_2
    invoke-virtual {v2}, Llive/hms/video/media/tracks/i;->e()Ljava/lang/String;

    move-result-object v2

    :goto_2
    invoke-static {v2, p1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_6

    if-nez v0, :cond_3

    goto :goto_3

    .line 5
    :cond_3
    invoke-virtual {v0}, Llive/hms/video/sdk/models/h;->q()Llive/hms/video/media/tracks/c;

    move-result-object p1

    if-nez p1, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p1}, Llive/hms/video/media/tracks/c;->t()D

    move-result-wide v0

    invoke-static {v0, v1}, Ljava/lang/Double;->valueOf(D)Ljava/lang/Double;

    move-result-object v1

    :goto_3
    if-nez p2, :cond_5

    goto :goto_4

    .line 6
    :cond_5
    invoke-interface {p2, v1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_4
    return-void

    :cond_6
    if-nez p2, :cond_7

    goto :goto_5

    :cond_7
    const-string p1, "101"

    const-string v0, "TRACK_IDS_DO_NOT_MATCH"

    .line 7
    invoke-interface {p2, p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_5

    :cond_8
    const-string p1, "getVolume: "

    .line 8
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 10
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_5
    return-void
.end method

.method public final v(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x1

    new-array v1, v1, [Lkotlin/k;

    new-instance v2, Lkotlin/k;

    const-string v3, "trackId"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_7

    .line 2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->s(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/i;

    move-result-object v0

    if-nez v0, :cond_5

    .line 4
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v1}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v2

    :goto_1
    invoke-virtual {v0, p1, v2}, Lcom/reactnativehmssdk/e;->s(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/i;

    move-result-object p1

    if-eqz p1, :cond_3

    .line 5
    invoke-virtual {p1}, Llive/hms/video/media/tracks/i;->h()Z

    move-result p1

    if-nez p2, :cond_2

    goto :goto_2

    .line 6
    :cond_2
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    if-nez p2, :cond_4

    goto :goto_2

    :cond_4
    const-string p1, "101"

    const-string v0, "NOT_FOUND"

    .line 7
    invoke-interface {p2, p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    .line 8
    :cond_5
    invoke-virtual {v0}, Llive/hms/video/media/tracks/i;->h()Z

    move-result p1

    if-nez p2, :cond_6

    goto :goto_2

    .line 9
    :cond_6
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_2

    :cond_7
    const-string p1, "isMute: "

    .line 10
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 12
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_2
    return-void
.end method

.method public final w(Lcom/facebook/react/bridge/ReadableMap;Lcom/facebook/react/bridge/Promise;)V
    .locals 5

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x1

    new-array v1, v1, [Lkotlin/k;

    new-instance v2, Lkotlin/k;

    const-string v3, "trackId"

    const-string v4, "String"

    invoke-direct {v2, v3, v4}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    const/4 v4, 0x0

    aput-object v2, v1, v4

    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_7

    .line 2
    invoke-interface {p1, v3}, Lcom/facebook/react/bridge/ReadableMap;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    .line 3
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v1, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    const/4 v2, 0x0

    if-nez v1, :cond_0

    move-object v1, v2

    goto :goto_0

    :cond_0
    invoke-virtual {v1}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v1

    :goto_0
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->m(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/f;

    move-result-object v0

    .line 4
    sget-object v1, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    iget-object v3, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v3, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {v3}, Llive/hms/video/e/h;->n()Llive/hms/video/sdk/models/q;

    move-result-object v2

    :goto_1
    invoke-virtual {v1, p1, v2}, Lcom/reactnativehmssdk/e;->o(Ljava/lang/String;Llive/hms/video/sdk/models/q;)Llive/hms/video/media/tracks/g;

    move-result-object p1

    if-eqz v0, :cond_3

    .line 5
    invoke-virtual {v0}, Llive/hms/video/media/tracks/f;->r()Z

    move-result p1

    if-nez p2, :cond_2

    goto :goto_2

    .line 6
    :cond_2
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_2

    :cond_3
    if-eqz p1, :cond_5

    .line 7
    invoke-virtual {p1}, Llive/hms/video/media/tracks/g;->z()Z

    move-result p1

    if-nez p2, :cond_4

    goto :goto_2

    .line 8
    :cond_4
    invoke-static {p1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p1

    invoke-interface {p2, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    goto :goto_2

    :cond_5
    if-nez p2, :cond_6

    goto :goto_2

    :cond_6
    const-string p1, "101"

    const-string v0, "NOT_FOUND"

    .line 9
    invoke-interface {p2, p1, v0}, Lcom/facebook/react/bridge/Promise;->reject(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_2

    :cond_7
    const-string p1, "isPlaybackAllowed: "

    .line 10
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 11
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    .line 12
    invoke-direct {p0, p2, p1}, Lcom/reactnativehmssdk/f;->C(Lcom/facebook/react/bridge/Promise;Ljava/lang/String;)V

    :goto_2
    return-void
.end method

.method public final x(Lcom/facebook/react/bridge/Promise;)V
    .locals 1

    if-nez p1, :cond_0

    goto :goto_1

    .line 1
    :cond_0
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->a:Llive/hms/video/e/h;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    goto :goto_0

    :cond_1
    invoke-virtual {v0}, Llive/hms/video/e/h;->p()Z

    move-result v0

    invoke-static {v0}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v0

    :goto_0
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    :goto_1
    return-void
.end method

.method public final y(Lcom/facebook/react/bridge/ReadableMap;)V
    .locals 6

    const-string v0, "credentials"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    iget-boolean v0, p0, Lcom/reactnativehmssdk/f;->f:Z

    if-eqz v0, :cond_0

    .line 2
    iget-object p1, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    const-string v0, "PREVIEW_IS_IN_PROGRESS"

    invoke-direct {p1, v0}, Lcom/reactnativehmssdk/f;->k(Ljava/lang/String;)V

    return-void

    .line 3
    :cond_0
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    const/4 v1, 0x2

    new-array v1, v1, [Lkotlin/k;

    const/4 v2, 0x0

    .line 4
    new-instance v3, Lkotlin/k;

    const-string v4, "username"

    const-string v5, "String"

    invoke-direct {v3, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v3, v1, v2

    const/4 v2, 0x1

    new-instance v3, Lkotlin/k;

    const-string v4, "authToken"

    invoke-direct {v3, v4, v5}, Lkotlin/k;-><init>(Ljava/lang/Object;Ljava/lang/Object;)V

    aput-object v3, v1, v2

    .line 5
    invoke-virtual {v0, p1, v1}, Lcom/reactnativehmssdk/e;->u(Lcom/facebook/react/bridge/ReadableMap;[Lkotlin/k;)Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_1

    .line 6
    sget-object v0, Lcom/reactnativehmssdk/e;->a:Lcom/reactnativehmssdk/e;

    invoke-virtual {v0, p1}, Lcom/reactnativehmssdk/e;->k(Lcom/facebook/react/bridge/ReadableMap;)Llive/hms/video/sdk/models/b;

    move-result-object p1

    .line 7
    sget-object v0, Llive/hms/video/utils/j;->a:Llive/hms/video/utils/j;

    const/4 v1, 0x0

    const/4 v2, 0x0

    new-instance v3, Lcom/reactnativehmssdk/f$h;

    const/4 v4, 0x0

    invoke-direct {v3, p0, p1, v4}, Lcom/reactnativehmssdk/f$h;-><init>(Lcom/reactnativehmssdk/f;Llive/hms/video/sdk/models/b;Lkotlin/t/d;)V

    const/4 v4, 0x3

    const/4 v5, 0x0

    invoke-static/range {v0 .. v5}, Lkotlinx/coroutines/h;->d(Lkotlinx/coroutines/o0;Lkotlin/t/g;Lkotlinx/coroutines/CoroutineStart;Lkotlin/u/c/p;ILjava/lang/Object;)Lkotlinx/coroutines/z1;

    goto :goto_0

    :cond_1
    const-string p1, "join: "

    .line 8
    invoke-static {p1, v0}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    .line 9
    iget-object v0, p0, Lcom/reactnativehmssdk/f;->h:Lcom/reactnativehmssdk/f;

    invoke-direct {v0, p1}, Lcom/reactnativehmssdk/f;->o(Ljava/lang/String;)V

    :goto_0
    return-void
.end method

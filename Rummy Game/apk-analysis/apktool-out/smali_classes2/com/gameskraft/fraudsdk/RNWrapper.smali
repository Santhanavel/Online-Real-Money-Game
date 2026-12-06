.class public final Lcom/gameskraft/fraudsdk/RNWrapper;
.super Lcom/facebook/react/bridge/ReactContextBaseJavaModule;
.source "RNWrapper.kt"


# instance fields
.field private final appContext:Lcom/facebook/react/bridge/ReactApplicationContext;


# direct methods
.method public constructor <init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V
    .locals 1

    const-string v0, "context"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0, p1}, Lcom/facebook/react/bridge/ReactContextBaseJavaModule;-><init>(Lcom/facebook/react/bridge/ReactApplicationContext;)V

    .line 2
    iput-object p1, p0, Lcom/gameskraft/fraudsdk/RNWrapper;->appContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    return-void
.end method

.method private final getFDdataStr()Ljava/lang/String;
    .locals 2

    .line 1
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/RNWrapper;->appContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    .line 2
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->getDataFromLocalStorage()Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;

    move-result-object v1

    .line 3
    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->convertFDdataToJSONstring(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public static synthetic start$default(Lcom/gameskraft/fraudsdk/RNWrapper;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/Promise;ILjava/lang/Object;)V
    .locals 6

    and-int/lit8 p7, p6, 0x1

    if-eqz p7, :cond_0

    .line 1
    invoke-static {}, Lcom/gameskraft/fraudsdk/FraudDetectionBootupKt;->getSESSION_ID_NOT_SET()Ljava/lang/String;

    move-result-object p1

    :cond_0
    move-object v1, p1

    and-int/lit8 p1, p6, 0x2

    if-eqz p1, :cond_1

    invoke-static {}, Lcom/gameskraft/fraudsdk/FraudDetectionBootupKt;->getSESSION_ID_NOT_SET()Ljava/lang/String;

    move-result-object p2

    :cond_1
    move-object v2, p2

    move-object v0, p0

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-virtual/range {v0 .. v5}, Lcom/gameskraft/fraudsdk/RNWrapper;->start(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method


# virtual methods
.method public final get(Lcom/facebook/react/bridge/Promise;)V
    .locals 1
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "promise"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-direct {p0}, Lcom/gameskraft/fraudsdk/RNWrapper;->getFDdataStr()Ljava/lang/String;

    move-result-object v0

    .line 2
    invoke-interface {p1, v0}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public getName()Ljava/lang/String;
    .locals 1

    const-string v0, "RNFDsdk"

    return-object v0
.end method

.method public final start(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/Promise;)V
    .locals 3
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "promise"

    invoke-static {p5, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;

    iget-object v1, p0, Lcom/gameskraft/fraudsdk/RNWrapper;->appContext:Lcom/facebook/react/bridge/ReactApplicationContext;

    invoke-direct {v0, v1}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;-><init>(Landroid/content/Context;)V

    if-nez p3, :cond_0

    .line 2
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK !Important: please set the build environment variable"

    .line 3
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK : sdk started in prod mode"

    .line 4
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    :cond_0
    if-nez p4, :cond_1

    .line 5
    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK !Important: please set the print_logs variable"

    .line 6
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    sget-object v1, Ljava/lang/System;->out:Ljava/io/PrintStream;

    const-string v2, "FSDK : print_logs disabled"

    .line 7
    invoke-virtual {v1, v2}, Ljava/io/PrintStream;->println(Ljava/lang/Object;)V

    .line 8
    :cond_1
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p4, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p4

    .line 9
    sget-object v1, Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;->dev:Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;

    invoke-virtual {v1}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {p3, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p3

    if-eqz p3, :cond_2

    sget-object p3, Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;->dev:Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;

    goto :goto_0

    :cond_2
    sget-object p3, Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;->prod:Lcom/gameskraft/fraudsdk/ENVIRONMENT_MODE;

    :goto_0
    invoke-virtual {p3}, Ljava/lang/Enum;->toString()Ljava/lang/String;

    move-result-object p3

    .line 10
    invoke-virtual {v0, p1, p2, p3, p4}, Lcom/gameskraft/fraudsdk/FraudDetectionBootup;->start(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Z)Lcom/gameskraft/fraudsdk/FD_DATA_RETURN_TYPE;

    .line 11
    invoke-direct {p0}, Lcom/gameskraft/fraudsdk/RNWrapper;->getFDdataStr()Ljava/lang/String;

    move-result-object p1

    invoke-interface {p5, p1}, Lcom/facebook/react/bridge/Promise;->resolve(Ljava/lang/Object;)V

    return-void
.end method

.method public final startWithSessionId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/Promise;)V
    .locals 7
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "appSessionId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/gameskraft/fraudsdk/FraudDetectionBootupKt;->getSESSION_ID_NOT_SET()Ljava/lang/String;

    move-result-object v2

    move-object v1, p0

    move-object v3, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    .line 2
    invoke-virtual/range {v1 .. v6}, Lcom/gameskraft/fraudsdk/RNWrapper;->start(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

.method public final startWithUserId(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/Promise;)V
    .locals 7
    .annotation runtime Lcom/facebook/react/bridge/ReactMethod;
    .end annotation

    const-string v0, "userId"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    const-string v0, "promise"

    invoke-static {p4, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    invoke-static {}, Lcom/gameskraft/fraudsdk/FraudDetectionBootupKt;->getSESSION_ID_NOT_SET()Ljava/lang/String;

    move-result-object v3

    move-object v1, p0

    move-object v2, p1

    move-object v4, p2

    move-object v5, p3

    move-object v6, p4

    .line 2
    invoke-virtual/range {v1 .. v6}, Lcom/gameskraft/fraudsdk/RNWrapper;->start(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lcom/facebook/react/bridge/Promise;)V

    return-void
.end method

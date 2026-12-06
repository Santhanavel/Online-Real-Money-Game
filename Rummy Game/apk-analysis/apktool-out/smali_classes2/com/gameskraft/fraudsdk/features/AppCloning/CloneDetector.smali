.class public final Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;
.super Ljava/lang/Object;
.source "CloneDetector.kt"


# instance fields
.field private final TAG:Ljava/lang/String;

.field private failFirst:Z


# direct methods
.method public constructor <init>(Z)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->failFirst:Z

    .line 3
    const-class p1, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v0, "CloneDetector::class.java.getName()"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    iput-object p1, p0, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->TAG:Ljava/lang/String;

    return-void
.end method

.method private final checkIfAppclonerSpoofedSignature(Landroid/content/Context;Ljava/util/List;)Z
    .locals 7
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Landroid/content/Context;",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;)Z"
        }
    .end annotation

    .line 1
    invoke-virtual {p1}, Landroid/content/Context;->getPackageManager()Landroid/content/pm/PackageManager;

    move-result-object v0

    .line 2
    invoke-virtual {p1}, Landroid/content/Context;->getPackageName()Ljava/lang/String;

    move-result-object v1

    const/16 v2, 0x80

    const/4 v3, 0x0

    const/4 v4, 0x1

    .line 3
    :try_start_0
    invoke-virtual {v0, v1, v2}, Landroid/content/pm/PackageManager;->getApplicationInfo(Ljava/lang/String;I)Landroid/content/pm/ApplicationInfo;

    move-result-object v0

    const-string v1, "pkm.getApplicationInfo(p\u2026ageManager.GET_META_DATA)"

    invoke-static {v0, v1}, Lkotlin/u/d/l;->d(Ljava/lang/Object;Ljava/lang/String;)V

    .line 4
    iget-object v0, v0, Landroid/content/pm/ApplicationInfo;->metaData:Landroid/os/Bundle;

    .line 5
    sget-object v1, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder;->Companion:Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;

    sget-object v2, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder;->Companion:Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;

    invoke-virtual {v2, p1}, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;->BuildString3(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p1

    const-string v2, "1235"

    invoke-virtual {v1, p1, v2}, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;->decodePassword(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-array v1, v4, [Ljava/lang/String;

    aput-object p1, v1, v3
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_2

    const/4 p1, 0x0

    :cond_0
    :goto_0
    if-ge v3, v4, :cond_3

    .line 6
    :try_start_1
    aget-object v2, v1, v3

    add-int/lit8 v3, v3, 0x1

    if-nez v2, :cond_1

    return v4

    .line 7
    :cond_1
    invoke-virtual {v0, v2}, Landroid/os/Bundle;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    if-eqz v5, :cond_0

    const-string v6, ""

    .line 8
    invoke-static {v6, v5}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result v5
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1

    if-nez v5, :cond_0

    .line 9
    :try_start_2
    invoke-interface {p2, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 10
    iget-boolean p1, p0, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->failFirst:Z
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_0

    if-eqz p1, :cond_2

    return v4

    :cond_2
    const/4 p1, 0x1

    goto :goto_0

    :catch_0
    const/4 v3, 0x1

    goto :goto_1

    :catch_1
    move v3, p1

    .line 11
    :catch_2
    :goto_1
    iget-object p1, p0, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->TAG:Ljava/lang/String;

    const-string p2, "Error in getting metadata"

    invoke-static {p1, p2}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    move p1, v3

    :cond_3
    return p1
.end method

.method private final isAppClonerPresent(Ljava/util/List;Landroid/content/Context;)Z
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;",
            "Landroid/content/Context;",
            ")Z"
        }
    .end annotation

    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/String;

    .line 1
    sget-object v2, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder;->Companion:Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;

    invoke-virtual {v2, p2}, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;->BuildString1(Landroid/content/Context;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "1234"

    invoke-virtual {v2, v3, v4}, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;->decodePassword(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "null cannot be cast to non-null type kotlin.String"

    if-eqz v2, :cond_4

    const/4 v5, 0x0

    aput-object v2, v1, v5

    .line 2
    sget-object v2, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder;->Companion:Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;

    invoke-virtual {v2, p2}, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;->BuildString2(Landroid/content/Context;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v2, p2, v4}, Lcom/gameskraft/fraudsdk/features/AppCloning/StringDecoder$Companion;->decodePassword(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_3

    const/4 v2, 0x1

    aput-object p2, v1, v2

    const/4 p2, 0x0

    :cond_0
    :goto_0
    if-ge v5, v0, :cond_2

    .line 3
    aget-object v3, v1, v5

    add-int/lit8 v5, v5, 0x1

    .line 4
    invoke-direct {p0, v3}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->isClassPresent(Ljava/lang/String;)Z

    move-result v4

    if-eqz v4, :cond_0

    .line 5
    invoke-interface {p1, v3}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 6
    iget-boolean p2, p0, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->failFirst:Z

    if-eqz p2, :cond_1

    return v2

    :cond_1
    const/4 p2, 0x1

    goto :goto_0

    :cond_2
    return p2

    .line 7
    :cond_3
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1

    .line 8
    :cond_4
    new-instance p1, Ljava/lang/NullPointerException;

    invoke-direct {p1, v3}, Ljava/lang/NullPointerException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private final isClassPresent(Ljava/lang/String;)Z
    .locals 0

    .line 1
    :try_start_0
    invoke-static {p1}, Ljava/lang/Class;->forName(Ljava/lang/String;)Ljava/lang/Class;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    const/4 p1, 0x1

    goto :goto_0

    :catch_0
    const/4 p1, 0x0

    :goto_0
    return p1
.end method


# virtual methods
.method public final detect(Landroid/content/Context;)Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;
    .locals 4

    const-string v0, "ctx"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    new-instance v0, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;

    invoke-direct {v0}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;-><init>()V

    .line 2
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 3
    invoke-direct {p0, v1, p1}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->isAppClonerPresent(Ljava/util/List;Landroid/content/Context;)Z

    move-result v2

    const/4 v3, 0x1

    if-eqz v2, :cond_0

    const-string v2, "RougeClasses :"

    .line 4
    invoke-static {v2, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->addReason(Ljava/lang/String;)V

    .line 5
    invoke-virtual {v0, v3}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->setDetected(Z)V

    .line 6
    iget-boolean v1, p0, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->failFirst:Z

    if-eqz v1, :cond_0

    return-object v0

    .line 7
    :cond_0
    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    .line 8
    invoke-direct {p0, p1, v1}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetector;->checkIfAppclonerSpoofedSignature(Landroid/content/Context;Ljava/util/List;)Z

    move-result p1

    if-eqz p1, :cond_1

    .line 9
    invoke-virtual {v0, v3}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->setDetected(Z)V

    const-string p1, "RougeElements :"

    .line 10
    invoke-static {p1, v1}, Lkotlin/u/d/l;->l(Ljava/lang/String;Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->addReason(Ljava/lang/String;)V

    .line 11
    :cond_1
    invoke-virtual {v0}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->isDetected()Ljava/lang/Boolean;

    move-result-object p1

    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    invoke-static {p1, v1}, Lkotlin/u/d/l;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_2

    const/4 p1, 0x0

    .line 12
    invoke-virtual {v0, p1}, Lcom/gameskraft/fraudsdk/features/AppCloning/CloneDetectReport;->setDetected(Z)V

    :cond_2
    return-object v0
.end method

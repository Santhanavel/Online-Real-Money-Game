.class public final Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;
.super Ljava/lang/Object;
.source "HelperFuntions.kt"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "Companion"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public synthetic constructor <init>(Lkotlin/u/d/g;)V
    .locals 0

    invoke-direct {p0}, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions$Companion;-><init>()V

    return-void
.end method


# virtual methods
.method public final getFDdataHash(Lcom/gameskraft/fraudsdk/FD_DATA_TYPE;)V
    .locals 1

    const-string v0, "currentData"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    return-void
.end method

.method public final hash([B)Ljava/lang/String;
    .locals 1

    const-string v0, "data"

    invoke-static {p1, v0}, Lkotlin/u/d/l;->e(Ljava/lang/Object;Ljava/lang/String;)V

    .line 1
    :try_start_0
    invoke-static {}, Lcom/gameskraft/fraudsdk/helpers/HelperFuntions;->access$getHASH_TYPE$cp()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/security/MessageDigest;->getInstance(Ljava/lang/String;)Ljava/security/MessageDigest;

    move-result-object v0

    .line 2
    invoke-virtual {v0, p1}, Ljava/security/MessageDigest;->update([B)V

    .line 3
    invoke-virtual {v0}, Ljava/security/MessageDigest;->digest()[B

    move-result-object p1

    const/4 v0, 0x3

    .line 4
    invoke-static {p1, v0}, Landroid/util/Base64;->encodeToString([BI)Ljava/lang/String;

    move-result-object p1
    :try_end_0
    .catch Ljava/security/NoSuchAlgorithmException; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    move-exception p1

    .line 5
    new-instance v0, Ljava/lang/Exception;

    invoke-direct {v0, p1}, Ljava/lang/Exception;-><init>(Ljava/lang/Throwable;)V

    throw v0
.end method

.method public final randomID()Ljava/lang/String;
    .locals 9

    .line 1
    new-instance v0, Ljava/util/ArrayList;

    const/16 v1, 0x10

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(I)V

    const/4 v2, 0x0

    :goto_0
    if-ge v2, v1, :cond_0

    add-int/lit8 v2, v2, 0x1

    .line 2
    new-instance v3, Lkotlin/x/c;

    const/16 v4, 0x61

    const/16 v5, 0x7a

    invoke-direct {v3, v4, v5}, Lkotlin/x/c;-><init>(CC)V

    new-instance v4, Lkotlin/x/c;

    const/16 v5, 0x41

    const/16 v6, 0x5a

    invoke-direct {v4, v5, v6}, Lkotlin/x/c;-><init>(CC)V

    invoke-static {v3, v4}, Lkotlin/collections/m;->Q(Ljava/lang/Iterable;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    new-instance v4, Lkotlin/x/c;

    const/16 v5, 0x30

    const/16 v6, 0x39

    invoke-direct {v4, v5, v6}, Lkotlin/x/c;-><init>(CC)V

    invoke-static {v3, v4}, Lkotlin/collections/m;->R(Ljava/util/Collection;Ljava/lang/Iterable;)Ljava/util/List;

    move-result-object v3

    sget-object v4, Lkotlin/w/c;->a:Lkotlin/w/c$a;

    invoke-static {v3, v4}, Lkotlin/collections/m;->T(Ljava/util/Collection;Lkotlin/w/c;)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/Character;

    invoke-virtual {v3}, Ljava/lang/Character;->charValue()C

    move-result v3

    invoke-static {v3}, Ljava/lang/Character;->valueOf(C)Ljava/lang/Character;

    move-result-object v3

    .line 3
    invoke-virtual {v0, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_0

    :cond_0
    const/4 v2, 0x0

    const/4 v3, 0x0

    const/4 v4, 0x0

    const/4 v5, 0x0

    const/4 v6, 0x0

    const/16 v7, 0x3e

    const/4 v8, 0x0

    const-string v1, ""

    .line 4
    invoke-static/range {v0 .. v8}, Lkotlin/collections/m;->M(Ljava/lang/Iterable;Ljava/lang/CharSequence;Ljava/lang/CharSequence;Ljava/lang/CharSequence;ILjava/lang/CharSequence;Lkotlin/u/c/l;ILjava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

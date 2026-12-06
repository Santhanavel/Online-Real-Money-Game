.class public Lcom/clevertap/android/sdk/m0/d;
.super Ljava/lang/Object;
.source "IdentitySet.java"


# instance fields
.field private final a:Ljava/util/HashSet;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method private constructor <init>(Ljava/util/HashSet;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/HashSet<",
            "Ljava/lang/String;",
            ">;)V"
        }
    .end annotation

    .line 4
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 5
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/m0/d;->a:Ljava/util/HashSet;

    .line 6
    invoke-virtual {v0, p1}, Ljava/util/HashSet;->addAll(Ljava/util/Collection;)Z

    return-void
.end method

.method private constructor <init>([Ljava/lang/String;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    new-instance v0, Ljava/util/HashSet;

    invoke-direct {v0}, Ljava/util/HashSet;-><init>()V

    iput-object v0, p0, Lcom/clevertap/android/sdk/m0/d;->a:Ljava/util/HashSet;

    .line 3
    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/m0/d;->e([Ljava/lang/String;)V

    return-void
.end method

.method static b(Ljava/lang/String;)Lcom/clevertap/android/sdk/m0/d;
    .locals 2

    .line 1
    new-instance v0, Lcom/clevertap/android/sdk/m0/d;

    const-string v1, ","

    invoke-virtual {p0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object p0

    invoke-direct {v0, p0}, Lcom/clevertap/android/sdk/m0/d;-><init>([Ljava/lang/String;)V

    return-object v0
.end method

.method static c([Ljava/lang/String;)Lcom/clevertap/android/sdk/m0/d;
    .locals 1

    .line 1
    new-instance v0, Lcom/clevertap/android/sdk/m0/d;

    invoke-direct {v0, p0}, Lcom/clevertap/android/sdk/m0/d;-><init>([Ljava/lang/String;)V

    return-object v0
.end method

.method static d()Lcom/clevertap/android/sdk/m0/d;
    .locals 2

    .line 1
    new-instance v0, Lcom/clevertap/android/sdk/m0/d;

    sget-object v1, Lcom/clevertap/android/sdk/q;->b:Ljava/util/HashSet;

    invoke-direct {v0, v1}, Lcom/clevertap/android/sdk/m0/d;-><init>(Ljava/util/HashSet;)V

    return-object v0
.end method

.method private e([Ljava/lang/String;)V
    .locals 4

    if-eqz p1, :cond_1

    .line 1
    array-length v0, p1

    if-lez v0, :cond_1

    .line 2
    array-length v0, p1

    const/4 v1, 0x0

    :goto_0
    if-ge v1, v0, :cond_1

    aget-object v2, p1, v1

    .line 3
    sget-object v3, Lcom/clevertap/android/sdk/q;->c:Ljava/util/HashSet;

    invoke-static {v3, v2}, Lcom/clevertap/android/sdk/j0;->b(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 4
    iget-object v3, p0, Lcom/clevertap/android/sdk/m0/d;->a:Ljava/util/HashSet;

    invoke-static {v2}, Lcom/clevertap/android/sdk/j0;->g(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->add(Ljava/lang/Object;)Z

    :cond_0
    add-int/lit8 v1, v1, 0x1

    goto :goto_0

    :cond_1
    return-void
.end method


# virtual methods
.method a(Ljava/lang/String;)Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/d;->a:Ljava/util/HashSet;

    invoke-static {v0, p1}, Lcom/clevertap/android/sdk/j0;->b(Ljava/util/Collection;Ljava/lang/String;)Z

    move-result p1

    return p1
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 2

    if-ne p0, p1, :cond_0

    const/4 p1, 0x1

    return p1

    :cond_0
    if-eqz p1, :cond_2

    .line 1
    const-class v0, Lcom/clevertap/android/sdk/m0/d;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    if-eq v0, v1, :cond_1

    goto :goto_0

    .line 2
    :cond_1
    check-cast p1, Lcom/clevertap/android/sdk/m0/d;

    .line 3
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/d;->a:Ljava/util/HashSet;

    iget-object p1, p1, Lcom/clevertap/android/sdk/m0/d;->a:Ljava/util/HashSet;

    invoke-virtual {v0, p1}, Ljava/util/HashSet;->equals(Ljava/lang/Object;)Z

    move-result p1

    return p1

    :cond_2
    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method f()Z
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/d;->a:Ljava/util/HashSet;

    invoke-virtual {v0}, Ljava/util/HashSet;->isEmpty()Z

    move-result v0

    xor-int/lit8 v0, v0, 0x1

    return v0
.end method

.method public hashCode()I
    .locals 1

    .line 1
    invoke-super {p0}, Ljava/lang/Object;->hashCode()I

    move-result v0

    return v0
.end method

.method public toString()Ljava/lang/String;
    .locals 4

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/d;->a:Ljava/util/HashSet;

    invoke-virtual {v1}, Ljava/util/HashSet;->iterator()Ljava/util/Iterator;

    move-result-object v1

    .line 3
    :cond_0
    :goto_0
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_2

    .line 4
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    .line 5
    sget-object v3, Lcom/clevertap/android/sdk/q;->c:Ljava/util/HashSet;

    invoke-virtual {v3, v2}, Ljava/util/HashSet;->contains(Ljava/lang/Object;)Z

    move-result v3

    if-eqz v3, :cond_0

    .line 6
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 7
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    const-string v2, ","

    goto :goto_1

    :cond_1
    const-string v2, ""

    :goto_1
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_0

    .line 8
    :cond_2
    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

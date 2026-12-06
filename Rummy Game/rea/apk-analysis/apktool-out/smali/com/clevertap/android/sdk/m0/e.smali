.class public Lcom/clevertap/android/sdk/m0/e;
.super Ljava/lang/Object;
.source "LegacyIdentityRepo.java"

# interfaces
.implements Lcom/clevertap/android/sdk/m0/b;


# instance fields
.field private a:Lcom/clevertap/android/sdk/m0/d;

.field private final b:Lcom/clevertap/android/sdk/n;


# direct methods
.method public constructor <init>(Lcom/clevertap/android/sdk/n;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/clevertap/android/sdk/m0/e;->b:Lcom/clevertap/android/sdk/n;

    .line 3
    invoke-direct {p0}, Lcom/clevertap/android/sdk/m0/e;->c()V

    return-void
.end method

.method private c()V
    .locals 3

    .line 1
    invoke-static {}, Lcom/clevertap/android/sdk/m0/d;->d()Lcom/clevertap/android/sdk/m0/d;

    move-result-object v0

    iput-object v0, p0, Lcom/clevertap/android/sdk/m0/e;->a:Lcom/clevertap/android/sdk/m0/d;

    .line 2
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/e;->b:Lcom/clevertap/android/sdk/n;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v2, "LegacyIdentityRepo Setting the default IdentitySet["

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/e;->a:Lcom/clevertap/android/sdk/m0/d;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v2, "]"

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "ON_USER_LOGIN"

    invoke-virtual {v0, v2, v1}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/e;->a:Lcom/clevertap/android/sdk/m0/d;

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/m0/d;->a(Ljava/lang/String;)Z

    move-result v0

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/e;->b:Lcom/clevertap/android/sdk/n;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "isIdentity [Key: "

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string p1, " , Value: "

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Z)Ljava/lang/StringBuilder;

    const-string p1, "]"

    invoke-virtual {v2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "ON_USER_LOGIN"

    invoke-virtual {v1, v2, p1}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    return v0
.end method

.method public b()Lcom/clevertap/android/sdk/m0/d;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/e;->a:Lcom/clevertap/android/sdk/m0/d;

    return-object v0
.end method

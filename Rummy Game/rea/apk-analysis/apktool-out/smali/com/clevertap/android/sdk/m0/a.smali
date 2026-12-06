.class public Lcom/clevertap/android/sdk/m0/a;
.super Ljava/lang/Object;
.source "ConfigurableIdentityRepo.java"

# interfaces
.implements Lcom/clevertap/android/sdk/m0/b;


# instance fields
.field private a:Lcom/clevertap/android/sdk/m0/d;

.field private final b:Lcom/clevertap/android/sdk/m0/g;

.field private final c:Lcom/clevertap/android/sdk/n;

.field private final d:Lcom/clevertap/android/sdk/validation/d;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;)V
    .locals 1

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p2, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    .line 3
    new-instance v0, Lcom/clevertap/android/sdk/m0/g;

    invoke-direct {v0, p1, p2, p3}, Lcom/clevertap/android/sdk/m0/g;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;)V

    iput-object v0, p0, Lcom/clevertap/android/sdk/m0/a;->b:Lcom/clevertap/android/sdk/m0/g;

    .line 4
    iput-object p4, p0, Lcom/clevertap/android/sdk/m0/a;->d:Lcom/clevertap/android/sdk/validation/d;

    .line 5
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/m0/a;->d()V

    return-void
.end method

.method private c(Lcom/clevertap/android/sdk/m0/d;Lcom/clevertap/android/sdk/m0/d;)V
    .locals 6

    .line 1
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/m0/d;->f()Z

    move-result v0

    const-string v1, "]"

    const-string v2, "], [Config:"

    const-string v3, "ON_USER_LOGIN"

    if-eqz v0, :cond_0

    invoke-virtual {p2}, Lcom/clevertap/android/sdk/m0/d;->f()Z

    move-result v0

    if-eqz v0, :cond_0

    invoke-virtual {p1, p2}, Lcom/clevertap/android/sdk/m0/d;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    const/16 v0, 0x213

    .line 2
    invoke-static {v0}, Lcom/clevertap/android/sdk/validation/c;->a(I)Lcom/clevertap/android/sdk/validation/b;

    move-result-object v0

    .line 3
    iget-object v4, p0, Lcom/clevertap/android/sdk/m0/a;->d:Lcom/clevertap/android/sdk/validation/d;

    invoke-virtual {v4, v0}, Lcom/clevertap/android/sdk/validation/d;->b(Lcom/clevertap/android/sdk/validation/b;)V

    .line 4
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "ConfigurableIdentityRepopushing error due to mismatch [Pref:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3, p1}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 5
    :cond_0
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "ConfigurableIdentityRepoNo error found while comparing [Pref:"

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v3, p1}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    :goto_0
    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;)Z
    .locals 4

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    invoke-virtual {v0, p1}, Lcom/clevertap/android/sdk/m0/d;->a(Ljava/lang/String;)Z

    move-result v0

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "ConfigurableIdentityRepoisIdentity [Key: "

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
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    return-object v0
.end method

.method d()V
    .locals 7

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/a;->b:Lcom/clevertap/android/sdk/m0/g;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/m0/g;->d()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lcom/clevertap/android/sdk/m0/d;->b(Ljava/lang/String;)Lcom/clevertap/android/sdk/m0/d;

    move-result-object v0

    .line 2
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "ConfigurableIdentityRepoPrefIdentitySet ["

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v3, "]"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v4, "ON_USER_LOGIN"

    invoke-virtual {v1, v4, v2}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    .line 3
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    .line 4
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/n;->l()[Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Lcom/clevertap/android/sdk/m0/d;->c([Ljava/lang/String;)Lcom/clevertap/android/sdk/m0/d;

    move-result-object v1

    .line 5
    iget-object v2, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v5, Ljava/lang/StringBuilder;

    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    const-string v6, "ConfigurableIdentityRepoConfigIdentitySet ["

    invoke-virtual {v5, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v5, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v2, v4, v5}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    .line 6
    invoke-direct {p0, v0, v1}, Lcom/clevertap/android/sdk/m0/a;->c(Lcom/clevertap/android/sdk/m0/d;Lcom/clevertap/android/sdk/m0/d;)V

    .line 7
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/m0/d;->f()Z

    move-result v2

    if-eqz v2, :cond_0

    .line 8
    iput-object v0, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    .line 9
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "ConfigurableIdentityRepoIdentity Set activated from Pref["

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v4, v2}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 10
    :cond_0
    invoke-virtual {v1}, Lcom/clevertap/android/sdk/m0/d;->f()Z

    move-result v2

    if-eqz v2, :cond_1

    .line 11
    iput-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    .line 12
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "ConfigurableIdentityRepoIdentity Set activated from Config["

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v4, v2}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_0

    .line 13
    :cond_1
    invoke-static {}, Lcom/clevertap/android/sdk/m0/d;->d()Lcom/clevertap/android/sdk/m0/d;

    move-result-object v1

    iput-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    .line 14
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "ConfigurableIdentityRepoIdentity Set activated from Default["

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v5, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v4, v2}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    .line 15
    :goto_0
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/m0/d;->f()Z

    move-result v0

    if-nez v0, :cond_2

    .line 16
    iget-object v0, p0, Lcom/clevertap/android/sdk/m0/a;->a:Lcom/clevertap/android/sdk/m0/d;

    invoke-virtual {v0}, Lcom/clevertap/android/sdk/m0/d;->toString()Ljava/lang/String;

    move-result-object v0

    .line 17
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->b:Lcom/clevertap/android/sdk/m0/g;

    invoke-virtual {v1, v0}, Lcom/clevertap/android/sdk/m0/g;->i(Ljava/lang/String;)V

    .line 18
    iget-object v1, p0, Lcom/clevertap/android/sdk/m0/a;->c:Lcom/clevertap/android/sdk/n;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    const-string v5, "ConfigurableIdentityRepoSaving Identity Keys in Pref["

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v4, v0}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-void
.end method

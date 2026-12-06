.class public Lcom/clevertap/android/sdk/m0/c;
.super Ljava/lang/Object;
.source "IdentityRepoFactory.java"


# direct methods
.method public static a(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;)Lcom/clevertap/android/sdk/m0/b;
    .locals 1

    .line 1
    new-instance v0, Lcom/clevertap/android/sdk/m0/g;

    invoke-direct {v0, p0, p1, p2}, Lcom/clevertap/android/sdk/m0/g;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;)V

    .line 2
    invoke-virtual {v0}, Lcom/clevertap/android/sdk/m0/g;->h()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    new-instance p0, Lcom/clevertap/android/sdk/m0/e;

    invoke-direct {p0, p1}, Lcom/clevertap/android/sdk/m0/e;-><init>(Lcom/clevertap/android/sdk/n;)V

    goto :goto_0

    .line 4
    :cond_0
    new-instance v0, Lcom/clevertap/android/sdk/m0/a;

    invoke-direct {v0, p0, p1, p2, p3}, Lcom/clevertap/android/sdk/m0/a;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/validation/d;)V

    move-object p0, v0

    .line 5
    :goto_0
    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    const-string p3, "Repo provider: "

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 6
    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p3

    invoke-virtual {p3}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string p3, "ON_USER_LOGIN"

    .line 7
    invoke-virtual {p1, p3, p2}, Lcom/clevertap/android/sdk/n;->y(Ljava/lang/String;Ljava/lang/String;)V

    return-object p0
.end method

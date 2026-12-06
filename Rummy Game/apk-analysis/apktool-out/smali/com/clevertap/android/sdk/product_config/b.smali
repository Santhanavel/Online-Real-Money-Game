.class public Lcom/clevertap/android/sdk/product_config/b;
.super Ljava/lang/Object;
.source "CTProductConfigFactory.java"


# direct methods
.method public static a(Landroid/content/Context;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/c;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/d;)Lcom/clevertap/android/sdk/product_config/CTProductConfigController;
    .locals 8

    .line 1
    invoke-virtual {p1}, Lcom/clevertap/android/sdk/u;->z()Ljava/lang/String;

    move-result-object p1

    .line 2
    new-instance v7, Lcom/clevertap/android/sdk/p0/b;

    invoke-direct {v7, p0, p2}, Lcom/clevertap/android/sdk/p0/b;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V

    .line 3
    new-instance v6, Lcom/clevertap/android/sdk/product_config/d;

    invoke-direct {v6, p1, p2, v7}, Lcom/clevertap/android/sdk/product_config/d;-><init>(Ljava/lang/String;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/p0/b;)V

    .line 4
    new-instance p1, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;

    move-object v0, p1

    move-object v1, p0

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    move-object v5, p5

    invoke-direct/range {v0 .. v7}, Lcom/clevertap/android/sdk/product_config/CTProductConfigController;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/c;Lcom/clevertap/android/sdk/s;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/product_config/d;Lcom/clevertap/android/sdk/p0/b;)V

    return-object p1
.end method

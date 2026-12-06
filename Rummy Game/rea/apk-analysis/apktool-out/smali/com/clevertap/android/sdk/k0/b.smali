.class public Lcom/clevertap/android/sdk/k0/b;
.super Ljava/lang/Object;
.source "CTFeatureFlagsFactory.java"


# direct methods
.method public static a(Landroid/content/Context;Ljava/lang/String;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/c;)Lcom/clevertap/android/sdk/k0/a;
    .locals 6

    .line 1
    new-instance v5, Lcom/clevertap/android/sdk/p0/b;

    invoke-direct {v5, p0, p2}, Lcom/clevertap/android/sdk/p0/b;-><init>(Landroid/content/Context;Lcom/clevertap/android/sdk/n;)V

    .line 2
    new-instance p0, Lcom/clevertap/android/sdk/k0/a;

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move-object v3, p3

    move-object v4, p4

    invoke-direct/range {v0 .. v5}, Lcom/clevertap/android/sdk/k0/a;-><init>(Ljava/lang/String;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/c;Lcom/clevertap/android/sdk/p0/b;)V

    return-object p0
.end method

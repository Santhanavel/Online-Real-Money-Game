.class Lcom/clevertap/android/sdk/m$b;
.super Ljava/lang/Object;
.source "CleverTapFactory.java"

# interfaces
.implements Ljava/util/concurrent/Callable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/clevertap/android/sdk/m;->a(Landroid/content/Context;Lcom/clevertap/android/sdk/n;Ljava/lang/String;)Lcom/clevertap/android/sdk/t;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Ljava/util/concurrent/Callable<",
        "Ljava/lang/Void;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic a:Landroid/content/Context;

.field final synthetic b:Lcom/clevertap/android/sdk/r;

.field final synthetic c:Lcom/clevertap/android/sdk/n;

.field final synthetic d:Lcom/clevertap/android/sdk/u;

.field final synthetic e:Lcom/clevertap/android/sdk/d;

.field final synthetic f:Lcom/clevertap/android/sdk/AnalyticsManager;


# direct methods
.method constructor <init>(Landroid/content/Context;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/AnalyticsManager;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/clevertap/android/sdk/m$b;->a:Landroid/content/Context;

    iput-object p2, p0, Lcom/clevertap/android/sdk/m$b;->b:Lcom/clevertap/android/sdk/r;

    iput-object p3, p0, Lcom/clevertap/android/sdk/m$b;->c:Lcom/clevertap/android/sdk/n;

    iput-object p4, p0, Lcom/clevertap/android/sdk/m$b;->d:Lcom/clevertap/android/sdk/u;

    iput-object p5, p0, Lcom/clevertap/android/sdk/m$b;->e:Lcom/clevertap/android/sdk/d;

    iput-object p6, p0, Lcom/clevertap/android/sdk/m$b;->f:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a()Ljava/lang/Void;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    iget-object v0, p0, Lcom/clevertap/android/sdk/m$b;->a:Landroid/content/Context;

    iget-object v1, p0, Lcom/clevertap/android/sdk/m$b;->b:Lcom/clevertap/android/sdk/r;

    iget-object v2, p0, Lcom/clevertap/android/sdk/m$b;->c:Lcom/clevertap/android/sdk/n;

    iget-object v3, p0, Lcom/clevertap/android/sdk/m$b;->d:Lcom/clevertap/android/sdk/u;

    iget-object v4, p0, Lcom/clevertap/android/sdk/m$b;->e:Lcom/clevertap/android/sdk/d;

    iget-object v5, p0, Lcom/clevertap/android/sdk/m$b;->f:Lcom/clevertap/android/sdk/AnalyticsManager;

    invoke-static/range {v0 .. v5}, Lcom/clevertap/android/sdk/m;->b(Landroid/content/Context;Lcom/clevertap/android/sdk/r;Lcom/clevertap/android/sdk/n;Lcom/clevertap/android/sdk/u;Lcom/clevertap/android/sdk/d;Lcom/clevertap/android/sdk/AnalyticsManager;)V

    const/4 v0, 0x0

    return-object v0
.end method

.method public bridge synthetic call()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    .line 1
    invoke-virtual {p0}, Lcom/clevertap/android/sdk/m$b;->a()Ljava/lang/Void;

    move-result-object v0

    return-object v0
.end method

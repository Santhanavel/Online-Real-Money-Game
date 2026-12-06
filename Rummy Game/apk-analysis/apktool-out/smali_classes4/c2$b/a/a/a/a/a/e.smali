.class public Lc2$b/a/a/a/a/a/e;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static a:Landroid/content/Context;


# direct methods
.method public static a(Landroid/content/Context;)V
    .locals 2

    const-string v0, "context"

    const-string v1, "received application context"

    .line 1
    invoke-static {v0, v1}, Lapp/notifee/core/Logger;->d(Ljava/lang/String;Ljava/lang/String;)V

    .line 2
    sput-object p0, Lc2$b/a/a/a/a/a/e;->a:Landroid/content/Context;

    return-void
.end method

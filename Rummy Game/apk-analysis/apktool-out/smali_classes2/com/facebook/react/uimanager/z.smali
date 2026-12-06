.class public Lcom/facebook/react/uimanager/z;
.super Ljava/lang/Object;
.source "ReactYogaConfigProvider.java"


# static fields
.field private static a:Lcom/facebook/yoga/b;


# direct methods
.method public static a()Lcom/facebook/yoga/b;
    .locals 2

    .line 1
    sget-object v0, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/yoga/b;

    if-nez v0, :cond_0

    .line 2
    invoke-static {}, Lcom/facebook/yoga/c;->a()Lcom/facebook/yoga/b;

    move-result-object v0

    sput-object v0, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/yoga/b;

    const/4 v1, 0x0

    .line 3
    invoke-virtual {v0, v1}, Lcom/facebook/yoga/b;->a(F)V

    .line 4
    sget-object v0, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/yoga/b;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Lcom/facebook/yoga/b;->b(Z)V

    .line 5
    :cond_0
    sget-object v0, Lcom/facebook/react/uimanager/z;->a:Lcom/facebook/yoga/b;

    return-object v0
.end method

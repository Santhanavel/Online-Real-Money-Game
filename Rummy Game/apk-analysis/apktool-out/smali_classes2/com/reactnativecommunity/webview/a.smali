.class public final synthetic Lcom/reactnativecommunity/webview/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/facebook/react/modules/core/f;


# instance fields
.field public final synthetic a:Lcom/reactnativecommunity/webview/RNCWebViewManager$e;


# direct methods
.method public synthetic constructor <init>(Lcom/reactnativecommunity/webview/RNCWebViewManager$e;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactnativecommunity/webview/a;->a:Lcom/reactnativecommunity/webview/RNCWebViewManager$e;

    return-void
.end method


# virtual methods
.method public final onRequestPermissionsResult(I[Ljava/lang/String;[I)Z
    .locals 1

    iget-object v0, p0, Lcom/reactnativecommunity/webview/a;->a:Lcom/reactnativecommunity/webview/RNCWebViewManager$e;

    invoke-virtual {v0, p1, p2, p3}, Lcom/reactnativecommunity/webview/RNCWebViewManager$e;->c(I[Ljava/lang/String;[I)Z

    move-result p1

    return p1
.end method

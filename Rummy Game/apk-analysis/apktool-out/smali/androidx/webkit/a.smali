.class public Landroidx/webkit/a;
.super Ljava/lang/Object;
.source "WebSettingsCompat.java"


# direct methods
.method private static a(Landroid/webkit/WebSettings;)Landroidx/webkit/internal/c;
    .locals 1

    .line 1
    invoke-static {}, Landroidx/webkit/internal/d;->c()Landroidx/webkit/internal/g;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroidx/webkit/internal/g;->a(Landroid/webkit/WebSettings;)Landroidx/webkit/internal/c;

    move-result-object p0

    return-object p0
.end method

.method public static b(Landroid/webkit/WebSettings;I)V
    .locals 2
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/webkit/internal/WebViewFeatureInternal;->FORCE_DARK:Landroidx/webkit/internal/WebViewFeatureInternal;

    .line 2
    invoke-virtual {v0}, Landroidx/webkit/internal/WebViewFeatureInternal;->isSupportedByFramework()Z

    move-result v1

    if-eqz v1, :cond_0

    .line 3
    invoke-virtual {p0, p1}, Landroid/webkit/WebSettings;->setForceDark(I)V

    goto :goto_0

    .line 4
    :cond_0
    invoke-virtual {v0}, Landroidx/webkit/internal/WebViewFeatureInternal;->isSupportedByWebView()Z

    move-result v0

    if-eqz v0, :cond_1

    .line 5
    invoke-static {p0}, Landroidx/webkit/a;->a(Landroid/webkit/WebSettings;)Landroidx/webkit/internal/c;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroidx/webkit/internal/c;->a(I)V

    :goto_0
    return-void

    .line 6
    :cond_1
    invoke-static {}, Landroidx/webkit/internal/WebViewFeatureInternal;->getUnsupportedOperationException()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method

.method public static c(Landroid/webkit/WebSettings;I)V
    .locals 1
    .annotation build Landroid/annotation/SuppressLint;
        value = {
            "NewApi"
        }
    .end annotation

    .line 1
    sget-object v0, Landroidx/webkit/internal/WebViewFeatureInternal;->FORCE_DARK_STRATEGY:Landroidx/webkit/internal/WebViewFeatureInternal;

    .line 2
    invoke-virtual {v0}, Landroidx/webkit/internal/WebViewFeatureInternal;->isSupportedByWebView()Z

    move-result v0

    if-eqz v0, :cond_0

    .line 3
    invoke-static {p0}, Landroidx/webkit/a;->a(Landroid/webkit/WebSettings;)Landroidx/webkit/internal/c;

    move-result-object p0

    invoke-virtual {p0, p1}, Landroidx/webkit/internal/c;->b(I)V

    return-void

    .line 4
    :cond_0
    invoke-static {}, Landroidx/webkit/internal/WebViewFeatureInternal;->getUnsupportedOperationException()Ljava/lang/UnsupportedOperationException;

    move-result-object p0

    throw p0
.end method

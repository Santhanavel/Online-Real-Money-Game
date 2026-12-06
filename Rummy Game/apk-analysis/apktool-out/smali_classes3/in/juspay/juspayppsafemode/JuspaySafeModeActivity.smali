.class public Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;
.super Landroidx/appcompat/app/AppCompatActivity;
.source ""

# interfaces
.implements Landroid/content/DialogInterface$OnClickListener;


# instance fields
.field public final a:Landroid/app/Activity;

.field public b:Ljava/lang/String;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public e:Ljava/lang/String;

.field public f:Ljava/lang/String;

.field public g:Ljava/lang/String;

.field public h:Landroid/app/AlertDialog;

.field public i:Lin/juspay/juspayppsafemode/c/f;

.field public j:Lorg/json/JSONArray;

.field public k:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    invoke-direct {p0}, Landroidx/appcompat/app/AppCompatActivity;-><init>()V

    iput-object p0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a:Landroid/app/Activity;

    const/4 v0, 0x0

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->b:Ljava/lang/String;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->c:Ljava/lang/String;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->d:Ljava/lang/String;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->e:Ljava/lang/String;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->f:Ljava/lang/String;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->i:Lin/juspay/juspayppsafemode/c/f;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->j:Lorg/json/JSONArray;

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->k:Ljava/lang/String;

    return-void
.end method

.method public static synthetic a(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;Lin/juspay/juspayppsafemode/c/b;)V
    .locals 0

    invoke-virtual {p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lin/juspay/juspayppsafemode/c/b;)V

    return-void
.end method

.method public static synthetic b(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;Lin/juspay/juspayppsafemode/c/b;)Z
    .locals 0

    invoke-virtual {p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->b(Lin/juspay/juspayppsafemode/c/b;)Z

    move-result p0

    return p0
.end method


# virtual methods
.method public a(Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V
    .locals 3

    new-instance v0, Lorg/json/JSONObject;

    invoke-direct {v0}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v1, "error"

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v1, "errorCode"

    :try_start_1
    invoke-virtual {p1}, Ljava/lang/Enum;->name()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    const-string v1, "errorMessage"

    :try_start_2
    invoke-virtual {p1}, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->a()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V
    :try_end_2
    .catch Lorg/json/JSONException; {:try_start_2 .. :try_end_2} :catch_0
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    const-string v2, "status"

    :try_start_3
    invoke-virtual {p1}, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->b()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v2, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "action"

    const-string v2, "paymentPage"

    invoke-virtual {v1, p1, v2}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "payload"

    invoke-virtual {v0, p1, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0
    .catchall {:try_start_3 .. :try_end_3} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception p1

    :try_start_4
    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V
    :try_end_4
    .catchall {:try_start_4 .. :try_end_4} :catchall_0

    :goto_0
    invoke-virtual {p0, v0}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lorg/json/JSONObject;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :goto_1
    invoke-virtual {p0, v0}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lorg/json/JSONObject;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    throw p1
.end method

.method public final a(Lin/juspay/juspayppsafemode/c/b;)V
    .locals 7

    if-eqz p1, :cond_6

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Order Create Response:: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lin/juspay/juspayppsafemode/c/b;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "JuspaySafeModeActivity"

    invoke-static {v1, v0}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    .line 1
    iget v0, p1, Lin/juspay/juspayppsafemode/c/b;->a:I

    const/16 v1, 0xc8

    if-ne v0, v1, :cond_5

    .line 2
    iget-object p1, p1, Lin/juspay/juspayppsafemode/c/b;->c:[B

    if-eqz p1, :cond_5

    .line 3
    :try_start_0
    new-instance v0, Lorg/json/JSONObject;

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, p1}, Ljava/lang/String;-><init>([B)V

    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "status"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;

    const-string v1, "CHARGED"

    invoke-virtual {p1, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_4

    const-string p1, "payment_links"

    invoke-virtual {v0, p1}, Lorg/json/JSONObject;->getJSONObject(Ljava/lang/String;)Lorg/json/JSONObject;

    move-result-object p1

    const-string v0, "mobile"

    invoke-virtual {p1, v0}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    sget v0, Lin/juspay/juspayppsafemode/R$id;->safemode_root_view:I

    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    iget-object v1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a:Landroid/app/Activity;

    .line 4
    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    iget-object v3, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->j:Lorg/json/JSONArray;

    if-eqz v3, :cond_0

    const-string v4, "regexes"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    :cond_0
    iget-object v3, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->k:Ljava/lang/String;

    if-eqz v3, :cond_1

    const-string v4, "url"

    invoke-virtual {v2, v4, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    .line 5
    :cond_1
    new-instance v3, Lin/juspay/juspayppsafemode/c/f;

    iget-object v4, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->c:Ljava/lang/String;

    iget-object v5, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->d:Ljava/lang/String;

    new-instance v6, Lin/juspay/juspayppsafemode/a;

    invoke-direct {v6, p0}, Lin/juspay/juspayppsafemode/a;-><init>(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;)V

    invoke-direct {v3, v4, v5, v6}, Lin/juspay/juspayppsafemode/c/f;-><init>(Ljava/lang/String;Ljava/lang/String;Lin/juspay/juspayppsafemode/c/a;)V

    iput-object v3, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->i:Lin/juspay/juspayppsafemode/c/f;

    invoke-virtual {v3}, Ljava/lang/Thread;->start()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    const/4 v3, 0x0

    const/4 v4, 0x1

    .line 6
    :try_start_1
    new-instance v5, Landroid/webkit/WebView;

    invoke-direct {v5, v1}, Landroid/webkit/WebView;-><init>(Landroid/content/Context;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    :try_start_2
    new-instance v3, Landroid/view/ViewGroup$LayoutParams;

    const/4 v6, -0x1

    invoke-direct {v3, v6, v6}, Landroid/view/ViewGroup$LayoutParams;-><init>(II)V

    invoke-virtual {v5, v3}, Landroid/webkit/WebView;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    sget v3, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v6, 0x13

    if-lt v3, v6, :cond_2

    invoke-static {v4}, Landroid/webkit/WebView;->setWebContentsDebuggingEnabled(Z)V

    :cond_2
    invoke-virtual {v5}, Landroid/webkit/WebView;->getSettings()Landroid/webkit/WebSettings;

    move-result-object v3

    invoke-virtual {v3, v4}, Landroid/webkit/WebSettings;->setJavaScriptEnabled(Z)V

    new-instance v3, Lin/juspay/juspayppsafemode/d/a;

    invoke-direct {v3, v1, v2}, Lin/juspay/juspayppsafemode/d/a;-><init>(Landroid/app/Activity;Lorg/json/JSONObject;)V

    invoke-virtual {v5, v3}, Landroid/webkit/WebView;->setWebViewClient(Landroid/webkit/WebViewClient;)V

    invoke-virtual {v0, v5}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    goto :goto_0

    :catchall_0
    move-object v3, v5

    :catchall_1
    const/4 v4, 0x0

    move-object v5, v3

    :goto_0
    if-eqz v4, :cond_3

    if-eqz v5, :cond_6

    .line 7
    :try_start_3
    invoke-virtual {v5, p1}, Landroid/webkit/WebView;->loadUrl(Ljava/lang/String;)V

    goto :goto_1

    .line 8
    :cond_3
    invoke-static {p1}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object p1

    .line 9
    new-instance v0, Landroid/content/Intent;

    const-string v2, "android.intent.action.VIEW"

    invoke-direct {v0, v2, p1}, Landroid/content/Intent;-><init>(Ljava/lang/String;Landroid/net/Uri;)V

    invoke-virtual {v1, v0}, Landroid/app/Activity;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    .line 10
    :cond_4
    iget-object p1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;

    invoke-virtual {p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Ljava/lang/String;)V
    :try_end_3
    .catch Lorg/json/JSONException; {:try_start_3 .. :try_end_3} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    sget-object v0, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->SOMETHING_WENT_WRONG:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    invoke-virtual {p0, v0}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V

    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    goto :goto_1

    :cond_5
    sget-object p1, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->API_FAILURE:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    invoke-virtual {p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V

    :cond_6
    :goto_1
    return-void
.end method

.method public a(Ljava/lang/String;)V
    .locals 5

    const-string v0, "NA"

    const-string v1, ""

    new-instance v2, Lorg/json/JSONObject;

    invoke-direct {v2}, Lorg/json/JSONObject;-><init>()V

    :try_start_0
    const-string v3, "error"

    const/4 v4, 0x0

    invoke-virtual {v2, v3, v4}, Lorg/json/JSONObject;->put(Ljava/lang/String;Z)Lorg/json/JSONObject;

    const-string v3, "errorCode"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string v3, "errorMessage"

    invoke-virtual {v2, v3, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1}, Lorg/json/JSONObject;-><init>()V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v3, "status"

    :try_start_1
    invoke-virtual {p1}, Ljava/lang/String;->toLowerCase()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, v3, p1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "action"

    const-string v3, "paymentPage"

    invoke-virtual {v1, p1, v3}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "paymentInstrumentGroup"

    invoke-virtual {v1, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "paymentInstrument"

    invoke-virtual {v1, p1, v0}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;

    const-string p1, "payload"

    invoke-virtual {v2, p1, v1}, Lorg/json/JSONObject;->put(Ljava/lang/String;Ljava/lang/Object;)Lorg/json/JSONObject;
    :try_end_1
    .catch Lorg/json/JSONException; {:try_start_1 .. :try_end_1} :catch_0
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    goto :goto_0

    :catchall_0
    move-exception p1

    goto :goto_1

    :catch_0
    move-exception p1

    :try_start_2
    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :goto_0
    invoke-virtual {p0, v2}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lorg/json/JSONObject;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    return-void

    :goto_1
    invoke-virtual {p0, v2}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lorg/json/JSONObject;)V

    invoke-virtual {p0}, Landroid/app/Activity;->finish()V

    throw p1
.end method

.method public final a(Ljava/lang/String;Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V
    .locals 1

    if-eqz p1, :cond_0

    sget-object v0, Lin/juspay/juspayppsafemode/GlobalConstants;->NON_TERMINAL_STATUS:[Ljava/lang/String;

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-virtual {p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Ljava/lang/String;)V

    goto :goto_0

    :cond_0
    invoke-virtual {p0, p2}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V

    :goto_0
    return-void
.end method

.method public final a(Lorg/json/JSONObject;)V
    .locals 2

    const-string v0, "ended"

    const-string v1, "safemode"

    invoke-static {p0, v0, v1, p1}, Lin/juspay/juspayppsafemode/b;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    new-instance v0, Landroid/content/Intent;

    const-string v1, "PPSAFEMODE_RESULT"

    invoke-direct {v0, v1}, Landroid/content/Intent;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Lorg/json/JSONObject;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v1, "response"

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {p0}, Lu/f/a/a;->b(Landroid/content/Context;)Lu/f/a/a;

    move-result-object p1

    invoke-virtual {p1, v0}, Lu/f/a/a;->d(Landroid/content/Intent;)Z

    return-void
.end method

.method public b(Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V
    .locals 4

    sget v0, Lin/juspay/juspayppsafemode/R$id;->loader_root:I

    invoke-virtual {p0, v0}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    new-instance v0, Lin/juspay/juspayppsafemode/c/f;

    iget-object v1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->c:Ljava/lang/String;

    iget-object v2, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->d:Ljava/lang/String;

    new-instance v3, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;

    invoke-direct {v3, p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;-><init>(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V

    invoke-direct {v0, v1, v2, v3}, Lin/juspay/juspayppsafemode/c/f;-><init>(Ljava/lang/String;Ljava/lang/String;Lin/juspay/juspayppsafemode/c/a;)V

    invoke-virtual {v0}, Ljava/lang/Thread;->start()V

    return-void
.end method

.method public final b(Lin/juspay/juspayppsafemode/c/b;)Z
    .locals 4

    const/4 v0, 0x1

    const/16 v1, 0xc8

    const/4 v2, 0x0

    if-eqz p1, :cond_2

    .line 1
    iget v3, p1, Lin/juspay/juspayppsafemode/c/b;->a:I

    if-ne v3, v1, :cond_2

    .line 2
    iget-object v3, p1, Lin/juspay/juspayppsafemode/c/b;->c:[B

    if-eqz v3, :cond_2

    .line 3
    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const-string v3, "Order Status Response:: "

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {p1}, Lin/juspay/juspayppsafemode/c/b;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v3, "JuspaySafeModeActivity"

    invoke-static {v3, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    new-instance v3, Ljava/lang/String;

    .line 4
    iget-object p1, p1, Lin/juspay/juspayppsafemode/c/b;->c:[B

    .line 5
    invoke-direct {v3, p1}, Ljava/lang/String;-><init>([B)V

    invoke-direct {v1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "status"

    const/4 v3, 0x0

    invoke-virtual {v1, p1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    if-eqz p1, :cond_1

    iput-object p1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;

    sget-object v1, Lin/juspay/juspayppsafemode/GlobalConstants;->NON_TERMINAL_STATUS:[Ljava/lang/String;

    invoke-static {v1}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v1

    invoke-interface {v1, p1}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_0

    return v0

    :cond_0
    new-instance p1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$b;

    invoke-direct {p1, p0}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$b;-><init>(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;)V

    invoke-virtual {p0, p1}, Landroid/app/Activity;->runOnUiThread(Ljava/lang/Runnable;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    :cond_1
    return v2

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    return v2

    :cond_2
    if-eqz p1, :cond_4

    .line 6
    iget p1, p1, Lin/juspay/juspayppsafemode/c/b;->a:I

    if-eq p1, v1, :cond_4

    const/4 v1, -0x1

    if-ne p1, v1, :cond_3

    goto :goto_0

    :cond_3
    const/4 v0, 0x0

    :cond_4
    :goto_0
    return v0
.end method

.method public onBackPressed()V
    .locals 3

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;

    if-nez v0, :cond_0

    new-instance v0, Landroid/app/AlertDialog$Builder;

    invoke-direct {v0, p0}, Landroid/app/AlertDialog$Builder;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setCancelable(Z)Landroid/app/AlertDialog$Builder;

    const-string v1, "This would cancel your ongoing transaction."

    invoke-virtual {v0, v1}, Landroid/app/AlertDialog$Builder;->setMessage(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    move-result-object v1

    const-string v2, "Cancel Transaction?"

    invoke-virtual {v1, v2}, Landroid/app/AlertDialog$Builder;->setTitle(Ljava/lang/CharSequence;)Landroid/app/AlertDialog$Builder;

    const-string v1, "OK"

    invoke-virtual {v0, v1, p0}, Landroid/app/AlertDialog$Builder;->setPositiveButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    const/4 v1, 0x0

    const-string v2, "CANCEL"

    invoke-virtual {v0, v2, v1}, Landroid/app/AlertDialog$Builder;->setNegativeButton(Ljava/lang/CharSequence;Landroid/content/DialogInterface$OnClickListener;)Landroid/app/AlertDialog$Builder;

    invoke-virtual {v0}, Landroid/app/AlertDialog$Builder;->create()Landroid/app/AlertDialog;

    move-result-object v0

    iput-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;

    :cond_0
    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->show()V

    :cond_1
    return-void
.end method

.method public onClick(Landroid/content/DialogInterface;I)V
    .locals 0

    sget-object p1, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->USER_ABORTED:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    invoke-virtual {p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->b(Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V

    return-void
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 8

    invoke-super {p0, p1}, Landroidx/fragment/app/FragmentActivity;->onCreate(Landroid/os/Bundle;)V

    sget p1, Lin/juspay/juspayppsafemode/R$layout;->activity_juspay_safe_mode:I

    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->setContentView(I)V

    .line 1
    sget p1, Lin/juspay/juspayppsafemode/R$id;->loader:I

    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/ImageView;

    new-instance v7, Landroid/view/animation/RotateAnimation;

    const/high16 v1, -0x3c4c0000    # -360.0f

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/high16 v4, 0x3f000000    # 0.5f

    const/4 v5, 0x1

    const/high16 v6, 0x3f000000    # 0.5f

    move-object v0, v7

    invoke-direct/range {v0 .. v6}, Landroid/view/animation/RotateAnimation;-><init>(FFIFIF)V

    const-wide/16 v0, 0x7d0

    invoke-virtual {v7, v0, v1}, Landroid/view/animation/Animation;->setDuration(J)V

    const/4 v0, -0x1

    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setRepeatCount(I)V

    new-instance v0, Landroid/view/animation/LinearInterpolator;

    invoke-direct {v0}, Landroid/view/animation/LinearInterpolator;-><init>()V

    invoke-virtual {v7, v0}, Landroid/view/animation/Animation;->setInterpolator(Landroid/view/animation/Interpolator;)V

    invoke-virtual {p1, v7}, Landroid/widget/ImageView;->setAnimation(Landroid/view/animation/Animation;)V

    .line 2
    sget p1, Lin/juspay/juspayppsafemode/R$id;->loader_root:I

    invoke-virtual {p0, p1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object p1

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    new-instance p1, Lorg/json/JSONObject;

    invoke-direct {p1}, Lorg/json/JSONObject;-><init>()V

    const-string v1, "created"

    const-string v2, "safemode"

    invoke-static {p0, v1, v2, p1}, Lin/juspay/juspayppsafemode/b;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V

    .line 3
    :try_start_0
    invoke-virtual {p0}, Landroid/app/Activity;->getIntent()Landroid/content/Intent;

    move-result-object p1

    const-string v1, "payload"

    invoke-virtual {p1, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    new-instance v1, Lorg/json/JSONObject;

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string p1, "orderDetails"

    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->b:Ljava/lang/String;

    new-instance p1, Lorg/json/JSONObject;

    iget-object v3, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->b:Ljava/lang/String;

    invoke-direct {p1, v3}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v3, "order_id"

    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->c:Ljava/lang/String;

    const-string v3, "merchant_id"

    invoke-virtual {p1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->d:Ljava/lang/String;

    const-string v3, "signature"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->e:Ljava/lang/String;

    const-string v3, "merchantKeyId"

    invoke-virtual {v1, v3}, Lorg/json/JSONObject;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->f:Ljava/lang/String;

    const-string v3, "endUrls"

    const/4 v4, 0x0

    invoke-virtual {v1, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v3, :cond_0

    new-instance v5, Lorg/json/JSONArray;

    invoke-direct {v5, v3}, Lorg/json/JSONArray;-><init>(Ljava/lang/String;)V

    iput-object v5, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->j:Lorg/json/JSONArray;

    :cond_0
    const-string v3, "return_url"

    invoke-virtual {p1, v3, v4}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->k:Ljava/lang/String;

    const-string p1, "environment"

    const-string v3, "prod"

    invoke-virtual {v1, p1, v3}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lin/juspay/juspayppsafemode/GlobalConstants;->setEnv(Ljava/lang/String;)V

    const-string p1, "started"

    invoke-static {p0, p1, v2, v1}, Lin/juspay/juspayppsafemode/b;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_0

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Ljava/lang/Exception;->printStackTrace()V

    sget-object p1, Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;->INVALID_REQUEST:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    invoke-virtual {p0, p1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V

    .line 4
    :goto_0
    new-instance p1, Lin/juspay/juspayppsafemode/c/e;

    new-instance v1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$a;

    invoke-direct {v1, p0}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$a;-><init>(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;)V

    invoke-direct {p1, v1}, Lin/juspay/juspayppsafemode/c/e;-><init>(Lin/juspay/juspayppsafemode/c/c;)V

    const/4 v1, 0x4

    new-array v1, v1, [Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, Lin/juspay/juspayppsafemode/GlobalConstants;->getBaseURL()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    const-string v3, "/v2/orders"

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v0

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->b:Ljava/lang/String;

    const/4 v2, 0x1

    aput-object v0, v1, v2

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->e:Ljava/lang/String;

    const/4 v2, 0x2

    aput-object v0, v1, v2

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->f:Ljava/lang/String;

    const/4 v2, 0x3

    aput-object v0, v1, v2

    invoke-virtual {p1, v1}, Landroid/os/AsyncTask;->execute([Ljava/lang/Object;)Landroid/os/AsyncTask;

    return-void
.end method

.method public onDestroy()V
    .locals 3

    const-string v0, "JuspaySafeModeActivity"

    const-string v1, "onDestroy called"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    :try_start_0
    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->i:Lin/juspay/juspayppsafemode/c/f;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_1

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    :try_start_1
    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->i:Lin/juspay/juspayppsafemode/c/f;

    const/4 v2, 0x1

    .line 1
    iput-boolean v2, v0, Lin/juspay/juspayppsafemode/c/f;->d:Z

    .line 2
    iput-object v1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->i:Lin/juspay/juspayppsafemode/c/f;
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_0

    :catch_0
    :cond_0
    :try_start_2
    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;

    if-eqz v0, :cond_2

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;

    invoke-virtual {v0}, Landroid/app/AlertDialog;->dismiss()V

    :cond_1
    iput-object v1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->h:Landroid/app/AlertDialog;
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_1

    goto :goto_0

    :catch_1
    move-exception v0

    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V

    :cond_2
    :goto_0
    invoke-super {p0}, Landroidx/appcompat/app/AppCompatActivity;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 2

    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onPause()V

    const-string v0, "JuspaySafeModeActivity"

    const-string v1, "onPause Called"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

.method public onResume()V
    .locals 2

    invoke-super {p0}, Landroidx/fragment/app/FragmentActivity;->onResume()V

    const-string v0, "JuspaySafeModeActivity"

    const-string v1, "onResume Called"

    invoke-static {v0, v1}, Landroid/util/Log;->d(Ljava/lang/String;Ljava/lang/String;)I

    return-void
.end method

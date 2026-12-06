.class public Lin/juspay/mystique/c;
.super Landroid/os/AsyncTask;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Landroid/os/AsyncTask<",
        "Ljava/lang/String;",
        "Ljava/lang/Void;",
        "Landroid/graphics/Bitmap;",
        ">;"
    }
.end annotation


# instance fields
.field private final a:Lin/juspay/mystique/DynamicUI;

.field private b:Landroid/widget/BaseAdapter;

.field private c:Ljava/lang/String;

.field private d:Lin/juspay/mystique/b;

.field private e:Ljava/lang/Integer;

.field private f:Landroid/content/Context;


# direct methods
.method public constructor <init>(Landroid/widget/BaseAdapter;Ljava/lang/Integer;Landroid/content/Context;Lin/juspay/mystique/b;Lin/juspay/mystique/DynamicUI;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Landroid/os/AsyncTask;-><init>()V

    .line 2
    iput-object p1, p0, Lin/juspay/mystique/c;->b:Landroid/widget/BaseAdapter;

    .line 3
    iput-object p2, p0, Lin/juspay/mystique/c;->e:Ljava/lang/Integer;

    .line 4
    iput-object p3, p0, Lin/juspay/mystique/c;->f:Landroid/content/Context;

    .line 5
    iput-object p4, p0, Lin/juspay/mystique/c;->d:Lin/juspay/mystique/b;

    .line 6
    iput-object p5, p0, Lin/juspay/mystique/c;->a:Lin/juspay/mystique/DynamicUI;

    return-void
.end method

.method private a(Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 4

    .line 8
    iget-object v0, p0, Lin/juspay/mystique/c;->d:Lin/juspay/mystique/b;

    invoke-virtual {v0, p1}, Lin/juspay/mystique/b;->a(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object v0

    const/4 v1, 0x0

    if-nez v0, :cond_0

    .line 9
    :try_start_0
    new-instance v0, Ljava/net/URL;

    invoke-direct {v0, p1}, Ljava/net/URL;-><init>(Ljava/lang/String;)V

    .line 10
    invoke-virtual {v0}, Ljava/net/URL;->openConnection()Ljava/net/URLConnection;

    move-result-object p1

    invoke-static {p1}, Lcom/google/firebase/perf/network/FirebasePerfUrlConnection;->instrument(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/net/URLConnection;

    check-cast p1, Ljava/net/HttpURLConnection;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const/4 v0, 0x1

    .line 11
    :try_start_1
    invoke-virtual {p1, v0}, Ljava/net/HttpURLConnection;->setDoInput(Z)V

    .line 12
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->connect()V

    .line 13
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->getInputStream()Ljava/io/InputStream;

    move-result-object v0

    .line 14
    invoke-static {v0}, Landroid/graphics/BitmapFactory;->decodeStream(Ljava/io/InputStream;)Landroid/graphics/Bitmap;

    move-result-object v0
    :try_end_1
    .catch Ljava/lang/Exception; {:try_start_1 .. :try_end_1} :catch_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_1

    .line 15
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v0

    :catchall_0
    move-exception v0

    goto :goto_0

    :catch_0
    move-object p1, v1

    .line 16
    :catch_1
    :try_start_2
    iget-object v0, p0, Lin/juspay/mystique/c;->f:Landroid/content/Context;

    invoke-virtual {v0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    iget-object v2, p0, Lin/juspay/mystique/c;->e:Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-static {v0, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v0
    :try_end_2
    .catch Ljava/lang/Exception; {:try_start_2 .. :try_end_2} :catch_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    .line 17
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    return-object v0

    :catchall_1
    move-exception v0

    move-object v1, p1

    goto :goto_0

    .line 18
    :catch_2
    :try_start_3
    iget-object v0, p0, Lin/juspay/mystique/c;->a:Lin/juspay/mystique/DynamicUI;

    invoke-virtual {v0}, Lin/juspay/mystique/DynamicUI;->getLogger()Lin/juspay/mystique/DuiLogger;

    move-result-object v0

    const-string v2, "IMG_ERR"

    const-string v3, "Not able to apply placeholder"

    invoke-interface {v0, v2, v3}, Lin/juspay/mystique/DuiLogger;->e(Ljava/lang/String;Ljava/lang/String;)V
    :try_end_3
    .catchall {:try_start_3 .. :try_end_3} :catchall_1

    .line 19
    invoke-virtual {p1}, Ljava/net/HttpURLConnection;->disconnect()V

    goto :goto_1

    :goto_0
    invoke-virtual {v1}, Ljava/net/HttpURLConnection;->disconnect()V

    .line 20
    throw v0

    :cond_0
    :goto_1
    return-object v1
.end method


# virtual methods
.method protected varargs a([Ljava/lang/String;)Landroid/graphics/Bitmap;
    .locals 1

    const/4 v0, 0x0

    .line 1
    aget-object p1, p1, v0

    iput-object p1, p0, Lin/juspay/mystique/c;->c:Ljava/lang/String;

    .line 2
    invoke-direct {p0, p1}, Lin/juspay/mystique/c;->a(Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1
.end method

.method protected a(Landroid/graphics/Bitmap;)V
    .locals 2

    .line 3
    invoke-super {p0, p1}, Landroid/os/AsyncTask;->onPostExecute(Ljava/lang/Object;)V

    if-eqz p1, :cond_1

    .line 4
    iget-object v0, p0, Lin/juspay/mystique/c;->d:Lin/juspay/mystique/b;

    iget-object v1, p0, Lin/juspay/mystique/c;->c:Ljava/lang/String;

    invoke-virtual {v0, v1, p1}, Lin/juspay/mystique/b;->a(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    .line 5
    iget-object p1, p0, Lin/juspay/mystique/c;->b:Landroid/widget/BaseAdapter;

    if-eqz p1, :cond_0

    .line 6
    invoke-virtual {p1}, Landroid/widget/BaseAdapter;->notifyDataSetChanged()V

    goto :goto_0

    .line 7
    :cond_0
    iget-object p1, p0, Lin/juspay/mystique/c;->a:Lin/juspay/mystique/DynamicUI;

    invoke-virtual {p1}, Lin/juspay/mystique/DynamicUI;->getLogger()Lin/juspay/mystique/DuiLogger;

    move-result-object p1

    const-string v0, "IMG_ERR"

    const-string v1, "Fetching image from url failed. Null adapter passed"

    invoke-interface {p1, v0, v1}, Lin/juspay/mystique/DuiLogger;->e(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    :goto_0
    return-void
.end method

.method protected bridge synthetic doInBackground([Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, [Ljava/lang/String;

    invoke-virtual {p0, p1}, Lin/juspay/mystique/c;->a([Ljava/lang/String;)Landroid/graphics/Bitmap;

    move-result-object p1

    return-object p1
.end method

.method protected bridge synthetic onPostExecute(Ljava/lang/Object;)V
    .locals 0

    .line 1
    check-cast p1, Landroid/graphics/Bitmap;

    invoke-virtual {p0, p1}, Lin/juspay/mystique/c;->a(Landroid/graphics/Bitmap;)V

    return-void
.end method

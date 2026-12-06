.class public Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;
.super Ljava/lang/Object;
.source ""

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->a(Lin/juspay/juspayppsafemode/c/b;)Z
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lin/juspay/juspayppsafemode/c/b;

.field public final synthetic b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;


# direct methods
.method public constructor <init>(Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;Lin/juspay/juspayppsafemode/c/b;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;

    iput-object p2, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;->a:Lin/juspay/juspayppsafemode/c/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 4

    :try_start_0
    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;

    iget-object v0, v0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    sget v1, Lin/juspay/juspayppsafemode/R$id;->loader_root:I

    invoke-virtual {v0, v1}, Landroidx/appcompat/app/AppCompatActivity;->findViewById(I)Landroid/view/View;

    move-result-object v0

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/view/View;->setVisibility(I)V

    new-instance v0, Lorg/json/JSONObject;

    new-instance v1, Ljava/lang/String;

    iget-object v2, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;->a:Lin/juspay/juspayppsafemode/c/b;

    .line 1
    iget-object v2, v2, Lin/juspay/juspayppsafemode/c/b;->c:[B

    .line 2
    invoke-direct {v1, v2}, Ljava/lang/String;-><init>([B)V

    invoke-direct {v0, v1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    const-string v1, "status"

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Lorg/json/JSONObject;->optString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_0

    iget-object v1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;

    iget-object v1, v1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    .line 3
    iput-object v0, v1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 4
    :cond_0
    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;

    iget-object v1, v0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    .line 5
    iget-object v2, v1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;

    goto :goto_0

    :catchall_0
    move-exception v0

    goto :goto_1

    :catch_0
    move-exception v0

    .line 6
    :try_start_1
    invoke-virtual {v0}, Ljava/lang/Exception;->printStackTrace()V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    iget-object v0, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;

    iget-object v1, v0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    .line 7
    iget-object v2, v1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;

    .line 8
    :goto_0
    iget-object v0, v0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->a:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    .line 9
    invoke-virtual {v1, v2, v0}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Ljava/lang/String;Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V

    return-void

    .line 10
    :goto_1
    iget-object v1, p0, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c$a;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;

    iget-object v2, v1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->b:Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;

    .line 11
    iget-object v3, v2, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->g:Ljava/lang/String;

    .line 12
    iget-object v1, v1, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity$c;->a:Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;

    .line 13
    invoke-virtual {v2, v3, v1}, Lin/juspay/juspayppsafemode/JuspaySafeModeActivity;->a(Ljava/lang/String;Lin/juspay/juspayppsafemode/GlobalConstants$ErrorCode;)V

    .line 14
    throw v0
.end method

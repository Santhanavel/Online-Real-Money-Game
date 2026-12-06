.class Lin/juspay/hypersdk/core/JBridge$28;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lin/juspay/hypersdk/core/JBridge;->generateQRCode(Ljava/lang/String;Ljava/lang/String;IILjava/lang/String;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lin/juspay/hypersdk/core/JBridge;

.field final synthetic val$bitMatrix:Lin/juspay/widget/qrscanner/com/google/zxing/common/BitMatrix;

.field final synthetic val$callback:Ljava/lang/String;

.field final synthetic val$height:I

.field final synthetic val$view:Landroid/widget/ImageView;

.field final synthetic val$width:I


# direct methods
.method constructor <init>(Lin/juspay/hypersdk/core/JBridge;IILin/juspay/widget/qrscanner/com/google/zxing/common/BitMatrix;Landroid/widget/ImageView;Ljava/lang/String;)V
    .locals 0

    iput-object p1, p0, Lin/juspay/hypersdk/core/JBridge$28;->this$0:Lin/juspay/hypersdk/core/JBridge;

    iput p2, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$width:I

    iput p3, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$height:I

    iput-object p4, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$bitMatrix:Lin/juspay/widget/qrscanner/com/google/zxing/common/BitMatrix;

    iput-object p5, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$view:Landroid/widget/ImageView;

    iput-object p6, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$callback:Ljava/lang/String;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 5

    iget v0, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$width:I

    iget v1, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$height:I

    sget-object v2, Landroid/graphics/Bitmap$Config;->RGB_565:Landroid/graphics/Bitmap$Config;

    invoke-static {v0, v1, v2}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    :goto_0
    iget v3, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$width:I

    if-ge v2, v3, :cond_2

    const/4 v3, 0x0

    :goto_1
    iget v4, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$height:I

    if-ge v3, v4, :cond_1

    iget-object v4, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$bitMatrix:Lin/juspay/widget/qrscanner/com/google/zxing/common/BitMatrix;

    invoke-virtual {v4, v2, v3}, Lin/juspay/widget/qrscanner/com/google/zxing/common/BitMatrix;->get(II)Z

    move-result v4

    if-eqz v4, :cond_0

    const/high16 v4, -0x1000000

    goto :goto_2

    :cond_0
    const/4 v4, -0x1

    :goto_2
    invoke-virtual {v0, v2, v3, v4}, Landroid/graphics/Bitmap;->setPixel(III)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_1
    add-int/lit8 v2, v2, 0x1

    goto :goto_0

    :cond_2
    iget-object v1, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$view:Landroid/widget/ImageView;

    invoke-virtual {v1, v0}, Landroid/widget/ImageView;->setImageBitmap(Landroid/graphics/Bitmap;)V

    iget-object v0, p0, Lin/juspay/hypersdk/core/JBridge$28;->this$0:Lin/juspay/hypersdk/core/JBridge;

    iget-object v1, p0, Lin/juspay/hypersdk/core/JBridge$28;->val$callback:Ljava/lang/String;

    const-string v2, "SUCCESS"

    invoke-virtual {v0, v1, v2}, Lin/juspay/hypersdk/core/DuiInterface;->invokeCallbackInDUIWebview(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.class public final synthetic Lcom/reactnativehmssdk/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Landroid/view/PixelCopy$OnPixelCopyFinishedListener;


# instance fields
.field public final synthetic a:Landroid/graphics/Bitmap;

.field public final synthetic b:Lcom/facebook/react/bridge/WritableMap;

.field public final synthetic c:Lcom/facebook/react/bridge/ReactContext;

.field public final synthetic d:I

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public synthetic constructor <init>(Landroid/graphics/Bitmap;Lcom/facebook/react/bridge/WritableMap;Lcom/facebook/react/bridge/ReactContext;ILjava/lang/String;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/reactnativehmssdk/a;->a:Landroid/graphics/Bitmap;

    iput-object p2, p0, Lcom/reactnativehmssdk/a;->b:Lcom/facebook/react/bridge/WritableMap;

    iput-object p3, p0, Lcom/reactnativehmssdk/a;->c:Lcom/facebook/react/bridge/ReactContext;

    iput p4, p0, Lcom/reactnativehmssdk/a;->d:I

    iput-object p5, p0, Lcom/reactnativehmssdk/a;->e:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public final onPixelCopyFinished(I)V
    .locals 6

    iget-object v0, p0, Lcom/reactnativehmssdk/a;->a:Landroid/graphics/Bitmap;

    iget-object v1, p0, Lcom/reactnativehmssdk/a;->b:Lcom/facebook/react/bridge/WritableMap;

    iget-object v2, p0, Lcom/reactnativehmssdk/a;->c:Lcom/facebook/react/bridge/ReactContext;

    iget v3, p0, Lcom/reactnativehmssdk/a;->d:I

    iget-object v4, p0, Lcom/reactnativehmssdk/a;->e:Ljava/lang/String;

    move v5, p1

    invoke-static/range {v0 .. v5}, Lcom/reactnativehmssdk/e;->y(Landroid/graphics/Bitmap;Lcom/facebook/react/bridge/WritableMap;Lcom/facebook/react/bridge/ReactContext;ILjava/lang/String;I)V

    return-void
.end method

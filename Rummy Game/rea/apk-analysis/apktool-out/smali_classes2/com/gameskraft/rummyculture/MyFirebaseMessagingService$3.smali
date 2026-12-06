.class Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;
.super Ljava/lang/Object;
.source "MyFirebaseMessagingService.java"

# interfaces
.implements Lcom/squareup/picasso/x;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->imageShowNotification(Ljava/lang/String;Ljava/lang/String;Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

.field final synthetic val$bundle:Landroid/os/Bundle;


# direct methods
.method constructor <init>(Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    iput-object p2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;->val$bundle:Landroid/os/Bundle;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onBitmapFailed(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    .line 1
    iget-object p1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    invoke-virtual {p1}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object p1

    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;->val$bundle:Landroid/os/Bundle;

    invoke-static {p1, v0}, Lcom/clevertap/android/sdk/CleverTapAPI;->l(Landroid/content/Context;Landroid/os/Bundle;)V

    return-void
.end method

.method public onBitmapLoaded(Landroid/graphics/Bitmap;Lcom/squareup/picasso/Picasso$LoadedFrom;)V
    .locals 1

    .line 1
    iget-object p2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$3;->val$bundle:Landroid/os/Bundle;

    invoke-virtual {p2, p1, v0}, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;->showNotification(Landroid/graphics/Bitmap;Landroid/os/Bundle;)V

    return-void
.end method

.method public onPrepareLoad(Landroid/graphics/drawable/Drawable;)V
    .locals 0

    return-void
.end method

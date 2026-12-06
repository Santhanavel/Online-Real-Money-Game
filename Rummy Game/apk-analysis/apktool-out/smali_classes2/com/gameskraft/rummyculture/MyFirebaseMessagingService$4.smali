.class Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;
.super Ljava/lang/Object;
.source "MyFirebaseMessagingService.java"

# interfaces
.implements Ljava/lang/Runnable;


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

.field final synthetic val$myTarget:Lcom/squareup/picasso/x;

.field final synthetic val$url:Ljava/lang/String;


# direct methods
.method constructor <init>(Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;Ljava/lang/String;Lcom/squareup/picasso/x;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    iput-object p2, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;->val$url:Ljava/lang/String;

    iput-object p3, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;->val$myTarget:Lcom/squareup/picasso/x;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;->this$0:Lcom/gameskraft/rummyculture/MyFirebaseMessagingService;

    invoke-virtual {v0}, Landroid/app/Service;->getApplicationContext()Landroid/content/Context;

    move-result-object v0

    invoke-static {v0}, Lcom/squareup/picasso/Picasso;->p(Landroid/content/Context;)Lcom/squareup/picasso/Picasso;

    move-result-object v0

    iget-object v1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;->val$url:Ljava/lang/String;

    .line 2
    invoke-virtual {v0, v1}, Lcom/squareup/picasso/Picasso;->k(Ljava/lang/String;)Lcom/squareup/picasso/s;

    move-result-object v0

    iget-object v1, p0, Lcom/gameskraft/rummyculture/MyFirebaseMessagingService$4;->val$myTarget:Lcom/squareup/picasso/x;

    .line 3
    invoke-virtual {v0, v1}, Lcom/squareup/picasso/s;->d(Lcom/squareup/picasso/x;)V

    return-void
.end method

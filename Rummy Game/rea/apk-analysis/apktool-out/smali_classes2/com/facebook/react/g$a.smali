.class Lcom/facebook/react/g$a;
.super Lcom/facebook/react/j;
.source "ReactActivityDelegate.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/g;->onCreate(Landroid/os/Bundle;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic f:Lcom/facebook/react/g;


# direct methods
.method constructor <init>(Lcom/facebook/react/g;Landroid/app/Activity;Lcom/facebook/react/n;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/g$a;->f:Lcom/facebook/react/g;

    invoke-direct {p0, p2, p3, p4, p5}, Lcom/facebook/react/j;-><init>(Landroid/app/Activity;Lcom/facebook/react/n;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method


# virtual methods
.method protected a()Lcom/facebook/react/s;
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/facebook/react/g$a;->f:Lcom/facebook/react/g;

    invoke-virtual {v0}, Lcom/facebook/react/g;->createRootView()Lcom/facebook/react/s;

    move-result-object v0

    return-object v0
.end method

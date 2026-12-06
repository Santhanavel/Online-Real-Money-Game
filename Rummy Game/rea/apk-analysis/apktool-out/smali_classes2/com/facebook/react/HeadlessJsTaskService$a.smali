.class Lcom/facebook/react/HeadlessJsTaskService$a;
.super Ljava/lang/Object;
.source "HeadlessJsTaskService.java"

# interfaces
.implements Lcom/facebook/react/k$l;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/HeadlessJsTaskService;->startTask(Lcom/facebook/react/w/a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/w/a;

.field final synthetic b:Lcom/facebook/react/k;

.field final synthetic c:Lcom/facebook/react/HeadlessJsTaskService;


# direct methods
.method constructor <init>(Lcom/facebook/react/HeadlessJsTaskService;Lcom/facebook/react/w/a;Lcom/facebook/react/k;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/HeadlessJsTaskService$a;->c:Lcom/facebook/react/HeadlessJsTaskService;

    iput-object p2, p0, Lcom/facebook/react/HeadlessJsTaskService$a;->a:Lcom/facebook/react/w/a;

    iput-object p3, p0, Lcom/facebook/react/HeadlessJsTaskService$a;->b:Lcom/facebook/react/k;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onReactContextInitialized(Lcom/facebook/react/bridge/ReactContext;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/facebook/react/HeadlessJsTaskService$a;->c:Lcom/facebook/react/HeadlessJsTaskService;

    iget-object v1, p0, Lcom/facebook/react/HeadlessJsTaskService$a;->a:Lcom/facebook/react/w/a;

    invoke-static {v0, p1, v1}, Lcom/facebook/react/HeadlessJsTaskService;->access$000(Lcom/facebook/react/HeadlessJsTaskService;Lcom/facebook/react/bridge/ReactContext;Lcom/facebook/react/w/a;)V

    .line 2
    iget-object p1, p0, Lcom/facebook/react/HeadlessJsTaskService$a;->b:Lcom/facebook/react/k;

    invoke-virtual {p1, p0}, Lcom/facebook/react/k;->b0(Lcom/facebook/react/k$l;)V

    return-void
.end method

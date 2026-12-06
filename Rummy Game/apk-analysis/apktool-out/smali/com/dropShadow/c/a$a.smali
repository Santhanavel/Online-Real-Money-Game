.class Lcom/dropShadow/c/a$a;
.super Ljava/lang/Object;
.source "DropShadowListener.java"

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/dropShadow/c/a;->a(Lcom/facebook/react/uimanager/events/c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/facebook/react/uimanager/events/c;

.field final synthetic b:Lcom/dropShadow/c/a;


# direct methods
.method constructor <init>(Lcom/dropShadow/c/a;Lcom/facebook/react/uimanager/events/c;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/dropShadow/c/a$a;->b:Lcom/dropShadow/c/a;

    iput-object p2, p0, Lcom/dropShadow/c/a$a;->a:Lcom/facebook/react/uimanager/events/c;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/dropShadow/c/a$a;->b:Lcom/dropShadow/c/a;

    iget-object v1, p0, Lcom/dropShadow/c/a$a;->a:Lcom/facebook/react/uimanager/events/c;

    invoke-static {v0, v1}, Lcom/dropShadow/c/a;->b(Lcom/dropShadow/c/a;Lcom/facebook/react/uimanager/events/c;)V

    return-void
.end method

.class Lcom/facebook/react/g$b;
.super Ljava/lang/Object;
.source "ReactActivityDelegate.java"

# interfaces
.implements Lcom/facebook/react/bridge/Callback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/facebook/react/g;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:[Ljava/lang/String;

.field final synthetic c:[I

.field final synthetic d:Lcom/facebook/react/g;


# direct methods
.method constructor <init>(Lcom/facebook/react/g;I[Ljava/lang/String;[I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/facebook/react/g$b;->d:Lcom/facebook/react/g;

    iput p2, p0, Lcom/facebook/react/g$b;->a:I

    iput-object p3, p0, Lcom/facebook/react/g$b;->b:[Ljava/lang/String;

    iput-object p4, p0, Lcom/facebook/react/g$b;->c:[I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public varargs invoke([Ljava/lang/Object;)V
    .locals 3

    .line 1
    iget-object p1, p0, Lcom/facebook/react/g$b;->d:Lcom/facebook/react/g;

    invoke-static {p1}, Lcom/facebook/react/g;->access$000(Lcom/facebook/react/g;)Lcom/facebook/react/modules/core/f;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object p1, p0, Lcom/facebook/react/g$b;->d:Lcom/facebook/react/g;

    .line 2
    invoke-static {p1}, Lcom/facebook/react/g;->access$000(Lcom/facebook/react/g;)Lcom/facebook/react/modules/core/f;

    move-result-object p1

    iget v0, p0, Lcom/facebook/react/g$b;->a:I

    iget-object v1, p0, Lcom/facebook/react/g$b;->b:[Ljava/lang/String;

    iget-object v2, p0, Lcom/facebook/react/g$b;->c:[I

    invoke-interface {p1, v0, v1, v2}, Lcom/facebook/react/modules/core/f;->onRequestPermissionsResult(I[Ljava/lang/String;[I)Z

    move-result p1

    if-eqz p1, :cond_0

    .line 3
    iget-object p1, p0, Lcom/facebook/react/g$b;->d:Lcom/facebook/react/g;

    const/4 v0, 0x0

    invoke-static {p1, v0}, Lcom/facebook/react/g;->access$002(Lcom/facebook/react/g;Lcom/facebook/react/modules/core/f;)Lcom/facebook/react/modules/core/f;

    :cond_0
    return-void
.end method

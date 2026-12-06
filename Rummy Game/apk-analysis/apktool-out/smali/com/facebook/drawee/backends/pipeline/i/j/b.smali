.class public Lcom/facebook/drawee/backends/pipeline/i/j/b;
.super Ljava/lang/Object;
.source "ImagePerfImageOriginListener.java"

# interfaces
.implements Lcom/facebook/drawee/backends/pipeline/i/b;


# instance fields
.field private final a:Lcom/facebook/drawee/backends/pipeline/i/i;

.field private final b:Lcom/facebook/drawee/backends/pipeline/i/g;


# direct methods
.method public constructor <init>(Lcom/facebook/drawee/backends/pipeline/i/i;Lcom/facebook/drawee/backends/pipeline/i/g;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/b;->a:Lcom/facebook/drawee/backends/pipeline/i/i;

    .line 3
    iput-object p2, p0, Lcom/facebook/drawee/backends/pipeline/i/j/b;->b:Lcom/facebook/drawee/backends/pipeline/i/g;

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;IZLjava/lang/String;)V
    .locals 0

    .line 1
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/b;->a:Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-virtual {p1, p2}, Lcom/facebook/drawee/backends/pipeline/i/i;->p(I)V

    .line 2
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/b;->a:Lcom/facebook/drawee/backends/pipeline/i/i;

    invoke-virtual {p1, p4}, Lcom/facebook/drawee/backends/pipeline/i/i;->y(Ljava/lang/String;)V

    .line 3
    iget-object p1, p0, Lcom/facebook/drawee/backends/pipeline/i/j/b;->b:Lcom/facebook/drawee/backends/pipeline/i/g;

    iget-object p2, p0, Lcom/facebook/drawee/backends/pipeline/i/j/b;->a:Lcom/facebook/drawee/backends/pipeline/i/i;

    const/4 p3, 0x1

    invoke-virtual {p1, p2, p3}, Lcom/facebook/drawee/backends/pipeline/i/g;->b(Lcom/facebook/drawee/backends/pipeline/i/i;I)V

    return-void
.end method

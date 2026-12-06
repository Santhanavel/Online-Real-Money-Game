.class public Lc2$b/a/a/a/a/a/n$a;
.super Lcom/facebook/imagepipeline/d/b;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lc2$b/a/a/a/a/a/n;->b(Ljava/lang/String;)Lcom/google/android/gms/tasks/Task;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x1
    name = null
.end annotation


# instance fields
.field public final synthetic a:Lcom/google/android/gms/tasks/f;

.field public final synthetic b:Ljava/lang/String;


# direct methods
.method public constructor <init>(Lcom/google/android/gms/tasks/f;Ljava/lang/String;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lc2$b/a/a/a/a/a/n$a;->a:Lcom/google/android/gms/tasks/f;

    iput-object p2, p0, Lc2$b/a/a/a/a/a/n$a;->b:Ljava/lang/String;

    invoke-direct {p0}, Lcom/facebook/imagepipeline/d/b;-><init>()V

    return-void
.end method


# virtual methods
.method public e(Lcom/facebook/datasource/b;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/facebook/datasource/b<",
            "Lcom/facebook/common/references/a<",
            "Lcom/facebook/imagepipeline/image/b;",
            ">;>;)V"
        }
    .end annotation

    .line 1
    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    const-string v1, "Failed to load an image: "

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, Lc2$b/a/a/a/a/a/n$a;->b:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-interface {p1}, Lcom/facebook/datasource/b;->b()Ljava/lang/Throwable;

    move-result-object p1

    const-string v1, "ResourceUtils"

    invoke-static {v1, v0, p1}, Lapp/notifee/core/Logger;->e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V

    .line 2
    iget-object p1, p0, Lc2$b/a/a/a/a/a/n$a;->a:Lcom/google/android/gms/tasks/f;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/google/android/gms/tasks/f;->c(Ljava/lang/Object;)V

    return-void
.end method

.method public g(Landroid/graphics/Bitmap;)V
    .locals 1

    .line 1
    iget-object v0, p0, Lc2$b/a/a/a/a/a/n$a;->a:Lcom/google/android/gms/tasks/f;

    invoke-virtual {v0, p1}, Lcom/google/android/gms/tasks/f;->c(Ljava/lang/Object;)V

    return-void
.end method

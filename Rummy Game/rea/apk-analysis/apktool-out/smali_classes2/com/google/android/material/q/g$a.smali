.class Lcom/google/android/material/q/g$a;
.super Ljava/lang/Object;
.source "MaterialShapeDrawable.java"

# interfaces
.implements Lcom/google/android/material/q/l$a;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/q/g;-><init>(Lcom/google/android/material/q/g$c;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/q/g;


# direct methods
.method constructor <init>(Lcom/google/android/material/q/g;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/q/g$a;->a:Lcom/google/android/material/q/g;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Lcom/google/android/material/q/m;Landroid/graphics/Matrix;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g$a;->a:Lcom/google/android/material/q/g;

    invoke-static {v0}, Lcom/google/android/material/q/g;->b(Lcom/google/android/material/q/g;)[Lcom/google/android/material/q/m$g;

    move-result-object v0

    invoke-virtual {p1, p2}, Lcom/google/android/material/q/m;->e(Landroid/graphics/Matrix;)Lcom/google/android/material/q/m$g;

    move-result-object p1

    aput-object p1, v0, p3

    return-void
.end method

.method public b(Lcom/google/android/material/q/m;Landroid/graphics/Matrix;I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/q/g$a;->a:Lcom/google/android/material/q/g;

    invoke-static {v0}, Lcom/google/android/material/q/g;->c(Lcom/google/android/material/q/g;)[Lcom/google/android/material/q/m$g;

    move-result-object v0

    invoke-virtual {p1, p2}, Lcom/google/android/material/q/m;->e(Landroid/graphics/Matrix;)Lcom/google/android/material/q/m$g;

    move-result-object p1

    aput-object p1, v0, p3

    return-void
.end method

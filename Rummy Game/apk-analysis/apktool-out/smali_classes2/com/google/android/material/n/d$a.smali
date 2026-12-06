.class Lcom/google/android/material/n/d$a;
.super Landroidx/core/content/f/f$c;
.source "TextAppearance.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/n/d;->h(Landroid/content/Context;Lcom/google/android/material/n/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lcom/google/android/material/n/f;

.field final synthetic b:Lcom/google/android/material/n/d;


# direct methods
.method constructor <init>(Lcom/google/android/material/n/d;Lcom/google/android/material/n/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/n/d$a;->b:Lcom/google/android/material/n/d;

    iput-object p2, p0, Lcom/google/android/material/n/d$a;->a:Lcom/google/android/material/n/f;

    invoke-direct {p0}, Landroidx/core/content/f/f$c;-><init>()V

    return-void
.end method


# virtual methods
.method public d(I)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/n/d$a;->b:Lcom/google/android/material/n/d;

    const/4 v1, 0x1

    invoke-static {v0, v1}, Lcom/google/android/material/n/d;->c(Lcom/google/android/material/n/d;Z)Z

    .line 2
    iget-object v0, p0, Lcom/google/android/material/n/d$a;->a:Lcom/google/android/material/n/f;

    invoke-virtual {v0, p1}, Lcom/google/android/material/n/f;->a(I)V

    return-void
.end method

.method public e(Landroid/graphics/Typeface;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/n/d$a;->b:Lcom/google/android/material/n/d;

    iget v1, v0, Lcom/google/android/material/n/d;->e:I

    invoke-static {p1, v1}, Landroid/graphics/Typeface;->create(Landroid/graphics/Typeface;I)Landroid/graphics/Typeface;

    move-result-object p1

    invoke-static {v0, p1}, Lcom/google/android/material/n/d;->b(Lcom/google/android/material/n/d;Landroid/graphics/Typeface;)Landroid/graphics/Typeface;

    .line 2
    iget-object p1, p0, Lcom/google/android/material/n/d$a;->b:Lcom/google/android/material/n/d;

    const/4 v0, 0x1

    invoke-static {p1, v0}, Lcom/google/android/material/n/d;->c(Lcom/google/android/material/n/d;Z)Z

    .line 3
    iget-object p1, p0, Lcom/google/android/material/n/d$a;->a:Lcom/google/android/material/n/f;

    iget-object v0, p0, Lcom/google/android/material/n/d$a;->b:Lcom/google/android/material/n/d;

    invoke-static {v0}, Lcom/google/android/material/n/d;->a(Lcom/google/android/material/n/d;)Landroid/graphics/Typeface;

    move-result-object v0

    const/4 v1, 0x0

    invoke-virtual {p1, v0, v1}, Lcom/google/android/material/n/f;->b(Landroid/graphics/Typeface;Z)V

    return-void
.end method

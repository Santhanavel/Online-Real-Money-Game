.class Lcom/google/android/material/n/d$b;
.super Lcom/google/android/material/n/f;
.source "TextAppearance.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/n/d;->g(Landroid/content/Context;Landroid/text/TextPaint;Lcom/google/android/material/n/f;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Landroid/text/TextPaint;

.field final synthetic b:Lcom/google/android/material/n/f;

.field final synthetic c:Lcom/google/android/material/n/d;


# direct methods
.method constructor <init>(Lcom/google/android/material/n/d;Landroid/text/TextPaint;Lcom/google/android/material/n/f;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/n/d$b;->c:Lcom/google/android/material/n/d;

    iput-object p2, p0, Lcom/google/android/material/n/d$b;->a:Landroid/text/TextPaint;

    iput-object p3, p0, Lcom/google/android/material/n/d$b;->b:Lcom/google/android/material/n/f;

    invoke-direct {p0}, Lcom/google/android/material/n/f;-><init>()V

    return-void
.end method


# virtual methods
.method public a(I)V
    .locals 1

    .line 1
    iget-object v0, p0, Lcom/google/android/material/n/d$b;->b:Lcom/google/android/material/n/f;

    invoke-virtual {v0, p1}, Lcom/google/android/material/n/f;->a(I)V

    return-void
.end method

.method public b(Landroid/graphics/Typeface;Z)V
    .locals 2

    .line 1
    iget-object v0, p0, Lcom/google/android/material/n/d$b;->c:Lcom/google/android/material/n/d;

    iget-object v1, p0, Lcom/google/android/material/n/d$b;->a:Landroid/text/TextPaint;

    invoke-virtual {v0, v1, p1}, Lcom/google/android/material/n/d;->k(Landroid/text/TextPaint;Landroid/graphics/Typeface;)V

    .line 2
    iget-object v0, p0, Lcom/google/android/material/n/d$b;->b:Lcom/google/android/material/n/f;

    invoke-virtual {v0, p1, p2}, Lcom/google/android/material/n/f;->b(Landroid/graphics/Typeface;Z)V

    return-void
.end method

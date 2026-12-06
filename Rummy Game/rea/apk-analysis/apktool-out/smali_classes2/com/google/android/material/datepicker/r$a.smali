.class Lcom/google/android/material/datepicker/r$a;
.super Ljava/lang/Object;
.source "YearGridAdapter.java"

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/google/android/material/datepicker/r;->B(I)Landroid/view/View$OnClickListener;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:I

.field final synthetic b:Lcom/google/android/material/datepicker/r;


# direct methods
.method constructor <init>(Lcom/google/android/material/datepicker/r;I)V
    .locals 0

    .line 1
    iput-object p1, p0, Lcom/google/android/material/datepicker/r$a;->b:Lcom/google/android/material/datepicker/r;

    iput p2, p0, Lcom/google/android/material/datepicker/r$a;->a:I

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 1

    .line 1
    iget p1, p0, Lcom/google/android/material/datepicker/r$a;->a:I

    iget-object v0, p0, Lcom/google/android/material/datepicker/r$a;->b:Lcom/google/android/material/datepicker/r;

    invoke-static {v0}, Lcom/google/android/material/datepicker/r;->A(Lcom/google/android/material/datepicker/r;)Lcom/google/android/material/datepicker/MaterialCalendar;

    move-result-object v0

    invoke-virtual {v0}, Lcom/google/android/material/datepicker/MaterialCalendar;->r()Lcom/google/android/material/datepicker/k;

    move-result-object v0

    iget v0, v0, Lcom/google/android/material/datepicker/k;->c:I

    invoke-static {p1, v0}, Lcom/google/android/material/datepicker/k;->b(II)Lcom/google/android/material/datepicker/k;

    move-result-object p1

    .line 2
    iget-object v0, p0, Lcom/google/android/material/datepicker/r$a;->b:Lcom/google/android/material/datepicker/r;

    invoke-static {v0}, Lcom/google/android/material/datepicker/r;->A(Lcom/google/android/material/datepicker/r;)Lcom/google/android/material/datepicker/MaterialCalendar;

    move-result-object v0

    invoke-virtual {v0, p1}, Lcom/google/android/material/datepicker/MaterialCalendar;->x(Lcom/google/android/material/datepicker/k;)V

    .line 3
    iget-object p1, p0, Lcom/google/android/material/datepicker/r$a;->b:Lcom/google/android/material/datepicker/r;

    invoke-static {p1}, Lcom/google/android/material/datepicker/r;->A(Lcom/google/android/material/datepicker/r;)Lcom/google/android/material/datepicker/MaterialCalendar;

    move-result-object p1

    sget-object v0, Lcom/google/android/material/datepicker/MaterialCalendar$CalendarSelector;->DAY:Lcom/google/android/material/datepicker/MaterialCalendar$CalendarSelector;

    invoke-virtual {p1, v0}, Lcom/google/android/material/datepicker/MaterialCalendar;->y(Lcom/google/android/material/datepicker/MaterialCalendar$CalendarSelector;)V

    return-void
.end method

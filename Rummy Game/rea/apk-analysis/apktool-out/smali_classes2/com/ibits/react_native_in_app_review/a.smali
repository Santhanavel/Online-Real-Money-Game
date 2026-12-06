.class public final synthetic Lcom/ibits/react_native_in_app_review/a;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/android/play/core/tasks/a;


# instance fields
.field public final synthetic a:Lcom/ibits/react_native_in_app_review/AppReviewModule;

.field public final synthetic b:Lcom/google/android/play/core/review/a;


# direct methods
.method public synthetic constructor <init>(Lcom/ibits/react_native_in_app_review/AppReviewModule;Lcom/google/android/play/core/review/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/ibits/react_native_in_app_review/a;->a:Lcom/ibits/react_native_in_app_review/AppReviewModule;

    iput-object p2, p0, Lcom/ibits/react_native_in_app_review/a;->b:Lcom/google/android/play/core/review/a;

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/android/play/core/tasks/d;)V
    .locals 2

    iget-object v0, p0, Lcom/ibits/react_native_in_app_review/a;->a:Lcom/ibits/react_native_in_app_review/AppReviewModule;

    iget-object v1, p0, Lcom/ibits/react_native_in_app_review/a;->b:Lcom/google/android/play/core/review/a;

    invoke-virtual {v0, v1, p1}, Lcom/ibits/react_native_in_app_review/AppReviewModule;->b(Lcom/google/android/play/core/review/a;Lcom/google/android/play/core/tasks/d;)V

    return-void
.end method

.class public final synthetic Lcom/google/firebase/messaging/w;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Landroid/content/Context;

.field public final synthetic b:Z

.field public final synthetic c:Lcom/google/android/gms/tasks/f;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;ZLcom/google/android/gms/tasks/f;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/messaging/w;->a:Landroid/content/Context;

    iput-boolean p2, p0, Lcom/google/firebase/messaging/w;->b:Z

    iput-object p3, p0, Lcom/google/firebase/messaging/w;->c:Lcom/google/android/gms/tasks/f;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Lcom/google/firebase/messaging/w;->a:Landroid/content/Context;

    iget-boolean v1, p0, Lcom/google/firebase/messaging/w;->b:Z

    iget-object v2, p0, Lcom/google/firebase/messaging/w;->c:Lcom/google/android/gms/tasks/f;

    invoke-static {v0, v1, v2}, Lcom/google/firebase/messaging/t0;->c(Landroid/content/Context;ZLcom/google/android/gms/tasks/f;)V

    return-void
.end method

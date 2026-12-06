.class public final synthetic Lcom/google/firebase/o/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/firebase/components/q;


# instance fields
.field public final synthetic a:Ljava/lang/String;

.field public final synthetic b:Lcom/google/firebase/o/h$a;


# direct methods
.method public synthetic constructor <init>(Ljava/lang/String;Lcom/google/firebase/o/h$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/o/b;->a:Ljava/lang/String;

    iput-object p2, p0, Lcom/google/firebase/o/b;->b:Lcom/google/firebase/o/h$a;

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/firebase/components/o;)Ljava/lang/Object;
    .locals 2

    iget-object v0, p0, Lcom/google/firebase/o/b;->a:Ljava/lang/String;

    iget-object v1, p0, Lcom/google/firebase/o/b;->b:Lcom/google/firebase/o/h$a;

    invoke-static {v0, v1, p1}, Lcom/google/firebase/o/h;->c(Ljava/lang/String;Lcom/google/firebase/o/h$a;Lcom/google/firebase/components/o;)Lcom/google/firebase/o/g;

    move-result-object p1

    return-object p1
.end method

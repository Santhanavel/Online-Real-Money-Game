.class public final synthetic Lcom/google/firebase/components/i;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Lcom/google/firebase/m/a$a;


# instance fields
.field public final synthetic a:Lcom/google/firebase/m/a$a;

.field public final synthetic b:Lcom/google/firebase/m/a$a;


# direct methods
.method public synthetic constructor <init>(Lcom/google/firebase/m/a$a;Lcom/google/firebase/m/a$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lcom/google/firebase/components/i;->a:Lcom/google/firebase/m/a$a;

    iput-object p2, p0, Lcom/google/firebase/components/i;->b:Lcom/google/firebase/m/a$a;

    return-void
.end method


# virtual methods
.method public final a(Lcom/google/firebase/m/b;)V
    .locals 2

    iget-object v0, p0, Lcom/google/firebase/components/i;->a:Lcom/google/firebase/m/a$a;

    iget-object v1, p0, Lcom/google/firebase/components/i;->b:Lcom/google/firebase/m/a$a;

    invoke-static {v0, v1, p1}, Lcom/google/firebase/components/y;->e(Lcom/google/firebase/m/a$a;Lcom/google/firebase/m/a$a;Lcom/google/firebase/m/b;)V

    return-void
.end method

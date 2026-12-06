.class Lcom/facebook/systrace/a$c;
.super Lcom/facebook/systrace/a$b;
.source "SystraceMessage.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lcom/facebook/systrace/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "c"
.end annotation


# direct methods
.method private constructor <init>()V
    .locals 0

    .line 1
    invoke-direct {p0}, Lcom/facebook/systrace/a$b;-><init>()V

    return-void
.end method

.method synthetic constructor <init>(Lcom/facebook/systrace/a$a;)V
    .locals 0

    .line 2
    invoke-direct {p0}, Lcom/facebook/systrace/a$c;-><init>()V

    return-void
.end method


# virtual methods
.method public a(Ljava/lang/String;I)Lcom/facebook/systrace/a$b;
    .locals 0

    return-object p0
.end method

.method public b(Ljava/lang/String;Ljava/lang/Object;)Lcom/facebook/systrace/a$b;
    .locals 0

    return-object p0
.end method

.method public c()V
    .locals 0

    return-void
.end method

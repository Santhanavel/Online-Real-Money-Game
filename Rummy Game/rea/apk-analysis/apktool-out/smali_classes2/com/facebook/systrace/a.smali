.class public final Lcom/facebook/systrace/a;
.super Ljava/lang/Object;
.source "SystraceMessage.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/facebook/systrace/a$c;,
        Lcom/facebook/systrace/a$b;
    }
.end annotation


# static fields
.field private static final a:Lcom/facebook/systrace/a$b;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    new-instance v0, Lcom/facebook/systrace/a$c;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lcom/facebook/systrace/a$c;-><init>(Lcom/facebook/systrace/a$a;)V

    sput-object v0, Lcom/facebook/systrace/a;->a:Lcom/facebook/systrace/a$b;

    return-void
.end method

.method public static a(JLjava/lang/String;)Lcom/facebook/systrace/a$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/facebook/systrace/a;->a:Lcom/facebook/systrace/a$b;

    return-object p0
.end method

.method public static b(J)Lcom/facebook/systrace/a$b;
    .locals 0

    .line 1
    sget-object p0, Lcom/facebook/systrace/a;->a:Lcom/facebook/systrace/a$b;

    return-object p0
.end method

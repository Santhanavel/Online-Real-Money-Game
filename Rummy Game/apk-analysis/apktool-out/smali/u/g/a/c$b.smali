.class public Lu/g/a/c$b;
.super Ljava/lang/Object;
.source "SupportSQLiteOpenHelper.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lu/g/a/c;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "b"
.end annotation

.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lu/g/a/c$b$a;
    }
.end annotation


# instance fields
.field public final a:Landroid/content/Context;

.field public final b:Ljava/lang/String;

.field public final c:Lu/g/a/c$a;

.field public final d:Z


# direct methods
.method constructor <init>(Landroid/content/Context;Ljava/lang/String;Lu/g/a/c$a;Z)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Lu/g/a/c$b;->a:Landroid/content/Context;

    .line 3
    iput-object p2, p0, Lu/g/a/c$b;->b:Ljava/lang/String;

    .line 4
    iput-object p3, p0, Lu/g/a/c$b;->c:Lu/g/a/c$a;

    .line 5
    iput-boolean p4, p0, Lu/g/a/c$b;->d:Z

    return-void
.end method

.method public static a(Landroid/content/Context;)Lu/g/a/c$b$a;
    .locals 1

    .line 1
    new-instance v0, Lu/g/a/c$b$a;

    invoke-direct {v0, p0}, Lu/g/a/c$b$a;-><init>(Landroid/content/Context;)V

    return-object v0
.end method

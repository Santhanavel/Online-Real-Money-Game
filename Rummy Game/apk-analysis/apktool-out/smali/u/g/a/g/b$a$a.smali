.class Lu/g/a/g/b$a$a;
.super Ljava/lang/Object;
.source "FrameworkSQLiteOpenHelper.java"

# interfaces
.implements Landroid/database/DatabaseErrorHandler;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lu/g/a/g/b$a;-><init>(Landroid/content/Context;Ljava/lang/String;[Lu/g/a/g/a;Lu/g/a/c$a;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic a:Lu/g/a/c$a;

.field final synthetic b:[Lu/g/a/g/a;


# direct methods
.method constructor <init>(Lu/g/a/c$a;[Lu/g/a/g/a;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lu/g/a/g/b$a$a;->a:Lu/g/a/c$a;

    iput-object p2, p0, Lu/g/a/g/b$a$a;->b:[Lu/g/a/g/a;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCorruption(Landroid/database/sqlite/SQLiteDatabase;)V
    .locals 2

    .line 1
    iget-object v0, p0, Lu/g/a/g/b$a$a;->a:Lu/g/a/c$a;

    iget-object v1, p0, Lu/g/a/g/b$a$a;->b:[Lu/g/a/g/a;

    invoke-static {v1, p1}, Lu/g/a/g/b$a;->c([Lu/g/a/g/a;Landroid/database/sqlite/SQLiteDatabase;)Lu/g/a/g/a;

    move-result-object p1

    invoke-virtual {v0, p1}, Lu/g/a/c$a;->c(Lu/g/a/b;)V

    return-void
.end method

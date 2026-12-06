.class public final synthetic Llive/hms/video/utils/b;
.super Ljava/lang/Object;
.source "lambda"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic a:Lkotlin/u/c/l;


# direct methods
.method public synthetic constructor <init>(Lkotlin/u/c/l;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Llive/hms/video/utils/b;->a:Lkotlin/u/c/l;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 1

    iget-object v0, p0, Llive/hms/video/utils/b;->a:Lkotlin/u/c/l;

    invoke-static {v0}, Llive/hms/video/utils/j;->b(Lkotlin/u/c/l;)V

    return-void
.end method

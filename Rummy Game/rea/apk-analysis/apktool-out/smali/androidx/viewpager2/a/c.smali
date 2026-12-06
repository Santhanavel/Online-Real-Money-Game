.class final Landroidx/viewpager2/a/c;
.super Ljava/lang/Object;
.source "FakeDrag.java"


# instance fields
.field private final a:Landroidx/viewpager2/a/f;

.field private final b:Landroidx/viewpager2/a/e;

.field private final c:Landroidx/recyclerview/widget/RecyclerView;


# direct methods
.method constructor <init>(Landroidx/viewpager2/a/f;Landroidx/viewpager2/a/e;Landroidx/recyclerview/widget/RecyclerView;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    iput-object p1, p0, Landroidx/viewpager2/a/c;->a:Landroidx/viewpager2/a/f;

    .line 3
    iput-object p2, p0, Landroidx/viewpager2/a/c;->b:Landroidx/viewpager2/a/e;

    .line 4
    iput-object p3, p0, Landroidx/viewpager2/a/c;->c:Landroidx/recyclerview/widget/RecyclerView;

    return-void
.end method


# virtual methods
.method a()Z
    .locals 1

    .line 1
    iget-object v0, p0, Landroidx/viewpager2/a/c;->b:Landroidx/viewpager2/a/e;

    invoke-virtual {v0}, Landroidx/viewpager2/a/e;->i()Z

    move-result v0

    return v0
.end method

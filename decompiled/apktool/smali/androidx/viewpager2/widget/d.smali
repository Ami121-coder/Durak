.class final Landroidx/viewpager2/widget/d;
.super Landroidx/viewpager2/widget/ViewPager2$i;
.source "SourceFile"


# instance fields
.field private final d:Landroidx/recyclerview/widget/LinearLayoutManager;

.field private e:Landroidx/viewpager2/widget/ViewPager2$k;


# direct methods
.method constructor <init>(Landroidx/recyclerview/widget/LinearLayoutManager;)V
    .locals 0

    invoke-direct {p0}, Landroidx/viewpager2/widget/ViewPager2$i;-><init>()V

    iput-object p1, p0, Landroidx/viewpager2/widget/d;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    return-void
.end method


# virtual methods
.method a()Landroidx/viewpager2/widget/ViewPager2$k;
    .locals 1

    iget-object v0, p0, Landroidx/viewpager2/widget/d;->e:Landroidx/viewpager2/widget/ViewPager2$k;

    return-object v0
.end method

.method b(Landroidx/viewpager2/widget/ViewPager2$k;)V
    .locals 0

    iput-object p1, p0, Landroidx/viewpager2/widget/d;->e:Landroidx/viewpager2/widget/ViewPager2$k;

    return-void
.end method

.method public onPageScrollStateChanged(I)V
    .locals 0

    return-void
.end method

.method public onPageScrolled(IFI)V
    .locals 5

    .prologue
    const/4 p3, 0x1

    const/4 v0, 0x0

    iget-object v1, p0, Landroidx/viewpager2/widget/d;->e:Landroidx/viewpager2/widget/ViewPager2$k;

    if-nez v1, :cond_0

    return-void

    :cond_0
    neg-float p2, p2

    move v1, v0

    :goto_0
    iget-object v2, p0, Landroidx/viewpager2/widget/d;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$o;->getChildCount()I

    move-result v2

    if-ge v1, v2, :cond_2

    iget-object v2, p0, Landroidx/viewpager2/widget/d;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2, v1}, Landroidx/recyclerview/widget/RecyclerView$o;->getChildAt(I)Landroid/view/View;

    move-result-object v2

    if-eqz v2, :cond_1

    iget-object v3, p0, Landroidx/viewpager2/widget/d;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v3, v2}, Landroidx/recyclerview/widget/RecyclerView$o;->getPosition(Landroid/view/View;)I

    move-result v3

    sub-int/2addr v3, p1

    int-to-float v3, v3

    add-float/2addr v3, p2

    iget-object v4, p0, Landroidx/viewpager2/widget/d;->e:Landroidx/viewpager2/widget/ViewPager2$k;

    invoke-interface {v4, v2, v3}, Landroidx/viewpager2/widget/ViewPager2$k;->transformPage(Landroid/view/View;F)V

    add-int/2addr v1, p3

    goto :goto_0

    :cond_1
    new-instance p1, Ljava/lang/IllegalStateException;

    sget-object p2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    iget-object v2, p0, Landroidx/viewpager2/widget/d;->d:Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-virtual {v2}, Landroidx/recyclerview/widget/RecyclerView$o;->getChildCount()I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    const/4 v3, 0x2

    new-array v3, v3, [Ljava/lang/Object;

    aput-object v1, v3, v0

    aput-object v2, v3, p3

    const-string p3, "LayoutManager returned a null child at pos %d/%d while transforming pages"

    invoke-static {p2, p3, v3}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    return-void
.end method

.method public onPageSelected(I)V
    .locals 0

    return-void
.end method

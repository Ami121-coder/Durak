.class Lk0/a$c;
.super Le0/x;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lk0/a;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x2
    name = "c"
.end annotation


# instance fields
.field final synthetic b:Lk0/a;


# direct methods
.method constructor <init>(Lk0/a;)V
    .locals 0

    iput-object p1, p0, Lk0/a$c;->b:Lk0/a;

    invoke-direct {p0}, Le0/x;-><init>()V

    return-void
.end method


# virtual methods
.method public b(I)Le0/w;
    .locals 1

    iget-object v0, p0, Lk0/a$c;->b:Lk0/a;

    invoke-virtual {v0, p1}, Lk0/a;->obtainAccessibilityNodeInfo(I)Le0/w;

    move-result-object p1

    invoke-static {p1}, Le0/w;->a0(Le0/w;)Le0/w;

    move-result-object p1

    return-object p1
.end method

.method public d(I)Le0/w;
    .locals 1

    .prologue
    const/4 v0, 0x2

    if-ne p1, v0, :cond_0

    iget-object p1, p0, Lk0/a$c;->b:Lk0/a;

    iget p1, p1, Lk0/a;->mAccessibilityFocusedVirtualViewId:I

    goto :goto_0

    :cond_0
    iget-object p1, p0, Lk0/a$c;->b:Lk0/a;

    iget p1, p1, Lk0/a;->mKeyboardFocusedVirtualViewId:I

    :goto_0
    const/high16 v0, -0x80000000

    if-ne p1, v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    invoke-virtual {p0, p1}, Lk0/a$c;->b(I)Le0/w;

    move-result-object p1

    return-object p1
.end method

.method public f(IILandroid/os/Bundle;)Z
    .locals 1

    iget-object v0, p0, Lk0/a$c;->b:Lk0/a;

    invoke-virtual {v0, p1, p2, p3}, Lk0/a;->performAction(IILandroid/os/Bundle;)Z

    move-result p1

    return p1
.end method

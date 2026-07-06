.class Le0/x$b;
.super Le0/x$a;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Le0/x;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x8
    name = "b"
.end annotation


# direct methods
.method constructor <init>(Le0/x;)V
    .locals 0

    invoke-direct {p0, p1}, Le0/x$a;-><init>(Le0/x;)V

    return-void
.end method


# virtual methods
.method public addExtraDataToAccessibilityNodeInfo(ILandroid/view/accessibility/AccessibilityNodeInfo;Ljava/lang/String;Landroid/os/Bundle;)V
    .locals 1

    iget-object v0, p0, Le0/x$a;->a:Le0/x;

    invoke-static {p2}, Le0/w;->K0(Landroid/view/accessibility/AccessibilityNodeInfo;)Le0/w;

    move-result-object p2

    invoke-virtual {v0, p1, p2, p3, p4}, Le0/x;->a(ILe0/w;Ljava/lang/String;Landroid/os/Bundle;)V

    return-void
.end method

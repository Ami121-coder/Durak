.class public final Le0/a;
.super Landroid/text/style/ClickableSpan;
.source "SourceFile"


# instance fields
.field private final b:I

.field private final c:Le0/w;

.field private final d:I


# direct methods
.method public constructor <init>(ILe0/w;I)V
    .locals 0

    invoke-direct {p0}, Landroid/text/style/ClickableSpan;-><init>()V

    iput p1, p0, Le0/a;->b:I

    iput-object p2, p0, Le0/a;->c:Le0/w;

    iput p3, p0, Le0/a;->d:I

    return-void
.end method


# virtual methods
.method public onClick(Landroid/view/View;)V
    .locals 2

    new-instance p1, Landroid/os/Bundle;

    invoke-direct {p1}, Landroid/os/Bundle;-><init>()V

    const-string v0, "ACCESSIBILITY_CLICKABLE_SPAN_ID"

    iget v1, p0, Le0/a;->b:I

    invoke-virtual {p1, v0, v1}, Landroid/os/BaseBundle;->putInt(Ljava/lang/String;I)V

    iget-object v0, p0, Le0/a;->c:Le0/w;

    iget v1, p0, Le0/a;->d:I

    invoke-virtual {v0, v1, p1}, Le0/w;->b0(ILandroid/os/Bundle;)Z

    return-void
.end method

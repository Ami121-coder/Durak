.class public final synthetic Landroidx/activity/k;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroidx/activity/ComponentActivity$f;

.field public final synthetic c:I

.field public final synthetic d:Lf/a$a;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/ComponentActivity$f;ILf/a$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/activity/k;->b:Landroidx/activity/ComponentActivity$f;

    iput p2, p0, Landroidx/activity/k;->c:I

    iput-object p3, p0, Landroidx/activity/k;->d:Lf/a$a;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    iget-object v0, p0, Landroidx/activity/k;->b:Landroidx/activity/ComponentActivity$f;

    iget v1, p0, Landroidx/activity/k;->c:I

    iget-object v2, p0, Landroidx/activity/k;->d:Lf/a$a;

    invoke-static {v0, v1, v2}, Landroidx/activity/ComponentActivity$f;->r(Landroidx/activity/ComponentActivity$f;ILf/a$a;)V

    return-void
.end method

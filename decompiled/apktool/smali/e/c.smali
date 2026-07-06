.class public final synthetic Le/c;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/j;


# instance fields
.field public final synthetic b:Landroidx/activity/result/ActivityResultRegistry;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Le/a;

.field public final synthetic e:Lf/a;


# direct methods
.method public synthetic constructor <init>(Landroidx/activity/result/ActivityResultRegistry;Ljava/lang/String;Le/a;Lf/a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Le/c;->b:Landroidx/activity/result/ActivityResultRegistry;

    iput-object p2, p0, Le/c;->c:Ljava/lang/String;

    iput-object p3, p0, Le/c;->d:Le/a;

    iput-object p4, p0, Le/c;->e:Lf/a;

    return-void
.end method


# virtual methods
.method public final onStateChanged(Landroidx/lifecycle/n;Landroidx/lifecycle/Lifecycle$Event;)V
    .locals 6

    iget-object v0, p0, Le/c;->b:Landroidx/activity/result/ActivityResultRegistry;

    iget-object v1, p0, Le/c;->c:Ljava/lang/String;

    iget-object v2, p0, Le/c;->d:Le/a;

    iget-object v3, p0, Le/c;->e:Lf/a;

    move-object v4, p1

    move-object v5, p2

    invoke-static/range {v0 .. v5}, Landroidx/activity/result/ActivityResultRegistry;->a(Landroidx/activity/result/ActivityResultRegistry;Ljava/lang/String;Le/a;Lf/a;Landroidx/lifecycle/n;Landroidx/lifecycle/Lifecycle$Event;)V

    return-void
.end method

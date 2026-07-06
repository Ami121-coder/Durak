.class public La4/l;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field private b:Ls3/j;

.field private c:Ljava/lang/String;

.field private d:Landroidx/work/WorkerParameters$a;


# direct methods
.method public constructor <init>(Ls3/j;Ljava/lang/String;Landroidx/work/WorkerParameters$a;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, La4/l;->b:Ls3/j;

    iput-object p2, p0, La4/l;->c:Ljava/lang/String;

    iput-object p3, p0, La4/l;->d:Landroidx/work/WorkerParameters$a;

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    iget-object v0, p0, La4/l;->b:Ls3/j;

    invoke-virtual {v0}, Ls3/j;->m()Ls3/d;

    move-result-object v0

    iget-object v1, p0, La4/l;->c:Ljava/lang/String;

    iget-object v2, p0, La4/l;->d:Landroidx/work/WorkerParameters$a;

    invoke-virtual {v0, v1, v2}, Ls3/d;->k(Ljava/lang/String;Landroidx/work/WorkerParameters$a;)Z

    return-void
.end method

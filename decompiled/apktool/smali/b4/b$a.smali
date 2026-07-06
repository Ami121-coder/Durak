.class Lb4/b$a;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/util/concurrent/Executor;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lb4/b;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic b:Lb4/b;


# direct methods
.method constructor <init>(Lb4/b;)V
    .locals 0

    iput-object p1, p0, Lb4/b$a;->b:Lb4/b;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public execute(Ljava/lang/Runnable;)V
    .locals 1

    iget-object v0, p0, Lb4/b$a;->b:Lb4/b;

    invoke-virtual {v0, p1}, Lb4/b;->d(Ljava/lang/Runnable;)V

    return-void
.end method

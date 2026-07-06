.class abstract Lr3/y$b;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr3/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "b"
.end annotation


# static fields
.field static final a:Lr3/a0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    invoke-static {}, Lr3/y;->a()Lr3/a0;

    move-result-object v0

    sput-object v0, Lr3/y$b;->a:Lr3/a0;

    return-void
.end method

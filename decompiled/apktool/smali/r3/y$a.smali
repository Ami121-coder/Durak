.class abstract Lr3/y$a;
.super Ljava/lang/Object;
.source "SourceFile"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lr3/y;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "a"
.end annotation


# static fields
.field static final a:Lr3/d0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    new-instance v0, Lr3/d0;

    invoke-static {}, Lr3/y;->d()Lr3/a0;

    move-result-object v1

    invoke-interface {v1}, Lr3/a0;->getWebkitToCompatConverter()Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;

    move-result-object v1

    invoke-direct {v0, v1}, Lr3/d0;-><init>(Lorg/chromium/support_lib_boundary/WebkitToCompatConverterBoundaryInterface;)V

    sput-object v0, Lr3/y$a;->a:Lr3/d0;

    return-void
.end method

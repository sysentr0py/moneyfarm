package com.moneyfarm.sections.pension.transferonly;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavHostController;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferOnlyActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$6$1$1 extends FunctionReferenceImpl implements Function1<TransferOnlyRoute, Unit> {
    final /* synthetic */ NavHostController $navController;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferOnlyActivity$onCreate$1$1$1$1$2$2$1$1$6$1$1(NavHostController navHostController) {
        super(1, Intrinsics.Kotlin.class, "onNavigate", "onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate(Landroidx/navigation/NavHostController;Lcom/moneyfarm/sections/pension/transferonly/TransferOnlyRoute;)V", 0);
        this.$navController = navHostController;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(TransferOnlyRoute transferOnlyRoute) {
        invoke2(transferOnlyRoute);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(TransferOnlyRoute p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        TransferOnlyActivity.onCreate$lambda$74$lambda$73$lambda$72$lambda$71$onNavigate(this.$navController, p0);
    }
}

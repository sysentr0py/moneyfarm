package com.moneyfarm.sections.portfolioapplication.lifeinsurance;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.navigation.NavOptionsBuilder;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: LifeInsurancePortfolioApplicationActivity.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class LifeInsurancePortfolioApplicationActivity$navigate$1$2 extends FunctionReferenceImpl implements Function1<NavOptionsBuilder, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public LifeInsurancePortfolioApplicationActivity$navigate$1$2(Object obj) {
        super(1, obj, LifeInsuranceNavUtils.class, "popEntireBackStack", "popEntireBackStack(Landroidx/navigation/NavOptionsBuilder;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(NavOptionsBuilder navOptionsBuilder) {
        invoke2(navOptionsBuilder);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(NavOptionsBuilder p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((LifeInsuranceNavUtils) this.receiver).popEntireBackStack(p0);
    }
}

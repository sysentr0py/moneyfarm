package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.ui.models.UiModelCta;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: PortfolioDetailFragment.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
final /* synthetic */ class PortfolioDetailFragment$PortfolioDetailAdapter$onBindViewHolder$3 extends FunctionReferenceImpl implements Function1<UiModelCta.Action, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioDetailFragment$PortfolioDetailAdapter$onBindViewHolder$3(Object obj) {
        super(1, obj, PortfolioDetailViewModel.class, "onAction", "onAction(Lcom/moneyfarm/ui/models/UiModelCta$Action;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(UiModelCta.Action action) {
        invoke2(action);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(UiModelCta.Action p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((PortfolioDetailViewModel) this.receiver).onAction(p0);
    }
}

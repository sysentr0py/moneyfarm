package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14 extends FunctionReferenceImpl implements Function2<String, PortfolioDisinvestmentRequestEntity, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InvestmentsViewModel$addPortfolios$handleAccounts$2$2$14(Object obj) {
        super(2, obj, InvestmentsViewModel.class, "onCancelDisinvestment", "onCancelDisinvestment(Ljava/lang/String;Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(String str, PortfolioDisinvestmentRequestEntity portfolioDisinvestmentRequestEntity) {
        invoke2(str, portfolioDisinvestmentRequestEntity);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(String p0, PortfolioDisinvestmentRequestEntity p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((InvestmentsViewModel) this.receiver).onCancelDisinvestment(p0, p1);
    }
}

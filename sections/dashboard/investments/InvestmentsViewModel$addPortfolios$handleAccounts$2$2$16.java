package com.moneyfarm.sections.dashboard.investments;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.payment.PaymentEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16 extends FunctionReferenceImpl implements Function2<PortfolioDefinition, PaymentEntity.Status, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public InvestmentsViewModel$addPortfolios$handleAccounts$2$2$16(Object obj) {
        super(2, obj, InvestmentsViewModel.class, "onDismissPerformanceAlert", "onDismissPerformanceAlert(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Lcom/moneyfarm/domain/entities/payment/PaymentEntity$Status;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(PortfolioDefinition portfolioDefinition, PaymentEntity.Status status) {
        invoke2(portfolioDefinition, status);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PortfolioDefinition p0, PaymentEntity.Status status) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        ((InvestmentsViewModel) this.receiver).onDismissPerformanceAlert(p0, status);
    }
}

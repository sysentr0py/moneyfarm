package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final /* synthetic */ class PortfolioDetailViewModel$reloadChart$1 extends FunctionReferenceImpl implements Function3<PortfolioDefinition, AccountEntity, List<? extends PortfolioDisinvestmentRequestEntity>, Unit> {
    /* JADX INFO: Access modifiers changed from: package-private */
    public PortfolioDetailViewModel$reloadChart$1(Object obj) {
        super(3, obj, PortfolioDetailViewModel.class, "reloadChart", "reloadChart(Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition;Lcom/moneyfarm/domain/entities/account/AccountEntity;Ljava/util/List;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(PortfolioDefinition portfolioDefinition, AccountEntity accountEntity, List<? extends PortfolioDisinvestmentRequestEntity> list) {
        invoke2(portfolioDefinition, accountEntity, list);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(PortfolioDefinition p0, AccountEntity p1, List<? extends PortfolioDisinvestmentRequestEntity> p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        Intrinsics.checkNotNullParameter(p2, "p2");
        ((PortfolioDetailViewModel) this.receiver).reloadChart(p0, p1, p2);
    }
}

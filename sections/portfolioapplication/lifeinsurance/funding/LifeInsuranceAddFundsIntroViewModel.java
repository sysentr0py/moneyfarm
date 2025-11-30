package com.moneyfarm.sections.portfolioapplication.lifeinsurance.funding;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.AbsLifeInsuranceStepViewModel;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: LifeInsuranceAddFundsIntroViewModel.kt */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/funding/LifeInsuranceAddFundsIntroViewModel;", "Lcom/moneyfarm/sections/portfolioapplication/lifeinsurance/AbsLifeInsuranceStepViewModel;", "applicationId", "", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Ljava/lang/String;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "goToAddFunds", "", "lifeInsuranceEntity", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceEntity;", "portfolioApplicationEntity", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class LifeInsuranceAddFundsIntroViewModel extends AbsLifeInsuranceStepViewModel {
    public static final int $stable = 8;
    private final String applicationId;
    private final UserDataSource userDataSource;

    public LifeInsuranceAddFundsIntroViewModel(String applicationId, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.applicationId = applicationId;
        this.userDataSource = userDataSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object goToAddFunds$goToAddFunds(LifeInsuranceAddFundsIntroViewModel lifeInsuranceAddFundsIntroViewModel, LifeInsuranceEntity lifeInsuranceEntity, BigDecimal bigDecimal, Continuation<? super Unit> continuation) {
        Object send = lifeInsuranceAddFundsIntroViewModel.getCommonSideEffectChannel().send(new AbsLifeInsuranceStepViewModel.SideEffect.GoToRoute(new LifeInsurancePortfolioApplicationRoute.Funding.AddFunds(lifeInsuranceEntity.getId(), bigDecimal)), continuation);
        return send == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? send : Unit.INSTANCE;
    }

    public final void goToAddFunds(LifeInsuranceEntity lifeInsuranceEntity, PortfolioApplicationEntity portfolioApplicationEntity) {
        Intrinsics.checkNotNullParameter(lifeInsuranceEntity, "lifeInsuranceEntity");
        Intrinsics.checkNotNullParameter(portfolioApplicationEntity, "portfolioApplicationEntity");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new LifeInsuranceAddFundsIntroViewModel$goToAddFunds$1(portfolioApplicationEntity, this, lifeInsuranceEntity, null), 3, null);
    }
}

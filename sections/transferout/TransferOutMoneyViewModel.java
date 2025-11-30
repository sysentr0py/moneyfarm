package com.moneyfarm.sections.transferout;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelKt;
import com.hadilq.liveevent.LiveEvent;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.portfolio.PortfolioDisinvestmentRequestEntity;
import com.moneyfarm.domain.repository.PortfolioRepository;
import com.moneyfarm.navigation.AbsNavigationFlowViewModel;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.portfolioapplication.lifeinsurance.LifeInsurancePortfolioApplicationRoute;
import com.moneyfarm.sections.transferout.model.TransferOutResultUIModel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* compiled from: TransferOutMoneyViewModel.kt */
@Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00020\b¢\u0006\u0004\b\t\u0010\nJ\u000e\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020#J\u0006\u00100\u001a\u00020.J\u000e\u00101\u001a\u00020.2\u0006\u00102\u001a\u00020#J\u000e\u00103\u001a\u0002042\u0006\u00105\u001a\u00020#J\u0006\u00106\u001a\u000204J\u0006\u00107\u001a\u00020.R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0010X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00170\u001a8F¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001cR\u001c\u0010\"\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020#0\u001a¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001cR\u001c\u0010'\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010(\u001a\b\u0012\u0004\u0012\u00020#0\u001a¢\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001cR\u001c\u0010*\u001a\u0010\u0012\f\u0012\n $*\u0004\u0018\u00010#0#0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020#0\u001a¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001c¨\u00068"}, d2 = {"Lcom/moneyfarm/sections/transferout/TransferOutMoneyViewModel;", "Lcom/moneyfarm/navigation/AbsNavigationFlowViewModel;", "Lcom/moneyfarm/sections/transferout/TransferOutRoute;", "portfolioRepository", "Lcom/moneyfarm/domain/repository/PortfolioRepository;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "<init>", "(Lcom/moneyfarm/domain/repository/PortfolioRepository;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/navigation/routing/NavigationFlow;)V", "getPortfolioRepository", "()Lcom/moneyfarm/domain/repository/PortfolioRepository;", "getUserDataSource", "()Lcom/moneyfarm/domain/datasource/UserDataSource;", "portfolioId", "", "getPortfolioId", "()Ljava/lang/String;", "setPortfolioId", "(Ljava/lang/String;)V", "mDisinvestmentResultLiveData", "Lcom/hadilq/liveevent/LiveEvent;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDisinvestmentRequestEntity;", "disinvestmentResultLiveData", "Landroidx/lifecycle/LiveData;", "getDisinvestmentResultLiveData", "()Landroidx/lifecycle/LiveData;", "mResultLiveData", "Landroidx/lifecycle/MutableLiveData;", "Lcom/moneyfarm/sections/transferout/model/TransferOutResultUIModel;", "resultLiveData", "getResultLiveData", "mAvailableAmountLiveData", "", "kotlin.jvm.PlatformType", "availableAmountLiveData", "getAvailableAmountLiveData", "mUnsettledCashLiveData", "unsettledCashLiveData", "getUnsettledCashLiveData", "mCashLiveData", "cashLiveData", "getCashLiveData", "createDisinvestment", "", LifeInsurancePortfolioApplicationRoute.BANK_TRANSFER_AMOUNT, "availableCash", "setCash", "value", "canBeCashSelected", "", "cashSelected", "hasCashAvailable", "transferCash", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes11.dex */
public final class TransferOutMoneyViewModel extends AbsNavigationFlowViewModel<TransferOutRoute> {
    public static final int $stable = 8;
    private final LiveData<Double> availableAmountLiveData;
    private final LiveData<Double> cashLiveData;
    private final MutableLiveData<Double> mAvailableAmountLiveData;
    private final MutableLiveData<Double> mCashLiveData;
    private final LiveEvent<LiveDataResult<PortfolioDisinvestmentRequestEntity>> mDisinvestmentResultLiveData;
    private final MutableLiveData<TransferOutResultUIModel> mResultLiveData;
    private final MutableLiveData<Double> mUnsettledCashLiveData;
    private String portfolioId;
    private final PortfolioRepository portfolioRepository;
    private final LiveData<TransferOutResultUIModel> resultLiveData;
    private final LiveData<Double> unsettledCashLiveData;
    private final UserDataSource userDataSource;

    public final PortfolioRepository getPortfolioRepository() {
        return this.portfolioRepository;
    }

    public final UserDataSource getUserDataSource() {
        return this.userDataSource;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferOutMoneyViewModel(PortfolioRepository portfolioRepository, UserDataSource userDataSource, NavigationFlow<TransferOutRoute> navigationFlow) {
        super(navigationFlow);
        Intrinsics.checkNotNullParameter(portfolioRepository, "portfolioRepository");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        this.portfolioRepository = portfolioRepository;
        this.userDataSource = userDataSource;
        this.portfolioId = "";
        this.mDisinvestmentResultLiveData = new LiveEvent<>();
        MutableLiveData<TransferOutResultUIModel> mutableLiveData = new MutableLiveData<>(null);
        this.mResultLiveData = mutableLiveData;
        this.resultLiveData = mutableLiveData;
        Double valueOf = Double.valueOf(0.0d);
        MutableLiveData<Double> mutableLiveData2 = new MutableLiveData<>(valueOf);
        this.mAvailableAmountLiveData = mutableLiveData2;
        this.availableAmountLiveData = mutableLiveData2;
        MutableLiveData<Double> mutableLiveData3 = new MutableLiveData<>(valueOf);
        this.mUnsettledCashLiveData = mutableLiveData3;
        this.unsettledCashLiveData = mutableLiveData3;
        MutableLiveData<Double> mutableLiveData4 = new MutableLiveData<>(valueOf);
        this.mCashLiveData = mutableLiveData4;
        this.cashLiveData = mutableLiveData4;
    }

    public final String getPortfolioId() {
        return this.portfolioId;
    }

    public final void setPortfolioId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.portfolioId = str;
    }

    public final LiveData<LiveDataResult<PortfolioDisinvestmentRequestEntity>> getDisinvestmentResultLiveData() {
        return this.mDisinvestmentResultLiveData;
    }

    public final LiveData<TransferOutResultUIModel> getResultLiveData() {
        return this.resultLiveData;
    }

    public final LiveData<Double> getAvailableAmountLiveData() {
        return this.availableAmountLiveData;
    }

    public final LiveData<Double> getUnsettledCashLiveData() {
        return this.unsettledCashLiveData;
    }

    public final LiveData<Double> getCashLiveData() {
        return this.cashLiveData;
    }

    public final void createDisinvestment(double amount) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferOutMoneyViewModel$createDisinvestment$1(this, amount, null), 3, null);
    }

    public final void availableCash() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new TransferOutMoneyViewModel$availableCash$1(this, null), 3, null);
    }

    public final void setCash(double value) {
        this.mCashLiveData.postValue(Double.valueOf(value));
    }

    public final boolean canBeCashSelected(double cashSelected) {
        Double value = this.mAvailableAmountLiveData.getValue();
        return cashSelected <= (value != null ? value.doubleValue() : 0.0d);
    }

    public final boolean hasCashAvailable() {
        Double value = this.mAvailableAmountLiveData.getValue();
        return (value != null ? value.doubleValue() : 0.0d) > 0.0d;
    }

    public final void transferCash() {
        Double value = this.mCashLiveData.getValue();
        if (value != null) {
            createDisinvestment(value.doubleValue());
        }
    }
}

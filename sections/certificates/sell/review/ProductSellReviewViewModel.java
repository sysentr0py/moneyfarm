package com.moneyfarm.sections.certificates.sell.review;

import android.os.Bundle;
import android.os.Parcelable;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.certificates.sell.review.models.ProductSellOrderCreationState;
import com.moneyfarm.sections.certificates.sell.review.models.ProductSellReviewState;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductSellReviewViewModel.kt */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\u001c\u001a\u00020\u000f2\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\u0002J\u0006\u0010\u001d\u001a\u00020\u001eR\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00118F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u0017¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082.¢\u0006\u0002\n\u0000¨\u0006\u001f"}, d2 = {"Lcom/moneyfarm/sections/certificates/sell/review/ProductSellReviewViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "getComplexProductMetaDataUseCase", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;)V", "_stateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/certificates/sell/review/models/ProductSellReviewState;", "stateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "_orderCreationStateFlow", "Lcom/moneyfarm/sections/certificates/sell/review/models/ProductSellOrderCreationState;", "orderCreationStateFlow", "Lkotlinx/coroutines/flow/Flow;", "getOrderCreationStateFlow", "()Lkotlinx/coroutines/flow/Flow;", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "buildInitialState", "onClickConfirm", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSellReviewViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ProductSellOrderCreationState> _orderCreationStateFlow;
    private final MutableStateFlow<ProductSellReviewState> _stateFlow;
    private final GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase;
    private DetailedInstrumentEntity instrumentDetail;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final Flow<ProductSellOrderCreationState> orderCreationStateFlow;
    private final TradingRepository tradingRepository;

    public ProductSellReviewViewModel(Bundle bundle, NavigationFlow<GsRoute> navigationFlow, TradingRepository tradingRepository, GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase) {
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(getComplexProductMetaDataUseCase, "getComplexProductMetaDataUseCase");
        this.navigationFlow = navigationFlow;
        this.tradingRepository = tradingRepository;
        this.getComplexProductMetaDataUseCase = getComplexProductMetaDataUseCase;
        this._stateFlow = StateFlowKt.MutableStateFlow(buildInitialState(bundle));
        MutableStateFlow<ProductSellOrderCreationState> MutableStateFlow = StateFlowKt.MutableStateFlow(ProductSellOrderCreationState.None.INSTANCE);
        this._orderCreationStateFlow = MutableStateFlow;
        this.orderCreationStateFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final StateFlow<ProductSellReviewState> getStateFlow() {
        return FlowKt.asStateFlow(this._stateFlow);
    }

    public final Flow<ProductSellOrderCreationState> getOrderCreationStateFlow() {
        return this.orderCreationStateFlow;
    }

    private final ProductSellReviewState buildInitialState(Bundle arguments) {
        DetailedInstrumentEntity detailedInstrumentEntity;
        BigDecimal bigDecimal;
        if (arguments == null || (detailedInstrumentEntity = (DetailedInstrumentEntity) ((Parcelable) BundleCompat.getParcelable(arguments, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class))) == null) {
            throw new IllegalStateException("Get instrument detail");
        }
        this.instrumentDetail = detailedInstrumentEntity;
        GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase = this.getComplexProductMetaDataUseCase;
        if (detailedInstrumentEntity == null) {
            Intrinsics.throwUninitializedPropertyAccessException("instrumentDetail");
            detailedInstrumentEntity = null;
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon invoke = getComplexProductMetaDataUseCase.invoke(detailedInstrumentEntity);
        if (!(invoke instanceof GetComplexProductMetaDataUseCase.BondMetaData)) {
            if (invoke instanceof GetComplexProductMetaDataUseCase.CertificateMetaData) {
                throw new IllegalStateException("Certificate are not supported");
            }
            throw new NoWhenBranchMatchedException();
        }
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = (GetComplexProductMetaDataUseCase.BondMetaData) invoke;
        int i = arguments.getInt("quantity");
        String string = arguments.getString("portfolioId");
        if (string == null) {
            throw new IllegalStateException("portfolioId invalid");
        }
        String name = bondMetaData.getName();
        GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit = bondMetaData.getTradablePricePerUnit();
        String formatted = tradablePricePerUnit != null ? tradablePricePerUnit.getFormatted() : null;
        String formatted2 = bondMetaData.getMaturityDate().getFormatted();
        MfStringUtils mfStringUtils = MfStringUtils.INSTANCE;
        BigDecimal bigDecimal2 = new BigDecimal(i);
        GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit2 = bondMetaData.getTradablePricePerUnit();
        if (tradablePricePerUnit2 == null || (bigDecimal = tradablePricePerUnit2.getRaw()) == null) {
            bigDecimal = BigDecimal.ZERO;
        }
        Intrinsics.checkNotNull(bigDecimal);
        BigDecimal multiply = bigDecimal2.multiply(bigDecimal);
        Intrinsics.checkNotNullExpressionValue(multiply, "multiply(...)");
        return new ProductSellReviewState(string, bondMetaData.getId(), i, formatted2, MfStringUtils.formatAmount$default(mfStringUtils, multiply, false, null, 6, null), formatted, name, AssetTypeEntity.BOND, bondMetaData.getLogoUrl());
    }

    public final void onClickConfirm() {
        MutableStateFlow<ProductSellOrderCreationState> mutableStateFlow = this._orderCreationStateFlow;
        do {
        } while (!mutableStateFlow.compareAndSet(mutableStateFlow.getValue(), ProductSellOrderCreationState.Loading.INSTANCE));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductSellReviewViewModel$onClickConfirm$2(this, null), 3, null);
    }
}

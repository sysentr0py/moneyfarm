package com.moneyfarm.sections.certificates.common;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.TradingOrderEntity;
import com.moneyfarm.domain.entities.trading.TradingStatus;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.common.models.ProductReviewExecutionState;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.portfolio.PortfolioDetailActivity;
import defpackage.isNotAttached;
import java.io.Serializable;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductOrderExecutionViewModel.kt */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+B/\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0018\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0002J\u0006\u0010\u001e\u001a\u00020\u0019J\u0014\u0010\u001f\u001a\u00020\u0013*\u00020\u00132\u0006\u0010 \u001a\u00020!H\u0002J\u001c\u0010\"\u001a\u00020\u00192\u0012\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00130$H\u0002J$\u0010%\u001a\u00020\u00132\b\u0010&\u001a\u0004\u0018\u00010'2\b\u0010(\u001a\u0004\u0018\u00010\u001b2\u0006\u0010)\u001a\u00020*H\u0002R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\r\u001a\u00020\u000e8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0015¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/ProductOrderExecutionViewModel;", "Lcom/moneyfarm/MfViewModel;", "arguments", "Landroid/os/Bundle;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "getComplexProductMetaDataUseCase", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/repository/TradingRepository;Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;)V", "sectionTitle", "", "getSectionTitle", "()Ljava/lang/CharSequence;", "mProductExecutionStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/certificates/common/models/ProductReviewExecutionState;", "productExecutionStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getProductExecutionStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "openPortfolioDetail", "", "portfolioId", "", "context", "Landroid/content/Context;", "startPolling", "changeStateByOrderStatus", "tradingOrderStatus", "Lcom/moneyfarm/domain/entities/trading/TradingOrderEntity;", "updateState", "block", "Lkotlin/Function1;", "buildInitialState", "certificate", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "orderId", "side", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductOrderExecution$Side;", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductOrderExecutionViewModel extends MfViewModel {

    @Deprecated
    public static final long POLING_DELAY = 1000;

    @Deprecated
    public static final long POLING_TIMEOUT = 10000;
    private final GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase;
    private final MutableStateFlow<ProductReviewExecutionState> mProductExecutionStateFlow;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final StateFlow<ProductReviewExecutionState> productExecutionStateFlow;
    private final TradingRepository tradingRepository;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProductOrderExecutionViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;
        public static final /* synthetic */ int[] $EnumSwitchMapping$2;

        static {
            int[] iArr = new int[ProductReviewExecutionState.Side.values().length];
            try {
                iArr[ProductReviewExecutionState.Side.BUY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductReviewExecutionState.Side.SELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[TradingStatus.values().length];
            try {
                iArr2[TradingStatus.Filled.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[TradingStatus.Accepted.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[TradingStatus.Rejected.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[TradingStatus.Expired.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilledExpired.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr2[TradingStatus.Cancelled.ordinal()] = 6;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilledCancelled.ordinal()] = 7;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr2[TradingStatus.MissingResource.ordinal()] = 8;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr2[TradingStatus.Unknown.ordinal()] = 9;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr2[TradingStatus.PartiallyFilled.ordinal()] = 10;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr2[TradingStatus.Pending.ordinal()] = 11;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$1 = iArr2;
            int[] iArr3 = new int[GsRoute.ProductOrderExecution.Side.values().length];
            try {
                iArr3[GsRoute.ProductOrderExecution.Side.BUY.ordinal()] = 1;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr3[GsRoute.ProductOrderExecution.Side.SELL.ordinal()] = 2;
            } catch (NoSuchFieldError unused15) {
            }
            $EnumSwitchMapping$2 = iArr3;
        }
    }

    public ProductOrderExecutionViewModel(Bundle bundle, NavigationFlow<GsRoute> navigationFlow, TradingRepository tradingRepository, GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase) {
        Object obj;
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        Intrinsics.checkNotNullParameter(getComplexProductMetaDataUseCase, "getComplexProductMetaDataUseCase");
        this.navigationFlow = navigationFlow;
        this.tradingRepository = tradingRepository;
        this.getComplexProductMetaDataUseCase = getComplexProductMetaDataUseCase;
        DetailedInstrumentEntity detailedInstrumentEntity = bundle != null ? (DetailedInstrumentEntity) ((Parcelable) BundleCompat.getParcelable(bundle, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class)) : null;
        String string = bundle != null ? bundle.getString(GsRoute.TRADING_ORDER_ID_KEY) : null;
        if (bundle != null) {
            if (Build.VERSION.SDK_INT >= 33) {
                obj = bundle.getSerializable(GsRoute.TRADING_SIDE_KEY, GsRoute.ProductOrderExecution.Side.class);
            } else {
                Object serializable = bundle.getSerializable(GsRoute.TRADING_SIDE_KEY);
                obj = (Serializable) ((GsRoute.ProductOrderExecution.Side) (serializable instanceof GsRoute.ProductOrderExecution.Side ? serializable : null));
            }
            GsRoute.ProductOrderExecution.Side side = (GsRoute.ProductOrderExecution.Side) obj;
            if (side != null) {
                MutableStateFlow<ProductReviewExecutionState> MutableStateFlow = StateFlowKt.MutableStateFlow(buildInitialState(detailedInstrumentEntity, string, side));
                this.mProductExecutionStateFlow = MutableStateFlow;
                this.productExecutionStateFlow = FlowKt.asStateFlow(MutableStateFlow);
                return;
            }
        }
        throw new IllegalStateException("Invalid side");
    }

    /* compiled from: ProductOrderExecutionViewModel.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, d2 = {"Lcom/moneyfarm/sections/certificates/common/ProductOrderExecutionViewModel$Companion;", "", "<init>", "()V", "POLING_TIMEOUT", "", "POLING_DELAY", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    private static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public final CharSequence getSectionTitle() {
        String m13175getCertificateBuyPageReviewHeaderTitleJxLJQgU;
        int i = WhenMappings.$EnumSwitchMapping$0[this.mProductExecutionStateFlow.getValue().getSide().ordinal()];
        if (i == 1) {
            m13175getCertificateBuyPageReviewHeaderTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13175getCertificateBuyPageReviewHeaderTitleJxLJQgU();
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            m13175getCertificateBuyPageReviewHeaderTitleJxLJQgU = MfSSmithersKey.INSTANCE.m13229getCertificateSellPageTitleJxLJQgU();
        }
        return isNotAttached.m4toTextrcJrKQc(m13175getCertificateBuyPageReviewHeaderTitleJxLJQgU, new MfSParam[0]);
    }

    public final StateFlow<ProductReviewExecutionState> getProductExecutionStateFlow() {
        return this.productExecutionStateFlow;
    }

    private final void openPortfolioDetail(String portfolioId, Context context) {
        getMActivityEventLiveEvent().postValue(MfViewModel.ActivityEvent.FinishActivity.INSTANCE);
        PortfolioDetailActivity.INSTANCE.launch(context, new AppRoute.RouteToPortfolioDetail(portfolioId, "", null, 4, null));
    }

    public final void startPolling() {
        ProductOrderExecutionViewModel productOrderExecutionViewModel = this;
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(productOrderExecutionViewModel), null, null, new ProductOrderExecutionViewModel$startPolling$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(productOrderExecutionViewModel), null, null, new ProductOrderExecutionViewModel$startPolling$2(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductReviewExecutionState changeStateByOrderStatus(final ProductReviewExecutionState productReviewExecutionState, final TradingOrderEntity tradingOrderEntity) {
        BigDecimal bigDecimal;
        switch (WhenMappings.$EnumSwitchMapping$1[tradingOrderEntity.getOrderStatus().getStatus().ordinal()]) {
            case 1:
            case 2:
                int value = (int) tradingOrderEntity.getAmount().getValue();
                Double limitPrice = tradingOrderEntity.getLimitPrice();
                if (limitPrice == null || (bigDecimal = BigDecimal.valueOf(limitPrice.doubleValue())) == null) {
                    bigDecimal = BigDecimal.ZERO;
                }
                Intrinsics.checkNotNull(bigDecimal);
                return productReviewExecutionState.copyOrderInSuccess(value, bigDecimal, new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$$ExternalSyntheticLambda0
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductOrderExecutionViewModel.changeStateByOrderStatus$lambda$1(ProductOrderExecutionViewModel.this, tradingOrderEntity, view);
                    }
                });
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
            case 8:
            case 9:
                return productReviewExecutionState.copyOrderInFailure(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$$ExternalSyntheticLambda1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductOrderExecutionViewModel.changeStateByOrderStatus$lambda$2(ProductOrderExecutionViewModel.this, productReviewExecutionState, tradingOrderEntity, view);
                    }
                });
            case 10:
            case 11:
                return productReviewExecutionState.copyOrderInPending(new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.common.ProductOrderExecutionViewModel$$ExternalSyntheticLambda2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ProductOrderExecutionViewModel.changeStateByOrderStatus$lambda$3(ProductOrderExecutionViewModel.this, tradingOrderEntity, view);
                    }
                });
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void changeStateByOrderStatus$lambda$1(ProductOrderExecutionViewModel productOrderExecutionViewModel, TradingOrderEntity tradingOrderEntity, View view) {
        String portfolioId = tradingOrderEntity.getPortfolioId();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        productOrderExecutionViewModel.openPortfolioDetail(portfolioId, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void changeStateByOrderStatus$lambda$2(ProductOrderExecutionViewModel productOrderExecutionViewModel, ProductReviewExecutionState productReviewExecutionState, TradingOrderEntity tradingOrderEntity, View view) {
        productOrderExecutionViewModel.navigationFlow.goBackToRoute(new GsRoute.ProductReview(productReviewExecutionState.getProduct(), tradingOrderEntity.getPortfolioId(), (int) tradingOrderEntity.getAmount().getValue(), null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void changeStateByOrderStatus$lambda$3(ProductOrderExecutionViewModel productOrderExecutionViewModel, TradingOrderEntity tradingOrderEntity, View view) {
        String portfolioId = tradingOrderEntity.getPortfolioId();
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        productOrderExecutionViewModel.openPortfolioDetail(portfolioId, context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateState(Function1<? super ProductReviewExecutionState, ProductReviewExecutionState> block) {
        ProductReviewExecutionState value;
        MutableStateFlow<ProductReviewExecutionState> mutableStateFlow = this.mProductExecutionStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, block.invoke(value)));
    }

    private final ProductReviewExecutionState buildInitialState(DetailedInstrumentEntity certificate, String orderId, GsRoute.ProductOrderExecution.Side side) {
        Double d;
        ProductReviewExecutionState.Side side2;
        if (certificate == null || orderId == null) {
            throw new IllegalStateException("Input parameter must not be null");
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon invoke = this.getComplexProductMetaDataUseCase.invoke(certificate);
        AssetTypeEntity assetType = certificate.getAssetType();
        if (invoke instanceof GetComplexProductMetaDataUseCase.BondMetaData) {
            d = ((GetComplexProductMetaDataUseCase.BondMetaData) invoke).getNominalAmount().getRaw();
        } else {
            if (!(invoke instanceof GetComplexProductMetaDataUseCase.CertificateMetaData)) {
                throw new NoWhenBranchMatchedException();
            }
            d = null;
        }
        Double d2 = d;
        String name = invoke.getName();
        BigDecimal ZERO = BigDecimal.ZERO;
        Intrinsics.checkNotNullExpressionValue(ZERO, "ZERO");
        int i = WhenMappings.$EnumSwitchMapping$2[side.ordinal()];
        if (i == 1) {
            side2 = ProductReviewExecutionState.Side.BUY;
        } else {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
            side2 = ProductReviewExecutionState.Side.SELL;
        }
        return new ProductReviewExecutionState(side2, orderId, certificate, assetType, d2, null, -1, ZERO, name, 32, null);
    }
}

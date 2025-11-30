package com.moneyfarm.sections.certificates.buy.review;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.entities.portfolioInstrument.AssetTypeEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.trading.AdvisoryFeesEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.buy.review.models.ProductReviewSideEffect;
import com.moneyfarm.sections.certificates.buy.review.models.ProductReviewState;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductReviewViewModel.kt */
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020$J\u000e\u0010%\u001a\u00020!2\u0006\u0010#\u001a\u00020$J\u0010\u0010&\u001a\u00020\u00162\u0006\u0010'\u001a\u00020(H\u0002J\f\u0010)\u001a\u00020**\u00020+H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0018¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u000e\u0010\u001b\u001a\u00020\u001cX\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u001d\u001a\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006,"}, d2 = {"Lcom/moneyfarm/sections/certificates/buy/review/ProductReviewViewModel;", "Lcom/moneyfarm/MfViewModel;", "savedStateHandle", "Landroidx/lifecycle/SavedStateHandle;", "getComplexProductMetaDataUseCase", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "tradingRepository", "Lcom/moneyfarm/domain/repository/TradingRepository;", "<init>", "(Landroidx/lifecycle/SavedStateHandle;Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/repository/TradingRepository;)V", "sideEffectChannel", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewSideEffect;", "sideEffectFlow", "Lkotlinx/coroutines/flow/Flow;", "getSideEffectFlow", "()Lkotlinx/coroutines/flow/Flow;", "_productReviewStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState;", "productReviewStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getProductReviewStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "state", "getState", "()Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState;", "onClickConfirm", "", "onChangeTimeHorizonCheckbox", "checked", "", "onChangeRiskNoticeCheckbox", "buildInitialState", "args", "Lcom/moneyfarm/sections/certificates/buy/review/ProductReviewFragmentArgs;", "toContentLabels", "Lcom/moneyfarm/sections/certificates/buy/review/models/ProductReviewState$OutComeContent;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductReviewViewModel extends MfViewModel {
    public static final int $stable = 8;
    private final MutableStateFlow<ProductReviewState> _productReviewStateFlow;
    private final GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase;
    private DetailedInstrumentEntity instrumentDetail;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final StateFlow<ProductReviewState> productReviewStateFlow;
    private final Channel<ProductReviewSideEffect> sideEffectChannel;
    private final Flow<ProductReviewSideEffect> sideEffectFlow;
    private final TradingRepository tradingRepository;

    /* compiled from: ProductReviewViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DetailedInstrumentEntity.Complexity.values().length];
            try {
                iArr[DetailedInstrumentEntity.Complexity.COMPLEX.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailedInstrumentEntity.Complexity.SIMPLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public ProductReviewViewModel(SavedStateHandle savedStateHandle, GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase, NavigationFlow<GsRoute> navigationFlow, TradingRepository tradingRepository) {
        Intrinsics.checkNotNullParameter(savedStateHandle, "savedStateHandle");
        Intrinsics.checkNotNullParameter(getComplexProductMetaDataUseCase, "getComplexProductMetaDataUseCase");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(tradingRepository, "tradingRepository");
        this.getComplexProductMetaDataUseCase = getComplexProductMetaDataUseCase;
        this.navigationFlow = navigationFlow;
        this.tradingRepository = tradingRepository;
        Channel<ProductReviewSideEffect> Channel$default = ChannelKt.Channel$default(-2, null, null, 6, null);
        this.sideEffectChannel = Channel$default;
        this.sideEffectFlow = FlowKt.receiveAsFlow(Channel$default);
        ProductReviewFragmentArgs fromSavedStateHandle = ProductReviewFragmentArgs.fromSavedStateHandle(savedStateHandle);
        Intrinsics.checkNotNullExpressionValue(fromSavedStateHandle, "fromSavedStateHandle(...)");
        MutableStateFlow<ProductReviewState> MutableStateFlow = StateFlowKt.MutableStateFlow(buildInitialState(fromSavedStateHandle));
        this._productReviewStateFlow = MutableStateFlow;
        this.productReviewStateFlow = FlowKt.asStateFlow(MutableStateFlow);
    }

    public final Flow<ProductReviewSideEffect> getSideEffectFlow() {
        return this.sideEffectFlow;
    }

    public final StateFlow<ProductReviewState> getProductReviewStateFlow() {
        return this.productReviewStateFlow;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductReviewState getState() {
        return this.productReviewStateFlow.getValue();
    }

    public final void onClickConfirm() {
        ProductReviewState value;
        MutableStateFlow<ProductReviewState> mutableStateFlow = this._productReviewStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ProductReviewState.copy$default(value, null, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, false, true, 131071, null)));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductReviewViewModel$onClickConfirm$2(this, null), 3, null);
    }

    public final void onChangeTimeHorizonCheckbox(boolean checked) {
        ProductReviewState value;
        MutableStateFlow<ProductReviewState> mutableStateFlow = this._productReviewStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ProductReviewState.copy$default(value, null, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, checked, false, 196607, null)));
    }

    public final void onChangeRiskNoticeCheckbox(boolean checked) {
        ProductReviewState value;
        MutableStateFlow<ProductReviewState> mutableStateFlow = this._productReviewStateFlow;
        do {
            value = mutableStateFlow.getValue();
        } while (!mutableStateFlow.compareAndSet(value, ProductReviewState.copy$default(value, null, null, null, null, null, null, 0, null, null, null, null, 0, null, null, Boolean.valueOf(checked), null, false, false, 245759, null)));
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final ProductReviewState buildInitialState(ProductReviewFragmentArgs args) {
        int timeHorizonInYears;
        Boolean bool;
        String keyInvestorInformationDocumentUrl;
        String str;
        DetailedInstrumentEntity detailedInstrumentEntity;
        GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase = this.getComplexProductMetaDataUseCase;
        DetailedInstrumentEntity certificate = args.getCertificate();
        Intrinsics.checkNotNullExpressionValue(certificate, "getCertificate(...)");
        GetComplexProductMetaDataUseCase.ComplexProductCommon invoke = getComplexProductMetaDataUseCase.invoke(certificate);
        GetComplexProductMetaDataUseCase.Meta<BigDecimal> tradablePricePerUnit = invoke.getTradablePricePerUnit();
        if (tradablePricePerUnit == null) {
            throw new IllegalStateException("Price cannot be null");
        }
        DetailedInstrumentEntity certificate2 = args.getCertificate();
        Intrinsics.checkNotNullExpressionValue(certificate2, "getCertificate(...)");
        this.instrumentDetail = certificate2;
        String name = invoke.getName();
        String logoUrl = invoke.getLogoUrl();
        BigDecimal raw = tradablePricePerUnit.getRaw();
        String formatted = tradablePricePerUnit.getFormatted();
        int quantity = args.getQuantity();
        String id = args.getCertificate().getId();
        String portfolioId = args.getPortfolioId();
        Intrinsics.checkNotNullExpressionValue(portfolioId, "getPortfolioId(...)");
        String formatted2 = invoke.getIssuerDate().getFormatted();
        String formatted3 = invoke.getMaturityDate().getFormatted();
        GetComplexProductMetaDataUseCase.OutcomeType outcome = invoke.getOutcome();
        Double d = null;
        ProductReviewState.OutComeContent contentLabels = outcome != null ? toContentLabels(outcome) : null;
        DetailedInstrumentEntity.Detail details = args.getCertificate().getDetails();
        if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
            timeHorizonInYears = ((DetailedInstrumentEntity.Detail.Bond) details).getTimeHorizonInYears();
        } else {
            if (!(details instanceof DetailedInstrumentEntity.Detail.Certificate)) {
                if (!(details instanceof DetailedInstrumentEntity.Detail.Etp) && !(details instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(details instanceof DetailedInstrumentEntity.Detail.Stock) && !Intrinsics.areEqual(details, DetailedInstrumentEntity.Detail.Unknown.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                throw new IllegalStateException("Time horizon in years is not supported for these asset type");
            }
            timeHorizonInYears = ((DetailedInstrumentEntity.Detail.Certificate) details).getTimeHorizonInYears();
        }
        int i = timeHorizonInYears;
        AdvisoryFeesEntity advisoryFees = args.getAdvisoryFees();
        int i2 = WhenMappings.$EnumSwitchMapping$0[args.getCertificate().getComplexityClassification().ordinal()];
        if (i2 == 1) {
            bool = false;
        } else {
            if (i2 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            bool = null;
        }
        int i3 = WhenMappings.$EnumSwitchMapping$0[args.getCertificate().getComplexityClassification().ordinal()];
        if (i3 == 1) {
            DetailedInstrumentEntity.Detail details2 = args.getCertificate().getDetails();
            if (details2 instanceof DetailedInstrumentEntity.Detail.Bond) {
                keyInvestorInformationDocumentUrl = ((DetailedInstrumentEntity.Detail.Bond) details2).getKeyInvestorInformationDocumentUrl();
            } else if (details2 instanceof DetailedInstrumentEntity.Detail.Certificate) {
                keyInvestorInformationDocumentUrl = ((DetailedInstrumentEntity.Detail.Certificate) details2).getKeyInvestorInformationDocumentUrl();
            }
            str = keyInvestorInformationDocumentUrl;
            detailedInstrumentEntity = this.instrumentDetail;
            if (detailedInstrumentEntity == null) {
                Intrinsics.throwUninitializedPropertyAccessException("instrumentDetail");
                detailedInstrumentEntity = null;
            }
            AssetTypeEntity assetType = detailedInstrumentEntity.getAssetType();
            if (!(invoke instanceof GetComplexProductMetaDataUseCase.BondMetaData)) {
                d = ((GetComplexProductMetaDataUseCase.BondMetaData) invoke).getNominalAmount().getRaw();
            } else if (!(invoke instanceof GetComplexProductMetaDataUseCase.CertificateMetaData)) {
                throw new NoWhenBranchMatchedException();
            }
            return new ProductReviewState(portfolioId, assetType, d, id, name, logoUrl, quantity, raw, formatted, formatted2, formatted3, i, contentLabels, advisoryFees, bool, str, false, false, 131072, null);
        }
        if (i3 != 2) {
            throw new NoWhenBranchMatchedException();
        }
        str = null;
        detailedInstrumentEntity = this.instrumentDetail;
        if (detailedInstrumentEntity == null) {
        }
        AssetTypeEntity assetType2 = detailedInstrumentEntity.getAssetType();
        if (!(invoke instanceof GetComplexProductMetaDataUseCase.BondMetaData)) {
        }
        return new ProductReviewState(portfolioId, assetType2, d, id, name, logoUrl, quantity, raw, formatted, formatted2, formatted3, i, contentLabels, advisoryFees, bool, str, false, false, 131072, null);
    }

    private final ProductReviewState.OutComeContent toContentLabels(GetComplexProductMetaDataUseCase.OutcomeType outcomeType) {
        String m13189getCertificateBuyPageReviewPotentialReturnUncappedLabelJxLJQgU;
        String m12700smithersCeaDx_A;
        if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.InterestRate) {
            m13189getCertificateBuyPageReviewPotentialReturnUncappedLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13178getCertificateBuyPageReviewInterestRateLabelJxLJQgU();
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13179getCertificateBuyPageReviewInterestRateValueJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.InterestRate) outcomeType).getFormattedPercentage()));
        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom) {
            m13189getCertificateBuyPageReviewPotentialReturnUncappedLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13176getCertificateBuyPageReviewInterestRateFromLabelJxLJQgU();
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13177getCertificateBuyPageReviewInterestRateFromValueJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom) outcomeType).getFormattedPercentage()));
        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.PotentialCoupon) {
            m13189getCertificateBuyPageReviewPotentialReturnUncappedLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13185getCertificateBuyPageReviewPotentialCouponLabelJxLJQgU();
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13186getCertificateBuyPageReviewPotentialCouponValueJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.PotentialCoupon) outcomeType).getFormattedPercentage()));
        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnCapped) {
            m13189getCertificateBuyPageReviewPotentialReturnUncappedLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13187getCertificateBuyPageReviewPotentialReturnCappedLabelJxLJQgU();
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13188getCertificateBuyPageReviewPotentialReturnCappedValueJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnCapped) outcomeType).getFormattedPercentage()));
        } else {
            if (!Intrinsics.areEqual(outcomeType, GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnUncapped.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            m13189getCertificateBuyPageReviewPotentialReturnUncappedLabelJxLJQgU = MfSSmithersKey.INSTANCE.m13189getCertificateBuyPageReviewPotentialReturnUncappedLabelJxLJQgU();
            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13190getCertificateBuyPageReviewPotentialReturnUncappedValueJxLJQgU(), new MfSParam[0]);
        }
        return new ProductReviewState.OutComeContent(MfS.INSTANCE.m12700smithersCeaDx_A(m13189getCertificateBuyPageReviewPotentialReturnUncappedLabelJxLJQgU, new MfSParam[0]), m12700smithersCeaDx_A);
    }
}

package com.moneyfarm.sections.certificates.detail;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.BundleCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.core.utils.CommonUtils;
import com.moneyfarm.dialogs.BottomSheetDialog;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.interactor.certificates.GetCertificatePurchaseEligibilityUseCase;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.components.InfoBar;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.i18n.MfStringUtils;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.GsProductShareViewModel;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.detail.ProductDetailViewModel;
import com.moneyfarm.sections.certificates.detail.models.AbsProductDetailViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailFaqListModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailFeaturesViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailHeaderViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailInfoViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailSpecsViewHolderModel;
import com.moneyfarm.sections.certificates.detail.models.ProductDetailTalkToConsultantModel;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.certificates.shared.GsProductDiscoveryUtils;
import com.moneyfarm.sections.certificates.shared.interactors.GetAdviceAndExecutionProductFaqListUseCase;
import com.moneyfarm.sections.certificates.shared.interactors.GetCertificateFeaturesUseCase;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.sections.instrument.InstrumentUtils;
import com.moneyfarm.ui.BottomSheetContent;
import com.moneyfarm.ui.ButtonSimple;
import com.moneyfarm.ui.FaqList;
import com.moneyfarm.ui.FeatureList;
import com.moneyfarm.ui.Table;
import com.moneyfarm.ui.TagView;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.salesforce.marketingcloud.UrlHandler;
import defpackage.isNotAttached;
import io.sentry.protocol.Request;
import java.util.Date;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.JvmInline;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductDetailViewModel.kt */
@Metadata(d1 = {"\u0000ä\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 X2\u00020\u00012\u00020\u0002:\u0002XYB5\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u00104\u001a\u000205H\u0016J\b\u00106\u001a\u000205H\u0002J\u000e\u00107\u001a\u000205H\u0082@¢\u0006\u0002\u00108J\u000e\u00109\u001a\u000205H\u0082@¢\u0006\u0002\u00108J\u000e\u0010:\u001a\u000205H\u0082@¢\u0006\u0002\u00108J\u000e\u0010;\u001a\u000205H\u0082@¢\u0006\u0002\u00108J\u0018\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020?2\u0006\u0010@\u001a\u00020?H\u0002J<\u0010A\u001a\u00020B*\b\u0012\u0004\u0012\u00020D0C2\u0006\u0010E\u001a\u00020?2\b\u0010F\u001a\u0004\u0018\u00010?2\u0016\b\u0002\u0010G\u001a\u0010\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u00020?\u0018\u00010HH\u0002J\b\u0010I\u001a\u00020JH\u0002J\b\u0010K\u001a\u00020JH\u0002J\b\u0010L\u001a\u00020JH\u0002J\u000e\u0010M\u001a\b\u0012\u0004\u0012\u00020N0*H\u0002J\u0010\u0010O\u001a\u0002052\u0006\u0010P\u001a\u00020QH\u0016J\u0010\u0010R\u001a\u0002052\u0006\u0010S\u001a\u00020TH\u0016J\u0010\u0010U\u001a\u0002052\u0006\u0010V\u001a\u00020WH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0015\u0010\u0010\u001a\t\u0018\u00010\u0011¢\u0006\u0002\b\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\b\u0012\u0004\u0012\u00020'0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010(\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*0)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b,\u0010-R\u0014\u0010.\u001a\b\u0012\u0004\u0012\u00020/0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u00100\u001a\b\u0012\u0004\u0012\u00020/0)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b1\u0010-R\u001a\u00102\u001a\b\u0012\u0004\u0012\u00020\u001f0)X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b3\u0010-¨\u0006Z"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel;", "Lcom/moneyfarm/MfViewModel;", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModelDelegate;", "arguments", "Landroid/os/Bundle;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "getCertificatePurchaseEligibilityUseCase", "Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase;", "getAdviceAndExecutionProductFaqListUseCase", "Lcom/moneyfarm/sections/certificates/shared/interactors/GetAdviceAndExecutionProductFaqListUseCase;", "getComplexProductMetaDataUseCase", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/interactor/certificates/GetCertificatePurchaseEligibilityUseCase;Lcom/moneyfarm/sections/certificates/shared/interactors/GetAdviceAndExecutionProductFaqListUseCase;Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;)V", GsRoute.PORTFOLIO_STATUS_KEY, "Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus;", "Lorg/jspecify/annotations/Nullable;", "instrumentDetail", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "certificateMetaData", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$ComplexProductCommon;", "complexProduct", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$Detail;", "callTalkToConsultantViewHolderModel", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailTalkToConsultantModel;", "getCallTalkToConsultantViewHolderModel", "()Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailTalkToConsultantModel;", "infoBarStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailInfoViewHolderModel;", "headerStateFlow", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailHeaderViewHolderModel;", "productSpecsStateFlow", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailSpecsViewHolderModel;", "productFeaturesStateFlow", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailFeaturesViewHolderModel;", "productFaqListStateFlow", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailFaqListModel;", "uiProductDetailState", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/moneyfarm/sections/certificates/detail/models/AbsProductDetailViewHolderModel;", "getUiProductDetailState", "()Lkotlinx/coroutines/flow/Flow;", "_uiCommonDetailState", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState;", "uiCommonDetailState", "getUiCommonDetailState", "uiProductDetailInfoBarState", "getUiProductDetailInfoBarState", "loadProductDetail", "", "showPurchaseButton", "showProductSpecs", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "showFaqList", "showProductHeader", "showInfoBarReserveInformation", "bottomSheetClickListener", "Landroid/view/View$OnClickListener;", "title", "", "content", "addEntryWith", "", "", "Lcom/moneyfarm/ui/Table$Entry;", "label", "value", "bottomSheetContent", "Lkotlin/Pair;", "createFeatureContentTab", "Lcom/moneyfarm/sections/certificates/detail/models/ProductDetailSpecsViewHolderModel$Tab;", "createInfoContentTab", "createCostsTab", "getFeatures", "Lcom/moneyfarm/ui/FeatureList$Item;", "onClickTab", "position", "", "onClickBuy", UrlHandler.ACTION, "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction$Purchase;", "handleSharedSideEffect", "effect", "Lcom/moneyfarm/sections/certificates/GsProductShareViewModel$SideEffect;", "Companion", "UiCommonState", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductDetailViewModel extends MfViewModel implements ProductDetailViewModelDelegate {

    @Deprecated
    public static final int UNSUPPORTED_YEARS = -1;
    private final MutableStateFlow<UiCommonState> _uiCommonDetailState;
    private final GetComplexProductMetaDataUseCase.ComplexProductCommon certificateMetaData;
    private final DetailedInstrumentEntity.Detail complexProduct;
    private final GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase;
    private final GetCertificatePurchaseEligibilityUseCase getCertificatePurchaseEligibilityUseCase;
    private final MutableStateFlow<ProductDetailHeaderViewHolderModel> headerStateFlow;
    private final MutableStateFlow<ProductDetailInfoViewHolderModel> infoBarStateFlow;
    private final DetailedInstrumentEntity instrumentDetail;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final GsRoute.ProductDetail.PortfolioStatus portfolioStatus;
    private final MutableStateFlow<ProductDetailFaqListModel> productFaqListStateFlow;
    private final MutableStateFlow<ProductDetailFeaturesViewHolderModel> productFeaturesStateFlow;
    private final MutableStateFlow<ProductDetailSpecsViewHolderModel> productSpecsStateFlow;
    private final Flow<UiCommonState> uiCommonDetailState;
    private final Flow<ProductDetailInfoViewHolderModel> uiProductDetailInfoBarState;
    private final Flow<List<AbsProductDetailViewHolderModel>> uiProductDetailState;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProductDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[DetailedInstrumentEntity.InstrumentProductType.values().length];
            try {
                iArr[DetailedInstrumentEntity.InstrumentProductType.INCOME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DetailedInstrumentEntity.InstrumentProductType.GROWTH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[DetailedInstrumentEntity.CertificateBarrierType.values().length];
            try {
                iArr2[DetailedInstrumentEntity.CertificateBarrierType.MONTHLY.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[DetailedInstrumentEntity.CertificateBarrierType.QUARTERLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[DetailedInstrumentEntity.CertificateBarrierType.SEMIANNUAL.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[DetailedInstrumentEntity.CertificateBarrierType.YEARLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[DetailedInstrumentEntity.CertificateBarrierType.MATURITY.ordinal()] = 5;
            } catch (NoSuchFieldError unused7) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bottomSheetClickListener$lambda$8$lambda$7(View view) {
    }

    public ProductDetailViewModel(Bundle arguments, NavigationFlow<GsRoute> navigationFlow, GetCertificatePurchaseEligibilityUseCase getCertificatePurchaseEligibilityUseCase, GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase, GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(getCertificatePurchaseEligibilityUseCase, "getCertificatePurchaseEligibilityUseCase");
        Intrinsics.checkNotNullParameter(getAdviceAndExecutionProductFaqListUseCase, "getAdviceAndExecutionProductFaqListUseCase");
        Intrinsics.checkNotNullParameter(getComplexProductMetaDataUseCase, "getComplexProductMetaDataUseCase");
        this.navigationFlow = navigationFlow;
        this.getCertificatePurchaseEligibilityUseCase = getCertificatePurchaseEligibilityUseCase;
        this.getAdviceAndExecutionProductFaqListUseCase = getAdviceAndExecutionProductFaqListUseCase;
        this.portfolioStatus = (GsRoute.ProductDetail.PortfolioStatus) BundleCompat.getParcelable(arguments, GsRoute.PORTFOLIO_STATUS_KEY, GsRoute.ProductDetail.PortfolioStatus.class);
        DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) ((Parcelable) BundleCompat.getParcelable(arguments, GsRoute.PRODUCT_DETAIL_KEY, DetailedInstrumentEntity.class));
        if (detailedInstrumentEntity == null) {
            throw new IllegalStateException("Certificate must not be null");
        }
        this.instrumentDetail = detailedInstrumentEntity;
        this.certificateMetaData = getComplexProductMetaDataUseCase.invoke(detailedInstrumentEntity);
        this.complexProduct = detailedInstrumentEntity.getDetails();
        MutableStateFlow<ProductDetailInfoViewHolderModel> MutableStateFlow = StateFlowKt.MutableStateFlow(new ProductDetailInfoViewHolderModel(ViewHolderState.NOT_READY, null, null, 6, null));
        this.infoBarStateFlow = MutableStateFlow;
        MutableStateFlow<ProductDetailHeaderViewHolderModel> MutableStateFlow2 = StateFlowKt.MutableStateFlow(new ProductDetailHeaderViewHolderModel(ViewHolderState.NOT_READY, null, null, 0, 14, null));
        this.headerStateFlow = MutableStateFlow2;
        MutableStateFlow<ProductDetailSpecsViewHolderModel> MutableStateFlow3 = StateFlowKt.MutableStateFlow(new ProductDetailSpecsViewHolderModel(ViewHolderState.NOT_READY, null, null, 0, 14, null));
        this.productSpecsStateFlow = MutableStateFlow3;
        List<FeatureList.Item> features = getFeatures();
        MutableStateFlow<ProductDetailFeaturesViewHolderModel> MutableStateFlow4 = StateFlowKt.MutableStateFlow(new ProductDetailFeaturesViewHolderModel(features.isEmpty() ? ViewHolderState.NOT_READY : ViewHolderState.READY, features));
        this.productFeaturesStateFlow = MutableStateFlow4;
        MutableStateFlow<ProductDetailFaqListModel> MutableStateFlow5 = StateFlowKt.MutableStateFlow(new ProductDetailFaqListModel(ViewHolderState.NOT_READY, CollectionsKt.emptyList()));
        this.productFaqListStateFlow = MutableStateFlow5;
        this.uiProductDetailState = FlowKt.combine(FlowKt.asStateFlow(MutableStateFlow2), FlowKt.asStateFlow(MutableStateFlow3), FlowKt.asStateFlow(MutableStateFlow4), FlowKt.asStateFlow(MutableStateFlow5), new ProductDetailViewModel$uiProductDetailState$1(this, null));
        MutableStateFlow<UiCommonState> MutableStateFlow6 = StateFlowKt.MutableStateFlow(new UiCommonState(false, false, null, 7, null));
        this._uiCommonDetailState = MutableStateFlow6;
        this.uiCommonDetailState = FlowKt.asStateFlow(MutableStateFlow6);
        this.uiProductDetailInfoBarState = FlowKt.asStateFlow(MutableStateFlow);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProductDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\u0004\u0018\u00010\u0007*\u00020\b8F¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$Companion;", "", "<init>", "()V", "UNSUPPORTED_YEARS", "", "redemptionTypeEntry", "Lcom/moneyfarm/ui/Table$SectionModel$LabelValue;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getRedemptionTypeEntry", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;)Lcom/moneyfarm/ui/Table$SectionModel$LabelValue;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {

        /* compiled from: ProductDetailViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[DetailedInstrumentEntity.RedemptionType.values().length];
                try {
                    iArr[DetailedInstrumentEntity.RedemptionType.MATURITY.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[DetailedInstrumentEntity.RedemptionType.EARLY.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[DetailedInstrumentEntity.RedemptionType.PARTIAL.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final Table.SectionModel.LabelValue getRedemptionTypeEntry(DetailedInstrumentEntity detailedInstrumentEntity) {
            DetailedInstrumentEntity.RedemptionType redemptionType;
            Intrinsics.checkNotNullParameter(detailedInstrumentEntity, "<this>");
            DetailedInstrumentEntity.Detail details = detailedInstrumentEntity.getDetails();
            if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
                redemptionType = ((DetailedInstrumentEntity.Detail.Bond) details).getRedemptionType();
            } else {
                redemptionType = details instanceof DetailedInstrumentEntity.Detail.Certificate ? ((DetailedInstrumentEntity.Detail.Certificate) details).getRedemptionType() : null;
            }
            int i = redemptionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[redemptionType.ordinal()];
            if (i == 1) {
                return new Table.SectionModel.LabelValue(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15063xb926c59a(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15064x5b24a637(), new MfSParam[0]), null, _get_redemptionTypeEntry_$buildViewClickListener(MfSSmithersKey.INSTANCE.m15066xcfdb01c2(), MfSSmithersKey.INSTANCE.m15065xe83e1e3()));
            }
            if (i == 2 || i == 3) {
                return new Table.SectionModel.LabelValue(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15063xb926c59a(), new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m15060x4d37605e(), new MfSParam[0]), null, _get_redemptionTypeEntry_$buildViewClickListener(MfSSmithersKey.INSTANCE.m15062xac247729(), MfSSmithersKey.INSTANCE.m15061xfe45998a()));
            }
            return null;
        }

        private static final View.OnClickListener _get_redemptionTypeEntry_$buildViewClickListener(final String str, final String str2) {
            return new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$Companion$$ExternalSyntheticLambda0
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductDetailViewModel.Companion._get_redemptionTypeEntry_$buildViewClickListener$lambda$3(str, str2, view);
                }
            };
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void _get_redemptionTypeEntry_$buildViewClickListener$lambda$3(String str, String str2, View view) {
            FragmentManager supportFragmentManager;
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            FragmentActivity parentFragmentActivity = isNotAttached.getParentFragmentActivity(context);
            if (parentFragmentActivity == null || (supportFragmentManager = parentFragmentActivity.getSupportFragmentManager()) == null) {
                return;
            }
            Context context2 = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            BottomSheetContent text = new BottomSheetContent(context2).setHeader(MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0])).setText(MfS.INSTANCE.m12700smithersCeaDx_A(str2, new MfSParam[0]));
            final BottomSheetDialog customView$default = BottomSheetDialog.setCustomView$default(new BottomSheetDialog().showEmpty(supportFragmentManager), text, null, 2, null);
            BottomSheetContent.setButton$default(text, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13907getGenericCtaGotItJxLJQgU(), new MfSParam[0]), ButtonSimple.Style.Secondary.INSTANCE, null, new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$Companion$$ExternalSyntheticLambda1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    BottomSheetDialog.this.dismiss();
                }
            }, 4, null);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ProductDetailTalkToConsultantModel getCallTalkToConsultantViewHolderModel() {
        return new ProductDetailTalkToConsultantModel(ViewHolderState.READY, new Function0() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                Unit _get_callTalkToConsultantViewHolderModel_$lambda$0;
                _get_callTalkToConsultantViewHolderModel_$lambda$0 = ProductDetailViewModel._get_callTalkToConsultantViewHolderModel_$lambda$0(ProductDetailViewModel.this);
                return _get_callTalkToConsultantViewHolderModel_$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit _get_callTalkToConsultantViewHolderModel_$lambda$0(ProductDetailViewModel productDetailViewModel) {
        productDetailViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteContactUs(null, null, null, false, 15, null));
        return Unit.INSTANCE;
    }

    @Override // com.moneyfarm.sections.certificates.detail.ProductDetailViewModelDelegate
    public Flow<List<AbsProductDetailViewHolderModel>> getUiProductDetailState() {
        return this.uiProductDetailState;
    }

    @Override // com.moneyfarm.sections.certificates.detail.ProductDetailViewModelDelegate
    public Flow<UiCommonState> getUiCommonDetailState() {
        return this.uiCommonDetailState;
    }

    @Override // com.moneyfarm.sections.certificates.detail.ProductDetailViewModelDelegate
    public Flow<ProductDetailInfoViewHolderModel> getUiProductDetailInfoBarState() {
        return this.uiProductDetailInfoBarState;
    }

    @Override // com.moneyfarm.sections.certificates.detail.ProductDetailViewModelDelegate
    public void loadProductDetail() {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductDetailViewModel$loadProductDetail$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPurchaseButton() {
        UiCommonState value;
        UiCommonState uiCommonState;
        UiCommonState.CtaAction ctaAction;
        UiCommonState.CtaAction.CreatePortfolio createPortfolio;
        DetailedInstrumentEntity.Detail details = this.instrumentDetail.getDetails();
        DetailedInstrumentEntity.Detail.Bond bond = details instanceof DetailedInstrumentEntity.Detail.Bond ? (DetailedInstrumentEntity.Detail.Bond) details : null;
        if (bond != null) {
            MutableStateFlow<UiCommonState> mutableStateFlow = this._uiCommonDetailState;
            do {
                value = mutableStateFlow.getValue();
                uiCommonState = value;
                Long daysUntilReserveDate = bond.getDaysUntilReserveDate();
                if (daysUntilReserveDate == null || daysUntilReserveDate.longValue() <= 0) {
                    ctaAction = null;
                } else {
                    GsRoute.ProductDetail.PortfolioStatus portfolioStatus = this.portfolioStatus;
                    if (portfolioStatus instanceof GsRoute.ProductDetail.PortfolioStatus.Available) {
                        createPortfolio = new UiCommonState.CtaAction.Purchase(((GsRoute.ProductDetail.PortfolioStatus.Available) portfolioStatus).getPortfolioId());
                    } else if (portfolioStatus instanceof GsRoute.ProductDetail.PortfolioStatus.PendingApplication) {
                        createPortfolio = UiCommonState.CtaAction.ResumePortfolioApplication.m18433boximpl(UiCommonState.CtaAction.ResumePortfolioApplication.m18434constructorimpl(((GsRoute.ProductDetail.PortfolioStatus.PendingApplication) portfolioStatus).m18397unboximpl()));
                    } else {
                        if (portfolioStatus != null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        createPortfolio = UiCommonState.CtaAction.CreatePortfolio.INSTANCE;
                    }
                    ctaAction = createPortfolio;
                }
            } while (!mutableStateFlow.compareAndSet(value, UiCommonState.copy$default(uiCommonState, false, false, ctaAction, 3, null)));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProductSpecs(Continuation<? super Unit> continuation) {
        MutableStateFlow<ProductDetailSpecsViewHolderModel> mutableStateFlow = this.productSpecsStateFlow;
        ViewHolderState viewHolderState = ViewHolderState.READY;
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.add(createFeatureContentTab());
        createListBuilder.add(createInfoContentTab());
        createListBuilder.add(createCostsTab());
        Unit unit = Unit.INSTANCE;
        Object emit = mutableStateFlow.emit(new ProductDetailSpecsViewHolderModel(viewHolderState, null, CollectionsKt.build(createListBuilder), 0, 10, null), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showFaqList(Continuation<? super Unit> continuation) {
        List<FaqList.Item> invoke;
        DetailedInstrumentEntity.Detail detail = this.complexProduct;
        if (detail instanceof DetailedInstrumentEntity.Detail.Bond) {
            invoke = this.getAdviceAndExecutionProductFaqListUseCase.invoke(((DetailedInstrumentEntity.Detail.Bond) detail).getProductType());
        } else {
            if (!(detail instanceof DetailedInstrumentEntity.Detail.Certificate)) {
                if (!(detail instanceof DetailedInstrumentEntity.Detail.Etp) && !(detail instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(detail instanceof DetailedInstrumentEntity.Detail.Stock) && !Intrinsics.areEqual(detail, DetailedInstrumentEntity.Detail.Unknown.INSTANCE)) {
                    throw new NoWhenBranchMatchedException();
                }
                return Unit.INSTANCE;
            }
            invoke = this.getAdviceAndExecutionProductFaqListUseCase.invoke(((DetailedInstrumentEntity.Detail.Certificate) detail).getCertificateType());
        }
        Object emit = this.productFaqListStateFlow.emit(new ProductDetailFaqListModel(ViewHolderState.READY, invoke), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showProductHeader(Continuation<? super Unit> continuation) {
        String m16116getProductDetailGsHeaderTagIncomeJxLJQgU;
        int i;
        String m16116getProductDetailGsHeaderTagIncomeJxLJQgU2;
        MutableStateFlow<ProductDetailHeaderViewHolderModel> mutableStateFlow = this.headerStateFlow;
        ViewHolderState viewHolderState = ViewHolderState.READY;
        String name = this.instrumentDetail.getName();
        List createListBuilder = CollectionsKt.createListBuilder();
        createListBuilder.addAll(GsProductDiscoveryUtils.INSTANCE.commonTags(this.instrumentDetail));
        DetailedInstrumentEntity.Detail detail = this.complexProduct;
        if (detail instanceof DetailedInstrumentEntity.Detail.Bond) {
            int i2 = WhenMappings.$EnumSwitchMapping$0[((DetailedInstrumentEntity.Detail.Bond) this.complexProduct).getProductType().ordinal()];
            if (i2 == 1) {
                m16116getProductDetailGsHeaderTagIncomeJxLJQgU2 = MfSSmithersKey.INSTANCE.m16116getProductDetailGsHeaderTagIncomeJxLJQgU();
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m16116getProductDetailGsHeaderTagIncomeJxLJQgU2 = MfSSmithersKey.INSTANCE.m16115getProductDetailGsHeaderTagGrowthJxLJQgU();
            }
            Boxing.boxBoolean(createListBuilder.add(new UiModelTag(isNotAttached.m4toTextrcJrKQc(m16116getProductDetailGsHeaderTagIncomeJxLJQgU2, new MfSParam[0]), TagView.Style.Info.INSTANCE, null, null, 12, null)));
        } else if (detail instanceof DetailedInstrumentEntity.Detail.Certificate) {
            int i3 = WhenMappings.$EnumSwitchMapping$0[((DetailedInstrumentEntity.Detail.Certificate) this.complexProduct).getCertificateType().ordinal()];
            if (i3 == 1) {
                m16116getProductDetailGsHeaderTagIncomeJxLJQgU = MfSSmithersKey.INSTANCE.m16116getProductDetailGsHeaderTagIncomeJxLJQgU();
            } else {
                if (i3 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                m16116getProductDetailGsHeaderTagIncomeJxLJQgU = MfSSmithersKey.INSTANCE.m16115getProductDetailGsHeaderTagGrowthJxLJQgU();
            }
            Boxing.boxBoolean(createListBuilder.add(new UiModelTag(isNotAttached.m4toTextrcJrKQc(m16116getProductDetailGsHeaderTagIncomeJxLJQgU, new MfSParam[0]), TagView.Style.Info.INSTANCE, null, null, 12, null)));
        } else {
            if (!(detail instanceof DetailedInstrumentEntity.Detail.Etp) && !(detail instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(detail instanceof DetailedInstrumentEntity.Detail.Stock) && !Intrinsics.areEqual(detail, DetailedInstrumentEntity.Detail.Unknown.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            Unit unit = Unit.INSTANCE;
        }
        DetailedInstrumentEntity.Detail detail2 = this.complexProduct;
        if (detail2 instanceof DetailedInstrumentEntity.Detail.Bond) {
            i = ((DetailedInstrumentEntity.Detail.Bond) detail2).getTimeHorizonInYears();
        } else if (detail2 instanceof DetailedInstrumentEntity.Detail.Certificate) {
            i = ((DetailedInstrumentEntity.Detail.Certificate) detail2).getTimeHorizonInYears();
        } else {
            if (!(detail2 instanceof DetailedInstrumentEntity.Detail.Etp) && !(detail2 instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(detail2 instanceof DetailedInstrumentEntity.Detail.Stock) && !Intrinsics.areEqual(detail2, DetailedInstrumentEntity.Detail.Unknown.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            i = -1;
        }
        if (i > 0) {
            createListBuilder.add(new UiModelTag(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16117getProductDetailGsHeaderTagYearsJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Value.INSTANCE, i)), TagView.Style.Info.INSTANCE, null, null, 12, null));
        }
        Unit unit2 = Unit.INSTANCE;
        Object emit = mutableStateFlow.emit(new ProductDetailHeaderViewHolderModel(viewHolderState, name, CollectionsKt.build(createListBuilder), 0, 8, null), continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object showInfoBarReserveInformation(Continuation<? super Unit> continuation) {
        ProductDetailInfoViewHolderModel productDetailInfoViewHolderModel;
        InfoBar.Style style;
        String m4toTextrcJrKQc;
        DetailedInstrumentEntity.Detail details = this.instrumentDetail.getDetails();
        if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
            DetailedInstrumentEntity.Detail.Bond bond = (DetailedInstrumentEntity.Detail.Bond) details;
            Long daysUntilReserveDate = bond.getDaysUntilReserveDate();
            Long reserveByDate = bond.getReserveByDate();
            if (daysUntilReserveDate != null && reserveByDate != null) {
                boolean isPurchasable = bond.isPurchasable();
                if (isPurchasable && daysUntilReserveDate.longValue() == 1) {
                    style = InfoBar.Style.DEFAULT;
                    m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16118getProductDetailGsInfobarTextLastDayJxLJQgU(), new MfSParam[0]);
                } else if (isPurchasable && daysUntilReserveDate.longValue() > 1) {
                    style = InfoBar.Style.FEATURE_SECONDARY;
                    m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16119getProductDetailGsInfobarTextPeriodJxLJQgU(), new MfSParam(MfSParam.Key.Days.INSTANCE, daysUntilReserveDate.longValue()), new MfSParam(MfSParam.Key.ReserveDate.INSTANCE, MfStringUtils.INSTANCE.formatDateShort(new Date(reserveByDate.longValue()))));
                } else {
                    style = InfoBar.Style.DEFAULT;
                    m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16120getProductDetailGsInfobarTextPeriodEndedJxLJQgU(), new MfSParam[0]);
                }
                productDetailInfoViewHolderModel = new ProductDetailInfoViewHolderModel(ViewHolderState.READY, m4toTextrcJrKQc, style);
            } else {
                productDetailInfoViewHolderModel = new ProductDetailInfoViewHolderModel(ViewHolderState.NOT_READY, null, null, 6, null);
            }
        } else {
            if (!(details instanceof DetailedInstrumentEntity.Detail.Certificate) && !(details instanceof DetailedInstrumentEntity.Detail.Etp) && !(details instanceof DetailedInstrumentEntity.Detail.MutualFunds) && !(details instanceof DetailedInstrumentEntity.Detail.Stock) && !Intrinsics.areEqual(details, DetailedInstrumentEntity.Detail.Unknown.INSTANCE)) {
                throw new NoWhenBranchMatchedException();
            }
            productDetailInfoViewHolderModel = new ProductDetailInfoViewHolderModel(ViewHolderState.NOT_READY, null, null, 6, null);
        }
        Object emit = this.infoBarStateFlow.emit(productDetailInfoViewHolderModel, continuation);
        return emit == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? emit : Unit.INSTANCE;
    }

    private final View.OnClickListener bottomSheetClickListener(final String title, final String content) {
        return new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductDetailViewModel.bottomSheetClickListener$lambda$8(ProductDetailViewModel.this, title, content, view);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void bottomSheetClickListener$lambda$8(ProductDetailViewModel productDetailViewModel, String str, String str2, View view) {
        productDetailViewModel.showBottomSheet(new MfViewModel.BottomSheetUI(str, str2, new MfViewModel.BottomSheetCtaUI(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$$ExternalSyntheticLambda1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ProductDetailViewModel.bottomSheetClickListener$lambda$8$lambda$7(view2);
            }
        }, null, 4, null), null, 0, HugeIcons.INSTANCE.getIcon("information-circle"), null, null, 200, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ boolean addEntryWith$default(ProductDetailViewModel productDetailViewModel, List list, String str, String str2, Pair pair, int i, Object obj) {
        if ((i & 4) != 0) {
            pair = null;
        }
        return productDetailViewModel.addEntryWith(list, str, str2, pair);
    }

    private final boolean addEntryWith(List<Table.Entry> list, String str, String str2, Pair<String, String> pair) {
        if (str2 == null) {
            str2 = "";
        }
        return list.add(new Table.SectionModel.LabelValue(str, str2, null, pair != null ? bottomSheetClickListener(pair.component1(), pair.component2()) : null, 4, null));
    }

    private final ProductDetailSpecsViewHolderModel.Tab createFeatureContentTab() {
        Table.SectionModel.LabelValue labelValue;
        ProductDetailViewModel productDetailViewModel;
        DetailedInstrumentEntity.CertificateBarrierType barrierType;
        String m14992x8a0a163d;
        GetComplexProductMetaDataUseCase.Meta<Float> interestTrigger;
        GetComplexProductMetaDataUseCase.Meta<Float> autoCall;
        GetComplexProductMetaDataUseCase.Meta<Float> participationLevel;
        DetailedInstrumentEntity.InterestType interestType;
        String description;
        GetComplexProductMetaDataUseCase.OutcomeType outcome = this.certificateMetaData.getOutcome();
        if (outcome instanceof GetComplexProductMetaDataUseCase.OutcomeType.InterestRate) {
            labelValue = new Table.SectionModel.LabelValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15011getPortfolioAssetsInstrumentCertificateInterestRateLabelJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15014getPortfolioAssetsInstrumentCertificateInterestRateValueJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.InterestRate) outcome).getFormattedPercentage())), null, bottomSheetClickListener(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15013xd2836f6(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15012x2d589a17(), new MfSParam[0])));
        } else if (outcome instanceof GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom) {
            GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom interestRateFrom = (GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom) outcome;
            labelValue = new Table.SectionModel.LabelValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15007x4a748acb(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15010xa339d048(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, interestRateFrom.getFormattedPercentage())), interestRateFrom.getDescription(), bottomSheetClickListener(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15009x426419c0(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15008x326f261(), new MfSParam[0])));
        } else if (outcome instanceof GetComplexProductMetaDataUseCase.OutcomeType.PotentialCoupon) {
            labelValue = new Table.SectionModel.LabelValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15044x12527fb1(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15047x6b17c52e(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.PotentialCoupon) outcome).getFormattedPercentage())), null, bottomSheetClickListener(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15046xc399449a(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15045xbbccebb(), new MfSParam[0])));
        } else if (outcome instanceof GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnCapped) {
            labelValue = new Table.SectionModel.LabelValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15048xc75982a(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15051x653adda7(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnCapped) outcome).getFormattedPercentage())), null, bottomSheetClickListener(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15050x6a1f8fc1(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15049x29dcec22(), new MfSParam[0])));
        } else if (Intrinsics.areEqual(outcome, GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnUncapped.INSTANCE)) {
            labelValue = new Table.SectionModel.LabelValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15052x12f5d9b1(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15055x6bbb1f2e(), new MfSParam[0]), null, bottomSheetClickListener(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15054x44fe2a9a(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15053xc78034bb(), new MfSParam[0])));
        } else {
            if (outcome != null) {
                throw new NoWhenBranchMatchedException();
            }
            labelValue = null;
        }
        String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16200getProductDetailGsTableSelectorFeaturesJxLJQgU(), new MfSParam[0]);
        List<Table.Entry> createListBuilder = CollectionsKt.createListBuilder();
        if (labelValue != null) {
            createListBuilder.add(labelValue);
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon = this.certificateMetaData;
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = complexProductCommon instanceof GetComplexProductMetaDataUseCase.BondMetaData ? (GetComplexProductMetaDataUseCase.BondMetaData) complexProductCommon : null;
        if (bondMetaData == null || (interestType = bondMetaData.getInterestType()) == null || (description = InstrumentUtils.INSTANCE.toDescription(interestType)) == null) {
            productDetailViewModel = this;
        } else {
            productDetailViewModel = this;
            addEntryWith$default(productDetailViewModel, createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15021getPortfolioAssetsInstrumentCertificateInterestTypeLabelJxLJQgU(), new MfSParam[0]), description, null, 4, null);
        }
        GetComplexProductMetaDataUseCase.Meta<DetailedInstrumentEntity.DateFrequency> payoutFrequency = productDetailViewModel.certificateMetaData.getPayoutFrequency();
        if (payoutFrequency != null) {
            addEntryWith$default(productDetailViewModel, createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15039x6408fc7f(), new MfSParam[0]), payoutFrequency.getFormatted(), null, 4, null);
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon2 = productDetailViewModel.certificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData = complexProductCommon2 instanceof GetComplexProductMetaDataUseCase.CertificateMetaData ? (GetComplexProductMetaDataUseCase.CertificateMetaData) complexProductCommon2 : null;
        if (certificateMetaData != null && (participationLevel = certificateMetaData.getParticipationLevel()) != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15035xef2a1234(), new MfSParam[0]), participationLevel.getFormatted(), new Pair<>(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15037x5837cbf7(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15036xf2d6f2d8(), new MfSParam[0])));
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon3 = productDetailViewModel.certificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData2 = complexProductCommon3 instanceof GetComplexProductMetaDataUseCase.CertificateMetaData ? (GetComplexProductMetaDataUseCase.CertificateMetaData) complexProductCommon3 : null;
        if (certificateMetaData2 != null && (autoCall = certificateMetaData2.getAutoCall()) != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14981getPortfolioAssetsInstrumentCertificateAutoCallLabelJxLJQgU(), new MfSParam[0]), autoCall.getFormatted(), new Pair<>(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14983xe100fb39(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14982x6e11599a(), new MfSParam[0])));
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon4 = productDetailViewModel.certificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData3 = complexProductCommon4 instanceof GetComplexProductMetaDataUseCase.CertificateMetaData ? (GetComplexProductMetaDataUseCase.CertificateMetaData) complexProductCommon4 : null;
        if (certificateMetaData3 != null && (interestTrigger = certificateMetaData3.getInterestTrigger()) != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15015x28269aa7(), new MfSParam[0]), interestTrigger.getFormatted(), new Pair<>(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15017x340d9364(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15016x30589305(), new MfSParam[0])));
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon5 = productDetailViewModel.certificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData4 = complexProductCommon5 instanceof GetComplexProductMetaDataUseCase.CertificateMetaData ? (GetComplexProductMetaDataUseCase.CertificateMetaData) complexProductCommon5 : null;
        Boolean memoryFeature = certificateMetaData4 != null ? certificateMetaData4.getMemoryFeature() : null;
        if (!Intrinsics.areEqual((Object) memoryFeature, (Object) true)) {
            memoryFeature = null;
        }
        if (memoryFeature != null) {
            memoryFeature.booleanValue();
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15031x99623940(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15030xddd5cefc(), new MfSParam[0]), TuplesKt.to(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15033xf27a2c6b(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15032x603064c(), new MfSParam[0])));
        }
        Table.SectionModel.LabelValue redemptionTypeEntry = Companion.getRedemptionTypeEntry(productDetailViewModel.instrumentDetail);
        if (redemptionTypeEntry != null) {
            createListBuilder.add(redemptionTypeEntry);
        }
        GetComplexProductMetaDataUseCase.Meta<Float> protectionLevel = productDetailViewModel.certificateMetaData.getProtectionLevel();
        if (protectionLevel != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15056getPortfolioAssetsInstrumentCertificateProtectionLabelJxLJQgU(), new MfSParam[0]), protectionLevel.getFormatted(), new Pair<>(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15058xa37cfba5(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15057x818eef06(), new MfSParam[0])));
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon6 = productDetailViewModel.certificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData5 = complexProductCommon6 instanceof GetComplexProductMetaDataUseCase.CertificateMetaData ? (GetComplexProductMetaDataUseCase.CertificateMetaData) complexProductCommon6 : null;
        if (certificateMetaData5 != null && certificateMetaData5.getBarrierLevel() != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14984getPortfolioAssetsInstrumentCertificateBarrierLevelLabelJxLJQgU(), new MfSParam[0]), ((GetComplexProductMetaDataUseCase.CertificateMetaData) productDetailViewModel.certificateMetaData).getBarrierLevel().getFormatted(), TuplesKt.to(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14986x641d6319(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14985x9bb3497a(), new MfSParam[0])));
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon7 = productDetailViewModel.certificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData6 = complexProductCommon7 instanceof GetComplexProductMetaDataUseCase.CertificateMetaData ? (GetComplexProductMetaDataUseCase.CertificateMetaData) complexProductCommon7 : null;
        if (certificateMetaData6 != null && (barrierType = certificateMetaData6.getBarrierType()) != null) {
            String m4toTextrcJrKQc2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14988getPortfolioAssetsInstrumentCertificateBarrierTypeLabelJxLJQgU(), new MfSParam[0]);
            int i = WhenMappings.$EnumSwitchMapping$1[barrierType.ordinal()];
            if (i == 1) {
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14992x8a0a163d();
            } else if (i == 2) {
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14993x1a21f4e9();
            } else if (i == 3) {
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14994x6a6d14a9();
            } else if (i == 4) {
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14987getPortfolioAssetsInstrumentCertificateBarrierTypeAnnualJxLJQgU();
            } else {
                if (i != 5) {
                    throw new NoWhenBranchMatchedException();
                }
                m14992x8a0a163d = MfSSmithersKey.INSTANCE.m14989xd95feeed();
            }
            addEntryWith(createListBuilder, m4toTextrcJrKQc2, isNotAttached.m4toTextrcJrKQc(m14992x8a0a163d, new MfSParam[0]), new Pair<>(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14991x69cd3b87(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14990xf4cebe68(), new MfSParam[0])));
        }
        Unit unit = Unit.INSTANCE;
        return new ProductDetailSpecsViewHolderModel.Tab(m4toTextrcJrKQc, new Table.SectionModel(null, 0, CollectionsKt.build(createListBuilder), 2, null));
    }

    private final ProductDetailSpecsViewHolderModel.Tab createInfoContentTab() {
        DetailedInstrumentEntity.BondDayCountConvention dayCountConvention;
        String underlyingDescription;
        GetComplexProductMetaDataUseCase.Meta<Number> issuerPrice;
        String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16201getProductDetailGsTableSelectorInfoJxLJQgU(), new MfSParam[0]);
        List<Table.Entry> createListBuilder = CollectionsKt.createListBuilder();
        addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15025getPortfolioAssetsInstrumentCertificateIssueDateLabelJxLJQgU(), new MfSParam[0]), this.certificateMetaData.getIssuerDate().getFormatted(), null);
        addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15029getPortfolioAssetsInstrumentCertificateMaturityDateLabelJxLJQgU(), new MfSParam[0]), this.certificateMetaData.getMaturityDate().getFormatted(), null);
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon = this.certificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData = complexProductCommon instanceof GetComplexProductMetaDataUseCase.CertificateMetaData ? (GetComplexProductMetaDataUseCase.CertificateMetaData) complexProductCommon : null;
        if (certificateMetaData != null && (issuerPrice = certificateMetaData.getIssuerPrice()) != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15026getPortfolioAssetsInstrumentCertificateIssuePriceLabelJxLJQgU(), new MfSParam[0]), issuerPrice.getFormatted(), null);
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon2 = this.certificateMetaData;
        if ((complexProductCommon2 instanceof GetComplexProductMetaDataUseCase.BondMetaData ? (GetComplexProductMetaDataUseCase.BondMetaData) complexProductCommon2 : null) != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15026getPortfolioAssetsInstrumentCertificateIssuePriceLabelJxLJQgU(), new MfSParam[0]), ((GetComplexProductMetaDataUseCase.BondMetaData) this.certificateMetaData).getIssuerPrice().getFormatted(), null);
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15059xd1bd41f7(), new MfSParam[0]), ((GetComplexProductMetaDataUseCase.BondMetaData) this.certificateMetaData).getRedemptionPrice().getFormatted(), null);
        }
        addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15067getPortfolioAssetsInstrumentCertificateRiskLevelLabelJxLJQgU(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15070getPortfolioAssetsInstrumentCertificateRiskLevelValueJxLJQgU(), new MfSParam((MfSParam.Key) MfSParam.Key.Level.INSTANCE, this.certificateMetaData.getRiskLevel())), new Pair<>(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15069x7e28ee2b(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15068x6108580c(), new MfSParam[0])));
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon3 = this.certificateMetaData;
        if ((complexProductCommon3 instanceof GetComplexProductMetaDataUseCase.BondMetaData ? (GetComplexProductMetaDataUseCase.BondMetaData) complexProductCommon3 : null) != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15034xadad8601(), new MfSParam[0]), ((GetComplexProductMetaDataUseCase.BondMetaData) this.certificateMetaData).getNominalAmount().getFormatted(), null);
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon4 = this.certificateMetaData;
        GetComplexProductMetaDataUseCase.CertificateMetaData certificateMetaData2 = complexProductCommon4 instanceof GetComplexProductMetaDataUseCase.CertificateMetaData ? (GetComplexProductMetaDataUseCase.CertificateMetaData) complexProductCommon4 : null;
        if (certificateMetaData2 != null && (underlyingDescription = certificateMetaData2.getUnderlyingDescription()) != null) {
            if (underlyingDescription.length() <= 0) {
                underlyingDescription = null;
            }
            if (underlyingDescription != null) {
                addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15076getPortfolioAssetsInstrumentCertificateUnderlyingLabelJxLJQgU(), new MfSParam[0]), underlyingDescription, new Pair<>(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15078x20478f29(), new MfSParam[0]), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15077xf602b18a(), new MfSParam[0])));
            }
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon5 = this.certificateMetaData;
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = complexProductCommon5 instanceof GetComplexProductMetaDataUseCase.BondMetaData ? (GetComplexProductMetaDataUseCase.BondMetaData) complexProductCommon5 : null;
        if (bondMetaData != null && (dayCountConvention = bondMetaData.getDayCountConvention()) != null) {
            addEntryWith(createListBuilder, isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14999xa1780adb(), new MfSParam[0]), InstrumentUtils.INSTANCE.toDescription(dayCountConvention), null);
        }
        Unit unit = Unit.INSTANCE;
        return new ProductDetailSpecsViewHolderModel.Tab(m4toTextrcJrKQc, new Table.SectionModel(null, 0, CollectionsKt.build(createListBuilder), 2, null));
    }

    private final ProductDetailSpecsViewHolderModel.Tab createCostsTab() {
        GetComplexProductMetaDataUseCase.Meta<Float> structuringCost;
        String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16199getProductDetailGsTableSelectorCostsJxLJQgU(), new MfSParam[0]);
        List createListBuilder = CollectionsKt.createListBuilder();
        GetComplexProductMetaDataUseCase.Meta<Float> annualEquivalentCost = this.certificateMetaData.getAnnualEquivalentCost();
        if (annualEquivalentCost != null) {
            createListBuilder.add(new Table.SectionModel.LabelValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14996getPortfolioAssetsInstrumentCertificateCostLabelJxLJQgU(), new MfSParam[0]), annualEquivalentCost.getFormatted(), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16136getProductDetailGsTableContentCostDescriptionJxLJQgU(), new MfSParam[0]), null, 8, null));
        }
        GetComplexProductMetaDataUseCase.ComplexProductCommon complexProductCommon = this.certificateMetaData;
        GetComplexProductMetaDataUseCase.BondMetaData bondMetaData = complexProductCommon instanceof GetComplexProductMetaDataUseCase.BondMetaData ? (GetComplexProductMetaDataUseCase.BondMetaData) complexProductCommon : null;
        if (bondMetaData != null && (structuringCost = bondMetaData.getStructuringCost()) != null) {
            createListBuilder.add(new Table.SectionModel.LabelValue(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16195getProductDetailGsTableContentStructuredCostLabelJxLJQgU(), new MfSParam[0]), structuringCost.getFormatted(), isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16194getProductDetailGsTableContentStructuredCostDescriptionJxLJQgU(), new MfSParam[0]), null, 8, null));
        }
        final String keyInvestorInformationDocumentUrl = this.certificateMetaData.getKeyInvestorInformationDocumentUrl();
        if (keyInvestorInformationDocumentUrl != null) {
            createListBuilder.add(new Table.SectionModel.Link(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m15028getPortfolioAssetsInstrumentCertificateKeyDocumentLabelJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$$ExternalSyntheticLambda2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductDetailViewModel.createCostsTab$lambda$36$lambda$33$lambda$32(keyInvestorInformationDocumentUrl, view);
                }
            }));
        }
        final String productBrochureAndTargetMarketUrl = this.certificateMetaData.getProductBrochureAndTargetMarketUrl();
        if (productBrochureAndTargetMarketUrl != null) {
            createListBuilder.add(new Table.SectionModel.Link(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m14995getPortfolioAssetsInstrumentCertificateBrochureLabelJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.detail.ProductDetailViewModel$$ExternalSyntheticLambda3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ProductDetailViewModel.createCostsTab$lambda$36$lambda$35$lambda$34(productBrochureAndTargetMarketUrl, view);
                }
            }));
        }
        Unit unit = Unit.INSTANCE;
        return new ProductDetailSpecsViewHolderModel.Tab(m4toTextrcJrKQc, new Table.SectionModel(null, 0, CollectionsKt.build(createListBuilder), 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createCostsTab$lambda$36$lambda$33$lambda$32(String str, View view) {
        CommonUtils.INSTANCE.startActivityURL(view.getContext(), str, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createCostsTab$lambda$36$lambda$35$lambda$34(String str, View view) {
        CommonUtils.INSTANCE.startActivityURL(view.getContext(), str, true);
    }

    private final List<FeatureList.Item> getFeatures() {
        return new GetCertificateFeaturesUseCase().invoke(this.instrumentDetail);
    }

    @Override // com.moneyfarm.sections.certificates.detail.ProductDetailViewModelDelegate
    public void onClickTab(int position) {
        MutableStateFlow<ProductDetailSpecsViewHolderModel> mutableStateFlow = this.productSpecsStateFlow;
        while (true) {
            ProductDetailSpecsViewHolderModel value = mutableStateFlow.getValue();
            int i = position;
            if (mutableStateFlow.compareAndSet(value, ProductDetailSpecsViewHolderModel.copy$default(value, null, null, null, i, 7, null))) {
                return;
            } else {
                position = i;
            }
        }
    }

    @Override // com.moneyfarm.sections.certificates.detail.ProductDetailViewModelDelegate
    public void onClickBuy(UiCommonState.CtaAction.Purchase action) {
        Intrinsics.checkNotNullParameter(action, "action");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductDetailViewModel$onClickBuy$1$1(this, action, null), 3, null);
    }

    @Override // com.moneyfarm.sections.certificates.detail.ProductDetailViewModelDelegate
    public void handleSharedSideEffect(GsProductShareViewModel.SideEffect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!(effect instanceof GsProductShareViewModel.SideEffect.PromptPurchaseFlow)) {
            if (!(effect instanceof GsProductShareViewModel.SideEffect.PromptSellFlow) && !(effect instanceof GsProductShareViewModel.SideEffect.ProductsList)) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            GsRoute.ProductDetail.PortfolioStatus portfolioStatus = this.portfolioStatus;
            GsRoute.ProductDetail.PortfolioStatus.Available available = portfolioStatus instanceof GsRoute.ProductDetail.PortfolioStatus.Available ? (GsRoute.ProductDetail.PortfolioStatus.Available) portfolioStatus : null;
            if (available != null) {
                NavigationFlow.goToRoute$default(this.navigationFlow, new GsRoute.ProductPurchase(this.instrumentDetail, available.getPortfolioId()), null, 2, null);
            }
        }
    }

    /* compiled from: ProductDetailViewModel.kt */
    @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0016B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00032\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState;", "", "isPurchaseButtonEnabled", "", "isLoading", UrlHandler.ACTION, "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction;", "<init>", "(ZZLcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction;)V", "()Z", "getAction", "()Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction;", "component1", "component2", "component3", "copy", "equals", Request.JsonKeys.OTHER, "hashCode", "", "toString", "", "CtaAction", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* data */ class UiCommonState {
        public static final int $stable = 8;
        private final CtaAction action;
        private final boolean isLoading;
        private final boolean isPurchaseButtonEnabled;

        public UiCommonState() {
            this(false, false, null, 7, null);
        }

        public static /* synthetic */ UiCommonState copy$default(UiCommonState uiCommonState, boolean z, boolean z2, CtaAction ctaAction, int i, Object obj) {
            if ((i & 1) != 0) {
                z = uiCommonState.isPurchaseButtonEnabled;
            }
            if ((i & 2) != 0) {
                z2 = uiCommonState.isLoading;
            }
            if ((i & 4) != 0) {
                ctaAction = uiCommonState.action;
            }
            return uiCommonState.copy(z, z2, ctaAction);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getIsPurchaseButtonEnabled() {
            return this.isPurchaseButtonEnabled;
        }

        /* renamed from: component2, reason: from getter */
        public final boolean getIsLoading() {
            return this.isLoading;
        }

        /* renamed from: component3, reason: from getter */
        public final CtaAction getAction() {
            return this.action;
        }

        public final UiCommonState copy(boolean isPurchaseButtonEnabled, boolean isLoading, CtaAction action) {
            return new UiCommonState(isPurchaseButtonEnabled, isLoading, action);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UiCommonState)) {
                return false;
            }
            UiCommonState uiCommonState = (UiCommonState) other;
            return this.isPurchaseButtonEnabled == uiCommonState.isPurchaseButtonEnabled && this.isLoading == uiCommonState.isLoading && Intrinsics.areEqual(this.action, uiCommonState.action);
        }

        public int hashCode() {
            int hashCode = ((Boolean.hashCode(this.isPurchaseButtonEnabled) * 31) + Boolean.hashCode(this.isLoading)) * 31;
            CtaAction ctaAction = this.action;
            return hashCode + (ctaAction == null ? 0 : ctaAction.hashCode());
        }

        public String toString() {
            return "UiCommonState(isPurchaseButtonEnabled=" + this.isPurchaseButtonEnabled + ", isLoading=" + this.isLoading + ", action=" + this.action + ")";
        }

        public UiCommonState(boolean z, boolean z2, CtaAction ctaAction) {
            this.isPurchaseButtonEnabled = z;
            this.isLoading = z2;
            this.action = ctaAction;
        }

        public /* synthetic */ UiCommonState(boolean z, boolean z2, CtaAction ctaAction, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? true : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? null : ctaAction);
        }

        public final CtaAction getAction() {
            return this.action;
        }

        public final boolean isLoading() {
            return this.isLoading;
        }

        public final boolean isPurchaseButtonEnabled() {
            return this.isPurchaseButtonEnabled;
        }

        /* compiled from: ProductDetailViewModel.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\u0002\u0003\u0004\u0082\u0001\u0003\u0005\u0006\u0007¨\u0006\bÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction;", "", "Purchase", "ResumePortfolioApplication", "CreatePortfolio", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction$CreatePortfolio;", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction$Purchase;", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction$ResumePortfolioApplication;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public interface CtaAction {

            /* compiled from: ProductDetailViewModel.kt */
            @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction$Purchase;", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction;", "portfolioId", "", "<init>", "(Ljava/lang/String;)V", "getPortfolioId", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class Purchase implements CtaAction {
                public static final int $stable = 0;
                private final String portfolioId;

                public static /* synthetic */ Purchase copy$default(Purchase purchase, String str, int i, Object obj) {
                    if ((i & 1) != 0) {
                        str = purchase.portfolioId;
                    }
                    return purchase.copy(str);
                }

                /* renamed from: component1, reason: from getter */
                public final String getPortfolioId() {
                    return this.portfolioId;
                }

                public final Purchase copy(String portfolioId) {
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    return new Purchase(portfolioId);
                }

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    return (other instanceof Purchase) && Intrinsics.areEqual(this.portfolioId, ((Purchase) other).portfolioId);
                }

                public int hashCode() {
                    return this.portfolioId.hashCode();
                }

                public String toString() {
                    return "Purchase(portfolioId=" + this.portfolioId + ")";
                }

                public Purchase(String portfolioId) {
                    Intrinsics.checkNotNullParameter(portfolioId, "portfolioId");
                    this.portfolioId = portfolioId;
                }

                public final String getPortfolioId() {
                    return this.portfolioId;
                }
            }

            /* compiled from: ProductDetailViewModel.kt */
            @Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction$ResumePortfolioApplication;", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction;", "id", "", "constructor-impl", "(Ljava/lang/String;)Ljava/lang/String;", "getId", "()Ljava/lang/String;", "equals", "", Request.JsonKeys.OTHER, "", "equals-impl", "(Ljava/lang/String;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Ljava/lang/String;)I", "toString", "toString-impl", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @JvmInline
            /* loaded from: classes10.dex */
            public static final class ResumePortfolioApplication implements CtaAction {
                private final String id;

                /* renamed from: box-impl, reason: not valid java name */
                public static final /* synthetic */ ResumePortfolioApplication m18433boximpl(String str) {
                    return new ResumePortfolioApplication(str);
                }

                /* renamed from: constructor-impl, reason: not valid java name */
                public static String m18434constructorimpl(String id) {
                    Intrinsics.checkNotNullParameter(id, "id");
                    return id;
                }

                /* renamed from: equals-impl, reason: not valid java name */
                public static boolean m18435equalsimpl(String str, Object obj) {
                    return (obj instanceof ResumePortfolioApplication) && Intrinsics.areEqual(str, ((ResumePortfolioApplication) obj).m18439unboximpl());
                }

                /* renamed from: equals-impl0, reason: not valid java name */
                public static final boolean m18436equalsimpl0(String str, String str2) {
                    return Intrinsics.areEqual(str, str2);
                }

                /* renamed from: hashCode-impl, reason: not valid java name */
                public static int m18437hashCodeimpl(String str) {
                    return str.hashCode();
                }

                /* renamed from: toString-impl, reason: not valid java name */
                public static String m18438toStringimpl(String str) {
                    return "ResumePortfolioApplication(id=" + str + ")";
                }

                public boolean equals(Object obj) {
                    return m18435equalsimpl(this.id, obj);
                }

                public int hashCode() {
                    return m18437hashCodeimpl(this.id);
                }

                public String toString() {
                    return m18438toStringimpl(this.id);
                }

                /* renamed from: unbox-impl, reason: not valid java name */
                public final /* synthetic */ String m18439unboximpl() {
                    return this.id;
                }

                private /* synthetic */ ResumePortfolioApplication(String str) {
                    this.id = str;
                }

                public final String getId() {
                    return this.id;
                }
            }

            /* compiled from: ProductDetailViewModel.kt */
            @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction$CreatePortfolio;", "Lcom/moneyfarm/sections/certificates/detail/ProductDetailViewModel$UiCommonState$CtaAction;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* loaded from: classes10.dex */
            public static final /* data */ class CreatePortfolio implements CtaAction {
                public static final int $stable = 0;
                public static final CreatePortfolio INSTANCE = new CreatePortfolio();

                public boolean equals(Object other) {
                    if (this == other) {
                        return true;
                    }
                    if (!(other instanceof CreatePortfolio)) {
                        return false;
                    }
                    return true;
                }

                public int hashCode() {
                    return 302667044;
                }

                public String toString() {
                    return "CreatePortfolio";
                }

                private CreatePortfolio() {
                }
            }
        }
    }
}

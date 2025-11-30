package com.moneyfarm.sections.certificates.selection;

import android.os.Bundle;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import arrow.core.EitherKt;
import arrow.core.NonFatalOrThrowKt;
import arrow.core.raise.DefaultRaise;
import arrow.core.raise.Raise;
import arrow.core.raise.RaiseCancellationException;
import arrow.core.raise.RaiseKt;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import com.moneyfarm.domain.entities.portfolio.XoPortfolioEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.DetailedInstrumentEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.interactor.certificates.GetCertificatesListUseCase;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.certificates.GsRoute;
import com.moneyfarm.sections.certificates.selection.interactors.GetComplexProductMetaDataUseCase;
import com.moneyfarm.sections.certificates.selection.models.AbsProductSelectViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.GSProductCategoryTab;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionFaqListModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionHeaderViewHolderModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionTalkToConsultantModel;
import com.moneyfarm.sections.certificates.selection.models.ProductSelectionViewHolderModel;
import com.moneyfarm.sections.certificates.shared.GsProductDiscoveryUtils;
import com.moneyfarm.sections.certificates.shared.interactors.GetAdviceAndExecutionProductFaqListUseCase;
import com.moneyfarm.sections.dashboard.shared.models.UiModelTag;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductSelectionViewModel.kt */
@Metadata(d1 = {"\u0000Â\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 E2\u00020\u00012\u00020\u0002:\u0002EFB?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011J\u001c\u0010\u0017\u001a\u0010\u0012\u0004\u0012\u00020\u0019\u0012\u0006\u0012\u0004\u0018\u00010\u001a0\u0018H\u0082@¢\u0006\u0002\u0010\u001bJ\u0010\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202H\u0016J*\u00103\u001a\b\u0012\u0004\u0012\u00020!0 *\b\u0012\u0004\u0012\u0002040 2\u0006\u00101\u001a\u00020\u001f2\b\u00105\u001a\u0004\u0018\u00010\u001aH\u0002J\u001c\u00106\u001a\u0004\u0018\u0001072\u0006\u00108\u001a\u0002042\b\u00105\u001a\u0004\u0018\u00010\u001aH\u0002J+\u0010=\u001a\u000e\u0012\u0004\u0012\u00020?\u0012\u0004\u0012\u0002000>2\u0006\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020AH\u0002¢\u0006\u0004\bC\u0010DR\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0013X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R2\u0010\u001c\u001a&\u0012\"\u0012 \u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u001f\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u001ej\u0002`\"\u0018\u00010\u001d0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010#\u001a\u00020$8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&R\u001a\u0010'\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R \u0010*\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020,0 0+X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u00109\u001a\u0004\u0018\u00010:*\u0002048BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b;\u0010<¨\u0006G"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/ProductSelectionViewModel;", "Lcom/moneyfarm/MfViewModel;", "Lcom/moneyfarm/sections/certificates/selection/ProductSelectionViewModelDelegate;", "arguments", "Landroid/os/Bundle;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/certificates/GsRoute;", "getCertificatesListUseCase", "Lcom/moneyfarm/domain/interactor/certificates/GetCertificatesListUseCase;", "getComplexProductMetaDataUseCase", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;", "getAdviceAndExecutionProductFaqListUseCase", "Lcom/moneyfarm/sections/certificates/shared/interactors/GetAdviceAndExecutionProductFaqListUseCase;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Landroid/os/Bundle;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/interactor/certificates/GetCertificatesListUseCase;Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase;Lcom/moneyfarm/sections/certificates/shared/interactors/GetAdviceAndExecutionProductFaqListUseCase;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "portfolioId", "", "headerStateFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionHeaderViewHolderModel;", "getPortfolioStatus", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/sections/certificates/GsRoute$ProductDetail$PortfolioStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "certificatesFlow", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel;", "Lcom/moneyfarm/sections/certificates/selection/CertificatesCache;", "callTalkToConsultantViewHolderModel", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionTalkToConsultantModel;", "getCallTalkToConsultantViewHolderModel", "()Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionTalkToConsultantModel;", "certificatesStateFlow", "faqListStateFlow", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionFaqListModel;", "uiState", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/sections/certificates/selection/models/AbsProductSelectViewHolderModel;", "getUiState", "()Lkotlinx/coroutines/flow/Flow;", "setGSProductType", "", "type", "Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "filterAndMapByType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", GsRoute.PORTFOLIO_STATUS_KEY, "toModel", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct;", "instrument", "redemptionTypeContent", "Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$RedemptionTypeContent;", "getRedemptionTypeContent", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;)Lcom/moneyfarm/sections/certificates/selection/models/ProductSelectionViewHolderModel$ComplexProduct$RedemptionTypeContent;", "createOnClickModalInfo", "Lkotlin/Function1;", "Landroid/view/View;", "title", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "content", "createOnClickModalInfo-uZEu5bQ", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/jvm/functions/Function1;", "Companion", "OutcomeContent", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductSelectionViewModel extends MfViewModel implements ProductSelectionViewModelDelegate {
    private static final int NUMBER_OF_DUMMY_CERTIFICATES = 3;
    private final MutableStateFlow<LiveDataResult<Map<DetailedInstrumentEntity.InstrumentProductType, List<ProductSelectionViewHolderModel>>>> certificatesFlow;
    private final MutableStateFlow<List<ProductSelectionViewHolderModel>> certificatesStateFlow;
    private final MutableStateFlow<ProductSelectionFaqListModel> faqListStateFlow;
    private final GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase;
    private final GetCertificatesListUseCase getCertificatesListUseCase;
    private final GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase;
    private final MutableStateFlow<ProductSelectionHeaderViewHolderModel> headerStateFlow;
    private final NavigationFlow<GsRoute> navigationFlow;
    private final String portfolioId;
    private final Flow<List<AbsProductSelectViewHolderModel>> uiState;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProductSelectionViewModel.kt */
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void createOnClickModalInfo_uZEu5bQ$lambda$15$lambda$14(View view) {
    }

    public ProductSelectionViewModel(Bundle bundle, NavigationFlow<GsRoute> navigationFlow, GetCertificatesListUseCase getCertificatesListUseCase, GetComplexProductMetaDataUseCase getComplexProductMetaDataUseCase, GetAdviceAndExecutionProductFaqListUseCase getAdviceAndExecutionProductFaqListUseCase, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(getCertificatesListUseCase, "getCertificatesListUseCase");
        Intrinsics.checkNotNullParameter(getComplexProductMetaDataUseCase, "getComplexProductMetaDataUseCase");
        Intrinsics.checkNotNullParameter(getAdviceAndExecutionProductFaqListUseCase, "getAdviceAndExecutionProductFaqListUseCase");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.navigationFlow = navigationFlow;
        this.getCertificatesListUseCase = getCertificatesListUseCase;
        this.getComplexProductMetaDataUseCase = getComplexProductMetaDataUseCase;
        this.getAdviceAndExecutionProductFaqListUseCase = getAdviceAndExecutionProductFaqListUseCase;
        this.userDataSource = userDataSource;
        this.portfolioId = bundle != null ? bundle.getString("portfolioId") : null;
        MutableStateFlow<ProductSelectionHeaderViewHolderModel> MutableStateFlow = StateFlowKt.MutableStateFlow(new ProductSelectionHeaderViewHolderModel(null, null, 0, null, ViewHolderState.NOT_READY, false, 47, null));
        this.headerStateFlow = MutableStateFlow;
        MutableStateFlow<LiveDataResult<Map<DetailedInstrumentEntity.InstrumentProductType, List<ProductSelectionViewHolderModel>>>> MutableStateFlow2 = StateFlowKt.MutableStateFlow(null);
        this.certificatesFlow = MutableStateFlow2;
        MutableStateFlow<List<ProductSelectionViewHolderModel>> MutableStateFlow3 = StateFlowKt.MutableStateFlow(CollectionsKt.emptyList());
        this.certificatesStateFlow = MutableStateFlow3;
        MutableStateFlow<ProductSelectionFaqListModel> MutableStateFlow4 = StateFlowKt.MutableStateFlow(new ProductSelectionFaqListModel(ViewHolderState.NOT_READY, CollectionsKt.emptyList()));
        this.faqListStateFlow = MutableStateFlow4;
        final MutableStateFlow<List<ProductSelectionViewHolderModel>> mutableStateFlow = MutableStateFlow3;
        this.uiState = FlowKt.combine(MutableStateFlow, new Flow<List<? extends ProductSelectionViewHolderModel>>() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1$2", f = "ProductSelectionViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    int I$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(FlowCollector flowCollector) {
                    this.$this_unsafeFlow = flowCollector;
                }

                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    if (continuation instanceof AnonymousClass1) {
                        anonymousClass1 = (AnonymousClass1) continuation;
                        if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                            anonymousClass1.label -= Integer.MIN_VALUE;
                            Object obj2 = anonymousClass1.result;
                            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            i = anonymousClass1.label;
                            if (i != 0) {
                                ResultKt.throwOnFailure(obj2);
                                FlowCollector flowCollector = this.$this_unsafeFlow;
                                List sortedWith = CollectionsKt.sortedWith((List) obj, 
                                /*  JADX ERROR: Method code generation error
                                    jadx.core.utils.exceptions.CodegenException: Error generate insn: 0x0054: INVOKE (r2v6 'sortedWith' java.util.List) = 
                                      (wrap:java.util.List:0x0049: CHECK_CAST (java.util.List) (r6v0 'obj' java.lang.Object))
                                      (wrap:java.util.Comparator:0x004f: CONSTRUCTOR  A[MD:():void (m), WRAPPED] (LINE:52) call: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$uiState$lambda$8$$inlined$sortedByDescending$1.<init>():void type: CONSTRUCTOR)
                                     STATIC call: kotlin.collections.CollectionsKt.sortedWith(java.lang.Iterable, java.util.Comparator):java.util.List A[DECLARE_VAR, MD:<T>:(java.lang.Iterable<? extends T>, java.util.Comparator<? super T>):java.util.List<T> (m)] (LINE:52) in method: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1.2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object, file: classes10.dex
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:310)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:273)
                                    	at jadx.core.codegen.RegionGen.makeSimpleBlock(RegionGen.java:94)
                                    	at jadx.core.dex.nodes.IBlock.generate(IBlock.java:15)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:297)
                                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:276)
                                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:406)
                                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:335)
                                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:301)
                                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:184)
                                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1597)
                                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:261)
                                    Caused by: jadx.core.utils.exceptions.JadxRuntimeException: Expected class to be processed at this point, class: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$uiState$lambda$8$$inlined$sortedByDescending$1, state: NOT_LOADED
                                    	at jadx.core.dex.nodes.ClassNode.ensureProcessed(ClassNode.java:304)
                                    	at jadx.core.codegen.InsnGen.inlineAnonymousConstructor(InsnGen.java:781)
                                    	at jadx.core.codegen.InsnGen.makeConstructor(InsnGen.java:730)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:418)
                                    	at jadx.core.codegen.InsnGen.addWrappedArg(InsnGen.java:145)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:121)
                                    	at jadx.core.codegen.InsnGen.addArg(InsnGen.java:108)
                                    	at jadx.core.codegen.InsnGen.generateMethodArguments(InsnGen.java:1117)
                                    	at jadx.core.codegen.InsnGen.makeInvoke(InsnGen.java:884)
                                    	at jadx.core.codegen.InsnGen.makeInsnBody(InsnGen.java:422)
                                    	at jadx.core.codegen.InsnGen.makeInsn(InsnGen.java:303)
                                    	... 33 more
                                    */
                                /*
                                    this = this;
                                    boolean r0 = r7 instanceof com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                                    if (r0 == 0) goto L14
                                    r0 = r7
                                    com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1$2$1 r0 = (com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                                    int r1 = r0.label
                                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                                    r1 = r1 & r2
                                    if (r1 == 0) goto L14
                                    int r7 = r0.label
                                    int r7 = r7 - r2
                                    r0.label = r7
                                    goto L19
                                L14:
                                    com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1$2$1 r0 = new com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1$2$1
                                    r0.<init>(r7)
                                L19:
                                    java.lang.Object r7 = r0.result
                                    java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                                    int r2 = r0.label
                                    r3 = 1
                                    if (r2 == 0) goto L40
                                    if (r2 != r3) goto L38
                                    int r6 = r0.I$0
                                    java.lang.Object r6 = r0.L$3
                                    kotlinx.coroutines.flow.FlowCollector r6 = (kotlinx.coroutines.flow.FlowCollector) r6
                                    java.lang.Object r6 = r0.L$2
                                    java.lang.Object r6 = r0.L$1
                                    com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1$2$1 r6 = (com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r6
                                    java.lang.Object r6 = r0.L$0
                                    kotlin.ResultKt.throwOnFailure(r7)
                                    goto L7c
                                L38:
                                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                                    r6.<init>(r7)
                                    throw r6
                                L40:
                                    kotlin.ResultKt.throwOnFailure(r7)
                                    kotlinx.coroutines.flow.FlowCollector r7 = r5.$this_unsafeFlow
                                    r2 = r0
                                    kotlin.coroutines.Continuation r2 = (kotlin.coroutines.Continuation) r2
                                    r2 = r6
                                    java.util.List r2 = (java.util.List) r2
                                    java.lang.Iterable r2 = (java.lang.Iterable) r2
                                    com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$uiState$lambda$8$$inlined$sortedByDescending$1 r4 = new com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$uiState$lambda$8$$inlined$sortedByDescending$1
                                    r4.<init>()
                                    java.util.Comparator r4 = (java.util.Comparator) r4
                                    java.util.List r2 = kotlin.collections.CollectionsKt.sortedWith(r2, r4)
                                    java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                                    r0.L$0 = r4
                                    java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                                    r0.L$1 = r4
                                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                                    r0.L$2 = r6
                                    java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                                    r0.L$3 = r6
                                    r6 = 0
                                    r0.I$0 = r6
                                    r0.label = r3
                                    java.lang.Object r6 = r7.emit(r2, r0)
                                    if (r6 != r1) goto L7c
                                    return r1
                                L7c:
                                    kotlin.Unit r6 = kotlin.Unit.INSTANCE
                                    return r6
                                */
                                throw new UnsupportedOperationException("Method not decompiled: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                            }
                        }

                        @Override // kotlinx.coroutines.flow.Flow
                        public Object collect(FlowCollector<? super List<? extends ProductSelectionViewHolderModel>> flowCollector, Continuation continuation) {
                            Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                            return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
                        }
                    }, MutableStateFlow4, new ProductSelectionViewModel$uiState$2(this, null));
                    MutableStateFlow2.setValue(new LiveDataResult.Loading(false, null, 3, null));
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(bundle, this, null), 3, null);
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:16:0x01d8 A[Catch: all -> 0x0072, RaiseCancellationException -> 0x0075, TryCatch #4 {RaiseCancellationException -> 0x0075, all -> 0x0072, blocks: (B:13:0x0048, B:14:0x01d2, B:16:0x01d8, B:18:0x01e4, B:19:0x01fd, B:22:0x01f2, B:23:0x01f9, B:25:0x020e, B:26:0x0213, B:30:0x006d, B:31:0x0170, B:33:0x0176, B:35:0x0186, B:37:0x018c, B:39:0x0194, B:40:0x019a, B:43:0x01a2, B:46:0x01a7, B:47:0x01ac), top: B:7:0x0028 }] */
                /* JADX WARN: Removed duplicated region for block: B:23:0x01f9 A[Catch: all -> 0x0072, RaiseCancellationException -> 0x0075, TryCatch #4 {RaiseCancellationException -> 0x0075, all -> 0x0072, blocks: (B:13:0x0048, B:14:0x01d2, B:16:0x01d8, B:18:0x01e4, B:19:0x01fd, B:22:0x01f2, B:23:0x01f9, B:25:0x020e, B:26:0x0213, B:30:0x006d, B:31:0x0170, B:33:0x0176, B:35:0x0186, B:37:0x018c, B:39:0x0194, B:40:0x019a, B:43:0x01a2, B:46:0x01a7, B:47:0x01ac), top: B:7:0x0028 }] */
                /* JADX WARN: Removed duplicated region for block: B:33:0x0176 A[Catch: all -> 0x0072, RaiseCancellationException -> 0x0075, TryCatch #4 {RaiseCancellationException -> 0x0075, all -> 0x0072, blocks: (B:13:0x0048, B:14:0x01d2, B:16:0x01d8, B:18:0x01e4, B:19:0x01fd, B:22:0x01f2, B:23:0x01f9, B:25:0x020e, B:26:0x0213, B:30:0x006d, B:31:0x0170, B:33:0x0176, B:35:0x0186, B:37:0x018c, B:39:0x0194, B:40:0x019a, B:43:0x01a2, B:46:0x01a7, B:47:0x01ac), top: B:7:0x0028 }] */
                /* JADX WARN: Removed duplicated region for block: B:43:0x01a2 A[Catch: all -> 0x0072, RaiseCancellationException -> 0x0075, TryCatch #4 {RaiseCancellationException -> 0x0075, all -> 0x0072, blocks: (B:13:0x0048, B:14:0x01d2, B:16:0x01d8, B:18:0x01e4, B:19:0x01fd, B:22:0x01f2, B:23:0x01f9, B:25:0x020e, B:26:0x0213, B:30:0x006d, B:31:0x0170, B:33:0x0176, B:35:0x0186, B:37:0x018c, B:39:0x0194, B:40:0x019a, B:43:0x01a2, B:46:0x01a7, B:47:0x01ac), top: B:7:0x0028 }] */
                /* JADX WARN: Removed duplicated region for block: B:54:0x00d9 A[Catch: all -> 0x0214, RaiseCancellationException -> 0x021e, TryCatch #6 {RaiseCancellationException -> 0x021e, all -> 0x0214, blocks: (B:52:0x00d3, B:54:0x00d9, B:55:0x00e7, B:57:0x00ed, B:61:0x010a, B:63:0x010e, B:65:0x0114, B:67:0x011c, B:68:0x0122, B:69:0x012f, B:71:0x0145, B:75:0x01ad, B:82:0x012b, B:84:0x0139, B:85:0x013e, B:97:0x00ab, B:99:0x00b2), top: B:96:0x00ab }] */
                /* JADX WARN: Removed duplicated region for block: B:71:0x0145 A[Catch: all -> 0x0214, RaiseCancellationException -> 0x021e, TRY_LEAVE, TryCatch #6 {RaiseCancellationException -> 0x021e, all -> 0x0214, blocks: (B:52:0x00d3, B:54:0x00d9, B:55:0x00e7, B:57:0x00ed, B:61:0x010a, B:63:0x010e, B:65:0x0114, B:67:0x011c, B:68:0x0122, B:69:0x012f, B:71:0x0145, B:75:0x01ad, B:82:0x012b, B:84:0x0139, B:85:0x013e, B:97:0x00ab, B:99:0x00b2), top: B:96:0x00ab }] */
                /* JADX WARN: Removed duplicated region for block: B:75:0x01ad A[Catch: all -> 0x0214, RaiseCancellationException -> 0x021e, TRY_ENTER, TRY_LEAVE, TryCatch #6 {RaiseCancellationException -> 0x021e, all -> 0x0214, blocks: (B:52:0x00d3, B:54:0x00d9, B:55:0x00e7, B:57:0x00ed, B:61:0x010a, B:63:0x010e, B:65:0x0114, B:67:0x011c, B:68:0x0122, B:69:0x012f, B:71:0x0145, B:75:0x01ad, B:82:0x012b, B:84:0x0139, B:85:0x013e, B:97:0x00ab, B:99:0x00b2), top: B:96:0x00ab }] */
                /* JADX WARN: Removed duplicated region for block: B:82:0x012b A[Catch: all -> 0x0214, RaiseCancellationException -> 0x021e, TryCatch #6 {RaiseCancellationException -> 0x021e, all -> 0x0214, blocks: (B:52:0x00d3, B:54:0x00d9, B:55:0x00e7, B:57:0x00ed, B:61:0x010a, B:63:0x010e, B:65:0x0114, B:67:0x011c, B:68:0x0122, B:69:0x012f, B:71:0x0145, B:75:0x01ad, B:82:0x012b, B:84:0x0139, B:85:0x013e, B:97:0x00ab, B:99:0x00b2), top: B:96:0x00ab }] */
                /* JADX WARN: Removed duplicated region for block: B:95:0x00a2  */
                /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
                /* JADX WARN: Type inference failed for: r11v7, types: [arrow.core.raise.Raise] */
                /* JADX WARN: Type inference failed for: r12v7, types: [arrow.core.raise.Raise] */
                /* JADX WARN: Type inference failed for: r2v14 */
                /* JADX WARN: Type inference failed for: r2v15 */
                /* JADX WARN: Type inference failed for: r2v2, types: [kotlin.coroutines.Continuation, com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$getPortfolioStatus$1] */
                /* JADX WARN: Type inference failed for: r2v23 */
                /* JADX WARN: Type inference failed for: r2v24 */
                /* JADX WARN: Type inference failed for: r2v3, types: [arrow.core.raise.DefaultRaise] */
                /* JADX WARN: Type inference failed for: r2v4, types: [arrow.core.raise.DefaultRaise] */
                /* JADX WARN: Type inference failed for: r2v7 */
                /* JADX WARN: Type inference failed for: r2v8 */
                /* JADX WARN: Type inference failed for: r5v1, types: [com.moneyfarm.domain.datasource.UserDataSource] */
                /* JADX WARN: Type inference failed for: r6v1, types: [com.moneyfarm.domain.datasource.UserDataSource] */
                /* JADX WARN: Type inference failed for: r9v2, types: [com.moneyfarm.domain.datasource.UserDataSource] */
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object getPortfolioStatus(Continuation<? super Either<? extends MfErrorEntity, ? extends GsRoute.ProductDetail.PortfolioStatus>> continuation) {
                    ?? r2;
                    int i;
                    DefaultRaise defaultRaise;
                    int i2;
                    DefaultRaise defaultRaise2;
                    int i3;
                    int i4;
                    String str;
                    int i5;
                    DefaultRaise defaultRaise3;
                    DefaultRaise defaultRaise4;
                    int i6;
                    DefaultRaise defaultRaise5;
                    Raise raise;
                    Either.Right right;
                    Object obj;
                    List<AccountEntity.PortfolioPreview> portfolioPreviews;
                    AccountEntity.PortfolioPreview portfolioPreview;
                    Either.Right right2;
                    String applicationId;
                    try {
                        if (continuation instanceof ProductSelectionViewModel$getPortfolioStatus$1) {
                            ProductSelectionViewModel$getPortfolioStatus$1 productSelectionViewModel$getPortfolioStatus$1 = (ProductSelectionViewModel$getPortfolioStatus$1) continuation;
                            if ((productSelectionViewModel$getPortfolioStatus$1.label & Integer.MIN_VALUE) != 0) {
                                productSelectionViewModel$getPortfolioStatus$1.label -= Integer.MIN_VALUE;
                                r2 = productSelectionViewModel$getPortfolioStatus$1;
                                Object obj2 = r2.result;
                                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                i = r2.label;
                                if (i != 0) {
                                    ResultKt.throwOnFailure(obj2);
                                    i2 = 0;
                                    defaultRaise = new DefaultRaise(false);
                                    try {
                                        defaultRaise2 = defaultRaise;
                                        String str2 = this.portfolioId;
                                        if (str2 != null) {
                                            i3 = 0;
                                            i4 = 0;
                                            str = str2;
                                            i5 = 0;
                                            if (str == null) {
                                                ?? r5 = this.userDataSource;
                                                List listOf = CollectionsKt.listOf(ProductEntity.GiaAdviceAndExecution);
                                                r2.L$0 = defaultRaise;
                                                r2.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                                                r2.L$2 = defaultRaise2;
                                                r2.L$3 = SpillingKt.nullOutSpilledVariable(str);
                                                r2.I$0 = i2;
                                                r2.I$1 = i4;
                                                r2.I$2 = i5;
                                                r2.I$3 = i3;
                                                r2.label = 2;
                                                obj2 = r5.getActivePortfolioApplications(listOf, r2);
                                                if (obj2 != coroutine_suspended) {
                                                    defaultRaise5 = defaultRaise;
                                                    raise = defaultRaise2;
                                                    right2 = (Either) obj2;
                                                    if (!(right2 instanceof Either.Right)) {
                                                    }
                                                    GsRoute.ProductDetail.PortfolioStatus portfolioStatus = (GsRoute.ProductDetail.PortfolioStatus) raise.bind(right2);
                                                    defaultRaise5.complete();
                                                    return new Either.Right(portfolioStatus);
                                                }
                                            } else {
                                                ?? r6 = this.userDataSource;
                                                r2.L$0 = defaultRaise;
                                                r2.L$1 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                                                r2.L$2 = defaultRaise2;
                                                r2.L$3 = SpillingKt.nullOutSpilledVariable(str);
                                                r2.I$0 = i2;
                                                r2.I$1 = i4;
                                                r2.I$2 = i5;
                                                r2.I$3 = i3;
                                                r2.label = 3;
                                                obj2 = r6.getPortfolioDetail(str, r2);
                                                if (obj2 != coroutine_suspended) {
                                                    defaultRaise5 = defaultRaise;
                                                    raise = defaultRaise2;
                                                    right2 = (Either) obj2;
                                                    if (!(right2 instanceof Either.Right)) {
                                                    }
                                                    GsRoute.ProductDetail.PortfolioStatus portfolioStatus2 = (GsRoute.ProductDetail.PortfolioStatus) raise.bind(right2);
                                                    defaultRaise5.complete();
                                                    return new Either.Right(portfolioStatus2);
                                                }
                                            }
                                            return coroutine_suspended;
                                        }
                                        ?? r9 = this.userDataSource;
                                        r2.L$0 = defaultRaise;
                                        r2.L$1 = defaultRaise2;
                                        r2.L$2 = defaultRaise2;
                                        r2.I$0 = 0;
                                        r2.I$1 = 0;
                                        r2.I$2 = 0;
                                        r2.I$3 = 0;
                                        r2.label = 1;
                                        Object accounts = r9.getAccounts(r2);
                                        if (accounts == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                        i5 = 0;
                                        i4 = 0;
                                        defaultRaise3 = defaultRaise2;
                                        defaultRaise4 = defaultRaise3;
                                        i6 = 0;
                                        obj2 = accounts;
                                        i3 = 0;
                                    } catch (RaiseCancellationException e) {
                                        e = e;
                                        r2 = defaultRaise;
                                        r2.complete();
                                        return new Either.Left(RaiseKt.raisedOrRethrow(e, r2));
                                    } catch (Throwable th) {
                                        th = th;
                                        r2 = defaultRaise;
                                        r2.complete();
                                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                    }
                                } else {
                                    if (i != 1) {
                                        if (i == 2) {
                                            int i7 = r2.I$3;
                                            int i8 = r2.I$2;
                                            int i9 = r2.I$1;
                                            int i10 = r2.I$0;
                                            raise = (Raise) r2.L$2;
                                            defaultRaise5 = (DefaultRaise) r2.L$0;
                                            ResultKt.throwOnFailure(obj2);
                                            right2 = (Either) obj2;
                                            if (!(right2 instanceof Either.Right)) {
                                                PortfolioApplicationEntity portfolioApplicationEntity = (PortfolioApplicationEntity) CollectionsKt.firstOrNull((List) ((Either.Right) right2).getValue());
                                                String m18390constructorimpl = (portfolioApplicationEntity == null || (applicationId = portfolioApplicationEntity.getApplicationId()) == null) ? null : GsRoute.ProductDetail.PortfolioStatus.PendingApplication.m18390constructorimpl(applicationId);
                                                right2 = new Either.Right(m18390constructorimpl != null ? GsRoute.ProductDetail.PortfolioStatus.PendingApplication.m18389boximpl(m18390constructorimpl) : null);
                                            } else if (!(right2 instanceof Either.Left)) {
                                                throw new NoWhenBranchMatchedException();
                                            }
                                            GsRoute.ProductDetail.PortfolioStatus portfolioStatus22 = (GsRoute.ProductDetail.PortfolioStatus) raise.bind(right2);
                                            defaultRaise5.complete();
                                            return new Either.Right(portfolioStatus22);
                                        }
                                        if (i != 3) {
                                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                        }
                                        int i11 = r2.I$3;
                                        int i12 = r2.I$2;
                                        int i13 = r2.I$1;
                                        int i14 = r2.I$0;
                                        raise = (Raise) r2.L$2;
                                        defaultRaise5 = (DefaultRaise) r2.L$0;
                                        ResultKt.throwOnFailure(obj2);
                                        right2 = (Either) obj2;
                                        if (!(right2 instanceof Either.Right)) {
                                            PortfolioDefinition portfolioDefinition = (PortfolioDefinition) ((Either.Right) right2).getValue();
                                            right2 = portfolioDefinition instanceof XoPortfolioEntity ? EitherKt.right(new GsRoute.ProductDetail.PortfolioStatus.Available(portfolioDefinition.getId())) : EitherKt.left(MfErrorEntity.IncompatiblePortfolio.INSTANCE);
                                        } else if (!(right2 instanceof Either.Left)) {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                        GsRoute.ProductDetail.PortfolioStatus portfolioStatus222 = (GsRoute.ProductDetail.PortfolioStatus) raise.bind(right2);
                                        defaultRaise5.complete();
                                        return new Either.Right(portfolioStatus222);
                                    }
                                    int i15 = r2.I$3;
                                    int i16 = r2.I$2;
                                    int i17 = r2.I$1;
                                    int i18 = r2.I$0;
                                    ?? r11 = (Raise) r2.L$2;
                                    ?? r12 = (Raise) r2.L$1;
                                    DefaultRaise defaultRaise6 = (DefaultRaise) r2.L$0;
                                    try {
                                        ResultKt.throwOnFailure(obj2);
                                        i3 = i15;
                                        defaultRaise = defaultRaise6;
                                        defaultRaise4 = r12;
                                        defaultRaise3 = r11;
                                        i6 = i18;
                                        i4 = i17;
                                        i5 = i16;
                                    } catch (RaiseCancellationException e2) {
                                        e = e2;
                                        r2 = defaultRaise6;
                                        r2.complete();
                                        return new Either.Left(RaiseKt.raisedOrRethrow(e, r2));
                                    } catch (Throwable th2) {
                                        th = th2;
                                        r2 = defaultRaise6;
                                        r2.complete();
                                        throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                    }
                                }
                                right = (Either) obj2;
                                if (!(right instanceof Either.Right)) {
                                    Iterator it = ((List) ((Either.Right) right).getValue()).iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj = null;
                                            break;
                                        }
                                        obj = it.next();
                                        if (Intrinsics.areEqual(((AccountEntity) obj).getProduct().getId(), ProductEntity.GiaAdviceAndExecution.getKey())) {
                                            break;
                                        }
                                    }
                                    AccountEntity accountEntity = (AccountEntity) obj;
                                    right = new Either.Right((accountEntity == null || (portfolioPreviews = accountEntity.getPortfolioPreviews()) == null || (portfolioPreview = (AccountEntity.PortfolioPreview) CollectionsKt.firstOrNull((List) portfolioPreviews)) == null) ? null : portfolioPreview.getId());
                                } else if (!(right instanceof Either.Left)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                str = (String) defaultRaise3.bind(right);
                                i2 = i6;
                                defaultRaise2 = defaultRaise4;
                                if (str == null) {
                                }
                                return coroutine_suspended;
                            }
                        }
                        if (i != 0) {
                        }
                        right = (Either) obj2;
                        if (!(right instanceof Either.Right)) {
                        }
                        str = (String) defaultRaise3.bind(right);
                        i2 = i6;
                        defaultRaise2 = defaultRaise4;
                        if (str == null) {
                        }
                        return coroutine_suspended;
                    } catch (RaiseCancellationException e3) {
                        e = e3;
                    } catch (Throwable th3) {
                        th = th3;
                    }
                    r2 = new ProductSelectionViewModel$getPortfolioStatus$1(this, continuation);
                    Object obj22 = r2.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = r2.label;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final ProductSelectionTalkToConsultantModel getCallTalkToConsultantViewHolderModel() {
                    return new ProductSelectionTalkToConsultantModel(ViewHolderState.READY, new Function0() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            Unit _get_callTalkToConsultantViewHolderModel_$lambda$6;
                            _get_callTalkToConsultantViewHolderModel_$lambda$6 = ProductSelectionViewModel._get_callTalkToConsultantViewHolderModel_$lambda$6(ProductSelectionViewModel.this);
                            return _get_callTalkToConsultantViewHolderModel_$lambda$6;
                        }
                    });
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit _get_callTalkToConsultantViewHolderModel_$lambda$6(ProductSelectionViewModel productSelectionViewModel) {
                    productSelectionViewModel.getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteContactUs(null, null, null, false, 15, null));
                    return Unit.INSTANCE;
                }

                @Override // com.moneyfarm.sections.certificates.selection.ProductSelectionViewModelDelegate
                public Flow<List<AbsProductSelectViewHolderModel>> getUiState() {
                    return this.uiState;
                }

                /* compiled from: ProductSelectionViewModel.kt */
                @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$1", f = "ProductSelectionViewModel.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1}, l = {129, 130}, m = "invokeSuspend", n = {"launchInstrumentId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u244", "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductSelectionViewModel$1$1", "launchInstrumentId", "raise$iv$iv$iv", "$this$invokeSuspend_u24lambda_u244", GsRoute.PORTFOLIO_STATUS_KEY, "$i$f$either", "$i$f$_foldOrThrow", "$i$f$_fold", "$i$a$-either-ProductSelectionViewModel$1$1"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2", "L$3", "L$5", "I$0", "I$1", "I$2", "I$3"})
                /* renamed from: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$1, reason: invalid class name */
                /* loaded from: classes10.dex */
                static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                    final /* synthetic */ Bundle $arguments;
                    int I$0;
                    int I$1;
                    int I$2;
                    int I$3;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    int label;
                    final /* synthetic */ ProductSelectionViewModel this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    AnonymousClass1(Bundle bundle, ProductSelectionViewModel productSelectionViewModel, Continuation<? super AnonymousClass1> continuation) {
                        super(2, continuation);
                        this.$arguments = bundle;
                        this.this$0 = productSelectionViewModel;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                        return new AnonymousClass1(this.$arguments, this.this$0, continuation);
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                        return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                    }

                    /* JADX WARN: Can't wrap try/catch for region: R(7:1|(1:(1:(14:5|6|7|8|9|(4:11|(2:12|(2:14|(1:25)(2:19|20))(2:27|28))|21|(1:23))|29|(2:32|30)|33|34|35|(1:37)(2:41|(1:43)(2:44|45))|38|39)(2:52|53))(4:54|55|56|57))(7:73|(1:75)(1:84)|76|77|78|(1:80)|61)|58|59|(11:62|9|(0)|29|(1:30)|33|34|35|(0)(0)|38|39)|61|(1:(0))) */
                    /* JADX WARN: Code restructure failed: missing block: B:66:0x017f, code lost:
                    
                        r0 = e;
                     */
                    /* JADX WARN: Removed duplicated region for block: B:11:0x0100 A[Catch: all -> 0x0034, RaiseCancellationException -> 0x0037, TryCatch #7 {RaiseCancellationException -> 0x0037, all -> 0x0034, blocks: (B:7:0x002d, B:9:0x00f6, B:11:0x0100, B:12:0x0107, B:14:0x010d, B:17:0x011e, B:21:0x0128, B:23:0x012c, B:29:0x013b, B:30:0x015a, B:32:0x0160, B:34:0x0172), top: B:6:0x002d }] */
                    /* JADX WARN: Removed duplicated region for block: B:32:0x0160 A[Catch: all -> 0x0034, RaiseCancellationException -> 0x0037, LOOP:1: B:30:0x015a->B:32:0x0160, LOOP_END, TryCatch #7 {RaiseCancellationException -> 0x0037, all -> 0x0034, blocks: (B:7:0x002d, B:9:0x00f6, B:11:0x0100, B:12:0x0107, B:14:0x010d, B:17:0x011e, B:21:0x0128, B:23:0x012c, B:29:0x013b, B:30:0x015a, B:32:0x0160, B:34:0x0172), top: B:6:0x002d }] */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x01a3  */
                    /* JADX WARN: Removed duplicated region for block: B:41:0x01b3  */
                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object invokeSuspend(Object obj) {
                        DefaultRaise defaultRaise;
                        int i;
                        MutableStateFlow mutableStateFlow;
                        DefaultRaise defaultRaise2;
                        Object portfolioStatus;
                        String str;
                        ProductSelectionViewModel productSelectionViewModel;
                        int i2;
                        int i3;
                        int i4;
                        Raise raise;
                        DefaultRaise defaultRaise3;
                        Object invoke;
                        GsRoute.ProductDetail.PortfolioStatus portfolioStatus2;
                        Raise raise2;
                        ProductSelectionViewModel productSelectionViewModel2;
                        String str2;
                        Either left;
                        LiveDataResult failure;
                        Object obj2;
                        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int i5 = this.label;
                        if (i5 == 0) {
                            ResultKt.throwOnFailure(obj);
                            Bundle bundle = this.$arguments;
                            String string = bundle != null ? bundle.getString("instrumentId") : null;
                            MutableStateFlow mutableStateFlow2 = this.this$0.certificatesFlow;
                            ProductSelectionViewModel productSelectionViewModel3 = this.this$0;
                            i = 0;
                            defaultRaise = new DefaultRaise(false);
                            try {
                                try {
                                    defaultRaise2 = defaultRaise;
                                    this.L$0 = string;
                                    this.L$1 = productSelectionViewModel3;
                                    this.L$2 = defaultRaise;
                                    this.L$3 = defaultRaise2;
                                    this.L$4 = defaultRaise2;
                                    this.L$5 = mutableStateFlow2;
                                    this.I$0 = 0;
                                    this.I$1 = 0;
                                    this.I$2 = 0;
                                    this.I$3 = 0;
                                    this.label = 1;
                                    portfolioStatus = productSelectionViewModel3.getPortfolioStatus(this);
                                    if (portfolioStatus != coroutine_suspended) {
                                        str = string;
                                        mutableStateFlow = mutableStateFlow2;
                                        productSelectionViewModel = productSelectionViewModel3;
                                        i2 = 0;
                                        i3 = 0;
                                        i4 = 0;
                                        raise = defaultRaise2;
                                    }
                                    return coroutine_suspended;
                                } catch (Throwable th) {
                                    th = th;
                                    defaultRaise3 = defaultRaise;
                                    defaultRaise3.complete();
                                    throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                                }
                            } catch (RaiseCancellationException e) {
                                e = e;
                                mutableStateFlow = mutableStateFlow2;
                                defaultRaise3 = defaultRaise;
                                defaultRaise3.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise3));
                                if (!(left instanceof Either.Right)) {
                                }
                                mutableStateFlow.setValue(failure);
                                return Unit.INSTANCE;
                            }
                        }
                        if (i5 != 1) {
                            if (i5 != 2) {
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                            mutableStateFlow = (MutableStateFlow) this.L$6;
                            portfolioStatus2 = (GsRoute.ProductDetail.PortfolioStatus) this.L$5;
                            raise2 = (Raise) this.L$4;
                            defaultRaise3 = (DefaultRaise) this.L$2;
                            productSelectionViewModel2 = (ProductSelectionViewModel) this.L$1;
                            str2 = (String) this.L$0;
                            try {
                                ResultKt.throwOnFailure(obj);
                                invoke = obj;
                                List list = (List) raise2.bind((Either) invoke);
                                if (str2 != null) {
                                    Iterator it = list.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            obj2 = null;
                                            break;
                                        }
                                        obj2 = it.next();
                                        DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) obj2;
                                        if (Intrinsics.areEqual(detailedInstrumentEntity.getId(), str2) && ProductSelectionViewModel.INSTANCE.getCanBePurchased(detailedInstrumentEntity)) {
                                            break;
                                        }
                                    }
                                    DetailedInstrumentEntity detailedInstrumentEntity2 = (DetailedInstrumentEntity) obj2;
                                    if (detailedInstrumentEntity2 != null) {
                                        NavigationFlow.goToRoute$default(productSelectionViewModel2.navigationFlow, new GsRoute.ProductDetail(detailedInstrumentEntity2, portfolioStatus2), null, 2, null);
                                    }
                                }
                                EnumEntries<DetailedInstrumentEntity.InstrumentProductType> entries = DetailedInstrumentEntity.InstrumentProductType.getEntries();
                                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries, 10)), 16));
                                for (Object obj3 : entries) {
                                    linkedHashMap.put(obj3, productSelectionViewModel2.filterAndMapByType(list, (DetailedInstrumentEntity.InstrumentProductType) obj3, portfolioStatus2));
                                }
                                defaultRaise3.complete();
                                left = new Either.Right(linkedHashMap);
                            } catch (RaiseCancellationException e2) {
                                e = e2;
                                defaultRaise3.complete();
                                left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise3));
                                if (!(left instanceof Either.Right)) {
                                }
                                mutableStateFlow.setValue(failure);
                                return Unit.INSTANCE;
                            } catch (Throwable th2) {
                                th = th2;
                                defaultRaise3.complete();
                                throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                            }
                            if (!(left instanceof Either.Right)) {
                                failure = new LiveDataResult.Success((Map) ((Either.Right) left).getValue());
                            } else if (left instanceof Either.Left) {
                                failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) left).getValue());
                            } else {
                                throw new NoWhenBranchMatchedException();
                            }
                            mutableStateFlow.setValue(failure);
                            return Unit.INSTANCE;
                        }
                        int i6 = this.I$3;
                        int i7 = this.I$2;
                        int i8 = this.I$1;
                        int i9 = this.I$0;
                        MutableStateFlow mutableStateFlow3 = (MutableStateFlow) this.L$5;
                        Raise raise3 = (Raise) this.L$4;
                        defaultRaise2 = (Raise) this.L$3;
                        DefaultRaise defaultRaise4 = (DefaultRaise) this.L$2;
                        productSelectionViewModel = (ProductSelectionViewModel) this.L$1;
                        str = (String) this.L$0;
                        try {
                            ResultKt.throwOnFailure(obj);
                            raise = raise3;
                            i = i6;
                            mutableStateFlow = mutableStateFlow3;
                            defaultRaise = defaultRaise4;
                            i4 = i9;
                            i3 = i8;
                            i2 = i7;
                            portfolioStatus = obj;
                        } catch (RaiseCancellationException e3) {
                            e = e3;
                            mutableStateFlow = mutableStateFlow3;
                            defaultRaise3 = defaultRaise4;
                            defaultRaise3.complete();
                            left = new Either.Left(RaiseKt.raisedOrRethrow(e, defaultRaise3));
                            if (!(left instanceof Either.Right)) {
                            }
                            mutableStateFlow.setValue(failure);
                            return Unit.INSTANCE;
                        } catch (Throwable th3) {
                            th = th3;
                            defaultRaise3 = defaultRaise4;
                            defaultRaise3.complete();
                            throw NonFatalOrThrowKt.nonFatalOrThrow(th);
                        }
                        GsRoute.ProductDetail.PortfolioStatus portfolioStatus3 = (GsRoute.ProductDetail.PortfolioStatus) raise.bind((Either) portfolioStatus);
                        GetCertificatesListUseCase getCertificatesListUseCase = productSelectionViewModel.getCertificatesListUseCase;
                        String key = ProductEntity.GiaAdviceAndExecution.getKey();
                        this.L$0 = str;
                        this.L$1 = productSelectionViewModel;
                        this.L$2 = defaultRaise;
                        this.L$3 = SpillingKt.nullOutSpilledVariable(defaultRaise2);
                        this.L$4 = defaultRaise2;
                        this.L$5 = portfolioStatus3;
                        this.L$6 = mutableStateFlow;
                        this.I$0 = i4;
                        this.I$1 = i3;
                        this.I$2 = i2;
                        this.I$3 = i;
                        this.label = 2;
                        invoke = getCertificatesListUseCase.invoke(key, this);
                        if (invoke != coroutine_suspended) {
                            portfolioStatus2 = portfolioStatus3;
                            defaultRaise3 = defaultRaise;
                            raise2 = defaultRaise2;
                            productSelectionViewModel2 = productSelectionViewModel;
                            str2 = str;
                            List list2 = (List) raise2.bind((Either) invoke);
                            if (str2 != null) {
                            }
                            EnumEntries<DetailedInstrumentEntity.InstrumentProductType> entries2 = DetailedInstrumentEntity.InstrumentProductType.getEntries();
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(entries2, 10)), 16));
                            while (r4.hasNext()) {
                            }
                            defaultRaise3.complete();
                            left = new Either.Right(linkedHashMap2);
                            if (!(left instanceof Either.Right)) {
                            }
                            mutableStateFlow.setValue(failure);
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    }
                }

                @Override // com.moneyfarm.sections.certificates.selection.ProductSelectionViewModelDelegate
                public void setGSProductType(GSProductCategoryTab type) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    DetailedInstrumentEntity.InstrumentProductType certificateType = INSTANCE.toCertificateType(type);
                    ProductSelectionViewModel productSelectionViewModel = this;
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(productSelectionViewModel), null, null, new ProductSelectionViewModel$setGSProductType$1(type, this, certificateType, null), 3, null);
                    BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(productSelectionViewModel), null, null, new ProductSelectionViewModel$setGSProductType$2(this, certificateType, null), 3, null);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public final List<ProductSelectionViewHolderModel> filterAndMapByType(List<DetailedInstrumentEntity> list, DetailedInstrumentEntity.InstrumentProductType instrumentProductType, GsRoute.ProductDetail.PortfolioStatus portfolioStatus) {
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : list) {
                        DetailedInstrumentEntity detailedInstrumentEntity = (DetailedInstrumentEntity) obj;
                        DetailedInstrumentEntity.Detail details = detailedInstrumentEntity.getDetails();
                        DetailedInstrumentEntity.Detail.Certificate certificate = details instanceof DetailedInstrumentEntity.Detail.Certificate ? (DetailedInstrumentEntity.Detail.Certificate) details : null;
                        if ((certificate != null ? certificate.getCertificateType() : null) != instrumentProductType) {
                            DetailedInstrumentEntity.Detail details2 = detailedInstrumentEntity.getDetails();
                            DetailedInstrumentEntity.Detail.Bond bond = details2 instanceof DetailedInstrumentEntity.Detail.Bond ? (DetailedInstrumentEntity.Detail.Bond) details2 : null;
                            if ((bond != null ? bond.getProductType() : null) == instrumentProductType) {
                            }
                        }
                        arrayList.add(obj);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ProductSelectionViewHolderModel.ComplexProduct model = toModel((DetailedInstrumentEntity) it.next(), portfolioStatus);
                        if (model != null) {
                            arrayList2.add(model);
                        }
                    }
                    ArrayList arrayList3 = arrayList2;
                    ArrayList arrayList4 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList3, 10));
                    Iterator it2 = arrayList3.iterator();
                    while (it2.hasNext()) {
                        arrayList4.add(new ProductSelectionViewHolderModel(ViewHolderState.READY, (ProductSelectionViewHolderModel.ComplexProduct) it2.next()));
                    }
                    return arrayList4;
                }

                private final ProductSelectionViewHolderModel.ComplexProduct toModel(final DetailedInstrumentEntity instrument, final GsRoute.ProductDetail.PortfolioStatus portfolioStatus) {
                    GetComplexProductMetaDataUseCase.ComplexProductCommon invoke;
                    GetComplexProductMetaDataUseCase.Meta<Date> reserveByDate;
                    ProductSelectionViewHolderModel.ComplexProduct.CapitalProtectionType.None none;
                    OutcomeContent contentLabels;
                    if ((!(instrument.getDetails() instanceof DetailedInstrumentEntity.Detail.Certificate) && !(instrument.getDetails() instanceof DetailedInstrumentEntity.Detail.Bond)) || (reserveByDate = (invoke = this.getComplexProductMetaDataUseCase.invoke(instrument)).getReserveByDate()) == null) {
                        return null;
                    }
                    String id = invoke.getId();
                    String isin = invoke.getIsin();
                    List<UiModelTag> commonTags = GsProductDiscoveryUtils.INSTANCE.commonTags(instrument);
                    String name = invoke.getName();
                    String description = invoke.getDescription();
                    GetComplexProductMetaDataUseCase.OutcomeType outcome = invoke.getOutcome();
                    ProductSelectionViewHolderModel.ComplexProduct.ReturnsValue returnsValue = (outcome == null || (contentLabels = INSTANCE.toContentLabels(outcome)) == null) ? null : new ProductSelectionViewHolderModel.ComplexProduct.ReturnsValue(contentLabels.getLabel(), m18445createOnClickModalInfouZEu5bQ(contentLabels.getModalTitle(), contentLabels.getModalContent()));
                    GetComplexProductMetaDataUseCase.Meta<Float> protectionLevel = invoke.getProtectionLevel();
                    if (Intrinsics.areEqual(protectionLevel != null ? protectionLevel.getRaw() : null, 1.0f)) {
                        none = new ProductSelectionViewHolderModel.ComplexProduct.CapitalProtectionType.Protected(1.0f);
                    } else {
                        none = ProductSelectionViewHolderModel.ComplexProduct.CapitalProtectionType.None.INSTANCE;
                    }
                    return new ProductSelectionViewHolderModel.ComplexProduct(id, isin, commonTags, name, description, returnsValue, none, getRedemptionTypeContent(instrument), MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16784getProductSelectionGsCardReserveByJxLJQgU(), new MfSParam(MfSParam.Key.Date.INSTANCE, reserveByDate.getFormatted())), reserveByDate.getRaw(), INSTANCE.getCanBePurchased(instrument) ? new Function1() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit model$lambda$13;
                            model$lambda$13 = ProductSelectionViewModel.toModel$lambda$13(ProductSelectionViewModel.this, instrument, portfolioStatus, (View) obj);
                            return model$lambda$13;
                        }
                    } : null);
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit toModel$lambda$13(ProductSelectionViewModel productSelectionViewModel, DetailedInstrumentEntity detailedInstrumentEntity, GsRoute.ProductDetail.PortfolioStatus portfolioStatus, View it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    NavigationFlow.goToRoute$default(productSelectionViewModel.navigationFlow, new GsRoute.ProductDetail(detailedInstrumentEntity, portfolioStatus), null, 2, null);
                    return Unit.INSTANCE;
                }

                private final ProductSelectionViewHolderModel.ComplexProduct.RedemptionTypeContent getRedemptionTypeContent(DetailedInstrumentEntity detailedInstrumentEntity) {
                    DetailedInstrumentEntity.RedemptionType redemptionType;
                    DetailedInstrumentEntity.Detail details = detailedInstrumentEntity.getDetails();
                    if (details instanceof DetailedInstrumentEntity.Detail.Bond) {
                        redemptionType = ((DetailedInstrumentEntity.Detail.Bond) details).getRedemptionType();
                    } else {
                        redemptionType = details instanceof DetailedInstrumentEntity.Detail.Certificate ? ((DetailedInstrumentEntity.Detail.Certificate) details).getRedemptionType() : null;
                    }
                    int i = redemptionType == null ? -1 : WhenMappings.$EnumSwitchMapping$0[redemptionType.ordinal()];
                    if (i == 1) {
                        return new ProductSelectionViewHolderModel.ComplexProduct.RedemptionTypeContent(MfSSmithersKey.INSTANCE.m16783getProductSelectionGsCardRedemptionTypeValueMaturityJxLJQgU(), m18445createOnClickModalInfouZEu5bQ(MfSSmithersKey.INSTANCE.m16781xda477494(), MfSSmithersKey.INSTANCE.m16780x2f9ee835()), null);
                    }
                    if (i == 2 || i == 3) {
                        return new ProductSelectionViewHolderModel.ComplexProduct.RedemptionTypeContent(MfSSmithersKey.INSTANCE.m16782getProductSelectionGsCardRedemptionTypeValueCallableJxLJQgU(), m18445createOnClickModalInfouZEu5bQ(MfSSmithersKey.INSTANCE.m16779xb65facd(), MfSSmithersKey.INSTANCE.m16778x9334c42e()), null);
                    }
                    return null;
                }

                /* renamed from: createOnClickModalInfo-uZEu5bQ, reason: not valid java name */
                private final Function1<View, Unit> m18445createOnClickModalInfouZEu5bQ(final String title, final String content) {
                    return new Function1() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            Unit createOnClickModalInfo_uZEu5bQ$lambda$15;
                            createOnClickModalInfo_uZEu5bQ$lambda$15 = ProductSelectionViewModel.createOnClickModalInfo_uZEu5bQ$lambda$15(ProductSelectionViewModel.this, title, content, (View) obj);
                            return createOnClickModalInfo_uZEu5bQ$lambda$15;
                        }
                    };
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit createOnClickModalInfo_uZEu5bQ$lambda$15(ProductSelectionViewModel productSelectionViewModel, String str, String str2, View it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    productSelectionViewModel.showBottomSheet(new MfViewModel.BottomSheetUI(MfS.INSTANCE.m12700smithersCeaDx_A(str, new MfSParam[0]), MfS.INSTANCE.m12700smithersCeaDx_A(str2, new MfSParam[0]), new MfViewModel.BottomSheetCtaUI(MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13898getGenericCtaCloseJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.certificates.selection.ProductSelectionViewModel$$ExternalSyntheticLambda0
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            ProductSelectionViewModel.createOnClickModalInfo_uZEu5bQ$lambda$15$lambda$14(view);
                        }
                    }, null, 4, null), null, 0, HugeIcons.INSTANCE.getIcon("information-circle"), null, null, 200, null));
                    return Unit.INSTANCE;
                }

                /* compiled from: ProductSelectionViewModel.kt */
                @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u000b\u001a\u00020\f*\u00020\rH\u0002J\f\u0010\u000e\u001a\u00020\u000f*\u00020\u0010H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\u00020\u0007*\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/ProductSelectionViewModel$Companion;", "", "<init>", "()V", "NUMBER_OF_DUMMY_CERTIFICATES", "", "canBePurchased", "", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;", "getCanBePurchased", "(Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity;)Z", "toCertificateType", "Lcom/moneyfarm/domain/entities/portfolioInstrument/DetailedInstrumentEntity$InstrumentProductType;", "Lcom/moneyfarm/sections/certificates/selection/models/GSProductCategoryTab;", "toContentLabels", "Lcom/moneyfarm/sections/certificates/selection/ProductSelectionViewModel$OutcomeContent;", "Lcom/moneyfarm/sections/certificates/selection/interactors/GetComplexProductMetaDataUseCase$OutcomeType;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final class Companion {

                    /* compiled from: ProductSelectionViewModel.kt */
                    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                    /* loaded from: classes10.dex */
                    public static final /* synthetic */ class WhenMappings {
                        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

                        static {
                            int[] iArr = new int[GSProductCategoryTab.values().length];
                            try {
                                iArr[GSProductCategoryTab.INCOME.ordinal()] = 1;
                            } catch (NoSuchFieldError unused) {
                            }
                            try {
                                iArr[GSProductCategoryTab.GROWTH.ordinal()] = 2;
                            } catch (NoSuchFieldError unused2) {
                            }
                            $EnumSwitchMapping$0 = iArr;
                        }
                    }

                    public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                        this();
                    }

                    private Companion() {
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final boolean getCanBePurchased(DetailedInstrumentEntity detailedInstrumentEntity) {
                        return detailedInstrumentEntity.getPrice() != null;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final DetailedInstrumentEntity.InstrumentProductType toCertificateType(GSProductCategoryTab gSProductCategoryTab) {
                        int i = WhenMappings.$EnumSwitchMapping$0[gSProductCategoryTab.ordinal()];
                        if (i == 1) {
                            return DetailedInstrumentEntity.InstrumentProductType.INCOME;
                        }
                        if (i != 2) {
                            throw new NoWhenBranchMatchedException();
                        }
                        return DetailedInstrumentEntity.InstrumentProductType.GROWTH;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public final OutcomeContent toContentLabels(GetComplexProductMetaDataUseCase.OutcomeType outcomeType) {
                        String m12700smithersCeaDx_A;
                        String m16776xf910c9c6;
                        String m16775xc167b8e7;
                        if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.InterestRate) {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16762getProductSelectionGsCardInterestRateJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.InterestRate) outcomeType).getFormattedPercentage()));
                            m16776xf910c9c6 = MfSSmithersKey.INSTANCE.m16767getProductSelectionGsCardInterestRateModalTitleJxLJQgU();
                            m16775xc167b8e7 = MfSSmithersKey.INSTANCE.m16766getProductSelectionGsCardInterestRateModalContentJxLJQgU();
                        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom) {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16763getProductSelectionGsCardInterestRateFromJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.InterestRateFrom) outcomeType).getFormattedPercentage()));
                            m16776xf910c9c6 = MfSSmithersKey.INSTANCE.m16765getProductSelectionGsCardInterestRateFromModalTitleJxLJQgU();
                            m16775xc167b8e7 = MfSSmithersKey.INSTANCE.m16764getProductSelectionGsCardInterestRateFromModalContentJxLJQgU();
                        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.PotentialCoupon) {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16768getProductSelectionGsCardPotentialCouponJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.PotentialCoupon) outcomeType).getFormattedPercentage()));
                            m16776xf910c9c6 = MfSSmithersKey.INSTANCE.m16770getProductSelectionGsCardPotentialCouponModalTitleJxLJQgU();
                            m16775xc167b8e7 = MfSSmithersKey.INSTANCE.m16769getProductSelectionGsCardPotentialCouponModalContentJxLJQgU();
                        } else if (outcomeType instanceof GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnCapped) {
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16771getProductSelectionGsCardPotentialReturnCappedJxLJQgU(), new MfSParam(MfSParam.Key.Percentage.INSTANCE, ((GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnCapped) outcomeType).getFormattedPercentage()));
                            m16776xf910c9c6 = MfSSmithersKey.INSTANCE.m16773getProductSelectionGsCardPotentialReturnCappedModalTitleJxLJQgU();
                            m16775xc167b8e7 = MfSSmithersKey.INSTANCE.m16772xddef8b4e();
                        } else {
                            if (!Intrinsics.areEqual(outcomeType, GetComplexProductMetaDataUseCase.OutcomeType.PotentialReturnUncapped.INSTANCE)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            m12700smithersCeaDx_A = MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m16774getProductSelectionGsCardPotentialReturnUncappedJxLJQgU(), new MfSParam[0]);
                            m16776xf910c9c6 = MfSSmithersKey.INSTANCE.m16776xf910c9c6();
                            m16775xc167b8e7 = MfSSmithersKey.INSTANCE.m16775xc167b8e7();
                        }
                        return new OutcomeContent(m12700smithersCeaDx_A, m16776xf910c9c6, m16775xc167b8e7, null);
                    }
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* compiled from: ProductSelectionViewModel.kt */
                @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0006\u001a\u00020\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\r\u0010\n¨\u0006\u000e"}, d2 = {"Lcom/moneyfarm/sections/certificates/selection/ProductSelectionViewModel$OutcomeContent;", "", "label", "", "modalTitle", "Lcom/moneyfarm/i18n/MfSSmithersKey;", "modalContent", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getLabel", "()Ljava/lang/String;", "getModalTitle-JxLJQgU", "Ljava/lang/String;", "getModalContent-JxLJQgU", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* loaded from: classes10.dex */
                public static final class OutcomeContent {
                    private final String label;
                    private final String modalContent;
                    private final String modalTitle;

                    public /* synthetic */ OutcomeContent(String str, String str2, String str3, DefaultConstructorMarker defaultConstructorMarker) {
                        this(str, str2, str3);
                    }

                    private OutcomeContent(String label, String modalTitle, String modalContent) {
                        Intrinsics.checkNotNullParameter(label, "label");
                        Intrinsics.checkNotNullParameter(modalTitle, "modalTitle");
                        Intrinsics.checkNotNullParameter(modalContent, "modalContent");
                        this.label = label;
                        this.modalTitle = modalTitle;
                        this.modalContent = modalContent;
                    }

                    public final String getLabel() {
                        return this.label;
                    }

                    /* renamed from: getModalContent-JxLJQgU, reason: not valid java name and from getter */
                    public final String getModalContent() {
                        return this.modalContent;
                    }

                    /* renamed from: getModalTitle-JxLJQgU, reason: not valid java name and from getter */
                    public final String getModalTitle() {
                        return this.modalTitle;
                    }
                }
            }

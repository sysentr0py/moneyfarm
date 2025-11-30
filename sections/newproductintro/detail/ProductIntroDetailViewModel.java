package com.moneyfarm.sections.newproductintro.detail;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelKt;
import arrow.core.Either;
import com.adjust.sdk.Constants;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.lifeinsurance.LifeInsuranceLegalRequirementsEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.domain.repository.LifeInsuranceRepository;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import com.salesforce.marketingcloud.UrlHandler;
import io.sentry.protocol.Request;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(d1 = {"\u0000Æ\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 M2\u00020\u0001:\u0002LMBU\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014¢\u0006\u0004\b\u0015\u0010\u0016Jd\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-26\u0010.\u001a2\u0012\u0013\u0012\u001100¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(3\u0012\u0013\u0012\u001100¢\u0006\f\b1\u0012\b\b2\u0012\u0004\b\b(4\u0012\u0004\u0012\u00020\u001c0/2\f\u00105\u001a\b\u0012\u0004\u0012\u00020706J\u0010\u00108\u001a\u00020\u001c2\u0006\u00109\u001a\u00020:H\u0002J&\u0010;\u001a\u00020-2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020-H\u0002J.\u0010B\u001a\u0004\u0018\u00010C2\f\u0010<\u001a\b\u0012\u0004\u0012\u00020>0=2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020-H\u0082@¢\u0006\u0002\u0010DJ*\u0010E\u001a\u00020\u001c2\u0006\u00109\u001a\u00020:2\u0006\u0010(\u001a\u00020)2\b\u0010F\u001a\u0004\u0018\u00010C2\u0006\u0010;\u001a\u00020-H\u0007J\u0016\u0010G\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020)H\u0082@¢\u0006\u0002\u0010HJ\u0010\u0010I\u001a\u00020\u001c2\u0006\u0010J\u001a\u00020KH\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0017\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010!R\u0016\u0010\"\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u001f0\u001eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0019\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00190$¢\u0006\b\n\u0000\u001a\u0004\b%\u0010&¨\u0006N"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel;", "Lcom/moneyfarm/sections/newproductintro/AbsProductIntroViewModel;", "appRouter", "Lcom/moneyfarm/ds/delegators/AppRouter;", "navigationFlow", "Lcom/moneyfarm/navigation/routing/NavigationFlow;", "Lcom/moneyfarm/sections/newproductintro/ProductIntroRoute;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "datamanager", "Lcom/moneyfarm/core/Datamanager;", "getManagementFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetCustomManagementFeesUseCase;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "lifeInsuranceRepository", "Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;", "productIntroXOCollectionUIFlowProducer", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroXOCollectionUIFlowProducer;", "<init>", "(Lcom/moneyfarm/ds/delegators/AppRouter;Lcom/moneyfarm/navigation/routing/NavigationFlow;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/core/Datamanager;Lcom/moneyfarm/core/interactors/fees/GetCustomManagementFeesUseCase;Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;Lcom/moneyfarm/domain/repository/LifeInsuranceRepository;Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroXOCollectionUIFlowProducer;)V", "baseProductIntroFlow", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro;", "collectionReloadFlow", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "", "baseCollectionSectionFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/sections/newproductintro/detail/data/ProductIntro$InstrumentsCollection;", "getBaseCollectionSectionFlow", "()Lkotlinx/coroutines/flow/Flow;", "enrichedCollectionSectionFlow", "productIntroFlow", "Lkotlinx/coroutines/flow/StateFlow;", "getProductIntroFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "renderInfo", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "lifecycleOwner", "Landroidx/lifecycle/LifecycleOwner;", "forceApplicationCreation", "", "onShowInfo", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "title", "text", "feesObserver", "Landroidx/lifecycle/Observer;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "navigateToLifeInsuranceConsent", "context", "Landroid/content/Context;", "canBeCreated", ECommerceParamNames.PRODUCTS, "", "Lcom/moneyfarm/domain/entities/products/ProductsEntity$Product;", "product", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "accountErrors", "mustBePatched", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "(Ljava/util/List;Lcom/moneyfarm/domain/entities/product/ProductEntity;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "transferPortfolio", "patchApplication", "createPortfolioApplication", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onAction", UrlHandler.ACTION, "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "Action", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel extends AbsProductIntroViewModel {
    private final MutableStateFlow<ProductIntro> baseProductIntroFlow;
    private final MutableSharedFlow<Unit> collectionReloadFlow;
    private final Datamanager datamanager;
    private final Flow<ProductIntro.InstrumentsCollection> enrichedCollectionSectionFlow;
    private final GetCustomManagementFeesUseCase getManagementFeesUseCase;
    private final GetStaticFeesUseCase getStaticFeesUseCase;
    private final LifeInsuranceRepository lifeInsuranceRepository;
    private final StateFlow<ProductIntro> productIntroFlow;
    private final ProductIntroXOCollectionUIFlowProducer productIntroXOCollectionUIFlowProducer;
    private final Trackers trackers;
    private static final Companion Companion = new Companion(null);
    public static final int $stable = 8;

    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductEntity.values().length];
            try {
                iArr[ProductEntity.JisaDiscretionary.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductIntroDetailViewModel(AppRouter appRouter, NavigationFlow<ProductIntroRoute> navigationFlow, UserDataSource userDataSource, Trackers trackers, Datamanager datamanager, GetCustomManagementFeesUseCase getManagementFeesUseCase, GetStaticFeesUseCase getStaticFeesUseCase, LifeInsuranceRepository lifeInsuranceRepository, ProductIntroXOCollectionUIFlowProducer productIntroXOCollectionUIFlowProducer) {
        super(appRouter, navigationFlow, userDataSource, trackers);
        Intrinsics.checkNotNullParameter(appRouter, "appRouter");
        Intrinsics.checkNotNullParameter(navigationFlow, "navigationFlow");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(datamanager, "datamanager");
        Intrinsics.checkNotNullParameter(getManagementFeesUseCase, "getManagementFeesUseCase");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        Intrinsics.checkNotNullParameter(lifeInsuranceRepository, "lifeInsuranceRepository");
        Intrinsics.checkNotNullParameter(productIntroXOCollectionUIFlowProducer, "productIntroXOCollectionUIFlowProducer");
        this.trackers = trackers;
        this.datamanager = datamanager;
        this.getManagementFeesUseCase = getManagementFeesUseCase;
        this.getStaticFeesUseCase = getStaticFeesUseCase;
        this.lifeInsuranceRepository = lifeInsuranceRepository;
        this.productIntroXOCollectionUIFlowProducer = productIntroXOCollectionUIFlowProducer;
        MutableStateFlow<ProductIntro> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.baseProductIntroFlow = MutableStateFlow;
        MutableSharedFlow<Unit> MutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 1, BufferOverflow.DROP_OLDEST, 1, null);
        this.collectionReloadFlow = MutableSharedFlow$default;
        Flow<ProductIntro.InstrumentsCollection> combineTransform = FlowKt.combineTransform(getBaseCollectionSectionFlow(), FlowKt.onStart(MutableSharedFlow$default, new ProductIntroDetailViewModel$enrichedCollectionSectionFlow$1(null)), new ProductIntroDetailViewModel$enrichedCollectionSectionFlow$2(this, null));
        this.enrichedCollectionSectionFlow = combineTransform;
        this.productIntroFlow = FlowKt.stateIn(FlowKt.combine(combineTransform, MutableStateFlow, new ProductIntroDetailViewModel$productIntroFlow$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getLazily(), null);
    }

    private final Flow<ProductIntro.InstrumentsCollection> getBaseCollectionSectionFlow() {
        final MutableStateFlow<ProductIntro> mutableStateFlow = this.baseProductIntroFlow;
        return FlowKt.distinctUntilChanged(new Flow<ProductIntro.InstrumentsCollection>() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$special$$inlined$map$1

            /* compiled from: Emitters.kt */
            @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$special$$inlined$map$1$2, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass2<T> implements FlowCollector {
                final /* synthetic */ FlowCollector $this_unsafeFlow;

                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                @DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$special$$inlined$map$1$2", f = "ProductIntroDetailViewModel.kt", i = {0, 0, 0, 0, 0}, l = {50}, m = "emit", n = {"value", "$completion", "value", "$this$map_u24lambda_u245", "$i$a$-unsafeTransform-FlowKt__TransformKt$map$1"}, s = {"L$0", "L$1", "L$2", "L$3", "I$0"})
                /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$special$$inlined$map$1$2$1, reason: invalid class name */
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

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
                /* JADX WARN: Removed duplicated region for block: B:8:0x0024  */
                /* JADX WARN: Type inference failed for: r5v3 */
                /* JADX WARN: Type inference failed for: r5v4 */
                /* JADX WARN: Type inference failed for: r5v5, types: [com.moneyfarm.sections.newproductintro.detail.data.ProductIntro$InstrumentsCollection] */
                @Override // kotlinx.coroutines.flow.FlowCollector
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                */
                public final Object emit(Object obj, Continuation continuation) {
                    AnonymousClass1 anonymousClass1;
                    int i;
                    List<ProductIntro.Section> sections;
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
                                ProductIntro productIntro = (ProductIntro) obj;
                                T t = null;
                                if (productIntro != null && (sections = productIntro.getSections()) != null) {
                                    Iterator<T> it = sections.iterator();
                                    while (true) {
                                        if (!it.hasNext()) {
                                            break;
                                        }
                                        ProductIntro.Section section = (ProductIntro.Section) it.next();
                                        ?? r5 = section instanceof ProductIntro.InstrumentsCollection ? (ProductIntro.InstrumentsCollection) section : 0;
                                        if (r5 != 0) {
                                            t = r5;
                                            break;
                                        }
                                    }
                                }
                                anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(anonymousClass1);
                                anonymousClass1.L$2 = SpillingKt.nullOutSpilledVariable(obj);
                                anonymousClass1.L$3 = SpillingKt.nullOutSpilledVariable(flowCollector);
                                anonymousClass1.I$0 = 0;
                                anonymousClass1.label = 1;
                                if (flowCollector.emit(t, anonymousClass1) == coroutine_suspended) {
                                    return coroutine_suspended;
                                }
                            } else {
                                if (i != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                }
                                int i2 = anonymousClass1.I$0;
                                Object obj3 = anonymousClass1.L$2;
                                Object obj4 = anonymousClass1.L$0;
                                ResultKt.throwOnFailure(obj2);
                            }
                            return Unit.INSTANCE;
                        }
                    }
                    anonymousClass1 = new AnonymousClass1(continuation);
                    Object obj22 = anonymousClass1.result;
                    Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    i = anonymousClass1.label;
                    if (i != 0) {
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super ProductIntro.InstrumentsCollection> flowCollector, Continuation continuation) {
                Object collect = Flow.this.collect(new AnonymousClass2(flowCollector), continuation);
                return collect == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? collect : Unit.INSTANCE;
            }
        });
    }

    public final StateFlow<ProductIntro> getProductIntroFlow() {
        return this.productIntroFlow;
    }

    public final void renderInfo(ProductIntroType productIntroType, LifecycleOwner lifecycleOwner, boolean forceApplicationCreation, Function2<? super String, ? super String, Unit> onShowInfo, Observer<FeesUtils.FeesUI> feesObserver) {
        Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onShowInfo, "onShowInfo");
        Intrinsics.checkNotNullParameter(feesObserver, "feesObserver");
        this.trackers.trackEvent(new TrackableEvent.ProductDetailsStarted(productIntroType));
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductIntroDetailViewModel$renderInfo$1(this, productIntroType, lifecycleOwner, feesObserver, forceApplicationCreation, onShowInfo, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void navigateToLifeInsuranceConsent(Context context) {
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductIntroDetailViewModel$navigateToLifeInsuranceConsent$1(this, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean canBeCreated(List<ProductsEntity.Product> products, ProductEntity product, boolean accountErrors) {
        boolean z;
        if (!accountErrors) {
            if (WhenMappings.$EnumSwitchMapping$0[product.ordinal()] == 1) {
                z = FeatureProviders.INSTANCE.isEnabled(new Feature.JisaEnabled());
            } else {
                List<ProductsEntity.Product> list = products;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    for (ProductsEntity.Product product2 : list) {
                        if (Intrinsics.areEqual(product2.getId(), product.getKey()) && product2.getCanBeCreated()) {
                            z = true;
                            break;
                        }
                    }
                }
                z = false;
            }
            if (z) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:24:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object mustBePatched(List<ProductsEntity.Product> list, ProductEntity productEntity, boolean z, Continuation<? super PortfolioApplicationEntity> continuation) {
        ProductIntroDetailViewModel$mustBePatched$1 productIntroDetailViewModel$mustBePatched$1;
        int i;
        List list2;
        if (continuation instanceof ProductIntroDetailViewModel$mustBePatched$1) {
            productIntroDetailViewModel$mustBePatched$1 = (ProductIntroDetailViewModel$mustBePatched$1) continuation;
            if ((productIntroDetailViewModel$mustBePatched$1.label & Integer.MIN_VALUE) != 0) {
                productIntroDetailViewModel$mustBePatched$1.label -= Integer.MIN_VALUE;
                Object obj = productIntroDetailViewModel$mustBePatched$1.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productIntroDetailViewModel$mustBePatched$1.label;
                Object obj2 = null;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    if (z || canBeCreated(list, productEntity, false)) {
                        return null;
                    }
                    UserDataSource userDataSource = getUserDataSource();
                    List<ProductEntity> portfolioApplicationsEnabledProducts = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
                    productIntroDetailViewModel$mustBePatched$1.L$0 = SpillingKt.nullOutSpilledVariable(list);
                    productIntroDetailViewModel$mustBePatched$1.L$1 = productEntity;
                    productIntroDetailViewModel$mustBePatched$1.Z$0 = z;
                    productIntroDetailViewModel$mustBePatched$1.label = 1;
                    obj = userDataSource.getActivePortfolioApplications(portfolioApplicationsEnabledProducts, productIntroDetailViewModel$mustBePatched$1);
                    if (obj == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    boolean z2 = productIntroDetailViewModel$mustBePatched$1.Z$0;
                    productEntity = (ProductEntity) productIntroDetailViewModel$mustBePatched$1.L$1;
                    ResultKt.throwOnFailure(obj);
                }
                list2 = (List) ((Either) obj).getOrNull();
                if (list2 != null) {
                    return null;
                }
                Iterator it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (((PortfolioApplicationEntity) next).getProduct().getType() == productEntity) {
                        obj2 = next;
                        break;
                    }
                }
                return (PortfolioApplicationEntity) obj2;
            }
        }
        productIntroDetailViewModel$mustBePatched$1 = new ProductIntroDetailViewModel$mustBePatched$1(this, continuation);
        Object obj3 = productIntroDetailViewModel$mustBePatched$1.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productIntroDetailViewModel$mustBePatched$1.label;
        Object obj22 = null;
        if (i != 0) {
        }
        list2 = (List) ((Either) obj3).getOrNull();
        if (list2 != null) {
        }
    }

    public final void transferPortfolio(Context context, ProductIntroType productIntroType, PortfolioApplicationEntity patchApplication, boolean canBeCreated) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new ProductIntroDetailViewModel$transferPortfolio$1(patchApplication, this, productIntroType, context, canBeCreated, null), 3, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0090, code lost:
    
        if (com.moneyfarm.sections.newproductintro.AbsProductIntroViewModel.createPortfolioApplication$default(r13, r14, r3, r4, r5, null, true, null, null, r10, 208, null) == r0) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0092, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0055, code lost:
    
        if (r15 == r0) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0026  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object createPortfolioApplication(ProductIntroType productIntroType, Continuation<? super Unit> continuation) {
        ProductIntroDetailViewModel$createPortfolioApplication$1 productIntroDetailViewModel$createPortfolioApplication$1;
        int i;
        UserEntity userEntity;
        if (continuation instanceof ProductIntroDetailViewModel$createPortfolioApplication$1) {
            productIntroDetailViewModel$createPortfolioApplication$1 = (ProductIntroDetailViewModel$createPortfolioApplication$1) continuation;
            if ((productIntroDetailViewModel$createPortfolioApplication$1.label & Integer.MIN_VALUE) != 0) {
                productIntroDetailViewModel$createPortfolioApplication$1.label -= Integer.MIN_VALUE;
                ProductIntroDetailViewModel$createPortfolioApplication$1 productIntroDetailViewModel$createPortfolioApplication$12 = productIntroDetailViewModel$createPortfolioApplication$1;
                Object obj = productIntroDetailViewModel$createPortfolioApplication$12.result;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                i = productIntroDetailViewModel$createPortfolioApplication$12.label;
                if (i != 0) {
                    ResultKt.throwOnFailure(obj);
                    UserDataSource userDataSource = getUserDataSource();
                    productIntroDetailViewModel$createPortfolioApplication$12.L$0 = productIntroType;
                    productIntroDetailViewModel$createPortfolioApplication$12.label = 1;
                    obj = userDataSource.getUser(productIntroDetailViewModel$createPortfolioApplication$12);
                } else {
                    if (i != 1) {
                        if (i != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    productIntroType = (ProductIntroType) productIntroDetailViewModel$createPortfolioApplication$12.L$0;
                    ResultKt.throwOnFailure(obj);
                }
                userEntity = (UserEntity) ((Either) obj).getOrNull();
                if (userEntity != null) {
                    return Unit.INSTANCE;
                }
                String portfolioApplicationName = getPortfolioApplicationName(userEntity, productIntroType);
                Boolean boxBoolean = Boxing.boxBoolean(false);
                Boolean boxBoolean2 = Boxing.boxBoolean(false);
                productIntroDetailViewModel$createPortfolioApplication$12.L$0 = SpillingKt.nullOutSpilledVariable(productIntroType);
                productIntroDetailViewModel$createPortfolioApplication$12.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                productIntroDetailViewModel$createPortfolioApplication$12.label = 2;
            }
        }
        productIntroDetailViewModel$createPortfolioApplication$1 = new ProductIntroDetailViewModel$createPortfolioApplication$1(this, continuation);
        ProductIntroDetailViewModel$createPortfolioApplication$1 productIntroDetailViewModel$createPortfolioApplication$122 = productIntroDetailViewModel$createPortfolioApplication$1;
        Object obj2 = productIntroDetailViewModel$createPortfolioApplication$122.result;
        Object coroutine_suspended2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        i = productIntroDetailViewModel$createPortfolioApplication$122.label;
        if (i != 0) {
        }
        userEntity = (UserEntity) ((Either) obj2).getOrNull();
        if (userEntity != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onAction(Action action) {
        if (action instanceof Action.ShowConsultant) {
            Action.ShowConsultant showConsultant = (Action.ShowConsultant) action;
            this.trackers.trackEvent(new TrackableEvent.ProductDetailsConsultantStarted(showConsultant.getProductIntroType()));
            getMAppRouterNavigationLiveEvent().postValue(new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.ProductDetail, null, ProductIntroUtils.INSTANCE.toBookACallReason(showConsultant.getProductIntroType()), false, 10, null));
        } else {
            if (action instanceof Action.ShowPackages) {
                getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPackages());
                return;
            }
            if (action instanceof Action.ShowPerformance) {
                Action.ShowPerformance showPerformance = (Action.ShowPerformance) action;
                this.trackers.trackEvent(new TrackableEvent.ProductDetailsPerformanceStarted(showPerformance.getProductIntroType()));
                getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToPerformanceBottomSheet(showPerformance.getPlatform()));
            } else {
                if (!(action instanceof Action.NavigateToUrl)) {
                    throw new NoWhenBranchMatchedException();
                }
                getMAppRouterNavigationLiveEvent().postValue(new AppRoute.RouteToExternalUrl(((Action.NavigateToUrl) action).getUrl()));
            }
        }
    }

    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0004\u0002\u0003\u0004\u0005\u0082\u0001\u0004\u0006\u0007\b\t¨\u0006\nÀ\u0006\u0003"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "", "ShowConsultant", "ShowPackages", "ShowPerformance", "NavigateToUrl", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action$NavigateToUrl;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action$ShowConsultant;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action$ShowPackages;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action$ShowPerformance;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public interface Action {

        /* compiled from: ProductIntroDetailViewModel.kt */
        @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action$ShowConsultant;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "<init>", "(Lcom/moneyfarm/sections/newproductintro/ProductIntroType;)V", "getProductIntroType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ShowConsultant implements Action {
            public static final int $stable = 0;
            private final ProductIntroType productIntroType;

            public static /* synthetic */ ShowConsultant copy$default(ShowConsultant showConsultant, ProductIntroType productIntroType, int i, Object obj) {
                if ((i & 1) != 0) {
                    productIntroType = showConsultant.productIntroType;
                }
                return showConsultant.copy(productIntroType);
            }

            /* renamed from: component1, reason: from getter */
            public final ProductIntroType getProductIntroType() {
                return this.productIntroType;
            }

            public final ShowConsultant copy(ProductIntroType productIntroType) {
                Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
                return new ShowConsultant(productIntroType);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof ShowConsultant) && this.productIntroType == ((ShowConsultant) other).productIntroType;
            }

            public int hashCode() {
                return this.productIntroType.hashCode();
            }

            public String toString() {
                return "ShowConsultant(productIntroType=" + this.productIntroType + ")";
            }

            public ShowConsultant(ProductIntroType productIntroType) {
                Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
                this.productIntroType = productIntroType;
            }

            public final ProductIntroType getProductIntroType() {
                return this.productIntroType;
            }
        }

        /* compiled from: ProductIntroDetailViewModel.kt */
        @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\bÇ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÖ\u0003J\t\u0010\b\u001a\u00020\tHÖ\u0001J\t\u0010\n\u001a\u00020\u000bHÖ\u0001¨\u0006\f"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action$ShowPackages;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "<init>", "()V", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ShowPackages implements Action {
            public static final int $stable = 0;
            public static final ShowPackages INSTANCE = new ShowPackages();

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowPackages)) {
                    return false;
                }
                return true;
            }

            public int hashCode() {
                return 1169542393;
            }

            public String toString() {
                return "ShowPackages";
            }

            private ShowPackages() {
            }
        }

        /* compiled from: ProductIntroDetailViewModel.kt */
        @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action$ShowPerformance;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "platform", "Lcom/moneyfarm/domain/entities/PlatformEntity;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "<init>", "(Lcom/moneyfarm/domain/entities/PlatformEntity;Lcom/moneyfarm/sections/newproductintro/ProductIntroType;)V", "getPlatform", "()Lcom/moneyfarm/domain/entities/PlatformEntity;", "getProductIntroType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "component1", "component2", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class ShowPerformance implements Action {
            public static final int $stable = 0;
            private final PlatformEntity platform;
            private final ProductIntroType productIntroType;

            public static /* synthetic */ ShowPerformance copy$default(ShowPerformance showPerformance, PlatformEntity platformEntity, ProductIntroType productIntroType, int i, Object obj) {
                if ((i & 1) != 0) {
                    platformEntity = showPerformance.platform;
                }
                if ((i & 2) != 0) {
                    productIntroType = showPerformance.productIntroType;
                }
                return showPerformance.copy(platformEntity, productIntroType);
            }

            /* renamed from: component1, reason: from getter */
            public final PlatformEntity getPlatform() {
                return this.platform;
            }

            /* renamed from: component2, reason: from getter */
            public final ProductIntroType getProductIntroType() {
                return this.productIntroType;
            }

            public final ShowPerformance copy(PlatformEntity platform, ProductIntroType productIntroType) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
                return new ShowPerformance(platform, productIntroType);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof ShowPerformance)) {
                    return false;
                }
                ShowPerformance showPerformance = (ShowPerformance) other;
                return this.platform == showPerformance.platform && this.productIntroType == showPerformance.productIntroType;
            }

            public int hashCode() {
                return (this.platform.hashCode() * 31) + this.productIntroType.hashCode();
            }

            public String toString() {
                return "ShowPerformance(platform=" + this.platform + ", productIntroType=" + this.productIntroType + ")";
            }

            public ShowPerformance(PlatformEntity platform, ProductIntroType productIntroType) {
                Intrinsics.checkNotNullParameter(platform, "platform");
                Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
                this.platform = platform;
                this.productIntroType = productIntroType;
            }

            public final PlatformEntity getPlatform() {
                return this.platform;
            }

            public final ProductIntroType getProductIntroType() {
                return this.productIntroType;
            }
        }

        /* compiled from: ProductIntroDetailViewModel.kt */
        @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rHÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action$NavigateToUrl;", "Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;", "url", "", "<init>", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", Request.JsonKeys.OTHER, "", "hashCode", "", "toString", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* loaded from: classes10.dex */
        public static final /* data */ class NavigateToUrl implements Action {
            public static final int $stable = 0;
            private final String url;

            public static /* synthetic */ NavigateToUrl copy$default(NavigateToUrl navigateToUrl, String str, int i, Object obj) {
                if ((i & 1) != 0) {
                    str = navigateToUrl.url;
                }
                return navigateToUrl.copy(str);
            }

            /* renamed from: component1, reason: from getter */
            public final String getUrl() {
                return this.url;
            }

            public final NavigateToUrl copy(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                return new NavigateToUrl(url);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                return (other instanceof NavigateToUrl) && Intrinsics.areEqual(this.url, ((NavigateToUrl) other).url);
            }

            public int hashCode() {
                return this.url.hashCode();
            }

            public String toString() {
                return "NavigateToUrl(url=" + this.url + ")";
            }

            public NavigateToUrl(String url) {
                Intrinsics.checkNotNullParameter(url, "url");
                this.url = url;
            }

            public final String getUrl() {
                return this.url;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0015\u0010\u0004\u001a\u00020\u0005*\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Companion;", "", "<init>", "()V", "requiredConsentsGranted", "", "Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;", "getRequiredConsentsGranted", "(Lcom/moneyfarm/domain/entities/lifeinsurance/LifeInsuranceLegalRequirementsEntity;)Z", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final boolean getRequiredConsentsGranted(LifeInsuranceLegalRequirementsEntity lifeInsuranceLegalRequirementsEntity) {
            Intrinsics.checkNotNullParameter(lifeInsuranceLegalRequirementsEntity, "<this>");
            return lifeInsuranceLegalRequirementsEntity.getDigitalSellingAgreement() && lifeInsuranceLegalRequirementsEntity.getDocumentationTransmissionAgreement();
        }
    }
}

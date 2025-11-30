package com.moneyfarm.sections.productintrov3.sippv2;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.ViewModelKt;
import com.adjust.sdk.Constants;
import com.moneyfarm.MfViewModel;
import com.moneyfarm.R;
import com.moneyfarm.core.facilities.tracking.TrackableEvent;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.core.strings.SmithersProvider;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.domain.products.ProductUtils;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.dashboard.shared.models.ActionCardRow;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils;
import com.moneyfarm.sections.productintrov3.ProductIntroState;
import com.moneyfarm.sections.productintrov3.model.ProductIntro;
import com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel;
import com.moneyfarm.sections.productintrov3.sippv2.FaqItem;
import com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroIntent;
import com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: SippV2IntroViewModel.kt */
@Metadata(d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000 *2\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002:\u0001*B7\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0003H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0013\u001a\u00020\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u001bX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0016\u0010\u001e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\u001fX\u0082\u0004¢\u0006\u0002\n\u0000R\u001c\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010 0\"X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0010\u0010%\u001a\u0004\u0018\u00010&X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006+"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroViewModel;", "Lcom/moneyfarm/MfViewModel;", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntroViewModel;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "smithers", "Lcom/moneyfarm/core/strings/SmithersProvider;", Constants.ADJUST_PREINSTALL_CONTENT_URI_PATH, "Lcom/moneyfarm/core/facilities/tracking/Trackers;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "getStaticFeesUseCase", "Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;", "feesCollector", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/moneyfarm/domain/fees/FeesUtils$FeesUI;", "<init>", "(Lcom/moneyfarm/core/strings/SmithersProvider;Lcom/moneyfarm/core/facilities/tracking/Trackers;Lcom/moneyfarm/domain/datasource/UserDataSource;Lcom/moneyfarm/core/interactors/fees/GetStaticFeesUseCase;Lkotlinx/coroutines/flow/FlowCollector;)V", "getFeesCollector", "()Lkotlinx/coroutines/flow/FlowCollector;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "getProductIntroType", "()Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "_navigationEvents", "Lkotlinx/coroutines/channels/Channel;", "Lcom/moneyfarm/router/AppRoute$RouteTo;", "navigationEvents", "Lkotlinx/coroutines/flow/Flow;", "getNavigationEvents", "()Lkotlinx/coroutines/flow/Flow;", "_state", "Lkotlinx/coroutines/flow/MutableStateFlow;", "Lcom/moneyfarm/sections/productintrov3/ProductIntroState;", "state", "Lkotlinx/coroutines/flow/StateFlow;", "getState", "()Lkotlinx/coroutines/flow/StateFlow;", "feesCollectorJob", "Lkotlinx/coroutines/Job;", "onIntent", "", "intent", "Companion", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class SippV2IntroViewModel extends MfViewModel implements ProductIntroViewModel<SippV2IntroIntent> {
    private final Channel<AppRoute.RouteTo> _navigationEvents;
    private final MutableStateFlow<ProductIntroState> _state;
    private final FlowCollector<FeesUtils.FeesUI> feesCollector;
    private Job feesCollectorJob;
    private final GetStaticFeesUseCase getStaticFeesUseCase;
    private final Flow<AppRoute.RouteTo> navigationEvents;
    private final SmithersProvider smithers;
    private final StateFlow<ProductIntroState> state;
    private final Trackers trackers;
    private final UserDataSource userDataSource;

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public FlowCollector<FeesUtils.FeesUI> getFeesCollector() {
        return this.feesCollector;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SippV2IntroViewModel(SmithersProvider smithers, Trackers trackers, UserDataSource userDataSource, GetStaticFeesUseCase getStaticFeesUseCase, FlowCollector<? super FeesUtils.FeesUI> flowCollector) {
        Intrinsics.checkNotNullParameter(smithers, "smithers");
        Intrinsics.checkNotNullParameter(trackers, "trackers");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        Intrinsics.checkNotNullParameter(getStaticFeesUseCase, "getStaticFeesUseCase");
        this.smithers = smithers;
        this.trackers = trackers;
        this.userDataSource = userDataSource;
        this.getStaticFeesUseCase = getStaticFeesUseCase;
        this.feesCollector = flowCollector;
        Channel<AppRoute.RouteTo> Channel$default = ChannelKt.Channel$default(0, null, null, 7, null);
        this._navigationEvents = Channel$default;
        this.navigationEvents = FlowKt.receiveAsFlow(Channel$default);
        MutableStateFlow<ProductIntroState> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this._state = MutableStateFlow;
        this.state = FlowKt.asStateFlow(MutableStateFlow);
        BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new AnonymousClass1(null), 3, null);
    }

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public ProductIntroType getProductIntroType() {
        return ProductIntroType.SIPPv2;
    }

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public Flow<AppRoute.RouteTo> getNavigationEvents() {
        return this.navigationEvents;
    }

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public StateFlow<ProductIntroState> getState() {
        return this.state;
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    @DebugMetadata(c = "com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$1", f = "SippV2IntroViewModel.kt", i = {}, l = {78}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            AccountEntity.PortfolioPreview portfolioPreview;
            Object obj2;
            List<AccountEntity.PortfolioPreview> portfolioPreviews;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                obj = SippV2IntroViewModel.this.userDataSource.cachedAccounts(this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            Iterator it = ((Iterable) obj).iterator();
            while (true) {
                portfolioPreview = null;
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                }
                obj2 = it.next();
                AccountEntity accountEntity = (AccountEntity) obj2;
                if (Intrinsics.areEqual(accountEntity.getProduct().getId(), ProductEntity.SIPPDiscretionary.getKey()) || Intrinsics.areEqual(accountEntity.getProduct().getId(), ProductEntity.SIPPDiscretionaryV2.getKey())) {
                    break;
                }
            }
            AccountEntity accountEntity2 = (AccountEntity) obj2;
            MutableStateFlow mutableStateFlow = SippV2IntroViewModel.this._state;
            Companion companion = SippV2IntroViewModel.INSTANCE;
            SmithersProvider smithersProvider = SippV2IntroViewModel.this.smithers;
            if (accountEntity2 != null && (portfolioPreviews = accountEntity2.getPortfolioPreviews()) != null) {
                portfolioPreview = (AccountEntity.PortfolioPreview) CollectionsKt.firstOrNull((List) portfolioPreviews);
            }
            mutableStateFlow.setValue(companion.getProductIntroState(smithersProvider, portfolioPreview, SippV2IntroViewModel.this.getProductIntroType(), new C02961(SippV2IntroViewModel.this)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* compiled from: SippV2IntroViewModel.kt */
        @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
        /* renamed from: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes10.dex */
        public static final /* synthetic */ class C02961 extends FunctionReferenceImpl implements Function1<SippV2IntroIntent, Unit> {
            C02961(Object obj) {
                super(1, obj, SippV2IntroViewModel.class, "onIntent", "onIntent(Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;)V", 0);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SippV2IntroIntent sippV2IntroIntent) {
                invoke2(sippV2IntroIntent);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(SippV2IntroIntent p0) {
                Intrinsics.checkNotNullParameter(p0, "p0");
                ((SippV2IntroViewModel) this.receiver).onIntent(p0);
            }
        }
    }

    @Override // com.moneyfarm.sections.productintrov3.model.ProductIntroViewModel
    public void onIntent(SippV2IntroIntent intent) {
        Job launch$default;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (intent instanceof SippV2IntroIntent.OnPrimaryCtaClick) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippV2IntroViewModel$onIntent$1(intent, this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, SippV2IntroIntent.OnFindCheckTransferClick.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippV2IntroViewModel$onIntent$2(this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, SippV2IntroIntent.OnTransferOnlyClick.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippV2IntroViewModel$onIntent$3(this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, SippV2IntroIntent.OnContactUsClick.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippV2IntroViewModel$onIntent$4(this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, SippV2IntroIntent.OnPerformanceClick.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippV2IntroViewModel$onIntent$5(this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, SippV2IntroIntent.OnPackagesClick.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippV2IntroViewModel$onIntent$6(this, null), 3, null);
            return;
        }
        if (Intrinsics.areEqual(intent, SippV2IntroIntent.OnFeesClick.INSTANCE)) {
            this.trackers.trackEvent(new TrackableEvent.ProductDetailsFeesView(getProductIntroType()));
            Job job = this.feesCollectorJob;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
            launch$default = BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippV2IntroViewModel$onIntent$7(this, null), 3, null);
            this.feesCollectorJob = launch$default;
            Unit unit = Unit.INSTANCE;
            return;
        }
        if (Intrinsics.areEqual(intent, SippV2IntroIntent.OnFaqMoreClick.INSTANCE)) {
            BuildersKt__Builders_commonKt.launch$default(ViewModelKt.getViewModelScope(this), null, null, new SippV2IntroViewModel$onIntent$8(this, null), 3, null);
            return;
        }
        if (!(intent instanceof SippV2IntroIntent.TrackFaq)) {
            throw new NoWhenBranchMatchedException();
        }
        SippV2IntroIntent.TrackFaq trackFaq = (SippV2IntroIntent.TrackFaq) intent;
        FaqItem item = trackFaq.getItem();
        if (Intrinsics.areEqual(item, FaqItem.AllFaqs.INSTANCE)) {
            this.trackers.trackEvent(new TrackableEvent.ProductDetailsFaqMoreStarted(ProductIntroType.SIPP));
        } else {
            if (!(item instanceof FaqItem.Question)) {
                throw new NoWhenBranchMatchedException();
            }
            this.trackers.trackEvent(new TrackableEvent.ProductDetailsFaqItemStarted(ProductIntroType.SIPP, ((FaqItem.Question) trackFaq.getItem()).getIndex()));
        }
        Unit unit2 = Unit.INSTANCE;
    }

    /* compiled from: SippV2IntroViewModel.kt */
    @Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J4\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000f0\rJ\u0014\u0010\u0010\u001a\u00020\u0011*\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0002¨\u0006\u0015"}, d2 = {"Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroViewModel$Companion;", "", "<init>", "()V", "getProductIntroState", "Lcom/moneyfarm/sections/productintrov3/ProductIntroState;", "smithers", "Lcom/moneyfarm/core/strings/SmithersProvider;", "portfolioPreview", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "productIntroType", "Lcom/moneyfarm/sections/newproductintro/ProductIntroType;", "onIntent", "Lkotlin/Function1;", "Lcom/moneyfarm/sections/productintrov3/sippv2/SippV2IntroIntent;", "", "toActionCard", "Lcom/moneyfarm/sections/productintrov3/model/ProductIntro$ActionCard;", "Lcom/moneyfarm/sections/dashboard/shared/models/ActionCardRow;", "highlightedBackground", "", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final ProductIntroState getProductIntroState(SmithersProvider smithers, final AccountEntity.PortfolioPreview portfolioPreview, ProductIntroType productIntroType, final Function1<? super SippV2IntroIntent, Unit> onIntent) {
            Intrinsics.checkNotNullParameter(smithers, "smithers");
            Intrinsics.checkNotNullParameter(productIntroType, "productIntroType");
            Intrinsics.checkNotNullParameter(onIntent, "onIntent");
            return new ProductIntroState(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16272getProductIntroCommonTitleJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$0;
                    productIntroState$lambda$0 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$0(Function1.this);
                    return productIntroState$lambda$0;
                }
            }, smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16270getProductIntroCommonInfoDiscretionaryTitleJxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16749getProductIntroTitleManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), R.drawable.product_illustration_pension_large, CollectionsKt.listOf((Object[]) new ProductIntro.Section[]{new ProductIntro.MarkdownSection(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16662getProductIntroMarkdownManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, null, 6, null), new ProductIntro.Features(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16557getProductIntroGetOnBoardTitleDiscretionarySippJxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ProductIntro.Features.Item[]{new ProductIntro.Features.Item(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16516getProductIntroGetOnBoardListDiscretionarySippv21TitleJxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16514x6ca81dad(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("telegram"), new ProductIntro.Features.Item.LinkModel(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16752getProductIntroTransferServicesCtaSippv2JxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$1;
                    productIntroState$lambda$1 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$1(Function1.this);
                    return productIntroState$lambda$1;
                }
            })), new ProductIntro.Features.Item(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16518getProductIntroGetOnBoardListDiscretionarySippv22TitleJxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16517x5449f40c(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("target-02"), null, 8, null), new ProductIntro.Features.Item(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16520getProductIntroGetOnBoardListDiscretionarySippv23TitleJxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16519x3bebca6b(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("analytics-up"), null, 8, null), new ProductIntro.Features.Item(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16522getProductIntroGetOnBoardListDiscretionarySippv24TitleJxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16521x238da0ca(), new MfSParam[0]), HugeIcons.INSTANCE.getIcon("coins-01"), null, 8, null)})), new ProductIntro.SmallCardsSlider(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16755getProductIntroTransferServicesTitleSippv2JxLJQgU(), new MfSParam[0]), CollectionsKt.listOf((Object[]) new ProductIntro.SmallCardsSlider.Item[]{new ProductIntro.SmallCardsSlider.Item(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16754x7a1e3812(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16753xdc266936(), new MfSParam[0]), R.drawable.ic_pension_find_check_transfer, new ProductIntro.SmallCardsSlider.Item.LinkModel(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16752getProductIntroTransferServicesCtaSippv2JxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$2;
                    productIntroState$lambda$2 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$2(Function1.this);
                    return productIntroState$lambda$2;
                }
            })), new ProductIntro.SmallCardsSlider.Item(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16757getProductIntroTransferServicesTransferOnlyTitleSippv2JxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16756xdd75841(), new MfSParam[0]), R.drawable.ic_pension_transfer_only, new ProductIntro.SmallCardsSlider.Item.LinkModel(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16752getProductIntroTransferServicesCtaSippv2JxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$3;
                    productIntroState$lambda$3 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$3(Function1.this);
                    return productIntroState$lambda$3;
                }
            }))})), new ProductIntro.Header(ProductIntroUtils.INSTANCE.getRepricingFeesSectionDiscretionaryTitle(productIntroType), false), toActionCard(ProductIntroUtils.INSTANCE.getRepricingFeesSectionDiscretionaryActionCard(productIntroType, new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$4;
                    productIntroState$lambda$4 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$4(Function1.this);
                    return productIntroState$lambda$4;
                }
            }), false), new ProductIntro.Header(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16274getProductIntroConsultantHeaderManagedPortfoliosJxLJQgU(), new MfSParam[0]), true), toActionCard(ProductUtils.INSTANCE.getPackagesCard(new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$5;
                    productIntroState$lambda$5 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$5(Function1.this);
                    return productIntroState$lambda$5;
                }
            }), true), toActionCard(ProductUtils.INSTANCE.getPerformanceCard(new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$6;
                    productIntroState$lambda$6 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$6(Function1.this);
                    return productIntroState$lambda$6;
                }
            }), true), new ProductIntro.Header(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16411getProductIntroFaqsTitleJxLJQgU(), new MfSParam[0]), false), new ProductIntro.Faqs(null, false, CollectionsKt.listOf((Object[]) new ProductIntro.Faqs.Entry[]{new ProductIntro.Faqs.Entry(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16381getProductIntroFaqsQuestion1ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16348getProductIntroFaqsAnswer1ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$7;
                    productIntroState$lambda$7 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$7(Function1.this);
                    return productIntroState$lambda$7;
                }
            }, null, 20, null), new ProductIntro.Faqs.Entry(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16391getProductIntroFaqsQuestion2ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16358getProductIntroFaqsAnswer2ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$8;
                    productIntroState$lambda$8 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$8(Function1.this);
                    return productIntroState$lambda$8;
                }
            }, null, 20, null), new ProductIntro.Faqs.Entry(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16401getProductIntroFaqsQuestion3ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16368getProductIntroFaqsAnswer3ManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), null, new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$9;
                    productIntroState$lambda$9 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$9(Function1.this);
                    return productIntroState$lambda$9;
                }
            }, null, 20, null), new ProductIntro.Faqs.Entry(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16406getProductIntroFaqsReadMoreJxLJQgU(), new MfSParam[0]), "", HugeIcons.INSTANCE.getIcon("arrow-right-01"), new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$10;
                    productIntroState$lambda$10 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$10(Function1.this);
                    return productIntroState$lambda$10;
                }
            }, new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$11;
                    productIntroState$lambda$11 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$11(Function1.this);
                    return productIntroState$lambda$11;
                }
            })}))}), portfolioPreview == null ? new ProductIntro.CtaModel(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16308getProductIntroCtaTransferSippV2JxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$12;
                    productIntroState$lambda$12 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$12(Function1.this, portfolioPreview);
                    return productIntroState$lambda$12;
                }
            }) : null, portfolioPreview != null ? new ProductIntro.CtaModel(smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16302getProductIntroCtaRedirectToPortfolioDetailsSippJxLJQgU(), new MfSParam[0]), new Function0() { // from class: com.moneyfarm.sections.productintrov3.sippv2.SippV2IntroViewModel$Companion$$ExternalSyntheticLambda8
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Unit productIntroState$lambda$14$lambda$13;
                    productIntroState$lambda$14$lambda$13 = SippV2IntroViewModel.Companion.getProductIntroState$lambda$14$lambda$13(Function1.this, portfolioPreview);
                    return productIntroState$lambda$14$lambda$13;
                }
            }) : null, portfolioPreview != null ? smithers.mo10997invokeCeaDx_A(MfSSmithersKey.INSTANCE.m16301getProductIntroCtaRedirectToPortfolioDetailsFooterSippJxLJQgU(), new MfSParam[0]) : null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$0(Function1 function1) {
            function1.invoke(SippV2IntroIntent.OnContactUsClick.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$1(Function1 function1) {
            function1.invoke(SippV2IntroIntent.OnFindCheckTransferClick.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$2(Function1 function1) {
            function1.invoke(SippV2IntroIntent.OnFindCheckTransferClick.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$3(Function1 function1) {
            function1.invoke(SippV2IntroIntent.OnTransferOnlyClick.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$4(Function1 function1) {
            function1.invoke(SippV2IntroIntent.OnFeesClick.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$5(Function1 function1) {
            function1.invoke(SippV2IntroIntent.OnPackagesClick.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$6(Function1 function1) {
            function1.invoke(SippV2IntroIntent.OnPerformanceClick.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$7(Function1 function1) {
            function1.invoke(new SippV2IntroIntent.TrackFaq(new FaqItem.Question(1)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$8(Function1 function1) {
            function1.invoke(new SippV2IntroIntent.TrackFaq(new FaqItem.Question(2)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$9(Function1 function1) {
            function1.invoke(new SippV2IntroIntent.TrackFaq(new FaqItem.Question(3)));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$10(Function1 function1) {
            function1.invoke(new SippV2IntroIntent.TrackFaq(FaqItem.AllFaqs.INSTANCE));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$11(Function1 function1) {
            function1.invoke(SippV2IntroIntent.OnFaqMoreClick.INSTANCE);
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$12(Function1 function1, AccountEntity.PortfolioPreview portfolioPreview) {
            function1.invoke(new SippV2IntroIntent.OnPrimaryCtaClick(portfolioPreview));
            return Unit.INSTANCE;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit getProductIntroState$lambda$14$lambda$13(Function1 function1, AccountEntity.PortfolioPreview portfolioPreview) {
            function1.invoke(new SippV2IntroIntent.OnPrimaryCtaClick(portfolioPreview));
            return Unit.INSTANCE;
        }

        private final ProductIntro.ActionCard toActionCard(ActionCardRow actionCardRow, boolean z) {
            return new ProductIntro.ActionCard(actionCardRow.getInteraction(), actionCardRow.getImage(), actionCardRow.getTitle(), actionCardRow.getBody(), null, actionCardRow.getListItems(), null, z, 80, null);
        }
    }
}

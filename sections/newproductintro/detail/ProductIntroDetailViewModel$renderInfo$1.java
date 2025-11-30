package com.moneyfarm.sections.newproductintro.detail;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import arrow.core.Either;
import com.moneyfarm.core.Datamanager;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.core.facilities.tracking.Trackers;
import com.moneyfarm.core.interactors.fees.GetCustomManagementFeesUseCase;
import com.moneyfarm.core.interactors.fees.GetStaticFeesUseCase;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.fees.FeesUtils;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.ds.delegators.AppRouter;
import com.moneyfarm.i18n.MfS;
import com.moneyfarm.i18n.MfSParam;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.navigation.routing.NavigationFlow;
import com.moneyfarm.router.AppRoute;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.dashboard.shared.models.AlertRow;
import com.moneyfarm.sections.newproductintro.ProductIntroRoute;
import com.moneyfarm.sections.newproductintro.ProductIntroType;
import com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntro;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGia;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGiaAdviceAndExecution;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroGiaXo;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroIsa;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroIsaCash;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroIsaXo;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroJisa;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroLifeInsurance;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroPip;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroSipp;
import com.moneyfarm.sections.newproductintro.detail.data.ProductIntroUtils;
import com.moneyfarm.ui.StickyCTAs;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import defpackage.isNotAttached;
import io.sentry.SentryBaseEvent;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductIntroDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1", f = "ProductIntroDetailViewModel.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3, 3, 4, 4, 4, 4, 5, 5, 5, 5, 6, 6, 6, 6, 7, 7, 7, 7}, l = {134, 140, 141, 189, 221, 250, 294, 437}, m = "invokeSuspend", n = {"$this$launch", "$this$launch", SentryBaseEvent.JsonKeys.USER, "$this$launch", SentryBaseEvent.JsonKeys.USER, ECommerceParamNames.PRODUCTS, "$this$launch", SentryBaseEvent.JsonKeys.USER, ECommerceParamNames.PRODUCTS, "accountErrors", "$this$launch", SentryBaseEvent.JsonKeys.USER, ECommerceParamNames.PRODUCTS, "accountErrors", "$this$launch", SentryBaseEvent.JsonKeys.USER, ECommerceParamNames.PRODUCTS, "accountErrors", "$this$launch", SentryBaseEvent.JsonKeys.USER, ECommerceParamNames.PRODUCTS, "accountErrors", "$this$launch", SentryBaseEvent.JsonKeys.USER, ECommerceParamNames.PRODUCTS, "accountErrors"}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class ProductIntroDetailViewModel$renderInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Observer<FeesUtils.FeesUI> $feesObserver;
    final /* synthetic */ boolean $forceApplicationCreation;
    final /* synthetic */ LifecycleOwner $lifecycleOwner;
    final /* synthetic */ Function2<String, String, Unit> $onShowInfo;
    final /* synthetic */ ProductIntroType $productIntroType;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ ProductIntroDetailViewModel this$0;

    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProductIntroType.values().length];
            try {
                iArr[ProductIntroType.GIA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProductIntroType.GIA_XO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProductIntroType.ISA.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ProductIntroType.ISA_CASH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[ProductIntroType.ISA_XO.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[ProductIntroType.JISA.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[ProductIntroType.PIP.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[ProductIntroType.SIPP.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[ProductIntroType.SIPPv2.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[ProductIntroType.LIFE_INSURANCE.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[ProductIntroType.GIA_ADVICE_AND_EXECUTION.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ProductIntroDetailViewModel$renderInfo$1(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, LifecycleOwner lifecycleOwner, Observer<FeesUtils.FeesUI> observer, boolean z, Function2<? super String, ? super String, Unit> function2, Continuation<? super ProductIntroDetailViewModel$renderInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = productIntroDetailViewModel;
        this.$productIntroType = productIntroType;
        this.$lifecycleOwner = lifecycleOwner;
        this.$feesObserver = observer;
        this.$forceApplicationCreation = z;
        this.$onShowInfo = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ProductIntroDetailViewModel$renderInfo$1 productIntroDetailViewModel$renderInfo$1 = new ProductIntroDetailViewModel$renderInfo$1(this.this$0, this.$productIntroType, this.$lifecycleOwner, this.$feesObserver, this.$forceApplicationCreation, this.$onShowInfo, continuation);
        productIntroDetailViewModel$renderInfo$1.L$0 = obj;
        return productIntroDetailViewModel$renderInfo$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductIntroDetailViewModel$renderInfo$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:135:0x0130, code lost:
    
        if (r8 == r2) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x00fe, code lost:
    
        if (r7 == r2) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:155:0x00a2, code lost:
    
        if (r3 == r2) goto L156;
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x05e1, code lost:
    
        if (r1 == r2) goto L156;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:2:0x000f. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:94:0x014e. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:12:0x02bd  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x05be  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x034e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x03ee  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x040f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x045e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0467  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0460  */
    /* JADX WARN: Type inference failed for: r8v10, types: [int, boolean] */
    /* JADX WARN: Type inference failed for: r8v34 */
    /* JADX WARN: Type inference failed for: r8v9 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserDataSource userDataSource;
        Object user;
        UserEntity userEntity;
        UserDataSource userDataSource2;
        Object availableProducts;
        MutableStateFlow mLoadingFlow;
        Object value;
        MutableStateFlow mErrorFlow;
        Object value2;
        List<ProductsEntity.Product> emptyList;
        UserDataSource userDataSource3;
        Object accountsNotBlocking;
        GetStaticFeesUseCase getStaticFeesUseCase;
        Trackers trackers;
        boolean canBeCreated;
        ProductIntro productIntro;
        boolean canBeCreated2;
        StickyCTAs.StickyCtaModel stickyCtaModel;
        AppRouter appRouter;
        Trackers trackers2;
        Object mustBePatched;
        UserEntity userEntity2;
        int i;
        Object mustBePatched2;
        Object mustBePatched3;
        Object mustBePatched4;
        Datamanager datamanager;
        GetCustomManagementFeesUseCase getCustomManagementFeesUseCase;
        Trackers trackers3;
        boolean canBeCreated3;
        boolean canBeCreated4;
        StickyCTAs.StickyCtaModel stickyCtaModel2;
        StickyCTAs.StickyCtaModel invokeSuspend$transferCta$29;
        GetStaticFeesUseCase getStaticFeesUseCase2;
        Trackers trackers4;
        GetStaticFeesUseCase getStaticFeesUseCase3;
        Trackers trackers5;
        Trackers trackers6;
        List<ProductsEntity.Product> list;
        int i2;
        GetStaticFeesUseCase getStaticFeesUseCase4;
        Trackers trackers7;
        boolean canBeCreated5;
        boolean canBeCreated6;
        StickyCTAs.StickyCtaModel stickyCtaModel3;
        StickyCTAs.StickyCtaModel invokeSuspend$lambda$9$transferCta;
        GetStaticFeesUseCase getStaticFeesUseCase5;
        Trackers trackers8;
        boolean canBeCreated7;
        StickyCTAs.StickyCtaModel stickyCtaModel4;
        StickyCTAs.StickyCtaModel stickyCtaModel5;
        Trackers trackers9;
        boolean canBeCreated8;
        StickyCTAs.StickyCtaModel stickyCtaModel6;
        StickyCTAs.StickyCtaModel stickyCtaModel7;
        AppRouter appRouter2;
        Trackers trackers10;
        MutableStateFlow mutableStateFlow;
        Object createPortfolioApplication;
        boolean canBeCreated9;
        StickyCTAs.StickyCtaModel stickyCtaModel8;
        StickyCTAs.StickyCtaModel invokeSuspend$lambda$25$transferCta$23;
        GetStaticFeesUseCase getStaticFeesUseCase6;
        Trackers trackers11;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch (this.label) {
            case 0:
                ResultKt.throwOnFailure(obj);
                userDataSource = this.this$0.getUserDataSource();
                this.L$0 = coroutineScope;
                this.label = 1;
                user = userDataSource.getUser(this);
                break;
            case 1:
                ResultKt.throwOnFailure(obj);
                user = obj;
                userEntity = (UserEntity) ((Either) user).getOrNull();
                if (userEntity != null) {
                    userDataSource2 = this.this$0.getUserDataSource();
                    this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                    this.L$1 = userEntity;
                    this.label = 2;
                    availableProducts = userDataSource2.getAvailableProducts(DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts(), this);
                    break;
                } else {
                    ProductIntroDetailViewModel productIntroDetailViewModel = this.this$0;
                    mLoadingFlow = productIntroDetailViewModel.getMLoadingFlow();
                    do {
                        value = mLoadingFlow.getValue();
                        ((Boolean) value).booleanValue();
                    } while (!mLoadingFlow.compareAndSet(value, Boxing.boxBoolean(false)));
                    mErrorFlow = productIntroDetailViewModel.getMErrorFlow();
                    do {
                        value2 = mErrorFlow.getValue();
                    } while (!mErrorFlow.compareAndSet(value2, MfErrorEntity.EmptyError.INSTANCE));
                    return Unit.INSTANCE;
                }
            case 2:
                userEntity = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                availableProducts = obj;
                ProductsEntity productsEntity = (ProductsEntity) ((Either) availableProducts).getOrNull();
                if (productsEntity == null || (emptyList = productsEntity.getProducts()) == null) {
                    emptyList = CollectionsKt.emptyList();
                }
                userDataSource3 = this.this$0.getUserDataSource();
                this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                this.L$1 = userEntity;
                this.L$2 = emptyList;
                this.label = 3;
                accountsNotBlocking = userDataSource3.getAccountsNotBlocking(this);
                break;
            case 3:
                List<ProductsEntity.Product> list2 = (List) this.L$2;
                UserEntity userEntity3 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                emptyList = list2;
                userEntity = userEntity3;
                accountsNotBlocking = obj;
                List list3 = (List) ((Either) accountsNotBlocking).getOrNull();
                ?? hasErrors = list3 != null ? isNotAttached.hasErrors(list3) : 1;
                switch (WhenMappings.$EnumSwitchMapping$0[this.$productIntroType.ordinal()]) {
                    case 1:
                        ProductIntroGia productIntroGia = ProductIntroGia.INSTANCE;
                        LifecycleOwner lifecycleOwner = this.$lifecycleOwner;
                        Observer<FeesUtils.FeesUI> observer = this.$feesObserver;
                        getStaticFeesUseCase = this.this$0.getStaticFeesUseCase;
                        trackers = this.this$0.trackers;
                        PlatformEntity platform = userEntity.getPlatform();
                        canBeCreated = this.this$0.canBeCreated(emptyList, ProductEntity.GiaDiscretionary, hasErrors);
                        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0);
                        final ProductIntroDetailViewModel productIntroDetailViewModel2 = this.this$0;
                        final ProductIntroType productIntroType = this.$productIntroType;
                        productIntro = productIntroGia.get(lifecycleOwner, observer, getStaticFeesUseCase, trackers, platform, canBeCreated, anonymousClass1, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit invokeSuspend$lambda$3;
                                invokeSuspend$lambda$3 = ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$3(ProductIntroDetailViewModel.this, productIntroType, (View) obj2);
                                return invokeSuspend$lambda$3;
                            }
                        });
                        list = emptyList;
                        i2 = hasErrors;
                        ProductIntroDetailViewModel productIntroDetailViewModel3 = this.this$0;
                        if (i2 != 0) {
                            productIntro = ProductIntro.copy$default(productIntro, null, null, CollectionsKt.plus((Collection) CollectionsKt.listOf(new ProductIntro.Notifications(CollectionsKt.listOf(new AlertRow(null, MfS.INSTANCE.m12700smithersCeaDx_A(MfSSmithersKey.INSTANCE.m13318getDashboardAccountsErrorMessageJxLJQgU(), new MfSParam[0]), AlertStyle.Warning.INSTANCE, null, false, 25, null)))), (Iterable) productIntro.getSections()), null, null, 27, null);
                        }
                        mutableStateFlow = productIntroDetailViewModel3.baseProductIntroFlow;
                        mutableStateFlow.tryEmit(productIntro);
                        if (this.$forceApplicationCreation) {
                            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                            this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                            this.L$2 = SpillingKt.nullOutSpilledVariable(list);
                            this.I$0 = i2;
                            this.label = 8;
                            createPortfolioApplication = this.this$0.createPortfolioApplication(this.$productIntroType, this);
                            break;
                        }
                        return Unit.INSTANCE;
                    case 2:
                        canBeCreated2 = this.this$0.canBeCreated(emptyList, ProductEntity.GiaExecutionOnly, hasErrors);
                        if (canBeCreated2) {
                            String m4toTextrcJrKQc = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16297getProductIntroCtaCreateShareInvestingGiaJxLJQgU(), new MfSParam[0]);
                            final ProductIntroDetailViewModel productIntroDetailViewModel4 = this.this$0;
                            final ProductIntroType productIntroType2 = this.$productIntroType;
                            stickyCtaModel = new StickyCTAs.StickyCtaModel(m4toTextrcJrKQc, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda18
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ProductIntroDetailViewModel.this.createPortfolio(productIntroType2);
                                }
                            });
                        } else {
                            stickyCtaModel = null;
                        }
                        if (FeatureProviders.INSTANCE.isEnabled(new Feature.CollectionProduct())) {
                            String m4toTextrcJrKQc2 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16299getProductIntroCtaRedirectToDiscoverGiaJxLJQgU(), new MfSParam[0]);
                            final ProductIntroDetailViewModel productIntroDetailViewModel5 = this.this$0;
                            r4 = new StickyCTAs.StickyCtaModel(m4toTextrcJrKQc2, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda1
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$5(ProductIntroDetailViewModel.this, view);
                                }
                            });
                        }
                        StickyCTAs.StickyCtaModel stickyCtaModel9 = r4;
                        ProductIntroGiaXo productIntroGiaXo = ProductIntroGiaXo.INSTANCE;
                        LifecycleOwner lifecycleOwner2 = this.$lifecycleOwner;
                        Observer<FeesUtils.FeesUI> observer2 = this.$feesObserver;
                        appRouter = this.this$0.getAppRouter();
                        trackers2 = this.this$0.trackers;
                        productIntro = productIntroGiaXo.get(lifecycleOwner2, observer2, appRouter, trackers2, userEntity.getPlatform(), stickyCtaModel, stickyCtaModel9);
                        list = emptyList;
                        i2 = hasErrors;
                        ProductIntroDetailViewModel productIntroDetailViewModel32 = this.this$0;
                        if (i2 != 0) {
                        }
                        mutableStateFlow = productIntroDetailViewModel32.baseProductIntroFlow;
                        mutableStateFlow.tryEmit(productIntro);
                        if (this.$forceApplicationCreation) {
                        }
                        return Unit.INSTANCE;
                    case 3:
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                        this.L$2 = emptyList;
                        this.I$0 = hasErrors;
                        this.label = 4;
                        mustBePatched = this.this$0.mustBePatched(emptyList, ProductEntity.IsaDiscretionary, hasErrors, this);
                        if (mustBePatched != coroutine_suspended) {
                            int i3 = hasErrors;
                            userEntity2 = userEntity;
                            i = i3;
                            final ProductIntroDetailViewModel productIntroDetailViewModel6 = this.this$0;
                            LifecycleOwner lifecycleOwner3 = this.$lifecycleOwner;
                            Observer<FeesUtils.FeesUI> observer3 = this.$feesObserver;
                            final ProductIntroType productIntroType3 = this.$productIntroType;
                            PortfolioApplicationEntity portfolioApplicationEntity = (PortfolioApplicationEntity) mustBePatched;
                            canBeCreated6 = productIntroDetailViewModel6.canBeCreated(emptyList, ProductEntity.IsaDiscretionary, i == 0);
                            if (canBeCreated6) {
                                stickyCtaModel3 = null;
                                invokeSuspend$lambda$9$transferCta = invokeSuspend$lambda$9$transferCta(productIntroDetailViewModel6, productIntroType3, portfolioApplicationEntity, canBeCreated6, i != 0);
                            } else {
                                invokeSuspend$lambda$9$transferCta = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16292getProductIntroCtaCreateManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda2
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ProductIntroDetailViewModel.this.createPortfolio(productIntroType3);
                                    }
                                });
                                stickyCtaModel3 = invokeSuspend$lambda$9$transferCta(productIntroDetailViewModel6, productIntroType3, portfolioApplicationEntity, canBeCreated6, i != 0);
                            }
                            ProductIntroIsa productIntroIsa = ProductIntroIsa.INSTANCE;
                            getStaticFeesUseCase5 = productIntroDetailViewModel6.getStaticFeesUseCase;
                            trackers8 = productIntroDetailViewModel6.trackers;
                            productIntro = productIntroIsa.get(lifecycleOwner3, observer3, getStaticFeesUseCase5, trackers8, new ProductIntroDetailViewModel$renderInfo$1$3$2(productIntroDetailViewModel6), invokeSuspend$lambda$9$transferCta, stickyCtaModel3);
                            i2 = i;
                            list = emptyList;
                            userEntity = userEntity2;
                            ProductIntroDetailViewModel productIntroDetailViewModel322 = this.this$0;
                            if (i2 != 0) {
                            }
                            mutableStateFlow = productIntroDetailViewModel322.baseProductIntroFlow;
                            mutableStateFlow.tryEmit(productIntro);
                            if (this.$forceApplicationCreation) {
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 4:
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                        this.L$2 = emptyList;
                        this.I$0 = hasErrors;
                        this.label = 5;
                        mustBePatched2 = this.this$0.mustBePatched(emptyList, ProductEntity.IsaCash, hasErrors, this);
                        if (mustBePatched2 != coroutine_suspended) {
                            int i4 = hasErrors;
                            userEntity2 = userEntity;
                            i = i4;
                            final ProductIntroDetailViewModel productIntroDetailViewModel7 = this.this$0;
                            Function2<String, String, Unit> function2 = this.$onShowInfo;
                            final ProductIntroType productIntroType4 = this.$productIntroType;
                            PortfolioApplicationEntity portfolioApplicationEntity2 = (PortfolioApplicationEntity) mustBePatched2;
                            canBeCreated7 = productIntroDetailViewModel7.canBeCreated(emptyList, ProductEntity.IsaCash, i == 0);
                            if (canBeCreated7) {
                                StickyCTAs.StickyCtaModel invokeSuspend$lambda$14$transferCta$12 = invokeSuspend$lambda$14$transferCta$12(productIntroDetailViewModel7, productIntroType4, portfolioApplicationEntity2, canBeCreated7, i != 0);
                                stickyCtaModel4 = null;
                                stickyCtaModel5 = invokeSuspend$lambda$14$transferCta$12;
                            } else {
                                stickyCtaModel5 = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16290getProductIntroCtaCreateIsaCashJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda3
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ProductIntroDetailViewModel.this.createPortfolio(productIntroType4);
                                    }
                                });
                                stickyCtaModel4 = invokeSuspend$lambda$14$transferCta$12(productIntroDetailViewModel7, productIntroType4, portfolioApplicationEntity2, canBeCreated7, i != 0);
                            }
                            ProductIntroIsaCash productIntroIsaCash = ProductIntroIsaCash.INSTANCE;
                            trackers9 = productIntroDetailViewModel7.trackers;
                            productIntro = productIntroIsaCash.get(function2, trackers9, stickyCtaModel5, stickyCtaModel4);
                            i2 = i;
                            list = emptyList;
                            userEntity = userEntity2;
                            ProductIntroDetailViewModel productIntroDetailViewModel3222 = this.this$0;
                            if (i2 != 0) {
                            }
                            mutableStateFlow = productIntroDetailViewModel3222.baseProductIntroFlow;
                            mutableStateFlow.tryEmit(productIntro);
                            if (this.$forceApplicationCreation) {
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 5:
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                        this.L$2 = emptyList;
                        this.I$0 = hasErrors;
                        this.label = 6;
                        mustBePatched3 = this.this$0.mustBePatched(emptyList, ProductEntity.IsaExecutionOnly, hasErrors, this);
                        if (mustBePatched3 != coroutine_suspended) {
                            int i5 = hasErrors;
                            userEntity2 = userEntity;
                            i = i5;
                            final ProductIntroDetailViewModel productIntroDetailViewModel8 = this.this$0;
                            LifecycleOwner lifecycleOwner4 = this.$lifecycleOwner;
                            Observer<FeesUtils.FeesUI> observer4 = this.$feesObserver;
                            final ProductIntroType productIntroType5 = this.$productIntroType;
                            PortfolioApplicationEntity portfolioApplicationEntity3 = (PortfolioApplicationEntity) mustBePatched3;
                            canBeCreated8 = productIntroDetailViewModel8.canBeCreated(emptyList, ProductEntity.IsaExecutionOnly, i == 0);
                            if (canBeCreated8) {
                                StickyCTAs.StickyCtaModel invokeSuspend$lambda$20$transferCta$17 = invokeSuspend$lambda$20$transferCta$17(productIntroDetailViewModel8, productIntroType5, portfolioApplicationEntity3, canBeCreated8, i != 0);
                                stickyCtaModel6 = FeatureProviders.INSTANCE.isEnabled(new Feature.CollectionProduct()) ? new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16300getProductIntroCtaRedirectToDiscoverIsaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda5
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$20$lambda$19(ProductIntroDetailViewModel.this, view);
                                    }
                                }) : null;
                                stickyCtaModel7 = invokeSuspend$lambda$20$transferCta$17;
                            } else {
                                stickyCtaModel7 = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16298getProductIntroCtaCreateShareInvestingIsaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda4
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ProductIntroDetailViewModel.this.createPortfolio(productIntroType5);
                                    }
                                });
                                stickyCtaModel6 = invokeSuspend$lambda$20$transferCta$17(productIntroDetailViewModel8, productIntroType5, portfolioApplicationEntity3, canBeCreated8, i != 0);
                            }
                            ProductIntroIsaXo productIntroIsaXo = ProductIntroIsaXo.INSTANCE;
                            appRouter2 = productIntroDetailViewModel8.getAppRouter();
                            trackers10 = productIntroDetailViewModel8.trackers;
                            productIntro = productIntroIsaXo.get(lifecycleOwner4, observer4, appRouter2, trackers10, stickyCtaModel7, stickyCtaModel6);
                            i2 = i;
                            list = emptyList;
                            userEntity = userEntity2;
                            ProductIntroDetailViewModel productIntroDetailViewModel32222 = this.this$0;
                            if (i2 != 0) {
                            }
                            mutableStateFlow = productIntroDetailViewModel32222.baseProductIntroFlow;
                            mutableStateFlow.tryEmit(productIntro);
                            if (this.$forceApplicationCreation) {
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 6:
                        this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(userEntity);
                        this.L$2 = emptyList;
                        this.I$0 = hasErrors;
                        this.label = 7;
                        mustBePatched4 = this.this$0.mustBePatched(emptyList, ProductEntity.JisaDiscretionary, hasErrors, this);
                        if (mustBePatched4 != coroutine_suspended) {
                            int i6 = hasErrors;
                            userEntity2 = userEntity;
                            i = i6;
                            final ProductIntroDetailViewModel productIntroDetailViewModel9 = this.this$0;
                            LifecycleOwner lifecycleOwner5 = this.$lifecycleOwner;
                            Observer<FeesUtils.FeesUI> observer5 = this.$feesObserver;
                            final ProductIntroType productIntroType6 = this.$productIntroType;
                            PortfolioApplicationEntity portfolioApplicationEntity4 = (PortfolioApplicationEntity) mustBePatched4;
                            canBeCreated9 = productIntroDetailViewModel9.canBeCreated(emptyList, ProductEntity.JisaDiscretionary, i == 0);
                            if (canBeCreated9) {
                                stickyCtaModel8 = null;
                                invokeSuspend$lambda$25$transferCta$23 = invokeSuspend$lambda$25$transferCta$23(productIntroDetailViewModel9, productIntroType6, portfolioApplicationEntity4, canBeCreated9, i != 0);
                            } else {
                                invokeSuspend$lambda$25$transferCta$23 = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16293getProductIntroCtaCreateManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda6
                                    @Override // android.view.View.OnClickListener
                                    public final void onClick(View view) {
                                        ProductIntroDetailViewModel.this.createPortfolio(productIntroType6);
                                    }
                                });
                                stickyCtaModel8 = invokeSuspend$lambda$25$transferCta$23(productIntroDetailViewModel9, productIntroType6, portfolioApplicationEntity4, canBeCreated9, i != 0);
                            }
                            ProductIntroJisa productIntroJisa = ProductIntroJisa.INSTANCE;
                            getStaticFeesUseCase6 = productIntroDetailViewModel9.getStaticFeesUseCase;
                            trackers11 = productIntroDetailViewModel9.trackers;
                            productIntro = productIntroJisa.get(lifecycleOwner5, observer5, getStaticFeesUseCase6, trackers11, new ProductIntroDetailViewModel$renderInfo$1$6$2(productIntroDetailViewModel9), invokeSuspend$lambda$25$transferCta$23, stickyCtaModel8);
                            i2 = i;
                            list = emptyList;
                            userEntity = userEntity2;
                            ProductIntroDetailViewModel productIntroDetailViewModel322222 = this.this$0;
                            if (i2 != 0) {
                            }
                            mutableStateFlow = productIntroDetailViewModel322222.baseProductIntroFlow;
                            mutableStateFlow.tryEmit(productIntro);
                            if (this.$forceApplicationCreation) {
                            }
                            return Unit.INSTANCE;
                        }
                        return coroutine_suspended;
                    case 7:
                        ProductIntroPip productIntroPip = ProductIntroPip.INSTANCE;
                        LifecycleOwner lifecycleOwner6 = this.$lifecycleOwner;
                        Observer<FeesUtils.FeesUI> observer6 = this.$feesObserver;
                        datamanager = this.this$0.datamanager;
                        getCustomManagementFeesUseCase = this.this$0.getManagementFeesUseCase;
                        trackers3 = this.this$0.trackers;
                        canBeCreated3 = this.this$0.canBeCreated(emptyList, ProductEntity.PipDiscretionary, hasErrors);
                        AnonymousClass7 anonymousClass7 = new AnonymousClass7(this.this$0);
                        final ProductIntroDetailViewModel productIntroDetailViewModel10 = this.this$0;
                        final ProductIntroType productIntroType7 = this.$productIntroType;
                        productIntro = productIntroPip.get(lifecycleOwner6, observer6, datamanager, getCustomManagementFeesUseCase, trackers3, canBeCreated3, anonymousClass7, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit invokeSuspend$lambda$26;
                                invokeSuspend$lambda$26 = ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$26(ProductIntroDetailViewModel.this, productIntroType7, (View) obj2);
                                return invokeSuspend$lambda$26;
                            }
                        });
                        list = emptyList;
                        i2 = hasErrors;
                        ProductIntroDetailViewModel productIntroDetailViewModel3222222 = this.this$0;
                        if (i2 != 0) {
                        }
                        mutableStateFlow = productIntroDetailViewModel3222222.baseProductIntroFlow;
                        mutableStateFlow.tryEmit(productIntro);
                        if (this.$forceApplicationCreation) {
                        }
                        return Unit.INSTANCE;
                    case 8:
                        canBeCreated4 = this.this$0.canBeCreated(emptyList, ProductEntity.SIPPDiscretionary, hasErrors);
                        if (canBeCreated4) {
                            String m4toTextrcJrKQc3 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16296getProductIntroCtaCreateManagedPortfoliosSippJxLJQgU(), new MfSParam[0]);
                            final ProductIntroDetailViewModel productIntroDetailViewModel11 = this.this$0;
                            final ProductIntroType productIntroType8 = this.$productIntroType;
                            invokeSuspend$transferCta$29 = new StickyCTAs.StickyCtaModel(m4toTextrcJrKQc3, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda8
                                @Override // android.view.View.OnClickListener
                                public final void onClick(View view) {
                                    ProductIntroDetailViewModel.this.createPortfolio(productIntroType8);
                                }
                            });
                            stickyCtaModel2 = invokeSuspend$transferCta$29(this.this$0, hasErrors);
                        } else {
                            stickyCtaModel2 = null;
                            invokeSuspend$transferCta$29 = invokeSuspend$transferCta$29(this.this$0, hasErrors);
                        }
                        ProductIntroSipp productIntroSipp = ProductIntroSipp.INSTANCE;
                        LifecycleOwner lifecycleOwner7 = this.$lifecycleOwner;
                        Observer<FeesUtils.FeesUI> observer7 = this.$feesObserver;
                        getStaticFeesUseCase2 = this.this$0.getStaticFeesUseCase;
                        trackers4 = this.this$0.trackers;
                        productIntro = productIntroSipp.get(lifecycleOwner7, observer7, getStaticFeesUseCase2, trackers4, new AnonymousClass10(this.this$0), invokeSuspend$transferCta$29, stickyCtaModel2);
                        list = emptyList;
                        i2 = hasErrors;
                        ProductIntroDetailViewModel productIntroDetailViewModel32222222 = this.this$0;
                        if (i2 != 0) {
                        }
                        mutableStateFlow = productIntroDetailViewModel32222222.baseProductIntroFlow;
                        mutableStateFlow.tryEmit(productIntro);
                        if (this.$forceApplicationCreation) {
                        }
                        return Unit.INSTANCE;
                    case 9:
                        String m4toTextrcJrKQc4 = isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16308getProductIntroCtaTransferSippV2JxLJQgU(), new MfSParam[0]);
                        final ProductIntroDetailViewModel productIntroDetailViewModel12 = this.this$0;
                        StickyCTAs.StickyCtaModel stickyCtaModel10 = new StickyCTAs.StickyCtaModel(m4toTextrcJrKQc4, new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda14
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) {
                                ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$31(ProductIntroDetailViewModel.this, view);
                            }
                        });
                        ProductIntroSipp productIntroSipp2 = ProductIntroSipp.INSTANCE;
                        LifecycleOwner lifecycleOwner8 = this.$lifecycleOwner;
                        Observer<FeesUtils.FeesUI> observer8 = this.$feesObserver;
                        getStaticFeesUseCase3 = this.this$0.getStaticFeesUseCase;
                        trackers5 = this.this$0.trackers;
                        productIntro = productIntroSipp2.get(lifecycleOwner8, observer8, getStaticFeesUseCase3, trackers5, new AnonymousClass11(this.this$0), stickyCtaModel10, null);
                        list = emptyList;
                        i2 = hasErrors;
                        ProductIntroDetailViewModel productIntroDetailViewModel322222222 = this.this$0;
                        if (i2 != 0) {
                        }
                        mutableStateFlow = productIntroDetailViewModel322222222.baseProductIntroFlow;
                        mutableStateFlow.tryEmit(productIntro);
                        if (this.$forceApplicationCreation) {
                        }
                        return Unit.INSTANCE;
                    case 10:
                        ProductIntroLifeInsurance productIntroLifeInsurance = ProductIntroLifeInsurance.INSTANCE;
                        trackers6 = this.this$0.trackers;
                        final ProductIntroDetailViewModel productIntroDetailViewModel13 = this.this$0;
                        Function1<? super ProductIntroRoute, Unit> function1 = new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit invokeSuspend$lambda$32;
                                invokeSuspend$lambda$32 = ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$32(ProductIntroDetailViewModel.this, (ProductIntroRoute) obj2);
                                return invokeSuspend$lambda$32;
                            }
                        };
                        AnonymousClass13 anonymousClass13 = new AnonymousClass13(this.this$0);
                        final ProductIntroDetailViewModel productIntroDetailViewModel14 = this.this$0;
                        final ProductIntroType productIntroType9 = this.$productIntroType;
                        productIntro = productIntroLifeInsurance.get(trackers6, function1, anonymousClass13, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit invokeSuspend$lambda$33;
                                invokeSuspend$lambda$33 = ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$33(ProductIntroDetailViewModel.this, productIntroType9, (View) obj2);
                                return invokeSuspend$lambda$33;
                            }
                        });
                        list = emptyList;
                        i2 = hasErrors;
                        ProductIntroDetailViewModel productIntroDetailViewModel3222222222 = this.this$0;
                        if (i2 != 0) {
                        }
                        mutableStateFlow = productIntroDetailViewModel3222222222.baseProductIntroFlow;
                        mutableStateFlow.tryEmit(productIntro);
                        if (this.$forceApplicationCreation) {
                        }
                        return Unit.INSTANCE;
                    case 11:
                        ProductIntroGiaAdviceAndExecution productIntroGiaAdviceAndExecution = ProductIntroGiaAdviceAndExecution.INSTANCE;
                        LifecycleOwner lifecycleOwner9 = this.$lifecycleOwner;
                        Observer<FeesUtils.FeesUI> observer9 = this.$feesObserver;
                        getStaticFeesUseCase4 = this.this$0.getStaticFeesUseCase;
                        trackers7 = this.this$0.trackers;
                        PlatformEntity platform2 = userEntity.getPlatform();
                        canBeCreated5 = this.this$0.canBeCreated(emptyList, ProductEntity.GiaAdviceAndExecution, hasErrors);
                        AnonymousClass15 anonymousClass15 = new AnonymousClass15(this.this$0);
                        final ProductIntroDetailViewModel productIntroDetailViewModel15 = this.this$0;
                        final ProductIntroType productIntroType10 = this.$productIntroType;
                        productIntro = productIntroGiaAdviceAndExecution.get(lifecycleOwner9, observer9, getStaticFeesUseCase4, trackers7, platform2, canBeCreated5, anonymousClass15, new Function1() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                Unit invokeSuspend$lambda$34;
                                invokeSuspend$lambda$34 = ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$34(ProductIntroDetailViewModel.this, productIntroType10, (View) obj2);
                                return invokeSuspend$lambda$34;
                            }
                        });
                        list = emptyList;
                        i2 = hasErrors;
                        ProductIntroDetailViewModel productIntroDetailViewModel32222222222 = this.this$0;
                        if (i2 != 0) {
                        }
                        mutableStateFlow = productIntroDetailViewModel32222222222.baseProductIntroFlow;
                        mutableStateFlow.tryEmit(productIntro);
                        if (this.$forceApplicationCreation) {
                        }
                        return Unit.INSTANCE;
                    default:
                        throw new NoWhenBranchMatchedException();
                }
            case 4:
                i = this.I$0;
                emptyList = (List) this.L$2;
                userEntity2 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                mustBePatched = obj;
                final ProductIntroDetailViewModel productIntroDetailViewModel62 = this.this$0;
                LifecycleOwner lifecycleOwner32 = this.$lifecycleOwner;
                Observer<FeesUtils.FeesUI> observer32 = this.$feesObserver;
                final ProductIntroType productIntroType32 = this.$productIntroType;
                PortfolioApplicationEntity portfolioApplicationEntity5 = (PortfolioApplicationEntity) mustBePatched;
                canBeCreated6 = productIntroDetailViewModel62.canBeCreated(emptyList, ProductEntity.IsaDiscretionary, i == 0);
                if (canBeCreated6) {
                }
                ProductIntroIsa productIntroIsa2 = ProductIntroIsa.INSTANCE;
                getStaticFeesUseCase5 = productIntroDetailViewModel62.getStaticFeesUseCase;
                trackers8 = productIntroDetailViewModel62.trackers;
                productIntro = productIntroIsa2.get(lifecycleOwner32, observer32, getStaticFeesUseCase5, trackers8, new ProductIntroDetailViewModel$renderInfo$1$3$2(productIntroDetailViewModel62), invokeSuspend$lambda$9$transferCta, stickyCtaModel3);
                i2 = i;
                list = emptyList;
                userEntity = userEntity2;
                ProductIntroDetailViewModel productIntroDetailViewModel322222222222 = this.this$0;
                if (i2 != 0) {
                }
                mutableStateFlow = productIntroDetailViewModel322222222222.baseProductIntroFlow;
                mutableStateFlow.tryEmit(productIntro);
                if (this.$forceApplicationCreation) {
                }
                return Unit.INSTANCE;
            case 5:
                i = this.I$0;
                emptyList = (List) this.L$2;
                userEntity2 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                mustBePatched2 = obj;
                final ProductIntroDetailViewModel productIntroDetailViewModel72 = this.this$0;
                Function2<String, String, Unit> function22 = this.$onShowInfo;
                final ProductIntroType productIntroType42 = this.$productIntroType;
                PortfolioApplicationEntity portfolioApplicationEntity22 = (PortfolioApplicationEntity) mustBePatched2;
                canBeCreated7 = productIntroDetailViewModel72.canBeCreated(emptyList, ProductEntity.IsaCash, i == 0);
                if (canBeCreated7) {
                }
                ProductIntroIsaCash productIntroIsaCash2 = ProductIntroIsaCash.INSTANCE;
                trackers9 = productIntroDetailViewModel72.trackers;
                productIntro = productIntroIsaCash2.get(function22, trackers9, stickyCtaModel5, stickyCtaModel4);
                i2 = i;
                list = emptyList;
                userEntity = userEntity2;
                ProductIntroDetailViewModel productIntroDetailViewModel3222222222222 = this.this$0;
                if (i2 != 0) {
                }
                mutableStateFlow = productIntroDetailViewModel3222222222222.baseProductIntroFlow;
                mutableStateFlow.tryEmit(productIntro);
                if (this.$forceApplicationCreation) {
                }
                return Unit.INSTANCE;
            case 6:
                i = this.I$0;
                emptyList = (List) this.L$2;
                userEntity2 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                mustBePatched3 = obj;
                final ProductIntroDetailViewModel productIntroDetailViewModel82 = this.this$0;
                LifecycleOwner lifecycleOwner42 = this.$lifecycleOwner;
                Observer<FeesUtils.FeesUI> observer42 = this.$feesObserver;
                final ProductIntroType productIntroType52 = this.$productIntroType;
                PortfolioApplicationEntity portfolioApplicationEntity32 = (PortfolioApplicationEntity) mustBePatched3;
                canBeCreated8 = productIntroDetailViewModel82.canBeCreated(emptyList, ProductEntity.IsaExecutionOnly, i == 0);
                if (canBeCreated8) {
                }
                ProductIntroIsaXo productIntroIsaXo2 = ProductIntroIsaXo.INSTANCE;
                appRouter2 = productIntroDetailViewModel82.getAppRouter();
                trackers10 = productIntroDetailViewModel82.trackers;
                productIntro = productIntroIsaXo2.get(lifecycleOwner42, observer42, appRouter2, trackers10, stickyCtaModel7, stickyCtaModel6);
                i2 = i;
                list = emptyList;
                userEntity = userEntity2;
                ProductIntroDetailViewModel productIntroDetailViewModel32222222222222 = this.this$0;
                if (i2 != 0) {
                }
                mutableStateFlow = productIntroDetailViewModel32222222222222.baseProductIntroFlow;
                mutableStateFlow.tryEmit(productIntro);
                if (this.$forceApplicationCreation) {
                }
                return Unit.INSTANCE;
            case 7:
                i = this.I$0;
                emptyList = (List) this.L$2;
                userEntity2 = (UserEntity) this.L$1;
                ResultKt.throwOnFailure(obj);
                mustBePatched4 = obj;
                final ProductIntroDetailViewModel productIntroDetailViewModel92 = this.this$0;
                LifecycleOwner lifecycleOwner52 = this.$lifecycleOwner;
                Observer<FeesUtils.FeesUI> observer52 = this.$feesObserver;
                final ProductIntroType productIntroType62 = this.$productIntroType;
                PortfolioApplicationEntity portfolioApplicationEntity42 = (PortfolioApplicationEntity) mustBePatched4;
                canBeCreated9 = productIntroDetailViewModel92.canBeCreated(emptyList, ProductEntity.JisaDiscretionary, i == 0);
                if (canBeCreated9) {
                }
                ProductIntroJisa productIntroJisa2 = ProductIntroJisa.INSTANCE;
                getStaticFeesUseCase6 = productIntroDetailViewModel92.getStaticFeesUseCase;
                trackers11 = productIntroDetailViewModel92.trackers;
                productIntro = productIntroJisa2.get(lifecycleOwner52, observer52, getStaticFeesUseCase6, trackers11, new ProductIntroDetailViewModel$renderInfo$1$6$2(productIntroDetailViewModel92), invokeSuspend$lambda$25$transferCta$23, stickyCtaModel8);
                i2 = i;
                list = emptyList;
                userEntity = userEntity2;
                ProductIntroDetailViewModel productIntroDetailViewModel322222222222222 = this.this$0;
                if (i2 != 0) {
                }
                mutableStateFlow = productIntroDetailViewModel322222222222222.baseProductIntroFlow;
                mutableStateFlow.tryEmit(productIntro);
                if (this.$forceApplicationCreation) {
                }
                return Unit.INSTANCE;
            case 8:
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$1, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<ProductIntroDetailViewModel.Action, Unit> {
        AnonymousClass1(Object obj) {
            super(1, obj, ProductIntroDetailViewModel.class, "onAction", "onAction(Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProductIntroDetailViewModel.Action action) {
            invoke2(action);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ProductIntroDetailViewModel.Action p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((ProductIntroDetailViewModel) this.receiver).onAction(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$3(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, View view) {
        productIntroDetailViewModel.createPortfolio(productIntroType);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$5(ProductIntroDetailViewModel productIntroDetailViewModel, View view) {
        AppRouter appRouter;
        appRouter = productIntroDetailViewModel.getAppRouter();
        AppRouter.navigateTo$default(appRouter, view.getContext(), new AppRoute.RouteToDiscoverXOProduct(XOProductEntity.Gia, null, null), false, 4, null);
    }

    private static final StickyCTAs.StickyCtaModel invokeSuspend$lambda$9$transferCta(final ProductIntroDetailViewModel productIntroDetailViewModel, final ProductIntroType productIntroType, final PortfolioApplicationEntity portfolioApplicationEntity, final boolean z, boolean z2) {
        StickyCTAs.StickyCtaModel stickyCtaModel = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16304getProductIntroCtaTransferManagedPortfoliosIsaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$9$transferCta$lambda$6(ProductIntroDetailViewModel.this, productIntroType, portfolioApplicationEntity, z, view);
            }
        });
        if (z2) {
            return null;
        }
        return stickyCtaModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$9$transferCta$lambda$6(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, PortfolioApplicationEntity portfolioApplicationEntity, boolean z, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        productIntroDetailViewModel.transferPortfolio(context, productIntroType, portfolioApplicationEntity, z);
    }

    private static final StickyCTAs.StickyCtaModel invokeSuspend$lambda$14$transferCta$12(final ProductIntroDetailViewModel productIntroDetailViewModel, final ProductIntroType productIntroType, final PortfolioApplicationEntity portfolioApplicationEntity, final boolean z, boolean z2) {
        StickyCTAs.StickyCtaModel stickyCtaModel = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16303getProductIntroCtaTransferIsaCashJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda11
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$14$transferCta$12$lambda$10(ProductIntroDetailViewModel.this, productIntroType, portfolioApplicationEntity, z, view);
            }
        });
        if (z2) {
            return null;
        }
        return stickyCtaModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$14$transferCta$12$lambda$10(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, PortfolioApplicationEntity portfolioApplicationEntity, boolean z, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        productIntroDetailViewModel.transferPortfolio(context, productIntroType, portfolioApplicationEntity, z);
    }

    private static final StickyCTAs.StickyCtaModel invokeSuspend$lambda$20$transferCta$17(final ProductIntroDetailViewModel productIntroDetailViewModel, final ProductIntroType productIntroType, final PortfolioApplicationEntity portfolioApplicationEntity, final boolean z, boolean z2) {
        StickyCTAs.StickyCtaModel stickyCtaModel = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16307getProductIntroCtaTransferShareInvestingIsaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda12
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$20$transferCta$17$lambda$15(ProductIntroDetailViewModel.this, productIntroType, portfolioApplicationEntity, z, view);
            }
        });
        if (z2) {
            return null;
        }
        return stickyCtaModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$20$transferCta$17$lambda$15(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, PortfolioApplicationEntity portfolioApplicationEntity, boolean z, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        productIntroDetailViewModel.transferPortfolio(context, productIntroType, portfolioApplicationEntity, z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$20$lambda$19(ProductIntroDetailViewModel productIntroDetailViewModel, View view) {
        AppRouter appRouter;
        appRouter = productIntroDetailViewModel.getAppRouter();
        AppRouter.navigateTo$default(appRouter, view.getContext(), new AppRoute.RouteToDiscoverXOProduct(XOProductEntity.Isa, null, null), false, 4, null);
    }

    private static final StickyCTAs.StickyCtaModel invokeSuspend$lambda$25$transferCta$23(final ProductIntroDetailViewModel productIntroDetailViewModel, final ProductIntroType productIntroType, final PortfolioApplicationEntity portfolioApplicationEntity, final boolean z, boolean z2) {
        StickyCTAs.StickyCtaModel stickyCtaModel = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16305getProductIntroCtaTransferManagedPortfoliosJisaJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda9
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$lambda$25$transferCta$23$lambda$21(ProductIntroDetailViewModel.this, productIntroType, portfolioApplicationEntity, z, view);
            }
        });
        if (z2) {
            return null;
        }
        return stickyCtaModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$25$transferCta$23$lambda$21(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, PortfolioApplicationEntity portfolioApplicationEntity, boolean z, View view) {
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        productIntroDetailViewModel.transferPortfolio(context, productIntroType, portfolioApplicationEntity, z);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$7, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass7 extends FunctionReferenceImpl implements Function1<ProductIntroDetailViewModel.Action, Unit> {
        AnonymousClass7(Object obj) {
            super(1, obj, ProductIntroDetailViewModel.class, "onAction", "onAction(Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProductIntroDetailViewModel.Action action) {
            invoke2(action);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ProductIntroDetailViewModel.Action p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((ProductIntroDetailViewModel) this.receiver).onAction(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$26(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, View view) {
        productIntroDetailViewModel.createPortfolio(productIntroType);
        return Unit.INSTANCE;
    }

    private static final StickyCTAs.StickyCtaModel invokeSuspend$transferCta$29(final ProductIntroDetailViewModel productIntroDetailViewModel, boolean z) {
        StickyCTAs.StickyCtaModel stickyCtaModel = new StickyCTAs.StickyCtaModel(isNotAttached.m4toTextrcJrKQc(MfSSmithersKey.INSTANCE.m16306getProductIntroCtaTransferManagedPortfoliosSippJxLJQgU(), new MfSParam[0]), new View.OnClickListener() { // from class: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$$ExternalSyntheticLambda10
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ProductIntroDetailViewModel$renderInfo$1.invokeSuspend$transferCta$29$lambda$27(ProductIntroDetailViewModel.this, view);
            }
        });
        if (z) {
            return null;
        }
        return stickyCtaModel;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$transferCta$29$lambda$27(ProductIntroDetailViewModel productIntroDetailViewModel, View view) {
        AppRouter appRouter;
        appRouter = productIntroDetailViewModel.getAppRouter();
        AppRouter.navigateTo$default(appRouter, view.getContext(), new AppRoute.RouteToPension(AppRoute.RouteToPension.Variant.TransferOnly), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$10, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass10 extends FunctionReferenceImpl implements Function1<ProductIntroDetailViewModel.Action, Unit> {
        AnonymousClass10(Object obj) {
            super(1, obj, ProductIntroDetailViewModel.class, "onAction", "onAction(Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProductIntroDetailViewModel.Action action) {
            invoke2(action);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ProductIntroDetailViewModel.Action p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((ProductIntroDetailViewModel) this.receiver).onAction(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void invokeSuspend$lambda$31(ProductIntroDetailViewModel productIntroDetailViewModel, View view) {
        AppRouter appRouter;
        appRouter = productIntroDetailViewModel.getAppRouter();
        AppRouter.navigateTo$default(appRouter, view.getContext(), new AppRoute.RouteToCreatePensionLandingPage(), false, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$11, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass11 extends FunctionReferenceImpl implements Function1<ProductIntroDetailViewModel.Action, Unit> {
        AnonymousClass11(Object obj) {
            super(1, obj, ProductIntroDetailViewModel.class, "onAction", "onAction(Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProductIntroDetailViewModel.Action action) {
            invoke2(action);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ProductIntroDetailViewModel.Action p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((ProductIntroDetailViewModel) this.receiver).onAction(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$13, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass13 extends FunctionReferenceImpl implements Function1<ProductIntroDetailViewModel.Action, Unit> {
        AnonymousClass13(Object obj) {
            super(1, obj, ProductIntroDetailViewModel.class, "onAction", "onAction(Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProductIntroDetailViewModel.Action action) {
            invoke2(action);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ProductIntroDetailViewModel.Action p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((ProductIntroDetailViewModel) this.receiver).onAction(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$32(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroRoute productIntroRoute) {
        NavigationFlow navigationFlow;
        navigationFlow = productIntroDetailViewModel.getNavigationFlow();
        NavigationFlow.goToRoute$default(navigationFlow, productIntroRoute, null, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$33(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, View view) {
        AppRouter appRouter;
        if (!FeatureProviders.INSTANCE.isEnabled(new Feature.LifeInsuranceEnabled())) {
            appRouter = productIntroDetailViewModel.getAppRouter();
            AppRouter.navigateTo$default(appRouter, view.getContext(), new AppRoute.ModalRouteContactUs(ContactUsBottomSheet.Holder.ProductDetail, null, ProductIntroUtils.INSTANCE.toBookACallReason(productIntroType), false, 10, null), false, 4, null);
        } else {
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            productIntroDetailViewModel.navigateToLifeInsuranceConsent(context);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ProductIntroDetailViewModel.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* renamed from: com.moneyfarm.sections.newproductintro.detail.ProductIntroDetailViewModel$renderInfo$1$15, reason: invalid class name */
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class AnonymousClass15 extends FunctionReferenceImpl implements Function1<ProductIntroDetailViewModel.Action, Unit> {
        AnonymousClass15(Object obj) {
            super(1, obj, ProductIntroDetailViewModel.class, "onAction", "onAction(Lcom/moneyfarm/sections/newproductintro/detail/ProductIntroDetailViewModel$Action;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProductIntroDetailViewModel.Action action) {
            invoke2(action);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(ProductIntroDetailViewModel.Action p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((ProductIntroDetailViewModel) this.receiver).onAction(p0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$34(ProductIntroDetailViewModel productIntroDetailViewModel, ProductIntroType productIntroType, View view) {
        productIntroDetailViewModel.createPortfolio(productIntroType);
        return Unit.INSTANCE;
    }
}

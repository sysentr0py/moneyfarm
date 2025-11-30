package com.moneyfarm.sections.productlist;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.DomainmodelExtensionsKt;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioTypeEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.products.ProductsEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.sorters.ProductSorters;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.dashboard.shared.models.AbsDashboardViewHolderModel;
import com.moneyfarm.sections.dashboard.shared.models.ProductListHeaderRow;
import com.moneyfarm.sections.productlist.ProductListViewModel;
import com.moneyfarm.ui.viewholder.ViewHolderState;
import com.rudderstack.android.sdk.core.ecomm.ECommerceParamNames;
import com.salesforce.marketingcloud.analytics.stats.b;
import io.sentry.SentryBaseEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ProductListViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.productlist.ProductListViewModel$fetchContents$1", f = "ProductListViewModel.kt", i = {1, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {b.l, 115, 127, 128}, m = "invokeSuspend", n = {"this_$iv", SentryBaseEvent.JsonKeys.USER, "$i$f$fold", "$i$a$-fold-ProductListViewModel$fetchContents$1$3", "this_$iv", SentryBaseEvent.JsonKeys.USER, ECommerceParamNames.PRODUCTS, "$i$f$fold", "$i$a$-fold-ProductListViewModel$fetchContents$1$3", "this_$iv", SentryBaseEvent.JsonKeys.USER, "accounts", ECommerceParamNames.PRODUCTS, "$i$f$fold", "$i$a$-fold-ProductListViewModel$fetchContents$1$3"}, s = {"L$0", "L$2", "I$0", "I$1", "L$0", "L$2", "L$3", "I$0", "I$1", "L$0", "L$2", "L$3", "L$4", "I$0", "I$1"})
/* loaded from: classes10.dex */
public final class ProductListViewModel$fetchContents$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ ProductListViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductListViewModel$fetchContents$1(ProductListViewModel productListViewModel, Continuation<? super ProductListViewModel$fetchContents$1> continuation) {
        super(2, continuation);
        this.this$0 = productListViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ProductListViewModel$fetchContents$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ProductListViewModel$fetchContents$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:102:0x00b6, code lost:
    
        if (r2 == r1) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x015f, code lost:
    
        if (com.moneyfarm.core.facilities.featureproviding.FeatureProviders.INSTANCE.isEnabled(new com.moneyfarm.core.facilities.featureproviding.Feature.SippV2()) == false) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x0164, code lost:
    
        r6 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01a3, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r15.getId(), com.moneyfarm.domain.entities.product.ProductEntity.SIPPDiscretionaryV2FAD.getKey()) != false) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01b4, code lost:
    
        if (r10.getPlatform() != com.moneyfarm.domain.entities.PlatformEntity.IT) goto L44;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:10:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0317 A[LOOP:0: B:12:0x025f->B:14:0x0317, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0354 A[EDGE_INSN: B:15:0x0354->B:16:0x0354 BREAK  A[LOOP:0: B:12:0x025f->B:14:0x0317], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x01f1  */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        UserDataSource userDataSource;
        Object user;
        MutableStateFlow mutableStateFlow2;
        Object value;
        UserDataSource userDataSource2;
        Object availableProducts;
        Either either;
        int i;
        ProductListViewModel productListViewModel;
        UserEntity userEntity;
        int i2;
        ProductsEntity productsEntity;
        boolean z;
        boolean z2;
        List sortedWith;
        UserDataSource userDataSource3;
        Object accounts;
        int i3;
        UserEntity userEntity2;
        ProductListViewModel productListViewModel2;
        Either either2;
        boolean isEnabled;
        Either either3;
        Object value2;
        UserDataSource userDataSource4;
        Object activePortfolioApplications;
        List list;
        List list2;
        UserEntity userEntity3;
        ProductListViewModel productListViewModel3;
        ?? r17;
        ?? r16;
        Either either4;
        Object value3;
        List list3;
        MutableStateFlow mutableStateFlow3;
        Object value4;
        ProductListViewModel.UIState uIState;
        Map<ProductListViewModel.UIState.DataSet, ProductListHeaderRow> mapOf;
        List products;
        List products2;
        Map<ProductListViewModel.UIState.DataSet, ? extends List<? extends AbsDashboardViewHolderModel>> mapOf2;
        ViewHolderState viewHolderState;
        ProductListViewModel.UIState.DataSet selectedDataSet;
        Map createMapBuilder;
        List faqs;
        List info;
        List faqs2;
        List info2;
        ProductListViewModel$fetchContents$1 productListViewModel$fetchContents$1 = this;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = productListViewModel$fetchContents$1.label;
        int i5 = 2;
        boolean z3 = false;
        boolean z4 = true;
        if (i4 == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = productListViewModel$fetchContents$1.this$0.mContentsFlow;
            while (true) {
                Object value5 = mutableStateFlow.getValue();
                if (mutableStateFlow.compareAndSet(value5, ProductListViewModel.UIState.copy$default((ProductListViewModel.UIState) value5, null, null, null, null, ViewHolderState.LOADING, 15, null))) {
                    break;
                }
                productListViewModel$fetchContents$1 = this;
            }
            userDataSource = productListViewModel$fetchContents$1.this$0.userDataSource;
            productListViewModel$fetchContents$1.label = 1;
            user = userDataSource.getUser(productListViewModel$fetchContents$1);
        } else {
            if (i4 != 1) {
                if (i4 == 2) {
                    i = productListViewModel$fetchContents$1.I$1;
                    int i6 = productListViewModel$fetchContents$1.I$0;
                    UserEntity userEntity4 = (UserEntity) productListViewModel$fetchContents$1.L$2;
                    ProductListViewModel productListViewModel4 = (ProductListViewModel) productListViewModel$fetchContents$1.L$1;
                    Either either5 = (Either) productListViewModel$fetchContents$1.L$0;
                    ResultKt.throwOnFailure(obj);
                    either = either5;
                    productListViewModel = productListViewModel4;
                    userEntity = userEntity4;
                    i2 = i6;
                    availableProducts = obj;
                    productsEntity = (ProductsEntity) ((Either) availableProducts).getOrNull();
                    if (productsEntity != null || (r8 = productsEntity.getProducts()) == null) {
                        List<ProductsEntity.Product> emptyList = CollectionsKt.emptyList();
                    }
                    ArrayList arrayList = new ArrayList();
                    for (Object obj2 : emptyList) {
                        ProductsEntity.Product product = (ProductsEntity.Product) obj2;
                        boolean z5 = z3;
                        boolean z6 = z4;
                        if (product.getInvestmentType() == PortfolioTypeEntity.JISA) {
                            isEnabled = FeatureProviders.INSTANCE.isEnabled(new Feature.JisaEnabled());
                        } else if (product.getInvestmentType() != PortfolioTypeEntity.SIPP || !Intrinsics.areEqual(product.getId(), ProductEntity.SIPPDiscretionary.getKey())) {
                            if (product.getInvestmentType() == PortfolioTypeEntity.SIPP && Intrinsics.areEqual(product.getId(), ProductEntity.SIPPDiscretionaryV2.getKey())) {
                                isEnabled = FeatureProviders.INSTANCE.isEnabled(new Feature.SippV2());
                            } else {
                                if (product.getInvestmentType() == PortfolioTypeEntity.SIPP) {
                                }
                                if (product.getInvestmentStrategy() == InvestmentStrategyEntity.AdviceAndExecution) {
                                }
                                isEnabled = z6;
                            }
                        }
                        if (isEnabled) {
                            arrayList.add(obj2);
                        }
                        z3 = z5;
                        z4 = z6;
                    }
                    z = z3;
                    z2 = z4;
                    sortedWith = CollectionsKt.sortedWith(arrayList, ProductSorters.INSTANCE.getSorterByProduct());
                    userDataSource3 = productListViewModel.userDataSource;
                    productListViewModel$fetchContents$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    productListViewModel$fetchContents$1.L$1 = productListViewModel;
                    productListViewModel$fetchContents$1.L$2 = userEntity;
                    productListViewModel$fetchContents$1.L$3 = sortedWith;
                    productListViewModel$fetchContents$1.I$0 = i2;
                    productListViewModel$fetchContents$1.I$1 = i;
                    productListViewModel$fetchContents$1.label = 3;
                    accounts = userDataSource3.getAccounts(productListViewModel$fetchContents$1);
                    if (accounts != coroutine_suspended) {
                        i3 = i2;
                        userEntity2 = userEntity;
                        productListViewModel2 = productListViewModel;
                        either2 = either;
                        either3 = (Either) accounts;
                        if (!(either3 instanceof Either.Left)) {
                        }
                        List list4 = (List) value2;
                        userDataSource4 = productListViewModel2.userDataSource;
                        List<ProductEntity> portfolioApplicationsEnabledProducts = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
                        productListViewModel$fetchContents$1.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                        productListViewModel$fetchContents$1.L$1 = productListViewModel2;
                        productListViewModel$fetchContents$1.L$2 = userEntity2;
                        productListViewModel$fetchContents$1.L$3 = list4;
                        productListViewModel$fetchContents$1.L$4 = sortedWith;
                        productListViewModel$fetchContents$1.I$0 = i3;
                        productListViewModel$fetchContents$1.I$1 = i;
                        productListViewModel$fetchContents$1.label = 4;
                        activePortfolioApplications = userDataSource4.getActivePortfolioApplications(portfolioApplicationsEnabledProducts, productListViewModel$fetchContents$1);
                        if (activePortfolioApplications != coroutine_suspended) {
                        }
                    }
                    return coroutine_suspended;
                }
                if (i4 != 3) {
                    if (i4 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    List list5 = (List) productListViewModel$fetchContents$1.L$4;
                    List list6 = (List) productListViewModel$fetchContents$1.L$3;
                    userEntity3 = (UserEntity) productListViewModel$fetchContents$1.L$2;
                    ProductListViewModel productListViewModel5 = (ProductListViewModel) productListViewModel$fetchContents$1.L$1;
                    ResultKt.throwOnFailure(obj);
                    list = list6;
                    r16 = 0;
                    r17 = 1;
                    activePortfolioApplications = obj;
                    list2 = list5;
                    productListViewModel3 = productListViewModel5;
                    either4 = (Either) activePortfolioApplications;
                    if (!(either4 instanceof Either.Left)) {
                        value3 = CollectionsKt.emptyList();
                    } else {
                        if (!(either4 instanceof Either.Right)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        value3 = ((Either.Right) either4).getValue();
                    }
                    list3 = (List) value3;
                    mutableStateFlow3 = productListViewModel3.mContentsFlow;
                    while (true) {
                        value4 = mutableStateFlow3.getValue();
                        uIState = (ProductListViewModel.UIState) value4;
                        Pair[] pairArr = new Pair[i5];
                        pairArr[r16] = TuplesKt.to(ProductListViewModel.UIState.DataSet.Discretionary, new ProductListHeaderRow(MfSSmithersKey.INSTANCE.m12810getAccountSelectionHeaderManagedPortfoliosTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m12809getAccountSelectionHeaderManagedPortfoliosSubtitleJxLJQgU(), null));
                        pairArr[r17] = TuplesKt.to(ProductListViewModel.UIState.DataSet.Xo, new ProductListHeaderRow(MfSSmithersKey.INSTANCE.m12812getAccountSelectionHeaderShareInvestingTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m12811getAccountSelectionHeaderShareInvestingSubtitleJxLJQgU(), null));
                        mapOf = MapsKt.mapOf(pairArr);
                        Pair[] pairArr2 = new Pair[i5];
                        ProductListViewModel.UIState.DataSet dataSet = ProductListViewModel.UIState.DataSet.Discretionary;
                        products = productListViewModel3.getProducts(list2, list, list3, userEntity3.getPlatform(), DomainmodelExtensionsKt.getManagedProductIds());
                        pairArr2[r16] = TuplesKt.to(dataSet, products);
                        ProductListViewModel.UIState.DataSet dataSet2 = ProductListViewModel.UIState.DataSet.Xo;
                        products2 = productListViewModel3.getProducts(list2, list, list3, userEntity3.getPlatform(), DomainmodelExtensionsKt.getShareInvestingProductIds());
                        pairArr2[r17] = TuplesKt.to(dataSet2, products2);
                        mapOf2 = MapsKt.mapOf(pairArr2);
                        viewHolderState = ViewHolderState.READY;
                        selectedDataSet = productListViewModel3.getSelectedDataSet(uIState.getSelectedDataSet(), mapOf2);
                        createMapBuilder = MapsKt.createMapBuilder();
                        ProductListViewModel.UIState.DataSet dataSet3 = ProductListViewModel.UIState.DataSet.Discretionary;
                        ProductListViewModel.UIState.DataSet dataSet4 = ProductListViewModel.UIState.DataSet.Discretionary;
                        PlatformEntity platform = userEntity3.getPlatform();
                        UserEntity userEntity5 = userEntity3;
                        faqs = productListViewModel3.getFaqs(ProductListViewModel.UIState.DataSet.Discretionary);
                        info = productListViewModel3.getInfo(dataSet4, platform, faqs);
                        createMapBuilder.put(dataSet3, info);
                        ProductListViewModel.UIState.DataSet dataSet5 = ProductListViewModel.UIState.DataSet.Xo;
                        ProductListViewModel.UIState.DataSet dataSet6 = ProductListViewModel.UIState.DataSet.Xo;
                        PlatformEntity platform2 = userEntity5.getPlatform();
                        faqs2 = productListViewModel3.getFaqs(ProductListViewModel.UIState.DataSet.Xo);
                        info2 = productListViewModel3.getInfo(dataSet6, platform2, faqs2);
                        createMapBuilder.put(dataSet5, info2);
                        if (!mutableStateFlow3.compareAndSet(value4, uIState.copy(selectedDataSet, mapOf, mapOf2, MapsKt.build(createMapBuilder), viewHolderState))) {
                            break;
                        }
                        userEntity3 = userEntity5;
                        i5 = 2;
                    }
                    return Unit.INSTANCE;
                }
                i = productListViewModel$fetchContents$1.I$1;
                int i7 = productListViewModel$fetchContents$1.I$0;
                List list7 = (List) productListViewModel$fetchContents$1.L$3;
                userEntity2 = (UserEntity) productListViewModel$fetchContents$1.L$2;
                productListViewModel2 = (ProductListViewModel) productListViewModel$fetchContents$1.L$1;
                either2 = (Either) productListViewModel$fetchContents$1.L$0;
                ResultKt.throwOnFailure(obj);
                z = false;
                z2 = true;
                sortedWith = list7;
                i3 = i7;
                accounts = obj;
                either3 = (Either) accounts;
                if (!(either3 instanceof Either.Left)) {
                    value2 = CollectionsKt.emptyList();
                } else {
                    if (!(either3 instanceof Either.Right)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    value2 = ((Either.Right) either3).getValue();
                }
                List list42 = (List) value2;
                userDataSource4 = productListViewModel2.userDataSource;
                List<ProductEntity> portfolioApplicationsEnabledProducts2 = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
                productListViewModel$fetchContents$1.L$0 = SpillingKt.nullOutSpilledVariable(either2);
                productListViewModel$fetchContents$1.L$1 = productListViewModel2;
                productListViewModel$fetchContents$1.L$2 = userEntity2;
                productListViewModel$fetchContents$1.L$3 = list42;
                productListViewModel$fetchContents$1.L$4 = sortedWith;
                productListViewModel$fetchContents$1.I$0 = i3;
                productListViewModel$fetchContents$1.I$1 = i;
                productListViewModel$fetchContents$1.label = 4;
                activePortfolioApplications = userDataSource4.getActivePortfolioApplications(portfolioApplicationsEnabledProducts2, productListViewModel$fetchContents$1);
                if (activePortfolioApplications != coroutine_suspended) {
                    list = list42;
                    list2 = sortedWith;
                    userEntity3 = userEntity2;
                    productListViewModel3 = productListViewModel2;
                    r16 = z;
                    r17 = z2;
                    either4 = (Either) activePortfolioApplications;
                    if (!(either4 instanceof Either.Left)) {
                    }
                    list3 = (List) value3;
                    mutableStateFlow3 = productListViewModel3.mContentsFlow;
                    while (true) {
                        value4 = mutableStateFlow3.getValue();
                        uIState = (ProductListViewModel.UIState) value4;
                        Pair[] pairArr3 = new Pair[i5];
                        pairArr3[r16] = TuplesKt.to(ProductListViewModel.UIState.DataSet.Discretionary, new ProductListHeaderRow(MfSSmithersKey.INSTANCE.m12810getAccountSelectionHeaderManagedPortfoliosTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m12809getAccountSelectionHeaderManagedPortfoliosSubtitleJxLJQgU(), null));
                        pairArr3[r17] = TuplesKt.to(ProductListViewModel.UIState.DataSet.Xo, new ProductListHeaderRow(MfSSmithersKey.INSTANCE.m12812getAccountSelectionHeaderShareInvestingTitleJxLJQgU(), MfSSmithersKey.INSTANCE.m12811getAccountSelectionHeaderShareInvestingSubtitleJxLJQgU(), null));
                        mapOf = MapsKt.mapOf(pairArr3);
                        Pair[] pairArr22 = new Pair[i5];
                        ProductListViewModel.UIState.DataSet dataSet7 = ProductListViewModel.UIState.DataSet.Discretionary;
                        products = productListViewModel3.getProducts(list2, list, list3, userEntity3.getPlatform(), DomainmodelExtensionsKt.getManagedProductIds());
                        pairArr22[r16] = TuplesKt.to(dataSet7, products);
                        ProductListViewModel.UIState.DataSet dataSet22 = ProductListViewModel.UIState.DataSet.Xo;
                        products2 = productListViewModel3.getProducts(list2, list, list3, userEntity3.getPlatform(), DomainmodelExtensionsKt.getShareInvestingProductIds());
                        pairArr22[r17] = TuplesKt.to(dataSet22, products2);
                        mapOf2 = MapsKt.mapOf(pairArr22);
                        viewHolderState = ViewHolderState.READY;
                        selectedDataSet = productListViewModel3.getSelectedDataSet(uIState.getSelectedDataSet(), mapOf2);
                        createMapBuilder = MapsKt.createMapBuilder();
                        ProductListViewModel.UIState.DataSet dataSet32 = ProductListViewModel.UIState.DataSet.Discretionary;
                        ProductListViewModel.UIState.DataSet dataSet42 = ProductListViewModel.UIState.DataSet.Discretionary;
                        PlatformEntity platform3 = userEntity3.getPlatform();
                        UserEntity userEntity52 = userEntity3;
                        faqs = productListViewModel3.getFaqs(ProductListViewModel.UIState.DataSet.Discretionary);
                        info = productListViewModel3.getInfo(dataSet42, platform3, faqs);
                        createMapBuilder.put(dataSet32, info);
                        ProductListViewModel.UIState.DataSet dataSet52 = ProductListViewModel.UIState.DataSet.Xo;
                        ProductListViewModel.UIState.DataSet dataSet62 = ProductListViewModel.UIState.DataSet.Xo;
                        PlatformEntity platform22 = userEntity52.getPlatform();
                        faqs2 = productListViewModel3.getFaqs(ProductListViewModel.UIState.DataSet.Xo);
                        info2 = productListViewModel3.getInfo(dataSet62, platform22, faqs2);
                        createMapBuilder.put(dataSet52, info2);
                        if (!mutableStateFlow3.compareAndSet(value4, uIState.copy(selectedDataSet, mapOf, mapOf2, MapsKt.build(createMapBuilder), viewHolderState))) {
                        }
                        userEntity3 = userEntity52;
                        i5 = 2;
                    }
                    return Unit.INSTANCE;
                }
                return coroutine_suspended;
            }
            ResultKt.throwOnFailure(obj);
            user = obj;
        }
        Either either6 = (Either) user;
        ProductListViewModel productListViewModel6 = productListViewModel$fetchContents$1.this$0;
        if (!(either6 instanceof Either.Right)) {
            if (!(either6 instanceof Either.Left)) {
                throw new NoWhenBranchMatchedException();
            }
            mutableStateFlow2 = productListViewModel6.mContentsFlow;
            do {
                value = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value, ProductListViewModel.UIState.copy$default((ProductListViewModel.UIState) value, null, null, null, null, ViewHolderState.ERROR, 15, null)));
            return Unit.INSTANCE;
        }
        UserEntity userEntity6 = (UserEntity) ((Either.Right) either6).getValue();
        userDataSource2 = productListViewModel6.userDataSource;
        List<ProductEntity> portfolioApplicationsEnabledProducts3 = DomainmodelExtensionsKt.getPortfolioApplicationsEnabledProducts();
        productListViewModel$fetchContents$1.L$0 = SpillingKt.nullOutSpilledVariable(either6);
        productListViewModel$fetchContents$1.L$1 = productListViewModel6;
        productListViewModel$fetchContents$1.L$2 = userEntity6;
        productListViewModel$fetchContents$1.I$0 = 0;
        productListViewModel$fetchContents$1.I$1 = 0;
        productListViewModel$fetchContents$1.label = 2;
        availableProducts = userDataSource2.getAvailableProducts(portfolioApplicationsEnabledProducts3, productListViewModel$fetchContents$1);
        if (availableProducts != coroutine_suspended) {
            either = either6;
            i = 0;
            productListViewModel = productListViewModel6;
            userEntity = userEntity6;
            i2 = 0;
            productsEntity = (ProductsEntity) ((Either) availableProducts).getOrNull();
            if (productsEntity != null) {
            }
            List<ProductsEntity.Product> emptyList2 = CollectionsKt.emptyList();
            ArrayList arrayList2 = new ArrayList();
            while (r8.hasNext()) {
            }
            z = z3;
            z2 = z4;
            sortedWith = CollectionsKt.sortedWith(arrayList2, ProductSorters.INSTANCE.getSorterByProduct());
            userDataSource3 = productListViewModel.userDataSource;
            productListViewModel$fetchContents$1.L$0 = SpillingKt.nullOutSpilledVariable(either);
            productListViewModel$fetchContents$1.L$1 = productListViewModel;
            productListViewModel$fetchContents$1.L$2 = userEntity;
            productListViewModel$fetchContents$1.L$3 = sortedWith;
            productListViewModel$fetchContents$1.I$0 = i2;
            productListViewModel$fetchContents$1.I$1 = i;
            productListViewModel$fetchContents$1.label = 3;
            accounts = userDataSource3.getAccounts(productListViewModel$fetchContents$1);
            if (accounts != coroutine_suspended) {
            }
        }
        return coroutine_suspended;
    }
}

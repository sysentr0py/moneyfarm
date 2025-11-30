package com.moneyfarm.sections.quickactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelKt;
import com.moneyfarm.core.utils.PreferencesManager;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioApplicationEntity;
import com.moneyfarm.domain.entities.product.ProductEntity;
import com.moneyfarm.domain.entities.product.XOProductEntity;
import com.moneyfarm.i18n.MfSSmithersKey;
import com.moneyfarm.sections.quickactions.XODiscoveryPickerUIModel;
import com.salesforce.marketingcloud.push.g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.internal.CombineKt;

/* compiled from: XODiscoveryPickerSheetViewModel.kt */
@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u0015\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00170\u0016H\u0002J\"\u0010\u001a\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00190\u00180\u00162\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u0018H\u0002J \u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00162\u0006\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020 H\u0002J\u001c\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020#0\u0018H\u0002R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000bR\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\tX\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0019\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerSheetViewModel;", "Landroidx/lifecycle/ViewModel;", "preferencesManager", "Lcom/moneyfarm/core/utils/PreferencesManager;", "userDataSource", "Lcom/moneyfarm/domain/datasource/UserDataSource;", "<init>", "(Lcom/moneyfarm/core/utils/PreferencesManager;Lcom/moneyfarm/domain/datasource/UserDataSource;)V", "xoProductTypes", "", "Lcom/moneyfarm/domain/entities/product/ProductEntity;", "[Lcom/moneyfarm/domain/entities/product/ProductEntity;", "adviceXOProductTypes", "xoInvestmentStrategies", "Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "[Lcom/moneyfarm/domain/entities/portfolio/InvestmentStrategyEntity;", "uiStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel;", "getUiStateFlow", "()Lkotlinx/coroutines/flow/StateFlow;", "produceListItems", "Lkotlinx/coroutines/flow/Flow;", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "", "Lcom/moneyfarm/sections/quickactions/XODiscoveryPickerUIModel$Item;", "producePortfolioItems", "accounts", "Lcom/moneyfarm/domain/entities/account/AccountEntity;", "producePortfolioItem", "account", "preview", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "produceApplicationItems", "applications", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioApplicationEntity;", "app_playStoreRelease"}, k = 1, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
/* loaded from: classes10.dex */
public final class XODiscoveryPickerSheetViewModel extends ViewModel {
    public static final int $stable = 8;
    private final ProductEntity[] adviceXOProductTypes;
    private final StateFlow<XODiscoveryPickerUIModel> uiStateFlow;
    private final UserDataSource userDataSource;
    private final InvestmentStrategyEntity[] xoInvestmentStrategies;
    private final ProductEntity[] xoProductTypes;

    public XODiscoveryPickerSheetViewModel(PreferencesManager preferencesManager, UserDataSource userDataSource) {
        Intrinsics.checkNotNullParameter(preferencesManager, "preferencesManager");
        Intrinsics.checkNotNullParameter(userDataSource, "userDataSource");
        this.userDataSource = userDataSource;
        this.xoProductTypes = new ProductEntity[]{ProductEntity.GiaExecutionOnly, ProductEntity.IsaExecutionOnly};
        this.adviceXOProductTypes = new ProductEntity[]{ProductEntity.GiaAdviceAndExecution};
        this.xoInvestmentStrategies = new InvestmentStrategyEntity[]{InvestmentStrategyEntity.XO, InvestmentStrategyEntity.AdviceAndExecution};
        this.uiStateFlow = FlowKt.stateIn(FlowKt.combine(preferencesManager.getPrivateModeFlow(), produceListItems(), new XODiscoveryPickerSheetViewModel$uiStateFlow$1(null)), ViewModelKt.getViewModelScope(this), SharingStarted.INSTANCE.getEagerly(), null);
    }

    public final StateFlow<XODiscoveryPickerUIModel> getUiStateFlow() {
        return this.uiStateFlow;
    }

    private final Flow<LiveDataResult<List<XODiscoveryPickerUIModel.Item>>> produceListItems() {
        return FlowKt.channelFlow(new XODiscoveryPickerSheetViewModel$produceListItems$1(this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Flow<List<XODiscoveryPickerUIModel.Item>> producePortfolioItems(List<AccountEntity> accounts) {
        List createListBuilder = CollectionsKt.createListBuilder();
        for (AccountEntity accountEntity : accounts) {
            if (ArraysKt.contains(this.xoInvestmentStrategies, accountEntity.getProduct().getInvestmentStrategy())) {
                Iterator<T> it = accountEntity.getPortfolioPreviews().iterator();
                while (it.hasNext()) {
                    Flow<XODiscoveryPickerUIModel.Item> producePortfolioItem = producePortfolioItem(accountEntity, (AccountEntity.PortfolioPreview) it.next());
                    if (producePortfolioItem != null) {
                        createListBuilder.add(producePortfolioItem);
                    }
                }
            }
        }
        List build = CollectionsKt.build(createListBuilder);
        if (build.isEmpty()) {
            return FlowKt.flowOf(CollectionsKt.emptyList());
        }
        final Flow[] flowArr = (Flow[]) CollectionsKt.toList(build).toArray(new Flow[0]);
        return (Flow) new Flow<List<? extends XODiscoveryPickerUIModel.Item>>() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$producePortfolioItems$$inlined$combine$1

            /* compiled from: Zip.kt */
            @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0006\b\u0001\u0010\u0003\u0018\u0001*\b\u0012\u0004\u0012\u0002H\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u0006H\n¨\u0006\u0007"}, d2 = {"<anonymous>", "", "R", ExifInterface.GPS_DIRECTION_TRUE, "Lkotlinx/coroutines/flow/FlowCollector;", g.h, "", "kotlinx/coroutines/flow/FlowKt__ZipKt$combine$6$2"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
            @DebugMetadata(c = "com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$producePortfolioItems$$inlined$combine$1$3", f = "XODiscoveryPickerSheetViewModel.kt", i = {0, 0}, l = {288}, m = "invokeSuspend", n = {"$this$combineInternal", g.h}, s = {"L$0", "L$1"})
            /* renamed from: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$producePortfolioItems$$inlined$combine$1$3, reason: invalid class name */
            /* loaded from: classes10.dex */
            public static final class AnonymousClass3 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends XODiscoveryPickerUIModel.Item>>, XODiscoveryPickerUIModel.Item[], Continuation<? super Unit>, Object> {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;

                public AnonymousClass3(Continuation continuation) {
                    super(3, continuation);
                }

                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(FlowCollector<? super List<? extends XODiscoveryPickerUIModel.Item>> flowCollector, XODiscoveryPickerUIModel.Item[] itemArr, Continuation<? super Unit> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation);
                    anonymousClass3.L$0 = flowCollector;
                    anonymousClass3.L$1 = itemArr;
                    return anonymousClass3.invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        FlowCollector flowCollector = (FlowCollector) this.L$0;
                        Object[] objArr = (Object[]) this.L$1;
                        XODiscoveryPickerUIModel.Item[] itemArr = (XODiscoveryPickerUIModel.Item[]) objArr;
                        List listOf = CollectionsKt.listOf(Arrays.copyOf(itemArr, itemArr.length));
                        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                        this.L$1 = SpillingKt.nullOutSpilledVariable(objArr);
                        this.label = 1;
                        if (flowCollector.emit(listOf, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                    return Unit.INSTANCE;
                }
            }

            @Override // kotlinx.coroutines.flow.Flow
            public Object collect(FlowCollector<? super List<? extends XODiscoveryPickerUIModel.Item>> flowCollector, Continuation continuation) {
                Flow[] flowArr2 = flowArr;
                final Flow[] flowArr3 = flowArr;
                Object combineInternal = CombineKt.combineInternal(flowCollector, flowArr2, new Function0<XODiscoveryPickerUIModel.Item[]>() { // from class: com.moneyfarm.sections.quickactions.XODiscoveryPickerSheetViewModel$producePortfolioItems$$inlined$combine$1.2
                    @Override // kotlin.jvm.functions.Function0
                    public final XODiscoveryPickerUIModel.Item[] invoke() {
                        return new XODiscoveryPickerUIModel.Item[flowArr3.length];
                    }
                }, new AnonymousClass3(null), continuation);
                return combineInternal == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? combineInternal : Unit.INSTANCE;
            }
        };
    }

    private final Flow<XODiscoveryPickerUIModel.Item> producePortfolioItem(AccountEntity account, AccountEntity.PortfolioPreview preview) {
        String m16035getPortfolioTypeDisplayISAExecutionOnlyJxLJQgU;
        String id = account.getProduct().getId();
        if (Intrinsics.areEqual(id, ProductEntity.GiaAdviceAndExecution.getKey())) {
            m16035getPortfolioTypeDisplayISAExecutionOnlyJxLJQgU = MfSSmithersKey.INSTANCE.m16029getPortfolioTypeDisplayGIAAdviceAndExecutionJxLJQgU();
        } else if (Intrinsics.areEqual(id, ProductEntity.GiaExecutionOnly.getKey())) {
            m16035getPortfolioTypeDisplayISAExecutionOnlyJxLJQgU = MfSSmithersKey.INSTANCE.m16032getPortfolioTypeDisplayGIAExecutionOnlyJxLJQgU();
        } else {
            if (!Intrinsics.areEqual(id, ProductEntity.IsaExecutionOnly.getKey())) {
                return null;
            }
            m16035getPortfolioTypeDisplayISAExecutionOnlyJxLJQgU = MfSSmithersKey.INSTANCE.m16035getPortfolioTypeDisplayISAExecutionOnlyJxLJQgU();
        }
        return FlowKt.flow(new XODiscoveryPickerSheetViewModel$producePortfolioItem$1(preview, account, m16035getPortfolioTypeDisplayISAExecutionOnlyJxLJQgU, this, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final List<XODiscoveryPickerUIModel.Item> produceApplicationItems(List<PortfolioApplicationEntity> applications) {
        ArrayList arrayList = new ArrayList();
        for (PortfolioApplicationEntity portfolioApplicationEntity : applications) {
            ProductEntity type = portfolioApplicationEntity.getProduct().getType();
            if (ArraysKt.contains(this.xoProductTypes, type)) {
                XOProductEntity fromProductEntity = XOProductEntity.INSTANCE.fromProductEntity(portfolioApplicationEntity.getProduct().getType());
                r4 = fromProductEntity != null ? new XODiscoveryPickerUIModel.Item.XoApplication(portfolioApplicationEntity.getPortfolioName(), fromProductEntity) : null;
            } else if (ArraysKt.contains(this.adviceXOProductTypes, type)) {
                r4 = new XODiscoveryPickerUIModel.Item.AdviceXApplication(portfolioApplicationEntity.getPortfolioName());
            }
            if (r4 != null) {
                arrayList.add(r4);
            }
        }
        return arrayList;
    }
}

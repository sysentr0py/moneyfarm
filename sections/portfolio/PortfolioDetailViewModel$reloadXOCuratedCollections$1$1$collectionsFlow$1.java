package com.moneyfarm.sections.portfolio;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PlatformEntity;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.trading.InstrumentCollectionEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.instrument.discovery.XOPageViewModelCommon;
import com.onfido.android.sdk.capture.utils.yearclass.YearClass;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: PortfolioDetailViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001* \u0012\u001c\u0012\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00050\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "", "", "Lcom/moneyfarm/domain/entities/trading/InstrumentCollectionEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.portfolio.PortfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1", f = "PortfolioDetailViewModel.kt", i = {0, 1}, l = {YearClass.CLASS_2012, YearClass.CLASS_2011}, m = "invokeSuspend", n = {"$this$flow", "$this$flow"}, s = {"L$0", "L$0"})
/* loaded from: classes10.dex */
final class PortfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1 extends SuspendLambda implements Function2<FlowCollector<? super Either<? extends MfErrorEntity, ? extends Map<String, ? extends InstrumentCollectionEntity>>>, Continuation<? super Unit>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ UserEntity $user;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PortfolioDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1(PortfolioDetailViewModel portfolioDetailViewModel, AccountEntity accountEntity, UserEntity userEntity, Continuation<? super PortfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1> continuation) {
        super(2, continuation);
        this.this$0 = portfolioDetailViewModel;
        this.$account = accountEntity;
        this.$user = userEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        PortfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1 portfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1 = new PortfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1(this.this$0, this.$account, this.$user, continuation);
        portfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1.L$0 = obj;
        return portfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Either<? extends MfErrorEntity, ? extends Map<String, ? extends InstrumentCollectionEntity>>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Either<? extends MfErrorEntity, ? extends Map<String, InstrumentCollectionEntity>>> flowCollector, Continuation<? super Unit> continuation) {
        return ((PortfolioDetailViewModel$reloadXOCuratedCollections$1$1$collectionsFlow$1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x00c1, code lost:
    
        if (r2.emit(r9, r8) == r1) goto L27;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Lazy lazy;
        FlowCollector flowCollector;
        FlowCollector flowCollector2 = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            lazy = this.this$0.tradingRepository;
            TradingRepository tradingRepository = (TradingRepository) lazy.getValue();
            String id = this.$account.getProduct().getId();
            XOPageViewModelCommon xOPageViewModelCommon = XOPageViewModelCommon.INSTANCE;
            PlatformEntity platform = this.$user.getPlatform();
            if (platform != null) {
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
                this.L$1 = flowCollector2;
                this.label = 1;
                obj = tradingRepository.getTradingCollections(id, xOPageViewModelCommon.supportedAssetTypes(platform), this);
                if (obj != coroutine_suspended) {
                    flowCollector = flowCollector2;
                }
                return coroutine_suspended;
            }
            throw new IllegalArgumentException("Required value was null.".toString());
        }
        if (i != 1) {
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return Unit.INSTANCE;
        }
        flowCollector = (FlowCollector) this.L$1;
        ResultKt.throwOnFailure(obj);
        Either.Right right = (Either) obj;
        if (right instanceof Either.Right) {
            List list = (List) ((Either.Right) right).getValue();
            LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(CollectionsKt.collectionSizeOrDefault(list, 10)), 16));
            for (Object obj2 : list) {
                linkedHashMap.put(((InstrumentCollectionEntity) obj2).getId(), obj2);
            }
            right = new Either.Right(linkedHashMap);
        } else if (!(right instanceof Either.Left)) {
            throw new NoWhenBranchMatchedException();
        }
        this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector2);
        this.L$1 = null;
        this.label = 2;
    }
}

package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.mappers.portfolio.PortfolioMapper;
import com.moneyfarm.data.publicApi.HoldingCurrencyStrategy;
import com.moneyfarm.data.publicApi.Holdings;
import com.moneyfarm.data.publicApi.Portfolio;
import com.moneyfarm.domain.entities.portfolio.HoldingCurrencyStrategyEntity;
import com.moneyfarm.domain.entities.portfolio.PortfolioDefinition;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: PortfolioRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n"}, d2 = {"<anonymous>", "", "Lcom/moneyfarm/domain/entities/portfolio/PortfolioDefinition$Holding;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.PortfolioRepositoryImpl$getPortfolioHoldings$2", f = "PortfolioRepositoryImpl.kt", i = {0}, l = {362}, m = "invokeSuspend", n = {"strategy"}, s = {"L$0"})
/* loaded from: classes9.dex */
final class PortfolioRepositoryImpl$getPortfolioHoldings$2 extends SuspendLambda implements Function1<Continuation<? super List<? extends PortfolioDefinition.Holding>>, Object> {
    final /* synthetic */ String $instrumentId;
    final /* synthetic */ String $portfolioId;
    final /* synthetic */ HoldingCurrencyStrategyEntity $strategy;
    Object L$0;
    int label;
    final /* synthetic */ PortfolioRepositoryImpl this$0;

    /* compiled from: PortfolioRepositoryImpl.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes9.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[HoldingCurrencyStrategyEntity.values().length];
            try {
                iArr[HoldingCurrencyStrategyEntity.InstrumentBased.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HoldingCurrencyStrategyEntity.PortfolioBased.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PortfolioRepositoryImpl$getPortfolioHoldings$2(HoldingCurrencyStrategyEntity holdingCurrencyStrategyEntity, PortfolioRepositoryImpl portfolioRepositoryImpl, String str, String str2, Continuation<? super PortfolioRepositoryImpl$getPortfolioHoldings$2> continuation) {
        super(1, continuation);
        this.$strategy = holdingCurrencyStrategyEntity;
        this.this$0 = portfolioRepositoryImpl;
        this.$portfolioId = str;
        this.$instrumentId = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new PortfolioRepositoryImpl$getPortfolioHoldings$2(this.$strategy, this.this$0, this.$portfolioId, this.$instrumentId, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Continuation<? super List<? extends PortfolioDefinition.Holding>> continuation) {
        return invoke2((Continuation<? super List<PortfolioDefinition.Holding>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(Continuation<? super List<PortfolioDefinition.Holding>> continuation) {
        return ((PortfolioRepositoryImpl$getPortfolioHoldings$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        HoldingCurrencyStrategy holdingCurrencyStrategy;
        MfClientManagerDelegate mfClientManagerDelegate;
        PortfolioMapper portfolioMapper;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            int i2 = WhenMappings.$EnumSwitchMapping$0[this.$strategy.ordinal()];
            if (i2 == 1) {
                holdingCurrencyStrategy = HoldingCurrencyStrategy.InstrumentBased;
            } else {
                if (i2 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                holdingCurrencyStrategy = HoldingCurrencyStrategy.PortfolioBased;
            }
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.L$0 = SpillingKt.nullOutSpilledVariable(holdingCurrencyStrategy);
            this.label = 1;
            obj = mfClientManagerDelegate.getPortfolioHoldings(this.$portfolioId, holdingCurrencyStrategy.getKey(), this.$instrumentId, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        List<Portfolio.Holding> items = ((Holdings) obj).getItems();
        PortfolioRepositoryImpl portfolioRepositoryImpl = this.this$0;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(items, 10));
        for (Portfolio.Holding holding : items) {
            portfolioMapper = portfolioRepositoryImpl.portfolioMapper;
            arrayList.add(portfolioMapper.mapHolding(holding));
        }
        return arrayList;
    }
}

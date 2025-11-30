package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import arrow.core.raise.Raise;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolio.InvestmentStrategyEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.AwaitKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CorporateActionDetailsMainViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u001e\u0012\u001a\u0012\u0018\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002j\u0002`\u00060\u0001*\u00020\u0007H\n"}, d2 = {"<anonymous>", "", "Lkotlin/Triple;", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity;", "Lcom/moneyfarm/sections/instrument/corporateactions/ProductPortfolioElectionOption;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1", f = "CorporateActionDetailsMainViewModel.kt", i = {0, 0, 0}, l = {199}, m = "invokeSuspend", n = {"$this$coroutineScope", "$this$invokeSuspend_u24lambda_u244", "$i$a$-buildList-CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1$2"}, s = {"L$0", "L$2", "I$0"})
/* loaded from: classes10.dex */
public final class CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends Triple<? extends AccountProductEntity, ? extends AccountEntity.PortfolioPreview, ? extends CorporateActionElectionOptionEntity>>>, Object> {
    final /* synthetic */ List<AccountEntity> $accounts;
    final /* synthetic */ List<Deferred<Either<MfErrorEntity, Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>>> $deferreds;
    final /* synthetic */ InstrumentRepository $instrumentRepository;
    final /* synthetic */ CorporateActionDetailsRoute.Main $route;
    final /* synthetic */ Raise<MfErrorEntity> $this_either;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1(List<AccountEntity> list, Raise<? super MfErrorEntity> raise, List<Deferred<Either<MfErrorEntity, Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>>> list2, InstrumentRepository instrumentRepository, CorporateActionDetailsRoute.Main main, Continuation<? super CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1> continuation) {
        super(2, continuation);
        this.$accounts = list;
        this.$this_either = raise;
        this.$deferreds = list2;
        this.$instrumentRepository = instrumentRepository;
        this.$route = main;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1 corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1 = new CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1(this.$accounts, this.$this_either, this.$deferreds, this.$instrumentRepository, this.$route, continuation);
        corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1.L$0 = obj;
        return corporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends Triple<? extends AccountProductEntity, ? extends AccountEntity.PortfolioPreview, ? extends CorporateActionElectionOptionEntity>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super List<Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super List<Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>> continuation) {
        return ((CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        List createListBuilder;
        Object awaitAll;
        Raise<MfErrorEntity> raise;
        List list;
        Deferred<Either<MfErrorEntity, Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>> async$default;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            List<AccountEntity> list2 = this.$accounts;
            List<Deferred<Either<MfErrorEntity, Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>>> list3 = this.$deferreds;
            InstrumentRepository instrumentRepository = this.$instrumentRepository;
            CorporateActionDetailsRoute.Main main = this.$route;
            for (AccountEntity accountEntity : list2) {
                if (accountEntity.getProduct().getInvestmentStrategy() == InvestmentStrategyEntity.XO) {
                    Iterator<T> it = accountEntity.getPortfolioPreviews().iterator();
                    while (it.hasNext()) {
                        async$default = BuildersKt__Builders_commonKt.async$default(coroutineScope, null, null, new CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1$1$1$1(instrumentRepository, main, (AccountEntity.PortfolioPreview) it.next(), accountEntity, null), 3, null);
                        list3.add(async$default);
                    }
                }
            }
            Raise<MfErrorEntity> raise2 = this.$this_either;
            List<Deferred<Either<MfErrorEntity, Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>>> list4 = this.$deferreds;
            createListBuilder = CollectionsKt.createListBuilder();
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = createListBuilder;
            this.L$2 = createListBuilder;
            this.L$3 = raise2;
            this.I$0 = 0;
            this.label = 1;
            awaitAll = AwaitKt.awaitAll(list4, this);
            if (awaitAll == coroutine_suspended) {
                return coroutine_suspended;
            }
            raise = raise2;
            list = createListBuilder;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            raise = (Raise) this.L$3;
            List list5 = (List) this.L$2;
            list = (List) this.L$1;
            ResultKt.throwOnFailure(obj);
            createListBuilder = list5;
            awaitAll = obj;
        }
        for (Either either : (Iterable) awaitAll) {
            if (either instanceof Either.Left) {
                Boxing.boxBoolean(createListBuilder.add(either));
            } else {
                if (!(either instanceof Either.Right)) {
                    throw new NoWhenBranchMatchedException();
                }
                Triple triple = (Triple) ((Either.Right) either).getValue();
                if (triple != null) {
                    createListBuilder.add(new Either.Right(triple));
                }
            }
        }
        return raise.bindAll(CollectionsKt.build(list));
    }
}

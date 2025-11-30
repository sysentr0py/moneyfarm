package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.account.AccountEntity;
import com.moneyfarm.domain.entities.account.AccountProductEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectionOptionEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsRoute;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CorporateActionDetailsMainViewModel.kt */
@Metadata(d1 = {"\u0000\u001e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\"\u0012\u0004\u0012\u00020\u0002\u0012\u0018\u0012\u0016\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00030\u0001*\u00020\u0007H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lkotlin/Triple;", "Lcom/moneyfarm/domain/entities/account/AccountProductEntity;", "Lcom/moneyfarm/domain/entities/account/AccountEntity$PortfolioPreview;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionElectionOptionEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1$1$1$1", f = "CorporateActionDetailsMainViewModel.kt", i = {}, l = {184}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends Triple<? extends AccountProductEntity, ? extends AccountEntity.PortfolioPreview, ? extends CorporateActionElectionOptionEntity>>>, Object> {
    final /* synthetic */ AccountEntity $account;
    final /* synthetic */ InstrumentRepository $instrumentRepository;
    final /* synthetic */ AccountEntity.PortfolioPreview $portfolio;
    final /* synthetic */ CorporateActionDetailsRoute.Main $route;
    int label;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1$1$1$1(InstrumentRepository instrumentRepository, CorporateActionDetailsRoute.Main main, AccountEntity.PortfolioPreview portfolioPreview, AccountEntity accountEntity, Continuation<? super CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1$1$1$1> continuation) {
        super(2, continuation);
        this.$instrumentRepository = instrumentRepository;
        this.$route = main;
        this.$portfolio = portfolioPreview;
        this.$account = accountEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1$1$1$1(this.$instrumentRepository, this.$route, this.$portfolio, this.$account, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends Triple<? extends AccountProductEntity, ? extends AccountEntity.PortfolioPreview, ? extends CorporateActionElectionOptionEntity>>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, Triple<AccountProductEntity, AccountEntity.PortfolioPreview, CorporateActionElectionOptionEntity>>> continuation) {
        return ((CorporateActionDetailsMainViewModel$Companion$getProductPortfolioElectionOptions$2$1$1$1$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CorporateActionElectionOptionEntity takeDefaultOption;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.$instrumentRepository.calculateElectionOptions(this.$route.getInstrumentId(), this.$route.getCorporateActionId(), this.$portfolio.getId(), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        AccountEntity accountEntity = this.$account;
        AccountEntity.PortfolioPreview portfolioPreview = this.$portfolio;
        if (either instanceof Either.Right) {
            takeDefaultOption = CorporateActionDetailsMainViewModel.INSTANCE.takeDefaultOption((List) ((Either.Right) either).getValue());
            return new Either.Right(takeDefaultOption != null ? new Triple(accountEntity.getProduct(), portfolioPreview, takeDefaultOption) : null);
        }
        if (either instanceof Either.Left) {
            return either;
        }
        throw new NoWhenBranchMatchedException();
    }
}

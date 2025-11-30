package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.paging.Pager;
import androidx.paging.PagingConfig;
import androidx.paging.PagingSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.TradingRepository;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreState;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanIntent;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringRoutes;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: RecurringMoreDetailViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailViewModel$fetchInitialData$1", f = "RecurringMoreDetailViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class RecurringMoreDetailViewModel$fetchInitialData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ RecurringMoreDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringMoreDetailViewModel$fetchInitialData$1(RecurringMoreDetailViewModel recurringMoreDetailViewModel, Continuation<? super RecurringMoreDetailViewModel$fetchInitialData$1> continuation) {
        super(2, continuation);
        this.this$0 = recurringMoreDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecurringMoreDetailViewModel$fetchInitialData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((RecurringMoreDetailViewModel$fetchInitialData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        PagingConfig pagingConfig;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            try {
                mutableStateFlow2 = this.this$0._uiState;
                final RecurringMoreDetailViewModel recurringMoreDetailViewModel = this.this$0;
                do {
                    value2 = mutableStateFlow2.getValue();
                    pagingConfig = recurringMoreDetailViewModel.getPagingConfig();
                } while (!mutableStateFlow2.compareAndSet(value2, new RecurringMoreState.Data(new Pager(pagingConfig, Boxing.boxInt(0), new Function0() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailViewModel$fetchInitialData$1$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        PagingSource invokeSuspend$lambda$2$lambda$1;
                        invokeSuspend$lambda$2$lambda$1 = RecurringMoreDetailViewModel$fetchInitialData$1.invokeSuspend$lambda$2$lambda$1(RecurringMoreDetailViewModel.this);
                        return invokeSuspend$lambda$2$lambda$1;
                    }
                }).getFlow())));
            } catch (Exception e) {
                mutableStateFlow = this.this$0._uiState;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, new RecurringMoreState.Error(new MfErrorEntity.ApplicationError(e, null, 2, null))));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final PagingSource invokeSuspend$lambda$2$lambda$1(final RecurringMoreDetailViewModel recurringMoreDetailViewModel) {
        TradingRepository tradingRepository;
        RecurringRoutes.RecurringMoreDetails recurringMoreDetails;
        tradingRepository = recurringMoreDetailViewModel.tradingRepository;
        recurringMoreDetails = recurringMoreDetailViewModel.route;
        return new TradingOrderPagingSource(tradingRepository, recurringMoreDetails.getPortfolioId(), new Function1() { // from class: com.moneyfarm.sections.addfunds.recurringPlan.RecurringMoreDetailViewModel$fetchInitialData$1$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                Unit invokeSuspend$lambda$2$lambda$1$lambda$0;
                invokeSuspend$lambda$2$lambda$1$lambda$0 = RecurringMoreDetailViewModel$fetchInitialData$1.invokeSuspend$lambda$2$lambda$1$lambda$0(RecurringMoreDetailViewModel.this, (String) obj);
                return invokeSuspend$lambda$2$lambda$1$lambda$0;
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invokeSuspend$lambda$2$lambda$1$lambda$0(RecurringMoreDetailViewModel recurringMoreDetailViewModel, String str) {
        RecurringRoutes.RecurringMoreDetails recurringMoreDetails;
        recurringMoreDetails = recurringMoreDetailViewModel.route;
        recurringMoreDetailViewModel.onIntent$app_playStoreRelease(new RecurringPlanIntent.OpenRecurringOrderPage(str, recurringMoreDetails.getPortfolioId()));
        return Unit.INSTANCE;
    }
}

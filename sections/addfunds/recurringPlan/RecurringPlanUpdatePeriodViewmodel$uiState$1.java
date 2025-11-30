package com.moneyfarm.sections.addfunds.recurringPlan;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;

/* compiled from: RecurringPlanUpdatePeriodViewmodel.kt */
@Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$ErrorState;", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState;", "userSelectedPeriod", "Lcom/moneyfarm/sections/addfunds/recurringPlan/RecurringPlanUpdatePeriodViewmodel$UiState$Period;", "error", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.recurringPlan.RecurringPlanUpdatePeriodViewmodel$uiState$1", f = "RecurringPlanUpdatePeriodViewmodel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class RecurringPlanUpdatePeriodViewmodel$uiState$1 extends SuspendLambda implements Function3<RecurringPlanUpdatePeriodViewmodel.UiState.Period, MfErrorEntity, Continuation<? super Either<? extends RecurringPlanUpdatePeriodViewmodel.ErrorState, ? extends RecurringPlanUpdatePeriodViewmodel.UiState>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ RecurringPlanUpdatePeriodViewmodel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecurringPlanUpdatePeriodViewmodel$uiState$1(RecurringPlanUpdatePeriodViewmodel recurringPlanUpdatePeriodViewmodel, Continuation<? super RecurringPlanUpdatePeriodViewmodel$uiState$1> continuation) {
        super(3, continuation);
        this.this$0 = recurringPlanUpdatePeriodViewmodel;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(RecurringPlanUpdatePeriodViewmodel.UiState.Period period, MfErrorEntity mfErrorEntity, Continuation<? super Either<RecurringPlanUpdatePeriodViewmodel.ErrorState, RecurringPlanUpdatePeriodViewmodel.UiState>> continuation) {
        RecurringPlanUpdatePeriodViewmodel$uiState$1 recurringPlanUpdatePeriodViewmodel$uiState$1 = new RecurringPlanUpdatePeriodViewmodel$uiState$1(this.this$0, continuation);
        recurringPlanUpdatePeriodViewmodel$uiState$1.L$0 = period;
        recurringPlanUpdatePeriodViewmodel$uiState$1.L$1 = mfErrorEntity;
        return recurringPlanUpdatePeriodViewmodel$uiState$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(RecurringPlanUpdatePeriodViewmodel.UiState.Period period, MfErrorEntity mfErrorEntity, Continuation<? super Either<? extends RecurringPlanUpdatePeriodViewmodel.ErrorState, ? extends RecurringPlanUpdatePeriodViewmodel.UiState>> continuation) {
        return invoke2(period, mfErrorEntity, (Continuation<? super Either<RecurringPlanUpdatePeriodViewmodel.ErrorState, RecurringPlanUpdatePeriodViewmodel.UiState>>) continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        RecurringPlanUpdatePeriodViewmodel.UiState.Period period = (RecurringPlanUpdatePeriodViewmodel.UiState.Period) this.L$0;
        MfErrorEntity mfErrorEntity = (MfErrorEntity) this.L$1;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.mapUiState$app_playStoreRelease(period, mfErrorEntity);
    }
}

package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import net.zetetic.database.DatabaseUtils;

/* compiled from: CorporateActionDetailsMainViewModel.kt */
@Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0004H\n"}, d2 = {"<anonymous>", "Larrow/core/Either;", "Lcom/moneyfarm/domain/entities/error/MfErrorEntity;", "Lcom/moneyfarm/domain/entities/portfolioInstrument/CorporateActionEntity;", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionDetailsMainViewModel$reload$1$1$corporateAction$1", f = "CorporateActionDetailsMainViewModel.kt", i = {}, l = {DatabaseUtils.STATEMENT_OTHER}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class CorporateActionDetailsMainViewModel$reload$1$1$corporateAction$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends CorporateActionEntity>>, Object> {
    int label;
    final /* synthetic */ CorporateActionDetailsMainViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionDetailsMainViewModel$reload$1$1$corporateAction$1(CorporateActionDetailsMainViewModel corporateActionDetailsMainViewModel, Continuation<? super CorporateActionDetailsMainViewModel$reload$1$1$corporateAction$1> continuation) {
        super(2, continuation);
        this.this$0 = corporateActionDetailsMainViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorporateActionDetailsMainViewModel$reload$1$1$corporateAction$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, ? extends CorporateActionEntity>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Either<? extends MfErrorEntity, CorporateActionEntity>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Either<? extends MfErrorEntity, CorporateActionEntity>> continuation) {
        return ((CorporateActionDetailsMainViewModel$reload$1$1$corporateAction$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InstrumentRepository instrumentRepository;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        instrumentRepository = this.this$0.instrumentRepository;
        this.label = 1;
        Object corporateAction = instrumentRepository.getCorporateAction(this.this$0.getRoute().getInstrumentId(), this.this$0.getRoute().getCorporateActionId(), this);
        return corporateAction == coroutine_suspended ? coroutine_suspended : corporateAction;
    }
}

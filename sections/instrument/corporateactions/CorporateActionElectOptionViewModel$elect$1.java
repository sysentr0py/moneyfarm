package com.moneyfarm.sections.instrument.corporateactions;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.portfolioInstrument.CorporateActionElectRequestEntity;
import com.moneyfarm.domain.repository.InstrumentRepository;
import com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionSideEffect;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: CorporateActionElectOptionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionViewModel$elect$1", f = "CorporateActionElectOptionViewModel.kt", i = {0, 1, 1}, l = {78, 91}, m = "invokeSuspend", n = {"uiState", "uiState", "sideEffect"}, s = {"L$0", "L$0", "L$1"})
/* loaded from: classes10.dex */
public final class CorporateActionElectOptionViewModel$elect$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ CorporateActionElectOptionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CorporateActionElectOptionViewModel$elect$1(CorporateActionElectOptionViewModel corporateActionElectOptionViewModel, Continuation<? super CorporateActionElectOptionViewModel$elect$1> continuation) {
        super(2, continuation);
        this.this$0 = corporateActionElectOptionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CorporateActionElectOptionViewModel$elect$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((CorporateActionElectOptionViewModel$elect$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x00fc, code lost:
    
        if (r3.send(com.moneyfarm.sections.instrument.corporateactions.CorporateActionElectOptionSideEffect.GoToElectResult.m19132boximpl(r11), r10) == r0) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00fe, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00b2, code lost:
    
        if (r11 == r0) goto L30;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        CorporateActionElectOptionScreenState value;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        InstrumentRepository instrumentRepository;
        BigDecimal m19133constructorimpl;
        Channel channel;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            value = this.this$0.getUiStateFlow().getValue();
            if (value.getSubmissionEnabled() && value.getInputQuantity() != null) {
                mutableStateFlow = this.this$0._isBusyFlow;
                if (((Boolean) mutableStateFlow.getValue()).booleanValue()) {
                    return Unit.INSTANCE;
                }
                mutableStateFlow2 = this.this$0._isBusyFlow;
                mutableStateFlow2.setValue(Boxing.boxBoolean(true));
                instrumentRepository = this.this$0.instrumentRepository;
                this.L$0 = value;
                this.label = 1;
                obj = instrumentRepository.electCorporateAction(this.this$0.getRoute().getInstrumentId(), this.this$0.getRoute().getCorporateActionId(), new CorporateActionElectRequestEntity(this.this$0.getRoute().getPortfolioId(), this.this$0.getRoute().getOption().getId(), value.getInputQuantity()), this);
            } else {
                return Unit.INSTANCE;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                mutableStateFlow3 = this.this$0._isBusyFlow;
                mutableStateFlow3.setValue(Boxing.boxBoolean(false));
                return Unit.INSTANCE;
            }
            value = (CorporateActionElectOptionScreenState) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Right) {
            m19133constructorimpl = CorporateActionElectOptionSideEffect.GoToElectResult.m19133constructorimpl(value.getInputQuantity());
        } else if (either instanceof Either.Left) {
            m19133constructorimpl = CorporateActionElectOptionSideEffect.GoToElectResult.m19133constructorimpl(null);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        channel = this.this$0.sideEffectChannel;
        this.L$0 = SpillingKt.nullOutSpilledVariable(value);
        this.L$1 = SpillingKt.nullOutSpilledVariable(m19133constructorimpl);
        this.label = 2;
    }
}

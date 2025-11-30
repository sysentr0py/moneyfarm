package com.moneyfarm.sections.pension.transferonly.screens;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.SavedStateHandle;
import arrow.core.Either;
import com.moneyfarm.domain.entities.payment.NewTransferEntity;
import com.moneyfarm.domain.repository.SippRepository;
import com.moneyfarm.sections.pension.transferonly.TransferOnlyRoute;
import com.moneyfarm.sections.pension.transferonly.screens.TOSafeguard;
import java.math.BigDecimal;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TOSafeguardViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.transferonly.screens.TOSafeguardViewModel$submitTransfer$1", f = "TOSafeguardViewModel.kt", i = {0, 0, 0, 0, 0}, l = {96}, m = "invokeSuspend", n = {TransferOnlyRoute.ARG_PROVIDER_ID, TransferOnlyRoute.ARG_POLICY_NUMBER, TransferOnlyRoute.ARG_TOTAL_VALUE, TransferOnlyRoute.ARG_PART_VALUE, TransferOnlyRoute.ARG_VALUATION_DATE}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes10.dex */
public final class TOSafeguardViewModel$submitTransfer$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ TOSafeguardViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TOSafeguardViewModel$submitTransfer$1(TOSafeguardViewModel tOSafeguardViewModel, Continuation<? super TOSafeguardViewModel$submitTransfer$1> continuation) {
        super(2, continuation);
        this.this$0 = tOSafeguardViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TOSafeguardViewModel$submitTransfer$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TOSafeguardViewModel$submitTransfer$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        SavedStateHandle savedStateHandle;
        SavedStateHandle savedStateHandle2;
        SavedStateHandle savedStateHandle3;
        BigDecimal bigDecimal;
        SavedStateHandle savedStateHandle4;
        BigDecimal bigDecimal2;
        SavedStateHandle savedStateHandle5;
        SippRepository sippRepository;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        MutableStateFlow mutableStateFlow3;
        MutableStateFlow mutableStateFlow4;
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            savedStateHandle = this.this$0.savedStateHandle;
            String str = (String) savedStateHandle.get(TransferOnlyRoute.ARG_PROVIDER_ID);
            String str2 = str == null ? "" : str;
            savedStateHandle2 = this.this$0.savedStateHandle;
            String str3 = (String) savedStateHandle2.get(TransferOnlyRoute.ARG_POLICY_NUMBER);
            String str4 = str3 == null ? "" : str3;
            savedStateHandle3 = this.this$0.savedStateHandle;
            String str5 = (String) savedStateHandle3.get(TransferOnlyRoute.ARG_TOTAL_VALUE);
            if (str5 == null || (bigDecimal = StringsKt.toBigDecimalOrNull(str5)) == null) {
                bigDecimal = BigDecimal.ZERO;
            }
            BigDecimal bigDecimal3 = bigDecimal;
            savedStateHandle4 = this.this$0.savedStateHandle;
            String str6 = (String) savedStateHandle4.get(TransferOnlyRoute.ARG_PART_VALUE);
            if (str6 == null || (bigDecimal2 = StringsKt.toBigDecimalOrNull(str6)) == null) {
                bigDecimal2 = BigDecimal.ZERO;
            }
            BigDecimal bigDecimal4 = bigDecimal2;
            savedStateHandle5 = this.this$0.savedStateHandle;
            String str7 = (String) savedStateHandle5.get(TransferOnlyRoute.ARG_VALUATION_DATE);
            String str8 = str7 == null ? "" : str7;
            sippRepository = this.this$0.sippRepository;
            Intrinsics.checkNotNull(bigDecimal4);
            Intrinsics.checkNotNull(bigDecimal3);
            mutableStateFlow = this.this$0._state;
            boolean areEqual = Intrinsics.areEqual(((TOSafeguard.State) mutableStateFlow.getValue()).getIAmBankrupt(), Boxing.boxBoolean(true));
            mutableStateFlow2 = this.this$0._state;
            this.L$0 = SpillingKt.nullOutSpilledVariable(str2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(str4);
            this.L$2 = SpillingKt.nullOutSpilledVariable(bigDecimal3);
            this.L$3 = SpillingKt.nullOutSpilledVariable(bigDecimal4);
            this.L$4 = SpillingKt.nullOutSpilledVariable(str8);
            this.label = 1;
            obj = sippRepository.addSippTransfer(new NewTransferEntity(str4, bigDecimal4, bigDecimal3, str8, str2, areEqual, Intrinsics.areEqual(((TOSafeguard.State) mutableStateFlow2.getValue()).getHasBenefitsCheck(), Boxing.boxBoolean(true))), this);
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
        TOSafeguardViewModel tOSafeguardViewModel = this.this$0;
        if (either.isLeft()) {
            mutableStateFlow3 = tOSafeguardViewModel._state;
            mutableStateFlow4 = tOSafeguardViewModel._state;
            mutableStateFlow3.setValue(TOSafeguard.State.copy$default((TOSafeguard.State) mutableStateFlow4.getValue(), null, null, false, false, null, 23, null));
            channel = tOSafeguardViewModel._navigationEvent;
            channel.mo9388trySendJP2dKIU(new TransferOnlyRoute.Error(TransferOnlyRoute.RETRY_VALUE_SEND));
        }
        TOSafeguardViewModel tOSafeguardViewModel2 = this.this$0;
        if (either.isRight()) {
            tOSafeguardViewModel2.getTransferList();
        }
        return Unit.INSTANCE;
    }
}

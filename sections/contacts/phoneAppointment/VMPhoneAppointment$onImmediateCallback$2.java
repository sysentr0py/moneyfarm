package com.moneyfarm.sections.contacts.phoneAppointment;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.Success;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.sections.contacts.models.ImmediateCallbackUiState;
import com.moneyfarm.sections.contacts.models.PhoneAppointmentUiState;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment$onImmediateCallback$2", f = "VMPhoneAppointment.kt", i = {1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2}, l = {486, 498, TypedValues.PositionType.TYPE_POSITION_TYPE}, m = "invokeSuspend", n = {"this_$iv", "it$iv", g.h, g.h, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-VMPhoneAppointment$onImmediateCallback$2$2", "$i$a$-let-VMPhoneAppointment$onImmediateCallback$2$2$1", "this_$iv", "it$iv", g.h, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-VMPhoneAppointment$onImmediateCallback$2$2"}, s = {"L$0", "L$3", "L$4", "L$5", "I$0", "I$1", "I$2", "I$3", "L$0", "L$2", "L$3", "I$0", "I$1", "I$2"})
/* loaded from: classes10.dex */
public final class VMPhoneAppointment$onImmediateCallback$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    int I$3;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;
    final /* synthetic */ VMPhoneAppointment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPhoneAppointment$onImmediateCallback$2(VMPhoneAppointment vMPhoneAppointment, Continuation<? super VMPhoneAppointment$onImmediateCallback$2> continuation) {
        super(2, continuation);
        this.this$0 = vMPhoneAppointment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPhoneAppointment$onImmediateCallback$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPhoneAppointment$onImmediateCallback$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0184, code lost:
    
        if (r12.send(r13, r24) == r1) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x0081, code lost:
    
        if (r2 == r1) goto L38;
     */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0114  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        AppointmentRepository appointmentRepository;
        Object bookImmediateCallback;
        Either either;
        Success success;
        int i;
        int i2;
        int i3;
        Either either2;
        VMPhoneAppointment vMPhoneAppointment;
        Either either3;
        AppointmentRepository appointmentRepository2;
        Object deleteAppointment;
        Either either4;
        Success success2;
        int i4;
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        Channel channel;
        Either either5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i5 = this.label;
        if (i5 == 0) {
            ResultKt.throwOnFailure(obj);
            appointmentRepository = this.this$0.appointmentRepository;
            this.label = 1;
            bookImmediateCallback = appointmentRepository.bookImmediateCallback(this.this$0.getAppointmentCategory(), this.this$0.getFullPhoneNumber(), this);
        } else if (i5 == 1) {
            ResultKt.throwOnFailure(obj);
            bookImmediateCallback = obj;
        } else {
            if (i5 != 2) {
                if (i5 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            int i6 = this.I$2;
            i3 = this.I$1;
            int i7 = this.I$0;
            Success success3 = (Success) this.L$4;
            Either either6 = (Either) this.L$3;
            Either either7 = (Either) this.L$2;
            VMPhoneAppointment vMPhoneAppointment2 = (VMPhoneAppointment) this.L$1;
            Either either8 = (Either) this.L$0;
            ResultKt.throwOnFailure(obj);
            either4 = either8;
            vMPhoneAppointment = vMPhoneAppointment2;
            either3 = either7;
            either2 = either6;
            success2 = success3;
            i4 = i7;
            i = i6;
            deleteAppointment = obj;
            either5 = (Either) deleteAppointment;
            if (either5.isRight()) {
                vMPhoneAppointment.setAppointmentId(null);
            }
            i2 = i;
            i = i4;
            success = success2;
            either = either4;
            mutableStateFlow2 = vMPhoneAppointment._uiStateFlow;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, PhoneAppointmentUiState.copy$default((PhoneAppointmentUiState) value2, null, null, null, null, null, false, false, 95, null)));
            channel = vMPhoneAppointment.immediateCallbackUiStateChannel;
            ImmediateCallbackUiState immediateCallbackUiState = new ImmediateCallbackUiState(vMPhoneAppointment.getImmediateCallbackRequestedLabel(), vMPhoneAppointment.getImmediateCallbackRequestedCta());
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.L$1 = either3;
            this.L$2 = SpillingKt.nullOutSpilledVariable(either2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(success);
            this.L$4 = null;
            this.L$5 = null;
            this.I$0 = i;
            this.I$1 = i3;
            this.I$2 = i2;
            this.label = 3;
        }
        either = (Either) bookImmediateCallback;
        VMPhoneAppointment vMPhoneAppointment3 = this.this$0;
        if (either.isLeft()) {
            mutableStateFlow = vMPhoneAppointment3._uiStateFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default((PhoneAppointmentUiState) value, null, null, null, null, null, false, true, 31, null)));
        }
        VMPhoneAppointment vMPhoneAppointment4 = this.this$0;
        if (either.isRight()) {
            success = (Success) ((Either.Right) either).getValue();
            String appointmentId = vMPhoneAppointment4.getAppointmentId();
            i = 0;
            if (appointmentId != null) {
                appointmentRepository2 = vMPhoneAppointment4.appointmentRepository;
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = vMPhoneAppointment4;
                this.L$2 = either;
                this.L$3 = SpillingKt.nullOutSpilledVariable(either);
                this.L$4 = SpillingKt.nullOutSpilledVariable(success);
                this.L$5 = SpillingKt.nullOutSpilledVariable(appointmentId);
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.I$3 = 0;
                this.label = 2;
                deleteAppointment = appointmentRepository2.deleteAppointment(appointmentId, this);
                if (deleteAppointment != coroutine_suspended) {
                    i3 = 0;
                    either2 = either;
                    either4 = either2;
                    vMPhoneAppointment = vMPhoneAppointment4;
                    success2 = success;
                    either3 = either4;
                    i4 = 0;
                    either5 = (Either) deleteAppointment;
                    if (either5.isRight()) {
                    }
                    i2 = i;
                    i = i4;
                    success = success2;
                    either = either4;
                    mutableStateFlow2 = vMPhoneAppointment._uiStateFlow;
                    do {
                        value2 = mutableStateFlow2.getValue();
                    } while (!mutableStateFlow2.compareAndSet(value2, PhoneAppointmentUiState.copy$default((PhoneAppointmentUiState) value2, null, null, null, null, null, false, false, 95, null)));
                    channel = vMPhoneAppointment.immediateCallbackUiStateChannel;
                    ImmediateCallbackUiState immediateCallbackUiState2 = new ImmediateCallbackUiState(vMPhoneAppointment.getImmediateCallbackRequestedLabel(), vMPhoneAppointment.getImmediateCallbackRequestedCta());
                    this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                    this.L$1 = either3;
                    this.L$2 = SpillingKt.nullOutSpilledVariable(either2);
                    this.L$3 = SpillingKt.nullOutSpilledVariable(success);
                    this.L$4 = null;
                    this.L$5 = null;
                    this.I$0 = i;
                    this.I$1 = i3;
                    this.I$2 = i2;
                    this.label = 3;
                }
                return coroutine_suspended;
            }
            i2 = 0;
            i3 = 0;
            either2 = either;
            vMPhoneAppointment = vMPhoneAppointment4;
            either3 = either2;
            mutableStateFlow2 = vMPhoneAppointment._uiStateFlow;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, PhoneAppointmentUiState.copy$default((PhoneAppointmentUiState) value2, null, null, null, null, null, false, false, 95, null)));
            channel = vMPhoneAppointment.immediateCallbackUiStateChannel;
            ImmediateCallbackUiState immediateCallbackUiState22 = new ImmediateCallbackUiState(vMPhoneAppointment.getImmediateCallbackRequestedLabel(), vMPhoneAppointment.getImmediateCallbackRequestedCta());
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.L$1 = either3;
            this.L$2 = SpillingKt.nullOutSpilledVariable(either2);
            this.L$3 = SpillingKt.nullOutSpilledVariable(success);
            this.L$4 = null;
            this.L$5 = null;
            this.I$0 = i;
            this.I$1 = i3;
            this.I$2 = i2;
            this.label = 3;
        }
        return Unit.INSTANCE;
    }
}

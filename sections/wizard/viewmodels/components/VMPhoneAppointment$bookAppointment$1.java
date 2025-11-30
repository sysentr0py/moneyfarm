package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneAppointment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneAppointment$bookAppointment$1", f = "VMPhoneAppointment.kt", i = {}, l = {284}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class VMPhoneAppointment$bookAppointment$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $category;
    final /* synthetic */ String $phoneNumber;
    final /* synthetic */ String $reason;
    final /* synthetic */ String $slot;
    final /* synthetic */ VMPhoneAppointment.AppointmentType $type;
    int label;
    final /* synthetic */ VMPhoneAppointment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPhoneAppointment$bookAppointment$1(VMPhoneAppointment vMPhoneAppointment, String str, VMPhoneAppointment.AppointmentType appointmentType, String str2, String str3, String str4, Continuation<? super VMPhoneAppointment$bookAppointment$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPhoneAppointment;
        this.$category = str;
        this.$type = appointmentType;
        this.$phoneNumber = str2;
        this.$slot = str3;
        this.$reason = str4;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPhoneAppointment$bookAppointment$1(this.this$0, this.$category, this.$type, this.$phoneNumber, this.$slot, this.$reason, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPhoneAppointment$bookAppointment$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveDataResult.Success success;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getAppointmentRepository().bookAppointment(this.$category, this.$type.getKey(), this.$phoneNumber, this.$slot, this.$reason, this);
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
        if (either instanceof Either.Left) {
            success = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            success = new LiveDataResult.Success(Unit.INSTANCE);
        }
        this.this$0.getMBookAppointmentLiveData().setValue(success);
        return Unit.INSTANCE;
    }
}

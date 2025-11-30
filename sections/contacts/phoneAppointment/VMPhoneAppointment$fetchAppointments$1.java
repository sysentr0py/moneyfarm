package com.moneyfarm.sections.contacts.phoneAppointment;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.entities.appointment.AppointmentEntity;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment$fetchAppointments$1", f = "VMPhoneAppointment.kt", i = {}, l = {286}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class VMPhoneAppointment$fetchAppointments$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VMPhoneAppointment this$0;

    /* compiled from: VMPhoneAppointment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes10.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppointmentCommons.Type.values().length];
            try {
                iArr[AppointmentCommons.Type.Video.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPhoneAppointment$fetchAppointments$1(VMPhoneAppointment vMPhoneAppointment, Continuation<? super VMPhoneAppointment$fetchAppointments$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPhoneAppointment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPhoneAppointment$fetchAppointments$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPhoneAppointment$fetchAppointments$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppointmentRepository appointmentRepository;
        LiveDataResult.Failure failure;
        int i;
        VMPhoneAppointment.AppointmentType appointmentType;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = this.label;
        if (i2 == 0) {
            ResultKt.throwOnFailure(obj);
            appointmentRepository = this.this$0.appointmentRepository;
            this.label = 1;
            obj = appointmentRepository.getAppointments(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        VMPhoneAppointment vMPhoneAppointment = this.this$0;
        if (either instanceof Either.Right) {
            List<AppointmentEntity> nextAppointments = PhoneAppointmentUtilsKt.getNextAppointments((List) ((Either.Right) either).getValue());
            AppointmentEntity appointmentEntity = (AppointmentEntity) CollectionsKt.firstOrNull((List) nextAppointments);
            if (appointmentEntity != null) {
                if (WhenMappings.$EnumSwitchMapping$0[appointmentEntity.getType().ordinal()] == 1) {
                    appointmentType = VMPhoneAppointment.AppointmentType.Video;
                } else {
                    appointmentType = VMPhoneAppointment.AppointmentType.Phone;
                }
                vMPhoneAppointment.setType(appointmentType);
                vMPhoneAppointment.onSlotSelected(appointmentEntity.getSlot());
                vMPhoneAppointment.setAppointmentId(appointmentEntity.getId());
                Pair<String, String> appointmentPhoneNumber = vMPhoneAppointment.getAppointmentPhoneNumber(appointmentEntity.getPhoneNumber());
                vMPhoneAppointment.setCountryPrefix(appointmentPhoneNumber.getFirst());
                vMPhoneAppointment.setPhoneNumber(appointmentPhoneNumber.getSecond());
                i = nextAppointments.size();
            } else {
                i = 0;
            }
            failure = new LiveDataResult.Success(Boxing.boxInt(i));
        } else if (either instanceof Either.Left) {
            failure = new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue());
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.this$0.getFetchAppointmentsChannel().mo9388trySendJP2dKIU(failure);
        this.this$0.updateSummary();
        return Unit.INSTANCE;
    }
}

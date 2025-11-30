package com.moneyfarm.ui.viewmodels;

import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.MutableLiveData;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment;
import com.salesforce.marketingcloud.analytics.stats.b;
import java.util.Calendar;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMCellPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.ui.viewmodels.VMCellPhoneAppointment$fetchTimeSlots$1", f = "VMCellPhoneAppointment.kt", i = {}, l = {b.m}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class VMCellPhoneAppointment$fetchTimeSlots$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Calendar $calendar;
    final /* synthetic */ List<VMCellPhoneAppointment.DayEntry> $timeSlots;
    int label;
    final /* synthetic */ VMCellPhoneAppointment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMCellPhoneAppointment$fetchTimeSlots$1(VMCellPhoneAppointment vMCellPhoneAppointment, Calendar calendar, List<VMCellPhoneAppointment.DayEntry> list, Continuation<? super VMCellPhoneAppointment$fetchTimeSlots$1> continuation) {
        super(2, continuation);
        this.this$0 = vMCellPhoneAppointment;
        this.$calendar = calendar;
        this.$timeSlots = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMCellPhoneAppointment$fetchTimeSlots$1(this.this$0, this.$calendar, this.$timeSlots, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMCellPhoneAppointment$fetchTimeSlots$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppointmentRepository appointmentRepository;
        MutableLiveData mutableLiveData;
        MutableStateFlow mutableStateFlow;
        Object value;
        MutableLiveData mutableLiveData2;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            appointmentRepository = this.this$0.appointmentRepository;
            this.label = 1;
            obj = appointmentRepository.getAppointmentsAvailability(this.$calendar.getTimeInMillis(), this.this$0.getCategory(), this);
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
            mutableLiveData2 = this.this$0.mLiveData;
            mutableLiveData2.postValue(new LiveDataResult.Failure((MfErrorEntity) ((Either.Left) either).getValue()));
            mutableStateFlow2 = this.this$0._weekEntryFlow;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, VMCellPhoneAppointment.AppointmentsUiState.copy$default((VMCellPhoneAppointment.AppointmentsUiState) value2, null, null, null, true, false, 7, null)));
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            this.$timeSlots.add(new VMCellPhoneAppointment.DayEntry(this.$calendar, (List) ((Either.Right) either).getValue()));
            if (this.$calendar.get(7) == 6) {
                VMCellPhoneAppointment.WeekEntry weekEntry = new VMCellPhoneAppointment.WeekEntry(this.$timeSlots);
                VMCellPhoneAppointment vMCellPhoneAppointment = this.this$0;
                vMCellPhoneAppointment.setWeekEntry(weekEntry);
                mutableLiveData = vMCellPhoneAppointment.mLiveData;
                mutableLiveData.postValue(new LiveDataResult.Success(weekEntry));
                mutableStateFlow = vMCellPhoneAppointment._weekEntryFlow;
                do {
                    value = mutableStateFlow.getValue();
                } while (!mutableStateFlow.compareAndSet(value, VMCellPhoneAppointment.AppointmentsUiState.copy$default((VMCellPhoneAppointment.AppointmentsUiState) value, weekEntry, null, null, false, false, 6, null)));
            } else {
                VMCellPhoneAppointment vMCellPhoneAppointment2 = this.this$0;
                Calendar calendar = Calendar.getInstance();
                calendar.setTimeInMillis(this.$calendar.getTimeInMillis());
                calendar.set(6, calendar.get(6) + 1);
                Intrinsics.checkNotNullExpressionValue(calendar, "apply(...)");
                vMCellPhoneAppointment2.fetchTimeSlots(calendar, this.$timeSlots);
            }
        }
        return Unit.INSTANCE;
    }
}

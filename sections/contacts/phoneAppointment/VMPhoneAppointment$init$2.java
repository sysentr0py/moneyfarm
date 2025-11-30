package com.moneyfarm.sections.contacts.phoneAppointment;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.appointment.AppointmentCategoryEntity;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.sections.contacts.models.CallType;
import com.moneyfarm.sections.contacts.models.PhoneAppointmentUiState;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.phoneAppointment.VMPhoneAppointment$init$2", f = "VMPhoneAppointment.kt", i = {}, l = {328}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class VMPhoneAppointment$init$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VMPhoneAppointment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPhoneAppointment$init$2(VMPhoneAppointment vMPhoneAppointment, Continuation<? super VMPhoneAppointment$init$2> continuation) {
        super(2, continuation);
        this.this$0 = vMPhoneAppointment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPhoneAppointment$init$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPhoneAppointment$init$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        AppointmentRepository appointmentRepository;
        Object appointmentsCategories;
        MutableStateFlow mutableStateFlow;
        Object value;
        PhoneAppointmentUiState phoneAppointmentUiState;
        PhoneAppointmentUiState.CallTypeData callTypeData;
        PhoneAppointmentUiState.AppointmentTypeData appointmentTypeData;
        Object value2;
        CallType stateModel;
        PhoneAppointmentUiState.AlertData alertData;
        AppointmentCategoryEntity appointmentCategoryEntity;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            appointmentRepository = this.this$0.appointmentRepository;
            this.label = 1;
            appointmentsCategories = appointmentRepository.getAppointmentsCategories(this.this$0.getAppointmentCategory(), this);
            if (appointmentsCategories == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            appointmentsCategories = obj;
        }
        Either either = (Either) appointmentsCategories;
        mutableStateFlow = this.this$0._uiStateFlow;
        VMPhoneAppointment vMPhoneAppointment = this.this$0;
        do {
            value = mutableStateFlow.getValue();
            phoneAppointmentUiState = (PhoneAppointmentUiState) value;
            List list = (List) either.getOrNull();
            callTypeData = null;
            appointmentTypeData = (list == null || (appointmentCategoryEntity = (AppointmentCategoryEntity) CollectionsKt.firstOrNull(list)) == null || !appointmentCategoryEntity.getImmediateCallback() || !FeatureProviders.INSTANCE.isEnabled(new Feature.DashboardImmediateCallback())) ? null : new PhoneAppointmentUiState.AppointmentTypeData(vMPhoneAppointment.getAppointmentTypeImmediateCallback(), vMPhoneAppointment.getAppointmentTypeBookAppointment(), vMPhoneAppointment.getImmediateCallbackDescription(), PhoneAppointmentUiState.AppointmentType.ImmediateCallback);
            if (either instanceof Either.Left) {
                value2 = CollectionsKt.emptyList();
            } else {
                if (!(either instanceof Either.Right)) {
                    throw new NoWhenBranchMatchedException();
                }
                value2 = ((Either.Right) either).getValue();
            }
            Iterable iterable = (Iterable) value2;
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it = iterable.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (((AppointmentCategoryEntity) it.next()).getTypes().contains(AppointmentCommons.Type.Video)) {
                        String typeHeader = vMPhoneAppointment.getTypeHeader();
                        HugeIcons icon = HugeIcons.INSTANCE.getIcon("call-02");
                        String typePhone = vMPhoneAppointment.getTypePhone();
                        HugeIcons icon2 = HugeIcons.INSTANCE.getIcon("video-01");
                        String typeVideo = vMPhoneAppointment.getTypeVideo();
                        stateModel = vMPhoneAppointment.toStateModel(vMPhoneAppointment.getType());
                        alertData = vMPhoneAppointment.getAlertData(vMPhoneAppointment.getType());
                        callTypeData = new PhoneAppointmentUiState.CallTypeData(typeHeader, icon, typePhone, icon2, typeVideo, stateModel, alertData);
                        break;
                    }
                }
            }
        } while (!mutableStateFlow.compareAndSet(value, PhoneAppointmentUiState.copy$default(phoneAppointmentUiState, appointmentTypeData, callTypeData, null, null, null, false, either.isLeft(), 28, null)));
        this.this$0.validate();
        return Unit.INSTANCE;
    }
}

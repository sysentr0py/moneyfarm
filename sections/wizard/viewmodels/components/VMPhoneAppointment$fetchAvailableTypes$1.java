package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.appointment.AppointmentCategoryEntity;
import com.moneyfarm.domain.entities.appointment.AppointmentCommons;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneAppointment;
import java.util.ArrayList;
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

/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneAppointment$fetchAvailableTypes$1", f = "VMPhoneAppointment.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
final class VMPhoneAppointment$fetchAvailableTypes$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ VMPhoneAppointment this$0;

    /* compiled from: VMPhoneAppointment.kt */
    @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
    /* loaded from: classes11.dex */
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppointmentCommons.Type.values().length];
            try {
                iArr[AppointmentCommons.Type.Phone.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppointmentCommons.Type.Video.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPhoneAppointment$fetchAvailableTypes$1(VMPhoneAppointment vMPhoneAppointment, Continuation<? super VMPhoneAppointment$fetchAvailableTypes$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPhoneAppointment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPhoneAppointment$fetchAvailableTypes$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPhoneAppointment$fetchAvailableTypes$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ba, code lost:
    
        if ((r6 != null ? r6.getImmediateCallback() : false) != false) goto L43;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ArrayList emptyList;
        LiveDataResult.Success success;
        List<AppointmentCommons.Type> types;
        VMPhoneAppointment.AppointmentType appointmentType;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        boolean z = true;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getAppointmentRepository().getAppointmentsCategories(this.this$0.getCategory(true), this);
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
            Either.Right right = (Either.Right) either;
            AppointmentCategoryEntity appointmentCategoryEntity = (AppointmentCategoryEntity) CollectionsKt.firstOrNull((List) right.getValue());
            if (appointmentCategoryEntity == null || (types = appointmentCategoryEntity.getTypes()) == null) {
                emptyList = CollectionsKt.emptyList();
            } else {
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = types.iterator();
                while (it.hasNext()) {
                    int i2 = WhenMappings.$EnumSwitchMapping$0[((AppointmentCommons.Type) it.next()).ordinal()];
                    if (i2 == 1) {
                        appointmentType = VMPhoneAppointment.AppointmentType.Phone;
                    } else {
                        appointmentType = i2 != 2 ? null : VMPhoneAppointment.AppointmentType.Video;
                    }
                    if (appointmentType != null) {
                        arrayList.add(appointmentType);
                    }
                }
                emptyList = arrayList;
            }
            if (this.this$0.callMeNowEnabled()) {
                AppointmentCategoryEntity appointmentCategoryEntity2 = (AppointmentCategoryEntity) CollectionsKt.firstOrNull((List) right.getValue());
            }
            z = false;
            success = new LiveDataResult.Success(new VMPhoneAppointment.AppointmentTypes(emptyList, z));
        }
        this.this$0.getMAppointmentTypesLiveData().setValue(success);
        return Unit.INSTANCE;
    }
}

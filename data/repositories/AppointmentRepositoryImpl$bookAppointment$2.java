package com.moneyfarm.data.repositories;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.http.MfClientManagerDelegate;
import com.moneyfarm.data.publicApi.Appointment;
import com.moneyfarm.data.publicApi.AppointmentRequest;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;

/* compiled from: AppointmentRepositoryImpl.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0010\u000e\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", ""}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.repositories.AppointmentRepositoryImpl$bookAppointment$2", f = "AppointmentRepositoryImpl.kt", i = {}, l = {36}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
final class AppointmentRepositoryImpl$bookAppointment$2 extends SuspendLambda implements Function1<Continuation<? super String>, Object> {
    final /* synthetic */ String $categoryId;
    final /* synthetic */ String $phoneNumber;
    final /* synthetic */ String $reason;
    final /* synthetic */ String $timeSlot;
    final /* synthetic */ String $type;
    int label;
    final /* synthetic */ AppointmentRepositoryImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppointmentRepositoryImpl$bookAppointment$2(AppointmentRepositoryImpl appointmentRepositoryImpl, String str, String str2, String str3, String str4, String str5, Continuation<? super AppointmentRepositoryImpl$bookAppointment$2> continuation) {
        super(1, continuation);
        this.this$0 = appointmentRepositoryImpl;
        this.$categoryId = str;
        this.$type = str2;
        this.$phoneNumber = str3;
        this.$timeSlot = str4;
        this.$reason = str5;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new AppointmentRepositoryImpl$bookAppointment$2(this.this$0, this.$categoryId, this.$type, this.$phoneNumber, this.$timeSlot, this.$reason, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super String> continuation) {
        return ((AppointmentRepositoryImpl$bookAppointment$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MfClientManagerDelegate mfClientManagerDelegate;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mfClientManagerDelegate = this.this$0.mfClientManager;
            this.label = 1;
            obj = mfClientManagerDelegate.bookAppointment(new AppointmentRequest(this.$categoryId, this.$type, this.$phoneNumber, this.$timeSlot, this.$reason), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return ((Appointment) obj).getId();
    }
}

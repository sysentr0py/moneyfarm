package com.moneyfarm.sections.wizard.viewmodels.components;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.salesforce.marketingcloud.push.g;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: VMPhoneAppointment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.viewmodels.components.VMPhoneAppointment$setup$1", f = "VMPhoneAppointment.kt", i = {1, 1, 1, 1, 1, 1}, l = {304, 312}, m = "invokeSuspend", n = {"this_$iv", "it$iv", g.h, "$i$f$onRight", "$i$a$-also-Either$onRight$1$iv", "$i$a$-onRight-VMPhoneAppointment$setup$1$2"}, s = {"L$0", "L$2", "L$3", "I$0", "I$1", "I$2"})
/* loaded from: classes11.dex */
public final class VMPhoneAppointment$setup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int I$0;
    int I$1;
    int I$2;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ VMPhoneAppointment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VMPhoneAppointment$setup$1(VMPhoneAppointment vMPhoneAppointment, Continuation<? super VMPhoneAppointment$setup$1> continuation) {
        super(2, continuation);
        this.this$0 = vMPhoneAppointment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VMPhoneAppointment$setup$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((VMPhoneAppointment$setup$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x00a5, code lost:
    
        if (r1.send(r3, r7) == r0) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a7, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0041, code lost:
    
        if (r8 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Channel channel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getUserDataSource().getUserConsultant(this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        VMPhoneAppointment vMPhoneAppointment = this.this$0;
        if (either.isLeft()) {
            vMPhoneAppointment.fetchAvailableTypes();
        }
        VMPhoneAppointment vMPhoneAppointment2 = this.this$0;
        if (either.isRight()) {
            ConsultantEntity consultantEntity = (ConsultantEntity) ((Either.Right) either).getValue();
            if (FeatureProviders.INSTANCE.isEnabled(new Feature.DedicatedConsultantCalendar(Boxing.boxBoolean(true)))) {
                channel = vMPhoneAppointment2.dedicatedConsultantChannel;
                Unit unit = Unit.INSTANCE;
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = either;
                this.L$2 = SpillingKt.nullOutSpilledVariable(either);
                this.L$3 = SpillingKt.nullOutSpilledVariable(consultantEntity);
                this.I$0 = 0;
                this.I$1 = 0;
                this.I$2 = 0;
                this.label = 2;
            } else {
                vMPhoneAppointment2.fetchAvailableTypes();
            }
        }
        return Unit.INSTANCE;
    }
}

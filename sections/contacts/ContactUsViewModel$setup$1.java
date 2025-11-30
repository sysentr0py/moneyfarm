package com.moneyfarm.sections.contacts;

import android.content.Context;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.core.facilities.featureproviding.Feature;
import com.moneyfarm.core.facilities.featureproviding.FeatureProviders;
import com.moneyfarm.domain.datasource.UserDataSource;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.domain.entities.user.ConsultantEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.domain.repository.AppointmentRepository;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import com.moneyfarm.sections.contacts.UiState;
import com.salesforce.marketingcloud.push.g;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ContactUsViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.ContactUsViewModel$setup$1", f = "ContactUsViewModel.kt", i = {0, 0, 1, 1, 1, 2, 2, 2, 2, 2, 3, 3, 3}, l = {231, 249, 256, 248}, m = "invokeSuspend", n = {"$this$launch", "dedicatedConsultant", "$this$launch", "consultant", "dedicatedConsultant", "$this$launch", "consultant", g.h, "dedicatedConsultant", "$i$a$-let-ContactUsViewModel$setup$1$1", "$this$launch", "consultant", "dedicatedConsultant"}, s = {"L$0", "Z$0", "L$0", "L$1", "Z$0", "L$0", "L$1", "L$4", "Z$0", "I$0", "L$0", "L$1", "Z$0"})
/* loaded from: classes10.dex */
public final class ContactUsViewModel$setup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    Object L$6;
    Object L$7;
    boolean Z$0;
    int label;
    final /* synthetic */ ContactUsViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactUsViewModel$setup$1(ContactUsViewModel contactUsViewModel, Context context, Continuation<? super ContactUsViewModel$setup$1> continuation) {
        super(2, continuation);
        this.this$0 = contactUsViewModel;
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContactUsViewModel$setup$1 contactUsViewModel$setup$1 = new ContactUsViewModel$setup$1(this.this$0, this.$context, continuation);
        contactUsViewModel$setup$1.L$0 = obj;
        return contactUsViewModel$setup$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContactUsViewModel$setup$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x017d, code lost:
    
        if (r7.emit(r5, r22) == r2) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0130, code lost:
    
        if (r5 == r2) goto L53;
     */
    /* JADX WARN: Code restructure failed: missing block: B:53:0x0096, code lost:
    
        if (r7 == r2) goto L53;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0105  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        boolean isEnabled;
        UserDataSource userDataSource;
        Object userConsultant;
        ContactUsViewModel.Consultant.AssignedHidden assignedHidden;
        MutableStateFlow mutableStateFlow;
        UserDataSource userDataSource2;
        Object user;
        ContactUsViewModel.Consultant consultant;
        UserEntity userEntity;
        ContactUsViewModel contactUsViewModel;
        Context context;
        UiState.State.Success success;
        ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel;
        AppointmentRepository appointmentRepository;
        Object appointments;
        ContactUsViewModel.Consultant consultant2;
        UiState uiState;
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            isEnabled = FeatureProviders.INSTANCE.isEnabled(new Feature.DedicatedConsultant());
            userDataSource = this.this$0.userDataSource;
            this.L$0 = coroutineScope;
            this.Z$0 = isEnabled;
            this.label = 1;
            userConsultant = userDataSource.getUserConsultant(this);
        } else if (i == 1) {
            isEnabled = this.Z$0;
            ResultKt.throwOnFailure(obj);
            userConsultant = obj;
        } else if (i == 2) {
            isEnabled = this.Z$0;
            MutableStateFlow mutableStateFlow2 = (MutableStateFlow) this.L$2;
            ContactUsViewModel.Consultant consultant3 = (ContactUsViewModel.Consultant) this.L$1;
            ResultKt.throwOnFailure(obj);
            consultant = consultant3;
            mutableStateFlow = mutableStateFlow2;
            user = obj;
            userEntity = (UserEntity) ((Either) user).getOrNull();
            if (userEntity != null) {
                contactUsViewModel = this.this$0;
                context = this.$context;
                success = UiState.State.Success.INSTANCE;
                consultantPackageLevel = ContactUsViewModel.ConsultantPackageLevel.Private;
                if (!isEnabled) {
                    consultantPackageLevel = null;
                }
                appointmentRepository = contactUsViewModel.appointmentRepository;
                this.L$0 = coroutineScope;
                this.L$1 = consultant;
                this.L$2 = contactUsViewModel;
                this.L$3 = context;
                this.L$4 = userEntity;
                this.L$5 = success;
                this.L$6 = consultantPackageLevel;
                this.L$7 = mutableStateFlow;
                this.Z$0 = isEnabled;
                this.I$0 = 0;
                this.label = 3;
                appointments = appointmentRepository.getAppointments(this);
            }
            uiState = ContactUsViewModel.getUiState$default(this.this$0, UiState.State.Error.INSTANCE, this.$context, null, null, null, null, 60, null);
            consultant2 = consultant;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(consultant2);
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.L$7 = null;
            this.Z$0 = isEnabled;
            this.label = 4;
        } else {
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            isEnabled = this.Z$0;
            MutableStateFlow mutableStateFlow3 = (MutableStateFlow) this.L$7;
            ContactUsViewModel.ConsultantPackageLevel consultantPackageLevel2 = (ContactUsViewModel.ConsultantPackageLevel) this.L$6;
            UiState.State.Success success2 = (UiState.State.Success) this.L$5;
            userEntity = (UserEntity) this.L$4;
            context = (Context) this.L$3;
            contactUsViewModel = (ContactUsViewModel) this.L$2;
            consultant = (ContactUsViewModel.Consultant) this.L$1;
            ResultKt.throwOnFailure(obj);
            consultantPackageLevel = consultantPackageLevel2;
            success = success2;
            mutableStateFlow = mutableStateFlow3;
            appointments = obj;
            consultant2 = consultant;
            uiState = contactUsViewModel.getUiState(success, context, userEntity, consultantPackageLevel, consultant2, (Either) appointments);
            if (uiState == null) {
                consultant = consultant2;
                uiState = ContactUsViewModel.getUiState$default(this.this$0, UiState.State.Error.INSTANCE, this.$context, null, null, null, null, 60, null);
                consultant2 = consultant;
            }
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(consultant2);
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.L$7 = null;
            this.Z$0 = isEnabled;
            this.label = 4;
        }
        Either either = (Either) userConsultant;
        if (either instanceof Either.Right) {
            ConsultantEntity consultantEntity = (ConsultantEntity) ((Either.Right) either).getValue();
            if (isEnabled) {
                assignedHidden = new ContactUsViewModel.Consultant.Assigned(consultantEntity);
            } else {
                assignedHidden = new ContactUsViewModel.Consultant.AssignedHidden(consultantEntity);
            }
        } else {
            if (!(either instanceof Either.Left)) {
                throw new NoWhenBranchMatchedException();
            }
            MfErrorEntity mfErrorEntity = (MfErrorEntity) ((Either.Left) either).getValue();
            if (isEnabled) {
                assignedHidden = mfErrorEntity instanceof MfErrorEntity.NotFound ? ContactUsViewModel.Consultant.NotAssigned.INSTANCE : ContactUsViewModel.Consultant.Error.INSTANCE;
            } else {
                assignedHidden = null;
            }
        }
        mutableStateFlow = this.this$0._uiStateFlow;
        userDataSource2 = this.this$0.userDataSource;
        this.L$0 = coroutineScope;
        this.L$1 = assignedHidden;
        this.L$2 = mutableStateFlow;
        this.Z$0 = isEnabled;
        this.label = 2;
        user = userDataSource2.getUser(this);
        if (user != coroutine_suspended) {
            consultant = assignedHidden;
            userEntity = (UserEntity) ((Either) user).getOrNull();
            if (userEntity != null) {
            }
            uiState = ContactUsViewModel.getUiState$default(this.this$0, UiState.State.Error.INSTANCE, this.$context, null, null, null, null, 60, null);
            consultant2 = consultant;
            this.L$0 = SpillingKt.nullOutSpilledVariable(coroutineScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(consultant2);
            this.L$2 = null;
            this.L$3 = null;
            this.L$4 = null;
            this.L$5 = null;
            this.L$6 = null;
            this.L$7 = null;
            this.Z$0 = isEnabled;
            this.label = 4;
        }
        return coroutine_suspended;
    }
}

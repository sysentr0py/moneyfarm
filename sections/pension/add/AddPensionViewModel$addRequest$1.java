package com.moneyfarm.sections.pension.add;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.pension.FindCheckTransferEntity;
import com.moneyfarm.domain.entities.pension.FindCheckTransferRequestEntity;
import com.moneyfarm.domain.repository.PensionRepository;
import com.moneyfarm.sections.pension.add.AddPensionState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import io.sentry.protocol.Response;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: AddPensionViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.AddPensionViewModel$addRequest$1", f = "AddPensionViewModel.kt", i = {0, 1, 1, 2, 2, 2, 3, 3, 3}, l = {314, TypedValues.AttributesType.TYPE_PATH_ROTATE, 321, 322}, m = "invokeSuspend", n = {"request", "request", Response.TYPE, "request", Response.TYPE, OnfidoLauncher.KEY_RESULT, "request", Response.TYPE, OnfidoLauncher.KEY_RESULT}, s = {"L$0", "L$0", "L$1", "L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes10.dex */
public final class AddPensionViewModel$addRequest$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ AddPensionViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AddPensionViewModel$addRequest$1(AddPensionViewModel addPensionViewModel, Continuation<? super AddPensionViewModel$addRequest$1> continuation) {
        super(2, continuation);
        this.this$0 = addPensionViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AddPensionViewModel$addRequest$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((AddPensionViewModel$addRequest$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x01aa, code lost:
    
        if (r2 != r1) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0146, code lost:
    
        if (r3.emit(com.moneyfarm.sections.pension.add.AddPensionEvent.Error.INSTANCE, r17) == r1) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x011f, code lost:
    
        if (r2 == r1) goto L45;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Pension pension;
        FindCheckTransferRequestEntity.EmployerContribution employerContribution;
        Pension pension2;
        Pension pension3;
        FindCheckTransferRequestEntity.PensionProviderDetails pensionProviderDetails;
        Pension pension4;
        FindCheckTransferRequestEntity findCheckTransferRequestEntity;
        PensionRepository pensionRepository;
        Object postFindCheckAndTransferRequest;
        Pension pension5;
        Pension pension6;
        Pension pension7;
        Pension pension8;
        String formatYearToFirstDay;
        Pension pension9;
        String formatYearToFirstDay2;
        Pension pension10;
        Pension pension11;
        Pension pension12;
        MutableStateFlow mutableStateFlow;
        Either either;
        FindCheckTransferEntity findCheckTransferEntity;
        FindCheckTransferRequestEntity findCheckTransferRequestEntity2;
        MutableSharedFlow mutableSharedFlow;
        Object shouldShowTransferInfoItem;
        List list;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pension = this.this$0.pension;
            if (Intrinsics.areEqual(pension.getEmployerCurrentlyContributing(), Boxing.boxBoolean(true))) {
                employerContribution = FindCheckTransferRequestEntity.EmployerContribution.YES;
            } else {
                employerContribution = FindCheckTransferRequestEntity.EmployerContribution.NO;
            }
            pension2 = this.this$0.pension;
            boolean isProviderManual = pension2.isProviderManual();
            pension3 = this.this$0.pension;
            FindCheckTransferRequestEntity.EmployerDetails employerDetails = null;
            if (pension3.getProvider() != null) {
                AddPensionViewModel addPensionViewModel = this.this$0;
                pension10 = addPensionViewModel.pension;
                String provider = pension10.getProvider();
                Intrinsics.checkNotNull(provider);
                pension11 = addPensionViewModel.pension;
                String policyNumber = pension11.getPolicyNumber();
                pension12 = addPensionViewModel.pension;
                BigDecimal estimatedValue = pension12.getEstimatedValue();
                pensionProviderDetails = new FindCheckTransferRequestEntity.PensionProviderDetails(provider, policyNumber, estimatedValue != null ? Boxing.boxDouble(estimatedValue.doubleValue()) : null);
            } else {
                pensionProviderDetails = null;
            }
            pension4 = this.this$0.pension;
            if (pension4.getEmployerName() != null) {
                AddPensionViewModel addPensionViewModel2 = this.this$0;
                pension5 = addPensionViewModel2.pension;
                String employerName = pension5.getEmployerName();
                Intrinsics.checkNotNull(employerName);
                pension6 = addPensionViewModel2.pension;
                String employerIndustry = pension6.getEmployerIndustry();
                pension7 = addPensionViewModel2.pension;
                String employerLocation = pension7.getEmployerLocation();
                pension8 = addPensionViewModel2.pension;
                formatYearToFirstDay = addPensionViewModel2.formatYearToFirstDay(pension8.getEmployedFrom());
                pension9 = addPensionViewModel2.pension;
                formatYearToFirstDay2 = addPensionViewModel2.formatYearToFirstDay(pension9.getEmployedTo());
                employerDetails = new FindCheckTransferRequestEntity.EmployerDetails(employerName, employerLocation, employerIndustry, formatYearToFirstDay, formatYearToFirstDay2);
            }
            findCheckTransferRequestEntity = new FindCheckTransferRequestEntity(employerContribution, isProviderManual, pensionProviderDetails, employerDetails);
            pensionRepository = this.this$0.pensionRepository;
            this.L$0 = SpillingKt.nullOutSpilledVariable(findCheckTransferRequestEntity);
            this.label = 1;
            postFindCheckAndTransferRequest = pensionRepository.postFindCheckAndTransferRequest(findCheckTransferRequestEntity, this);
        } else if (i == 1) {
            FindCheckTransferRequestEntity findCheckTransferRequestEntity3 = (FindCheckTransferRequestEntity) this.L$0;
            ResultKt.throwOnFailure(obj);
            findCheckTransferRequestEntity = findCheckTransferRequestEntity3;
            postFindCheckAndTransferRequest = obj;
        } else {
            if (i == 2) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            if (i != 3) {
                if (i != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                shouldShowTransferInfoItem = obj;
                this.this$0.navigateTo(new AddPensionState.Review(false, ((Boolean) shouldShowTransferInfoItem).booleanValue()));
                list = this.this$0.navigationHistory;
                list.clear();
                return Unit.INSTANCE;
            }
            findCheckTransferEntity = (FindCheckTransferEntity) this.L$2;
            either = (Either) this.L$1;
            findCheckTransferRequestEntity2 = (FindCheckTransferRequestEntity) this.L$0;
            ResultKt.throwOnFailure(obj);
            this.L$0 = SpillingKt.nullOutSpilledVariable(findCheckTransferRequestEntity2);
            this.L$1 = SpillingKt.nullOutSpilledVariable(either);
            this.L$2 = SpillingKt.nullOutSpilledVariable(findCheckTransferEntity);
            this.label = 4;
            shouldShowTransferInfoItem = this.this$0.shouldShowTransferInfoItem(this);
        }
        Either either2 = (Either) postFindCheckAndTransferRequest;
        if (either2 instanceof Either.Left) {
            mutableSharedFlow = this.this$0._event;
            this.L$0 = SpillingKt.nullOutSpilledVariable(findCheckTransferRequestEntity);
            this.L$1 = SpillingKt.nullOutSpilledVariable(either2);
            this.label = 2;
        } else {
            if (!(either2 instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            FindCheckTransferEntity findCheckTransferEntity2 = (FindCheckTransferEntity) ((Either.Right) either2).getValue();
            mutableStateFlow = this.this$0._currentRequests;
            this.L$0 = SpillingKt.nullOutSpilledVariable(findCheckTransferRequestEntity);
            this.L$1 = SpillingKt.nullOutSpilledVariable(either2);
            this.L$2 = SpillingKt.nullOutSpilledVariable(findCheckTransferEntity2);
            this.label = 3;
            if (mutableStateFlow.emit(CollectionsKt.plus((Collection<? extends FindCheckTransferEntity>) this.this$0.m19999getCurrentRequests().getValue(), findCheckTransferEntity2), this) != coroutine_suspended) {
                either = either2;
                findCheckTransferEntity = findCheckTransferEntity2;
                findCheckTransferRequestEntity2 = findCheckTransferRequestEntity;
                this.L$0 = SpillingKt.nullOutSpilledVariable(findCheckTransferRequestEntity2);
                this.L$1 = SpillingKt.nullOutSpilledVariable(either);
                this.L$2 = SpillingKt.nullOutSpilledVariable(findCheckTransferEntity);
                this.label = 4;
                shouldShowTransferInfoItem = this.this$0.shouldShowTransferInfoItem(this);
            }
        }
        return coroutine_suspended;
    }
}

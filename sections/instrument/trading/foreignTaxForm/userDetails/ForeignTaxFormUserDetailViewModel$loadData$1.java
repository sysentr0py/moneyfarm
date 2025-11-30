package com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.trading.UserForm;
import com.moneyfarm.domain.entities.user.Citizenship;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentKt;
import com.moneyfarm.domain.entities.user.taxRelief.TaxReliefDocumentStatus;
import com.moneyfarm.domain.repository.ForeignTaxFormRepository;
import com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxUserDetailState;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ForeignTaxFormUserViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.instrument.trading.foreignTaxForm.userDetails.ForeignTaxFormUserDetailViewModel$loadData$1", f = "ForeignTaxFormUserViewModel.kt", i = {}, l = {68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ForeignTaxFormUserDetailViewModel$loadData$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ForeignTaxFormUserDetailViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeignTaxFormUserDetailViewModel$loadData$1(ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel, Continuation<? super ForeignTaxFormUserDetailViewModel$loadData$1> continuation) {
        super(2, continuation);
        this.this$0 = foreignTaxFormUserDetailViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ForeignTaxFormUserDetailViewModel$loadData$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ForeignTaxFormUserDetailViewModel$loadData$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        ForeignTaxFormRepository foreignTaxFormRepository;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        UserForm userForm;
        MutableStateFlow mutableStateFlow3;
        Object value3;
        ForeignTaxUserDetailState foreignTaxUserDetailState;
        String longCountryName;
        String identifierLabel;
        String isoCountryCode;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._state;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, ForeignTaxUserDetailState.Loading.INSTANCE));
            foreignTaxFormRepository = this.this$0.foreignTaxFormRepository;
            this.label = 1;
            obj = foreignTaxFormRepository.getUserForm(this);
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
        ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel = this.this$0;
        if (either.isRight() && (userForm = (UserForm) ((Either.Right) either).getValue()) != null) {
            foreignTaxFormUserDetailViewModel.currentForm = userForm;
            mutableStateFlow3 = foreignTaxFormUserDetailViewModel._state;
            do {
                value3 = mutableStateFlow3.getValue();
                if (userForm.getStatus() == TaxReliefDocumentStatus.COMPLETED || userForm.getStatus() == TaxReliefDocumentStatus.NOT_ELIGIBLE) {
                    foreignTaxUserDetailState = ForeignTaxUserDetailState.AlreadySubmitted.INSTANCE;
                } else {
                    String fullName = userForm.getFullName();
                    Citizenship citizenship = userForm.getCitizenship();
                    String longCountryName2 = (citizenship == null || (isoCountryCode = citizenship.getIsoCountryCode()) == null) ? null : foreignTaxFormUserDetailViewModel.getLongCountryName(isoCountryCode);
                    if (longCountryName2 == null) {
                        longCountryName2 = "";
                    }
                    longCountryName = foreignTaxFormUserDetailViewModel.getLongCountryName(userForm.getTaxResidence().getIsoCountryCode());
                    identifierLabel = foreignTaxFormUserDetailViewModel.getIdentifierLabel(userForm.getTaxResidence());
                    foreignTaxUserDetailState = new ForeignTaxUserDetailState.UserDetail(fullName, longCountryName2, longCountryName, identifierLabel, userForm.getTaxResidence().getIdentifierValue(), TaxReliefDocumentKt.isAccepted(userForm.getStatus()));
                }
            } while (!mutableStateFlow3.compareAndSet(value3, foreignTaxUserDetailState));
        }
        ForeignTaxFormUserDetailViewModel foreignTaxFormUserDetailViewModel2 = this.this$0;
        if (either.isLeft()) {
            mutableStateFlow2 = foreignTaxFormUserDetailViewModel2._state;
            do {
                value2 = mutableStateFlow2.getValue();
            } while (!mutableStateFlow2.compareAndSet(value2, ForeignTaxUserDetailState.Error.INSTANCE));
        }
        return Unit.INSTANCE;
    }
}

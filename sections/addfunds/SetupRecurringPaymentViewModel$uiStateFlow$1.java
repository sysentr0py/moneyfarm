package com.moneyfarm.sections.addfunds;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.domain.entities.LiveDataResult;
import com.moneyfarm.domain.entities.payment.BankAccountEntity;
import com.moneyfarm.domain.entities.user.UserEntity;
import com.moneyfarm.sections.addfunds.SetupRecurringPaymentScreenState;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function4;

/* compiled from: SetupRecurringPaymentViewModel.kt */
@Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00012 \u0010\u0003\u001a\u001c\u0012\u0016\u0012\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u0004\u0018\u00010\u00012\b\u0010\b\u001a\u0004\u0018\u00010\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000bH\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/domain/entities/LiveDataResult;", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState;", "userAndBankAccountsResult", "Lkotlin/Pair;", "Lcom/moneyfarm/domain/entities/user/UserEntity;", "", "Lcom/moneyfarm/domain/entities/payment/BankAccountEntity;", "selectedDayOverride", "", "selected", "Lcom/moneyfarm/sections/addfunds/SetupRecurringPaymentScreenState$SourceId;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.addfunds.SetupRecurringPaymentViewModel$uiStateFlow$1", f = "SetupRecurringPaymentViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class SetupRecurringPaymentViewModel$uiStateFlow$1 extends SuspendLambda implements Function4<LiveDataResult<Pair<? extends UserEntity, ? extends List<? extends BankAccountEntity>>>, Integer, SetupRecurringPaymentScreenState.SourceId, Continuation<? super LiveDataResult<SetupRecurringPaymentScreenState>>, Object> {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    /* synthetic */ Object L$2;
    int label;
    final /* synthetic */ SetupRecurringPaymentViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetupRecurringPaymentViewModel$uiStateFlow$1(SetupRecurringPaymentViewModel setupRecurringPaymentViewModel, Continuation<? super SetupRecurringPaymentViewModel$uiStateFlow$1> continuation) {
        super(4, continuation);
        this.this$0 = setupRecurringPaymentViewModel;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(LiveDataResult<Pair<UserEntity, List<BankAccountEntity>>> liveDataResult, Integer num, SetupRecurringPaymentScreenState.SourceId sourceId, Continuation<? super LiveDataResult<SetupRecurringPaymentScreenState>> continuation) {
        SetupRecurringPaymentViewModel$uiStateFlow$1 setupRecurringPaymentViewModel$uiStateFlow$1 = new SetupRecurringPaymentViewModel$uiStateFlow$1(this.this$0, continuation);
        setupRecurringPaymentViewModel$uiStateFlow$1.L$0 = liveDataResult;
        setupRecurringPaymentViewModel$uiStateFlow$1.L$1 = num;
        setupRecurringPaymentViewModel$uiStateFlow$1.L$2 = sourceId;
        return setupRecurringPaymentViewModel$uiStateFlow$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Object invoke(LiveDataResult<Pair<? extends UserEntity, ? extends List<? extends BankAccountEntity>>> liveDataResult, Integer num, SetupRecurringPaymentScreenState.SourceId sourceId, Continuation<? super LiveDataResult<SetupRecurringPaymentScreenState>> continuation) {
        return invoke2((LiveDataResult<Pair<UserEntity, List<BankAccountEntity>>>) liveDataResult, num, sourceId, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        LiveDataResult<Pair<UserEntity, List<BankAccountEntity>>> liveDataResult = (LiveDataResult) this.L$0;
        Integer num = (Integer) this.L$1;
        SetupRecurringPaymentScreenState.SourceId sourceId = (SetupRecurringPaymentScreenState.SourceId) this.L$2;
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        return this.this$0.mapUiState$app_playStoreRelease(liveDataResult, num, sourceId);
    }
}

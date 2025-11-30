package com.moneyfarm.sections.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.domain.repository.UserSignatureRepository;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.composables.AlertStyle;
import com.moneyfarm.sections.transferisa.composables.TransferIsaSignatureUiState;
import kotlin.Metadata;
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
/* compiled from: TransferIsaViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferisa.TransferIsaViewModel$onPostSignature$1", f = "TransferIsaViewModel.kt", i = {0}, l = {699}, m = "invokeSuspend", n = {"signatureEntity"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class TransferIsaViewModel$onPostSignature$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $signature;
    Object L$0;
    int label;
    final /* synthetic */ TransferIsaViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaViewModel$onPostSignature$1(TransferIsaViewModel transferIsaViewModel, String str, Continuation<? super TransferIsaViewModel$onPostSignature$1> continuation) {
        super(2, continuation);
        this.this$0 = transferIsaViewModel;
        this.$signature = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferIsaViewModel$onPostSignature$1(this.this$0, this.$signature, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferIsaViewModel$onPostSignature$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        UserSignatureRepository userSignatureRepository;
        Object postUserSignature;
        UserSignatureEntity userSignatureEntity;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        String signatureAlertInfoMessage;
        MutableStateFlow mutableStateFlow3;
        Object value3;
        String signatureAlertErrorPostSignatureTitle;
        String signatureAlertErrorPostSignatureMessage;
        MutableStateFlow mutableStateFlow4;
        Object value4;
        HugeIcons icon;
        String signatureFooter;
        String signatureSignCtaContinueLabel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            if (Intrinsics.areEqual(this.this$0.getSignatureFlow().getValue().getAlert().getStyle(), AlertStyle.Error.INSTANCE)) {
                mutableStateFlow2 = this.this$0._signatureFlow;
                TransferIsaViewModel transferIsaViewModel = this.this$0;
                do {
                    value2 = mutableStateFlow2.getValue();
                    signatureAlertInfoMessage = transferIsaViewModel.getSignatureAlertInfoMessage();
                } while (!mutableStateFlow2.compareAndSet(value2, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value2, null, null, null, new TransferIsaSignatureUiState.AlertData(null, signatureAlertInfoMessage, AlertStyle.Info.INSTANCE), null, false, false, 119, null)));
            }
            mutableStateFlow = this.this$0._signatureFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value, null, null, null, null, null, true, false, 31, null)));
            UserSignatureEntity userSignatureEntity2 = new UserSignatureEntity(this.$signature, UserSignatureEntity.Companion.getEncoding$default(UserSignatureEntity.INSTANCE, null, 1, null), UserSignatureEntity.Companion.getMimeType$default(UserSignatureEntity.INSTANCE, null, 1, null), UserSignatureEntity.INSTANCE.getPermissions(UserSignatureEntity.Permission.IsaTransfer));
            userSignatureRepository = this.this$0.userSignatureRepository;
            this.L$0 = userSignatureEntity2;
            this.label = 1;
            postUserSignature = userSignatureRepository.postUserSignature(userSignatureEntity2, this);
            if (postUserSignature == coroutine_suspended) {
                return coroutine_suspended;
            }
            userSignatureEntity = userSignatureEntity2;
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            userSignatureEntity = (UserSignatureEntity) this.L$0;
            ResultKt.throwOnFailure(obj);
            postUserSignature = obj;
        }
        Either either = (Either) postUserSignature;
        TransferIsaViewModel transferIsaViewModel2 = this.this$0;
        if (either.isRight()) {
            mutableStateFlow4 = transferIsaViewModel2._signatureFlow;
            do {
                value4 = mutableStateFlow4.getValue();
                icon = HugeIcons.INSTANCE.getIcon("square-lock-01");
                signatureFooter = transferIsaViewModel2.getSignatureFooter();
                signatureSignCtaContinueLabel = transferIsaViewModel2.getSignatureSignCtaContinueLabel();
            } while (!mutableStateFlow4.compareAndSet(value4, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value4, null, null, null, null, new TransferIsaSignatureUiState.InternalState.AlreadySigned(userSignatureEntity, icon, signatureFooter, signatureSignCtaContinueLabel), false, false, 79, null)));
            transferIsaViewModel2.onPostTransfer();
        }
        TransferIsaViewModel transferIsaViewModel3 = this.this$0;
        if (either.isLeft()) {
            mutableStateFlow3 = transferIsaViewModel3._signatureFlow;
            do {
                value3 = mutableStateFlow3.getValue();
                signatureAlertErrorPostSignatureTitle = transferIsaViewModel3.getSignatureAlertErrorPostSignatureTitle();
                signatureAlertErrorPostSignatureMessage = transferIsaViewModel3.getSignatureAlertErrorPostSignatureMessage();
            } while (!mutableStateFlow3.compareAndSet(value3, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value3, null, null, null, new TransferIsaSignatureUiState.AlertData(signatureAlertErrorPostSignatureTitle, signatureAlertErrorPostSignatureMessage, AlertStyle.Error.INSTANCE), null, false, false, 87, null)));
        }
        return Unit.INSTANCE;
    }
}

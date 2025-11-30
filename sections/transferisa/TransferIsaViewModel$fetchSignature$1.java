package com.moneyfarm.sections.transferisa;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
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
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TransferIsaViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.transferisa.TransferIsaViewModel$fetchSignature$1", f = "TransferIsaViewModel.kt", i = {}, l = {555}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class TransferIsaViewModel$fetchSignature$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ TransferIsaViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TransferIsaViewModel$fetchSignature$1(TransferIsaViewModel transferIsaViewModel, Continuation<? super TransferIsaViewModel$fetchSignature$1> continuation) {
        super(2, continuation);
        this.this$0 = transferIsaViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TransferIsaViewModel$fetchSignature$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((TransferIsaViewModel$fetchSignature$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableStateFlow mutableStateFlow;
        Object value;
        UserSignatureRepository userSignatureRepository;
        Object userSignature;
        MutableStateFlow mutableStateFlow2;
        Object value2;
        MutableStateFlow mutableStateFlow3;
        Object value3;
        String signatureHeadingTitle;
        String signatureHeadingSubtitle;
        String signatureDescription;
        TransferIsaSignatureUiState.AlertData alertData;
        String signatureAlertInfoMessage;
        HugeIcons icon;
        String signaturePlaceholderTitle;
        String signaturePlaceholderSubtitle;
        String signaturePlaceholderCtaLabel;
        MutableStateFlow mutableStateFlow4;
        Object value4;
        String signatureAlreadySignedHeadingTitle;
        String signatureAlreadySignedHeadingSubtitle;
        String signatureDescription2;
        TransferIsaSignatureUiState.AlertData alertData2;
        String signatureAlertInfoMessage2;
        HugeIcons icon2;
        String signatureFooter;
        String signatureAlreadySignedCtaLabel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mutableStateFlow = this.this$0._signatureFlow;
            do {
                value = mutableStateFlow.getValue();
            } while (!mutableStateFlow.compareAndSet(value, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value, null, null, null, null, null, true, false, 31, null)));
            userSignatureRepository = this.this$0.userSignatureRepository;
            this.label = 1;
            userSignature = userSignatureRepository.getUserSignature(this);
            if (userSignature == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            userSignature = obj;
        }
        Either either = (Either) userSignature;
        TransferIsaViewModel transferIsaViewModel = this.this$0;
        if (either.isRight()) {
            UserSignatureEntity userSignatureEntity = (UserSignatureEntity) ((Either.Right) either).getValue();
            mutableStateFlow4 = transferIsaViewModel._signatureFlow;
            do {
                value4 = mutableStateFlow4.getValue();
                signatureAlreadySignedHeadingTitle = transferIsaViewModel.getSignatureAlreadySignedHeadingTitle();
                signatureAlreadySignedHeadingSubtitle = transferIsaViewModel.getSignatureAlreadySignedHeadingSubtitle();
                signatureDescription2 = transferIsaViewModel.getSignatureDescription();
                signatureAlertInfoMessage2 = transferIsaViewModel.getSignatureAlertInfoMessage();
                alertData2 = new TransferIsaSignatureUiState.AlertData(null, signatureAlertInfoMessage2, AlertStyle.Info.INSTANCE);
                icon2 = HugeIcons.INSTANCE.getIcon("square-lock-01");
                signatureFooter = transferIsaViewModel.getSignatureFooter();
                signatureAlreadySignedCtaLabel = transferIsaViewModel.getSignatureAlreadySignedCtaLabel();
            } while (!mutableStateFlow4.compareAndSet(value4, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value4, signatureAlreadySignedHeadingTitle, signatureAlreadySignedHeadingSubtitle, signatureDescription2, alertData2, new TransferIsaSignatureUiState.InternalState.AlreadySigned(userSignatureEntity, icon2, signatureFooter, signatureAlreadySignedCtaLabel), false, false, 64, null)));
        }
        TransferIsaViewModel transferIsaViewModel2 = this.this$0;
        if (either.isLeft()) {
            if (((MfErrorEntity) ((Either.Left) either).getValue()) instanceof MfErrorEntity.NotFound) {
                mutableStateFlow3 = transferIsaViewModel2._signatureFlow;
                do {
                    value3 = mutableStateFlow3.getValue();
                    signatureHeadingTitle = transferIsaViewModel2.getSignatureHeadingTitle();
                    signatureHeadingSubtitle = transferIsaViewModel2.getSignatureHeadingSubtitle();
                    signatureDescription = transferIsaViewModel2.getSignatureDescription();
                    signatureAlertInfoMessage = transferIsaViewModel2.getSignatureAlertInfoMessage();
                    alertData = new TransferIsaSignatureUiState.AlertData(null, signatureAlertInfoMessage, AlertStyle.Info.INSTANCE);
                    icon = HugeIcons.INSTANCE.getIcon("signature");
                    signaturePlaceholderTitle = transferIsaViewModel2.getSignaturePlaceholderTitle();
                    signaturePlaceholderSubtitle = transferIsaViewModel2.getSignaturePlaceholderSubtitle();
                    signaturePlaceholderCtaLabel = transferIsaViewModel2.getSignaturePlaceholderCtaLabel();
                } while (!mutableStateFlow3.compareAndSet(value3, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value3, signatureHeadingTitle, signatureHeadingSubtitle, signatureDescription, alertData, new TransferIsaSignatureUiState.InternalState.NoSignature(icon, signaturePlaceholderTitle, signaturePlaceholderSubtitle, signaturePlaceholderCtaLabel), false, false, 64, null)));
            } else {
                mutableStateFlow2 = transferIsaViewModel2._signatureFlow;
                do {
                    value2 = mutableStateFlow2.getValue();
                } while (!mutableStateFlow2.compareAndSet(value2, TransferIsaSignatureUiState.copy$default((TransferIsaSignatureUiState) value2, null, null, null, null, null, false, true, 31, null)));
            }
        }
        return Unit.INSTANCE;
    }
}

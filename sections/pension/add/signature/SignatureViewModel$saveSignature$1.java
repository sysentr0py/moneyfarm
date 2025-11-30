package com.moneyfarm.sections.pension.add.signature;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.user.UserSignatureEntity;
import com.moneyfarm.domain.repository.UserSignatureRepository;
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
import kotlinx.coroutines.channels.Channel;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: SignatureViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.pension.add.signature.SignatureViewModel$saveSignature$1", f = "SignatureViewModel.kt", i = {0, 1, 2}, l = {36, 38, 42}, m = "invokeSuspend", n = {"userSignature", "userSignature", "userSignature"}, s = {"L$0", "L$0", "L$0"})
/* loaded from: classes10.dex */
public final class SignatureViewModel$saveSignature$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ String $signature;
    Object L$0;
    int label;
    final /* synthetic */ SignatureViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SignatureViewModel$saveSignature$1(String str, SignatureViewModel signatureViewModel, Continuation<? super SignatureViewModel$saveSignature$1> continuation) {
        super(2, continuation);
        this.$signature = str;
        this.this$0 = signatureViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SignatureViewModel$saveSignature$1(this.$signature, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((SignatureViewModel$saveSignature$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0080, code lost:
    
        if (r12.send(com.moneyfarm.sections.pension.add.signature.SignatureEvent.SignatureError.INSTANCE, r11) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x00a3, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x00a1, code lost:
    
        if (r12.send(new com.moneyfarm.sections.pension.add.signature.SignatureEvent.SignatureSaveSuccess(r1), r11) == r0) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0060, code lost:
    
        if (r12 == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        UserSignatureEntity userSignatureEntity;
        UserSignatureRepository userSignatureRepository;
        Channel channel;
        Channel channel2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            userSignatureEntity = new UserSignatureEntity(this.$signature, UserSignatureEntity.Companion.getEncoding$default(UserSignatureEntity.INSTANCE, null, 1, null), UserSignatureEntity.Companion.getMimeType$default(UserSignatureEntity.INSTANCE, null, 1, null), UserSignatureEntity.INSTANCE.getPermissions(UserSignatureEntity.Permission.SippFct));
            userSignatureRepository = this.this$0.userSignatureRepository;
            this.L$0 = userSignatureEntity;
            this.label = 1;
            obj = userSignatureRepository.postUserSignature(userSignatureEntity, this);
        } else {
            if (i != 1) {
                if (i != 2 && i != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            userSignatureEntity = (UserSignatureEntity) this.L$0;
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            channel2 = this.this$0._event;
            this.L$0 = SpillingKt.nullOutSpilledVariable(userSignatureEntity);
            this.label = 2;
        } else if (either instanceof Either.Right) {
            channel = this.this$0._event;
            this.L$0 = SpillingKt.nullOutSpilledVariable(userSignatureEntity);
            this.label = 3;
        } else {
            throw new NoWhenBranchMatchedException();
        }
    }
}

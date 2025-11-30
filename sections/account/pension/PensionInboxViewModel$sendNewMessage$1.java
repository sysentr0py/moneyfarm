package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.pension.NewPensionConversationMessageEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationMessageEntity;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import com.moneyfarm.sections.account.pension.PensionInboxState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
import com.salesforce.marketingcloud.push.g;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableStateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: PensionInboxViewModel.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.account.pension.PensionInboxViewModel$sendNewMessage$1", f = "PensionInboxViewModel.kt", i = {1, 2, 2, 2}, l = {162, 164, 182}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, g.h, "$i$a$-let-PensionInboxViewModel$sendNewMessage$1$1"}, s = {"L$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class PensionInboxViewModel$sendNewMessage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PensionConversationEntity $conversation;
    final /* synthetic */ String $message;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PensionInboxViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionInboxViewModel$sendNewMessage$1(PensionInboxViewModel pensionInboxViewModel, PensionConversationEntity pensionConversationEntity, String str, Continuation<? super PensionInboxViewModel$sendNewMessage$1> continuation) {
        super(2, continuation);
        this.this$0 = pensionInboxViewModel;
        this.$conversation = pensionConversationEntity;
        this.$message = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PensionInboxViewModel$sendNewMessage$1(this.this$0, this.$conversation, this.$message, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PensionInboxViewModel$sendNewMessage$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0087, code lost:
    
        if (r1.emit(kotlin.TuplesKt.to(new com.moneyfarm.sections.account.pension.PensionInboxState.Messages(r5, r6, false, true, true, r10, r11), com.moneyfarm.sections.account.pension.NavigationDirection.Fade), r13) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x00e6, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e4, code lost:
    
        if (r12.emit(r3, r13) == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x004a, code lost:
    
        if (r14 == r0) goto L26;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PensionInboxRepository pensionInboxRepository;
        List list;
        MutableStateFlow mutableStateFlow;
        List list2;
        String str;
        MutableStateFlow mutableStateFlow2;
        List list3;
        String str2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pensionInboxRepository = this.this$0.pensionInboxRepository;
            this.label = 1;
            obj = pensionInboxRepository.postFindCheckAndTransferConversationMessage(this.$conversation.getId(), new NewPensionConversationMessageEntity(this.$message), this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            ResultKt.throwOnFailure(obj);
        }
        Either either = (Either) obj;
        if (either instanceof Either.Left) {
            mutableStateFlow2 = this.this$0._state;
            PensionConversationEntity pensionConversationEntity = this.$conversation;
            list3 = this.this$0.messages;
            String str3 = this.$message;
            str2 = this.this$0.userInitials;
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.label = 2;
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            PensionConversationMessageEntity pensionConversationMessageEntity = (PensionConversationMessageEntity) ((Either.Right) either).getOrNull();
            if (pensionConversationMessageEntity != null) {
                PensionInboxViewModel pensionInboxViewModel = this.this$0;
                PensionConversationEntity pensionConversationEntity2 = this.$conversation;
                list = pensionInboxViewModel.messages;
                List mutableList = CollectionsKt.toMutableList((Collection) list);
                mutableList.add(pensionConversationMessageEntity);
                pensionInboxViewModel.messages = CollectionsKt.toList(mutableList);
                mutableStateFlow = pensionInboxViewModel._state;
                list2 = pensionInboxViewModel.messages;
                str = pensionInboxViewModel.userInitials;
                Pair pair = TuplesKt.to(new PensionInboxState.Messages(pensionConversationEntity2, list2, false, false, true, "", str), NavigationDirection.Fade);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = SpillingKt.nullOutSpilledVariable(pensionConversationMessageEntity);
                this.I$0 = 0;
                this.label = 3;
            }
            return Unit.INSTANCE;
        }
    }
}

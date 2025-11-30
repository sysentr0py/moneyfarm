package com.moneyfarm.sections.account.pension;

import androidx.constraintlayout.widget.ConstraintLayout;
import arrow.core.Either;
import com.moneyfarm.domain.entities.PaginateEntity;
import com.moneyfarm.domain.entities.pension.PensionConversationEntity;
import com.moneyfarm.domain.repository.PensionInboxRepository;
import com.moneyfarm.sections.account.pension.PensionInboxState;
import com.onfido.android.sdk.capture.core.OnfidoLauncher;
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
@DebugMetadata(c = "com.moneyfarm.sections.account.pension.PensionInboxViewModel$getMessages$2", f = "PensionInboxViewModel.kt", i = {1, 2, 2, 2, 3, 3, 3}, l = {130, 132, 139, 152}, m = "invokeSuspend", n = {OnfidoLauncher.KEY_RESULT, OnfidoLauncher.KEY_RESULT, "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-PensionInboxViewModel$getMessages$2$1", OnfidoLauncher.KEY_RESULT, "$this$invokeSuspend_u24lambda_u240", "$i$a$-with-PensionInboxViewModel$getMessages$2$1"}, s = {"L$0", "L$0", "L$1", "I$0", "L$0", "L$1", "I$0"})
/* loaded from: classes10.dex */
public final class PensionInboxViewModel$getMessages$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ PensionConversationEntity $conversation;
    int I$0;
    Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ PensionInboxViewModel this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PensionInboxViewModel$getMessages$2(PensionInboxViewModel pensionInboxViewModel, PensionConversationEntity pensionConversationEntity, Continuation<? super PensionInboxViewModel$getMessages$2> continuation) {
        super(2, continuation);
        this.this$0 = pensionInboxViewModel;
        this.$conversation = pensionConversationEntity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PensionInboxViewModel$getMessages$2(this.this$0, this.$conversation, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((PensionInboxViewModel$getMessages$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0072, code lost:
    
        if (r1.emit(kotlin.TuplesKt.to(new com.moneyfarm.sections.account.pension.PensionInboxState.Error(r14.$conversation), com.moneyfarm.sections.account.pension.NavigationDirection.Fade), r14) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x00f8, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x00cc, code lost:
    
        if (r2.emit(r1, r14) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00f6, code lost:
    
        if (r1.emit(r3, r14) == r0) goto L37;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x0046, code lost:
    
        if (r15 == r0) goto L37;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        PensionInboxRepository pensionInboxRepository;
        MutableStateFlow mutableStateFlow;
        MutableStateFlow mutableStateFlow2;
        String str;
        MutableStateFlow mutableStateFlow3;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            pensionInboxRepository = this.this$0.pensionInboxRepository;
            this.label = 1;
            obj = pensionInboxRepository.getFindCheckAndTransferConversationMessages(this.$conversation.getId(), this);
        } else {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3 && i != 4) {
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
            mutableStateFlow3 = this.this$0._state;
            this.L$0 = SpillingKt.nullOutSpilledVariable(either);
            this.label = 2;
        } else {
            if (!(either instanceof Either.Right)) {
                throw new NoWhenBranchMatchedException();
            }
            PaginateEntity paginateEntity = (PaginateEntity) ((Either.Right) either).getOrNull();
            List items = paginateEntity != null ? paginateEntity.getItems() : null;
            PensionInboxViewModel pensionInboxViewModel = this.this$0;
            PensionConversationEntity pensionConversationEntity = this.$conversation;
            if (items == null || !(!items.isEmpty())) {
                pensionInboxViewModel.messages = CollectionsKt.emptyList();
                mutableStateFlow = pensionInboxViewModel._state;
                Pair pair = TuplesKt.to(PensionInboxState.Empty.INSTANCE, NavigationDirection.Fade);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = SpillingKt.nullOutSpilledVariable(items);
                this.I$0 = 0;
                this.label = 4;
            } else {
                pensionInboxViewModel.messages = items;
                mutableStateFlow2 = pensionInboxViewModel._state;
                str = pensionInboxViewModel.userInitials;
                Pair pair2 = TuplesKt.to(new PensionInboxState.Messages(pensionConversationEntity, items, false, false, false, "", str), NavigationDirection.Fade);
                this.L$0 = SpillingKt.nullOutSpilledVariable(either);
                this.L$1 = SpillingKt.nullOutSpilledVariable(items);
                this.I$0 = 0;
                this.label = 3;
            }
        }
    }
}

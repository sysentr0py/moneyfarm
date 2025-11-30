package com.moneyfarm.sections.contacts;

import android.content.Context;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.salesforcemessaging.SalesForceMessagingManager;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ContactUsBottomSheet.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$openChat$1", f = "ContactUsBottomSheet.kt", i = {}, l = {256}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class ContactUsBottomSheet$BottomSheetImpl$openChat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ ContactUsBottomSheet.BottomSheetImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactUsBottomSheet$BottomSheetImpl$openChat$1(ContactUsBottomSheet.BottomSheetImpl bottomSheetImpl, Continuation<? super ContactUsBottomSheet$BottomSheetImpl$openChat$1> continuation) {
        super(2, continuation);
        this.this$0 = bottomSheetImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactUsBottomSheet$BottomSheetImpl$openChat$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContactUsBottomSheet$BottomSheetImpl$openChat$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ContactUsViewModel mContactUsViewModel;
        ComposeView composeView;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mContactUsViewModel = this.this$0.getMContactUsViewModel();
            composeView = this.this$0.composeView;
            if (composeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("composeView");
                composeView = null;
            }
            Context context = composeView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Flow<Result<Unit>> openChat = mContactUsViewModel.openChat(context);
            final ContactUsBottomSheet.BottomSheetImpl bottomSheetImpl = this.this$0;
            this.label = 1;
            if (openChat.collect(new FlowCollector() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$openChat$1.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                    ContactUsViewModel mContactUsViewModel2;
                    ComposeView composeView2;
                    Result result = (Result) obj2;
                    if (Result.m22930isFailureimpl(result.getValue())) {
                        if (Result.m22927exceptionOrNullimpl(result.getValue()) instanceof SalesForceMessagingManager.ChatUnavailableException) {
                            ContactUsBottomSheet.BottomSheetImpl.this.showChatUnavailable();
                        } else {
                            MfAlertUtils.Companion companion = MfAlertUtils.INSTANCE;
                            composeView2 = ContactUsBottomSheet.BottomSheetImpl.this.composeView;
                            if (composeView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("composeView");
                                composeView2 = null;
                            }
                            companion.showError(composeView2.getContext(), MfErrorEntity.EmptyError.INSTANCE);
                        }
                    } else {
                        ContactUsBottomSheet.BottomSheetImpl.this.dismiss();
                    }
                    mContactUsViewModel2 = ContactUsBottomSheet.BottomSheetImpl.this.getMContactUsViewModel();
                    mContactUsViewModel2.setLoading(false);
                    return Unit.INSTANCE;
                }
            }, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }
}

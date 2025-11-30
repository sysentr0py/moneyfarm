package com.moneyfarm.sections.contacts;

import android.content.Context;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.sections.contacts.ContactUsBottomSheet;
import com.moneyfarm.sections.contacts.ContactUsViewModel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: ContactUsBottomSheet.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2", f = "ContactUsBottomSheet.kt", i = {}, l = {201}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
final class ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ View $view;
    int label;
    final /* synthetic */ ContactUsBottomSheet.BottomSheetImpl this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2(ContactUsBottomSheet.BottomSheetImpl bottomSheetImpl, View view, Continuation<? super ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2> continuation) {
        super(2, continuation);
        this.this$0 = bottomSheetImpl;
        this.$view = view;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2(this.this$0, this.$view, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ContactUsViewModel mContactUsViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mContactUsViewModel = this.this$0.getMContactUsViewModel();
            Flow<ContactUsViewModel.Entry> entryClickFlow = mContactUsViewModel.getEntryClickFlow();
            final View view = this.$view;
            final ContactUsBottomSheet.BottomSheetImpl bottomSheetImpl = this.this$0;
            this.label = 1;
            if (entryClickFlow.collect(new FlowCollector() { // from class: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2.1

                /* JADX INFO: Access modifiers changed from: package-private */
                /* compiled from: ContactUsBottomSheet.kt */
                @Metadata(k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
                /* renamed from: com.moneyfarm.sections.contacts.ContactUsBottomSheet$BottomSheetImpl$onViewCreated$2$1$1, reason: invalid class name and collision with other inner class name */
                /* loaded from: classes10.dex */
                public static final /* synthetic */ class C02421 extends FunctionReferenceImpl implements Function0<Unit> {
                    C02421(Object obj) {
                        super(0, obj, ContactUsBottomSheet.BottomSheetImpl.class, "onChatSelected", "onChatSelected()V", 0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.INSTANCE;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        ((ContactUsBottomSheet.BottomSheetImpl) this.receiver).onChatSelected();
                    }
                }

                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((ContactUsViewModel.Entry) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(ContactUsViewModel.Entry entry, Continuation<? super Unit> continuation) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    ContactUsUtilsKt.onEntryClick(context, entry, new C02421(bottomSheetImpl));
                    if (!(entry instanceof ContactUsViewModel.Entry.Chat)) {
                        bottomSheetImpl.dismiss();
                    }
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

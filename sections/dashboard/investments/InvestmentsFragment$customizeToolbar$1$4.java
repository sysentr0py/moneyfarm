package com.moneyfarm.sections.dashboard.investments;

import android.content.Context;
import android.view.Menu;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import com.moneyfarm.R;
import com.moneyfarm.ds.HugeIcons;
import com.moneyfarm.ds.IconInterface;
import com.moneyfarm.ds.composables.MessageData;
import com.moneyfarm.sections.inbox.InboxViewModel;
import defpackage.isNotAttached;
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
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: InvestmentsFragment.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$customizeToolbar$1$4", f = "InvestmentsFragment.kt", i = {}, l = {352}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class InvestmentsFragment$customizeToolbar$1$4 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Toolbar $this_apply;
    int label;
    final /* synthetic */ InvestmentsFragment this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InvestmentsFragment$customizeToolbar$1$4(InvestmentsFragment investmentsFragment, Toolbar toolbar, Continuation<? super InvestmentsFragment$customizeToolbar$1$4> continuation) {
        super(2, continuation);
        this.this$0 = investmentsFragment;
        this.$this_apply = toolbar;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InvestmentsFragment$customizeToolbar$1$4(this.this$0, this.$this_apply, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((InvestmentsFragment$customizeToolbar$1$4) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        InboxViewModel mInboxViewModel;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            mInboxViewModel = this.this$0.getMInboxViewModel();
            StateFlow<InboxViewModel.UiState> inboxFlow = mInboxViewModel.getInboxFlow();
            Lifecycle lifecycle = this.this$0.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            final Toolbar toolbar = this.$this_apply;
            this.label = 1;
            if (isNotAttached.collectLifecycleAware(inboxFlow, lifecycle, new FlowCollector() { // from class: com.moneyfarm.sections.dashboard.investments.InvestmentsFragment$customizeToolbar$1$4.1
                @Override // kotlinx.coroutines.flow.FlowCollector
                public /* bridge */ /* synthetic */ Object emit(Object obj2, Continuation continuation) {
                    return emit((InboxViewModel.UiState) obj2, (Continuation<? super Unit>) continuation);
                }

                public final Object emit(InboxViewModel.UiState uiState, Continuation<? super Unit> continuation) {
                    MenuItem findItem;
                    int i2;
                    Integer boxInt;
                    Menu menu = Toolbar.this.getMenu();
                    if (menu != null && (findItem = menu.findItem(R.id.action_inbox)) != null) {
                        Toolbar toolbar2 = Toolbar.this;
                        if (Intrinsics.areEqual(uiState, InboxViewModel.UiState.Loading.INSTANCE)) {
                            boxInt = null;
                        } else if (uiState instanceof InboxViewModel.UiState.Empty) {
                            boxInt = Boxing.boxInt(0);
                        } else {
                            if (!(uiState instanceof InboxViewModel.UiState.Success)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            List<InboxViewModel.UiState.Success.Entry> data = ((InboxViewModel.UiState.Success) uiState).getData();
                            if ((data instanceof Collection) && data.isEmpty()) {
                                i2 = 0;
                            } else {
                                i2 = 0;
                                for (InboxViewModel.UiState.Success.Entry entry : data) {
                                    if ((entry instanceof InboxViewModel.UiState.Success.Entry.Message) && ((InboxViewModel.UiState.Success.Entry.Message) entry).getData().getStyle() == MessageData.Style.Default && (i2 = i2 + 1) < 0) {
                                        CollectionsKt.throwCountOverflow();
                                    }
                                }
                            }
                            boxInt = Boxing.boxInt(i2);
                        }
                        if (boxInt != null) {
                            int intValue = boxInt.intValue();
                            HugeIcons icon = HugeIcons.INSTANCE.getIcon("notification-01");
                            Context context = toolbar2.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            findItem.setIcon(isNotAttached.toolbarIcon$default((IconInterface) icon, context, 0, 0, intValue > 0, Boxing.boxInt(intValue), false, 38, (Object) null));
                        }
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

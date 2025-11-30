package com.moneyfarm.sections.wizard;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import java.util.Map;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: WizardManager.kt */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.sections.wizard.WizardManager$loadFlows$1", f = "WizardManager.kt", i = {}, l = {253}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes11.dex */
public final class WizardManager$loadFlows$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ WizardFlowActivity.WizardFlowFragment $parent;
    final /* synthetic */ Map<String, String> $queryParams;
    final /* synthetic */ Wizard.Type $wizard;
    int label;
    final /* synthetic */ WizardManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WizardManager$loadFlows$1(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, Map<String, String> map, Continuation<? super WizardManager$loadFlows$1> continuation) {
        super(2, continuation);
        this.this$0 = wizardManager;
        this.$parent = wizardFlowFragment;
        this.$wizard = type;
        this.$queryParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new WizardManager$loadFlows$1(this.this$0, this.$parent, this.$wizard, this.$queryParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WizardManager$loadFlows$1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.label = 1;
            obj = this.this$0.getDatamanager().getWizardFlows(this.$parent.getActivity(), this.$wizard, this.$queryParams, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        ApiResult apiResult = (ApiResult) obj;
        if (apiResult instanceof ApiResult.Error) {
            MfAlertUtils.INSTANCE.showError(this.$parent.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
        } else if (apiResult instanceof ApiResult.Success) {
            ApiResult.Success success = (ApiResult.Success) apiResult;
            this.this$0.handleFlowsResponse(this.$parent, this.$wizard, ((Wizard) success.getValue()).getStart(), ((Wizard) success.getValue()).getBreadcrumb(), this.$queryParams);
        } else {
            throw new NoWhenBranchMatchedException();
        }
        this.$parent.setLoading(false);
        return Unit.INSTANCE;
    }
}

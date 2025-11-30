package com.moneyfarm.sections.wizard;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.core.utils.MfAlertUtils;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.legacy.WizardBreadcrumb;
import com.moneyfarm.data.legacy.WizardEntryPoint;
import com.moneyfarm.data.legacy.WizardStep;
import com.moneyfarm.data.utils.ApiResult;
import com.moneyfarm.domain.entities.error.MfErrorEntity;
import com.moneyfarm.sections.wizard.WizardFlowActivity;
import com.moneyfarm.sections.wizard.WizardManager;
import java.util.List;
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
@DebugMetadata(c = "com.moneyfarm.sections.wizard.WizardManager$loadStep$3", f = "WizardManager.kt", i = {0}, l = {330}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes11.dex */
public final class WizardManager$loadStep$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    final /* synthetic */ Map<String, String> $additionalParams;
    final /* synthetic */ List<WizardBreadcrumb> $breadcrumb;
    final /* synthetic */ Map<String, String> $params;
    final /* synthetic */ WizardFlowActivity.WizardFlowFragment $parent;
    final /* synthetic */ Map<String, String> $queryParams;
    final /* synthetic */ WizardEntryPoint $start;
    final /* synthetic */ Wizard.Type $wizard;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ WizardManager this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WizardManager$loadStep$3(WizardManager wizardManager, WizardFlowActivity.WizardFlowFragment wizardFlowFragment, Wizard.Type type, WizardEntryPoint wizardEntryPoint, Map<String, String> map, List<WizardBreadcrumb> list, Map<String, String> map2, Map<String, String> map3, Continuation<? super WizardManager$loadStep$3> continuation) {
        super(2, continuation);
        this.this$0 = wizardManager;
        this.$parent = wizardFlowFragment;
        this.$wizard = type;
        this.$start = wizardEntryPoint;
        this.$params = map;
        this.$breadcrumb = list;
        this.$queryParams = map2;
        this.$additionalParams = map3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        WizardManager$loadStep$3 wizardManager$loadStep$3 = new WizardManager$loadStep$3(this.this$0, this.$parent, this.$wizard, this.$start, this.$params, this.$breadcrumb, this.$queryParams, this.$additionalParams, continuation);
        wizardManager$loadStep$3.L$0 = obj;
        return wizardManager$loadStep$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((WizardManager$loadStep$3) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            this.L$0 = coroutineScope;
            this.label = 1;
            obj = this.this$0.getDatamanager().getWizardStep(this.$parent.getActivity(), this.$wizard, this.$start.getFlowId(), this.$start.getStepId(), this.$params, this);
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
            this.$parent.setLoading(false);
            MfAlertUtils.INSTANCE.showError(this.$parent.getActivity(), MfErrorEntity.EmptyError.INSTANCE);
        } else {
            if (!(apiResult instanceof ApiResult.Success)) {
                throw new NoWhenBranchMatchedException();
            }
            WizardStep wizardStep = (WizardStep) ((ApiResult.Success) apiResult).getValue();
            if (wizardStep == null) {
                WizardManager.Companion.notifyError$default(WizardManager.INSTANCE, this.$parent, null, 2, null);
                return Unit.INSTANCE;
            }
            wizardStep.clean();
            this.$parent.setLoading(false);
            this.this$0.handleStepResponse(this.$parent, this.$wizard, this.$start, this.$breadcrumb, wizardStep, this.$queryParams, this.$additionalParams);
        }
        return Unit.INSTANCE;
    }
}

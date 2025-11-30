package com.moneyfarm.data.network.client;

import android.app.Activity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.moneyfarm.data.legacy.Wizard;
import com.moneyfarm.data.network.service.MfApi;
import com.moneyfarm.tools.DevelopmentToolsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: MfClient.kt */
@Metadata(d1 = {"\u0000\u0006\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001H\n"}, d2 = {"<anonymous>", "Lcom/moneyfarm/data/legacy/Wizard;"}, k = 3, mv = {2, 2, 0}, xi = ConstraintLayout.LayoutParams.Table.LAYOUT_CONSTRAINT_VERTICAL_CHAINSTYLE)
@DebugMetadata(c = "com.moneyfarm.data.network.client.MfClient$getWizardFlows$2", f = "MfClient.kt", i = {}, l = {194, 196}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class MfClient$getWizardFlows$2 extends SuspendLambda implements Function1<Continuation<? super Wizard>, Object> {
    final /* synthetic */ Activity $activity;
    final /* synthetic */ Map<String, String> $queryParams;
    final /* synthetic */ String $userId;
    final /* synthetic */ Wizard.Type $wizard;
    int label;
    final /* synthetic */ MfClient this$0;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MfClient$getWizardFlows$2(Activity activity, MfClient mfClient, String str, Wizard.Type type, Map<String, String> map, Continuation<? super MfClient$getWizardFlows$2> continuation) {
        super(1, continuation);
        this.$activity = activity;
        this.this$0 = mfClient;
        this.$userId = str;
        this.$wizard = type;
        this.$queryParams = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> continuation) {
        return new MfClient$getWizardFlows$2(this.$activity, this.this$0, this.$userId, this.$wizard, this.$queryParams, continuation);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super Wizard> continuation) {
        return ((MfClient$getWizardFlows$2) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
    
        if (r8 == r0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0093, code lost:
    
        if (r8 == r0) goto L21;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        MfApi mfApi;
        MfApi mfApi2;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return (Wizard) obj;
            }
            if (i != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return (Wizard) obj;
        }
        ResultKt.throwOnFailure(obj);
        if (!DevelopmentToolsKt.developerOptionsEnabled() || !DevelopmentToolsKt.customWizardEnabled(this.$activity)) {
            mfApi = this.this$0.api;
            this.label = 2;
            obj = mfApi.getWizardFlows(this.$wizard.getKey(), MfClient.WIZARD_VARIATION, this.$queryParams, this);
        } else {
            mfApi2 = this.this$0.api;
            Activity activity = this.$activity;
            Intrinsics.checkNotNull(activity);
            String customWizard = DevelopmentToolsKt.customWizard(activity);
            String str = this.$userId;
            String key = this.$wizard.getKey();
            this.label = 1;
            obj = mfApi2.getWizardFlowsLocal(customWizard + "/users/" + str + "/wizards/" + key + "/flows", MfClient.WIZARD_VARIATION, this.$queryParams, this);
        }
        return coroutine_suspended;
    }
}
